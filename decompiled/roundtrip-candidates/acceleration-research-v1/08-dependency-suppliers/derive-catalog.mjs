// One new metadata derivation only. No archive, class, network, compiler or Git access.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import { fileURLToPath } from 'node:url';
import { normalize } from './catalog-prototype.mjs';
const own = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(own, '../../../..');
const base = 'decompiled/roundtrip-candidates/';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const inputPins = [], records = [], exclusions = [];
function read(relative) {
  const file = base + relative, bytes = fs.readFileSync(path.join(root, file));
  inputPins.push({ path: file, bytes: bytes.length, sha256: sha(bytes),
    timing: 'BUFFER_HASH_BEFORE_THIS_PROTOTYPE_PARSE_NOT_BEFORE_EARLIER_RESEARCH_READS' });
  return JSON.parse(bytes.toString('utf8'));
}
function add(r, file, pointer, profile, refs = null, methods = null) {
  records.push({ ...r, observation: { evidence: base + file, pointer, profile,
    references: refs, declaredMethods: methods, resources: 'NOT_INVENTORIED',
    archiveBytesReadThisRun: false } });
}
let f = 'dependency-inputs-v5/local-supplier-catalog.json', d = read(f);
d.selected_existing_byte_suppliers.forEach((r,i) => add({ owner:r.owner, entry:r.entry,
  archiveSha256:r.archive_sha256, classSha256:r.class_sha256, path:r.path_template }, f,
  '/selected_existing_byte_suppliers/'+i, 'V5_SELECTED_BYTES_DEPTH_ONE_NOT_FULL_CLOSURE', null, r.declared_methods ?? null));
f = 'hud-modules-v7/evidence/dependency-view.json'; d = read(f);
d.owners.forEach((r,i) => add({ owner:r.entry.slice(0,-6), entry:r.entry,
  archiveSha256:d.donor.sha256, classSha256:r.sha256, path:d.donor.path }, f, '/owners/'+i,
  'DECLARATION_REFERENCES_SAVED_VIEW', r.references));
f = 'hud-editor-v7/evidence/dependency-selection.json'; d = read(f);
let donors = new Map(d.donors.map(r => [r.path,r.sha256]));
d.selected.forEach((r,i) => add({ owner:r.owner, entry:r.entry,
  archiveSha256:donors.get(r.donor), classSha256:r.sha256, path:r.donor }, f, '/selected/'+i,
  'SUPER_INTERFACES_DESCRIPTOR_SIGNATURE_NO_CODE', r.references));
f = 'render-math-v8/evidence/dependency-view.json'; d = read(f);
d.entries.forEach((r,i) => add({ owner:r.owner, entry:r.entry,
  archiveSha256:r.donorSha256, classSha256:r.sha256, path:r.donor }, f, '/entries/'+i,
  'CP_DESCRIPTOR_SIGNATURE_CLOSURE_REFS_NOT_EXPORTED_PER_ENTRY'));
f = 'hud-modules-v8/evidence/native-version-dependency-view.json'; d = read(f);
d.entries.forEach((r,i) => add({ owner:r.facts.owner, entry:r.entry,
  archiveSha256:d.donor.sha256, classSha256:r.sha256, path:d.donor.path }, f, '/entries/'+i,
  'DECLARATION_SIGNATURE_EXCEPTIONS_CODE_OPAQUE', r.facts.refs, r.facts.methods));
f = 'hud-modules-v8/evidence/joml-dependency-view.json'; d = read(f);
d.entries.forEach((r,i) => add({ owner:r.facts.owner, entry:r.entry,
  archiveSha256:d.donor.sha256, classSha256:r.sha256, path:d.donor.path }, f, '/entries/'+i,
  'DECLARATION_SIGNATURE_EXCEPTIONS_CODE_OPAQUE', r.facts.refs, r.facts.methods));
f = 'render-resource-v8/evidence/dependency-inputs.json'; d = read(f);
donors = new Map(d.donors.map(r => [r.path,r.sha256]));
d.entries.forEach((r,i) => add({ owner:r.entry.slice(0,-6), entry:r.entry,
  archiveSha256:donors.get(r.donor), classSha256:r.sha256, path:r.donor }, f, '/entries/'+i,
  'EXACT_BYTES_SAVED_VIEW_PER_ENTRY_REFS_UNKNOWN'));
d.excluded_ambiguous_owners.forEach((r,i) => exclusions.push({ ...r, evidence:base+f,
  pointer:'/excluded_ambiguous_owners/'+i, status:'MR_OWNER_REFUSED_IN_SAVED_SCOPE' }));
const providers = normalize(records);
const owners = new Map();
for (const p of providers) {
  if (!owners.has(p.owner)) owners.set(p.owner, []);
  owners.get(p.owner).push(p);
}
const competingByteOwners = [...owners].filter(([,p]) => new Set(p.map(x => x.classSha256)).size > 1)
  .map(([owner,p]) => ({ owner, classHashes:[...new Set(p.map(x => x.classSha256))].sort(),
    providerIds:p.map(x => x.id) })).sort((a,b) => a.owner.localeCompare(b.owner,'en'));
const lookup = owner => ({ owner, status:owners.has(owner)?'SAVED_CANDIDATES_REQUIRE_FRESH_GATES':'NO_IMPORTED_SUPPLIER',
  providerIds:(owners.get(owner)??[]).map(x => x.id) });
for (const p of inputPins) if (sha(fs.readFileSync(path.join(root,p.path))) !== p.sha256) throw Error('Metadata drift: '+p.path);
const output = { schema:'research08-metadata-supplier-catalog-prototype-v1',
  claims:{ realByteUseApproved:false, dependencyClosureProven:false, runtimeClosureProven:false,
    archiveReads:0, classReads:0, targetCompiles:0, newRecoveredIdentities:0 },
  inputPins, policy:{ explicitProviderChoiceRequired:true, noClasspathOrderInference:true,
    metadataObservationDuplicatesAreNotPhysicalZipDuplicates:true, unknownReferencesRemainUnknown:true },
  stats:{ inputManifests:inputPins.length, rawObservations:records.length, providerRecords:providers.length,
    distinctOwners:owners.size, ownersWithCompetingClassBytes:competingByteOwners.length },
  recurringMissLookups:['io/netty/buffer/ByteBuf','it/unimi/dsi/fastutil/Pair',
    'com/moonsworth/lunar/RHRIIIOICIOOICOHOIHHIIRORHORIR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
    'javax/annotation/Nullable'].map(lookup),
  competingByteOwners, exclusions, providers };
fs.writeFileSync(path.join(own,'catalog-prototype.json'),JSON.stringify(output,null,2)+'\n',{flag:'wx'});
fs.writeFileSync(path.join(own,'catalog-summary.json'),JSON.stringify({schema:output.schema,claims:output.claims,
  inputPins,stats:output.stats,recurringMissLookups:output.recurringMissLookups,
  competingByteOwners,exclusions},null,2)+'\n',{flag:'wx'});
console.log(JSON.stringify({stats:output.stats,claims:output.claims}));
