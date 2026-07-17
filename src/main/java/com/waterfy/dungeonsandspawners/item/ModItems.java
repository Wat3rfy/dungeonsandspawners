package com.waterfy.dungeonsandspawners.item;

import com.waterfy.dungeonsandspawners.DungeonsAndSpawners;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModItems {


    public static void onInitialize(){    }


    public static <T extends Item> T registerItem(String name, Function<Item.Properties,T> itemFactory, Item.Properties properties){
        var id = DungeonsAndSpawners.getId(name);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(BuiltInRegistries.ITEM, itemKey, itemFactory.apply(properties.setId(itemKey)));
    }

    public static final Item ZOMBIE_SPAWNER = registerSpawner("zombie_spawner", EntityTypes.ZOMBIE);

    public static CustomSpawnerItem registerSpawner(String name, EntityType entityType){

        Identifier id = DungeonsAndSpawners.getId(name);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        return  Registry.register(BuiltInRegistries.ITEM, id, new CustomSpawnerItem(new Item.Properties().setId(itemKey), entityType));
    }

}
