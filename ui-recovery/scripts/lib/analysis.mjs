import { parse } from "@babel/parser";
import { createHash } from "node:crypto";
import { lstat, mkdir, readFile, writeFile } from "node:fs/promises";
import { createRequire } from "node:module";
import path from "node:path";

const ORIGINAL = "original/static/index.js";
const READABLE = "readable/static/index.js";
const PARSER_VERSION = createRequire(import.meta.url)("@babel/parser/package.json").version;
const sha256 = (value) => createHash("sha256").update(value).digest("hex");
const isNode = (value) => value && typeof value.type === "string";
const isFunction = (node) =>
  /^(?:FunctionDeclaration|FunctionExpression|ArrowFunctionExpression|ObjectMethod|ClassMethod|ClassPrivateMethod)$/u.test(node.type);
const isClass = (node) => /^(?:ClassDeclaration|ClassExpression)$/u.test(node.type);
const isCall = (node) => /^(?:CallExpression|OptionalCallExpression)$/u.test(node?.type);
const isMember = (node) => /^(?:MemberExpression|OptionalMemberExpression)$/u.test(node?.type);

// Babel supplies syntax and locations only. This traversal never evaluates source.
function children(node) {
  const result = [];
  for (const key of Object.keys(node)) {
    if (["loc", "extra", "comments", "leadingComments", "trailingComments", "innerComments"].includes(key)) continue;
    const value = node[key];
    if (Array.isArray(value)) {
      for (const child of value) if (isNode(child)) result.push(child);
    } else if (isNode(value)) result.push(value);
  }
  return result;
}

function walk(root, visit) {
  const stack = [root];
  while (stack.length) {
    const node = stack.pop();
    visit(node);
    const next = children(node);
    for (let index = next.length - 1; index >= 0; index--) stack.push(next[index]);
  }
}

function bindings(pattern) {
  const result = [];
  const stack = [pattern];
  while (stack.length) {
    const node = stack.pop();
    if (!node) continue;
    if (node.type === "Identifier") result.push(node);
    else if (node.type === "RestElement") stack.push(node.argument);
    else if (node.type === "AssignmentPattern") stack.push(node.left);
    else if (node.type === "ArrayPattern") stack.push(...node.elements.slice().reverse());
    else if (node.type === "ObjectPattern") {
      for (const property of node.properties.slice().reverse()) {
        stack.push(property.type === "RestElement" ? property.argument : property.value);
      }
    }
  }
  return result;
}

function range(node, source = READABLE) {
  return {
    source,
    start: { line: node.loc.start.line, column: node.loc.start.column, offset: node.start },
    end: { line: node.loc.end.line, column: node.loc.end.column, offset: node.end },
  };
}

function syntax(source, name) {
  try {
    return parse(source, { sourceType: "unambiguous", attachComment: false, errorRecovery: false });
  } catch (error) {
    // Do not include machine paths or source snippets in diagnostics.
    const location = error.loc ? ` at ${error.loc.line}:${error.loc.column}` : "";
    throw new Error(`Unable to parse ${name}${location} (${error.reasonCode ?? "syntax error"})`);
  }
}

function topDeclarations(ast) {
  const result = [];
  for (let statement of ast.program.body) {
    if (/^Export(?:Named|Default)Declaration$/u.test(statement.type)) statement = statement.declaration;
    if (!statement) continue;
    if (statement.type === "VariableDeclaration") {
      for (const declaration of statement.declarations) {
        for (const binding of bindings(declaration.id)) {
          result.push({ symbol: binding.name, kind: statement.kind, node: declaration, binding });
        }
      }
    } else if (["FunctionDeclaration", "ClassDeclaration"].includes(statement.type) && statement.id) {
      result.push({ symbol: statement.id.name, kind: statement.type === "ClassDeclaration" ? "class" : "function", node: statement, binding: statement.id });
    } else if (statement.type === "ImportDeclaration") {
      for (const specifier of statement.specifiers) {
        result.push({ symbol: specifier.local.name, kind: "import", node: statement, binding: specifier.local });
      }
    }
  }
  return result;
}

// Two passes are implicit: populate every lexical scope, then resolve references.
// This handles hoisted declarations and shadowing without running any bundle code.
function context(ast) {
  const parents = new WeakMap();
  const scopes = new WeakMap();
  const bound = new WeakSet();
  const calls = [];
  const classes = [];
  const program = { parent: null, type: "program", names: new Map() };
  function bind(pattern, scope) {
    for (const identifier of bindings(pattern)) {
      bound.add(identifier);
      scope.names.set(identifier.name, identifier);
    }
  }
  const stack = [{ node: ast.program, parent: null, scope: program }];
  while (stack.length) {
    const { node, parent, scope: outer } = stack.pop();
    if (parent) parents.set(node, parent);
    let scope = outer;
    if (node.type === "FunctionDeclaration" || node.type === "ClassDeclaration") bind(node.id, outer);
    if (isFunction(node)) {
      scope = { parent: outer, type: "function", names: new Map() };
      if (node.type === "FunctionExpression") bind(node.id, scope);
      for (const parameter of node.params) bind(parameter, scope);
    } else if (isClass(node)) {
      scope = { parent: outer, type: "class", names: new Map() };
      if (node.type === "ClassExpression") bind(node.id, scope);
      classes.push(node);
    } else if (["BlockStatement", "CatchClause", "ForStatement", "ForInStatement", "ForOfStatement", "SwitchStatement", "StaticBlock"].includes(node.type)) {
      scope = { parent: outer, type: "block", names: new Map() };
      if (node.type === "CatchClause") bind(node.param, scope);
    }
    scopes.set(node, scope);
    if (node.type === "VariableDeclarator") {
      let destination = scope;
      if (parent.kind === "var") {
        while (!["function", "program"].includes(destination.type)) destination = destination.parent;
      }
      bind(node.id, destination);
    }
    if (/^Import.*Specifier$/u.test(node.type)) bind(node.local, scope);
    if (isCall(node)) calls.push(node);
    const next = children(node);
    for (let index = next.length - 1; index >= 0; index--) stack.push({ node: next[index], parent: node, scope });
  }
  function resolve(name, node) {
    for (let scope = scopes.get(node); scope; scope = scope.parent) {
      if (scope.names.has(name)) return scope.names.get(name);
    }
    return null;
  }
  return { parents, scopes, bound, calls, classes, resolve, routeComponents: new Map() };
}

function key(node) {
  if (!node) return null;
  if (!node.computed && node.property?.type === "Identifier") return node.property.name;
  if (node.property?.type === "StringLiteral") return node.property.value;
  if (!node.computed && node.key?.type === "Identifier") return node.key.name;
  if (node.key?.type === "StringLiteral") return node.key.value;
  return null;
}

function reference(node) {
  if (node?.type === "Identifier") return node.name;
  if (isMember(node) && key(node) !== null) {
    const object = reference(node.object);
    return object === null ? null : `${object}.${key(node)}`;
  }
  return null;
}

function literal(node) {
  if (["StringLiteral", "NumericLiteral", "BooleanLiteral", "NullLiteral"].includes(node?.type)) {
    if (node.type === "NumericLiteral" && !Number.isFinite(node.value)) {
      return { kind: "literal", representation: "non-finite-numeric-literal", evidence: range(node) };
    }
    return { kind: "literal", value: node.type === "NullLiteral" ? null : node.value, evidence: range(node) };
  }
  return { kind: "dynamic", syntax: node?.type ?? "missing", evidence: node ? range(node) : null };
}

function property(object, name) {
  if (object?.type !== "ObjectExpression") return null;
  let found = null;
  for (const entry of object.properties) {
    // Later spreads/unknown computed keys may overwrite earlier properties.
    if (entry.type === "SpreadElement" || key(entry) === null) found = null;
    else if (key(entry) === name) found = entry.type === "ObjectProperty" ? entry.value : null;
  }
  return found;
}

function jsx(node) {
  return isCall(node) && isMember(node.callee) && ["jsx", "jsxs", "jsxDEV"].includes(key(node.callee));
}

function enclosingSymbol(node, ctx) {
  for (let current = ctx.parents.get(node); current; current = ctx.parents.get(current)) {
    if (current.type === "VariableDeclarator" && current.id.type === "Identifier" && current.init && (isFunction(current.init) || isClass(current.init))) return current.id.name;
    if ((isFunction(current) || isClass(current)) && current.id) return current.id.name;
    if (["ClassMethod", "ClassPrivateMethod"].includes(current.type)) {
      let owner = ctx.parents.get(current);
      while (owner && !isClass(owner)) owner = ctx.parents.get(owner);
      if (owner?.id) return `${owner.id.name}.${key(current) ?? "<computed>"}`;
    }
  }
  return null;
}

function extractRoutes(ctx) {
  const routes = [];
  for (const call of ctx.calls) {
    if (!jsx(call)) continue;
    const props = call.arguments[1];
    const routePath = property(props, "path");
    const element = property(props, "element");
    if (routePath?.type !== "StringLiteral" || !element) continue;
    const component = jsx(element) ? element.arguments[0] : null;
    const wrapped = jsx(element) ? property(element.arguments[1], "wrapped") : null;
    let wrapper = wrapped ? literal(wrapped) : { kind: "absent" };
    // Recognize exactly the two minifier boolean spellings, not an evaluator.
    if (wrapped?.type === "UnaryExpression" && wrapped.operator === "!" && wrapped.argument.type === "NumericLiteral" && [0, 1].includes(wrapped.argument.value)) {
      wrapper = { kind: "encoded-boolean", value: wrapped.argument.value === 0, encoding: wrapped.argument.value === 0 ? "!0" : "!1", evidence: range(wrapped) };
    }
    const id = `route-${routes.length + 1}`;
    if (component) ctx.routeComponents.set(id, component);
    routes.push({
      id,
      path: routePath.value,
      enclosingSymbol: enclosingSymbol(call, ctx),
      routeComponent: reference(call.arguments[0]),
      component: component ? { symbol: reference(component), syntax: component.type, evidence: range(component) } : null,
      wrapper,
      evidence: { call: range(call), path: range(routePath), element: range(element) },
    });
  }
  return routes;
}

function globalWindowMember(node, name, ctx) {
  return isMember(node) && key(node) === name && node.object.type === "Identifier" && node.object.name === "window" && ctx.resolve("window", node.object) === null;
}

function directBridge(call, ctx) {
  if (globalWindowMember(call.callee, "lunarInternalInvoke", ctx)) return "internal";
  if (isMember(call.callee) && globalWindowMember(call.callee.object, "lunar", ctx)) return "lunar";
  return null;
}

function thisMember(node, name) {
  return isMember(node) && node.object.type === "ThisExpression" && key(node) === name;
}

function classOwner(node, ctx) {
  for (let current = ctx.parents.get(node); current; current = ctx.parents.get(current)) {
    if (["ClassMethod", "ClassPrivateMethod"].includes(current.type)) {
      return { method: current, node: ctx.parents.get(ctx.parents.get(current)) };
    }
    // An ordinary nested function has a different `this`; arrows do not.
    if (isFunction(current) && current.type !== "ArrowFunctionExpression") return null;
    if (isClass(current)) return null;
  }
  return null;
}

function classModel(ctx, declarations) {
  const byNode = new Map();
  const byBinding = new Map();
  const declarationByBinding = new Map(declarations.map((entry) => [entry.binding, entry]));
  for (const node of ctx.classes) {
    const parent = ctx.parents.get(node);
    const binding = node.id ?? (parent?.type === "VariableDeclarator" && parent.id.type === "Identifier" ? parent.id : null);
    const info = { node, binding, symbol: binding?.name ?? null, methods: new Map(), forwarders: new Map(), dispatcher: null, nameAssignment: null, nameWrites: 0, superCall: null };
    for (const member of node.body.body) {
      if (member.type === "ClassMethod" && !member.static && key(member) !== null) info.methods.set(key(member), member);
    }
    byNode.set(node, info);
    if (binding) byBinding.set(binding, info);
  }
  const parentClass = (info) => info.node.superClass?.type === "Identifier" ? byBinding.get(ctx.resolve(info.node.superClass.name, info.node.superClass)) : null;

  for (const call of ctx.calls) {
    const owner = classOwner(call, ctx);
    if (!owner || owner.method.static) continue;
    const info = byNode.get(owner.node);
    if (!info) continue;
    if (call.callee.type === "Super" && owner.method.kind === "constructor") info.superCall = call;
    const target = directBridge(call, ctx);
    if (!target) continue;
    let name = key(owner.method);
    let fn = owner.method;
    let definition = owner.method;
    let linkage = "class-method";
    for (let current = ctx.parents.get(call); current && current !== owner.method; current = ctx.parents.get(current)) {
      if (current.type !== "ArrowFunctionExpression") continue;
      const parent = ctx.parents.get(current);
      if (isCall(parent) && parent.arguments[0]?.type === "ThisExpression" && parent.arguments[1]?.type === "StringLiteral" && parent.arguments[2] === current) {
        name = parent.arguments[1].value;
        fn = current;
        definition = parent;
        // The helper's runtime effects are not assumed or evaluated.
        linkage = "literal-property-callback-candidate";
        break;
      }
      if (parent?.type === "AssignmentExpression" && thisMember(parent.left, key(parent.left)) && parent.right === current) {
        name = key(parent.left);
        fn = current;
        definition = parent;
        linkage = "this-property-assignment";
        break;
      }
    }
    const forwarder = { name, fn, definition, call, target, linkage };
    if (name !== null && name !== "constructor") info.forwarders.set(name, forwarder);
    if (name === "invoke" && target === "internal") {
      const namespaced = thisMember(call.arguments[0], "name");
      const argument = call.arguments[namespaced ? 1 : 0];
      const parameterIndex = fn.params.findIndex((param) => param.type === "Identifier" && param.name === argument?.name && argument?.type === "Identifier");
      if (parameterIndex >= 0) info.dispatcher = { ...forwarder, namespaced, parameterIndex };
    }
  }
  for (const info of byNode.values()) {
    const constructor = info.methods.get("constructor");
    if (!constructor) continue;
    walk(constructor.body, (node) => {
      if (node.type !== "AssignmentExpression" || !thisMember(node.left, "name")) return;
      if (classOwner(node, ctx)?.method !== constructor) return;
      info.nameWrites++;
      if (node.operator !== "=" || node.right.type !== "Identifier") return;
      const index = constructor.params.findIndex((parameter) => parameter.type === "Identifier" && parameter.name === node.right.name);
      if (index >= 0) info.nameAssignment = { parameterIndex: index, node };
    });
  }
  function inherited(info, field, name) {
    const seen = new Set();
    while (info && !seen.has(info)) {
      seen.add(info);
      const value = name ? info[field].get(name) : info[field];
      if (value) return { info, value };
      if (info.methods.has(name ?? "invoke")) return null;
      info = parentClass(info);
    }
    return null;
  }
  function constructorName(info) {
    const seen = new Set();
    let arguments_ = [];
    const evidence = [];
    while (info && !seen.has(info)) {
      seen.add(info);
      const constructor = info.methods.get("constructor");
      if (info.nameWrites > 0) {
        if (info.nameWrites !== 1 || !info.nameAssignment) return null;
        const value = arguments_[info.nameAssignment.parameterIndex];
        return value?.value !== undefined ? { name: value.value, evidence: [...evidence, range(info.nameAssignment.node)] } : null;
      }
      if (constructor) {
        if (!info.superCall) return null;
        const parameters = new Map(constructor.params.map((parameter, index) => [parameter.type === "Identifier" ? parameter.name : null, arguments_[index]]));
        arguments_ = info.superCall.arguments.map((argument) => {
          if (argument.type === "StringLiteral") return { value: argument.value };
          return argument.type === "Identifier" ? parameters.get(argument.name) : undefined;
        });
        evidence.push(range(info.superCall));
      }
      info = parentClass(info);
    }
    return null;
  }
  const instances = new Map();
  for (const declaration of declarations) {
    const init = declaration.node.init;
    if (declaration.kind !== "const" || init?.type !== "NewExpression" || init.callee.type !== "Identifier") continue;
    const info = byBinding.get(ctx.resolve(init.callee.name, init.callee));
    if (info) instances.set(declaration.binding, { info, declaration });
  }
  return { byNode, byBinding, inherited, constructorName, instances, declarationByBinding };
}

function argumentName(node, ctx, objectName = false) {
  if (objectName) node = property(node, "name");
  if (node?.type === "StringLiteral") return { value: node.value, evidence: [range(node)], basis: "string-literal" };
  if (node?.type === "Identifier") {
    const binding = ctx.resolve(node.name, node);
    const declaration = binding && ctx.parents.get(binding);
    const statement = declaration && ctx.parents.get(declaration);
    if (declaration?.type === "VariableDeclarator" && declaration.id === binding && statement?.kind === "const" && declaration.init?.type === "StringLiteral") {
      return { value: declaration.init.value, evidence: [range(node), range(declaration.init)], basis: "const-string-literal-binding" };
    }
  }
  return null;
}

function analyzeBridge(ctx, declarations) {
  const model = classModel(ctx, declarations);
  const lunarMethods = new Map();
  const dynamicLunarCalls = [];
  const internalInvokes = [];
  const nativeMethods = [];
  const eventSubscriptions = [];
  const payloadRequests = [];
  const callRecord = (call) => ({ enclosingSymbol: enclosingSymbol(call, ctx), evidence: range(call), arguments: call.arguments.map(literal) });

  for (const call of ctx.calls) {
    const direct = directBridge(call, ctx);
    let method = null;
    let target = direct;
    let wrapper = null;
    let forwarder = null;
    if (direct === "lunar") {
      method = key(call.callee);
      if (method === null) dynamicLunarCalls.push(callRecord(call));
      else {
        if (!lunarMethods.has(method)) lunarMethods.set(method, []);
        lunarMethods.get(method).push(callRecord(call));
      }
    } else if (direct === "internal") {
      const name = argumentName(call.arguments[0], ctx);
      internalInvokes.push({ ...callRecord(call), nativeMethod: name?.value ?? null, nameEvidence: name });
    } else if (isMember(call.callee) && call.callee.object.type === "Identifier") {
      const receiver = call.callee.object;
      const instance = model.instances.get(ctx.resolve(receiver.name, receiver));
      method = key(call.callee);
      const match = instance && method && model.inherited(instance.info, "forwarders", method);
      if (match) {
        forwarder = match.value;
        target = forwarder.target;
        wrapper = { receiver: receiver.name, classSymbol: instance.info.symbol, method, linkage: forwarder.linkage, evidence: [range(instance.declaration.node), range(forwarder.definition), range(forwarder.call)] };
      }
    }
    if (target === "lunar" && method !== null) {
      const actualMethod = direct ? method : key(forwarder.call.callee);
      if (["subscribe", "unsubscribe", "requestPayload", "unregisterPayload"].includes(actualMethod)) {
        let argumentIndex = 0;
        let objectName = false;
        if (forwarder) {
          const first = forwarder.call.arguments[0];
          objectName = isMember(first) && key(first) === "name";
          const identifier = objectName ? first.object : first;
          argumentIndex = forwarder.fn.params.findIndex((parameter) => parameter.type === "Identifier" && identifier?.type === "Identifier" && parameter.name === identifier.name);
        }
        const name = argumentIndex >= 0 ? argumentName(call.arguments[argumentIndex], ctx, objectName) : null;
        const record = { operation: actualMethod, name: name?.value ?? null, nameEvidence: name, wrapper, ...callRecord(call) };
        (["subscribe", "unsubscribe"].includes(actualMethod) ? eventSubscriptions : payloadRequests).push(record);
      }
    }
    if (!isMember(call.callee) || key(call.callee) !== "invoke") continue;
    let dispatcher;
    let namespace = null;
    let classSymbol = null;
    if (call.callee.object.type === "ThisExpression") {
      const owner = classOwner(call, ctx);
      const info = owner && !owner.method.static && model.byNode.get(owner.node);
      dispatcher = info && model.inherited(info, "dispatcher");
      if (dispatcher?.value.namespaced) namespace = model.constructorName(info);
      classSymbol = info?.symbol ?? null;
    } else if (wrapper && target === "internal") {
      const receiver = call.callee.object;
      const instance = model.instances.get(ctx.resolve(receiver.name, receiver));
      dispatcher = model.inherited(instance.info, "dispatcher");
      classSymbol = instance.info.symbol;
    }
    if (!dispatcher) continue;
    const name = argumentName(call.arguments[dispatcher.value.parameterIndex], ctx);
    nativeMethods.push({
      method: name?.value ?? null,
      nameEvidence: name,
      namespace: namespace?.name ?? null,
      namespaceEvidence: namespace?.evidence ?? [],
      dispatchShape: dispatcher.value.namespaced ? "namespace-then-method" : "method-first",
      classSymbol,
      wrapper,
      dispatchEvidence: [range(dispatcher.value.definition), range(dispatcher.value.call)],
      ...callRecord(call),
    });
  }
  const payloadDefinitions = [];
  for (const info of model.byNode.values()) {
    const name = model.constructorName(info);
    if (name) payloadDefinitions.push({ classSymbol: info.symbol, name: name.name, basis: "literal-constructor-flow-to-this.name; not proof of a payload request", evidence: name.evidence });
  }
  return {
    lunarMethods: [...lunarMethods].sort(([a], [b]) => a < b ? -1 : a > b ? 1 : 0).map(([method, calls]) => ({ method, calls })),
    dynamicLunarCalls,
    internalInvokes,
    nativeMethods,
    payloadDefinitions,
    payloadRequests,
    eventSubscriptions,
  };
}

function isReference(node, parent, ctx) {
  if (node.type !== "Identifier" || ctx.bound.has(node) || !parent) return false;
  if (isMember(parent) && parent.property === node && !parent.computed) return false;
  if (["ObjectProperty", "ObjectMethod", "ClassMethod", "ClassPrivateMethod", "ClassProperty"].includes(parent.type) && parent.key === node && !parent.computed && !(parent.shorthand && parent.value === node)) return false;
  if (["LabeledStatement", "BreakStatement", "ContinueStatement", "MetaProperty", "ImportSpecifier", "ImportDefaultSpecifier", "ImportNamespaceSpecifier"].includes(parent.type)) return false;
  if (parent.type === "ExportSpecifier" && parent.exported === node) return false;
  return true;
}

function dependencies(node, ctx, declarationByBinding) {
  const references = new Map();
  walk(node, (identifier) => {
    if (!isReference(identifier, ctx.parents.get(identifier), ctx)) return;
    const binding = ctx.resolve(identifier.name, identifier);
    if (binding && binding.start >= node.start && binding.end <= node.end) return;
    const declaration = declarationByBinding.get(binding);
    const id = declaration?.id ?? `unbundled:${identifier.name}`;
    if (!references.has(id)) references.set(id, {
      symbol: identifier.name,
      resolution: declaration ? "top-level-declaration" : binding ? "outside-extract-binding" : "unresolved-or-global",
      declarationId: declaration?.id ?? null,
      bundled: false,
      firstReference: range(identifier),
      referenceCount: 0,
    });
    references.get(id).referenceCount++;
  });
  return [...references.values()].sort((a, b) => a.symbol < b.symbol ? -1 : a.symbol > b.symbol ? 1 : 0);
}

function componentExtracts(routes, ctx, declarations, readable) {
  const declarationByBinding = new Map(declarations.map((entry) => [entry.binding, entry]));
  const selected = new Map();
  const skipped = [];
  for (const route of routes) {
    const component = ctx.routeComponents.get(route.id);
    const binding = component?.type === "Identifier" ? ctx.resolve(component.name, component) : null;
    const declaration = declarationByBinding.get(binding);
    if (!declaration || declaration.kind === "import") {
      skipped.push({ routeId: route.id, reason: component?.type === "MemberExpression" ? "member-reference-is-not-a-component-declaration" : "no-top-level-component-declaration" });
      continue;
    }
    if (!selected.has(declaration.id)) selected.set(declaration.id, { declaration, routes: [] });
    selected.get(declaration.id).routes.push(route);
  }
  const files = [];
  const records = [];
  const semanticAliases = [];
  for (const { declaration, routes: related } of selected.values()) {
    const symbol = declaration.symbol;
    const relative = `analysis/components/${declaration.id}-${symbol.replace(/[^A-Za-z0-9_$-]/gu, "_")}.js`;
    const source = readable.slice(declaration.node.start, declaration.node.end);
    files.push({ path: relative, source });
    records.push({
      symbol,
      declarationId: declaration.id,
      routeIds: related.map((route) => route.id),
      path: relative,
      sha256: sha256(source),
      source: range(declaration.node),
      sliceSyntax: declaration.node.type,
      standalone: false,
      dependenciesBundled: false,
      note: declaration.node.type === "VariableDeclarator" ? "Exact declarator fragment; declaration keyword and dependencies are not included." : "Exact declaration slice; dependencies and bundle initialization are not included.",
      dependencies: dependencies(declaration.node, ctx, declarationByBinding),
    });
    const paths = [...new Set(related.map((route) => route.path))].sort((a, b) => a.length - b.length || (a < b ? -1 : a > b ? 1 : 0));
    const words = paths[0].match(/[A-Za-z0-9]+/gu);
    if (words) semanticAliases.push({
      symbol,
      alias: `${words.map((word) => word[0].toUpperCase() + word.slice(1)).join("")}Route`,
      basis: "suggested label derived only from a literal route path; not a recovered original name",
      selectedPath: paths[0],
      routeIds: related.map((route) => route.id),
      evidence: related.map((route) => ({ path: route.evidence.path, component: route.component.evidence })),
    });
  }
  return { files, records, skipped, semanticAliases };
}

function sourceMaps(ast, source, present) {
  const result = [];
  for (const comment of ast.comments ?? []) {
    const match = /^\s*[#@]\s*sourceMappingURL\s*=\s*(\S+)\s*$/u.exec(comment.value);
    if (!match) continue;
    const knownLocal = match[1] === "index.js.map";
    result.push({
      evidence: range(comment, source),
      ...(knownLocal ? { reference: "index.js.map", localFilePresent: present } : { referenceSha256: sha256(match[1]), localFilePresent: null }),
      fetched: false,
      consumed: false,
    });
  }
  return result;
}

function sourceRecord(source, relative) {
  const lines = source.split(/\r\n|[\r\n\u2028\u2029]/u);
  return { path: relative, sha256: sha256(source), bytes: Buffer.byteLength(source), lineCount: lines.length - (lines.at(-1) === "" ? 1 : 0) };
}

/** Pure static analysis. Inputs are source text, never imported or executed. */
export function analyzeSources({ original, readable, bundleId = null, sourceMapFiles = {} }) {
  if (typeof original !== "string" || typeof readable !== "string" || !original.trim() || !readable.trim()) {
    throw new Error("Both original/static/index.js and readable/static/index.js must be nonempty source text");
  }
  const originalAst = syntax(original, ORIGINAL);
  const readableAst = syntax(readable, READABLE);
  const originalDeclarations = topDeclarations(originalAst);
  const declarations = topDeclarations(readableAst);
  if (originalDeclarations.length !== declarations.length || declarations.some((entry, index) => entry.symbol !== originalDeclarations[index].symbol || entry.kind !== originalDeclarations[index].kind || entry.node.type !== originalDeclarations[index].node.type)) {
    throw new Error("Original/readable top-level bindings differ; refusing to claim declaration correspondence");
  }
  const topLevelDeclarations = declarations.map((entry, index) => {
    entry.id = `d${String(index + 1).padStart(5, "0")}`;
    const originalEntry = originalDeclarations[index];
    return {
      id: entry.id,
      symbol: entry.symbol,
      kind: entry.kind,
      original: { declaration: range(originalEntry.node, ORIGINAL), binding: range(originalEntry.binding, ORIGINAL) },
      readable: { declaration: range(entry.node), binding: range(entry.binding) },
    };
  });
  const ctx = context(readableAst);
  const routes = extractRoutes(ctx);
  const extracts = componentExtracts(routes, ctx, declarations, readable);
  const index = {
    schemaVersion: 1,
    bundle: { id: /^[a-f\d]{40}$/u.test(bundleId ?? "") ? bundleId : null },
    analyzer: { parser: "@babel/parser", parserVersion: PARSER_VERSION, traversal: "own lexical AST traversal", executesSource: false, evaluatesExpressions: false },
    locations: { lineBase: 1, columnBase: 0, offsetUnit: "utf16-code-unit", endExclusive: true, pathsRelativeTo: "bundle" },
    sources: [sourceRecord(original, ORIGINAL), sourceRecord(readable, READABLE)],
    fidelity: {
      originalSymbolNamesRecovered: false,
      sourceMapsConsumed: false,
      declarationCorrespondence: "Identical top-level binding symbol, kind, syntax type and source order; not a source-map mapping or a semantic-equivalence proof.",
      inferenceBoundary: "Literal syntax and explicit binding/inheritance/forwarding evidence only. Dynamic values remain unresolved. Literal-property-callback links are syntactic candidates; helper runtime effects are not assumed.",
      extraction: "Exact readable source slices, not standalone modules. Dependencies are indexed but unbundled; no source is renamed or rewritten.",
    },
    sourceMaps: [
      ...sourceMaps(originalAst, ORIGINAL, sourceMapFiles[ORIGINAL] === true),
      ...sourceMaps(readableAst, READABLE, sourceMapFiles[READABLE] === true),
    ],
    topLevelDeclarations,
    routes,
    bridge: analyzeBridge(ctx, declarations),
    semanticAliases: extracts.semanticAliases,
    extracts: extracts.records,
    skippedExtracts: extracts.skipped,
  };
  return { index, extracts: extracts.files };
}

async function existing(location) {
  try {
    return await lstat(location);
  } catch (error) {
    if (error.code === "ENOENT") return null;
    throw error;
  }
}

async function directory(location, label, optional = false) {
  const stat = await existing(location);
  if ((!stat && !optional) || (stat && (!stat.isDirectory() || stat.isSymbolicLink()))) {
    throw new Error(`${label} must be a regular directory, not a symbolic link/junction`);
  }
}

async function safeFile(location, label, optional = false) {
  const stat = await existing(location);
  if ((!stat && !optional) || (stat && (!stat.isFile() || stat.isSymbolicLink() || stat.nlink !== 1))) {
    throw new Error(`${label} must be a regular, non-linked file`);
  }
  return stat;
}

/** Reads only the two public JS files; writes only bundle/analysis artifacts. */
export async function analyzeBundle({ bundle }) {
  if (typeof bundle !== "string" || !bundle) throw new Error("A --bundle directory is required");
  const root = path.resolve(bundle);
  await directory(root, "Bundle");
  const texts = {};
  const sourceMapFiles = {};
  for (const relative of [ORIGINAL, READABLE]) {
    await directory(path.join(root, relative.split("/")[0]), relative.split("/")[0]);
    await directory(path.join(root, path.posix.dirname(relative)), path.posix.dirname(relative));
    const file = path.join(root, relative);
    await safeFile(file, relative);
    const bytes = await readFile(file);
    try {
      texts[relative] = new TextDecoder("utf-8", { fatal: true, ignoreBOM: true }).decode(bytes);
    } catch {
      throw new Error(`${relative} is not valid UTF-8`);
    }
    const mapStat = await existing(`${file}.map`);
    sourceMapFiles[relative] = mapStat?.isFile() === true && !mapStat.isSymbolicLink();
  }
  const result = analyzeSources({ original: texts[ORIGINAL], readable: texts[READABLE], bundleId: path.basename(root), sourceMapFiles });
  const output = path.join(root, "analysis");
  const components = path.join(output, "components");
  await directory(output, "analysis", true);
  await directory(components, "analysis/components", true);
  const outputs = [
    ...result.extracts,
    { path: "analysis/index.json", source: `${JSON.stringify(result.index, null, 2)}\n` },
  ];
  for (const file of outputs) await safeFile(path.join(root, file.path), file.path, true);
  await mkdir(components, { recursive: true });
  for (const file of outputs) await writeFile(path.join(root, file.path), file.source, "utf8");
  return result.index;
}
