/* Offline adapter only. Original application JS/CSS remain byte-identical on disk. */
(() => {
  "use strict";
  const fixtures = /*__FIXTURES__*/{};
  const payloads = structuredClone(fixtures.payloads);
  const events = document.createElement("b");
  const calls = [];
  const missingPayloads = new Set();
  const unsupported = new Set();
  const errors = [];
  const resourceErrors = [];
  const blockedNetwork = [];
  let clipboard = "";
  function accept(name, data) {
    events.dispatchEvent(new CustomEvent(name, { detail: data }));
  }
  function overlay(id, state = true) { accept("overlay", { overlay: id, state, params: {} }); }
  async function invoke(name, ...args) {
    if (calls.length < 2000) calls.push({ name, args });
    if (name === "requestPayload") {
      const [provider, argument = ""] = args;
      const key = argument === "" ? provider : `${provider}-${argument}`;
      if (Object.hasOwn(payloads, key)) return JSON.stringify(payloads[key]);
      missingPayloads.add(key);
      return null;
    }
    if (name === "setActiveOverlay") { overlay(args[0]); return ""; }
    if (name === "hideOverlay") { overlay("", false); return ""; }
    if (name === "copyToClipboard") { clipboard = String(args[0] ?? ""); return ""; }
    if (name === "getClipboardString") return clipboard;
    if (["setActiveRoute", "unregisterPayload", "playClickSound", "setAllowKeybinds", "setPickingColor"].includes(name)) return "";
    // No account operations, filesystem access, navigation, analytics or game actions.
    unsupported.add(args.length && typeof args[0] === "string" ? `${name}.${args[0]}` : name);
    return "";
  }
  window.lunarInternalInvoke = invoke;
  window.lunarInternalAccept = accept;
  window.lunarReady = true;
  window.lunar = new Proxy({
    subscribe(name, callback) { events.addEventListener(name, callback); },
    unsubscribe(name, callback) { events.removeEventListener(name, callback); },
  }, {
    get(target, property) {
      if (Object.hasOwn(target, property)) return target[property];
      if (typeof property !== "string" || property === "then") return undefined;
      return (...args) => invoke(property, ...args);
    },
  });
  window.__recovery = Object.freeze({
    mode: "synthetic-offline",
    calls, missingPayloads, unsupported, errors, resourceErrors, blockedNetwork,
    navigate(route, state = { isMainMenu: true, streaming: false, creative: false }) {
      if (typeof route !== "string" || !/^\/[a-z_\/]*$/.test(route)) throw new Error("Invalid local route");
      accept("route", { route, state });
    },
    overlay,
    payload(name, data) { payloads[name] = structuredClone(data); accept(`data:${name}`, data); },
  });
  window.addEventListener("error", event => {
    const resource = event.target?.src || event.target?.href;
    if (resource) {
      if (resourceErrors.length < 100) resourceErrors.push(resource);
    } else if (errors.length < 100) errors.push(event.message || "Unknown runtime error");
  }, true);
  window.addEventListener("unhandledrejection", event => {
    if (errors.length < 100) errors.push(String(event.reason));
  });
  window.addEventListener("securitypolicyviolation", event => {
    if (blockedNetwork.length < 200) blockedNetwork.push({ directive: event.effectiveDirective, uri: event.blockedURI });
  });
  window.open = () => null;
  document.addEventListener("click", event => {
    const link = event.target.closest?.("a[href]");
    if (link && new URL(link.href, location.href).origin !== location.origin) event.preventDefault();
  }, true);
})();
