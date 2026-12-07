// Run: node --test tools/web-bridge-compat/check.cjs (Node built-ins only; no game/browser).
const { test } = require("node:test");
const assert = require("node:assert/strict");
const fs = require("node:fs");
const path = require("node:path");
const vm = require("node:vm");
const root = path.resolve(__dirname, "../..");
const bridgeSource = fs.readFileSync(path.join(root, "src/main/resources/assets/renderhud/web/bridge.js"), "utf8");
const compatSource = fs.readFileSync(path.join(root, "src/main/resources/assets/renderhud/web/settings-compat.js"), "utf8");
const original = fs.readFileSync(path.join(root, "tools/web-runtime/runtime/ui/static/index.js"), "utf8");
const plain = value => JSON.parse(JSON.stringify(value));
const flush = async () => { for (let count = 0; count < 8; count++) await Promise.resolve(); };
const commands = window => JSON.parse(window.renderhudBridge.drain());

function setup({ payloads = [], native, compat = false, overlay, root, body, documentElement, head, MutationObserver } = {}) {
  class CustomEvent extends Event {
    constructor(name, options = {}) { super(name, options); this.detail = options.detail; }
  }
  class Input extends EventTarget {
    constructor() { super(); this.tagName = "INPUT"; this.value = ""; this.attributes = {}; }
    setAttribute(name, value) { this.attributes[name] = value; }
    blur() { window.document.activeElement = null; }
  }
  const document = new EventTarget();
  document.createElement = () => new EventTarget();
  document.head = head;
  document.documentElement = documentElement || new DomNode("html");
  document.body = body || document.documentElement.querySelector("body") || new DomNode("body");
  if (!document.body.parentElement) document.documentElement.append(document.body);
  if (root && !root.parentElement) document.body.append(root);
  document.getElementById = id => [document.documentElement, ...document.documentElement.querySelectorAll("*"),
    ...(document.head ? [document.head, ...document.head.children] : [])].find(element => element.id === id) || null;
  document.activeElement = null;
  const window = { document, CustomEvent, Event, HTMLInputElement: Input, MutationObserver,
    getComputedStyle: element => {
      for (let node = element; node; node = node.parentElement) if (node.fontSize) return { fontSize: node.fontSize };
      return { fontSize: "14px" };
    },
    MouseEvent: class extends Event { constructor(name, options) { super(name, options); this.button = options.button; } },
    renderhudBridgeBootstrap: { protocol: 1, route: "/home", state: { isMainMenu: true }, payloads, overlay } };
  if (native) { window.__renderHudWebOsrBridge = true; window.lunarInternalInvoke = native; }
  const context = vm.createContext({ window });
  vm.runInContext(bridgeSource, context);
  if (compat) vm.runInContext(compatSource, context);
  return window;
}

const category = (id, children) => ({ id, name: id, type: "category", children, value: null, default: null });
const option = (id, value, extra = {}) => ({ id, name: id, type: "toggle", value, default: value,
  children: [], badges: [], isHidden: false, ...extra });
const settings = features => ({ general: [], performance: [], controls: [], rewind: [], features });
const entry = (name, payload, argument = "") => ({ name, payload, argument });
const nodes = rows => (rows || []).flatMap(row => [row, ...nodes(row.children)]);
const findSource = (row, id) => nodes(row.children).find(child => child.renderhudSource && child.renderhudSource.id === id);

test("all 12 bundled Roboto faces register locally when head is ready without changing font selections", () => {
  const makeHead = () => ({ children: [], appendChild(child) { this.children.push(child); } });
  for (const delayed of [false, true]) {
    const head = makeHead(), window = setup({ head: delayed ? undefined : head });
    if (delayed) {
      assert.equal(head.children.length, 0);
      window.document.head = head;
      window.document.dispatchEvent(new Event("DOMContentLoaded"));
    }
    window.document.dispatchEvent(new Event("DOMContentLoaded"));
    assert.equal(head.children.length, 1);
    const [style] = head.children;
    assert.equal(style.id, "renderhud-local-roboto");
    const faces = [...style.textContent.matchAll(/@font-face\{([^}]+)\}/g)];
    assert.equal(faces.length, 12);
    assert.equal(style.textContent.replace(/@font-face\{[^}]+\}/g, "").trim(), "");
    const actual = new Set();
    for (const [, face] of faces) {
      assert.match(face, /font-family:"Roboto";/);
      const weight = /font-weight:(\d+);/.exec(face)[1], fontStyle = /font-style:(\w+);/.exec(face)[1];
      actual.add(weight + "/" + fontStyle);
      const url = /src:url\("([^"]+)"\)/.exec(face)[1];
      assert.ok(fs.existsSync(path.join(root, "tools/web-runtime/runtime/ui", url)), url);
      assert.match(face, /format\("truetype"\)/);
      assert.doesNotMatch(face, /https?:|DMSans|Panton/);
    }
    assert.deepEqual([...actual].sort(), [100, 300, 400, 500, 700, 900].flatMap(weight => [weight + "/normal", weight + "/italic"]).sort());
  }
});

test("native binding remains the transport and provider results retain JSON-string wire format", async () => {
  const calls = [];
  const window = setup({ native: async (method, ...args) => {
    calls.push([method, ...args]);
    return method === "requestPayload" ? '{"details":[{"id":"fps"}]}' : undefined;
  } });
  assert.equal(window.renderhudBridge.transport, "native");
  assert.equal(JSON.parse(await window.lunar.requestPayload("mods")).details[0].id, "fps");
  assert.equal(await window.lunar.onClick("gui.components.singleplayer"), null);
  assert.deepEqual(calls, [["requestPayload", "mods", ""], ["onClick", "gui.components.singleplayer"]]);
  assert.deepEqual(commands(window), []);
  assert.equal(window.renderhudBridge.pendingCount, 0);
});

test("native rejection and encoded host failures settle and emit visible errors", async () => {
  const window = setup({ native: async method => {
    if (method === "reject") throw new Error("JNI unavailable");
    return '{"ok":false,"error":{"code":"invalid_value","message":"Invalid value"}}';
  } });
  const errors = [];
  window.lunar.subscribe("renderhud:error", event => errors.push(plain(event.detail)));
  assert.equal((await window.lunar.reject()).ok, false);
  assert.equal(JSON.parse(await window.lunar.invalid()).ok, false);
  assert.deepEqual(errors.map(error => error.code), ["transport_failure", "invalid_value"]);
  assert.equal(window.renderhudBridge.pendingCount, 0);
});

test("document-ready restore keeps original provider calls inside the adapter after WebOSR native rebinding", async () => {
  const calls = [], value = settings({ FPS: [option("shadow", true)] });
  const transport = async (...args) => {
    calls.push(args);
    return args[0] === "requestPayload" ? JSON.stringify(value) : '{"ok":true}';
  };
  const window = setup({ native: transport, compat: true, payloads: [entry("settings", value)] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings"));
  const alias = findSource(payload.general[0].children[0], "shadow");
  const bridge = window.renderhudBridge, compat = window.renderhudSettingsCompat;
  let events = 0;
  window.lunar.subscribe("binding-check", () => { events++; });
  calls.length = 0;
  // Model WebOSR replacing the public global after the early host script.
  window.lunarInternalInvoke = transport;
  for (let repeat = 0; repeat < 3; repeat++) bridge.restoreInvokeBinding();
  const result = await window.lunarInternalInvoke("settings", "update", "GENERAL", alias.id, "false", "");
  assert.equal(JSON.parse(result).ok, true);
  assert.deepEqual(calls, [["settings", "update", "FEATURE", "shadow", "false", "FPS"]]);
  assert.equal(window.renderhudBridge, bridge);
  assert.equal(window.renderhudSettingsCompat, compat);
  window.lunarInternalAccept("binding-check", {});
  assert.equal(events, 1, "restoring does not recreate adapters or duplicate subscriptions");
  assert.equal(bridge.pendingCount, 0, "the captured native transport does not recurse into the restored wrapper");
});

test("new pushed data wins over an older initial request and over out-of-order responses", async () => {
  const window = setup();
  const first = window.lunar.requestPayload("settings");
  const [a] = commands(window);
  window.lunarInternalAccept("data:settings", { revision: 2 });
  window.renderhudBridge.respond(a.id, '{"revision":1}');
  assert.equal(JSON.parse(await first).revision, 2);
  const second = window.lunar.requestPayload("settings");
  const third = window.lunar.requestPayload("settings");
  const [b, c] = commands(window);
  window.renderhudBridge.respond(c.id, '{"revision":4}');
  window.renderhudBridge.respond(b.id, '{"revision":3}');
  await second; await third;
  assert.equal(JSON.parse(await window.lunar.requestPayload("settings")).revision, 4);
});

test("route and overlay late replay is cancelled by unsubscribe and newer live navigation", async () => {
  const window = setup();
  window.lunarInternalAccept("overlay", { overlay: "lockerSettings", state: true, params: { featureId: "FPS" } });
  const routes = [], overlays = [];
  const removed = event => overlays.push(event.detail);
  window.lunar.subscribe("overlay", removed);
  window.lunar.unsubscribe("overlay", removed);
  window.lunar.subscribe("route", event => routes.push(event.detail.route));
  window.lunarInternalAccept("route", { route: "/language", state: {} });
  window.lunar.subscribe("overlay", event => overlays.push(plain(event.detail)));
  await flush();
  assert.deepEqual(routes, ["/language"]);
  assert.deepEqual(overlays, [{ overlay: "lockerSettings", state: true, params: { featureId: "FPS" } }]);
  window.lunarInternalAccept("overlay", { overlay: "lockerSettings", state: false, params: {} });
  const reopened = [];
  window.lunar.subscribe("overlay", event => reopened.push(event.detail.state));
  await flush(); assert.deepEqual(reopened, [false]);
});

test("fast remount replays current data then refreshes despite original v2's local cached payload", async () => {
  const window = setup({ payloads: [entry("mods", { revision: 1 })] });
  const initial = window.lunar.requestPayload("mods");
  const [request] = commands(window);
  window.renderhudBridge.respond(request.id, '{"revision":1}');
  await initial;
  const old = () => {};
  window.lunar.subscribe("data:mods", old); await flush();
  const registered = commands(window);
  for (const command of registered) window.renderhudBridge.respond(command.id, '{"revision":1}');
  window.lunar.unsubscribe("data:mods", old);
  window.lunarInternalAccept("data:mods", { revision: 2 });
  const values = [1]; // Frozen v2 calls t(lastPayload) synchronously after subscribing.
  window.lunar.subscribe("data:mods", event => values.push(event.detail.revision));
  await flush();
  const [refresh] = commands(window);
  assert.equal(refresh.method, "requestPayload");
  window.renderhudBridge.respond(refresh.id, '{"revision":3}');
  assert.deepEqual(values, [1, 2, 3]);
});

test("option:update patches cached settings so a remount cannot resurrect a saved old option", async () => {
  const window = setup({ payloads: [entry("settings", settings({ FPS: [category("hud", [option("enabled", false)])] }))] });
  window.lunarInternalAccept("option:update", [{ scope: "FEATURE", id: "FPS", option: option("enabled", true) }]);
  const value = JSON.parse(await window.lunar.requestPayload("settings"));
  assert.equal(value.features.FPS[0].children[0].value, true);
});

test("textarea focus cannot re-enable game keybinds while an overlay still holds authority", async () => {
  const window = setup();
  window.document.activeElement = { tagName: "TEXTAREA" };
  window.document.dispatchEvent(new Event("focusin"));
  await flush();
  assert.deepEqual(commands(window).map(command => command.args), [[false]]);
  window.lunar.setAllowKeybinds(false);
  window.document.activeElement = null;
  window.document.dispatchEvent(new Event("focusout"));
  await flush(); assert.deepEqual(commands(window), []);
  window.lunar.setAllowKeybinds(true);
  assert.deepEqual(commands(window).map(command => command.args), [[true]]);
});

function fixture() {
  const features = {};
  const details = [];
  for (let index = 0; index < 99; index++) {
    const feature = "FEATURE_" + index;
    features[feature] = [category("general", [option("enabled", true), option("position", "2", {
      type: "text", nativeKind: "NUMBER", min: -10, max: 10, roundTo: 0.1
    }), option("text", "original", { type: "text", nativeKind: "TEXT" })]),
    category("actions", [option("@web:native", null, { type: "button", description: "Open supplemental settings.", actionButton: { text: "Open" } })])];
    details.push({ id: "module-" + index, featureId: feature, name: "Module " + index,
      enabled: true, allowed: true, children: [] });
  }
  const value = settings(features);
  value.general = [category("original", [option("advancedMode", true), option("streamerMode", false)])];
  return { value, details };
}

function originalCa(payload, { selected = "interfaceOptions", child = null, search = "" } = {}) {
  const start = original.indexOf("const ca=e=>");
  const end = original.indexOf("},i31=", start) + 1;
  assert.ok(start > 0 && end > start, "frozen ca component boundary exists");
  const source = original.slice(start, end).replace("const ca=", "globalThis.__ca=");
  const state = { settings: payload };
  const states = [selected, child, search];
  let hookIndex = 0;
  const jsx = (type, props) => ({ type, props });
  const context = {
    i: { jsx, jsxs: jsx, Fragment: "Fragment" },
    m: { useState: () => { const index = hookIndex++; return [states[index], value => { states[index] = value; }]; }, useRef: () => ({ current: null }),
      useMemo: fn => fn(), useCallback: fn => fn, useEffect: () => {} },
    n2: fn => fn(state), b7: () => true, H0: { GENERAL: "GENERAL", CONTROLS: "CONTROLS", PERFORMANCE: "PERFORMANCE", REWIND: "REWIND", FEATURE: "FEATURE" },
    f0: { CATEGORY: "category", CHECKBOX: "checkbox" }, c21: { ADVANCED: "ADVANCED" },
    H: { setting: {}, playClickSound() {} }, Q: () => ({ type: "svg", props: {} }), K: new Proxy({}, { get: (_, key) => key })
  };
  for (const match of source.matchAll(/i\.jsx[s]?\(([$A-Za-z0-9]+)/g)) {
    if (!(match[1] in context) && match[1] !== "i") context[match[1]] = match[1];
  }
  vm.runInNewContext(source, context);
  const tree = context.__ca({ scopes: [{ scope: "GENERAL", whitelist: ["interfaceOptions", "cosmeticOptions", "emoteOptions", "sprayOptions"] }] });
  const widgets = [];
  const visit = node => {
    if (!node || typeof node !== "object") return;
    if (node.type === "Fn") widgets.push(node.props);
    if (Array.isArray(node)) node.forEach(visit);
    else for (const value of Object.values(node)) visit(value);
  };
  visit(tree);
  return { tree, widgets, states };
}

test("all 99 FEATURE pages reach original ca/Fn widgets, using the frozen whitelist and drill-down", async () => {
  const { value, details } = fixture();
  const window = setup({ compat: true, payloads: [entry("mods", { details }), entry("settings", value)] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings"));
  assert.equal(payload.renderhudComposition, "original-general-widgets-with-feature-aliases");
  assert.deepEqual(payload.features, value.features, "canonical FEATURE trees remain unchanged");
  const { widgets } = originalCa(payload);
  assert.equal(widgets.length, 99);
  for (const widget of widgets) {
    assert.equal(widget.scope, "GENERAL");
    assert.equal(widget.option.type, "toggle");
    assert.equal(widget.option.children.length, 2);
    const page = originalCa(payload, { child: widget.option.id });
    assert.equal(page.widgets.length, 2);
    assert.ok(page.widgets.every(row => row.option.type !== "category"));
    const group = page.widgets[0];
    assert.equal(group.option.renderhudSource.id, "general");
    const number = originalCa(payload, { child: group.option.id }).widgets.find(row => row.option.nativeKind === "NUMBER");
    window.lunarInternalInvoke("settings", "update", "GENERAL", number.option.id, "5", "");
    const command = commands(window).at(-1);
    assert.equal(command.method, "settings");
    assert.deepEqual(command.args, ["update", "FEATURE", "position", "5", widget.option.renderhudFeatureId]);
  }
  assert.ok(payload.general.some(node => node.children && node.children.some(child => child.id === "original")),
    "canonical GENERAL IDs remain available to original root selectors");
});

test("alias module toggles, reset, key capture, actions and registry-form calls preserve canonical arguments", async () => {
  const { value, details } = fixture();
  const window = setup({ compat: true, payloads: [entry("mods", { details }), entry("settings", value)] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings"));
  const row = payload.general[0].children[0], numeric = findSource(row, "position"), action = findSource(row, "@web:native");
  commands(window);
  window.lunarInternalInvoke("settings", "update", "GENERAL", row.id, "false", "");
  window.lunarInternalInvoke("settings", "reset", "GENERAL", numeric.id, "");
  window.lunarInternalInvoke("settings", "setEditingKeybind", "GENERAL", numeric.id, "");
  window.lunarInternalInvoke("invoke", "settings", "invokeAction", "GENERAL", action.id, "");
  assert.deepEqual(commands(window).map(command => [command.method, command.args]), [
    ["mods", ["setEnabled", "module-0", false]],
    ["settings", ["reset", "FEATURE", "position", "FEATURE_0"]],
    ["settings", ["setEditingKeybind", "FEATURE", "position", "FEATURE_0"]],
    ["invoke", ["settings", "invokeAction", "FEATURE", "@web:native", "FEATURE_0"]]
  ]);
});

test("NUMBER text accepts transient signed input, clamps on commit, cancels invalid drafts, and preserves TEXT", async () => {
  const { value, details } = fixture();
  const window = setup({ compat: true, payloads: [entry("mods", { details }), entry("settings", value)] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings"));
  const [row] = payload.general[0].children, number = findSource(row, "position"), text = findSource(row, "text");
  commands(window);
  const input = new window.HTMLInputElement();
  window.document.activeElement = input;
  for (const encoded of ["-", "-3", "-3.", "-3.5"]) {
    input.value = encoded;
    await window.lunarInternalInvoke("settings", "update", "GENERAL", number.id, encoded, "");
  }
  assert.deepEqual(commands(window), []);
  const blur = new Event("focusout"); Object.defineProperty(blur, "target", { value: input });
  window.document.activeElement = null;
  window.document.dispatchEvent(blur);
  const [commit] = commands(window);
  assert.deepEqual(commit.args, ["update", "FEATURE", "position", "-3.5", "FEATURE_0"]);
  window.document.activeElement = input;
  await window.lunarInternalInvoke("settings", "update", "GENERAL", number.id, "100", "");
  window.document.activeElement = null; window.document.dispatchEvent(blur);
  assert.equal(commands(window).at(-1).args[3], "10");
  window.document.activeElement = input;
  await window.lunarInternalInvoke("settings", "update", "GENERAL", number.id, "oops", "");
  assert.equal(window.renderhudSettingsCompat.handleEscape(), true);
  assert.equal(input.value, "2");
  assert.deepEqual(commands(window), []);
  window.lunarInternalInvoke("settings", "update", "GENERAL", text.id, "quotes \" and spaces", "");
  assert.equal(commands(window).at(-1).args[3], 'quotes " and spaces');
});

test("mods and option events reproject aliases without adding aliases to canonical source payloads", async () => {
  const { value, details } = fixture();
  const window = setup({ compat: true, payloads: [entry("mods", { details }), entry("settings", value)] });
  await flush();
  const updates = [];
  window.lunar.subscribe("option:update", event => updates.push(plain(event.detail)));
  const changed = option("position", "8", { type: "text", nativeKind: "NUMBER", min: -10, max: 10 });
  window.lunarInternalAccept("option:update", [{ scope: "FEATURE", id: "FEATURE_0", option: changed }]);
  assert.equal(updates[0].length, 2);
  assert.equal(updates[0][1].scope, "GENERAL");
  const latest = JSON.parse(await window.lunar.requestPayload("settings"));
  assert.equal(latest.features.FEATURE_0[0].children[1].id, "position");
  assert.equal(findSource(latest.general[0].children[0], "position").value, "8");
  details[0].enabled = false;
  window.lunarInternalAccept("data:mods", { details }); await flush();
  const refreshed = JSON.parse(await window.lunar.requestPayload("settings"));
  assert.equal(refreshed.general[0].children[0].value, false);
  assert.equal(refreshed.general[0].children.length, 99);
});

test("99 owners and 3867 leaves retain recursive groups, source IDs, and the original navigation path", async () => {
  const { value, details } = fixture();
  let count = 0;
  for (let owner = 0; owner < 99; owner++) {
    const leaves = Array.from({ length: owner < 6 ? 40 : 39 }, (_, index) => {
      count++;
      return option("path/" + index, "raw \" text", { type: "text", nativeKind: "TEXT" });
    });
    value.features["FEATURE_" + owner] = [category("root", [
      { ...category("outer", [category("inner", leaves)]), nativeId: "native-group", expandedByDefault: false }
    ])];
  }
  assert.equal(count, 3867);
  value.ownerCount = 99; value.optionCount = count;
  const window = setup({ compat: true, payloads: [entry("settings", value), entry("mods", { details })] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings"));
  assert.equal(payload.ownerCount, 99); assert.equal(payload.optionCount, 3867);
  assert.deepEqual(payload.features, value.features);
  const modules = originalCa(payload).widgets;
  let reached = 0;
  for (const module of modules) {
    let current = module.option;
    for (const expected of ["root", "outer", "inner"]) {
      const page = originalCa(payload, { child: current.id });
      assert.equal(page.widgets.length, 1);
      current = page.widgets[0].option;
      assert.equal(current.renderhudSource.id, expected);
      assert.equal(current.type, "button");
      assert.ok(current.description);
      if (expected === "outer") {
        assert.equal(current.nativeId, "native-group");
        assert.equal(current.expandedByDefault, false);
      }
    }
    const page = originalCa(payload, { child: current.id });
    reached += page.widgets.length;
    for (const row of page.widgets) assert.equal(row.option.type, "text");
  }
  assert.equal(reached, 3867);
  assert.equal(new Set(nodes(payload.general).filter(row => row.nativeKind === "TEXT").map(row => row.id)).size, 3867);
});

test("hidden branches, option events, alias collisions, and disabled mutations preserve source authority", async () => {
  const hidden = { ...category("@renderhud:group", [option("same", true)]), isHidden: true };
  const value = settings({ A: [hidden], B: [category("group", [option("same", true, { enabled: false, canReset: false })])] });
  const window = setup({ compat: true, payloads: [entry("settings", value)] });
  await flush();
  let payload = JSON.parse(await window.lunar.requestPayload("settings"));
  const a = payload.general[0].children[0], b = payload.general[0].children[1];
  assert.notEqual(findSource(a, "same").id, findSource(b, "same").id);
  assert.ok(findSource(a, "same").id.startsWith("@@renderhud:"));
  assert.equal(a.children[0].isHidden, true);
  assert.equal(findSource(a, "same").isHidden, true);
  commands(window);
  for (const operation of ["update", "reset", "invokeAction", "setEditingKeybind"]) {
    const args = operation === "update" ? ["true", ""] : [""];
    await window.lunarInternalInvoke("settings", operation, "GENERAL", findSource(b, "same").id, ...args);
  }
  assert.deepEqual(commands(window), []);
  const updates = [];
  window.lunar.subscribe("option:update", event => updates.push(plain(event.detail)));
  window.lunarInternalAccept("option:update", [{ scope: "FEATURE", id: "A", option: option("same", false) }]);
  assert.equal(updates[0][1].option.isHidden, true);
  payload = JSON.parse(await window.lunar.requestPayload("settings"));
  assert.equal(findSource(payload.general[0].children[0], "same").value, false);
});

test("NUMBER Enter, invalid blur, host normalization, rejection and unbounded ranges use saved values", async () => {
  const { value, details } = fixture();
  const source = value.features.FEATURE_0[0].children[1];
  source.hasRange = false; source.min = 0; source.max = 0;
  const window = setup({ compat: true, payloads: [entry("mods", { details }), entry("settings", value)] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings"));
  const numeric = findSource(payload.general[0].children[0], "position");
  const input = new window.HTMLInputElement(); input.isConnected = true;
  window.document.activeElement = input; commands(window);
  await window.lunarInternalInvoke("settings", "update", "GENERAL", numeric.id, "+1.25e2", "");
  const enter = new Event("keydown", { cancelable: true });
  Object.defineProperties(enter, { target: { value: input }, key: { value: "Enter" } });
  window.document.dispatchEvent(enter);
  assert.equal(enter.defaultPrevented, true);
  const [commit] = commands(window);
  assert.equal(commit.args[3], "+1.25e2");
  window.lunarInternalAccept("option:update", [{ scope: "FEATURE", id: "FEATURE_0", option: { ...source, value: "125" } }]);
  assert.equal(input.value, "125");
  window.renderhudBridge.respond(commit.id, null); await flush();
  window.document.activeElement = input;
  await window.lunarInternalInvoke("settings", "update", "GENERAL", numeric.id, "-", "");
  const blur = new Event("focusout"); Object.defineProperty(blur, "target", { value: input });
  window.document.dispatchEvent(blur);
  assert.equal(input.value, "125"); assert.deepEqual(commands(window), []);
  await window.lunarInternalInvoke("settings", "update", "GENERAL", numeric.id, "126", "");
  window.document.dispatchEvent(blur);
  const rejected = commands(window).find(command => command.method === "settings");
  window.renderhudBridge.respond(rejected.id, '{"ok":false,"error":{"code":"invalid_value"}}');
  await flush(); assert.equal(input.value, "125");
});

test("color patches remain raw and unavailable alpha/chroma use original native action badges", async () => {
  const color = option("color", "rgba(255, 0, 0, 1)", { type: "color_picker", nativeKind: "COLOR", hex: "ffff0000",
    hue: 0, saturation: 1, brightness: 1, alpha: 1, alphaAllowed: true, chromaAllowed: true,
    chroma: { available: true, chroma: { value: false }, chromaSpeed: { value: 40, min: 1, max: 100 },
      chromaType: { value: "STATIC", choices: [{ id: "STATIC", name: "Static" }] } } });
  const restricted = { ...plain(color), id: "restricted", type: "button", alphaAllowed: false, chromaAllowed: false,
    nativeSupplemental: true, description: "Edit this color in native settings.", actionButton: { text: "Edit color" } };
  const window = setup({ compat: true, payloads: [entry("settings", settings({ A: [category("group", [color, restricted,
    option("chroma", false), option("chromaSpeed", "40", { type: "text", nativeKind: "NUMBER" })])] }))] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings"));
  const group = payload.general[0].children[0].children[0];
  const rows = originalCa(payload, { child: group.id }).widgets;
  assert.equal(rows[0].option.type, "color_picker");
  assert.deepEqual(rows[0].option.chroma, color.chroma);
  assert.equal(rows[1].option.type, "button");
  assert.equal(rows[1].option.actionButton.text, "Edit color");
  assert.equal(rows[1].option.alphaAllowed, false);
  assert.equal(rows[1].option.chromaAllowed, false);
  assert.equal(rows[2].option.renderhudSource.id, "chroma");
  assert.equal(rows[3].option.renderhudSource.id, "chromaSpeed");
  commands(window);
  const patch = '{"hue":0.25,"opacity":0.5,"chroma":{"chroma":true,"chromaType":"STATIC"}}';
  window.lunarInternalInvoke("settings", "update", "GENERAL", rows[0].option.id, patch, "");
  window.lunarInternalInvoke("settings", "invokeAction", "GENERAL", rows[1].option.id, "");
  assert.deepEqual(commands(window).map(command => command.args), [
    ["update", "FEATURE", "color", patch, "A"], ["invokeAction", "FEATURE", "restricted", "A"]
  ]);
});

// Small DOM implementation for original-component contracts; it does not run a browser/game.
class DomNode extends EventTarget {
  constructor(tag = "div", text = "") {
    super(); this.tagName = tag.toUpperCase(); this.text = text; this.children = []; this.attributes = {};
    const classes = new Set();
    this.classList = { add: (...names) => names.forEach(name => classes.add(name)),
      remove: (...names) => names.forEach(name => classes.delete(name)), contains: name => classes.has(name),
      [Symbol.iterator]: () => classes[Symbol.iterator]() };
  }
  setAttribute(name, value) { this.attributes[name] = String(value); }
  getAttribute(name) { return this.attributes[name] ?? null; }
  removeAttribute(name) { delete this.attributes[name]; }
  append(child) { child.parentElement = this; this.children.push(child); return child; }
  get textContent() { return this.text + this.children.map(child => child.textContent).join(""); }
  get previousElementSibling() {
    if (!this.parentElement) return null;
    return this.parentElement.children[this.parentElement.children.indexOf(this) - 1] || null;
  }
  querySelectorAll(selector) {
    return this.children.flatMap(child => [child, ...child.querySelectorAll("*")])
      .filter(child => selector === "*" || child.tagName.toLowerCase() === selector);
  }
  querySelector(selector) { return this.querySelectorAll(selector)[0] || null; }
  dispatchEvent(event) {
    const path = [this];
    if (event.bubbles) for (let node = this.parentElement; node; node = node.parentElement) path.push(node);
    for (const node of path) {
      EventTarget.prototype.dispatchEvent.call(node, event);
      if (event.cancelBubble) break;
    }
    return !event.defaultPrevented;
  }
  click() { this.dispatchEvent(new Event("click", { bubbles: true })); }
}

function frozenOptionRenderer(update = () => {}) {
  const jsx = (type, props) => ({ type, props });
  const context = { i: { jsx, jsxs: jsx, Fragment: "Fragment" },
    m: { useMemo: fn => fn(), useCallback: fn => fn, useEffect() {},
      useState: initial => [initial, () => {}], useRef: initial => ({ current: initial }),
      forwardRef: component => props => component(props, null), useImperativeHandle() {} },
    S: (tag, styles) => props => jsx(tag, { ...props, frozenStyles: styles }), $1: ".text",
    // Frozen Z passes plain strings through Ez, whose text formatter emits a nested span.
    Ez: props => jsx("span", { children: props.text }),
    xi1: { fonts: {} },
    f0: { CATEGORY: "category", TOGGLE: "toggle" },
    Fe: { FULL: "FULL", COMPACT: "COMPACT" }, XK2: {}, Q: () => jsx("svg", {}),
    H: { setting: { update }, playClickSound() {} } };
  // Execute the real wrappers: p2 maps its onClick API to onMouseDown, whereas lb2
  // selects sidebar entries on click. Mapping all props.onClick straight to DOM hid run01's bug.
  for (const [name, startMarker, endMarker] of [["__yC", "yC=({scope", ",mG2="], ["__dh", "dh=e=>", ",AD="],
    ["__p2", ",p2=e=>", ",bw2="], ["__lb2", ",lb2=({label", ",KX="],
    ["__Z", ",Z=m.forwardRef(", ";Z.displayName"], ["__sG2", ",sG2=", ",lG2="],
    ["__k0", ",k0=m.forwardRef(", ",mb="], ["__Ew2", ",Ew2=S(", ",Dw2="],
    ["__Fn", ",Fn=e=>", ";var c6="]]) {
    const start = original.indexOf(startMarker), end = original.indexOf(endMarker, start);
    assert.ok(start > 0 && end > start);
    const source = original.slice(start, end).replace(/^[^=]+=/, "globalThis." + name + "=");
    for (const match of source.matchAll(/i\.jsx[s]?\(([$A-Za-z_][$A-Za-z0-9_]*)/g)) {
      if (!(match[1] in context) && match[1] !== "i") context[match[1]] = match[1];
    }
    vm.runInNewContext(source, context);
  }
  context.dh = context.__dh;
  context.p2 = context.__p2;
  context.Z = context.__Z;
  context.k0 = context.__k0;
  context.Ew2 = context.__Ew2;
  context.yC = context.__yC;
  context.Fn = context.__Fn;
  const control = props => jsx("span", { children: props.option.name });
  context.to0 = { toggle: control, text: context.__sG2, default: () => null };
  return (tree, parent, changed) => {
    const render = (node, into) => {
      if (node == null || typeof node === "boolean") return;
      if (Array.isArray(node)) { node.forEach(child => render(child, into)); return; }
      if (typeof node !== "object") { into.text += String(node); return; }
      const props = node.props || {};
      if (typeof node.type === "function") { render(node.type(props), into); return; }
      if (typeof context[node.type] === "function") { render(context[node.type](props), into); return; }
      if (node.type === "Fragment") { render(props.children, into); return; }
      if (node.type === "$8") { render(props.name, into); return; }
      const element = into.append(new DomNode(node.type === "Sw2" ? "input"
        : ["svg", "span"].includes(node.type) ? node.type : "div"));
      if (props.fontSize) element.fontSize = props.fontSize;
      if (element.tagName === "INPUT") {
        element.value = props.value;
        element.addEventListener("input", () => props.onChange({ target: element }));
      }
      if (props.frozenStyles) {
        element.frozenStyles = props.frozenStyles;
        element.classList.add("c-textInput", "c-textInput-md-size-" + props.size);
        if (props.error) element.classList.add("c-textInput-red-error-true");
      }
      for (const [property, eventName] of [["onClick", "click"], ["onMouseDown", "mousedown"]]) {
        if (typeof props[property] === "function") element.addEventListener(eventName, event => { props[property](event); changed(); });
      }
      if (node.type === "H6") {
        const sidebar = element.append(new DomNode());
        for (const entry of props.sidebarEntries || []) {
          render(context.__lb2(entry), sidebar);
        }
      }
      if (props.text) element.append(new DomNode("span", props.text));
      render(props.children, element);
    };
    render(tree, parent);
  };
}

test("frozen sG2 treats missing error as red, ignores numeric schema and needs a full dh row for labels", () => {
  assert.ok(original.includes('o?"cv":`${c}-${s[c]}`'), "frozen Stitches preserves the variant name/value in class suffixes");
  const source = option("x", "70.0", { name: "X", type: "text", nativeKind: "NUMBER",
    inputType: "number", hasRange: true, min: -100, max: 100, maxLength: 32, error: "" });
  const render = frozenOptionRenderer();
  const make = props => {
    const panel = new DomNode();
    render({ type: "Fn", props: { scope: "GENERAL", option: source, ...props } }, panel, () => {});
    return panel;
  };
  const raw = make(), input = raw.querySelector("input");
  assert.equal(input.value, "70.0");
  assert.ok(input.parentElement.classList.contains("c-textInput-red-error-true"), "option.error does not reach sG2's prop");
  assert.equal(raw.textContent, "", "compact dh supplies no title and sG2 supplies no label");
  for (const attr of ["type", "min", "max", "maxlength", "aria-label"]) assert.equal(input.getAttribute(attr), null);
  const explicit = make({ error: "", option: { ...source, description: "Horizontal position." } });
  assert.ok(!explicit.querySelector("input").parentElement.classList.contains("c-textInput-red-error-true"));
  assert.equal(explicit.textContent, "X");
  assert.equal(make({ error: "Enter a number" }).querySelector("input").parentElement.frozenStyles.variants.error.true.background,
    "var(--colors-accents-redstone-red-alpha-3)", "the actual frozen error variant supplies the screenshot's red background");
});

async function textHarness(extraFeatures = {}) {
  const sources = [
    option("x", "70.0", { name: "X", type: "text", nativeKind: "NUMBER", inputType: "number", hasRange: true, min: -100, max: 100 }),
    option("y", "46.0", { name: "Y", type: "text", nativeKind: "NUMBER", inputType: "number", hasRange: false }),
    option("scale", "1.0", { name: "Scale", type: "text", nativeKind: "NUMBER", inputType: "number", hasRange: true, min: 0.1, max: 10 }),
    option("width", "56", { name: "Background Width", type: "text", nativeKind: "NUMBER", inputType: "number", hasRange: true, min: 0, max: 1000 }),
    option("height", "18", { name: "Background Height", type: "text", nativeKind: "NUMBER", inputType: "number", hasRange: true, min: 0, max: 1000 }),
    option("text", "", { name: "Custom Text", type: "text", nativeKind: "TEXT", maxLength: 32 }),
    option("prefix", "[FPS]", { name: "Prefix", type: "text", nativeKind: "TEXT", maxLength: 16, description: "Text before the counter." })
  ];
  const body = new DomNode("body"), portal = body.append(new DomNode()), panel = portal.append(new DomNode());
  const search = body.append(new DomNode("input")); search.classList.add("c-search-red-error-true");
  const allObservers = new Set();
  class MutationObserver {
    constructor(callback) { this.callback = callback; }
    observe(target, options) { this.target = target; this.options = options; allObservers.add(this); }
    disconnect() { allObservers.delete(this); }
  }
  const value = settings({ FPS: [category("hud", sources)], ...extraFeatures });
  const window = setup({ compat: true, body, MutationObserver, payloads: [entry("settings", value)] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings")), group = payload.general[0].children[0].children[0];
  const render = frozenOptionRenderer((scope, id, text, feature) => window.lunarInternalInvoke("settings", "update", scope, id, text, feature));
  const mount = async (error) => {
    for (const node of panel.children) node.parentElement = null;
    panel.children = [];
    const page = originalCa(payload, { child: group.id });
    if (error !== undefined) for (const widget of page.widgets) widget.error = error;
    render(page.tree, panel, () => {});
    for (const observer of [...allObservers]) observer.callback();
    await flush();
  };
  await mount(); commands(window);
  return { window, body, panel, search, sources, value, payload, group, observers: allObservers, mount,
    get controls() { return panel.querySelectorAll("input"); } };
}

test("adapted NUMBER and TEXT use the real frozen text widgets with visible labels, valid saved values and source constraints", async () => {
  const ui = await textHarness();
  assert.deepEqual(ui.payload.features, ui.value.features, "the canonical schema is preserved");
  assert.equal(ui.controls.length, ui.sources.length);
  for (const [index, input] of ui.controls.entries()) {
    const source = ui.sources[index], alias = findSource(ui.group, source.id);
    assert.ok(ui.panel.textContent.includes(source.name), source.name + " has a visible full-row label");
    assert.equal(input.getAttribute("aria-label"), source.name);
    assert.equal(input.value, source.value);
    assert.equal(input.getAttribute("aria-invalid"), "false");
    assert.ok(![...input.parentElement.classList].some(name => name.endsWith("-error-true")), source.name + " starts without false red validation");
    assert.ok(alias.description);
    for (const key of ["nativeKind", "inputType", "hasRange", "min", "max", "maxLength", "value", "default"])
      assert.deepEqual(alias[key], source[key], key + " retains source ownership");
  }
  assert.equal(ui.controls[0].getAttribute("inputmode"), "decimal");
  assert.equal(ui.controls[0].getAttribute("aria-description"), "Range: -100 to 100.");
  assert.equal(ui.controls[1].getAttribute("aria-description"), null, "unbounded NUMBER has no invented range");
  assert.equal(ui.controls[5].getAttribute("maxlength"), "32");
  assert.equal(findSource(ui.group, "prefix").description, "Text before the counter.");
  assert.equal(ui.search.getAttribute("aria-label"), null);
  assert.ok(ui.search.classList.contains("c-search-red-error-true"), "unrelated search inputs are untouched");
  await ui.mount();
  assert.equal(ui.controls[0].getAttribute("aria-invalid"), "false", "a new portal's text controls are corrected again");
  const wrapper = ui.controls[0].parentElement;
  wrapper.classList.add("c-textInput-red-error-true"); // React reapplies sG2's unchanged error prop on a later commit.
  for (const observer of ui.observers) {
    assert.ok(observer.target === ui.body);
    assert.deepEqual(plain(observer.options.attributeFilter), ["class"]);
    observer.callback();
  }
  await flush();
  assert.ok(!wrapper.classList.contains("c-textInput-red-error-true"));
  assert.equal(ui.observers.size, 1, "one persistent observer handles text mount and class updates");
  let classWrites = 0;
  for (const operation of ["add", "remove"]) {
    const mutate = wrapper.classList[operation];
    wrapper.classList[operation] = (...names) => { classWrites++; mutate(...names); };
  }
  for (const observer of ui.observers) observer.callback();
  await flush();
  assert.equal(classWrites, 0, "settled correction makes no class writes that could retrigger MutationObserver indefinitely");
  await ui.mount("Host validation failed");
  assert.ok(ui.panel.textContent.includes("Host validation failed"));
  assert.equal(ui.controls[0].getAttribute("aria-invalid"), "true");
  assert.ok(ui.controls[0].parentElement.classList.contains("c-textInput-red-error-true"), "an explicit error is preserved");
});

test("real sG2/k0 edits keep numeric drafts, meaningful invalid state, bounded commits and plain TEXT", async () => {
  const ui = await textHarness(), { window } = ui;
  const input = ui.controls[0]; window.document.activeElement = input;
  const edit = value => { input.value = value; input.dispatchEvent(new Event("input", { bubbles: true })); };
  for (const value of ["70.0", "46.0", "1.0", "56", "18", "-3.5", "+.5", "6.02e1"]) {
    edit(value);
    assert.equal(input.value, value);
    assert.equal(input.getAttribute("aria-invalid"), "false", value);
    assert.ok(![...input.parentElement.classList].some(name => name.endsWith("-error-true")), value);
  }
  assert.deepEqual(commands(window), [], "typing remains local until blur/Enter");
  for (const value of ["-", "NaN", "Infinity", "101"]) {
    edit(value); assert.equal(input.getAttribute("aria-invalid"), "true", value);
    assert.ok([...input.parentElement.classList].some(name => name.endsWith("-error-true")), value);
  }
  const enter = new Event("keydown", { cancelable: true });
  Object.defineProperties(enter, { target: { value: input }, key: { value: "Enter" } });
  window.document.dispatchEvent(enter);
  assert.equal(input.value, "100");
  assert.equal(input.getAttribute("aria-invalid"), "false");
  assert.deepEqual(commands(window).find(command => command.method === "settings").args, ["update", "FEATURE", "x", "100", "FPS"]);
  const text = ui.controls[5]; window.document.activeElement = text;
  text.value = 'quotes " and spaces'; text.dispatchEvent(new Event("input", { bubbles: true }));
  assert.equal(text.getAttribute("aria-label"), "Custom Text");
  assert.deepEqual(commands(window).find(command => command.method === "settings").args,
    ["update", "FEATURE", "text", 'quotes " and spaces', "FPS"]);
  window.document.activeElement = input; edit("-");
  assert.equal(window.renderhudSettingsCompat.handleEscape(), true);
  assert.equal(input.value, "70.0");
  assert.equal(input.getAttribute("aria-invalid"), "false");
  assert.deepEqual(commands(window), []);
});

test("restoring an overwritten public binding restores frozen text-widget validation and blur commits", async () => {
  const ui = await textHarness(), { window } = ui, input = ui.controls[0];
  let bypassed = 0;
  window.lunarInternalInvoke = () => { bypassed++; return Promise.resolve(null); };
  window.renderhudBridge.restoreInvokeBinding();
  window.document.activeElement = input;
  input.value = "not-a-number"; input.dispatchEvent(new Event("input", { bubbles: true }));
  assert.equal(input.getAttribute("aria-invalid"), "true");
  assert.deepEqual(commands(window), []);
  input.value = "71"; input.dispatchEvent(new Event("input", { bubbles: true }));
  assert.equal(input.getAttribute("aria-invalid"), "false");
  const blur = new Event("focusout"); Object.defineProperty(blur, "target", { value: input });
  window.document.dispatchEvent(blur);
  assert.deepEqual(commands(window).find(command => command.method === "settings").args,
    ["update", "FEATURE", "x", "71", "FPS"]);
  assert.equal(bypassed, 0);
});

test("duplicate text labels do not borrow another owner's range or length; the real alias edit resolves their schema", async () => {
  const ui = await textHarness({ OTHER: [category("other", [
    option("other-x", "text", { name: "X", type: "text", nativeKind: "TEXT", maxLength: 1 }),
    option("other-text", "", { name: "Custom Text", type: "text", nativeKind: "TEXT", maxLength: 8 })
  ])] });
  const [number] = ui.controls, text = ui.controls[5];
  assert.equal(number.getAttribute("aria-label"), "X");
  assert.equal(number.getAttribute("aria-description"), null);
  assert.equal(number.getAttribute("maxlength"), null);
  assert.equal(text.getAttribute("maxlength"), null);
  ui.window.document.activeElement = number;
  number.value = "-3.5"; number.dispatchEvent(new Event("input", { bubbles: true }));
  assert.equal(number.getAttribute("aria-description"), "Range: -100 to 100.");
  assert.equal(number.getAttribute("aria-invalid"), "false");
  assert.equal(number.getAttribute("maxlength"), null);
  ui.window.document.activeElement = text;
  text.value = "plain text"; text.dispatchEvent(new Event("input", { bubbles: true }));
  assert.equal(text.getAttribute("maxlength"), "32");
  for (const observer of ui.observers) observer.callback();
  await flush();
  assert.equal(text.getAttribute("maxlength"), "32", "precise schema binding survives later class updates");
  assert.deepEqual(commands(ui.window).find(command => command.method === "settings").args,
    ["update", "FEATURE", "text", "plain text", "FPS"]);
});

test("deep links select Mods with lb2 click and enter yC's sibling View via p2 mousedown; Escape backs through ca groups", async () => {
  const { value, details } = fixture();
  value.features.FEATURE_12[0].children.push(category("nested", [option("nested-enabled", true)]));
  const root = new DomNode(); root.id = "root";
  const window = setup({ compat: true, root, payloads: [entry("mods", { details }), entry("settings", value)] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings"));
  const renderOption = frozenOptionRenderer();
  let scene = originalCa(payload, { selected: "cosmeticOptions", search: "no matching setting" });
  const render = () => {
    scene = originalCa(payload, { selected: scene.states[0], child: scene.states[1], search: scene.states[2] });
    root.children = []; renderOption(scene.tree, root, render);
  };
  render();
  const tab = root.querySelectorAll("*").find(node => !node.children.length && node.textContent === "Mods");
  tab.dispatchEvent(new window.MouseEvent("mousedown", { bubbles: true, button: 0 }));
  assert.equal(scene.states[0], "cosmeticOptions", "lb2 ignores a left mousedown without click");
  assert.equal(window.renderhudSettingsCompat.open("module-12"), true);
  await flush();
  const row = payload.general[0].children[12];
  assert.equal(scene.states[0], "interfaceOptions");
  assert.equal(scene.states[1], row.id);
  assert.equal(scene.states[2], "", "the actual Mods tab also clears the previous search");
  // Click alone never activates the actual p2 wrapper. Bubble left mousedown from its label.
  const view = root.querySelectorAll("*").find(node => !node.children.length && /^View /.test(node.textContent));
  view.click();
  assert.equal(scene.states[1], row.id);
  view.dispatchEvent(new window.MouseEvent("mousedown", { bubbles: true, button: 0 }));
  assert.equal(scene.states[1], row.children[0].id);
  const nestedView = root.querySelectorAll("*").find(node => !node.children.length && /^View /.test(node.textContent));
  nestedView.dispatchEvent(new window.MouseEvent("mousedown", { bubbles: true, button: 0 }));
  assert.equal(scene.states[1], row.children[0].children.at(-1).id);
  assert.equal(window.renderhudSettingsCompat.handleEscape(), true);
  assert.equal(scene.states[0], row.children[0].id); assert.equal(scene.states[1], null);
  assert.equal(window.renderhudSettingsCompat.handleEscape(), true);
  assert.equal(scene.states[0], row.id); assert.equal(scene.states[1], null);
  assert.equal(window.renderhudSettingsCompat.handleEscape(), true);
  assert.equal(scene.states[0], "interfaceOptions");
  assert.equal(window.renderhudSettingsCompat.handleEscape(), false);
});

// React commits and MutationObserver callbacks occur after the event, so use separate
// microtasks for each here. The frozen ca/p2/lb2/yC/dh still own all navigation handlers.
async function navigationHarness({ overlay, deferredMount = false } = {}) {
  const { value, details } = fixture();
  const root = new DomNode(); root.id = "root";
  const body = new DomNode("body"); body.append(root);
  // Frozen i31 wraps ca in Z8, which portals the settings modal beside #root in BODY.
  let portal = new DomNode(), panel = portal.append(new DomNode());
  const allObservers = new Set();
  class MutationObserver {
    constructor(callback) { this.callback = callback; }
    observe(target, options) { this.target = target; this.options = options; allObservers.add(this); }
    disconnect() { allObservers.delete(this); }
  }
  const window = setup({ compat: true, root, body, overlay, MutationObserver,
    payloads: [entry("mods", { details }), entry("settings", value)] });
  await flush();
  const payload = JSON.parse(await window.lunar.requestPayload("settings"));
  const renderOption = frozenOptionRenderer();
  let scene = originalCa(payload, { selected: "cosmeticOptions" }), scheduled = false;
  const render = () => {
    scene = originalCa(payload, { selected: scene.states[0], child: scene.states[1], search: scene.states[2] });
    if (!portal.parentElement) body.append(portal);
    for (const node of panel.children) node.parentElement = null;
    panel.children = [];
    const renderedPanel = panel;
    renderOption(scene.tree, panel, () => {
      if (scheduled) return;
      scheduled = true;
      Promise.resolve().then(() => { scheduled = false; if (renderedPanel === panel) render(); });
    });
    Promise.resolve().then(() => {
      for (const observer of [...allObservers]) {
        // Only notify observers whose actual target contains this settings commit.
        for (let node = panel; node; node = node.parentElement) {
          if (node === observer.target) { observer.callback(); break; }
        }
      }
    });
  };
  const remount = () => {
    if (portal.parentElement) {
      const parent = portal.parentElement;
      parent.children.splice(parent.children.indexOf(portal), 1); portal.parentElement = null;
    }
    portal = new DomNode(); panel = portal.append(new DomNode());
    scene = originalCa(payload, { selected: "cosmeticOptions" });
    render();
  };
  if (!deferredMount) { render(); await flush(); }
  return { window, root, body, payload, render, remount,
    get observers() { return new Set([...allObservers].filter(observer => !observer.options.attributes)); },
    get portal() { return portal; }, get panel() { return panel; }, get scene() { return scene; } };
}

test("deep links find the frozen settings portal beside an existing empty #root", async () => {
  const ui = await navigationHarness();
  assert.equal(ui.window.document.getElementById("root"), ui.root);
  assert.equal(ui.root.querySelectorAll("*").length, 0);
  assert.equal(ui.portal.parentElement, ui.body);
  ui.window.renderhudSettingsCompat.open("FEATURE_12");
  assert.ok([...ui.observers][0].target === ui.body, "observe the portal's BODY, not the React mount");
  await flush();
  assert.equal(ui.scene.states[0], "interfaceOptions");
  assert.equal(ui.scene.states[1], ui.payload.general[0].children[12].id);
  assert.equal(ui.observers.size, 0);
  const title = ui.panel.querySelectorAll("*").find(node => !node.children.length && node.textContent === "Module 12");
  assert.equal(title.tagName, "SPAN", "the frozen Z title has Ez's nested text span");
  assert.equal(ui.window.getComputedStyle(title).fontSize, "24px", "the span inherits its Z wrapper's font size");
  assert.equal(ui.window.renderhudSettingsCompat.handleEscape(), true);
  await flush();
  assert.equal(ui.scene.states[0], "interfaceOptions");
  assert.equal(ui.scene.states[1], null);
});

test("a settings portal remains reachable without any #root mount", async () => {
  const ui = await navigationHarness({ deferredMount: true });
  ui.body.children = []; ui.root.parentElement = null;
  assert.equal(ui.window.document.getElementById("root"), null);
  ui.window.renderhudSettingsCompat.open("module-34");
  ui.render(); await flush();
  assert.equal(ui.scene.states[1], ui.payload.general[0].children[34].id);
});

test("opening before BODY exists observes documentElement and follows the later portal mount", async () => {
  const ui = await navigationHarness({ deferredMount: true });
  const document = ui.window.document, html = document.documentElement;
  html.children = []; ui.body.parentElement = null; document.body = null;
  ui.window.renderhudSettingsCompat.open("FEATURE_56");
  assert.ok([...ui.observers][0].target === html);
  await flush();
  document.body = ui.body; html.append(ui.body);
  ui.render(); await flush();
  assert.equal(ui.scene.states[1], ui.payload.general[0].children[56].id);
  assert.equal(ui.observers.size, 0);
});

test("a bootstrap module overlay waits for mounted frozen DOM and an asynchronous Mods-tab commit", async () => {
  const ui = await navigationHarness({ deferredMount: true,
    overlay: { overlay: "lockerSettings", state: true, params: { section: "mods", featureId: "FEATURE_1" } } });
  assert.equal(ui.panel.children.length, 0);
  assert.equal(ui.observers.size, 1);
  ui.render(); await flush();
  assert.equal(ui.scene.states[0], "interfaceOptions");
  assert.equal(ui.scene.states[1], ui.payload.general[0].children[1].id);
  assert.equal(ui.observers.size, 0, "successful navigation disconnects its observer");
});

test("host root+module overlay sequences switch owners from nested detail and reopen after close", async () => {
  const ui = await navigationHarness(), { window } = ui;
  const hostOpen = featureId => {
    window.lunarInternalAccept("route", { route: "/", state: {} });
    window.lunarInternalAccept("overlay", { overlay: "lockerSettings", state: true, params: { section: "mods" } });
    window.lunarInternalAccept("overlay", { overlay: "lockerSettings", state: true, params: { section: "mods", featureId } });
  };
  for (const index of [12, 34, 56]) {
    hostOpen("FEATURE_" + index); await flush();
    const row = ui.payload.general[0].children[index];
    assert.equal(ui.scene.states[1], row.id);
    const view = ui.panel.querySelectorAll("*").find(node => !node.children.length && /^View /.test(node.textContent));
    view.dispatchEvent(new window.MouseEvent("mousedown", { bubbles: true, button: 0 }));
    await flush(); assert.equal(ui.scene.states[1], row.children[0].id);
  }
  assert.equal(window.renderhudSettingsCompat.handleEscape(), true); await flush();
  assert.equal(ui.scene.states[0], ui.payload.general[0].children[56].id);
  assert.equal(window.renderhudSettingsCompat.handleEscape(), true); await flush();
  assert.equal(ui.scene.states[0], "interfaceOptions");
  assert.equal(window.renderhudSettingsCompat.handleEscape(), false);
  window.lunarInternalAccept("overlay", { overlay: "lockerSettings", state: false, params: {} });
  hostOpen("FEATURE_12"); await flush();
  assert.equal(ui.scene.states[1], ui.payload.general[0].children[12].id);
});

test("the diagnostic's same-batch show/close pairs retain the final module through deferred portal commits", async () => {
  for (const commit of ["deferred", "reuse", "replace"]) {
    const ui = await navigationHarness({ deferredMount: commit === "deferred" });
    if (commit === "replace") {
      ui.window.renderhudSettingsCompat.open("FEATURE_1"); await flush();
      assert.equal(ui.scene.states[1], ui.payload.general[0].children[1].id);
      // React can commit an overlay replacement before the Promise selector runs. Old
      // handlers still exist during delivery of the batch, then belong to an unmounted ca.
      Promise.resolve().then(ui.remount);
    }
    const oldPortal = ui.portal;
    const events = [
      { overlay: "lockerSettings", state: true, params: { section: "mods" } },
      { overlay: "lockerSettings", state: false, params: { section: "mods" } },
      { overlay: "lockerSettings", state: true, params: { section: "mods" } },
      { overlay: "lockerSettings", state: false, params: { section: "mods" } },
      { overlay: "lockerSettings", state: true, params: { section: "mods", featureId: "FEATURE_12" } }
    ];
    for (const event of events) ui.window.lunarInternalAccept("overlay", event);
    if (commit === "deferred") { await flush(); ui.render(); }
    await flush();
    assert.equal(ui.scene.states[1], ui.payload.general[0].children[12].id, commit);
    assert.equal(ui.observers.size, 0, commit);
    if (commit === "replace") assert.ok(ui.portal !== oldPortal, "a newly mounted portal receives the deep link");
  }
});

test("closing or escaping before a delayed module mount cancels its pending deep link", async () => {
  for (const cancel of ["close", "escape"]) {
    const ui = await navigationHarness({ deferredMount: true });
    ui.window.lunarInternalAccept("overlay", { overlay: "lockerSettings", state: true, params: { featureId: "FEATURE_1" } });
    await flush(); assert.equal(ui.observers.size, 1);
    if (cancel === "close") ui.window.lunarInternalAccept("overlay", { overlay: "lockerSettings", state: false, params: {} });
    else assert.equal(ui.window.renderhudSettingsCompat.handleEscape(), false);
    assert.equal(ui.observers.size, 0);
    ui.render(); await flush();
    assert.equal(ui.scene.states[0], "cosmeticOptions");
    assert.equal(ui.scene.states[1], null);
  }
});
