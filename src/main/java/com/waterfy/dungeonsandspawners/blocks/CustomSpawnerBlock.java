package com.waterfy.dungeonsandspawners.blocks;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.waterfy.dungeonsandspawners.block_entities.CustomSpawnerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.util.ProblemReporter;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.TagValueOutput;
import org.jspecify.annotations.Nullable;

public class CustomSpawnerBlock extends SpawnerBlock {

	@SuppressWarnings("unchecked")
	private static final MapCodec<SpawnerBlock> CODEC = (MapCodec<SpawnerBlock>) (Object) simpleCodec(CustomSpawnerBlock::new);

	@Override
	public MapCodec<SpawnerBlock> codec() {
		return CODEC;
	}

	public CustomSpawnerBlock(final BlockBehaviour.Properties properties) {
		super(properties);
	}

	@Override
	public BlockEntity newBlockEntity(final BlockPos pos, final BlockState state) {
		return new CustomSpawnerBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(final Level level, final BlockState state, final BlockEntityType<T> type) {
		return createTickerHelper(type, BlockEntityTypes.MOB_SPAWNER,
			level.isClientSide() ? SpawnerBlockEntity::clientTick : SpawnerBlockEntity::serverTick);
	}

	@Override
	public void playerDestroy(final Level level, final Player player, final BlockPos pos, final BlockState state,
	                          final @Nullable BlockEntity blockEntity, final ItemStack tool) {
		if (level instanceof ServerLevel serverLevel && blockEntity instanceof SpawnerBlockEntity spawnerBE
				&& hasSilkTouch(level, tool)) {
			try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(
					() -> "dungeonsandspawners:custom_spawner", LogUtils.getLogger())) {
				TagValueOutput output = TagValueOutput.createWithContext(reporter, serverLevel.registryAccess());
				spawnerBE.saveCustomOnly(output);
				spawnerBE.removeComponentsFromTag(output);

				ItemStack drop = new ItemStack(this);
				BlockItem.setBlockEntityData(drop, spawnerBE.getType(), output);
				drop.applyComponents(spawnerBE.collectComponents());

				Block.popResource(level, pos, drop);
			}
			state.spawnAfterBreak(serverLevel, pos, ItemStack.EMPTY, true);
			player.awardStat(Stats.BLOCK_MINED.get(this));
			player.causeFoodExhaustion(0.005F);
			return;
		}
		super.playerDestroy(level, player, pos, state, blockEntity, tool);
	}

	@Override
	protected void spawnAfterBreak(final BlockState state, final ServerLevel level, final BlockPos pos, final ItemStack tool, final boolean dropExperience) {
		super.spawnAfterBreak(state, level, pos, tool, dropExperience);
	}

	private static boolean hasSilkTouch(final Level level, final ItemStack tool) {
		HolderGetter<Enchantment> getter = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
		Holder<Enchantment> silkTouch = getter.getOrThrow(Enchantments.SILK_TOUCH);
		return EnchantmentHelper.getItemEnchantmentLevel(silkTouch, tool) > 0;
	}
}
