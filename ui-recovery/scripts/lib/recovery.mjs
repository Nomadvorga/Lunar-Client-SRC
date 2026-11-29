import { createHash, randomUUID } from "node:crypto";
import { constants, createReadStream } from "node:fs";
import { lstat, mkdir, open, readdir, realpath, rename, rm, writeFile } from "node:fs/promises";
import path from "node:path";
import { fileURLToPath } from "node:url";
import { TextDecoder } from "node:util";
import * as prettier from "prettier";
import {
  isInside,
  isPortableRelativePath,
  isPrivateName,
  LIMITS,
  PACKAGED_EXTENSIONS,
} from "./policy.mjs";
import { findSourceMapReferences } from "./source-maps.mjs";

export const WORKSPACE_ROOT = fileURLToPath(new URL("../../", import.meta.url));
const REQUIRED_FILES = ["index.html", "static/index.js", "assets/index.css"];
const FORMAT_OPTIONS = Object.freeze({
  printWidth: 100,
  tabWidth: 2,
  useTabs: false,
  semi: true,
  singleQuote: false,
  trailingComma: "all",
  endOfLine: "lf",
  embeddedLanguageFormatting: "off",
});
const hash = (bytes) => createHash("sha256").update(bytes).digest("hex");
const compare = (left, right) => (left < right ? -1 : left > right ? 1 : 0);

async function statIfPresent(location) {
  try {
    return await lstat(location);
  } catch (error) {
    if (error.code === "ENOENT") return null;
    throw error;
  }
}

// Reject links in ancestors as well as leaves. realpath alone would hide links.
async function assertNoLinks(location) {
  const absolute = path.resolve(location);
  const root = path.parse(absolute).root;
  let current = root;
  for (const segment of absolute.slice(root.length).split(path.sep).filter(Boolean)) {
    current = path.join(current, segment);
    const stat = await statIfPresent(current);
    if (stat?.isSymbolicLink()) throw new Error("Symbolic links/junctions are not allowed.");
    if (!stat) break;
  }
}

async function validateLocations(input, output) {
  if (typeof input !== "string" || !input || typeof output !== "string" || !output) {
    throw new Error("Both input and output directories are required.");
  }
  const source = path.resolve(input);
  const destination = path.resolve(output);
  if (isInside(source, destination, true) || isInside(destination, source, true)) {
    throw new Error("Input and output directories must not contain one another.");
  }
  if (!isInside(WORKSPACE_ROOT, destination)) {
    throw new Error("Output must be a new directory inside the ui-recovery workspace.");
  }
  const outputRelative = path.relative(WORKSPACE_ROOT, destination).split(path.sep).join("/");
  if (!isPortableRelativePath(outputRelative)) throw new Error("Output path is not portable.");
  await assertNoLinks(source);
  await assertNoLinks(destination);
  const sourceStat = await statIfPresent(source);
  if (!sourceStat?.isDirectory()) throw new Error("Input must be an existing bundle directory.");
  if (await statIfPresent(destination))
    throw new Error("Output already exists; choose a new directory.");
  const canonicalSource = await realpath(source);
  const canonicalWorkspace = await realpath(WORKSPACE_ROOT);
  if (isInside(canonicalSource, canonicalWorkspace, true)) {
    throw new Error("Input cannot contain the recovery workspace.");
  }
  return { source: canonicalSource, destination };
}

async function inventory(source) {
  const files = [];
  const excluded = [];
  const seen = new Set();
  let entries = 0;
  let totalBytes = 0;

  async function visit(directory, prefix = "", depth = 0) {
    if (depth > LIMITS.maxDepth) throw new Error("Bundle exceeds the directory depth limit.");
    const names = (await readdir(directory)).sort(compare);
    for (const name of names) {
      if (++entries > LIMITS.maxEntries) throw new Error("Bundle exceeds the entry limit.");
      const relative = prefix ? `${prefix}/${name}` : name;
      if (!isPortableRelativePath(relative))
        throw new Error("Bundle contains a non-portable path.");
      const folded = relative.toLowerCase();
      if (seen.has(folded)) throw new Error("Bundle contains case-colliding paths.");
      seen.add(folded);
      const absolute = path.join(directory, name);
      const stat = await lstat(absolute, { bigint: true });
      if (stat.isSymbolicLink()) throw new Error("Bundle contains a symbolic link/junction.");
      if (!stat.isDirectory() && !stat.isFile())
        throw new Error("Bundle contains a non-regular entry.");
      if (isPrivateName(relative, stat.isDirectory())) {
        excluded.push({
          path: relative,
          reason: stat.isDirectory() ? "private-directory" : "private-name",
        });
      } else if (stat.isDirectory()) {
        await visit(absolute, relative, depth + 1);
      } else if (
        relative !== ".sha1" &&
        !PACKAGED_EXTENSIONS.includes(path.posix.extname(name).toLowerCase())
      ) {
        excluded.push({ path: relative, reason: "unsupported-extension" });
      } else {
        const bytes = Number(stat.size);
        if (bytes > LIMITS.maxFileBytes)
          throw new Error(`File exceeds the byte limit: ${relative}`);
        totalBytes += bytes;
        if (totalBytes > LIMITS.maxTotalBytes)
          throw new Error("Bundle exceeds the total byte limit.");
        files.push({ path: relative, bytes, stat });
      }
    }
  }

  await visit(source);
  files.sort((a, b) => compare(a.path, b.path));
  excluded.sort((a, b) => compare(a.path, b.path));
  for (const required of REQUIRED_FILES) {
    if (!files.some((file) => file.path === required && file.bytes > 0)) {
      throw new Error(`Missing or empty required packaged asset: ${required}`);
    }
  }
  return { files, excluded };
}

function unchanged(before, after) {
  return ["dev", "ino", "size", "mtimeNs", "ctimeNs"].every((key) => before[key] === after[key]);
}

async function readStableFile(source, file) {
  const absolute = path.join(source, ...file.path.split("/"));
  await assertNoLinks(absolute);
  const handle = await open(absolute, constants.O_RDONLY | (constants.O_NOFOLLOW ?? 0));
  try {
    const before = await handle.stat({ bigint: true });
    if (!before.isFile() || before.nlink > 1n || !unchanged(file.stat, before)) {
      throw new Error(`Packaged file changed or is hard-linked: ${file.path}`);
    }
    // Read only the inventoried size, plus one byte to detect growth; never read
    // an unbounded stream from a source that is being changed concurrently.
    const bytes = Buffer.alloc(file.bytes);
    let offset = 0;
    while (offset < bytes.length) {
      const read = await handle.read(bytes, offset, bytes.length - offset, offset);
      if (read.bytesRead === 0) throw new Error(`Packaged file changed: ${file.path}`);
      offset += read.bytesRead;
    }
    const extra = await handle.read(Buffer.alloc(1), 0, 1, offset);
    if (extra.bytesRead || !unchanged(before, await handle.stat({ bigint: true }))) {
      throw new Error(`Packaged file changed: ${file.path}`);
    }
    return bytes;
  } finally {
    await handle.close();
  }
}

async function storedDigest(location) {
  const digest = createHash("sha256");
  let bytes = 0;
  for await (const chunk of createReadStream(location)) {
    digest.update(chunk);
    bytes += chunk.length;
  }
  return { bytes, sha256: digest.digest("hex") };
}

async function writeArtifact(stage, relative, bytes) {
  const destination = path.join(stage, ...relative.split("/"));
  await mkdir(path.dirname(destination), { recursive: true });
  await writeFile(destination, bytes, { flag: "wx" });
  const stored = await storedDigest(destination);
  if (stored.bytes !== bytes.length || stored.sha256 !== hash(bytes)) {
    throw new Error(`Written artifact failed hash verification: ${relative}`);
  }
  return { path: relative, ...stored };
}

function parserFor(relative) {
  const extension = path.posix.extname(relative).toLowerCase();
  if ([".js", ".mjs", ".cjs"].includes(extension)) return "babel";
  return extension === ".css" ? "css" : null;
}

async function recoverFile(source, stage, file, includedPaths) {
  const parser = parserFor(file.path);
  if (parser && file.bytes > LIMITS.maxFormattingBytes) {
    throw new Error(`File exceeds the formatting byte limit: ${file.path}`);
  }
  if (file.path === ".sha1" && file.bytes > 128)
    throw new Error("Invalid .sha1 bundle identifier.");
  const bytes = await readStableFile(source, file);
  const record = {
    path: file.path,
    bytes: bytes.length,
    sha256: hash(bytes),
    original: await writeArtifact(stage, `original/${file.path}`, bytes),
    readable: null,
    sourceMaps: [],
  };
  let bundleId;
  if (file.path === ".sha1") {
    bundleId = bytes.toString("utf8").trim();
    if (!/^[a-f\d]{40}$/iu.test(bundleId)) throw new Error("Invalid .sha1 bundle identifier.");
    bundleId = bundleId.toLowerCase();
  }
  if (parser) {
    let text;
    try {
      text = new TextDecoder("utf-8", { fatal: true, ignoreBOM: true }).decode(bytes);
    } catch {
      throw new Error(`Packaged text is not valid UTF-8: ${file.path}`);
    }
    let formatted;
    try {
      // No config discovery, plugins, source evaluation, network, or replacement
      // of identifiers. This is a new, explicitly derivative formatting copy.
      formatted = await prettier.format(text, { ...FORMAT_OPTIONS, parser });
    } catch {
      throw new Error(`Unable to format packaged asset: ${file.path} (${parser} parser error).`);
    }
    record.readable = {
      ...(await writeArtifact(stage, `readable/${file.path}`, Buffer.from(formatted))),
      parser,
    };
    record.sourceMaps = findSourceMapReferences(text, file.path, includedPaths);
  }
  return { record, bundleId };
}

export async function recoverBundle({ input, output }) {
  const { source, destination } = await validateLocations(input, output);
  const { files, excluded } = await inventory(source);
  const includedPaths = new Set(files.map((file) => file.path));
  const parent = path.dirname(destination);
  await mkdir(parent, { recursive: true });
  await assertNoLinks(parent);
  if (!isInside(await realpath(WORKSPACE_ROOT), await realpath(parent), true)) {
    throw new Error("Output parent escapes the recovery workspace.");
  }
  const stage = path.join(parent, `.recovery-stage-${randomUUID()}`);
  await mkdir(stage);
  let ownsDestination = false;
  try {
    await mkdir(path.join(stage, "original"));
    await mkdir(path.join(stage, "readable"));
    const records = [];
    let identifier;
    for (const file of files) {
      const result = await recoverFile(source, stage, file, includedPaths);
      records.push(result.record);
      if (result.bundleId) identifier = result.bundleId;
    }
    // Detect additions, removals, symlinks, or metadata changes during the run.
    await assertNoLinks(source);
    const finalInventory = await inventory(source);
    if (
      files.length !== finalInventory.files.length ||
      files.some(
        (file, index) =>
          file.path !== finalInventory.files[index].path ||
          !unchanged(file.stat, finalInventory.files[index].stat),
      ) ||
      JSON.stringify(excluded) !== JSON.stringify(finalInventory.excluded)
    ) {
      throw new Error("Bundle changed during recovery; no output published.");
    }
    const manifest = {
      schemaVersion: 1,
      tool: { name: "lunar-ui-recovery", version: "1.0.0" },
      bundle: {
        id: identifier ?? path.basename(source),
        idSource: identifier ? ".sha1" : "directory-name",
      },
      fidelity: {
        original: "Byte-exact packaged files, verified by SHA-256 after writing.",
        readable: "Prettier formatting only; not original source, symbols, or component names.",
      },
      formatter: { name: "prettier", version: prettier.version, options: FORMAT_OPTIONS },
      policy: { packagedExtensions: PACKAGED_EXTENSIONS, limits: LIMITS },
      sourceMapEvidence: {
        method: "textual-sourceMappingURL-directive-candidates",
        offsetUnit: "utf16-code-unit",
        fetched: false,
        limitations:
          "Not AST-validated. Inline, external, absolute, and unsafe references are hashed, not reproduced. No sources or symbols are reconstructed.",
      },
      files: records,
      excluded,
    };
    await writeFile(path.join(stage, "manifest.json"), `${JSON.stringify(manifest, null, 2)}\n`, {
      flag: "wx",
    });
    // Reserve exclusively: an existing output is never overwritten. Publish the
    // manifest last, so consumers can treat its presence as the completion marker.
    await assertNoLinks(parent);
    await mkdir(destination);
    ownsDestination = true;
    for (const name of ["original", "readable", "manifest.json"]) {
      await rename(path.join(stage, name), path.join(destination, name));
    }
    return manifest;
  } catch (error) {
    if (ownsDestination) await rm(destination, { recursive: true, force: true });
    throw error;
  } finally {
    await rm(stage, { recursive: true, force: true });
  }
}
