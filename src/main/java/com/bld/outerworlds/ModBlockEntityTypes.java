package com.bld.outerworlds;

import com.bld.outerworlds.content.kinetics.KineticTestBlockEntity;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

public class ModBlockEntityTypes {

    public static final BlockEntityEntry<KineticTestBlockEntity> KINETIC_TEST_BLOCK_ENTITY = OuterWorlds.REGISTRATE
            .blockEntity("kinetic_test_block_entity", KineticTestBlockEntity::new)
            .validBlock(ModBlocks.KINETIC_TEST)
            .register();

    public static void register() {
    }
}
