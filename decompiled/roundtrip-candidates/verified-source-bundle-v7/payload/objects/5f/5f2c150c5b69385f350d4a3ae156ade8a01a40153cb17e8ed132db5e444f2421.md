# Sixth-cycle render composite result

November 29, 2026. Workstream 9/15.

**BOUNDED_SOURCE_TYPE_REFINEMENT_NO_NEW_MATCH**

One materially new source hypothesis was compiled once. It recovers the original
recursive filter's `ArrayList` verification-local type while preserving all
original non-frame facts, including the instruction facts. It does **not** close
a complete StackMapTable fact or produce an accepted class.

| Measurement | Saved v5 named candidate | New v6 named candidate |
| --- | ---: | ---: |
| Selected classes | 1 | 1 |
| MATCH / MISMATCH / UNRESOLVED / missing | 0 / 1 / 0 / 0 | 0 / 1 / 0 / 0 |
| Original / candidate / equal facts | 703 / 703 / 689 | 703 / 703 / 689 |
| Instruction differences | 0 | 0 |
| StackMapTable fact differences | 14 | 14 |
| New ordinary / adapted identities | — | 0 / 0 |

Exactly one of the fourteen encoded candidate frame facts changed: the filter
local's explicit appended type changes from `java/util/List` to
`java/util/ArrayList`. This type is inherited through the later chop frames,
including the filter exit. The same fact still differs in receiver/parameter
liveness. The other thirteen candidate frame facts are unchanged from v5.
`evidence/residual-comparison.json` proves that exact single-string refinement,
retains all fourteen full old/new/original values, and records zero non-frame
regressions. The unchanged oracle retains its full strict acceptance policy.

## Selected source and closure

Only this class/source owner is selected:

```text
com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
```

* Original class SHA-256:
  `b034123d8ec8fd6bcf24cdf073870bde975830a9399c74e53c4fda2918f71b6a`.
* Saved v5 named class SHA-256:
  `ffd3b0302ba0fab66bee794526e9bb248f382a47deb229dc7b1807bdec34247f`.
* New v6 named class SHA-256:
  `e7a08a17c4b9d0bceb954610444856abc8bde1941beafa5edc1aebdbe2de522f`.

The explicit single Java source emits exactly one class. There are **zero**
nested, anonymous or additional synthetic class files. Its five synthetic lambda
methods remain within that class, with the existing separately proven method-name
restorations. Raw, inverse-type and named stages each retain the entire one-class
closure. The full selected final strict scope fails. There is no passing subset
or completely proven source unit to report. The compiler sourcepath is explicitly
empty and `-implicit:none` prevents implicit source recovery claims.

The accepted base and callbacks are immutable binary dependencies, not selected
sources or new gains. Input/HUD/Coordinates owners and their source closures are
outside this workstream. The original binary compiler namespace is an existing
audited supplier, not a claim of recovered source or a runtime integration proof.

## Source/compiler reasoning and actual trial

`HYPOTHESES.md` was written and hash-bound before compilation. H1 changes only:

1. The recursive filter's local declaration to `ArrayList<C>`.
2. Its `add` receiver to `((List<C>) arrayList)`.
3. Its `addAll` receiver to `((List<C>) arrayList)`.

The actual installed JDK 17 source establishes two separate mechanisms:
`Gen.visitTypeCast` omits a runtime checkcast for a widening reference cast, and
`Code.emitStackMapFrame` derives local verification types from the declared local
symbol type. Thus the declaration controls the frame type while the two widened
receivers retain `invokeinterface List.add` and `List.addAll`. Trial 01 validates
both predictions. No bytecode stage repairs the frame local type.

No second or third target compile is justified by the remaining bounded
hypotheses. Lexical blocks can end block-local scopes but cannot end the initialized
`this` or method-parameter registers. The inspected JDK 21 implementation retains
that entry-initialization mechanism; a blind version/debug-options sweep has no
evidence-backed last-use-liveness hypothesis. The installed compiler sources and
archive entry provenance are saved in `evidence/compiler-source/` and
`evidence/installed-compiler-source-provenance.json`. This is a bounded rejection
of these proposals, not a universal source/compiler impossibility claim.

Budget used: **1 of at most 3 new target compiler trials**. Final passing complete
subset compilations: **0 of the additional 1 allowed**, because no passing subset
exists.

## Persistent blockers

All fourteen original residual fact keys remain in
`evidence/trial-01-all-differences.json`, without truncation. They cover mouse
routes, overlay callbacks, keyboard forwarding, child occlusion, recursive
filtering, render traversal, screen-height selection, `close` and `update`.

The original frequently records dead `this`/parameter slots as `TOP` or removes
all locals at returns. Javac initializes these registers at method entry and
retains them for their method scope. H1 resolves the filter's local declaration
type component only; it does not solve those lifetimes.

The current candidate still lacks a CONSTANT_Class for:

```text
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

The exact type occurs in descriptors but is inherited from method parameters
in javac's append frames. The unchanged generic pruner would require this entry
when dropping dead `this` while retaining the keyboard parameter in a full frame.
`evidence/current-pruning-blocker.json` checks the new javap constant-class list
and binds the old rejection. **No pruner is invoked.** No class-literal or metadata
workaround is attempted to materialize this constant.

Frame positions in the all-facts export are **instruction ordinals**, not bytecode
PCs. The unchanged verifier normalizes byte offsets through `Method.label`.
No original frame/code bytes are copied into a candidate, no original-target
frame fix is authored, no CP entry is inserted to bypass a rejected stage, no
oracle is weakened, and no partial rejected transformation output is used.

## Commands, compiler and complete stages

The exact executable, executable hash, argv, working directory, source, complete
used-tool class hashes, dependencies, stdout, stderr, exit and timeout state are
retained per invocation in `evidence/trial-01-*-command.json` and
`evidence/trial-01-*-result.json`. The consolidated inventory is
`evidence/all-measured-invocations.json`.

| New subprocess | Exit |
| --- | ---: |
| Actual JDK 17.0.19 javac, H1 source | 0 |
| Unchanged inverse compiler-namespace type restoration | 0 |
| Unchanged independent synthetic-method metadata provenance | 0 |
| Unchanged candidate-only synthetic-method-name restoration | 0 |
| Unchanged strict original comparison | **1 — retained MISMATCH** |
| Unchanged complete all-facts export | 0 |
| Actual JDK 17.0.19 javap, candidate inspection only | 0 |

There are seven new measured subprocesses: one target compile, zero tool compiles,
one type restoration, one name-provenance check, one name restoration, one strict
comparison, one full-fact export and one javap inspection. The type/name tools
are reused from hash-verified historical generated tool classes. Those tools
were not rebuilt or changed. The javac warnings are retained verbatim.

Actual compiler:
`C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe`.
Options: `--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, an
explicit empty sourcepath and one explicit source filename. Tool JVM: actual
JDK 21.0.11. Actual installed `release`, `lib/modules`, `src.zip` and executable
bytes are protected. Genuine local Lombok 1.18.30, Guava 33.3.1-jre,
FastUtil 8.5.15 and ASM 9.8 bytes are unchanged and pinned. No downloads, stubs,
annotation substitutes, target loading, target execution or shaded donor
classpath substitution is used.

## Historical carry, deduplication and archives

`evidence/historical-receipts/` preserves copied old source/compiler/namespace/
type/name/strict/frame receipts. Their source and copy identities are bound in
`evidence/historical-receipt-carry.json`. The three old composite stage class
copies and their supporting source/audits are copied only as evidence into
`evidence/historical-composite-stage-outputs.zip`; they are checked against the
old durable archive and build-output manifest. No old target compiler,
transformation, oracle or rejected pruner is replayed. No strict run over the old
candidate is presented as a new measurement.

`evidence/all-new-build-and-used-tool-outputs.zip` contains **every new build
output**, including all three target stage class copies, source and inverse
audits, plus every reused offline tool class. Its receipt checks every ZIP entry
against the complete source-output inventory. No original target class bytes
are inside either owned archive. Complete strict failure reports, all residuals,
logs and source snapshots remain durable even though this scope fails.

`evidence/deduplication.json` validates the frozen **192 ordinary + 41 adapted =
233 distinct identities**, including all three manual ordinary entries in the
192 and zero ordinary/adapted overlap. The selected composite is in neither
accepted set. Exact new ordinary entries: `[]`. Exact new adapted entries: `[]`.
No baseline identity is re-counted; concurrent sixth-cycle work is excluded.

## Protected inputs and terminal seal

All consumed sealed source/tool/evidence files, JDK/dependency bytes, old carry
inputs, ordinary/manual/adapted indices, main original and strict verifier have
before/after pins in `protected-hashes.json`. Orientation reads precede the first
pin capture; substantive new frame/compiler analysis and every new measured
process follow it. Additional reused tool classes are pinned before use.

The main JAR remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the strict verifier remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

The owned paths are the NEW `render-composite-v6/` subtree, its matching NEW
Fabric doc and the unique ignored `fabric-mod/build/render-composite-v6-trial-01/`
output. No optional manifest is needed for this explicitly manual adapted scope.
No Git command, delegation or old-file edit is performed.

`inventory.json` is the last durable write and lists every owned durable artifact
and the matching Fabric doc by repository-relative path and SHA-256, excluding
itself. The seal validates complete coverage and protected hashes before writing
that inventory. Read-only verification follows; no background writes remain.

This is structural source-recovery evidence. It does not prove original source
text, JVM verification, target linking/loading, behavior, visual parity, callback
delivery or whole-client equivalence.
