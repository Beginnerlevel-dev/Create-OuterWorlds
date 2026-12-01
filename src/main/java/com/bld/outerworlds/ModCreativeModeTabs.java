package com.bld.outerworlds;

import com.tterrag.registrate.util.entry.RegistryEntry;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
	public static final RegistryEntry<CreativeModeTab, CreativeModeTab> MAIN_OUTERWORLDS_TAB = 
		OuterWorlds.REGISTRATE.defaultCreativeTab("main_outerworlds_tab", builder -> 
		builder
		.title(Component.translatable("creativetab.outerworlds.maintab"))
		.icon(() -> new ItemStack(ModBlocks.ZINC_INFUSED_WOOD.get()))
		.build()
	).register();

	public static void register() {
	}

}