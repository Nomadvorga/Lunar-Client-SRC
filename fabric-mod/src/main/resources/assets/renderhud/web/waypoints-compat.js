/* Save/confirmation boundary for the frozen Be1/Ie1 forms. Original widgets/styles stay intact. */
(function (global) {
  "use strict";
  if (global.renderhudWaypointsCompat) return;
  let route = global.renderhudBridgeBootstrap && global.renderhudBridgeBootstrap.route;
  let state = global.renderhudBridgeBootstrap && global.renderhudBridgeBootstrap.state || {};
  const pending = new WeakSet();
  global.lunar.subscribe("route", event => { route = event.detail.route; state = event.detail.state || {}; });
  function fiber(element) {
    const key = Object.keys(element).find(key => key.startsWith("__reactFiber$"));
    return key && element[key];
  }
  function formAt(element) {
    let current = fiber(element);
    while (current) {
      const props = current.memoizedProps;
      if (props && typeof props.onClose === "function" && (typeof props.handleDelete === "function"
          && Array.isArray(props.groups) || typeof props.handleDeleteGroup === "function")) {
        // Return pointers can be shared by alternates. Locate the form in the actual committed
        // HostRoot tree instead of inferring its identity from a stale DOM ancestor chain.
        let root = current; while (root.return) root = root.return;
        if (root.stateNode && root.stateNode.current) {
          const candidate = current;
          function committed(node) {
            for (; node; node = node.sibling) {
              if (node === candidate || node === candidate.alternate) return node;
              const found = node.child && committed(node.child);
              if (found) return found;
            }
            return null;
          }
          const active = committed(root.stateNode.current);
          if (!active) return null;
          current = active;
        }
        return current;
      }
      current = current.return;
    }
    return null;
  }
  function descendants(root) {
    const values = [];
    function visit(node) {
      for (; node; node = node.sibling) {
        if (node.memoizedProps) values.push(node.memoizedProps);
        if (node.child) visit(node.child);
      }
    }
    visit(root.child); return values;
  }
  function colorPatch(color) {
    return { opacity: color.alpha, hue: color.hue, saturation: color.saturation, brightness: color.brightness,
      chroma: { chroma: color.chroma.chroma.value, chromaSpeed: color.chroma.chromaSpeed.value,
        chromaType: color.chroma.chromaType.value } };
  }
  function saveRequest(form) {
    const props = form.memoizedProps, parts = descendants(form);
    const display = parts.find(value => value.waypointColor && typeof value.setWaypointText === "function");
    if (!display) return null;
    if (typeof props.handleDeleteGroup === "function") {
      const name = parts.find(value => value.placeholder === "Enter group name..." && typeof value.onChange === "function");
      const override = parts.find(value => value.title === "Use custom render options for all the waypoints in this group");
      const icon = parts.find(value => Array.isArray(value.icons) && value.value !== undefined);
      if (!name || !override || !icon) return null;
      const args = [name.value, icon.value, override.checked, display.waypointText, display.waypointBeam,
        display.waypointHighlightBlock, display.waypointDistance, JSON.stringify(colorPatch(display.waypointColor))];
      if (props.group) args.unshift(props.group.id);
      return ["waypointGroup", props.group ? "updateWaypointGroup" : "createWaypointGroup", ...args];
    }
    const name = parts.find(value => value.placeholder === "Enter waypoint name..." && typeof value.onChange === "function");
    const group = parts.find(value => value.emptyText === "Select a group");
    const dimension = parts.find(value => Array.isArray(value.options) && value.options.some(option => option.value === "-1")
      && value.options.some(option => option.value === "0") && value.options.some(option => option.value === "1"));
    const axes = {};
    for (const value of parts) {
      const label = value.icon && value.icon.props && value.icon.props.children;
      if (value.showNumeralOptions && ["X:", "Y:", "Z:"].includes(label)) axes[label[0].toLowerCase()] = value.value;
    }
    if (!name || !group || !dimension || Object.keys(axes).length !== 3) return null;
    const source = props.waypoint || props.player;
    if (!source) return null;
    const location = Object.assign({}, source.location, props.waypoint ? {} : state.location || {});
    for (const axis of ["x", "y", "z"]) location[axis] = Number(axes[axis]);
    return ["waypoints", "addWaypoint", props.waypoint ? props.waypoint.name : "", name.value,
      JSON.stringify(location), props.waypoint ? props.waypoint.server : props.server, dimension.value, group.value || "",
      source.renderConfig.icon, display.waypointText, display.waypointBeam, display.waypointHighlightBlock,
      display.waypointDistance, "NONE", JSON.stringify(colorPatch(display.waypointColor))];
  }
  function buttonAt(target) {
    let button = target.closest && target.closest("button,[role='button']");
    if (button) return button;
    let node = target.nodeType === 1 ? target : target.parentElement;
    while (node) {
      if (["Save", "Create", "Delete"].includes(node.textContent.trim())
          && global.getComputedStyle(node).cursor === "pointer") button = node;
      else if (button) break;
      node = node.parentElement;
    }
    return button;
  }
  function succeeded(result) {
    if (typeof result === "string") { try { result = JSON.parse(result); } catch (_) { } }
    return !result || result.ok !== false;
  }
  // Ku0 wires its original Delete button to its close callback. Route the same button to the
  // native confirmation boundary; Navigator already owns the original rd0 confirmation dialog.
  global.document.addEventListener("mousedown", event => {
    if (!["/configure_waypoint", "/navigator"].includes(route) || event.button !== 0) return;
    const button = buttonAt(event.target);
    if (!button) return;
    const text = button.textContent.trim();
    if (text === "Delete" && route === "/configure_waypoint" && state.waypoint) {
      event.preventDefault(); event.stopImmediatePropagation();
      global.lunarInternalInvoke("waypoints", "confirmDelete", JSON.stringify(state.waypoint));
      return;
    }
    if (text !== "Save" && text !== "Create") return;
    const form = formAt(button);
    if (!form) return;
    const request = saveRequest(form);
    if (!request) return;
    event.preventDefault(); event.stopImmediatePropagation();
    if (pending.has(button)) return;
    pending.add(button);
    global.lunarInternalInvoke("playClickSound");
    Promise.resolve(global.lunarInternalInvoke(...request)).then(result => {
      if (succeeded(result) && button.isConnected) form.memoizedProps.onClose();
    }).finally(() => pending.delete(button));
  }, true);
  global.renderhudWaypointsCompat = Object.freeze({ saveRequest, succeeded });
})(window);
