/* Transport adapter for the frozen d2f97c Lunar UI; no original UI assets are modified. */
(function (global) {
  "use strict";
  if (global.renderhudBridge && global.renderhudBridge.protocol === 1) return;
  const boot = global.renderhudBridgeBootstrap || { protocol: 1, payloads: [] };
  if (boot.protocol !== 1) throw new Error("Unsupported Render HUD bridge protocol");
  // The original HTML requests these Roboto faces remotely. Register the bundled equivalents
  // locally for the embedded host; existing DMSans/Panton and component font choices stay intact.
  function registerLocalRoboto() {
    const document = global.document;
    if (!document.head || document.getElementById("renderhud-local-roboto")) return;
    const style = document.createElement("style");
    style.id = "renderhud-local-roboto";
    style.textContent = [[100, "thin"], [300, "light"], [400, "regular"], [500, "medium"], [700, "bold"], [900, "black"]]
      .flatMap(([weight, name]) => [false, true].map(italic => {
        const file = italic ? (name === "regular" ? "italic" : name + "italic") : name;
        return '@font-face{font-family:"Roboto";font-style:' + (italic ? "italic" : "normal")
          + ';font-weight:' + weight + ';font-display:swap;src:url("/fonts/roboto-' + file + '.ttf") format("truetype");}';
      })).join("\n");
    document.head.appendChild(style);
  }
  if (global.document.head) registerLocalRoboto();
  else if (typeof global.document.addEventListener === "function") {
    global.document.addEventListener("DOMContentLoaded", registerLocalRoboto, { once: true });
  }
  // WebOSR binds a real Promise-returning JNI function before evaluating this adapter.
  // Other hosts drain the polling queue. Never replace a usable native binding with a queue.
  const nativeInvoke = typeof global.lunarInternalInvoke === "function"
    && (global.__renderHudWebOsrBridge || boot.transport === "native")
    && boot.transport !== "polling" ? global.lunarInternalInvoke.bind(global) : null;
  const bus = global.document.createElement("b");
  const pending = new Map();
  const rawCache = new Map();
  const cache = new Map();
  const generations = new Map();
  const pushedVersions = new Map();
  const responseIds = new Map();
  const eventKeys = new Map();
  const eventVersions = new Map();
  const listeners = new Map();
  const activePayloads = new Set();
  const scheduledRefreshes = new Set();
  const latest = new Map();
  let adapter = null;
  let queue = [];
  let sequence = 0;
  let requestedKeybinds = true;
  let sentKeybinds;
  const key = (name, argument) => JSON.stringify([name, argument || ""]);
  const clone = value => value === undefined || typeof value === "symbol"
    ? null : JSON.parse(JSON.stringify(value));
  const dataEvent = (name, argument) => "data:" + name + (argument ? "-" + argument : "");
  const payloadValue = (encoded, value) => adapter && typeof adapter.payload === "function"
    ? clone(adapter.payload(...JSON.parse(encoded), clone(value))) : clone(value);
  if (boot.route) latest.set("route", { route: boot.route, state: clone(boot.state || {}) });
  if (boot.overlay) latest.set("overlay", typeof boot.overlay === "string"
    ? { overlay: boot.overlay, state: true, params: {} } : clone(boot.overlay));

  function remember(name, argument) {
    const encoded = key(name, argument), event = dataEvent(name, argument);
    if (!eventKeys.has(event)) eventKeys.set(event, new Set());
    eventKeys.get(event).add(encoded);
    return encoded;
  }
  for (const entry of boot.payloads || []) {
    const encoded = remember(entry.name, entry.argument || "");
    rawCache.set(encoded, clone(entry.payload));
    cache.set(encoded, clone(entry.payload));
  }

  function dispatch(name, detail) {
    eventVersions.set(name, (eventVersions.get(name) || 0) + 1);
    bus.dispatchEvent(new global.CustomEvent(name, { detail: clone(detail) }));
  }

  function accept(name, data) {
    if (name === "option:update" && Array.isArray(data)) {
      const encoded = key("settings", "");
      if (rawCache.has(encoded)) {
        const settings = clone(rawCache.get(encoded));
        const replace = (nodes, option) => {
          for (let index = 0; index < (nodes || []).length; index++) {
            if (nodes[index].id === option.id) { nodes[index] = clone(option); return true; }
            if (replace(nodes[index].children, option)) return true;
          }
          return false;
        };
        let changed = false;
        for (const update of data) {
          if (!update || !update.option) continue;
          const nodes = update.scope === "FEATURE" ? settings.features && settings.features[update.id]
            : settings[{ GENERAL: "general", CONTROLS: "controls", PERFORMANCE: "performance", REWIND: "rewind" }[update.scope]];
          changed = replace(nodes, update.option) || changed;
        }
        if (changed) {
          rawCache.set(encoded, settings);
          cache.set(encoded, payloadValue(encoded, settings));
          pushedVersions.set(encoded, (pushedVersions.get(encoded) || 0) + 1);
        }
      }
    }
    let detail = clone(data);
    if (adapter && typeof adapter.event === "function") detail = clone(adapter.event(name, detail));
    if (name === "route" || name === "overlay") latest.set(name, detail);
    for (const encoded of eventKeys.get(name) || []) {
      // Keep provider keys unambiguous even when their argument contains hyphens.
      if (cache.has(encoded) || activePayloads.has(encoded)) {
        rawCache.set(encoded, clone(data));
        detail = payloadValue(encoded, data);
        cache.set(encoded, clone(detail));
        pushedVersions.set(encoded, (pushedVersions.get(encoded) || 0) + 1);
      }
    }
    dispatch(name, detail);
  }

  function settle(request, value) {
    if (!request.settled) { request.settled = true; request.resolve(clone(value)); }
  }

  function respond(envelope, result) {
    if (typeof envelope === "string") envelope = JSON.parse(envelope);
    const object = envelope !== null && typeof envelope === "object";
    const id = object ? envelope.id : envelope;
    let value = object ? envelope.result : result;
    let failure = value && value.ok === false ? value : null;
    const request = pending.get(id);
    if (!request) return false;
    pending.delete(id);
    if (request.method === "requestPayload") {
      const encoded = request.encoded;
      const current = request.generation === (generations.get(encoded) || 0);
      let payload, valid = false;
      try {
        payload = typeof value === "string" ? JSON.parse(value) : value;
        if (payload && payload.ok === false) failure = payload;
        valid = !(payload && payload.ok === false) && payload !== undefined;
      } catch (_) { /* A malformed payload must not poison a previously valid cache. */ }
      const fresh = current && request.pushedVersion === (pushedVersions.get(encoded) || 0)
        && id > (responseIds.get(encoded) || 0);
      if (valid && fresh) {
        rawCache.set(encoded, clone(payload));
        payload = payloadValue(encoded, payload);
        const changed = !cache.has(encoded) || JSON.stringify(cache.get(encoded)) !== JSON.stringify(payload);
        cache.set(encoded, clone(payload));
        responseIds.set(encoded, id);
        value = JSON.stringify(payload);
        // Original v2 can reuse its own cached payload on remount without requesting again.
        if (request.refresh || request.cached && changed) dispatch(dataEvent(...request.args), payload);
      } else if (cache.has(encoded)) {
        // The original v2 request continuation must also receive the newer pushed value.
        value = JSON.stringify(cache.get(encoded));
      } else if (!current && listeners.has(dataEvent(...request.args))) {
        value = null; // Ignore a detached generation instead of overwriting a new mount's v2 cache.
      } else if (valid) value = JSON.stringify(payload);
    }
    if (!failure && typeof value === "string") {
      try { const parsed = JSON.parse(value); if (parsed && parsed.ok === false) failure = parsed; } catch (_) { }
    }
    if (failure) accept("renderhud:error", failure.error);
    settle(request, value);
    return true;
  }

  function enqueue(method, args, options = {}) {
    const id = ++sequence;
    let resolve;
    const promise = new Promise(done => { resolve = done; });
    const encoded = method === "requestPayload" ? remember(args[0], args[1]) : null;
    const request = { resolve, method, args: clone(args), encoded, settled: false,
      cached: encoded !== null && cache.has(encoded), refresh: options.refresh === true,
      generation: generations.get(encoded) || 0, pushedVersion: pushedVersions.get(encoded) || 0 };
    pending.set(id, request);
    if (nativeInvoke) {
      try {
        Promise.resolve(nativeInvoke(method, ...args)).then(value => respond(id, value), () => {
          const error = { code: "transport_failure", message: "The game could not complete " + method };
          respond(id, { ok: false, available: false, error });
        });
      } catch (_) {
        respond(id, { ok: false, available: false,
          error: { code: "transport_failure", message: "The game could not complete " + method } });
      }
    } else {
      queue.push({ id, method, args: clone(args) });
      // Bootstrap values make the first paint independent of the polling interval. Read the
      // cache at settlement so an event delivered during mounting wins over bootstrap data.
      if (request.cached && !request.refresh) Promise.resolve().then(() => {
        if (request.generation === (generations.get(encoded) || 0) && cache.has(encoded)) {
          settle(request, JSON.stringify(cache.get(encoded)));
        }
      });
    }
    return promise;
  }

  function hasPending(encoded) {
    for (const request of pending.values()) {
      if (request.encoded === encoded && request.generation === (generations.get(encoded) || 0)) return true;
    }
    return false;
  }

  function refreshOnSubscribe(name) {
    if (!name.startsWith("data:") || scheduledRefreshes.has(name)) return;
    scheduledRefreshes.add(name);
    Promise.resolve().then(() => {
      scheduledRefreshes.delete(name);
      if (!listeners.has(name)) return;
      for (const encoded of eventKeys.get(name) || []) {
        if (hasPending(encoded)) continue;
        const args = JSON.parse(encoded);
        activePayloads.add(encoded);
        enqueue("requestPayload", args, { refresh: true });
      }
    });
  }

  function replay(name, callback, record) {
    Promise.resolve().then(() => {
      if (!listeners.has(name) || listeners.get(name).get(callback) !== record) return;
      const version = eventVersions.get(name) || 0;
      if (record.version >= version) return;
      let detail;
      if (latest.has(name)) detail = latest.get(name);
      else {
        for (const encoded of eventKeys.get(name) || []) {
          if (cache.has(encoded)) { detail = cache.get(encoded); break; }
        }
      }
      if (detail !== undefined) record.listener(new global.CustomEvent(name, { detail: clone(detail) }));
    });
  }

  function editableFocused() {
    const element = global.document.activeElement;
    return !!element && (element.isContentEditable
      || /^(INPUT|TEXTAREA|SELECT)$/.test(element.tagName || ""));
  }

  function syncKeybinds() {
    const allowed = requestedKeybinds && !editableFocused();
    if (allowed === sentKeybinds) return Promise.resolve(null);
    sentKeybinds = allowed;
    return enqueue("setAllowKeybinds", [allowed]);
  }

  function invoke(method, ...args) {
    if (adapter && typeof adapter.invoke === "function") {
      const action = adapter.invoke(method, clone(args));
      if (action && Object.prototype.hasOwnProperty.call(action, "result")) return Promise.resolve(clone(action.result));
      if (action) { method = action.method; args = action.args; }
    }
    if (method === "setAllowKeybinds" && args.length === 1) {
      requestedKeybinds = args[0] === true || args[0] === "true";
      return syncKeybinds();
    }
    return enqueue(method, args);
  }

  const api = {
    subscribe(name, callback) {
      if (!listeners.has(name)) listeners.set(name, new Map());
      const callbacks = listeners.get(name);
      if (callbacks.has(callback)) return;
      const record = { version: -1, listener: null };
      record.listener = event => {
        record.version = eventVersions.get(name) || 0;
        if (typeof callback === "function") callback(event);
        else if (callback && typeof callback.handleEvent === "function") callback.handleEvent(event);
      };
      callbacks.set(callback, record);
      bus.addEventListener(name, record.listener);
      // Effects mount after the host can already have navigated or opened an overlay.
      // Data replay runs after v2's synchronous local-cache replay, correcting a fast remount.
      const hasData = Array.from(eventKeys.get(name) || []).some(encoded => activePayloads.has(encoded)
        || (pushedVersions.get(encoded) || 0) > 0);
      if (name === "route" || name === "overlay" || hasData) replay(name, callback, record);
      refreshOnSubscribe(name);
    },
    unsubscribe(name, callback) {
      const callbacks = listeners.get(name), record = callbacks && callbacks.get(callback);
      if (!record) return;
      bus.removeEventListener(name, record.listener);
      callbacks.delete(callback);
      if (!callbacks.size) listeners.delete(name);
    },
    requestPayload(name, argument = "") {
      activePayloads.add(remember(name, argument));
      return enqueue("requestPayload", [name, argument]);
    },
    unregisterPayload(name, argument = "") {
      const encoded = remember(name, argument);
      rawCache.delete(encoded);
      cache.delete(encoded);
      activePayloads.delete(encoded);
      generations.set(encoded, (generations.get(encoded) || 0) + 1);
      return enqueue("unregisterPayload", [name, argument]);
    }
  };
  if (typeof global.document.addEventListener === "function") {
    const focusChanged = () => Promise.resolve().then(() => {
      if (editableFocused() || sentKeybinds !== undefined) syncKeybinds();
    });
    global.document.addEventListener("focusin", focusChanged);
    global.document.addEventListener("focusout", focusChanged);
  }
  global.lunarInternalInvoke = invoke;
  global.lunarInternalAccept = accept;
  global.lunar = new Proxy(api, {
    get(object, property) {
      if (Object.prototype.hasOwnProperty.call(object, property)) return object[property];
      if (property === "then" || typeof property !== "string") return undefined;
      return (...args) => invoke(property, ...args);
    }
  });
  global.renderhudBridge = Object.freeze({
    protocol: 1,
    transport: nativeInvoke ? "native" : "polling",
    // WebOSR rebinds registered native functions after onWindowObjectReady. Restore
    // this same adapter onDocumentReady; keep the captured transport to avoid recursion.
    restoreInvokeBinding() { global.lunarInternalInvoke = invoke; },
    drain() { const drained = queue; queue = []; return JSON.stringify(drained); },
    respond,
    accept,
    acceptEvents(events) {
      if (typeof events === "string") events = JSON.parse(events);
      for (const event of events) accept(event.name, event.detail);
    },
    updatePayload(name, argument, payload) {
      const encoded = remember(name, argument);
      rawCache.set(encoded, clone(payload));
      cache.set(encoded, payloadValue(encoded, payload));
      accept(dataEvent(name, argument), payload);
    },
    installAdapter(hooks) {
      if (adapter && adapter !== hooks) throw new Error("A settings adapter is already installed");
      adapter = hooks;
      for (const [encoded, payload] of rawCache) cache.set(encoded, payloadValue(encoded, payload));
      // Native hosts can publish overlay/deep-link state before the optional adapter is loaded.
      if (typeof adapter.event === "function") {
        for (const [name, detail] of latest) latest.set(name, clone(adapter.event(name, clone(detail))));
      }
    },
    reprojectPayload(name, argument = "") {
      const encoded = key(name, argument);
      if (!rawCache.has(encoded)) return false;
      const payload = payloadValue(encoded, rawCache.get(encoded));
      cache.set(encoded, clone(payload));
      dispatch(dataEvent(name, argument), payload);
      return true;
    },
    get pendingCount() { return pending.size; }
  });
  global.lunarReady = true;
})(window);
