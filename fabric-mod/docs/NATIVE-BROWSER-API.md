# Native browser metadata and preferences handoff

The browser helpers are Minecraft independent. They enrich only the installed
module list supplied by the existing runtime registry. Source declarations and
resource availability never create a card or claim an implemented feature.

## Screen integration

```java
ModBrowserPreferences.State preferences = ModBrowserPreferences.load(store);
List<ModBrowserLayout.Mod> filtered = ModBrowserLayout.visibleMods(
        query, category, fpsEnabled, coordinatesEnabled, installedIds, enabledValues);
List<ModBrowserLayout.Mod> visible = ModBrowserLayout.sortMods(filtered, preferences, query);
ModBrowserLayout.CardsScroll scroll = layout.cardsScroll(visible.size(), requestedScroll);
```

Keep `preferences.category()` synchronized with the live category. Use the
three-argument `sortMods` overload when a search field exists. The two-argument
overload assumes an empty search. Native custom positions apply only in All with
a literally empty search field; other filters retain supplied list order in
Custom mode. Alphabetical uses the display name with the id as fallback. Last
modified sorts actual supplied timestamps descending; absent values are zero,
and equal values keep supplied order.

Draw and click the same `visible` list. Translate card rendering by
`-scroll.scroll()` and pass that positive offset to
`layout.hitTest(mouseX, mouseY, visible, scroll.scroll())`. The hit method accepts
viewport coordinates and performs the same inverse layout transform. It returns
`CARDS_SCROLLBAR` for the active track and retains the existing FPS targets and
module ids for card actions.

`layout.cardIcon(index)` provides the original logical icon rectangle. Resolve
the image with `ModBrowserMetadata.icon(id, view)`, whose optional value exposes
`path()`, `sourceWidth()`, `sourceHeight()`, `drawWidth()` and `drawHeight()`. Paths are relative to the supplied
Lunar UI root. Large mode uses a 52x52 source rendered at 26x26; compact uses a
20x20 source rendered at 10x10. For example, local `armor-status` maps to the
source `armorstatus` resource spelling. An absent original resource returns an
empty optional. PLAYTIME, MOMENTUM and WAILA have source declarations but no
supplied matching PNG; no unrelated feature icon is substituted. The original
`hypixel_mod-52x52.png` is physically 50x50 and is reported/rendered at its true
25x25 half-scale size despite the filename.

`CardsScroll` exposes `contentHeight()`, `maxScroll()`, `scroll()`, `track()`,
`thumb()` and `scrollable()`. When grabbing the thumb, retain
`logicalMouseY - thumb.y()` and use `scrollAt(logicalMouseY, grabOffset)` during
dragging. Convert mouse Y through `layout.transform().logicalY(mouseY)` first.
Wheel input should update the positive requested offset and clamp through
`layout.clampCardsScroll(count, requested)`; the recovered UI scroll setting
defaults to 32, but this geometry helper does not create a replacement setting
or implement the original easing.

`Sort` is exactly `LAST_MODIFIED`, `ALPHABETICAL`, `CUSTOM`, in source enum order.
Use `sort.cycle(true)` for left click and `sort.cycle(false)` for reverse cycling.
`sort.iconPath()` chooses the corresponding original sort resource. Defaults are
`View.CARDS`, `Sort.CUSTOM`, `Category.ALL`, zero scroll and no invented timestamps
or custom positions.

## Persistence and the web host cache

`ModBrowserPreferences.NAMESPACE` and `ModBrowserPreferences.namespace()` return
**`nativeModBrowser`**.

Call `ModBrowserPreferences.save(store, state)` to persist changes. It reloads the
file immediately before merging its namespace and preserves unrelated root
sections and unknown properties within that namespace. It does not save a
screen's old whole-document snapshot. A corrupt document or non-object browser
namespace causes `IOException` before any write. The operation reads the latest
file before merging; arbitrary concurrent writers do not share a lock.

`MinecraftMenuHost` retains its last submitted UI snapshot and saves only fields
changed by the next web submission. `UiStateStore.saveChanges` reloads the latest
file before applying that delta, preserving native changes to untouched fields:

```java
store.saveChanges(previousWebSnapshot, outgoingWebSnapshot);
previousWebSnapshot = outgoingWebSnapshot.deepCopy();
```

State provides `withView`, `withSort`, `withCategory`, `withScroll`,
`withCustomOrder` and `touched(id, timestamp)`. View/sort/category changes reset
scroll; the remaining methods preserve it. Feed actual modification times into
`touched`; native large-card Options-row clicks explicitly set their module's
timestamp. Rendering and enumeration must not update modification times.
The namespace encoding is local to this port; the original profile JSON used
different owners for compact mode, sort, and per-module card positions.

## Resource packaging

The build preserves source PNG bytes and includes `icons/features/**` plus
`icons/sort_icons/last_modified.png`, `icons/sort_icons/alphabetical.png` and
`icons/sort_icons/custom.png` in the existing `assets/renderhud/lunar-ui` copy
specification. Distribution verification checks all 220 feature and sort files
against the source bytes. All 106 feature stems exposed by the lookup
have both source filename variants; one large variant has 50x50 pixel content
despite its 52x52 name.

## Source evidence

Paths below are relative to `decompiled/render-complete/raw/com/moonsworth/lunar/client/`.

- Browser prefix `B`: `COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/`.
- Module prefix `M`: `OHICCRROROHOORIOHHOIHIHHIRCOHC/`.
- Settings prefix `S`: `OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/`.

| Source | Recovered behavior |
| --- | --- |
| `M/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:99-102,362-367` | Small/large icon suppliers, lower-case source id paths, null on missing resource. |
| `M/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java:21-26` | New/Hud/Server/Mechanic order; Dev is conditional and None hidden. All is prepended by the browser. |
| `M/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java:125-137` | Explicit categories and automatic HUD category, with an optional runtime override not simulated here. |
| `modules-deobf/inventory/modules.csv` (repository root) | Maps each module id to its authoritative individual source file; those metadata declarations supply the static categories. |
| `B/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java:63-83,147-155,168-175,296-308,462-467` | View/sort controls, sorting, custom-position restriction, 3 columns, card sizes and scrollbar track. |
| `B/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:38-47,70-76` | Options-row modification timestamp and large feature icon position. |
| `B/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:95-118` | Compact icon placement and final cog bounds. |
| `B/COOCOOOHIOOOOCHRIRIRORHOHIOCHR.java:32-35` | Sort icon path from the enum name. |
| `S/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:80,91,101,880-884` | Custom default sort, large default view, scroll speed 32, exact three sort modes. |
| `COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/RCRCIRCCHIIHOCCRRICHICCCRHRHIH.java:97-101,138-162,165-211` | Proportional thumb dimensions, clamping and the positive-offset scroll branch. |

The browser decompilation at line 304 uses card width in its single-row vertical
extent branch. The helper deliberately derives every row extent from its actual
view-dependent card height plus the source four-unit padding. This is a geometry
correction, not a claim that the suspicious CFR branch literally used height.
The drag helper preserves the thumb's grab offset; it does not reproduce every
source easing and track-click detail.

Initial helper validation used direct JDK 21 compilation and JUnit Platform execution of
`ModBrowserLayoutTest`, `ModBrowserMetadataTest`, `ModBrowserPreferencesTest` and
the unchanged `LocalModuleRegistryTest`: **54 passed, 0 failed**. The integrated
0.2.5 implementation also passed Gradle, production GUI/settings/world scenarios
and exact-hash distribution verification. Current commands, reports and coverage
limits are recorded in [native GUI validation](deobfuscated-modules/native-gui/VALIDATION.md).
