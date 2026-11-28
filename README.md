# PREVY Client — Minecraft Java 1.21.11

Mobile-friendly Fabric client GUI inspired by the supplied PREVY reference.

## Included
- PREVY dark/cyan click GUI with Combat, Anchor, Crystal, Visual, Player and Settings tabs.
- Right Shift opens/closes the menu.
- Clickable practice toggles and Aurora/Galaxy/Black preset selector.
- Anchor/Crystal practice references, counters/HUD options and compact layout controls.
- Touch input works through launchers that translate screen taps to mouse clicks (including PojavLauncher).

## Safety / scope
This build is a client-side practice and display interface. It does not automate attacks, target other players, place/detonate anchors or crystals, or alter server-authoritative game state. The switches are local UI preferences/placeholders for the named practice/display tools; they are not implemented as cheats.

## Build
Requires JDK 21 and internet access for Gradle to download Fabric/Minecraft dependencies.

```bash
gradle build
```

The remapped mod jar will be in `build/libs/`.

## Install
1. Install Fabric Loader for Minecraft 1.21.11.
2. Put the built `prevy-client-1.0.0.jar` in `.minecraft/mods` (or the PojavLauncher instance's `mods` folder).
3. Launch the Fabric 1.21.11 profile.
4. Press **Right Shift** to open/close PREVY.

Fabric API is declared as a dependency and must be present in the mods folder.
