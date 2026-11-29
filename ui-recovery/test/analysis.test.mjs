import assert from "node:assert/strict";
import { spawnSync } from "node:child_process";
import { createHash } from "node:crypto";
import { link, lstat, mkdir, mkdtemp, readFile, readdir, rm, writeFile } from "node:fs/promises";
import path from "node:path";
import { fileURLToPath } from "node:url";
import test from "node:test";
import { analyzeBundle, analyzeSources } from "../scripts/lib/analysis.mjs";

const ROOT = fileURLToPath(new URL("../", import.meta.url));
const CLI = fileURLToPath(new URL("../scripts/analyze.mjs", import.meta.url));
const digest = (value) => createHash("sha256").update(value).digest("hex");
const analyze = (source) => analyzeSources({ original: source, readable: source });
const at = (source, evidence) => source.slice(evidence.start.offset, evidence.end.offset);

async function fixture(t, original, readable = original) {
  const root = await mkdtemp(path.join(ROOT, ".analysis-test-"));
  t.after(() => rm(root, { recursive: true, force: true }));
  const bundle = path.join(root, "bundle with spaces é");
  for (const directory of ["original/static", "readable/static"]) await mkdir(path.join(bundle, directory), { recursive: true });
  await writeFile(path.join(bundle, "original/static/index.js"), original);
  await writeFile(path.join(bundle, "readable/static/index.js"), readable);
  return { root, bundle };
}

function cli(args, cwd = ROOT) {
  return spawnSync(process.execPath, [CLI, ...args], { cwd, encoding: "utf8", env: { ...process.env, npm_config_offline: "true" } });
}

test("extracts route factory syntax, actual component references and canonical wrapper booleans", () => {
  const source = `
const FT = ({wrapped}) => i.jsx("main", {});
const Router = () => i.jsxs(Routes, {children: [
  i.jsx(Route, {path: "/home", element: i.jsx(FT, {wrapped: !1})}),
  i.jsx(Route, {path: "/home_wrapped", element: i.jsx(FT, {wrapped: !0})}),
  i.jsx(Route, {path: "/literal", element: i.jsx(FT, {wrapped: false})}),
  i.jsx(Route, {path: "/unknown", element: i.jsx(FT, {wrapped: !flag})}),
  i.jsx(Route, {path: "/member", element: i.jsx(ui.Panel, {})}),
  i.jsx(Route, {path: "/dynamic-element", element: choose()})
]});`;
  const { index, extracts } = analyze(source);
  assert.deepEqual(index.routes.map((route) => route.path), ["/home", "/home_wrapped", "/literal", "/unknown", "/member", "/dynamic-element"]);
  const [home, wrapped, boolean, dynamic, member, dynamicElement] = index.routes;
  assert.equal(home.enclosingSymbol, "Router");
  assert.equal(home.routeComponent, "Route");
  assert.equal(home.component.symbol, "FT");
  assert.equal(home.wrapper.value, false);
  assert.equal(home.wrapper.encoding, "!1");
  assert.equal(wrapped.wrapper.value, true);
  assert.equal(boolean.wrapper.kind, "literal");
  assert.equal(boolean.wrapper.value, false);
  assert.equal(dynamic.wrapper.kind, "dynamic");
  assert.equal(member.component.symbol, "ui.Panel");
  assert.equal(dynamicElement.component, null);
  assert.equal(index.extracts.length, 1);
  assert.equal(extracts.length, 1);
  assert.equal(index.extracts[0].standalone, false);
  assert.equal(index.extracts[0].dependenciesBundled, false);
  assert.equal(index.semanticAliases[0].alias, "HomeRoute");
  assert.equal(index.semanticAliases[0].selectedPath, "/home");
  assert.match(index.semanticAliases[0].basis, /not a recovered original name/u);
});

test("ignores unrelated path objects, strings, dynamic paths and overwritten evidence", () => {
  const source = `
const noise = {path: "/object", element: i.jsx(FT, {})};
const string = 'i.jsx(Route, {path: "/string", element: i.jsx(FT, {})})';
other({path: "/other-call", element: i.jsx(FT, {})});
i.jsx(Route, {path: prefix + "/concat", element: i.jsx(FT, {})});
i.jsx(Route, {path: \`/template\`, element: i.jsx(FT, {})});
i.jsx(Route, {path: "/spread", element: i.jsx(FT, {}), ...unknown});
i.jsx(Route, {path: "/computed", element: i.jsx(FT, {}), [unknown]: 1});
i.jsx(Route, {path: "/duplicate", path: dynamic, element: i.jsx(FT, {})});
i.jsx(Route, {path: "/no-element"});
i.jsx(Route, {...unknown, ["path"]: "/evidenced", element: i.jsx(FT, {})});
`;
  assert.deepEqual(analyze(source).index.routes.map((route) => route.path), ["/evidenced"]);
});

test("maps direct lunar methods and literal native/event/payload names without evaluating expressions", () => {
  const source = `
const eventName = "literal-event";
let mutable = "not-a-constant";
window.lunar.openUri(url);
window.lunar.numbers(1e999, 4, true, null, -1);
window["lunar"]["copyToClipboard"](value);
window.lunar[method](value);
window.lunarInternalInvoke("literalNative", payload);
window.lunarInternalInvoke("not" + "folded");
window.lunarInternalInvoke(\`not-evaluated\`);
window.lunar.subscribe("route", listener);
window.lunar.subscribe(eventName, listener);
window.lunar.subscribe(mutable, listener);
window.lunar.unsubscribe(prefix + ":event", listener);
window.lunar.requestPayload("accounts", argument);
window.lunar.unregisterPayload(dynamicName);
window.addEventListener("not-a-bridge-event", listener);
const text = 'window.lunarInternalInvoke("string-match")';
function shadow(window) {
  window.lunar.subscribe("shadowed", listener);
  window.lunarInternalInvoke("shadowedNative");
}
function hoisted() {
  window.lunar.subscribe("also-shadowed", listener);
  var window;
}`;
  const { bridge } = analyze(source).index;
  assert.deepEqual(bridge.lunarMethods.map((entry) => entry.method), ["copyToClipboard", "numbers", "openUri", "requestPayload", "subscribe", "unregisterPayload", "unsubscribe"]);
  const numbers = bridge.lunarMethods.find((entry) => entry.method === "numbers").calls[0].arguments;
  assert.equal(numbers[0].representation, "non-finite-numeric-literal");
  assert.deepEqual(numbers.slice(1, 4).map((entry) => entry.value), [4, true, null]);
  assert.equal(numbers[4].kind, "dynamic");
  assert.deepEqual(JSON.parse(JSON.stringify(bridge)), bridge);
  assert.equal(bridge.dynamicLunarCalls.length, 1);
  assert.deepEqual(bridge.internalInvokes.map((entry) => entry.nativeMethod), ["literalNative", null, null]);
  assert.deepEqual(bridge.eventSubscriptions.map((entry) => entry.name), ["route", "literal-event", null, null]);
  assert.equal(bridge.eventSubscriptions[1].nameEvidence.basis, "const-string-literal-binding");
  assert.deepEqual(bridge.payloadRequests.map((entry) => entry.name), ["accounts", null]);
  assert.equal(bridge.nativeMethods.length, 0);
});

test("links class dispatch, literal constructor forwarding and evidenced singleton callback candidates", () => {
  const source = `
class Provider {
  constructor(name) { this.name = name; }
  invoke(method, ...args) { return window.lunarInternalInvoke(this.name, method, ...args); }
}
class Forward extends Provider { constructor(name) { super(name); } }
class Accounts extends Forward {
  constructor() { super("accounts"); }
  select(value) { const result = this.invoke("select", value); return result; }
  dynamic(value) { return this.invoke(value); }
  nested() { return function () { return this.invoke("unrelated-this"); }; }
}
class Direct extends Provider {
  constructor() { super("not-a-native-namespace"); }
  invoke(method, ...args) { return window.lunarInternalInvoke(method, ...args); }
  run() { return this.invoke("nativeDirect"); }
}
class ChangedName extends Provider {
  constructor() { super("unproven"); this.name = chooseName(); }
  run() { return this.invoke("nameUnknown"); }
}
class StaticOnly {
  static invoke(method) { return window.lunarInternalInvoke(method); }
  run() { return this.invoke("not-an-instance-dispatcher"); }
}
class Unrelated { run() { return this.invoke("not-a-bridge-call"); } }
class Hub {
  constructor() {
    define(this, "subscribe", (event, listener) => window.lunar.subscribe(event, listener));
    define(this, "unsubscribe", (event, listener) => window.lunar.unsubscribe(event, listener));
    define(this, "requestPayload", (provider) => window.lunar.requestPayload(provider.name, provider.argument));
    define(this, "invoke", (method, ...args) => window.lunarInternalInvoke(method, ...args));
  }
}
const H = new Hub();
let mutableHub = new Hub();
mutableHub.subscribe("not-an-immutable-instance-link", listener);
H.subscribe("route", listener);
H.unsubscribe("route", listener);
H.requestPayload({name: "explicitPayload", argument: ""});
H.requestPayload(dynamicProvider);
H.invoke("globalNative");
function shadow(H) { H.subscribe("unrelated", listener); }
`;
  const { bridge } = analyze(source).index;
  assert.deepEqual(bridge.nativeMethods.map((entry) => entry.method), ["select", null, "nativeDirect", "nameUnknown", "globalNative"]);
  assert.equal(bridge.nativeMethods[0].namespace, "accounts");
  assert.equal(bridge.nativeMethods[0].enclosingSymbol, "Accounts.select");
  assert.equal(bridge.nativeMethods[0].namespaceEvidence.length, 3);
  assert.equal(bridge.nativeMethods[2].namespace, null);
  assert.equal(bridge.nativeMethods[2].dispatchShape, "method-first");
  assert.equal(bridge.nativeMethods[3].namespace, null);
  assert.equal(bridge.nativeMethods[4].wrapper.receiver, "H");
  assert.equal(bridge.nativeMethods[4].wrapper.linkage, "literal-property-callback-candidate");
  const events = bridge.eventSubscriptions.filter((entry) => entry.wrapper);
  assert.deepEqual(events.map((entry) => entry.name), ["route", "route"]);
  assert.ok(events.every((entry) => entry.wrapper.evidence.length === 3));
  const payloads = bridge.payloadRequests.filter((entry) => entry.wrapper);
  assert.deepEqual(payloads.map((entry) => entry.name), ["explicitPayload", null]);
  assert.equal(bridge.payloadDefinitions.find((entry) => entry.classSymbol === "Accounts").name, "accounts");
  assert.match(bridge.payloadDefinitions[0].basis, /not proof of a payload request/u);
});

test("indexes original symbols at accurate readable CRLF/Unicode locations and emits exact nonstandalone slices", () => {
  const original = 'const mark="🧭";const FT=({wrapped})=>i.jsx("main",{wrapped});const Router=()=>i.jsx(Route,{path:"/home",element:i.jsx(FT,{wrapped:!0})});\n//# sourceMappingURL=index.js.map\n';
  const readable = 'const mark = "🧭";\r\nconst FT = ({ wrapped }) =>\r\n  i.jsx("main", { wrapped });\r\nconst Router = () =>\r\n  i.jsx(Route, { path: "/home", element: i.jsx(FT, { wrapped: !0 }) });\r\n//# sourceMappingURL=index.js.map\r\n';
  const { index, extracts } = analyzeSources({ original, readable });
  const declaration = index.topLevelDeclarations.find((entry) => entry.symbol === "FT");
  assert.equal(declaration.original.binding.start.offset, original.indexOf("FT="));
  assert.equal(declaration.readable.binding.start.offset, readable.indexOf("FT ="));
  assert.equal(declaration.readable.binding.start.line, 2);
  assert.equal(declaration.readable.binding.start.column, 6);
  assert.equal(at(readable, declaration.readable.binding), "FT");
  assert.equal(at(original, declaration.original.binding), "FT");
  assert.equal(index.sources[0].sha256, digest(original));
  assert.equal(index.sources[1].bytes, Buffer.byteLength(readable));
  assert.equal(index.sources[1].lineCount, 6);
  assert.equal(index.routes[0].evidence.path.start.line, 5);
  assert.equal(at(readable, index.routes[0].evidence.path), '"/home"');
  assert.equal(at(readable, index.routes[0].component.evidence), "FT");
  assert.equal(at(readable, index.routes[0].wrapper.evidence), "!0");
  assert.equal(extracts[0].source, at(readable, declaration.readable.declaration));
  assert.equal(index.extracts[0].sha256, digest(extracts[0].source));
  assert.equal(extracts[0].source.startsWith("FT ="), true);
  assert.deepEqual(index.sourceMaps.map((entry) => entry.localFilePresent), [false, false]);
  assert.equal(index.fidelity.originalSymbolNamesRecovered, false);
  assert.deepEqual(index.locations, { lineBase: 1, columnBase: 0, offsetUnit: "utf16-code-unit", endExclusive: true, pathsRelativeTo: "bundle" });
});

test("extract dependencies distinguish lexical locals, external bindings and unresolved/global references", () => {
  const source = `
const outside = 1;
const shadowed = 2;
const FT = ({wrapped: local}) => {
  if (local) { let outside = 0; consume(outside); }
  function nested(outside) { return outside + local; }
  if (local) { var shadowed = 1; }
  const object = {outside, local, property: shadowed};
  return i.jsx(UI, {wrapped: local, value: outside, object, nested, global: window.location});
};
const Router = () => i.jsx(Route, {path: "/home", element: i.jsx(FT, {})});
`;
  const { index } = analyze(source);
  const deps = index.extracts[0].dependencies;
  assert.deepEqual(deps.map((entry) => entry.symbol), ["UI", "consume", "i", "outside", "window"]);
  assert.equal(deps.find((entry) => entry.symbol === "outside").resolution, "top-level-declaration");
  assert.equal(deps.find((entry) => entry.symbol === "window").resolution, "unresolved-or-global");
  assert.ok(deps.every((entry) => entry.bundled === false));
  assert.equal(deps.find((entry) => entry.symbol === "outside").referenceCount, 2);
});

test("top-level index includes destructured bindings but excludes nested declarations; mismatches fail closed", () => {
  const source = 'const {x: renamed, y = fallback} = object; var [first, ...rest] = list; function outer() { const nested = 1; } class Example {}';
  assert.deepEqual(analyze(source).index.topLevelDeclarations.map((entry) => entry.symbol), ["renamed", "y", "first", "rest", "outer", "Example"]);
  assert.throws(() => analyzeSources({ original: "const a=1", readable: "const b=1" }), /bindings differ/u);
  assert.throws(() => analyze("const = ;"), /Unable to parse original\/static\/index.js at 1:/u);
  assert.throws(() => analyze(""), /nonempty/u);
});

test("source-map evidence comes from comments, never code strings, and redacts nonlocal references", () => {
  const source = 'const text = "//# sourceMappingURL=string.js.map";\n//# sourceMappingURL=index.js.map\n//# sourceMappingURL=C:\\private\\secret.map\n';
  const { index } = analyze(source);
  assert.equal(index.sourceMaps.length, 4);
  assert.equal(index.sourceMaps[0].reference, "index.js.map");
  assert.equal(index.sourceMaps[1].reference, undefined);
  assert.match(index.sourceMaps[1].referenceSha256, /^[a-f\d]{64}$/u);
  assert.ok(index.sourceMaps.every((entry) => !entry.fetched && !entry.consumed));
  assert.equal(JSON.stringify(index).includes("private"), false);
});

test("CLI writes portable deterministic analysis, preserves every source byte and never executes code or reads private files", async (t) => {
  const source = '\uFEFFthrow new Error("MUST NEVER EXECUTE");\r\nconst FT = () => i.jsx("main", {});\r\nconst Router = () => i.jsx(Route, {path: "/home", element: i.jsx(FT, {wrapped: !1})});\r\n//# sourceMappingURL=index.js.map\r\n';
  const f = await fixture(t, source);
  const privateFile = path.join(f.bundle, "accounts.json");
  await writeFile(privateFile, "SYNTHETIC_PRIVATE_SENTINEL");
  const originals = await Promise.all(["original", "readable"].map((directory) => readFile(path.join(f.bundle, directory, "static/index.js"))));
  const result = cli(["--bundle", f.bundle]);
  assert.equal(result.status, 0, result.stderr);
  assert.match(result.stdout, /2 top-level bindings, 1 routes/u);
  const indexFile = path.join(f.bundle, "analysis/index.json");
  const first = await readFile(indexFile, "utf8");
  const index = JSON.parse(first);
  assert.equal(index.bundle.id, null);
  assert.equal(first.includes(f.root), false);
  assert.equal(first.includes("SYNTHETIC_PRIVATE_SENTINEL"), false);
  assert.equal(first.includes("timestamp"), false);
  for (const record of index.extracts) {
    assert.equal(record.path.includes("\\"), false);
    assert.equal(record.path.startsWith("analysis/components/"), true);
    const contents = await readFile(path.join(f.bundle, record.path), "utf8");
    assert.equal(contents, at(source, record.source));
  }
  const rerun = await analyzeBundle({ bundle: f.bundle });
  assert.deepEqual(rerun, index);
  assert.equal(await readFile(indexFile, "utf8"), first);
  for (const [number, directory] of ["original", "readable"].entries()) {
    assert.deepEqual(await readFile(path.join(f.bundle, directory, "static/index.js")), originals[number]);
  }
  assert.equal(await readFile(privateFile, "utf8"), "SYNTHETIC_PRIVATE_SENTINEL");
  assert.deepEqual((await readdir(f.bundle)).sort(), ["accounts.json", "analysis", "original", "readable"]);
});

test("CLI validates arguments and malformed/missing/invalid-UTF8 inputs before creating analysis", async (t) => {
  for (const args of [[], ["--bundle"], ["--input", "x"], ["--bundle", "a", "--bundle", "b"], ["--bundle", "--help"]]) {
    const result = cli(args);
    assert.equal(result.status, 1);
    assert.match(result.stderr, /Usage:/u);
  }
  const help = cli(["--help"]);
  assert.equal(help.status, 0);
  assert.match(help.stdout, /--bundle <recovered-bundle-dir>/u);
  const f = await fixture(t, "const = ;");
  const broken = cli(["--bundle", path.relative(ROOT, f.bundle)]);
  assert.equal(broken.status, 1);
  assert.match(broken.stderr, /Unable to parse/u);
  await assert.rejects(lstat(path.join(f.bundle, "analysis")), { code: "ENOENT" });
  await writeFile(path.join(f.bundle, "original/static/index.js"), Buffer.from([255]));
  await assert.rejects(analyzeBundle({ bundle: f.bundle }), /not valid UTF-8/u);
  await rm(path.join(f.bundle, "original/static/index.js"));
  await assert.rejects(analyzeBundle({ bundle: f.bundle }), /regular, non-linked file/u);
  await assert.rejects(lstat(path.join(f.bundle, "analysis")), { code: "ENOENT" });
});

test("output refuses hard-linked files and preserves existing artifacts when input correspondence fails", async (t) => {
  const source = 'const FT = () => i.jsx("main", {}); const Router = () => i.jsx(Route, {path: "/home", element: i.jsx(FT, {})});';
  const f = await fixture(t, source);
  await mkdir(path.join(f.bundle, "analysis"));
  const indexFile = path.join(f.bundle, "analysis/index.json");
  await writeFile(indexFile, "KEEP EXISTING ARTIFACT");
  await writeFile(path.join(f.bundle, "readable/static/index.js"), "const different = 1;");
  await assert.rejects(analyzeBundle({ bundle: f.bundle }), /bindings differ/u);
  assert.equal(await readFile(indexFile, "utf8"), "KEEP EXISTING ARTIFACT");
  await writeFile(path.join(f.bundle, "readable/static/index.js"), source);
  await rm(indexFile);
  const sentinel = path.join(f.root, "sentinel.txt");
  await writeFile(sentinel, "KEEP LINK TARGET");
  await link(sentinel, indexFile);
  await assert.rejects(analyzeBundle({ bundle: f.bundle }), /regular, non-linked file/u);
  assert.equal(await readFile(sentinel, "utf8"), "KEEP LINK TARGET");
});
