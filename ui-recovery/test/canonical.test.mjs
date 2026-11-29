import assert from "node:assert/strict";
import { spawnSync } from "node:child_process";
import { createHash } from "node:crypto";
import { access, link, mkdir, mkdtemp, readFile, readdir, rm, symlink, writeFile } from "node:fs/promises";
import path from "node:path";
import test from "node:test";
import { Zip, ZipDeflate, zipSync } from "fflate";
import { CANONICAL_LIMITS, parseAssetIndex, recoverCanonicalBundle, verifyArchive } from "../scripts/lib/canonical.mjs";
import { recoverBundle, WORKSPACE_ROOT } from "../scripts/lib/recovery.mjs";

const hash = (bytes, algorithm = "sha256") => createHash(algorithm).update(bytes).digest("hex");
const CLI = path.join(WORKSPACE_ROOT, "scripts/canonical.mjs");
const relative = (location) => path.relative(WORKSPACE_ROOT, location).split(path.sep).join("/");
const packed = {
  "index.html": Buffer.from('<!doctype html><script src="static/index.js"></script>\r\n'),
  "static/index.js": Buffer.from('const enabled=true;throw new Error("must never execute");\r\n'),
};
function zip(entries = packed, options = {}) {
  return Buffer.from(zipSync(entries, { mtime: new Date(2024, 0, 1), ...options }));
}

async function fixture(t, { archive = zip(), raw = {} } = {}) {
  const root = await mkdtemp(path.join(WORKSPACE_ROOT, ".canonical-test-"));
  t.after(() => rm(root, { recursive: true, force: true }));
  const input = path.join(root, "raw bundle");
  const snapshotPath = path.join(root, "snapshot");
  const archivePath = path.join(root, "public package.zip");
  const indexPath = path.join(root, "public index.txt");
  const id = hash(archive, "sha1");
  const assets = {
    ...packed,
    ".sha1": Buffer.from(id),
    "static/index.js": Buffer.from('const enabled=false;throw new Error("must never execute");\r\n'),
    "assets/index.css": Buffer.from(".menu{color:red}\r\n"),
    "icons/settings/menu.svg": Buffer.from("<svg><path/></svg>\r\n"),
  };
  for (let i = 1; i < 48; i++) assets[`assets/art-${String(i).padStart(2, "0")}.png`] = Buffer.from([i, 255, 13, 10]);
  Object.assign(assets, raw);
  for (const [name, bytes] of Object.entries(assets)) {
    const target = path.join(input, name);
    await mkdir(path.dirname(target), { recursive: true });
    await writeFile(target, bytes);
  }
  await recoverBundle({ input, output: snapshotPath });
  const index = Object.entries(assets).filter(([name]) => name.startsWith("assets/")).map(([name, bytes]) =>
    `${name.slice(7)} ${hash(bytes, "sha1")} ${bytes.length} 1234567890`).join("\n") + "\n";
  await writeFile(archivePath, archive);
  await writeFile(indexPath, index);
  return {
    root, input, snapshotPath, archivePath, indexPath, assets, id, index,
    options: { snapshot: relative(snapshotPath), archive: archivePath, assetIndex: indexPath, output: relative(path.join(root, "canonical")) },
  };
}

async function absent(location) { await assert.rejects(access(location), { code: "ENOENT" }); }
async function noStages(root) {
  assert.deepEqual((await readdir(root)).filter((name) => /^\.(?:canonical|recovery)-stage-/u.test(name)), []);
}
async function rejected(f, pattern) {
  await assert.rejects(recoverCanonicalBundle(f.options), pattern);
  await absent(path.join(WORKSPACE_ROOT, f.options.output));
  await noStages(f.root);
}
async function editManifest(f, edit) {
  const location = path.join(f.snapshotPath, "manifest.json");
  const manifest = JSON.parse(await readFile(location, "utf8"));
  edit(manifest);
  await writeFile(location, JSON.stringify(manifest));
}
function centralOffsets(bytes) {
  const end = bytes.length - 22;
  let cursor = bytes.readUInt32LE(end + 16);
  const offsets = [];
  for (let i = 0; i < bytes.readUInt16LE(end + 10); i++) {
    offsets.push(cursor);
    cursor += 46 + bytes.readUInt16LE(cursor + 28) + bytes.readUInt16LE(cursor + 30) + bytes.readUInt16LE(cursor + 32);
  }
  return offsets;
}
function renamed(bytes, before, after) {
  assert.equal(before.length, after.length);
  let offset = 0;
  while ((offset = bytes.indexOf(before, offset)) !== -1) {
    bytes.write(after, offset, "ascii");
    offset += after.length;
  }
  return bytes;
}
function cli(args) { return spawnSync(process.execPath, [CLI, ...args], { cwd: WORKSPACE_ROOT, encoding: "utf8" }); }

test("canonical recovery overlays exact ZIP bytes, verifies all 48 indexed assets, and preserves raw evidence/art", async (t) => {
  const f = await fixture(t);
  // Unlisted configuration is never inventoried or read by canonical recovery.
  await writeFile(path.join(f.snapshotPath, "original/.prettierrc.mjs"), 'throw new Error("PRIVATE_SENTINEL");');
  await writeFile(path.join(f.snapshotPath, "original/settings.json"), "PRIVATE_SENTINEL");
  const originalManifest = await readFile(path.join(f.snapshotPath, "manifest.json"));
  const { manifest, provenance } = await recoverCanonicalBundle(f.options);
  const output = path.join(WORKSPACE_ROOT, f.options.output);
  assert.equal(manifest.bundle.id, f.id);
  assert.equal(manifest.files.length, 52);
  assert.equal(provenance.snapshot.verifiedFileCount, 52);
  assert.equal(provenance.assetIndex.verifiedAssetCount, 48);
  assert.equal(provenance.remainingSharedAssets.count, 1);
  assert.match(provenance.remainingSharedAssets.provenance, /Unknown\/unverified/u);
  assert.equal(provenance.changedSourceCount, 1);
  assert.equal(provenance.archive.sha1, f.id);
  assert.equal(provenance.archive.sha256, hash(await readFile(f.archivePath)));
  assert.equal(provenance.assetIndex.sha256, hash(Buffer.from(f.index)));
  assert.match(provenance.authenticity.archive, /no vendor signature validation/iu);
  assert.match(provenance.authenticity.assetIndex, /not signed or cryptographically bound/u);
  for (const [name, bytes] of Object.entries(f.assets)) {
    assert.deepEqual(await readFile(path.join(f.snapshotPath, "original", name)), bytes);
    const expected = packed[name] ?? bytes;
    assert.deepEqual(await readFile(path.join(output, "original", name)), expected);
    assert.equal(manifest.files.find((file) => file.path === name).sha256, hash(expected));
  }
  assert.deepEqual(await readFile(path.join(f.snapshotPath, "manifest.json")), originalManifest);
  await absent(path.join(output, "original/settings.json"));
  await absent(path.join(output, "original/.prettierrc.mjs"));
  const js = provenance.sourceReplacements.find((entry) => entry.path === "static/index.js");
  assert.equal(js.changed, true);
  assert.equal(js.difference.byteDelta, -1);
  assert.equal(js.difference.excerptsComplete, true);
  assert.match(js.difference.excerpts[0].raw.text, /enabled=false/u);
  assert.match(js.difference.excerpts[0].canonical.text, /enabled=true/u);
  const serialized = await readFile(path.join(output, "provenance.json"), "utf8");
  assert.deepEqual(JSON.parse(serialized), provenance);
  for (const forbidden of [f.root, path.basename(f.root), "PRIVATE_SENTINEL", "1234567890"]) assert.equal(serialized.includes(forbidden), false);
  await noStages(f.root);
});

test("canonical artifacts/provenance are deterministic across output and public input filenames", async (t) => {
  const f = await fixture(t);
  const first = await recoverCanonicalBundle(f.options);
  const secondOptions = { ...f.options, output: relative(path.join(f.root, "second")), archive: path.join(f.root, "renamed.zip"), assetIndex: path.join(f.root, "renamed.txt") };
  await writeFile(secondOptions.archive, await readFile(f.archivePath));
  await writeFile(secondOptions.assetIndex, await readFile(f.indexPath));
  const second = await recoverCanonicalBundle(secondOptions);
  assert.deepEqual(first, second);
  for (const name of ["manifest.json", "provenance.json", "original/static/index.js", "readable/static/index.js"]) {
    assert.deepEqual(await readFile(path.join(WORKSPACE_ROOT, f.options.output, name)), await readFile(path.join(WORKSPACE_ROOT, secondOptions.output, name)));
  }
  await noStages(f.root);
});

test("an already matching snapshot is reported as unchanged without inventing discrepancies", async (t) => {
  const f = await fixture(t, { raw: { "static/index.js": packed["static/index.js"] } });
  const { provenance } = await recoverCanonicalBundle(f.options);
  assert.equal(provenance.changedSourceCount, 0);
  assert.ok(provenance.sourceReplacements.every((entry) => !entry.changed && !entry.difference));
});

test("altered raw snapshot is rejected even when the ZIP would replace that file", async (t) => {
  const f = await fixture(t);
  const location = path.join(f.snapshotPath, "original/static/index.js");
  const altered = Buffer.from(f.assets["static/index.js"]);
  altered[0] ^= 1;
  await writeFile(location, altered);
  await rejected(f, /Snapshot hash\/bytes mismatch: static\/index.js/u);
  assert.deepEqual(await readFile(location), altered);
});

test("wrong ZIP SHA-1 fails against the manifest cache marker before inflation", async (t) => {
  const f = await fixture(t);
  await writeFile(f.archivePath, zip({ ...packed, "static/index.js": Buffer.from("const other=1;") }));
  await rejected(f, /Archive SHA-1 mismatch: expected cache marker/u);
});

test("indexed SHA-1, byte count and missing asset failures are explicit", async (t) => {
  for (const scenario of ["sha1", "bytes", "missing"]) {
    await t.test(scenario, async (subtest) => {
      const f = await fixture(subtest);
      if (scenario === "missing") {
        await editManifest(f, (manifest) => { manifest.files = manifest.files.filter((file) => file.path !== "assets/art-01.png"); });
      } else {
        const lines = f.index.split("\n");
        const fields = lines[0].split(" ");
        fields[scenario === "sha1" ? 1 : 2] = scenario === "sha1" ? "0".repeat(40) : String(Number(fields[2]) + 1);
        lines[0] = fields.join(" ");
        await writeFile(f.indexPath, lines.join("\n"));
      }
      await rejected(f, scenario === "missing" ? /Indexed asset missing/u : /Indexed asset SHA-1\/bytes mismatch: assets\/index.css/u);
    });
  }
});

test("malformed/traversing/private/duplicate/over-limit asset indexes are rejected", async (t) => {
  const f = await fixture(t);
  const lines = f.index.trimEnd().split("\n");
  const cases = [
    ["malformed", "index.css not-a-hash 1 123", /malformed/u],
    ["traversal", lines[0].replace("index.css", "../index.css"), /unsafe/u],
    ["absolute", lines[0].replace("index.css", "/index.css"), /unsafe/u],
    ["backslash", lines[0].replace("index.css", "..\\index.css"), /unsafe/u],
    ["private", lines[0].replace("index.css", "settings.json"), /unsafe\/private/u],
    ["negative", lines[0].replace(/ \d+ \d+$/u, " -1 123"), /malformed/u],
    ["overflow", lines[0].replace(/ \d+ \d+$/u, " 9007199254740992 123"), /invalid size/u],
    ["timestamp", lines[0].replace(/ \d+$/u, " nope"), /malformed/u],
    ["duplicate", lines[1], /duplicate/u],
  ];
  for (const [name, first, error] of cases) {
    await t.test(name, async () => {
      await writeFile(f.indexPath, [first, ...lines.slice(1)].join("\n") + "\n");
      await rejected(f, error);
    });
  }
  await writeFile(f.indexPath, lines.slice(1).join("\n"));
  await rejected(f, /expected exactly 48 assets; got 47/u);
  await writeFile(f.indexPath, "x".repeat(CANONICAL_LIMITS.maxIndexBytes + 1));
  await rejected(f, /exceeds the byte limit/u);
  assert.equal(parseAssetIndex(Buffer.from(f.index.replaceAll("\n", "\r\n"))).length, 48);
});

test("snapshot manifest cannot redirect input to private paths or arbitrary original paths", async (t) => {
  for (const scenario of ["traversal", "absolute", "private", "private ancestor", "redirect", "duplicate", "marker"]) {
    await t.test(scenario, async (subtest) => {
      const f = await fixture(subtest);
      await editManifest(f, (manifest) => {
        const file = manifest.files.find((entry) => entry.path === "icons/settings/menu.svg");
        if (scenario === "redirect") file.original.path = "../outside.json";
        else if (scenario === "duplicate") manifest.files.push({ ...file });
        else if (scenario === "marker") manifest.bundle.id = "not-a-sha1";
        else {
          file.path = { traversal: "../outside.json", absolute: "C:/private/config.json", private: "settings.json", "private ancestor": "accounts/art.png" }[scenario];
          file.original.path = `original/${file.path}`;
        }
      });
      await rejected(f, /Snapshot manifest:/u);
    });
  }
});

test("ZIP duplicates, unexpected/traversing entries and symlinks are rejected even with a matching marker", async (t) => {
  const symlinkZip = zip();
  symlinkZip.writeUInt32LE(0xa1ff0000, centralOffsets(symlinkZip)[0] + 38);
  const scenarios = [
    ["duplicate", renamed(zip({ "index.html": packed["index.html"], "other.html": packed["index.html"] }), "other.html", "index.html"), /duplicate entry/u],
    ["unexpected", zip({ "index.html": packed["index.html"], "static/other.js": packed["static/index.js"] }), /unexpected entry/u],
    ["traversal", zip({ "index.html": packed["index.html"], "../outside.js": packed["static/index.js"] }), /unsafe or unexpected/u],
    ["extra", zip({ ...packed, "extra.js": Buffer.from("1;") }), /exactly two entries/u],
    ["symlink", symlinkZip, /symlink or non-regular/u],
  ];
  for (const [name, archive, error] of scenarios) {
    await t.test(name, async (subtest) => {
      const f = await fixture(subtest, { archive });
      await rejected(f, error);
    });
  }
});

test("ZIP bounds/filter stop oversized headers/bombs and reject corrupt or ambiguous structure", () => {
  const oversized = zip();
  oversized.writeUInt32LE(CANONICAL_LIMITS.maxJavaScriptBytes + 1, centralOffsets(oversized)[1] + 24);
  assert.throws(() => verifyArchive(oversized), /size limit/u);
  const htmlBomb = zip({ ...packed, "index.html": new Uint8Array(CANONICAL_LIMITS.maxHtmlBytes + 1) });
  assert.throws(() => verifyArchive(htmlBomb), /size limit/u);
  const forgedSize = zip({ ...packed, "index.html": new Uint8Array(2 * 1024 * 1024) });
  forgedSize.writeUInt32LE(8, centralOffsets(forgedSize)[0] + 24);
  forgedSize.writeUInt32LE(8, 22);
  assert.throws(() => verifyArchive(forgedSize), /actual expansion exceeds declared size/u);
  assert.throws(() => verifyArchive(Buffer.alloc(CANONICAL_LIMITS.maxArchiveBytes + 1)), /compressed byte limit/u);
  const encrypted = zip();
  encrypted.writeUInt16LE(1, centralOffsets(encrypted)[0] + 8);
  assert.throws(() => verifyArchive(encrypted), /unsupported flags/u);
  const localMismatch = zip();
  localMismatch[30] ^= 1;
  assert.throws(() => verifyArchive(localMismatch), /local\/central header mismatch/u);
  const corrupted = zip(packed, { level: 0 });
  corrupted[30 + corrupted.readUInt16LE(26) + corrupted.readUInt16LE(28)] ^= 1;
  assert.throws(() => verifyArchive(corrupted), /CRC mismatch/u);
  const truncated = zip().subarray(0, -1);
  assert.throws(() => verifyArchive(truncated), /missing end directory/u);
  assert.throws(() => verifyArchive(Buffer.concat([zip(), Buffer.from("hidden")])), /trailing or ambiguous/u);
  for (const options of [{ level: 0 }, { level: 6 }]) {
    for (const [name, bytes] of verifyArchive(zip(packed, options))) assert.deepEqual(bytes, packed[name]);
  }
});

test("standard streamed ZIP data descriptors are accepted and checked", () => {
  const chunks = [];
  const stream = new Zip((error, bytes) => {
    if (error) throw error;
    chunks.push(Buffer.from(bytes));
  });
  for (const [name, bytes] of Object.entries(packed)) {
    const file = new ZipDeflate(name, { mtime: new Date(2024, 0, 1) });
    stream.add(file);
    file.push(bytes, true);
  }
  stream.end();
  const archive = Buffer.concat(chunks);
  for (const [name, bytes] of verifyArchive(archive)) assert.deepEqual(bytes, packed[name]);
  const descriptor = archive.indexOf(Buffer.from([0x50, 0x4b, 0x07, 0x08]));
  assert.notEqual(descriptor, -1);
  archive[descriptor + 4] ^= 1;
  assert.throws(() => verifyArchive(archive), /invalid data descriptor/u);
});

test("failure during recovery cleans staging, publishes nothing, and leaves raw evidence unchanged", async (t) => {
  const f = await fixture(t, { archive: zip({ ...packed, "static/index.js": Buffer.from("const = ;") }) });
  const raw = await readFile(path.join(f.snapshotPath, "original/static/index.js"));
  await rejected(f, /Unable to format packaged asset: static\/index.js/u);
  assert.deepEqual(await readFile(path.join(f.snapshotPath, "original/static/index.js")), raw);
});

test("private-looking or large JS difference contexts are not dumped into provenance", async (t) => {
  const f = await fixture(t, {
    archive: zip({ ...packed, "static/index.js": Buffer.from('const home="/Users/example/private";') }),
    raw: { "static/index.js": Buffer.from('const home="/Users/example/local";') },
  });
  const { provenance } = await recoverCanonicalBundle(f.options);
  assert.deepEqual(provenance.sourceReplacements.find((entry) => entry.path === "static/index.js").difference.excerpts, []);
  assert.equal(JSON.stringify(provenance).includes("/Users/example"), false);
});

test("rejects links, output overlap, absolute snapshot paths and existing outputs", async (t) => {
  const f = await fixture(t);
  await assert.rejects(recoverCanonicalBundle({ ...f.options, snapshot: f.snapshotPath }), /workspace-relative/u);
  await assert.rejects(recoverCanonicalBundle({ ...f.options, output: `${f.options.snapshot}/nested` }), /separate/u);
  await assert.rejects(recoverCanonicalBundle({ ...f.options, output: "snapshots/new" }), /separate/u);
  const output = path.join(WORKSPACE_ROOT, f.options.output);
  await mkdir(output);
  await writeFile(path.join(output, "sentinel"), "keep");
  await assert.rejects(recoverCanonicalBundle(f.options), /already exists/u);
  assert.equal(await readFile(path.join(output, "sentinel"), "utf8"), "keep");
  await rm(output, { recursive: true });
  const alias = path.join(f.root, "alias");
  await symlink(f.snapshotPath, alias, "junction");
  await assert.rejects(recoverCanonicalBundle({ ...f.options, snapshot: relative(alias) }), /links\/junctions/u);
  const linked = path.join(f.root, "linked.zip");
  await link(f.archivePath, linked);
  await rejected(f, /regular, unlinked file/u);
  await rm(linked);
  const leaf = path.join(f.snapshotPath, "original/icons/settings/menu.svg");
  await rm(leaf);
  // Junction creation needs no Windows symlink privilege; Linux also exercises
  // a real file symlink. Either kind of link at a manifest leaf must be refused.
  await symlink(process.platform === "win32" ? f.snapshotPath : f.indexPath, leaf,
    process.platform === "win32" ? "junction" : "file");
  await rejected(f, /links\/junctions/u);
});

test("CLI runs the full relative snapshot flow and rejects malformed arguments", async (t) => {
  const f = await fixture(t);
  const args = ["--snapshot", f.options.snapshot, "--archive", f.archivePath, "--asset-index", f.indexPath, "--output", f.options.output];
  const result = cli(args);
  assert.equal(result.status, 0, result.stderr);
  assert.match(result.stdout, /52 files, 48 indexed assets verified, 1 changed ZIP replacements/u);
  assert.match(result.stdout, /No vendor signature validation/u);
  for (const invalid of [[], ["--snapshot"], ["--unknown", "x"], [...args, "--snapshot", "duplicate"]]) {
    const result = cli(invalid);
    assert.equal(result.status, 1);
    assert.match(result.stderr, /Usage:/u);
  }
  assert.equal(cli(["--help"]).status, 0);
  await noStages(f.root);
});
