package com.hearl95.appliedeverything.items.Tiers;

import com.hearl95.appliedeverything.items.ModItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public final class ModTiers {
    public static final Tier excalibur = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            2147483647,
            2147483647.0F,
            2147483647.0F,
            2147483647,
            () -> Ingredient.of(ModItems.creative_core.get())
    );

    private ModTiers() {}
}