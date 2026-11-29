import { spawnSync } from "node:child_process";
import { writeFile, mkdir } from "node:fs/promises";
import { openSync, closeSync, readFileSync, mkdirSync } from "node:fs";
import { fileURLToPath } from "node:url";
import path from "node:path";
import assert from "node:assert/strict";

const project = fileURLToPath(new URL("../", import.meta.url));
const cli = path.join(project, "node_modules/agent-browser/bin/agent-browser.js");
const session = `lunar-ui-smoke-${process.pid}`;
const target = new URL(process.env.PREVIEW_URL || "http://127.0.0.1:4174/__recovery/");
if (!["127.0.0.1", "localhost"].includes(target.hostname) || target.protocol !== "http:") {
  throw new Error("Smoke target must be a local HTTP preview");
}
const output = path.join(project, "evidence");
await mkdir(output, { recursive: true });
const label = process.env.EVIDENCE_LABEL || "";
if (!/^[a-z0-9-]{0,80}$/.test(label)) throw new Error("Invalid evidence label");
const artifact = name => path.join(output, `${label ? label + "-" : ""}${name}`);
const privateLogs = path.join(project, ".browser", session);
mkdirSync(privateLogs, { recursive: true });
let sequence = 0;
function run(...args) {
  // On Windows the detached native daemon can inherit a CLI pipe. Capture to
  // ignored files instead, so waiting for pipe EOF cannot hang the smoke test.
  const stdoutPath = path.join(privateLogs, `${++sequence}.stdout`);
  const stderrPath = path.join(privateLogs, `${sequence}.stderr`);
  const stdout = openSync(stdoutPath, "w");
  const stderr = openSync(stderrPath, "w");
  let result;
  try {
    result = spawnSync(process.execPath, [cli, "--session", session, "--json", ...args], {
      cwd: project, timeout: 60000, stdio: ["ignore", stdout, stderr],
    });
  } finally {
    closeSync(stdout); closeSync(stderr);
  }
  result.stdout = readFileSync(stdoutPath, "utf8");
  result.stderr = readFileSync(stderrPath, "utf8");
  if (result.error) throw result.error;
  if (result.status !== 0) throw new Error(`Browser ${args[0]} failed: ${result.stdout}\n${result.stderr}`);
  const data = JSON.parse(result.stdout);
  if (!data.success) throw new Error(JSON.stringify(data.error));
  return data.data;
}
const frame = 'document.getElementById("view").contentWindow';
function evaluate(expression) {
  return run("eval", "-b", Buffer.from(expression).toString("base64")).result;
}
function wait(expression) { run("wait", "--fn", expression); }
function text() { return evaluate(`${frame}.document.body.innerText`); }
const checks = [];
try {
  const launch = ["--allowed-domains", "127.0.0.1,localhost"];
  if (process.env.BROWSER_EXECUTABLE) launch.push("--executable-path", process.env.BROWSER_EXECUTABLE);
  run(...launch, "open", target.href);
  run("set", "viewport", "1440", "900");
  wait(`${frame}?.document.body.innerText.includes("Singleplayer")`);
  assert.match(text(), /Singleplayer[\s\S]*Multiplayer[\s\S]*Store/);
  checks.push("Original main menu renders its three evidenced buttons");
  run("screenshot", artifact("main-menu-preview.png"));

  evaluate(`${frame}.__recovery.navigate("/language")`);
  wait(`${frame}.document.body.innerText.includes("Language Selection")`);
  assert.match(text(), /English \(US\)/);
  assert.match(text(), /Русский/);
  checks.push("Original language GUI renders with two synthetic available-language entries");
  run("screenshot", artifact("language-gui-preview.png"));

  evaluate(`${frame}.__recovery.overlay("themeSelector")`);
  wait(`${frame}.document.body.innerText.includes("Select Theme")`);
  assert.match(text(), /Themes \(0\)/);
  checks.push("Original theme selector renders the honest empty fixture state");
  run("screenshot", artifact("theme-gui-preview.png"));
  const state = JSON.parse(evaluate(`JSON.stringify({
    errors:${frame}.__recovery.errors,
    resourceErrors:${frame}.__recovery.resourceErrors,
    missingPayloads:[...${frame}.__recovery.missingPayloads],
    unsupported:[...${frame}.__recovery.unsupported],
    blockedNetwork:${frame}.__recovery.blockedNetwork,
    synthetic:${frame}.__recovery.mode
  })`));
  assert.deepEqual(state.errors, []);
  assert.equal(state.synthetic, "synthetic-offline");
  checks.push("No JavaScript runtime errors in these exercised views");
  const info = await (await fetch(new URL("/__recovery/info.json", target))).json();
  await writeFile(artifact("browser-smoke.json"), JSON.stringify({
    result: "passed", bundle: info.bundle, viewport: { width: 1440, height: 900 }, checks, ...state,
    limits: ["Synthetic data, not native Minecraft", "Not a pixel comparison", "Other routes/actions not validated"],
  }, null, 2) + "\n");
  console.log(`Browser smoke passed: ${checks.length} checks. See ${path.relative(project, artifact("browser-smoke.json"))}.`);
} finally {
  try { run("close"); } catch { console.error("Could not close owned smoke browser session"); }
}
