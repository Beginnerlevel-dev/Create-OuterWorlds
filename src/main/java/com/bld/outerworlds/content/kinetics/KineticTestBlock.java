package com.bld.outerworlds.content.kinetics;

import com.bld.outerworlds.ModBlockEntityTypes;
import com.simibubi.create.content.kinetics.base.RotatedPillarKineticBlock;
import com.simibubi.create.foundation.block.IBE;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class KineticTestBlock extends RotatedPillarKineticBlock implements IBE<KineticTestBlockEntity> {

    public KineticTestBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
        return face.getAxis() == state.getValue(AXIS);
    }

    @Override
    public Axis getRotationAxis(BlockState state) {
        return state.getValue(AXIS);
    }

    @Override
    public Class<KineticTestBlockEntity> getBlockEntityClass() {
        return KineticTestBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends KineticTestBlockEntity> getBlockEntityType() {
        return ModBlockEntityTypes.KINETIC_TEST_BLOCK_ENTITY.get();
    }

}