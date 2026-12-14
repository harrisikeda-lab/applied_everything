package com.hearl95.appliedeverything.client;

import com.hearl95.appliedeverything.items.blocks.ItemGen.CreativeNuggetGeneratorBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.block.state.BlockState;

public class CreativeNuggetGeneratorRenderer
        extends KineticBlockEntityRenderer<CreativeNuggetGeneratorBlockEntity> {

    public CreativeNuggetGeneratorRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected BlockState getRenderedBlockState(CreativeNuggetGeneratorBlockEntity be) {
        return shaft(getRotationAxisOf(be));
    }
}
