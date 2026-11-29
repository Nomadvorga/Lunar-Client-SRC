# Config v5: dispatcher recovery and one store frame barrier

November 29, 2026. Workstream 5 continues the sealed config-v4 residuals with
three new compiler experiments and the one permitted preregistered final source
subset. The dispatcher and its unavoidable anonymous registry form a complete
**2 MATCH / 0 MISMATCH / 0 UNRESOLVED** adapted source closure. Deduplication
against the frozen 155 ordinary and 23 non-overlapping adapted identities yields
**one new adapted identity and zero new ordinary identities**. The registry was
already accepted and is not counted again.

The full two-source/three-class scope remains a failure: its last experiment is
**2 MATCH / 1 MISMATCH / 0 UNRESOLVED**, with no missing originals or oracle
errors. The store retains one exact StackMapTable fact. All failed scopes and
their full anonymous/nested output sets remain in the evidence; the final
passing source subset does not erase them.

## Exact selected identities

New adapted MATCH:

```text
com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class
```

Original class SHA-256:
`5e26cd1673a3c77bc70fa331b6c938f7eeb69a9ca350467e9b90c4b3969e33ab`.
Final source-derived adapted class SHA-256:
`71e8782231359e33c982065ef8bed73ab3c18645ebcd1272d59dde16d4175dd0`.

Already accepted, retained and strictly compared throughout:

```text
com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$1.class
```

Its original/candidate hashes are
`75cd5a63251c95bc063f8ca54b11e5da4cef78bccf5e440a2fcabb5e4294c946` /
`b1737379e4b73c5ee64615cb8462b0cc77892f0b02bdd8535074931402d1652b`.

Final full-scope MISMATCH:

```text
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class
```

Its original/candidate hashes are
`193054a7bb18796c92baf6ddff5c374282162789144741af46151057525600c3` /
`dad7497d551bca338740248f941715d6fdbbd85b752d8fd8483073053d436074`.

No manager, migration helper or annotation-blocked context source is selected or
compiled. Their real binary dependencies are used from the original input/view;
dependency use is not a recovered-source claim.

## Experiments and exact outcomes

All target compiler invocations use installed actual Temurin javac 17.0.19,
UTF-8, `-proc:none -implicit:none -g:none --release 17`, an empty sourcepath and
explicit sources. Tooling and the unchanged strict oracle use actual Java
21.0.11. The source-experiment allowance is exactly exhausted at three; the
fourth invocation is the explicitly permitted final passing closure, registered
before its compiler command. No fifth invocation occurs.

| Invocation | Material change / selected sources | Raw emitted strict result | Final adapted strict result | Final uncapped dispatcher / store differences |
| --- | --- | --- | --- | --- |
| Trial 01 | Set capture, split assignment/null test, List aggregation, positive predicate guard; store + dispatcher | 1 MATCH / 2 MISMATCH | 1 MATCH / 2 MISMATCH | 19 / 1 |
| Trial 02 | Same source, explicit `-XDdeduplicateLambdas=false`; complete audited lookup view only | 1 MATCH / 2 MISMATCH | 1 MATCH / 2 MISMATCH | 1 / 1 |
| Trial 03 | Concrete ArrayList local, interface receiver upcast; same option and two sources | 1 MATCH / 2 MISMATCH | 2 MATCH / 1 MISMATCH | 0 / 1 |
| Registered final subset | Unchanged trial-03 dispatcher source only; retains both emitted classes | 1 MATCH / 1 MISMATCH | **2 MATCH / 0 failures** | 0 / excluded with failure retained |

All listed stages have zero UNRESOLVED, missing entries and oracle errors.
The target compiler exits are all 0. Trial-01 coordinator exits 1 because its
raw strict scope fails. Strict raw/restored/named comparisons exit 1 throughout;
the full-scope final comparisons also exit 1. The final two-class adapted strict
comparison exits **0**. Each candidate-versus-candidate pruning preservation
comparison exits 1 because frame facts change; its independent assertion passes
because only StackMapTable facts differ and all emitted classes are present.
Exact per-invocation receipts are in `evidence/commands/` and
`evidence/experiment-register.json`.

## Bytecode-justified source repair

The store's original collection allocates `LinkedHashSet`, invokes `Set.add`,
and captures a `Set` in its predicate. V4's concrete local type changed both
invocation and capture. The Set-typed V5 local restores the exact invocation,
synthetic helper descriptor/body, bootstrap and, with the existing exact typed
name restoration, original helper name. All 21 old v4 store differing keys are
resolved, but the declaration introduces one live reference frame-type fact.

For the dispatcher, the original recursive alternatives code uses
`astore 4; aload 4` after migration lookup, invokes `List.addAll` despite an
`ArrayList` allocation/frame type, and uses a positive predicate guard before its
return. V5 splits the source assignment from its null test and restores that
positive guard. The first two experiments' List declaration fixes the invocation
but loses the concrete frame type. Trial 03 instead keeps the ArrayList local
and upcasts only the receiver, `((List<String>) arrayList).addAll(...)`. Javac
emits the exact interface call without an extra `checkcast`, retaining concrete
ArrayList frames. All 26 old dispatcher differing facts and all new residual
facts resolve in the complete class.

The dispatcher originally has two separate private static synthetic
`(String)boolean` constant-true predicate implementations. The installed JDK17
source archive confirms that `LambdaToMethod` defaults to merging identical
lambdas with `-g:none`, and reads the explicit `deduplicateLambdas` option. Trial
02 preserves both source lambdas through `-XDdeduplicateLambdas=false`; no helper
body/count is fabricated by a transformer. This turns the rejected one-to-many
name correspondence into two independent exact-descriptor/access name rules.

`source-justification.md`, complete source patches, carried original disassembly,
full original/candidate canonical facts, and the pinned installed compiler-source
excerpts retain the precise byte offsets, instruction sequences and reasoning.

## Explicit adapted chain and dependencies

The unchanged `CompilationNamespaceView.java` aliases five original
type/package/builder/factory identities for compiler lookup. Its complete view
retains all 17,432 original class entries and audits every forward/inverse
canonical identity, with no access changes. The first experiment uses the
unchanged `OriginalRoundtrip.java`/`OriginalSourceCompiler.java` path with exact
lookup exclusions. The later direct javac invocations use the complete audited
view instead of adding the original JAR as a fallback. This permits the
no-deduplication option that the unchanged worker allowlist does not accept.
This compiler-input change is explicit adapted evidence, not an ordinary pass.

Every emitted class passes inverse type restoration through the unchanged
namespace tool, exact pinned synthetic method-name restoration through unchanged
`RestoreSyntheticMethodNames.java`, then the predetermined `uniform-compact-v1`
policy of unchanged `PruneDeadFrameLocals.java`. Both complete passing subset
classes are retained at raw, restored, named and final stages. Four exact
dispatcher synthetic names are restored. Its frame pass changes 14 frames and
prunes 30 dead local slots; the registry is byte-identical through these passes.
Raw-byte preservation, idempotence and candidate inverse audits pass, and the
separate unchanged-oracle preservation gate confirms only frame facts change.
Neither transformer accepts original instructions or frames as input.

Real existing dependencies are the original main JAR, Guava 33.3.1-jre,
fastutil 8.5.15 and Lombok 1.18.30. Existing local ASM 9.8 artifacts serve only
offline tools. No dependency download, invented annotation, stub, target loading
or target execution occurs. The namespace view is never treated as a runtime
replacement. Full source/input/compiler/tool/dependency identities are retained.

## Irreducible barrier within this workstream

The store has exactly one remaining fact:

```text
method/["IROOOHHROICCHORCICOCRCORHIRROH","()Ljava/util/Set;"]/Code/StackMapTable
```

At original PCs 18 and 59, the original live local has type `LinkedHashSet`,
while javac's Set-typed captured local has type `Set`. Every other canonical
store fact is equal, including all instructions, limits, handlers, synthetic
linkage, signatures and annotations. The installed javac source emits frame
local types from the declared local-symbol type after erasure. The existing
liveness transformation preserves live reference types; it cannot refine Set
to LinkedHashSet. Making the captured source local concrete would restore the
incompatible capture descriptor. No source-only repair is proved by these
bounded experiments. The final store remains MISMATCH; original frame grafting
or a new unproved reference-refinement transformation was not used.

The historically annotation-blocked context and absent real Sentry dependencies
remain outside the selected scope. They were not retried or silently repaired.
This report claims strict structural acceptance only for its exact adapted
passing entries, with no whole-client, source-text, runtime or JVM verification
claim.

## Durable evidence and terminal seal

Owned scope: `decompiled/roundtrip-candidates/config-v5/`. Generated temporary
outputs: `fabric-mod/build/config-v5-measurements/`. No old/shared file, Git
state or another workstream is written.

- `RESULT.md`, `evidence/cycle-summary.json`, `evidence/new-identities.json`,
  `evidence/final-source-closure.json`: final results, ordinary/adapted
  separation, baseline deduplication and the exact hash-bound passing chain.
- `sources/`, `sources-trial-03/`, `manifest-*.json`, `namespace.json`, source
  patches and `source-justification.md`: exact source ownership and adaptation.
- `evidence/*strict*.json`, `*uncapped-facts*.json`, `residual-analysis.json`,
  `all-selected-failure-observations.json`: complete selected statuses and
  uncapped facts, including all failed scopes.
- `evidence/class-bytes/*-all-three.zip` and `*-all-two.zip`: all 44 emitted
  stage-class observations in 16 archives; each archive is validated against its
  inventory, including every anonymous/nested output. None is a loose class
  file, and none depends on ignored build output for durable retention.
- `evidence/commands/`, `compiler/`, name/pruning/namespace audits, all-stage
  pin maps and preservation gates: exact commands, exits and guards. Local
  user-profile prefixes in auxiliary pruning-report paths are replaced with
  `%USERPROFILE%`; `evidence-path-redactions.json` retains each untouched raw
  report hash and durable redacted-copy hash. Strict reports and candidate bytes
  are unchanged by that presentation-only path redaction.
- `evidence/historical-no-replay-receipt.json` and
  `v4-carried-evidence/`: hash-bound carry of existing source/code evidence,
  without replaying any sealed compiler, oracle or fixture call and without
  carrying old class bytes.
- `protected-hashes.json`: all 178 before/after protected inputs, including the
  pinned main JAR and strict oracle, measured unchanged. `inventory.json` is the terminal
  relative-path/SHA-256 inventory of every durable owned artifact plus this
  document, excluding only itself. Its SHA-256 is returned with the final result.

Final artifact validation passes. One earlier read-only validation attempt
failed while decoding a platform-encoded retained log as UTF-8. Its exit-1
receipt and the byte-scan repair are retained in `validation-attempt-01.json`;
the successful receipt is `commands/final-artifact-validation.json`. No compiler,
oracle or fixture was replayed for that repair. The validated final-subset bytes
equal the two passing full-scope dispatcher outputs at every retained stage.
