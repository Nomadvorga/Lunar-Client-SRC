import assert from "node:assert/strict";
import { mkdtemp, mkdir, writeFile, readFile, rm } from "node:fs/promises";
import path from "node:path";
import http from "node:http";
import vm from "node:vm";
import test from "node:test";
import { once } from "node:events";
import { recoverBundle, WORKSPACE_ROOT } from "../scripts/lib/recovery.mjs";
import { createPreview } from "../scripts/lib/preview-server.mjs";

async function start(t) {
  const root = await mkdtemp(path.join(WORKSPACE_ROOT, ".recovery-test-preview-"));
  const input = path.join(root, "input");
  const output = path.join(root, "output");
  await mkdir(path.join(input, "static"), { recursive: true });
  await mkdir(path.join(input, "assets"));
  const html = '<!doctype html><html><head></head><body><div id="root"></div></body></html>';
  await writeFile(path.join(input, "index.html"), html);
  await writeFile(path.join(input, "static/index.js"), "const untouched = true;");
  await writeFile(path.join(input, "assets/index.css"), "body{margin:0}");
  await recoverBundle({ input, output });
  const server = await createPreview(output);
  server.listen(0, "127.0.0.1");
  await once(server, "listening");
  t.after(async () => {
    server.closeAllConnections();
    await new Promise(resolve => server.close(resolve));
    await rm(root, { recursive: true, force: true });
  });
  return { server, input, output, html, url: `http://127.0.0.1:${server.address().port}` };
}

test("preview injects adapter only in response and serves byte-exact JS/CSS", async t => {
  const s = await start(t);
  const response = await fetch(s.url);
  assert.equal(response.status, 200);
  assert.match(await response.text(), /<head><script src="\/__recovery\/bridge.js"><\/script>/);
  assert.equal(await readFile(path.join(s.output, "original/index.html"), "utf8"), s.html);
  const js = await fetch(`${s.url}/static/index.js`);
  assert.equal(await js.text(), "const untouched = true;");
  assert.match(js.headers.get("content-type"), /javascript/);
  const css = await fetch(`${s.url}/assets/index.css`);
  assert.equal(await css.text(), "body{margin:0}");
});

test("preview blocks remote network by policy and rejects writes, foreign hosts and unlisted paths", async t => {
  const s = await start(t);
  const response = await fetch(s.url);
  assert.match(response.headers.get("content-security-policy"), /connect-src 'self'/);
  assert.match(response.headers.get("content-security-policy"), /form-action 'none'/);
  assert.match(response.headers.get("content-security-policy"), /worker-src 'none'/);
  assert.equal((await fetch(s.url, { method: "POST", body: "no" })).status, 405);
  for (const name of ["package.json", "../package.json", "%2e%2e%2fpackage.json", "static/absent.js"]) {
    assert.equal((await fetch(`${s.url}/${name}`)).status, 404);
  }
  const hostStatus = await new Promise((resolve, reject) => {
    const req = http.get(s.url, { headers: { Host: "attacker.example" } }, res => {
      res.resume(); resolve(res.statusCode);
    });
    req.on("error", reject);
  });
  assert.equal(hostStatus, 403);
});

test("preview refuses to serve a modified asset and exposes synthetic-mode provenance", async t => {
  const s = await start(t);
  await writeFile(path.join(s.output, "original/static/index.js"), "tampered");
  assert.equal((await fetch(`${s.url}/static/index.js`)).status, 500);
  const info = await (await fetch(`${s.url}/__recovery/info.json`)).json();
  assert.equal(info.fixtureMode, "synthetic-offline");
  assert.equal(info.files, 3);
  assert.equal(JSON.stringify(info).includes(WORKSPACE_ROOT), false);
});

test("offline adapter routes events, returns JSON payloads and never performs account/native actions", async () => {
  const fixtures = JSON.parse(await readFile(new URL("../preview/fixtures.json", import.meta.url), "utf8"));
  const source = (await readFile(new URL("../preview/bridge.js", import.meta.url), "utf8"))
    .replace("/*__FIXTURES__*/{}", JSON.stringify(fixtures));
  const window = { addEventListener() {} };
  const document = { createElement: () => new EventTarget(), addEventListener() {} };
  vm.runInNewContext(source, { window, document, structuredClone, CustomEvent, URL,
    location: { origin: "http://127.0.0.1" } });
  assert.equal(window.lunarReady, true);
  const buttons = JSON.parse(await window.lunar.requestPayload("homeButtons", ""));
  assert.equal(buttons.buttons[0].id, "gui.components.singleplayer");
  assert.equal(await window.lunar.requestPayload("unknownProvider", ""), null);
  assert.ok(window.__recovery.missingPayloads.has("unknownProvider"));
  let route;
  const callback = event => { route = event.detail.route; };
  window.lunar.subscribe("route", callback);
  window.__recovery.navigate("/language");
  assert.equal(route, "/language");
  window.lunar.unsubscribe("route", callback);
  window.__recovery.navigate("/home");
  assert.equal(route, "/language");
  assert.throws(() => window.__recovery.navigate("https://example.com"));
  assert.equal(await window.lunarInternalInvoke("accounts", "addAccount"), "");
  assert.ok(window.__recovery.unsupported.has("accounts.addAccount"));
  assert.equal(window.open("https://example.com"), null);
  await window.lunar.copyToClipboard("preview-local");
  assert.equal(await window.lunar.getClipboardString(), "preview-local");
});
