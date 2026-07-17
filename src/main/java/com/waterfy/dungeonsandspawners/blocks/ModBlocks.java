package com.waterfy.dungeonsandspawners.blocks;

import com.waterfy.dungeonsandspawners.DungeonsAndSpawners;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public class ModBlocks {

    public static void onInitialize(){
    }

    public static final CustomSpawnerBlock CUSTOM_SPAWNER_BLOCK = registerBlock("spawner", CustomSpawnerBlock::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .requiresCorrectToolForDrops()
            .strength(5.0F)
            .sound(SoundType.SPAWNER)
            .noOcclusion());



    public static <T extends Block> T registerBlockWithItem(String name, Function<BlockBehaviour.Properties, T> factory, BlockBehaviour.Properties properties){

        Identifier id = DungeonsAndSpawners.getId(name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        T newBlock = Registry.register(BuiltInRegistries.BLOCK, blockKey, factory.apply(properties.setId(blockKey)));

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        BlockItem blockItem = new BlockItem(newBlock, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
        Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);

        return newBlock;
    }

    public static <T extends Block> T registerBlock(
            String name,
            Function<BlockBehaviour.Properties, T> factory,
            BlockBehaviour.Properties properties
    ){
        Identifier id = DungeonsAndSpawners.getId(name);
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);

        return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties.setId(key)));
    }
}
