#!/usr/bin/env node
// Offline byte comparison only. Never import, evaluate, or rewrite UI files.
import { createHash } from "node:crypto";
import { lstat, open, readFile, readdir, realpath } from "node:fs/promises";
import path from "node:path";
import { fileURLToPath } from "node:url";

const HELP = `Usage: node scripts/fidelity-check.mjs --reference UI_ROOT --runtime UI_ROOT
  [--output NEW_REPORT.json] [--provenance PROVENANCE.json]
  [--map REFERENCE_SUBROOT=RUNTIME_SUBROOT ...]

Roots are actual asset directories, e.g. canonical/<id>/original and runtime/ui.
Without --map, compare both complete trees. Use '.' for a mapped root.
Maps compare directories separately; they never flatten names or ignore extras
inside a selected directory. Unmapped files are explicitly outside coverage.
Provenance/manifest metadata beside an 'original' root is detected automatically.
--provenance overrides the detected provenance (useful for snapshot references).
Output is always JSON on stdout; --output also creates a NEW file in an existing
directory outside both input roots and metadata. It never overwrites a file.
Exit codes: 0 byte match; 1 differences; 2 invalid input/output or I/O failure.
No browser, bundle, Java, native, network, or dependency code is executed.
`;

class InputError extends Error {
  constructor(code, message, location) {
    super(message);
    this.code = code;
    if (location) this.path = location;
  }
}
function requireInput(condition, code, message, location) {
  if (!condition) throw new InputError(code, message, location);
}
const hash = (bytes) => createHash("sha256").update(bytes).digest("hex");
function inside(root, candidate) {
  const relative = path.relative(root, candidate);
  return relative === "" || (!relative.startsWith(`..${path.sep}`) && relative !== ".." && !path.isAbsolute(relative));
}
const overlap = (a, b) => inside(a, b) || inside(b, a);

function safeRelative(value, allowDot = false) {
  requireInput(typeof value === "string" && value.length > 0, "UNSAFE_PATH", "Expected a nonempty relative path.");
  if (value === "." && allowDot) return value;
  requireInput(!value.includes("\\") && !value.includes(":") && !value.includes("\0") &&
    !path.posix.isAbsolute(value) && value.split("/").every((part) => part && part !== "." && part !== ".." &&
      !/[<>"|?*\x00-\x1f]/u.test(part) && !/[. ]$/u.test(part) && !/^(con|prn|aux|nul|com[1-9]|lpt[1-9])(?:\.|$)/iu.test(part)),
  "UNSAFE_PATH", `Unsafe or nonportable relative path: ${value}`, value);
  return value;
}

// Check ancestors too: realpath alone would silently accept a symlinked root.
async function checkedPath(location, kind, optional = false) {
  const absolute = path.resolve(location);
  const parsed = path.parse(absolute);
  let cursor = parsed.root;
  let info;
  const segments = absolute.slice(parsed.root.length).split(path.sep).filter(Boolean);
  if (segments.length === 0) info = await lstat(cursor);
  for (let index = 0; index < segments.length; index++) {
    cursor = path.join(cursor, segments[index]);
    try { info = await lstat(cursor); }
    catch (error) {
      if (optional && error.code === "ENOENT" && index === segments.length - 1) return null;
      throw error;
    }
    requireInput(!info.isSymbolicLink(), "SYMLINK", "Symlinks/junctions are not accepted in input or output paths.", cursor);
    if (index < segments.length - 1) requireInput(info.isDirectory(), "NOT_DIRECTORY", "An ancestor is not a directory.", cursor);
  }
  requireInput(kind === "directory" ? info.isDirectory() : info.isFile(), "INVALID_TYPE", `Expected a regular ${kind}.`, absolute);
  return { path: await realpath(absolute), stat: info };
}

async function inventory(root) {
  const files = new Map();
  const seen = new Set();
  async function walk(directory, prefix = "") {
    const entries = await readdir(directory, { withFileTypes: true });
    entries.sort((a, b) => a.name < b.name ? -1 : a.name > b.name ? 1 : 0);
    for (const entry of entries) {
      const relative = safeRelative(prefix ? `${prefix}/${entry.name}` : entry.name);
      const folded = relative.toLowerCase();
      requireInput(!seen.has(folded), "CASE_COLLISION", "Case-colliding paths are not portable.", relative);
      seen.add(folded);
      const location = path.join(directory, entry.name);
      const before = await lstat(location);
      requireInput(!before.isSymbolicLink(), "SYMLINK", "Symlinks/junctions inside trees are not accepted.", location);
      if (before.isDirectory()) { await walk(location, relative); continue; }
      requireInput(before.isFile(), "INVALID_TYPE", "Only regular files and directories may be compared.", location);
      const digest = createHash("sha256");
      const handle = await open(location, "r");
      let bytes = 0;
      try {
        const initial = await handle.stat();
        requireInput(initial.ino === before.ino && initial.dev === before.dev, "INPUT_CHANGED", "Input changed while opening.", location);
        for await (const chunk of handle.createReadStream({ autoClose: false })) { digest.update(chunk); bytes += chunk.length; }
        const after = await handle.stat();
        requireInput(bytes === before.size && before.size === after.size && before.mtimeMs === after.mtimeMs &&
          before.ctimeMs === after.ctimeMs, "INPUT_CHANGED", "Input changed while hashing.", location);
      } finally { await handle.close(); }
      files.set(relative, { bytes, sha256: digest.digest("hex") });
    }
  }
  await walk(root);
  return files;
}

async function jsonMetadata(location, optional = false) {
  const checked = await checkedPath(location, "file", optional);
  if (!checked) return null;
  requireInput(checked.stat.size <= 32 * 1024 * 1024, "METADATA_TOO_LARGE", "Metadata exceeds 32 MiB.", checked.path);
  const bytes = await readFile(checked.path);
  let data;
  try { data = JSON.parse(bytes.toString("utf8")); }
  catch { throw new InputError("INVALID_JSON", "Metadata is not valid JSON.", checked.path); }
  requireInput(data !== null && typeof data === "object" && !Array.isArray(data), "INVALID_METADATA", "Metadata root must be an object.", checked.path);
  return { path: checked.path, sha256: hash(bytes), data };
}
function evidenceEntries(entries, label) {
  requireInput(Array.isArray(entries), "INVALID_METADATA", `${label} must be an array.`);
  const result = new Map();
  for (const entry of entries) {
    const name = safeRelative(entry?.path);
    requireInput(!result.has(name) && Number.isSafeInteger(entry.bytes) && entry.bytes >= 0 &&
      /^[a-f0-9]{64}$/u.test(entry.sha256), "INVALID_METADATA", `Invalid or duplicate hash entry in ${label}.`, name);
    result.set(name, { bytes: entry.bytes, sha256: entry.sha256 });
  }
  return result;
}
const equal = (a, b) => Boolean(a && b && a.bytes === b.bytes && a.sha256 === b.sha256);
function buildEvidence(manifest, provenance) {
  const result = { expected: null, archive: new Map(), indexed: new Map(), shared: new Map(), raw: new Map(), canonical: new Map() };
  if (manifest) {
    requireInput(manifest.data.schemaVersion === 1, "INVALID_METADATA", "Unsupported manifest schema.", manifest.path);
    result.expected = evidenceEntries(manifest.data.files, "manifest.files");
  }
  if (provenance) {
    const p = provenance.data;
    requireInput(p.schemaVersion === 1 && p.tool?.name === "lunar-ui-canonical-recovery" && typeof p.bundleId === "string",
      "INVALID_METADATA", "Expected a canonical recovery provenance manifest.", provenance.path);
    if (manifest) requireInput(manifest.data.bundle?.id === p.bundleId, "BUNDLE_MISMATCH", "Manifest and provenance select different bundles.");
    result.archive = evidenceEntries(p.archive?.entries, "archive.entries");
    result.indexed = evidenceEntries(p.assetIndex?.assets, "assetIndex.assets");
    result.shared = evidenceEntries(p.remainingSharedAssets?.assets, "remainingSharedAssets.assets");
    requireInput(Array.isArray(p.sourceReplacements), "INVALID_METADATA", "sourceReplacements must be an array.");
    result.raw = evidenceEntries(p.sourceReplacements.map((entry) => ({ path: entry.path, ...entry.raw })), "sourceReplacements.raw");
    result.canonical = evidenceEntries(p.sourceReplacements.map((entry) => ({ path: entry.path, ...entry.canonical })), "sourceReplacements.canonical");
    for (const [name, value] of result.canonical) requireInput(equal(value, result.archive.get(name)), "INVALID_METADATA", "Canonical source hash disagrees with archive hash.", name);
  }
  return result;
}
function variant(name, value, evidence, localSnapshot) {
  if (equal(value, evidence.archive.get(name))) return "canonical-zip-original";
  if (equal(value, evidence.raw.get(name)) && !equal(value, evidence.canonical.get(name))) return "known-local-snapshot-variant";
  if (equal(value, evidence.indexed.get(name))) return "cache-index-matched-asset";
  if (equal(value, evidence.shared.get(name))) return "preserved-shared-asset-unverified-origin";
  if (localSnapshot && equal(value, evidence.expected?.get(name))) return "preserved-local-snapshot";
  return "unclassified-by-supplied-evidence";
}

export function parseArguments(args) {
  const options = { maps: [] };
  const names = new Map([["--reference", "reference"], ["--runtime", "runtime"], ["--output", "output"], ["--provenance", "provenance"]]);
  for (let i = 0; i < args.length; i++) {
    const flag = args[i];
    if (flag === "--help" || flag === "-h") { options.help = true; continue; }
    requireInput(names.has(flag) || flag === "--map", "INVALID_ARGUMENT", `Unknown argument: ${flag}`);
    const value = args[++i];
    requireInput(typeof value === "string" && value.length && !value.startsWith("--"), "INVALID_ARGUMENT", `Missing value for ${flag}.`);
    if (flag === "--map") {
      const parts = value.split("=");
      requireInput(parts.length === 2, "INVALID_ARGUMENT", "--map requires REFERENCE_SUBROOT=RUNTIME_SUBROOT.");
      options.maps.push({ reference: safeRelative(parts[0], true), runtime: safeRelative(parts[1], true) });
    } else {
      const key = names.get(flag);
      requireInput(!options[key], "INVALID_ARGUMENT", `Duplicate ${flag}.`);
      options[key] = value;
    }
  }
  if (!options.help) requireInput(options.reference && options.runtime, "INVALID_ARGUMENT", "Both --reference and --runtime are required. Use --help for usage.");
  return options;
}

// Resolve output before hashing, and use exclusive creation after checking.
// Existing files (including hard links), symlinks and input descendants fail closed.
async function outputTarget(output, protectedPaths) {
  if (!output) return null;
  const requested = path.resolve(output);
  // Reject ADS/device/trailing-dot aliases and resolve the parent before overlap
  // checks (also covers Windows short-name aliases without following junctions).
  const basename = safeRelative(path.basename(requested));
  const parent = await checkedPath(path.dirname(requested), "directory");
  const absolute = path.join(parent.path, basename);
  for (const input of protectedPaths) requireInput(!overlap(input, absolute), "OUTPUT_OVERLAP", "Output must be outside every input tree and metadata file.", absolute);
  const existing = await checkedPath(absolute, "file", true);
  requireInput(!existing, "OUTPUT_EXISTS", "Output must be a new file; existing files are never overwritten.", absolute);
  return absolute;
}

export async function checkFidelity(options) {
  const reference = (await checkedPath(options.reference, "directory")).path;
  const runtime = (await checkedPath(options.runtime, "directory")).path;
  requireInput(!overlap(reference, runtime), "INPUT_OVERLAP", "Reference and runtime roots must be disjoint.");
  const isOriginal = path.basename(reference).toLowerCase() === "original";
  const manifest = isOriginal ? await jsonMetadata(path.join(reference, "../manifest.json"), true) : null;
  const adjacentProvenance = isOriginal ? await jsonMetadata(path.join(reference, "../provenance.json"), true) : null;
  const provenance = options.provenance ? await jsonMetadata(options.provenance) : adjacentProvenance;
  const evidence = buildEvidence(manifest, provenance);
  // canonical.mjs preserves the snapshot manifest's lunar-ui-recovery tool name.
  // Adjacent provenance, unlike an explicitly supplied cross-reference, marks
  // the canonical reconstruction. Do not infer variant identity from tool alone.
  const canonical = Boolean(adjacentProvenance || manifest?.data.tool?.name === "lunar-ui-canonical-recovery");
  const localSnapshot = !canonical && manifest?.data.tool?.name === "lunar-ui-recovery";
  requireInput(!canonical || provenance, "MISSING_PROVENANCE", "Canonical reference requires its provenance.json.");
  requireInput(!canonical || manifest, "MISSING_MANIFEST", "Canonical reference requires its manifest.json.");
  const metadata = [...new Map([manifest, adjacentProvenance, provenance].filter(Boolean).map((entry) => [entry.path, entry])).values()];
  const protectedPaths = [reference, runtime, ...metadata.map((entry) => entry.path)];
  const output = await outputTarget(options.output, protectedPaths);
  const requestedMaps = options.maps?.length ? options.maps : [{ reference: ".", runtime: "." }];
  const mappings = [];
  for (let i = 0; i < requestedMaps.length; i++) {
    const mapping = requestedMaps[i];
    const refSubroot = safeRelative(mapping.reference, true);
    const runSubroot = safeRelative(mapping.runtime, true);
    const refPath = (await checkedPath(path.join(reference, refSubroot), "directory")).path;
    const runPath = (await checkedPath(path.join(runtime, runSubroot), "directory")).path;
    for (const prior of mappings) requireInput(!overlap(refPath, prior.refPath) && !overlap(runPath, prior.runPath), "MAP_OVERLAP", "Mappings must be disjoint on each side.");
    mappings.push({ id: i, reference: refSubroot, runtime: runSubroot, refPath, runPath });
  }
  const referenceIntegrity = [];
  const results = [];
  const summary = { referenceFiles: 0, runtimeFiles: 0, matched: 0, changed: 0, missing: 0, extra: 0 };
  for (const mapping of mappings) {
    const refFiles = await inventory(mapping.refPath);
    const runFiles = await inventory(mapping.runPath);
    requireInput(refFiles.size > 0, "EMPTY_REFERENCE", "Selected reference directory has no files.", mapping.refPath);
    const refName = (name) => mapping.reference === "." ? name : `${mapping.reference}/${name}`;
    const runName = (name) => mapping.runtime === "." ? name : `${mapping.runtime}/${name}`;
    if (evidence.expected) {
      for (const [name, value] of refFiles) if (!equal(value, evidence.expected.get(refName(name)))) referenceIntegrity.push({ path: refName(name), reason: "actual-reference-disagrees-with-manifest", actual: value, expected: evidence.expected.get(refName(name)) ?? null });
      for (const [name, value] of evidence.expected) {
        const prefix = mapping.reference === "." ? "" : `${mapping.reference}/`;
        if (name.startsWith(prefix) && !refFiles.has(name.slice(prefix.length))) referenceIntegrity.push({ path: name, reason: "manifest-file-missing-from-reference", expected: value });
      }
    }
    for (const [name, value] of refFiles) {
      const logical = refName(name);
      const expected = canonical ? evidence.archive.get(logical) ?? evidence.indexed.get(logical) ?? evidence.shared.get(logical) : null;
      if (expected && !equal(value, expected)) referenceIntegrity.push({ path: logical, reason: "actual-canonical-reference-disagrees-with-provenance", actual: value, expected });
    }
    const files = [];
    const counts = { matched: 0, changed: 0, missing: 0, extra: 0 };
    for (const name of [...new Set([...refFiles.keys(), ...runFiles.keys()])].sort()) {
      const ref = refFiles.get(name);
      const run = runFiles.get(name);
      const status = !ref ? "extra" : !run ? "missing" : equal(ref, run) ? "matched" : "changed";
      counts[status]++;
      files.push({ path: name, referencePath: ref ? refName(name) : null, runtimePath: run ? runName(name) : null, status,
        reference: ref ? { ...ref, variant: variant(refName(name), ref, evidence, localSnapshot) } : null,
        runtime: run ? { ...run, variant: variant(refName(name), run, evidence, localSnapshot) } : null });
    }
    summary.referenceFiles += refFiles.size;
    summary.runtimeFiles += runFiles.size;
    for (const key of Object.keys(counts)) summary[key] += counts[key];
    results.push({ id: mapping.id, referenceSubroot: mapping.reference, runtimeSubroot: mapping.runtime, counts, files });
  }
  const invalid = referenceIntegrity.length > 0;
  const different = summary.changed + summary.missing + summary.extra > 0;
  const report = {
    schemaVersion: 1, tool: "lunar-ui-fidelity-check", algorithm: "sha256", status: invalid ? "invalid" : different ? "different" : "match",
    exitCode: invalid ? 2 : different ? 1 : 0,
    reference: { root: reference, kind: canonical ? "canonical-reconstruction" : localSnapshot ? "local-snapshot" : "explicit-unclassified-tree", bundleId: provenance?.data.bundleId ?? manifest?.data.bundle?.id ?? null },
    runtime: { root: runtime },
    coverage: { mode: options.maps?.length ? "explicit-subroots-only" : "whole-tree", emptyDirectoriesCompared: false, unmappedPathsCompared: !options.maps?.length },
    metadata: metadata.map(({ path: location, sha256 }) => ({ path: location, sha256 })),
    summary, referenceIntegrity, mappings: results,
    limits: ["Hash equality establishes byte equality only for the selected paths at read time; it does not prove visual or behavioral equivalence.",
      "Canonical ZIP originals and known local snapshot variants remain distinct; any byte difference fails, but is not necessarily a defect.",
      "Provenance is supplied local evidence, not vendor signature validation. Shared graphics have no independently confirmed vendor origin/version.",
      "This does not test Java/native bridge behavior, payloads, routes, rendering, input, lifecycle, or network behavior."]
  };
  return { report, output };
}

export async function main(args = process.argv.slice(2)) {
  let report;
  try {
    const options = parseArguments(args);
    if (options.help) { process.stdout.write(HELP); return 0; }
    const checked = await checkFidelity(options);
    report = checked.report;
    if (checked.output) {
      // Recheck parents immediately before creation. Never truncate an alias.
      await outputTarget(checked.output, [report.reference.root, report.runtime.root, ...report.metadata.map((entry) => entry.path)]);
      const handle = await open(checked.output, "wx");
      try { await handle.writeFile(`${JSON.stringify(report, null, 2)}\n`, "utf8"); }
      finally { await handle.close(); }
    }
  } catch (error) {
    report = { schemaVersion: 1, tool: "lunar-ui-fidelity-check", status: "invalid", exitCode: 2,
      errors: [{ code: error.code ?? "CHECK_FAILED", message: error.message, ...(error.path ? { path: error.path } : {}) }] };
  }
  process.stdout.write(`${JSON.stringify(report, null, 2)}\n`);
  return report.exitCode;
}

if (process.argv[1] && path.resolve(process.argv[1]) === fileURLToPath(import.meta.url)) process.exitCode = await main();
