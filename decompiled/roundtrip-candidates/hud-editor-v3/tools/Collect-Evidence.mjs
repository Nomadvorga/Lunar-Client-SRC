import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';

const root = 'D:/projects/Lunar-client-crack';
const p = 'decompiled/roundtrip-candidates/hud-editor-v3';
const read = f => fs.readFileSync(path.join(root, f));
const json = f => JSON.parse(read(f).toString('utf8').replace(/^\uFEFF/, ''));
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const save = (f, v) => fs.writeFileSync(path.join(root, f), JSON.stringify(v, null, 2) + '\n');

function parseClass(b) {
  let at = 0;
  const u1 = () => b.readUInt8(at++);
  const u2 = () => { const x = b.readUInt16BE(at); at += 2; return x; };
  const u4 = () => { const x = b.readUInt32BE(at); at += 4; return x; };
  const bytes = n => { const x = b.subarray(at, at + n); at += n; return x; };
  if (u4() !== 0xcafebabe) throw new Error('Not a class file');
  const minor = u2(), major = u2();
  const cp = new Array(u2());
  for (let i = 1; i < cp.length; i++) {
    const tag = u1();
    if (tag === 1) cp[i] = bytes(u2()).toString('utf8');
    else if ([3, 4, 9, 10, 11, 12, 17, 18].includes(tag)) bytes(4);
    else if ([5, 6].includes(tag)) { bytes(8); i++; }
    else if ([7, 8, 16, 19, 20].includes(tag)) cp[i] = { index: u2() };
    else if (tag === 15) bytes(3);
    else throw new Error(`Unknown constant tag ${tag}`);
  }
  const text = index => typeof cp[index] === 'string' ? cp[index] : text(cp[index].index);
  const flags = u2(), owner = text(u2()), superIndex = u2();
  const interfaces = Array.from({ length: u2() }, () => text(u2()));
  const attrs = () => Array.from({ length: u2() }, () => {
    const name = text(u2()), data = bytes(u4());
    return { name, data };
  });
  function members() {
    return Array.from({ length: u2() }, () => {
      const access = u2(), name = text(u2()), descriptor = text(u2());
      const a = attrs();
      const signatureAttr = a.find(x => x.name === 'Signature');
      const m = { name, descriptor, flags: access, signature: signatureAttr ? text(signatureAttr.data.readUInt16BE(0)) : null, attributes: a.map(x => x.name) };
      const code = a.find(x => x.name === 'Code');
      if (code) {
        const c = code.data;
        const maxStack = c.readUInt16BE(0), maxLocals = c.readUInt16BE(2), codeLength = c.readUInt32BE(4);
        let i = 8 + codeLength;
        const handlers = c.readUInt16BE(i); i += 2 + 8 * handlers;
        const n = c.readUInt16BE(i); i += 2;
        const codeAttributes = [];
        let frames = null;
        for (let j = 0; j < n; j++) {
          const nm = text(c.readUInt16BE(i)), len = c.readUInt32BE(i + 2); i += 6;
          const data = c.subarray(i, i + len); i += len;
          codeAttributes.push(nm);
          if (nm === 'StackMapTable') frames = parseFrames(data, text);
        }
        m.code = { maxStack, maxLocals, codeLength, handlers, attributes: codeAttributes, stackMapTable: frames };
      }
      return m;
    });
  }
  const fields = members(), methods = members();
  const attributes = attrs().map(x => x.name);
  if (at !== b.length) throw new Error('Trailing or missing class data');
  return { owner, minor, major, flags, super: superIndex ? text(superIndex) : null, interfaces, fields, methods, attributes, sha256: sha(b) };
}

function parseFrames(b, cp) {
  let at = 0, pc = -1;
  const u1 = () => b.readUInt8(at++);
  const u2 = () => { const n = b.readUInt16BE(at); at += 2; return n; };
  const verification = () => {
    const tag = u1();
    const names = ['TOP', 'int', 'float', 'double', 'long', 'null', 'uninitializedThis'];
    if (tag <= 6) return names[tag];
    if (tag === 7) return { object: cp(u2()) };
    if (tag === 8) return { uninitializedAt: u2() };
    throw new Error('Unknown verification type');
  };
  const n = u2(), frames = [];
  for (let i = 0; i < n; i++) {
    const tag = u1();
    let delta, locals = [], stack = [], kind;
    if (tag <= 63) { delta = tag; kind = 'same'; }
    else if (tag <= 127) { delta = tag - 64; kind = 'same_locals_1_stack'; stack = [verification()]; }
    else if (tag === 247) { delta = u2(); kind = 'same_locals_1_stack_extended'; stack = [verification()]; }
    else if (tag >= 248 && tag <= 250) { delta = u2(); kind = `chop_${251 - tag}`; }
    else if (tag === 251) { delta = u2(); kind = 'same_extended'; }
    else if (tag >= 252 && tag <= 254) { delta = u2(); kind = 'append'; locals = Array.from({ length: tag - 251 }, verification); }
    else if (tag === 255) { delta = u2(); kind = 'full'; locals = Array.from({ length: u2() }, verification); stack = Array.from({ length: u2() }, verification); }
    else throw new Error(`Unknown frame tag ${tag}`);
    pc += delta + 1;
    frames.push({ pc, tag, kind, locals, stack });
  }
  if (at !== b.length) throw new Error('Frame table parse mismatch');
  return frames;
}

const sourceInventory = json(`${p}/evidence/source-provenance.json`);
const sources = sourceInventory.map(x => ({ ...x, current_sha256: sha(read(x.candidate)), raw_copy_sha256: sha(read(`${p}/evidence/raw/${x.owner}.java`)), original_raw_unchanged: sha(read(x.raw_path)) === x.raw_sha256, original_readable_unchanged: sha(read(x.readable_path)) === x.readable_sha256, source_unchanged: read(x.candidate).equals(read(`${p}/evidence/raw/${x.owner}.java`)) }));
for (const x of sources) {
  if (!x.original_raw_unchanged || !x.original_readable_unchanged || x.raw_copy_sha256 !== x.raw_sha256) throw new Error(`Source input drift: ${x.alias}`);
  const a = read(`${p}/evidence/raw/${x.owner}.java`).toString('utf8').replace(/\r\n/g, '\n').split('\n');
  const b = read(x.candidate).toString('utf8').replace(/\r\n/g, '\n').split('\n');
  const dp = Array.from({ length: a.length + 1 }, () => new Uint16Array(b.length + 1));
  for (let i = a.length - 1; i >= 0; i--) for (let j = b.length - 1; j >= 0; j--) dp[i][j] = a[i] === b[j] ? 1 + dp[i + 1][j + 1] : Math.max(dp[i + 1][j], dp[i][j + 1]);
  let i = 0, j = 0;
  const out = [`--- ${x.raw_path}`, `+++ ${x.candidate}`, `@@ -1,${a.length} +1,${b.length} @@`];
  while (i < a.length || j < b.length) {
    if (i < a.length && j < b.length && a[i] === b[j]) { out.push(' ' + a[i++]); j++; }
    else if (j < b.length && (i === a.length || dp[i][j + 1] >= dp[i + 1][j])) out.push('+' + b[j++]);
    else out.push('-' + a[i++]);
  }
  fs.writeFileSync(path.join(root, p, 'evidence', `${x.alias}.source.diff`), x.source_unchanged ? 'Byte-identical to archived raw source.\n' : out.join('\n') + '\n');
}
const originalInventory = json(`${p}/evidence/original-class-hashes.json`).map(x => ({ entry: x.entry, ...parseClass(read(`${p}/evidence/original-classes/${x.entry}`)) }));
save(`${p}/evidence/original-class-inventories.json`, originalInventory);
const privateRoot = `${p}/proof-workspace`;
const build = path.join(root, privateRoot, 'fabric-mod/build');
const runs = [];
for (const run of fs.readdirSync(build).sort()) {
  const reportPath = `${privateRoot}/fabric-mod/build/${run}/report.json`;
  const report = json(reportPath);
  const eqPath = `${p}/evidence/${run}/class-equivalence.compact.json`;
  const proof = fs.existsSync(path.join(root, eqPath)) ? json(eqPath) : null;
  const classes = report.generated_class_entries.map(entry => {
    const original = parseClass(read(`${p}/evidence/original-classes/${entry}`));
    const rebuilt = parseClass(read(`${privateRoot}/fabric-mod/build/${run}/classes/${entry}`));
    const inventory = x => ({ owner: x.owner, flags: x.flags, super: x.super, interfaces: x.interfaces, fields: x.fields.map(({ name, descriptor, flags, signature }) => ({ name, descriptor, flags, signature })), methods: x.methods.map(({ name, descriptor, flags, signature }) => ({ name, descriptor, flags, signature })).sort((a, b) => (a.name + a.descriptor).localeCompare(b.name + b.descriptor)) });
    return { entry, inventory_equal: JSON.stringify(inventory(original)) === JSON.stringify(inventory(rebuilt)), original, rebuilt };
  });
  save(`${p}/evidence/${run}/class-inventories-and-frames.json`, classes);
  if (proof) {
    const a = report.generated_class_entries.slice().sort(), b = proof.results.map(x => x.entry).sort();
    if (JSON.stringify(a) !== JSON.stringify(b)) throw new Error(`Emitted class omitted from verifier: ${run}`);
  }
  runs.push({ run, report: reportPath, status: report.status, compile_exit: report.compile_exit, generated: report.generated_class_entries.length, selected: proof?.selected ?? null, matched: proof?.matched ?? null, mismatched: proof?.mismatched ?? null, unresolved: proof?.unresolved ?? null, every_emitted_class_verified: proof ? true : classes.length === 0, inventories_equal: classes.every(x => x.inventory_equal), differences: proof?.results.map(x => ({ entry: x.entry, status: x.status, differences: x.differences })) ?? [] });
}
const tools = ['OriginalRoundtrip.java', 'OriginalSourceCompiler.java', 'RecoveredClassVerifier.java'].map(name => {
  const shared = `fabric-mod/tools/deobfuscation/${name}`, copy = `${privateRoot}/${shared}`;
  return { shared, copy, shared_sha256: sha(read(shared)), copy_sha256: sha(read(copy)), byte_identical: read(shared).equals(read(copy)) };
});
const baseline = json('decompiled/roundtrip-candidates/hud-editor-v2/evidence/final/class-equivalence.compact.json');
const previousMatches = baseline.results.filter(x => x.status === 'MATCH').map(x => x.entry);
const manifest = json('fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v3.json');
const finalRun = runs.findLast(x => x.status !== 'COMPILE_FAILED' && x.run !== 'matched-units');
const finalProof = finalRun ? json(`${p}/evidence/${finalRun.run}/class-equivalence.compact.json`) : null;
const finalMatches = finalProof?.results.filter(x => x.status === 'MATCH').map(x => x.entry) ?? [];
save(`${p}/evidence/evidence.json`, {
  schema: 'hud-editor-v3-source-evidence-v1', source_limit: 8, unique_candidate_sources: sources.length, compile_trial_limit: 5, compile_trials: runs.length,
  final_manifest: manifest, final_run: finalRun?.run ?? null,
  prior_hud_v2_matches: previousMatches, retained_old_matches_in_final_batch: finalMatches.filter(x => previousMatches.includes(x)), new_matches: finalMatches.filter(x => !previousMatches.includes(x)),
  sources, dependencies: json(`${p}/evidence/dependencies.json`), tools, runs,
  source_changes: [
    { alias: 'vector', basis: 'Original normalizer PC55 has a same_frame retaining only this; a lexical block ends the float temporary before the unchanged final return. All instructions and the complete field/method inventory strictly match.' },
    { alias: 'contract', basis: 'Original component eligibility Code PC16 astore_3 / PC17 aload_3 requires assignment as a statement inside the existing boolean guard, rather than a dup in CFR\'s assignment expression. Final oracle differences are stack maps only.' }
  ],
  inventory_barrier: { alias: 'context', original_synthetic: 'OHICCRROROHOORIOHHOIHIHHIRCOHC', rebuilt_synthetic: 'lambda$ORRHOCCIOCCOHRHRRCRHRCROROCIOI$0', descriptor: '(Lnet/kyori/adventure/text/Component;)D', disposition: 'Retained negative raw-source candidate, not accepted as inventory-preserving recovery; oracle UNRESOLVED independently because of field type annotations.' },
  constraints: { target_execution: false, network: false, gradle: false, git: false, nested_agents: false, classfile_rewriting: false, copied_frames: false, verifier_relaxed: false, whole_client_parity: false, source_identity_claim: false },
});
console.log(JSON.stringify({ trials: runs.length, sources: sources.length, finalRun: finalRun?.run, newMatches: finalMatches.filter(x => !previousMatches.includes(x)).length, oldMatches: finalMatches.filter(x => previousMatches.includes(x)).length, runs: runs.map(({ run, status, generated, matched, mismatched, inventories_equal }) => ({ run, status, generated, matched, mismatched, inventories_equal })) }, null, 2));
