# Task 21 — TITLES provider, argument and lifetime boundaries

Status: **new bounded static evidence obtained; concrete GUI bridge lifetime remains unresolved**.

This fresh attempt resolves the component/timing arguments at the Apollo-to-GUI bridge boundary, its ordering relative to the title event request, the reset option/default boundary, and the preview/live selection in the TITLES HUD. It does not establish runtime event delivery, concrete bridge field mutation, interpolation cadence, or timer decrement. No source recovery or admission is claimed.

## Scope and prior evidence

- Followed `decompiled/agent45-wave2/README.md` and `fabric-mod/docs/deobfuscation/README.md`.
- `fabric-mod/docs/MODULE-DEOBFUSCATION.md:203` leaves `ModTitles` at “event/UI integration required”. `fabric-mod/docs/generated/native-module-traces.csv:84` identifies the native TITLES owner but lists no direct bridge calls in the outer source. The relevant calls are in its nested class.
- `fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:51` describes Auto Text's title fades but leaves timing and teardown open. That is not evidence that Auto Text directly calls TITLES. The bytecode finding below retains this distinction.
- The existing owned directory contained `collect.ps1` and thirteen evidence files, but no completed `REPORT.md` or `result.json`. All fourteen partial files are preserved, with before/after hashes in `evidence/preservation-check.json`. Fresh evidence is confined to this `attempt-02/` directory.
- The retry instruction supplies baseline **667 identities, record017**. The shared README still says 663/record016. No admission baseline was used to choose a recovery target, and no manifest/admission was changed or revalidated.

Original JAR SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

`evidence/class-inputs.json` freezes the eleven selected original entries, their individual SHA-256 values, and the fresh full `javap -p -c -s -v` outputs. `evidence/inputs-before.json` freezes source/document inputs and javap itself before this attempt's disassembly. Documentation/navigation reads and the preserved partial attempt predate these fresh pins; no before-first-ever-read claim is made. Index inputs were separately hashed before extraction and verified afterward.

## Exact identities and descriptors

The following letters are local reference abbreviations, not proposed original names. Complete owner names also appear on every method witness in `evidence/method-witnesses.json`.

```text
M = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HIICRROROOHOHROORCHHCIIRRCIORC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HIICRROROOHOHROORCHHCIIRRCIORC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
R = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HIICRROROOHOHROORCHHCIIRRCIORC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
G = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/RHRIIIOICIOOICOHOIHHIIRORHORIR
A = com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRHHIHCRCCIORIOOIIHROOIIRHIOHH
E = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/CCIHRCIHIIRIRCCRORROORHRRRICCC
S = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
AT = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRRIRIIHRHHHCHCRIHCRROCOOCOICI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

Primary method descriptors, copied from original bytecode:

```text
H.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  (Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;FFZ)V
H.CCHCCRIHHCROOCROOIHHOOORCOOHIO (Z)Z
R.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  (Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;Lnet/kyori/adventure/title/Title;IFFFFZZZ)V
A.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC (Lcom/lunarclient/apollo/title/v1/DisplayTitleMessage;)V
A.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC (Lcom/lunarclient/apollo/title/v1/ResetTitlesMessage;)V
A.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  (Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;)V
A.RIOORIHRCOCCOHHHCOHCHCORICIIHR ()V
G.bridge$displayTitle
  (Lnet/kyori/adventure/text/Component;Lnet/kyori/adventure/text/Component;Lnet/kyori/adventure/title/Title$Times;FFF)V
G.bridge$clearTitle ()V
G.bridge$getTitle ()Lnet/kyori/adventure/title/Title;
G.bridge$titlesTimer ()I
G.bridge$getTitleScale ()F
G.bridge$interpolateTitle ()V
```

## Resolved handoff: message arguments and event ordering

In A's synthetic static `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DisplayTitleMessage)` callback, PC 9 decodes `getAdventureJsonMessage()` into a `Component`. PCs 13–17 return when it is null. For the nonnull path:

| Argument | Original PC operands and result |
| --- | --- |
| First component | PCs 26–37 compare against `TitleType.TITLE_TYPE_TITLE`; matching component at 33, otherwise `aconst_null` at 37. |
| Second component | PCs 38–49 compare against `TITLE_TYPE_SUBTITLE`; matching component at 45, otherwise null at 49. |
| Times | Getters at 51/58/65 are `getFadeInTime`, `getDisplayTime`, `getFadeOutTime`, each `()Lcom/google/protobuf/Duration;`. Conversions at 54/61/68 use `NetworkTypes.fromProtobuf:(Lcom/google/protobuf/Duration;)Ljava/time/Duration;`; PC 71 calls `Title$Times.times:(Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;)Lnet/kyori/adventure/title/Title$Times;`. |
| Three floats, in order | PC 75 `getScale:()F`; 79 `getInterpolationScale:()F`; 83 `getInterpolationRate:()F`. No arithmetic or local clamping intervenes before the bridge call. |
| Setter boundary | PC **86** invokes the complete `G.bridge$displayTitle` descriptor above. |

A type unequal to both enum constants supplies two null components but still reaches the setter after the nonnull decoded-component check. The adapter does not itself provide a fallback type.

Only **after** the setter returns does PC 95 test for `TITLE_TYPE_TITLE`. That branch requests an E event using the Class/Supplier call at **PC 109**. A's `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` factory has descriptor `(Lnet/kyori/adventure/text/Component;)Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/CCIHRCIHIIRIRCCRORROORHRRRICCC;`; its PC 8 constructs E with the decoded component and the original `APOLLO` enum constant. Bootstrap #3 binds that factory. This proves the local handoff/order on normal return, not that the supplier is invoked or a listener receives the event. It does not turn E into the source of the setter arguments.

The outer message handler's full descriptor is `(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V`: PCs 3/17 call `unpack:(Ljava/lang/Class;)Ljava/util/Optional;`, and 11/26 call `Optional.ifPresent:(Ljava/util/function/Consumer;)V`. Bootstrap #1 selects the display callback; #2 selects the reset callback. These are static callback bindings, not evidence of a received network message.

Evidence: W05; `evidence/apollo-title-adapter.javap.txt:288–487`; readable A source lines **42–55**. This adds exact arguments and local ordering beyond the existing integration-required ledger.

## Resolved reset boundary: unconditional message vs conditional event

The reset-message callback calls `A.RIOORIHRCOCCOHHHCOHCHCORICIIHR:()V` at **PC 1**, without reading the switch option. The helper calls `G.bridge$clearTitle:()V` at **PC 8**.

For S, A's constructor `()V` loads S at PC 7, captures `this` at 9/10 and calls `handle:(Ljava/lang/Class;Ljava/util/function/Consumer;)V` at 15. Bootstrap #0 names the exact S callback descriptor above. Within that callback, PC 7 reads `Options.get:(Lcom/lunarclient/apollo/option/Option;)Ljava/lang/Object;` with `TitleModule.CLEAR_TITLE_ON_SERVER_SWITCH`; PC 18 skips clearing when false; PC 22 calls the same helper when true.

`com/lunarclient/apollo/module/title/TitleModule.<clinit>:()V` supplies **false**: PC 37 `iconst_0`, PC 38 `Boolean.valueOf:(Z)Ljava/lang/Boolean;`, PC 41 `defaultValue:(Ljava/lang/Object;)Lcom/lunarclient/apollo/option/OptionBuilder;`, and PC 56 stores `CLEAR_TITLE_ON_SERVER_SWITCH`. This is the declared default, not proof of the effective current option value or event production. No unconditional server-switch clear is inferred from the option name.

Evidence: W06–W09; `evidence/apollo-title-adapter.javap.txt:244–257,310–355,467–482`; `evidence/title-module-options.javap.txt:151–180`; readable A **58–65**, `com/lunarclient/apollo/module/title/TitleModule.java:19–23`.

## Resolved preview/live split and timing units

W02 verifies that H's last boolean parameter selects different providers. True takes `M.CHHCOHHIORCHIIIRHOIHRIIOIIIOII:Lnet/kyori/adventure/title/Title;` at **PC 63** and fixed timer **30** at **PC 99**. False takes `G.bridge$getTitle` at **81** and `G.bridge$titlesTimer` at **116**. The selected title is null-checked at PCs 88–93; it and the timer are passed to the wrapper at 136. The true branch is also guarded by the `showInHudEditor` setting at PCs 21–42. The native source and settings make “preview” a supported description of this branch, not a guessed parameter name.

W03 verifies the eligibility boundary separately: true requires the setting and a nonnull preview field; false requires a nonnull bridge title and bridge timer **> 0** (PC 89 `ifle 96`). Do not confuse this predicate with the paint method: the paint method itself does not repeat the timer-positive check.

M's private `OIOOIROOHRRCIOHORCRRCCHRHROORI:()V` builds the preview from four option values and writes the preview field at **PC 86**. It constructs durations using 0/30/0 at PCs 66–77. Bundled `net/kyori/adventure/util/Ticks.duration:(J)Ljava/time/Duration;` multiplies by **50L** at PC 4 and calls `Duration.ofMillis:(J)Ljava/time/Duration;` at 5, so the preview's declared times are 0/1500/0 milliseconds. This is not evidence that its timer counts down: H supplies a fresh literal 30 for each preview paint.

M's `HIHIOORROORIICRIHCRIIHRRHIRHOR:(Z)V` calls the builder at PC 5 only when the argument is true and returns at 8 otherwise. Its false branch performs no local clear. Callback setup and bootstrap handles in `titles-module.javap.txt:539–603,680–720,807–836` also bind the four option callbacks to this builder; registration does not prove invocation or teardown.

In R's full descriptor above, the first boolean (local 8) is the forwarded preview flag. PC **35** jumps over all fade calculations for true, retaining alpha 255. For false, fade-in/stay/fade-out each use `Duration.toMillis:()J`, integer division by **50L** (PCs 59/76/93), then `l2i`. These are truncating conversions, not rounding or direct protobuf integers. The renderer computes `u = (float)timer - context.ORRIRICIRCHIIOCIROCORIOIOIRHIR:()F`; this attempt identifies that exact float getter without claiming its runtime cadence.

For non-preview rendering, it begins with alpha 255, then applies the observed calculations:

```text
if timer > fadeOutTicks + stayTicks:
    alpha = (int)(((float)(fadeInTicks + stayTicks + fadeOutTicks) - u) * 255f / fadeInTicks)
if timer <= fadeOutTicks:
    alpha = (int)(u * 255f / fadeOutTicks)
alpha = clamp(alpha, 0, 255)
draw only if alpha > 8
```

PCs 103/135 delimit the two conditions, 156 clamps, and 165 skips drawing for alpha <= 8. No extra zero-duration guard is present on these divisions. Preview bypasses them. Scale begins at 1; only non-preview titles equal to `G.bridge$getTitle()` use `G.bridge$getTitleScale()` (PCs 225–249). Equality is `Object.equals`, not a proven identity comparison. This does not establish the interpolation algorithm behind the scale.

Finally, `com/lunarclient/apollo/network/NetworkTypes.fromProtobuf:(Lcom/google/protobuf/Duration;)Ljava/time/Duration;` uses `getSeconds:()J` at 1, `Duration.ofSeconds:(J)Ljava/time/Duration;` at 4, `getNanos:()I` at 8, and `Duration.withNanos:(I)Ljava/time/Duration;` at 11. Thus the provider path hands Java durations to the bridge before the downstream renderer's 50 ms conversion. Neither an input-validation policy nor timer initialization is supplied by this converter.

Evidence: W01–W04, W10–W11, W13. Supporting readable source: M/H **43–44,56–59,68–72,97–119,123–138**; R **29–64**; `com/lunarclient/apollo/network/NetworkTypes.java:79–80`. M/H and R source paths are `decompiled/render-complete/readable/` plus M and R above plus `.java`; H is nested in M's source. No readable `Ticks.java` was available at the attempted path; its claim uses original bytecode alone. Source ranges here refer to the readable navigation files, not the original class debug line numbers.

## Auto Text does not supply a proven direct TITLES call

AT's `OOOIOHCCCRHHIIRHHIORRIOIRORICO` has descriptor `(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V`. When its locally computed alpha exceeds 8, it calls **G.bridge$clearTitle at PC 204**, then the font bridge's String overload **bridge$drawString at PC 307**. The complete captured AT class has no symbolic reference to the TITLES owner package. Therefore this inspected path proves a clear request and its own text draw, not a direct invocation of M, H or R. Shared access to GUI title state cannot fill that missing edge. No claim about hidden/reflection/native calls or relative callback ordering is made.

Evidence: W12, `evidence/auto-text-actions.javap.txt:912–1066`; readable AT source **94–133**. Investigation of AT's full queue lifecycle remains outside this Titles report.

## Remaining boundary and confidence

**High confidence for these static operands and local branches; unresolved for runtime ownership and lifetime.** The frozen existing methods index contains six exact G declarations, all `ACC_PUBLIC|ACC_ABSTRACT`, `has_code=false`. Fresh `evidence/gui-bridge.javap.txt` confirms those declarations. The name filter also finds an unrelated `bridge$getTitle:()Ljava/lang/String;`; it must not be conflated with the Adventure Title getter. The extracted reference file has twenty candidate rows; exact owner filtering retains fourteen G reference rows and four M preview-field rows. The other two are an obfuscated name collision and the unrelated String title getter. There is one exact preview-field write, in W01.

No `bridge$interpolateTitle` reference is present in the frozen reference extract. That is an index-bounded negative result, not proof that external/generated/native code never calls it. Without the concrete version bridge implementation, this attempt cannot prove how `bridge$displayTitle` handles null component slots, preserves another title part, initializes the timer, replaces times, clears fields, decrements on ticks, or applies interpolation. Runtime activation, server-event production, listener teardown, version gates, render ordering and framebuffer fidelity are also unproved.

**Next action:** inspect a supplied repository-local concrete implementation of G (or the version injection that creates it), then trace its setter, clear, decrement and interpolate bodies with original descriptors/PCs. Do not substitute Minecraft conventions or Auto Text's independent counter for those missing bodies.

## Commands, checks and inventory

- Fresh capture: `& './decompiled/agent45-wave2/21-titles-flow/attempt-02/capture.ps1'`. Twelve javap invocations including `-version`; **all twelve exit 0**, version **21.0.11**; eleven selected class entries. Exact argv, per-command times, exit codes and output hashes are in `evidence/command-receipts.json`.
- The capture script subsequently exited **1** during final cross-drive path resolution. It had already saved all disassemblies, hashes and extracts. `evidence/capture-run.json` records that failure. No capture was replayed.
- Recovery: `& './decompiled/agent45-wave2/21-titles-flow/attempt-02/verify-capture.ps1'` succeeded: **17 frozen input files, 2 index files, 14 preserved partial files, 11 original entry/disassembly pairs; zero failed preservation checks**. See `evidence/verification-receipt.json` and `preservation-check.json`.
- `verify-findings.ps1` first exited **1** on W06 because PowerShell flattened a single expectation array. Its exact failed script is preserved as `evidence/verify-findings-first-attempt.ps1`, hash `03e4768d635ce6a668075375bc32a20af62b852763c0855f3112e51427ae8df6`; `evidence/findings-first-run.json` records the failure. The helper was corrected without changing captured bytecode.
- The corrected `& './decompiled/agent45-wave2/21-titles-flow/attempt-02/verify-findings.ps1'` succeeded: **13 exact methods / 67 PC operands** checked. Full source owner, method, descriptor, evidence line ranges and actual operands are retained per witness in `evidence/method-witnesses.json`; receipt in `evidence/findings-verification-receipt.json`. These checks do not execute or semantically verify target classes.
- `& './decompiled/agent45-wave2/21-titles-flow/attempt-02/finalize.ps1'` writes and rereads the exact created-file inventory and verifies its hashes. `inventory.json` lists every newly created path and hashes all payloads; it explicitly excludes the two inventory/check ledgers from their own recursive hash coverage. `inventory-verification.json` pins the inventory hash, JSON readability, input preservation and file verification result.

All new artifacts are inside `decompiled/agent45-wave2/21-titles-flow/attempt-02/`. There were no shared edits, nested agents, network access, target/native/client execution, dependency installs, Gradle runs, new classfiles, admissions, commits, resets or private-file reads. Original-source identity, whole-client readiness and runtime equivalence are not claimed.
