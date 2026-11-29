# Config store v6: preserved live-local frame blocker

November 29, 2026. Sixth-cycle workstream 6/15 adds **zero ordinary and zero
adapted identities**. It admits **zero of three** target compiler experiments
and uses **zero of one** final passing subset compilations. No defensible new
source/compiler representation hypothesis was established after reading the
sealed v5 full failure proof and inspecting the installed compiler source.

The exact store owner is
`com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`.
Its saved final v5 result remains MISMATCH on one fact:

```text
method/["IROOOHHROICCHORCICOCRCORHIRROH","()Ljava/util/Set;"]/Code/StackMapTable
```

The original collection is allocated as `LinkedHashSet` at PC 0 and stored in
slot 1 at PC 7; the body calls `Set.add` at PC 39, and PC 48 captures `Set` for
the predicate. Original live-local frames at PCs 18 and 59 retain
`LinkedHashSet`. The saved candidate has `Set` at those frames. No other
canonical store fact differs in the sealed final proof.

The new static check reads actual installed Temurin 17.0.19.10 compiler source.
`Code.java:1328–1331` emits the erased local-symbol type in the frame, while
`LambdaToMethod.java:2054–2061` creates the lambda capture parameter using that
same symbol's erased type. `LambdaToMethod.java:430–433` also preserves the
captured symbol when constructing the invokedynamic argument. Exact ZIP/entry
hashes and line-numbered excerpts are retained in the new candidate evidence.

The previously rejected concrete-local receiver upcast was not retried.
Inferred/intersection/type-variable local representations offer no evidenced
separation of these two erasures under the inspected lowering. A separate alias
needs data movement or control flow absent from the original instructions;
no material alias-elision lowering was established. No unmotivated compiler
version experiment, liveness replay, frame graft, guessed live-type repair,
constant-pool insertion, metadata stripping or weakened oracle was used.
This is a bounded blocker, not a universal Java-source impossibility claim.

The saved v5 evidence is retained byte-identically with all closures: sixteen
selected reports and sixteen safe class ZIPs covering forty-four emitted
stage-class observations, including fifteen failing selected scope observations
and twenty-six non-MATCH class observations. The final full v5 scope remains
2 MATCH / 1 MISMATCH / 0 UNRESOLVED; the accepted dispatcher subset remains old
evidence. Digest checks bind every archived candidate class to its saved report
and every original class to the current JAR, without replaying the oracle.
The four unavailable historical inverse `audit.jsonl` streams remain explicitly
unavailable. All prior failures and limitations are preserved.

The actual 192-entry ordinary union, including manual proof entries, and the
41-entry nonordinary adapted index were checked for deduplication. The store
is absent from both. This workstream leaves that baseline at a 233-identity
union and does not recount dispatcher, anonymous registry, helper, manager or
migration identities. No new source unit, class output, compiler dependency
view or registered manifest is created. The existing dependency-inputs-v5
catalog is pinned; dependency availability is not the blocker here.

Durable evidence is under
[`config-store-v6/`](../../../../decompiled/roundtrip-candidates/config-store-v6/),
including `RESULT.md`, the source representation assessment, exact audit command
receipts, the empty experiment register, full carried failure proof, complete
safe archives, new identity/source-closure reports, tool map, 536-file unchanged
`protected-hashes.json`, and terminal `inventory.json` covering this doc. The
original JAR and strict oracle retain the coordinated expected hashes. No
target class was loaded or executed; no download, stub, Git command, delegation,
old/shared-file edit or background write occurred. Structural saved evidence
does not establish runtime, JVM verification or whole-client parity.
