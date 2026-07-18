package com.waterfy.dungeonsandspawners.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Spawner;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class CustomSpawnerItem extends BlockItem {

	private final EntityType<?> entityType;

	public CustomSpawnerItem(Block block, EntityType<?> entityType, Item.Properties properties) {
		super(block, properties.component(DataComponents.BLOCK_ENTITY_DATA, createSpawnerData(entityType)));
		this.entityType = entityType;
	}

	public EntityType<?> getEntityType() {
		return this.entityType;
	}

	@Override
	protected boolean updateCustomBlockEntityTag(BlockPos pos, Level level, @Nullable Player player,
	                                             ItemStack itemStack, BlockState placedState) {
		boolean result = super.updateCustomBlockEntityTag(pos, level, player, itemStack, placedState);
		if (!level.isClientSide()) {
			level.getBlockEntity(pos, BlockEntityTypes.MOB_SPAWNER).ifPresent(be -> {
				if (be instanceof SpawnerBlockEntity spawner) {
					spawner.getSpawner().setEntityId(entityType, level, level.getRandom(), pos);
					spawner.setChanged();
					level.sendBlockUpdated(pos, spawner.getBlockState(), spawner.getBlockState(), Block.UPDATE_ALL);
				}
			});
		}
		return result;
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> consumer, TooltipFlag tooltipFlag) {
		super.appendHoverText(stack, context, tooltipDisplay, consumer, tooltipFlag);
		Spawner.appendHoverText(stack.get(DataComponents.BLOCK_ENTITY_DATA), consumer, "SpawnData");
	}

	private static TypedEntityData<BlockEntityType<?>> createSpawnerData(EntityType<?> entityType) {
		CompoundTag entityTag = new CompoundTag();
		entityTag.putString("id", BuiltInRegistries.ENTITY_TYPE.getKey(entityType).toString());

		CompoundTag spawnDataTag = new CompoundTag();
		spawnDataTag.put("entity", entityTag);

		CompoundTag tag = new CompoundTag();
		tag.put("SpawnData", spawnDataTag);

		return TypedEntityData.of(BlockEntityTypes.MOB_SPAWNER, tag);
	}
}
