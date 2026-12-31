package com.example.rubymod;

import java.util.Map;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;

/** Chance for each chest (or chest minecart) to contain one ruby. */
public final class RubyLoot {
	private static final Map<String, Float> CHANCES = Map.ofEntries(
			Map.entry("minecraft:chests/abandoned_mineshaft", 0.06F),
			Map.entry("minecraft:chests/village/village_toolsmith", 0.077F),
			Map.entry("minecraft:chests/village/village_weaponsmith", 0.077F),
			Map.entry("minecraft:chests/pillager_outpost", 0.066F),
			Map.entry("minecraft:chests/simple_dungeon", 0.066F),
			Map.entry("minecraft:chests/stronghold_corridor", 0.066F),
			Map.entry("minecraft:chests/stronghold_crossing", 0.066F),
			Map.entry("minecraft:chests/stronghold_library", 0.066F),
			Map.entry("minecraft:chests/end_city_treasure", 0.066F),
			Map.entry("minecraft:chests/woodland_mansion", 0.066F));

	public static void initialize() {
		LootTableEvents.MODIFY.register((key, table, source, registries) -> {
			Float chance = CHANCES.get(key.identifier().toString());
			if (chance != null && source.isBuiltin()) {
				table.withPool(LootPool.lootPool()
						.when(LootItemRandomChanceCondition.randomChance(chance))
						.add(LootItem.lootTableItem(ModItems.RUBY)));
			}
		});
	}
}
