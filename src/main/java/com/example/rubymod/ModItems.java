package com.example.rubymod;

import static com.example.rubymod.RubyMaterials.ARMOR;
import static com.example.rubymod.RubyMaterials.ARMOR_DURABILITY;
import static com.example.rubymod.RubyMaterials.TOOL;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;

public final class ModItems {
	public static final Item RUBY = register("ruby", new Item.Properties().fireResistant());
	public static final Item RUBY_SWORD = register("ruby_sword",
			new Item.Properties().sword(TOOL, 3.0F, -2.4F).fireResistant());
	public static final Item RUBY_PICKAXE = register("ruby_pickaxe",
			new Item.Properties().pickaxe(TOOL, 1.0F, -2.8F).fireResistant());
	public static final Item RUBY_AXE = register("ruby_axe",
			new Item.Properties().axe(TOOL, 5.0F, -3.0F).fireResistant());
	public static final Item RUBY_SHOVEL = register("ruby_shovel",
			new Item.Properties().shovel(TOOL, 1.5F, -3.0F).fireResistant());
	public static final Item RUBY_HOE = register("ruby_hoe",
			new Item.Properties().hoe(TOOL, -5.0F, 0.0F).fireResistant());
	public static final Item RUBY_SPEAR = register("ruby_spear",
			new Item.Properties().spear(TOOL, 1.15F, 1.2F, 0.4F, 2.5F, 9.0F, 5.5F, 5.1F, 8.75F, 4.6F).fireResistant());
	public static final Item RUBY_HELMET = armor("ruby_helmet", ArmorType.HELMET);
	public static final Item RUBY_CHESTPLATE = armor("ruby_chestplate", ArmorType.CHESTPLATE);
	public static final Item RUBY_LEGGINGS = armor("ruby_leggings", ArmorType.LEGGINGS);
	public static final Item RUBY_BOOTS = armor("ruby_boots", ArmorType.BOOTS);

	private static Item armor(String name, ArmorType type) {
		return register(name, new Item.Properties()
				.humanoidArmor(ARMOR, type)
				.durability(type.getDurability(ARMOR_DURABILITY))
				.fireResistant());
	}

	private static Item register(String name, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, RubyMod.id(name));
		return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
	}

	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
				.register(tab -> tab.accept(RUBY));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(tab -> {
			tab.accept(RUBY_SWORD);
			tab.accept(RUBY_PICKAXE);
			tab.accept(RUBY_AXE);
			tab.accept(RUBY_SHOVEL);
			tab.accept(RUBY_HOE);
			tab.accept(RUBY_SPEAR);
		});
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(tab -> {
			tab.accept(RUBY_SWORD);
			tab.accept(RUBY_SPEAR);
			tab.accept(RUBY_AXE);
			tab.accept(RUBY_HELMET);
			tab.accept(RUBY_CHESTPLATE);
			tab.accept(RUBY_LEGGINGS);
			tab.accept(RUBY_BOOTS);
		});
	}
}
