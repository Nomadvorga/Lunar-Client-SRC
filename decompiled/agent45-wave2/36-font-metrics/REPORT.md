# Task 36 — font metrics dependency and source representation probe

Status: **STATIC_DEPENDENCY_RESOLVED; SOURCE_RECOVERY_BLOCKED**. One concrete glyph-width producer/consumer and initialization boundary is now backed by original bytecode. The isolated dependency probe compiles, but unchanged strict comparison fails. **0 newly recovered/admitted classes; 0 complete source owners recovered.**

All new files are confined to `decompiled/agent45-wave2/36-font-metrics/`. No shared source, admission, old candidate, or shared build output was edited. No nested agents, network, dependency installation, Gradle run, client/target/native execution, or global source/parse scan was used.

## Inputs and selection

Read the wave README, the deobfuscation README, `RESOURCE-LOADING.md`, and the existing `text-font-rendering-v11` and `text-font-rendering-v11-retry` failures. The earlier renderer failed on namespace collisions, duplicate nested names, malformed locals, and record output; the retry also retained glyph-bridge and MIME-helper failures. Those sealed artifacts were only read and hash-checked.

Reconstructed the identities referenced by `coordinator-admissions-v10/admissions-016.json`: **663 unique admitted identities**. The five selected original entries have **zero overlap**. See `attempt03/admission-preflight.json` and its pinned input manifests. This is a selection check, not a new audit or change to the admission chain.

Selected package, abbreviated below as `P`:

```text
com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/
```

- Base atlas owner: `P` + `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
- Renderer: `P` + `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`.
- Probe identity: base owner + `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.

The exact internal names, hashes, and complete two-class base / three-class renderer closures are in `attempt03/original-entry-hashes.json`; both raw CFR source files are preserved byte-for-byte under `attempt03/source-snapshots/`. No renderer/base implementation was replaced by a stub.

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

## New bytecode-backed result

`analysis/selected-methods.json` contains full owner-associated declarations, JVM descriptors, saved javap locations, and instruction lists. `analysis/flow.json` records source paths/lines and confidence. Offsets below are method-relative original Code offsets, not decompiler line numbers.

1. **Padded storage versus logical width.** Base atlas method `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Font, boolean, boolean, GlyphMetrics[]) -> BufferedImage` calls `FontMetrics.getStringBounds(String.valueOf(char), Graphics)` at **194**, calls `Rectangle2D.getBounds()` at **203**, reads integer rectangle width at **206**, adds **8** at **209–211**, and stores glyph `width:I` at **212**. The object is published to the array at **312**. Raw base source lines **108–134** agree. Width is based on the integer bounding rectangle; it is not the unrounded rectangle width or `charWidth`.

2. **Measurement depends on existing metric entries, not a texture-ready flag or lazy loader.** Renderer `HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(Ljava/lang/String;)F` returns 0 for null at **0–5**, starts with the base metric array at **8–12**, skips out-of-range and null entries at **169–189**, and accumulates `width - 8 + ROCHHRHICIRHCHCHCIHCHOHRCOCCCI` using integer operations at **192–207**. Only after accumulation does it convert the total to float and divide by 2 at **214–218**. The base constructor allocates **256** initially null entries at **11–17**, with spacing **0** at **25–27**. This measurement method contains no loader call. Therefore a freshly constructed renderer with no intervening loading/mutation measures supported ordinary characters as zero; this is a static implication, not an executed test. Raw renderer lines **339–375** and base lines **35–43, 178–184** support the boundary.

3. **Preserve the original format-code operand.** In that same renderer measurement method, `String.charAt(i)` is stored in local 8 at **35–41**; the section-sign test is **43–48**. At **58–62**, `"0123456789abcdefklmnor".indexOf(...)` receives **local 8 itself**, i.e. `§`, not the following character. The result is -1, so **67–80** always takes the less-than-16 branch, clears both style flags, and bypasses the bold/italic array-selection branches. The method increments past the format pair at **163**, then through the loop increment at **208**. A trailing `§` does not cause another `charAt`. The suspicious raw source line **353** is faithful to this bytecode; changing it to the next character would change observed original behavior. This is the concrete source-repair decision closed by the task.

4. **Initialization does not use texture success as its guard.** Base `RCIHRICHIRHCOOIRICRHORCRCCCCHR()Z` returns immediately when the Font field is non-null (**1–8**), assigns the Font at **160**, deletes the prior texture at **175**, and calls atlas/upload at **201**. Renderer initialization has the same non-null guard (**1–8**) before its superclass call (**10**) and style-atlas scheduling (**19**). Raw base lines **56–82** and renderer lines **53–61** agree. Font assignment precedes atlas work; no retry/success guarantee or concurrent publication safety is inferred.

This extends `RESOURCE-LOADING.md` beyond its loading/fallback/upload description. No asset count or registration inventory was repeated. Confidence is high for these selected bytecode operands/control-flow implications; runtime activation remains unproven.

## Isolated compiler and strict experiment

The 17-line source under `experiments/leaf-source/` retains the exact original **binary identity**, the four original public `I` fields, and public `()V` constructor. It represents the dependency as a top-level class whose Java identifier contains `$`, avoiding the otherwise illegal equal outer/inner simple names. It does not fabricate the outer owner or any renderer methods.

This is explicitly a **representation probe**, not a complete recovered source unit. Its source deliberately lacks the unavailable `lombok.Generated` annotation; no substitute annotation was invented. That omission remains visible to the unchanged strict oracle. Nesting metadata is also not synthesized or restored.

Toolchain: `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot`, `javac 21.0.11`. Target compilation options:

```text
--release 17 -proc:none -Xlint:all -Werror -encoding UTF-8 -g:none
-classpath <owned empty-input> -sourcepath <owned empty-input>
-d <owned leaf-evidence/classes> <exact leaf source>
```

Full executable paths, argument arrays, working directory and numeric exits are in `experiments/leaf-evidence/commands.json`. Compiler stdout/stderr are saved and both empty. No original-JAR dependency classpath or annotation processor was used for this leaf.

| Measurement | Result |
| --- | --- |
| Target javac exit | 0, no warnings/errors |
| Emitted target identities | 1, exact original glyph-metrics binary name |
| Unchanged verifier tool compile | Exit 0; tooling output isolated from target output |
| Strict verifier | Exit 1: selected 1, MATCH 0, MISMATCH 1, UNRESOLVED 0 |
| Strict differences | Exactly 3 facts, listed below |
| Original selected closure entries not compiled | 4 (including the base owner) |
| Complete owners recovered / admissions | 0 / 0 |

The unchanged `resolved-class-structure-v1` verifier reports exactly:

```text
class/InnerClasses
class/NestHost
method/["<init>","()V"]/RuntimeInvisibleAnnotations
```

There are no compared field/member/descriptor/constructor-Code differences. This narrows the leaf's blocker to class/constructor metadata, rather than glyph arithmetic or a hidden implementation dependency. It does **not** turn the partial leaf into an acceptable owner or establish source-text/runtime equivalence. Raw strict output is preserved in `experiments/leaf-evidence/strict.json`; readable extracted facts are in `analysis/strict-summary.json`.

Original leaf: **749 bytes**, SHA-256 `ed5a9ec061bdb9705175608547eeb7983ae50b06121502389bef0f3464fb2f01`.

Emitted leaf: **416 bytes**, SHA-256 `b8d7ccd030a89d47f5f843a19089948adae0b31693116e7da2ab65478499cb92`.

## Commands, preserved failures, and verification

Main commands actually run from the repository root:

```text
node decompiled/agent45-wave2/36-font-metrics/inspect.cjs
node decompiled/agent45-wave2/36-font-metrics/probe.cjs
node decompiled/agent45-wave2/36-font-metrics/analyze.cjs
node decompiled/agent45-wave2/36-font-metrics/seal.cjs
```

The collector invokes only JDK version commands and five exact-class `javap -p -c -s -v` commands; full commands and exits are in `attempt03/commands.json`. The probe's single target compilation, tool compilation, strict comparison, and emitted-class javap command are in its own receipt. Additional bounded read-only Node snippets inspected admission-manifest shapes, method headers, and strict difference facts.

The collector initially failed closed at admission counts **643** and **662**, before any target compile or extraction. The different manifest row shapes were then handled explicitly, giving the expected **663**. Prior collector source and failure descriptions remain under `attempt01/` and `attempt02/`; they were not overwritten by successful evidence. A Python availability check returned the Windows Store alias failure; Node was used without installation.

`analysis/validation.json` reports **24 exact original instruction assertions** and **59 recorded input hash/size comparisons**, all passing. Protected inputs include the JAR, old candidate failure artifacts, raw sources, admission manifests, guides, unchanged verifier, and probe source. These pins were captured after orientation reads and before the experiment; they are not retrospective proof of first-read timing. Final readback also checks report/result presence and emits an exact owned-file inventory.

Changed/new files: `REPORT.md`, `result.json`, `inspect.cjs`, `probe.cjs`, `analyze.cjs`, `seal.cjs`, plus the exact files listed in `inventory.json`. Generated artifacts are limited to owned source snapshots, five original class extracts/javap outputs, input/command receipts, the probe source/emission/tooling, strict diagnostics, and derived analysis. No file outside the owned directory was intentionally written.

## Remaining boundary and next action

The source-level decision is now explicit: preserve the section-sign operand in width measurement; do not apply a conventional-looking formatting fix there. For recovery, continue with a complete base owner representation that preserves its original two-class closure, nesting metadata, and constructor annotation, then require an unchanged full-owner strict pass. The current top-level-dollar leaf must not be admitted or treated as that dependency's complete recovery.

Actual font-platform measurements, caller loading order, resource/texture success, concurrency, full font-owner compilation, and client readiness remain unknown. New static proof **was** obtained; new class recovery **was not**.
