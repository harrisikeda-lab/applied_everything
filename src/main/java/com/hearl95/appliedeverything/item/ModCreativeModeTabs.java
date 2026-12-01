
package com.hearl95.appliedeverything.item;

import com.hearl95.appliedeverything.AppliedEverything;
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

    public static final Supplier<CreativeModeTab> APPLIED_EVERYTHING_ITEMS_TAB =
            CREATIVE_MODE_TAB.register(
                    "applied_everything_items_tab",
                    () -> {
                        return CreativeModeTab.builder()
                                .icon(() -> new ItemStack(ModItems.filter_3.get()))
                                .title(Component.translatable(
                                        "creativetab.appliedeverything.items"
                                ))
                                .displayItems((parameters, output) -> {
                                    output.accept(ModItems.filter_1.get());
                                    output.accept(ModItems.filter_2.get());
                                    output.accept(ModItems.filter_3.get());
                                })
                                .build();
                    }
            );

    public static void register(IEventBus eventbus) {
        CREATIVE_MODE_TAB.register(eventbus);
    }
}
