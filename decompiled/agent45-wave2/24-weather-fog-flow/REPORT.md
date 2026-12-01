# Task 24 — Weather/Fog static flow boundaries

**Status: NEW_STATIC_BOUNDARIES_PROVEN_PROVIDER_ROUTE_STILL_BLOCKED.**

Proved local Weather gates, versioned Fog callback arguments/mutations and toggle-to-listener apply/remove logic; bounded the unresolved provider/event-producer route with original constant-pool/type-header evidence.

New proof was obtained. The renderer-provider argument route is still unresolved, and runtime activation is not established.

## Scope and evidence standard

All task artifacts are under `decompiled/agent45-wave2/24-weather-fog-flow/`. Original `lunar-original.jar` bytecode is authoritative; existing indexes and CFR sources provide navigation and corroboration. No shared source, native code or Fabric behavior was changed by this task.

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. `input-pins.json` pins every supporting source/index/guide and the selected original class entries. `toolchain.json` records the actual disassembler/Python versions; no target class or native library was executed.

## Difference from existing guides

`fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:38` groups density and optional colors under the external fog-off guard. The original color handler and selector have no such check; only the density handlers use it. Colors are gated by event kind and their paired color toggle, with callback eligibility controlled separately by listener lifecycle.

`fabric-mod/docs/deobfuscation/RESTORED-MODULE-BATCH-02.md:12,45–58` labels Weather option-contract coverage. This work adds exact helper branch/gate proof and bounded negative consumer evidence. It does not establish a weather renderer hook. The previously mentioned visual-effects report was not located and is not treated as evidence.

## Measurements

| Check | Result |
| --- | --- |
| Original class entries / parse failures | 17,432 / 0 |
| Original class hashes concordant with classes.csv | 17,432 / 17,432; no missing or extra indexed entries |
| Original javap commands / nonzero exits | 21 / 0 |
| Exact method records / checked offsets | 47 / 328 |
| Existing instruction reference rows queried | 1,139,661 |
| Weather helper calls / exact registry getter calls | 0 / 0 |
| Concrete Fog-event constructor references | 0 in both original CP scan and instruction query |
| Renderer setter original CP member references | 0 |
| Renderer interface descendants identified | 2 subinterfaces; 0 concrete descendants |
| Other event-family invoke operands outside that family | 34; includes Fog itself and synthetic switch-map use |

Counts of references, declarations or callbacks are not counts of runtime activations. `boundary-queries.json`, `original-cp-scan.json` and `provider-original-scan.json` retain exact rows, scopes and hashes.

## Proven local methods

All descriptors below are expanded JVM descriptors. Offsets are within the named method. Dump citations use 1-based physical LF-delimited lines, ignoring trailing CR bytes. Source ranges are current CFR source lines; they differ from the original LineNumberTable. Method instructions, switch targets and callback bootstrap evidence are retained in `method-evidence.json`.

### Registration and Weather helpers

**registry-construction** — The registry allocates, constructs and stores Fog at 787/791/795 and Weather at 1034/1038/1042. This proves construction operands, not activation.

- Owner: `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC`
- Method: `OOOCIICRRROIHORCROOOOOIRIHCHRO()Ljava/util/Set;`
- Bytecode offsets: `787, 791, 795, 1034, 1038, 1042`; evidence `registry.javap.txt:1564–2483`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC.java:225–254`.

**fog-registry-getter** — The Fog getter returns the stored module field; the complete original constant-pool scan finds no member reference to this getter.

- Owner: `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC`
- Method: `IICHRCHIRIRCOIIHRHIHHHOIIRCRIR()Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;`
- Bytecode offsets: `1, 4`; evidence `registry.javap.txt:2912–2925`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC.java:436–438`.

**weather-registry-getter** — The Weather getter returns the stored module field; the complete original constant-pool scan finds no member reference to this getter.

- Owner: `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC`
- Method: `OCHIOCRRIOHOCRORIRIRIIIHOHROHO()Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IICICHCOORCHOCOHHHRIICIRCOOROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;`
- Bytecode offsets: `1, 4`; evidence `registry.javap.txt:3416–3429`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC.java:616–618`.

**weather-strength** — CLEAR returns 0; otherwise this helper returns the configured rainStrength. The complete method has no isEnabled check. No caller or incoming renderer argument is established.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IICICHCOORCHOCOHHHRIICIRCOOROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `HRHOICCRIRIIHCCCCICRIIOOCIROOH()F`
- Bytecode offsets: `7, 10, 13, 14, 16, 19, 25, 28`; evidence `weather.javap.txt:428–452`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IICICHCOORCHOCOHHHRIICIRCOOROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:44–49`.

**weather-predicate** — A disabled module returns false. When enabled, RAIN/SNOW return true, NATURAL tests the incoming float > 0, and CLEAR returns false. The meaning and producer of that float are unproven.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IICICHCOORCHOCOHHHRIICIRCOOROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `HHICRHICCCHHHHCHIRORCOHIOIOOOH(F)Z`
- Bytecode offsets: `1, 4, 8, 26, 64, 68, 70, 71, 78, 82, 83`; evidence `weather.javap.txt:453–514`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IICICHCOORCHOCOHHHRIICIRCOOROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:51–61`.

**weather-switch-map** — The synthetic switch map assigns RAIN=1, SNOW=2, NATURAL=3, CLEAR=4; these are switch-map values, not inferred enum ordinals.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IICICHCOORCHOCOHHHRIICIRCOOROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1`
- Method: `<clinit>()V`
- Bytecode offsets: `12, 18, 27, 33, 42, 48, 57, 63`; evidence `weather-switch.javap.txt:61–119`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IICICHCOORCHOCOHHHRIICIRCOOROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:51–61`.

### Fog arguments and gates

**fog-handler-binding** — super(false) is followed by a version test: <=25 binds the legacy event, >25 binds the combined-range event, and color is always bound. Bootstrap methods 0/1/2 bind the matching private handlers on this instance. A bound callback is not proof of event production or execution.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `<init>()V`
- Bytecode offsets: `2, 214, 219, 223, 226, 231, 238, 241, 246, 250, 253, 258`; evidence `fog.javap.txt:459–606`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:31–39`.

**fog-density-selector** — The event kind selects WATER, RENDER_DISTANCE, ATMOSPHERIC or DIMENSION multiplier fields; the default is 1.0. Exact kind identities are established by fog-switch-map.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$ICOIIRIRRICCHHCCHRIHCHIROCOOHO;)F`
- Bytecode offsets: `8, 41, 57, 73, 89, 104, 105`; evidence `fog.javap.txt:786–846`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:83–91`.

**fog-switch-map** — The kind map is WATER=1, RENDER_DISTANCE=2, ATMOSPHERIC=3, DIMENSION=4. The Fog handler operation map is DENSITY=1, START=2, END=3.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1`
- Method: `<clinit>()V`
- Bytecode offsets: `12, 18, 27, 33, 42, 48, 57, 63, 81, 87, 96, 102, 111, 117`; evidence `fog-switch.javap.txt:87–183`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:55–115`.

**fog-legacy-handler** — Mutation requires multiplier !=1 and the external fog guard. DENSITY additionally requires MC_VERSION<=7 and passes eventValue*(multiplier*2) at 77. START/END pass the corresponding conversion helper results at 93/109.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V`
- Bytecode offsets: `5, 12, 16, 19, 33, 60, 65, 70, 75, 76, 77, 90, 93, 106, 109`; evidence `fog.javap.txt:659–741`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:54–73`.

**fog-range-handler** — The same multiplier/guard gates apply. Existing event start and end are converted at 29 and 38; both resulting floats are passed to the range setter at 41.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)V`
- Bytecode offsets: `5, 12, 16, 19, 26, 29, 35, 38, 41`; evidence `fog.javap.txt:742–785`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:75–81`.

**fog-color-handler** — The handler selects a color option and skips null. It casts the event double to float, computes RGB through three option methods and passes RGB to the color setter at 35. Its body has neither isEnabled nor the external fog-off guard.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V`
- Bytecode offsets: `2, 5, 10, 14, 17, 22, 27, 32, 35`; evidence `fog.javap.txt:617–658`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:46–52`.

**fog-color-selector** — RENDER_DISTANCE, ATMOSPHERIC and DIMENSION return their color option only when its paired boolean is true. False toggles, WATER and other kinds yield null. There is no external fog-off check in this selector.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$ICOIIRIRRICCHHCCHRIHCHIROCOOHO;)Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOOIOHCCCRHHIIRHHIORRIOIRORICO;`
- Bytecode offsets: `8, 40, 46, 50, 56, 64, 70, 74, 80, 88, 94, 98, 104, 108`; evidence `fog.javap.txt:847–925`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:93–116`.

**fog-external-guard** — The optional configuration provider is mapped through fog-guard-lambda and defaults true when absent. This guard is invoked by the density handlers, not by the color handler.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `HHOIIOHHOOHRICICCHRIHHOIHCRHRC()Z`
- Bytecode offsets: `0, 3, 8, 11, 15, 21`; evidence `fog.javap.txt:926–945`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:118–120`.

**fog-guard-lambda** — The mapped lambda calls getConfig, reads isFogOff and negates it. A provider that reports fog off therefore blocks the density mutation.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)Ljava/lang/Boolean;`
- Bytecode offsets: `1, 6, 11, 14, 18`; evidence `fog.javap.txt:1268–1288`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:118–120`.

**fog-start-conversion** — Let m be the multiplier and s the incoming start. For MC_VERSION<=29: m==0 gives s==0 ? 50 : s*5; otherwise the result is (s==0 ? 0.1 : s)*max(2-m,0.01). For >29, a utility enum receiver RIIHIHOIOIRIIOCIRIHRROHRRCIHIC is loaded at 54 and its CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FFFFF)F is called at 64 with (0.001,0.001,1,1,m), yielding q; the return is s==0 ? 0.1 : s*q. The utility internals are not analyzed here.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `COOCOOOHIOOOOCHRIRIRORHOHIOCHR(FF)F`
- Bytecode offsets: `0, 3, 5, 11, 17, 20, 25, 28, 35, 38, 43, 49, 52, 54, 57, 59, 61, 62, 63, 64, 71, 74, 79, 81, 82`; evidence `fog.javap.txt:946–1037`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:122–128`.

**fog-end-conversion** — Let m be the multiplier and e the incoming end. This helper returns e*5 when m==0; otherwise it returns e*max(2-m,0.01). It has no additional enable or renderer check.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `RHRIIIOICIOOICOHOIHHIIRORHORIR(FF)F`
- Bytecode offsets: `3, 7, 9, 14, 16, 17, 19, 22, 23`; evidence `fog.javap.txt:1038–1070`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:130–132`.

### Event payload and renderer boundary

**color-event-constructor** — The constructor forwards kind to the event base and stores its double plus RGB arguments at 7/13/19/25. The double feeds the Fog color calculation after a double-to-float cast; its external producer and semantic meaning remain unproven.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `<init>(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$ICOIIRIRRICCHHCCHRIHCHIROCOOHO;DFFF)V`
- Bytecode offsets: `2, 7, 13, 19, 25, 28`; evidence `fog-color-event.javap.txt:69–97`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:69–75`.

**range-event-constructor** — The constructor forwards kind and stores an initial float/boolean at 7/12, then the start/end payload floats at 18/24. Those last two fields supply the range-handler input. No constructing member reference is identified in the scanned main JAR.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CRRRHIIOROHIIOHRHHHRHOHIHCROHC`
- Method: `<init>(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$ICOIIRIRRICCHHCCHRIHCHIROCOOHO;FZFF)V`
- Bytecode offsets: `2, 7, 12, 18, 24, 27`; evidence `fog-range-event.javap.txt:70–98`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:111–117`.

**legacy-event-constructor** — The constructor forwards kind and stores an initial float/boolean, the DENSITY/START/END operation and the final float payload at 7/12/18/24. That final float supplies the legacy-handler conversion input. No constructing member reference is identified in the scanned main JAR.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
- Method: `<init>(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$ICOIIRIRRICCHHCCHRIHCHIROCOOHO;FZLcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;F)V`
- Bytecode offsets: `2, 7, 12, 18, 24, 27`; evidence `fog-legacy-event.javap.txt:115–143`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:153–159`.

**color-payload-setter** — The color setter only writes event red, green and blue fields. It contains no renderer call or cancellation, so rendering those colors requires an unproven downstream consumer.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `ICOIIRIRRICCHHCCHRIHCHIROCOOHO(FFF)V`
- Bytecode offsets: `2, 7, 12, 15`; evidence `fog-color-event.javap.txt:98–118`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:77–81`.

**range-payload-setter** — The combined-range setter only writes its two event float fields. It contains no renderer call or cancellation; application of the resulting start/end remains outside the proven path.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CRRRHIIOROHIIOHRHHHRHOHIHCROHC`
- Method: `RRHICHRIRRRCORIIIOICHIOIROCCRO(FF)V`
- Bytecode offsets: `2, 7, 10`; evidence `fog-range-event.javap.txt:99–115`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:119–122`.

**legacy-renderer-call** — START calls rendererState.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(F)V at 40; END calls HRIIORRRCCIIHRRIOHOHHIHROCIOHI(F)V at 52. DENSITY calls CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(F)V at 72 only for MC_VERSION<=7. Every normally completing branch then calls setCancelled(true) at 79. The receiver comes from the static provider getter.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
- Method: `CICIOCIOOCROCIORCRHOHHRRIOOHHI(F)V`
- Bytecode offsets: `11, 36, 40, 48, 52, 60, 65, 68, 72, 79`; evidence `fog-legacy-event.javap.txt:144–192`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:161–176`.

**legacy-operation-map** — The legacy event setter uses its own operation switch map START=1, END=2, DENSITY=3. This differs from the Fog module handler map and establishes the bridge call identities.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$1`
- Method: `<clinit>()V`
- Bytecode offsets: `12, 18, 27, 33, 42, 48`; evidence `fog-event-switch.javap.txt:58–105`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:161–176`.

**renderer-provider-setter** — The setter stores its sole renderer-state argument in private static field OOCICCRCRHCIHCCOHCOCHOIIHRICOH. No incoming member reference to this exact setter exists in any scanned original main-JAR constant pool.

- Owner: `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/RHRIIIOICIOOICOHOIHHIIRORHORIR;)V`
- Bytecode offsets: `0, 1, 4`; evidence `bridge-provider.javap.txt:1052–1065`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:266–269`.

**renderer-provider-getter** — The getter returns the cached renderer-state field without constructing, validating or adapting it. Its concrete implementation and installation argument remain unknown.

- Owner: `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
- Method: `ROHRCOCIOHCROOHCICRRCRHIHHOIOI()Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/RHRIIIOICIOOICOHOIHHIIRORHORIR;`
- Bytecode offsets: `0, 3`; evidence `bridge-provider.javap.txt:1066–1078`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:272–274`.

### Listener apply/remove lifecycle

**base-handle** — The inherited handle overload supplies priority 100 and delegates to the three-argument registration helper.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `handle(Ljava/lang/Class;Ljava/util/function/Consumer;)V`
- Bytecode offsets: `3, 5`; evidence `module-base.javap.txt:1847–1862`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:225–227`.

**base-register** — The helper resolves the regular listener-support key and passes the same event class, Consumer and priority to that support object. Module-base BootstrapMethods entry 13 binds the support factory.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/lang/Class;Ljava/util/function/Consumer;I)V`
- Bytecode offsets: `1, 4, 9, 18`; evidence `module-base.javap.txt:1879–1899`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:235–238`.

**listener-factory** — The default listener-support factory allocates the exact implementation disassembled in listener-lifecycle.javap.txt.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR`
- Method: `IOIOHCRCIHRCICHOCOCHHHHCOHCCCC()Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;`
- Bytecode offsets: `0, 4, 7`; evidence `listener-api.javap.txt:118–129`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.java:41–43`.

**support-store-binding** — The support stores a priority/Consumer pair in its class-keyed map, then immediately registers it only if its cached active flag is true. Merely calling handle during construction does not prove active event-bus registration.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/lang/Class;Ljava/util/function/Consumer;I)V`
- Bytecode offsets: `11, 14, 21, 24, 33`; evidence `listener-lifecycle.javap.txt:1062–1097`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:151–156`.

**toggle-transition** — After the transition gate, toggle state is updated at 326; if regular listener support exists it is notified at 372. Only afterward does the module call updateEnabled at 378 and its enabled-change hook at 385. Earlier context/parent gates can prevent or alter this transition.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OHICCRROROHOORIOHHOIHIHHIRCOHC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;Z)V`
- Bytecode offsets: `319, 321, 326, 347, 372, 378, 385`; evidence `toggle-api.javap.txt:312–646`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:41–88`.

**listener-request** — Unchanged requested state returns. A changed request is stored, any alternate support is cleared, and effective listener state is recomputed at 104.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;ZZ)V`
- Bytecode offsets: `5, 46, 71, 104`; evidence `listener-lifecycle.javap.txt:518–591`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:46–60`.

**listener-active-transition** — Active = requested && (alternate absent or alternate gate true) && parent-listener-active gate. An unchanged active flag skips apply/remove. A changed flag is stored at 64, followed by apply at 73 or remove at 80; child propagation follows.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/RRHICHRIRRRCORIIIOICHIOIROCCRO;ZLcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;)V`
- Bytecode offsets: `5, 10, 23, 29, 32, 37, 42, 50, 58, 64, 73, 80`; evidence `listener-lifecycle.javap.txt:625–764`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:67–87`.

**listener-parent-gate** — No parent support means true. Otherwise use the parent regular listener active state, recursively checking its parent if regular listener support is absent.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;)Z`
- Bytecode offsets: `1, 4, 7, 15, 25, 46, 51, 56`; evidence `listener-lifecycle.javap.txt:765–813`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:90–101`.

**listener-apply** — Apply iterates stored bindings and passes the stored Class, Consumer and priority to the event bus add API at 86. Other apply callbacks are separate from proof of event execution.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC`
- Method: `RIRHHOCHICIOROCRROOOHROROOHOIC()V`
- Bytecode offsets: `15, 49, 71, 83, 86`; evidence `listener-lifecycle.javap.txt:900–971`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:119–130`.

**listener-remove** — Remove iterates the same stored bindings and sends their Class/Consumer to the event bus removal API at 78. This proves callback removal logic; it does not prove renderer-state restoration.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC`
- Method: `OIOHHCOCCIIHCCCOIOIIRCRHICCHCO()V`
- Bytecode offsets: `15, 49, 67, 78`; evidence `listener-lifecycle.javap.txt:972–1027`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:132–140`.

**module-enabled-cache** — updateEnabled computes a separate enabled cache from parent, context restrictions, optional override and the default support result. It must not be treated as synonymous with regular listener teardown.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `updateEnabled()V`
- Bytecode offsets: `21, 31, 55, 73, 83, 107, 134, 144, 147, 151`; evidence `module-base.javap.txt:1380–1483`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:114–137`.

**module-enabled-followup** — The private follow-up only reaches the optional alternate-support action when regular listener support is absent. The toggle/support active-state route above is the demonstrated normal callback teardown route.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `ROOCIHRRHRCOOICICCHRRRIIRCRHCH()V`
- Bytecode offsets: `4, 7, 14, 17, 22`; evidence `module-base.javap.txt:1484–1506`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:139–143`.

### Event bus mutation boundary

**event-bus-add-wrapper** — The add API delegates to its private mutation body while the current thread holds the reentrant lock, acquiring and releasing that lock when needed. Listener apply passes its stored class, Consumer and priority to this API.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`
- Method: `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Ljava/lang/Class;Ljava/util/function/Consumer;I)V`
- Bytecode offsets: `4, 7, 14, 22, 29, 36, 48`; evidence `event-bus.javap.txt:684–742`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:57–69`.

**event-bus-add-body** — A nonzero dispatch-depth counter defers addition by creating a mutation record with register=true and the same class/Consumer/priority, then queues it at 22 and returns. Otherwise the class-keyed callback map is updated through compute at 67. This body does not dispatch a Fog event.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`
- Method: `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Ljava/lang/Class;Ljava/util/function/Consumer;I)V`
- Bytecode offsets: `4, 7, 15, 19, 22, 25, 31, 52, 62, 67`; evidence `event-bus.javap.txt:743–799`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:71–89`.

**event-bus-remove-wrapper** — The removal API uses the same lock discipline and delegates to the private remove body. Listener removal supplies the stored Class/Consumer pair to this API.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`
- Method: `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Ljava/lang/Class;Ljava/util/function/Consumer;)V`
- Bytecode offsets: `4, 7, 13, 21, 27, 34, 45`; evidence `event-bus.javap.txt:800–855`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:91–103`.

**event-bus-remove-body** — A nonzero dispatch-depth counter defers removal with register=false and priority=0. Otherwise computeIfPresent at 37 applies the Consumer-filtering helper; a null resulting callback array reaches the class cleanup call at 47.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`
- Method: `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Ljava/lang/Class;Ljava/util/function/Consumer;)V`
- Bytecode offsets: `4, 7, 15, 18, 19, 22, 25, 32, 37, 42, 47`; evidence `event-bus.javap.txt:856–901`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:105–124`.

**event-bus-remove-identity** — The remove compute helper drops entries whose stored Consumer is the exact same reference as the supplied Consumer (if_acmpeq at 39). It returns null when no entries remain and otherwise returns the retained array. Event-bus BootstrapMethods entry 3 binds this helper to the remove body.

- Owner: `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`
- Method: `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/util/function/Consumer;Ljava/lang/Class;[Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;)[Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;`
- Bytecode offsets: `35, 39, 45, 58, 63, 66, 67, 73, 81`; evidence `event-bus.javap.txt:2443–2507`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:110–120`.

### Bounded other callers

**fog-other-render-support-1** — This method receives an existing fog event, reads its kind at 2 and stores that kind at 5; it does not construct the event.

- Owner: `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
- Method: `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)V`
- Bytecode offsets: `2`; evidence `fog-other-render-support.javap.txt:2786–2798`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java (matching method; bytecode evidence above is authoritative)`.

**fog-other-render-support-2** — This method receives an existing fog event, reads its kind at 2 and stores that kind at 5; it does not construct the event.

- Owner: `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
- Method: `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V`
- Bytecode offsets: `2`; evidence `fog-other-render-support.javap.txt:2799–2811`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java (matching method; bytecode evidence above is authoritative)`.

**fog-other-visual-module-1** — This other visual-module method receives an existing color event and calls its RGB setter at 62/92; it is a consumer/mutator, not a demonstrated event producer.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCCCRIOCCCOCOHHROCOICRIIHCICIC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- Method: `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V`
- Bytecode offsets: `62, 92`; evidence `fog-other-visual-module.javap.txt:639–719`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCCCRIOCCCOCOHHROCOICRIIHCICIC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java (matching method; bytecode evidence above is authoritative)`.

**fog-other-replay-support-1** — This replay-support method receives an existing color event, reads kind/double at 40/50 and mutates RGB at 80; it is not a demonstrated event producer.

- Owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ROOHICICCOOOCHOHCCRCCIRHCHOHCI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/COCIOCRRHIIRIROIHICIROOIIHCHIR`
- Method: `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V`
- Bytecode offsets: `40, 50, 80`; evidence `fog-other-replay-support.javap.txt:437–495`.
- Supporting source: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ROOHICICCOOOCHOHCCRCCIRHCHOHCI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/COCIOCRRHIIRIROIHICIROOIIHCHIR.java (matching method; bytecode evidence above is authoritative)`.

## Provider and producer limits

The proven legacy path is: Fog handler → legacy event setter(float) → cached provider getter → renderer-state interface(float). The provider setter simply stores its incoming object, and the getter simply reads it. That establishes the local receiver handoff, not where the incoming object originated.

The original supplemental scan finds no member reference to the exact renderer setter and only one constant-pool field reference to its cached renderer field, in the provider class itself. The saved provider dump contains only its setter/getter field access instructions. The scanned declaration graph reaches only two renderer subinterfaces, both access=0x0601 (public/interface/abstract); no concrete descendant is identified.

The original initial scan finds the registry constructor as Weather’s sole external member reference. Neither Weather helper nor registry getter has a call operand in the instruction index. No scanned original member reference constructs the three concrete Fog-event classes. These are exact symbolic-scope negatives; externally injected or transformed code is not excluded.

The bounded other callers receive already-created events: registry-side render support stores their kind, another visual module mutates RGB, and replay support checks kind/interpolation input before mutating RGB. None closes the producer/provider gap. Their original methods are saved and described above.

## Listener removal is a separate boundary

Constructor callback binding, active callback registration, module enabled cache, payload mutation and renderer application are distinct. A transition into active listener support adds the stored callback; a transition out removes that same Class/Consumer pair. `updateEnabled()` alone is not a demonstrated regular-listener removal call. No global fog/rain reset or renderer-state restoration follows merely from this proof.

The event-bus method records above prove that add/remove paths can defer mutations while dispatch is active, and that removal filters by Consumer reference identity. They do not establish immediate removal during every in-flight callback or execution order between competing modules.

## Exact remaining gaps

- **weather-renderer-input:** No original direct consumer of either Weather helper or registry getter is identified; the float argument producer and actual weather/rain/thunder application route remain unproven.
- **fog-event-production:** No member reference constructs any of the three concrete Fog events in the main JAR; hook owner, input kind/double/start/end/density provenance and dispatch site remain unproven.
- **renderer-installation:** The renderer-state setter has no original member reference and no concrete interface descendant is identified in the scanned declaration graph. The incoming object, installation path and actual renderer implementation are unknown.
- **post-event-application:** Color/range setters only mutate payload fields. The downstream reader and final renderer application, callback ordering/precedence, cancellation handling and restoration across disable/world changes remain unproven.
- **runtime-activation:** Static constructor bindings and listener add/remove logic do not establish that any toggle transition, event dispatch or renderer call actually occurs in the target runtime.

## Next action

Locate a repository-supplied version-specific bridge/transformation input, if available, using the exact renderer setter/field, Weather helper descriptors and Fog event constructor descriptors in this result. Trace its original static bytecode from object allocation/installation and event construction/dispatch to payload reads. If those inputs are absent, retain this blocker; do not replace the missing route with guessed Fabric behavior or execute the client.

## Commands and reproducibility

`commands.jsonl` contains every actual original-JAR javap argv, exit code and stdout/stderr file. It is an evidence-command log, not a complete transcript of navigation tools. The result embeds those same command records. All output paths below are owned by task 24.

Primary successful evidence script invocations:

```powershell
py -3 decompiled/agent45-wave2/24-weather-fog-flow/collect_boundaries.py
py -3 -B decompiled/agent45-wave2/24-weather-fog-flow/verify_provider_boundary.py
py -3 -B decompiled/agent45-wave2/24-weather-fog-flow/finalize_report.py
```

The saved `inspect_flow.py` provides `initial`, `refs`, `support`, `extra` and `dump OWNER LABEL` modes used for extraction. Existing-index queries do not regenerate shared indexes. The last script checks the original JAR hash, class/index concordance, selected method descriptors/offsets, source paths and original disassembly exits before assembling these deliverables.

## Caveats

- Only the repository main JAR and pinned local navigation sources/indexes were examined; no network, client/native execution, nested agents, dependency installation, commits or pushes.
- MC_VERSION values 7/25/26 are internal integer comparisons; no mapping to named Minecraft releases is asserted.
- Source line ranges refer to the current CFR-readable files. Original LineNumberTable values differ and are not interchangeable with those source lines or bytecode offsets.
- Dump citations count physical LF-delimited lines. Some original javap switch rows contain CRCRLF; raw evidence is preserved and extra CR bytes are ignored for parsing, not counted as extra lines.
- The >29 start conversion is proved through its exact utility-call arguments and subsequent multiplication; the utility implementation and any external renderer consumption remain outside this bounded trace.
- Negative constant-pool evidence excludes exact symbolic references within the scanned JAR only. Reflection, native injection, external version jars, generated classes and transformed runtime bytecode are not ruled out.
- Zero concrete descendants means zero identified through declared in-JAR superclass/interface edges; it does not rule out an external superclass, external implementation or generated proxy.
- Class hash concordance pins the instruction/hierarchy index inputs to the original JAR; it does not independently certify the indexer. Selected behavior is checked against original javap dumps.
- No historical whole-workspace hash baseline was available. All task writes use the owned directory; concurrent dirty workspace changes are neither attributed nor reverted.
- No source recovery, compilation, native behavior change, Fabric mapping, renderer restoration or whole-client readiness is claimed.
- The first boundary-query script attempt used an incorrect CSV column (class instead of source_class) and failed; the corrected run supplied boundary-queries.json. A preliminary supplemental scanner count included control classes; the corrected descendant-only filter produced the saved final zero. Neither preliminary result is used as proof.

## Exact task-owned file inventory

`artifact-manifest.json` pins each file by byte count and SHA-256; it excludes only its own self-hash. The interpreter cache is inventory-only. Other dirty workspace files were not edited, reverted or inventoried as task changes.

- `decompiled/agent45-wave2/24-weather-fog-flow/REPORT.md`
- `decompiled/agent45-wave2/24-weather-fog-flow/__pycache__/inspect_flow.cpython-314.pyc`
- `decompiled/agent45-wave2/24-weather-fog-flow/artifact-manifest.json`
- `decompiled/agent45-wave2/24-weather-fog-flow/boundary-queries.json`
- `decompiled/agent45-wave2/24-weather-fog-flow/bridge-provider.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/bridge-provider.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/collect_boundaries.py`
- `decompiled/agent45-wave2/24-weather-fog-flow/commands.jsonl`
- `decompiled/agent45-wave2/24-weather-fog-flow/event-bus.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/event-bus.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/finalize_report.py`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-color-event.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-color-event.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-event-references.csv`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-event-switch.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-event-switch.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-event.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-event.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-legacy-event.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-legacy-event.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-other-render-support.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-other-render-support.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-other-replay-support.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-other-replay-support.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-other-visual-module.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-other-visual-module.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-range-event.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-range-event.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-switch.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog-switch.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/fog.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/input-pins.json`
- `decompiled/agent45-wave2/24-weather-fog-flow/inspect_flow.py`
- `decompiled/agent45-wave2/24-weather-fog-flow/listener-api.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/listener-api.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/listener-lifecycle.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/listener-lifecycle.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/method-evidence.json`
- `decompiled/agent45-wave2/24-weather-fog-flow/module-api.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/module-api.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/module-base.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/module-base.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/module-references.csv`
- `decompiled/agent45-wave2/24-weather-fog-flow/original-cp-scan.json`
- `decompiled/agent45-wave2/24-weather-fog-flow/provider-boundary-index.json`
- `decompiled/agent45-wave2/24-weather-fog-flow/provider-original-scan.json`
- `decompiled/agent45-wave2/24-weather-fog-flow/registry-getter-references.csv`
- `decompiled/agent45-wave2/24-weather-fog-flow/registry.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/registry.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/renderer-state-api.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/renderer-state-api.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/result.json`
- `decompiled/agent45-wave2/24-weather-fog-flow/toggle-api.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/toggle-api.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/toolchain.json`
- `decompiled/agent45-wave2/24-weather-fog-flow/verify_provider_boundary.py`
- `decompiled/agent45-wave2/24-weather-fog-flow/weather-switch.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/weather-switch.stderr.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/weather.javap.txt`
- `decompiled/agent45-wave2/24-weather-fog-flow/weather.stderr.txt`
