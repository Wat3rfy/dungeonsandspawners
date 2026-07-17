package com.waterfy.dungeonsandspawners.blocks;

import com.mojang.serialization.MapCodec;
import com.waterfy.dungeonsandspawners.block_entities.CustomSpawnerBlockEntity;
import com.waterfy.dungeonsandspawners.block_entities.ModBlockEntities;
import com.waterfy.dungeonsandspawners.item.CustomSpawnerItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CustomSpawnerBlock extends BaseEntityBlock {

    public static final MapCodec<SpawnerBlock> CODEC = simpleCodec(SpawnerBlock::new);

    @Override
    public MapCodec<SpawnerBlock> codec() {
        return CODEC;
    }


    public CustomSpawnerBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(final BlockPos worldPosition, final BlockState blockState) {
        return new CustomSpawnerBlockEntity(worldPosition, blockState);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(final Level level, final BlockState blockState, final BlockEntityType<T> type) {
        return createTickerHelper(type, ModBlockEntities.CUSTOM_MOB_SPAWNER, level.isClientSide() ? CustomSpawnerBlockEntity::clientTick : CustomSpawnerBlockEntity::serverTick);
    }


    private @Nullable Item getSpawnerItemFor(EntityType<?> entityType) {
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof CustomSpawnerItem spawnerItem && spawnerItem.getEntityType() == entityType) {
                return spawnerItem;
            }
        }
        return null;
    }



}
