package com.waterfy.dungeonsandspawners;

import com.waterfy.dungeonsandspawners.block_entities.ModBlockEntities;
import com.waterfy.dungeonsandspawners.blocks.ModBlocks;
import com.waterfy.dungeonsandspawners.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityTypes;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DungeonsAndSpawners implements ModInitializer {

	public static final String MOD_ID = "dungeonsandspawners";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier getId(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		LOGGER.info("Initialising Dungeons And Spawners");
		ModBlocks.onInitialize();
		ModItems.onInitialize();
		ModBlockEntities.onInitialize();

		((FabricBlockEntityType) BlockEntityTypes.MOB_SPAWNER).addValidBlock(ModBlocks.CUSTOM_SPAWNER_BLOCK);
	}
}
