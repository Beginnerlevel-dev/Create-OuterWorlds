package com.bld.outerworlds.item;

import java.util.function.Supplier;

import com.bld.outerworlds.OuterWorlds;
import com.bld.outerworlds.block.ModBlocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeModeTabs {
	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
		DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OuterWorlds.MOD_ID);

	public static final Supplier<CreativeModeTab> MAIN_OUTERWORLDS_TAB = CREATIVE_MODE_TAB.register("main_outerworlds_tab",
		() -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.ZINC_INFUSED_WOOD))
								.title(Component.translatable("creativetab.outerworlds.maintab"))
								.displayItems((ItemDisplayParameters, output) -> {
									output.accept(ModBlocks.ZINC_INFUSED_WOOD);
								}).build());

	public static void register(IEventBus eventBus) {
		CREATIVE_MODE_TAB.register(eventBus);
	}

}