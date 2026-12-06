# FPS

Java 17 portable implementation: [`FpsModule`](src/main/java/dev/lunarmodules/modules/fps/FpsModule.java).
Its logic has no Minecraft, Lunar, or `dev.renderhud` imports. Rendering uses the
shared `HudCanvas`, `HudSettings`, and `TextHudRenderer` APIs.

## Source evidence

The inventory-selected, VERIFIED Vineflower unit is preserved unchanged in
[`reference/Fps.java`](reference/Fps.java).

* Original owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
* Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_61/Fps`.
* Selected input: `D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower/com/moonsworth/lunar/client/p_62/p_09/p_61/Fps.java`.
* Selected source SHA-256: `53674b214ffa8e3aeb9a70f69d19f28795787e8623f27775dc0259af24bdb3e2` (copied file hash verified).
* [`reference/original-javap.txt`](reference/original-javap.txt) is a read-only
  `javap -p -c` disassembly from the repository's authoritative `lunar-original.jar`.

Constructor offsets 0–61 establish disabled-by-default, `reverseOrder=false`,
position `(70,46)`, `TOP_LEFT`, and `HudSize(10,18,22,50,56,62)`.
`getId()` returns `FPS`. `m_14855` registers `reverseOrder`.
The constructor supplier (original private `CHHOCHRCRRORIOIHOOCCCHIHRIHROC(boolean)`)
chooses `reverse` or `fps`, then invokes `m_24080("fps", debugFPS)`, then passes
the result as one argument to `m_24092`. The preview boolean is ignored.

Shared dependencies traced in the selected source tree:

* `C_04270.m_24080` → `C_03143.m_15998`: replay interception/recording.
* `C_04270.m_24092`: module-info translation/template provider.
* `C_04338.m_15193`: obtain and validate the current string.
* `C_04338.m_15191`, `m_19109`, `m_15365`, `m_19110`: background, brackets,
  dimensions, scalar Y placement and text alignment.
* `C_04309.m_21899/m_21901`: anchor placement; `C_02748.m_12797`: colors and
  bracket text drawing. These are supplied by the coordinator's shared painter.

## Implemented behavior and integration

`Settings.hud` contains the original scalar HUD defaults, and `reverseOrder` is
the sole additional option. Values are signed integers without clamping.
`value(Inputs)` or `value(InputProvider)` obtains and caches one translated string.
`render(canvas, inputs, width, height)` fetches and paints a frame;
`renderCached` paints the last validated result without another provider call.
Null and empty values do not render. The caller owns module enablement and game
visibility, matching the separation between the original module and global HUD dispatcher.

`ValueProvider` receives module ID `FPS`, key `fps`, and the exact live debug FPS.
It is the integration point for the original replay recorder/playback store; the
explicit `LIVE` implementation returns the live value. `TranslationProvider`
receives `FPS`, exactly `fps` or `reverse`, and the intercepted integer. Production
has no guessed English template or silently substituted missing translation.
Providers may call the original-compatible shared replay/localization service in
an adapter; this portable implementation never loads or executes original classes.

No unresolved FPS-specific arithmetic, settings, template selection or painting
branch remains. Client FPS collection, translation resource/cache lifecycle,
replay storage and recording, event/enablement dispatch, actual font metrics,
GPU primitives, and optional shared `HudColor` effects belong to the adapter/shared
layer. Pixel parity with the original client has not been measured on a GPU.

## Verification

From repository root:

```powershell
pwsh -NoProfile -File modules-deobf/modules/fps/test.ps1
```

The script compiles shared API/core/render plus this module and its standalone
`FpsModuleTest.main` with `javac --release 17`, then runs it using the installed JDK.
Fixtures cover every source branch, exact defaults, signed integer extremes,
provider key/order and replay replacement, template-selection order under a
reentrant provider, cached painting, empty/null validation, background dimensions,
brackets, independent bracket/body colors, and text shadow. Test-only English
templates are explicit fixture providers and are not production fallback data.
