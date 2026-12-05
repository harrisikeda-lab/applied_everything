
package com.hearl95.appliedeverything.items.blocks.ItemGen;

import com.hearl95.appliedeverything.items.blocks.ItemGen.ModBlockEntities;

import com.simibubi.create.content.kinetics.base.KineticBlock;
import com.simibubi.create.foundation.block.IBE;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class CreativeNuggetGeneratorBlock extends KineticBlock
        implements IBE<CreativeNuggetGeneratorBlockEntity> {

    public CreativeNuggetGeneratorBlock(Properties properties) {
        super(properties);

        registerDefaultState(
                defaultBlockState().setValue(
                        BlockStateProperties.AXIS,
                        Direction.Axis.Y
                )
        );
    }

    @Override
    public Class<CreativeNuggetGeneratorBlockEntity> getBlockEntityClass() {
        return CreativeNuggetGeneratorBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends CreativeNuggetGeneratorBlockEntity>
            getBlockEntityType() {
        return ModBlockEntities.CREATIVE_NUGGET_GENERATOR.get();
    }

    @Override
    public boolean hasShaftTowards(
            LevelReader world,
            BlockPos pos,
            BlockState state,
            Direction face
    ) {
        return face.getAxis() == getRotationAxis(state);
    }

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(BlockStateProperties.AXIS);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(
                BlockStateProperties.AXIS,
                context.getClickedFace().getAxis()
        );
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(BlockStateProperties.AXIS);
    }
}