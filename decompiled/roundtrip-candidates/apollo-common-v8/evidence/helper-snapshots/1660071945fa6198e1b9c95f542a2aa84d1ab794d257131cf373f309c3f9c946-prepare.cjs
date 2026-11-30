const p = require('./proof.cjs');
const base = 'decompiled/roundtrip-candidates/apollo-public-v3/evidence/trials/raw-values/';
const trial = p.json(base + 'trial.json');
const report = p.json(base + 'report.json');
const v4 = p.json('decompiled/roundtrip-candidates/apollo-public-v4/evidence/source-dispositions.json');
console.log('Old v3 trial keys: ' + Object.keys(trial).join(', '));
console.log(JSON.stringify({ report, relevant_v4: v4.sources.filter(x => /MinecraftVersion|Ranges/.test(JSON.stringify(x))) }, null, 2));
const jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const jdk8 = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot';
for (const file of [
  jdk21 + '/bin/java.exe', jdk21 + '/bin/javac.exe', jdk21 + '/lib/modules', jdk21 + '/release',
  jdk8 + '/bin/javac.exe', jdk8 + '/bin/javap.exe', jdk8 + '/jre/lib/rt.jar', jdk8 + '/lib/tools.jar', jdk8 + '/release',
  process.execPath,
]) p.pin(file, 'installed-tool-current-environment-only', 'before-new-tool-invocation-not-historical-compile');
for (const file of [
  'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java',
  'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
  'decompiled/roundtrip-candidates/events-dependency-v5/dependencies/asm-9.8.jar',
  'decompiled/roundtrip-candidates/events-dependency-v5/dependencies/asm-tree-9.8.jar',
  'decompiled/roundtrip-candidates/events-dependency-v5/dependencies/asm-analysis-9.8.jar',
]) p.pin(file, 'existing-unchanged-generic-tool-or-local-dependency');
const classes = 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3/raw-values/classes';
const strict = 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3/raw-values/class-equivalence.json';
console.log('Old full strict exists: ' + p.fs.existsSync(strict));
console.log('Old class directory exists: ' + p.fs.existsSync(classes));
if (p.fs.existsSync(strict)) {
  const old = p.json(strict, 'historical-full-report-before-new-use');
  console.log(JSON.stringify({ summary: old.summary, keys: Object.keys(old), result_count: old.results?.length, range: old.results?.filter(x => x.entry.endsWith('/Ranges.class')) }, null, 2));
}
p.write(p.scope + '/evidence/current-environment.json', {
  task_date: '2026-11-30', observed_utc: p.now(), local: new Date().toString(), time_zone: Intl.DateTimeFormat().resolvedOptions().timeZone,
  node: process.version, executable: process.execPath, platform: process.platform, arch: process.arch,
  historical_JDK_coverage: 'Executable hash can be compared to the saved historical receipt. Current runtime/JDK pins do not create retrospective before-execution proof.',
});
