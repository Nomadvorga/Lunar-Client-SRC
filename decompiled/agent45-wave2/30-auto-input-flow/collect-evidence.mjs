// Repository-only static extraction; never imports or executes target classes.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import {fileURLToPath} from 'node:url';
import {execFileSync} from 'node:child_process';
import {inflateRawSync} from 'node:zlib';
import readline from 'node:readline';

const out = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(out, '../../..');
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const jarPath = path.join(root, 'lunar-original.jar');
const source = path.join(root, 'decompiled/render-complete/readable');
const er = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/';
const mr = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/';
const sr = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/';
const owners = {
  'auto-text-hotkey': mr + 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRHHIHCRCCIORIOOIIHROOIIRHIOHH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'toggle-sneak': mr + 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCCOICCHCIOHCHHOHOCIHOHOICIIH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
  'keybind-dispatcher': 'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',
  'keybind-setting': sr + 'ROHRORIOICHORHHHCRCIIRRHCCCOIR',
  'keybind-base': sr + 'COIRICIRIIORIRCORHOHICHOHHHRHO',
  'hotkey-option': sr + 'OCOCOCCRHCHOHCCHOROCHRHOIIIIRR',
  'key-event': er + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
  'mouse-event': er + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
  'input-action': er + 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
  'screen-event': er + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH',
  'module-base': mr + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'module-resource-base': mr + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
};
const evidence = path.join(out, 'evidence');
fs.mkdirSync(evidence, {recursive:true});
const hash = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const hashFile = file => hash(fs.readFileSync(file));
const relative = file => path.relative(root, file).replaceAll('\\', '/');
const jar = fs.readFileSync(jarPath);
const entries = new Map();
let eocd = jar.length - 22;
while (eocd >= Math.max(0, jar.length - 65558) && jar.readUInt32LE(eocd) !== 0x06054b50) eocd--;
if (eocd < 0) throw new Error('ZIP end record not found');
const count = jar.readUInt16LE(eocd + 10);
let pos = jar.readUInt32LE(eocd + 16);
for (let i = 0; i < count; i++) {
  if (jar.readUInt32LE(pos) !== 0x02014b50) throw new Error('Bad central directory');
  const nameLen = jar.readUInt16LE(pos + 28);
  const name = jar.subarray(pos + 46, pos + 46 + nameLen).toString('utf8');
  entries.set(name, {method:jar.readUInt16LE(pos + 10), compressed:jar.readUInt32LE(pos + 20), offset:jar.readUInt32LE(pos + 42)});
  pos += 46 + nameLen + jar.readUInt16LE(pos + 30) + jar.readUInt16LE(pos + 32);
}
function classBytes(name) {
  const e = entries.get(name + '.class');
  if (!e) throw new Error('Missing class ' + name);
  const start = e.offset + 30 + jar.readUInt16LE(e.offset + 26) + jar.readUInt16LE(e.offset + 28);
  const bytes = jar.subarray(start, start + e.compressed);
  if (e.method === 0) return bytes;
  if (e.method === 8) return inflateRawSync(bytes);
  throw new Error('Unsupported compression ' + e.method);
}
const javap = path.join(jdk, 'bin/javap.exe');
const manifest = {
  scope:'Repository-only static analysis; javap inspection only; no target execution',
  jar:{path:'lunar-original.jar', size:jar.length, sha256:hash(jar)},
  tools:{node:process.version, javap:execFileSync(javap, ['-version'], {encoding:'utf8'}).trim()},
  owners, inputs:[], commands:[[javap,'-version']],
  failed_command:{command:'python decompiled/agent45-wave2/30-auto-input-flow/collect_evidence.py', exit_code:1, reason:'Windows Store python alias unavailable; unused Python script removed and replaced with Node built-ins'},
};
for (const [label, owner] of Object.entries(owners)) {
  const args = ['-classpath', jarPath, '-p', '-c', '-s', owner.replaceAll('/', '.')];
  const text = execFileSync(javap, args, {encoding:'utf8', maxBuffer:8*1024*1024});
  fs.writeFileSync(path.join(evidence, label + '.javap.txt'), text);
  manifest.commands.push([javap,...args]);
  const bytes = classBytes(owner);
  const input = {owner, class_size:bytes.length, class_sha256:hash(bytes)};
  const sourcePath = path.join(source, owner + '.java');
  if (fs.existsSync(sourcePath)) Object.assign(input, {source_path:relative(sourcePath), source_sha256:hashFile(sourcePath)});
  manifest.inputs.push(input);
}
const refsPath = path.join(root, 'fabric-mod/build/deobfuscation/bytecode/references.csv');
const targets = new Set(['key-event','mouse-event','input-action','keybind-dispatcher','toggle-sneak'].map(k=>owners[k]));
function parseCsv(line) {
  const values=[]; let value=''; let quote=false;
  for(let i=0;i<line.length;i++) {
    const c=line[i];
    if(c==='"') { if(quote && line[i+1]==='"'){value+='"';i++;}else quote=!quote; }
    else if(c===',' && !quote){values.push(value);value='';}
    else value+=c;
  }
  values.push(value);return values;
}
const lines = readline.createInterface({input:fs.createReadStream(refsPath), crlfDelay:Infinity});
const selected=[]; const csv=[]; let fields;
for await (const line of lines) {
  if(!fields){ fields=parseCsv(line.replace(/^\uFEFF/,'')); csv.push(line); continue; }
  if(![...targets].some(t=>line.includes(t))) continue;
  const values=parseCsv(line); const row=Object.fromEntries(fields.map((f,i)=>[f,values[i]]));
  if(targets.has(row.target_owner)){selected.push(row);csv.push(line);}
}
fs.writeFileSync(path.join(evidence,'inbound-selected.csv'),csv.join('\n')+'\n');
manifest.reference_rows=selected.length;
manifest.reference_index={path:relative(refsPath),sha256:hashFile(refsPath)};
fs.writeFileSync(path.join(evidence,'manifest.json'),JSON.stringify(manifest,null,2)+'\n');
console.log(JSON.stringify({tools:manifest.tools,reference_rows:selected.length,input_event_constructors:selected.filter(r=>r.target_name==='<init>' && [owners['key-event'],owners['mouse-event']].includes(r.target_owner))},null,2));
