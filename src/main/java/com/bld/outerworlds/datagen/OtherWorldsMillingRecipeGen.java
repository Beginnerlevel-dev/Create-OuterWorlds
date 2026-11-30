package com.bld.outerworlds.datagen;

import java.util.concurrent.CompletableFuture;

import com.bld.outerworlds.OuterWorlds;
import com.bld.outerworlds.block.ModBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.MillingRecipeGen;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

public class OtherWorldsMillingRecipeGen extends MillingRecipeGen {

	GeneratedRecipe ZINC_INFUSED_MILLRECIPE = create("zinc_infused_wood_millrecipe", b -> b
		.require(ModBlocks.ZINC_INFUSED_WOOD)
		.output(AllItems.ZINC_INGOT)
		.output(Items.SPRUCE_PLANKS)
		.duration(100)
	);


	public OtherWorldsMillingRecipeGen(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries, OuterWorlds.MOD_ID);
	}

}