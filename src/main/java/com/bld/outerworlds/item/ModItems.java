package com.bld.outerworlds.item;

import com.bld.outerworlds.OuterWorlds;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OuterWorlds.MOD_ID);

	/*public static final DeferredItem<Item> ZINC_INFUSED_WOOD = ITEMS.register("zinc_infused_wood",
			() -> new Item(new Item.Properties()));*/



	public static void register(IEventBus eventBus){
		ITEMS.register(eventBus);
	}
}