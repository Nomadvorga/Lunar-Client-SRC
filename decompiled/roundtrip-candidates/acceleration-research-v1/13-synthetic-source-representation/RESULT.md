# Source representability of synthetic members — research agent 13

Research date: November 30, 2026, per coordination. The new prototype records its actual UTC time separately. **No new accepted identities, target compilations, strict comparisons, class transformations, or class executions.** This work reads saved source/class facts and adds a planning checklist. It does not establish that changing compiler fixes any target.

The immediate recommendation is to screen **source expressibility, generated-member shape, and parser support separately** before spending another target-compilation slot. A method that forwards is not necessarily an `ACC_BRIDGE` method. Explicit Java method bodies can reproduce instructions while failing exact synthetic metadata. Annotation presence and the `Deprecated` marker are separate observations.

All paths below are repository-relative. Prototype input SHA-256 records identify the exact saved evidence consumed by the new script; they do not recreate historical before-execution provenance or independently reauthenticate every historical archive.

## Concrete local evidence

**P — padding, `hud-editor-v8 exact10flags`.**

- `decompiled/roundtrip-candidates/hud-editor-v8/RESULT.md:5-15` reports one complete class, four fields, 27 methods, 401 facts on each side, 391 equal facts and ten access-mask differences. Saved strict outcome is 0 MATCH / 1 MISMATCH / 0 UNRESOLVED. These are historical measurements, not this research run.
- `decompiled/roundtrip-candidates/hud-editor-v8/evidence/trial-01/inverse.facts.json#/results/0/allDifferences` contains exactly ten differences: declaration flags `4097` (`0x1001`, public synthetic) versus `1` (`0x0001`, public). Each original lacks `0x0040` (`ACC_BRIDGE`). The prototype checks the whole ten-element list rather than trusting a displayed-difference cap.
- `decompiled/roundtrip-candidates/hud-editor-v8/evidence/trial-01/member-access-audit.json#/memberDeltas` retains all 27 method tuples. The ten forwarders include five float and five Supplier parameters; the other 17 access masks agree. Exact names/descriptors are reproduced in `prototype-results.json#/padding/methods`.
- Source: `decompiled/roundtrip-candidates/hud-editor-v8/sources/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:112-154`. Every forwarding body remains explicit; `/* synthetic */` is a comment. Example: the Supplier method `OCOCOCCRHCHOHCCHOROCHRHOIIIIRR` calls the differently named `CORCRIRHROCICICHRHCIRCIHRHCIIO` implementation.
- The saved compiler succeeded and emitted the full one-class closure; this is a supported-parser mismatch, not a compiler failure or incomplete subset. See `hud-editor-v8/evidence/strict-disposition.json:10-43` and `RESULT.md:25-34`. Its dependency namespace restoration does not explain away the ten flags.

**C — generic Coordinates renderer.**

`decompiled/roundtrip-candidates/coordinates-v6/evidence/original-byte-audit.json` is a saved read-only audit, explicitly not the strict oracle:

- `/superclass/method` and `/superclass/methodSignature` identify abstract public `RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Ljava/lang/Object;`, flags `0401`, Signature `(Z)TT;` (lines 84-116).
- `/renderer/classSignature` specializes that genuine superclass to String. `/renderer/stringMethod` is nonsynthetic public `ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Z)Ljava/lang/String;`, flags `0001` (lines 118-147).
- `/renderer/objectForwarder` is public synthetic **`1001`, not `1041`**. `/renderer/target` points to the differently named String implementation in that renderer (lines 159-205).
- `/remainingClasses/1/methodTypeAnnotationOwners` and `/remainingClasses/4/methodTypeAnnotationOwners` locate additional opaque type-annotation obligations. The new checklist does not parse their payloads.

The failed source hypothesis is visible at `decompiled/roundtrip-candidates/coordinates-v5/sources/trial-03-generic/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:115-137`: it keeps `extends ...<String>` and the differently named String method after removing the Object forwarder. That does not supply the missing override. `coordinates-v6/RESULT.md:33-43,74-87` preserves the historical complete-scope compiler failure, 40 diagnostics, zero emitted classes, and zero new v6 compiler/oracle trials. Do not relabel all six remaining identities as newly measured UNRESOLVED classes.

**B — a naturally generated bridge exists locally.**

`decompiled/roundtrip-candidates/apollo-runtime-v8/sources/com/lunarclient/apollo/event/ReflectiveConsumer.java:15-16,27-35` declares `implements Consumer<T>` and `accept(T)`, with no explicit `accept(Object)` body. Its saved `evidence/trials/hypothesis-1/candidate-javap.stdout.txt:134-142` has generated `accept(Object)` with `ACC_PUBLIC, ACC_BRIDGE, ACC_SYNTHETIC`, a cast to Event, and a call to typed `accept(Event)`. This is evidence that the source/compiler route can generate an actual bridge; it does not establish padding or Coordinates representability. The owning v8 report treats its successful endpoint as adapted after a separate frame stage; this report does not claim an ordinary full-class match from the bridge alone.

**E — enum switch machinery and naming are different problems.**

`decompiled/roundtrip-candidates/hud-switch-field-v5/RESULT.md:38-53,61-84` retains a compiler-generated switch helper in a complete five-class source closure. Its generated `$SwitchMap$...` static final synthetic `[I` field was separately renamed to `HCROHHIRHOCHICRCRIOOHHROIROOHI` under an explicit candidate-only bijection. Flags stay exactly `0x1018`; all 35 Code payloads remain byte-identical for that name stage. The saved selected report `evidence/real-complete-closure.selected.json#/results` has five historical adapted MATCH rows. This stage is not ordinary Java source naming and is not a new gain here. The saved full chain also includes namespace and frame stages; the field-name tool did not independently solve those obligations.

**D — annotation restoration can expose a marker mismatch.**

`decompiled/roundtrip-candidates/client-session-v8/evidence/trials/01-raw/outcome.json#/strictReport/results` records a missing runtime `Ljava/lang/Deprecated;` annotation on enum field MOJANG. `evidence/source-patches.json:12-16` retains the source insertion of native `@Deprecated`. In `evidence/trials/02-source-branch/outcome.json:39-51`, that enum's single retained difference becomes `/Deprecated`: original absent, candidate true. The second full scope still contains a separate skin-owner frame mismatch (lines 54-65). Fixing one annotation is neither full-scope success nor permission to strip the newly emitted marker.

## What Java source can and cannot request directly

Java SE 17 method modifiers have no `synthetic` or `bridge` keyword [D1]. JLS binary rules distinguish compiler-created synthetic constructs [D2]. Thus a decompiler comment, `@Override`, a custom annotation named Synthetic, or an explicit forwarding body is not a standard source request for `ACC_SYNTHETIC`. This is a limit of the Java source interface, not a theorem that every original class is impossible under every compiler or input representation.

| Member family | Natural source/compiler route | Remaining boundary |
| --- | --- | --- |
| Generic/covariant bridge | Valid same-name overriding relationship; compiler generates erased bridge. B is observed local evidence. | Exact flags, casts, invocation owner/kind, annotations, Signature and frames still need comparison. A bridge-producing compiler is not an explanation for an original missing the bridge bit. |
| Lambda body / inner access helper | A genuine lambda or access relationship can require a generated member. | It must reproduce the required visibility, descriptor, captures and callers. Replacing an ordinary public forwarder with a lambda generally changes structure; no such padding representation is established. Generated names remain compiler-specific obligations. |
| Padding's ten explicit forwarders | Explicit source preserves the forwarder bodies and member identities in the saved trial. | It emits public `0001`, not original public synthetic `1001`. No spelling or legal annotation in the inspected source explains the remaining mask. Block repeated cosmetic source trials. |
| Coordinates | A correct Java override could generate an erased bridge in an appropriate source model. | Here the names differ, the String-specialized Signature must stay, and the original forwarder lacks BRIDGE. Removing the forwarder, changing to raw/Object, or renaming the nonsynthetic implementation is not an unchanged representation. Type annotations also remain unresolved. |
| Enum switch helper | A direct enum switch can induce helper machinery; the inspected OpenJDK lowering has a synthetic static final int[] map [D5]. | Helper owner, field name, map assignment order, protected missing-enum handling, callers, frames and full enclosing closure still matter. Naming fixes are declared adaptations. Explicitly typing a helper class does not automatically make it synthetic. |
| Declaration annotations | Genuine annotation declarations and retention/targets can produce visible/invisible annotation attributes. | Declaration, parameter and type-use positions are distinct. Default values, order/presence, generic/type paths and generated-method propagation need exact evidence. Fabricated annotation suppliers are excluded. |
| `@Deprecated` | The saved compiler naturally emits the annotation and a marker in D. | The original annotation-only pair remains unreproduced by that compiler. A marker is an independent classfile structure [D3]; warning suppression is not a measured emission control [D7]. |

OpenJDK's inspected `TransTypes.addBridge` explicitly includes SYNTHETIC and BRIDGE and uses the inherited method name [D4]. `ClassWriter.writeFlagAttrs` emits a Deprecated marker from its DEPRECATED compiler flag, separately from annotation writing [D6]. These moving upstream source pages explain mechanisms; they are **not pinned source attestations for the installed historical compiler**. `--release` specifies language/API/target release, not historical backend identity [D7]. No alternate compiler or compiler plugin was executed or established as a fix.

## Policy boundaries for new tools

The current method-name restorer is narrow: `fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java:10-16,132-141` requires an already synthetic source method and exact access-mask equality. It can rename an already-generated compatible member; it cannot convert padding's public method into synthetic, or accept `1041` against original `1001`. Its existing typed name mapping is not authority to rename a nonsynthetic String implementation.

`SyntheticApiCompiler.java:270-273` is an existing dependency-visibility mechanism and explicitly rejects bridge requests. It is not a candidate generator. This research neither invokes it nor proposes any new dependency/candidate flag clearing. A compiler lookup view and emitted implementation proof must stay separate.

The following distinctions must remain explicit:

1. **Natural Java compilation:** complete legal source and genuine dependencies produce every needed member naturally; output still requires the full strict gate. No synthetic/bridge bit is adjusted afterward.
2. **Already authorized candidate-only naming:** a compatible generated enum field or synthetic method already exists with the required shape and exact flags. An existing bounded typed bijection may be applicable to a new closure after all of its own gates. E is historical evidence, not authorization for a broader transform.
3. **New transformation policy:** a proposed typed renamer that includes *nonsynthetic* implementation methods, a new helper representation, or any new lowering must be separately specified, versioned and reviewed. For Coordinates, a broader renamer would still leave `1041` versus `1001` unexplained. Do not implement that incomplete fix.
4. **New source language/compiler semantics:** a compiler extension could only be considered after defining an independently meaningful generated-forwarder construct and its type/annotation/lowering rules. It would be a new representation category, not ordinary recovered Java. A backend that merely reads desired masks from original metadata and patches/omits bits is metadata grafting, regardless of the word “compiler.” No such emitter or recipe is implemented or recommended for integration here.

Flag stripping/addition to force agreement, Deprecated removal, attribute replacement from originals, original instructions/frames, and verifier relaxation are not proposed repairs. They cannot be smuggled into the name-stage policy. Original forwarder bodies are evidence for source reconstruction only.

## Minimal validation gates

**G1 — planning inputs.** Pin source bytes, dependency supplier bytes, exact compiler executable/toolchain, arguments and source-to-compiler-input bridge. Record expected full top-level/nested/anonymous/helper closure, original identities and parser capability. Require a specific emission hypothesis before a target compile. Unsupported metadata is a separate blocker, not proof that all supported facts match.

**G2 — source-family microfixtures, if approved later.** At most two genuinely available, separately pinned compiler configurations; eight new source cases per configuration, at most sixteen fresh fixture compilations total: generic bridge, covariant-return bridge, explicit differently named forwarder, lambda, enum switch, ordinary declaration, native `@Deprecated`, and legacy doc-tag deprecation. Do not rerun any old fixture. Disable annotation processors/implicit sources, retain every output and nonzero exit, and inspect without loading fixture classes. Evaluate exact flags, descriptors/Signature, both synthetic encodings, annotation/Deprecated pair and generated helper closure. A profile is evidence for its family only; a direct source-only public forwarder becoming `0001` is a stop result, not a reason for a target retry. A profile that does not reproduce the annotation-only pair gives no Deprecated target trial.

**G3 — any newly authorized name-only transform.** Complete candidate inventory and SHA pins; owner/name/descriptor/access tuple; exact source/destination flags including BRIDGE; one-to-one mappings; absent destination; at least one actual typed reference; no inherited-owner guesses; no literals or annotation-name replacement; collision and stale-pin rejection. Accept no original archive/code/frames as executable input. Preserve Code payloads, flags, descriptors and attributes, audit only the declared name/reference changes, and check forward/inverse identities. Retain raw and final closures. A nonsynthetic rule requires a different policy, not weakening the current restorer.

**G4 — separately versioned type-annotation comparison.** Keep `RecoveredClassVerifier.java` and `resolved-class-structure-v1` frozen. Existing member access, Signature, Synthetic/Deprecated and declaration/parameter annotations are facts at `RecoveredClassVerifier.java:559-600,673-692`; unknown type-annotation attributes reach the unsupported branch. Before Coordinates acceptance, a new parser must cover both RuntimeVisibleTypeAnnotations and RuntimeInvisibleTypeAnnotations at class/field/method/Code sites: legal target_type by site/version, exact target_info (including parameter/bound/supertype/throws indices, local ranges, catch/offset/type-argument targets), type_path steps, annotation values and pool typing, lengths/counts, duplicates and absent-versus-empty attributes. Preserve all old supported canonical facts. Require fresh positive cases for each supported target family, visible/invisible distinction and nested/array type paths; negative truncated/misplaced/out-of-range/invalid-pool/unknown-target cases; and independent projection agreement on synthetic inputs. Capability extensions must not turn unsupported data into ignored data. This is a proposed compatibility contract, not an implemented parser or an authorization to rerun historical tests.

**G5 — final confirmation.** A future authorized successful full compiler scope must retain every emitted stage and complete source closure. Apply the frozen strict comparator to all supported selected outputs, or the separately named reviewed parser policy to newly supported metadata. Keep old-policy UNRESOLVED outcomes and new-policy outcomes distinct. Export uncapped fact differences; require zero MISMATCH, UNRESOLVED and missing entries before complete-unit promotion. Failed compile emissions and individually matching nested outputs cannot be harvested as full-source successes. A structural MATCH still makes no runtime, original-source-text or whole-client claim.

## Ranked bounded follow-up

| Rank | Action / hard bound | Expected decision and stop condition |
| --- | --- | --- |
| 1 | Review this metadata checklist as planner-only; use P, C and D as three explicit blocker families. | Reject cosmetic padding retries, generic bridge-bit conflation and annotation-only “fix” claims before compilation. No gains or speedup measured. |
| 2 | If a coordinator chooses a compiler investigation, run only G2's new maximum sixteen microfixture compilations; no target compilation in that phase. | Produce family-specific profiles. If no profile explains exact nonbridge public synthetic generation or annotation-only deprecation, keep those targets blocked. Do not sweep compiler versions. |
| 3 | For a genuinely new enum-switch source closure, check eligibility for the existing exact synthetic field-name adaptation. At most one predeclared closure; no historical HUD rerun. | Use the old tool only within its reviewed limits and G3/G5. Extra shape, flag, owner or annotation changes stop the name-only path. |
| 4 | Feed Coordinates' exact type-annotation sites to the separately owned parser-extension research. | Add no Coordinates compiler trial until parser support and an independent source representation for both names/flags exist. Parser support alone does not solve source generation. |
| 5 | Design review only for a new source representation or a broader method-identity policy. No implementation or client transformation. | Require an independently meaningful lowering, protected-output contract and explicit category. Reject a proposal whose only explanation is copying desired original metadata. |

No projected class gain, elapsed-time saving or preferred compiler is claimed. The shared brief's 453 accepted identities are contextual authority, not a count recomputed by this child; this research contributes zero.

## New prototype and actual result

`checklist-prototype.cjs` reads existing JSON/source/javap evidence; it contains no class parser, Java launcher, bytecode emitter, shell process spawn or transformer. It writes only `prototype-results.json` beside itself, using exclusive-create semantics. It must not be replayed to relabel this completed run.

Actual command, run once from repository root:

```powershell
node decompiled/roundtrip-candidates/acceleration-research-v1/13-synthetic-source-representation/checklist-prototype.cjs
```

Actual shell exit **0**. **13/13 new in-memory metadata tests passed**; ten padding access blockers were retained, Coordinates was classified `DIFFERENT_NAMES_AND_NONBRIDGE_SYNTHETIC_BLOCKED`, and D was classified `DEPRECATION_METADATA_MISMATCH_BLOCKED`. Matching metadata test inputs deliberately return “not acceptance.” `prototype-results.json#/consumedInputs` records hashes for every input read by this script, and `/activity` records all zero target/compiler/oracle/transform/class-execution counts. Script results were read back after writing. Test coverage is a checklist sanity check, not malformed-class parser testing or an independent strict validation.

Final deliverable validation is a separate read-only check of the two reports, prototype output, local evidence locators and owned-file hashes. Its command is `node decompiled/roundtrip-candidates/acceleration-research-v1/13-synthetic-source-representation/validate-deliverables.cjs`; its actual result is recorded in `validation.json`. It does not rerun the completed prototype or any historical test, and writes only that new owned receipt. The receipt hashes the other five owned files and excludes itself.

All authoring is under `decompiled/roundtrip-candidates/acceleration-research-v1/13-synthetic-source-representation/`. No Git/delegation, old compiler/oracle/test/transform replay, client/native loading, service endpoint, executable download, shared-tool modification or sealed-scope write occurred. Official documentation was read only. The unavailable historical evidence is not recreated. Claims about saved observations remain conditional on that saved provenance.

## Official primary references

These were read during this research. Oracle Java SE 17 specifications provide stable section locators. OpenJDK master file line locators describe inspected upstream source and are deliberately not installed-compiler pins.

- **D1:** JLS 17 §8.4.3, method modifier grammar; also §8.4.2/§8.4.8 for method identity/overriding. `https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html#jls-8.4.3`
- **D2:** JLS 17 §13.1, synthetic binary constructs, item 11. `https://docs.oracle.com/javase/specs/jls/se17/html/jls-13.html#jls-13.1`
- **D3:** JVMS 17 §4.6 (method flags), §4.7.8 (Synthetic), §4.7.15 (Deprecated), §4.7.16–21 (annotation forms). `https://docs.oracle.com/javase/specs/jvms/se17/html/jvms-4.html`
- **D4:** OpenJDK jdk17u `TransTypes.java`, `addBridge`, inspected lines 237-257. `https://raw.githubusercontent.com/openjdk/jdk17u/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/TransTypes.java`
- **D5:** OpenJDK jdk17u `Lower.java`, enum map lowering, inspected lines 427-502. `https://raw.githubusercontent.com/openjdk/jdk17u/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/Lower.java`
- **D6:** OpenJDK jdk17u `ClassWriter.java`, `writeFlagAttrs`/`writeMemberAttrs`, inspected lines 342-375. `https://raw.githubusercontent.com/openjdk/jdk17u/master/src/jdk.compiler/share/classes/com/sun/tools/javac/jvm/ClassWriter.java`
- **D7:** Official javac 17 manual, `--release`, `-deprecation` and `-Xlint:deprecation`. `https://docs.oracle.com/en/java/javase/17/docs/specs/man/javac.html`
