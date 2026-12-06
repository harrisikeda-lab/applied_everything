package com.hearl95.appliedeverything.compat.jei;

import java.util.List;

import com.hearl95.appliedeverything.AppliedEverything;
import com.hearl95.appliedeverything.items.blocks.ModBlocks;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;

import net.minecraft.resources.ResourceLocation;

// JEI finds this through @JeiPlugin. It only loads when JEI is installed.
@JeiPlugin
public class AppliedEverythingJeiPlugin implements IModPlugin {

    private static final ResourceLocation UID =
            ResourceLocation.fromNamespaceAndPath(AppliedEverything.MODID, "jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return UID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new CreativeNuggetGeneratorCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(CreativeNuggetGeneratorCategory.TYPE,
                List.of(CreativeNuggetGeneratorRecipe.DEFAULT));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        // Clicking "uses" on the generator opens this category.
        registration.addRecipeCatalyst(ModBlocks.creative_nugget_generator.get(),
                CreativeNuggetGeneratorCategory.TYPE);
    }
}
