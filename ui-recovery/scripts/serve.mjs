import { parseArgs } from "node:util";
import { createPreview } from "./lib/preview-server.mjs";

try {
  const { values } = parseArgs({ options: {
    bundle: { type: "string", default: "canonical/d2f97c959d3708b00306de66833674d608744c97" },
    port: { type: "string", default: "4174" },
    help: { type: "boolean", short: "h" },
  } });
  if (values.help) {
    console.log("node scripts/serve.mjs [--bundle canonical/<id>] [--port 4174]");
  } else {
    const port = Number(values.port);
    if (!Number.isInteger(port) || port < 1 || port > 65535) throw new Error("Invalid port");
    const server = await createPreview(values.bundle);
    server.listen(port, "127.0.0.1", () => {
      console.log(`Recovered UI tools: http://127.0.0.1:${port}/__recovery/`);
      console.log("Original rendering + synthetic offline bridge; not a native Minecraft integration.");
    });
    server.on("error", (error) => { console.error(error.message); process.exitCode = 1; });
  }
} catch (error) {
  console.error(error.message);
  process.exitCode = 1;
}
