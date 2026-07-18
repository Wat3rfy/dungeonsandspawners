package com.waterfy.dungeonsandspawners.datagen;

import com.waterfy.dungeonsandspawners.blocks.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;

public class ModModelProvider extends FabricModelProvider {

	public ModModelProvider(FabricPackOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockModelGenerators generators) {
		generators.createNonTemplateModelBlock(ModBlocks.CUSTOM_SPAWNER_BLOCK, Blocks.SPAWNER);
		generators.registerSimpleItemModel(ModBlocks.CUSTOM_SPAWNER_BLOCK,
			Identifier.fromNamespaceAndPath("minecraft", "block/spawner"));
	}

	@Override
	public void generateItemModels(ItemModelGenerators generators) {
	}
}
