/* Original-source reading only. No original classes, Gradle or client are executed. */
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../../..');
const originalSources = 'D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower';
const slash = value => value.replaceAll('\\', '/');
const abs = value => path.isAbsolute(value) ? value : path.join(root, value);
const read = value => fs.readFileSync(abs(value), 'utf8').replace(/^\uFEFF/, '');
const sha = value => crypto.createHash('sha256').update(fs.readFileSync(abs(value))).digest('hex');
const file = value => ({path: slash(path.isAbsolute(value) ? value : path.relative(root, abs(value))), sha256: sha(value)});
function walk(dir) {
  return fs.readdirSync(abs(dir), {withFileTypes: true}).flatMap(entry => {
    const p = path.join(dir, entry.name);
    return entry.isDirectory() ? walk(p) : entry.name.endsWith('.java') ? [slash(p)] : [];
  }).sort();
}
function hits(p, regex) {
  return read(p).split(/\r?\n/).flatMap((text, index) => regex.test(text) ? [{line: index + 1, text: text.trim()}] : []);
}
const files = walk(originalSources);
const queries = {
  packNamesAndGetter: /m_13256\(|getShowIncompatible\(|PackOrganizer|PACK_ORGANIZER|showIncompatible/,
  floatFloorBridge: /m_02092\(/
};
const matches = Object.fromEntries(Object.entries(queries).map(([key, regex]) => [key, files.flatMap(p => {
  const found = hits(p, regex);
  return found.length ? [{...file(p), matches: found}] : [];
})]));
const inv = 'modules-deobf/modules/inventory-mod';
const pack = 'modules-deobf/modules/pack-organizer';
const pins = [
  `${inv}/evidence/source/com/moonsworth/lunar/p_23/p_70/C_00733.java`,
  `${inv}/evidence/javap/com/moonsworth/lunar/p_23/p_70/C_00733.txt`,
  `${inv}/evidence/mapping/com/moonsworth/lunar/p_23/p_70/C_00733.tiny`,
  `${inv}/evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_92/p_23/p_10/p_66/C_03888.java`,
  `${inv}/src/main/java/dev/lunarmodules/modules/inventorymod/SearchDrag.java`,
  `${pack}/evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_52/PackOrganizer.java`,
  `${pack}/evidence/mapping/com/moonsworth/lunar/client/p_62/p_09/p_52/PackOrganizer.tiny`,
  `${pack}/evidence/source/com/moonsworth/lunar/client/p_61/p_67/C_02860.java`,
  `${pack}/evidence/owner-framework/source/com/moonsworth/lunar/client/util/C_04917.java`,
  `${pack}/verification/parallel/closure/20261205-pack-local-audit-8c31f6a4/native-consumers.json`,
  `${pack}/verification/parallel/closure/20261205-pack-screen-host-62e9a1c7/remaining-consumers.json`,
  `${pack}/src/main/java/dev/lunarmodules/modules/packorganizer/PackOrganizer.java`
].map(file);
const sourceListDigest = crypto.createHash('sha256').update(files.map(p => slash(path.relative(originalSources, p))).join('\n') + '\n').digest('hex');
const output = {
  schemaVersion: 1, generatedAtUtc: new Date().toISOString(), scope: 'Fresh literal/regex search of recovered original Java plus reading already captured original disassembly/mapping. Static only.',
  originalClassesExecuted: false, freshBytecodeDisassemblyPerformed: false, originalArchiveRescanned: false,
  originalSourceRoot: originalSources, originalJavaFilesScanned: files.length,
  originalSourceRelativePathListSha256: sourceListDigest,
  queries: Object.fromEntries(Object.entries(queries).map(([key, regex]) => [key, regex.source])),
  matches, pinnedInputs: pins,
  findings: [
    {id: 'FLOOR-AUTHORITY-01', status: 'UNKNOWN_BODY_AUTHORITY_RETAINED',
      established: ['Mapped C_00733.m_02092 has descriptor (F)F and a throwing captured body.',
        'Annotations name legacy floor_float and version-5 floor(F)I on MathHelper/Mth class bridges. This identifies target intent but not a deployed transformed body or return adaptation.',
        'Concrete Inventory SearchDrag helper performs float division -> float floor bridge -> int cast -> existing count addition.',
        'Fresh recovered-source hits additionally establish Direction HUD compass UV selection and angle normalization consumers, plus C_00733.m_02098 frac delegation.'],
      limits: ['Source text and target annotation do not establish exact transformed bridge behavior, version handling, NaN/infinity or saturation/overflow behavior.',
        'Portable integer/float compatibility and an injected Minecraft floor primitive remain explicit adapters; neither proves original extreme-input parity.',
        'Captured Inventory helper existence does not prove arbitrary drag-widget reachability from ordinary Search text overlay.'],
      remaining: ['Obtain deployed transformed/version authority or a documented exact adapter contract before claiming algorithm equivalence.',
        'Track the floor boundary for Direction HUD as well as Inventory when evaluating all-module fidelity.']},
    {id: 'PACK-CONSUMER-01', status: 'ACTUAL_ORIGINAL_RESOURCE_PACK_CONSUMER_UNRESOLVED',
      established: ['Fresh recovered Java scan finds Pack native owner, registry declaration/construction/getter, and Apollo schema/list only.',
        'Original owner declares enabled default true, showIncompatible default true, settings minimum-version 1 and non-rewind policy. It contains no list compositor/filter/order algorithm.',
        'Inherited direct-symbolic original-archive scan records registry constructor and own field references; this audit reads but does not rerun that scan.'],
      limits: ['No direct caller found for getShowIncompatible or registry m_13256 in recovered Java is a bounded negative result.',
        'Reflection, interface/superclass dispatch, Ichor/native/version resources and other releases are not eliminated.',
        'Actual consumer absence must not be relabeled as proven native-only work or filled with inferred original pack ordering/filter policy.'],
      remaining: ['Keep actual original pack/version consumer authority open.',
        'Label Minecraft resource-pack integration policies as new target-host behavior; retain selected/available filtering and order obligations explicitly.']}
  ]
};
fs.writeFileSync(path.join(__dirname, 'ORIGINAL-AUTHORITY.json'), JSON.stringify(output, null, 2) + '\n');
console.log(JSON.stringify({originalJavaFilesScanned: files.length, matchingFiles: Object.fromEntries(Object.entries(matches).map(([key, values]) => [key, values.length])), output: 'fabric-mod/docs/deobfuscated-modules/authority/ORIGINAL-AUTHORITY.json'}, null, 2));
