package com.bld.outerworlds.datagen;

import java.util.concurrent.CompletableFuture;

import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.bld.outerworlds.OuterWorlds;
import com.bld.outerworlds.block.ModBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;


public class OtherWorldsMixingRecipeGen extends MixingRecipeGen {

	GeneratedRecipe ZINC_INFUSED_WOOD_MAKING = create("zinc_infused_wood_making", b -> b
		.require(AllItems.ZINC_INGOT)
		.require(ItemTags.PLANKS)
		.output(ModBlocks.ZINC_INFUSED_WOOD)
		.requiresHeat(HeatCondition.HEATED)
	);

	// GeneratedRecipe BRASS_MOLD_RECIPE = create("brass_mold_recipe", b -> b
	// 		.require(AllItems.BRASS_INGOT)
	// 		.require(Items.QUARTZ)
	// 		.output("brass_mold_info_here")
	// 		.requiresHeat(HeatCondition.HEATED)
	// 	);

	// GeneratedRecipe IMPURE_SLURRY_RECIPE = create("impure_slurry_recipe", b -> b
	// 		.require(Items.QUARTZ)
	// 		.require(Items.LAPIS_LAZULI)
	// 		.require(Items.SAND)
	// 		.require(Items.REDSTONE)
	// 		.output(ModFluids.IMPURE_SLURRY,1000)
	// 		.requiresHeat(HeatCondition.SUPERHEATED)
	// );


	public OtherWorldsMixingRecipeGen(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries, OuterWorlds.MOD_ID);
	}

}