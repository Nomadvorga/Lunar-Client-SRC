// Development-only host probe; serves the ORIGINAL canonical bundle and talks to the real Java bridge.
// Usage: node browser-harness.cjs <canonical original directory> <java executable> <Java test classpath> [port]
// No fixture provider and no preview adapter. The recording Host is deliberately test-only.
const http = require("node:http");
const fs = require("node:fs");
const path = require("node:path");
const readline = require("node:readline");
const { spawn } = require("node:child_process");
const [bundle, java, classpath, port = "18764"] = process.argv.slice(2);
if (!bundle || !java || !classpath) throw new Error("Expected original bundle directory, Java executable and test classpath");
const root = path.resolve(bundle);
const bridgeScript = path.resolve(__dirname, "../../../../../main/resources/assets/renderhud/web/bridge.js");
const child = spawn(java, ["-cp", classpath, "dev.renderhud.menu.MenuBridgeHarness"], { stdio: ["pipe", "pipe", "inherit"] });
const replies = [];
readline.createInterface({ input: child.stdout }).on("line", line => replies.shift()?.(JSON.parse(line)));
const ask = message => new Promise(resolve => { replies.push(resolve); child.stdin.write(JSON.stringify(message) + "\n"); });
const poll = `setInterval(async()=>{if(window.__polling||!window.renderhudBridge)return;window.__polling=true;try{for(const cmd of JSON.parse(window.renderhudBridge.drain())){const r=await fetch('/__command',{method:'POST',body:JSON.stringify(cmd)}).then(r=>r.json());window.renderhudBridge.respond(r.response);window.renderhudBridge.acceptEvents(r.events)}}finally{window.__polling=false}},16);`;
http.createServer(async (req, res) => {
  try {
    if (req.url === "/__inspect") { res.setHeader("content-type", "application/json"); res.end(JSON.stringify(await ask({ inspect: true }))); return; }
    if (req.url === "/__command" && req.method === "POST") {
      let body = ""; for await (const chunk of req) body += chunk;
      res.setHeader("content-type", "application/json"); res.end(JSON.stringify(await ask(JSON.parse(body)))); return;
    }
    const pathname = decodeURIComponent(new URL(req.url, "http://localhost").pathname);
    const file = path.resolve(root, "." + (pathname === "/" ? "/index.html" : pathname));
    if (!file.startsWith(root + path.sep)) { res.writeHead(403).end(); return; }
    let data = fs.readFileSync(file);
    const ext = path.extname(file);
    res.setHeader("content-type", ({ ".html": "text/html", ".js": "text/javascript", ".css": "text/css", ".svg": "image/svg+xml", ".png": "image/png", ".woff2": "font/woff2" })[ext] || "application/octet-stream");
    if (ext === ".html") {
      const bootstrap = JSON.stringify(await ask({ bootstrap: true })).replace(/</g, "\\u003c");
      data = data.toString().replace("<head>", `<head><script>window.renderhudBridgeBootstrap=${bootstrap};${fs.readFileSync(bridgeScript, "utf8")};${poll}</script>`);
    }
    res.end(data);
  } catch (error) { res.writeHead(404).end(String(error)); }
}).listen(Number(port), "127.0.0.1", () => console.log(`Original UI / Java MenuBridge probe at http://127.0.0.1:${port}`));
process.on("exit", () => child.kill());
