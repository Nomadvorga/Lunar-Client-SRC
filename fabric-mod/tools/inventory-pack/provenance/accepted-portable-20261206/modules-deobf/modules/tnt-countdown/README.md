# TNT Countdown

Java 17 entry point: `dev.lunarmodules.modules.tntcountdown.TntCountdownModule`.
Original ID `TNT_COUNTDOWN`; disabled by default. This is an entity-lifetime
tracker plus an actual world-label painter, rather than an ordinary string HUD.

The main original owner is
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RHOOIOOIORIIOOICHOOIICOHORIIHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`,
mapped to `com/moonsworth/lunar/client/p_62/p_09/p_82/TntCountdown`.
The module, label data/renderer and Apollo consumer are `VERIFIED`; exact owners
and allowances are retained in [refs/owners.tsv](refs/owners.tsv) and
[refs/ledger.tsv](refs/ledger.tsv). Source evidence is copied unchanged into
`refs/*.java.txt`; original-JAR `javap -p -c` output includes the nested enum.
JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Evidence, using mapped names | Recovered behavior |
| --- | --- |
| [TntCountdown](refs/TntCountdown.java.txt), fields/constructor | Prefix `""`, textShadow false, staticCountdownColor false, background true, color -16711936, prefixColor -1, adjustFuseTime 0 in [-80,80], adjustForBedwars `hypixelOnly`; default fuse 80. |
| `m_18056`, `m_18058`, `cleanup`, `m_14963` | Local-player spawn and C_04403 reset tracking/default fuse; every TNT spawn overwrites both maximum and remaining fuse, then assigns a fresh label UUID. Tick retains only fuse > 0, entity not removed, fuse <= max(1, maximumFuse + adjustment). Disable cleans up. Adjustment survives cleanup. |
| `m_18059`, `m_18060`, `m_18061`; [C_01947](refs/C_01947.java.txt) | Default fuse clamps at 1; UUID/numeric-ID overrides set both fuse fields without clamping and stop at the first tracked match. Apollo chooses UUID at MC_VERSION >= 5, numeric entity ID below 5. |
| `m_18062` | Bedwars subtraction is exactly 30 ticks only at MC_VERSION == 1 and with case-sensitive server text containing `Bed Wars`; `never`, `hypixelOnly`, `always` branches preserved. Display input clamps to 1e-4. Label position uses current entity position with y+0.5. |
| `m_18063` | Seconds=(fuse-partialTick)/20, DecimalFormat `0.00`; actual spawn/tick labels use partialTick=0. The adjustment changes the maximum/gradient denominator and validity test, not displayed seconds. RGB red/green channels truncate and mask exactly; static/prefix color services receive the fuse coordinate. |
| [C_04301](refs/C_04301.java.txt), [ServerHolograms.m_24260/61/62](refs/ServerHolograms.java.txt) | Labels are depth tested, not visible through walls; shadow/background switches retained; background pass precedes text pass globally. Camera-relative y receives another +1, optional external-version -0.5; yaw/pitch billboard rotations; scale=(-s,-s,s), s=0.016666668×1.6. Background half-width truncates to int and expands by 1, y=-1..8, z=.05, black alpha .25; text centers with full fractional half-width. Color resets after each pass. No distance cull. |

`TntEntity` is a required live bridge. Retain a separate object for each entity
lifetime; a recycled numeric entity ID must not update the old entity object's
snapshot. The module stores object references and fresh label IDs just like the
original, so expired/removed instances can coexist with a new reused ID until
the next tick removes the old instance. The original's first-match numeric
override remains ambiguous if multiple still-tracked lifetimes share an ID;
the HashMap behavior is preserved. Snapshots are advanced by the game: the
module must not also decrement their fuse. `labels()` returns the module's
current published labels; they can be inserted into a shared hologram registry
by a host adapter if needed. Rendering those labels directly is implemented.

`Environment` carries the established server/version data. `Colors` supplies
the native animated/chroma option result at the exact source coordinate;
`SOLID_COLORS` implements the original default non-chroma branch. Deterministic
locale and label-ID suppliers support tests. The no-arg constructor uses the
process format locale and random UUIDs, as the original formatter/labels do.

Fidelity boundaries: the external version enum is absent from the JAR.
`Camera.requiresLegacyNormal` represents the negation of its
`RCHHCIHHOROIOOHICOCCHCOROCRIOC` predicate; `shiftLabelDownHalf` represents equality
to `X_00011.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH`. These are required adapter decisions,
not guessed numeric versions. The host owns depth-pass activation, GL state,
font/component drawing, entity tick advancement and server detection. The
static reference scan found event consumers/definition but no producer for
C_04546 in the client JAR; no packet inference is substituted. See
[producer-consumer references](refs/producer-consumer-references.tsv).
Live client/GPU visual parity has not been exercised.

Run `pwsh -File ./verify.ps1` to compile with Java 17, run
`TntCountdownModuleTest`, and package `build/tnt-countdown.jar`. Tests exercise
spawn writes/order, fuse bounds, all Bedwars modes/version/text gates,
gradient/static color calls, UUID/numeric overrides, entity removal and ID
reuse, cleanup, locale formatting and actual world matrix/background/text
operations. Only portable test code executes.

Verification on 2026-12-04: **53 module checks passed**; separate artifact
`build/tnt-countdown.jar` in the original checkout. The coordinator offline
build also passed all **5 suites, 0 failures** with these three modules and the
shared renderer. Its report is
`../titles/build/integrated/runs/20261204-182619-765909ed/result.json`.
