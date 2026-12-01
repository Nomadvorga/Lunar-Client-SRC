# Wave3 Task 03 — core utilities

Status: **RECOVERED_THREE_DISJOINT_OWNERS_STRICT_MATCH**.

Three disjoint utility owners now pass the unchanged current and historical structural verifiers as a combined complete closure. Admission head020 and the retained reservation snapshots show no overlap; the earlier failed attempt and all failed variants remain preserved.

## Selected owners

- **float-array-buffer** — `com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`; closure: `com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`; chosen source variant: `scope-slot-repair`.
- **utility-state-marker** — `com.moonsworth.lunar.client.util.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`; closure: `com/moonsworth/lunar/client/util/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class`; chosen source variant: `cfr-readable`.
- **filename-extension-filter** — `com.moonsworth.lunar.client.util.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`; closure: `com/moonsworth/lunar/client/util/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`; chosen source variant: `cfr-readable`.

## Verification

- The combined output contains exactly three selected classfiles and passes both unchanged strict verifiers: 3/3 MATCH, 0 mismatches, 0 unresolved, 0 missing originals, and 0 verifier errors for each.
- The two newly selected CFR-readable utilities each have readable, raw, and local Vineflower source variants that compile complete closures and pass both verifiers.
- The float-buffer source repair preserves the original array local slot and stack-map structure. It changes source scoping only; no bytecode/classfile transformation was applied.
- Three per-owner source-mutation controls each produce one attributable mismatch in both strict verifiers. A separate exact-closure check rejects a missing owner.
- Earlier enum and float-buffer variants, the first float repair, their strict failures, logs, receipts, and reports remain under `history/attempt01/` or the retained attempt evidence. They are not counted as successful final selections.

## Provenance and boundaries

- Prior-owner dispositions distinguish screening, inventories, namespace/dependency references, and actual selected recovery output. The float-buffer appears in an older source-screening inventory but not that cycle’s accepted six-owner selection. Task41 shortlist entries are historical screening, not prior recovery outputs.
- The filename filter compiles against genuine local Lombok and Commons IO declaration classes; the original target JAR is excluded from every compiler classpath.
- Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Admission head020: 336 ordinary + 346 adapted = 682 identities. No admissions or reservations were changed.
- Structural MATCH is limited to the selected classfiles. It does not establish runtime semantics, source-text identity, JVM-wide verification, or whole-client readiness.

No network or dependency installation, Git operation, target/client/native execution, shared-file write, or delegation occurred. All task-owned outputs and build artifacts are SHA-256 inventoried.
