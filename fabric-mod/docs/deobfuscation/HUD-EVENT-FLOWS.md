# HUD event flows: FPS, Coordinates and shared HUD components

Static evidence review, 2026-10-18. **Six exact Class/callback bindings in the
common HUD subtree, plus one in the Coordinates biome resource, are verified
below.** FPS and Coordinates themselves contribute **zero direct registration
rows** in the supplied table. Their readable sources install renderer components;
the shared renderer selects them behind module/component/context gates.

This is original-client evidence, not a runtime test of the Fabric port. A
`PROVEN_STATIC_ARGUMENT_BINDING` identifies invariant arguments at an original
Code invocation on the analysed normal CFG. It does not prove that class
initialization, registration, bootstrap linkage, callback execution, activation
or dispatch occurs. All seven runtime proof columns remain `false`.

## Evidence and exact-name notation

- [Registration sites][registrations] supply original physical entry, method,
  descriptor, PC, CP operand, Class argument and lambda producer/implementation.
- [Lambda sites][lambdas] independently identify implementation handles at the
  same physical method/producer PC/CP/bootstrap index.
- [Class coverage][classes] and [method coverage][methods] include zero-site and
  unresolved methods. Counts below are selections from these tables.
- [Native module traces][native], [registry constructor operands][constructors],
  [core symbols][core] and [event symbols][events] establish existing module/API
  identities. Descriptive catalog aliases are not recovered original names.
- Source links below refer to the supplied readable tree, relative to this file.
  Source line ranges are **readable Java lines**. CSV `debug_line` is the original
  LineNumberTable and is not interchangeable with them.
- The [symbolic-flow contract][flow-contract] documents the tool's proof limits
  and fixtures. This report applies that evidence to HUD source bodies.

The following prefixes are literal JVM internal-name prefixes, without a final
slash. Expand `/`-joined abbreviations exactly; `$` denotes a binary nested
class, never a package separator.

```text
P = com/moonsworth/lunar/client
M = P/OHICCRROROHOORIOHHOIHIHHIRCOHC
HUD = M/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
E = P/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

These are report-local navigation IDs, not additions to either symbol catalog:

| ID | Exact owner after prefix expansion | Readable source |
| --- | --- | --- |
| F | `M/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | [FPS][fps-source], 12–29 |
| C | `M/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | [Coordinates][coordinates-source], 27–375 |
| R | `HUD/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | [Shared renderer][renderer-source], 27–334 |
| T | `HUD/OHICCRROROHOORIOHHOIHIHHIRCOHC` | [Typed HUD][typed-source], 38–39, 511–556 |
| I | `HUD/HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | [HUD contract][contract-source], 17–43 |
| K | `HUD/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | [Click/hover component][click-source], 114–168 |
| W | `HUD/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO` | [Scroll component][scroll-source], 68–121, 154–169 |
| B | `P/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | [Biome resource][biome-source], 22–48 |
| E0 | `E/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | [Render-event base][render-event-source], 13–58 |
| E1 | `E/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | [Render-event variant][render-variant-source], 13–25 |
| E2 | `E/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | [Same source][render-variant-source], 27–35 |
| E3 | `E/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR` | [Mouse-input event][mouse-event-source], 14–35, 53–59, 83–85 |
| E4 | `E/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC` | [Biome refresh trigger][refresh-event-source], 8–14; no cadence inferred |

## Verified Class/callback argument bindings

Table row numbers are **file lines including the CSV header**. The durable site
key is `(entry, source_method, source_descriptor, pc)`: `entry` is the expanded
source owner plus `.class`. All six common sites are in `<clinit>()V`; the biome
site is in `<init>()V`. All seven invocation opcodes are `invokevirtual`.

Exact called declaration shapes (argument positions Class=0, callback=1):

- `EB2`: catalog `EventBus`, owner
  `P/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`,
  `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Ljava/lang/Class;Ljava/util/function/Consumer;)V`.
- `EB3`: same owner/name,
  `(Ljava/lang/Class;Ljava/util/function/Consumer;I)V`; explicit priority is
  argument 2.
- `DB2`: catalog `DynamicResourceBase`, owner
  `P/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`,
  `handle(Ljava/lang/Class;Ljava/util/function/Consumer;)V`.

Callback descriptors use `@E0`, `@E3`, `@E4` as textual placeholders for their
expanded owners, e.g. `(L@E0;)V` expands to a complete exact JVM descriptor.
Producer columns are **invokedynamic PC / CP index / bootstrap index**, not the
registration invocation's PC/CP. Every row has operation `REGISTER`,
`EXACT_INTERNAL_CLASS_LITERAL`, `EXACT_LAMBDA_PRODUCER`,
`EXACT_PHYSICAL_DECLARATION` implementation and
`PROVEN_STATIC_ARGUMENT_BINDING`.

| CSV line | Source owner / method | Call PC / CP | API resolution | Class | Exact implementation owner :: name + descriptor | Handle | Producer PC / CP / bootstrap | Explicit priority | Readable registration / callback body |
| ---: | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 1198 | R / `<clinit>()V` | 10 / 141 | EB2, `EXACT_DECLARATION` | E1 | `R::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@E0;)V` | `invokeStatic` | 5 / 173 / 2 | none | [R][renderer-source] 332 / 247–288 |
| 1199 | R / `<clinit>()V` | 23 / 141 | EB2, `EXACT_DECLARATION` | E2 | `R::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@E0;)V` | `invokeStatic` | 18 / 174 / 3 | none | [R][renderer-source] 333 / 247–288 |
| 1200 | K / `<clinit>()V` | 18 / 64 | EB2, `EXACT_DECLARATION` | E3 | `K::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@E3;)V` | `invokeStatic` | 13 / 94 / 9 | none | [K][click-source] 154–159 / 155–158 |
| 1201 | K / `<clinit>()V` | 34 / 65 | EB3, `EXACT_DECLARATION` | E0 | `K::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(L@E0;)V` | `invokeStatic` | 26 / 95 / 10 | 1000 | [K][click-source] 160–167 / 161–166 |
| 1202 | W / `<clinit>()V` | 18 / 84 | EB2, `EXACT_DECLARATION` | E3 | `W::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L@E3;)V` | `invokeStatic` | 13 / 103 / 0 | none | [W][scroll-source] 155–160 / 156–159 |
| 1203 | W / `<clinit>()V` | 34 / 85 | EB3, `EXACT_DECLARATION` | E0 | `W::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(L@E0;)V` | `invokeStatic` | 26 / 104 / 1 | 1000 | [W][scroll-source] 161–168 / 162–167 |
| 60 | B / `<init>()V` | 28 / 26 | DB2, `EXACT_SUPERCLASS_DECLARATION` | E4 | `B::lambda$new$0(L@E4;)V` | `invokeVirtual` | 23 / 41 / 0 | none | [B][biome-source] 29–42 / 30–41 |

“None” means `NO_EXPLICIT_PRIORITY_ARGUMENT` and a blank priority cell, not a
proven default or ordering. E1 and E2 are distinct Class literals and distinct
lambda producers even though both handles target the same R method accepting
E0. Source inheritance supports those types ([variant][render-variant-source]
13–14, 27–30; [base][render-event-source] 53–56). It does not prove event-bus
delivery to ancestors or successful JVM type adaptation.

### Callback roles behind these seven rows

| Binding(s) | Source-reviewed role and conditions |
| --- | --- |
| R + E1/E2 | [R 247–288][renderer-source]: checks debug/settings/context/recording conditions, iterates the module collection, skips disabled modules, visits enabled children and the parent HUD component, applies event-pass/component gates. [R 290–298][renderer-source]: push matrix, scale, compute position from event dimensions, invoke the HUD render contract, pop. These are a shared selection/paint path, not two FPS-owned listeners. |
| K + E3 | [K 154–159][click-source]: only `CLICK` with chat open stores the button and resets a cleanup flag. [K 114–131][click-source]: a hovered component can consume the pending button through its consumer list; hover entry/exit and tooltip handling are also present. |
| K + E0 | [K 160–167][click-source]: if a button is pending, toggles the flag and clears the button when the previous flag is set. This is render-event cleanup, not a proven clock/tick duration. |
| W + E3 | [W 155–160][scroll-source]: only `SCROLL` with chat open accumulates the delta, with a version-dependent normalization, and resets its cleanup flag. [W 68–98][scroll-source]: overflow and hover gates consume the delta into bounded scroll animation. |
| W + E0 | [W 161–168][scroll-source]: toggles the flag and clears a remaining nonzero delta when the previous flag is set. No runtime ordering relative to R is established here. |
| B + E4 | [B 29–42][biome-source]: player-null guard; obtain biome bridge, use known-biome conversion or localized-name fallback, replace the stored biome/name record. [B 45–48, 63–75][biome-source] expose snapshot name/color. The event declaration alone does not establish who emits E4 or how frequently. |

## FPS: value callback inside the shared paint path

1. [F 16–19][fps-source] attaches the renderer component under exact component
   key `OIRHRHHCOOIOCRHOOCIHOOOROCHOIO`, using T's factory, position `(70,46)` and
   `TOP_LEFT`. [F 21–24][fps-source] supplies the native `FPS` ID.
2. The callback at [F 18][fps-source] reads `bridge$getDebugFPS()`, updates the
   module's translation argument, and selects the normal/reversed translation
   according to the setting. This is a `Boolean2ObjectFunction`, **not an event
   Consumer**. [Lambda table][lambdas] line **7749** records F `<init>()V`,
   producer PC **49**, CP **43**, bootstrap **0**, `invokeVirtual`
   `F::CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Z)Ljava/lang/String;`.
3. [T 544–556][typed-source] creates the anonymous renderer whose
   `RHOIROOICIIRHHIHICCHOCCHIOHROO(boolean)` calls that function.
   [T 511–534][typed-source] refreshes `CIIHIRIRRROORCHHIIHOCCOOIRIHHC` when its
   `CCHCCRIHHCROOCROOIHHOOORCOOHIO(boolean)` gate is evaluated and chooses a
   matching type adapter. [I 37–43][contract-source] delegates to that gate after
   its own module condition; R's selection path invokes it before painting.
4. [T 417–493][typed-source] is the cached-value paint body, with background,
   border, text and sizing operations. CFR explicitly failed to fully structure
   this body and the width/height helpers at **383–410**. Its broad role is
   visible; complete layout/branch equivalence is not certified by this report.

Thus a source-supported route is R's event callback → eligible HUD component →
typed value refresh → FPS function → typed paint. The table proves the R
Class/callback pair; factory objects, captured receivers, virtual selections and
successful execution along that whole route are source-supported, not a new
interprocedural/runtime proof. No FPS-specific tick registration was found.

## Coordinates: paint-time values and event-refreshed biome snapshot

| Source | Verified role |
| --- | --- |
| [C 29, 52–65][coordinates-source] | Declares the B resource dependency, attaches the combined renderer at the same component key as FPS, returns native `COORDINATES`, declares six child modules. The dependency helper is [NativeModuleBase 265–269][module-base-source]; lifecycle/retain conditions are described in [EVENT-RESOURCES.md](EVENT-RESOURCES.md). Dependency declaration is not active-resource proof. |
| [C 41–50][coordinates-source] | X/Z suppliers read player position, Y reads bounding-box minimum Y, C uses unculled/maximum render counts; biome and direction have specialized children. These supplier callbacks are not registrations. |
| [C 143–178][coordinates-source] | Combined renderer uses preview values for its preview branch; otherwise reads X/minY/Z, render counts and view-entity yaw with player-yaw fallback. Its gate rejects individual-child mode, optionally hides while chat is open, and requires enabled child content. |
| [C 180–199, 261–269, 306–315, 370–374][coordinates-source] | Paints/positions the combined content, including background/border, horizontal/vertical branches, direction and biome name/color, then updates dimensions. [C 105–120][coordinates-source] separately shows numeric formatting and eight-way yaw sectors. |
| [Child renderer 42–62, 115–178][child-source] | Child component creation and individual-mode/chat gates; uses preview text or its supplier directly during paint, calculates dimensions, draws label/value/background/border. `ORHCIRRHIIIOHOCOOIOIRORIOCCICR(boolean)` returns null at 135–138, but this override's paint uses the supplier: it is not evidence of a missing event binding. |
| [Biome child 19–25, 56–59][biome-child-source]; [C 122–124][coordinates-source] | Biome child reads B's snapshot name and optional preset color; C's getter delegates to B. B's E4 callback refreshes that stored record. Neither class has a direct registration row in the target Coordinates subtree. |
| [Direction child 26–28, 80–151][direction-source] | Separate supplier uses player yaw; specialized paint handles cardinal text and axis signs. This differs from the combined renderer's view-entity-yaw fallback; they are not collapsed into one provider. |

The source copy-coordinate action at [C 76–86][coordinates-source] is a keybind
action, not a registration row here. It uses player `bridge$getPosY()` whereas
display Y uses bounding-box minY. No clipboard action or target callback was
executed during this review.

## Common mover geometry and input boundary

[R 72–116, 119–128, 131–188][renderer-source] provide scale, dimensions,
position setters/reset and anchor-coordinate calculations. [R 218–236][renderer-source]
load/save position/anchor data. This establishes the position/scale side used by
HUD movers, not mouse-drag registration or editor activation.

The common component renderer at
`HUD/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` ([source 40–74][component-renderer-source])
clears a chosen component's cache, obtains its dimensions, supplies mouse
coordinates only with chat open, draws it and flushes its overlay context. The
K/W rows above are common click/scroll helpers in that component subtree; they
do not prove that FPS/Coordinates instantiate every helper or support dragging.
The actual editor drag/snap/save input route remains outside this verified flow.

## Counts and unproven paths

These are **physical definitions/instruction sites**, not active listeners or
user-facing module counts. Folder selections include `/` descendants and binary
`$` classes. Whole-archive numbers are from [the generated report][report].

| Selection | Physical classes | Methods | Registration rows / joint static bindings |
| --- | ---: | ---: | ---: |
| FPS folder | 1 | 4 | 0 / 0 |
| Coordinates folder | 12 | 84 | 0 / 0 |
| Common HUD subtree | 51 | 542 | 6 / 6 |
| Three folder selections combined | **64** | **630** | **6 / 6** |
| Additional B resource reviewed for Coordinates | 1 exact owner | constructor/callback/getters reviewed | 1 / 1 |

- Across the three folders: **579** `FIXPOINT_COMPLETE`, **48** `NO_CODE`,
  **3** `UNRESOLVED_METHOD` methods. The latter are `<clinit>()V` in
  `R$1`,
  `HUD/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$1`
  and `T$8`, each `EXCEPTION_FLOW_UNANALYSED` with **0** recognized sites.
  Zero recognized sites is bounded to the catalog, not proof of no event effects.
- This report reviews **7** static bindings, **6** distinct implementation
  declarations, **5** distinct event Class literals; **2** exact explicit
  priorities, both **1000**. There are **0** unresolved selected registration
  rows. This does not remove the three method-coverage boundaries above.
- Whole archive: **1,228** retained rows = **1,114** recognized API sites +
  **114** unresolved hierarchy candidates; **1,037** joint bindings. The
  **191** non-joint rows include **77** recognized calls and all **114**
  candidates. They are not additional HUD findings or failed runtime listeners.
- [Native traces][native] identify FPS and Coordinates by exact IDs; [constructor
  evidence][constructors] records registry `<init>()V` operands at PCs **42** and
  **174**, respectively, in catalog `NativeModuleRegistry`'s
  `OOOCIICRRROIHORCROOOOOIRIHCHRO()Ljava/util/Set;`. Registry gates and lifecycle
  remain necessary; see [CORE-SYSTEMS.md](CORE-SYSTEMS.md).
- Emitter sites/cadence, subclass delivery, runtime class initialization,
  captured instances, bootstrap/type adaptation, virtual dispatch, enabled state,
  exception-path behavior and end-to-end activation remain unproven. No numeric
  FPS, coordinate, biome, clipboard or private profile payloads were collected.
- Source roles were reviewed only at the cited ranges. The coverage census is
  not a behavioral review of all 64 classes or all 92 inventory modules.

## Verification record

Read-only documentation checks **PASS**: **7** complete site keys/call operands
match the registration and existing bytecode-reference tables; **7** exact
producer/handle joins match the lambda table; **6** unique implementation
declarations match the bytecode method index. Checked **27** reference-link
targets, **70** cited source ranges for valid bounds/nonempty content, selected
source tokens, and the coverage counts above. Range bounds alone do not certify
the prose interpretation; source roles were reviewed manually.

All **8** manifest-listed artifacts in the nine-file generated bundle match
`SHA256SUMS`; all **5** input hashes match `report.json`, including the original
JAR and existing index/lambda tables. No regeneration was needed. The reviewed
registration table SHA-256 is
`440bb167abcb543283cbda0b9c11e22d295fced82aad971ded6754bde7f7902b`.

Fixture evidence inspected: the existing
`build/deobfuscation/event-registration-flow-self-test/self-test-result.json`
records **PASS, 341 assertions, 26 compiled fixture sites, javap oracle=true**,
with symlink guard **UNAVAILABLE** on that recorded run. The [fixture
contract][flow-contract] covers nearby-but-unbound values, differing producers
with identical handles, unknown fields/parameters and exception boundaries.
This is recorded tool evidence, not a newly run fixture test or proof of original
HUD execution. Validation in this documentation pass reads existing data only;
no full Gradle run, extraction, client class loading or runtime interaction.

[registrations]: ../generated/event-registration-flow/registration-sites.csv
[lambdas]: ../generated/lambda-links/invokedynamic-sites.csv
[classes]: ../generated/event-registration-flow/class-coverage.csv
[methods]: ../generated/event-registration-flow/method-coverage.csv
[report]: ../generated/event-registration-flow/report.json
[native]: ../generated/native-module-traces.csv
[constructors]: ../generated/deobfuscation-links/module-constructions.csv
[core]: core-system-symbols.csv
[events]: event-system-symbols.csv
[flow-contract]: ../../tools/deobfuscation/EVENT-REGISTRATION-FLOW.md
[fps-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java
[coordinates-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java
[renderer-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java
[typed-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC.java
[contract-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java
[click-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java
[scroll-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java
[biome-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java
[render-event-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java
[render-variant-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java
[mouse-event-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java
[refresh-event-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC.java
[module-base-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java
[child-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java
[biome-child-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java
[direction-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java
[component-renderer-source]: ../../../decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java
