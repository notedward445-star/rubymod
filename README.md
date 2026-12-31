# Ruby Tier (Fabric, Minecraft 26.3)

## Build
1. Install JDK 25.
2. In this folder run `./gradlew build` (Windows: `gradlew.bat build`).
3. Copy `build/libs/rubymod-1.0.0.jar` (not the -sources jar) into your `mods` folder, along with Fabric API for 26.3.

Test in a dev client with `./gradlew runClient`.

## Crafting
Rubies: mine ruby ore with a golden pickaxe (y=12 and up, most common near 12; rare clusters on the surface).
Tools and armor use the normal vanilla shapes with rubies (and sticks).

## Balance
Edit `src/main/java/com/example/rubymod/RubyMaterials.java`.
