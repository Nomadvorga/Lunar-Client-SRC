import assert from "node:assert/strict";
import { spawnSync } from "node:child_process";
import { createHash } from "node:crypto";
import { link, mkdir, mkdtemp, readFile, readdir, rm, symlink, writeFile } from "node:fs/promises";
import os from "node:os";
import path from "node:path";
import { fileURLToPath } from "node:url";
import test from "node:test";
import { analyzeJavaSources, decodeJavaStringLiteral, extractJavaEvidence, JAVA_FILES, JAVA_PREFIX } from "../scripts/lib/java-evidence.mjs";

const ROOT = fileURLToPath(new URL("../", import.meta.url));
const CLI = fileURLToPath(new URL("../scripts/java-bridge.mjs", import.meta.url));
const MAIN = "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";
const ROUTE = "CRRRHIIOROHIIOHRHHHRHOHIHCROHC";
const BRIDGE = "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC";
const PREFIX = JAVA_PREFIX.replaceAll("/", ".");
const MODEL = `${PREFIX}.OOOIOHCCCRHHIIRHHIORRIOIRORICO.${MAIN}`;
const HOME = `${JAVA_PREFIX}/OOOIOHCCCRHHIIRHHIORRIOIRORICO/${BRIDGE}/${MAIN}/Home.java`;
const HOME_CLASS = HOME.slice(0, -5).replaceAll("/", ".");
const digest = (value) => createHash("sha256").update(value).digest("hex");
const JAVA_JS = String.raw`"    (function() {\n window.lunarInternalAccept = (name, data) => {};\n window.lunarReady = {READY};\n window.lunar = new Proxy({}, {});\n const s = \"quoted\"; const slash = \\;\n})();\n"`;

function unit(file, body, imports = "") {
  return `/* Decompiled fixture. */\r\npackage ${file.slice(0, file.lastIndexOf("/")).replaceAll("/", ".")};\r\n${imports}\r\n${body}\r\n`;
}

function fixtureSources() {
  return new Map([
    [JAVA_FILES.main, unit(JAVA_FILES.main, `public class ${MAIN} {
      static String url = System.getProperty("lunar.webosr.url", "file:///index.html");
      static boolean debug = Boolean.getBoolean("lunar.webosr.debug");
      public static double getScale() { return ${MAIN}.scaleImpl(false); }
      public static double scaleImpl(boolean flag) { return flag ? 2.0 : ${MAIN}.density(); }
      public static double density() { return 1.0; }
    }`)],
    [JAVA_FILES.bootstrap, unit(JAVA_FILES.bootstrap, `public class ${ROUTE} {
      void onDocumentReady(Browser browser) {
        browser.evalNoResult(${JAVA_JS}.replace("{READY}", isReady() ? "true" : "false"));
      }
    }`)],
    [JAVA_FILES.registry, unit(JAVA_FILES.registry, `public class Registry {
      Map registry() { return ImmutableMap.builder().put((Object)"homeButtons", (Object)Pair.of(Home.class, value -> new Home())).put("missing", Pair.of(missing.Provider.class, v -> make())).put("importMissing", Pair.of(Absent.class, v -> make())).put("simpleMissing", Pair.of(Unknown.class, v -> make())).put("dy" + "namic", Pair.of(Home.class, v -> make())).build(); }
      @CallbackJS(value="requestPayload")
      public String payload(String name) { return "unchanged"; }
      @CallbackJS("onClick")
      public void clicked(String id) {}
      @com.moonsworth.webosr.javascript.CallbackJS(value="openUri", async=true)
      public void open(String url) {}
      @CallbackJS(value="not" + "literal")
      public void dynamic() {}
      // @CallbackJS(value="commentFake") public void fake() {}
      String fake = "@CallbackJS(value=\\\"stringFake\\\")";
      void noise() { other.put("unrelated", Home.class); }
    }`, `import ${HOME_CLASS};\nimport missing.Absent;`)],
    [JAVA_FILES.routes, unit(JAVA_FILES.routes, `public class ${ROUTE} {
      public static final ${ROUTE} ROOT = ${ROUTE}.builder().path("/").done();
      public static final ${ROUTE} HOME = ${ROUTE}.builder().path((String)("/home")).done();
      public static final ${ROUTE} DYNAMIC = ${ROUTE}.builder().path("/" + value).done();
      public static final ${ROUTE} TWICE = ${ROUTE}.builder().path("/first").path("/last").done();
      public String getPath() { return this.field; }
      class Builder { public Builder path(String path) { this.path = path; return this; } }
      void noise() { other.path("/not-a-constant"); }
      // public static final ${ROUTE} FAKE = builder().path("/comment").done();
    }`)],
    [JAVA_FILES.overlays, unit(JAVA_FILES.overlays, `public class ${MAIN} {
      public static final ${MAIN} FRIENDS = ${MAIN}.builder().id("friends").done();
      public String getId() { return this.field; }
      class Builder { public Builder id(String value) { this.id = value; return this; } }
    }`)],
    [JAVA_FILES.button, unit(JAVA_FILES.button, `public class ${MAIN} {
      public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.idField);
        if (this.badge != null) { jsonObject.addProperty("badge", this.badge); }
        other.addProperty("not-a-json-object", this.idField);
        return jsonObject;
      }
      ${MAIN}(String value) { this.idField = value; }
      public String getId() { return this.idField; }
      public static Builder factory() { return new Builder(); }
      class Builder {
        public Builder setId(@NonNull String value) { if (value == null) throw new NullPointerException(); this.id = value; return this; }
        public ${MAIN} done() { return new ${MAIN}(this.id); }
      }
    }`)],
    [JAVA_FILES.buttonRegistry, unit(JAVA_FILES.buttonRegistry, `public abstract class ${BRIDGE} {
      void register(Button button) { this.buttons.put(button.getId(), button); }
      void clicked(String id) { if (this.buttons.containsKey(id)) this.buttons.get(id).action().run(); }
    }`)],
    [HOME, unit(HOME, `public class Home {
      public Home() {
        register(${MODEL}.factory().setId("gui.components.singleplayer").done());
        register(${MODEL}.factory().setId("gui.components.multiplayer").done());
        register(${MODEL}.factory().setId("settings.labels.store").action(() -> { doSomething(); }).done());
        other.setId("not-a-model-id");
      }
      public JsonElement provide() { JsonObject jsonObject = new JsonObject(); jsonObject.add("buttons", jsonArray); return jsonObject; }
      public String getLanguagePath() { return "gui.components"; }
    }`)],
  ]);
}

function at(files, ref) {
  const input = files.get(ref.file);
  assert.equal(ref.sha256, digest(input));
  const text = Buffer.isBuffer(input) ? input.toString("utf8") : input;
  assert.equal(ref.start.line, text.slice(0, ref.start.offset).split(/\r\n|\r|\n/u).length);
  return text.slice(ref.start.offset, ref.end.offset);
}

async function diskFixture(t) {
  const root = await mkdtemp(path.join(os.tmpdir(), "java-evidence-"));
  t.after(() => rm(root, { recursive: true, force: true }));
  const files = fixtureSources();
  const sources = path.join(root, "source with spaces é");
  const project = path.join(root, "project");
  await mkdir(project);
  for (const [file, text] of files) {
    const filename = path.join(sources, ...file.split("/"));
    await mkdir(path.dirname(filename), { recursive: true });
    await writeFile(filename, text);
  }
  return { root, project, sources, files, options: { projectRoot: project, sources, output: "evidence" } };
}

test("decodes Java escapes exactly, including octal, Unicode, escaped backslashes and whitespace", () => {
  assert.equal(decodeJavaStringLiteral(String.raw`"\b\t\n\f\r\s\"\'\\\141\377\77\400\uuuu263A\uD83D\uDE00"`), "\b\t\n\f\r \"'\\a\u00ff? 0☺😀");
  assert.equal(decodeJavaStringLiteral(String.raw`"\\u0061"`), String.raw`\u0061`);
  assert.equal(decodeJavaStringLiteral('" spaces é "'), " spaces é ");
  for (const value of [String.raw`"\x41"`, String.raw`"\u005cn"`, String.raw`"\u0022"`, '"""text"""', '"line\nbreak"', '"bad"quote"', String.raw`"\u123"`, String.raw`'ab'`]) {
    assert.throws(() => decodeJavaStringLiteral(value), /Java|literal|quote|newline/u);
  }
});

test("extracts real syntax with exact hashes, ranges, bootstrap text, callback methods and non-invented provider references", () => {
  const files = fixtureSources();
  const evidence = analyzeJavaSources(files);
  assert.deepEqual(evidence.providers.map((entry) => entry.name), ["homeButtons", "missing", "importMissing", "simpleMissing"]);
  assert.equal(evidence.providers[0].qualifiedName, HOME_CLASS);
  assert.equal(evidence.providers[0].source.file, HOME);
  assert.equal(evidence.providers[1].qualifiedName, "missing.Provider");
  assert.equal(evidence.providers[1].source, null);
  assert.equal(evidence.providers[2].qualifiedName, "missing.Absent");
  assert.equal(evidence.providers[2].source, null);
  assert.equal(evidence.providers[3].qualifiedName, null);
  assert.equal(evidence.providers[3].source, null);
  assert.match(at(files, evidence.providers[0].evidence), /put\(\(Object\)"homeButtons"/u);
  assert.match(at(files, evidence.providers[0].source), /class Home/u);
  assert.deepEqual(evidence.callbacks.map(({ name, javaMethod }) => [name, javaMethod]), [["requestPayload", "payload"], ["onClick", "clicked"], ["openUri", "open"]]);
  for (const callback of evidence.callbacks) {
    assert.match(at(files, callback.evidence), /CallbackJS/u);
    assert.match(at(files, callback.declaration), new RegExp(`void ${callback.javaMethod}|String ${callback.javaMethod}`, "u"));
  }
  assert.equal(evidence.bootstrap.text, decodeJavaStringLiteral(JAVA_JS));
  assert.equal(evidence.bootstrap.sha256, digest(evidence.bootstrap.text));
  assert.equal(evidence.bootstrap.bytes, Buffer.byteLength(evidence.bootstrap.text));
  assert.equal(at(files, evidence.bootstrap.evidence), JAVA_JS);
  assert.equal(evidence.bootstrap.readyExpressionJava, 'isReady() ? "true" : "false"');
  assert.equal(evidence.bootstrap.evaluated, false);
  assert.match(evidence.bootstrap.text, /lunarReady = \{READY\}/u);
  assert.deepEqual(evidence.webosr.properties.map(({ name, defaultLiteral }) => [name, defaultLiteral]), [["lunar.webosr.url", "file:///index.html"], ["lunar.webosr.debug", null]]);
  assert.deepEqual(evidence.webosr.scale.methods.map((entry) => entry.name), ["getScale", "scaleImpl", "density"]);
  assert.ok(evidence.diagnostics.some((entry) => entry.kind === "nonliteral-provider-key"));
  assert.ok(evidence.diagnostics.some((entry) => entry.kind === "unresolved-CallbackJS"));
});

test("extracts conservative route/overlay constants, canonical home IDs and conditional field evidence", () => {
  const files = fixtureSources();
  const evidence = analyzeJavaSources(files);
  assert.deepEqual(evidence.routes.map((entry) => entry.path), ["/", "/home"]);
  assert.deepEqual(evidence.overlays.map((entry) => entry.id), ["friends"]);
  for (const route of evidence.routes) {
    assert.match(at(files, route.setter), /this\.path = path/u);
    assert.match(at(files, route.getter), /getPath/u);
  }
  assert.deepEqual(evidence.homeButtons.buttonIds.map((entry) => entry.id), ["gui.components.singleplayer", "gui.components.multiplayer", "settings.labels.store"]);
  assert.deepEqual(evidence.homeButtons.fields.map((entry) => entry.name), ["buttons"]);
  assert.deepEqual(evidence.homeButtons.model.fields.map((entry) => [entry.name, entry.valueJava]), [["id", "this.idField"], ["badge", "this.badge"]]);
  assert.equal(evidence.homeButtons.clickDispatch.length, 2);
  assert.equal(evidence.homeButtons.model.idLinks.length, 3);
  assert.equal(evidence.counts.homeButtonIds, 3);
  assert.equal(evidence.counts.providersWithSource, 1);
  assert.equal(evidence.counts.bridgeCallbacks, 3);
  const missing = fixtureSources();
  missing.delete(HOME);
  const unavailable = analyzeJavaSources(missing).homeButtons;
  assert.equal(unavailable.provider.source, null);
  assert.deepEqual(unavailable.buttonIds, []);
});

test("handles giant registry lines deterministically, no substring truncation or source ordering dependence", () => {
  const files = fixtureSources();
  const many = Array.from({ length: 160 }, (_, i) => `.put((Object)"provider${i}", (Object)Pair.of(${HOME_CLASS}.class, value -> new ${HOME_CLASS}()))`).join("");
  files.set(JAVA_FILES.registry, unit(JAVA_FILES.registry, `public class Registry { Object registry() { return ImmutableMap.builder()${many}.build(); } }`));
  const evidence = analyzeJavaSources(files);
  assert.equal(evidence.providers.length, 160);
  assert.equal(evidence.providers[159].name, "provider159");
  assert.ok(evidence.providers[159].evidence.start.column > 2000);
  assert.equal(at(files, evidence.providers[159].nameEvidence), '"provider159"');
  assert.deepEqual(analyzeJavaSources(new Map([...files].reverse())), evidence);
});

test("rejects unsupported lexical inputs, missing/ambiguous bootstrap and missing required files explicitly", () => {
  for (const unsupported of ['"""text"""', String.raw`\u0061`, String.raw`// \u000a fake`, '"unterminated', '/* unterminated']) {
    const files = fixtureSources();
    files.set(HOME, `${files.get(HOME)}\n${unsupported}`);
    assert.throws(() => analyzeJavaSources(files), /unsupported|unterminated/u);
  }
  const noBootstrap = fixtureSources();
  noBootstrap.set(JAVA_FILES.bootstrap, unit(JAVA_FILES.bootstrap, `class Listener { void ready(Browser browser) { browser.evalNoResult("not" + "literal"); } }`));
  assert.throws(() => analyzeJavaSources(noBootstrap), /found 0/u);
  const duplicate = fixtureSources();
  duplicate.set(JAVA_FILES.bootstrap, duplicate.get(JAVA_FILES.bootstrap).replace("browser.evalNoResult", `browser.evalNoResult(${JAVA_JS}.replace("{READY}", ready)); browser.evalNoResult`));
  assert.throws(() => analyzeJavaSources(duplicate), /found 2/u);
  const missing = fixtureSources();
  missing.delete(JAVA_FILES.main);
  assert.throws(() => analyzeJavaSources(missing), /Missing required Java source \(main\)/u);
  const invalidUtf8 = fixtureSources();
  invalidUtf8.set(HOME, Buffer.from([0xff]));
  assert.throws(() => analyzeJavaSources(invalidUtf8), /invalid UTF-8/u);
});

test("disk extraction preserves Java/non-Java input and unrelated output, writes exact template, and is byte deterministic", async (t) => {
  const fixture = await diskFixture(t);
  const extra = path.join(fixture.sources, ...JAVA_PREFIX.split("/"), "user-config.json");
  const privateBytes = Buffer.from([0xff, 0x00, 0xfe]);
  await writeFile(extra, privateBytes);
  const output = path.join(fixture.project, "evidence");
  await mkdir(output);
  await writeFile(path.join(output, "keep.txt"), "unrelated artifact\r\n");
  const first = await extractJavaEvidence(fixture.options);
  const names = ["java-bridge.json", "java-bridge.md", "lunar-bootstrap.template.js.txt"];
  const before = new Map(await Promise.all(names.map(async (name) => [name, await readFile(path.join(output, name))])));
  assert.equal(before.get(names[2]).toString("utf8"), decodeJavaStringLiteral(JAVA_JS));
  assert.deepEqual(JSON.parse(before.get(names[0])), first);
  assert.deepEqual(await extractJavaEvidence(fixture.options), first);
  for (const name of names) assert.deepEqual(await readFile(path.join(output, name)), before.get(name));
  for (const [file, text] of fixture.files) assert.equal(await readFile(path.join(fixture.sources, ...file.split("/")), "utf8"), text);
  assert.deepEqual(await readFile(extra), privateBytes);
  assert.equal(await readFile(path.join(output, "keep.txt"), "utf8"), "unrelated artifact\r\n");
  assert.deepEqual((await readdir(output)).sort(), [...names, "keep.txt"].sort());
  assert.ok(!before.get(names[0]).toString("utf8").includes(fixture.root));
});

test("does not invent a source when an available filename declares a different class", () => {
  const files = fixtureSources();
  files.set(HOME, unit(HOME, "class WrongClass {}"));
  assert.equal(analyzeJavaSources(files).providers[0].source, null);
});

test("refuses output traversal, source overlap and linked artifacts before overwriting anything", async (t) => {
  const fixture = await diskFixture(t);
  for (const output of ["../escape", "/absolute", "C:/absolute", "evidence/../escape", "evidence\\escape", ""]) {
    await assert.rejects(extractJavaEvidence({ ...fixture.options, output }), /project-relative/u);
  }
  await assert.rejects(extractJavaEvidence({ ...fixture.options, sources: fixture.project, output: "evidence" }), /separate/u);
  const output = path.join(fixture.project, "evidence");
  await mkdir(output);
  const original = path.join(fixture.sources, ...JAVA_FILES.main.split("/"));
  await link(original, path.join(output, "java-bridge.json"));
  await assert.rejects(extractJavaEvidence(fixture.options), /linked output artifact/u);
  assert.equal(await readFile(original, "utf8"), fixture.files.get(JAVA_FILES.main));
});

test("rejects symlinked output directories when the platform permits symlinks", async (t) => {
  const fixture = await diskFixture(t);
  try { await symlink(fixture.sources, path.join(fixture.project, "evidence"), "junction"); }
  catch (error) { if (["EPERM", "EACCES", "ENOTSUP"].includes(error.code)) { t.skip(`symlinks unavailable: ${error.code}`); return; } throw error; }
  await assert.rejects(extractJavaEvidence(fixture.options), /Symlinks/u);
});

test("CLI validates flags and runs from another working directory with explicit sources/output", async (t) => {
  const fixture = await diskFixture(t);
  const output = `evidence/java-test-${path.basename(fixture.root)}`;
  t.after(() => rm(path.join(ROOT, ...output.split("/")), { recursive: true, force: true }));
  const run = (args) => spawnSync(process.execPath, [CLI, ...args], { cwd: fixture.root, encoding: "utf8" });
  assert.equal(run(["--help"]).status, 0);
  for (const args of [["--sources"], ["--unknown", "x"], ["--output", "x", "--output", "y"], ["--sources", "--output"]]) {
    const result = run(args);
    assert.equal(result.status, 1);
    assert.match(result.stderr, /Usage:/u);
  }
  const result = run(["--sources", fixture.sources, "--output", output]);
  assert.equal(result.status, 0, result.stderr);
  assert.match(result.stdout, /4 providers \(1 with source\), 2 routes, 1 overlays, 3 home button IDs/u);
  const evidence = JSON.parse(await readFile(path.join(ROOT, ...output.split("/"), "java-bridge.json"), "utf8"));
  assert.equal(evidence.bootstrap.text, decodeJavaStringLiteral(JAVA_JS));
});
