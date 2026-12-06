# Fog

[Fog.java](src/main/java/dev/lunarmodules/modules/fog/Fog.java) implements Java 17/JDK-only fog option selection, versioned density/start/end mutations, color sampling and replay time policy. Native classification/event production and final fog composition require an adapter. No pixel parity is claimed.

## Source and evidence

Mapped owner `com/moonsworth/lunar/client/p_62/p_09/p_49/Fog`.
Original owner `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
Authoritative source SHA-256 `8b6124baac1efa89f0493bc493c7a7bf86b55d665e45d74a10bd215c1af01128`.

| Source path | Portable entry | Local evidence |
| --- | --- | --- |
| constructor / `m_14855` | version routing, defaults, option visibility | [source](reference/client_p_62_p_09_p_49_Fog.java.txt), [original javap](reference/client_p_62_p_09_p_49_Fog.javap.txt) |
| `m_16783` | `onColor` | same source/javap; three separate channel samples |
| `m_16784` | `onLegacyParameter` | same plus [event setter](reference/client_p_67_p_10_p_87_p_10_C_04551-C_04556.javap.txt) |
| `m_16785` | `onDistances` | combined event fields, no native write here |
| `m_16786/87/88` | density/color/gate selection | four density types, three color types, optional fog-off only for density |
| `m_16789/90` | `startDistance/endDistance` | source float math and version gates |
| `C_02748.m_12771–74`, color enum | `ColorSettings`, shared `ChromaColor` | [color helper source](reference/client_p_54_C_02748.java.txt), [javap](reference/client_p_54_C_02748.javap.txt) |
| `C_04834.m_26247` / `Rewind.m_19063` | `ColorContext.sourceNanoseconds` | [time helper](reference/client_util_C_04834.java.txt), [replay](reference/client_p_62_p_09_p_86_p_23_Rewind.java.txt) |

[Mapping](reference/mapping-extract.tiny), [ledger](reference/ledger-extract.tsv), [source/binary hashes](reference/hashes.json), [inventory/JAR provenance](reference/provenance.json) and [native scan](reference/native-boundary-scan.json) are local and survive source archiving. `kind=class` hashes the original bytes, not the javap text. Copies named after inner classes contain the enclosing `.java` source; their `.javap.txt` files identify the actual inner class.

The cubic helper is proved by the original initializer at bytecode offsets 120–127: [C_04787.javap](reference/client_util_C_04787.javap.txt) constructs original `$4` and stores `RIIHIHOIOIRIIOCIRIHRROHRRCIHIC`, mapped `f_15896`. [Original `$4` javap](reference/client_util_C_04787-4.javap.txt) has `4*x*x*x` / `Math.pow` branches. The decompiler's anonymous source numbering differs. The retained `$12` disassembly is a rejected step-function probe, not the curve used by this implementation. `m_26101` interpolates between its second and third arguments, ignoring the first/fourth; it does not clamp the input.

## Options and exact behavior

ID `FOG`, disabled by default; inherited replay-recordable default true. `waterFogDensity` defaults 1 in 0–1.8; `renderDistanceFogDensity`, `atmosphericFogDensity`, `dimensionFogDensity` default 1 in 0–1.95. Float setters do not round. The three `*FogColorToggle` options default false. Packed colors: render distance 12638463, atmospheric/dimension 12636415. Alpha is retained even though the fog event uses RGB only. Chroma defaults false, speed 40 in 1–100, type `wave` (also `shift`).

Use numeric `MC_VERSION` ordinals directly. No release labels are inferred. Water density is always visible; render-distance density/color UI is visible through ordinal 29; atmospheric/dimension UI starts at 30. These UI gates do not disable runtime handling of a supplied type.

Density changes require density unequal to 1 and external `isFogOff` not true (missing provider permits editing). Unsupported types LAVA, POWDER_SNOW, BLINDNESS, DARKNESS and BOSS use density 1. Color changes do not use the fog-off gate; WATER has no color override.

Through ordinal 25, handle scalar parameter events. DENSITY is changed only through ordinal 7, to `original*(setting*2f)`. START/END dispatch the recovered scalar curve. The event's helper writes the native value first and then cancels, leaving its original final value field intact. Native failure must propagate before cancellation. Ordinals 8–25 leave DENSITY untouched. Starting at 26, mutate only combined event start/end fields, leaving its source distance and flag intact.

Through ordinal 29, START is `setting==0 ? (original==0 ? 50 : original*5) : (original==0 ? .1f : original)*max(2-setting,.01f)`. Starting at 30, interpolate factor `.001f + (1f-.001f)*cubic(setting)`, then return `.1f` if original equals zero, otherwise `original*factor`. Cubic is `x<.5 ? 4f*x*x*x : (float)(1-Math.pow(-2f*x+2f,3)/2)`. It extrapolates above setting 1. END for every version is `setting==0 ? original*5 : original*max(2-setting,.01f)`. Operand order and float/double casts are retained.

Color event double position is cast to float first. Red, green and blue each sample packed color separately, thus each may read a different native timestamp. Width and height are native scaled integers: the sum uses integer addition before float conversion (`iadd; i2f` in helper javap). WAVE uses `(scaledWidth+scaledHeight-position)` and double arithmetic after the source float speed normalization; SHIFT uses source float time arithmetic. Outside playback, use monotonic nanoseconds. During replay, use `bridge$getSystemTime()*1000000L` with long multiplication; paused replay freezes through that supplied game clock. A static color needs no clock or dimensions. Animated color requires both, with explicit failure if absent.

Configuration is an options subtree expressed as JDK maps, with source keys and default omission. A color object with no `value` retains its current base color but loads defaults for missing chroma children. A missing parent resets only base color, preserving children; a legacy scalar changes only the base. Full `Settings.reset()` deliberately traverses the complete option subtree. Persistent color option objects survive loads/resets. Malformed/out-of-range typed input fails explicitly rather than reproducing JSON codec logging; surrounding module config migrations, Apollo and replay option serialization are shared integration work.

## Adapter and precise native boundary

Keep one `Fog` with the original ordinal. Apply effective enablement and the inherited priority-100 subscription decision via `setEnabled` / `setEventDeliveryAllowed`. Deliver `C_04551.C_04553` on all versions; deliver `C_04556` through 25 or `C_04554` from 26. There is no module HUD/preview/F3 branch.

Required `LegacyFogState` maps directly to [C_00471](reference/p_23_p_45_p_20_C_00471.java.txt): `m_01632(float)` fog density, `m_01636(float)` start, `m_01637(float)` end, acquired by `C_00652.m_01881()`. Their version implementations are absent. The static scan found two extending interfaces (`C_00472`, `C_00473`), not concrete renderer implementations; their local source/javap evidence and scan include the distinction. The native service is required only on a branch that actually writes. No OpenGL default or guessed shader uniform is substituted.

The remaining native inputs are fog type classification, initial fog parameters/colors, external `C_00643.isFogOff`, scaled dimensions and the replay/game clock. Native event producers and final Minecraft color/distance composition are outside this module. [C_02893](reference/client_p_61_p_67_p_10_p_66_C_02893.java.txt) observes scalar/combined fog type for Turbo rendering; it is a consumer, not the missing event producer or a density formula. Source implementation is limited to the exact recovered module handlers and helper arithmetic. No matrices, mesh, framebuffer or texture passes occur here. The source intentionally leaves scalar overrides installed and cancels the corresponding original write; adding an immediate push/pop or reset would undo the effect. There is no invented per-frame state restoration. Disabled handlers perform no mutations.

## Assets and verification

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) lists only original `fog-20x20.png` / `fog-52x52.png` inherited module-menu icons with SHA-256. No fog world assets/shader resources or shared code changes are requested. Shared `ChromaColor` and `HudColor` are the only non-module Java dependencies, both JDK-only (`java.awt.Color` requires `java.desktop`).

[FogTest](src/test/java/dev/lunarmodules/modules/fog/FogTest.java) checks original source hash, actual cubic initializer/class evidence, defaults/config child retention, six boundary ordinals, every fog type/parameter, disabled/fog-off/subscription gates, setter-before-cancellation/failure, exact curves, three independent channel samples, WAVE/SHIFT precision and replay clocks. These are deterministic command/state/operand tests, not visual comparison. [verification/receipt.json](verification/receipt.json) records actual build and extracted-source checks outside `build/`.

Use the selected-three build command in [FOV README](../fov/README.md) with JDK 17.0.19.10 and private output `modules/fov/build/verification`. The test's working directory is this module; only its local `reference/` is read. Extracted-source testing does not need the original JAR or research checkout. Generated JAR/build paths are historical plain text in receipts and are excluded from source delivery.
