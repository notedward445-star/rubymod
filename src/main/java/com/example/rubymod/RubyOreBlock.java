package com.example.rubymod;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** Unenchanted: 15 s with a golden pickaxe (speed 12), 7.5 s with a ruby pickaxe (speed 11, boosted here). */
public class RubyOreBlock extends Block {
	public RubyOreBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected float getDestroyProgress(BlockState state, Player player, BlockGetter level, BlockPos pos) {
		float progress = super.getDestroyProgress(state, player, level, pos);
		return player.getMainHandItem().is(ModItems.RUBY_PICKAXE) ? progress * 24.0F / 11.0F : progress;
	}
}
