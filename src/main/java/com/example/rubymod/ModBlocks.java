package com.example.rubymod;

import java.util.function.Function;
import java.util.function.Predicate;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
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
	public static final Block RUBY_ORE = register("ruby_ore", 120.0F, SoundType.STONE, RubyOreBlock::new);
	public static final Block RUBY_BLOCK = register("ruby_block", 5.0F, SoundType.METAL, Block::new);

	private static Block register(String name, float hardness, SoundType sound,
			Function<BlockBehaviour.Properties, Block> factory) {
		ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, RubyMod.id(name));
		Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey, factory.apply(BlockBehaviour.Properties.of()
				.strength(hardness, 3.0F).sound(sound).requiresCorrectToolForDrops().setId(blockKey)));

		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, RubyMod.id(name));
		Registry.register(BuiltInRegistries.ITEM, itemKey,
				new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(itemKey)));
		return block;
	}

	private static void generate(String name, GenerationStep.Decoration step) {
		add(name, BiomeSelectors.foundInOverworld(), step);
		// A second roll in badlands (mesa) biomes doubles the chance there.
		add(name + "_badlands", BiomeSelectors.tag(BiomeTags.IS_BADLANDS), step);
	}

	private static void add(String name, Predicate<BiomeSelectionContext> biomes, GenerationStep.Decoration step) {
		ResourceKey<PlacedFeature> key = ResourceKey.create(Registries.PLACED_FEATURE, RubyMod.id(name));
		BiomeModifications.addFeature(biomes, step, key);
	}

	public static void initialize() {
		generate("ruby_ore", GenerationStep.Decoration.UNDERGROUND_ORES);
		generate("ruby_surface_cluster", GenerationStep.Decoration.VEGETAL_DECORATION);
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(tab -> {
			tab.accept(RUBY_ORE);
			tab.accept(RUBY_BLOCK);
		});
	}
}
