package com.waterfy.dungeonsandspawners.block_entities;

import com.waterfy.dungeonsandspawners.DungeonsAndSpawners;
import com.waterfy.dungeonsandspawners.blocks.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.*;

import java.util.Set;

import static com.waterfy.dungeonsandspawners.DungeonsAndSpawners.LOGGER;

public class ModBlockEntities {


    public static void onInitialize(){
    }

    public static final BlockEntityType<CustomSpawnerBlockEntity> CUSTOM_MOB_SPAWNER = register("custom_mob_spawner", CustomSpawnerBlockEntity::new, ModBlocks.CUSTOM_SPAWNER_BLOCK);

    private static <T extends BlockEntity> BlockEntityType<T> register(String name, BlockEntityType.BlockEntitySupplier<? extends T> factory, Block... validBlocks) {
        Identifier id = DungeonsAndSpawners.getId(name);
        ResourceKey<BlockEntityType<?>> betKey = ResourceKey.create(Registries.BLOCK_ENTITY_TYPE, id);
        if (validBlocks.length == 0) {
            LOGGER.warn("Block entity type {} requires at least one valid block to be defined!", id);
        }
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, betKey, new BlockEntityType<>(factory, Set.of(validBlocks)));

    }



}
