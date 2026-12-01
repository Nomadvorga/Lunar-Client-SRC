# Task17 — INVENTORY_HUD refresh-to-slot-render flow

Status: **COMPLETED_WITH_RUNTIME_UNKNOWNS**. New static argument/default/lifecycle proof was obtained from the supplied original JAR. This is a bounded flow investigation, not source recovery or a runtime implementation.

All task writes are confined to `decompiled/agent45-wave2/17-inventory-flow/`. No shared sources, guides, generated outputs, admissions, or another worker's files were edited. No network, nested agents, supplied-client/target-class execution, native execution, dependency installation, commit, or push was used. ARMORSTATUS recovery and ITEM_COUNTER/ITEM_TRACKER behavior are outside this result.

## New result and comparison with the existing evidence

The child `INVENTORY_HUD` binds its own no-argument refresh method, not the parent's cursor-timeout supplier. The inherited Runnable registration supplies priority **100**, wraps the Runnable in a Consumer, and ignores the delivered event object. Refresh reads the current player inventory through bridge providers, stores normalized stack references from main-list index `i >= 9` at cache index `i - 9`, and the nested renderer consumes that cache in a nine-column grid. At the final item-render invocation, the stack is the cached reference and the arguments are the current matrix context, stack, `0`, `0`, `true`.

The pre-existing `registration-sites.csv` line 219 already proves the static event-class/lambda binding at child constructor PC 176. That binding is corroboration here, **not a newly discovered registration**. The new proof extends it through the inherited default priority and event-discarding adapter, lifecycle storage/registration boundaries, refresh slot arguments, and nested renderer arguments and geometry.

`REMAINING-MODULE-FLOWS.md:61–68` identifies inventory parent cursor/screen and item-tracker snapshot/diff work as unresolved; `:99–108` distinguishes operand bindings from runtime ownership/delivery. This report does not close those parent or sibling questions. `HUD-EVENT-FLOWS.md:98–109` leaves omitted priorities unassigned and describes the common enabled-child selection/render contract. Here the original inherited overload establishes this child's omitted priority as 100, and the original child/renderer bodies establish the concrete inventory payload below. The shared render path is supporting reachability evidence, not a new runtime delivery claim. No shared guide was changed.

## Identity, inputs, and how to locate exact methods

Freshly hashed original: `lunar-original.jar`, **58,984,756 bytes**, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The following are JVM internal names; `$` denotes a binary nested class. Full owner names are also machine-readable in `evidence/owners.json`.

```text
M = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC
P = M/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CORCRIRHROCICICHRHCIRCIHRHCIIO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
H = P/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
R = H$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
B = M/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
S = M/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC
G = M/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
E = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC
```

Eight original entries were hashed and disassembled with `javap -p -c -s -v`; all eight exited 0. Their entry sizes/hashes are in `evidence/original-classes.json`. `evidence/input-pins.json` records the original archive, guides, consumed indexes, source files, and the javap executable. `evidence/supplemental-input-pins.json` additionally pins the existing bytecode-index report, whose original-JAR hash matches. All 17 initially pinned inputs and the supplemental report were unchanged at read-back.

For every method ID used below, `evidence/method-evidence.json` records the **full expanded owner, original method name, full unabridged JVM descriptor, javap line range, every instruction and bytecode offset, original readable source path/line range, and local source snapshot**. The 20 selected declarations are navigation evidence derived from the saved disassemblies. `result.json` repeats full method identities for each substantive finding. Source snapshots are navigation support; original-JAR Code and bootstrap entries are the authority. CFR source line numbers below refer to the readable source, not javap's original debug `LineNumberTable`.

## Proven boundaries

### 1. Parent ownership and captured child receiver

In `P.<init>()V`, PC **48** invokes the child constructor with the parent reference, and PC **51** stores it in field `HHHHROIRRIIOIHRCOIHIIOHCOOCHCI`. `P.HHCCRHOIRORIHIHRHIIHHIHRHROOOO()Ljava/util/List;` supplies four child references to `List.of` at PC **16**, including this field. The parent's independent cursor-timeout callback is installed at PCs **116–121**; it is not the HUD refresh callback. Supporting source: `evidence/sources/parent.java:18–36,45–48`. Method IDs: `parent-constructor`, `parent-children`.

The exact child constructor descriptor is:

```text
(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CORCRIRHROCICICHRHCIRCIHRHCIIO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V
```

In `H.<init>`: PCs **126–131** allocate/store the 27-element cache; **140–147** install the parent-link component; **152–163** install a renderer constructed with this child; **168** loads the exact event `E`; **170** loads `this`; **171** creates the capturing Runnable; **176** invokes `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Ljava/lang/Class;Ljava/lang/Runnable;)V`. Bootstrap **0**, implementation handle **#90**, resolves to `H.OOIRIIHOCOCOCHOIRHRIHIHCORIRHH()V` with `REF_invokeVirtual`. The captured operand is statically this child instance; its runtime identity/execution is unobserved. Supporting source: `evidence/sources/inventory_hud.java:21–35`; disassembly `inventory_hud.javap.txt:322–428,689–694`. Method ID: `hud-constructor`.

### 2. Default priority and discarded event payload

| Original declaration on B | Original bytecode proof | Source snapshot |
| --- | --- | --- |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Ljava/lang/Class;Ljava/lang/Runnable;)V` | PC **3** pushes 100; **5** invokes the three-argument overload. | `sources/native_module_base.java:229–232` |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Ljava/lang/Class;Ljava/lang/Runnable;I)V` | PC **17** adapts the captured Runnable to Consumer through bootstrap **15**; **22** loads priority; **23** passes class, Consumer, and priority to lifecycle support. | `sources/native_module_base.java:239–242` |
| Synthetic `ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | PCs **0,1,6** are only `aload_0`, `Runnable.run()V`, `return`; event argument local 1 is never loaded. | `sources/native_module_base.java:240–241` |

The synthetic adapter's complete descriptor is:

```text
(Ljava/lang/Runnable;Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V
```

Thus this refresh callback reads inventory state when invoked; it does not receive a slot list, timestamp, or stack from the event object. Priority 100 is the inherited argument value; no priority-ordering direction or actual bus registration is inferred. Disassembly: `native_module_base.javap.txt:1863–1920,3185–3194,3483–3487`. Method IDs: `runnable-default-priority`, `runnable-consumer-adapter`, `runnable-invoke-body`.

### 3. Conditional lifecycle storage, registration, and removal

In `S.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/lang/Class;Ljava/util/function/Consumer;I)V`, PCs **5–14** create/store the supplied priority/Consumer pair by class; **21–24** test the active field; **33** calls event-bus registration only on the active branch. Activation helper `RIRHHOCHICIOROCRROOOHROROOHOIC()V` retrieves stored class/Consumer/priority and registers at PC **86**. Deactivation helper `OIOHHCOCCIIHCCCOIOIIRCRHICCHCO()V` removes the stored class/Consumer at PC **78**.

The four-argument state-update overload combines local state, an optional gate, and the recursive parent gate at PCs **23–49**, then selects the activation/deactivation helpers at **73/80** on a state transition. The parent-gate helper recurses at **46** when a parent support component is absent and otherwise returns its active flag at **51**. Full descriptors and types for these longer overloads are preserved under `lifecycle-update` and `lifecycle-parent-gate` in the method evidence and result. Supporting source: `evidence/sources/event_support.java:67–99,119–139,150–155`. Method IDs also include `lifecycle-store`, `lifecycle-register`, `lifecycle-unregister`.

This establishes conditional registration/removal call paths. It does not establish the child's actual active state, successful bus delivery, lifecycle callback order, or observed teardown.

### 4. Main-inventory index to cache argument

`H.OOIRIIHOCOCOCHOIRHRIHIHCORIRHH()V`, disassembly `inventory_hud.javap.txt:481–578`; source `evidence/sources/inventory_hud.java:54–71`; method ID `hud-refresh`:

| PCs | Static behavior |
| --- | --- |
| **4–26** | Check current player and inventory for null. |
| **29–42** | On the checked-null path, `Arrays.fill(cache, null)` at **34**, set empty flag true at **39**, return. |
| **47–62** | Re-read player/inventory and call `bridge$getMainInventory()Ljava/util/List;` at **57**. |
| **63–78** | Set empty flag true; initialize `i=9`; compare against the current `List.size()` each iteration. |
| **83–116** | Obtain `list.get(i)`; preserve null; normalize a non-null stack to null if `bridge$isEmpty()Z` or `bridge$getStackSize()I < 1`. |
| **117–126** | Store the same local stack reference at `cache[i - 9]`; subtraction at **124**, `aastore` at **126**. No copy call intervenes. |
| **127–139** | For a non-null stored entry set empty false at **133**, increment i, repeat. |

For a stable 36-element main list, indices 9–35 therefore map to cache slots 0–26. That size is a **conditional illustration**, not a proven provider invariant. The loop has no explicit `min(size,36)`/array-length bound and no non-null-path tail fill. A shorter list can leave earlier cached tail references unwritten; a list larger than 36 can reach an out-of-bounds store. The empty flag is recomputed from visited entries, so it need not summarize any unwritten stale tail. No claim is made that such provider shapes occur at runtime. Null main lists, repeated-provider stability, mutation/thread behavior, and version-specific bridge implementations remain unresolved.

### 5. Cache index to renderer stack and position

`R.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` has full descriptor:

```text
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;FFZ)V
```

The method obtains the matrix context from its render-event argument at PC **1**, pushes it, and translates by the rounded incoming x/y coordinates at **13–24**. The empty flag causes an early matrix pop/return at **450–461** after background handling. Otherwise the loop reads `cache[j]` at **487**, then skips null/empty/count<1 at **490–516**. Method ID: `renderer-draw`; source `evidence/sources/inventory_hud.java:85–90,121–148`.

For a surviving stack, bytecode **524–536** computes `column=j%9`, `row=j/9`. It scales `(2.0f,2.0f,1.0f)` at **540–543**, then translates `(1 + column*17.75f, 0.5f + row*18.0f, 0.0)` at **548–568**. These are local transform calls in that order; framebuffer coordinates are not asserted.

At **588**, `bridge$getRenderItem` supplies the render-item receiver; **593/595** load the same matrix context and cached stack local; **597/598/599** load `0,0,true`; **600** invokes `bridge$renderItemAndEffectIntoGUI` with full descriptor:

```text
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR/RHRIIIOICIOOICOHOIHHIIRORHORIR;IIZ)V
```

The boolean's semantic name is not inferred; only literal `true` is established. Each item push is paired with a normal pop at **617** and a catch-all pop/rethrow at **623–632**. The exception table covers **[524,615) → 623**. This establishes per-item matrix cleanup around that protected region, not exception safety of the entire renderer or every GPU-state callback. Original disassembly: `inventory_hud_renderer.javap.txt:320–609`.

### 6. Visibility and shared render handoff

`R.CCHCCRIHHCROOCROOIHHOOORCOOHIO(Z)Z` returns visible when its incoming boolean OR `showEmpty` OR `!empty` is true. It sets dimensions `(0,0)` at PC **43** on the false path, and `(320,107)` at **53** on the true path. `showEmpty` has constructor default true, which does not prove a loaded/current user value. The renderer constructor passes `(2.0f,2.0f,TOP_LEFT)` to its superclass. Source: `evidence/sources/inventory_hud.java:22,76–80,158–167`; method IDs `renderer-constructor`, `renderer-visibility`.

The shared child predicate checks `isEnabled` at PC **1**, gets the child's HUD component, applies pass/component checks, invokes the HUD eligibility contract at **54**, then calls the paint helper at **66**. The paint helper reads component scale at **6**, scales at **23**, provides event width/height at **35**, obtains resolved component x/y at **43/49**, and passes `(renderEvent,x,y,incomingBoolean)` to the HUD renderer contract at **55**. The child draw method above is the concrete override attached in its constructor. Full identities: `shared-child-predicate`, `shared-draw-handoff`; source `evidence/sources/shared_hud_renderer.java:271–298`. This is a conditional static path. No event occurrence or execution frequency is proven.

## Exact refresh-event producer boundary

The saved complete main-JAR reference index reports 17,432 parsed classes and zero failed classes, with an input hash matching the disassembled JAR. The corrected parsed census uses **exact `target_owner == E`**, retaining **145 rows: 125 class literals, 20 field reads, zero invoke rows and zero explicit `new`/constructor target rows**. This is evidence about symbolic operands in that index, not proof that the event cannot be constructed or delivered.

Correction: `collect.ps1` initially saved a broad textual prefilter of **146 candidates** as `refresh-event-reference-census.csv`; it also retained the event's own `<init>()V` at PC 1, whose `invokespecial` target is the **base event**, not E. The old summary's `totalTargetRows=146` was therefore mislabeled. The original artifacts are retained for audit. **Use `refresh-event-target-census.csv` and `refresh-event-producer-boundary-v2.json`**; `refresh-event-excluded-source-rows.csv` identifies the one excluded row. The zero explicit-construction conclusion is unchanged.

No producer, tick/render cadence, emitter thread, construction/delivery ordering, or runtime activation was resolved. Reflection, native code, generic construction, event reuse, external/version JARs, and other delivery mechanisms are not excluded. There is no basis here for describing the refresh as a particular tick event or assigning a Fabric hook.

## Commands, measurements, and verification

Proof-producing commands actually run from `D:/projects/Lunar-client-crack`:

```powershell
& './decompiled/agent45-wave2/17-inventory-flow/collect.ps1'
& './decompiled/agent45-wave2/17-inventory-flow/analyze.ps1'
& './decompiled/agent45-wave2/17-inventory-flow/finalize.ps1'
```

The collection receipt `evidence/commands.json` expands every javap invocation, including `-version` and each exact binary owner. Executable: `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe`; reported version **21.0.11**. These are static archive/disassembly operations; no target class is launched. `evidence/analysis-command.json` records the analysis run. A prior Python availability attempt failed because `python` resolves to the unavailable Microsoft Store alias; all saved proof was collected with PowerShell/.NET and javap instead. No compilation or byte-for-byte source-recovery claim is made.

Measurements: **8 original class disassemblies, 20 exact method records, 33 passed static assertions, zero failed assertions, 17 initially pinned inputs unchanged plus one supplemental report unchanged, 145 corrected event target references, zero explicit construction targets**. Static assertions validate saved operand/default/adapter/slot/render evidence; they do not exercise the target or prove runtime behavior. `finalize.ps1` checks method ranges, method/source paths, JSON parsing, finding PCs, copied-source hashes, current protected-input hashes, event counts, artifact inventory, and result read-back. Its saved verification receipt is authoritative for those checks.

The analysis initially serialized javap line endpoints as three integers because of PowerShell expression precedence. Finalization corrects only that derived range metadata to two endpoints, checks the referenced declarations/descriptors, and records the correction in `evidence/method-range-correction.json`. Instruction offsets and original disassemblies are unchanged. The collector and analyzer refuse to overwrite their original evidence outputs; reproduce into a fresh owned attempt rather than rerunning them in place.

Exact changed-file list: `result.json:changed_files` and `evidence/artifact-manifest.json`. The manifest hashes every task artifact except itself. Supporting original readable paths/line ranges are preserved in each method record; local copies are under `evidence/sources/`.

## Confidence, remaining unknowns, and next action

Confidence is **high for the stated static operands/control flow**, supported by original-Code disassembly, exact descriptors/PCs, bootstrap linkage, matching input identity, and readable-source cross-checks. The event census's negative result is limited to exact symbolic targets in the matching complete main-JAR index. All runtime invocation, delivery, activation, and ownership flags remain false/unproven.

Next action: inspect supplied version-specific bridge/injection artifacts, if made available, for the exact event E's producer and dispatch boundary; then establish the main-inventory provider's shape/stability contract and refresh/render ordering. Parent cursor reset, sibling item diff/count behavior, loaded option values, world/disable cleanup of cached stacks, actual listener teardown, bridge boolean semantics, and framebuffer parity remain open. None is replaced with a guessed implementation here.
