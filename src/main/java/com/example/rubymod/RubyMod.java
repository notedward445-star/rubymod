package com.example.rubymod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class RubyMod implements ModInitializer {
	public static final String MOD_ID = "rubymod";

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModItems.initialize();
		ModBlocks.initialize();
		RubyLoot.initialize();
	}
}
