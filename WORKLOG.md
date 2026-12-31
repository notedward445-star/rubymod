# Work log
Read this first when picking the project back up. Add an entry after every change.

## Project
Ruby Tier mod, Minecraft 26.3, Fabric, Java 25. GitHub Actions builds it and uploads the jar as "Artifacts".
- Items and stats: `src/main/java/com/example/rubymod/ModItems.java`, `RubyMaterials.java`
- Ore blocks: `ModBlocks.java`; generation: `data/rubymod/worldgen/`; drops: `data/rubymod/loot_table/blocks/`
- Optional old-style textures: `resourcepack/` (zip the folder's contents to use it)
- Server test: `tools/smoke_test.py`
- Vanilla data formats were checked against github.com/misode/mcmeta, branch `26.3-data-json`
- Never write access tokens into this repo.

## 2026-12-30: first version
- Added ruby item, sword, pickaxe, axe, shovel, hoe, spear and four armor pieces, with textures and recipes.
- Pushed to GitHub; build passed.

## 2026-12-30: ore and texture pack
- Added ruby ore and deepslate ruby ore. Veins: size 4, 5 tries per chunk, triangular from y=-20 to 44 (peak 12).
- Added surface clusters: 1 in 40 chunks.
- Only a golden pickaxe gets drops (Silk Touch and Fortune work). No XP.
- Removed the crafting recipe for the ruby item, so ore is the only source.
- Added the optional programmer-art resource pack (original pixels, not Mojang's textures).
- Added the server smoke test to the build workflow.
- Still to do: check textures and surface clusters by eye in game.
- Combined the smoke test messages (GitHub shows only ten per step).
- Test passed: 63 ore blocks in 8 chunks; golden pickaxe dropped 1 ruby; iron, diamond, netherite and ruby pickaxes dropped nothing.

## 2026-12-30: owner's textures
- Replaced default textures with the owner's Ruby_Items.zip and pack textures with programmerartruby.zip.
- Not in those zips, so derived: deepslate ore, both spear textures, baby armor.
- Added Block of Ruby (9 rubies, reversible; any pickaxe).
