import assert from "node:assert/strict";
import { spawnSync } from "node:child_process";
import { createHash } from "node:crypto";
import { link, mkdir, mkdtemp, readFile, rm, symlink, writeFile } from "node:fs/promises";
import os from "node:os";
import path from "node:path";
import { fileURLToPath } from "node:url";
import test from "node:test";
import { checkFidelity, parseArguments } from "../scripts/fidelity-check.mjs";

const CLI = fileURLToPath(new URL("../scripts/fidelity-check.mjs", import.meta.url));
const tempParent = process.platform === "win32" ? path.join(process.env.LOCALAPPDATA, "Temp/opencode") : os.tmpdir();
const digest = (bytes) => createHash("sha256").update(bytes).digest("hex");
const sample = {
  "index.html": '<script src="static/index.js"></script>\r\n',
  "static/index.js": 'throw new Error("MUST NEVER EXECUTE");\r\n',
  "assets/index.css": ".menu{color:red}\r\n",
  "icons/a/pixel.bin": Buffer.from([0, 1, 13, 10, 255]),
};
async function put(root, files) {
  for (const [name, bytes] of Object.entries(files)) {
    const location = path.join(root, name);
    await mkdir(path.dirname(location), { recursive: true });
    await writeFile(location, bytes);
  }
}
async function fixture(t) {
  const root = await mkdtemp(path.join(tempParent, "ui-fidelity-"));
  t.after(() => rm(root, { recursive: true, force: true }));
  const reference = path.join(root, "reference");
  const runtime = path.join(root, "runtime");
  await put(reference, sample);
  await put(runtime, sample);
  return { root, reference, runtime };
}
function cli(f, extra = []) {
  const result = spawnSync(process.execPath, [CLI, "--reference", f.reference, "--runtime", f.runtime, ...extra], { encoding: "utf8", timeout: 10000 });
  assert.equal(result.signal, null);
  assert.equal(result.stderr, "");
  return { ...result, report: JSON.parse(result.stdout) };
}
const entry = (name, bytes) => ({ path: name, bytes: Buffer.byteLength(bytes), sha256: digest(bytes) });

test("CLI hashes real bytes including binary/CRLF without executing JavaScript; report equals stdout", async (t) => {
  const f = await fixture(t);
  const output = path.join(f.root, "report.json");
  const result = cli(f, ["--output", output]);
  assert.equal(result.status, 0);
  assert.equal(result.report.status, "match");
  assert.deepEqual(result.report.summary, { referenceFiles: 4, runtimeFiles: 4, matched: 4, changed: 0, missing: 0, extra: 0 });
  assert.equal(await readFile(output, "utf8"), result.stdout);
  const js = result.report.mappings[0].files.find((file) => file.path === "static/index.js");
  assert.equal(js.reference.sha256, digest(sample["static/index.js"]));
  assert.equal(js.runtime.variant, "unclassified-by-supplied-evidence");
});

test("same-length edits, missing nested files and extras fail with exact paths and hashes", async (t) => {
  const f = await fixture(t);
  await put(f.runtime, { "assets/index.css": ".menu{color:tan}\r\n", "extra/index.js": "extra" });
  await rm(path.join(f.runtime, "icons/a/pixel.bin"));
  const result = cli(f);
  assert.equal(result.status, 1);
  assert.equal(result.report.status, "different");
  assert.deepEqual(result.report.summary, { referenceFiles: 4, runtimeFiles: 4, matched: 2, changed: 1, missing: 1, extra: 1 });
  const files = result.report.mappings[0].files;
  assert.equal(files.find((file) => file.path === "assets/index.css").status, "changed");
  assert.equal(files.find((file) => file.path === "icons/a/pixel.bin").runtime, null);
  assert.equal(files.find((file) => file.path === "extra/index.js").reference, null);
});

test("empty files and multi-chunk binary files are hashed completely", async (t) => {
  const f = await fixture(t);
  const binary = Buffer.alloc(256 * 1024 + 19, 193);
  await put(f.reference, { "empty.bin": Buffer.alloc(0), "large.bin": binary });
  await put(f.runtime, { "empty.bin": Buffer.alloc(0), "large.bin": binary });
  const result = cli(f);
  assert.equal(result.status, 0);
  const files = result.report.mappings[0].files;
  assert.equal(files.find((file) => file.path === "empty.bin").runtime.sha256, digest(Buffer.alloc(0)));
  assert.equal(files.find((file) => file.path === "large.bin").runtime.sha256, digest(binary));
});

test("explicit subroots preserve duplicate basenames and disclose excluded coverage", async (t) => {
  const f = await fixture(t);
  await put(f.reference, { "one/index.js": "ONE", "two/index.js": "TWO", "unmapped.txt": "outside" });
  await put(f.runtime, { "a/index.js": "ONE", "b/index.js": "TWO", "a/extra.bin": "extra" });
  const result = cli(f, ["--map", "one=a", "--map", "two=b"]);
  assert.equal(result.status, 1);
  assert.equal(result.report.coverage.mode, "explicit-subroots-only");
  assert.equal(result.report.coverage.unmappedPathsCompared, false);
  assert.deepEqual(result.report.mappings.map((mapping) => mapping.files[0].referencePath), [null, "two/index.js"]);
  assert.equal(result.report.summary.extra, 1);
  assert.equal(result.report.summary.matched, 2);
  assert.equal(result.report.mappings[0].files[1].referencePath, "one/index.js");
  assert.equal(result.report.mappings[0].files[1].runtimePath, "a/index.js");
});

test("canonical originals and documented snapshot variants remain different, never normalized", async (t) => {
  const f = await fixture(t);
  const reference = path.join(f.root, "canonical/original");
  const original = 'throw new Error("Unexpected server MOTD type");';
  const local = "return [];";
  await put(reference, { "static/index.js": original });
  // The actual canonical recovery retains lunar-ui-recovery in manifest.json.
  const manifest = { schemaVersion: 1, tool: { name: "lunar-ui-recovery" }, bundle: { id: "fixture" }, files: [entry("static/index.js", original)] };
  const provenance = { schemaVersion: 1, tool: { name: "lunar-ui-canonical-recovery" }, bundleId: "fixture",
    archive: { entries: [entry("static/index.js", original)] }, assetIndex: { assets: [] }, remainingSharedAssets: { assets: [] },
    sourceReplacements: [{ path: "static/index.js", raw: entry("static/index.js", local), canonical: entry("static/index.js", original) }] };
  await writeFile(path.join(reference, "../manifest.json"), JSON.stringify(manifest));
  await writeFile(path.join(reference, "../provenance.json"), JSON.stringify(provenance));
  await put(f.runtime, { "static/index.js": local });
  const result = cli({ ...f, reference });
  assert.equal(result.status, 1);
  assert.equal(result.report.reference.kind, "canonical-reconstruction");
  const js = result.report.mappings[0].files.find((file) => file.path === "static/index.js");
  assert.equal(js.reference.variant, "canonical-zip-original");
  assert.equal(js.runtime.variant, "known-local-snapshot-variant");
  assert.equal(js.status, "changed");
  assert.equal(result.report.metadata.length, 2);
  await put(reference, { "static/index.js": local });
  const drift = cli({ ...f, reference });
  assert.equal(drift.status, 2);
  assert.equal(drift.report.status, "invalid");
  assert.ok(drift.report.referenceIntegrity.some((item) => item.path === "static/index.js"));
});

test("a local snapshot reference is labeled separately even when it matches", async (t) => {
  const f = await fixture(t);
  const reference = path.join(f.root, "snapshot/original");
  await put(reference, sample);
  await writeFile(path.join(reference, "../manifest.json"), JSON.stringify({ schemaVersion: 1, tool: { name: "lunar-ui-recovery" }, bundle: { id: "fixture" }, files: Object.entries(sample).map(([name, bytes]) => entry(name, bytes)) }));
  const result = cli({ ...f, reference });
  assert.equal(result.status, 0);
  assert.equal(result.report.reference.kind, "local-snapshot");
  assert.ok(result.report.mappings[0].files.every((file) => file.reference.variant === "preserved-local-snapshot"));
  const canonicalJs = "canonical bytes";
  const provenancePath = path.join(f.root, "cross-reference-provenance.json");
  await writeFile(provenancePath, JSON.stringify({ schemaVersion: 1, tool: { name: "lunar-ui-canonical-recovery" }, bundleId: "fixture",
    archive: { entries: [entry("static/index.js", canonicalJs)] }, assetIndex: { assets: [] }, remainingSharedAssets: { assets: [] },
    sourceReplacements: [{ path: "static/index.js", raw: entry("static/index.js", sample["static/index.js"]), canonical: entry("static/index.js", canonicalJs) }] }));
  const classified = cli({ ...f, reference }, ["--provenance", provenancePath]);
  assert.equal(classified.status, 0);
  assert.equal(classified.report.reference.kind, "local-snapshot");
  assert.equal(classified.report.mappings[0].files.find((file) => file.path === "static/index.js").reference.variant, "known-local-snapshot-variant");
});

test("missing/non-directory/empty inputs produce parseable invalid reports", async (t) => {
  const f = await fixture(t);
  const missing = cli({ ...f, reference: path.join(f.root, "absent") });
  assert.equal(missing.status, 2);
  assert.equal(missing.report.errors[0].code, "ENOENT");
  const file = cli({ ...f, reference: path.join(f.reference, "index.html") });
  assert.equal(file.status, 2);
  assert.equal(file.report.errors[0].code, "INVALID_TYPE");
  const empty = path.join(f.root, "empty");
  await mkdir(empty);
  assert.equal(cli({ ...f, reference: empty }).report.errors[0].code, "EMPTY_REFERENCE");
  const missingAll = cli({ ...f, runtime: empty });
  assert.equal(missingAll.status, 1);
  assert.equal(missingAll.report.summary.missing, 4);
});

test("output cannot overlap inputs, metadata, existing files or hardlink aliases", async (t) => {
  const f = await fixture(t);
  const sentinel = await readFile(path.join(f.reference, "index.html"));
  for (const output of [path.join(f.reference, "index.html"), path.join(f.runtime, "new.json"), path.join(f.runtime, "..", "runtime", "new.json"), f.root]) {
    const result = cli(f, ["--output", output]);
    assert.equal(result.status, 2);
    assert.equal(result.report.errors[0].code, "OUTPUT_OVERLAP");
  }
  const alias = path.join(f.root, "hardlink.json");
  await link(path.join(f.reference, "index.html"), alias);
  assert.equal(cli(f, ["--output", alias]).report.errors[0].code, "OUTPUT_EXISTS");
  assert.deepEqual(await readFile(path.join(f.reference, "index.html")), sentinel);
  const missingParent = cli(f, ["--output", path.join(f.root, "absent/report.json")]);
  assert.equal(missingParent.status, 2);
  const reference = path.join(f.root, "snapshot/original");
  await put(reference, sample);
  const manifestPath = path.join(reference, "../manifest.json");
  await writeFile(manifestPath, JSON.stringify({ schemaVersion: 1, files: Object.entries(sample).map(([name, bytes]) => entry(name, bytes)) }));
  assert.equal(cli({ ...f, reference }, ["--output", manifestPath]).report.errors[0].code, "OUTPUT_OVERLAP");
});

test("traversal, absolute, Windows ADS, duplicate maps and input overlap fail closed", async (t) => {
  const f = await fixture(t);
  for (const mapping of ["../reference=.", ".=../runtime", "/tmp=.", "C:/UI=.", "static\\x=.", "static//x=.", "static/./x=.", "static/x:stream=.", "static/CON=."]) {
    assert.equal(cli(f, ["--map", mapping]).status, 2, mapping);
  }
  assert.equal(cli(f, ["--map", ".=.", "--map", "static=static"]).report.errors[0].code, "MAP_OVERLAP");
  assert.equal(cli({ ...f, runtime: f.reference }).report.errors[0].code, "INPUT_OVERLAP");
  assert.equal(cli({ ...f, runtime: path.join(f.reference, "static") }).report.errors[0].code, "INPUT_OVERLAP");
  assert.throws(() => parseArguments(["--reference", "x", "--runtime", "y", "--runtime", "z"]), /Duplicate/u);
  assert.throws(() => parseArguments(["--reference", "x", "--runtime"]), /Missing value/u);
  for (const name of ["report.json:stream", "report.json.", "NUL.json"]) {
    assert.equal(cli(f, ["--output", path.join(f.root, name)]).report.errors[0].code, "UNSAFE_PATH");
  }
});

test("symlinked roots, ancestors, tree entries and report parents are rejected", async (t) => {
  const f = await fixture(t);
  const alias = path.join(f.root, "junction");
  await symlink(f.reference, alias, process.platform === "win32" ? "junction" : "dir");
  assert.equal(cli({ ...f, reference: alias }).report.errors[0].code, "SYMLINK");
  assert.equal(cli({ ...f, reference: path.join(alias, "static") }).report.errors[0].code, "SYMLINK");
  assert.equal(cli(f, ["--output", path.join(alias, "report.json")]).report.errors[0].code, "SYMLINK");
  await symlink(f.reference, path.join(f.runtime, "linked"), process.platform === "win32" ? "junction" : "dir");
  assert.equal(cli(f).report.errors[0].code, "SYMLINK");
});

test("corrupt metadata and unsafe manifest entries are invalid, not matches", async (t) => {
  const f = await fixture(t);
  const reference = path.join(f.root, "snapshot/original");
  await put(reference, sample);
  const location = path.join(reference, "../manifest.json");
  await writeFile(location, "{bad");
  assert.equal(cli({ ...f, reference }).report.errors[0].code, "INVALID_JSON");
  await writeFile(location, "null");
  assert.equal(cli({ ...f, reference }).report.errors[0].code, "INVALID_METADATA");
  await writeFile(location, JSON.stringify({ schemaVersion: 1, files: [entry("../outside", "x")] }));
  assert.equal(cli({ ...f, reference }).report.errors[0].code, "UNSAFE_PATH");
  await assert.rejects(checkFidelity({ reference: f.reference, runtime: f.reference }), { code: "INPUT_OVERLAP" });
});

test("indexed assets and shared local graphics have distinct evidence labels", async (t) => {
  const f = await fixture(t);
  const reference = path.join(f.root, "canonical/original");
  await put(reference, sample);
  const archive = [entry("index.html", sample["index.html"]), entry("static/index.js", sample["static/index.js"])];
  const provenance = { schemaVersion: 1, tool: { name: "lunar-ui-canonical-recovery" }, bundleId: "fixture",
    archive: { entries: archive }, assetIndex: { assets: [entry("assets/index.css", sample["assets/index.css"])] },
    remainingSharedAssets: { assets: [entry("icons/a/pixel.bin", sample["icons/a/pixel.bin"])] },
    sourceReplacements: archive.map((source) => ({ path: source.path, raw: source, canonical: source })) };
  await writeFile(path.join(reference, "../manifest.json"), JSON.stringify({ schemaVersion: 1, tool: { name: "lunar-ui-recovery" }, bundle: { id: "fixture" }, files: Object.entries(sample).map(([name, bytes]) => entry(name, bytes)) }));
  await writeFile(path.join(reference, "../provenance.json"), JSON.stringify(provenance));
  const result = cli({ ...f, reference });
  assert.equal(result.status, 0);
  const files = result.report.mappings[0].files;
  assert.equal(files.find((file) => file.path === "assets/index.css").reference.variant, "cache-index-matched-asset");
  assert.equal(files.find((file) => file.path === "icons/a/pixel.bin").reference.variant, "preserved-shared-asset-unverified-origin");
  provenance.bundleId = "other";
  await writeFile(path.join(reference, "../provenance.json"), JSON.stringify(provenance));
  assert.equal(cli({ ...f, reference }).report.errors[0].code, "BUNDLE_MISMATCH");
});
