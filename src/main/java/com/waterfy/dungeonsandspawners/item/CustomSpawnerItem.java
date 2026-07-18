package com.waterfy.dungeonsandspawners.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.Spawner;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class CustomSpawnerItem extends BlockItem {

	public CustomSpawnerItem(Block block, Item.Properties properties) {
		super(block, properties);
	}

	@Override
	protected boolean updateCustomBlockEntityTag(BlockPos pos, Level level, @Nullable Player player,
	                                             ItemStack itemStack, BlockState placedState) {
		if (!level.isClientSide()) {
			TypedEntityData<BlockEntityType<?>> data = itemStack.get(DataComponents.BLOCK_ENTITY_DATA);
			if (data != null) {
				level.getBlockEntity(pos, BlockEntityTypes.MOB_SPAWNER).ifPresent(be -> {
					if (be instanceof SpawnerBlockEntity spawner) {
						data.getUnsafe().read("SpawnData", SpawnData.CODEC).ifPresent(sd -> {
							EntityType<?> type = sd.getEntityToSpawn().read("id", Identifier.CODEC)
								.flatMap(BuiltInRegistries.ENTITY_TYPE::getOptional)
								.orElse(null);
							if (type != null) {
								spawner.getSpawner().setEntityId(type, level, level.getRandom(), pos);
								spawner.setChanged();
								level.sendBlockUpdated(pos, spawner.getBlockState(), spawner.getBlockState(), Block.UPDATE_ALL);
							}
						});
					}
				});
				return true;
			}
		}
		return false;
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> consumer, TooltipFlag tooltipFlag) {
		super.appendHoverText(stack, context, tooltipDisplay, consumer, tooltipFlag);
		TypedEntityData<BlockEntityType<?>> data = stack.get(DataComponents.BLOCK_ENTITY_DATA);
		if (data != null) {
			Spawner.appendHoverText(data, consumer, "SpawnData");
		}
	}

	@Override
	public boolean shouldPrintOpWarning(ItemStack stack, @Nullable Player player) {
		return false;
	}
}
