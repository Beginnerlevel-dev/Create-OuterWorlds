package com.bld.outerworlds;

import com.bld.outerworlds.content.kinetics.KineticTestBlock;
import com.tterrag.registrate.util.entry.BlockEntry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;

public class ModBlocks {
	public static final BlockEntry<Block> ZINC_INFUSED_WOOD = OuterWorlds.REGISTRATE
			.block("zinc_infused_wood", Block::new)
			.properties(properties -> properties
					.strength(4f)
					.requiresCorrectToolForDrops()
					.sound(SoundType.METAL))
			.item()
			.build()
			.register();

	public static final BlockEntry<KineticTestBlock> KINETIC_TEST = OuterWorlds.REGISTRATE
			.block("kinetic_test", KineticTestBlock::new)
			.initialProperties(() -> Blocks.ANDESITE)
			.properties(properties -> properties.noOcclusion())
			.item()
			.build()
			.register();

	public static void register() {
	}
}