# Lifecycle v3: subscription implementation compiles; strict proof unresolved

This cycle compiles **one new core subscription implementation and its controller
contract**, using the real JDK 17.0.19 compiler, Java 21.0.11 helper/verifier launches,
and existing local dependencies. It produces **zero new strict class matches**.
The six v2 contract/helper matches are neither selected nor counted again.

Exactly **three bounded source trials** were run, below the five-trial limit.
All histories, including a failed diagnostic-tool compilation and an interrupted
supplemental facts export, are retained. Those tool failures were repaired without
repeating any source compilation or a completed strict-verifier call.

| Trial | Compilation | Entire emitted set, strict result |
| --- | --- | --- |
| 01: ordinary subscription, inherited source | 1 real error; 0 classfiles | Required native-contract type clashes with its own package |
| 02: separate compiler alias, subscription + controller | Success; 2 classfiles | Raw and inverse-restored: selected=2, matched=0, mismatched=0, unresolved=2 |
| 03: same alias, exact local/control-flow repair | Success; 2 classfiles | Raw and inverse-restored: selected=2, matched=0, mismatched=0, unresolved=2 |

Both verification stages use the **unchanged `RecoveredClassVerifier`**, policy
`resolved-class-structure-v1`. It rejects `RuntimeInvisibleTypeAnnotations`, which
are already present in both original classes. `UNRESOLVED` is a failed fidelity
proof. The ordinary registered manifest remains separate and blocked.

## Exact implementation scope

Let `P` abbreviate
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC`, and let `S` abbreviate
`P/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`. These abbreviations are documentation only.

- **Implementation:** `S/OHICCRROROHOORIOHHOIHIHHIRCOHC.class`. This retains
  enable/disable state transitions, event subscription registration/removal,
  listener and lifecycle callbacks, one-time callbacks, child propagation,
  command registration and all three command callbacks. It has ten original
  fields and 23 original methods; the three synthetic callback names remain a
  bytecode-fidelity blocker.
- **Controller contract:** `P/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class`, including
  its factory and thirteen methods. It is compiled together with the implementation.

No native base-class implementation was compiled. The inherited full-three-source
64-error report and earlier native-contract frame mismatch remain labeled as
inherited evidence. They are not new trials or successes.

## Compiler-only type binding

The native contract `P/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` is also the implementation
package prefix. A lookup exclusion cannot remove that required API. The separate
experiment binds that **one exact type** to
`recovery/lifecycle/compileview/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`.

`tools/LifecycleAlias.java` follows the prior fps-v2 helper's reversible-remapper
approach. It retains the simple class name, maps exact type identities rather than
package prefixes, and leaves string literals, flags and method names unchanged.
Only the exact native-contract import is rebound in each compiler-view source.
The two existing event collision exclusions are lookup-only filters.

The compiler view contains 17,432 real original classes; 453 classes contain mapped
type references. Every view class passes original → alias → inverse normalized
serialization identity. Every generated class is then inverse-mapped with the
same exact type binding and checked for forward identity. There is no generated
method renaming, flag adaptation, frame recomputation, constant-pool grafting,
original code/frame copying or fabricated dependency.

The view JAR is a compiler artifact under `fabric-mod/build`, never a runtime
replacement. `alias-experiment/manifest.json` and `spec.json` describe this separate
experiment. `fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v3.json`
describes the ordinary subscription source and still fails with one collision.

The final `tools/AuditExistingView.java` audit reopens the already-used view and
both already-verified generated sets. It compares original → view → inverse to
an independent no-op serialization, and checks the generated inverse/forward
identity against the same no-op baseline. It passed for all 17,432 view classes
and all four generated classfiles across trials 02–03, writing no classfiles and
repeating no source trial or strict-verifier call. Its receipt is under
`evidence/strong-identity-audit/`. Failed native JVM starts during server restarts
remain in `evidence/setup/`; the successful recovery has its own receipt.

## Exact source repair and measured effect

The candidate begins with the repaired v2 subscription source and an unchanged
v2 controller. Both complete pre-edit sources are frozen under `baselines/v2/`.
The only new implementation edits are:

1. Remove CFR's unused duplicate boolean temporary and declare the state boolean
   at its actual computation. Original javap PCs 18, 26 and 50 store exactly
   three booleans in slots 5, 6 and 7.
2. Spell the child-controller guard as `if (controller != null) { call; }`,
   matching the original `ifnull` branch from PC 147 to the loop backedge at PC 162.

After inverse type restoration, the four-argument lifecycle method's complete
diagnostic instruction fact and `maxLocals=11` now equal the original. No new
diagnostic differences were introduced. Its original frame facts still differ.
The read-only ASM diagnostic counts move **155 → 153** differing subscription
facts; the controller retains two. These are diagnostic counts, not strict matches.

## Remaining blockers

1. **Ordinary compiler binding:** the required same-name type/package collision.
2. **Strict parser:** original subscription has four method type-annotation
   sections; original controller has two. The unchanged verifier fails closed on
   these attributes before it can enumerate all structural differences.
3. **Real annotation dependencies:** the original JAR's bundled `Nullable`
   declaration lacks `TYPE_USE` in its target, and bundled `TestOnly` has `SOURCE`
   retention. javac17 therefore cannot recreate the original type annotations or
   the original controller's binary `TestOnly` annotation from these dependencies.
   Their actual class entries, hashes and full javap output are saved.
4. **Other implementation fidelity:** the diagnostic exporter finds nine frame
   facts, three annotation facts and three instruction facts differing among
   common subscription methods. The instruction facts cover two other control-flow
   methods and command-registration lambda bootstrap handles. Three original
   obfuscated synthetic callbacks also differ from javac's `lambda$...` names;
   their entire missing/added fact sets are saved without name alignment.

No annotation dependency was replaced, and unsupported annotations were not
removed to obtain a different verifier answer. The diagnostic exporter does not
change the strict parser, classfiles or strict decision.

## Durable evidence and reproduction

Paths below are relative to `decompiled/roundtrip-candidates/lifecycle-v3/`:

- `evidence/summary.json`, `probe-summary.json`: exact scope, counts, limits and
  final class SHA-256 values.
- `evidence/setup/`: toolchain versions/executable hashes, hash-pinned real
  dependencies/shared tools, commands, complete original javap and provenance.
- `evidence/source-provenance.json`, `local-repair-proof.json`: full source diffs,
  source/raw/v2/original class hashes and the supporting original method bytecode.
- `evidence/trials/`: command arguments, actual compiler logs, exact source
  snapshots, raw/restored strict reports, inverse-restoration receipts, full
  original/generated verbose disassemblies and unfiltered textual diffs.
- `*-complete-asm-differences.json`: every diagnostic difference value, without
  clipping or a 40-fact cap. This supplement retains code, frames, flags,
  signatures and annotations; it is not an equivalence verifier.
- `evidence/compiler-view.json`, `annotation-blockers.json`: inverse-view audit
  summary and proven annotation declaration blockers.
- `evidence/strong-identity-audit/`: independent no-op inverse audit of the exact
  existing dependency view and previously verified generated classes.
- `evidence/artifact-inventory.json`, `build-artifact-inventory.json`: own outputs
  and hashes, excluding the inventory's self-hash.

The target classpath is only the original JAR and the existing real Guava
33.3.1-jre, fastutil 8.5.15 and Lombok 1.18.30 JARs. Existing hash-pinned ASM 9.8
JARs are used only by the alias/diagnostic tools. `-proc:none`, `-implicit:none`,
empty sourcepaths and explicit source lists apply throughout.

To reproduce all three historical source variants into fresh build/evidence
folders, from the workspace root:

```powershell
& .\decompiled\roundtrip-candidates\lifecycle-v3\reproduce.ps1 -Run fresh-label
```

The script refuses reused output labels. It uses frozen v2 sources for trials
01–02 and the locally repaired v3 source for trial 03. A completed pipeline does
not mean strict fidelity passed; inspect the saved `UNRESOLVED` results.
`py -3 -B ...\finalize.py` validates the original completed cycle.
`py -3 -B ...\finalize.py refresh` only refreshes saved receipts and inventories;
it does not repeat source trials or strict-verifier calls. No target class is loaded or executed, and no
Git, Gradle, network, nested agent, original/prior-candidate edit or shared-tool
change was used.
