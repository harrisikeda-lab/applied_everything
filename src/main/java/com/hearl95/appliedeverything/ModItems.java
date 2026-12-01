package com.hearl95.appliedeverything;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("applied_everything");

    public static final DeferredItem<Item> filter_1 = ITEMS.registerSimpleItem("filter_1");

    public static final DeferredItem<Item> filter_2 = ITEMS.registerSimpleItem("filter_2");

    public static final DeferredItem<Item> filter_3 = ITEMS.registerSimpleItem("filter_3");
    private ModItems() {
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
        bus.addListener(ModItems::addCreative);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(filter_1);
            event.accept(filter_2);
            event.accept(filter_3);
        }
    }
}