
package com.hearl95.appliedeverything;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks("applied_everything");

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems("applied_everything");

    // Creative Core Block
    public static final DeferredBlock<Block> creative_core_block =
            BLOCKS.registerSimpleBlock(
                    "creative_core_block",
                    BlockBehaviour.Properties.of()
                            .strength(50.0F, 1200.0F)
                            .requiresCorrectToolForDrops()
            );

    // Creative Core Block Item
    public static final DeferredItem<BlockItem> creative_core_block_item =
            ITEMS.registerSimpleBlockItem(
                    "creative_core_block",
                    creative_core_block
            );

    public static final DeferredBlock<Block> creative_ore =
            BLOCKS.registerSimpleBlock(
                    "creative_ore",
                    BlockBehaviour.Properties.of()
                            .strength(100.0F, 1200.0F)
                            .requiresCorrectToolForDrops()
            );

    public static final DeferredItem<BlockItem> creative_ore_item =
            ITEMS.registerSimpleBlockItem(
                    "creative_ore",
                    creative_ore
            );

    private ModBlocks() {
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }
}