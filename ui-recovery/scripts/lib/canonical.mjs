import { createHash } from "node:crypto";
import { constants } from "node:fs";
import { lstat, mkdir, mkdtemp, open, realpath, rename, rm, writeFile } from "node:fs/promises";
import path from "node:path";
import { TextDecoder } from "node:util";
import { Inflate, unzipSync } from "fflate";
import { recoverBundle, WORKSPACE_ROOT } from "./recovery.mjs";
import { isInside, isPortableRelativePath, isPrivateName, LIMITS, PACKAGED_EXTENSIONS } from "./policy.mjs";

export const CANONICAL_LIMITS = Object.freeze({
  maxArchiveBytes: 32 * 1024 * 1024,
  maxArchiveEntries: 2,
  maxHtmlBytes: 2 * 1024 * 1024,
  maxJavaScriptBytes: 32 * 1024 * 1024,
  maxExpandedBytes: 34 * 1024 * 1024,
  maxManifestBytes: 32 * 1024 * 1024,
  maxIndexBytes: 64 * 1024,
  indexedAssetCount: 48,
});
const EXPECTED_ENTRIES = ["index.html", "static/index.js"];
const SHA1 = /^[a-f\d]{40}$/u;
const SHA256 = /^[a-f\d]{64}$/u;
const compare = (a, b) => (a < b ? -1 : a > b ? 1 : 0);
const digest = (bytes, algorithm = "sha256") => createHash(algorithm).update(bytes).digest("hex");
const hashes = (bytes) => ({ bytes: bytes.length, sha1: digest(bytes, "sha1"), sha256: digest(bytes) });
const json = (value) => `${JSON.stringify(value, null, 2)}\n`;

async function present(location) {
  try {
    return await lstat(location, { bigint: true });
  } catch (error) {
    if (error.code === "ENOENT") return null;
    throw error;
  }
}

async function noLinks(location) {
  const absolute = path.resolve(location);
  const root = path.parse(absolute).root;
  let current = root;
  for (const part of absolute.slice(root.length).split(path.sep).filter(Boolean)) {
    current = path.join(current, part);
    const stat = await present(current);
    if (stat?.isSymbolicLink()) throw new Error("Symbolic links/junctions are not allowed.");
    if (!stat) break;
  }
}

function unchanged(a, b) {
  return ["dev", "ino", "size", "mtimeNs", "ctimeNs"].every((key) => a[key] === b[key]);
}

// Only explicit public inputs or validated manifest entries reach this function.
// Fixed-size reads plus metadata checks also bound concurrent growth/replacement.
async function readBounded(location, maximum, label) {
  await noLinks(location);
  const stat = await present(location);
  if (!stat?.isFile() || stat.nlink !== 1n) throw new Error(`${label}: expected a regular, unlinked file.`);
  if (stat.size > BigInt(maximum)) throw new Error(`${label}: exceeds the byte limit.`);
  const handle = await open(location, constants.O_RDONLY | (constants.O_NOFOLLOW ?? 0));
  try {
    const before = await handle.stat({ bigint: true });
    if (!unchanged(stat, before) || !before.isFile() || before.nlink !== 1n) {
      throw new Error(`${label}: changed or hard-linked.`);
    }
    const bytes = Buffer.alloc(Number(before.size));
    let offset = 0;
    while (offset < bytes.length) {
      const result = await handle.read(bytes, offset, bytes.length - offset, offset);
      if (!result.bytesRead) throw new Error(`${label}: changed during verification.`);
      offset += result.bytesRead;
    }
    const extra = await handle.read(Buffer.alloc(1), 0, 1, offset);
    const after = await handle.stat({ bigint: true });
    const leaf = await present(location);
    if (extra.bytesRead || !unchanged(before, after) || !leaf || !unchanged(after, leaf)) {
      throw new Error(`${label}: changed during verification.`);
    }
    await noLinks(location);
    return bytes;
  } finally {
    await handle.close();
  }
}

function relativeLocation(value, label) {
  if (typeof value !== "string" || !isPortableRelativePath(value)) {
    throw new Error(`${label} must be a portable workspace-relative path.`);
  }
  const location = path.resolve(WORKSPACE_ROOT, ...value.split("/"));
  if (!isInside(WORKSPACE_ROOT, location)) throw new Error(`${label} escapes the workspace.`);
  return location;
}

function publicPackagedPath(value) {
  if (typeof value !== "string" || !isPortableRelativePath(value)) return false;
  const parts = value.split("/");
  if (parts.length > LIMITS.maxDepth || value.length > 4096) return false;
  for (let i = 1; i <= parts.length; i++) {
    if (isPrivateName(parts.slice(0, i).join("/"), i < parts.length)) return false;
  }
  return value === ".sha1" || PACKAGED_EXTENSIONS.includes(path.posix.extname(value).toLowerCase());
}

function decode(bytes, label) {
  try {
    return new TextDecoder("utf-8", { fatal: true }).decode(bytes);
  } catch {
    throw new Error(`${label}: invalid UTF-8.`);
  }
}

function parseManifest(bytes) {
  let manifest;
  try {
    manifest = JSON.parse(decode(bytes, "Snapshot manifest"));
  } catch {
    throw new Error("Snapshot manifest: invalid JSON/UTF-8.");
  }
  if (manifest?.schemaVersion !== 1 || !SHA1.test(manifest.bundle?.id ?? "") ||
      manifest.bundle.idSource !== ".sha1" || !Array.isArray(manifest.files) ||
      !manifest.files.length || manifest.files.length > LIMITS.maxEntries) {
    throw new Error("Snapshot manifest: invalid schema, file count, or SHA-1 cache marker.");
  }
  const seen = new Set();
  let total = 0;
  for (const file of manifest.files) {
    if (!file || !publicPackagedPath(file.path) || seen.has(file.path.toLowerCase()) ||
        !Number.isSafeInteger(file.bytes) || file.bytes < 0 || file.bytes > LIMITS.maxFileBytes ||
        !SHA256.test(file.sha256 ?? "") || file.original?.path !== `original/${file.path}` ||
        file.original.bytes !== file.bytes || file.original.sha256 !== file.sha256) {
      throw new Error("Snapshot manifest: unsafe/private, duplicate, or invalid original entry.");
    }
    seen.add(file.path.toLowerCase());
    total += file.bytes;
    if (total > LIMITS.maxTotalBytes) throw new Error("Snapshot manifest exceeds the total byte limit.");
  }
  for (const required of [".sha1", ...EXPECTED_ENTRIES, "assets/index.css"]) {
    if (!manifest.files.some((file) => file.path === required && file.bytes > 0)) {
      throw new Error(`Snapshot manifest: missing required entry ${required}.`);
    }
  }
  return { id: manifest.bundle.id, files: [...manifest.files].sort((a, b) => compare(a.path, b.path)) };
}

export function parseAssetIndex(bytes) {
  if (bytes.length > CANONICAL_LIMITS.maxIndexBytes) throw new Error("Asset index exceeds the byte limit.");
  const lines = decode(bytes, "Asset index").replace(/\r\n/gu, "\n").split("\n");
  if (lines.at(-1) === "") lines.pop();
  const seen = new Set();
  const records = lines.map((line, index) => {
    const match = /^(\S+) ([a-f\d]{40}) (0|[1-9]\d*) (0|[1-9]\d*)$/iu.exec(line);
    if (!match) throw new Error(`Asset index: malformed line ${index + 1}.`);
    const [, name, sha1, size, timestamp] = match;
    const relative = `assets/${name}`;
    if (name.includes("/") || !publicPackagedPath(relative) || seen.has(name.toLowerCase())) {
      throw new Error(`Asset index: unsafe/private or duplicate filename on line ${index + 1}.`);
    }
    seen.add(name.toLowerCase());
    const bytes = Number(size);
    if (!Number.isSafeInteger(bytes) || bytes > LIMITS.maxFileBytes || !Number.isSafeInteger(Number(timestamp))) {
      throw new Error(`Asset index: invalid size/timestamp on line ${index + 1}.`);
    }
    // The timestamp is syntax-checked, then deliberately discarded.
    return { path: relative, bytes, sha1: sha1.toLowerCase() };
  });
  if (records.length !== CANONICAL_LIMITS.indexedAssetCount) {
    throw new Error(`Asset index: expected exactly ${CANONICAL_LIMITS.indexedAssetCount} assets; got ${records.length}.`);
  }
  return records.sort((a, b) => compare(a.path, b.path));
}

const crcTable = Uint32Array.from({ length: 256 }, (_, n) => {
  for (let i = 0; i < 8; i++) n = (n >>> 1) ^ ((n & 1) ? 0xedb88320 : 0);
  return n >>> 0;
});
function crc32(bytes) {
  let crc = 0xffffffff;
  for (const byte of bytes) crc = (crc >>> 8) ^ crcTable[(crc ^ byte) & 255];
  return (crc ^ 0xffffffff) >>> 0;
}

// fflate's filter is invoked before allocation/inflation, but its object result
// alone loses duplicate names and external attributes. Audit both ZIP directory
// and local headers first; disallow ambiguous encodings/layouts and ZIP64.
export function verifyArchive(input) {
  const zip = Buffer.from(input.buffer, input.byteOffset, input.byteLength);
  const fail = (reason) => { throw new Error(`ZIP rejected: ${reason}.`); };
  if (zip.length > CANONICAL_LIMITS.maxArchiveBytes) fail("compressed byte limit");
  if (zip.length < 22) fail("missing end directory");
  const range = (offset, length) => {
    if (offset < 0 || length < 0 || offset + length > zip.length) fail("truncated structure");
  };
  let end = zip.length - 22;
  while (end >= Math.max(0, zip.length - 65557) && zip.readUInt32LE(end) !== 0x06054b50) end--;
  if (end < Math.max(0, zip.length - 65557)) fail("missing end directory");
  if (end + 22 + zip.readUInt16LE(end + 20) !== zip.length) fail("trailing or ambiguous data");
  const count = zip.readUInt16LE(end + 10);
  if (zip.readUInt16LE(end + 4) || zip.readUInt16LE(end + 6) || zip.readUInt16LE(end + 8) !== count) fail("multi-disk archive");
  if (count !== CANONICAL_LIMITS.maxArchiveEntries) fail("expected exactly two entries");
  const directorySize = zip.readUInt32LE(end + 12);
  const directory = zip.readUInt32LE(end + 16);
  if (directory + directorySize !== end) fail("invalid directory bounds or ZIP64");
  const checkExtra = (offset, length) => {
    range(offset, length);
    const stop = offset + length;
    while (offset < stop) {
      if (offset + 4 > stop) fail("malformed extra field");
      const id = zip.readUInt16LE(offset);
      const size = zip.readUInt16LE(offset + 2);
      offset += 4 + size;
      if (offset > stop || id === 1 || id === 0x7075) fail("ZIP64, alternate name, or malformed extra field");
    }
  };
  const records = [];
  const seen = new Set();
  let cursor = directory;
  let expanded = 0;
  for (let i = 0; i < count; i++) {
    range(cursor, 46);
    if (zip.readUInt32LE(cursor) !== 0x02014b50) fail("invalid central header");
    const flags = zip.readUInt16LE(cursor + 8);
    const method = zip.readUInt16LE(cursor + 10);
    const crc = zip.readUInt32LE(cursor + 16);
    const compressed = zip.readUInt32LE(cursor + 20);
    const size = zip.readUInt32LE(cursor + 24);
    const nameLength = zip.readUInt16LE(cursor + 28);
    const extraLength = zip.readUInt16LE(cursor + 30);
    const commentLength = zip.readUInt16LE(cursor + 32);
    const attributes = zip.readUInt32LE(cursor + 38);
    const offset = zip.readUInt32LE(cursor + 42);
    range(cursor + 46, nameLength + extraLength + commentLength);
    const nameBytes = zip.subarray(cursor + 46, cursor + 46 + nameLength);
    const name = nameBytes.toString("ascii");
    if (!Buffer.from(name, "ascii").equals(nameBytes) || !EXPECTED_ENTRIES.includes(name)) fail("unsafe or unexpected entry");
    if (seen.has(name)) fail("duplicate entry");
    seen.add(name);
    const type = (attributes >>> 16) & 0xf000;
    if ((type && type !== 0x8000) || (attributes & 0x18)) fail("symlink or non-regular entry");
    if (flags & ~0x080e || ![0, 8].includes(method) || zip.readUInt16LE(cursor + 34)) fail("unsupported flags, method, or disk");
    const maximum = name === "index.html" ? CANONICAL_LIMITS.maxHtmlBytes : CANONICAL_LIMITS.maxJavaScriptBytes;
    expanded += size;
    if (!size || size > maximum || !compressed || compressed > CANONICAL_LIMITS.maxArchiveBytes || expanded > CANONICAL_LIMITS.maxExpandedBytes) fail("expanded/compressed size limit");
    if (method === 0 && size !== compressed) fail("invalid stored size");
    checkExtra(cursor + 46 + nameLength, extraLength);
    records.push({ name, flags, method, crc, compressed, size, offset, nameBytes });
    cursor += 46 + nameLength + extraLength + commentLength;
  }
  if (cursor !== end || EXPECTED_ENTRIES.some((name) => !seen.has(name))) fail("inconsistent directory");
  let localEnd = 0;
  for (const entry of [...records].sort((a, b) => a.offset - b.offset)) {
    const { offset, nameBytes, flags, method, compressed, size, crc } = entry;
    range(offset, 30);
    if (offset !== localEnd || zip.readUInt32LE(offset) !== 0x04034b50) fail("overlapping, hidden, or invalid local entry");
    const nameLength = zip.readUInt16LE(offset + 26);
    const extraLength = zip.readUInt16LE(offset + 28);
    range(offset + 30, nameLength + extraLength + compressed);
    if (zip.readUInt16LE(offset + 6) !== flags || zip.readUInt16LE(offset + 8) !== method ||
        !zip.subarray(offset + 30, offset + 30 + nameLength).equals(nameBytes)) fail("local/central header mismatch");
    for (const [field, expected] of [[14, crc], [18, compressed], [22, size]]) {
      const actual = zip.readUInt32LE(offset + field);
      if (actual !== expected && (!(flags & 8) || actual !== 0)) fail("local/central size or CRC mismatch");
    }
    checkExtra(offset + 30 + nameLength, extraLength);
    entry.dataOffset = offset + 30 + nameLength + extraLength;
    localEnd = entry.dataOffset + compressed;
    if (flags & 8) {
      range(localEnd, 12);
      if (zip.readUInt32LE(localEnd) === 0x08074b50) localEnd += 4;
      range(localEnd, 12);
      if (zip.readUInt32LE(localEnd) !== crc || zip.readUInt32LE(localEnd + 4) !== compressed || zip.readUInt32LE(localEnd + 8) !== size) fail("invalid data descriptor");
      localEnd += 12;
    }
    if (localEnd > directory) fail("entry overlaps directory");
  }
  if (localEnd !== directory) fail("hidden local data");
  let filtered = 0;
  let extracted;
  try {
    extracted = unzipSync(zip, { filter(entry) {
      const record = records.find((item) => item.name === entry.name);
      if (++filtered > 2 || !record || entry.size !== record.compressed || entry.originalSize !== record.size ||
          entry.originalSize > CANONICAL_LIMITS.maxJavaScriptBytes) fail("inflation filter limit");
      if (record.method === 8) {
        // Size fields can lie. Independently count real DEFLATE output before
        // unzipSync uses a fixed advertised-size buffer. Small input pushes
        // bound transient output even for a forged-size compression bomb.
        let actualSize = 0;
        const counter = new Inflate((chunk) => {
          actualSize += chunk.length;
          if (actualSize > record.size) fail("actual expansion exceeds declared size");
        });
        const data = zip.subarray(record.dataOffset, record.dataOffset + record.compressed);
        for (let offset = 0; offset < data.length; offset += 1024) {
          counter.push(data.subarray(offset, offset + 1024), offset + 1024 >= data.length);
        }
        if (actualSize !== record.size) fail("actual expansion differs from declared size");
      }
      return true;
    } });
  } catch (error) {
    if (error.message.startsWith("ZIP rejected:")) throw error;
    fail("decompression failed");
  }
  if (filtered !== 2 || Object.keys(extracted).length !== 2) fail("inconsistent extracted entries");
  return new Map(records.sort((a, b) => compare(a.name, b.name)).map((entry) => {
    const bytes = Buffer.from(extracted[entry.name]);
    if (bytes.length !== entry.size || crc32(bytes) !== entry.crc) fail("expanded size or CRC mismatch");
    return [entry.name, bytes];
  }));
}

function describeJavaScriptDifference(raw, canonical) {
  let start = 0;
  while (start < Math.min(raw.length, canonical.length) && raw[start] === canonical[start]) start++;
  let rawEnd = raw.length;
  let canonicalEnd = canonical.length;
  while (rawEnd > start && canonicalEnd > start && raw[rawEnd - 1] === canonical[canonicalEnd - 1]) {
    rawEnd--;
    canonicalEnd--;
  }
  const result = {
    offsetUnit: "byte",
    commonPrefixBytes: start,
    commonSuffixBytes: raw.length - rawEnd,
    rawChangedRange: { start, endExclusive: rawEnd, bytes: rawEnd - start },
    canonicalChangedRange: { start, endExclusive: canonicalEnd, bytes: canonicalEnd - start },
    byteDelta: canonical.length - raw.length,
    method: "Common prefix/suffix bounding range; bounded literal excerpts, no source execution or semantic inference.",
    excerpts: [],
  };
  // Never serialize a massive minified line. A bounded resynchronization search
  // can show small edits even when several edits have a large bounding range.
  let left = start;
  let right = start;
  for (let n = 0; n < 6 && (left < rawEnd || right < canonicalEnd); n++) {
    let best;
    const anchorLength = 32;
    for (let skip = 0; skip <= 256 && left + skip + anchorLength <= raw.length; skip++) {
      const anchor = raw.subarray(left + skip, left + skip + anchorLength);
      const found = canonical.subarray(right, Math.min(canonical.length, right + 512)).indexOf(anchor);
      if (found !== -1 && (!best || skip + found < best.left + best.right)) best = { left: skip, right: found };
    }
    const rawStop = best ? left + best.left : rawEnd;
    const canonicalStop = best ? right + best.right : canonicalEnd;
    if (rawStop - left > 256 || canonicalStop - right > 256) break;
    const contextStart = Math.max(0, left - 80);
    const canonicalContextStart = Math.max(0, right - 80);
    const rawText = raw.subarray(contextStart, Math.min(raw.length, rawStop + 80)).toString("utf8");
    const canonicalText = canonical.subarray(canonicalContextStart, Math.min(canonical.length, canonicalStop + 80)).toString("utf8");
    const unsafe = /[^\x09\x0a\x0d\x20-\x7e]|[a-z]:[\\/]|\/(?:home|Users)\/|\.lunarclient|[\w.+-]+@[\w.-]+\.[a-z]{2,}|eyJ[a-z\d_-]{20,}|(?:password|secret|access_token|refresh_token)\s*[:=]\s*["'`][^"'`]+["'`]/iu;
    if (unsafe.test(rawText) || unsafe.test(canonicalText)) break;
    result.excerpts.push({
      raw: { start: left, endExclusive: rawStop, contextStart, text: rawText },
      canonical: { start: right, endExclusive: canonicalStop, contextStart: canonicalContextStart, text: canonicalText },
    });
    left = rawStop;
    right = canonicalStop;
    while (left < rawEnd && right < canonicalEnd && raw[left] === canonical[right]) { left++; right++; }
  }
  result.excerptPolicy = "At most six edits, 256 changed bytes plus 80 context bytes per side; omit non-printable/private-looking contexts or larger edits.";
  result.excerptsComplete = left === rawEnd && right === canonicalEnd;
  return result;
}

export async function recoverCanonicalBundle({ snapshot, archive, assetIndex, output }) {
  const source = relativeLocation(snapshot, "Snapshot");
  const destination = relativeLocation(output, "Output");
  if (isInside(source, destination, true) || isInside(destination, source, true) ||
      output === "snapshots" || output.startsWith("snapshots/")) {
    throw new Error("Canonical output must be separate from the preserved snapshots.");
  }
  for (const [value, extension, label] of [[archive, ".zip", "Archive"], [assetIndex, ".txt", "Asset index"]]) {
    if (typeof value !== "string" || path.extname(value).toLowerCase() !== extension ||
        isPrivateName(path.basename(value), false)) throw new Error(`${label} must be an explicit public ${extension} file.`);
  }
  await noLinks(source);
  await noLinks(destination);
  if (await present(destination)) throw new Error("Output already exists; choose a new directory.");
  const manifestBytes = await readBounded(path.join(source, "manifest.json"), CANONICAL_LIMITS.maxManifestBytes, "Snapshot manifest");
  const manifest = parseManifest(manifestBytes);
  const archiveBytes = await readBounded(path.resolve(archive), CANONICAL_LIMITS.maxArchiveBytes, "Archive");
  const archiveHashes = hashes(archiveBytes);
  if (archiveHashes.sha1 !== manifest.id) {
    throw new Error(`Archive SHA-1 mismatch: expected cache marker ${manifest.id}; got ${archiveHashes.sha1}.`);
  }
  const packaged = verifyArchive(archiveBytes);
  const indexBytes = await readBounded(path.resolve(assetIndex), CANONICAL_LIMITS.maxIndexBytes, "Asset index");
  const indexed = parseAssetIndex(indexBytes);
  const indexedByPath = new Map(indexed.map((record) => [record.path, record]));
  for (const asset of indexed) {
    if (!manifest.files.some((file) => file.path === asset.path)) {
      throw new Error(`Indexed asset missing from snapshot manifest: ${asset.path}.`);
    }
  }
  const parent = path.dirname(destination);
  await mkdir(parent, { recursive: true });
  await noLinks(parent);
  if (!isInside(await realpath(WORKSPACE_ROOT), await realpath(parent), true)) throw new Error("Output parent escapes workspace.");
  const stage = await mkdtemp(path.join(parent, ".canonical-stage-"));
  let ownsDestination = false;
  try {
    const temporarySource = path.join(stage, "source");
    await mkdir(temporarySource);
    const verifiedAssets = [];
    const sharedAssets = [];
    const replacements = [];
    for (const file of manifest.files) {
      // original.path is checked for consistency but never used to select input.
      const raw = await readBounded(path.join(source, "original", ...file.path.split("/")), file.bytes, `Snapshot ${file.path}`);
      const rawHashes = hashes(raw);
      if (raw.length !== file.bytes || rawHashes.sha256 !== file.sha256) {
        throw new Error(`Snapshot hash/bytes mismatch: ${file.path}.`);
      }
      if (file.path === ".sha1" && (raw.length > 128 || decode(raw, "Snapshot marker").trim().toLowerCase() !== manifest.id)) {
        throw new Error("Snapshot .sha1 does not match the manifest cache marker.");
      }
      const asset = indexedByPath.get(file.path);
      if (asset) {
        if (rawHashes.bytes !== asset.bytes || rawHashes.sha1 !== asset.sha1) {
          throw new Error(`Indexed asset SHA-1/bytes mismatch: ${file.path}; expected ${asset.sha1}/${asset.bytes}, got ${rawHashes.sha1}/${rawHashes.bytes}.`);
        }
        verifiedAssets.push({ path: file.path, ...rawHashes });
      }
      const replacement = packaged.get(file.path);
      if (replacement) {
        const canonicalHashes = hashes(replacement);
        const record = { path: file.path, changed: !raw.equals(replacement), raw: rawHashes, canonical: canonicalHashes };
        if (record.changed && file.path === "static/index.js") record.difference = describeJavaScriptDifference(raw, replacement);
        replacements.push(record);
      } else if (!asset && file.path !== ".sha1") {
        sharedAssets.push({ path: file.path, bytes: rawHashes.bytes, sha256: rawHashes.sha256 });
      }
      const target = path.join(temporarySource, ...file.path.split("/"));
      await mkdir(path.dirname(target), { recursive: true });
      await writeFile(target, replacement ?? raw, { flag: "wx" });
    }
    if (verifiedAssets.length !== CANONICAL_LIMITS.indexedAssetCount) throw new Error("Incomplete indexed asset verification.");
    const recovered = await recoverBundle({ input: temporarySource, output: path.join(stage, "result") });
    // Assert the recovery API kept every verified byte, including all shared art.
    if (recovered.files.length !== manifest.files.length || recovered.files.some((file, i) => {
      const original = manifest.files[i];
      const replacement = replacements.find((entry) => entry.path === file.path);
      return file.path !== original.path || file.sha256 !== (replacement?.canonical.sha256 ?? original.sha256) ||
        file.bytes !== (replacement?.canonical.bytes ?? original.bytes);
    })) throw new Error("Canonical recovery did not preserve the verified inventory.");
    const provenance = {
      schemaVersion: 1,
      tool: { name: "lunar-ui-canonical-recovery", version: "1.0.0", unzip: "fflate@0.8.2" },
      bundleId: manifest.id,
      authenticity: {
        archive: "ZIP SHA-1 equals the preserved manifest/.sha1 cache marker only; no vendor signature validation or vendor authenticity claim.",
        assetIndex: "Independently hashed supplied cache index; not signed or cryptographically bound to the ZIP. Matches establish byte equality with this index only.",
        rawSnapshot: "Preserved local evidence, not asserted to be official. Never modified; all copied entries checked against its manifest SHA-256 and byte counts.",
      },
      snapshot: { manifest: hashes(manifestBytes), verifiedFileCount: manifest.files.length },
      archive: {
        ...archiveHashes,
        expectedSha1: manifest.id,
        sha1MatchesCacheMarker: true,
        entries: [...packaged].map(([relative, bytes]) => ({ path: relative, ...hashes(bytes) })),
      },
      assetIndex: { ...hashes(indexBytes), verifiedAssetCount: verifiedAssets.length, assets: verifiedAssets },
      sourceReplacements: replacements,
      changedSourceCount: replacements.filter((entry) => entry.changed).length,
      remainingSharedAssets: {
        count: sharedAssets.length,
        provenance: "Unknown/unverified package or version provenance: absent from the ZIP and supplied asset index. Preserved unchanged from the local snapshot, with manifest SHA-256/bytes verified only.",
        assets: sharedAssets,
      },
      limits: CANONICAL_LIMITS,
    };
    await writeFile(path.join(stage, "result", "provenance.json"), json(provenance), { flag: "wx" });
    await noLinks(parent);
    await mkdir(destination); // Exclusive reservation; never overwrite even an empty directory.
    ownsDestination = true;
    for (const name of ["original", "readable", "provenance.json", "manifest.json"]) {
      await rename(path.join(stage, "result", name), path.join(destination, name));
    }
    return { manifest: recovered, provenance };
  } catch (error) {
    if (ownsDestination) await rm(destination, { recursive: true, force: true });
    throw error;
  } finally {
    await rm(stage, { recursive: true, force: true });
  }
}
