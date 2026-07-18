package com.waterfy.dungeonsandspawners.item;

import com.waterfy.dungeonsandspawners.DungeonsAndSpawners;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {

	public static void onInitialize() {
	}

	public static <T extends Item> T registerItem(String name, Function<Item.Properties, T> itemFactory, Item.Properties properties) {
		var id = DungeonsAndSpawners.getId(name);
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
		return Registry.register(BuiltInRegistries.ITEM, itemKey, itemFactory.apply(properties.setId(itemKey)));
	}
}
