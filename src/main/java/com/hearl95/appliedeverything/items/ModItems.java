package com.hearl95.appliedeverything.items;

import com.hearl95.appliedeverything.ae2.ae2;
import com.hearl95.appliedeverything.generators.CreativeCoreItem;
import com.hearl95.appliedeverything.generators.ExcaliburItem;
import com.hearl95.appliedeverything.items.Tiers.FuelItem;
import com.hearl95.appliedeverything.items.Tiers.ModTiers;
import com.hearl95.appliedeverything.sounds.ModSounds;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems("applied_everything");
    // Creative Core
    public static final DeferredItem<Item> creative_core =
            ITEMS.register("creative_core", () -> new CreativeCoreItem(new Item.Properties()));
    // Filters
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
    public static final DeferredItem<Item> creative_fuel =
            ITEMS.register("creative_fuel", () -> new FuelItem(new Item.Properties(), 2147483647));
    // Creative Materials
    public static final DeferredItem<Item> creative_ingot = ITEMS.registerSimpleItem("creative_ingot");
    public static final DeferredItem<Item> creative_nugget = ITEMS.registerSimpleItem("creative_nugget");
    public static final DeferredItem<Item> raw_creative_ore = ITEMS.registerSimpleItem("raw_creative_ore");
    public static final DeferredItem<Item> crushed_raw_creative_ore = ITEMS.registerSimpleItem("crushed_raw_creative_ore");
    public static final DeferredItem<Item> creative_sheet = ITEMS.registerSimpleItem("creative_sheet");
    public static final DeferredItem<Item> creative_wire = ITEMS.registerSimpleItem("creative_wire");
    public static final DeferredItem<Item> creative_alloy = ITEMS.registerSimpleItem("creative_alloy");
    // AE2
    public static final DeferredItem<ae2> creative_cell =
            ITEMS.register(
                    "creative_cell", () -> new ae2(new Item.Properties().rarity(Rarity.EPIC)));
    // Weapons
    public static final DeferredItem<SwordItem> excalibur =
            ITEMS.register(
                    "excalibur",
                    () ->
                            new ExcaliburItem(
                                    ModTiers.excalibur,
                                    new Item.Properties()
                                            .attributes(
                                                    SwordItem.createAttributes(
                                                            ModTiers.excalibur, 5.0F, -2.4F))
                                            .rarity(Rarity.EPIC)
                                            .fireResistant()));
    // Creative Apple
    public static final DeferredItem<Item> creative_apple =
            ITEMS.registerItem(
                    "creative_apple",
                    Item::new,
                    new Item.Properties()
                            .food(
                                    new FoodProperties.Builder()
                                            .nutrition(1000)
                                            .saturationModifier(1000.0F)
                                            .alwaysEdible()
                                            .effect(
                                                    () ->
                                                            new MobEffectInstance(
                                                                    MobEffects.REGENERATION, -1, 1),
                                                    1.0F)
                                            .effect(
                                                    () ->
                                                            new MobEffectInstance(
                                                                    MobEffects.HEALTH_BOOST,
                                                                    -1,
                                                                    255),
                                                    1.0F)
                                            .build()));
    // Music Disc
    public static final DeferredItem<Item> applied_everything_music_disc =
            ITEMS.registerItem(
                    "applied_everything_music_disc",
                    properties ->
                            new Item(
                                    properties
                                            .stacksTo(1)
                                            .jukeboxPlayable(
                                                    ModSounds.APPLIED_EVERYTHING_TRACK_KEY)));
    private ModItems() {}

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
