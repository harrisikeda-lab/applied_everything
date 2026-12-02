package com.hearl95.appliedeverything;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("applied_everything");
    //Items
    public static final DeferredItem<Item> creative_core = ITEMS.registerSimpleItem("creative_core");
    public static final DeferredItem<Item> filter_1 = ITEMS.registerSimpleItem("filter_1");
    public static final DeferredItem<Item> filter_2 = ITEMS.registerSimpleItem("filter_2");
    public static final DeferredItem<Item> filter_3 = ITEMS.registerSimpleItem("filter_3");
    public static final DeferredItem<Item> filter_4 = ITEMS.registerSimpleItem("filter_4");
    public static final DeferredItem<Item> filter_5 = ITEMS.registerSimpleItem("filter_5");
    public static final DeferredItem<Item> filter_6 = ITEMS.registerSimpleItem("filter_6");
    public static final DeferredItem<Item> filter_7 = ITEMS.registerSimpleItem("filter_7");
    public static final DeferredItem<Item> filter_8 = ITEMS.registerSimpleItem("filter_8");
    public static final DeferredItem<Item> filter_9 = ITEMS.registerSimpleItem("filter_9");
    public static final DeferredItem<Item> filter_0 = ITEMS.registerSimpleItem("filter_0");

    //Weapons
    public static final DeferredItem<SwordItem> excalibur = ITEMS.register("excalibur",
            () -> new ExcaliburItem(ModTiers.excalibur, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModTiers.excalibur, 5.0F, -2.4F))
                    .rarity(Rarity.EPIC)
                    .fireResistant()));
    private ModItems() {
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}