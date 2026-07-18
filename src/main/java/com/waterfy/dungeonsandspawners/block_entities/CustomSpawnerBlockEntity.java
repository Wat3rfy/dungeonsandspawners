package com.waterfy.dungeonsandspawners.block_entities;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class CustomSpawnerBlockEntity extends SpawnerBlockEntity {

	public CustomSpawnerBlockEntity(final BlockPos worldPosition, final BlockState blockState) {
		super(worldPosition, blockState);
	}
}
