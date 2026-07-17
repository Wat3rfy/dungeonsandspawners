package com.waterfy.dungeonsandspawners.item;

import com.waterfy.dungeonsandspawners.block_entities.ModBlockEntities;
import com.waterfy.dungeonsandspawners.blocks.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class CustomSpawnerItem extends BlockItem {

    private EntityType<?> entityType;

    public CustomSpawnerItem(Properties properties, EntityType<?> entityType) {
        this.entityType = entityType;
        super(ModBlocks.CUSTOM_SPAWNER_BLOCK, properties);
    }

    public EntityType<?> getEntityType() {
        return this.entityType;
    }


    // Transfers NBT data or data components from the ItemStack to the BlockEntity
    @Override
    protected boolean updateCustomBlockEntityTag(BlockPos pos, Level level, @Nullable Player player, ItemStack itemStack, BlockState placedState) {
        boolean result = super.updateCustomBlockEntityTag(pos, level, player, itemStack, placedState); // Call the super

        // Get blockEntity at position of type SpawnerBlockEntity, we can grab its Spawner object to give it the correct entity
        if (!level.isClientSide()) {
            level.getBlockEntity(pos, ModBlockEntities.CUSTOM_MOB_SPAWNER).ifPresent(spawner -> {
                spawner.getSpawner().setEntityId(entityType, level, level.getRandom(), pos);
                spawner.setChanged(); // Marks the blockEntity for saving, the next line updates the clients
                level.sendBlockUpdated(pos, spawner.getBlockState(), spawner.getBlockState(), Block.UPDATE_ALL);
            });
        }

        return result;


    }
}
