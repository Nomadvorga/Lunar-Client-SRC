# Native GUI recovery from the original client

This directory contains original and mapped Vineflower source, exact JVM identities, class/source hashes, dependency edges and bytecode listings for the translucent MODS browser, native SETTINGS, waypoint integration, controls and RightShift HUD movement screen. It is evidence for the Fabric 1.21.4 / Java 21 port. Recovered classes are kept outside the production source sets.

The authoritative input is `lunar-original.jar`, SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

The export covers 290 class entries, including inner classes, with 88 explicit readable owner aliases. All 3,652 method instruction traces match between the original stream after applying the declared remapping and the serialized mapped classes. The exporter validates every requested member alias against its original owner, name and JVM descriptor. Full counts and tool versions are in [PROVENANCE.tsv](PROVENANCE.tsv).

Read these first:

- [SOURCE-TO-PORT.md](SOURCE-TO-PORT.md): entry route, geometry, lifecycle, settings hierarchy, waypoint boundary and current port gaps.
- [CONTROLS.md](CONTROLS.md): option factory → widget map and interaction requirements.
- [VALIDATION.md](VALIDATION.md): reproduction, hash verification, source limitations and runtime checks for the integration owner.

The original route is **RightShift → HUD movement screen → center MODS button below the animated logo → native browser**. The browser's SETTINGS tab selects a native `GeneralSettingsPanel`. Its WAYPOINTS tab opens the web driver route `/navigator`; a native waypoint page is a deliberate port adaptation. The unrelated main-menu bridge action named SETTINGS is outside that proven browser route.

| Evidence | Meaning |
| --- | --- |
| [source/original](source/original) | Vineflower output from byte-for-byte selected original classes. |
| [source/mapped/recovered/nativegui](source/mapped/recovered/nativegui) | Source from mapped class bytes; readable owner and selected member names. Other recovered dependencies retain their original packages. |
| [CLASS-MAPPING.tsv](CLASS-MAPPING.tsv) | Exact original internal name → readable internal name. |
| [CLASS-MANIFEST.tsv](CLASS-MANIFEST.tsv) | Every selected original entry, SHA-256 and byte length, plus its mapped entry and hash. |
| [MEMBER-INVENTORY.tsv](MEMBER-INVENTORY.tsv) | Every selected field/method with original owner, name, descriptor, mapped name and access flags. Unmapped members retain their original name. |
| [DEPENDENCY-EDGES.tsv](DEPENDENCY-EDGES.tsv) | Original inheritance, invoke, field, type and lambda/bootstrap-handle edges. It is a static dependency graph, with external targets retained. |
| [INSTRUCTION-TRACES.tsv](INSTRUCTION-TRACES.tsv) | Per-method normalized instruction digest and original/mapped comparison. |
| [SOURCE-HASHES.tsv](SOURCE-HASHES.tsv) | Hashes of the actual generated source files. |
| [ARTIFACT-HASHES.tsv](ARTIFACT-HASHES.tsv) | Tool inputs, decompiler, selected JARs, logs and original/mapped `javap` listings. |
| [bytecode/original](bytecode/original) / [bytecode/mapped](bytecode/mapped) | `javap -p -s -c -constants` for every explicitly mapped owner, named by readable owner for navigation. |
| [VERIFICATION.txt](VERIFICATION.txt) | Result of the scoped evidence verifier. |

Useful source entry points are [ControlsSettings](source/mapped/recovered/nativegui/settings/ControlsSettings.java), [HudMovementScreen](source/mapped/recovered/nativegui/editor/HudMovementScreen.java), [AnimatedLunarLogo](source/mapped/recovered/nativegui/editor/AnimatedLunarLogo.java), [ModBrowserScreen](source/mapped/recovered/nativegui/shell/ModBrowserScreen.java), [ModBrowserShell](source/mapped/recovered/nativegui/shell/ModBrowserShell.java), [GeneralSettingsPanel](source/mapped/recovered/nativegui/settings/GeneralSettingsPanel.java), [Option](source/mapped/recovered/nativegui/options/Option.java) and [DriverRoutes](source/mapped/recovered/nativegui/waypoints/DriverRoutes.java).

Names are descriptive recovery aliases, not claimed original developer names. Method bodies are decompiler output; none have been manually replaced. This is a selected source recovery with external dependencies, not a compilable reconstruction of the complete client. See the static verification boundary and runtime coverage limits in [VALIDATION.md](VALIDATION.md).

The source recovery itself was confined to this directory and
[tools/native-gui-recovery](../../../../tools/native-gui-recovery). Production
integration and its build/runtime evidence are described in
[SOURCE-TO-PORT.md](SOURCE-TO-PORT.md) and [VALIDATION.md](VALIDATION.md).
