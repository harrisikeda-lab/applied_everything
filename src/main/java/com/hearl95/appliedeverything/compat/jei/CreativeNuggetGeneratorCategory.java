package com.hearl95.appliedeverything.compat.jei;

import com.hearl95.appliedeverything.AppliedEverything;
import com.hearl95.appliedeverything.items.ModItems;
import com.hearl95.appliedeverything.items.blocks.ModBlocks;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluids;

public class CreativeNuggetGeneratorCategory implements IRecipeCategory<CreativeNuggetGeneratorRecipe> {

    public static final RecipeType<CreativeNuggetGeneratorRecipe> TYPE =
            RecipeType.create(AppliedEverything.MODID, "creative_nugget_generator",
                    CreativeNuggetGeneratorRecipe.class);

    private static final int WIDTH = 120;
    private static final int HEIGHT = 46;

    private final IDrawable icon;
    private final IDrawable arrow;

    public CreativeNuggetGeneratorCategory(IGuiHelper guiHelper) {
        this.icon = guiHelper.createDrawableItemLike(ModBlocks.creative_nugget_generator.get());
        this.arrow = guiHelper.getRecipeArrow();
    }

    @Override
    public RecipeType<CreativeNuggetGeneratorRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.applied_everything.creative_nugget_generator");
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, CreativeNuggetGeneratorRecipe recipe, IFocusGroup focuses) {
        // Lava in (left)
        builder.addSlot(RecipeIngredientRole.INPUT, 10, 6)
                .setStandardSlotBackground()
                .addFluidStack(Fluids.LAVA, recipe.lavaMillibuckets());

        // Generator in the middle, as the machine that does it
        builder.addSlot(RecipeIngredientRole.CATALYST, 52, 6)
                .addItemStack(new ItemStack(ModBlocks.creative_nugget_generator.get()));

        // Nugget out (right)
        builder.addSlot(RecipeIngredientRole.OUTPUT, 94, 6)
                .setOutputSlotBackground()
                .addItemStack(new ItemStack(ModItems.creative_nugget.get(), recipe.nuggets()));
    }

    @Override
    public void draw(CreativeNuggetGeneratorRecipe recipe, IRecipeSlotsView slots,
                     GuiGraphics graphics, double mouseX, double mouseY) {
        arrow.draw(graphics, 30, 6);
        arrow.draw(graphics, 72, 6);

        Component time = Component.translatable(
                "jei.applied_everything.creative_nugget_generator.time", recipe.ticks() / 20);
        var font = Minecraft.getInstance().font;
        graphics.drawString(font, time, (WIDTH - font.width(time)) / 2, 32, 0xFF808080, false);
    }
}
