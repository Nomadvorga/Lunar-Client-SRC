// Run: node --test src/test/java/dev/renderhud/menu/bridge.test.cjs (no npm dependencies).
const { test } = require("node:test");
const assert = require("node:assert/strict");
const vm = require("node:vm");
const fs = require("node:fs");
const path = require("node:path");
const source = fs.readFileSync(path.resolve(__dirname, "../../../../../main/resources/assets/renderhud/web/bridge.js"), "utf8");
function setup(payloads = []) {
  class CustomEvent extends Event { constructor(name, options) { super(name); this.detail = options.detail; } }
  const window = { document: { createElement: () => new EventTarget() }, CustomEvent,
    renderhudBridgeBootstrap: { protocol: 1, route: "/home", state: { isMainMenu: true }, payloads } };
  vm.runInNewContext(source, { window });
  return window;
}
const commands = window => JSON.parse(window.renderhudBridge.drain());

test("original provider request is a pending Promise resolved with the JSON string from Java", async () => {
  const window = setup();
  const pending = window.lunar.requestPayload("hudModMetadata", "fps");
  let done = false; pending.then(() => { done = true; });
  await Promise.resolve(); assert.equal(done, false);
  const [request] = commands(window);
  assert.deepEqual(request, { id: 1, method: "requestPayload", args: ["hudModMetadata", "fps"] });
  window.renderhudBridge.respond({ id: request.id, result: '{"metadata":{"fps":144}}' });
  assert.equal(JSON.parse(await pending).metadata.fps, 144);
  assert.equal(window.renderhudBridge.pendingCount, 0);
});

test("bootstrap cache resolves immediately, registers with Java and emits newer registration response", async () => {
  const window = setup([{ name: "mods", argument: "", payload: { details: [] } }]);
  const updates = [];
  window.lunar.subscribe("data:mods", event => updates.push(JSON.parse(JSON.stringify(event.detail))));
  assert.equal(await window.lunar.requestPayload("mods", ""), '{"details":[]}');
  const [request] = commands(window);
  window.renderhudBridge.respond({ id: request.id, result: '{"details":[{"id":"fps"}]}' });
  assert.deepEqual(updates, [{ details: [{ id: "fps" }] }]);
  assert.equal(JSON.parse(await window.lunar.requestPayload("mods", "")).details[0].id, "fps");
});

test("callbacks stay in JS, updates use CustomEvent.detail, unsubscribe and unregister stop reuse", async () => {
  const window = setup([{ name: "settings", argument: "", payload: { features: {} } }]);
  const received = [];
  const callback = event => received.push(JSON.parse(JSON.stringify(event.detail)));
  window.lunar.subscribe("data:settings", callback);
  window.renderhudBridge.acceptEvents('[{"name":"data:settings","detail":{"features":{"FPS":[]}}}]');
  assert.deepEqual(received, [{ features: { FPS: [] } }]);
  assert.equal(JSON.parse(await window.lunar.requestPayload("settings", "")).features.FPS.length, 0);
  window.lunar.unsubscribe("data:settings", callback);
  window.lunar.unregisterPayload("settings", "");
  window.lunarInternalAccept("data:settings", { features: {} });
  assert.equal(received.length, 1);
  let settled = false;
  window.lunar.requestPayload("settings", "").then(() => { settled = true; });
  await Promise.resolve(); assert.equal(settled, false);
  assert.equal(commands(window).at(-1).method, "requestPayload");
});

test("original provider invokes and onClick preserve exact positional schemas and queue order", async () => {
  const window = setup();
  const update = window.lunarInternalInvoke("settings", "update", "FEATURE", "background", "false", "FPS");
  const click = window.lunar.onClick("gui.components.singleplayer");
  const queue = commands(window);
  assert.deepEqual(queue.map(command => [command.method, command.args]), [
    ["settings", ["update", "FEATURE", "background", "false", "FPS"]],
    ["onClick", ["gui.components.singleplayer"]]
  ]);
  assert.deepEqual(commands(window), []);
  window.renderhudBridge.respond(queue[1].id, null);
  window.renderhudBridge.respond(queue[0].id, null);
  assert.equal(await update, null); assert.equal(await click, null);
  assert.equal(window.renderhudBridge.respond(queue[0].id, null), false);
});

test("a delayed response to an unregistered payload cannot resurrect its stale cache", async () => {
  const window = setup();
  const first = window.lunar.requestPayload("mods", "");
  const [command] = commands(window);
  window.lunar.unregisterPayload("mods", "");
  window.renderhudBridge.respond({ id: command.id, result: '{"details":[]}' });
  assert.equal(await first, '{"details":[]}');
  let settled = false;
  window.lunar.requestPayload("mods", "").then(() => { settled = true; });
  await Promise.resolve();
  assert.equal(settled, false);
});

test("route replay follows latest navigation, overlays preserve boolean state, unavailable resolves visibly", async () => {
  const window = setup();
  const routes = [], overlays = [], errors = [];
  const old = event => routes.push(event.detail.route);
  window.lunar.subscribe("route", old);
  window.lunar.unsubscribe("route", old);
  await Promise.resolve(); assert.deepEqual(routes, []);
  window.lunarInternalAccept("route", { route: "/hud", state: { isMainMenu: true } });
  window.lunar.subscribe("route", event => routes.push(event.detail.route));
  window.lunar.subscribe("overlay", event => overlays.push(event.detail));
  window.lunar.subscribe("renderhud:error", event => errors.push(event.detail.code));
  await Promise.resolve(); assert.deepEqual(routes, ["/hud"]);
  window.renderhudBridge.acceptEvents([{ name: "overlay", detail: { overlay: "lockerSettings", state: true, params: {} } }]);
  assert.equal(overlays[0].state, true);
  const request = window.lunar.openUri("file:///private", "unused");
  window.renderhudBridge.respond({ id: commands(window)[0].id, result: { ok: false, error: { code: "unavailable" } } });
  assert.equal((await request).ok, false);
  assert.deepEqual(errors, ["unavailable"]);
});
