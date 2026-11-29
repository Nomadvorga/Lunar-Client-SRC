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
 * Refresh also detects F8/editor changes and FPS changes made outside this bridge.
 *
 * <p>requestPayload(name,argument) resolves a JSON STRING, exactly as the recovered provider expects.
 * The bootstrap cache resolves that Promise immediately but still queues registration; a different
 * Java response emits an update. data:name[-argument] carries the parsed object. unregisterPayload
 * removes tracking/cache. Provider calls are method=provider,args=[operation,...arguments]; the
 * registry form method=invoke,args=[provider,operation,...arguments] is also accepted.
 * JS subscribe/unsubscribe retain actual functions locally; functions never cross the queue.
 * Queue and promises are per web-view lifetime; discard its MenuBridge when destroying the view.
 *
 * <h2>Original UI integration</h2>
 * /home uses real singleplayer/multiplayer and bottom navigation IDs. btnMenu opens /hud plus
 * lockerSettings, an existing overlay whose i31/ca/Fn components render GENERAL interfaceOptions.
 * That category contains ONLY the installed FPS options, mirrored in features.FPS. This is an
 * intentional local composition of original widgets: the original JS /hud (Qr0/Xr0) is only a
 * readout, and its main mod browser was native. No invented mod browser, cosmetic backend, or
 * synthetic preview payload is used. mods.details contains one id=fps (required by Qr0); the
 * settings FEATURE identifier is FPS (the original Java feature ID). HUD property x/y are twice
 * GUI pixels as in the original serializer; scale is unchanged; position is top_left. The original
 * diagnostic readout does not reproduce the game's FPS painter styling or its text formatting.
 *
 * <p>settings.update(scope,id,valueString,featureId), reset(scope,id,featureId), and
 * invokeAction(scope,id,featureId) use GENERAL/empty feature or FEATURE/FPS. Primitive values are
 * JSON-encoded strings; colors are JSON object patches with hex=AARRGGBB (or RRGGBB), hue,
 * saturation, brightness, opacity in [0,1]. Animated chroma is unavailable. The scale option's
 * original actionButton badge invokes Host.openHudEditor(). The Host persists each validated
 * detached HUD snapshot; normalization uses the existing HudSettings ranges. option:update is an array of
 * {scope,id,option}, where id is the FEATURE id, not the option id. renderhud:persisted reports
 * accepted HUD/UI-state writes. No success notification is emitted if persistence throws.
 *
 * <p>uiState.setWindowState(id,width,height,x,y,fullscreen,shown) preserves null fields;
 * setSortState(id,value), setQuickNavigationState(JSON.stringify({order:[],pinned:[]})) persist
 * through Host.persistUiState. advancedMode is stored in this local UI-state object too.
 * language.selectLanguage(code), setForceUnicode(boolean), resetToDefault() use Host state and
 * persistence. Only installed Host.languages are accepted. UI labels currently use local English
 * fallback text; selecting a game language still updates/persists the actual game language.
 * game-exit quits only on /home in the main menu, otherwise closes GUI. setScreen(NULL) returns
 * to /home from a main-menu subview, otherwise closes GUI. setActiveRoute is a router ACK,
 * whereas showHome/showHudSettings emit route events with {route,state}. Overlay events use
 * {overlay,state:boolean,params:{}}. External services resolve unavailable and notify visibly.
 * No URI, file, process, authentication, or token APIs are exposed by Host.
 *
 * <h2>Evidence</h2>
 * All JS references below are to canonical d2f97c959d3708b00306de66833674d608744c97/readable/static/index.js:
 * l0/v2 178991-179065 (wire types); J70 181849-181951 (API); settings f70 180866-180896;
 * uiState x70 180971-180992; home FT/OC 185128-185681; HUD Qr0/Xr0 185755-185823;
 * colors Ny 185824-186044; language ro0 186237-186317; settings ca/i31 186336-186699;
 * overlay Yn0 196232-196313; bootstrap subscriptions/router 221640-221733.
 * Original option types/scopes 161670-161701; icon ordinals 89339/89343.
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
 */
package dev.renderhud.menu;
