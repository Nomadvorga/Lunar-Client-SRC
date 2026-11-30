import fs from 'node:fs';
import path from 'node:path';
import {root, scope, evidence, save, pin, sha, digest, label, zip} from './workflow.mjs';
import {original, zipRead, classInfo, wanted, client, neighborhood} from './prepare.mjs';

const historyNames = ['source-compiler-bindings.json','source-unit-closures.json','native-dispositions-and-failures.json','native-command-records.json'];
const histories = historyNames.map(n => path.join(root, 'decompiled/roundtrip-candidates/cycle-index-v7', n));
pin(histories);
const searches = histories.map(p => {
  const text = fs.readFileSync(p, 'utf8');
  return {path: label(p), sha256: sha(p), hits: wanted.map(entry => {
    const needle = entry.slice(0,-6), at = text.indexOf(needle);
    return {entry, found: at !== -1, excerpt: at < 0 ? null : text.slice(Math.max(0,at-120), at+needle.length+250)};
  })};
});
save(path.join(evidence, 'history-no-replay.json'), {searches, oldTargetTrialsReplayed: 0,
  qualification: 'Frozen saved compiler/closure/failure/command metadata searched, not concurrent scope trees.'});
const originalJar = zipRead(original);
const lombok = path.join(root, 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar');
pin([lombok]); const lombokJar = zipRead(lombok);
const commons = 'C:/Users/PC/.gradle/caches/modules-2/files-2.1/commons-io/commons-io/2.15.1/f11560da189ab563a5c8e351941415430e9304ea/commons-io-2.15.1.jar';
pin([commons]);
const donors = [
  {path: original, jar: originalJar},
  {path: lombok, jar: lombokJar},
  {path: commons, jar: zipRead(commons)}
];
const seeds = [
  'com/google/gson/JsonElement.class','com/google/gson/JsonObject.class','com/google/gson/JsonArray.class',
  'com/google/gson/JsonPrimitive.class','com/google/gson/JsonNull.class',
  client + 'COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOOIOHCCCRHHIIRHHIORRIOIRORICO.class',
  neighborhood + 'OHICCRROROHOORIOHHOIHIHHIRCOHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class',
  client + 'util/OCCCRIOCCCOCOHHROCOICRIIHCICIC.class', client + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class',
  neighborhood + 'OOOIOHCCCRHHIIRHHIORRIOIRORICO/CORCRIRHROCICICHRHCIRCIHRHCIIO.class',
  'com/lunarclient/websocket/handshake/v1/MinecraftIdentity.class','com/lunarclient/websocket/handshake/v1/MinecraftIdentity$Type.class',
  'com/google/protobuf/ProtocolMessageEnum.class','com/google/protobuf/Internal.class','com/google/protobuf/Internal$EnumLite.class',
  'com/google/protobuf/Internal$EnumLiteMap.class','org/apache/commons/io/FilenameUtils.class','lombok/Generated.class'
];
const build = path.join(root, 'fabric-mod/build/client-session-v8-dependencies-02');
if (fs.existsSync(build)) throw Error('Do not replay dependency construction');
fs.mkdirSync(build, {recursive:true});
const pending = seeds.map(entry => ({entry, reason:'Exact source import, selected call receiver/return owner, or protobuf outer/hierarchy supplier'}));
const rows = [], seen = new Set();
while (pending.length) {
  const {entry, reason} = pending.shift();
  if (seen.has(entry) || entry.startsWith('java/')) continue;
  if (wanted.some(n => entry === n || entry.startsWith(n.slice(0,-6)+'$'))) throw Error('Selected implementation requested as dependency: '+entry);
  const matches = donors.filter(d => d.jar.has(entry));
  if (matches.length !== 1) throw Error('Missing/ambiguous genuine supplier '+entry+' matches='+matches.length);
  const donor = matches[0];
  if ([...donor.jar.keys()].some(n => n.startsWith('META-INF/versions/') && n.endsWith('/'+entry))) throw Error('Multi-release ambiguity '+entry);
  const bytes = donor.jar.get(entry)(), info = classInfo(bytes);
  if (info.owner+'.class' !== entry) throw Error('Declared owner mismatch');
  const dest = path.join(build, entry); fs.mkdirSync(path.dirname(dest), {recursive:true}); fs.writeFileSync(dest, bytes);
  seen.add(entry); rows.push({entry, sha256:digest(bytes), bytes:bytes.length, donor:label(donor.path), donorSha256:sha(donor.path), reason,
    declaredOwner:info.owner, major:info.major, superOwner:info.superOwner, interfaceOwners:info.interfaceOwners});
  for (const owner of [info.superOwner, ...info.interfaceOwners].filter(Boolean)) pending.push({entry:owner+'.class',reason:'Unchanged superclass/interface of '+entry});
  if (info.owner.includes('$')) pending.push({entry:info.owner.slice(0,info.owner.lastIndexOf('$'))+'.class',reason:'Unchanged declaring outer owner of '+entry});
}
const dest = path.join(scope, 'dependencies/exact-compile-only.jar');
const archive = zip(build, dest);
const back = zipRead(dest);
if (back.size !== rows.length || rows.some(r => digest(back.get(r.entry)()) !== r.sha256)) throw Error('Dependency exact-byte readback');
save(path.join(evidence, 'dependency-view.json'), {seeds, entries:rows, archive,
  constraints:'Only this exact-entry archive is passed as compiler classpath. No authlib supplier is needed, selected or substituted. No runtime transitive graph is claimed. Original selected implementations are excluded. All entries unchanged with owner/CRC/size/duplicate/multi-release checks.'});
console.log(JSON.stringify({entries:rows.length, viewSha256:sha(dest), historyHits:searches.map(s=>({path:s.path,hits:s.hits.filter(h=>h.found)}))}));
