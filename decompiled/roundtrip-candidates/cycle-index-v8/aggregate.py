"""Saved-evidence-only eighth-cycle index. Never dispatches prior proof tools."""
from __future__ import annotations

import argparse
import copy
import datetime as dt
import difflib
import hashlib
import gzip
import io
import json
import os
from pathlib import Path
import re
import sys
import zipfile
from collections import Counter, defaultdict

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v8.md'
BASE = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'
BASE_SHA = 'a794bc11fd0ff6d265941a34b35bc4bfa2ca194542752cff35e515000bd95c7f'
LAUNCH = ROOT / 'decompiled/roundtrip-candidates/cycle-v8-coordination/launch-receipt.json'
LAUNCH_SHA = 'bfa48f1fcec046bcd8b3f396d2de236e9bff1d7ba9892035f83f4f221344be3d'
PINFILE = OWN / 'protected-hashes.json'


def now():
    return dt.datetime.now(dt.timezone.utc).isoformat()


def digest(path):
    h = hashlib.sha256()
    with path.open('rb') as f:
        for block in iter(lambda: f.read(1024 * 1024), b''):
            h.update(block)
    return h.hexdigest()


def relative(path):
    try:
        return path.relative_to(ROOT).as_posix()
    except ValueError:
        return str(path)


def write_json(path, obj):
    path.write_text(json.dumps(obj, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')


def sha(data):
    return hashlib.sha256(data).hexdigest()


def walk(value, pointer=''):
    if isinstance(value, dict):
        yield pointer, value
        for k, v in value.items():
            if isinstance(v, (dict, list)):
                yield from walk(v, pointer + '/' + str(k).replace('~', '~0').replace('/', '~1'))
    elif isinstance(value, list):
        for i, v in enumerate(value):
            if isinstance(v, (dict, list)):
                yield from walk(v, pointer + '/' + str(i))


def file_ref(ev, path):
    row = ev.pin(path)
    return None if row is None else {'path': relative(Path(path).resolve()), 'sha256': row['before_sha256'], 'bytes': row['length']}


def gzip_json(path, value):
    raw = (json.dumps(value, ensure_ascii=False, separators=(',', ':')) + '\n').encode('utf-8')
    path.write_bytes(gzip.compress(raw, mtime=0))
    reread = gzip.decompress(path.read_bytes())
    if reread != raw:
        raise ValueError('Lossless metadata compression readback mismatch')
    return {'path': relative(path), 'sha256': digest(path), 'bytes': path.stat().st_size, 'expanded_sha256': sha(raw), 'expanded_bytes': len(raw), 'lossless_full_readback': True}


def safe_resolve(text):
    if not isinstance(text, str) or not text or '\x00' in text:
        return None
    text = text.replace('\\', '/')
    if re.search(r'(^|/)[^/]*-v9(/|$)', text) or 'ACCELERATION' in text.upper() or 'research' in text.lower():
        return None
    p = Path(text)
    p = p if p.is_absolute() else ROOT / p
    try:
        return p.resolve()
    except (OSError, ValueError):
        return None


def numeric_exit(d):
    for k in ['exit', 'exit_code', 'exitCode', 'numericExit', 'numeric_exit', 'returncode', 'returnCode', 'compile_exit', 'numericCompilerExit']:
        v = d.get(k)
        if isinstance(v, int) and not isinstance(v, bool):
            return v
    return None


def collect(ev):
    launch = ev.read_json(LAUNCH, 'launch-authority', LAUNCH_SHA)
    scopes = [a['scope'] for a in launch['agents']]
    seal_rows, native, command_rows, report_rows, zip_rows = [], {}, [], [], []
    text_index, corpus_lines, gz_reports, archived_text_rows = [], [], [], []
    expanded_corpus_hash = hashlib.sha256()
    expanded_corpus_bytes = 0
    pathrefs = []

    def consume_json(label, scope, data, container_ref, kind='native-file'):
        nonlocal expanded_corpus_bytes
        try:
            d = json.loads(data.decode('utf-8-sig'))
        except (UnicodeDecodeError, json.JSONDecodeError):
            return
        native[label] = d
        if isinstance(d, dict) and d.get('policy') == 'resolved-class-structure-v1' and isinstance(d.get('results'), list):
            report_rows.append({'scope': scope, 'identity': label, 'representation': container_ref, 'content_sha256': sha(data), 'expanded_bytes': len(data), 'header': {k: v for k, v in d.items() if k not in ['results', 'original_only']}, 'original_only_retained_count': len(d.get('original_only', [])), 'results': d['results'], 'kind': kind})
        if isinstance(d, dict):
            argv = d.get('argv', d.get('args', d.get('command')))
            if isinstance(argv, list) and all(isinstance(x, str) for x in argv) and (argv or d.get('executable')):
                command_rows.append({'scope': scope, 'identity': label, 'representation': container_ref, 'native': d, 'exit_code': numeric_exit(d)})
        # Direct file/hash observations stay distinct from resolved current bytes.
        # Broad historical protection lists are retained losslessly but are not
        # automatically dereferenced into possibly concurrent trees.
        if not any(z in label.lower() for z in ['protected', '/pins/', 'input-before', 'before-pins', 'discovery', 'screening', 'namespace-config', 'selection.json']):
            for ptr, obj in walk(d):
                h = obj.get('sha256', obj.get('sha'))
                path = obj.get('path')
                if isinstance(path, str) and isinstance(h, str) and re.fullmatch('[a-fA-F0-9]{64}', h):
                    pathrefs.append({'scope': scope, 'document': label, 'pointer': ptr, 'path_spelling': path, 'expected_sha256': h.lower()})

    for scope in scopes:
        root = ROOT / 'decompiled/roundtrip-candidates' / scope
        inv = ev.read_json(root / 'inventory.json', 'sealed-terminal-inventory')
        rows = inv if isinstance(inv, list) else inv.get('files', inv.get('artifacts', inv.get('entries', inv.get('rows', inv.get('durableArtifacts')))))
        if not isinstance(rows, list):
            raise ValueError(f'Unknown inventory schema: {scope}')
        seen, conflicts, mismatches = {}, [], []
        for row in rows:
            p = (ROOT / row['path']).resolve()
            allowed_doc = (ROOT / 'fabric-mod/docs/deobfuscation/roundtrip' / (scope + '.md')).resolve()
            if not p.is_relative_to(root.resolve()) and p != allowed_doc:
                raise ValueError(f'Outside sealed scope inventory: {p}')
            obs = ev.pin(p, 'native-terminal-inventory-member')
            key = str(p).casefold()
            h = row['sha256'].lower()
            if key in seen and seen[key] != h:
                conflicts.append(row)
            seen[key] = h
            if not obs or obs['before_sha256'] != h or (row.get('bytes', row.get('size', obs['length'] if obs else None)) != (obs['length'] if obs else None)):
                mismatches.append(row)
        expected = {str(p.resolve()).casefold() for p in root.rglob('*') if p.is_file() and p != root / 'inventory.json'}
        expected.add(str(allowed_doc).casefold())
        if conflicts or mismatches or set(seen) != expected:
            raise ValueError(f'Seal mismatch {scope}: conflicts={len(conflicts)}, mismatches={len(mismatches)}, missing={expected-set(seen)}, extras={set(seen)-expected}')
        seal_rows.append({'scope': scope, 'inventory': file_ref(ev, root / 'inventory.json'), 'row_count': len(rows), 'unique_resolved_paths': len(seen), 'complete_tree_plus_matching_document': True, 'sha_and_length_mismatches': [], 'conflicting_aliases': []})
        files = sorted(p for p in root.rglob('*') if p.is_file())
        # The source freeze is baseline provenance only; do not reinterpret its
        # thousands of content-addressed legacy payloads as new class proposals.
        if scope == 'verified-source-bundle-v8':
            files = [p for p in files if p.parent == root or p.relative_to(root).parts[0] == 'evidence']
        for p in files:
            q = relative(p)
            ref = file_ref(ev, p)
            if p.suffix.lower() in ['.json', '.jsonl', '.md', '.txt', '.tsv', '.log', '.args', '.argfile'] or p.name.endswith('.json.gz'):
                data = p.read_bytes()
                if p.name.endswith('.json.gz'):
                    data = gzip.decompress(data)
                    gz_reports.append({'scope': scope, 'representation': ref, 'expanded_sha256': sha(data), 'expanded_bytes': len(data), 'full_readback': True})
                if p.suffix.lower() == '.json' or p.name.endswith('.json.gz'):
                    consume_json(q, scope, data, ref)
                # Store exact UTF-8 or binary-text bytes in hex only when text is
                # not valid UTF-8. This is metadata, never a class/source payload.
                try:
                    text = data.decode('utf-8')
                    item = {'identity': q, 'sha256': sha(data), 'bytes': len(data), 'encoding': 'utf-8', 'text': text}
                except UnicodeDecodeError:
                    item = {'identity': q, 'sha256': sha(data), 'bytes': len(data), 'encoding': 'hex', 'hex': data.hex()}
                corpus_lines.append(item)
                text_index.append({'identity': q, 'sha256': sha(data), 'bytes': len(data), 'representation': ref})
            if p.suffix.lower() in ['.zip', '.jar']:
                info = {'scope': scope, 'archive': ref, 'entries': [], 'errors': [], 'duplicate_names': []}
                try:
                    with zipfile.ZipFile(p) as z:
                        names = Counter(x.filename for x in z.infolist())
                        info['duplicate_names'] = [n for n, c in names.items() if c > 1]
                        for i, member in enumerate(z.infolist()):
                            if member.is_dir():
                                continue
                            try:
                                content = z.read(member)
                                rec = {'member': member.filename, 'ordinal': i, 'sha256': sha(content), 'bytes': len(content), 'crc32': f'{member.CRC:08x}'}
                                info['entries'].append(rec)
                                if member.filename.lower().endswith(('.json', '.jsonl', '.log', '.args', '.tsv', '.txt')):
                                    aref = {'archive': ref, 'member': member.filename, 'ordinal': i, 'sha256': rec['sha256'], 'bytes': len(content)}
                                    label = q + '!' + member.filename
                                    archived_text_rows.append({'scope': scope, 'identity': label, 'representation': aref})
                                    if member.filename.lower().endswith('.json'):
                                        consume_json(label, scope, content, aref, 'archived-native-text')
                                    try:
                                        text = content.decode('utf-8')
                                        corpus_lines.append({'identity': label, 'sha256': sha(content), 'bytes': len(content), 'encoding': 'utf-8', 'text': text})
                                    except UnicodeDecodeError:
                                        corpus_lines.append({'identity': label, 'sha256': sha(content), 'bytes': len(content), 'encoding': 'hex', 'hex': content.hex()})
                            except (zipfile.BadZipFile, RuntimeError, EOFError) as ex:
                                info['errors'].append({'member': member.filename, 'error': repr(ex)})
                except (zipfile.BadZipFile, OSError) as ex:
                    info['errors'].append({'archive': q, 'error': repr(ex)})
                zip_rows.append(info)
    # Everything copied to the metadata corpus is compressed losslessly, then
    # fully decompressed and hash/length checked in this new implementation.
    corpus_ref = gzip_json(OWN / 'native-evidence-corpus.json.gz', corpus_lines)
    refs = {
        'corpus': corpus_ref,
        'archives': gzip_json(OWN / 'archive-member-inventories.json.gz', zip_rows),
        'reports': gzip_json(OWN / 'strict-report-bindings.json.gz', report_rows),
        'commands': gzip_json(OWN / 'native-command-records.json.gz', command_rows),
        'path_observations': gzip_json(OWN / 'native-reference-observations.json.gz', pathrefs),
    }
    write_json(OWN / 'sealed-scopes.json', seal_rows)
    write_json(OWN / 'native-evidence-index.json', {'text_files': text_index, 'archived_native_text': archived_text_rows, 'lossless_report_readbacks': gz_reports, 'representations': refs, 'counts': {'sealed_scopes': len(scopes), 'native_json_objects': len(native), 'native_command_receipt_representations': len(command_rows), 'strict_report_representations': len(report_rows), 'archives': len(zip_rows), 'archive_members': sum(len(x['entries']) for x in zip_rows)}})
    # Compact reconnaissance contains no acceptance decision and no inferred
    # process invocations. Exact command receipt identities guide explicit joins.
    recon = {'commands': [{'scope': x['scope'], 'identity': x['identity'], 'exit_code': x['exit_code'], 'keys': list(x['native']), 'argv_preview': str(x['native'].get('argv', x['native'].get('args', x['native'].get('command'))))[:400]} for x in command_rows if '!' not in x['identity']], 'reports': [{'scope': x['scope'], 'identity': x['identity'], 'selected': len(x['results']), 'counts': dict(Counter(y.get('status') for y in x['results'])), 'policy': x['header'].get('policy'), 'scope_matches': x['header'].get('selected_scope_matches')} for x in report_rows], 'archives_with_errors': [x for x in zip_rows if x['errors'] or x['duplicate_names']]}
    write_json(OWN / 'reconnaissance.json', recon)
    ev.save()
    print(json.dumps({'sealed_scopes': len(scopes), 'native_json_objects': len(native), 'reports': len(report_rows), 'command_receipt_representations': len(command_rows), 'archives': len(zip_rows), 'corpus': corpus_ref, 'archive_errors': [{'archive': x['archive']['path'], 'errors': len(x['errors']), 'duplicates': x['duplicate_names']} for x in zip_rows if x['errors'] or x['duplicate_names']]}, indent=2))


class Evidence:
    def __init__(self):
        self.data = json.loads(PINFILE.read_text(encoding='utf-8')) if PINFILE.exists() else {
            'schema': 'cycle-index-v8-protected-hashes-v1',
            'created_utc': now(),
            'timing_policy': 'Current byte observations do not assert historical execution-time protection.',
            'files': {}, 'unavailable': [], 'invocations': [],
            'setup_failures': [{'argv': ['python', 'decompiled/roundtrip-candidates/cycle-index-v8/aggregate.py', 'initialize'], 'exit_code': 1, 'message': 'Python was not found; Microsoft Store execution alias; no aggregator body ran.'}],
            'initial_external_observations': [
                {'path': relative(BASE), 'sha256': BASE_SHA, 'observed_utc': '2026-11-30T05:23:57.5044537Z', 'timing': 'before-first-substantive-read'},
                {'path': relative(LAUNCH), 'sha256': LAUNCH_SHA, 'observed_utc': '2026-11-30T05:23:57.4838331Z', 'timing': 'before-first-substantive-read'},
                {'path': 'decompiled/roundtrip-candidates/cycle-v9-coordination/README.md', 'sha256': '0378f529393b52854423340ca344643703a8fd493583d356d6bbd8102532b3ba', 'observed_utc': '2026-11-30T05:23:57.5058419Z', 'timing': 'late-first-pin-after-mandatory-read'},
                {'path': 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json', 'sha256': '1af9d1e5955c3447f9461da4c34e9eda0d631501c02bd299a332d65acf15272a', 'observed_utc': '2026-11-30T05:23:57.5070180Z', 'timing': 'late-first-pin-after-mandatory-read-partial-render'},
            ],
        }

    def save(self):
        write_json(PINFILE, self.data)

    def pin(self, path, role='saved-evidence', expected=None):
        path = Path(path).resolve()
        key = str(path).casefold()
        if not path.is_file():
            item = {'path': str(path), 'role': role, 'observed_utc': now(), 'status': 'UNAVAILABLE', 'sha256': None}
            if not any(x['path'].casefold() == key for x in self.data['unavailable']):
                self.data['unavailable'].append(item)
            return None
        if key not in self.data['files']:
            self.data['files'][key] = {'path': relative(path), 'resolved_windows_path': str(path), 'before_sha256': digest(path), 'length': path.stat().st_size, 'before_utc': now(), 'timing': 'before-first-substantive-read-by-new-aggregator', 'roles': [role]}
        row = self.data['files'][key]
        if role not in row['roles']:
            row['roles'].append(role)
        if expected and row['before_sha256'].lower() != expected.lower():
            raise ValueError(f'Expected SHA mismatch: {path}')
        return row

    def read_json(self, path, role='saved-json', expected=None):
        if not self.pin(path, role, expected):
            raise FileNotFoundError(path)
        return json.loads(Path(path).read_text(encoding='utf-8-sig'))


def initialize(ev):
    launch = ev.read_json(LAUNCH, 'launch-authority', LAUNCH_SHA)
    if len(launch['agents']) != 15:
        raise ValueError('Expected precisely fifteen original eighth-cycle scopes')
    ev.pin(BASE, 'canonical-frozen-baseline', BASE_SHA)
    roots = [BASE.parent] + [ROOT / 'decompiled/roundtrip-candidates' / a['scope'] for a in launch['agents']]
    summary = []
    for root in roots:
        if not root.is_dir():
            raise FileNotFoundError(root)
        files = sorted(p for p in root.rglob('*') if p.is_file())
        for p in files:
            ev.pin(p, 'sealed-tree-before')
        doc = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip' / (root.name + '.md')
        ev.pin(doc, 'matching-sealed-document')
        summary.append({'scope': root.name, 'file_count': len(files), 'root_files': [{'name': p.name, 'length': p.stat().st_size} for p in sorted(root.iterdir()) if p.is_file()]})
    for p in [ROOT / 'decompiled/roundtrip-candidates/cycle-v9-coordination/README.md', ROOT / 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json']:
        ev.pin(p, 'mandatory-coordination-late-first-read')
    baseline = ev.read_json(BASE, 'canonical-frozen-baseline', BASE_SHA)
    write_json(OWN / 'discovery.json', {'created_utc': now(), 'launch_scopes': launch['agents'], 'baseline_keys': list(baseline), 'baseline_types': {k: type(v).__name__ for k, v in baseline.items()}, 'trees': summary})
    ev.save()
    print(json.dumps({'baseline_sha_verified': BASE_SHA, 'baseline_keys': list(baseline), 'trees': summary}, indent=2))


def load_own_json(name):
    p = OWN / name
    return json.loads(gzip.decompress(p.read_bytes()) if name.endswith('.gz') else p.read_text(encoding='utf-8-sig'))


def analyze(ev):
    """Join saved metadata, without importing or executing any saved helper."""
    if digest(BASE) != BASE_SHA:
        raise ValueError('Baseline changed before analysis consumption')
    baseline = ev.read_json(BASE, 'frozen449-analysis', BASE_SHA)
    corpus = load_own_json('native-evidence-corpus.json.gz')
    native, text_by_name, native_lines = {}, {}, []
    for item in corpus:
        raw = item['text'].encode('utf-8') if item['encoding'] == 'utf-8' else bytes.fromhex(item['hex'])
        if sha(raw) != item['sha256'] or len(raw) != item['bytes']:
            raise ValueError('Owned corpus lossless byte check failed')
        name = item['identity']
        text_by_name[name] = raw
        if name.endswith(('.json', '.json.gz')):
            try:
                native[name] = json.loads(raw.decode('utf-8-sig'))
            except (ValueError, UnicodeDecodeError):
                pass
        elif name.endswith('.jsonl'):
            for i, line in enumerate(raw.decode('utf-8-sig').splitlines()):
                if line.strip():
                    try:
                        native_lines.append((name, '/line/' + str(i + 1), json.loads(line)))
                    except ValueError:
                        pass
    del corpus
    prefix = 'decompiled/roundtrip-candidates/'
    scopes = [a['scope'] for a in ev.read_json(LAUNCH, expected=LAUNCH_SHA)['agents']]

    def label(s, n):
        return prefix + s + '/' + n

    def get(s, n):
        return native[label(s, n)]

    def refname(name):
        if '!' in name:
            archive, member = name.split('!', 1)
            return {'archive': file_ref(ev, ROOT / archive), 'member': member, 'sha256': sha(text_by_name[name]), 'bytes': len(text_by_name[name])}
        return file_ref(ev, ROOT / name)

    archives = load_own_json('archive-member-inventories.json.gz')
    by_hash = defaultdict(list)
    archive_map = {}
    for a in archives:
        archive_map[a['archive']['path']] = a
        if a['errors'] or a['duplicate_names']:
            continue
        for m in a['entries']:
            by_hash[(a['scope'], m['sha256'])].append({'archive': a['archive'], **m})

    def members(s, h, suffix=None):
        return [m for m in by_hash[(s, h)] if suffix is None or m['member'].endswith(suffix)]

    def source_check(p, h):
        p = safe_resolve(p)
        if p is None:
            raise ValueError('Forbidden source path')
        ev.pin(p, 'selected-source-or-actual-compiler-input', h)
        if digest(p) != h:
            raise ValueError('Current source byte mismatch: ' + str(p))
        return file_ref(ev, p)

    # A process identity is its saved receipt path, never its output digest.
    # Paired result/started records enrich that identity rather than adding runs.
    compilers = {}

    def compiler(s, key, command, result=None, inputs=None, raw_archive=None, output_metadata=None, historical=False, optional=False):
        cn = label(s, command)
        rn = label(s, result) if result else cn
        c, r = native[cn], native[rn]
        code = r.get('compile_exit') if historical else numeric_exit(r)
        if code is None:
            raise ValueError('Compiler receipt has no numeric exit: ' + rn)
        ins = [label(s, n) for n in (inputs or [])]
        am = archive_map.get(label(s, raw_archive)) if raw_archive else None
        cm = [x for x in (am['entries'] if am else []) if x['member'].endswith('.class')]
        em = [label(s, n) for n in (output_metadata or [])]
        row = {'scope': s, 'id': key, 'process_identity': cn, 'command': refname(cn), 'result': refname(rn), 'exit_code': code, 'historical_carry': historical, 'optional_registered_subset': optional, 'input_metadata': [{'identity': n, 'reference': refname(n), 'native': native[n]} for n in ins], 'output_metadata': [{'identity': n, 'reference': refname(n), 'native': native[n]} for n in em], 'native_command': c, 'native_result': r, 'full_raw_archive': am, 'class_member_count': len(cm) if am else None, 'failed_compiler_outputs_eligible': False}
        compilers[(s, key)] = row
        return row

    compiler('apollo-common-v8', 'carry-v3', 'evidence/carry/runner/report.json', inputs=['evidence/carry/runner/manifest.json', 'evidence/carry/runner/trial.json', 'evidence/carry.json'], raw_archive='evidence/carry/entire-historical-compiler-output.zip', historical=True)
    compiler('apollo-runtime-v8', 'h1', 'evidence/trials/hypothesis-1/compiler.invocation.json', inputs=['evidence/trials/hypothesis-1/trial.json'], raw_archive='evidence/trials/hypothesis-1/emitted-classes.zip')
    for s, count in [('hud-editor-v8', 1), ('hud-modules-v8', 3)]:
        for i in range(1, count + 1):
            t = f'trial-{i:02d}'
            compiler(s, t, f'evidence/commands/{t}-compile.command.json', f'evidence/commands/{t}-compile.result.json', inputs=[f'evidence/{t}/hypothesis.json'], raw_archive=f'evidence/class-archives/{t}-raw.zip' if s == 'hud-editor-v8' else None, output_metadata=[f'evidence/{t}/compiler-summary.json'] if s == 'hud-editor-v8' else [f'evidence/{t}/emitted.json'])
    for i in range(1, 5):
        t = f'{i:02d}'
        compiler('events-payload-v8', t, f'evidence/{t}-compile-command.json', f'evidence/{t}-compile-result.json', inputs=[f'evidence/{t}-inputs.json'], raw_archive=f'evidence/{t}-raw-classes.zip', output_metadata=[f'evidence/{t}-compilation.json'], optional=i == 4)
    for i in range(1, 4):
        t = f'trial-{i:02d}'
        compiler('lifecycle-settings-v8', t, f'evidence/commands/{t}-target-compiler.json', inputs=[f'evidence/{t}-expanded-arguments.json'], raw_archive=f'archives/{t}-raw-classes.zip')
    for i in range(1, 3):
        t = f'trial-{i:02d}'
        compiler('input-controls-v8', t, f'evidence/commands/{t}-target-compile.json')
    for t in ['h1', 'h2', 'h3', 'final-ordinary']:
        compiler('render-resource-v8', t, f'evidence/{t}-compile-command.json', f'evidence/{t}-compile-result.json', inputs=[f'evidence/{t}-spec.json'], raw_archive=f'evidence/classes/{t}-raw.zip', optional=t == 'final-ordinary')
    for t in ['h1', 'h2', 'h3']:
        compiler('render-math-v8', t, f'evidence/{t}-javac-command.json', f'evidence/{t}-javac-result.json', inputs=[f'evidence/{t}-spec.json'], raw_archive=f'evidence/{t}-raw-classes.zip')
    for t in ['trial-01', 'trial-02']:
        compiler('network-rules-v8', t, f'evidence/commands/{t}-javac.json', inputs=[f'evidence/{t}-inputs.json'], raw_archive=f'evidence/archives/{t}-raw.zip', output_metadata=[f'evidence/{t}-emission.json'])
    for t in ['01-raw', '02-source-branch']:
        compiler('client-session-v8', t, f'evidence/trials/{t}/compile/command.json', inputs=[f'evidence/trials/{t}/spec.json'])
    for t in ['trial01', 'trial02']:
        compiler('config-values-v8', t, f'evidence/commands/{t}-target-javac.json', inputs=[f'spec-{t}.json'], raw_archive=f'evidence/classes/{t}-raw-compiler.zip')
    compiler('client-values-v8', 'trial01', 'evidence/trials/trial01/compile.invocation.json', inputs=['evidence/trials/trial01/inputs.json'], raw_archive='evidence/trials/trial01/raw-classes.zip', output_metadata=['evidence/trials/trial01/emitted.json'])

    proposals = []

    def add(s, receipt, pointer, c, entry, pipeline, source, sh, ci, ch, raw, final, ck, report=None):
        proposals.append({'scope': s, 'native_acceptance': {'reference': refname(label(s, receipt)), 'pointer': pointer}, 'native_record': c, 'entry': entry, 'pipeline': pipeline, 'source_path': source, 'source_sha': sh, 'compiler_input_path': ci, 'compiler_input_sha': ch, 'raw_sha': raw, 'final_sha': final, 'compiler_key': ck, 'preferred_report': label(s, report) if report and not report.startswith(prefix) else report})

    for s in ['apollo-common-v8', 'apollo-runtime-v8', 'hud-modules-v8', 'render-resource-v8', 'render-math-v8', 'client-session-v8', 'config-values-v8', 'client-values-v8']:
        receipt = {'apollo-common-v8': 'accepted-entries.json', 'apollo-runtime-v8': 'accepted-entries.json', 'hud-modules-v8': 'evidence/accepted-new-identities.json', 'render-resource-v8': 'acceptance.json', 'render-math-v8': 'evidence/accepted-entries.json', 'client-session-v8': 'accepted-entries.json', 'config-values-v8': 'evidence/accepted-entries.json', 'client-values-v8': 'evidence/class-additions.json'}[s]
        d = get(s, receipt)
        key = 'accepted' if s == 'hud-modules-v8' else ('classes' if s in ['render-resource-v8', 'client-values-v8'] else 'entries')
        rows = d if isinstance(d, list) else d[key]
        for i, c in enumerate(rows):
            e = c['entry']; pp = '/' + str(i) if isinstance(d, list) else '/' + key + '/' + str(i)
            p = c.get('pipeline', c.get('classification'))
            if s == 'apollo-common-v8':
                add(s, receipt, pp, c, e, p, c['source'], c['source_sha256'], c['source'], c['source_sha256'], c['compiler_sha256'], c['final_sha256'], 'carry-v3', c['strict_report'])
            elif s == 'apollo-runtime-v8':
                t = get(s, 'evidence/trials/hypothesis-1/trial.json')
                add(s, receipt, pp, c, e, p, c['source'], c['sourceSha256'], t['snapshot'], t['snapshotSha256'], c['rawCompilerClassSha256'], c['candidateSha256'], 'h1', c['strictReport']['path'])
            elif s == 'hud-modules-v8':
                add(s, receipt, pp, c, e, p, c['source']['path'], c['source']['sha256'], c['compilerSnapshot']['path'], c['compilerSnapshot']['sha256'], c['stages']['raw']['sha256'], c['stages']['pruned']['sha256'], 'trial-03', c['strictReport']['path'])
            elif s == 'render-resource-v8':
                ck = 'final-ordinary' if c['optional_independent_subset'] else c['compiler_hypothesis']
                a = archive_map[label(s, 'evidence/classes/' + ck + '-raw.zip')]
                raw = next(x['sha256'] for x in a['entries'] if x['member'] == e)
                add(s, receipt, pp, c, e, p, c['source'], c['source_sha256'], c['compiler_input'], c['compiler_input_sha256'], raw, c['candidate_sha256'], ck, c['strict_report'])
            elif s == 'render-math-v8':
                add(s, receipt, pp, c, e, p, c['source']['path'], c['source']['sha256'], c['compilerInput']['path'], c['compilerInput']['sha256'], c['rawJavacSha256'], c['finalStrictInputSha256'], 'h3', c['strictReport'])
            elif s == 'client-session-v8':
                add(s, receipt, pp, c, e, p, c['source']['path'], c['source']['sha256'], c['compilerInput']['path'], c['compilerInput']['sha256'], c['stages']['selectionStages'][0]['compilerOutputSha256'], c['candidate_sha256'], '02-source-branch', c['finalStrict']['path'])
            elif s == 'config-values-v8':
                t = 'trial01' if p == 'ordinary' else 'trial02'
                raw = c['nativeStageAudit'][0]['rawCompilerSha256']
                add(s, receipt, pp, c, e, p, c['source']['path'], c['source']['sha256'], c['compilerSource']['path'], c['compilerSource']['sha256'], raw, c['strictResult']['recompiled_sha256'], t, c['strictReport']['path'])
            elif s == 'client-values-v8':
                bridge = next(x for x in get(s, 'evidence/trials/trial01/inputs.json')['sourceCompilerBridge'] if x['source'] == c['source']['path'])
                add(s, receipt, pp, c, e, p, c['source']['path'], c['source']['sha256'], bridge['compilerInput'], bridge['compilerInputSha256'], c['nativeRawCandidateSha256'], c['candidateSha256'], 'trial01')
    s = 'lifecycle-settings-v8'; receipt = 'evidence/source-unit-stage-bindings.json'
    for i, c in enumerate(get(s, receipt)['units']):
        add(s, receipt, '/units/' + str(i), c, c['final_entry'], 'adapted', c['selected_native_source']['path'], c['selected_native_source']['sha256'], c['compiler_input']['path'], c['compiler_input']['sha256'], c['stages'][2]['sha256'], c['final_sha256'], 'trial-03', c['stages'][-1]['strict_report'])
    s = 'input-controls-v8'; receipt = 'evidence/per-class-stage-audit.json'; unit = get(s, 'evidence/accepted-source-unit.json')
    for i, c in enumerate(get(s, receipt)['classes']):
        add(s, receipt, '/classes/' + str(i), c, c['entry'], 'adapted', unit['source']['path'], unit['source']['sha256'], unit['compilerInput']['path'], unit['compilerInput']['sha256'], c['stages'][1]['sha256'], c['stages'][-1]['sha256'], 'trial-02', 'evidence/trial-02-pruned-strict-full.json')
    s = 'network-rules-v8'; receipt = 'evidence/source-unit-closures.json'
    for i, c in enumerate(get(s, receipt)):
        add(s, receipt, '/' + str(i), c, c['originalClosure'][0], c['classification'], c['source'], c['sourceSha256'], c['source'], c['compilerInputSha256'], c['rawSha256'], c['finalSha256'], 'trial-02')

    # Extract saved native per-class links, including identity links. These are
    # metadata observations; none is a transformation performed by this script.
    pairs = [('inputsha256', 'outputsha256'), ('beforesha256', 'aftersha256'), ('frameinputsha256', 'frameoutputsha256'), ('rawcompilersha256', 'oracleinputsha256'), ('compileroutputsha256', 'selectedinputsha256'), ('candidatesha256', 'restoredsha256')]
    graph, native_links = defaultdict(list), []

    def scan_links(name, node, pointer='', inherited=None):
        if isinstance(node, list):
            for i, v in enumerate(node):
                scan_links(name, v, pointer + '/' + str(i), inherited)
            return
        if not isinstance(node, dict):
            return
        e = next((node.get(k) for k in ['entry', 'outputEntry', 'inputEntry', 'classEntry'] if isinstance(node.get(k), str) and node[k].endswith('.class')), inherited)
        norm = {k.lower().replace('_', ''): v for k, v in node.items()}
        if not e and isinstance(node.get('owner'), str) and any(a in norm and b in norm for a, b in pairs):
            e = node['owner'] + '.class'
        if e:
            for a, b in pairs:
                x, y = norm.get(a), norm.get(b)
                if isinstance(x, str) and isinstance(y, str) and re.fullmatch('[a-f0-9]{64}', x) and re.fullmatch('[a-f0-9]{64}', y):
                    s = next((s for s in scopes if name.startswith(label(s, ''))), None)
                    if s:
                        link = {'scope': s, 'entry': e, 'input_sha256': x, 'output_sha256': y, 'no_op': x == y, 'native_identity': name, 'pointer': pointer, 'native_row': node}
                        native_links.append(link)
                        graph[(s, e, x)].append(link)
        for k, v in node.items():
            if isinstance(v, (list, dict)):
                scan_links(name, v, pointer + '/' + k.replace('~', '~0').replace('/', '~1'), e)
    for name, d in native.items():
        if not any(z in name.lower() for z in ['protected', '/inventory.json', 'before', 'source-freeze', 'verified-source-bundle-v8/', '/accepted-entries.json', '/accepted-new-identities.json', '/acceptance.json', '/class-additions.json', '/source-unit-stage-bindings.json', '/per-class-stage-audit.json']):
            scan_links(name, d)
    for name, ptr, d in native_lines:
        scan_links(name, d, ptr)
    for bucket in graph.values():
        bucket.sort(key=lambda l: (0 if l['native_identity'].endswith('.jsonl') else 1 if 'audit' in l['native_identity'] else 2, l['native_identity'], l['pointer']))

    def route(s, e, raw, final):
        if raw == final:
            return []
        queue = [(raw, [])]; seen = {raw}
        for h, chain in queue:
            for link in graph[(s, e, h)]:
                y = link['output_sha256']
                if y == final:
                    return chain + [link]
                if y not in seen:
                    seen.add(y); queue.append((y, chain + [link]))
        return None

    reports = load_own_json('strict-report-bindings.json.gz')
    strict_rows = defaultdict(list)
    for report in reports:
        for i, r in enumerate(report['results']):
            strict_rows[(report['scope'], r.get('entry'), r.get('recompiled_sha256'))].append((report, i, r))
    original = ROOT / 'lunar-original.jar'
    original_ref = ev.pin(original, 'original-jar-selected-member-check', '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441')
    if not original_ref or digest(original) != original_ref['before_sha256']:
        raise ValueError('Original JAR protection failed')
    rows, diagnostics = [], []
    with zipfile.ZipFile(original) as z:
        names = z.namelist()
        if len(names) != len(set(names)):
            raise ValueError('Duplicate original JAR member')
        for p in proposals:
            s, e, raw, final = p['scope'], p['entry'], p['raw_sha'], p['final_sha']
            source = source_check(p['source_path'], p['source_sha'])
            cin = source_check(p['compiler_input_path'], p['compiler_input_sha'])
            comp = compilers[(s, p['compiler_key'])]
            sr = [a for a in strict_rows[(s, e, final)] if a[2].get('status') == 'MATCH']
            if p['preferred_report']:
                sr = [a for a in sr if a[0]['identity'] == p['preferred_report']]
            oh = sha(z.read(e))
            sr = [a for a in sr if a[2]['original_sha256'] == oh and not a[2].get('differences')]
            raw_bytes, final_bytes = members(s, raw), members(s, final)
            chain = route(s, e, raw, final)
            # The actual compiler source must be in the command/input metadata,
            # a compiler-source archive, or a byte-exact saved snapshot.
            bound_text = json.dumps([comp['native_command'], comp['input_metadata']], ensure_ascii=False)
            source_bind = p['compiler_input_sha'] in bound_text or p['compiler_input_path'].replace('\\', '/') in bound_text.replace('\\\\', '/')
            source_archives = members(s, p['compiler_input_sha'], '.java')
            raw_in_scope = True
            if comp['full_raw_archive']:
                raw_in_scope = any(x['sha256'] == raw for x in comp['full_raw_archive']['entries'])
            elif comp['output_metadata']:
                raw_in_scope = raw in json.dumps(comp['output_metadata'])
            elif s == 'input-controls-v8':
                raw_in_scope = any(x['member'] == 'trial-02-raw/' + e for x in raw_bytes)
            elif s == 'client-session-v8':
                raw_in_scope = any('02-source-branch' in x['archive']['path'] for x in raw_bytes)
            else:
                raw_in_scope = False
            gate = {'numeric_compiler_exit_zero': comp['exit_code'] == 0, 'raw_bytes_archived': bool(raw_bytes), 'raw_bytes_in_named_compiler_scope': raw_in_scope, 'final_bytes_archived': bool(final_bytes), 'full_strict_match_endpoint': bool(sr), 'source_and_compiler_input_bytes_checked': True, 'actual_compiler_source_bound': source_bind or bool(source_archives), 'ordered_saved_audit_route': chain is not None, 'intermediate_stage_bytes_archived': chain is not None and all(members(s, l['input_sha256']) and members(s, l['output_sha256']) for l in chain), 'ordinary_postcompiler_identity': p['pipeline'] != 'ordinary' or raw == final}
            same_links = [a for a in native_links if a['scope'] == s and a['entry'] == e and a['no_op'] and a['input_sha256'] in {raw, final, *([l['output_sha256'] for l in chain] if chain else [])}]
            owner = e[:-6].split('$')[0]
            closure = sorted(n for n in names if n == owner + '.class' or n.startswith(owner + '$') and n.endswith('.class'))
            row = {'entry': e, 'pipeline': p['pipeline'], 'provenance_kind': 'authentic-saved-v3-coordinator-compiler/manual-v8-adaptation' if s == 'apollo-common-v8' else 'authentic-saved-manual-command', 'scope': s, 'original_archive_sha256': original_ref['before_sha256'], 'original_class_sha256': oh, 'original_binary_owner': e[:-6], 'source': source, 'compiler_input': cin, 'source_namespace_bridge': {'identity': source['sha256'] == cin['sha256'], 'selected_source_sha256': source['sha256'], 'actual_compiler_input_sha256': cin['sha256'], 'archived_compiler_inputs': source_archives, 'native_bridge_retained_in_acceptance': p['native_acceptance']}, 'raw_compiler_sha256': raw, 'candidate_sha256': final, 'authentic_compiler_evidence': {'process_identity': comp['process_identity'], 'result': comp['result'], 'exit_code': comp['exit_code'], 'registry_id': p['compiler_key'], 'historical_carry': comp['historical_carry']}, 'raw_byte_representations': raw_bytes, 'candidate_byte_representations': final_bytes, 'strict_result': sr[0][2] if sr else None, 'strict_report': {'identity': sr[0][0]['identity'], 'representation': sr[0][0]['representation'], 'content_sha256': sr[0][0]['content_sha256'], 'pointer': '/results/' + str(sr[0][1]), 'full_scope_header': sr[0][0]['header']} if sr else None, 'native_acceptance_proposal': p['native_acceptance'], 'native_record': p['native_record'], 'ordered_native_audits': chain, 'saved_no_op_audits': same_links, 'postcompiler_identity_stage': {'input_sha256': raw, 'output_sha256': final, 'no_op': True} if raw == final else None, 'expected_original_closure': closure, 'source_owner': owner, 'qualification_gates': gate, 'new_class_measurement': False, 'new_compiler_invocation': False}
            rows.append(row)
            if not all(gate.values()):
                diagnostics.append({'scope': s, 'entry': e, 'failed': [k for k, v in gate.items() if not v], 'raw_sha': raw, 'final_sha': final, 'available_outgoing': [{k: l[k] for k in ['native_identity', 'pointer', 'input_sha256', 'output_sha256']} for l in graph[(s, e, raw)]]})
    gzip_json(OWN / 'compiler-scopes.json.gz', list(compilers.values()))
    gzip_json(OWN / 'native-stage-links.json.gz', native_links)
    gzip_json(OWN / 'proposal-bindings.json.gz', rows)
    write_json(OWN / 'qualification-diagnostics.json', {'proposals': len(rows), 'failed_gate_count': len(diagnostics), 'failed_gates': diagnostics})
    ev.save()
    print(json.dumps({'proposals': len(rows), 'native_links': len(native_links), 'compiler_scopes': len(compilers), 'failed_gate_count': len(diagnostics), 'failed_gates': diagnostics}, ensure_ascii=True, indent=2))
    if diagnostics:
        raise ValueError('Independent qualification gates remain unresolved; no accepted index written')
    # Preserve every native baseline class record, without field enrichment.
    old = baseline['classes']
    old_ids = {r['entry'] for r in old}
    new_ids = [r['entry'] for r in rows]
    if old_ids.intersection(new_ids) or len(new_ids) != len(set(new_ids)):
        raise ValueError('Duplicate or baseline-overlapping proposal')
    units = []
    grouped = defaultdict(list)
    for r in rows:
        grouped[(r['source_owner'], r['source']['sha256'])].append(r)
    for (owner, h), rr in sorted(grouped.items()):
        accepted, expected = sorted(r['entry'] for r in rr), rr[0]['expected_original_closure']
        if accepted != expected:
            raise ValueError('Incomplete accepted source closure: ' + owner)
        kinds = {r['pipeline'] for r in rr}
        classification = 'mixed' if len(kinds) > 1 else 'wholly-' + next(iter(kinds))
        units.append({'owner': owner, 'source_sha256': h, 'selected_source': rr[0]['source'], 'accepted_identities': accepted, 'expected_original_closure': expected, 'complete': True, 'classification': classification, 'compiler_inputs': [r['compiler_input'] for r in rr], 'native_proposals': [r['native_acceptance_proposal'] for r in rr]})
    freeze = get('verified-source-bundle-v8', 'source-unit-closures.json')
    frozen_owners = {o for u in freeze['units'] for o in u['declared_owners']}
    if frozen_owners.intersection(u['owner'] for u in units):
        raise ValueError('Source-unit owner overlap requires explicit version qualification')
    kinds = Counter(r['pipeline'] for r in rows); uk = Counter(u['classification'] for u in units)
    summary = {'baseline_ordinary': 251, 'baseline_coordinator_ordinary': 196, 'baseline_manual_ordinary': 55, 'baseline_adapted': 198, 'baseline_union': len(old), 'new_ordinary': kinds['ordinary'], 'new_coordinator_ordinary': 0, 'new_manual_ordinary': kinds['ordinary'], 'new_adapted': kinds['adapted'], 'new_union': len(rows), 'cumulative_ordinary': 251 + kinds['ordinary'], 'cumulative_coordinator_ordinary': 196, 'cumulative_manual_ordinary': 55 + kinds['ordinary'], 'cumulative_adapted': 198 + kinds['adapted'], 'cumulative_union': len(old) + len(rows), 'new_selected_source_byte_versions': len(units), 'new_complete_source_units': len(units), 'new_wholly_ordinary_complete_units': uk['wholly-ordinary'], 'new_wholly_adapted_complete_units': uk['wholly-adapted'], 'new_mixed_complete_units': uk['mixed'], 'new_partial_source_units': 0, 'new_individual_only_source_units': 0, 'new_class_measurements': 0, 'new_target_compiles': 0, 'new_oracle_runs': 0, 'new_bytecode_transformations': 0}
    index = {'schema': 'cycle-index-v8-saved-native-class-index-v1', 'summary': summary, 'frozen_baseline': file_ref(ev, BASE), 'classes': copy.deepcopy(old) + rows, 'baseline_records_preserved_exactly': True, 'duplicates': [], 'coordinator_import_or_join_performed': False, 'new_records': len(rows), 'ordinary_and_adapted_disjoint': True}
    write_json(OWN / 'class-index.json', index)
    if json.loads((OWN / 'class-index.json').read_text())['classes'][:len(old)] != old:
        raise ValueError('Native baseline record readback failed')
    write_json(OWN / 'source-unit-closures.json', {'schema': 'cycle-index-v8-new-source-unit-closures-v1', 'units': units, 'summary': dict(uk), 'baseline_freeze_reference': refname(label('verified-source-bundle-v8', 'source-unit-closures.json')), 'baseline_units_preserved_by_reference': True})
    write_json(OWN / 'summary.json', summary)
    write_json(OWN / 'historical-qualifications.json', {'baseline_freeze_result': get('verified-source-bundle-v8', 'RESULT.json'), 'native_freeze_qualifications': get('verified-source-bundle-v8', 'qualifications.json'), 'baseline_source_unit_summary': freeze['summary'], 'interpretation': 'Stable 449 only. The separate 453 working confirmation is context and is not arithmetic input. Four historical configuration audits remain unavailable; saved claimed hashes are not current byte observations.'})
    print(json.dumps({'qualified_summary': summary, 'new_source_unit_classifications': dict(uk)}, indent=2))


def joined_record_errors(r, compiler, member_hashes, strict_endpoints, sources, native_audit_keys):
    """The final metadata gate, also exercised by fresh mutation controls."""
    errors = []
    if compiler['exit_code'] != 0 or r['authentic_compiler_evidence']['exit_code'] != compiler['exit_code']:
        errors.append('NONZERO_OR_MISBOUND_COMPILER')
    if r['authentic_compiler_evidence']['process_identity'] != compiler['process_identity']:
        errors.append('COMPILER_PROCESS_IDENTITY')
    for field in ['source', 'compiler_input']:
        ref = r[field]
        if sources.get(ref['path']) != ref['sha256']:
            errors.append('SOURCE_BYTES_' + field.upper())
    s, e = r['scope'], r['entry']
    raw, final = r['raw_compiler_sha256'], r['candidate_sha256']
    if (s, raw) not in member_hashes or raw not in {m['sha256'] for m in compiler['complete_emitted_inventory']}:
        errors.append('RAW_COMPILER_BYTES')
    if (s, final) not in member_hashes:
        errors.append('FINAL_ARCHIVED_BYTES')
    strict = r['strict_result']
    key = (s, r['strict_report']['identity'], e, r['original_class_sha256'], final)
    if key not in strict_endpoints or not strict or strict.get('status') != 'MATCH' or strict.get('entry') != e or strict.get('original_sha256') != r['original_class_sha256'] or strict.get('recompiled_sha256') != final or strict.get('differences'):
        errors.append('STRICT_MATCH_ENDPOINT')
    if r['strict_report']['full_scope_header'].get('policy') != 'resolved-class-structure-v1':
        errors.append('STRICT_POLICY')
    chain = r['ordered_native_audits']
    if chain is None:
        errors.append('MISSING_AUDIT_CHAIN')
    else:
        current = raw
        for l in chain:
            lk = (s, e, l['input_sha256'], l['output_sha256'], l['native_identity'], l['pointer'])
            if current != l['input_sha256'] or lk not in native_audit_keys or (s, l['input_sha256']) not in member_hashes or (s, l['output_sha256']) not in member_hashes:
                errors.append('AUDIT_CHAIN_LINK')
            current = l['output_sha256']
        if current != final:
            errors.append('AUDIT_CHAIN_ENDPOINT')
    if r['pipeline'] == 'ordinary' and raw != final:
        errors.append('ORDINARY_POSTCOMPILER_CHANGE')
    if r['pipeline'] not in ['ordinary', 'adapted']:
        errors.append('PIPELINE_PARTITION')
    return sorted(set(errors))


def complete_unit_kind(unit, records):
    selected = unit['accepted_identities']
    if sorted(selected) != sorted(unit['expected_original_closure']) or len(selected) != len(set(selected)):
        raise ValueError('SOURCE_CLOSURE_INCOMPLETE')
    kinds = {records[e]['pipeline'] for e in selected}
    return 'mixed' if len(kinds) > 1 else 'wholly-' + next(iter(kinds))


def preserve_alias_observations(rows):
    resolved = {}
    for path, h in rows:
        key = str(Path(path).resolve()).casefold()
        if key in resolved and resolved[key] != h:
            raise ValueError('CONFLICTING_RESOLVED_ALIAS_HASH')
        resolved[key] = h
    return resolved


def closeout(ev):
    """Complete saved inventories, receipt/failure indexes, and fresh controls."""
    if digest(BASE) != BASE_SHA:
        raise ValueError('Frozen baseline changed')
    baseline = ev.read_json(BASE, expected=BASE_SHA)
    index = load_own_json('class-index.json')
    records = index['classes'][len(baseline['classes']):]
    if index['classes'][:449] != baseline['classes'] or len(baseline['classes']) != 449:
        raise ValueError('Baseline exact preservation failed')
    corpus = load_own_json('native-evidence-corpus.json.gz')
    native, corpus_lookup = {}, {}
    for item in corpus:
        corpus_lookup[item['identity']] = item
        if item['encoding'] == 'utf-8' and item['identity'].endswith(('.json', '.json.gz')):
            try:
                native[item['identity']] = json.loads(item['text'].lstrip('\ufeff'))
            except ValueError:
                pass
    prefix = 'decompiled/roundtrip-candidates/'
    scopes = [a['scope'] for a in ev.read_json(LAUNCH, expected=LAUNCH_SHA)['agents']]

    def name(s, n):
        return prefix + s + '/' + n

    def get(s, n):
        return native[name(s, n)]

    archives = load_own_json('archive-member-inventories.json.gz')
    by_sha, by_path = defaultdict(list), {}
    for a in archives:
        by_path[a['archive']['path']] = a
        if not a['errors'] and not a['duplicate_names']:
            for m in a['entries']:
                by_sha[(a['scope'], m['sha256'])].append({'archive': a['archive'], **m})
    compilers = load_own_json('compiler-scopes.json.gz')
    for c in compilers:
        s, t = c['scope'], c['id']
        if c['full_raw_archive']:
            emitted = [{'entry': m['member'], 'sha256': m['sha256'], 'bytes': m['bytes']} for m in c['full_raw_archive']['entries'] if m['member'].endswith('.class')]
        elif s == 'hud-modules-v8':
            emitted = get(s, f'evidence/{t}/emitted.json')['classes']
        elif s == 'input-controls-v8':
            emitted = get(s, f'evidence/{t}-source-closure.json')['emitted']
            c['output_metadata'].append({'identity': name(s, f'evidence/{t}-source-closure.json'), 'native': get(s, f'evidence/{t}-source-closure.json')})
        elif s == 'client-session-v8':
            inv = get(s, f'evidence/trials/{t}/emitted.inventory.json')
            c['full_raw_archive'] = by_path[inv['archive']]
            emitted = inv['entries']
            c['output_metadata'].append({'identity': name(s, f'evidence/trials/{t}/emitted.inventory.json'), 'native': inv})
        else:
            raise ValueError('Missing full compiler emission inventory')
        c['complete_emitted_inventory'] = []
        for m in emitted:
            reps = by_sha[(s, m['sha256'])]
            if not reps:
                raise ValueError('Compiler emission not preserved: ' + c['process_identity'])
            c['complete_emitted_inventory'].append({'entry': m['entry'], 'sha256': m['sha256'], 'bytes': m.get('bytes', m.get('size')), 'durable_byte_representations': reps, 'native': m})
        if len({m['entry'] for m in emitted}) != len(emitted):
            raise ValueError('Duplicate compiler emitted identity')
        c['class_member_count'] = len(emitted)
        c['partial_emissions_retained_without_acceptance'] = c['exit_code'] != 0
        c['current_aggregator_executed_this_compiler'] = False
    cm = {(c['scope'], c['id']): c for c in compilers}
    reports = load_own_json('strict-report-bindings.json.gz')
    endpoints = {(p['scope'], p['identity'], r.get('entry'), r.get('original_sha256'), r.get('recompiled_sha256')) for p in reports if p['header']['policy'] == 'resolved-class-structure-v1' for r in p['results'] if r.get('status') == 'MATCH' and not r.get('differences')}
    links = load_own_json('native-stage-links.json.gz')
    linkkeys = {(l['scope'], l['entry'], l['input_sha256'], l['output_sha256'], l['native_identity'], l['pointer']) for l in links}
    sources = {x['path']: x['before_sha256'] for x in ev.data['files'].values()}
    memberkeys = set(by_sha)
    validated = []
    for r in records:
        c = cm[(r['scope'], r['authentic_compiler_evidence']['registry_id'])]
        errors = joined_record_errors(r, c, memberkeys, endpoints, sources, linkkeys)
        if errors:
            raise ValueError('Final joined-record errors: ' + r['entry'] + ' ' + repr(errors))
        validated.append({'scope': r['scope'], 'entry': r['entry'], 'errors': [], 'process_identity': c['process_identity'], 'full_compiler_emissions': c['class_member_count']})
    units = load_own_json('source-unit-closures.json')['units']; recordmap = {r['entry']: r for r in records}
    for u in units:
        if complete_unit_kind(u, recordmap) != u['classification']:
            raise ValueError('Incorrect source-unit classification')
    freeze = get('verified-source-bundle-v8', 'source-unit-closures.json')
    basebyid = {r['entry']: r for r in baseline['classes']}
    basekinds = Counter(); base_versions = set(); baseowners = set(); allbase = set()
    for u in freeze['units']:
        payload = ROOT / u['source_payload']
        ev.pin(payload, 'frozen449-selected-source-payload', u['source_sha256'])
        if digest(payload) != u['source_sha256']:
            raise ValueError('Frozen selected source payload hash mismatch')
        base_versions.add((tuple(u['declared_owners']), u['source_sha256']))
        baseowners.update(u['declared_owners']); allbase.update(u['selected_identities'])
        if u['complete_source_proof']:
            pipelines = {basebyid[e]['pipeline'] for e in u['selected_identities']}
            basekinds['mixed' if len(pipelines) > 1 else 'wholly-' + next(iter(pipelines))] += 1
    if allbase != set(basebyid) or len(base_versions) != 364 or len(baseowners) != 363:
        raise ValueError('Frozen source-unit coverage mismatch')
    cumulative_units = {'baseline_selected_source_byte_versions': len(base_versions), 'baseline_lexical_owners': len(baseowners), 'baseline_complete_source_byte_versions': sum(basekinds.values()), 'baseline_individual_only_versions': len(base_versions) - sum(basekinds.values()), 'baseline_complete_classification': dict(basekinds), 'new_complete_source_byte_versions': len(units), 'new_complete_classification': dict(Counter(u['classification'] for u in units)), 'cumulative_selected_source_byte_versions': len(base_versions) + len(units), 'cumulative_lexical_owners': len(baseowners) + len({u['owner'] for u in units}), 'cumulative_complete_source_byte_versions': sum(basekinds.values()) + len(units), 'cumulative_individual_only_versions': len(base_versions) - sum(basekinds.values()), 'cumulative_complete_classification': dict(basekinds + Counter(u['classification'] for u in units)), 'historical_complete_closure_with_partial_identity_selection_preserved': get('verified-source-bundle-v8', 'qualifications.json')['historicalCompleteClosureWithPartialIdentitySelection'], 'not_a_standalone_build_or_new_measurement': True}
    write_json(OWN / 'cumulative-source-units.json', cumulative_units)

    # Keep full native inventories and every failed receipt representation.
    # Counts of these representations are deliberately not process totals.
    receipt_inventories, failed_receipts, scope_material, caps = [], [], [], []
    for identity, d in native.items():
        if '!' in identity:
            continue
        scope = next((s for s in scopes if identity.startswith(name(s, ''))), None)
        if scope is None:
            continue
        lname = identity.lower()
        if any(t in lname for t in ['invocations', 'invocation-inventory', 'invocation-summary', 'native-invocations', 'commands-index', 'terminal-command-inventory']):
            receipt_inventories.append({'scope': scope, 'identity': identity, 'sha256': corpus_lookup[identity]['sha256'], 'native': d})
        if isinstance(d, dict):
            ex = numeric_exit(d)
            if ex is not None and ex != 0:
                failed_receipts.append({'scope': scope, 'identity': identity, 'sha256': corpus_lookup[identity]['sha256'], 'numeric_exit': ex, 'native': d})
        if identity.endswith(('/RESULT.json', '/acceptance.json', '/accepted-entries.json', '/summary.json', '/scope-results.json', '/closure-and-strict-audit.json', '/strict-disposition.json', '/terminal-checks.json')):
            scope_material.append({'scope': scope, 'identity': identity, 'sha256': corpus_lookup[identity]['sha256'], 'native': d})
        if any(t in lname for t in ['hypothes', 'registration', 'subset-count-correction']):
            caps.append({'scope': scope, 'identity': identity, 'sha256': corpus_lookup[identity]['sha256'], 'native': d})
    for identity, item in corpus_lookup.items():
        if '!' not in identity and identity.endswith(('/RESULT.md', '/HYPOTHESES.md', '/HYPOTHESIS-02.md', '/HYPOTHESIS.md')):
            caps.append({'identity': identity, 'sha256': item['sha256'], 'full_native_text_in': 'native-evidence-corpus.json.gz'})
    gzip_json(OWN / 'compiler-scopes.json.gz', compilers)
    gzip_json(OWN / 'native-invocation-inventories.json.gz', receipt_inventories)
    gzip_json(OWN / 'failed-native-receipts.json.gz', failed_receipts)
    gzip_json(OWN / 'scope-results-and-acceptance.json.gz', scope_material)
    gzip_json(OWN / 'native-caps-and-registrations.json.gz', caps)
    observations = []
    for p in reports:
        counts = dict(Counter(r['status'] for r in p['results']))
        observations.append({'scope': p['scope'], 'identity': p['identity'], 'representation': p['representation'], 'content_sha256': p['content_sha256'], 'header': p['header'], 'actual_results': len(p['results']), 'actual_status_counts': counts, 'original_only_count_retained_losslessly': p['original_only_retained_count'], 'full_original_only_array_in_corpus': True, 'aggregation_is_not_new_oracle_execution': True})
    write_json(OWN / 'strict-scope-observations.json', observations)
    scope_summary = []
    for s in scopes:
        rr = [r for r in records if r['scope'] == s]; uu = [u for u in units if any(e in {r['entry'] for r in rr} for e in u['accepted_identities'])]
        cc = [c for c in compilers if c['scope'] == s]
        scope_summary.append({'scope': s, 'ordinary': sum(r['pipeline'] == 'ordinary' for r in rr), 'adapted': sum(r['pipeline'] == 'adapted' for r in rr), 'union': len(rr), 'complete_source_units': len(uu), 'unit_classifications': dict(Counter(u['classification'] for u in uu)), 'saved_current_cycle_target_compiler_invocations': sum(not c['historical_carry'] for c in cc), 'saved_historical_target_compiler_carries': sum(c['historical_carry'] for c in cc), 'saved_optional_registered_subset_compiles': sum(c['optional_registered_subset'] for c in cc), 'compiler_exit_sequence': [c['exit_code'] for c in cc], 'all_failed_compiler_outputs_preserved': True, 'new_processes_of_these_kinds_executed_by_aggregator': 0})
    write_json(OWN / 'scope-summary.json', scope_summary)

    # New metadata-only mutations call the same final gate as real records.
    control_rows = []
    ordinary = next(r for r in records if r['pipeline'] == 'ordinary')
    adapted = next(r for r in records if r['pipeline'] == 'adapted' and r['ordered_native_audits'])

    def mutation(testname, seed, mutate, expected):
        r = copy.deepcopy(seed); c = copy.deepcopy(cm[(r['scope'], r['authentic_compiler_evidence']['registry_id'])])
        mutate(r, c)
        errors = joined_record_errors(r, c, memberkeys, endpoints, sources, linkkeys)
        ok = expected in errors
        control_rows.append({'name': testname, 'expected_rejection': expected, 'actual_errors': errors, 'passed': ok, 'synthetic_metadata_only': True})
        if not ok:
            raise ValueError('Mutation control failed: ' + testname)

    mutation('failed-compiler-is-not-accepted', ordinary, lambda r, c: c.update(exit_code=1), 'NONZERO_OR_MISBOUND_COMPILER')
    mutation('different-process-with-identical-bytes-is-not-same-invocation', ordinary, lambda r, c: r['authentic_compiler_evidence'].update(process_identity='synthetic/another-receipt.json'), 'COMPILER_PROCESS_IDENTITY')
    mutation('raw-compiler-hash-tamper', ordinary, lambda r, c: r.update(raw_compiler_sha256='0' * 64), 'RAW_COMPILER_BYTES')
    mutation('final-byte-hash-tamper', ordinary, lambda r, c: r.update(candidate_sha256='0' * 64), 'FINAL_ARCHIVED_BYTES')
    mutation('selected-source-hash-tamper', ordinary, lambda r, c: r['source'].update(sha256='0' * 64), 'SOURCE_BYTES_SOURCE')
    mutation('actual-compiler-input-hash-tamper', ordinary, lambda r, c: r['compiler_input'].update(sha256='0' * 64), 'SOURCE_BYTES_COMPILER_INPUT')
    mutation('strict-mismatch-not-match', ordinary, lambda r, c: r['strict_result'].update(status='MISMATCH'), 'STRICT_MATCH_ENDPOINT')
    mutation('strict-original-hash-tamper', ordinary, lambda r, c: r['strict_result'].update(original_sha256='0' * 64), 'STRICT_MATCH_ENDPOINT')
    mutation('unrecognized-strict-policy', ordinary, lambda r, c: r['strict_report']['full_scope_header'].update(policy='synthetic-permissive-policy'), 'STRICT_POLICY')
    mutation('missing-adaptation-chain', adapted, lambda r, c: r.update(ordered_native_audits=[]), 'AUDIT_CHAIN_ENDPOINT')
    mutation('forged-native-audit-pointer', adapted, lambda r, c: r['ordered_native_audits'][0].update(pointer='/synthetic/missing'), 'AUDIT_CHAIN_LINK')
    mutation('adapted-byte-change-cannot-be-ordinary', adapted, lambda r, c: r.update(pipeline='ordinary'), 'ORDINARY_POSTCOMPILER_CHANGE')
    mutation('invented-provenance-partition', ordinary, lambda r, c: r.update(pipeline='coordinator-and-manual'), 'PIPELINE_PARTITION')
    missing = copy.deepcopy(next(u for u in units if len(u['accepted_identities']) > 1)); missing['accepted_identities'].pop()
    try:
        complete_unit_kind(missing, recordmap)
        rejected = False
    except ValueError:
        rejected = True
    control_rows.append({'name': 'missing-anonymous-sibling-rejected', 'passed': rejected, 'synthetic_metadata_only': True})
    mixed = next(u for u in units if u['classification'] == 'mixed')
    control_rows.append({'name': 'resource-mixed-unit-not-wholly-ordinary', 'actual': complete_unit_kind(mixed, recordmap), 'passed': complete_unit_kind(mixed, recordmap) == 'mixed', 'synthetic_metadata_only': True})
    aliaspath = ROOT / 'decompiled/roundtrip-candidates/cycle-index-v8/synthetic-alias-no-file'
    try:
        preserve_alias_observations([(aliaspath, '1' * 64), (str(aliaspath).upper(), '2' * 64)])
        rejected = False
    except ValueError:
        rejected = True
    control_rows.append({'name': 'conflicting-windows-alias-claims-rejected', 'passed': rejected, 'synthetic_metadata_only': True, 'file_accessed': False})
    event_result = get('events-payload-v8', 'RESULT.json')
    event_last = next(p for p in reports if p['scope'] == 'events-payload-v8' and p['identity'].endswith('/03-frames-strict-full.json'))
    ec = next(c for c in compilers if c['scope'] == 'events-payload-v8' and c['id'] == '04')
    control_rows.append({'name': 'events-49-matches-do-not-override-native-zero-acceptance', 'observed_matches': sum(r['status'] == 'MATCH' for r in event_last['results']), 'whole_selected_scope_matches': event_last['header']['selected_scope_matches'], 'native_accepted': event_result['acceptedEntries'], 'passed': sum(r['status'] == 'MATCH' for r in event_last['results']) == 49 and not event_last['header']['selected_scope_matches'] and not event_result['acceptedEntries'] and not any(r['scope'] == 'events-payload-v8' for r in records), 'synthetic_metadata_only': True})
    control_rows.append({'name': 'events-optional-subset-failed-and-emitted-zero', 'actual_exit': ec['exit_code'], 'actual_emitted': ec['class_member_count'], 'expected_units': event_result['optionalSubsetSourceUnits'], 'passed': ec['exit_code'] == 1 and ec['class_member_count'] == 0 and event_result['optionalSubsetSourceUnits'] == 35, 'synthetic_metadata_only': True})
    radio = next(r for r in records if r['scope'] == 'config-values-v8' and r['pipeline'] == 'ordinary')
    radio_report = next(p for p in reports if p['identity'] == radio['strict_report']['identity'])
    rc = Counter(r['status'] for r in radio_report['results'])
    control_rows.append({'name': 'radio-individual-qualification-does-not-mislabel-whole-scope', 'raw_scope_counts': dict(rc), 'passed': rc == Counter({'MATCH': 1, 'MISMATCH': 1}) and radio['strict_result']['status'] == 'MATCH' and not radio_report['header']['selected_scope_matches'], 'synthetic_metadata_only': True})
    base_mutated = copy.deepcopy(baseline['classes']); base_mutated[0]['pipeline'] = 'synthetic'
    control_rows.append({'name': 'baseline-record-mutation-detected', 'passed': base_mutated != baseline['classes'] and index['classes'][:449] == baseline['classes'], 'synthetic_metadata_only': True})
    unavailable = get('verified-source-bundle-v8', 'qualifications.json')['unavailableConfigAudits']
    control_rows.append({'name': 'unavailable-historical-claimed-hash-is-not-byte-verification', 'stages': len(unavailable['stages']), 'current_bytes_sha256': None, 'passed': len(unavailable['stages']) == 4 and not unavailable['current_bytes_verified'] and not unavailable['bytes_available'], 'synthetic_metadata_only': True, 'unavailable_alias_hashed': False})
    if not all(c['passed'] for c in control_rows):
        raise ValueError('One or more fresh metadata controls failed')
    write_json(OWN / 'metadata-controls.json', {'schema': 'cycle-index-v8-new-metadata-mutations-v1', 'controls': control_rows, 'count': len(control_rows), 'passed': len(control_rows), 'java_compiler_oracle_or_prior_fixture_runs': 0})
    write_json(OWN / 'independent-validation.json', {'schema': 'cycle-index-v8-independent-final-gates-v1', 'accepted': validated, 'controls': len(control_rows), 'baseline_records_exact': 449, 'source_closures': len(units), 'source_freeze_selected_payloads_rehashed': len(base_versions), 'full_emitted_inventories': len(compilers), 'failed_native_receipt_representations': len(failed_receipts), 'native_invocation_inventory_representations': len(receipt_inventories), 'strict_report_representations': len(reports), 'new_class_measurements': 0, 'unavailable_historical_config_audits': unavailable})
    # Retain the two reconnaissance/setup failures known outside the wrapped
    # aggregator. No invented invocation timestamps or argv are supplied.
    if not any(x.get('kind') == 'reconnaissance-console-encoding' for x in ev.data['setup_failures']):
        ev.data['setup_failures'].append({'kind': 'reconnaissance-console-encoding', 'exit_code': 1, 'message': "UnicodeEncodeError: cp1251 cannot encode U+2192; reconnaissance output only; subsequent Python calls use -X utf8.", 'observed_time': 'historical-session-observation; precise process timestamps not captured', 'output_changed_before_failure': False})
    ev.data['current_environment'] = {'observed_utc': now(), 'classification': 'current-only; not historical compiler-time environment', 'python_executable': sys.executable, 'python_version': sys.version, 'platform': sys.platform, 'cwd': os.getcwd(), 'new_compiler_oracle_transform_target_loading_processes': 0, 'git_invocations': 0, 'network_requests': 0, 'delegation': 0, 'background_writers': 0}
    ev.pin(Path(sys.executable), 'current-only-running-interpreter-after-first-use')
    prow = ev.data['files'][str(Path(sys.executable).resolve()).casefold()]
    prow['timing'] = 'current-only-after-first-use; not historical execution-time protection'
    ev.save()
    print(json.dumps({'validated_new_identities': len(validated), 'metadata_controls_passed': len(control_rows), 'compiler_inventory_count': len(compilers), 'saved_cycle_target_compiler_invocations': sum(not c['historical_carry'] for c in compilers), 'historical_compiler_carries': sum(c['historical_carry'] for c in compilers), 'failed_compiler_scopes': [{'scope': c['scope'], 'id': c['id'], 'exit': c['exit_code'], 'emissions': c['class_member_count']} for c in compilers if c['exit_code'] != 0], 'cumulative_source_units': cumulative_units}, indent=2))


def audit_stages(ev):
    index = load_own_json('class-index.json'); records = index['classes'][449:]
    corpus = load_own_json('native-evidence-corpus.json.gz')
    native = {}
    for x in corpus:
        if x['encoding'] == 'utf-8' and x['identity'].endswith(('.json', '.json.gz')):
            try:
                native[x['identity']] = json.loads(x['text'].lstrip('\ufeff'))
            except ValueError:
                pass
    del corpus
    archives = load_own_json('archive-member-inventories.json.gz')
    am = {a['archive']['path']: a for a in archives}
    links = load_own_json('native-stage-links.json.gz')
    lm = defaultdict(list)
    for l in links:
        lm[(l['scope'], l['entry'], l['input_sha256'], l['output_sha256'])].append(l)
    for bucket in lm.values():
        bucket.sort(key=lambda l: (0 if l['native_identity'].endswith('.jsonl') else 1 if 'audit' in l['native_identity'] else 2, l['native_identity'], l['pointer']))
    rrlineage = native['decompiled/roundtrip-candidates/render-resource-v8/evidence/stage-lineage.json']
    stage_lookup = {s['id']: s for s in rrlineage['stages']}
    ordered, bridges = [], []
    for r in records:
        s, e, c = r['scope'], r['entry'], r['native_record']
        stages = []

        def stage(stageid, h, archive_path=None, member=None, witness=None):
            candidates = []
            for a in archives:
                if a['scope'] != s or a['errors'] or a['duplicate_names'] or archive_path and a['archive']['path'] != archive_path:
                    continue
                for m in a['entries']:
                    if m['sha256'] == h and (not member or m['member'] == member):
                        candidates.append({'archive': a['archive'], **m})
            if not candidates:
                raise ValueError('Missing ordered-stage bytes: ' + stageid + ' ' + e)
            stages.append({'stage': stageid, 'sha256': h, 'byte_representations': candidates, 'saved_witness': witness or r['native_acceptance_proposal']})

        if s == 'hud-modules-v8':
            for k in ['raw', 'inverse', 'named', 'pruned']:
                v = c['stages'][k]
                stage(k, v['sha256'], v['archive'], v['archiveMember'])
        elif s == 'lifecycle-settings-v8':
            for v in c['stages'][2:]:
                stage(v['stage'], v['sha256'], v['archive'], v['member'])
        elif s == 'input-controls-v8':
            for v in c['stages'][1:]:
                stage(v['stage'], v['sha256'], v['durableArchive']['path'], v['archiveEntry'])
        elif s == 'render-resource-v8':
            ck = r['authentic_compiler_evidence']['registry_id']
            if r['pipeline'] == 'ordinary':
                ids = [ck + '-raw']
            elif ck == 'h1':
                ids = ['h1-raw', 'h1-inverse', 'h1-captured', 'h1-ready-pruning-input', 'h1-ready-pruned']
            elif ck == 'h2':
                ids = ['h2-raw', 'h2-inverse', 'h2-pruning-input', 'h2-pruned']
            else:
                ids = ['h3-raw', 'h3-inverse', 'h3-named', 'h3-pruning-input', 'h3-pruned']
            for k in ids:
                v = stage_lookup[k]; a = am[v['archive']['path']]
                m = next(m for m in a['entries'] if m['member'] == e)
                stage(k, m['sha256'], a['archive']['path'], e, {'identity': 'decompiled/roundtrip-candidates/render-resource-v8/evidence/stage-lineage.json', 'stage': k, 'copy_only': v['copy_only'], 'comparison_inherited_from': v.get('comparison_inherited_from')})
        else:
            stage('raw-compiler-output', r['raw_compiler_sha256'])
            for i, l in enumerate(r['ordered_native_audits'] or []):
                stage('native-adaptation-' + str(i + 1), l['output_sha256'], witness={'identity': l['native_identity'], 'pointer': l['pointer']})
        if stages[0]['sha256'] != r['raw_compiler_sha256'] or stages[-1]['sha256'] != r['candidate_sha256']:
            raise ValueError('Ordered stage endpoints differ from accepted endpoints')
        # The strict-input stage is a byte-identity observation, including when
        # a native adapter emitted an unchanged class. It is never a new run.
        stage('exact-saved-strict-input', r['candidate_sha256'], witness=r['strict_report'])
        transitions = []
        for a, b in zip(stages, stages[1:]):
            witnesses = lm[(s, e, a['sha256'], b['sha256'])]
            noop = a['sha256'] == b['sha256']
            if not noop and not witnesses:
                raise ValueError('Changed ordered stage lacks native per-class audit: ' + s + ' ' + a['stage'] + ' ' + b['stage'])
            transitions.append({'from': a['stage'], 'to': b['stage'], 'input_sha256': a['sha256'], 'output_sha256': b['sha256'], 'no_op': noop, 'native_per_class_audit': witnesses[0] if witnesses else None, 'identity_observation_basis': 'Independently read CRC-checked saved archive bytes have identical SHA-256; no transform or invocation is inferred.' if noop else None, 'native_stage_metadata': b['saved_witness']})
        sequence = {'scope': s, 'entry': e, 'selected_pipeline': r['pipeline'], 'ordered_stages': stages, 'transitions_including_no_ops': transitions, 'all_changed_links_have_independent_native_audits': True, 'new_transformations': 0}
        ordered.append(sequence)
        r['saved_ordered_stage_sequence'] = {'path': relative(OWN / 'ordered-stage-sequences.json.gz'), 'pointer': '/' + str(len(ordered) - 1), 'stages': [a['stage'] for a in stages], 'no_op_transitions': sum(t['no_op'] for t in transitions)}
        sp, cp = ROOT / r['source']['path'], ROOT / r['compiler_input']['path']
        selected_bytes, compiler_bytes = sp.read_bytes(), cp.read_bytes()
        if sha(selected_bytes) != r['source']['sha256'] or sha(compiler_bytes) != r['compiler_input']['sha256']:
            raise ValueError('Source bridge byte drift')
        source_text = selected_bytes.decode('utf-8-sig'); compiler_text = compiler_bytes.decode('utf-8-sig')
        diff = ''.join(difflib.unified_diff(source_text.splitlines(True), compiler_text.splitlines(True), fromfile=r['source']['path'], tofile=r['compiler_input']['path']))
        bridge = {'scope': s, 'entry': e, 'selected_source': r['source'], 'actual_compiler_input': r['compiler_input'], 'byte_identical': selected_bytes == compiler_bytes, 'full_text_diff': diff, 'native_witness': r['native_acceptance_proposal'], 'source_transform_executed': False, 'metadata_comparison_only': True}
        if s == 'lifecycle-settings-v8':
            bridge['native_bridge'] = c['identifier_bridge']
            if selected_bytes != compiler_bytes:
                sl = source_text.splitlines(); cl = compiler_text.splitlines()
                if [x for x in sl if not x.startswith('package ')] != [x for x in cl if not x.startswith('package ')]:
                    raise ValueError('Unaccounted lifecycle compiler-source difference')
                bridge['classification'] = 'exact-saved-package-identifier-bridge'
        elif s == 'render-resource-v8':
            bridge['native_identifier_changes'] = c['namespace_bridge']
            if selected_bytes != compiler_bytes:
                if not c['namespace_bridge']:
                    raise ValueError('Unaccounted resource compiler-source bridge')
                bridge['native_token_checks'] = []
                for token in c['namespace_bridge']:
                    offset = token['offset']; original = token['original']; replacement = token['replacement']
                    check = source_text[offset:offset + len(original)] == original and replacement in compiler_text
                    bridge['native_token_checks'].append({'offset': offset, 'original': original, 'replacement': replacement, 'selected_offset_and_saved_compiler_token_present': check})
                    if not check:
                        raise ValueError('Saved namespace token evidence mismatch')
                bridge['classification'] = 'saved-native-identifier-bridge; exact-two-byte-versions-and-diff-retained'
        elif selected_bytes != compiler_bytes:
            raise ValueError('Unexpected compiler source namespace difference: ' + e)
        bridge.setdefault('classification', 'identity-no-op')
        bridges.append(bridge)
    stages_ref = gzip_json(OWN / 'ordered-stage-sequences.json.gz', ordered)
    bridges_ref = gzip_json(OWN / 'source-compiler-bridges.json.gz', bridges)
    write_json(OWN / 'class-index.json', index)
    if load_own_json('class-index.json')['classes'][:449] != ev.read_json(BASE, expected=BASE_SHA)['classes']:
        raise ValueError('Baseline altered while attaching new-record stage references')
    write_json(OWN / 'stage-audit-result.json', {'status': 'PASS', 'classes': len(ordered), 'ordered_stages': sum(len(x['ordered_stages']) for x in ordered), 'transitions': sum(len(x['transitions_including_no_ops']) for x in ordered), 'no_op_transitions': sum(t['no_op'] for x in ordered for t in x['transitions_including_no_ops']), 'changed_transitions': sum(not t['no_op'] for x in ordered for t in x['transitions_including_no_ops']), 'source_compiler_namespace_different_class_records': sum(not b['byte_identical'] for b in bridges), 'ordered_sequences': stages_ref, 'source_bridges': bridges_ref, 'new_measurements_or_source_transformations': 0})
    print(json.dumps(load_own_json('stage-audit-result.json'), indent=2))


def seal(ev):
    """Write all deliverables, then write and read back the inventory last."""
    inventory_path = OWN / 'inventory.json'
    if inventory_path.exists():
        raise ValueError('Owned scope already sealed; no writes permitted')
    summary = load_own_json('summary.json')
    index = load_own_json('class-index.json')
    baseline = ev.read_json(BASE, expected=BASE_SHA)
    if index['classes'][:449] != baseline['classes'] or len(index['classes']) != 502:
        raise ValueError('Final native baseline/union check failed')
    stageaudit = load_own_json('stage-audit-result.json')
    controls = load_own_json('metadata-controls.json')
    validation = load_own_json('independent-validation.json')
    unitcounts = load_own_json('cumulative-source-units.json')
    scope_summary = load_own_json('scope-summary.json')
    evidence_index = load_own_json('native-evidence-index.json')
    compilers = load_own_json('compiler-scopes.json.gz')
    if stageaudit['status'] != 'PASS' or controls['count'] != controls['passed'] or any(not c['passed'] for c in controls['controls']) or len(validation['accepted']) != 53:
        raise ValueError('Final validation prerequisite failed')
    # Patch files are saved source-diff evidence, not scripts to execute.
    supplemental = []
    for row in scope_summary:
        root = ROOT / 'decompiled/roundtrip-candidates' / row['scope']
        for p in sorted(root.rglob('*.patch')):
            ref = file_ref(ev, p); data = p.read_bytes()
            supplemental.append({'identity': relative(p), 'representation': ref, 'sha256': sha(data), 'bytes': len(data), 'text': data.decode('utf-8-sig')})
    supplemental_ref = gzip_json(OWN / 'supplemental-native-text.json.gz', supplemental)
    unavailable_native = validation['unavailable_historical_config_audits']
    unavailable_rows = [{'scope': r['scope'], 'stage': r['stage'], 'status': 'UNAVAILABLE', 'saved_reference_sha256': r['limitation']['saved_reference_sha256'], 'current_byte_sha256': None, 'current_bytes_read_or_hashed': False, 'reconstructed': False, 'saved_summary_and_inventory_do_not_substitute_for_audit_bytes': True} for r in unavailable_native['stages']]
    write_json(OWN / 'unavailable-historical-audits.json', {'stages': unavailable_rows, 'count': len(unavailable_rows), 'status': 'UNAVAILABLE', 'raw_aliases_hashed': 0})

    # Resolve historical spellings lexically, without opening external or live
    # working files. Current byte claims require this session's protected pin.
    observations = load_own_json('native-reference-observations.json.gz')
    archives = load_own_json('archive-member-inventories.json.gz')
    content_reps = defaultdict(list)
    for a in archives:
        if not a['errors'] and not a['duplicate_names']:
            for m in a['entries']:
                content_reps[m['sha256']].append({'archive': a['archive']['path'], 'member': m['member'], 'ordinal': m['ordinal'], 'sha256': m['sha256']})
    resolutions, aliases = [], defaultdict(list)
    for o in observations:
        p = safe_resolve(o['path_spelling'])
        if p is None:
            resolutions.append({**o, 'status': 'EXCLUDED_OR_NONFILE_REFERENCE', 'current_file_read': False})
            continue
        k = str(p).casefold(); pinned = ev.data['files'].get(k)
        reps = content_reps.get(o['expected_sha256'], [])
        aliases[k].append({'document': o['document'], 'pointer': o['pointer'], 'spelling': o['path_spelling'], 'expected_sha256': o['expected_sha256']})
        if pinned and pinned['before_sha256'] == o['expected_sha256']:
            status = 'CURRENT_PROTECTED_BYTES_EQUAL_SAVED_REFERENCE'
        elif reps:
            status = 'CRC_CHECKED_ARCHIVED_CONTENT_REPRESENTATION; NOT_A_PATH_OR_INVOCATION_ALIAS'
        elif pinned:
            status = 'HISTORICAL_REFERENCE_DIFFERS_FROM_CURRENT_PATH_BYTES; NOT_PROMOTED'
        else:
            status = 'SAVED_REFERENCE_ONLY; NOT_DEREFERENCED'
        resolutions.append({**o, 'resolved_windows_path': str(p), 'status': status, 'current_protected_sha256': pinned['before_sha256'] if pinned else None, 'archived_same_content_representations': reps, 'current_file_opened_by_reference_resolution': False})
    conflicting_spelling_claims = [{'resolved_windows_path': k, 'observations': v, 'qualification': 'Separate historical file/invocation observations; path reuse or aliasing does not collapse their identities and does not establish current byte verification.'} for k, v in aliases.items() if len({x['expected_sha256'] for x in v}) > 1]
    resolutions_ref = gzip_json(OWN / 'reference-resolution.json.gz', {'observations': resolutions, 'historical_reused_path_or_alias_hash_variants': conflicting_spelling_claims, 'counts': dict(Counter(r['status'] for r in resolutions)), 'no_external_or_live_file_was_opened_by_this_resolution_pass': True})

    # All independently consumed inputs receive current after observations.
    # This is not a retrospective assertion about the v8 builders' pin timing.
    changed = []
    for k, row in ev.data['files'].items():
        p = Path(row['resolved_windows_path'])
        if not p.is_file():
            row.update(after_utc=now(), after_status='UNAVAILABLE', after_sha256=None, unchanged=False)
            changed.append({'path': row['path'], 'status': 'DISAPPEARED'})
            continue
        h = digest(p); length = p.stat().st_size
        row.update(after_utc=now(), after_status='AVAILABLE', after_sha256=h, after_length=length, unchanged=h == row['before_sha256'] and length == row['length'])
        if not row['unchanged']:
            changed.append({'path': row['path'], 'before_sha256': row['before_sha256'], 'after_sha256': h, 'before_length': row['length'], 'after_length': length})
    protection = {'schema': 'cycle-index-v8-current-evidence-interval-protection-v1', 'observed_at_utc': now(), 'protected_resolved_files': len(ev.data['files']), 'unchanged': len(ev.data['files']) - len(changed), 'changed': changed, 'baseline_sha256': digest(BASE), 'launch_receipt_sha256': digest(LAUNCH), 'missing_unavailable_aliases_were_not_hashed': True, 'mandatory_coordination_first_pins': ev.data['initial_external_observations'][2:], 'current_only_environment': ev.data['current_environment'], 'historical_timing_claim': 'None. Saved November 29 UTC native receipt timestamps are unchanged; assignment date is November 30, 2026. Pins from this aggregator attest only its current evidence-read interval.'}
    write_json(OWN / 'protection-audit.json', protection)
    if changed or protection['baseline_sha256'] != BASE_SHA or protection['launch_receipt_sha256'] != LAUNCH_SHA:
        raise ValueError('Protected input changed before seal')
    boundary = {'schema': 'cycle-index-v8-execution-boundaries-v1', 'allowed_scopes_exactly': [r['scope'] for r in scope_summary], 'launch_authority': relative(LAUNCH), 'new_metadata_aggregator': relative(Path(__file__).resolve()), 'new_metadata_controls': relative(OWN / 'metadata-controls.json'), 'new_target_compilers': 0, 'new_java_or_jvm_processes': 0, 'new_strict_oracle_runs': 0, 'new_bytecode_transforms': 0, 'new_source_hypotheses_or_source_materializations': 0, 'target_client_classes_loaded_or_executed': 0, 'old_fixture_import_join_materializer_or_aggregator_scripts_executed': 0, 'git_commands': 0, 'delegated_agents': 0, 'downloads_or_network_requests': 0, 'active_v9_scope_consumption': 0, 'mandatory_v9_coordination_reads': ['README.md', 'reserved-inputs.json'], 'acceleration_research_consumed': False, 'main_review_or_publication_working_files_consumed': False, 'new_optional_owned_build_used': False, 'background_writers': 0, 'wrapped_current_metadata_receipts_including_terminal_preinventory_cutoff': len(ev.data['invocations']), 'complete_ad_hoc_reconnaissance_shell_process_census_available': False, 'qualification': 'Read-only reconnaissance calls beyond the wrapped metadata aggregator were not retroactively counted as a complete process census. Wrapper failures and known setup failures remain explicit in protected-hashes.json. Historical receipt representations are not deduplicated into process counts by content hash.'}
    write_json(OWN / 'execution-boundaries.json', boundary)
    # Freeze the terminal process receipt at its honest capture cutoff. The
    # external shell result confirms final exit/readback; no file is rewritten
    # after inventory.json to retrofit a final timestamp or self-hash.
    ev.data['invocations'][-1].update({'receipt_capture_cutoff_utc': now(), 'status': 'terminal-write-cutoff; final readback and process exit reported by external shell result', 'no_postinventory_receipt_mutation': True})
    ev.data['terminal_protection'] = {'protected_resolved_files': len(ev.data['files']), 'unchanged': protection['unchanged'], 'changed': 0, 'inventory_written_after_all_other_owned_and_matching_document_writes': True}
    ev.save()
    table = '\n'.join('| {scope} | {ordinary} | {adapted} | {union} | {complete_source_units} |'.format(**r) for r in scope_summary)
    failures = [{'scope': c['scope'], 'id': c['id'], 'exit_code': c['exit_code'], 'emitted_classes': c['class_member_count']} for c in compilers if c['exit_code'] != 0]
    result_paths = {relative(p) for p in OWN.rglob('*') if p.is_file() and p != inventory_path}
    result_paths.update(relative(OWN / n) for n in ['README.md', 'RESULT.md', 'RESULT.json'])
    result_paths.add(relative(DOC))
    artifact_count = len(result_paths)
    text = f'''# Eighth-cycle saved-evidence index

Assignment date: November 30, 2026. Status: PASS, with preserved historical qualifications.

The exact 15 original v8 launch scopes add **53 distinct classes** to the frozen **449-class v7 baseline**: **28 ordinary/manual and 25 adapted**. The cumulative disjoint union is **502 classes: 279 ordinary and 223 adapted**. Ordinary provenance remains **196 authentic coordinator and 83 manual/carried-command**; this aggregator contributes no new coordinator registration. All 449 native baseline records are preserved exactly, without enrichment or reinterpretation.

The required baseline file SHA-256 was checked before consumption and again at closeout: `{BASE_SHA}`. Launch authority is `cycle-v8-coordination/launch-receipt.json`, SHA-256 `{LAUNCH_SHA}`. The separate 453 working confirmation is context only and contributes nothing to this arithmetic. The source-freeze-v8 scope describes stable 449 only and adds zero classes.

## Exact scope gains

| Original sealed scope | New ordinary | New adapted | New union | New complete source units |
| --- | ---: | ---: | ---: | ---: |
{table}
| **Total** | **28** | **25** | **53** | **51** |

The 51 newly complete source byte versions comprise **27 wholly ordinary, 23 wholly adapted, and one mixed unit**. There are no newly partial or individual-only accepted units. Together with the frozen source ledger, totals are **415 selected source byte versions, 414 lexical owners, and 412 complete source byte versions**: 219 wholly ordinary, 186 wholly adapted, and seven mixed. Three historical individual-only versions and the historical complete-closure/partial-identity-selection qualification are carried unchanged. Distinct source byte versions are not conflated with lexical owners.

## Independent bindings and retained failures

The new metadata aggregator independently joins each accepted identity to exact selected-source and actual compiler-input hashes, authentic numeric exit-zero compiler receipts, complete emitted inventories, CRC-read and SHA-256-bound saved class archives, saved strict MATCH endpoints, and ordered native stage audits. Acceptance proposals are not used as substitutes for independent transformation-audit routes. Original class hashes and complete owner/anonymous-sibling closures are checked directly from the protected original JAR as ZIP metadata and bytes, without loading classes.

The accepted selections retain **{stageaudit['ordered_stages']} ordered stage observations and {stageaudit['transitions']} transitions**, including **{stageaudit['no_op_transitions']} byte-identity transitions** and {stageaudit['changed_transitions']} changed transitions supported by native per-class audits. Three class records use different selected-source and compiler-source namespace byte versions; both versions, full text diffs, native bridge evidence, and archived compiler inputs are retained. A byte-identity comparison is not reported as a new native transformation or a new invocation.

The saved compiler ledger contains **28 original-v8 target compiler invocations**, including two optional registered subset invocations, plus **one authentic historical v3 compiler carry**. It retains all **29 full emitted inventories** ({sum(c['class_member_count'] for c in compilers)} emitted-class observations across invocations; not distinct accepted gains). Five saved nonzero-exit target compiler scopes retain their complete zero-emission inventories and never qualify as successful compilation. All failures, wrapper failures, hypotheses, registrations, caps, full report arrays, full original-only arrays, and stdout/stderr evidence remain bound in the lossless corpus and specialized indexes. Native receipt representations retain their own paths; matching content hashes do not collapse process identities.

Material scope qualifications remain explicit:

- **events-payload-v8 accepts zero.** Its successful 41-unit compile emitted 55 classes; the final selected scope observed **49 MATCH / 6 MISMATCH** and failed. The registered optional **35-unit / 37-expected-class** subset failed compilation with exit 1 and **zero emissions**. The 49 MATCH observations are not promoted.
- **config-values-v8 radio ordinary class is individually qualified.** Its authentic successful compile and individual raw MATCH are retained within the actual raw selected report **1 MATCH / 1 MISMATCH**. The report is not relabeled a wholly passing scope.
- **render-resource-v8 retains its mixed source unit.** Fourteen independently recompiled ordinary units remain separate from the ordinary outer accepted from successful H1 and its adapted anonymous sibling. The scope contributes 15 ordinary and five adapted classes across 19 complete units: 14 wholly ordinary, four wholly adapted, one mixed.
- **apollo-common-v8 Ranges** uses the authentic saved v3 javac8 exit-zero scope: 20 source snapshots and 35 emitted classes. Its old strict scope remains failed at 24 MATCH / 2 MISMATCH / 9 UNRESOLVED. The new accepted adapted endpoint comes from the saved v8 adaptation evidence; no new target compile or coordinator run occurred here.
- **render-math-v8** accepts only the three ordinary H3 entries. The H1 individual MATCH remains an observation within its failed strict scope; H1/H2 failures are retained.
- Four historical configuration native JSONL audits remain **UNAVAILABLE**. Their saved claimed hashes remain historical assertions with **no current byte hash and no reconstruction**. Saved summaries and output inventories do not replace those unavailable audit bytes.

## Evidence, controls, and protection

All 15 sealed terminal inventories pass complete-tree-plus-matching-document membership, length, and hash checks. The owned evidence corpus retains {evidence_index['counts']['native_json_objects']} native JSON representations, {evidence_index['counts']['strict_report_representations']} full strict report representations, and inventories for {evidence_index['counts']['archives']} archives with {evidence_index['counts']['archive_members']} readable members. Intentionally corrupt/duplicate native control archives retain their recorded errors and are excluded from accepted byte representations. Gzip metadata outputs are fully decompressed and checked for lossless readback; compression never substitutes for missing source bytes or audit bytes.

**{controls['passed']} fresh metadata mutation controls pass.** They reject failed compilation, altered raw/final/source hashes, mismatched strict endpoints or policy, missing/forged audit links, missing anonymous siblings, ordinary/adapted partition errors, baseline edits, and conflicting Windows alias claims. They also preserve events nonpromotion, radio individual qualification, the resource mixed unit, process identity separation, and unavailable-audit handling. These controls execute no old fixture/import/join/materializer/verification helper.

Current protection covers **{protection['protected_resolved_files']} resolved input files; all {protection['unchanged']} are unchanged** between this aggregator's before and after observations. `protected-hashes.json` records per-file hashes, lengths, observation times, and roles. Historical saved scope timestamps, often **November 29, 2026 UTC**, remain unchanged; the assignment date is **November 30, 2026**. Current observations do not claim historical execution-time pinning. The two mandatory v9 coordination instruction files were first pinned **after** their initial required reads; this late timing is preserved explicitly. The reserved-input instruction rendering was partial, and the coordination file bytes were still hashed in full. The running local Python interpreter observation is current-only and after its first use. Known Python Store-alias and console-encoding failures, the inventory-schema failure, and metadata qualification development failures remain in the owned invocation/failure receipts. No exact retrospective census of unwrapped reconnaissance shell processes is claimed.

New target compiler runs, Java/JVM/oracle invocations, bytecode transformations, source hypotheses, target loading/execution, Git commands, delegation, downloads, active-v9 scope consumption, acceleration-research consumption, and prior aggregator/fixture/import/join/materializer execution are all **zero**. Executable work comprised the new owned metadata aggregator and controls plus read-only reconnaissance. No saved prior helper ran. No shared or sealed scope was edited. No background writers remain.

## Reading the deliverables

- `class-index.json`: all 449 unchanged native baseline records followed by 53 independently qualified new records.
- `summary.json`, `scope-summary.json`, `source-unit-closures.json`, and `cumulative-source-units.json`: actual class/source counts and provenance partitions.
- `compiler-scopes.json.gz`: full authentic commands, source/compiler metadata, numeric exits, complete emission inventories, and archived class-byte representations.
- `ordered-stage-sequences.json.gz`, `native-stage-links.json.gz`, and `source-compiler-bridges.json.gz`: ordered stage bytes, independent native audit links including saved no-ops, and exact source/compiler byte-version distinctions.
- `native-evidence-corpus.json.gz`, `supplemental-native-text.json.gz`, `native-evidence-index.json`, `strict-report-bindings.json.gz`, and `strict-scope-observations.json`: lossless native reports, complete original-only arrays, receipts, logs, source patches, failures, and all report limitations.
- `archive-member-inventories.json.gz`: archive SHA-256, member identity/ordinal, SHA-256, length, and CRC-read outcomes; known native negative-control archives remain negative controls.
- `native-invocation-inventories.json.gz`, `failed-native-receipts.json.gz`, `native-caps-and-registrations.json.gz`, and `scope-results-and-acceptance.json.gz`: full native invocation, failure, cap, registration, and acceptance material without collapsing receipt identities.
- `sealed-scopes.json`, `protected-hashes.json`, `protection-audit.json`, `reference-resolution.json.gz`, `historical-qualifications.json`, `unavailable-historical-audits.json`, and `execution-boundaries.json`: input boundaries, exact current protection, historical path/hash distinctions, unavailable bytes, and timing qualifications.
- `metadata-controls.json`, `independent-validation.json`, `stage-audit-result.json`, and `qualification-diagnostics.json`: fresh controls and validation outcomes.

The matching Fabric document has the same substantive text as this RESULT. **{artifact_count} durable artifacts**, including the matching document, are included in terminal `inventory.json`; **only inventory.json itself is excluded**. All other owned and matching-document writes finish first. The inventory is then written once, read back, and every listed file's hash/length and complete membership are checked. Its SHA-256 is returned in the external handoff instead of embedded in an artifact it hashes. No file is rewritten after terminal inventory creation.

This index records saved strict structural equality under `resolved-class-structure-v1`. It does not establish source-text identity, behavioral equivalence, JVM type-flow verification, dependency/runtime correctness, resource/native parity, full-client parity, or a standalone reproducible build.
'''
    readme = '''# cycle-index-v8

Start with RESULT.md and RESULT.json. This is a sealed saved-evidence metadata index of exactly the fifteen original v8 launch scopes against the frozen 449-class v7 baseline.

The first 449 class-index records are unchanged native baseline records. New records and source-unit classifications follow the saved source/compiler/archive/audit/strict evidence, including failed scopes and all historical limitations. Gzip artifacts contain UTF-8 JSON, not executable proofs. Original proof helpers were never executed by this aggregator.

The matching document is fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v8.md. inventory.json includes it and every file in this owned tree, excluding only inventory.json itself. The metadata aggregator refuses further write phases once the terminal inventory exists.
'''
    (OWN / 'README.md').write_text(readme, encoding='utf-8')
    (OWN / 'RESULT.md').write_text(text, encoding='utf-8')
    DOC.write_text(text, encoding='utf-8')
    result = {'schema': 'cycle-index-v8-sealed-result-v1', 'status': 'PASS_WITH_PRESERVED_HISTORICAL_QUALIFICATIONS', 'task_date': '2026-11-30', 'created_utc': now(), 'baseline': {'path': relative(BASE), 'sha256': BASE_SHA, 'native_records_preserved_exactly': 449}, 'launch_authority': {'path': relative(LAUNCH), 'sha256': LAUNCH_SHA, 'original_scope_count': 15}, 'counts': summary, 'source_unit_counts': {k: v for k, v in unitcounts.items() if not k.startswith('historical_')}, 'scopes': scope_summary, 'saved_compiler_invocations': {'original_v8': 28, 'optional_registered_subset_invocations_included': 2, 'authentic_historical_v3_carries': 1, 'complete_emitted_inventories': 29, 'emitted_class_observations_across_scopes': sum(c['class_member_count'] for c in compilers), 'nonzero_compiler_scopes': failures}, 'independent_validation': {k: v for k, v in validation.items() if k not in ['accepted', 'unavailable_historical_config_audits']}, 'ordered_stage_audit': stageaudit, 'fresh_metadata_controls': {'count': controls['count'], 'passed': controls['passed']}, 'protection': {'resolved_files': protection['protected_resolved_files'], 'unchanged': protection['unchanged'], 'changed': 0, 'baseline_sha_verified': True, 'historical_execution_time_protection_claimed': False, 'mandatory_instruction_first_pins_late': True}, 'unavailable_historical_config_audits': unavailable_rows, 'native_corpus': evidence_index['representations']['corpus'], 'supplemental_native_text': supplemental_ref, 'reference_resolution': resolutions_ref, 'execution_boundaries': boundary, 'durable_artifact_count_excluding_only_inventory': artifact_count, 'matching_document': relative(DOC), 'inventory': relative(inventory_path), 'inventory_sha256': 'Returned after terminal readback; intentionally not embedded in a hashed artifact.', 'background_mutations_remaining': 0, 'new_class_measurements': 0, 'portable_build_or_runtime_claim': False}
    write_json(OWN / 'RESULT.json', result)
    # Final document/structure/count readback happens before terminal hashing.
    if (OWN / 'RESULT.md').read_bytes() != DOC.read_bytes() or load_own_json('RESULT.json')['counts'] != summary:
        raise ValueError('Matching document/result readback mismatch')
    final_index = load_own_json('class-index.json')
    if final_index['classes'][:449] != baseline['classes'] or Counter(r['pipeline'] for r in final_index['classes']) != Counter({'ordinary': 279, 'adapted': 223}):
        raise ValueError('Final class partition readback failed')
    paths = sorted([p for p in OWN.rglob('*') if p.is_file() and p != inventory_path] + [DOC], key=lambda p: relative(p).casefold())
    if {relative(p) for p in paths} != result_paths or len(paths) != artifact_count:
        raise ValueError('Preinventory durable membership mismatch')
    invrows = [{'path': relative(p), 'bytes': p.stat().st_size, 'sha256': digest(p)} for p in paths]
    inv = {'schema': 'cycle-index-v8-terminal-durable-inventory-v1', 'sealed_utc': now(), 'scope': relative(OWN), 'matching_document': relative(DOC), 'algorithm': 'SHA-256', 'excludes_only': [relative(inventory_path)], 'durable_artifact_count': len(invrows), 'all_other_writes_completed_before_this_inventory': True, 'background_mutations_remaining': 0, 'files': invrows}
    # LAST FILE WRITE. Do not update even this script's receipt after this line.
    write_json(inventory_path, inv)
    reread = load_own_json('inventory.json')
    actual_paths = {relative(p) for p in OWN.rglob('*') if p.is_file() and p != inventory_path} | {relative(DOC)}
    if reread != inv or {r['path'] for r in reread['files']} != actual_paths:
        raise ValueError('Terminal inventory membership/readback mismatch')
    for row in reread['files']:
        p = ROOT / row['path']
        if digest(p) != row['sha256'] or p.stat().st_size != row['bytes']:
            raise ValueError('Terminal inventory file readback mismatch: ' + row['path'])
    print(json.dumps({'status': 'SEALED_AND_FULLY_READ_BACK', 'new_ordinary': 28, 'new_adapted': 25, 'new_distinct_classes': 53, 'cumulative_ordinary': 279, 'cumulative_adapted': 223, 'cumulative_union': 502, 'new_complete_source_units': 51, 'new_unit_classifications': {'wholly_ordinary': 27, 'wholly_adapted': 23, 'mixed': 1}, 'metadata_controls_passed': controls['passed'], 'protected_inputs_unchanged': protection['unchanged'], 'inventory_rows_including_matching_document': len(invrows), 'inventory_sha256': digest(inventory_path), 'inventory': relative(inventory_path), 'result': relative(OWN / 'RESULT.md'), 'matching_document': relative(DOC), 'background_writers': 0, 'writes_after_inventory': 0}, indent=2))


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('action', choices=['initialize', 'collect', 'analyze', 'closeout', 'audit-stages', 'seal'])
    args = parser.parse_args()
    if (OWN / 'inventory.json').exists():
        raise SystemExit('Owned metadata scope is sealed; no further write phase is allowed.')
    ev = Evidence()
    ev.data['invocations'].append({'argv': sys.argv, 'started_utc': now(), 'kind': 'new-metadata-only-aggregator', 'python_executable': sys.executable, 'python_version': sys.version, 'script_sha256_at_start': digest(Path(__file__)), 'cwd': os.getcwd()})
    try:
        if args.action == 'initialize':
            initialize(ev)
        elif args.action == 'collect':
            collect(ev)
        elif args.action == 'analyze':
            analyze(ev)
        elif args.action == 'closeout':
            closeout(ev)
        elif args.action == 'audit-stages':
            audit_stages(ev)
        elif args.action == 'seal':
            seal(ev)
        if args.action != 'seal':
            ev.data['invocations'][-1].update({'ended_utc': now(), 'exit_code': 0})
    except BaseException as ex:
        ev.data['invocations'][-1].update({'ended_utc': now(), 'exit_code': 1, 'error': repr(ex)})
        raise
    finally:
        if args.action != 'seal' or not (OWN / 'inventory.json').exists():
            ev.save()


if __name__ == '__main__':
    main()
