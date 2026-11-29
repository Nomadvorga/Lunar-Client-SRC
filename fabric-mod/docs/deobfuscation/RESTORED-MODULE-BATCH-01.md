# Source-derived module batch 01

This batch records the first five non-server modules selected from the
deobfuscator output:

1. `lighting`
2. `crosshair`
3. `chunk-borders`
4. `cooldowns`
5. `hitbox`

The exact Apollo option declarations are represented by
`dev.renderhud.menu.SourceDerivedModuleCatalog`. Defaults, numeric limits,
packed ARGB values, deprecated flags, and the exact hyphenated Apollo node ids
are copied from the readable Apollo declarations rather than inferred from a
generic settings model. The native obfuscated runtime keys visible in
`native-module-traces.csv` remain separate evidence and are not silently
substituted for the Apollo option contract.

The catalog remains the source/evidence contract. The five modules now have
module-local Fabric runtime adapters and settings pages, but their runtime
parity is still tracked separately from this catalog: native traces do not by
themselves prove identical event ordering, bridge behavior, cleanup, or
resource ownership.

Evidence used:

- `docs/generated/native-module-traces.csv`
- `docs/generated/module-options.csv`
- `decompiled/render-complete/readable/com/lunarclient/apollo/mods/impl/ModLighting.java`
- `decompiled/render-complete/readable/com/lunarclient/apollo/mods/impl/ModCrosshair.java`
- `decompiled/render-complete/readable/com/lunarclient/apollo/mods/impl/ModChunkBorders.java`
- `decompiled/render-complete/readable/com/lunarclient/apollo/mods/impl/ModCooldowns.java`
- `decompiled/render-complete/readable/com/lunarclient/apollo/mods/impl/ModHitbox.java`
- native owner traces under `decompiled/render-complete/readable/com/moonsworth/lunar/client/`

Runtime status is now source-backed but still marked as parity-in-progress.
The generic experimental implementation was removed; current adapters use the
decompiled owners' bitmap, geometry, cooldown, debug-state, gamma, and cleanup
contracts. Remaining gaps are documented in
`docs/deobfuscation/REAL-MODULE-FLOWS-BATCH-01.md` and must be closed before
calling the port byte-for-byte or visually identical.
