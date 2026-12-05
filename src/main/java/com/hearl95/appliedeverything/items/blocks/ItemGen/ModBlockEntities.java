
package com.hearl95.appliedeverything.items.blocks.ItemGen;

import com.hearl95.appliedeverything.AppliedEverything;
import com.hearl95.appliedeverything.items.blocks.ModBlocks;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(
                    Registries.BLOCK_ENTITY_TYPE,
                    AppliedEverything.MODID
            );

    public static final Supplier<BlockEntityType<CreativeNuggetGeneratorBlockEntity>>
            CREATIVE_NUGGET_GENERATOR =
            BLOCK_ENTITY_TYPES.register(
                    "creative_nugget_generator",
                    () -> BlockEntityType.Builder.of(
                            CreativeNuggetGeneratorBlockEntity::new,
                            ModBlocks.creative_nugget_generator.get()
                    ).build(null)
            );

    private ModBlockEntities() {
    }

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITY_TYPES.register(eventBus);
    }
}
