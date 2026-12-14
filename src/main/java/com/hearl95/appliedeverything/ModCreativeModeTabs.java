
package com.hearl95.appliedeverything;

import com.hearl95.appliedeverything.items.ModItems;
import com.hearl95.appliedeverything.items.blocks.ModBlocks;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(
                    Registries.CREATIVE_MODE_TAB,
                    AppliedEverything.MODID
            );

    public static final Supplier<CreativeModeTab> APPLIED_EVERYTHING_TAB =
            CREATIVE_MODE_TAB.register(
                    "applied_everything_tab",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.creative_core.get()))
                            .title(Component.translatable(
                                    "creativetab.appliedeverything"
                            ))
                            .displayItems((parameters, output) -> {
                                // Main items
                                output.accept(ModItems.creative_core.get());
                                output.accept(ModItems.creative_apple.get());
                                output.accept(ModItems.creative_fuel.get());
                                output.accept(ModBlocks.creative_core_block_item.get());
                                output.accept(ModBlocks.creative_ore_item.get());
                                output.accept(ModBlocks.creative_nugget_generator_item.get());
                                // Creative materials
                                output.accept(ModItems.creative_ingot.get());
                                output.accept(ModItems.creative_sheet.get());
                                output.accept(ModItems.creative_nugget.get());
                                output.accept(ModItems.raw_creative_ore.get());
                                output.accept(ModItems.crushed_raw_creative_ore.get());
                                output.accept(ModItems.creative_wire.get());
                                // Filters
                                output.accept(ModItems.filter_0.get());
                                output.accept(ModItems.filter_1.get());
                                output.accept(ModItems.filter_2.get());
                                output.accept(ModItems.filter_3.get());
                                output.accept(ModItems.filter_4.get());
                                output.accept(ModItems.filter_5.get());
                                output.accept(ModItems.filter_6.get());
                                output.accept(ModItems.filter_7.get());
                                output.accept(ModItems.filter_8.get());
                                output.accept(ModItems.filter_9.get());
                                // Weapons
                                output.accept(ModItems.excalibur.get());
                                // Music Disc
                                output.accept(ModItems.applied_everything_music_disc.get()); 
                                //ae2
                                output.accept(ModItems.creative_cell.get());


                            })
                            .build()
            );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
