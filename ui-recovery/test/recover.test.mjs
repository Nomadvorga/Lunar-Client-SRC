import assert from "node:assert/strict";
import { createHash } from "node:crypto";
import { spawnSync } from "node:child_process";
import {
  access,
  link,
  mkdir,
  mkdtemp,
  readFile,
  readdir,
  rm,
  symlink,
  writeFile,
} from "node:fs/promises";
import path from "node:path";
import test from "node:test";
import { recoverBundle, WORKSPACE_ROOT } from "../scripts/lib/recovery.mjs";

const CLI = path.join(WORKSPACE_ROOT, "scripts", "recover.mjs");
const bundleId = "d2f97c959d3708b00306de66833674d608744c97";
const digest = (bytes) => createHash("sha256").update(bytes).digest("hex");
const baseAssets = {
  "index.html": Buffer.from('<!doctype html><script src="static/index.js"></script>\r\n'),
  "static/index.js": Buffer.from(
    'const a={route:"/menu",b:2};throw new Error("must never execute");\r\n',
  ),
  "assets/index.css": Buffer.from(".menu{color:red;background:#fff}\r\n"),
};

async function fixture(t, overrides = {}) {
  const root = await mkdtemp(path.join(WORKSPACE_ROOT, ".recovery-test-"));
  t.after(() => rm(root, { recursive: true, force: true }));
  const input = path.join(root, "bundle with spaces");
  const output = path.join(root, "output with spaces");
  await mkdir(input);
  const assets = { ...baseAssets, ...overrides };
  for (const [relative, contents] of Object.entries(assets)) {
    if (contents === null) continue;
    const file = path.join(input, ...relative.split("/"));
    await mkdir(path.dirname(file), { recursive: true });
    await writeFile(file, contents);
  }
  return { root, input, output, assets };
}

async function doesNotExist(location) {
  await assert.rejects(access(location), { code: "ENOENT" });
}

async function noStages(root) {
  assert.deepEqual(
    (await readdir(root)).filter((name) => name.startsWith(".recovery-stage-")),
    [],
  );
}

function cli(args, cwd = WORKSPACE_ROOT) {
  return spawnSync(process.execPath, [CLI, ...args], {
    cwd,
    encoding: "utf8",
    env: { ...process.env, npm_config_offline: "true" },
  });
}

test("preserves exact original bytes and hashes, and formats only separate JS/CSS copies", async (t) => {
  const f = await fixture(t, {
    ".sha1": `${bundleId.toUpperCase()}\n`,
    "icons/icon.png": Buffer.from([0, 255, 13, 10, 128, 0]),
    "fonts/menu.woff2": Buffer.from([255, 0, 7, 19]),
    "waypoint.imgsrc": Buffer.from([9, 8, 7]),
    "shaders/menu.fsh": "void main(){}\r\n",
  });
  const manifest = await recoverBundle(f);
  assert.equal(manifest.schemaVersion, 1);
  assert.deepEqual(manifest.bundle, { id: bundleId, idSource: ".sha1" });
  assert.match(manifest.fidelity.readable, /not original source, symbols/u);
  assert.equal(manifest.formatter.version, "3.6.2");
  assert.equal(manifest.files.length, Object.keys(f.assets).length);
  assert.deepEqual(
    manifest.files.map((file) => file.path),
    Object.keys(f.assets).sort(),
  );
  for (const record of manifest.files) {
    const expected = Buffer.from(f.assets[record.path]);
    assert.deepEqual(await readFile(path.join(f.output, record.original.path)), expected);
    assert.deepEqual(await readFile(path.join(f.input, record.path)), expected);
    assert.equal(record.bytes, expected.length);
    assert.equal(record.sha256, digest(expected));
    assert.equal(record.original.sha256, record.sha256);
    assert.equal(record.original.bytes, expected.length);
    if (record.readable) {
      const readable = await readFile(path.join(f.output, record.readable.path));
      assert.notDeepEqual(readable, expected);
      assert.equal(record.readable.sha256, digest(readable));
      assert.equal(record.readable.bytes, readable.length);
      assert.equal(readable.includes(13), false);
    } else {
      await doesNotExist(path.join(f.output, "readable", record.path));
    }
  }
  assert.match(
    await readFile(path.join(f.output, "readable/static/index.js"), "utf8"),
    /const a = \{/u,
  );
  assert.match(
    await readFile(path.join(f.output, "readable/assets/index.css"), "utf8"),
    /color: red;/u,
  );
  const text = await readFile(path.join(f.output, "manifest.json"), "utf8");
  assert.deepEqual(JSON.parse(text), manifest);
  assert.equal(text.includes(f.root), false);
  assert.equal(text.includes(path.basename(f.root)), false);
  await noStages(f.root);
});

test("is deterministic across output paths and uses directory id when .sha1 is absent", async (t) => {
  const f = await fixture(t);
  const other = path.join(f.root, "second output");
  const first = await recoverBundle(f);
  const second = await recoverBundle({ input: f.input, output: other });
  assert.deepEqual(first.bundle, { id: path.basename(f.input), idSource: "directory-name" });
  assert.deepEqual(first, second);
  assert.deepEqual(
    await readFile(path.join(f.output, "manifest.json")),
    await readFile(path.join(other, "manifest.json")),
  );
});

test("does not read/copy unexpected or private data and retains public profile icons", async (t) => {
  const secret = "SYNTHETIC_PRIVATE_SENTINEL";
  const f = await fixture(t, {
    "settings.json": secret,
    "accounts/user.json": secret,
    "static/profile-data.json": secret,
    "database.db": secret,
    "notes.log": secret,
    ".env": secret,
    ".prettierrc.mjs": 'throw new Error("configuration must not execute");',
    "icons/profile.svg": "<svg/>",
    "locales/en.json": '{"menu":"Menu"}',
  });
  const manifest = await recoverBundle(f);
  assert.deepEqual(manifest.excluded, [
    { path: ".env", reason: "private-name" },
    { path: ".prettierrc.mjs", reason: "private-name" },
    { path: "accounts", reason: "private-directory" },
    { path: "database.db", reason: "unsupported-extension" },
    { path: "notes.log", reason: "unsupported-extension" },
    { path: "settings.json", reason: "private-name" },
    { path: "static/profile-data.json", reason: "private-name" },
  ]);
  assert.ok(manifest.files.some((file) => file.path === "icons/profile.svg"));
  assert.ok(manifest.files.some((file) => file.path === "locales/en.json"));
  assert.equal(JSON.stringify(manifest).includes(secret), false);
  await doesNotExist(path.join(f.output, "original/settings.json"));
  await doesNotExist(path.join(f.output, "original/accounts"));
});

test("copies exact known packaged artwork directories without changing original bytes", async (t) => {
  const artwork = {
    "icons/auth/login.svg": "<svg><path/></svg>\r\n",
    "icons/profiles/user.png": Buffer.from([137, 80, 78, 71, 0, 255]),
    "icons/settings/example.svg": "<svg/>\r\n",
    "icons/settings/categories/menu.svg": "<svg><g/></svg>",
    "ui/setting/foo.png": Buffer.from([0, 255, 13, 10]),
  };
  const f = await fixture(t, artwork);
  const manifest = await recoverBundle(f);
  assert.deepEqual(manifest.excluded, []);
  for (const [relative, contents] of Object.entries(artwork)) {
    const record = manifest.files.find((file) => file.path === relative);
    assert.ok(record, `Missing packaged artwork: ${relative}`);
    const expected = Buffer.from(contents);
    assert.deepEqual(await readFile(path.join(f.output, record.original.path)), expected);
    assert.equal(record.original.sha256, digest(expected));
  }
});

test("artwork exceptions retain private data exclusions and inventory extensionless filter", async (t) => {
  const secret = "SYNTHETIC_PRIVATE_SENTINEL";
  const excluded = [
    { path: "accounts", reason: "private-directory" },
    { path: "assets/settings", reason: "private-directory" },
    { path: "db", reason: "private-directory" },
    { path: "icons/accounts", reason: "private-directory" },
    { path: "icons/auth/data.json", reason: "private-name" },
    { path: "icons/db", reason: "private-directory" },
    { path: "icons/profiles/data.bin", reason: "private-name" },
    { path: "icons/settings/data.txt", reason: "private-name" },
    { path: "icons/settings/db", reason: "private-directory" },
    { path: "private", reason: "private-directory" },
    { path: "settings", reason: "private-directory" },
    { path: "settings.json", reason: "private-name" },
    { path: "streamer/filter", reason: "unsupported-extension" },
    { path: "ui/setting/data.json", reason: "private-name" },
    { path: "ui/settings", reason: "private-directory" },
  ];
  const f = await fixture(t, {
    "accounts/user.json": secret,
    "assets/settings/example.svg": "<svg/>",
    "db/data.json": secret,
    "icons/accounts/user.json": secret,
    "icons/auth/data.json": secret,
    "icons/db/data.bin": secret,
    "icons/profiles/data.bin": secret,
    "icons/settings/data.txt": secret,
    "icons/settings/db/data.json": secret,
    "private/data.json": secret,
    "settings/data.json": secret,
    "settings.json": secret,
    "streamer/filter": "synthetic public filter",
    "ui/setting/data.json": secret,
    "ui/settings/example.svg": "<svg/>",
  });
  const manifest = await recoverBundle(f);
  assert.deepEqual(manifest.excluded, excluded);
  assert.deepEqual(manifest.files.map((file) => file.path).sort(), Object.keys(baseAssets).sort());
  assert.equal(JSON.stringify(manifest).includes(secret), false);
  for (const record of excluded) {
    await doesNotExist(path.join(f.output, "original", record.path));
  }
});

test("artwork exceptions never allow symlinks at or beneath the known directories", async (t) => {
  for (const relative of [
    "icons/auth",
    "icons/profiles",
    "icons/settings",
    "ui/setting",
    "icons/settings/escape",
  ]) {
    await t.test(relative, async (subtest) => {
      const f = await fixture(subtest);
      const outside = path.join(f.root, "outside");
      await mkdir(outside);
      await writeFile(path.join(outside, "example.svg"), "<svg/>");
      const alias = path.join(f.input, relative);
      await mkdir(path.dirname(alias), { recursive: true });
      await symlink(outside, alias, "junction");
      await assert.rejects(recoverBundle(f), /symbolic link\/junction/u);
      await doesNotExist(f.output);
      await noStages(f.root);
    });
  }
});

test("rejects output inside input, input inside output, and equal paths before writing", async (t) => {
  const f = await fixture(t);
  for (const output of [f.input, path.join(f.input, "nested/output"), f.root]) {
    await assert.rejects(recoverBundle({ input: f.input, output }), /must not contain/u);
  }
  await doesNotExist(path.join(f.input, "nested"));
  await noStages(f.root);
});

test("rejects output outside the workspace and refuses existing output", async (t) => {
  const f = await fixture(t);
  const outside = path.join(path.dirname(WORKSPACE_ROOT), `${path.basename(f.root)}-outside`);
  await assert.rejects(
    recoverBundle({ input: f.input, output: outside }),
    /inside the ui-recovery workspace/u,
  );
  await doesNotExist(outside);
  await mkdir(f.output);
  await writeFile(path.join(f.output, "sentinel.txt"), "keep me");
  await assert.rejects(recoverBundle(f), /already exists/u);
  assert.equal(await readFile(path.join(f.output, "sentinel.txt"), "utf8"), "keep me");
  await noStages(f.root);
});

test("rejects source directory symlink escapes without publishing output", async (t) => {
  const f = await fixture(t);
  const outside = path.join(f.root, "outside");
  await mkdir(outside);
  await writeFile(path.join(outside, "escape.json"), "synthetic-not-packaged");
  await symlink(outside, path.join(f.input, "escape"), "junction");
  await assert.rejects(recoverBundle(f), /symbolic link\/junction/u);
  await doesNotExist(f.output);
  await noStages(f.root);
});

test("rejects symlinked input root and output parent", async (t) => {
  const f = await fixture(t);
  const alias = path.join(f.root, "input-alias");
  await symlink(f.input, alias, "junction");
  await assert.rejects(recoverBundle({ input: alias, output: f.output }), /links\/junctions/u);
  const actualOutputParent = path.join(f.root, "actual-parent");
  const outputAlias = path.join(f.root, "output-alias");
  await mkdir(actualOutputParent);
  await symlink(actualOutputParent, outputAlias, "junction");
  await assert.rejects(
    recoverBundle({ input: f.input, output: path.join(outputAlias, "result") }),
    /links\/junctions/u,
  );
  assert.deepEqual(await readdir(actualOutputParent), []);
});

test("rejects hard-linked packaged files", async (t) => {
  const f = await fixture(t);
  const external = path.join(f.root, "external.json");
  await writeFile(external, "synthetic-not-packaged");
  await link(external, path.join(f.input, "assets/linked.json"));
  await assert.rejects(recoverBundle(f), /hard-linked/u);
  await doesNotExist(f.output);
  await noStages(f.root);
});

test("reports relative source-map evidence with original offsets and never fetches references", async (t) => {
  const js =
    "const n=1;\n//# sourceMappingURL=index.js.map\n//# sourceMappingURL=https://invalid.invalid/never-fetch.map\n//# sourceMappingURL=data:application/json;base64,e30=\n//# sourceMappingURL=C:\\build\\private.map\n//# sourceMappingURL=../../outside.map\n";
  const f = await fixture(t, {
    "static/index.js": js,
    "static/index.js.map": '{"version":3,"sources":[],"mappings":""}',
    "assets/index.css": ".x{color:red}/*# sourceMappingURL=index.css.map */",
  });
  const manifest = await recoverBundle(f);
  const refs = manifest.files.find((file) => file.path === "static/index.js").sourceMaps;
  assert.deepEqual(refs[0], {
    offset: js.indexOf("//# sourceMappingURL="),
    kind: "relative",
    reference: "index.js.map",
    sourcePath: "static/index.js.map",
    included: true,
  });
  assert.deepEqual(
    refs.slice(1).map((ref) => ref.kind),
    ["external", "inline", "absolute", "outside-or-invalid"],
  );
  assert.ok(refs.slice(1).every((ref) => /^[a-f\d]{64}$/u.test(ref.referenceSha256)));
  assert.equal(manifest.sourceMapEvidence.fetched, false);
  assert.equal(manifest.sourceMapEvidence.offsetUnit, "utf16-code-unit");
  const serialized = JSON.stringify(manifest);
  assert.equal(serialized.includes("C:\\build"), false);
  assert.equal(serialized.includes("e30="), false);
  const cssRef = manifest.files.find((file) => file.path === "assets/index.css").sourceMaps[0];
  assert.equal(cssRef.sourcePath, "assets/index.css.map");
  assert.equal(cssRef.included, false);
});

test("malformed bundles fail clearly and clean up partial work", async (t) => {
  const cases = [
    {
      name: "missing entry point",
      assets: { "index.html": null },
      error: /Missing or empty required/u,
    },
    { name: "empty CSS", assets: { "assets/index.css": "" }, error: /Missing or empty required/u },
    {
      name: "invalid JS",
      assets: { "static/index.js": "const = ;" },
      error: /Unable to format packaged asset/u,
    },
    {
      name: "invalid CSS",
      assets: { "assets/index.css": ".x{color:" },
      error: /Unable to format packaged asset/u,
    },
    {
      name: "invalid UTF-8",
      assets: { "static/index.js": Buffer.from([255, 254, 0]) },
      error: /not valid UTF-8/u,
    },
    {
      name: "invalid SHA-1",
      assets: { ".sha1": "../../not-a-bundle-id" },
      error: /Invalid .sha1/u,
    },
    { name: "oversized identifier", assets: { ".sha1": "a".repeat(129) }, error: /Invalid .sha1/u },
  ];
  for (const scenario of cases) {
    await t.test(scenario.name, async (subtest) => {
      const f = await fixture(subtest, scenario.assets);
      await assert.rejects(recoverBundle(f), scenario.error);
      await doesNotExist(f.output);
      await noStages(f.root);
    });
  }
});

test("nonexistent input fails before output creation", async (t) => {
  const f = await fixture(t);
  await assert.rejects(
    recoverBundle({ input: path.join(f.root, "missing"), output: f.output }),
    /existing bundle directory/u,
  );
  await doesNotExist(f.output);
});

test("CLI accepts relative paths, spaces, Unicode and trailing separators", async (t) => {
  const f = await fixture(t, { "icons/café menu.PNG": Buffer.from([0, 1, 2]) });
  const result = cli([
    "--output",
    `${path.relative(WORKSPACE_ROOT, f.output)}${path.sep}`,
    "--input",
    `${path.relative(WORKSPACE_ROOT, f.input)}${path.sep}`,
  ]);
  assert.equal(result.status, 0, result.stderr);
  assert.match(result.stdout, /Recovered 4 packaged files/u);
  const manifest = JSON.parse(await readFile(path.join(f.output, "manifest.json"), "utf8"));
  assert.ok(manifest.files.some((file) => file.path === "icons/café menu.PNG"));
  assert.ok(manifest.files.every((file) => !file.path.includes("\\")));
});

test("CLI rejects malformed arguments and reports parser failures with nonzero status", async (t) => {
  for (const args of [
    [],
    ["--input"],
    ["--wat", "x"],
    ["--input", "a", "--input", "b", "--output", "c"],
  ]) {
    const result = cli(args);
    assert.equal(result.status, 1);
    assert.match(result.stderr, /Usage:/u);
  }
  const help = cli(["--help"]);
  assert.equal(help.status, 0);
  assert.match(help.stdout, /--input <bundle-dir> --output <workspace-output-dir>/u);
  const f = await fixture(t, { "static/index.js": "this is invalid {" });
  const result = cli(["--input", f.input, "--output", f.output]);
  assert.equal(result.status, 1);
  assert.match(result.stderr, /Unable to format packaged asset: static\/index.js/u);
  await doesNotExist(f.output);
  await noStages(f.root);
});

test(
  "rejects case-colliding package paths on case-sensitive filesystems",
  { skip: process.platform === "win32" },
  async (t) => {
    const f = await fixture(t, { "icons/Menu.png": "a", "icons/menu.png": "b" });
    await assert.rejects(recoverBundle(f), /case-colliding/u);
    await doesNotExist(f.output);
  },
);

test(
  "rejects non-portable source filenames rather than rewriting paths",
  { skip: process.platform === "win32" },
  async (t) => {
    for (const name of ["bad:name.png", "NUL.png", "back\\slash.png", "trailing.png "]) {
      await t.test(name, async (subtest) => {
        const f = await fixture(subtest, { [name]: "synthetic" });
        await assert.rejects(recoverBundle(f), /non-portable path/u);
        await doesNotExist(f.output);
      });
    }
  },
);
