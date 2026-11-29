#!/usr/bin/env node
import { analyzeBundle } from "./lib/analysis.mjs";

const usage = "Usage: node scripts/analyze.mjs --bundle <recovered-bundle-dir>";

function parseArguments(args) {
  if (args.length === 1 && ["--help", "-h"].includes(args[0])) return null;
  if (args.length !== 2 || args[0] !== "--bundle" || !args[1] || args[1].startsWith("--")) throw new Error(usage);
  return { bundle: args[1] };
}

try {
  const options = parseArguments(process.argv.slice(2));
  if (options === null) console.log(usage);
  else {
    const index = await analyzeBundle(options);
    console.log(`Analyzed ${index.topLevelDeclarations.length} top-level bindings, ${index.routes.length} routes and ${index.bridge.nativeMethods.length} native method call sites. Wrote analysis/index.json and ${index.extracts.length} nonstandalone component extracts.`);
  }
} catch (error) {
  console.error(`Analysis failed: ${error.message}`);
  process.exitCode = 1;
}
