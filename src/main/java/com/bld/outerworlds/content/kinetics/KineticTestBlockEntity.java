package com.bld.outerworlds.content.kinetics;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class KineticTestBlockEntity extends KineticBlockEntity {

    public static final float STRESS_IMPACT = 8.0f;

    public KineticTestBlockEntity(BlockEntityType<?> typeIn, BlockPos pos, BlockState state) {
        super(typeIn, pos, state);
    }
}
