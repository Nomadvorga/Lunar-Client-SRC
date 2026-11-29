# FPS and Coordinates settings ledger

Contract: `contract.json`; 63 reviewed declarations/routes. Exact owners, methods, descriptors, complete instructions and source excerpt hashes are retained there. Alias method IDs resolve through `witness-index.md`.

Native and Apollo namespaces are separate. This selected ledger does not close all global settings or anonymous/virtual HUD factory behavior. Packed Apollo color defaults are checked against captured constructor channel values without Java execution.

| Namespace | Key | Type | Default | Bounds | Instruction bindings |
|---|---|---|---|---|---|
| `native.FPS` | `enabled` | Boolean | `false` | — | `FPS.m00@1` default |
| `native.FPS` | `reverseOrder` | Boolean | `false` | — | `FPS.m00@12` default; `FPS.m00@10` key |
| `native.COORDINATES` | `enabled` | Boolean | `true` | — | `Coordinates.m00@1` default |
| `native.COORDINATES` | `showWhileTyping` | Boolean | `true` | — | `Coordinates.m00@25` default; `Coordinates.m00@23` key |
| `native.COORDINATES` | `textShadow` | Boolean | `true` | — | `Coordinates.m00@42` default; `Coordinates.m00@40` key |
| `native.COORDINATES` | `background` | Boolean | `true` | — | `Coordinates.m00@59` default; `Coordinates.m00@57` key |
| `native.COORDINATES` | `border` | Boolean | `false` | — | `Coordinates.m00@76` default; `Coordinates.m00@74` key |
| `native.COORDINATES` | `moveChildrenIndividually` | Boolean | `false` | — | `Coordinates.m00@191` default; `Coordinates.m00@189` key |
| `native.COORDINATES` | `decimalCoordinates` | Boolean | `false` | — | `Coordinates.m00@208` default; `Coordinates.m00@206` key |
| `native.COORDINATES` | `borderThickness` | Float | `0.5` | 0.5..3.0 | `Coordinates.m00@93` default; `Coordinates.m00@98` min; `Coordinates.m00@103` max |
| `native.COORDINATES` | `backgroundColor` | ARGB | `1862270976` | — | `Coordinates.m00@122` default |
| `native.COORDINATES` | `borderColor` | ARGB | `-1627389952` | — | `Coordinates.m00@140` default |
| `native.COORDINATES` | `mode` | Enum | `"VERTICAL"` | — | `Coordinates.m00@158` default |
| `native.COORDINATES` | `copyCoords` | Keybind | `"KEY_NONE"` | — | `Coordinates.m00@175` default |
| `native.sharedHUD` | `scale` | Float | `1.0` | 0.25..5.0 | `HudRenderer.m00@11` default; `HudRenderer.m00@15` min; `HudRenderer.m00@20` max |
| `native.TypedHUD` | `background` | Boolean | `true` | — | `TypedHud.m08@0` default |
| `native.TypedHUD` | `brackets` | Boolean | `true` | — | `TypedHud.m09@0` default |
| `native.TypedHUD` | `staticBackgroundWidth` | Boolean | `true` | — | `TypedHud.m10@0` default |
| `native.TypedHUD` | `staticBackgroundHeight` | Boolean | `true` | — | `TypedHud.m11@0` default |
| `native.TypedHUD` | `border` | Boolean | `false` | — | `TypedHud.m02@182` default |
| `native.TypedHUD` | `textShadow` | Boolean | `true` | — | `TypedHud.m02@199` default |
| `native.TypedHUD` | `textColor` | ARGB | `-1` | — | `TypedHud.m02@216` default |
| `native.TypedHUD` | `bracketColor` | ARGB | `-1` | — | `TypedHud.m02@233` default |
| `native.TypedHUD` | `backgroundColor` | ARGB | `1862270976` | — | `TypedHud.m02@250` default |
| `native.TypedHUD` | `borderColor` | ARGB | `-1627389952` | — | `TypedHud.m02@268` default |
| `native.TypedHUD` | `borderThickness` | Float | `0.5` | 0.5..3.0 | `TypedHud.m02@286` default; `TypedHud.m02@291` min; `TypedHud.m02@296` max |
| `native.FPS` | `backgroundWidth` | Integer | `56` | 50..62 | `FPS.m00@41` default; `FPS.m00@39` min; `FPS.m00@43` max |
| `native.FPS` | `backgroundHeight` | Integer | `18` | 10..22 | `FPS.m00@35` default; `FPS.m00@33` min; `FPS.m00@37` max |
| `native.CoordinatesChild` | `showLabel` | Boolean | `true` | — | `CoordinateChild.m00@12` default |
| `native.CoordinatesChild` | `labelColor` | ARGB | `-1` | — | `CoordinateChild.m00@30` default |
| `native.CoordinatesChild` | `enabled` | Boolean | `true` | — | `CoordinateChild.m00@1` default |
| `native.DirectionChild` | `cardinalDirection` | Boolean | `true` | — | `DirectionChild.m00@19` default |
| `native.DirectionChild` | `directionAffect` | Boolean | `true` | — | `DirectionChild.m00@36` default |
| `native.DirectionChild` | `directionAffectXColor` | ARGB | `-1` | — | `DirectionChild.m00@53` default |
| `native.DirectionChild` | `directionAffectZColor` | ARGB | `-1` | — | `DirectionChild.m00@70` default |
| `native.BiomeChild` | `presetBiomeColor` | Boolean | `true` | — | `BiomeChild.m00@20` default |
| `apollo.fps` | `enabled` | Boolean | `false` | — | `ApolloFps.m01@34` default; `ApolloFps.m01@14` key |
| `apollo.fps` | `scale` | Float | `1.0` | 0.25..5.0 | `ApolloFps.m01@90` min; `ApolloFps.m01@98` max; `ApolloFps.m01@106` default; `ApolloFps.m01@70` key |
| `apollo.fps` | `reverse-order` | Boolean | `false` | — | `ApolloFps.m01@162` default; `ApolloFps.m01@142` key |
| `apollo.fps` | `text-shadow` | Boolean | `true` | — | `ApolloFps.m01@226` default; `ApolloFps.m01@206` key |
| `apollo.fps` | `brackets` | Boolean | `true` | — | `ApolloFps.m01@282` default; `ApolloFps.m01@262` key |
| `apollo.fps` | `bracket-color` | ARGB | `-1` | — | `ApolloFps.m01@342` red; `ApolloFps.m01@345` green; `ApolloFps.m01@348` blue; `ApolloFps.m01@318` key |
| `apollo.fps` | `background` | Boolean | `true` | — | `ApolloFps.m01@406` default; `ApolloFps.m01@386` key |
| `apollo.fps` | `static-background-width` | Boolean | `true` | — | `ApolloFps.m01@470` default; `ApolloFps.m01@450` key |
| `apollo.fps` | `static-background-height` | Boolean | `true` | — | `ApolloFps.m01@534` default; `ApolloFps.m01@514` key |
| `apollo.fps` | `background-width` | Integer | `56` | 50..62 | `ApolloFps.m01@590` min; `ApolloFps.m01@598` max; `ApolloFps.m01@606` default; `ApolloFps.m01@570` key |
| `apollo.fps` | `background-height` | Integer | `18` | 10..22 | `ApolloFps.m01@663` min; `ApolloFps.m01@671` max; `ApolloFps.m01@679` default; `ApolloFps.m01@643` key |
| `apollo.fps` | `border` | Boolean | `false` | — | `ApolloFps.m01@736` default; `ApolloFps.m01@716` key |
| `apollo.fps` | `border-thickness` | Float | `0.5` | 0.5..3.0 | `ApolloFps.m01@792` min; `ApolloFps.m01@800` max; `ApolloFps.m01@808` default; `ApolloFps.m01@772` key |
| `apollo.fps` | `border-color` | ARGB | `-1627389952` | — | `ApolloFps.m01@869` red; `ApolloFps.m01@870` green; `ApolloFps.m01@871` blue; `ApolloFps.m01@872` alpha; `ApolloFps.m01@845` key |
| `apollo.fps` | `background-color` | ARGB | `1862270976` | — | `ApolloFps.m01@934` red; `ApolloFps.m01@935` green; `ApolloFps.m01@936` blue; `ApolloFps.m01@937` alpha; `ApolloFps.m01@910` key |
| `apollo.fps` | `text-color` | ARGB | `-1` | — | `ApolloFps.m01@998` red; `ApolloFps.m01@1001` green; `ApolloFps.m01@1004` blue; `ApolloFps.m01@974` key |
| `apollo.coordinates` | `enabled` | Boolean | `true` | — | `ApolloCoordinates.m01@34` default; `ApolloCoordinates.m01@14` key |
| `apollo.coordinates` | `scale` | Float | `1.0` | 0.25..5.0 | `ApolloCoordinates.m01@90` min; `ApolloCoordinates.m01@98` max; `ApolloCoordinates.m01@106` default; `ApolloCoordinates.m01@70` key |
| `apollo.coordinates` | `text-shadow` | Boolean | `true` | — | `ApolloCoordinates.m01@170` default; `ApolloCoordinates.m01@150` key |
| `apollo.coordinates` | `show-while-typing` | Boolean | `true` | — | `ApolloCoordinates.m01@226` default; `ApolloCoordinates.m01@206` key |
| `apollo.coordinates` | `background` | Boolean | `true` | — | `ApolloCoordinates.m01@282` default; `ApolloCoordinates.m01@262` key |
| `apollo.coordinates` | `border` | Boolean | `false` | — | `ApolloCoordinates.m01@338` default; `ApolloCoordinates.m01@318` key |
| `apollo.coordinates` | `border-thickness` | Float | `0.5` | 0.5..3.0 | `ApolloCoordinates.m01@394` min; `ApolloCoordinates.m01@402` max; `ApolloCoordinates.m01@410` default; `ApolloCoordinates.m01@374` key |
| `apollo.coordinates` | `decimal-coordinates` | Boolean | `false` | — | `ApolloCoordinates.m01@467` default; `ApolloCoordinates.m01@447` key |
| `apollo.coordinates` | `move-children-individually` | Boolean | `false` | — | `ApolloCoordinates.m01@523` default; `ApolloCoordinates.m01@503` key |
| `apollo.coordinates` | `background-color` | ARGB | `1862270976` | — | `ApolloCoordinates.m01@583` red; `ApolloCoordinates.m01@584` green; `ApolloCoordinates.m01@585` blue; `ApolloCoordinates.m01@586` alpha; `ApolloCoordinates.m01@559` key |
| `apollo.coordinates` | `border-color` | ARGB | `-1627389952` | — | `ApolloCoordinates.m01@647` red; `ApolloCoordinates.m01@648` green; `ApolloCoordinates.m01@649` blue; `ApolloCoordinates.m01@650` alpha; `ApolloCoordinates.m01@623` key |

## Native options absent from these Apollo holders

The reviewed native Coordinates parent declares `mode` and `copyCoords`; the selected public `ModCoordinates` holder does not declare matching paths for those two options. It does declare `decimal-coordinates` and `move-children-individually`, corresponding to native `decimalCoordinates` and `moveChildrenIndividually`. Child-specific native options and enablement also are not inferred as public holder declarations. Native camelCase names must pass the captured adapter's case conversion rather than being treated as Apollo keys directly.

## Reviewed qualifications

- `native.fps.enabled`: Constructor argument flows into enabled storage; effective cache has additional gates.
- `native.coordinates.mode`: Native-only key in these two Apollo holders.
- `native.coordinates.copyCoords`: Native-only key in these two Apollo holders.
- `native.typedHud.background`: Virtual default method for the reviewed FPS/ordinary child HUD route; unselected subclass overrides remain open.
- `native.typedHud.brackets`: Virtual default method for the reviewed FPS/ordinary child HUD route; unselected subclass overrides remain open.
- `native.typedHud.staticBackgroundWidth`: Virtual default method for the reviewed FPS/ordinary child HUD route; unselected subclass overrides remain open.
- `native.typedHud.staticBackgroundHeight`: Virtual default method for the reviewed FPS/ordinary child HUD route; unselected subclass overrides remain open.
- `native.fps.backgroundWidth`: Derived through SizeLimits tuple/factory/accessors, not directly from adjacent constructor literals.
- `native.fps.backgroundHeight`: Derived through SizeLimits tuple/factory/accessors, not directly from adjacent constructor literals.
- `apollo.fps.enabled`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.scale`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.reverse-order`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.text-shadow`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.brackets`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.bracket-color`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.background`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.static-background-width`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.static-background-height`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.background-width`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.background-height`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.border`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.border-thickness`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.border-color`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.background-color`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.fps.text-color`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.enabled`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.scale`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.text-shadow`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.show-while-typing`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.background`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.border`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.border-thickness`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.decimal-coordinates`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.move-children-individually`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.background-color`: Public option declaration; notifyClient is a declaration, not observed delivery.
- `apollo.coordinates.border-color`: Public option declaration; notifyClient is a declaration, not observed delivery.
