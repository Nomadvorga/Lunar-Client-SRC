# HUD global scale, high DPI and position grids

Reviewed against the supplied readable source and original JDK 21
`javap -c -p -s` Code on 2026-10-18. This guide records the existing
[HudScalePolicy](../../src/main/java/dev/renderhud/core/HudScalePolicy.java)
and its [focused tests](../../src/test/java/dev/renderhud/core/HudScalePolicyTest.java),
with exact original identities, arithmetic and proof limits.

**The running Fabric HUD now captures the original scaled-resolution inputs and
refreshes a cached resolution on the client tick/resize lifecycle.** Raw AUTO and
high-DPI settings are persisted in `renderhud-scale.json`; the Fabric adapter
uses its `OriginalScaledResolutionCache` to cache its own resolution model.
`MinecraftHudCanvas` uses the resolved position grid and module scale. Production
call sites pass `compensateGlobalScale=false`, so the canvas does **not** apply
the recovered global render transform. The pure model remains the proof boundary
for constructor arithmetic, while native screen predicates and exact input
dispatch are still adapter-level limitations.
A large-factor compatibility discrepancy was found and corrected with a
failing-then-passing regression below.

## Exact source and bytecode identities

Paths in this section are relative to `../decompiled/render-complete/readable/`
from the project root. These aliases are literal JVM internal owners:

```text
G = com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
S = com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
B = com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
U = com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC
I = com/moonsworth/lunar/client/util/IICICHCOORCHOCOHHHRIICIRCOOROC
P = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
R = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
E = S$CRRRHIIOROHIIOHRHHHRHOHIHCROHC
T = com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OHICCRROROHOORIOHHOIHIHHIRCOHC
V = com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
Q = com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
```

Expand `S` inside `E` literally. `LE;`, `LI;`, etc. in descriptors below mean
`L` + expanded internal owner + `;`; they are notation, not actual one-letter
classes. `G.java`, `P.java`, etc. identify readable files by appending `.java`
to the expanded owner. The nested enum E is in **S.java**, not a separate
readable file. PCs are decimal instruction offsets within the named method's
original Code attribute, not source lines or constant-pool indices.

### Scale/settings Code evidence

| Exact owner, method and descriptor (aliases expanded as above) | Readable source lines | Original Code PCs and operation |
| --- | --- | --- |
| `G.getScale()F` | G.java 267–283 | **0–26** client/manager/settings null checks; **29–52** resolved ALL returns 1; **53–107** MODS/context/version branch; **108–111** base helper fallback |
| `G.HCCRHIHICCIOHOROCHRHRIIHOCOCCC()F` | G.java 285–296 | **0–7** absent-resolution return 1; **8–9** base 2; **10–54** started/raw AUTO/scale > 4 selects base 4; **55–69** high-DPI factor; **70–83** float quotient, integer truncation and final division |
| `G.CHRCIRCOIORRHHICIORRIORROOCCHR()I` | G.java 298–303 | **0–7** absent-resolution return 2; **8–20** resolution integer → float, getScale, multiply, float → int |
| `G.HOIRRHROCIHCRCRROHIHIOOCOCRCRI()Z` | G.java 305–310 | **0–29** suppression/version/client/manager guards; **30–48** settings getter, Boolean value and unbox |
| `S.<init>()V` | S.java 58–59 (field initializers) | **155–163** `useMinecraftScale` / AUTO; **171–180** `highDPIScale` / true |
| `S.CIRCCIRROCCRHCCCOOCORIOOROROOR()LE;` | S.java 426–432 | **0–10** read raw enum; **11–21** AUTO → OFF; **22–23** otherwise return raw enum |
| `S.OHHCHHCIHIHCHORHCCOHIHRHRRHIRI()LT;` | S.java 522–525 | **0–4** return the raw enum setting object; its `get()Ljava/lang/Object;` is called separately |
| `S.HOOCHIHIRRRIIHCRIIHCCRCOIRIOCH()LV;` | S.java 527–530 | **0–4** return the high-DPI Boolean setting object |
| `B.RRHHHHOROCCIOHRIRRROOORRICRRCC()D` | B.java 739–744 | **0–29** Minecraft availability and positive-height guards; **30–47** integer height division; **48** `Math.max(II)I`; **51–52** widen integer to double and return |
| `U.ORHOOHOICRRRIOIORIOIHORCRRICIC()Z` | U.java 70–72 | **0–11** test the Minecraft bridge for nonnull; this is availability, not an OS/DPI capability check |
| `U.IHORCCRIHROICOIRHOCICHIOOIHIIR()Ljava/lang/Class;` | U.java 116–135 | **0–12** no screen → null; **15–74** unwrap native/typed screen; **77–88** otherwise current screen's exact class |

E declares AUTO/OFF/MODS/ALL at S.java **819–824**. Its original
`<clinit>()V` installs those fields at PCs **12/27/42/57** respectively.
The lowercase constructor strings are not evidence that AUTO is resolved to
ALL; the accessor's Code above explicitly returns OFF.

### Relative reproduction commands

Run from `fabric-mod/`, with `JAVA_HOME` pointing to JDK **21.0.11** (the
project's [.java-version](../../.java-version)). The inspection here used javap
21.0.11. These commands parse original classfile bytes; they do not load,
initialize or execute target classes. No target dependency classpath is needed.
Single-quote the nested binary name to preserve `$` in both sh and PowerShell.

```sh
"$JAVA_HOME/bin/javap" -version
"$JAVA_HOME/bin/javap" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
"$JAVA_HOME/bin/javap" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
"$JAVA_HOME/bin/javap" -classpath ../lunar-original.jar -c -p -s 'com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
"$JAVA_HOME/bin/javap" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
"$JAVA_HOME/bin/javap" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC
"$JAVA_HOME/bin/javap" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
"$JAVA_HOME/bin/javap" -classpath ../lunar-original.jar -c -p -s com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI
"$JAVA_HOME/bin/javap" -classpath ../lunar-original.jar -p -v com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

In PowerShell, invoke the executable with
`& "$env:JAVA_HOME/bin/javap.exe"` instead of `"$JAVA_HOME/bin/javap"`, retaining
the relative classpath and arguments. The final verbose command supplies the
BootstrapMethods bindings used in the settings-change section.

## Raw AUTO, startup and Minecraft-context selection

The original defaults are raw `useMinecraftScale = AUTO` and
`highDPIScale = true` (S.java **58–59**). Two distinct reads must be preserved:

1. **Resolved mode:** `S.CIRCCIRROCCRHCCCOOCORIOOROROOR()LE;` converts AUTO to
   OFF. G.getScale uses this result for ALL/MODS selection.
2. **Raw mode:** `S.OHHCHHCIHIHCHORHCCOHIHRHRRHIRI()LT;` exposes the setting;
   `T.get()Ljava/lang/Object;` preserves AUTO. The base helper uses this read for
   its adaptive base-4 decision. Discarding raw AUTO loses original behavior.

Let `r` be `I.ICIRRRIRIIHOHIHRIIOHCCHOIRRRRO()I` from the currently cached
original scaled resolution, `g` be G.getScale, and `k` be the position grid.
`r` is an integer **result of another policy**, not the user's raw GUI-scale
option, a framebuffer/logical-height ratio, or an inferred DPI factor.

With a settings instance available, G.getScale returns `1.0f` if:

- Resolved mode is **ALL**, regardless of screen or high DPI.
- Resolved mode is **MODS**, and at least one of these is true:
  - `U.IHORCCRIHROICOIRHOCICHIOOIHIIR()` returns null (no current screen).
  - That helper returns exactly
    `com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`
    (the HUD-editor context). G Code **69–71** uses exact Class equality.
  - `U.MC_VERSION >= 7` and the **actual bridge screen** is an instance of
    `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR`.
    G Code **74–93** checks version before that `instanceof`.

The version is the original internal `MC_VERSION` ordinal, not the number 7
from a Minecraft release label. The class helper unwraps screens; it is not
simply `currentScreen.getClass()`. `ScreenContext.NONE/HUD_EDITOR/
SPECIAL_BRIDGE_SCREEN/OTHER` is the pure model's explicit abstraction of these
predicates, not a recovered Fabric screen classifier. In particular, callers
must preserve a satisfied no-screen/editor predicate even if bridge categories
could overlap; the enum supplies one summarized context per snapshot.

All other cases enter the base helper. It starts with `b = 2.0f` and switches to
`b = 4.0f` **only when all three** are true: the original started predicate
`com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOCIOHHHHIORCOOOHHCCRHHHHHRRC()Z`
(called at base-helper PC **13**), **raw** mode AUTO, and cached **r > 4**.
It is strictly greater than four, not greater than or equal, and the comparison
uses r **before** DPI division. Before startup, AUTO at r = 5 still has base 2;
after startup it has base 4. OFF always keeps base 2. Neither AUTO nor OFF
selects the Minecraft-unit branch merely because the game is running.

## High DPI, truncation and nonfinite results

G's high-DPI gate is exactly:

```text
!suppressed && MC_VERSION > 5 && lunarClient != null
    && lunarClient.settingsManager != null && highDPIScaleSettingValue
```

The suppression field is `G.OROROOCROIRIHHCRHIHIHCHIOROROR:Z`.
`G.CCHHCOOCCCIHHHOOIHHOHHOROOIOHI(Z)V` writes it (G.java **1536–1539**;
Code **0–4**, `putstatic` at **1**). The gate's client/manager null checks are
original, but it does **not** separately null-check the settings instance or
Boolean value before dereferencing/unboxing them at PCs **36–45**.
`HudScalePolicy.highDpiActive` (lines **83–87**) takes these predicates as
booleans; it does not discover settings availability or the suppression lifecycle.

When active, G calls **B.RRHHHHOROCCIOHRIRRROOORRICRRCC()D**, not B.getScale.
For a stable bridge snapshot, B's ratio is:

```java
// These availability/positive-height guards ARE present in original B Code.
double device = !minecraftBridgeAvailable || displayHeight <= 0 || logicalHeight <= 0
        ? 1.0 : (double) Math.max(1, displayHeight / logicalHeight);
float dpi = highDpiActive ? (float) device : 1.0f;
```

Both heights are integers. At B PC **47**, `idiv` happens **before**
`Math.max(II)I` at **48** and `i2d` at **51**. Thus 1440/900 gives **1.0**, not
1.6; 1800/900 gives 2.0; 2700/900 gives 3.0. The pure helper's `supported`
parameter denotes the actual availability predicate U above; its name must not
be read as evidence of an original operating-system or monitor-support test.
Repeated bridge reads in B are summarized as stable explicit input heights.

For a present resolution in the base branch, the recovered arithmetic is:

```java
float denominatorQuotient = (float) r / dpi;
int denominator = (int) denominatorQuotient;
float g = b / (float) denominator;
int k = (int) ((float) r * g);
```

The decisive original instruction sequence in the base helper is:

```text
77 i2f    78 fload_1    79 fdiv    80 f2i    81 i2f    82 fdiv    83 freturn
```

Do not simplify this to `b * dpi / r`, use double division, round to nearest,
or clamp the denominator to one. For r = 5 and dpi = 2, `(int)(5f / 2f)` is
**2**, not 2.5. OFF yields g = 1, k = 5; started raw AUTO yields g = 2, k = 10.
For r = 3, dpi = 2, OFF yields g = 2, k = 6. Grid computation also uses float
arithmetic: G.CHRC Code **14** `i2f`, **15** getScale, **18** `fmul`, **19** `f2i`.
The grid is neither universally two nor generally identical to the truncated
denominator. No extra DPI multiplication follows that grid calculation.

### Absent resolution and exceptional arithmetic

- A null cached I makes the **base helper** return 1 and the **grid helper**
  return 2. G.getScale can also return 1 earlier through ALL/MODS. The pure
  model combines these stable-snapshot results into `Decision(1, 2)` before
  examining mode/context. This does not reproduce earlier settings accessor
  exceptions, repeated reads or concurrent changes in the original.
- With present I, the original base helper calls the Lunar client started
  predicate without a preceding client-null guard. Its started path also
  dereferences manager/settings. G.getScale's earlier null checks only avoid
  the ALL/MODS branch; they are **not** a universal safe fallback for all null
  client/manager states.
- There is no denominator-zero or finite-output guard in the original scale
  Code. For r = 1, dpi = 2, base = 2: `f2i(0.5f) = 0`, `2f / 0f = +Infinity`,
  and grid `f2i(+Infinity) = Integer.MAX_VALUE`. This is a float division, so
  it does not throw an integer divide-by-zero exception.
- JVM `f2i` truncates finite in-range values toward zero; NaN converts to 0,
  positive overflow/infinity to `Integer.MAX_VALUE`, and negative
  overflow/infinity to `Integer.MIN_VALUE`. An externally supplied original
  r = 0 would give nonfinite g and a NaN `0f * g`, hence grid 0. The pure
  `Inputs` rejects a present r <= 0, so that example is an arithmetic limit of
  the original instructions, not a reachable `resolve` input or a claim about
  what the original resolution constructor produces.
- `Decision.usable()` (policy lines **48–51**) is a **port-only** positive/finite
  geometry check. It reports the r = 1, dpi = 2 result unusable; it does not
  replace that result. The effective-scale/grid methods themselves do not call
  `usable()` or repair nonfinite values.

### Representative decisions

These are stable explicit-input calculations, also represented in the focused
test source in `sourceBranchesKeepRawAutoResolvedModeTruncationAndScreenGates`
and the exceptional-arithmetic test. Settings and resolution are available unless
the row says otherwise; `dpi` is the selected factor, not a fresh UI setting.

| Raw mode / state | r | Context / internal version | dpi | g | k |
| --- | --- | --- | --- | --- | --- |
| AUTO, started | 4 | OTHER / 7 | 1 | 0.5 | 2 |
| AUTO, started | 5 | OTHER / 7 | 1 | 0.8 | 4 |
| AUTO, not started | 5 | OTHER / 7 | 1 | 0.4 | 2 |
| OFF, started | 5 | OTHER / 7 | 1 | 0.4 | 2 |
| ALL, started | 5 | OTHER / 7 | 2 | 1 | 5 |
| MODS, started | 5 | NONE / 7 | 1 | 1 | 5 |
| MODS, started | 5 | HUD_EDITOR / 6 | 1 | 1 | 5 |
| MODS, started | 5 | SPECIAL_BRIDGE_SCREEN / 6 | 1 | 0.4 | 2 |
| MODS, started | 5 | SPECIAL_BRIDGE_SCREEN / 7 | 1 | 1 | 5 |
| MODS, started | 5 | OTHER / 7 | 1 | 0.4 | 2 |
| OFF, started | 5 | OTHER / 7 | 2 | 1 | 5 |
| AUTO, started | 5 | OTHER / 7 | 2 | 2 | 10 |
| OFF, started | 3 | OTHER / 7 | 2 | 2 | 6 |
| OFF, started | 1 | OTHER / 7 | 2 | +Infinity | 2147483647 |
| Any raw mode, no resolution | unused | unused | unused | 1 | 2 |

### Pure-model input contract, not original guards

`Inputs` (policy **29–41**) rejects null mode/context, a present nonpositive
resolution factor, a present resolution with `clientStarted && !settingsAvailable`,
and a nonfinite or < 1 device factor. `resolve(null)` also fails explicitly.
These are caller-contract checks introduced by the pure model. Original G has
no corresponding `IllegalArgumentException` validation of r, mode, DPI or a
complete settings snapshot, and can dereference missing state as described above.
Even an unused device factor is validated by the record constructor before the
absent-resolution fallback runs.

`settingsAvailable` summarizes availability of the client/manager/settings chain
for mode selection; it is not an extra original Boolean setting. The model's
single snapshot also does not reproduce original re-reads between getScale and
grid calculation. `highDpiActive` is already a resolved gate supplied to
`resolve`; resolve does not reapply version or availability checks to that field.

`deviceScale(...)` reproduces B's integer-ratio calculation and its actual
availability/height guards. However, `Inputs.deviceScale` accepts *any* finite
double >= 1, including fractions and values greater than B can produce from
positive int heights. Such synthetic inputs are not evidence of original DPI
outputs. Similarly, directly constructing `Decision` accepts arbitrary values;
`usable()` is a separate check. `minecraftUnits(...)` has its own strict
positive/integral/range validation (`minecraftUnits`), also a port contract.

## Effective HUD scale and compensation hook

Global g and a module's configured HUD scale are different quantities. The
original common renderer supplies an opt-in hook that divides configured scale
by global g and independently selects a **unit grid** for that renderer.

| Exact owner, method and descriptor | Readable source lines | Original Code PCs and operation |
| --- | --- | --- |
| `P.getScale()F` | P.java 86–89 | **0–10** configured Float; **14** normalization helper; **17–18** `fdiv` and return |
| `R.CCIHIOIIRCHHRRORCOOOOOHCHRHIRO()F` | R.java 73–75 | **1** hook call; **6** branch; **9** G.getScale if true; **15** 1 if false; **16** return |
| `R.HIOCRRICHHIRIIIOICHCIIIIOORCIO()Z` | R.java 130–132 | **0–1** default false |
| `P.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(DD)V` | P.java 106–110 | **7/34** hook; **13/40** unit grid; **17/44** global grid; **21/48** double round helper; **24/51** position-cache writes |
| `G.ROHRORIOICHORHHHCRCIIRRHCCCOIR(DD)D` | G.java 1456–1458 | **2** double multiply; **3** `Math.round(D)J`; **6** `l2d`; **8–9** double divide and return |

For configured scale `s` and hook `h`, this becomes:

```text
effectiveHudScale = s / (h ? g : 1.0f)
positionGrid      = h ? 1 : k
alignedPosition   = (double)Math.round(position * positionGrid) / positionGrid
```

`Decision.effectiveHudScale` and `Decision.positionGrid` (policy **53–59**)
expose those operations with an explicit hook Boolean. For s = 1.3f, g = 0.5f,
k = 2: false gives scale 1.3f/grid 2; true gives scale 2.6f/grid 1. A true hook
does not merely disable rounding; it rounds to a unit grid. The original
interface defaults false, and this review does not establish every override or
which modules enable it. The pure-model compensation test verifies arithmetic,
not virtual dispatch in the target client.

The grid helper uses double multiplication and `Math.round(double)`, with
half-ties toward positive infinity; it is not the nearby float overload
`G.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(FF)F` (source **1452–1454**).
[HUD-PLACEMENT.md](HUD-PLACEMENT.md) supplies the anchor formulas and local
scale-before-translate contract. It now links this guide for the recovered pure
policy and the explicitly limited runtime grid wiring.

## Original settings-change paths

The arithmetic evaluator has no state or listeners. Original S registers real
callbacks instead. The registration method is
`S.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LQ;)V` (source **115–349**). Its relevant
invokedynamic instructions and verbose BootstrapMethods entries bind as follows:

| Setting / registration source | Registration Code PCs | Bootstrap entry → exact static implementation |
| --- | --- | --- |
| Raw mode callback, S.java **231** | **197** field; **200** invokedynamic; **205** `HRIOHIIRHHRHHCRORHHIIIICCRRICC` registration | **13** → `S.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(LE;)V` |
| High-DPI callback, S.java **232–237** | **210** field; **213** invokedynamic; **218** `COCRHOOHOCCIIRORRHHCRCHOHHCHCI` registration | **14** → `S.ORHHHIOORROROCCHCIRHHCIHHHIHRC(Ljava/lang/Boolean;)V` |
| Additional raw-mode callback, S.java **276–293** | **325** field; **328** invokedynamic; **333** `COCRHOOHOCCIIRORRHHCRCHOHHCHCI` registration | **21** → `S.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LE;)V` |

The implementation names above are original obfuscated methods, not fabricated
`lambda$...` names. Bootstrap entries 13/14/21 contain the exact
`REF_invokeStatic` handles and typed enum/Boolean signatures. Reading those
bindings does not invoke a lambda or execute the target.

| Exact owner, method and descriptor | Readable source lines | Original Code PCs and operation |
| --- | --- | --- |
| `S.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(LE;)V` | S.java 231 (lambda body) | **0–3** call shared rebuild helper and return |
| `S.ORHHHIOORROROCCHCIRHHCIHHHIHRC(Ljava/lang/Boolean;)V` | S.java 232–237 | **0–5** version < 6 skips; **11** `bridge$resizeDisplay()V`; **16** shared rebuild; **19** return |
| `S.IOHROICCIOIIIROOOICOOICRIIHHRI()V` | S.java 351–357 | **0–10** construct I from Minecraft bridge; **12** assign G's cached I; **18–23** screen/null branch; **35/39** scaled dimensions; **42** `bridge$setWorldAndResolution(II)V`; **47** return |
| `S.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LE;)V` | S.java 276–293 | **0–22** current-screen wrapper gate; **36** unwrap; **43/50** supported underlying-type checks; **58–80** typed/direct selection; **84–94** rebuild and assign I; **98** selected screen's `initGui()V`; **101** return |
| `G.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LI;)V` | G.java 1568–1571 | **0–4** cached-resolution setter, `putstatic` at **1** |
| `G.IROICCOROICCRCOCCOHHHRORCHRIRR()LI;` | G.java 1573–1576 | **0–3** cached-resolution getter |

Consequently, the raw-mode rebuild callback constructs a fresh original I,
stores it in G and, if there is a current screen, passes its scaled width/height
to that screen's resolution-reset method. The high-DPI callback does **nothing
on internal versions < 6**; on >= 6 it resizes the display first, then calls the
same rebuild helper. Its Boolean parameter is not tested in the body: the route
is not restricted to changing the option to true.

The additional mode callback only proceeds for a current
`com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CORCRIRHROCICICHRHCIRCIHRHCIIO`
bridge wrapper whose underlying screen is either
`com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
or
`com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`.
The typed case extracts `IRRCOROOROOHCCIRRICCRHRHOCROCO()` and casts to the
first screen type. It then installs another new I and calls that screen's
`initGui()`. These are type/callback-body findings, not proof of every setting
mutation firing both registered callbacks, their ordering, or all resulting
render/cache invalidation timing. The option-dispatch implementation and real
delivery have not been recovered in this review.

## Unresolved original scaled-resolution constructor/cache boundary

**HudScalePolicy starts after the original scaled resolution has been chosen.**
Its `resolutionAvailable` and `resolutionScale` are explicit inputs. It does
not reconstruct I or infer r from a Fabric window, framebuffer dimensions or
the device ratio.

The original I source at **23–58** shows why this boundary matters: constructors
read display dimensions, unicode and GUI-scale settings, perform a minimum
320×240 sizing loop, adjust an odd unicode scale differently around internal
version 6, and apply high DPI before producing dimensions and an integer factor.
I.java **93–96** exposes that factor through
`I.ICIRRRIRIIHOHIHRIIOHCCHOIRRRRO()I`. This constructor outline is **readable-source
context only**, not a recovered/ported constructor algorithm or a complete
Code audit of every branch. The consumed factor can already contain DPI work;
applying a guessed ratio to it again would invent policy.

The cached object is `G.CCHCHCIIHRRIIIOIHORROORCOOCRHI:LI;`. G.java **90–100**
also shows a conditional initialization-time replacement of that cache, followed
by dimensions divided by G.getScale. G.java **111–134** shows the native GUI
render path dividing mouse coordinates and applying global scale. Those broader
initialization/render paths are source context here; this guide's verified Code
boundary is the evaluator, cache accessors, compensation and named settings
callbacks. The source and Code evidence of a settings-driven cache assignment
does not establish every constructor call site, resize producer, startup ordering,
cache owner, frame-to-frame freshness, suppression-field writer, or full
render/input/matrix lifetime. These remain explicit gaps, including for AUTO
and high-DPI behavior. The Fabric adapter has a separate
`OriginalScaledResolutionCache` implementation, but does not install or reuse
the original client's cache object.

## Actual Fabric integration and compatibility boundaries

The implementation inspected is:

| Port file | Lines | Current role |
| --- | --- | --- |
| [HudScalePolicy.java](../../src/main/java/dev/renderhud/core/HudScalePolicy.java) | **13–17**, **29–41**, **48–101** | Raw/resolved modes, input contract, decisions, evaluator, gate/ratio helpers and explicit compatibility factory |
| [MinecraftHudCanvas.java](../../src/client/java/dev/renderhud/client/MinecraftHudCanvas.java) | **16–58** | Consume the cached decision; apply effective module scale and alignment grid; compensation hook is disabled at production call sites |
| [MinecraftHudScaleRuntime.java](../../src/client/java/dev/renderhud/client/MinecraftHudScaleRuntime.java) | **20–88** | Capture window/options, refresh the port's resolution cache from original-style inputs, resolve AUTO/OFF/MODS/ALL and high-DPI gate |
| [RenderHudClient.java](../../src/client/java/dev/renderhud/client/RenderHudClient.java) | **80–170** | Refresh scale lifecycle on tick/render; pass cached resolution/decision to FPS and Coordinates |
| [HudPlacement.java](../../src/main/java/dev/renderhud/core/HudPlacement.java) | **51–59** | `pixelAligned` validates its factor, rounds using double products and stores float positions |

For supported ordinary Minecraft GUI factors, the compatibility constructor still
produces `Decision(1.0f, n)`, corresponding to original G's ALL branch at r = n.
The live adapter additionally refreshes its `OriginalScaledResolutionCache` from
framebuffer dimensions, GUI-scale and high-DPI settings, then routes both render
and alignment through that decision. The separate `HudScaleConfigStore` keeps raw
AUTO/high-DPI values instead of collapsing AUTO to ALL.

The adapter is intentionally explicit rather than a claim that Fabric has
Lunar's native settings manager. It persists the raw mode/high-DPI snapshot,
refreshes the cache on resize/tick and routes renderers through the decision.
The exact native screen-wrapper predicates, settings callback delivery and
mouse-dispatch implementation remain outside the adapter; a numerical match to
ALL at factors 1–6 still does not prove those additional flows.

### Corrected large-factor factory mismatch

The initial compatibility factory had an arithmetic discrepancy from the
abstract source ALL branch **within its accepted input domain**:

```text
n = 16_777_217
Initial HudScalePolicy.minecraftUnits(n):   g = 1, k = 16_777_217
HudScalePolicy.resolve(ALL, r = n, ...):    g = 1, k = 16_777_216
Original G.CHRC... with ALL and r = n:      g = 1, k = 16_777_216
```

The initial factory cast the validated **double n directly to int**. Original
grid Code **14/18/19** first converts r to float and eventually back to int;
`16_777_217` rounds to `16_777_216f`. `resolve` already retained that float path.
The equality regression was extended from factors 1–6 to include 16,777,215,
16,777,216, 16,777,217, 16,777,219, 2,147,483,583 and Integer.MAX_VALUE. It first
failed at **three** inputs, then passed after `minecraftUnits` retained the
same `int -> float -> int` path. Ordinary factors 1–6 are unchanged.
This is an API-domain regression, not evidence that the original I constructor
or a real Fabric window ever chooses such a large factor.

Other boundaries are intentional representational differences: model input
exceptions replace no original validation; one stable snapshot replaces repeated
global reads; a separate `usable()` guard is introduced for geometry consumers;
and the live adapter resolves its persisted raw mode/high-DPI snapshot.
`minecraftUnits` remains an explicit compatibility factory. Treating any of these as
original null/nonfinite guards or full native-scale restoration would overstate
the recovered behavior.

## Focused verification and proof limits

The existing [HudScalePolicyTest.java](../../src/test/java/dev/renderhud/core/HudScalePolicyTest.java)
covers the integer device ratio and its actual guards, compatibility factors
1–6 and float/integer boundary inputs, rejected factory inputs, malformed
snapshots, mode/startup/context/DPI arithmetic, absent resolution, raw/resolved
AUTO, infinity/saturated grid, compensation, and the
suppression/version/availability gate. There are **55 scale-policy cases**.
[MinecraftHudCanvasTest.java](../../src/test/java/dev/renderhud/client/MinecraftHudCanvasTest.java)
adds actual adapter grid alignment, including a double-product non-tie
(**18–39**), rejected GUI factors (**41–47**), and Minecraft matrix/bounds
agreement without changing settings (**49–80**).

After the boundary regression fix, the parent ran the focused scale, placement,
actual adapter, FPS layout/painter and Coordinates painter tests successfully.
The adapter has **30 cases**, including its six existing matrix cases. Full
suite and production results are recorded in [VALIDATION.md](../VALIDATION.md),
not inferred from this focused subset. A narrower reproducible command is:

```sh
./gradlew --offline --no-daemon test --tests '*HudScalePolicyTest' --tests '*MinecraftHudCanvasTest'
```

Verification for this guide consists of JDK 21 original javap descriptor/Code
inspection, verbose callback-handle inspection, checking the introduced relative
links and source ranges, matching cited PCs to the named methods, and rehashing
the inputs below. No original target class was loaded or executed, no dependency
was added. The initial bounded documentation task wrote only this guide; the
subsequent parent integration also fixed/tested the factory. Model tests do not establish
the original constructor/cache lifecycle, settings callback delivery, all hook
overrides, or an in-world/framebuffer comparison. The factory regression is now
covered as described above; it does not establish real-window reachability of
those large synthetic factors.

The initial read-only consistency pass succeeded: **10 relative-link occurrences / 8
unique files**, **22 exact method/descriptor evidence rows**, **151 cited-PC
checks**, **3 bootstrap bindings**, and all **9 documented javap invocations**.
An additional **85 range-bound checks** supplemented the manual source-content
review. All **9 original input hashes** below matched their pre-write values. A separate
float32/integer-conversion arithmetic check reproduced the **14 present-resolution
table rows** and the documented large-factor/nonfinite boundaries; it did not
invoke the target or replace the deferred JUnit run.

### Preserved input SHA-256

These original-input byte hashes were captured before writing the guide and
checked again afterwards. Source entries use the aliases/root defined above.
They identify the reviewed inputs, not a claim that every original source was
audited or rehashed. Port implementation/test/doc files are intentionally edited
during integration and are not included in this unchanged-input table.

| Input | SHA-256 |
| --- | --- |
| `../lunar-original.jar` | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Original `G.java` | `6fd282c33c5e5c667e01066388b18ce515862eedfabfe008773bc38b82edc0f5` |
| Original `S.java` (includes E) | `beeb51c05805c3255a55734b78859a5eea5e6095666fe09cd2668e75d1d01448` |
| Original `B.java` | `3cbcec3ce2a310b846be4f258221b0ae6b9a5b4e6ea89e0bc01f1faca7d594e9` |
| Original `U.java` | `d414638152b8f2dffe9b2e1bd549287b811bb8bf488dd05fbbd2eef0ab6d09dd` |
| Original `I.java` | `1643ff5137cf44ee9f44dc68080445256e5cb566a574b6f581a32f8a71d8a32b` |
| Original `P.java` | `ac31e0a69ecd888a8e7c89c76092948f342a5bfa387dbc2c0c0603bd218c0e23` |
| Original `R.java` | `59c2a72274ad540910e826e40909849b95f695ff23be8c15ab113f3d36d45cfa` |
