"""Finite saved-evidence wrapper for the stable fifth-cycle source union.

Never invokes a compiler, transformer, oracle, interpreter of target code or a
historical materializer. Reads class streams only as metadata. Parser approach
is attributed to sealed adapted-cycle-index-v5/saved_index.py (read-only).
"""
import collections
import copy
import gzip
import hashlib
import io
import json
import pathlib
import re
import sys
import traceback
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
PREFIX = 'decompiled/roundtrip-candidates/'
SELF = PREFIX + 'verified-source-bundle-v6/'
OLD = PREFIX + 'verified-source-bundle-v5/'
ADI = PREFIX + 'adapted-cycle-index-v5/'
ORD = PREFIX + 'ordinary-cycle-index-v5/'
SNAP = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/'
DOC = 'fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v6.md'
JAR = 'lunar-original.jar'
ORACLE = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
CORE = {
    JAR: '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
    ORACLE: 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',
    ORD+'ordinary-union-index.json': '5fee6cd68605bae40daedc45249589356f37cc78c156b0f4057ae18bc86c953f',
    ORD+'manual-ordinary-index.json': 'de4d3e8657d2f46d1adb6a92d3ce0c5ebb4b1021efe2b8d076c3dbd3c35def50',
    OLD+'inventory.json': '0194851a9f34792c2bfd2e4b97a18b5eb68632f15f9b3cf51b396283136fc713',
    ADI+'inventory.json': '91a4f034c758889e7fcb05ca53c9e43dd129319c431fb8dcc37711fff037bff4',
    SNAP+'adapted-cycle-index/adapted-class-index.json': '060266b512f7a6b9d6de3300a419b795f6364e716376dd46139f795eda2d095b',
}
LIMITS = [
    'Stable fifth-cycle baseline only: 192 ordinary (189 coordinator and 3 genuine manual) plus 41 nonordinary adapted identities. Concurrent v6 additions excluded.',
    'Zero new class MATCH counts. No source compiler, javac, historical transformation, oracle, target interpreter, fixture replay, target loading/execution, download, Git or delegation.',
    'Metadata/hash binding does not authenticate historical execution, original source text, source semantics, JVM verification, complete dependency closure, runtime behavior or whole-client parity.',
    'Generated class archives, loose historical generated stages, original JAR, compiler namespace views and installed JDK binaries remain external hash-pinned evidence. No class bytes from these inputs are copied.',
    'Config plain inverse audit.jsonl bytes are unavailable. Preserved summaries, full output inventories and archived input/output classes bind four stages; their absent audit hashes are references only and bytes are neither claimed verified nor reconstructed.',
    'Failed full scopes, emitted siblings and failed compiler receipts remain preserved. Individual MATCH identities and compilation-unit presence never establish complete source proof.',
    'Historical absolute-path commands require explicit remapping through payload-map.json; a standalone portable client compilation has not been performed or claimed.',
]

class Rejected(ValueError):
    pass

def need(ok, code, detail=''):
    if not ok:
        raise Rejected(code + (': '+str(detail) if detail else ''))

def sha(b):
    return hashlib.sha256(b).hexdigest()

def pairs(rows):
    d = {}
    for k, v in rows:
        need(k not in d, 'DUPLICATE_JSON_KEY', k)
        d[k] = v
    return d

def loads(b):
    return json.loads(b.decode('utf-8-sig') if isinstance(b, bytes) else b,
                      object_pairs_hook=pairs)

def norm(p):
    p = str(p).replace('\\', '/')
    root = ROOT.as_posix()+'/'
    if p.lower().startswith(root.lower()):
        p = p[len(root):]
    need('..' not in pathlib.PurePosixPath(p).parts, 'UNSAFE_PATH', p)
    return p

def safe_relative(p):
    need(isinstance(p, str) and p and '\\' not in p and ':' not in p
         and not p.startswith('/') and all(x not in ('', '.', '..') for x in p.split('/')),
         'UNSAFE_PAYLOAD_PATH', p)
    need(not any(re.match(r'(?i)^(con|prn|aux|nul|com[1-9]|lpt[1-9])(?:\.|$)', x)
                 or x.endswith((' ', '.')) for x in p.split('/')), 'DEVICE_PATH', p)
    return p

def records(j):
    if isinstance(j, dict):
        yield j
        for v in j.values():
            yield from records(v)
    elif isinstance(j, list):
        for v in j:
            yield from records(v)

def write(name, data):
    need(not (OWN/'inventory.json').exists(), 'SEALED_OUTPUT_IMMUTABLE')
    p = OWN/safe_relative(name)
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open('x', encoding='utf-8', newline='\n') as f:
        json.dump(data, f, indent=2, ensure_ascii=False)
        f.write('\n')

class Registry:
    def __init__(self):
        self.files = {}
        self.content = {}

    def add(self, p, expected=None):
        p = norm(p)
        q = ROOT/p
        need(q.is_file() and not q.is_symlink(), 'MISSING_OR_LINKED_INPUT', p)
        b = q.read_bytes()
        h = sha(b)
        if expected:
            need(h == expected, 'INPUT_HASH_DRIFT', p)
        if p in self.files:
            need(h == self.files[p]['sha256'], 'INPUT_CHANGED_DURING_READ', p)
        self.files[p] = {'path': p, 'sha256': h, 'bytes': len(b)}
        return b

    def json(self, p, expected=None):
        return loads(self.add(p, expected))

    def inventory(self, p, expected=None):
        j = self.json(p, expected)
        rows = j.get('files', j.get('artifacts'))
        need(isinstance(rows, list), 'BAD_INVENTORY', p)
        seen = set()
        for row in rows:
            name = norm(row['path'])
            need(name not in seen, 'DUPLICATE_INVENTORY_PATH', name)
            seen.add(name)
            self.add(name, row['sha256'])
        return j

    def after(self):
        out = []
        for p, r in sorted(self.files.items()):
            h = sha((ROOT/p).read_bytes())
            need(h == r['sha256'], 'PROTECTED_INPUT_CHANGED', p)
            out.append(dict(r, before_sha256=r['sha256'], after_sha256=h, unchanged=True))
        return out

def class_info(b):
    need(b[:4] == b'\xca\xfe\xba\xbe', 'INVALID_CLASS_MAGIC')
    pos = 8
    def u(n):
        nonlocal pos
        need(pos+n <= len(b), 'TRUNCATED_CLASS')
        v = int.from_bytes(b[pos:pos+n], 'big')
        pos += n
        return v
    cp = [None]*u(2)
    i = 1
    while i < len(cp):
        tag = u(1)
        if tag == 1:
            n = u(2)
            need(pos+n <= len(b), 'TRUNCATED_UTF')
            cp[i] = ('u', b[pos:pos+n].decode('utf-8', errors='replace'))
            pos += n
        elif tag in (7, 8, 16, 19, 20):
            cp[i] = (tag, u(2))
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            u(4)
        elif tag in (5, 6):
            u(8)
            i += 1
        elif tag == 15:
            u(3)
        else:
            raise Rejected('UNKNOWN_CONSTANT_TAG '+str(tag))
        i += 1
    def utf(k):
        need(0 < k < len(cp) and cp[k] and cp[k][0] == 'u', 'INVALID_UTF')
        return cp[k][1]
    u(2)
    ci = u(2)
    need(cp[ci][0] == 7, 'INVALID_THIS_CLASS')
    name = utf(cp[ci][1])
    u(2)
    for _ in range(u(2)):
        u(2)
    def attrs():
        nonlocal pos
        out = []
        for _ in range(u(2)):
            k, n = utf(u(2)), u(4)
            need(pos+n <= len(b), 'TRUNCATED_ATTRIBUTE')
            out.append((k, b[pos:pos+n]))
            pos += n
        return out
    for _ in range(2):
        for _ in range(u(2)):
            u(2); u(2); u(2); attrs()
    a = attrs()
    need(pos == len(b), 'TRAILING_CLASS_BYTES')
    sf = [v for k, v in a if k == 'SourceFile']
    need(len(sf) <= 1, 'DUPLICATE_SOURCEFILE')
    return {'this_class': name, 'source_file': utf(int.from_bytes(sf[0], 'big')) if sf else None}

def java_owners(b):
    text = re.sub(r'//[^\r\n]*|/\*[\s\S]*?\*/|"""[\s\S]*?"""|"(?:\\.|[^"\\])*"|\x27(?:\\.|[^\x27\\])*\x27',
                  ' ', b.decode('utf-8-sig'))
    pkg = re.search(r'\bpackage\s+([\w.]+)\s*;', text)
    need(pkg, 'MISSING_SOURCE_PACKAGE')
    ts = re.findall(r'[A-Za-z_$][\w$]*|[{}.@]', text)
    depth, owners = 0, []
    for i, t in enumerate(ts):
        if t == '{':
            depth += 1
        elif t == '}':
            depth -= 1
        elif depth == 0 and t in ('class', 'interface', 'enum', 'record') and (i == 0 or ts[i-1] != '.'):
            owners.append(pkg[1].replace('.', '/')+'/'+ts[i+1])
    need(depth == 0 and owners, 'BAD_SOURCE_STRUCTURE')
    return owners

def owner_for(entry, sources):
    owners = [(s, o) for s in sources for o in s['declared_owners']
              if entry == o+'.class' or entry.startswith(o+'$')]
    need(len(owners) == 1, 'MISSING_OR_AMBIGUOUS_SOURCE_OWNER', entry)
    return owners[0]

def validate_union(classes, ordinary, adapted):
    es = [c['entry'] for c in classes]
    need(len(es) == len(set(es)), 'DUPLICATE_CLASS_IDENTITY')
    need(len(ordinary) == 192 and len(adapted) == 41 and not (set(ordinary) & set(adapted)), 'BASELINE_PARTITION')
    need(set(es) == set(ordinary) | set(adapted), 'BASELINE_IDENTITY_OMITTED_OR_ADDED')
    for c in classes:
        need(c['pipeline'] == ('ordinary' if c['entry'] in ordinary else 'adapted'), 'PIPELINE_PROMOTION')
        if c['provenance_kind'] == 'manual-ordinary-command':
            need('coordinator_report' not in c and c['manual_scope']['classification'] == 'ordinary-source-compilation-manual-command', 'FABRICATED_MANUAL_COORDINATOR')

def validate_chain(prev, cur, transform):
    links = transform['links']
    need(len(links) == len(prev) == len(cur), 'INCOMPLETE_TRANSFORMATION_LINKS')
    need({x['input_entry'] for x in links} == set(prev) and {x['output_entry'] for x in links} == set(cur), 'NONBIJECTIVE_TRANSFORMATION')
    for x in links:
        need(prev[x['input_entry']]['sha256'] == x['input_sha256'] and cur[x['output_entry']]['sha256'] == x['output_sha256'], 'BROKEN_TRANSFORMATION_ENDPOINT')
    if 'plain_audit_jsonl' in transform:
        q = transform['plain_audit_jsonl']
        need(q['available_in_reviewed_inventory'] is False and q['bytes_verified'] is False, 'MISSING_AUDIT_FALSE_VERIFICATION')

def archive_classes(reg, loc, prefix=''):
    b = reg.add(loc['path'], loc.get('sha256'))
    out = {}
    with zipfile.ZipFile(io.BytesIO(b)) as z:
        names = z.namelist()
        need(len(names) == len(set(names)), 'DUPLICATE_ZIP_ENTRY', loc['path'])
        for name in names:
            safe_relative(name.rstrip('/'))
            if name.startswith(prefix) and name.endswith('.class'):
                entry = name[len(prefix):]
                raw = z.read(name)
                ci = class_info(raw)
                need(ci['this_class']+'.class' == entry, 'CLASS_ENTRY_NAME_CONFLICT', name)
                out[entry] = {'entry': entry, 'sha256': sha(raw), 'bytes': len(raw),
                              'this_class': ci['this_class'], 'source_file_attribute': ci['source_file'],
                              'archive_member': name}
    return out

def result_check(report, classes, originals):
    need(report['policy'] == 'resolved-class-structure-v1' and report['original_jar_sha256'] == CORE[JAR], 'STRICT_IDENTITY')
    need(report.get('target_classes_loaded_or_executed') is False and report.get('whole_original_jar_proven') is False, 'STRICT_LIMITS')
    rs = report['results']
    need(len(rs) == len({r['entry'] for r in rs}) and {r['entry'] for r in rs} == set(classes), 'INCOMPLETE_STRICT_SCOPE')
    for r in rs:
        need(r['recompiled_sha256'] == classes[r['entry']]['sha256'], 'CANDIDATE_STRICT_HASH')
        if r['entry'] in originals:
            need(r['original_sha256'] == originals[r['entry']], 'ORIGINAL_STRICT_HASH')
        else:
            need(r['status'] == 'ORIGINAL_MISSING', 'UNBOUND_ORIGINAL')
        if r['status'] == 'MATCH':
            need(not r['differences'] and not r.get('reason'), 'CONTRADICTORY_MATCH')
    counts = collections.Counter(r['status'] for r in rs)
    for key, status in [('matched','MATCH'),('mismatched','MISMATCH'),('unresolved','UNRESOLVED'),('original_missing','ORIGINAL_MISSING')]:
        need(report.get(key) == counts[status], 'STRICT_COUNTER')
    need(report['selected'] == len(rs) and report['selected_scope_matches'] is (len(rs) > 0 and counts['MATCH'] == len(rs)), 'SCOPE_FLAG')

def prepare():
    need(not (OWN/'selection.json').exists(), 'PREPARE_EXISTS')
    reg = Registry()
    for p, h in CORE.items():
        reg.add(p, h)
    # Carry immutable authorities and every byte covered by their terminal seals.
    reg.inventory(OLD+'inventory.json', CORE[OLD+'inventory.json'])
    reg.inventory(ADI+'inventory.json', CORE[ADI+'inventory.json'])
    reg.inventory(ORD+'inventory.json')
    for base in (OLD, ADI):
        j = reg.json(base+'protected-hashes.json')
        for row in j['files']:
            reg.add(row['path'], row.get('before_sha256', row.get('beforeSha256')))
    for row in reg.json(ORD+'input-pins.json')['input_files']:
        reg.add(row['path'], row['sha256'])
    for p in [PREFIX+'cycle-v6-coordination/README.md',
              'fabric-mod/docs/deobfuscation/roundtrip/FIFTH-CYCLE.md',
              'fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v5.md',
              'fabric-mod/docs/deobfuscation/roundtrip/adapted-cycle-index-v5.md']:
        reg.add(p)
    # Only stable fifth-cycle snapshot entries related to this bundle.
    supplement = reg.json(SNAP+'supplement-index.json')
    snap_inventory_names = {'apollo-api-v5','apollo-options-v5','hud-editor-v5','coordinates-v5','config-v5','events-v5','lifecycle-v5','render-input-v5','verified-source-bundle-v5','adapted-ledger-v5','apollo-api-frame-v5','events-dependency-v5','hud-switch-field-v5','ordinary-cycle-index-v5','adapted-cycle-index-v5'}
    for row in supplement['files']:
        p = row['path']
        if p.startswith(('adapted-cycle-index/', 'ordinary-union/', 'checked-run-ledgers/', 'source-bundle-baseline/')) or p in ('cumulative-ledger.json','import-provenance.json') or (p.startswith('workstream-inventories/') and pathlib.PurePosixPath(p).stem in snap_inventory_names):
            reg.add(SNAP+p, row['sha256'])
    reg.add(SNAP+'coordinator-review.json')
    old = reg.json(OLD+'selection.json')
    union = reg.json(ORD+'ordinary-union-index.json')
    manual = reg.json(ORD+'manual-ordinary-index.json')
    adapted = reg.json(SNAP+'adapted-cycle-index/adapted-class-index.json')
    need(reg.add(ADI+'adapted-class-index.json') == reg.add(SNAP+'adapted-cycle-index/adapted-class-index.json'), 'ADAPTED_SNAPSHOT_DRIFT')
    ledger = reg.json(union['coordinator_ledger']['path'], union['coordinator_ledger']['sha256'])
    need(ledger['unique_structurally_matched_classes_any_batch'] == 189 and ledger['unique_structurally_matched_classes_complete_batches'] == 185, 'COORDINATOR_COUNTS')
    need(set(ledger['structurally_matched_entries_any_batch']) | {r['entry'] for s in manual['scopes'] for r in s['results']} == set(union['ordinary_entries']), 'ORDINARY_AUTHORITY_CONFLICT')
    classes = []
    sources = {}
    candidates = {}
    members = {}
    def candidate(p, h=None, role='evidence', actual=None):
        p = norm(p)
        actual = norm(actual or p)
        b = reg.add(actual, h)
        key = (p, sha(b))
        if key not in candidates:
            candidates[key] = {'path': p, 'input_path': actual, 'sha256': sha(b), 'bytes': len(b), 'role': role}
        return candidates[key]
    def source(ref, selected=False):
        p = norm(ref['path'])
        b = reg.add(p, ref['sha256'])
        owners = java_owners(b)
        h = sha(b)
        key = h
        if key not in sources:
            sources[key] = {'sha256': h, 'bytes': len(b), 'declared_owners': owners,
                            'paths': [], 'compiler_input_paths': [], 'selected_identity_source': False,
                            'input_path': p}
        s = sources[key]
        need(s['declared_owners'] == owners, 'SOURCE_HASH_OWNER_CONFLICT')
        if p not in s['paths']:
            s['paths'].append(p)
        ip = norm(ref.get('compiler_input_path', p))
        if ip not in s['compiler_input_paths']:
            s['compiler_input_paths'].append(ip)
        s['selected_identity_source'] |= selected
        return {'path': p, 'sha256': h, 'declared_owners': owners, 'compiler_input_path': ip}
    for f in old['files']:
        candidate(f['path'], f['sha256'], f['role'], OLD+'payload/'+f['destination'])
    for c in old['classes']:
        cc = copy.deepcopy(c)
        cc['source'] = source(c['source'], True)
        cc['provenance_kind'] = 'frozen-v5-historical-'+c['pipeline']
        cc['frozen_record_authority'] = {'path': OLD+'selection.json', 'sha256': reg.files[OLD+'selection.json']['sha256']}
        classes.append(cc)
    # New ordinary identities use the real fourth registered coordinator run.
    ordinary_scopes = []
    oldentries = {c['entry'] for c in classes}
    for batch in ('apollo-api-v5','apollo-options-v5'):
        base = 'fabric-mod/build/deobfuscation/roundtrip-fifth-cycle-20261129-import-01/imported/'+batch+'/'
        report = reg.json(base+'report.json')
        strict = reg.json(base+'class-equivalence.json')
        need(report['schema'] == 'original-roundtrip-result-v1' and report['compile_exit'] == 0 and report['classfile_rewriting'] is False, 'AUTHENTIC_ORDINARY_REPORT')
        src = []
        for f in report['inputs']:
            candidate(f['path'], f['sha256'], 'evidence')
            if f['path'].endswith('.java') and '/sources/' in f['path']:
                src.append(source(f))
        emitted = {}
        for e in report['generated_class_entries']:
            b = reg.add(base+'classes/'+e)
            ci = class_info(b)
            need(ci['this_class']+'.class' == e, 'ORDINARY_EMITTED_OWNER')
            emitted[e] = {'sha256': sha(b), **ci, 'external_path': base+'classes/'+e}
        need(set(emitted) == {x.relative_to(ROOT/base/'classes').as_posix() for x in (ROOT/base/'classes').rglob('*.class')}, 'ORDINARY_FULL_EMISSION')
        ordinary_scopes.append({'id': batch, 'provenance_kind': 'authentic-coordinator', 'compiler_report': report,
                                'compiler_report_ref': reg.files[base+'report.json'], 'strict_report_ref': reg.files[base+'class-equivalence.json'],
                                'sources': src, 'full_emitted_classes': emitted, 'full_selected_results': strict['results']})
        candidate(base+'report.json')
        candidate(base+'class-equivalence.json')
        for rr in strict['results']:
            if rr['entry'] in oldentries or rr['status'] != 'MATCH':
                continue
            so, owner = owner_for(rr['entry'], src)
            source(so, True)
            classes.append({'entry': rr['entry'], 'pipeline': 'ordinary', 'source': so,
                            'provenance_kind': 'authentic-coordinator', 'coordinator_report': reg.files[base+'report.json'],
                            'compiler_scope': batch, 'binding': {'declaredOwner': owner, **emitted[rr['entry']]}, 'strict_result': rr,
                            'verificationReport': reg.files[base+'class-equivalence.json'], 'transforms': []})
    manual_scopes = []
    for sc in manual['scopes']:
        so = source(sc['source'], True)
        reg.add(sc['raw_source']['path'], sc['raw_source']['sha256'])
        cmd, res = reg.json(sc['command']), reg.json(sc['result'])
        need(res['exitCode'] == 0 and '-proc:none' in cmd['arguments'] and '-implicit:none' in cmd['arguments'], 'MANUAL_COMPILER_RECEIPT')
        reg.add(sc['compiler']['path'], sc['compiler']['sha256'])
        emitted = archive_classes(reg, {'path': sc['generated_archive']})
        report = reg.json(sc['report'])
        need({r['entry'] for r in report['results']} == set(emitted), 'MANUAL_FULL_SIBLINGS')
        for p in (sc['command'], sc['result'], sc['report']):
            candidate(p)
        manual_scopes.append(dict(sc, full_emitted_classes=emitted))
        for rr in sc['results']:
            need(rr['entry'] not in {c['entry'] for c in classes}, 'MANUAL_DUPLICATE')
            owner_for(rr['entry'], [so])
            classes.append({'entry': rr['entry'], 'pipeline': 'ordinary', 'source': so,
                            'provenance_kind': 'manual-ordinary-command', 'manual_scope': sc,
                            'strict_result': rr, 'emitted_class': emitted[rr['entry']], 'transforms': []})
    for sc in adapted['scopes']:
        for so in sc['sources']:
            source(so)
    for c in adapted['classes']:
        if c['entry'] in oldentries:
            continue
        need(c['new_this_index'] and c['current_match_observations'], 'MISSING_NEW_ADAPTED_ENDPOINT')
        obs = c['current_match_observations'][-1]
        so = source(obs['source_binding']['source'], True)
        classes.append({'entry': c['entry'], 'pipeline': 'adapted', 'source': so,
                        'provenance_kind': 'saved-fifth-cycle-adapted', 'original_sha256': c['original_sha256'],
                        'saved_index_class': c, 'endpoint': obs,
                        'scope_pointer': '/scopes/'+str(next(i for i,s in enumerate(adapted['scopes']) if s['id'] == obs['scope']))})
    validate_union(classes, union['ordinary_entries'], adapted['cumulative_adapted_entries'])
    # Saved adapter consumption catalogs supply exact tools, specs and full records.
    for name in ('consumed-evidence.json', 'supplemental-consumed-evidence.json'):
        for f in reg.json(ADI+name)['files']:
            candidate(f['path'], f['sha256'])
    for base in (OLD, ADI, ORD):
        for p in list(reg.files):
            if p.startswith(base) and '/payload/' not in p and '/validation/' not in p and (ROOT/p).suffix.lower() in ('.json','.md','.py','.ps1','.cjs'):
                candidate(p)
    # Full saved compiler scopes and zero-output failed trials remain accessible.
    raw = reg.json(ADI+'raw-compiler-scopes.json')
    for row in raw['zero-output_failed_compilations']:
        if row.get('source'):
            source(row['source'])
    bindings = reg.json(ADI+'report-bindings.json')
    for row in bindings['stages']:
        for v in row['representations']:
            loc = v['representation']
            b = reg.add(loc['path'], loc['sha256'])
            if loc.get('member'):
                with zipfile.ZipFile(io.BytesIO(b)) as z:
                    b = z.read(loc['member'])
                need(sha(b) == loc['member_sha256'], 'ARCHIVED_FULL_REPORT_HASH')
                key = sha(b)
                members[key] = {'archive': loc['path'], 'archive_sha256': loc['sha256'],
                                'member': loc['member'], 'sha256': key, 'bytes': len(b)}
            elif loc.get('gzip'):
                need(sha(gzip.decompress(b)) == v['exact_uncompressed_sha256'], 'GZIP_FULL_REPORT_HASH')
    # Complete protected before set is captured before the first payload write.
    before = sorted(reg.files.values(), key=lambda x:x['path'])
    write('protected-before.json', {'schema': 'verified-source-bundle-v6-before', 'files': before})
    original_hashes = {}
    with zipfile.ZipFile(ROOT/JAR) as z:
        need(len(z.namelist()) == len(set(z.namelist())), 'ORIGINAL_DUPLICATE_ENTRY')
        for n in z.namelist():
            if n.endswith('.class'):
                original_hashes[n] = sha(z.read(n))
    # Every copied source unit is unique by actual bytes, not path aliases.
    selected_hashes = {c['source']['sha256'] for c in classes}
    for c in candidates.values():
        if c['role'] == 'source':
            source({'path': c['path'], 'sha256': c['sha256']}, c['sha256'] in selected_hashes)
    for so in sources.values():
        so['destination'] = 'sources/'+so['sha256']+'/'+pathlib.PurePosixPath(so['paths'][0]).name
        safe_relative(so['destination'])
    # Deduplicate safe payload objects; no generated/original/shaded donor JARs.
    dep_hashes = {f['sha256'] for f in old['files'] if f['role'] == 'dependency'}
    payload, external = {}, {}
    for c in candidates.values():
        p, h = c['input_path'], c['sha256']
        suffix = pathlib.PurePosixPath(c['path']).suffix.lower()
        if h in sources:
            continue
        if suffix in ('.class','.zip','.exe','.dll','.jar'):
            if suffix != '.jar' or h not in dep_hashes:
                external[p] = reg.files[p]
                continue
            dest = 'dependencies/'+h+'/'+pathlib.PurePosixPath(c['path']).name
            role = 'dependency'
        else:
            # Unknown binary payloads are not accepted as disguised metadata.
            b = reg.add(p, h)
            need(not b.startswith((b'\xca\xfe\xba\xbe',b'PK\x03\x04',b'MZ')), 'DISGUISED_BINARY_PAYLOAD', p)
            dest = 'evidence/'+h+'/'+pathlib.PurePosixPath(c['path']).name
            role = c['role']
        key = (h, role == 'dependency')
        if key not in payload:
            payload[key] = {'sha256': h, 'bytes': c['bytes'], 'destination': dest, 'input_path': p,
                            'role': role, 'original_paths': []}
        payload[key]['original_paths'].append(c['path'])
    for so in sources.values():
        payload[(so['sha256'],False)] = {'sha256': so['sha256'], 'bytes': so['bytes'],
            'destination': so['destination'], 'input_path': so['input_path'], 'role': 'source', 'original_paths': sorted(so['paths'])}
    for m in members.values():
        if (m['sha256'],False) not in payload:
            payload[(m['sha256'],False)] = dict(m, role='archived-full-report', destination='evidence-members/'+m['sha256']+'/full-report.json', original_paths=[m['archive']+'!/'+m['member']])
    # Hash every external archive in the consumed proof closure, not just endpoints.
    for p, f in reg.files.items():
        if pathlib.PurePosixPath(p).suffix.lower() in ('.zip','.jar','.class','.exe','.dll'):
            if f['sha256'] not in dep_hashes or pathlib.PurePosixPath(p).suffix.lower() != '.jar':
                external[p] = f
    # A subsequent audit rechecks all archive class maps and all original identities.
    for sc in ordinary_scopes:
        report = reg.json(sc['strict_report_ref']['path'])
        result_check(report, sc['full_emitted_classes'], original_hashes)
    for sc in manual_scopes:
        result_check(reg.json(sc['report']), sc['full_emitted_classes'], original_hashes)
    plan = {'schema': 'verified-source-bundle-v6-selection', 'stable_baseline': {'ordinary':192,'authentic_coordinator':189,'genuine_manual':3,'adapted_nonordinary':41,'total':233},
            'ordinary_entries': union['ordinary_entries'], 'adapted_entries': adapted['cumulative_adapted_entries'],
            'classes': sorted(classes,key=lambda c:c['entry']), 'sources': sorted(sources.values(),key=lambda s:s['destination']),
            'files': sorted(payload.values(),key=lambda f:f['destination']), 'ordinary_scopes':ordinary_scopes,
            'manual_scopes':manual_scopes, 'adapted_index_ref': reg.files[SNAP+'adapted-cycle-index/adapted-class-index.json'],
            'adapted_scope_count':len(adapted['scopes']), 'baseline_v5_class_count':178,
            'new_ordinary_entries': [], 'new_adapted_entries': [], 'limits':LIMITS}
    need(len({f['destination'].casefold() for f in plan['files']}) == len(plan['files']), 'CASE_COLLIDING_PAYLOAD')
    # Source/check reads after the before record must already have been protected.
    need({x['path']:x['sha256'] for x in before} == {p:f['sha256'] for p,f in reg.files.items()}, 'LATE_UNPROTECTED_INPUT')
    reg.after()
    write('external-inputs.json', {'schema':'verified-source-bundle-v6-external-inputs','files':sorted(external.values(),key=lambda f:f['path']),
                                 'all_generated_class_bytes_external':True, 'config_missing_audit_bytes_not_listed_as_files':True})
    write('selection.json', plan)
    write('original-class-hashes.json', {'archive':reg.files[JAR], 'entries':original_hashes})
    print(json.dumps({'status':'PREPARED','classes':len(classes),'selected_source_units':sum(s['selected_identity_source'] for s in sources.values()),
                      'all_source_snapshots':len(sources),'planned_payload_files':len(payload),'protected_files':len(before)}))

def read_owned(name):
    return loads((OWN/name).read_bytes())

def check_protected():
    rows = read_owned('protected-before.json')['files']
    if (OWN/'supplemental-protected-before.json').exists():
        extra=read_owned('supplemental-protected-before.json')['files']
        bypath={r['path']:r for r in rows}
        for r in extra:
            if r['path'] in bypath:
                need(bypath[r['path']]['sha256']==r['sha256'],'CONFLICTING_BEFORE_CAPTURE')
            bypath[r['path']]=r
        rows=sorted(bypath.values(),key=lambda r:r['path'])
    out = []
    for row in rows:
        h = sha((ROOT/row['path']).read_bytes())
        need(h == row['sha256'], 'PROTECTED_INPUT_DRIFT', row['path'])
        out.append(dict(row,before_sha256=row['sha256'],after_sha256=h,unchanged=True))
    return out

def metadata_controls(plan, adapted):
    checks = []
    def reject(name, action):
        try:
            action()
        except Rejected as e:
            checks.append({'name':name,'passed':True,'rejection':str(e),'metadata_only':True})
        else:
            raise Rejected('NEGATIVE_CONTROL_ACCEPTED '+name)
    ordinary, ad = plan['ordinary_entries'],plan['adapted_entries']
    reject('omitted-union-identity',lambda:validate_union(plan['classes'][:-1],ordinary,ad))
    reject('duplicated-union-identity',lambda:validate_union(plan['classes']+[plan['classes'][0]],ordinary,ad))
    reject('concurrent-unowned-identity',lambda:validate_union(plan['classes']+[dict(plan['classes'][0],entry='recovery/unowned/New.class')],ordinary,ad))
    q=copy.deepcopy(plan['classes']);next(c for c in q if c['provenance_kind']=='manual-ordinary-command')['coordinator_report']={}
    reject('manual-command-fabricated-as-coordinator',lambda:validate_union(q,ordinary,ad))
    q=copy.deepcopy(plan['classes']);next(c for c in q if c['pipeline']=='adapted')['pipeline']='ordinary'
    reject('adapted-promoted-to-ordinary',lambda:validate_union(q,ordinary,ad))
    sc=next(s for s in adapted['scopes'] if s['id']=='coordinates-v5')
    prev,cur=sc['stages'][2:4]
    t=copy.deepcopy(cur['transformation']);t['links'].pop()
    reject('omitted-chain-noop-link',lambda:validate_chain(prev['classes'],cur['classes'],t))
    t=copy.deepcopy(cur['transformation']);t['links'][0]['input_sha256']='0'*64
    reject('broken-chain-endpoint',lambda:validate_chain(prev['classes'],cur['classes'],t))
    sc=next(s for s in adapted['scopes'] if s['id']=='config-v5/final-subset')
    t=copy.deepcopy(sc['stages'][1]['transformation']);t['plain_audit_jsonl']['bytes_verified']=True
    reject('unavailable-config-audit-claimed-verified',lambda:validate_chain(sc['stages'][0]['classes'],sc['stages'][1]['classes'],t))
    reject('traversal-payload-destination',lambda:safe_relative('../escape'))
    reject('windows-device-payload-destination',lambda:safe_relative('sources/CON.java'))
    return checks

def freeze():
    need(not (OWN/'payload').exists(), 'PAYLOAD_ALREADY_EXISTS')
    check_protected()
    plan = read_owned('selection.json')
    validate_union(plan['classes'], plan['ordinary_entries'], plan['adapted_entries'])
    adapted = loads((ROOT/plan['adapted_index_ref']['path']).read_bytes())
    checks = metadata_controls(plan,adapted)
    write('metadata-controls.json',{'schema':'verified-source-bundle-v6-metadata-controls','passed':len(checks),'checks':checks,'historical_tests_replayed':False})
    rows=[]
    for f in plan['files']:
        dest=safe_relative(f['destination'])
        if f.get('member'):
            need(sha((ROOT/f['archive']).read_bytes())==f['archive_sha256'],'ARCHIVE_DRIFT')
            with zipfile.ZipFile(ROOT/f['archive']) as z:
                b=z.read(f['member'])
        else:
            b=(ROOT/f['input_path']).read_bytes()
        need(sha(b)==f['sha256'],'PAYLOAD_INPUT_DRIFT',dest)
        p=OWN/'payload'/dest
        p.parent.mkdir(parents=True,exist_ok=True)
        with p.open('xb') as stream:
            stream.write(b)
        rows.append({'path':SELF+'payload/'+dest,'sha256':f['sha256'],'bytes':len(b),'role':f['role']})
    write('payload-map.json',{'schema':'verified-source-bundle-v6-payload-map','files':plan['files'],'source_units':plan['sources']})
    write('payload/inventory.json',{'schema':'verified-source-bundle-v6-payload-inventory','files':rows,'excludes':['payload/inventory.json']})
    write('freeze-result.json',{'schema':'verified-source-bundle-v6-freeze','status':'COMPLETE','real_freezes':1,
          'payload_data_files':len(rows),'payload_files_including_inventory':len(rows)+1,'payload_bytes':sum(r['bytes'] for r in rows),
          'selection_sha256':sha((OWN/'selection.json').read_bytes()),'protected_unchanged':bool(check_protected()),
          'compiler_invocations':0,'transform_invocations':0,'oracle_invocations':0,'new_class_matches':0})
    print(json.dumps(read_owned('freeze-result.json')))

def audit():
    need(not (OWN/'frozen-audit.json').exists(),'AUDIT_ALREADY_EXISTS')
    protected=check_protected()
    plan=read_owned('selection.json')
    validate_union(plan['classes'],plan['ordinary_entries'],plan['adapted_entries'])
    inventory=read_owned('payload/inventory.json')['files']
    for r in inventory:
        b=(ROOT/r['path']).read_bytes()
        need(sha(b)==r['sha256'],'PAYLOAD_HASH_DRIFT',r['path'])
        need(not b.startswith(b'\xca\xfe\xba\xbe'),'LOOSE_CLASS_PAYLOAD')
    actual={p.relative_to(ROOT).as_posix() for p in (OWN/'payload').rglob('*') if p.is_file()}
    need(actual=={r['path'] for r in inventory}|{SELF+'payload/inventory.json'},'PAYLOAD_INVENTORY_COVERAGE')
    originals=read_owned('original-class-hashes.json')['entries']
    original_streams=set(originals.values())
    original_names=set(originals)
    dep_entries={}
    multirelease=[]
    dep_stream_count=0
    for f in plan['files']:
        if f['role']!='dependency':
            continue
        p=OWN/'payload'/f['destination']
        with zipfile.ZipFile(p) as z:
            ns=z.namelist()
            need(len(ns)==len(set(ns)),'DUPLICATE_DEPENDENCY_ENTRY')
            classes=[]
            for n in ns:
                safe_relative(n.rstrip('/'))
                if n.startswith('META-INF/versions/'):
                    multirelease.append({'dependency_sha256':f['sha256'],'entry':n,
                        'policy':'Preserve exact upstream archive only; reject use as an unqualified exact-entry dependency view. No view is built or classpath run here.'})
                if n.endswith('.class'):
                    raw=z.read(n);h=sha(raw)
                    need(h not in original_streams,'ORIGINAL_CLASS_STREAM_COPIED',n)
                    classes.append({'entry':n,'sha256':h,'overlaps_original_entry_name':n in original_names})
                    dep_entries.setdefault(n,[]).append({'dependency_sha256':f['sha256'],'class_sha256':h})
                    dep_stream_count+=1
            f['dependency_class_count']=len(classes)
    overlaps=[{'entry':n,'owners':v,'conflicting':len({x['class_sha256'] for x in v})>1,
               'classpath_policy':'Do not combine conflicting or duplicate owners; choose exact historical scope pins.'}
              for n,v in sorted(dep_entries.items()) if len(v)>1 or n in original_names]
    dependency_guards={'schema':'verified-source-bundle-v6-dependency-guards',
          'archives':[{'path':f['destination'],'sha256':f['sha256'],'class_count':f['dependency_class_count']} for f in plan['files'] if f['role']=='dependency'],
          'class_streams_scanned':dep_stream_count,'original_class_streams':len(original_streams),
          'duplicate_or_original_name_entries':overlaps,'multi_release_entries':multirelease,
          'flat_classpath_approved':False,'exact_entry_views_materialized':0,'exact_original_class_streams_copied':0}
    reg=Registry()
    ad=reg.json(plan['adapted_index_ref']['path'],plan['adapted_index_ref']['sha256'])
    stages=0;noop=0;nonmatches=[];closure=[];missing=[]
    for sc in ad['scopes']:
        prev=None
        for st in sc['stages']:
            actual=archive_classes(reg,st['archive'],st['archive_prefix'])
            need(actual==st['classes'],'FULL_ARCHIVED_STAGE_SCOPE_DRIFT',(sc['id'],st['name']))
            if st['transformation']:
                need(prev is not None,'CHAIN_WITHOUT_PREDECESSOR')
                validate_chain(prev['classes'],st['classes'],st['transformation'])
                stages+=len(st['transformation']['links'])
                noop+=sum(x['input_sha256']==x['output_sha256'] for x in st['transformation']['links'])
                if 'plain_audit_jsonl' in st['transformation']:
                    missing.append({'scope':sc['id'],'stage':st['name'],'limitation':st['transformation']['plain_audit_jsonl'],
                                    'summary':st['transformation']['audit'],'full_output_inventory':st['transformation']['archive_projection'],
                                    'input_archive':prev['archive'],'output_archive':st['archive']})
            if st['strict_report']:
                report=reg.json(st['strict_report']['path'],st['strict_report']['sha256'])
                result_check(report,actual,originals)
                for rr in report['results']:
                    if rr['status']!='MATCH':
                        nonmatches.append({'scope':sc['id'],'stage':st['name'],'report':st['strict_report'],'result':rr})
            prev=st
        closure.extend(sc['source_units'])
    need(len(missing)==4,'CONFIG_MISSING_AUDIT_DISCLOSURE_COUNT')
    # Old explicit chains are verified individually; byte-identical steps retained.
    old=loads((ROOT/(OLD+'selection.json')).read_bytes())
    old_stage=0;old_noop=0;loose_checks=0
    for c in old['classes']:
        previous=c['binding']['candidateClass']
        for tr in c.get('transforms',[]):
            need(tr['inputClass']['sha256']==previous['sha256'],'OLD_CHAIN_GAP')
            for key in ('inputClass','outputClass'):
                b=(ROOT/tr[key]['path']).read_bytes()
                need(sha(b)==tr[key]['sha256'],'OLD_STAGE_CLASS_DRIFT')
                class_info(b);loose_checks+=1
            old_stage+=1
            old_noop+=tr['inputClass']['sha256']==tr['outputClass']['sha256']
            previous=tr['outputClass']
        need(previous['sha256']==c['verifiedClass']['sha256'],'OLD_FINAL_CHAIN_GAP')
        b=(ROOT/c['verifiedClass']['path']).read_bytes()
        need(sha(b)==c['verifiedClass']['sha256'],'OLD_FINAL_CLASS_DRIFT')
        ci=class_info(b)
        need(ci['this_class']+'.class'==c['entry'],'OLD_FINAL_OWNER_DRIFT')
        loose_checks+=1
    for sc in plan['ordinary_scopes']:
        result_check(loads((ROOT/sc['strict_report_ref']['path']).read_bytes()),sc['full_emitted_classes'],originals)
    for sc in plan['manual_scopes']:
        actual=archive_classes(reg,{'path':sc['generated_archive']})
        need(actual==sc['full_emitted_classes'],'MANUAL_EMITTED_SCOPE_DRIFT')
        result_check(loads((ROOT/sc['report']).read_bytes()),actual,originals)
    # Audit reads must be inside the complete captured input closure.
    protected_map={r['path']:r['sha256'] for r in protected}
    for p,f in reg.files.items():
        need(protected_map.get(p)==f['sha256'],'AUDIT_UNPROTECTED_READ',p)
    unavailable_audits={'schema':'verified-source-bundle-v6-unavailable-audits','stages':missing,
         'bytes_available':False,'bytes_verified':False,'reconstructed':False}
    failures={'schema':'verified-source-bundle-v6-failures','fifth_cycle_stage_observations':nonmatches,
         'frozen_v5_all_preserved_failures':read_owned_payload_json(plan,OLD+'all-preserved-failures.json'),
         'frozen_v5_selected_failures':read_owned_payload_json(plan,OLD+'selected-failures.json'),
         'failed_compiler_scopes':read_owned_payload_json(plan,ADI+'raw-compiler-scopes.json')['zero-output_failed_compilations'],
         'counts_are_observations_not_unique_classes':True}
    # Per-class source proofs retain failed/full historical scope status.
    units=[]
    for so in plan['sources']:
        if not so['selected_identity_source']:
            continue
        cs=[c for c in plan['classes'] if c['source']['sha256']==so['sha256']]
        expected=sorted(e for e in originals if any(e==o+'.class' or e.startswith(o+'$') for o in so['declared_owners']))
        witnesses=[]
        for sc in ad['scopes']:
            for u in sc['source_units']:
                if u['source']['sha256']==so['sha256']:
                    witnesses.append({'scope':sc['id'],'saved_source_unit':u})
        ordinary_witness=[]
        for sc in plan['ordinary_scopes']:
            if any(s['sha256']==so['sha256'] for s in sc['sources']):
                es=[e for e in sc['full_emitted_classes'] if any(e==o+'.class' or e.startswith(o+'$') for o in so['declared_owners'])]
                ordinary_witness.append({'scope':sc['id'],'compile_exit':sc['compiler_report']['compile_exit'],'emitted':es,
                    'complete':set(expected)==set(es) and all(r['status']=='MATCH' for r in sc['full_selected_results'] if r['entry'] in es)})
        for sc in plan['manual_scopes']:
            if sc['source']['sha256']==so['sha256']:
                ordinary_witness.append({'scope':sc['id'],'provenance':'manual-command','emitted':list(sc['full_emitted_classes']),'complete':True})
        baseline=[]
        for c in cs:
            if c['provenance_kind'].startswith('frozen-v5-'):
                compile_j=loads((ROOT/c['compileEvidence']['path']).read_bytes())
                strict_j=loads((ROOT/c['verificationReport']['path']).read_bytes())
                selected=[r for r in strict_j['results'] if any(r['entry']==o+'.class' or r['entry'].startswith(o+'$') for o in so['declared_owners'])]
                emitted=[e for e in compile_j.get('generated_class_entries',[]) if any(e==o+'.class' or e.startswith(o+'$') for o in so['declared_owners'])]
                baseline.append({'compile_report':c['compileEvidence'],'strict_report':c['verificationReport'],
                    'saved_compiler_exit':compile_j.get('compile_exit',compile_j.get('exitCode',compile_j.get('exit_code'))),
                    'full_compiler_selected_scope_matches':compile_j.get('selected_scope_matches'),
                    'source_owned_emitted':emitted,'source_owned_selected_results':selected,
                    'complete':compile_j.get('compile_exit')==0 and set(emitted)==set(expected)=={r['entry'] for r in selected}
                               and all(r['status']=='MATCH' for r in selected)})
        complete=any(w['complete'] for w in ordinary_witness+baseline) or any(w['saved_source_unit'].get('fully_matching_saved_emitted_closure',False) for w in witnesses)
        units.append({'source_sha256':so['sha256'],'payload_source':so['destination'],'declared_owners':so['declared_owners'],
          'selected_identities':[c['entry'] for c in cs],'expected_original_owner_and_siblings':expected,
          'complete_source_proof':complete,'ordinary_witnesses':ordinary_witness,'frozen_baseline_witnesses':baseline,'adapted_witnesses':witnesses,
          'source_text_or_runtime_proven':False})
    write('dependency-overlap-guards.json',dependency_guards)
    write('unavailable-config-audits.json',unavailable_audits)
    write('selected-failures.json',failures)
    write('source-unit-closures.json',{'schema':'verified-source-bundle-v6-source-closures','selected_units':len(units),
          'complete_proven_units':sum(u['complete_source_proof'] for u in units),'units':units,
          'all_saved_fifth_cycle_unit_observations':closure,'limits':LIMITS})
    write('frozen-audit.json',{'schema':'verified-source-bundle-v6-audit','status':'PASS','ordinary':192,'coordinator_ordinary':189,'manual_ordinary':3,
          'adapted_nonordinary':41,'union':233,'selected_java_source_units':len(units),
          'complete_proven_selected_source_units':sum(u['complete_source_proof'] for u in units),
          'all_java_source_snapshots':len(plan['sources']),'supplementary_or_failed_source_snapshots':len(plan['sources'])-len(units),
          'payload_data_files':len(inventory),'payload_files_including_inventory':len(inventory)+1,'payload_data_bytes':sum(r['bytes'] for r in inventory),
          'frozen_v5_per_class_transform_stages':old_stage,'frozen_v5_byte_identical_stages':old_noop,
          'fifth_cycle_scope_per_class_transform_links':stages,'fifth_cycle_byte_identical_links':noop,
          'fifth_cycle_nonmatch_stage_observations':len(nonmatches),'explicit_unavailable_config_audits':len(missing),
          'external_loose_class_hash_checks':loose_checks,'dependency_archives':sum(f['role']=='dependency' for f in plan['files']),
          'dependency_class_streams_scanned':dep_stream_count,'protected_files':len(protected),
          'original_class_bytes_copied':0,'generated_class_bytes_copied':0,'original_or_shaded_donor_jars_copied':0,
          'compiler_invocations':0,'transform_invocations':0,'oracle_invocations':0,'target_loads_or_executions':0,'new_class_MATCH_counts':0,
          'payload_inventory_sha256':sha((OWN/'payload/inventory.json').read_bytes()),'selection_sha256':sha((OWN/'selection.json').read_bytes()),'limits':LIMITS})
    print(json.dumps(read_owned('frozen-audit.json')))

def read_owned_payload_json(plan, original):
    rows=[f for f in plan['files'] if original in f['original_paths']]
    need(len(rows)==1,'MISSING_DURABLE_METADATA',original)
    return loads((OWN/'payload'/rows[0]['destination']).read_bytes())

def seal():
    need(not (OWN/'inventory.json').exists(),'ALREADY_SEALED')
    need((ROOT/DOC).is_file() and (OWN/'RESULT.md').is_file(),'MISSING_FINAL_DOC')
    audit=read_owned('frozen-audit.json')
    need(audit['status']=='PASS','UNPASSED_AUDIT')
    need(read_owned('binding-completion.json')['status']=='PASS','INCOMPLETE_BINDING_ADDENDUM')
    protected=check_protected()
    write('protected-hashes.json',{'schema':'verified-source-bundle-v6-protected-before-after','all_unchanged':True,'files':protected})
    write('invocation-inventory.json',{'schema':'verified-source-bundle-v6-invocations',
          'actual_new_wrapper_commands':['py -3 -B '+SELF+'bundle.py prepare','py -3 -B '+SELF+'bundle.py freeze','py -3 -B '+SELF+'bundle.py audit','py -3 -B '+SELF+'complete_bindings.py','py -3 -B '+SELF+'bundle.py seal'],
          'actual_wrapper_attempts_before_final_verification':[
              {'command':'bundle.py prepare','attempts':1,'exit_codes':[0]},
              {'command':'bundle.py freeze','attempts':1,'exit_codes':[0]},
              {'command':'bundle.py audit','attempts':1,'exit_codes':[0]},
              {'command':'complete_bindings.py','attempts':2,'exit_codes':[1,0],
               'preserved_failure':'evidence/operation-binding-completion-failure-001.json',
               'cause':'New addendum initially recognized only a gzip flag; authentic HUD records instead identify compressed files by path and uncompressed hashes. Wrapper corrected; no historical evidence changed.'},
              {'command':'bundle.py seal','attempts':1,'exit_codes':[0]}],
          'historical_commands':'Preserved unchanged as proof bytes in payload; not executed.',
          'compiler':0,'javac':0,'historical_transforms':0,'oracle':0,'target_interpreter':0,'target_loading':0,'downloads':0,'Git':0,'delegation':0,
          'new_class_MATCH_counts':0,'metadata_control_count':read_owned('metadata-controls.json')['passed'],
          'operation_receipts':'evidence/operation-*.json; failed wrapper preparation/audits are preserved there.'})
    write('seal-receipt.json',{'schema':'verified-source-bundle-v6-seal','status':'SEALED','all_protected_unchanged':True,
          'audit_sha256':sha((OWN/'frozen-audit.json').read_bytes()),'doc_sha256':sha((ROOT/DOC).read_bytes()),
          'terminal_inventory_covers_all_owned_files_plus_doc_except_itself':True,'new_matches':0})
    paths=sorted([p for p in OWN.rglob('*') if p.is_file()]+[ROOT/DOC],key=lambda p:p.as_posix())
    rows=[{'path':p.relative_to(ROOT).as_posix(),'sha256':sha(p.read_bytes()),'bytes':p.stat().st_size} for p in paths]
    write('inventory.json',{'schema':'verified-source-bundle-v6-terminal-inventory','path_base':'repository-root',
          'excludes':[SELF+'inventory.json'],'files':rows})
    print(json.dumps({'status':'SEALED','terminal_files':len(rows),'inventory_sha256':sha((OWN/'inventory.json').read_bytes())}))

def verify():
    inv=read_owned('inventory.json')
    expected={r['path'] for r in inv['files']}
    actual={p.relative_to(ROOT).as_posix() for p in OWN.rglob('*') if p.is_file() and p.name!='inventory.json'}
    # Only the root terminal inventory is excluded; payload inventory is covered.
    actual={p.relative_to(ROOT).as_posix() for p in OWN.rglob('*') if p.is_file() and p!=OWN/'inventory.json'}|{DOC}
    need(expected==actual,'TERMINAL_INVENTORY_COVERAGE')
    for row in inv['files']:
        need(sha((ROOT/row['path']).read_bytes())==row['sha256'],'TERMINAL_HASH_DRIFT',row['path'])
    data=[]
    for directory in ('payload','payload-addendum'):
        rows=read_owned(directory+'/inventory.json')['files']
        names={r['path'] for r in rows}|{SELF+directory+'/inventory.json'}
        present={p.relative_to(ROOT).as_posix() for p in (OWN/directory).rglob('*') if p.is_file()}
        need(names==present,'FINAL_PAYLOAD_INVENTORY_COVERAGE',directory)
        for r in rows:
            need(sha((ROOT/r['path']).read_bytes())==r['sha256'],'FINAL_PAYLOAD_BYTES_DRIFT',r['path'])
        data.extend(rows)
    sources=[r['sha256'] for r in data if r['role']=='source']
    need(len(sources)==len(set(sources))==read_owned('binding-completion.json')['all_source_snapshots'],'DUPLICATED_SOURCE_BYTES')
    check_protected()
    print(json.dumps({'status':'VERIFIED','terminal_files':len(expected),'protected_files':len(read_owned('protected-before.json')['files']),
                      'protected_file_union':len(check_protected()),'payload_data_files':len(data),'source_snapshots':len(sources),
                      'inventory_sha256':sha((OWN/'inventory.json').read_bytes()),'new_class_matches':0}))

if __name__=='__main__':
    command=sys.argv[1] if len(sys.argv)==2 else ''
    need(command in ('prepare','freeze','audit','seal','verify'),'USAGE: bundle.py prepare|freeze|audit|seal|verify')
    try:
        globals()[command]()
    except Exception as exc:
        if not (OWN/'inventory.json').exists():
            name='evidence/operation-'+command+'-failure-'+str(len(list((OWN/'evidence').glob('operation-*.json')))+1).zfill(3)+'.json'
            write(name,{'command':command,'exit':1,'type':type(exc).__name__,'diagnostic':str(exc),'traceback':traceback.format_exc(),
                        'target_compiler_or_oracle_invocations':0,'partial_outputs_must_be_inspected_before_retry':True})
        raise
