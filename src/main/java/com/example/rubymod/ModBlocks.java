package com.example.rubymod;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

/** Ruby ore. Which tool gets drops is set in data/rubymod/loot_table/blocks. */
public final class ModBlocks {
	public static final Block RUBY_ORE = register("ruby_ore", 3.0F, SoundType.STONE);
	public static final Block DEEPSLATE_RUBY_ORE = register("deepslate_ruby_ore", 4.5F, SoundType.DEEPSLATE);
	public static final Block RUBY_BLOCK = register("ruby_block", 5.0F, SoundType.METAL);

	private static Block register(String name, float hardness, SoundType sound) {
		ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, RubyMod.id(name));
		Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey, new Block(BlockBehaviour.Properties.of()
				.strength(hardness, 3.0F).sound(sound).requiresCorrectToolForDrops().setId(blockKey)));

		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, RubyMod.id(name));
		Registry.register(BuiltInRegistries.ITEM, itemKey,
				new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(itemKey)));
		return block;
	}

	private static void generate(String name, GenerationStep.Decoration step) {
		ResourceKey<PlacedFeature> key = ResourceKey.create(Registries.PLACED_FEATURE, RubyMod.id(name));
		BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), step, key);
	}

	public static void initialize() {
		generate("ruby_ore", GenerationStep.Decoration.UNDERGROUND_ORES);
		generate("ruby_surface_cluster", GenerationStep.Decoration.VEGETAL_DECORATION);
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(tab -> {
			tab.accept(RUBY_ORE);
			tab.accept(DEEPSLATE_RUBY_ORE);
			tab.accept(RUBY_BLOCK);
		});
	}
}
