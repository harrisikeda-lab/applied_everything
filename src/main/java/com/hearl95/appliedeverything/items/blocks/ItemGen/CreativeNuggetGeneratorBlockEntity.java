
package com.hearl95.appliedeverything.items.blocks.ItemGen;

import com.hearl95.appliedeverything.items.ModItems;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;

public class CreativeNuggetGeneratorBlockEntity extends KineticBlockEntity {

    private static final int TANK_CAPACITY = 4000;
    private static final int LAVA_PER_NUGGET = 1000;
    private static final int TICKS_PER_NUGGET = 1200;

    private int progress = 0;

    private final LavaTank lavaTank = new LavaTank();

    private final ItemStackHandler outputInventory =
            new ItemStackHandler(1) {

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return false;
        }

        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    public CreativeNuggetGeneratorBlockEntity(
            BlockPos pos,
            BlockState state
    ) {
        super(
                ModBlockEntities.CREATIVE_NUGGET_GENERATOR.get(),
                pos,
                state
        );
    }

    // Internal lava tank.
    // Accepts lava only and prevents external extraction.
    private class LavaTank extends FluidTank {

        private LavaTank() {
            super(
                    TANK_CAPACITY,
                    fluid -> fluid.getFluid() == Fluids.LAVA
            );
        }

        @Override
        public FluidStack drain(
                int maxDrain,
                FluidAction action
        ) {
            return FluidStack.EMPTY;
        }

        @Override
        public FluidStack drain(
                FluidStack resource,
                FluidAction action
        ) {
            return FluidStack.EMPTY;
        }

        // The machine uses this method to consume its own lava.
        private FluidStack consume(int amount) {
            return super.drain(amount, FluidAction.EXECUTE);
        }

        @Override
        protected void onContentsChanged() {
            CreativeNuggetGeneratorBlockEntity.this.setChanged();
        }
    }

    // Fluid capability for Create pipes.
    public IFluidHandler getFluidHandler() {
        return lavaTank;
    }

    // Item capability for output extraction.
    public IItemHandler getItemHandler() {
        return outputInventory;
    }

    // Register fluid and item capabilities.
    public static void registerCapabilities(
            RegisterCapabilitiesEvent event
    ) {

        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                ModBlockEntities.CREATIVE_NUGGET_GENERATOR.get(),
                (be, side) -> be.getFluidHandler()
        );

        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.CREATIVE_NUGGET_GENERATOR.get(),
                (be, side) -> be.getItemHandler()
        );
    }

    // Machine operation.
    @Override
    public void tick() {
        super.tick();

        if (level == null || level.isClientSide) {
            return;
        }

        // Requires Create rotational power.
        if (getSpeed() == 0) {
            return;
        }

        // Requires one bucket of lava.
        if (lavaTank.getFluidAmount() < LAVA_PER_NUGGET) {
            return;
        }

        // Stop if the output slot is full.
        if (!hasOutputSpace()) {
            return;
        }

        progress++;

        if (progress >= TICKS_PER_NUGGET) {

            FluidStack consumed = lavaTank.consume(
                    LAVA_PER_NUGGET
            );

            if (consumed.getAmount() == LAVA_PER_NUGGET) {
                produceNugget();
                progress = 0;
            }
        }

        setChanged();
    }

    // Check whether another nugget can fit.
    private boolean hasOutputSpace() {

        ItemStack existing =
                outputInventory.getStackInSlot(0);

        return existing.isEmpty()
                || (
                    existing.getItem() == ModItems.creative_nugget.get()
                    && existing.getCount() < existing.getMaxStackSize()
                );
    }

    // Create one Creative Nugget.
    private void produceNugget() {

        ItemStack existing =
                outputInventory.getStackInSlot(0);

        if (existing.isEmpty()) {

            outputInventory.setStackInSlot(
                    0,
                    new ItemStack(ModItems.creative_nugget.get())
            );

        } else {

            ItemStack updated = existing.copy();
            updated.grow(1);

            outputInventory.setStackInSlot(0, updated);
        }
    }

    // Save machine data.
    @Override
    protected void write(
            CompoundTag compound,
            HolderLookup.Provider registries,
            boolean clientPacket
    ) {
        super.write(compound, registries, clientPacket);

        compound.putInt("Progress", progress);

        compound.put(
                "LavaTank",
                lavaTank.writeToNBT(
                        registries,
                        new CompoundTag()
                )
        );

        compound.put(
                "OutputInventory",
                outputInventory.serializeNBT(registries)
        );
    }

    // Load machine data.
    @Override
    protected void read(
            CompoundTag compound,
            HolderLookup.Provider registries,
            boolean clientPacket
    ) {
        super.read(compound, registries, clientPacket);

        progress = compound.getInt("Progress");

        if (compound.contains("LavaTank")) {
            lavaTank.readFromNBT(
                    registries,
                    compound.getCompound("LavaTank")
            );
        }

        if (compound.contains("OutputInventory")) {
            outputInventory.deserializeNBT(
                    registries,
                    compound.getCompound("OutputInventory")
            );
        }
    }
}
