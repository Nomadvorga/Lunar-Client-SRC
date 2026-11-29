import { createHash } from "node:crypto";
import path from "node:path";
import { isPortableRelativePath } from "./policy.mjs";

const sha256 = (text) => createHash("sha256").update(text).digest("hex");

// Textual evidence only: these candidates are not an AST, and no map is fetched
// or executed. Offsets refer to UTF-16 code units in the original source text.
export function findSourceMapReferences(text, sourcePath, includedPaths) {
  const references = [];
  const pattern =
    /(?:\/\/[#@][ \t]*sourceMappingURL=([^\r\n]*)|\/\*[#@][ \t]*sourceMappingURL=([\s\S]*?)\*\/)/gu;
  for (const match of text.matchAll(pattern)) {
    const reference = (match[1] ?? match[2]).trim();
    const entry = { offset: match.index, kind: "invalid" };
    if (/^data:/iu.test(reference)) {
      Object.assign(entry, { kind: "inline", referenceSha256: sha256(reference) });
    } else if (/^[a-z][a-z\d+.-]*:/iu.test(reference) && !/^[a-z]:/iu.test(reference)) {
      Object.assign(entry, {
        kind: "external",
        scheme: reference.slice(0, reference.indexOf(":")).toLowerCase(),
        referenceSha256: sha256(reference),
      });
    } else if (/^(?:[a-z]:|[\\/])/iu.test(reference)) {
      Object.assign(entry, { kind: "absolute", referenceSha256: sha256(reference) });
    } else {
      try {
        const decoded = decodeURIComponent(reference.split(/[?#]/u, 1)[0]);
        const resolved = path.posix.normalize(
          path.posix.join(path.posix.dirname(sourcePath), decoded),
        );
        if (
          decoded &&
          !decoded.includes("\\") &&
          !path.posix.isAbsolute(decoded) &&
          isPortableRelativePath(resolved)
        ) {
          Object.assign(entry, {
            kind: "relative",
            reference: reference.split(/[?#]/u, 1)[0],
            sourcePath: resolved,
            included: includedPaths.has(resolved),
          });
        } else {
          Object.assign(entry, { kind: "outside-or-invalid", referenceSha256: sha256(reference) });
        }
      } catch {
        entry.referenceSha256 = sha256(reference);
      }
    }
    references.push(entry);
  }
  return references;
}
