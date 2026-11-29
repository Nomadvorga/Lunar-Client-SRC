#!/usr/bin/env node
import { recoverBundle } from "./lib/recovery.mjs";

const usage =
  "Usage: node scripts/recover.mjs --input <bundle-dir> --output <workspace-output-dir>";

function parseArguments(args) {
  if (args.length === 1 && (args[0] === "--help" || args[0] === "-h")) {
    return null;
  }
  const options = {};
  for (let index = 0; index < args.length; index += 2) {
    const flag = args[index];
    const value = args[index + 1];
    if (
      !["--input", "--output"].includes(flag) ||
      !value ||
      value.startsWith("--") ||
      Object.hasOwn(options, flag.slice(2))
    ) {
      throw new Error(usage);
    }
    options[flag.slice(2)] = value;
  }
  if (!options.input || !options.output) throw new Error(usage);
  return options;
}

try {
  const options = parseArguments(process.argv.slice(2));
  if (options === null) {
    console.log(usage);
  } else {
    const manifest = await recoverBundle(options);
    console.log(
      `Recovered ${manifest.files.length} packaged files; excluded ${manifest.excluded.length}. ` +
        "See manifest.json in the selected output directory.",
    );
  }
} catch (error) {
  console.error(`Recovery failed: ${error.message}`);
  process.exitCode = 1;
}
