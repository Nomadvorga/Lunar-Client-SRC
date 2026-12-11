/* Explicit composition adapter: Lunar's original mod browser was native. This exposes live
 * FEATURE pages through the frozen i31/ca/Fn GENERAL settings widgets, without replacing JSX/CSS. */
(function (global) {
  "use strict";
  if (global.renderhudSettingsCompat || !global.renderhudBridge) return;
  const bridge = global.renderhudBridge;
  const copy = value => JSON.parse(JSON.stringify(value));
  const optionKey = (scope, feature, id) => JSON.stringify([scope, feature || "", id]);
  const aliases = new Map(), options = new Map(), modules = new Map(), drafts = new Map(), inputs = new Map();
  const textControls = new Map();
  let details = [], uiState = {}, prefix = "@renderhud:";
  let reprojectScheduled = false, pendingFeature = null, pendingTab = false, observer = null, suppressDraft = false;
  let settingsOpen = false, lockerRoute = !!(global.renderhudBridgeBootstrap && global.renderhudBridgeBootstrap.route === "/locker");
  let textObserver = null, textSyncScheduled = false;

  function walk(nodes, visit) {
    for (const node of nodes || []) { visit(node); walk(node.children, visit); }
  }
  function flattenMods(nodes) {
    const result = [];
    for (const node of nodes || []) { result.push(node); result.push(...flattenMods(node.children)); }
    return result;
  }
  function model(id, name, type, value, children = []) {
    return { id, name, type, value, default: value, isDefault: true,
      isHidden: false, children, badges: [] };
  }
  function reproject() {
    if (reprojectScheduled) return;
    reprojectScheduled = true;
    Promise.resolve().then(() => {
      reprojectScheduled = false;
      bridge.reprojectPayload("settings", "");
      selectPendingFeature();
    });
  }
  function alias(scope, feature, source, hidden) {
    const result = copy(source), encoded = optionKey(scope, feature, source.id);
    result.id = prefix + "option:" + encodeURIComponent(encoded);
    result.isHidden = !!hidden || !!source.isHidden;
    result.children = projectNodes(source.children, scope, feature, result.isHidden);
    // ca excludes category rows from its content. Keep each recursive group as an ordinary
    // original row with the original View/settings control, while retaining canonical categories.
    if (source.type === "category") {
      result.type = "button";
      result.description = source.description || "Settings in this group.";
    }
    // sG2 has no title of its own. yC/dh show the source name only for a FULL row,
    // selected by a nonempty description; inputType does not affect the text widget.
    if (result.type === "text" && !result.description) result.description = source.name;
    // yC computes its reset affordance from value/default rather than canReset.
    if (source.canReset === false) result.default = copy(source.value);
    result.renderhudSource = { scope, featureId: feature || "", id: source.id };
    aliases.set(result.id, { scope, feature: feature || "", id: source.id, model: source,
      projected: result, group: source.type === "category" });
    options.set(encoded, source);
    return result;
  }
  function projectNodes(nodes, scope, feature, hidden = false) {
    return (nodes || []).map(source => alias(scope, feature, source, hidden));
  }
  function projectSettings(value) {
    if (!value || !value.features || typeof value.features !== "object") return value;
    aliases.clear(); options.clear(); modules.clear();
    if (lockerRoute) {
      // i31 is also the original Locker settings modal. Its four source categories must
      // retain their identity here; the module browser composition is contextual.
      const projected = copy(value);
      for (const scope of ["general", "controls", "performance", "rewind"]) {
        walk(value[scope], source => options.set(optionKey(scope.toUpperCase(), "", source.id), source));
      }
      projected.renderhudComposition = "original-locker-settings";
      syncInputs(); scheduleTextControls();
      return projected;
    }
    const allIds = new Set();
    for (const scope of ["general", "controls", "performance", "rewind"]) walk(value[scope], node => allIds.add(node.id));
    for (const nodes of Object.values(value.features)) walk(nodes, node => allIds.add(node.id));
    prefix = "@renderhud:";
    while (Array.from(allIds).some(id => typeof id === "string" && id.startsWith(prefix))) prefix = "@" + prefix;
    const moduleRows = [], used = new Set(), flatDetails = flattenMods(details);
    for (const detail of flatDetails) {
      const feature = detail.featureId || detail.sourceId || detail.id;
      if (used.has(feature) || !Object.prototype.hasOwnProperty.call(value.features, feature)) continue;
      used.add(feature);
      const row = model(prefix + "module:" + encodeURIComponent(feature), detail.name || detail.id,
        "toggle", !!detail.enabled, projectNodes(value.features[feature], "FEATURE", feature));
      row.renderhudFeatureId = feature;
      row.renderhudModuleId = detail.id;
      if (detail.description) row.description = detail.description;
      modules.set(feature, { detail, row });
      aliases.set(row.id, { module: detail.id, feature, model: row });
      moduleRows.push(row);
    }
    // A provider may publish settings before its mods list, or have a settings-only owner.
    // Keep every FEATURE page reachable rather than guessing an enabled state for that owner.
    for (const [feature, nodes] of Object.entries(value.features)) {
      if (used.has(feature)) continue;
      const row = model(prefix + "feature:" + encodeURIComponent(feature), feature, "button", null,
        projectNodes(nodes, "FEATURE", feature));
      row.description = "Settings for this module.";
      row.renderhudFeatureId = feature;
      modules.set(feature, { detail: { id: feature, featureId: feature, name: feature }, row });
      moduleRows.push(row);
    }
    const general = projectNodes(value.general, "GENERAL", "");
    let advancedMode;
    walk(value.general, option => { if (option.id === "advancedMode") advancedMode = option; });
    if (!advancedMode) {
      advancedMode = { ...model("advancedMode", "Advanced mode", "toggle", !!uiState.advancedMode), default: false };
      general.push(copy(advancedMode));
    }
    const controls = projectNodes(value.controls, "CONTROLS", "");
    const performance = projectNodes(value.performance, "PERFORMANCE", "");
    const rewind = projectNodes(value.rewind, "REWIND", "");
    if (rewind.length) performance.push({ ...model(prefix + "rewind", "Rewind", "button", null, rewind),
      description: "Rewind settings." });
    const projected = copy(value);
    projected.general = [model("interfaceOptions", "Mods", "category", null, moduleRows)];
    if (general.length) projected.general.push(model("cosmeticOptions", "General", "category", null, general));
    if (controls.length) projected.general.push(model("emoteOptions", "Controls", "category", null, controls));
    if (performance.length) projected.general.push(model("sprayOptions", "Performance", "category", null, performance));
    // Root selectors (b7/Oy) still read canonical GENERAL IDs, including advancedMode and
    // streamerMode. This unlisted category preserves those IDs outside i31's four visible tabs.
    projected.general.push(model(prefix + "canonical-general", "General source", "category", null,
      [...copy(value.general || []), ...(!value.general || !hasOption(value.general, "advancedMode") ? [copy(advancedMode)] : [])]));
    projected.renderhudComposition = "original-general-widgets-with-feature-aliases";
    syncInputs();
    scheduleTextControls();
    return projected;
  }

  function hasOption(nodes, id) {
    let found = false;
    walk(nodes, option => { if (option.id === id) found = true; });
    return found;
  }

  function normalizedNumber(value, option) {
    const text = String(value).trim();
    if (!/^[+-]?(?:\d+(?:\.\d*)?|\.\d+)(?:e[+-]?\d+)?$/i.test(text)) return null;
    let number = Number(text);
    if (!Number.isFinite(number)) return null;
    if (option.hasRange !== false && Number.isFinite(option.min)) number = Math.max(option.min, number);
    if (option.hasRange !== false && Number.isFinite(option.max)) number = Math.min(option.max, number);
    // Page setters retain ownership of integer/step normalization and persistence.
    return number === Number(text) ? text : String(number);
  }
  function setInputAttribute(input, name, value) {
    if (!input.getAttribute || !input.setAttribute) return;
    if (value == null) {
      if (input.getAttribute(name) !== null && input.removeAttribute) input.removeAttribute(name);
    } else if (input.getAttribute(name) !== String(value)) input.setAttribute(name, String(value));
  }
  function applyTextControl(input, option, invalid = false) {
    const control = textControls.get(input);
    if (!control) return;
    setInputAttribute(input, "aria-label", control.name);
    setInputAttribute(input, "inputmode", option ? option.nativeKind === "NUMBER" ? "decimal" : "text" : null);
    setInputAttribute(input, "aria-description", option && option.nativeKind === "NUMBER" && option.hasRange !== false
      && Number.isFinite(option.min) && Number.isFinite(option.max) ? `Range: ${option.min} to ${option.max}.` : null);
    setInputAttribute(input, "maxlength", option && option.nativeKind !== "NUMBER" && Number.isInteger(option.maxLength)
      && option.maxLength >= 0 ? option.maxLength : null);
    invalid = invalid || control.explicitError;
    setInputAttribute(input, "aria-invalid", invalid);
    // ca/Fn never supplies error, but sG2 tests error !== "", so undefined selects
    // Ew2's red variant. Correct that variant only on identified, labeled text rows.
    // Stitches' original variant suffix is stable; retain its token for invalid drafts.
    for (const name of control.wrapper.classList || []) if (/^c-.+-error-true$/.test(name)) control.errors.add(name);
    for (const name of control.errors) {
      if (control.wrapper.classList.contains(name) !== invalid) control.wrapper.classList[invalid ? "add" : "remove"](name);
    }
  }
  function syncTextControls() {
    const root = navigationRoot();
    if (!root) return;
    const candidates = new Map();
    for (const source of aliases.values()) {
      if (!source.projected || source.projected.type !== "text") continue;
      const name = source.projected.name;
      if (!candidates.has(name)) candidates.set(name, []);
      candidates.get(name).push(source.model);
    }
    const mounted = new Set(root.querySelectorAll("input"));
    for (const input of textControls.keys()) if (!mounted.has(input)) textControls.delete(input);
    for (const input of mounted) {
      // dh FULL has a title header followed by the control area. Search inputs and
      // unrelated portals do not have this labeled, single-input row structure.
      for (let row = input.parentElement; row && row !== root; row = row.parentElement) {
        const header = row.children[0];
        if (row.children.length !== 2 || header === input || header.querySelector("input")
          || row.querySelectorAll("input").length !== 1) continue;
        const leaves = leafElements(header), labels = leaves.map(leaf => (leaf.textContent || "").trim()).filter(Boolean);
        const title = leaves.find(leaf => candidates.has((leaf.textContent || "").trim())
          && (!global.getComputedStyle || global.getComputedStyle(leaf).fontSize === "16px"));
        const name = title && title.textContent.trim();
        if (!name) continue;
        const models = candidates.get(name), schema = model => JSON.stringify([
          model.nativeKind, model.hasRange, model.min, model.max, model.maxLength]);
        // Repeated labels may belong to different owners. Only use shared metadata;
        // the actual alias action supplies the precise canonical model on editing.
        const previous = textControls.get(input);
        const binding = previous && previous.binding;
        const bound = binding && options.get(optionKey(binding.scope, binding.feature, binding.id));
        const option = bound || (models.every(model => schema(model) === schema(models[0])) ? models[0] : null);
        textControls.set(input, { name, wrapper: input.parentElement, errors: previous ? previous.errors : new Set(),
          binding: bound ? binding : null, explicitError: labels.some(label => label !== name) });
        const draft = drafts.get(input), encoded = draft && normalizedNumber(draft.value, draft.model);
        applyTextControl(input, draft ? draft.model : option,
          !!draft && (encoded === null || Number(encoded) !== Number(draft.value)));
        break;
      }
    }
  }
  function scheduleTextControls() {
    if (textSyncScheduled) return;
    textSyncScheduled = true;
    Promise.resolve().then(() => {
      textSyncScheduled = false;
      const root = navigationRoot();
      if (!textObserver && root && global.MutationObserver) {
        textObserver = new global.MutationObserver(scheduleTextControls);
        textObserver.observe(root, { childList: true, subtree: true, attributes: true, attributeFilter: ["class"] });
      }
      syncTextControls();
    });
  }
  function activeTextInput() {
    const input = global.document.activeElement;
    return input && /^(INPUT|TEXTAREA)$/.test(input.tagName || "") ? input : null;
  }
  function writeInput(input, value) {
    if (!input) return;
    const prototype = global.HTMLInputElement && input instanceof global.HTMLInputElement
      ? global.HTMLInputElement.prototype : Object.getPrototypeOf(input);
    const setter = Object.getOwnPropertyDescriptor(prototype, "value");
    suppressDraft = true;
    try {
      if (setter && setter.set) setter.set.call(input, String(value ?? ""));
      else input.value = String(value ?? "");
      if (typeof input.dispatchEvent === "function" && global.Event) input.dispatchEvent(new global.Event("input", { bubbles: true }));
    } finally { suppressDraft = false; }
  }
  function syncInputs() {
    for (const [input, binding] of inputs) {
      if (input.isConnected === false) { inputs.delete(input); drafts.delete(input); continue; }
      const option = options.get(optionKey(binding.scope, binding.feature, binding.id));
      if (option && !drafts.has(input) && option.value !== binding.value) writeInput(input, option.value);
      if (option && !drafts.has(input)) applyTextControl(input, option);
      if (option) binding.value = option.value;
    }
  }
  function finishDraft(input, cancel = false) {
    const draft = drafts.get(input);
    if (!draft) return false;
    drafts.delete(input);
    const option = options.get(optionKey(draft.scope, draft.feature, draft.id)) || draft.model;
    const encoded = cancel ? null : normalizedNumber(draft.value, option);
    applyTextControl(input, option);
    if (encoded === null) { writeInput(input, option.value); return true; }
    writeInput(input, encoded);
    global.lunarInternalInvoke("settings", "update", draft.scope, draft.id, encoded, draft.feature).then(result => {
      if (typeof result === "string") { try { result = JSON.parse(result); } catch (_) { } }
      if (result && result.ok === false && !drafts.has(input)) {
        const latest = options.get(optionKey(draft.scope, draft.feature, draft.id)) || option;
        writeInput(input, latest.value);
      }
    });
    return true;
  }
  function finishAllDrafts() { for (const input of Array.from(drafts.keys())) finishDraft(input); }

  function routeAction(method, args) {
    if (suppressDraft) return { result: null };
    if (["hideOverlay", "setScreen", "setActiveRoute"].includes(method)) finishAllDrafts();
    const registryForm = method === "invoke";
    const provider = registryForm ? args[0] : method;
    const values = registryForm ? args.slice(1) : args.slice();
    if (provider !== "settings" || !["update", "reset", "invokeAction", "setEditingKeybind"].includes(values[0])) return null;
    const [operation, scope, id] = values;
    const source = scope === "GENERAL" ? aliases.get(id) : null;
    if (source && source.group) return { result: null };
    if (source && source.module) {
      if (operation === "update") return { method: "mods", args: ["setEnabled", source.module, values[3] === true || values[3] === "true"] };
      return { result: null }; // Module defaults are not supplied by the original mods schema.
    }
    let feature = values[operation === "update" ? 4 : 3] || "";
    if (source) {
      values[1] = source.scope; values[2] = source.id;
      feature = source.feature;
      values[operation === "update" ? 4 : 3] = feature;
    }
    const option = source ? source.model : options.get(optionKey(values[1], feature, values[2]));
    if (option && option.enabled === false && operation !== "reset") return { result: null };
    if (option && option.canReset === false && operation === "reset") return { result: null };
    if (operation === "update" && source && option && option.type === "text") {
      const input = activeTextInput(), control = textControls.get(input);
      if (control) control.binding = { scope: source.scope, feature: source.feature, id: source.id };
      if (option.nativeKind !== "NUMBER") applyTextControl(input, option);
    }
    if (operation === "update" && option && (option.nativeKind === "NUMBER" || option.type === "slider")) {
      const input = source && option.nativeKind === "NUMBER" ? activeTextInput() : null;
      if (input) {
        input.inputMode = "decimal";
        if (typeof input.setAttribute === "function") {
          input.setAttribute("aria-label", option.name);
          input.setAttribute("data-renderhud-number", "true");
        }
        drafts.set(input, { scope: values[1], feature, id: values[2], value: values[3], model: option });
        inputs.set(input, { scope: values[1], feature, id: values[2], value: option.value });
        const encoded = normalizedNumber(values[3], option);
        applyTextControl(input, option, encoded === null || Number(encoded) !== Number(values[3]));
        return { result: null }; // Commit on blur/Enter, so '-' and decimals can be typed intact.
      }
      const encoded = normalizedNumber(values[3], option);
      if (encoded === null) return { result: null };
      values[3] = encoded;
    }
    if (operation !== "update") {
      for (const [input, draft] of drafts) {
        if (draft.scope === values[1] && draft.id === values[2] && draft.feature === feature) {
          drafts.delete(input);
          applyTextControl(input, option);
          if (operation === "reset") writeInput(input, option && option.default);
        }
      }
    }
    return registryForm ? { method: "invoke", args: [provider, ...values] } : { method: provider, args: values };
  }

  // Deep links and Escape activate existing React controls; they do not render another browser.
  function navigationRoot() {
    // i31 wraps ca in Z8, which creates its settings portal in BODY beside the React #root.
    return global.document.body || global.document.documentElement;
  }
  function leafElements(root = navigationRoot()) {
    return root ? Array.from(root.querySelectorAll("*")).filter(element => !element.children.length) : [];
  }
  const viewText = element => /^View \d+ settings$/.test((element.textContent || "").trim());
  function containsName(element, name) {
    return element && [element, ...Array.from(element.querySelectorAll("*"))].some(child =>
      !child.children.length && child.textContent.trim() === name);
  }
  function stopObserving() { if (observer) observer.disconnect(); observer = null; }
  function findModule(feature) {
    if (modules.has(feature)) return modules.get(feature);
    for (const entry of modules.values()) {
      if (entry.detail.id === feature || (entry.detail.aliases || []).includes(feature)) return entry;
    }
    return null;
  }
  function backControl() {
    if (!global.getComputedStyle) return null;
    const root = navigationRoot();
    for (const leaf of leafElements(root)) {
      // Z's title text is nested inside Ez's span, which inherits the 24px title size.
      for (let title = leaf; title && title !== root && global.getComputedStyle(title).fontSize === "24px";
        title = title.parentElement) {
        const parent = title.parentElement;
        if (!parent || parent.children[1] !== title) continue;
        const first = parent.children[0];
        if (first.querySelector("svg")) return first;
      }
    }
    return null;
  }
  function selectPendingFeature() {
    if (!pendingFeature) return;
    const module = findModule(pendingFeature);
    if (!module) return;
    const root = navigationRoot(), leaves = leafElements(root), name = module.row.name;
    if (!pendingTab) {
      const tab = leaves.find(leaf => leaf.textContent.trim() === "Mods");
      if (tab) {
        // lb2 selects sidebar entries on DOM click; p2 buttons below use mousedown.
        pendingTab = true; tab.click();
        Promise.resolve().then(selectPendingFeature);
        return;
      }
    }
    for (const leaf of leaves) {
      if (!viewText(leaf)) continue;
      let parent = leaf.parentElement;
      while (parent && parent !== root) {
        const buttons = Array.from(parent.querySelectorAll("*")).filter(element => !element.children.length
          && viewText(element));
        if (buttons.length > 1) break;
        // yC returns a Fragment: dh's setting row and p2's View button are DOM siblings.
        if (containsName(parent, name) || containsName(parent.previousElementSibling, name)) {
          // p2's public onClick prop is wired to _w2.onMouseDown in the frozen bundle.
          // HTMLElement.click() emits only click, leaving ca at its root despite a matched row.
          if (!global.MouseEvent) return;
          pendingFeature = null; stopObserving();
          leaf.dispatchEvent(new global.MouseEvent("mousedown", { bubbles: true, button: 0 }));
          return;
        }
        parent = parent.parentElement;
      }
    }
  }
  function open(feature) {
    if (typeof feature !== "string" || !feature) return false;
    finishAllDrafts(); settingsOpen = true; pendingFeature = feature; pendingTab = false;
    const back = backControl();
    if (back && global.MouseEvent) back.dispatchEvent(new global.MouseEvent("mousedown", { bubbles: true, button: 0 }));
    stopObserving();
    const root = navigationRoot();
    if (root && global.MutationObserver) {
      observer = new global.MutationObserver(selectPendingFeature);
      observer.observe(root, { childList: true, subtree: true });
    }
    Promise.resolve().then(selectPendingFeature);
    return true;
  }
  function handleEscape() {
    const input = activeTextInput();
    if (input && finishDraft(input, true)) { if (input.blur) input.blur(); return true; }
    pendingFeature = null; stopObserving();
    if (!settingsOpen) return false;
    const back = backControl();
    if (!back || !global.MouseEvent) return false;
    back.dispatchEvent(new global.MouseEvent("mousedown", { bubbles: true, button: 0 }));
    return true;
  }

  global.renderhudSettingsCompat = Object.freeze({ open, handleEscape,
    composition: "original-general-widgets-with-feature-aliases" });
  bridge.installAdapter({
    payload(name, argument, value) {
      if (argument) return value;
      if (name === "settings") return projectSettings(value);
      if (name === "mods") { details = value && Array.isArray(value.details) ? copy(value.details) : []; reproject(); }
      if (name === "uiState") {
        const changed = !!uiState.advancedMode !== !!(value && value.advancedMode);
        uiState = value || {};
        if (changed) reproject();
      }
      return value;
    },
    invoke: routeAction,
    event(name, detail) {
      if (name === "route") {
        const active = !!(detail && detail.route === "/locker");
        if (lockerRoute !== active) { finishAllDrafts(); lockerRoute = active; reproject(); }
      }
      if (name === "overlay") {
        if (!detail || detail.overlay === "lockerSettings" || detail.state) {
          settingsOpen = !!(detail && detail.state && detail.overlay === "lockerSettings");
        }
        if (detail && detail.state && detail.overlay === "lockerSettings" && detail.params && detail.params.featureId) open(detail.params.featureId);
        else if (!detail || !detail.state) { pendingFeature = null; stopObserving(); }
      }
      if (name === "option:update" && Array.isArray(detail)) {
        const updates = detail.slice();
        for (const update of detail) {
          if (!update.option) continue;
          const feature = update.scope === "FEATURE" ? update.id : "";
          for (const [id, source] of aliases) {
            if (!source.module && source.scope === update.scope && source.feature === feature && source.id === update.option.id) {
              updates.push({ scope: "GENERAL", id: "", option: copy(source.projected) });
            }
          }
        }
        return updates;
      }
      return detail;
    }
  });
  if (typeof global.document.addEventListener === "function") {
    global.document.addEventListener("focusout", event => finishDraft(event.target), true);
    global.document.addEventListener("keydown", event => {
      if (event.key === "Enter" && drafts.has(event.target)) {
        finishDraft(event.target); event.preventDefault();
        if (event.target.blur) event.target.blur();
      }
    }, true);
  }
})(window);
