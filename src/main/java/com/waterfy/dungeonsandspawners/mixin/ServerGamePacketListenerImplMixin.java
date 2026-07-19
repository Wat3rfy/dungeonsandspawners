package com.waterfy.dungeonsandspawners.mixin;

import com.waterfy.dungeonsandspawners.blocks.CustomSpawnerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public class ServerGamePacketListenerImplMixin {

	@Inject(method = "addBlockDataToItem", at = @At("RETURN"))
	private static void stripSpawnerTimers(BlockState blockState, ServerLevel level, BlockPos pos, ItemStack itemStack, CallbackInfo ci) {
		if (blockState.getBlock() instanceof CustomSpawnerBlock) {
			TypedEntityData<BlockEntityType<?>> data = itemStack.get(DataComponents.BLOCK_ENTITY_DATA);
			if (data != null) {
				CompoundTag tag = data.getUnsafe().copy();
				tag.remove("Delay");
				tag.remove("MinSpawnDelay");
				tag.remove("MaxSpawnDelay");
				tag.remove("SpawnCount");
				tag.remove("MaxNearbyEntities");
				tag.remove("RequiredPlayerRange");
				tag.remove("SpawnRange");
				itemStack.set(DataComponents.BLOCK_ENTITY_DATA, TypedEntityData.of(data.type(), tag));
			}
		}
	}
}
