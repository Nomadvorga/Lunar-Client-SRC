# Original floor and Pack consumer authority

Static original-source audit for the expanded module integration, 2026-12-06. No production changes, Gradle/game execution, original class loading, fresh disassembly or archive rescan. [ORIGINAL-AUTHORITY.json](ORIGINAL-AUTHORITY.json) records the fresh recovered-source scan, exact matching paths/lines/hashes and the pinned existing source/disassembly/mapping records. Reproduce with `node fabric-mod/docs/deobfuscated-modules/authority/audit-original-authority.cjs` from the repository root.

## Floor bridge: known target intent, unknown deployed body

The captured [C_00733 source](../../../../modules-deobf/modules/inventory-mod/evidence/source/com/moonsworth/lunar/p_23/p_70/C_00733.java) declares `m_02092(float):float` at line 27. Its body throws `C_00209`; the saved original disassembly likewise constructs the exception and executes `athrow`. The mapping binds it to `CRHICOOOCRHRIIHHOHHCRHICHIHROC(F)F`.

The owner annotations name legacy `net/minecraft/util/MathHelper`, version-5 `net/minecraft/util/math/MathHelper` and version-6 `net/minecraft/util/Mth`. The method annotation names legacy `floor_float` and version-5 `floor(F)I`. The float-return bridge descriptor and integer-return target annotation must both be preserved. The annotation establishes intended target selection, not the deployed transformation/return conversion, exact algorithm or extreme-input behavior.

Concrete original consumers found by the fresh recovered-source scan are:

| Mapped source and method | Observed operation | Scope |
| --- | --- | --- |
| `C_03888.m_22398`, line 337 | `(int)m_02092((float)stackSize / selectedSlotSet.size())`, then add existing slot count | Inventory drag helper mode zero |
| `C_03109.m_15587`, line 13 | Convert heading to 256 atlas positions, call float floor bridge, cast to int and mask `& 0xFF` | Direction HUD compass UV selection |
| `C_03100.m_15591`, line 194 | `angle - m_02092(angle / 360.0F) * 360.0F`, with `360 -> 0` guard | Direction HUD angle normalization |
| `C_00733.m_02098`, line 68 | `value - m_02092(value)` | Shared fractional helper |

The complete external paths and hashes for these rows are retained in the JSON. The fresh search includes the bridge declaration itself as a fifth source line; that declaration is not a consumer.

Portable `SearchDrag` exposes a float-returning injectable `Floor` interface. Its compatibility implementation uses a Java float-to-int cast, a signed comparison and `integer - 1`; source presence or synthetic tests do not certify equivalence at NaN/infinities, integer saturation/overflow or transformed-version boundaries. The qualified Inventory declaration leaves this authority unknown, which remains correct. A target game's floor implementation may be connected under an explicit adapter contract; it does not establish original parity by itself. This is also relevant to Direction HUD, not only Inventory. Arbitrary helper presence does not prove item-drag widget reachability from the ordinary Search text overlay.

## Pack owner and actual consumer

The captured original [PackOrganizer source](../../../../modules-deobf/modules/pack-organizer/evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_52/PackOrganizer.java) establishes these narrow policies:

* The owner constructs with `super(true)` and `showIncompatible` default `true`.
* ID is `PACK_ORGANIZER`.
* The settings builder adds that Boolean and applies minimum-version ordinal `1` through `m_26566(1)`. That operand is not layout spacing.
* `m_16532()` returns false; the bounded port identifies this as no-rewind policy.
* `getShowIncompatible()` returns the setting object. The original owner contains no resource-pack compositor, available/selected filtering or list-order algorithm.

The native registry `C_02860` declares `f_07109`, constructs `new PackOrganizer()` and exposes it via `m_13256()`. The fresh whole recovered-Java source query found only those two native classes and the Apollo `ModPackOrganizer` schema plus `Mods` list. It found no recovered-Java caller of `getShowIncompatible()` or `m_13256()`. This reproduces the useful direct-source negative result, with exact search coverage and hit hashes in the JSON.

The existing `native-consumers.json` inspected 17,432 original class entries for direct constant-pool field/method references whose symbolic owner is PackOrganizer. It records registry construction and the owner's field. This audit reads that historical report; it does not claim to rerun its bytecode scan. Its scope explicitly excludes reflection, superclass/interface dispatch, Ichor, native/version resources and game consumers. The generic UI call sites in `remaining-consumers.json` establish settings screen construction/feature handling, not a pack-list implementation.

Consequently the actual original resource-pack/version consumer remains unresolved. It is not proven absent in all deployments and is not proven exclusively native. The accepted fixed-graph Pack source policy and this unresolved consumer are compatible findings. `renderNativePackScreen()` still fails explicitly in the portable module.

## Current Fabric integration interpretation

Concurrent worker source at `fabric-mod/src/client/java/dev/renderhud/inventorypack/pack/VanillaPackOrganizerAdapter.java` states its intended new behavior explicitly: hide incompatible **available** packs when effective Pack enablement is true and `showIncompatible` is false. Its `PackScreenMixin` limits interception by resource-pack-manager identity, changes the available-list stream argument and leaves the selected list/order with vanilla. These are useful target-host integration decisions; original Pack policy authority does not prove this exact filter or list behavior.

This report has not compiled or exercised those concurrent files. Their captured paths/hashes are listed separately from legacy runtimes in SOURCE-CATALOG.json. Their author should retain the existing “New Fabric integration policy” attribution, and real-client evidence should distinguish observed Minecraft behavior from original equivalence.

The catalog's `VERIFIED` original unit statuses, passing portable suites, method bindings and screenshots remain separate evidence types. None closes these body/consumer authority limits.
