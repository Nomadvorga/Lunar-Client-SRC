# Recovered original Locker web contract

Source: frozen `tools/web-runtime/runtime/ui/static/index.js`, classes `e70`, `a70`, `s70`, `J01`, `Hy`, original Locker tabs.

Provider **cosmetics**: `{ownedCosmetics: [], types: []}`. `ownedCosmetics` is the original widget's inventory field, used here exclusively as a local resource catalog, never online entitlement. Every item needs real source `id`, `name`, `type`, arrays `tags`, `colors`, `artistWarnings`, `artistErrors`, `isKnown`, `isFavorite`, `metadata`, and optional `display`, `desiredSkin`, `itemType`, `itemMaterial`. Types require `{id,name,icon,children:[],hasNewItems,isShown}`. Exact category IDs should come from recovered sources.

Provider **outfits**: `{outfits:[{id,name,cosmetics:[{id,metadata}],favorite,skin?,badge?}],defaultOutfitId}`. Original widget equips against the active outfit. Local initial outfit is allowed as local wardrobe state, not a fabricated cosmetic.

Cosmetics operations: `toggleCosmetic(id)`, `unequipAll()`, `requestData(id)` -> `{cosmetic,options:[]}`, `getCosmeticData(JSON array of IDs)` -> array, `previewCosmetics(JSON {active:[{id,metadata}],preview:{id,metadata}}, optionalBoolean)` -> `{cosmetics:[{id,metadata}]}`; preview is transient, does not equip. `setCosmeticFavorite(id,boolean)`, `markAsSeen(JSON {seen:[id]})`, `markAllAsSeen()`, `updateCosmeticOption(id,optionId,value)` -> `{cosmetic,options}`, `sync()`, `updateContext()`, `showCosmeticLocker()`.

Outfits operations: `add(name)`, `delete(id)`, `setDefault(id)`, `setFavorite(id)` (toggle), `rename(id,name)`.

`previewCosmetics` flag correction from original decompiled callback: default/false returns the resulting preview outfit; true returns only displaced incompatible cosmetics for the hover tooltip. Both return `{cosmetics:[{id,name,type,metadata}]}` and neither persists. References whose resources are no longer present are retained on disk but omitted from this transient preview.

## Native preview handoff

These are **top-level** bridge methods, not `model` provider operations: `addModel(JSON array)`, `updateModel(JSON array)`, `removeModel(JSON array of IDs)`, `setHoveredModel(idOrEmpty, JSON {x,y} or empty)`, `setHighlightingEnabled(boolean)`, `forceHighlightCosmetic(id)`, `selectCosmetic(id)`, `setToggleButtonHoveredState(boolean)`, `playEmote(modelId)`, `stopEmote(modelId)`.

Model object is React props plus `position:{width,height}` and `zoom`. Fields: `id`, `type:PLAYER|COSMETIC`, `cosmeticId` (single model), `metadata`, `skin:SELF|WHITE|ASTRONAUT|ASTRONAUT_DARK`, `skinOverride:{url,hash,type}`, `cosmetics:[{id,metadata}]`, `display:FRONT|BACK|DEFAULT|HAT|CLOAK|WING|SHOES|BELT|NECK|BUST|DUMMY|WRIST`, `renderContext`, optional itemType/itemMaterial, emoteId/emoteOnHover, drag/rotation/zoom/hover booleans. Updates merge partial fields. Position gives texture dimensions only; hovered rect supplies x/y for input.

Renderer emits **gameTexture** `{id,ready:true}` after publishing `<id>.imgsrc`; original `Hy` displays that image with `transform:scaleY(-1)`. On removal emit ready false. The source UI uses `model:hover` `{id:cosmeticId}` and `model:select` `{cosmetic, posX?,posY?}`.

Renderer receives the top-level methods above via `CosmeticRenderRuntime.modelAction(method,args)`. Shared persisted wardrobe API is `LocalWardrobe` under `dev.renderhud.cosmetics.wardrobe`, with `equipped()` returning JSON array `{id,metadata}`. `MinecraftMenuHost.wardrobe()` exposes that same instance for renderer construction from MenuController; do not create a separate store. The store path is `config/renderhud-wardrobe.json`. Service persistence is local only. Catalog supplier is `LocalCosmeticCatalog::bundled`, containing the complete recovered resource sets and source-derived types, not metadata-only products.

Native scalar restoration (indices before provider operation removal): `cosmetics` numeric index 1 for `requestData`, `toggleCosmetic`, `setCosmeticFavorite`, `updateCosmeticOption`; bool index 2 for `setCosmeticFavorite`, `previewCosmetics`. All encoded JSON arrays/objects and option values remain strings. Top-level model bool index 0 for `setHighlightingEnabled`/`setToggleButtonHoveredState`, numeric index 0 for `forceHighlightCosmetic`/`selectCosmetic`. Outfit/model-element identifiers remain strings. `NativeLockerCheck` is reserved for root; no Gradle runs in this worker.

Root integration: add cosmetics, outfits, emotes, sprays, badges, savedSkins, styngr providers to bootstrap/allowlist as needed. Original Locker always subscribes to their counters. Auxiliary providers remain empty/unavailable unless recovered local resources exist. Host returns WebCosmetics payloads/results before other adapters. Keep accounts/assetsClient disconnected; local catalog does not establish authentication.

Settings: settings-compat.js will preserve original `interfaceOptions`, `cosmeticOptions`, `emoteOptions`, `sprayOptions` categories on `/locker`; existing mod composition stays outside Locker. Root owns MenuBridge/MenuPayloads navigation and refresh events.

## Implementation/test handoff

`WebCosmetics.PROVIDERS` is final: `cosmetics`, `outfits`, `emotes`, `sprays`, `badges`, `savedSkins`, `styngr`, `lunarPlus`. `payload(name,argument)`/`action(provider,operation,args)` return null only when not handled. Both work without Minecraft, as does `new LocalWardrobe(path,LocalCosmeticCatalog::bundled)`. Outfits, favorites, seen flags and declared option metadata persist atomically while preserving unknown fields. Preview never writes. Active outfit metadata overrides last-used metadata; editing one outfit does not rewrite other saved outfits.

Final resource worker catalog is **5,860** real records, **5,856** complete sets, four partial. All complete sets are selectable, independently of native geometry support. `LocalCosmeticCatalog` publishes source metadata, original categories/display names, original multi-slot conflicts, and compact availability flags; dependency closures remain in `CosmeticCatalog`, not the web payload. No textures are decoded or bulk-loaded by this service. Catalog lookups use an immutable ID index, seen/favorites use sets when projecting the full inventory, and render-time `equipped()` copies only active references.

Worker validation: isolated `javac --release 21` + Gson 2.11.0 compilation and `dev.renderhud.menu.WebCosmeticsCheck`, plus `node --test src/test/java/dev/renderhud/menu/locker-settings-compat.test.cjs tools/web-bridge-compat/check.cjs` (34 tests passed). Root owns integrated client compilation, `NativeLockerCheck`, and real-WebOSR evidence; this worker has not run Gradle or launched Minecraft.

## Per-cosmetic options provider

`LocalCosmeticCatalog` now publishes recovered built-ins through `CosmeticRenderPolicy.offeredOptions`. Across the current complete local catalog this produces **2,756** cloth toggles, **485** PET shoulder controls, and **668** model-bounded height sliders. Actual **9433 Lunar Purple** exposes `showClothCloaksForOthers`, default false, enabled for the available offline solver. Generated controls carry `localOnly:true` and empty badges. Plus remains disconnected/false; this local option does not grant a service entitlement.

`WebCosmetics` uses the following metadata keys for both updates and current-value projection:

| Original option ID | Persisted metadata key |
| --- | --- |
| `showClothCloaksForOthers` | `clothCloak` |
| `cosmeticHeight` | `hatHeightOffset` |
| `flipArm` | `flipShoulder` |
| `showHatAboveHelmet` | `showHatsOverHelmet` |
| `showOverChestplate`, `showOverLeggings`, `showOverBoots` | Same as the option ID |

The previously exposed `showHatsOverHelmet` option alias is still accepted if explicitly source-declared. Other declared/custom options retain their own IDs as metadata keys. The provider preserves source options, nested children, custom fields, and metadata defaults; it suppresses a generated built-in when that ID is already declared. Unknown persisted keys, including stale option-ID fields, remain untouched. Current controls read the mapped metadata key, so a stale `showClothCloaksForOthers:true` cannot override `clothCloak:false`.

Both `requestData.options` and the projected cosmetic's `options` use active-outfit metadata before last-used metadata. The complete inventory projection follows the same rule. A literal false survives save/reopen; the original lossy overlay serializer is not used.

Model facts come from the verified original `lunar:cosmetics/indexes/hats.json` and `bodywear.json`, selected using the actual indexed mesh dependency and `indexType`. The two small indexes are read once during catalog construction; no geometry/texture bulk loading is added. Only the original HATS model subclass reads `heightOffsetRange`; for example, actual bandanna **9938** uses **[-1, 0.5]**. No height range is invented for Gecko Earmuffs **5650**, for other hat categories, or for BODYWEAR definitions that the original subclass does not interpret. The slider retains original `roundTo:0` and Float bounds, and updates validate those bounds.

Armor controls require the indexed model's explicit `showWithArmor:true` and an attachment with a supported armor slot. The HATS subclass forces HEAD; BODYWEAR uses declared `bodyPart`. HEAD maps to helmet, BODY to chest, and LEFT_LEG/RIGHT_LEG to legs; arms have no armor slot. The bundled indexes have no explicit true armor eligibility, so the current production projection adds no armor controls. Source-shaped fixtures exercise eligible models and the original helmet alias; category alone is not substituted for eligibility. `showOverBoots` remains supported when explicitly declared. Model/render implementations remain native-worker owned.

Run the isolated provider checks from the repository root:

```powershell
& 'fabric-mod/src/test/java/dev/renderhud/menu/run-cosmetics-checks.ps1'
```

The completed run passes **55,560 checks** and writes `fabric-mod/build/locker-options-check/result.json`, including production option counts and 9433's restored false value. It covers real 9433 options, real 9938 bounds, PET mapping, false overlay/shoulder persistence, saved-outfit precedence, nested custom options, source defaults, and unknown-field preservation. The cloth API check passes **245,554 assertions** after correcting the original helmet option ID; the existing **34 JS compatibility tests** also pass. Host/shared root files, frozen UI, and native model/render files were not changed for this provider update.
