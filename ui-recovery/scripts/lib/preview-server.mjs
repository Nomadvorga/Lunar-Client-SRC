import http from "node:http";
import { readFile, realpath } from "node:fs/promises";
import path from "node:path";
import { fileURLToPath } from "node:url";
import { createHash } from "node:crypto";
import { isInside, isPortableRelativePath } from "./policy.mjs";

const project = fileURLToPath(new URL("../../", import.meta.url));
const preview = path.join(project, "preview");
const types = {
  ".html": "text/html; charset=utf-8", ".js": "text/javascript; charset=utf-8",
  ".css": "text/css; charset=utf-8", ".json": "application/json; charset=utf-8",
  ".svg": "image/svg+xml", ".png": "image/png", ".webp": "image/webp",
  ".jpg": "image/jpeg", ".jpeg": "image/jpeg", ".gif": "image/gif",
  ".ttf": "font/ttf", ".otf": "font/otf", ".woff": "font/woff", ".woff2": "font/woff2",
  ".ogg": "audio/ogg", ".mp3": "audio/mpeg", ".mp4": "video/mp4", ".webm": "video/webm",
};
const csp = [
  "default-src 'none'", "script-src 'self' 'unsafe-eval'", "style-src 'self' 'unsafe-inline'",
  "connect-src 'self'", "img-src 'self' data: blob:", "font-src 'self' data:",
  "media-src 'self' blob:", "worker-src 'none'", "frame-src 'self'",
  "frame-ancestors 'self'", "form-action 'none'", "base-uri 'none'", "object-src 'none'",
].join("; ");

export async function createPreview(bundleDirectory) {
  const root = await realpath(path.resolve(project, bundleDirectory));
  if (!isInside(project, root)) throw new Error("Bundle must be inside this project");
  const manifest = JSON.parse(await readFile(path.join(root, "manifest.json"), "utf8"));
  const originals = await realpath(path.join(root, "original"));
  if (!isInside(root, originals)) throw new Error("Unsafe original root");
  const files = new Map(manifest.files.map((file) => [file.path, file]));
  for (const needed of ["index.html", "static/index.js", "assets/index.css"]) {
    if (!files.has(needed)) throw new Error(`Missing required resource: ${needed}`);
  }
  const fixtureData = JSON.parse(await readFile(path.join(preview, "fixtures.json"), "utf8"));
  const language = JSON.parse(await readFile(path.join(project, "evidence/lang/lunar/en_US.json"), "utf8"));
  fixtureData.payloads.language = {
    active: "en_US", default: "en_US", forceUnicode: false,
    available: [
      { name: "English", region: "US", code: "en_US", lunarSupported: true },
      { name: "Русский", region: "Россия", code: "ru_RU", lunarSupported: true },
    ], lang: language, defaultLang: language,
  };
  const fixtures = JSON.stringify(fixtureData);
  const bridge = (await readFile(path.join(preview, "bridge.js"), "utf8"))
    .replace("/*__FIXTURES__*/{}", fixtures);
  const toolHtml = await readFile(path.join(preview, "index.html"));
  const toolJs = await readFile(path.join(preview, "tools.js"));

  async function original(name) {
    if (!isPortableRelativePath(name) || !files.has(name)) return null;
    const target = await realpath(path.join(originals, name));
    if (!isInside(originals, target)) throw new Error("Unsafe resource link");
    const data = await readFile(target);
    const expected = files.get(name);
    if (data.length !== expected.bytes || createHash("sha256").update(data).digest("hex") !== expected.sha256) {
      throw new Error(`Resource integrity mismatch: ${name}`);
    }
    return data;
  }
  return http.createServer(async (request, response) => {
    response.setHeader("Content-Security-Policy", csp);
    response.setHeader("Referrer-Policy", "no-referrer");
    response.setHeader("X-Content-Type-Options", "nosniff");
    response.setHeader("Cache-Control", "no-store");
    const host = request.headers.host ?? "";
    if (!/^(?:127\.0\.0\.1|localhost)(?::\d+)?$/.test(host)) {
      response.writeHead(403).end("Loopback hosts only"); return;
    }
    if (!["GET", "HEAD"].includes(request.method)) {
      response.writeHead(405, { Allow: "GET, HEAD" }).end(); return;
    }
    try {
      const url = new URL(request.url, "http://127.0.0.1");
      const name = decodeURIComponent(url.pathname).replace(/^\//, "");
      let content;
      let type;
      if (name === "__recovery/" || name === "__recovery") {
        content = toolHtml; type = types[".html"];
      } else if (name === "__recovery/bridge.js") {
        content = bridge; type = types[".js"];
      } else if (name === "__recovery/tools.js") {
        content = toolJs; type = types[".js"];
      } else if (name === "__recovery/info.json") {
        content = JSON.stringify({ bundle: manifest.bundle, fidelity: manifest.fidelity,
          fixtureMode: "synthetic-offline", files: files.size }); type = types[".json"];
      } else {
        const file = name === "" ? "index.html" : name;
        content = await original(file);
        type = types[path.extname(file)] ?? "application/octet-stream";
        if (file === "index.html" && content) {
          content = content.toString("utf8").replace("<head>",
            '<head><script src="/__recovery/bridge.js"></script>');
        }
      }
      if (content == null) { response.writeHead(404).end("Not a packaged asset"); return; }
      response.writeHead(200, { "Content-Type": type });
      response.end(request.method === "HEAD" ? undefined : content);
    } catch (error) {
      response.writeHead(error instanceof URIError ? 400 : 500).end("Resource unavailable");
    }
  });
}
