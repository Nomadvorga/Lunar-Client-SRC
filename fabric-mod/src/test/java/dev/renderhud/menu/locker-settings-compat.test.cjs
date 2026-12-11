// Run: node --test src/test/java/dev/renderhud/menu/locker-settings-compat.test.cjs
const { test } = require("node:test");
const assert = require("node:assert/strict");
const fs = require("node:fs");
const path = require("node:path");
const vm = require("node:vm");
const resources = path.resolve(__dirname, "../../../../../main/resources/assets/renderhud/web");
const bridgeSource = fs.readFileSync(path.join(resources, "bridge.js"), "utf8");
const compatSource = fs.readFileSync(path.join(resources, "settings-compat.js"), "utf8");
const plain = value => JSON.parse(JSON.stringify(value));
const flush = async () => { for (let count = 0; count < 8; count++) await Promise.resolve(); };
const setting = (id, value) => ({ id, name: id, type: "toggle", value, default: value, children: [] });
const categories = ["interfaceOptions", "cosmeticOptions", "emoteOptions", "sprayOptions"];
const sourceSettings = () => ({
  general: categories.map(id => ({ id, name: id, type: "category", children: [setting(id + "Control", true)] })),
  controls: [], performance: [], rewind: [], features: { FPS: [setting("textShadow", true)] }
});

function setup(route = "/home") {
  class CustomEvent extends Event { constructor(name, options = {}) { super(name); this.detail = options.detail; } }
  const document = new EventTarget();
  const root = { querySelectorAll: () => [], children: [] };
  Object.assign(document, { createElement: () => new EventTarget(), body: root, documentElement: root, activeElement: null });
  const window = { document, CustomEvent, renderhudBridgeBootstrap: {
    protocol: 1, route, state: { isMainMenu: true }, payloads: [
      { name: "settings", argument: "", payload: sourceSettings() },
      { name: "mods", argument: "", payload: { details: [{ id: "fps", featureId: "FPS", name: "FPS", enabled: true }] } }
    ]
  } };
  const context = vm.createContext({ window });
  vm.runInContext(bridgeSource, context);
  vm.runInContext(compatSource, context);
  return window;
}

test("Locker bootstrap preserves original category and control IDs on the first request", async () => {
  const window = setup("/locker");
  const actual = JSON.parse(await window.lunar.requestPayload("settings", ""));
  assert.equal(actual.renderhudComposition, "original-locker-settings");
  assert.deepEqual(actual.general, sourceSettings().general);
  assert.deepEqual(actual.features, sourceSettings().features);
  await flush();
  assert.deepEqual(JSON.parse(await window.lunar.requestPayload("settings", "")).general, sourceSettings().general);
});

test("route changes reproject the original Locker settings and restore module composition", async () => {
  const window = setup();
  await flush();
  let actual = JSON.parse(await window.lunar.requestPayload("settings", ""));
  assert.equal(actual.renderhudComposition, "original-general-widgets-with-feature-aliases");
  assert.equal(actual.general[0].children[0].renderhudModuleId, "fps");
  const updates = [];
  window.lunar.subscribe("data:settings", event => updates.push(plain(event.detail)));
  window.lunarInternalAccept("route", { route: "/locker", state: {} });
  await flush();
  actual = updates.at(-1);
  assert.equal(actual.renderhudComposition, "original-locker-settings");
  assert.deepEqual(actual.general, sourceSettings().general);
  assert.ok(!JSON.stringify(actual.general).includes("@renderhud:"));
  window.lunarInternalAccept("route", { route: "/home", state: {} });
  await flush();
  actual = updates.at(-1);
  assert.equal(actual.renderhudComposition, "original-general-widgets-with-feature-aliases");
  assert.equal(actual.general[0].children[0].renderhudModuleId, "fps");
});

test("Locker settings mutations retain the original GENERAL transport schema", async () => {
  const window = setup("/locker");
  await flush();
  window.renderhudBridge.drain();
  const pending = window.lunarInternalInvoke("settings", "update", "GENERAL", "cosmeticOptionsControl", "false", "");
  const [command] = JSON.parse(window.renderhudBridge.drain());
  assert.deepEqual([command.method, ...command.args], ["settings", "update", "GENERAL", "cosmeticOptionsControl", "false", ""]);
  window.renderhudBridge.respond(command.id, null);
  assert.equal(await pending, null);
});

test("Locker provider updates stay canonical while the original settings modal is mounted", async () => {
  const window = setup("/locker");
  await flush();
  const updated = sourceSettings();
  updated.general[1].children[0].value = false;
  window.lunarInternalAccept("data:settings", updated);
  const actual = JSON.parse(await window.lunar.requestPayload("settings", ""));
  assert.deepEqual(actual.general, updated.general);
  assert.equal(actual.general[1].children[0].value, false);
});
