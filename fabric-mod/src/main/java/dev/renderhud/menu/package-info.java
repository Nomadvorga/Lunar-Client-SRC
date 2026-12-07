/**
 * Local bridge integration (Java 21, Gson only; no Minecraft/JNI dependency).
 *
 * <h2>Polling protocol v1</h2>
 * Construct {@link dev.renderhud.menu.MenuBridge} with the real game Host. On the game thread,
 * serialize bootstrap() as window.renderhudBridgeBootstrap BEFORE evaluating bridge.js and the
 * recovered original bundle. Do not interpolate JSON into quoted strings; use the JSON expression
 * directly (or a renderer's structured argument API). Poll renderhudBridge.drain(), a JSON string
 * containing [{id:number,method:string,args:array}]. Dispatch each command in order using
 * dispatchCommand(command). Evaluate renderhudBridge.respond(REPLY_JSON) for each returned
 * {id,result}. dispatch(method,args) can alternatively be used to form that envelope yourself.
 * Success for void operations is null. Expected failure resolves {ok:false,available:false,
 * error:{code,message}} and queues an original data:notification. No native JS callback is needed.
 * Then call refresh() and evaluate renderhudBridge.acceptEvents(EVENTS_JSON), using drainEvents().
 * Events are [{name,detail}], and detail is already parsed JSON. Do not JSON-stringify detail again.
 * Refresh also detects settings/editor changes and FPS changes made outside this bridge.
 *
 * <p>requestPayload(name,argument) resolves a JSON STRING, exactly as the recovered provider expects.
 * The polling bootstrap cache resolves that Promise immediately but still queues registration; a different
 * Java response emits an update. data:name[-argument] carries the parsed object. unregisterPayload
 * removes tracking/cache. Provider calls are method=provider,args=[operation,...arguments]; the
 * registry form method=invoke,args=[provider,operation,...arguments] is also accepted.
 * JS subscribe/unsubscribe retain actual functions locally; functions never cross the queue.
 * Queue and promises are per web-view lifetime; discard its MenuBridge when destroying the view.
 *
 * <h2>Original UI integration</h2>
 * /home uses the original singleplayer/multiplayer/store and bottom navigation IDs. btnMenu first
 * delegates to Host.openModBrowser(), which opens the translucent native MODS cards in Minecraft.
 * Explicit web adapter navigation, or a host without a native browser, opens the empty original
 * route / plus lockerSettings. Its original i31/ca/Fn components render GENERAL
 * categories interfaceOptions/cosmeticOptions/emoteOptions/sprayOptions. Imported local modules
 * are deliberately composed into those categories as rows with children, using the original
 * settings widgets, search, and drill-down behavior. Canonical settings.features keys retain
 * FEATURE ownership. settings-compat.js projects GENERAL aliases in the web view and translates
 * their edits back to the same canonical FEATURE callbacks and persisted owner values.
 * This composition is an integration choice: the frozen bundle has no /mods route, /hud Qr0/Xr0
 * is an FPS readout, and the recovered Java home Mods callback opened its native module browser.
 * Neither the generic lockerSettings window nor its category aliases establish an original web
 * module list. Native pages are the normal module/settings route; the web projection remains an
 * explicitly invoked adapter for contract checks.
 *
 * <p>Host.webPayload(name,argument) supplies recovered live module/settings data before fallback;
 * null means unhandled, while JsonNull is a handled null payload. Returned values are detached.
 * Host.webAction(provider,operation,args) receives detached arguments without provider/operation;
 * false means unhandled. Implemented local actions run before fallback rejection. Handled actions
 * refresh tracked providers; settings mutations also publish the original option:update envelope.
 * Hosts without these hooks retain the Minecraft-free FPS model for tests: mods.details id=fps,
 * settings FEATURE key=FPS, original HUD property x/y at twice GUI pixels, and unchanged scale.
 * The diagnostic web readout does not reproduce the game's FPS painter or its text formatting.
 *
 * <p>settings.update(scope,id,valueString,featureId), reset(scope,id,featureId), and
 * invokeAction(scope,id,featureId) retain original argument order and GENERAL/CONTROLS/PERFORMANCE/
 * REWIND/FEATURE scopes. Original controls send boolean/numeric strings, raw text/dropdown IDs,
 * and JSON object patches for colors; decoding and validation belong to each settings model.
 * setEditingKeybind(scope,id,featureId) and stopEditingKeybind() can be handled by the local host.
 * The original reducer consumes option:update=[{scope,id,option}], where id identifies the FEATURE
 * owner and option.id identifies the setting. Handled host settings update/reset and local HUD/UI
 * writes emit renderhud:persisted only after the persistence callback returns. Host failures do
 * not publish success. FPS fallback colors support static ARGB/HSV/opacity; animated chroma and
 * key capture require a host implementation rather than fabricated fallback behavior.
 * colors.add(JSON.stringify(patch)) and colors.remove(JSON.stringify(patch)) are local favorite
 * swatch operations used by original Ny. They persist up to twelve swatches in UI state, retain
 * chroma parameters as data, and remove matching HSBA colors using the recovered 0.015 tolerance.
 * Storing a chroma swatch does not imply that every destination setting supports animated colors.
 *
 * <p>homeTheme comes from HomeThemeCatalog and the recovered local background assets. The original
 * themeSelector overlay and Kn0/ry2 curtain call homeTheme.selectTheme(id) when the curtain closes,
 * including empty id for reset. selectDefaultTheme() and setBalloonHighscore(score) also persist
 * through the bridge's UI-state snapshot. Theme-card splash is a panorama prefix because the
 * original selector appends _0.png. Additional background/panorama/themeId fields let the parent
 * compositor paint the selected recovered background behind the transparent web document.
 * Sound actions call Host.playHomeSound(operation), preserving playSound/playSuccessSound/
 * playFailSound for source-specific host playback; its compatible default uses the game click. Store-coins opens
 * the recovered public URL. Wrapped requires an authenticated Lunar account and Advent requires
 * the Lunar launcher; neither is represented as a working local service.
 * Reset selects the catalog's automatic current season. refresh() persists season normalization
 * so expired manual overrides do not return when a later seasonal window recurs.
 *
 * <p>uiState.setWindowState(id,width,height,x,y,fullscreen,shown) preserves null fields;
 * setSortState(id,value), setQuickNavigationState(JSON.stringify({order:[],pinned:[]})) persist
 * through Host.persistUiState. advancedMode is stored in this local UI-state object too.
 * language.selectLanguage(code), setForceUnicode(boolean), resetToDefault() use installed Host
 * languages and actual game persistence. Bundled English/Russian dictionaries are used when
 * present, with an English fallback. game-exit quits only on /home in the main menu, otherwise
 * closes GUI. setScreen(NULL) returns to /home from a main-menu subview, otherwise closes GUI.
 * setActiveRoute acknowledges original router paths without navigation feedback. Compatibility
 * acknowledgements /mods and /settings canonicalize to /; they are not routes in the frozen bundle.
 * showHome/showModBrowser/showModuleSettings emit route events with {route,state}. Module settings
 * resolve mods.details id/featureId before emitting lockerSettings with params.featureId for the
 * adapter's original-widget targeting. escape()/handleEscape() dismiss a web layer first, return
 * title-screen subviews to home, and let the parent close an in-game root when unhandled.
 *
 * <p>Overlay events use {overlay,state:boolean,params:{}}. Original overlay shells, including
 * themeSelector, account views, friends and local storage settings, can open independently of
 * backend availability. Unhandled authenticated/service mutations still return unavailable and
 * notify visibly; empty/offline service payloads do not invent accounts, multiplayer data, or
 * catalog contents. Bootstrap includes the full active overlay envelope for late subscriptions.
 * Host only receives validated http(s) URIs through openUri; no file/process/token API is exposed.
 * A pre-bound native lunarInternalInvoke is retained by bridge.js on WebOSR; polling is used by
 * other hosts. Both paths use these same Java dispatcher and provider contracts.
 *
 * <h2>Evidence</h2>
 * All JS references below are to canonical d2f97c959d3708b00306de66833674d608744c97/readable/static/index.js:
 * l0/v2 178991-179065 (wire types); J70 181849-181951 (API); settings f70 180866-180896;
 * uiState x70 180971-180992; home FT/OC 185128-185681; HUD Qr0/Xr0 185755-185823;
 * colors Ny 185824-186044; language ro0 186237-186317; settings ca/i31 186336-186699;
 * overlay Yn0 196232-196313; bootstrap subscriptions/router 221640-221733.
 * Original option types/scopes 161670-161701; icon ordinals 89339/89343.
 * Frozen tools/web-runtime/runtime/ui/static/index.js byte slices confirm settings f70 at 7688284,
 * the option:update reducer at 7650861, ca/i31 at 7789661/7795500, homeTheme S70 at 7697880,
 * selector Kn0 at 8003300, and the original route set at 8463000 (no /mods or /settings).
 *
 * <p>Authorized Java paths relative to decompiled/render-complete/raw/com/moonsworth/lunar/client/:
 * bridge registry COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/
 * CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:76-192;
 * provider COIRICIRIIORIRCORHOHICHOHHHRHO.java:36-58 (settings update/reset/action);
 * provider CCIHRCIHIIRIRCCRORROORHRRRICCC.java:23-35 and
 * OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/IHIHROICRRHCROCIIIOOHIIHICORIH.java:59-105
 * (window argument order); IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HHIICHROIRHHCIRCIIOCOOHICCRIOC.java:421-461
 * (base option schema), OOOIOHCCCRHHIIRHHIORRIOIRORICO.java:589-605 (colors);
 * OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:400-448 (mod details/settings),
 * OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:207-214 (HUD properties),
 * OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:246-258 (FPS base settings).
 * Home IDs and callback/provider locations are indexed in ui-recovery/evidence/java-bridge.json.
 * Its homeNavigation provider source ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:41 constructs the native
 * COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 * for gui.components.btnMenu. settings provider COIRICIRIIORIRCORHOHICHOHHHRHO.java:61-74 declares
 * keybind editing; its FEATURE update/reset/action argument order is retained at :41-58.
 * colors provider CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:28-74 declares local add/remove and color
 * decoding. OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/
 * COCIOCRRHIIRIROIHICIROOIIHCHIR.java:31-38,83-100 establishes the twelve-color local palette.
 * IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java:103-120 is its equality rule.
 */
package dev.renderhud.menu;
