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

## 2026-12-30: mining time, height rules, advancements
- Ruby ore hardness 280: about 35 s with an unenchanted golden pickaxe (speed 12). Efficiency/Haste make it faster.
- Removed deepslate ruby ore. Ore now only at y=12 to 44, densest near 12 (biased_to_bottom); surface clusters also need y>=12.
- Added advancements in data/rubymod/advancement/: Red Emerald? (tab root), Mine Like a King, Red Skin.
- To check in game: mining time and that the three advancements pop.

## 2026-12-30: faster mining, ruby pickaxe, chest loot
- Ore hardness 120: 15 s with a golden pickaxe. RubyOreBlock makes the ruby pickaxe take 7.5 s; it now gets drops too.
- RubyLoot.java adds one ruby by chance: mineshaft 6%, toolsmith and weaponsmith 7.7%, outpost, dungeon, stronghold (3 tables), end city, mansion 6.6%.
- Smoke test now checks chest odds (3000 rolls each) and drops.
- Fixed the chest test (server prints 'Count:'); the loot code itself was correct.

## 2026-12-30: bonus ruby
- Ruby ore has a second loot pool: 25% chance of one extra ruby per ore mined (golden or ruby pickaxe, not with Silk Touch), on top of Fortune.

## 2026-12-30: ruby burns
- Removed fire resistance from the ruby gem, tools and armor.

## 2026-12-30: half as much ruby ore
- Veins per chunk 5 -> uniform 2 to 3 (average 2.5). Surface clusters 1 in 40 -> 1 in 80 chunks. Chest loot unchanged.

## 2026-12-30: bigger veins, mesa bonus
- Vein size 4 -> 8, same veins per chunk.
- Badlands get a second copy of the vein and surface cluster features (double chance). Clusters can now sit on terracotta and red sand.
