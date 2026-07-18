package com.waterfy.dungeonsandspawners.datagen;

import com.waterfy.dungeonsandspawners.DungeonsAndSpawners;
import com.waterfy.dungeonsandspawners.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {

	public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider registries) {
		tag(BlockTags.MINEABLE_WITH_PICKAXE)
			.add(ResourceKey.create(Registries.BLOCK, DungeonsAndSpawners.getId(ModBlocks.CUSTOM_SPAWNER_BLOCK_ID)));
	}

}

