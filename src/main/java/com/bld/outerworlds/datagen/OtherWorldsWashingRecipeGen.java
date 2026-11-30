package com.bld.outerworlds.datagen;

import java.util.concurrent.CompletableFuture;

import com.bld.outerworlds.OuterWorlds;
// import com.bld.outerworlds.item.ModItems;
import com.simibubi.create.api.data.recipe.WashingRecipeGen;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;

public class OtherWorldsWashingRecipeGen extends WashingRecipeGen {

	// GeneratedRecipe IMPURE_CRYSTAL_RECIPE = create("impure_cystal_recipe", b -> b
	// 	.require(ModItems.INCOMPLETE_CRYSTAL)
	// 	.output(ModItems.IMPURE_CRYSTAL)
	// );


	public OtherWorldsWashingRecipeGen(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries, OuterWorlds.MOD_ID);
	}

}