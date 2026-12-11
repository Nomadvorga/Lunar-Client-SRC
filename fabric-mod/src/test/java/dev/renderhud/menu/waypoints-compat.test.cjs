// Run: node --test src/test/java/dev/renderhud/menu/waypoints-compat.test.cjs
const { test } = require("node:test");
const assert = require("node:assert/strict");
const fs = require("node:fs");
const path = require("node:path");
const vm = require("node:vm");
const script = fs.readFileSync(path.resolve(__dirname, "../../../../../main/resources/assets/renderhud/web/waypoints-compat.js"), "utf8");
function fixture() {
  const handlers = {}, calls = [], replies = [];
  const window = { document: { addEventListener: (name, callback) => handlers[name] = callback },
    lunar: { subscribe() {} }, renderhudBridgeBootstrap: { route: "/navigator", state: {} },
    getComputedStyle: () => ({ cursor: "pointer" }),
    lunarInternalInvoke: (...args) => { calls.push(args); return args[0] === "playClickSound" ? Promise.resolve(null)
      : new Promise(resolve => replies.push(resolve)); } };
  vm.runInNewContext(script, { window });
  const color = { alpha: 1, hue: .4, saturation: .7, brightness: .8,
    chroma: { chroma: { value: false }, chromaSpeed: { value: 40 }, chromaType: { value: "WAVE" } } };
  let closed = 0;
  const form = { memoizedProps: { onClose: () => closed++, handleDelete() {}, groups: [], server: "mp:host:25565",
    waypoint: { name: "Base", server: "mp:host:25565", location: { x: 1, y: 2, z: 3, world: { name: "opaque:world" } },
      renderConfig: { icon: 123 } } } };
  const parts = [{ placeholder: "Enter waypoint name...", value: "Renamed", onChange() {} },
    { emptyText: "Select a group", value: "group-uuid" }, { value: "0", options: [{ value: "-1" }, { value: "0" }, { value: "1" }] },
    { waypointColor: color, setWaypointText() {}, waypointText: false, waypointBeam: true,
      waypointHighlightBlock: true, waypointDistance: false },
    ...["X:", "Y:", "Z:"].map((axis, i) => ({ icon: { props: { children: axis } }, showNumeralOptions: true, value: String(10.5 + i) }))];
  let tail;
  for (const props of parts) { const child = { memoizedProps: props, return: form };
    if (tail) tail.sibling = child; else form.child = child; tail = child; }
  const button = { textContent: "Save", nodeType: 1, isConnected: true, closest() { return this; },
    __reactFiber$test: { return: form } };
  function click() { const event = { target: button, button: 0, prevented: false, stopped: false,
    preventDefault() { this.prevented = true; }, stopImmediatePropagation() { this.stopped = true; } };
    handlers.mousedown(event); return event; }
  return { window, calls, replies, form, button, click, closed: () => closed };
}
test("Navigator preserves its draft on rejected Save and closes only after a successful native result", async () => {
  const f = fixture();
  const event = f.click(); assert.equal(event.stopped, true); assert.equal(event.prevented, true);
  assert.equal(f.closed(), 0);
  f.click(); assert.equal(f.replies.length, 1, "Double click cannot queue duplicate mutations");
  const request = f.calls.find(call => call[0] === "waypoints");
  assert.deepEqual(request.slice(0, 4), ["waypoints", "addWaypoint", "Base", "Renamed"]);
  assert.equal(JSON.parse(request[4]).world.name, "opaque:world");
  assert.equal(JSON.parse(request[4]).x, 10.5); assert.equal(request[6], "0");
  assert.equal(request[9], false); assert.equal(request[11], true);
  f.replies.shift()('{"ok":false,"error":{"code":"invalid_arguments"}}');
  await new Promise(resolve => setImmediate(resolve)); assert.equal(f.closed(), 0);
  f.click(); f.replies.shift()(null);
  await new Promise(resolve => setImmediate(resolve)); assert.equal(f.closed(), 1);
});
test("a Save result delivered after cancellation cannot close a different screen", async () => {
  const f = fixture(); f.click(); f.button.isConnected = false; f.replies.shift()(null);
  await new Promise(resolve => setImmediate(resolve)); assert.equal(f.closed(), 0);
});
test("Save reads the committed form when both alternate return chains point at the live root", () => {
  const f = fixture();
  const active = f.form;
  const stale = { ...active, child: { memoizedProps: { ...active.child.memoizedProps, value: "Rename" },
    sibling: active.child.sibling }, alternate: active };
  active.alternate = stale;
  const root = { child: active }; root.stateNode = { current: root };
  active.return = root; stale.return = root;
  f.button.__reactFiber$test.return = stale;
  f.click();
  assert.equal(f.calls.find(call => call[0] === "waypoints")[3], "Renamed");
});
