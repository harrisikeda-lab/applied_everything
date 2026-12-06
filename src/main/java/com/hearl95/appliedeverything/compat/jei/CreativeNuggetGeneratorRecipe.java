package com.hearl95.appliedeverything.compat.jei;

// What JEI shows for the generator: lava in, nuggets out.
// Keep these in step with CreativeNuggetGeneratorBlockEntity.
public record CreativeNuggetGeneratorRecipe(int lavaMillibuckets, int nuggets, int ticks) {

    public static final CreativeNuggetGeneratorRecipe DEFAULT =
            new CreativeNuggetGeneratorRecipe(1000, 1, 1200);
}
