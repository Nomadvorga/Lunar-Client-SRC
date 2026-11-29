import { createHash, randomUUID } from "node:crypto";
import { lstat, mkdir, readFile, readdir, rename, rm, writeFile } from "node:fs/promises";
import path from "node:path";
import { fileURLToPath } from "node:url";

export const JAVA_PREFIX = "com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";
const MAIN = "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";
const ROUTE = "CRRRHIIOROHIIOHRHHHRHOHIHCROHC";
const BRIDGE = "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC";
const PROVIDERS = "OOOIOHCCCRHHIIRHHIORRIOIRORICO";
export const JAVA_FILES = Object.freeze({
  main: `${JAVA_PREFIX}/${MAIN}.java`,
  bootstrap: `${JAVA_PREFIX}/${ROUTE}/${ROUTE}.java`,
  registry: `${JAVA_PREFIX}/${BRIDGE}/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java`,
  routes: `${JAVA_PREFIX}/${BRIDGE}/${ROUTE}.java`,
  overlays: `${JAVA_PREFIX}/${BRIDGE}/${MAIN}.java`,
  button: `${JAVA_PREFIX}/${PROVIDERS}/${MAIN}.java`,
  buttonRegistry: `${JAVA_PREFIX}/${PROVIDERS}/${BRIDGE}.java`,
});
export const PROJECT_ROOT = fileURLToPath(new URL("../../", import.meta.url));
export const LIMITATIONS = Object.freeze([
  "Lexical evidence from authorized decompiled Java, not a Java parser, compiler, type checker or runtime trace. No Java, JavaScript, JAR, system property or user configuration is executed/read as runtime state.",
  "Only .java files beneath the named bridge prefix and explicitly referenced provider .java files are read. Symlinks are rejected; non-Java files, logs, tokens and user data are not opened.",
  "Ordinary Java string/character literals and comments are tokenized. Text blocks, Unicode escapes outside literals, and Unicode escapes producing quotes, backslashes or line terminators are unsupported and cause an explicit error rather than guessed evidence.",
  "Only direct string literals (with optional casts/parentheses) are values. Concatenations, variable/constant propagation, reflection, inheritance, wildcard imports, nested-class resolution and conditional execution are not resolved.",
  "Provider names come only from literal keys in ImmutableMap.builder().put(...).build() chains in the supplied registry. Source references require an existing file with a matching package and top-level class declaration; absent sources remain null.",
  "Routes/overlays are literal builder setter arguments on top-level public static final instances of the route/overlay class. Getter and setter source references are retained; this does not establish which routes are active.",
  "The bootstrap is the exact decoded literal passed to evalNoResult with a literal .replace(\"{READY}\", ...) suffix. {READY} is preserved, not substituted or evaluated; the .txt artifact is intentionally a non-executed template.",
  "Home button IDs are literal calls to the available shared model's id builder setter; supporting constructor/getter/serialization evidence is included. JSON field call sites may be conditional, buttons may be filtered/extended at runtime, and icon ordinals are not inferred.",
  "CallbackJS entries cover annotations in the scanned source scope; only annotations in the bridge registry are counted as bridgeCallbacks. An annotation alone does not prove that a provider or callback is registered/active at runtime.",
  "No claim is made about a UI asset folder, Minecraft version, complete provider schema, or original unobfuscated class names.",
]);

const digest = (value) => createHash("sha256").update(value).digest("hex");
const compare = (a, b) => a < b ? -1 : a > b ? 1 : 0;
const identifier = (value) => /^[A-Za-z_$][\w$]*$/u.test(value ?? "");

// Java escapes, not JSON or JavaScript escapes. Do not use eval/Function/VM.
export function decodeJavaStringLiteral(literal) {
  const quote = literal[0];
  if (!["\"", "'"].includes(quote) || literal.at(-1) !== quote || literal.startsWith('"""')) {
    throw new Error("Expected an ordinary Java quoted literal (text blocks unsupported)");
  }
  let value = "";
  const end = literal.length - 1;
  const escapes = { b: "\b", t: "\t", n: "\n", f: "\f", r: "\r", s: " ", '"': '"', "'": "'", "\\": "\\" };
  for (let i = 1; i < end; i++) {
    const char = literal[i];
    if (char === quote || char === "\n" || char === "\r") throw new Error("Unescaped quote or newline in Java literal");
    if (char !== "\\") { value += char; continue; }
    const escape = literal[++i];
    if (i >= end) throw new Error("Truncated Java escape");
    if (escape === "u") {
      while (literal[i + 1] === "u") i++;
      const hex = literal.slice(i + 1, i + 5);
      if (!/^[0-9a-fA-F]{4}$/u.test(hex)) throw new Error("Invalid Java Unicode escape");
      const decoded = String.fromCharCode(Number.parseInt(hex, 16));
      if (['"', "'", "\\", "\r", "\n"].includes(decoded)) throw new Error("Structural Java Unicode escape unsupported");
      value += decoded;
      i += 4;
    } else if (/[0-7]/u.test(escape)) {
      let octal = escape;
      const max = /[0-3]/u.test(escape) ? 3 : 2;
      while (octal.length < max && i + 1 < end && /[0-7]/u.test(literal[i + 1])) octal += literal[++i];
      value += String.fromCharCode(Number.parseInt(octal, 8));
    } else if (Object.hasOwn(escapes, escape)) value += escapes[escape];
    else throw new Error(`Unsupported Java escape: \\${escape}`);
  }
  if (quote === "'" && value.length !== 1) throw new Error("Invalid Java character literal");
  return value;
}

function lex(text, file) {
  const tokens = [];
  for (let i = 0; i < text.length;) {
    const start = i;
    const char = text[i];
    if (/\s/u.test(char)) { i++; continue; }
    // Java Unicode translation precedes comment recognition, so even comments
    // containing an eligible Unicode escape cannot safely be ignored here.
    if (text.startsWith("//", i) || text.startsWith("/*", i)) {
      const block = text[i + 1] === "*";
      let end = block ? text.indexOf("*/", i + 2) : text.slice(i).search(/[\r\n]/u);
      if (block && end < 0) throw new Error(`${file}: unterminated comment`);
      end = block ? end + 2 : end < 0 ? text.length : i + end;
      if (/\\u/u.test(text.slice(i, end))) throw new Error(`${file}: Unicode escape in comment unsupported`);
      i = end;
      continue;
    }
    if (char === '"' || char === "'") {
      if (text.startsWith('"""', i)) throw new Error(`${file}: Java text blocks unsupported`);
      i++;
      while (i < text.length && text[i] !== char) {
        if (text[i] === "\\") i += 2;
        else i++;
      }
      if (i >= text.length) throw new Error(`${file}: unterminated literal`);
      i++;
      const raw = text.slice(start, i);
      tokens.push({ text: raw, value: decodeJavaStringLiteral(raw), kind: char === '"' ? "string" : "char", start, end: i });
      continue;
    }
    if (char === "\\" && text[i + 1] === "u") throw new Error(`${file}: Unicode escape outside literal unsupported`);
    if (/[A-Za-z_$]/u.test(char)) {
      while (i < text.length && /[\w$]/u.test(text[i])) i++;
    } else i++;
    tokens.push({ text: text.slice(start, i), start, end: i, kind: "code" });
  }
  return tokens;
}

function source(file, input) {
  const bytes = Buffer.isBuffer(input) ? input : Buffer.from(input, "utf8");
  const text = bytes.toString("utf8");
  if (!Buffer.from(text, "utf8").equals(bytes)) throw new Error(`${file}: invalid UTF-8`);
  const tokens = lex(text, file);
  const pairs = new Map();
  const stack = [];
  for (const [i, token] of tokens.entries()) {
    if (["(", "[", "{"].includes(token.text)) stack.push(i);
    if ([")", "]", "}"].includes(token.text)) {
      const open = stack.pop();
      if (open === undefined || "([{".indexOf(tokens[open].text) !== ")]}".indexOf(token.text)) {
        throw new Error(`${file}: unbalanced Java delimiters`);
      }
      pairs.set(open, i);
      pairs.set(i, open);
    }
  }
  if (stack.length) throw new Error(`${file}: unbalanced Java delimiters`);
  const lines = [0];
  for (const match of text.matchAll(/\r\n|\r|\n/gu)) lines.push(match.index + match[0].length);
  const position = (offset) => {
    let lo = 0;
    let hi = lines.length;
    while (lo + 1 < hi) {
      const mid = (lo + hi) >>> 1;
      if (lines[mid] <= offset) lo = mid;
      else hi = mid;
    }
    return { line: lo + 1, column: offset - lines[lo] + 1, offset };
  };
  const sha256 = digest(bytes);
  const ref = (start, end = start) => ({ file, sha256, start: position(tokens[start].start), end: position(tokens[end].end) });
  const raw = (start, end) => text.slice(tokens[start].start, tokens[end].end);
  let packageName = "";
  const imports = new Map();
  // Only the top-level declaration is used for file resolution.
  const declarations = [];
  let depth = 0;
  for (let i = 0; i < tokens.length; i++) {
    if (depth === 0 && ["package", "import"].includes(tokens[i].text)) {
      let end = i + 1;
      while (end < tokens.length && tokens[end].text !== ";") end++;
      const name = tokens.slice(i + 1, end).map((token) => token.text).join("");
      if (/^[A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*)*$/u.test(name)) {
        if (tokens[i].text === "package") packageName = name;
        else {
          const simple = name.split(".").at(-1);
          imports.set(simple, imports.has(simple) ? null : name);
        }
      }
    }
    if (depth === 0 && ["class", "interface", "enum", "record"].includes(tokens[i].text) && identifier(tokens[i + 1]?.text)) {
      declarations.push({ name: `${packageName}.${tokens[i + 1].text}`, evidence: ref(i, i + 1) });
    }
    if (tokens[i].text === "{") depth++;
    if (tokens[i].text === "}") depth--;
  }
  return { file, text, tokens, pairs, sha256, bytes: bytes.length, ref, raw, packageName, imports, declarations };
}

function argumentsAt(src, open) {
  const close = src.pairs.get(open);
  if (close === undefined) return [];
  const args = [];
  let start = open + 1;
  for (let i = start; i < close; i++) {
    if (["(", "[", "{"].includes(src.tokens[i].text)) i = src.pairs.get(i);
    else if (src.tokens[i].text === ",") { args.push([start, i - 1]); start = i + 1; }
  }
  if (start < close) args.push([start, close - 1]);
  return args;
}

function literalAt(src, range) {
  if (!range) return null;
  let [start, end] = range;
  while (start < end && src.tokens[start].text === "(") {
    const close = src.pairs.get(start);
    if (close === end) { start++; end--; }
    else if (close === start + 2 && ["Object", "String", "CharSequence"].includes(src.tokens[start + 1].text)) start = close + 1;
    else break;
  }
  return start === end && src.tokens[start]?.kind === "string" ? { value: src.tokens[start].value, evidence: src.ref(start) } : null;
}

function methods(src) {
  const result = [];
  const t = src.tokens;
  for (let i = 1; i < t.length; i++) {
    if (t[i].text !== "(" || !identifier(t[i - 1].text) || t[i - 2]?.text === ".") continue;
    const close = src.pairs.get(i);
    if (t[close + 1]?.text !== "{") continue;
    if (["if", "for", "while", "switch", "catch", "synchronized", "try"].includes(t[i - 1].text)) continue;
    let start = i - 1;
    while (start > 0 && ![";", "{", "}"].includes(t[start - 1].text)) start--;
    const end = src.pairs.get(close + 1);
    result.push({ name: t[i - 1].text, nameIndex: i - 1, start, open: i, body: close + 1, end, evidence: src.ref(start, end) });
  }
  return result;
}

function calls(src, name, start = 0, end = src.tokens.length - 1) {
  const result = [];
  for (let i = start; i <= end; i++) {
    if (src.tokens[i].text === name && src.tokens[i + 1]?.text === "(" && src.tokens[i - 1]?.text === ".") {
      const close = src.pairs.get(i + 1);
      result.push({ index: i, end: close, args: argumentsAt(src, i + 1), evidence: src.ref(i, close) });
    }
  }
  return result;
}

function setterMethods(src, field) {
  return methods(src).filter((method) => {
    const args = argumentsAt(src, method.open);
    if (args.length !== 1) return false;
    const [a, b] = args[0];
    if (src.tokens[b - 1]?.text !== "String" || !identifier(src.tokens[b]?.text)) return false;
    const body = src.tokens.slice(method.body + 1, method.end).map((token) => token.text).join(" ");
    return a <= b && body.includes(`this . ${field} = ${src.tokens[b].text} ;`) && body.split(`this . ${field} =`).length === 2 && body.endsWith("return this ;");
  });
}

function jsonFields(src, start = 0, end = src.tokens.length - 1) {
  const receivers = new Set();
  for (let i = start; i + 4 <= end; i++) {
    if (src.tokens[i].text === "JsonObject" && identifier(src.tokens[i + 1].text) && src.tokens[i + 2].text === "=" && src.tokens[i + 3].text === "new" && src.tokens[i + 4].text === "JsonObject") receivers.add(src.tokens[i + 1].text);
  }
  return ["add", "addProperty"].flatMap((method) => calls(src, method, start, end).flatMap((call) => {
    if (!receivers.has(src.tokens[call.index - 2]?.text)) return [];
    const key = literalAt(src, call.args[0]);
    if (!key || call.args.length !== 2) return [];
    return [{ name: key.value, method, valueJava: src.raw(...call.args[1]), evidence: call.evidence }];
  })).sort((a, b) => a.evidence.start.offset - b.evidence.start.offset);
}

function providerRegistry(src, resolveClass, diagnostics) {
  const providers = [];
  const t = src.tokens;
  for (let i = 0; i < t.length; i++) {
    if (t[i].text !== "ImmutableMap" || t[i + 1]?.text !== "." || t[i + 2]?.text !== "builder" || t[i + 3]?.text !== "(") continue;
    if (argumentsAt(src, i + 3).length) continue;
    let cursor = src.pairs.get(i + 3) + 1;
    const entries = [];
    while (t[cursor]?.text === "." && identifier(t[cursor + 1]?.text) && t[cursor + 2]?.text === "(") {
      const method = t[cursor + 1].text;
      const close = src.pairs.get(cursor + 2);
      const args = argumentsAt(src, cursor + 2);
      if (method === "build" && !args.length) { providers.push(...entries); break; }
      if (method !== "put" || args.length !== 2) break;
      const key = literalAt(src, args[0]);
      const classLiterals = [];
      for (let j = args[1][0]; j <= args[1][1]; j++) {
        if (t[j].text !== "class" || t[j - 1]?.text !== ".") continue;
        let start = j - 2;
        while (start >= args[1][0] + 2 && t[start - 1].text === "." && identifier(t[start - 2].text)) start -= 2;
        if (identifier(t[start]?.text)) classLiterals.push({ name: t.slice(start, j - 1).map((token) => token.text).join(""), evidence: src.ref(start, j) });
      }
      if (key) {
        const classLiteral = classLiterals.length === 1 ? classLiterals[0] : null;
        const resolved = classLiteral ? resolveClass(src, classLiteral.name) : { qualifiedName: null, source: null };
        entries.push({ name: key.value, evidence: src.ref(cursor + 1, close), nameEvidence: key.evidence, classLiteral, ...resolved });
        if (!classLiteral) diagnostics.push({ kind: "unresolved-provider-class", name: key.value, evidence: src.ref(cursor + 1, close) });
      } else diagnostics.push({ kind: "nonliteral-provider-key", evidence: src.ref(cursor + 1, close) });
      cursor = close + 1;
    }
  }
  return providers;
}

function routesOrOverlays(src, type, field, getterName, diagnostics) {
  const setterList = setterMethods(src, field);
  const getter = methods(src).find((method) => method.name === getterName);
  const entries = [];
  const t = src.tokens;
  let depth = 0;
  for (let i = 0; i < t.length; i++) {
    if (t[i].text === "{") depth++;
    if (t[i].text === "}") depth--;
    if (depth !== 1 || t.slice(i, i + 4).map((token) => token.text).join(" ") !== `public static final ${type}` || t[i + 5]?.text !== "=") continue;
    let end = i + 6;
    while (end < t.length && t[end].text !== ";") {
      if (["(", "[", "{"].includes(t[end].text)) end = src.pairs.get(end);
      end++;
    }
    const found = setterList.flatMap((setter) => calls(src, setter.name, i + 6, end).map((call) => ({ setter, call })));
    const literal = found.length === 1 && found[0].call.args.length === 1 ? literalAt(src, found[0].call.args[0]) : null;
    if (literal && getter) entries.push({ [field]: literal.value, symbol: t[i + 4].text, evidence: src.ref(i, end), literalEvidence: literal.evidence, setter: found[0].setter.evidence, getter: getter.evidence });
    else diagnostics.push({ kind: `unresolved-${field}-literal`, symbol: t[i + 4].text, evidence: src.ref(i, end) });
    i = end;
  }
  return entries;
}

function callbacks(src, diagnostics) {
  const result = [];
  const declarations = methods(src);
  for (let i = 0; i < src.tokens.length; i++) {
    if (src.tokens[i].text !== "@") continue;
    let open = i + 1;
    while (identifier(src.tokens[open]?.text) || src.tokens[open]?.text === ".") open++;
    const annotation = src.tokens.slice(i + 1, open).map((token) => token.text).join("");
    if (!["CallbackJS", "com.moonsworth.webosr.javascript.CallbackJS"].includes(annotation) || src.tokens[open]?.text !== "(") continue;
    const close = src.pairs.get(open);
    const values = argumentsAt(src, open).flatMap(([a, b]) => {
      const range = src.tokens[a]?.text === "value" && src.tokens[a + 1]?.text === "=" ? [a + 2, b] : a === open + 1 ? [a, b] : null;
      const value = range && literalAt(src, range);
      return value ? [value] : [];
    });
    const method = declarations.find((entry) => entry.nameIndex > close);
    if (values.length === 1 && method && method.start <= i) result.push({ name: values[0].value, javaMethod: method.name, evidence: src.ref(i, close), declaration: method.evidence });
    else diagnostics.push({ kind: "unresolved-CallbackJS", evidence: src.ref(i, close) });
  }
  return result;
}

function bootstrapTemplate(src) {
  const matches = calls(src, "evalNoResult").flatMap((call) => {
    if (call.args.length !== 1) return [];
    const [a, b] = call.args[0];
    const t = src.tokens;
    if (t[a]?.kind !== "string" || t[a + 1]?.text !== "." || t[a + 2]?.text !== "replace" || t[a + 3]?.text !== "(" || src.pairs.get(a + 3) !== b) return [];
    const args = argumentsAt(src, a + 3);
    if (args.length !== 2 || literalAt(src, args[0])?.value !== "{READY}" || !t[a].value.includes("{READY}")) return [];
    return [{ text: t[a].value, evidence: src.ref(a), call: call.evidence, readyExpressionJava: src.raw(...args[1]) }];
  });
  if (matches.length !== 1) throw new Error(`Expected exactly one literal {READY} bootstrap in ${src.file}; found ${matches.length}`);
  return { ...matches[0], sha256: digest(matches[0].text), bytes: Buffer.byteLength(matches[0].text), evaluated: false, readyPlaceholder: "{READY}", artifact: "lunar-bootstrap.template.js.txt" };
}

function webosr(src) {
  const properties = [];
  for (const name of ["getProperty", "getBoolean"]) {
    for (const call of calls(src, name)) {
      if (!['System', 'Boolean'].includes(src.tokens[call.index - 2]?.text)) continue;
      const key = literalAt(src, call.args[0]);
      if (!key?.value.startsWith("lunar.webosr.")) continue;
      const fallback = literalAt(src, call.args[1]);
      properties.push({ name: key.value, api: `${src.tokens[call.index - 2].text}.${name}`, defaultLiteral: fallback?.value ?? null, evidence: call.evidence });
    }
  }
  properties.sort((a, b) => a.evidence.start.offset - b.evidence.start.offset);
  const doubles = methods(src).filter((method) => src.tokens.slice(method.start, method.nameIndex).map((token) => token.text).join(" ").endsWith("public static double"));
  const pending = ["getScale"];
  const seen = new Set();
  const scaleMethods = [];
  while (pending.length) {
    const name = pending.shift();
    if (seen.has(name)) continue;
    seen.add(name);
    const method = doubles.find((entry) => entry.name === name);
    if (!method) continue;
    scaleMethods.push({ name, java: src.raw(method.start, method.end), evidence: method.evidence });
    for (const candidate of doubles) if (calls(src, candidate.name, method.body, method.end).length) pending.push(candidate.name);
  }
  return { properties, scale: { evaluated: false, methods: scaleMethods } };
}

function homeEvidence(provider, sources) {
  const src = provider?.source && sources.get(provider.source.file);
  const model = sources.get(JAVA_FILES.button);
  const registry = sources.get(JAVA_FILES.buttonRegistry);
  if (!src) return { provider: provider ?? null, buttonIds: [], fields: [], model: null };
  const setters = model ? setterMethods(model, "id") : [];
  const modelName = model?.declarations[0]?.name;
  const buttonIds = setters.flatMap((setter) => calls(src, setter.name).flatMap((call) => {
    // Direct Model.factory().id("literal") only, not arbitrary same-named calls.
    const close = call.index - 2;
    const open = src.pairs.get(close);
    if (src.tokens[close]?.text !== ")" || open !== close - 1 || src.tokens[open - 2]?.text !== ".") return [];
    let start = open - 3;
    while (start >= 2 && src.tokens[start - 1].text === "." && identifier(src.tokens[start - 2].text)) start -= 2;
    const receiver = src.tokens.slice(start, open - 2).map((token) => token.text).join("");
    const qualifiedReceiver = src.imports.get(receiver) ?? (receiver.includes(".") ? receiver : `${src.packageName}.${receiver}`);
    const value = call.args.length === 1 && literalAt(src, call.args[0]);
    if (!value || qualifiedReceiver !== modelName) return [];
    return [{ id: value.value, evidence: call.evidence, setter: setter.evidence }];
  })).sort((a, b) => a.evidence.start.offset - b.evidence.start.offset);
  const provide = model && methods(model).find((method) => method.name === "provide");
  return {
    provider,
    buttonIds,
    fields: jsonFields(src),
    languagePath: methods(src).filter((method) => method.name === "getLanguagePath").map((method) => ({ java: src.raw(method.start, method.end), evidence: method.evidence })),
    model: model ? {
      source: model.declarations[0]?.evidence ?? null,
      fields: provide ? jsonFields(model, provide.body, provide.end) : [],
      idSetters: setters.map((method) => ({ java: model.raw(method.start, method.end), evidence: method.evidence })),
      // Preserve the linking constructor/build/getId evidence without interpreting it.
      idLinks: methods(model).filter((method) => method.name === "getId" || method.name === MAIN || (model.raw(method.body, method.end).includes("this.id") && model.raw(method.body, method.end).includes(`new ${MAIN}(`))).map((method) => ({ java: model.raw(method.start, method.end), evidence: method.evidence })),
    } : null,
    clickDispatch: registry ? methods(registry).filter((method) => registry.raw(method.body, method.end).includes(".getId()") || registry.raw(method.body, method.end).includes(".containsKey(")).map((method) => ({ java: registry.raw(method.start, method.end), evidence: method.evidence })) : [],
  };
}

/** Pure extraction; keys are source-root-relative POSIX Java filenames. */
export function analyzeJavaSources(files) {
  const entries = files instanceof Map ? [...files] : Object.entries(files);
  const sources = new Map(entries.sort(([a], [b]) => compare(a, b)).map(([file, input]) => {
    if (!portableRelative(file) || !file.endsWith(".java")) throw new Error(`Expected source-relative Java file: ${file}`);
    return [file, source(file, input)];
  }));
  for (const role of ["main", "bootstrap", "registry", "routes", "overlays"]) {
    if (!sources.has(JAVA_FILES[role])) throw new Error(`Missing required Java source (${role}): ${JAVA_FILES[role]}`);
  }
  const classes = new Map();
  for (const src of sources.values()) for (const declaration of src.declarations) {
    classes.set(declaration.name, classes.has(declaration.name) ? null : declaration.evidence);
  }
  const resolveClass = (src, name) => {
    const qualifiedName = name.includes(".") ? name : src.imports.has(name) ? src.imports.get(name) : classes.has(`${src.packageName}.${name}`) ? `${src.packageName}.${name}` : null;
    return { qualifiedName, source: classes.get(qualifiedName) ?? null };
  };
  const diagnostics = [];
  const providers = providerRegistry(sources.get(JAVA_FILES.registry), resolveClass, diagnostics);
  const result = {
    schemaVersion: 1,
    sourcePathBase: "Paths are relative to the --sources decompiled Java root; lines/columns are 1-based, offsets are UTF-16 and end-exclusive. SHA-256 hashes cover original file bytes.",
    scope: JAVA_PREFIX,
    limitations: [...LIMITATIONS],
    sources: [...sources.values()].map((src) => ({ file: src.file, sha256: src.sha256, bytes: src.bytes })),
    webosr: webosr(sources.get(JAVA_FILES.main)),
    bootstrap: bootstrapTemplate(sources.get(JAVA_FILES.bootstrap)),
    callbacks: [...sources.values()].flatMap((src) => callbacks(src, diagnostics)),
    providers,
    routes: routesOrOverlays(sources.get(JAVA_FILES.routes), ROUTE, "path", "getPath", diagnostics),
    overlays: routesOrOverlays(sources.get(JAVA_FILES.overlays), MAIN, "id", "getId", diagnostics),
    homeButtons: homeEvidence(providers.find((provider) => provider.name === "homeButtons"), sources),
    diagnostics,
  };
  result.counts = {
    sourceFiles: result.sources.length,
    callbacks: result.callbacks.length,
    callbackNames: new Set(result.callbacks.map((entry) => entry.name)).size,
    bridgeCallbacks: result.callbacks.filter((entry) => entry.evidence.file === JAVA_FILES.registry).length,
    providers: providers.length,
    providersWithSource: providers.filter((entry) => entry.source).length,
    routes: result.routes.length,
    overlays: result.overlays.length,
    homeButtonIds: result.homeButtons.buttonIds.length,
    diagnostics: diagnostics.length,
  };
  return result;
}

function portableRelative(value) {
  return typeof value === "string" && value.length > 0 && !/^[A-Za-z]:|^[\\/]|[\\\0]/u.test(value) && value.split("/").every((part) => part && part !== "." && part !== "..");
}

async function noSymlinks(absolute, allowMissing = false) {
  const root = path.parse(absolute).root;
  let current = root;
  for (const part of path.relative(root, absolute).split(path.sep)) {
    if (!part) continue;
    current = path.join(current, part);
    let stat;
    try { stat = await lstat(current); }
    catch (error) { if (allowMissing && error.code === "ENOENT") return; throw error; }
    if (stat.isSymbolicLink()) throw new Error(`Symlinks are unsupported: ${part}`);
  }
}

function classSourceCandidates(src, literalName) {
  const qualified = literalName.includes(".") ? literalName : src.imports.get(literalName) ?? `${src.packageName}.${literalName}`;
  return qualified && /^[A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*)+$/u.test(qualified) ? [`${qualified.replaceAll(".", "/")}.java`] : [];
}

async function readSources(root) {
  await noSymlinks(root);
  const files = new Map();
  async function walk(relative) {
    const absolute = path.join(root, ...relative.split("/"));
    await noSymlinks(absolute);
    const entries = (await readdir(absolute, { withFileTypes: true })).sort((a, b) => compare(a.name, b.name));
    for (const entry of entries) {
      const file = `${relative}/${entry.name}`;
      if (entry.isSymbolicLink()) throw new Error(`Symlink in Java scope: ${file}`);
      if (entry.isDirectory()) await walk(file);
      else if (entry.isFile() && entry.name.endsWith(".java")) files.set(file, await readFile(path.join(absolute, entry.name)));
    }
  }
  await walk(JAVA_PREFIX);
  const registryBytes = files.get(JAVA_FILES.registry);
  if (!registryBytes) return files;
  const registry = source(JAVA_FILES.registry, registryBytes);
  const candidates = new Set();
  providerRegistry(registry, (src, name) => {
    for (const file of classSourceCandidates(src, name)) candidates.add(file);
    return { qualifiedName: null, source: null };
  }, []);
  for (const file of [...candidates].sort(compare)) {
    if (files.has(file)) continue;
    const absolute = path.join(root, ...file.split("/"));
    try {
      await noSymlinks(absolute);
      const stat = await lstat(absolute);
      if (!stat.isFile()) continue;
      files.set(file, await readFile(absolute));
    } catch (error) { if (error.code !== "ENOENT") throw error; }
  }
  return files;
}

const contains = (parent, child) => {
  const relative = path.relative(parent, child);
  return relative === "" || (!path.isAbsolute(relative) && relative !== ".." && !relative.startsWith(`..${path.sep}`));
};

function markdown(evidence) {
  const location = (ref) => ref ? `\`${ref.file.replace(`${JAVA_PREFIX}/`, "$BRIDGE/")}:${ref.start.line}\`` : "unavailable";
  const names = (entries, key) => entries.map((entry) => `\`${entry[key]}\``).join(", ") || "unavailable";
  const bridgeCallbacks = evidence.callbacks.filter((entry) => entry.evidence.file === JAVA_FILES.registry);
  const lines = [
    "# Java-to-web bridge evidence", "",
    "Generated by `node scripts/java-bridge.mjs`. Source paths are relative to the decompiled Java root. Full file hashes and exact source ranges are in `java-bridge.json`.", "",
    `\`$BRIDGE\` = \`${JAVA_PREFIX}\`.`, "",
    `Sources: ${evidence.counts.sourceFiles}; CallbackJS annotation sites/names: ${evidence.counts.callbacks}/${evidence.counts.callbackNames} (${evidence.counts.bridgeCallbacks} in bridge registry); providers: ${evidence.counts.providers} (${evidence.counts.providersWithSource} with source); routes: ${evidence.counts.routes}; overlays: ${evidence.counts.overlays}; diagnostics: ${evidence.counts.diagnostics}.`, "",
    "## WebOSR", "",
    ...evidence.webosr.properties.map((entry) => `- \`${entry.name}\`: literal default ${entry.defaultLiteral === null ? "not supplied" : `\`${entry.defaultLiteral}\``} — ${location(entry.evidence)}.`),
    `Scale is runtime-dependent and unevaluated. Captured methods: ${names(evidence.webosr.scale.methods, "name")}.`, "",
    "## Bootstrap", "",
    `Exact decoded literal: \`lunar-bootstrap.template.js.txt\` (${evidence.bootstrap.bytes} bytes, SHA-256 \`${evidence.bootstrap.sha256}\`). {READY} is preserved and not evaluated.`,
    `Source: ${location(evidence.bootstrap.evidence)}.`, "",
    "## homeButtons", "",
    `Literal class: \`${evidence.homeButtons.provider?.classLiteral?.name ?? "unavailable"}\`.`,
    `Available source: ${location(evidence.homeButtons.provider?.source)}.`, "",
    ...evidence.homeButtons.buttonIds.map((entry) => `- \`${entry.id}\` — ${location(entry.evidence)}`), "",
    `Provider JSON keys: ${[...new Set(evidence.homeButtons.fields.map((entry) => entry.name))].map((name) => `\`${name}\``).join(", ") || "unavailable"}.`,
    `Shared model JSON keys (call-site evidence, some conditional): ${[...new Set(evidence.homeButtons.model?.fields.map((entry) => entry.name) ?? [])].map((name) => `\`${name}\``).join(", ") || "unavailable"}.`, "",
    "## Literal routes", "", ...evidence.routes.map((entry) => `- \`${entry.path}\` — ${location(entry.literalEvidence)}`), "",
    "## Literal overlays", "", ...evidence.overlays.map((entry) => `- \`${entry.id}\` — ${location(entry.literalEvidence)}`), "",
    "## Bridge registry CallbackJS names", "", names(bridgeCallbacks, "name"), "",
    `Registry: ${location(bridgeCallbacks[0]?.evidence)}. All scoped annotations, source ranges and Java method names are in JSON \`callbacks\`; these are annotation evidence, not runtime registration claims.`, "",
    "## Provider registry literal names", "", names(evidence.providers, "name"), "",
    "Each JSON `providers` entry includes the exact class literal and actual source reference (or null). No absent provider source is invented.",
    ...evidence.providers.filter((entry) => !entry.source).map((entry) => `- Source unavailable: \`${entry.name}\` (\`${entry.classLiteral?.name ?? "unresolved class"}\`).`), "",
    "## Limitations", "", ...LIMITATIONS.map((line) => `- ${line}`), "",
  ];
  return lines.join("\n");
}

/** Read source only; write exactly three generated artifacts inside output. */
export async function extractJavaEvidence({ sources = "../decompiled/render-complete/raw", output = "evidence", projectRoot = PROJECT_ROOT } = {}) {
  if (!portableRelative(output)) throw new Error("--output must be a project-relative directory without traversal");
  const project = path.resolve(projectRoot);
  const sourceRoot = path.resolve(project, sources);
  const outputRoot = path.resolve(project, ...output.split("/"));
  if (!contains(project, outputRoot) || contains(sourceRoot, outputRoot) || contains(outputRoot, sourceRoot)) throw new Error("Output must be inside the project and separate from Java sources");
  await noSymlinks(project);
  await noSymlinks(outputRoot, true);
  const evidence = analyzeJavaSources(await readSources(sourceRoot));
  const artifacts = new Map([
    ["java-bridge.json", `${JSON.stringify(evidence, null, 2)}\n`],
    ["lunar-bootstrap.template.js.txt", evidence.bootstrap.text],
    ["java-bridge.md", markdown(evidence)],
  ]);
  for (const name of artifacts.keys()) {
    try {
      const stat = await lstat(path.join(outputRoot, name));
      if (!stat.isFile() || stat.isSymbolicLink() || stat.nlink > 1) throw new Error(`Refusing non-regular or linked output artifact: ${name}`);
    } catch (error) { if (error.code !== "ENOENT") throw error; }
  }
  await mkdir(outputRoot, { recursive: true });
  for (const [name, text] of artifacts) {
    const temporary = path.join(outputRoot, `.${name}.${randomUUID()}.tmp`);
    let created = false;
    try {
      await writeFile(temporary, text, { flag: "wx", encoding: "utf8" });
      created = true;
      await rename(temporary, path.join(outputRoot, name));
    } finally { if (created) await rm(temporary, { force: true }); }
  }
  return evidence;
}
