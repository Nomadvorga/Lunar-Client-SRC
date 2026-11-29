#!/usr/bin/env node
import { extractJavaEvidence } from "./lib/java-evidence.mjs";

const usage = `Usage: node scripts/java-bridge.mjs [--sources <decompiled-root>] [--output <project-relative-directory>]
Defaults (relative to this project, independent of working directory):
  --sources ../decompiled/render-complete/raw
  --output evidence
Reads authorized Java source only; never executes Java or the extracted JS template.`;

function parseArguments(args) {
  if (args.length === 1 && ["--help", "-h"].includes(args[0])) return null;
  const options = {};
  for (let i = 0; i < args.length; i += 2) {
    const key = { "--sources": "sources", "--output": "output" }[args[i]];
    if (!key || Object.hasOwn(options, key) || !args[i + 1] || args[i + 1].startsWith("--")) throw new Error(usage);
    options[key] = args[i + 1];
  }
  return options;
}

try {
  const options = parseArguments(process.argv.slice(2));
  if (options === null) console.log(usage);
  else {
    const evidence = await extractJavaEvidence(options);
    const counts = evidence.counts;
    console.log(`Java bridge: ${counts.sourceFiles} sources, ${counts.callbacks} CallbackJS sites (${counts.callbackNames} names; ${counts.bridgeCallbacks} in bridge registry), ${counts.providers} providers (${counts.providersWithSource} with source), ${counts.routes} routes, ${counts.overlays} overlays, ${counts.homeButtonIds} home button IDs; ${counts.diagnostics} diagnostics.`);
    console.log(`Wrote ${options.output ?? "evidence"}/java-bridge.json, lunar-bootstrap.template.js.txt and java-bridge.md.`);
    console.log(`homeButtons: ${evidence.homeButtons.provider?.source?.file ?? "source unavailable"}`);
  }
} catch (error) {
  console.error(`Java evidence extraction failed: ${error.message}`);
  process.exitCode = 1;
}
