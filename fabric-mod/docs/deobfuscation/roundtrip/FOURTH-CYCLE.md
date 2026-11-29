# Fourth recovery cycle — 2026-11-29

All fifteen assigned workstreams are complete and sealed. Original inputs,
earlier source selections and the strict comparison policy remain unchanged.
Each reviewed workstream was committed and pushed separately.

## Overall estimate and measured gain

The whole-project editorial estimate is **about 48% complete and 52% remaining**,
approximately two percentage points beyond the preceding 46% estimate. A broad
plausible completed range remains 38–58%. This is a judgment about recovery,
understanding, practical source access and remaining integration work. It is not
a measured fraction of algorithms, a forecast, or a whole-client equivalence result.

Measured class results are narrower and are reported separately:

| Main original JAR evidence | Previous | Current | New distinct identities |
| --- | ---: | ---: | ---: |
| Ordinary source compilation, any verified MATCH candidate | 139 | 155 | 16 |
| Ordinary classes in completely matching batches | 135 | 151 | 16 |
| Adapted source-derived MATCH, excluding all ordinary matches | 7 | 23 | 16 |
| Union of ordinary and adapted matches | 146 | 178 | 32 |

The ordinary gain is 16 / 17,432 = about **0.0918 percentage points of original
class coverage**, not 0.0918% of total semantic work. The 178-class union is about
1.02% of the original class inventory under these selected strict pipelines.
The historical 92 metadata-restored Apollo option-holder proofs are not silently
added to this ledger. Classes vary greatly in size and behavioral complexity.

The exact records are in the
[ordinary cumulative ledger](evidence/2026-11-29-fourth-cycle/cumulative-ledger.json),
[adapted class index](evidence/2026-11-29-fourth-cycle/adapted-class-index.json) and
[cycle metrics](evidence/2026-11-29-fourth-cycle/cycle-metrics.json).
No previous ordinary match disappeared or was omitted by narrowing the selection.

## Ordinary compilation checkpoint

Two authentic saved coordinator reports were imported unchanged: Apollo v4's
registered 16-class success and configuration v4's zero-output plain compile
failure. The latter remains a failure. Other manual or adapted experiments were
not fabricated into ordinary compiler reports.

The cumulative join revalidated the previous seventeen-batch run, the four-report
third-cycle import and this two-report import. It checked current inputs and saved
outputs without replaying compilation or the oracle. The import provenance,
three checked run ledgers, preceding cumulative baseline and complete selected
strict results are retained in the
[fourth-cycle snapshot](evidence/2026-11-29-fourth-cycle/index.json) and its
[supplement](evidence/2026-11-29-fourth-cycle/supplement-index.json).

Apollo's sixteen new matches come from thirteen unchanged source units, including
three anonymous TypeToken classes. All emitted nested classes were compared.
Four completed Apollo batches also retain the option compilation failures,
annotation-related UNRESOLVED entries and real code/metadata mismatches. The new
module contracts do not prove their complete runtime module implementations.

## Adapted proofs and duplicate removal

Candidate-only type views, inverse type restoration, explicit synthetic member
names, frame-local pruning and disclosed metadata edits remain distinct from
ordinary compilation. Original instructions or original frames were not copied
to generate candidates. The unchanged structural oracle evaluated the outputs.

| New main-JAR workstream | New MATCH identities | Scope retained |
| --- | ---: | --- |
| HUD anchor, size and component helpers | 5 | Two saved-class experiments, 5/5 MATCH |
| Coordinates outer, anonymous helper and renderer | 3 | Complete selected 3/3 MATCH; nine other Coordinates classes outside scope |
| Events | 2 | Phase enum and debugging bus; other event records remain UNRESOLVED |
| Configuration migration support | 4 | Full seven-class scope still has 2 MISMATCH and 1 UNRESOLVED |
| Render/input callbacks | 2 | Full four-class scope still has 2 MISMATCH |

The captured-field restorer independently matched one Coordinates helper. Its
entry and output hash are the same as the Coordinates result, so it adds **zero**
extra identities. The debugging-bus proof also includes two event classes already
present in the ordinary ledger; neither is counted again. All eleven selected
comparison reports, including their failures, are retained in the adapted index.

Lifecycle's two candidates still remain UNRESOLVED under the strict oracle.
Instruction, naming and frame improvements do not override unsupported original
type-annotation attributes. The independent annotation audit found real missing
annotation data, so annotation presence is not presumed equivalent.

## Source selection that survives build cleanup

The one actual materialization froze **101 Java source units for the preceding
139 ordinary plus seven adapted identities**, with source ownership, explicit SHA
choices and complete transformation chains. It deliberately preserves that
historical baseline rather than claiming to include this cycle's later additions.

The audited payload is also tracked outside disposable build output at
[decompiled/verified-source-bundles](../../../../decompiled/verified-source-bundles/README.md).
Its source inventory and each copied file are byte-exact. The original JAR remains
an external hash-pinned dependency; no original or generated loose class files
are copied. Eighteen selected third-party JARs were checked for intersections with
the original archive, with zero copied original class bytes.

Materialization did not compile or replay old proofs. Historical commands retain
their original paths and may reference unselected siblings; they need path mapping
and are not newly tested standalone build commands. New fourth-cycle sources and
proofs remain separately available in their candidate directories.

## All fifteen workstreams

| Workstream | Reviewed result and limitation |
| --- | --- |
| [Lifecycle](lifecycle-v4.md) | Three source experiments; two adapted classes still UNRESOLVED, with annotation differences retained |
| [Events](events-v4.md) | Two new adapted matches; full event bus still blocked by real missing dependency/record context |
| [Coordinates](../../../../docs/deobfuscation/roundtrip/coordinates-v4.md) | Selected outer/helper/renderer all MATCH after declared source-derived adaptations |
| [HUD/editor](hud-editor-v4.md) | Five new adapted helper matches; complete editor/runtime parity not tested |
| [Apollo](apollo-public-v4.md) | Sixteen new ordinary matches; all rejected candidates and emitted siblings preserved |
| [WebOSR](webosr-v4.md) | Separate archive: 35 MATCH, 0 MISMATCH, 2 UNRESOLVED; all 37 classes retained |
| [Configuration](config-v4.md) | Four adapted migration-support matches; store/dispatcher/context failures retained |
| [Render/input](render-input-v4.md) | Two matching callbacks; base/composite failures and rejected frame stage retained |
| [Captured field names](captured-fields-v4.md) | Hash-pinned candidate-only restoration; real helper match overlaps Coordinates |
| [Type annotations](type-annotations-v4.md) | Supplemental audit, not strict proof; 174 last-successful test observations, not a complete rerun on the final binary |
| [Record structure](record-structure-v4.md) | Four original record-like classes lack Record metadata; generated record differences and missing event candidates remain explicit |
| [Dependency frontier](dependency-frontier-v4.md) | One bounded static graph: 40 parsed originals, 334 total names including terminal boundaries; five selected-input dependency gaps |
| [Verified source bundle](verified-source-bundle-v4.md) | Twenty recorded checks and one real freeze; 139 + 7 baseline preserved without omissions |
| [Pure HUD math](hud-math-parity-v4.md) | 9,376 finite comparisons over eighteen allowlisted methods in two classes; interpreter only, no target class loading |
| [Adapted runner](adapted-roundtrip-v4.md) | Fourteen recorded passing fixture observations, including carried checks; no replay of old real pipelines, namespace stages not supported |

The separate WebOSR result improved from 30 to 35 strict matches out of 37.
Its final stage explicitly removes two candidate-only bridge Exceptions attributes
under a narrow byte guard. Both record-related UNRESOLVED entries remain. It used
actual JDK 17 with `--release 16`, not an actual JDK 16 compiler. Its 56 JNI
declarations, nine headers and ten original DLL hashes are preserved; native DLL
source recovery, browser execution and runtime parity are unproven.

The five static dependency gaps are the selected authlib session/property classes,
one annotation class and Sentry Attachment/Hint. They are gaps relative to the
supplied archives, not proof of runtime failure. Unknown or unsupported record,
annotation and reference-flow details are not accepted as matches by supplemental
audits. The pure-math comparisons establish only the tested finite method scope.

## Preservation and next target

The snapshot contains 47 hashed artifacts and two indices. The unchanged
[snapshot verifier](snapshot-integrity-v4.md) checks their complete coverage and
can compare every saved byte with the Git index. A schema-path correction receipt
retains the initial supplement-index identity; no measured artifact changed.
All saved source/proof bytes retain targeted Git attributes rather than automatic
line-ending normalization. Existing checkpoints remain historical and unchanged.

The next useful target is a dependency-complete lifecycle/event/configuration
slice, with missing real binaries resolved from authorized inputs and record/type
annotation representation handled explicitly. Then validate a complete settings,
subscription, input, render and save path. Full-client linking, JVM verification,
runtime behavior, native logic and pixel parity remain separate unfinished work.
Strict structural matches do not prove original source text or recover comments.
