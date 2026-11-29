#!/usr/bin/env node
import { recoverCanonicalBundle } from "./lib/canonical.mjs";

const usage = "Usage: node scripts/canonical.mjs --snapshot <relative-snapshot> --archive <public-zip> --asset-index <public-index> --output <relative-output>";
function parseArguments(args) {
  if (args.length === 1 && ["--help", "-h"].includes(args[0])) return null;
  const options = {};
  const flags = { "--snapshot": "snapshot", "--archive": "archive", "--asset-index": "assetIndex", "--output": "output" };
  for (let i = 0; i < args.length; i += 2) {
    const key = flags[args[i]];
    const value = args[i + 1];
    if (!key || !value || value.startsWith("--") || Object.hasOwn(options, key)) throw new Error(usage);
    options[key] = value;
  }
  if (Object.keys(options).length !== 4) throw new Error(usage);
  return options;
}

try {
  const options = parseArguments(process.argv.slice(2));
  if (options === null) {
    console.log(usage);
  } else {
    const { manifest, provenance } = await recoverCanonicalBundle(options);
    console.log(`Canonical recovery: ${manifest.bundle.id}; ${manifest.files.length} files, ${provenance.assetIndex.verifiedAssetCount} indexed assets verified, ${provenance.changedSourceCount} changed ZIP replacements, ${provenance.remainingSharedAssets.count} shared assets with unknown package/version provenance.`);
    console.log(`Archive SHA-1 ${provenance.archive.sha1} matches the cache marker; SHA-256 ${provenance.archive.sha256}. No vendor signature validation.`);
    for (const entry of provenance.sourceReplacements.filter((item) => item.changed)) {
      console.log(`${entry.path}: raw ${entry.raw.bytes} bytes / ${entry.raw.sha256}; canonical ${entry.canonical.bytes} bytes / ${entry.canonical.sha256}. See bounded excerpts in provenance.json.`);
    }
  }
} catch (error) {
  console.error(`Canonical recovery failed: ${error.message}`);
  process.exitCode = 1;
}
