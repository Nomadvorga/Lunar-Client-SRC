# F3 Display deobfuscation batch 01

The F3 owner is the readable class identified by the exact Apollo id
`F3_DISPLAY` in `docs/generated/native-module-traces.json`. Its factory creates
six children in this order:

1. `game_info` — `TOP_LEFT`, `(0, 0)`
2. `player_info` — `TOP_LEFT`, `(0, 36)`
3. `world_info` — `TOP_LEFT`, `(0, 117)`
4. `system_specs` — `TOP_RIGHT`, `(0, 0)`
5. `target_info` — `TOP_RIGHT`, `(0, 81)`
6. `pie_chart` — `BOTTOM_RIGHT`, `(-67.5)`, scale `0.5`

These values are already represented by `F3DisplayChild` and
`F3DisplayState.defaults()`.

The Minecraft 1.21.4 debug visibility method is Yarn
`DebugScreenOverlay.showDebugScreen()` (`method_53536`), not
`shouldShowDebugHud()`. The previous reflection name made the local F3 Display
permanently invisible. `MinecraftHudModuleRenderer` now uses the confirmed name.

The runtime provider now supplies source-compatible live data for the available
Minecraft values: version/FPS, player position/block/facing, dimension/day/
render distance, memory/CPU/OS, and the current block/entity target. The pie
chart remains omitted because its original profiler provider has not been
recovered; no synthetic chart is added.
