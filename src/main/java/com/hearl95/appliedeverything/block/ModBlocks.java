package com.hearl95.appliedeverything.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("applied_everything");
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("applied_everything");

    public static final DeferredBlock<Block> creative_core_aloy_block = BLOCKS.registerSimpleBlock("creative_core_alloy_block", BlockBehaviour.Properties.of());
    public static final DeferredItem<BlockItem> creative_core_alloy_block_item = ITEMS.registerSimpleBlockItem("creative_core_alloy_block", creative_core_aloy_block);

    private ModBlocks() {
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }
}
