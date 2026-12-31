package com.example.rubymod;

import java.util.Map;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;

/** All the balance numbers live here. */
public final class RubyMaterials {
	public static final TagKey<Item> REPAIRS = TagKey.create(Registries.ITEM, RubyMod.id("repairs_ruby"));
	public static final TagKey<Block> INCORRECT = TagKey.create(Registries.BLOCK, RubyMod.id("incorrect_for_ruby_tool"));
	public static final ResourceKey<EquipmentAsset> ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, RubyMod.id("ruby"));

	public static final ToolMaterial TOOL = new ToolMaterial(
			INCORRECT,
			1800,  // durability (diamond 1561, netherite 2031)
			11.0F, // mining speed (diamond 8, netherite 9)
			5.0F,  // attack bonus (diamond 3, netherite 4)
			18,    // enchantability
			REPAIRS);

	public static final int ARMOR_DURABILITY = 35; // diamond 33, netherite 37

	public static final ArmorMaterial ARMOR = new ArmorMaterial(
			ARMOR_DURABILITY,
			Map.of(ArmorType.HELMET, 4, ArmorType.CHESTPLATE, 9,
					ArmorType.LEGGINGS, 7, ArmorType.BOOTS, 4),
			18,
			SoundEvents.ARMOR_EQUIP_NETHERITE,
			4.0F,  // toughness (netherite 3)
			0.15F, // knockback resistance (netherite 0.1)
			REPAIRS,
			ASSET);
}
