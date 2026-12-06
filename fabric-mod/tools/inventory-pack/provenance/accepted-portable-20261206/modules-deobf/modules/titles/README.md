# Titles

Java 17 entry point: `dev.lunarmodules.modules.titles.TitlesModule`.
Original ID `TITLES`; enabled by default. This directory contains the module,
the reusable title painter, standalone tests, source evidence and original-JAR
disassemblies. There are no game or third-party dependencies.

The main original owner is
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HIICRROROOHOHROORCHHCIIRRCIORC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`,
mapped to `com/moonsworth/lunar/client/p_62/p_09/p_37/Titles`.
The main unit, its renderer/interceptor helpers, and the Apollo consumer are
`VERIFIED` in the supplied ledger; the exact original helper/nested owners are
in [refs/owners.tsv](refs/owners.tsv), with ledger allowances in
[refs/ledger.tsv](refs/ledger.tsv). Input JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Evidence, using mapped method names | Recovered behavior |
| --- | --- |
| [Titles](refs/Titles.java.txt), fields and constructor, `m_16477`, `m_14963` | Default-enabled module; exact nine option defaults; red `BED DESTROYED!`, white `You will no longer respawn!`; editor preview times 0/30/0 ticks; preview rebuilt on enabling and four text/color changes. |
| `Titles.C_03195.m_15191`, `m_15193` | Font presence, preview switch, non-null GUI title, positive runtime timer, replay title visibility. Editor timer is exactly 30. |
| `Titles.C_03195.m_16491` | Width is max(title width × 4, subtitle width × 2), height 72; both lines affect measurement even when disabled. Measurement happens after painting. Existing nonzero width changes move left/right anchors by half the width difference when `keepTitleCentered` is enabled. |
| [C_03194.m_16476](refs/C_03194.java.txt) and [original bytecode](refs/C_03194.javap.txt) | Durations divided by 50 milliseconds and truncated to int ticks; exact float fade arithmetic, alpha clamping, strict alpha > 8; subtitle first at scale 2 and y=7; title at scale 4 and y=-8.75; GUI scale animation multiplies both. Original cutoff is `if_icmple` at bytecode offset 165. |
| [C_03193](refs/C_03193.java.txt), `C_03194.m_16475` | HashSet of color interceptors, first non-null result; mask to RGB; nonwhite override strips formatting and component styling. Legacy and modern font branches remain distinct. |
| [C_01933.m_08756/m_08889/m_08890](refs/C_01933.java.txt) | Typed GUI display service forwards title/subtitle, supplied times, scale, interpolation scale/rate; explicit clear/reset; clear-on-server-switch defaults false. No new packet format is defined. |

`Settings` preserves all native option names/defaults. Placement defaults to
x=0, y=0, middle center; scale defaults 1 with original allowed range 0.5–1.5.
The host supplies common mover coordinates and applies the effective scale from
`effectiveScale(guiScale)` outside `render`; `resetPlacement` restores the
default offsets and horizontal anchor. Frame width/height are the **previous**
measurement, matching the source's paint-then-measure order.

`GuiState` retains the observed GUI title, remaining timer and animated scale.
`GuiService` owns the concrete game's tick progression, title-part merging,
clear behavior and interpolation. `synchronize`, `display`, `resetTitle`, and
`onServerSwitch` update the retained snapshot. `paintTitle` exposes the helper
independently of the Titles enabled setting, as required by HypixelBedwars;
`replacesVanillaTitle` preserves the Titles-or-Bedwars suppression condition.

The rendering interface emits real matrix operations and component draws.
Adapters can retain an entire Adventure component behind `Component`; its
`plainText` must use the game's component-content/translation service. The host
must implement both `DrawPath` branches with their respective font APIs. The
modern predicate is the original external version method
`X_00011.OIHOHIIHIRICCOIIHICHCHRRHRCIRR`; its enum definition is listed as external
and is absent from the original JAR. It is an explicit host input, not an
inferred numeric threshold. `ReplayVisibility` implements
`C_03684.m_19684`: `!uiRendering || titles != hideEnabled` while replay is active.

Fidelity boundaries: concrete GUI timer advancement, partial-title merge rules
and interpolation equations are outside the available client JAR. Static
classfile scanning found only the bridge declaration for `bridge$interpolateTitle`,
and no concrete implementation for `bridge$displayTitle`; see
[producer-consumer references](refs/producer-consumer-references.tsv). They are
required services, not simulated with guessed times. Font rasterization,
translated component extraction, global HUD visibility and anchor rounding
remain host responsibilities. Arbitrary source setting mutation must call
`refreshPreview` after changing a preview text/color. GPU visual parity has not
been tested.

Run `pwsh -File ./verify.ps1` to compile with `javac --release 17`, run
`TitlesModuleTest`, and package `build/titles.jar`. Fixtures cover duration
truncation, zero durations/NaN casts, exact alpha 8/9 cutoff, fade phases,
editor/replay gates, both font paths, interceptors, centering, animation and
GUI reset/service forwarding. Only the new portable classes execute.

Verification on 2026-12-04: **54 module checks passed**. The coordinator's
offline builder also compiled the three modules together with shared API/core/render
at `--release 17` and passed all **5 suites, 0 failures**, including SharedHudTest.
The immutable run report is
`build/integrated/runs/20261204-182619-765909ed/result.json`;
its combined JAR SHA-256 is
`590c529fd6b9ba137ffbd05b3be1a3c0778d5afac452217bb9541cfb511f39bf`.
The separate original-checkout artifact is `build/titles.jar`.
