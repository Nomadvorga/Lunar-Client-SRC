"""Finite saved-byte inventory. Never imports or runs any historical helper.

Only writes this new candidate directory. No compiler, JVM, oracle, transformer,
network, git or target execution is available through this program.
"""
import collections
import gzip
import hashlib
import io
import json
import pathlib
import re
import struct
import sys
import traceback
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
PREFIX = 'decompiled/roundtrip-candidates/'
SELF = PREFIX + 'cycle-index-v6/'
DOC = 'fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v6.md'
LAUNCH = PREFIX + 'cycle-v6-coordination/launch-receipt.json'
FIFTH = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/'
JAR = 'lunar-original.jar'
ORACLE = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
JAR_SHA = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
ORACLE_SHA = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
HEX = re.compile(r'^[0-9a-fA-F]{64}$')

class Rejected(Exception):
    pass

def need(ok, code, detail=''):
    if not ok:
        raise Rejected(code + (': ' + str(detail) if detail else ''))

def sha(raw):
    return hashlib.sha256(raw).hexdigest()

def stable(value):
    return json.dumps(value, ensure_ascii=True, sort_keys=True, separators=(',', ':')).encode()

def loads(raw):
    return json.loads(raw.decode('utf-8-sig'))

def norm(p):
    p = str(p).replace('\\', '/')
    root = ROOT.as_posix().rstrip('/') + '/'
    if p.lower().startswith(root.lower()):
        p = p[len(root):]
    return p

def safe(p):
    p = str(p)
    need('\\' not in p and not p.startswith('/') and ':' not in p
         and all(x not in ('', '.', '..') for x in p.split('/')), 'UNSAFE_MEMBER', p)
    return p

def mutable(p):
    n = norm(p).lower()
    return n == '.gitignore' or '.git' in n.split('/') or n.endswith('/head-after.json') or 'coordhead' in n

def write(name, value):
    q = OWN / safe(name)
    q.parent.mkdir(parents=True, exist_ok=True)
    with q.open('x', encoding='utf-8', newline='\n') as out:
        json.dump(value, out, indent=2, ensure_ascii=True)
        out.write('\n')

def class_owner(raw):
    """Read only the class constant pool and this_class. No target definition."""
    need(len(raw) >= 10 and raw[:4] == b'\xca\xfe\xba\xbe', 'BAD_CLASS_MAGIC')
    count = struct.unpack_from('>H', raw, 8)[0]
    cp = [None] * count
    pos = 10
    i = 1
    while i < count:
        need(pos < len(raw), 'TRUNCATED_CONSTANT_POOL')
        tag = raw[pos]
        pos += 1
        if tag == 1:
            n = struct.unpack_from('>H', raw, pos)[0]
            pos += 2
            need(pos + n <= len(raw), 'TRUNCATED_UTF8')
            cp[i] = raw[pos:pos+n].decode('utf-8', errors='surrogateescape')
            pos += n
        elif tag in (7, 8, 16, 19, 20):
            cp[i] = struct.unpack_from('>H', raw, pos)[0]
            pos += 2
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            pos += 4
        elif tag in (5, 6):
            pos += 8
            i += 1
        elif tag == 15:
            pos += 3
        else:
            raise Rejected('UNKNOWN_CONSTANT_POOL_TAG: ' + str(tag))
        i += 1
    need(pos + 6 <= len(raw), 'TRUNCATED_CLASS_HEADER')
    idx = struct.unpack_from('>H', raw, pos + 2)[0]
    need(0 < idx < len(cp) and isinstance(cp[idx], int), 'BAD_THIS_CLASS')
    owner = cp[cp[idx]]
    need(isinstance(owner, str) and bool(owner), 'BAD_OWNER')
    return owner

def source_owner(raw, filename):
    text = raw.decode('utf-8-sig', errors='replace')
    m = re.search(r'(?m)^\s*package\s+([\w.]+)\s*;', text)
    return (m.group(1).replace('.', '/') + '/' if m else '') + pathlib.PurePosixPath(filename).stem

class Registry:
    def __init__(self):
        self.files = {}
        self.unavailable = []
        self.references = []
        self.excluded = []

    def pin(self, path, expected=None, role='consumed-input', required=True):
        p = norm(path)
        if mutable(p):
            self.excluded.append({'path': p, 'role': role, 'reason': 'mutable coordination or Git state; neither pinned nor consumed'})
            return None
        q = pathlib.Path(p) if pathlib.Path(p).is_absolute() else ROOT / p
        if not q.is_file():
            rec = {'path': p, 'expected_sha256': expected, 'role': role,
                   'status': 'UNAVAILABLE', 'bytes_read': False, 'hash_verified': False, 'reconstructed': False}
            self.unavailable.append(rec)
            need(not required, 'REQUIRED_INPUT_UNAVAILABLE', p)
            return None
        if p not in self.files:
            h = hashlib.sha256()
            with q.open('rb') as f:
                for block in iter(lambda: f.read(4 * 1024 * 1024), b''):
                    h.update(block)
            self.files[p] = {'path': p, 'sha256': h.hexdigest(), 'bytes': q.stat().st_size, 'roles': []}
        row = self.files[p]
        if role not in row['roles']:
            row['roles'].append(role)
        if expected:
            good = row['sha256'] == expected.lower()
            self.references.append({'path': p, 'expected_sha256': expected.lower(), 'current_sha256': row['sha256'],
                                    'matches': good, 'role': role})
            need(good or not required, 'INPUT_PIN_MISMATCH', p)
        return row

    def raw(self, p, expected=None, role='metadata', required=True):
        row = self.pin(p, expected, role, required)
        if row is None:
            return None
        return (ROOT / row['path']).read_bytes()

    def json(self, p, expected=None, role='metadata', required=True):
        raw = self.raw(p, expected, role, required)
        return loads(raw) if raw is not None else None

    def after(self):
        rows = []
        for p, before in sorted(self.files.items()):
            q = ROOT / p
            need(q.is_file(), 'PROTECTED_INPUT_DISAPPEARED', p)
            h = hashlib.sha256()
            with q.open('rb') as f:
                for block in iter(lambda: f.read(4*1024*1024), b''):
                    h.update(block)
            after = h.hexdigest()
            need(after == before['sha256'], 'PROTECTED_INPUT_DRIFT', p)
            rows.append(dict(before, before_sha256=before['sha256'], after_sha256=after, unchanged=True))
        return rows

def terminal_rows(j):
    for k in ('files', 'artifacts', 'records', 'allOwnedDurableArtifacts'):
        if isinstance(j.get(k), list):
            return j[k]
    raise Rejected('UNKNOWN_TERMINAL_SCHEMA')

def walk(value, pointer=''):
    if isinstance(value, dict):
        yield pointer, value
        for k, v in value.items():
            yield from walk(v, pointer + '/' + str(k).replace('~', '~0').replace('/', '~1'))
    elif isinstance(value, list):
        for i, v in enumerate(value):
            yield from walk(v, pointer + '/' + str(i))

def check_report(j, originals, candidate_gate=False):
    need(j['policy'] == 'resolved-class-structure-v1', 'STRICT_POLICY_CHANGED')
    need(j.get('original_jar_sha256') == ('' if candidate_gate else JAR_SHA), 'REPORT_ORIGINAL_JAR')
    rows = j['results']
    need(len(rows) == j['selected'], 'FULL_SCOPE_COUNT')
    entries = [r['entry'] for r in rows]
    need(len(entries) == len(set(entries)), 'DUPLICATE_SELECTED_CLASS')
    counts = collections.Counter(r['status'] for r in rows)
    for k, status in [('matched', 'MATCH'), ('mismatched', 'MISMATCH'), ('unresolved', 'UNRESOLVED'), ('original_missing', 'ORIGINAL_MISSING')]:
        need(j.get(k, 0) == counts[status], 'STRICT_STATUS_COUNT', (k, counts))
    need(sum(counts.values()) == sum(j.get(k, 0) for k in ('matched','mismatched','unresolved','original_missing')), 'UNKNOWN_STRICT_STATUS')
    for r in rows:
        e = safe(r['entry'])
        if e in originals:
            need(r.get('original_sha256') == originals[e]['sha256'], 'REPORT_ORIGINAL_CLASS_SHA', e)
        else:
            need(r['status'] == 'ORIGINAL_MISSING' and not r.get('original_sha256'), 'ALIAS_NOT_TRANSPARENT_ORIGINAL_MISSING', e)
        if r['status'] == 'MATCH':
            need(not r.get('differences') and HEX.fullmatch(r.get('recompiled_sha256', '')), 'BAD_MATCH_ROW', e)
    if isinstance(j.get('original_only'), list):
        only = j['original_only']
        need(len(only) == j['original_only_count'], 'ORIGINAL_ONLY_COUNT')
        need(set(only) == set(originals) - set(entries), 'ORIGINAL_ONLY_MEMBERSHIP')
    elif 'original_only' in j:
        for k in ('original_only','original_only_count'):
            receipt=j[k]
            need(isinstance(receipt,dict) and receipt.get('omitted_from_selected_view') is True
                 and receipt.get('count')==len(set(originals)-set(entries))
                 and isinstance(receipt.get('full_report'),str), 'BAD_ORIGINAL_ONLY_OMISSION_RECEIPT')
    return counts

def main():
    need(not (OWN/'scan-summary.json').exists(), 'SCAN_ALREADY_COMPLETED')
    reg = Registry()
    launch = reg.json(LAUNCH)
    need(len(launch['agents']) == 15 and len({x['scope'] for x in launch['agents']}) == 15, 'LAUNCH_SCOPE_COVERAGE')
    reg.pin(PREFIX+'cycle-v6-coordination/README.md', role='coordination-scope')
    reg.pin('fabric-mod/docs/deobfuscation/roundtrip/FIFTH-CYCLE.md', role='fifth-cycle-context')
    reg.pin(JAR, JAR_SHA, 'original-archive')
    reg.pin(ORACLE, ORACLE_SHA, 'unchanged-strict-oracle')
    seals = []
    docs = {}
    sources = []
    archive_paths = []
    direct_paths = []
    for agent in launch['agents']:
        scope = agent['scope']
        root = PREFIX + scope + '/'
        ip = root + 'inventory.json'
        inv = reg.json(ip, role='sealed-terminal-inventory')
        rows = terminal_rows(inv)
        paths = [norm(x['path']) for x in rows]
        need(len(paths) == len(set(paths)), 'DUPLICATED_TERMINAL_ENTRY', scope)
        allowed = {f'fabric-mod/docs/deobfuscation/roundtrip/{scope}.md',
                   f'fabric-mod/tools/deobfuscation/roundtrip-batches/{scope}.json'}
        need(all(p.startswith(root) or p in allowed for p in paths), 'TERMINAL_ESCAPE', scope)
        actual = {p.relative_to(ROOT).as_posix() for p in (ROOT/root).rglob('*') if p.is_file()}
        need(actual == {p for p in paths if p.startswith(root)} | {ip}, 'TERMINAL_SUBTREE_COVERAGE', scope)
        need(f'fabric-mod/docs/deobfuscation/roundtrip/{scope}.md' in paths, 'SEALED_DOC_MISSING', scope)
        for x in rows:
            p = norm(x['path'])
            pin = reg.pin(p, x['sha256'], 'sealed-artifact:'+scope)
            need(x.get('bytes', pin['bytes']) == pin['bytes'], 'TERMINAL_BYTE_COUNT', p)
            # Workstream 15 is a pre-reviewed baseline payload, not a new target scope.
            if agent['number'] != 15 and p.startswith(root):
                if p.endswith('.zip') or p.endswith('.jar') and ('proof' in p or 'build' in p):
                    archive_paths.append((scope, p))
                elif p.endswith(('.json', '.json.gz')) and not p.endswith('/inventory.json'):
                    direct_paths.append((scope, p))
                if p.endswith('.java') and '/tools/' not in p and '/source/' not in p:
                    raw = reg.raw(p)
                    sources.append({'scope': scope, 'path': p, 'sha256': sha(raw), 'bytes': len(raw),
                                    'owner': source_owner(raw, p), 'representation': 'loose-source-snapshot'})
        seals.append({'number': agent['number'], 'scope': scope, 'inventory': dict(reg.files[ip]),
                      'native_schema': inv.get('schema'), 'artifact_count': len(rows),
                      'matching_doc': next(p for p in paths if p.endswith('/'+scope+'.md')),
                      'external_allowlisted_files': [p for p in paths if not p.startswith(root)],
                      'all_artifact_bytes_verified': True, 'all_owned_files_covered': True})
        # Retain timing in the exact saved protection receipt; do not turn old late pins into early pins.
        ph = root + 'protected-hashes.json'
        protected = reg.json(ph)
        for ptr, row in walk(protected):
            p = row.get('path')
            if not isinstance(p, str):
                continue
            h = next((row.get(k) for k in ('after_sha256','afterSha256','sha256After','sha256') if isinstance(row.get(k),str) and HEX.fullmatch(row[k])),None)
            if h:
                reg.pin(p, h, 'saved-protection-reference:'+scope, required=False)
    baseline_paths = [FIFTH+'ordinary-union/ordinary-union-index.json', FIFTH+'ordinary-union/manual-ordinary-index.json',
                      FIFTH+'adapted-cycle-index/adapted-class-index.json',
                      PREFIX+'verified-source-bundle-v6/class-proof-bindings.json',
                      PREFIX+'verified-source-bundle-v6/complete-source-unit-closures.json',
                      PREFIX+'verified-source-bundle-v6/external-inputs.json',
                      PREFIX+'verified-source-bundle-v6/unavailable-config-audits.json']
    for p in baseline_paths:
        reg.pin(p, role='frozen-baseline-authority')
    # Capture all current original class digests and names; never copy class streams.
    originals = {}
    with zipfile.ZipFile(ROOT/JAR) as z:
        need(len(z.namelist()) == len(set(z.namelist())), 'DUPLICATE_ORIGINAL_ARCHIVE_ENTRY')
        for n in z.namelist():
            if not n.endswith('.class'):
                continue
            safe(n)
            raw = z.read(n)
            owner = class_owner(raw)
            need(n == owner+'.class', 'ORIGINAL_THIS_CLASS', n)
            originals[n] = {'sha256': sha(raw), 'this_class': owner, 'bytes': len(raw)}
    reports = []
    metadata = []
    refdocs = []
    def consume_json(scope, location, raw):
        try:
            j = loads(raw)
        except (ValueError, UnicodeError):
            return
        ref = dict(location, sha256=sha(raw), bytes=len(raw))
        if isinstance(j,dict) and j.get('policy') == 'resolved-class-structure-v1' and isinstance(j.get('results'),list):
            candidate_gate=scope=='resource-render-v6' and location.get('path','').endswith('/texture-frame-only-gate.json')
            report_originals={r['entry']:{'sha256':r['original_sha256']} for r in j['results']} if candidate_gate else originals
            try:
                check_report(j, report_originals, candidate_gate)
            except Rejected as exc:
                raise Rejected(str(exc)+'; representation='+str(location)) from exc
            header = {k:v for k,v in j.items() if k not in ('results','original_only')}
            reports.append({'scope': scope, 'comparison_kind':'candidate-to-candidate-frame-gate' if candidate_gate else 'original-to-candidate',
                            'representation': ref, 'header': header, 'results': j['results'],
                            'selected_rows_sha256': sha(stable(j['results'])),
                            'full_original_only_present': isinstance(j.get('original_only'),list),
                            'original_only_list_sha256': sha(stable(j['original_only'])) if isinstance(j.get('original_only'),list) else None})
        metadata.append({'scope':scope,'location':ref,'kind':'object' if isinstance(j,dict) else 'array',
                         'keys':list(j) if isinstance(j,dict) else None})
        # Only existing explicitly hash-addressed references; unavailable or historical different bytes remain receipts.
        for ptr, row in walk(j):
            p = row.get('path')
            h = row.get('sha256')
            if isinstance(p,str) and isinstance(h,str) and HEX.fullmatch(h) and (p.startswith(('decompiled/','fabric-mod/','C:','D:')) or p==JAR):
                reg.pin(p,h,'metadata-reference:'+scope,required=False)
                refdocs.append({'document':ref,'pointer':ptr,'path':norm(p),'expected_sha256':h})
        docs[(scope, location.get('path'), location.get('member'))] = j
    for scope,p in direct_paths:
        raw = reg.raw(p)
        if p.endswith('.gz'):
            raw = gzip.decompress(raw)
        consume_json(scope, {'path':p,'container_sha256':reg.files[p]['sha256']}, raw)
    archives = []
    classrows = []
    for scope,p in archive_paths:
        groups = collections.defaultdict(list)
        members = []
        with zipfile.ZipFile(ROOT/p) as z:
            names = [x.filename for x in z.infolist() if not x.is_dir()]
            need(len(names)==len(set(names)), 'DUPLICATE_ARCHIVE_MEMBER', p)
            for n in names:
                safe(n)
                raw = z.read(n)
                h = sha(raw)
                members.append({'member':n,'sha256':h,'bytes':len(raw)})
                if n.endswith('.class'):
                    owner = class_owner(raw)
                    e = owner+'.class'
                    suffix = n[:-len(e)] if n.endswith(e) else None
                    row = {'scope':scope,'archive':p,'archive_sha256':reg.files[p]['sha256'],'member':n,
                           'sha256':h,'bytes':len(raw),'this_class':owner,'entry':e,'stage_prefix':suffix,
                           'original_identical': e in originals and h==originals[e]['sha256']}
                    classrows.append(row)
                    groups[suffix].append({'entry':e,'member':n,'sha256':h,'this_class':owner})
                elif n.endswith('.java'):
                    sources.append({'scope':scope,'path':p,'member':n,'sha256':h,'bytes':len(raw),
                                    'owner':source_owner(raw,n),'representation':'archived-source-snapshot'})
                elif n.endswith(('.json','.json.gz')):
                    if n.endswith('.gz'):
                        raw = gzip.decompress(raw)
                    consume_json(scope, {'path':p,'container_sha256':reg.files[p]['sha256'],'member':n}, raw)
        archives.append({'scope':scope,'path':p,'sha256':reg.files[p]['sha256'],'member_count':len(members),
                         'members':members,'class_groups':[{'prefix':k,'classes':v} for k,v in groups.items()]})
    # Reports are snapshots, not rerun measurements. Every candidate stream is bound by digest AND this_class.
    byclass = collections.defaultdict(list)
    for c in classrows:
        byclass[(c['scope'],c['entry'],c['sha256'])].append(c)
    report_bindings = []
    for i, rep in enumerate(reports):
        rep['id'] = 'report-'+str(i+1).zfill(4)
        bindings = []
        for rr in rep['results']:
            h = rr.get('recompiled_sha256')
            matches = byclass[(rep['scope'], rr['entry'],h)] if h else []
            bindings.append({'entry':rr['entry'],'candidate_sha256':h,'archive_pointers':matches,
                             'status':'BOUND' if matches else 'UNAVAILABLE_IN_OWNED_ARCHIVES'})
        report_bindings.append({'report':rep['id'],'scope':rep['scope'],'classes':bindings,
                                'all_candidate_streams_bound':all(x['archive_pointers'] for x in bindings)})
    before = sorted(reg.files.values(), key=lambda x:x['path'])
    after = reg.after()
    write('inputs-before.json', {'schema':'cycle-index-v6-current-before','timing':'During finite metadata scan, before each consumed input is parsed; earlier read-only reconnaissance is not claimed prehashed.', 'files':before})
    write('protected-hashes.json', {'schema':'cycle-index-v6-current-protection','all_unchanged':True,'files':after})
    write('input-reference-checks.json', {'references':reg.references,'unavailable':reg.unavailable,'excluded_mutable_paths':reg.excluded})
    write('sealed-scopes.json', {'launch_receipt':reg.files[LAUNCH],'scopes':seals})
    write('original-class-index.json', {'archive':reg.files[JAR],'oracle':reg.files[ORACLE],'entries':originals})
    write('saved-strict-reports.json', {'scope':'All direct and archived strict representations in workstreams 1-14; historical carried views remain labelled by path. No combined oracle run.', 'reports':reports})
    write('report-archive-bindings.json', {'bindings':report_bindings})
    write('archive-index.json', {'archives':archives})
    write('source-snapshot-index.json', {'sources':sources})
    write('metadata-index.json', {'documents':metadata,'explicit_hash_references':refdocs})
    summary = {'status':'PASS','sealed_scopes':len(seals),'sealed_artifacts':sum(s['artifact_count'] for s in seals),
               'protected_current_files':len(before),'original_classes':len(originals),'strict_representations':len(reports),
               'strict_representations_with_all_archived_candidates':sum(x['all_candidate_streams_bound'] for x in report_bindings),
               'archives':len(archives),'archived_class_observations':len(classrows),'source_snapshot_observations':len(sources),
               'unavailable_reference_observations':len(reg.unavailable),'historical_reference_hash_differences':sum(not x['matches'] for x in reg.references),
               'new_class_measurements':0,'historical_helper_invocations':0,'class_bytes_copied':0}
    write('scan-summary.json', summary)
    print(json.dumps(summary))

if __name__ == '__main__':
    try:
        main()
    except Exception as exc:
        if not (OWN/'inventory.json').exists():
            n=len(list(OWN.glob('scan-failure-*.json')))+1
            write('scan-failure-'+str(n).zfill(3)+'.json',{'status':'FAILED','error':str(exc),'traceback':traceback.format_exc(),'historical_tools_invoked':0})
        raise
