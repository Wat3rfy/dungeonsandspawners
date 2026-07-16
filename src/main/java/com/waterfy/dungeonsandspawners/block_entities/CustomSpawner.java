package com.waterfy.dungeonsandspawners.block_entities;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CustomSpawner extends BlockEntity {


    public CustomSpawner(BlockPos worldPosition, BlockState blockState) {
        super(CUSTOM_SPAWNER_BE_TYPE, worldPosition, blockState);
    }


}
