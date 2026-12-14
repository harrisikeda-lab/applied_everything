package com.hearl95.appliedeverything.compat.jei;

public record CreativeNuggetGeneratorRecipe(int lavaMillibuckets, int nuggets, int ticks) {

    public static final CreativeNuggetGeneratorRecipe DEFAULT =
            new CreativeNuggetGeneratorRecipe(1000, 1, 1200);
}
