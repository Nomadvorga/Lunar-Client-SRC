# Task18 — bounded CPS input/list/window contract

Status: **PROVEN_STATIC_BOUNDED**. One result; original bytecode evidence obtained. Scope is CPS only. No COMBO/COOLDOWNS recovery, implementation, admission, shared edit, network access, nested agent, or target/client execution was performed.

The CPS `ignoreCancelledClicks` Boolean selects between two already-maintained left-count lists. The filtered list is populated by the input callback's player/item-use check, **not by a read of the event's cancellation flag**. Its one-second window is enforced by a separate cleanup-event callback using a strict older-than comparison; the HUD reads list sizes without pruning. These are local static contracts conditional on callback delivery, not proof that a physical click reaches them or that cleanup happens at a particular frequency.

## Starting evidence and what this adds

- `fabric-mod/docs/MODULE-DEOBFUSCATION.md:113–136` already marks `ModCps` as requiring input event integration. `fabric-mod/docs/deobfuscation/README.md:186–207` asks for remaining argument flow and original Code review.
- `native-module-traces.csv:17` already identifies the native CPS owner and the option keys. This report does not count that mapping as a new result.
- `event-registration-flow/registration-sites.csv:51–52` already proves the resource's two static Class/callback bindings. Both remain registration argument evidence, not executions. This report joins them to the original callback bodies and follows the Boolean, list selection, clock predicate, and HUD value arguments.
- `HUD-EVENT-FLOWS.md:3–14,88–113,204–214` distinguishes shared HUD render/input helpers from module-owned listeners and explicitly leaves emitter cadence and activation open. CPS's collector event below is not the shared chat click/scroll event discussed there. `REMAINING-MODULE-FLOWS.md:35` was inspected; its cooldown producer/expiry questions are outside the chosen result.

Numbered guide excerpts are saved in `evidence/guides/`. Input hashes are in `evidence/input-manifest.json`. No coverage/admission flags in those shared files were changed.

## Exact identities and descriptor convention

The report uses these labels only to shorten prose. Original identities are unchanged; all complete owners are also in `evidence/identities.json`.

```text
R = com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
M = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCIOCRRHIIRIROIHICIROOIIHCHIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCIOCRRHIIRIROIHICIROOIIHCHIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
I = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
T = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC
D = com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
S = com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
Q = com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
B = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
```

`evidence/verified-sites.json` contains the **full original owner, method name, full JVM descriptor, bytecode PCs/opcodes/operands, original class SHA-256, disassembly lines, and readable source path/lines for every evidence group below**. PCs are original JVM instruction offsets, not decompiler line numbers. The source ranges below refer to the original readable files, not to LineNumberTable entries or to the extra header in the saved numbered copies.

The two overloaded resource callbacks have these complete descriptors:

```text
R::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)V

R::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC;)V
```

## Registration, delivery, and paint are separate paths

| Stage | Original bytecode evidence | Bounded interpretation |
| --- | --- | --- |
| Collector callback preparation | `R::<init>()V`: T literal PC38, lambda PC41/CP42/bootstrap0, `handle` PC46/CP28; I literal PC50, lambda PC53/CP43/bootstrap1, `handle` PC58/CP28. Bootstrap handles point to the two full descriptors above. Source R:26–30. | Two bound Consumers capture R. This is already indexed static binding evidence, not an OS input registration or a delivered event. |
| Default and staging | `D::handle(Ljava/lang/Class;Ljava/util/function/Consumer;)V`: PC3 pushes **100**, PC5 delegates to `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/lang/Class;Ljava/util/function/Consumer;I)V`; that method PCs4–7 forwards Consumer, priority, Class to S. `S::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/util/function/Consumer;ILjava/lang/Class;)V`: record constructor PC11, `List.add` PC14. Source D:169–175; S:24–26. | The missing explicit priority in the table resolves locally to 100. Calling `handle` stages a record; it does not invoke the Consumer. Priority is not a duration. |
| Conditional bus registration | `D::OOIIOIIHOIIOOCHIHCIOCCCCCCIORO()V` PC4 calls S's registration loop. `S::OOICHOCHRCRCHIOROIHIHOCRCOOCCC()V` PC30 calls `Q::register()V`; Q PCs4/8/12 load Class/Consumer/priority and PC15 calls `B::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Ljava/lang/Class;Ljava/util/function/Consumer;I)V`. Source D:38–43; S:32–36,62–64. | There is a static activation-to-registration route. This does not prove CPS/resource retention or that this activation path executes. |
| Available generic delivery routine | `B::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Ljava/lang/Class;Ljava/util/function/Supplier;)Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;`: PC5 looks up the supplied Class key; PC20 obtains the event; PCs67/76 retrieve/invoke a Consumer. Source B:202–231. | This particular routine has no `isCancelled` read. No producer here binds I or T to this overload. It is not proof of the actual mouse delivery route, ancestor delivery, ordering, successful callbacks, or a global cancellation policy. |
| CPS HUD component/value path | `M::<init>()V`: resource dependency request PC95; nested HUD construction PC108/113, component attachment PC116. `H::ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Z)Ljava/lang/String;`: PCs65/68/71 obtain/unbox the option; PC74 calls left selector; PC107 calls right getter. Source M:22–27,57–71. | Component/value calculation consumes the collector. It is not input registration and does not establish new click delivery. Shared selection/paint remains the guide's separate gated path. |

There are **zero direct `new I` / `I.<init>` and zero direct `new T` / `T.<init>` instruction operands** in the supplied 1,139,661-row reference index. The complete exact-owner filter retained 40 target references to I and 145 to T. This is an index-scoped negative result, saved in `event-producer-boundary.json`; injected, reflective, external, native, or runtime-generated producers are not ruled out. T is therefore called the **cleanup event** here, without assigning it a proven tick rate.

## The one bounded result: CPS filtering and window semantics

R owns three `LongList` fields, each with descriptor `Lit/unimi/dsi/fastutil/longs/LongList;`:

| Role in this report | Original field | Evidence |
| --- | --- | --- |
| Raw button-0/left list | `HOIRHOCICIHOHCRHCIHROCHRROCHRC` | R input PC33/37; left selector PC17/20 |
| Player/item-use-filtered button-0/left list | `CICOOORHHHHIRRHCIOHOROCCCHHRRI` | R input PC61/65; left selector PC5/8 |
| Button-1/right list | `HCOIROORHCRCCRHOHCCHIICCOCORCO` | R input PC80/84; right getter PC1/4 |

**Input:** In R's I callback, `bridge$getCurrentScreen` is read at PC3; PC8 exits if non-null. The input state is read at PC12, compared with the actual `DOWN` enum field at PC15, and rejected at PC18 otherwise. PC21 reads `System.currentTimeMillis()J` once and PC24 stores that timestamp. The button getter at PC26 routes button **0** to the raw list (`add(J)Z` PC37). The filtered list adds the **same timestamp** at PC65 only after the player-null check at PCs43/46 and the `bridge$isUsingItem()Z` check at PCs52/57. The player provider is called again at PC49 rather than cached; this is not a proof about transient provider/exception behavior. Button **1** is selected at PCs72/75/76 and appended at PC84 independently of the filtered-left test. Other button values append to none of these three lists. Source R:38–51.

I's original constructor is `<init>(IILcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V`: first int is stored at PC6 and returned by `HHCRHOORHRRCIHIHORIROOIOCCRCRI()I` at PCs1–4; the third parameter is stored at PC16 and returned by `CCCHIHHCOHOROHIHOCROOCCOCROOIO()Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;` at PCs1–4. The collector does not read the second int or `isCancelled`. Source I:24–44. The upstream production of these argument values is still open.

**Option argument:** `M::<init>()V` PCs61/63/67/70 establish `ignoreCancelledClicks` with constructor argument **false** and assign `IOHIRHOIOIRCHRIROHCOICIHRHHCII`. This proves the native construction argument, not a loaded user/server value. H's string method reads that exact field at PC65 and passes the unboxed Boolean to `R::OHRRICRIICRHOHORRHRRRCCOHHROIH(Z)I` at PC74. The selector branches at PC1: **true** returns filtered-list `size()I` at PC8; **false** returns raw-list `size()I` at PC20. The right getter, `CHCCORRHHHOCRHCORHRIROHRCCCHCH()I`, returns the right-list size at PC4 without that argument. Source M:20,61–64; R:61–63,73–75. Thus the option changes which left history is read; it does not install a different input listener or suppress collection into the other lists.

**Window:** `R::COCOIIIHIRCIHIRRROHHRIRIHHOOCR(J)Z` is the original synthetic predicate. PCs0/1/4/7/8 perform `timestamp` versus `System.currentTimeMillis() - 1000L`; PC9 `ifge 16` returns **false** for equality/newer, while PC12 produces **true** for strictly older timestamps. The predicate is linked by `R::<clinit>()V` invokedynamic PC0/bootstrap2 and stored at PC5. The T callback calls `LongList.removeIf(Ljava/util/function/LongPredicate;)Z` at PCs7/20/33, once per list. Source R:24,32–36.

The wall clock is read inside **each predicate invocation**, not once for a whole cleanup sweep. At a predicate call with synthetic `now=10000`, timestamp `9000` survives; `8999` is removed. The six saved cases include ages −1,0,999,1000,1001,2000 ms. They are local interpretation of the captured ten instructions, not execution of a target class or a client test. No monotonic clock, 20-Hz cadence, timer thread, or exact expiry at each rendered frame is established.

**HUD read and paint boundary:** Both count getters are only size reads; neither prunes or reads time. H calls them in `(Z)Ljava/lang/String;` and passes their boxed values through module synthetic accessors at PCs80/113 into inherited `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;`. The returned display value is therefore not certified here to equal the supplied raw default under all overrides. The right value is read at PC107 **before** the `rightClick` display gate at PCs131–145 can replace the string with empty text. Source M:61–70; full synthetic accessor bodies are in `javap/module.txt:389–411`.

H's divider-paint method is `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;FFZ)V`. Its `rightClick` branch at PC13 gates the divider; the same ignore Boolean is read at PC20, stored at PC29, and supplied to the raw resource selector at PC59 for width calculation. This paint path contains no list addition, removal, or clock read. Source M:74–91. A paint after the threshold can therefore still read an old list entry if no cleanup callback has run; this is a conditional consequence, not an observed runtime schedule.

For the adjacent right-click lifecycle boundary, M's constructor attaches a setting Consumer at PCs125/130. Its target `M::lambda$new$0(Ljava/lang/Boolean;)V` ignores the Boolean and calls `R::ICOCCICOOROOHCRHOIIOIOOOCCORIR()V` at PC4; that method clears only the right list at PC4. Source M:27; R:69–71. The Consumer body and link are proven; actual setting-notification invocation is not. No blanket enable/disable/world-reset claim is made.

## Verification, measurements, and files

- Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- JDK tool: `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe`, version **21.0.11**, options `-p -c -s -v -classpath lunar-original.jar <exact original binary name>`. It reads class bytes; supplied classes were not launched. This is a flow analysis, so no candidate compiler or strict recovery oracle was run and no recovered identities are claimed.
- Captured 11 original class disassemblies and their entry-byte SHA-256 values. Numbered source copies and source hashes are retained. The resource hash is `c02825e3407e9d92bc1a760ab24d6d313f84deb3b82144655f2c1ffab36b05ba`; module hash `77582ff192148ce7d1f0105acfc34de476a9bb7f842ed2ef3705200d4f965810`; nested HUD hash `2edd9e2d03def37b47cd4b02b896e825446863a6b74d02457c7c42658e0570dc`.
- Selected and checked **117/117** method declarations/instruction counts across those 11 classes against the existing method index; 2 existing registration/lambda joins; 10 existing invokedynamic sites. Selected reference evidence has 392 rows. `evidence/verification.json` records **PASS, 611 assertions, 22 evidence groups, 6 interpreted threshold cases**, with target classes executed **0**. These are static consistency checks, not runtime reachability or behavioral parity tests.
- `evidence/verified-sites.json` is the machine-readable descriptor/PC/source ledger; `capture-manifest.json` holds original class/source/disassembly hashes; `input-manifest.json` holds guide/index input hashes; `index-selections.json` retains exact owner filters and original CSV file lines; `event-producer-boundary.json` retains bounded negative counts; `window-boundaries.json` retains interpreted examples; `SHA256SUMS` seals owned output files except itself.
- Every created/modified file is enumerated exactly in `changed-files.txt` and `result.json`. All are below `decompiled/agent45-wave2/18-cps-combo-flow/`. No shared output, source, admission, or existing sealed candidate was edited.

Commands actually run from `D:/projects/Lunar-client-crack`:

```powershell
python --version # unavailable; no Python script was executed or installed
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe' -version
& './decompiled/agent45-wave2/18-cps-combo-flow/capture.ps1'
& './decompiled/agent45-wave2/18-cps-combo-flow/capture.ps1' -Only handler_record,event_bus
& './decompiled/agent45-wave2/18-cps-combo-flow/collect-index.ps1'
& './decompiled/agent45-wave2/18-cps-combo-flow/verify.ps1'
& './decompiled/agent45-wave2/18-cps-combo-flow/seal.ps1'
```

The complete per-owner javap command expansion is saved in `evidence/capture-commands.txt`; the one-off header/source/guide reads and dedicated grep/glob calls were read-only. The first capture's console summary displayed null JAR/version fields due to selecting properties from an ordered dictionary; its saved manifest was inspected and already contained the correct values. Only that console formatting was corrected before the supplemental two-class capture; the nine completed disassemblies were retained.

## Limits and next action

Confidence is **high for the local original-bytecode contract**, conditional for linking the inherited/shared HUD route, and **unproven for runtime delivery/activation/cadence**. In particular, the option name does not prove a global cancellation policy; resource retention, producer hooks, callback exceptions, thread scheduling, final inherited value overrides, disable/re-enable list history, and actual frame output remain open. No screenshots, profile/user input, server state, or runtime observations were obtained. No whole-client readiness, complete behavioral review, source identity, or Fabric parity is claimed.

Next bounded proof: inspect repository-supplied hook/injection metadata for the external construction and emission of I and T, including actual button/state arguments and the cleanup cadence. Bind that producer to the applicable bus overload and active resource lifecycle before interpreting the window as a physical clicks-per-second guarantee. If those producer inputs are absent, retain this as a local contract and record the missing hook artifact rather than guessing a tick rate.
