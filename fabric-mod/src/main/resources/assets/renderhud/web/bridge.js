/* Render HUD polling transport for the original d2f97c Lunar UI. See menu/package-info.java. */
(function (global) {
  "use strict";
  if (global.renderhudBridge && global.renderhudBridge.protocol === 1) return;
  const bus = global.document.createElement("b");
  const pending = new Map();
  const cache = new Map();
  const generations = new Map();
  let queue = [];
  let sequence = 0;
  const key = (name, argument) => JSON.stringify([name, argument || ""]);
  const clone = value => value === undefined ? null : JSON.parse(JSON.stringify(value));
  const boot = global.renderhudBridgeBootstrap || { protocol: 1, payloads: [] };
  let latestRoute = boot.route ? { route: boot.route, state: boot.state || {} } : null;
  if (boot.protocol !== 1) throw new Error("Unsupported Render HUD bridge protocol");
  for (const entry of boot.payloads || []) cache.set(key(entry.name, entry.argument), clone(entry.payload));

  function enqueue(method, args, cached) {
    const id = ++sequence;
    let resolve;
    const promise = new Promise(done => { resolve = done; });
    // Even cache hits are queued so Java registers/refreshes the provider in the usual way.
    pending.set(id, { resolve, method, args: clone(args), cached,
      generation: method === "requestPayload" ? generations.get(key(args[0], args[1])) || 0 : 0 });
    queue.push({ id, method, args: clone(args) });
    if (cached !== undefined) resolve(JSON.stringify(cached));
    return promise;
  }

  function accept(name, data) {
    const detail = clone(data);
    if (name === "route") latestRoute = clone(detail);
    if (name.startsWith("data:")) {
      // Match by the original event name, keeping argument delimiters unambiguous in the cache.
      for (const encoded of cache.keys()) {
        const [provider, argument] = JSON.parse(encoded);
        if (name === "data:" + provider + (argument ? "-" + argument : "")) cache.set(encoded, clone(detail));
      }
    }
    bus.dispatchEvent(new global.CustomEvent(name, { detail }));
  }

  function respond(envelope, result) {
    if (typeof envelope === "string") envelope = JSON.parse(envelope);
    const id = typeof envelope === "object" ? envelope.id : envelope;
    const value = typeof envelope === "object" ? envelope.result : result;
    const request = pending.get(id);
    if (!request) return false;
    pending.delete(id);
    if (request.method === "requestPayload" && typeof value === "string") {
      const payload = JSON.parse(value);
      const encoded = key(request.args[0], request.args[1]);
      const current = request.generation === (generations.get(encoded) || 0);
      if (current) cache.set(encoded, clone(payload));
      // A synchronous bootstrap cache may be older than Java's registration response.
      if (current && request.cached !== undefined && JSON.stringify(request.cached) !== JSON.stringify(payload)) {
        accept("data:" + request.args[0] + (request.args[1] ? "-" + request.args[1] : ""), payload);
      }
    }
    if (value && value.ok === false) accept("renderhud:error", value.error);
    request.resolve(clone(value));
    return true;
  }

  const api = {
    subscribe(name, callback) {
      bus.addEventListener(name, callback);
      // Route listeners mount after React starts; replay once to each newly subscribed listener.
      if (name === "route" && latestRoute) Promise.resolve().then(() => {
        if (routeSubscribers.has(callback)) callback(new global.CustomEvent("route", {
          detail: clone(latestRoute)
        }));
      });
      if (name === "route") routeSubscribers.add(callback);
    },
    unsubscribe(name, callback) {
      bus.removeEventListener(name, callback);
      if (name === "route") routeSubscribers.delete(callback);
    },
    requestPayload(name, argument = "") {
      const encoded = key(name, argument);
      return enqueue("requestPayload", [name, argument], cache.has(encoded) ? cache.get(encoded) : undefined);
    },
    unregisterPayload(name, argument = "") {
      const encoded = key(name, argument);
      cache.delete(encoded);
      generations.set(encoded, (generations.get(encoded) || 0) + 1);
      return enqueue("unregisterPayload", [name, argument]);
    }
  };
  const routeSubscribers = new Set();
  global.lunarInternalInvoke = (method, ...args) => enqueue(method, args);
  global.lunarInternalAccept = accept;
  global.lunar = new Proxy(api, {
    get(object, property) {
      if (Object.prototype.hasOwnProperty.call(object, property)) return object[property];
      if (property === "then" || typeof property !== "string") return undefined;
      return (...args) => global.lunarInternalInvoke(property, ...args);
    }
  });
  global.renderhudBridge = Object.freeze({
    protocol: 1,
    drain() { const drained = queue; queue = []; return JSON.stringify(drained); },
    respond,
    accept,
    acceptEvents(events) {
      if (typeof events === "string") events = JSON.parse(events);
      for (const event of events) accept(event.name, event.detail);
    },
    updatePayload(name, argument, payload) {
      cache.set(key(name, argument), clone(payload));
      accept("data:" + name + (argument ? "-" + argument : ""), payload);
    },
    get pendingCount() { return pending.size; }
  });
  global.lunarReady = true;
})(window);
