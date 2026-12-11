# Mana Gadgets

Source code of Mana Gadgets, a Minecraft mod by Oculifelis.

The mod is on CurseForge: https://www.curseforge.com/projects/1803149

Issues and bug reports go on the Issues tab of this repository.

See LICENSE and CREDITS for the licence and for third-party credits.

## Supported versions

Forge 1.20.1 uses official Botania. On NeoForge 1.21.1, install Building Gadgets 2 and either Botania Revived or the upstream Botania 457 snapshot. Mana Gadgets automatically uses the installed mana API and altar recipes.

## Building and testing

Place Building Gadgets 2, Botania, Curios and Patchouli in `libs/<minecraft-version>/`. For NeoForge, put the upstream 457 snapshot and its Patchouli jar there. Put the Botania Revived 3.0.3 jar and its required Patchouli 93 jar in `libs/1.21.1/revived/`. The two Botania jars supply separate compile-time APIs. Only one is loaded at runtime.

```
./gradlew -PmcTarget=1.20.1 build runGameTestServer
./gradlew -PmcTarget=1.21.1 build runGameTestServer
./gradlew -PmcTarget=1.21.1 -PbotaniaRuntime=snapshot runGameTestServer
```
