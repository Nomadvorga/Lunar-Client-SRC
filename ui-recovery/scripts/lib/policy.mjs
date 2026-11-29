import path from "node:path";

// Explicit public-package formats; unknown formats are inventoried but never opened.
export const PACKAGED_EXTENSIONS = Object.freeze([
  ".apng",
  ".avif",
  ".bin",
  ".bmp",
  ".cjs",
  ".comp",
  ".css",
  ".cur",
  ".eot",
  ".frag",
  ".fsh",
  ".geom",
  ".gif",
  ".glsl",
  ".htm",
  ".html",
  ".ico",
  ".imgsrc",
  ".inc",
  ".jpeg",
  ".jpg",
  ".js",
  ".json",
  ".map",
  ".mcmeta",
  ".mjs",
  ".mp3",
  ".mp4",
  ".ogg",
  ".ogv",
  ".otf",
  ".png",
  ".svg",
  ".ttf",
  ".txt",
  ".vert",
  ".vsh",
  ".wav",
  ".webm",
  ".webp",
  ".woff",
  ".woff2",
]);

export const LIMITS = Object.freeze({
  maxEntries: 100_000,
  maxDepth: 48,
  maxFileBytes: 512 * 1024 * 1024,
  maxTotalBytes: 4 * 1024 * 1024 * 1024,
  maxFormattingBytes: 64 * 1024 * 1024,
});

const privateNames = new Set([
  "account",
  "accounts",
  "auth",
  "authentication",
  "cache",
  "config",
  "configs",
  "cookie",
  "cookies",
  "credential",
  "credentials",
  "database",
  "databases",
  "db",
  "localstorage",
  "log",
  "logs",
  "preferences",
  "private",
  "profile",
  "profiles",
  "runtime",
  "session",
  "sessions",
  "setting",
  "settings",
  "token",
  "tokens",
  "userdata",
  "user-data",
]);

// These exact bundle-relative directories are public artwork despite names
// shared with runtime data. Other locations keep the ordinary private policy.
const packagedArtworkDirectories = new Set([
  "icons/auth",
  "icons/profiles",
  "icons/settings",
  "ui/setting",
]);
const uncertainDataExtensions = new Set([".json", ".txt", ".bin"]);

export function isPrivateName(relativePath, isDirectory) {
  const name = path.posix.basename(relativePath);
  const lower = name.toLowerCase();
  if (lower === ".sha1") return false;
  if (lower.startsWith(".")) return true;
  if (isDirectory && packagedArtworkDirectories.has(relativePath)) return false;
  // Do not confuse a packaged icons/profile.svg with runtime profile data.
  if (!isDirectory) {
    if (!uncertainDataExtensions.has(path.extname(lower))) return false;
    // The artwork exception never authorizes uncertain data files, even when
    // their filenames do not contain a private-data keyword.
    for (const directory of packagedArtworkDirectories) {
      if (relativePath.startsWith(`${directory}/`)) return true;
    }
  }
  // Blocks settings.json, accounts-backup.json, profile_data.txt, etc., without
  // reading them. Directory names receive the same treatment before traversal.
  return lower.split(/[._ -]+/u).some((part) => privateNames.has(part));
}

export function isPortableRelativePath(value) {
  if (!value || path.posix.isAbsolute(value) || value.includes("\\")) return false;
  return value
    .split("/")
    .every(
      (part) =>
        part &&
        part !== "." &&
        part !== ".." &&
        !/[\u0000-\u001f\u007f<>:"|?*]/u.test(part) &&
        !/[. ]$/u.test(part) &&
        !/^(?:con|prn|aux|nul|com[1-9]|lpt[1-9])(?:\.|$)/iu.test(part),
    );
}

export function isInside(parent, child, allowEqual = false) {
  const relative = path.relative(parent, child);
  return relative === ""
    ? allowEqual
    : relative !== ".." && !relative.startsWith(`..${path.sep}`) && !path.isAbsolute(relative);
}
