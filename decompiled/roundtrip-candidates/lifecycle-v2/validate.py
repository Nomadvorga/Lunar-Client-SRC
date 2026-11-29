"""Check durable evidence without recompiling or executing target classes."""
from pathlib import Path
import hashlib
import json
import zipfile

OWN = Path(__file__).resolve().parent
ROOT = OWN.parents[2]
EVIDENCE = OWN / 'evidence'
BUILD = ROOT / 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v2'

def sha(path):
    return hashlib.sha256(path.read_bytes()).hexdigest()

def load(path):
    return json.loads(path.read_text(encoding='utf-8'))

checks = []

def check(condition, label):
    if not condition:
        raise AssertionError(label)
    checks.append(label)

manifest_path = ROOT / 'fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v2.json'
manifest = load(manifest_path)
final = load(EVIDENCE / 'selected-six.json')
report = final['report']
check(report['status'] == 'STRUCTURAL_MATCH' and final['exit_code'] == 0, 'Final runner passed')
check([report[k] for k in ('selected', 'matched', 'mismatched', 'unresolved', 'original_missing')] == [6, 6, 0, 0, 0], 'Exact six-class strict totals')
check(report['errors'] == [] and report['original_only_count'] == 17426, 'No errors; original-only count retained')
check(len(manifest['sources']) == 6 and manifest['classpath'] == ['lunar-original.jar'], 'Explicit six-source original-only manifest')
check(len(manifest['hiddenClasspathClasses']) == 2, 'Only the two justified support collisions selected')
check(load(EVIDENCE / 'selected-source-proof.json')['all_six_sources_byte_identical_to_raw'], 'All six sources byte-identical to raw')
check(not any(x.endswith('/OHICCRROROHOORIOHHOIHIHHIRCOHC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR.java') for x in manifest['sources']), 'Prior enum excluded')
for item in report['inputs']:
    check(sha(ROOT / item['path']) == item['sha256'], 'Final input unchanged: ' + item['path'])
for result in final['strict']['results']:
    check(result['status'] == 'MATCH' and result['differences'] == [], 'Exact MATCH without differences: ' + result['entry'])
    check(sha(BUILD / 'selected-six/classes' / result['entry']) == result['recompiled_sha256'], 'Emitted class hash confirmed: ' + result['entry'])
summary = load(EVIDENCE / 'probe-summary.json')
check(len(summary) == 14, 'Bounded fourteen-probe cycle')
for item in summary:
    evidence = load(ROOT / item['evidence'])
    emitted = evidence['report']['generated_class_entries']
    if emitted:
        check(sorted(emitted) == sorted(x['entry'] for x in evidence['strict']['results']), 'All emitted classes verified: ' + item['probe'])
        check(not any('$' in x for x in emitted), 'No emitted nested/synthetic named class omitted: ' + item['probe'])
    else:
        check(evidence['report']['compile_exit'] != 0, 'Failed compilation produced no classfiles: ' + item['probe'])
    if 'strict' in evidence:
        check('original_only' not in evidence['strict'] and 'original_only_count' in evidence['strict'], 'Only original-only names omitted: ' + item['probe'])
for item in load(EVIDENCE / 'source-inventory.json'):
    check(sha(ROOT / item['source']) == item['sha256'], 'Current candidate source hash: ' + item['source'])
    check(sha(ROOT / item['raw_source']) == item['raw_sha256'], 'Raw source hash unchanged: ' + item['raw_source'])
    if 'previous_source' in item:
        check(sha(ROOT / item['previous_source']) == item['previous_sha256'], 'Previous candidate unchanged: ' + item['previous_source'])
    if 'previous_snapshot' in item:
        check(sha(ROOT / item['previous_snapshot']) == item['previous_sha256'], 'Archived full-scope baseline matches: ' + item['previous_snapshot'])
hashes = load(EVIDENCE / 'input-hashes.json')
for item in hashes['tools'] + hashes['dependencies']:
    check(sha(ROOT / item['path']) == item['sha256'], 'Tool/dependency input unchanged: ' + item['path'])
collision = load(EVIDENCE / 'collision-hashes.json')
with zipfile.ZipFile(ROOT / 'lunar-original.jar') as jar:
    for item in collision['collisions']:
        check(hashlib.sha256(jar.read(item['entry'])).hexdigest() == item['sha256'], 'Hidden original class hash: ' + item['binary_name'])
        check(hashlib.sha256(jar.read(item['package_witness'])).hexdigest() == item['package_witness_sha256'], 'Real same-name package witness: ' + item['binary_name'])
for filename in ('inherited-original-only-blocked-batch-result.json', 'inherited-blocked-batch-result.json', 'inherited-subscription-before-errors.json'):
    item = load(EVIDENCE / filename)
    check(sha(ROOT / item['inherited_from']) == item['sha256'], 'Inherited evidence unchanged: ' + filename)
for name, expected in [('full-three-dependencies', '70 errors'), ('full-three-repaired', '64 errors'), ('scope-independent', '11 errors'), ('scope-repaired-no-filter', '5 errors'), ('scope-local-repairs', '1 error')]:
    log = load(EVIDENCE / (name + '.json'))['compile.log']
    check(expected in log.splitlines(), 'Real diagnostic total: ' + name + ' = ' + expected)
check((ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/lifecycle-v2.md').is_file(), 'Durable cycle documentation present')
result = {'status': 'PASS', 'checks_passed': len(checks), 'checks': checks,
          'command': ['py', '-3.14', 'decompiled/roundtrip-candidates/lifecycle-v2/validate.py'],
          'target_classes_loaded_or_executed': False}
(EVIDENCE / 'validation.json').write_text(json.dumps(result, indent=2) + '\n', encoding='utf-8')
print('PASS:', len(checks), 'evidence/source/class/hash checks; no compilation or target execution')
