package com.hearl95.appliedeverything;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public final class ModTiers {
    public static final Tier excalibur = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, // blocks it can't harvest
            2500,                                   // durability
            12.0F,                                  // mining speed (unused by swords)
            40000.0F,                                   // attack damage bonus (netherite = 4)
            22,                                     // enchantability (gold = 22)
            () -> Ingredient.of(ModItems.creative_core.get()) // repair material
    );

    private ModTiers() {}
}