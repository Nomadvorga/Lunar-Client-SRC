# Original web home: source evidence and native integration

Audit scope: the deployed `d2f97c959d3708b00306de66833674d608744c97` web bundle, recovered Java sources, and the local `HomeThemeCatalog` implementation. This report records source evidence; it does not claim a game render or pixel comparison.

The frozen bundle already implements the home layout, buttons, animated logo, theme selector, and curtain transition. No `presentation.js` or `presentation.css` is needed for those elements. The selected panorama belongs behind the transparent web surface in the native compositor. Supplying extra panorama URLs in a web payload does not make the frozen home component render them.

## Integration update for 0.2.4

The observations below about the initial eight-entry catalog describe the audit baseline. The integrated catalog now restores nine recovered logical definitions and two explicitly local extras, with seasonal visibility and automatic priority. Lunar resolves to the six root faces; Halloween shares New Year faces, and Anniversary/Summer share Spring faces as declared by the recovered classes. Empty selection means automatic; persisted season transitions clear stale manual overrides. December 2026 exposes Lunar, Christmas, Classic, Bedrock (Local), and Lunar Lion (Local), with Christmas automatic.

Internal theme IDs and January/February wrapped-year rollover are restored. Supported presentation additions include Santa hat, snow, cherry blossom, fireworks, and countdown. The top-level additions array compensates for the frozen bundle's comparison between localized row names and internal theme IDs. Radio, tournament context, remote additions, and Vanilla's Minecraft-namespace panorama remain outside this local catalog. These are explicit boundaries, not claims of identical service behavior.

The compositor now consumes six ordered catalog face URLs and has removed the audit-baseline dim fills. The original transition OGG is copied byte-for-byte into a local Minecraft sound event; success and failure use the recovered firework/villager mappings. Functional and visual results for the installed artifact are recorded separately in [the validation receipt](VALIDATION-STATUS-RU.md) and [the web guide](WEB-RESTORATION-RU.md).

## Integration handoff

| Owner | Required integration | Evidence |
| --- | --- | --- |
| Agent 2: catalog | Keep `splash` as a panorama prefix, preserve stable IDs and exactly one selected item, and describe the eight choices as locally available assets. Record the naming and availability differences below. | `VD2`, `Kn0`, [catalog implementation][local-catalog], recovered theme classes and language file. |
| Agent 5: native composition | Consume the catalog selection from the same persisted bridge state; resolve all six selected faces to native textures; switch when the original curtain-close callback's `selectTheme(id)` has been processed. Draw panorama first and the alpha web texture above it. | Recovered Java `selectTheme` calls the native panorama manager, whose `init()` updates the prefix and calls `bridge$setPanorama`. |
| Agent 8: transport | Preserve the original `themeSelector` overlay, original route state, JSON-string request responses and object event payloads. Forward `homeTheme/selectTheme` including `""`; do not install another home, logo, selector, or curtain layer. | `class l0`, `v2`, `OC`, `Kn0`, root route table. |
| Agent 1 / coordinator: state | Persist the successful catalog mutation before publishing the refreshed `homeTheme` payload. Make the same validated selection available to native drawing rather than maintaining a separate background preference. | Local catalog returns detached state; original Java selection also updates native state. |

At audit time, `LunarMenuScreen` has a fixed `renderhud:textures/menu/panorama` cube. Its `0x30000000` out-of-world and `0x66000000` in-world fills are current implementation choices. This audit did not establish those values as original Lunar dimming. Other agents own those integration files and may update them after this report.

## Frozen source baseline

Paths in this table are relative to `fabric-mod/tools/web-runtime/runtime/ui/`.

| File | Bytes | SHA-256 |
| --- | ---: | --- |
| `static/index.js` | 8,494,942 | `a51f12a90bd8ddee60c484839df41defdace2185a99b36a7b2b283800fef9ac7` |
| `assets/index.css` | 19,321 | `ecb533cbb4ad7ea54a2e5ee07b15d48bf351efbafc8ac06344d4a9faf1384e31` |
| `assets/curtains.png` | 7,187 | `54512071a739b1603fe266beab21020a621a3be9093a7f2c8028f7c6ba0fec09` |
| `curtains.png` | 1,705 | `8128c98d12b97a87391366cbe09babbb1e943e3101e68e8fc96f149e691762d8` |
| `assets/transition.ogg` | 20,015 | `36c33d373c32baed82279f0fe9e8bb6e2365592d83d30bf0e08887b258973e8b` |

The two curtain PNGs are different files. The original home selector uses `/assets/curtains.png`; replacing it with `/curtains.png` changes the image.

The existing [fidelity documentation][fidelity] distinguishes ZIP-recovered bundle files, cache-index-matched assets, and preserved local graphics whose vendor origin has not been independently authenticated. A matching local reference is evidence of byte preservation, not vendor signature verification or behavioral equivalence.

## Reproducible bundle locations

The following positions are zero-based JavaScript string offsets in the UTF-8-decoded [original bundle][bundle], calculated with `String.indexOf`. They are **not byte offsets**. Lines are one-based. Match the full anchor: for example, a bare `FT=` first occurs inside another identifier, and a bare `v2=` finds an unrelated Font Awesome symbol.

| Exact anchor | String offset | Line | Meaning |
| --- | ---: | ---: | --- |
| `QJ1=` | 3,893,521 | 114 | Menu icon/text row. |
| `WV=` | 3,893,667 | 114 | Original menu button colors, spacing, hover. |
| `JJ1=` | 3,894,789 | 114 | Menu button component. |
| `ey2=` | 5,093,407 | 684 | Curtain clipping container. |
| `sO=` | 5,093,580 | 684 | Curtain panel texture and size. |
| `ry2=` | 5,093,747 | 684 | Curtain motion and callbacks. |
| `VD2=` | 5,335,458 | 685 | Theme preview URL construction. |
| `WD2=` | 5,335,880 | 685 | Original searchable theme modal. |
| `Fj2=` | 5,357,620 | 685 | Logo and eight inline SVG star layers. |
| `N5=` | 5,358,702 | 685 | Per-star opacity animation. |
| `Lj2=` | 5,359,002 | 685 | Home outer layout. |
| `_j2=` | 5,359,171 | 685 | Menu button group. |
| `Mj2=` | 5,359,897 | 685 | Centered menu column. |
| `class l0` | 7,652,200 | 1570 | Native provider invocation. |
| `v2=(e,t,r)=>` | 7,652,743 | 1570 | Provider subscription/request handling. |
| `L9=` | 7,653,462 | 1570 | Route-state fallback. |
| `class S70` | 7,697,882 | 1746 | `homeTheme` provider methods. |
| `OC=` | 7,769,480 | 1746 | Home shell and surrounding controls. |
| `FT=({wrapped:` | 7,777,126 | 1746 | Actual home menu component. |
| `Un0=` | 8,003,274 | 1746 | `/assets/curtains.png` constant. |
| `Kn0=` | 8,003,301 | 1746 | Theme selection and curtain timing. |
| `qn0=` | 8,007,151 | 1746 | Window and downscale context. |
| `ad0=` | 8,461,744 | 2112 | Root provider/route initialization. |
| `path:"/home"` | 8,463,079 | 2112 | `/home` renders `FT` with `wrapped:false`. |

For example, from the repository root:

```powershell
node -e 'const s=require("fs").readFileSync("fabric-mod/tools/web-runtime/runtime/ui/static/index.js","utf8"); const a="Kn0="; const p=s.indexOf(a); console.log({anchor:a,offset:p,line:s.slice(0,p).split("\n").length}); console.log(s.slice(p,p+1300));'
```

This reads source text without importing or executing the bundle.

## Home appearance already supplied by the bundle

`FT` subscribes to `H.home` and reads `payload.buttons`. It renders the original `JJ1` buttons and `Fj2` logo inside the original `OC` shell. `/home_wrapped` uses the same component with `wrapped:true`, which omits the central button block. Selecting the wrong route is therefore a visible layout change.

`OC` renders the account/social area at the upper left; theme, coins, and exit controls at the upper right; quick navigation at the lower center; version information at the lower left; and the disclaimer at the lower right. When route state has `isMainMenu:false`, it returns only the route content. The `L9` fallback is `{isMainMenu:true,streaming:false,creative:false}`; correct explicit route state remains necessary when opening in-game routes.

The original dimensions and styles include:

- `Lj2`: full size, clipped overflow, `20px 15px` padding; downscale variant `10px 7.5px`.
- `Mj2`: absolute, full-height centered column. Its wrapper suppresses pointer events while the button group restores them.
- `_j2`: 400px group width; `FT` supplies an 8px button gap. The logo sits above the group at `top:-18px`, `translateY(-100%)`.
- `JJ1`: 400px full buttons and 195px half buttons. Buttons after the first two become half width when there are more than three buttons.
- `QJ1` / `JJ1`: 16px icons, 18px text, weight 500, original title-casing of labels. `WV` uses the existing space/emerald tokens and a 0.2-second background hover transition.

`fontFamily:"modern"` resolves to `'DMSans', sans-serif, 'Noto Sans'` in the bundle. The [local stylesheet][css] defines DMSans normal and italic weights 100–900, Panton, Minecraft, and Halloween faces. The menu buttons and modern modal/footer text must keep the local DMSans faces. Merely finding Panton files does not justify replacing the menu font. The original HTML also links Google Roboto; that link alone does not make network font loading a prerequisite for the DMSans menu controls.

The original downscale selector is `metadata.lunarInfo.scale < 1` (anchor `lunarInfo.scale<1`, offset 7,679,790). `qn0` supplies that context. This is evidence for the bundle's own variants, not a reason to apply an additional CSS zoom. The compositor must map web viewport, native texture, and input coordinates consistently and must not depend accidentally on Minecraft's GUI scale.

### Logo

`Fj2` composes a 124×124 base image `sj2` with eight star images `lj2`, `aj2`, `cj2`, `uj2`, `dj2`, `Cj2`, `hj2`, and `fj2`. These are percent-encoded inline SVG data URLs in this web bundle. The recovered native `animatedlogo/*.png` resources are not the assets used by this component.

`N5` animates each star's opacity `[1, .15, 1]`, with duration `Math.random()*6+3` seconds, delay `Math.random()/2`, `easeInOut`, and infinite repeat. Random phases mean two valid screenshots can differ in individual star brightness. Recreating this logo natively would duplicate an animation already present in the authoritative web component.

### Provider contracts relevant to home

| Provider | Shape or operation used by original web code |
| --- | --- |
| `homeButtons` | Object containing `buttons: [...]`; `FT` reads `L.buttons`. |
| `homeNavigation` | Direct array; `OC` stores the received value directly. An object wrapping `buttons` or `navigation` is incompatible. |
| `homeTheme` | Object with `themes`, `theme`, `additions`, `year`, `balloonHighscore`. Selector rows need `id`, `name`, `splash`, `isSelected`; home additions also read each row's `additions`. |
| Theme methods | `selectTheme`, `selectDefaultTheme`, `playSound`, `openWrapped`, `openAdvent`, `playSuccessSound`, `playFailSound`, `setBalloonHighscore`, `openStoreCoins`. |

`class l0` invokes `window.lunarInternalInvoke(providerName, operation, ...args)` and parses the returned JSON where possible. `v2` parses the initial request-payload callback as a JSON **string**, while subsequent `data:<provider>` events supply the payload **object** in `event.detail`. Provider instances with arguments use `data:<name>-<argument>`. Subscription state has a 250ms delayed unregister/cache cleanup. A transport that returns an object to the initial callback or a JSON string in `event.detail` changes this contract.

The original root initializes metadata, language, accounts, mods, settings, and other provider state. A correct `homeButtons` response alone does not establish that all home dependencies are initialized. Empty authenticated-service data should remain honest empty/unavailable data; do not invent promotions, friends, songs, coins, or catalog purchases to populate the shell.

## Original selector and curtain sequence

`VD2` constructs its preview image with `` `${theme.splash}_0.png` ``. Thus `/backgrounds/japan/panorama` is a correct `splash` value; `/backgrounds/japan/splash.png` would become the invalid URL `/backgrounds/japan/splash.png_0.png`.

`WD2` supplies the existing searchable/sortable theme grid at 880px width, with original DMSans styling. `Kn0` maps provider rows to `{id,name,splash,isSelected}`. It displays the settings control only when the GENERAL option `mainMenuStyle` exists; supplying an unrelated option with that ID is not evidence that its native behavior has been restored.

The actual selection sequence is:

1. Open the original `themeSelector` overlay through the normal bridge overlay operation.
2. A row click calls `playClickSound()` and `homeTheme.playSound()`, stores the row's **ID**, and starts the original curtain. Reset stores the empty ID `""`.
3. A fixed body portal covers the viewport at `zIndex:1000`, blocks pointer events, and renders `ry2` with `duration:1.2` and `/assets/curtains.png`.
4. At **curtain close**, `Kn0` calls `homeTheme.playSound()` and `homeTheme.selectTheme(id)`. Reset also calls `selectTheme("")`; it does not use `selectDefaultTheme()` in this component.
5. The curtain opens for another 1.2-second leg. `onCurtainsOpen` clears the busy flag. The selector remains available with its refreshed selection.

The native compositor must apply the selected faces after the bridge processes step 4, so the changed background appears beneath the closed curtain and is revealed as it opens. A second JavaScript curtain, a native logo, a background change on row mousedown, or a route reload would alter this sequence. Native resource loading should be ready in time; the original JavaScript does not await a native texture-load acknowledgment before beginning its opening leg.

`ey2` clips the motion. Both `sO` panels are 150%×150%, scale 1.15, with `backgroundSize:"85% 100%"` and horizontal texture repetition. Hidden left/right positions are x ∓125%, y −10%, rotations ±20°. Closed positions are x ±20px, y 0, rotations ∓3°. Both legs use easing `[.37,.33,.15,1]`. The first panel's animation completion changes phase and fires the callbacks.

`ry2` optionally renders `/assets/transition.ogg` when `useSound` is supplied. `Kn0` does **not** supply it: the home selector requests sounds through the native provider. The recovered Java provider uses `lunar:sound/transition.ogg`. A generic click fallback is functional but is not proof of the original transition sound.

## Source proof that selected panoramas are native

The [Java bridge index][bridge-index] identifies the original `homeTheme` provider near line 10289 and its source near line 10337. The indexed SHA-256 `b117b3fef8d67e11e6137c1a3287fb25a6d6864890e91e08412f0edc501e8586` matches the **raw** [provider source][java-provider]. The readable copy has a different hash; use the raw file for this indexed provenance claim.

In that provider:

- Lines 44–73 build the theme payload from the original catalog, including localized names, panorama-prefix `splash`, selected status, additions, and current theme.
- Lines 82–92 handle `selectTheme`: resolve an available theme, store its name, recompute the active theme, call the native panorama manager's `init()`, and refresh WebOSR state.
- Lines 95–100 reset the preference to `""`, recompute the active theme, and call that same native manager.
- Lines 163–165 use language path `main_menu.themes`.

The [native panorama manager][java-panorama] then provides the decisive drawing evidence:

- Lines 36–52 select the active theme's panorama prefix (or the recovered Lunar fallback), update it when the theme changes, and call `currentScreen.bridge$setPanorama(...)` for `MC_VERSION >= 22`.
- Lines 65–72 advance panorama time using the game panorama-speed setting.
- Lines 79–139 contain a legacy 256×256 target and repeated blur passes.
- Lines 175–204 render six faces by appending `_<face>.png` to the selected prefix. This legacy path uses pitch `sin(time/400)*25+20` and yaw `-(time*.1 % 360)`.

The legacy implementation establishes the native six-face model. It does not prove that its sampling, blur, speed, or projection equals Minecraft 1.21.4's `RotatingCubeMapRenderer`, nor that this legacy path is the path used by every recovered version.

In contrast, the audited `FT`, `OC`, and `Kn0` web components do not read the local catalog's new `background`, `panorama`, or `themeId` fields. `OC` has a special Halloween overlay image and additions can render snow, fireworks, or cherry blossom. Those effects do not replace selected panorama composition.

The required frame order is selected native panorama (or the appropriate existing in-world scene), intentional native dimming if supported, then the transparent WebOSR texture including all original web controls, overlays, and curtains. Preserve alpha through upload; BGRA channel order and premultiplied/straight-alpha treatment must agree with the native blend function. Do not add an opaque HTML body background to conceal a missing native layer.

## Eight local choices versus the recovered catalog

All eight [local catalog][local-catalog] entries have six complete faces and a splash image. Its additional `background` full URL, `panorama` array, and `themeId` are integration metadata; they are not fields consumed by the original home component.

| Local ID | Local display name | Panorama prefix | All six face sizes | Source fidelity assessment |
| --- | --- | --- | --- | --- |
| `""` | Default | `/backgrounds/panorama` | 256×256 | Uses original Lunar root faces, but original logical theme is `lunar` / localized “Lunar.” Empty preference originally enables automatic/default resolution. |
| `classic` | Classic | `/backgrounds/classic/panorama` | 256×256 | Theme class and English label both recovered. |
| `bedrock` | Bedrock | `/backgrounds/bedrock/panorama` | 256×256 | Complete assets and English translation recovered; not present in the audited Java catalog declaration. |
| `spring` | Spring | `/backgrounds/spring/panorama` | 256×256 | Theme class and English label recovered; original automatic availability uses seasonal rules. |
| `japan` | Japan | `/backgrounds/japan/panorama` | 512×512 | Theme class and English label recovered; original automatic availability uses July. |
| `lunarlion` | Lunar Lion | `/backgrounds/lunarlion/panorama` | 256×256 | Complete assets recovered. This display name/choice is a local reconstruction; no corresponding entry or label was found in the audited catalog/English theme section. |
| `new_year` | New Year | `/backgrounds/new_year/panorama` | 256×256 | Theme class and English label recovered; original declaration contains a particular 2025/2026 date window. |
| `christmas` | Christmas | `/backgrounds/christmas/panorama` | 256×256 | Theme class and English label recovered; original automatic availability uses December. |

All eight `splash.png` images are 427×240. The `backgrounds/lunar/` directory has only `splash.png`, so it cannot independently supply another complete panorama. **This does not mean the original logical `lunar` theme is unavailable:** its recovered class deliberately maps to the complete root `/backgrounds/panorama` prefix, not `/backgrounds/lunar/panorama`.

The recovered [theme class directory][java-themes] contains internal names `lunar`, `classic`, `vanilla`, `tournament`, `halloween`, `new_year`, `christmas`, `anniversary`, `spring`, `japan`, and `summer`. The [original catalog declaration][java-catalog], lines 38–40, registers availability predicates and a separate Lunar fallback. The [theme preference manager][java-preference], lines 38–69, combines automatic selection and a saved override. Its persisted fields are `selected`, `automatic`, and `balloonHighscore` in `main_menu_theme_manager.json` (lines 72–88).

The local `uiState.homeTheme`/`uiState.balloonHighscore` storage and eight always-available choices are an adaptation for this Fabric host. They do not recreate the original catalog's order, seasonal visibility, automatic resolution, or every named theme. The [English language evidence][english], lines 2953–2966, provides “Default,” “Lunar,” “Tournament,” “Bedrock,” “Christmas,” “New Year,” “Spring,” “Summer,” “Anniversary,” “Vanilla,” “Classic,” “Japan,” and “Spooky” (`halloween`). A translation key alone does not establish catalog availability.

Two other differences matter for fidelity claims:

- Frozen `FT`/`OC` find selected additions with `themes.filter(item => item.name == payload.theme)[0] ?? themes[0]`. Agent 2 sets `payload.theme` to the selected display name, so its local rows match. The recovered Java provider instead emits an internal name for `theme` and localizes each row's `name`. Record both pieces of source evidence; the local display-name convention should not be described as an exact copy of the original Java provider semantics. Literal web tests such as `theme == "halloween"` also exist.
- The local catalog deliberately emits empty additions. Recovered Christmas includes `santaHat`, `snow`, and `radio`; Japan includes `cherry-blossom`; New Year includes `fireworks` and `countdown`. Empty additions avoid claiming unsupported services, but also omit original seasonal presentation. Likewise, the original wrapped year subtracts one in January/February (provider lines 168–170), whereas the local catalog uses the current calendar year. These differences do not require a replacement UI and should remain explicit.

Native integration can consume the local `themeId` and six-face metadata, provided it uses the same validated selection as the bridge. Browser paths such as `/backgrounds/japan/panorama_0.png` need a real local resource-resolution/texture-loading path; they do not automatically become Minecraft `Identifier` resources merely because they are present in JSON. Preserve face ordering 0–5 and the 512px Japan assets. A flat `splash.png` can serve a documented preview/fallback, but does not reproduce an animated cube panorama.

## Verification and remaining limits

This audit performed read-only Node source searches, SHA-256 checks, PNG-header dimension checks for every face and splash in the eight choices, and inspection of the indexed raw Java provider and native panorama manager. It did not execute the original bundle during these source checks.

The existing offline fidelity checker was rerun against the deployed UI with:

```powershell
node ui-recovery/scripts/fidelity-check.mjs --reference ui-recovery/canonical/d2f97c959d3708b00306de66833674d608744c97/original --runtime fabric-mod/tools/web-runtime/runtime/ui
```

Result: `status:"match"`; 937 reference files, 937 runtime files, 937 matched, zero changed/missing/extra, and no reference-integrity errors. The command uses stdout and does not write inside the frozen asset tree.

No Gradle build, game launch, commit, or edit of another agent's files was performed by this audit. No custom presentation adapter was created. Existing recovery screenshots were inspected as prior evidence, not treated as a new game render or as proof of the final native compositor.

Coordinator/evaluator checks still needed after integration are selection/reset under the original curtain, persisted selection after restart, native face resolution for each choice, transparent edges without alpha halos, viewport/input agreement across GUI scales and resizes, original local fonts, and actual composition of the web texture over the selected native background. Byte equality and source inspection alone cannot establish these runtime behaviors or pixel identity.

[bundle]: ../../../tools/web-runtime/runtime/ui/static/index.js
[css]: ../../../tools/web-runtime/runtime/ui/assets/index.css
[local-catalog]: ../../../src/main/java/dev/renderhud/menu/HomeThemeCatalog.java
[fidelity]: ../../../../ui-recovery/docs/FIDELITY-CHECK.md
[bridge-index]: ../../../../ui-recovery/evidence/java-bridge.json
[english]: ../../../../ui-recovery/evidence/lang/lunar/en_US.json
[java-provider]: ../../../../decompiled/render-complete/raw/com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java
[java-panorama]: ../../../../decompiled/render-complete/raw/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java
[java-catalog]: ../../../../decompiled/render-complete/raw/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java
[java-themes]: ../../../../decompiled/render-complete/raw/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
[java-preference]: ../../../../decompiled/render-complete/raw/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.java
