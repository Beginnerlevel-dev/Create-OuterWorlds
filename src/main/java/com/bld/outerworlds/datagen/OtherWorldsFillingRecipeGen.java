package com.bld.outerworlds.datagen;

import java.util.concurrent.CompletableFuture;

import com.bld.outerworlds.OuterWorlds;
// import com.bld.outerworlds.item.ModItems;
import com.simibubi.create.api.data.recipe.FillingRecipeGen;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;

public class OtherWorldsFillingRecipeGen extends FillingRecipeGen {

	// GeneratedRecipe INCOMPLETE_CRYSTAL_RECIPE = create("incomplete_crystal_recipe", b -> b
	// 	.require(ModFluids.IMPURE_SLURRY,1000)
	// 	.require(ModItems.BRASS_MOLD)
	// 	.output(ModItems.INCOMPLETE_CRYSTAL)
	// );


	public OtherWorldsFillingRecipeGen(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries, OuterWorlds.MOD_ID);
	}

}