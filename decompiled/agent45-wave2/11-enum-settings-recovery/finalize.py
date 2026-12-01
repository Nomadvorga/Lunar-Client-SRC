"""Read back Task 11 evidence, preserve failures, and inventory owned files."""
import datetime
import hashlib
import json
import pathlib
import re
import zipfile

OWN = pathlib.Path(__file__).resolve().parent
ROOT = OWN.parents[2]
BUILD = ROOT / 'fabric-mod/build/agent45-wave2/11-enum-settings-recovery'

def sha(data):
    return hashlib.sha256(data).hexdigest()

def label(path):
    try:
        return pathlib.Path(path).resolve().relative_to(ROOT).as_posix()
    except ValueError:
        return str(path)

def dump(name, obj):
    path = OWN / name
    assert not path.exists(), 'Do not replay finalization: ' + name
    path.write_text(json.dumps(obj, indent=2) + '\n', encoding='utf-8')
    assert json.loads(path.read_text(encoding='utf-8')) == obj

commands = []
for path in sorted((OWN / 'commands').glob('*.json')):
    row = json.loads(path.read_text())
    for kind in ('stdout', 'stderr'):
        text = path.with_name(path.stem + '.' + kind + '.txt').read_bytes()
        assert sha(text) == row[kind + '_sha256']
    commands.append(dict(name=path.stem, receipt=label(path), **row))
assert len(commands) == 13
assert sum(x['name'].endswith('-compile') for x in commands) == 2
assert sum(x['name'].startswith('original-javap-') for x in commands) == 9
assert [x['name'] for x in commands if x['exit'] != 0] == ['h1-compile', 'h2-compile']
dump('commands-index.json', dict(count=len(commands), target_compilations=2, oracle_invocations=0,
     static_javap=9, version_probes=2, commands=commands))

observations = [json.loads(x) for x in (OWN / 'observations.jsonl').read_text().splitlines()]
first = {}
for row in observations:
    first.setdefault(row['path'], row)
protected = []
for name, row in sorted(first.items()):
    path = pathlib.Path(name)
    if not path.is_absolute():
        path = ROOT / path
    data = path.read_bytes()
    protected.append(dict(path=name, initial_sha256=row['sha256'], final_sha256=sha(data),
                          initial_observed_at=row['observed_at'], bytes=len(data),
                          unchanged=sha(data) == row['sha256']))
dump('protected-hashes.json', dict(paths=len(protected), observations=len(observations),
     all_unchanged=all(x['unchanged'] for x in protected), paths_detail=protected,
     timing_qualification='Initial orientation reads predate first pins; no retrospective first-read guarantee.'))
assert all(x['unchanged'] for x in protected), 'An observed input drifted; preserve failure for review.'

closures = json.loads((OWN / 'owner-closures.json').read_text()) + [json.loads((OWN / 'extra-owner-closure.json').read_text())]
for closure in closures:
    assert len(closure['original_entries']) == 1
    assert closure['original_entries'][0]['entry'] == closure['owner'] + '.class'
trials = []
for name, error_count in [('h1', 7), ('h2', 1)]:
    row = json.loads((OWN / 'trials' / (name + '-emitted.json')).read_text())
    assert row['compiler_exit'] == 1 and row['emitted'] == []
    assert not list((BUILD / name / 'classes').rglob('*.class'))
    with zipfile.ZipFile(OWN / 'trials' / (name + '-emitted.zip')) as archive:
        assert archive.namelist() == []
    diagnostics = (OWN / 'commands' / (name + '-compile.stderr.txt')).read_text()
    errors = [dict(line=i, message=line) for i, line in enumerate(diagnostics.splitlines(), 1) if ': error:' in line]
    assert len(errors) == error_count
    trials.append(dict(trial=name, compiler_exit=1, source_count=len(row['sources']),
                       emitted_classes=0, errors=errors, strict_invoked=False, strict_exit=None,
                       strict_counts=None, strict_skip_reason='Compilation failed and emitted zero classfiles',
                       accepted_classes=0, passing_source_units=0))
dump('trial-results.json', trials)

archive_checks = []
for path in sorted(OWN.rglob('*.zip')):
    with zipfile.ZipFile(path) as archive:
        assert archive.testzip() is None
        names = archive.namelist()
        assert len(names) == len(set(names))
        members = [dict(entry=n, bytes=len(archive.read(n)), sha256=sha(archive.read(n))) for n in names]
    archive_checks.append(dict(path=label(path), bytes=path.stat().st_size, sha256=sha(path.read_bytes()), members=members))
dump('archive-readback.json', archive_checks)

pipeline = 'py -3 -B decompiled/agent45-wave2/11-enum-settings-recovery/driver.py '
dump('wrapper-history.json', dict(
    task_wrappers=[
      dict(command=pipeline+'inspect', exit=1, attempt=1, receipt='setup-failure.json'),
      dict(command=pipeline+'inspect', exit=1, attempt=2, receipt='setup-failure02.json'),
      dict(command=pipeline+'inspect', exit=0, attempt=3),
      dict(command=pipeline+'prepare', exit=0),
      dict(command=pipeline+'compile h1 0 1', exit=0, child_compiler_exit=1),
      dict(command=pipeline+'extra', exit=0),
      dict(command=pipeline+'compile h2 2', exit=0, child_compiler_exit=1)
    ],
    orientation_shell_commands=[
      'Get-Command python, py | Select-Object Name, Source; Get-ChildItem C:/Program Files/Eclipse Adoptium -Directory | Select-Object -ExpandProperty FullName',
      'Two Copy-Item commands preserved driver-setup01.py and driver-setup02.py before schema repairs',
      'Read-only Python probe listed actual sixteen contribution manifest schemas',
      'Read-only Python probe listed declarations for settings-package top-level Java files against 598-class baseline',
      'Read-only Python probe measured dependency counts, owner synthetic methods, and child receipt count'
    ],
    finalizer_command='py -3 -B decompiled/agent45-wave2/11-enum-settings-recovery/finalize.py',
    no_compiler_or_oracle_or_javap_replayed=True,
    note='The Python compile wrapper returns 0 after durably recording failed child exit 1; child failures are authoritative.'))

planned = ['result.json', 'inventory.json', 'terminal-validation.json']
changed = sorted({label(p) for p in OWN.rglob('*') if p.is_file()} | {label(OWN / n) for n in planned})
changed += sorted(label(p) for p in BUILD.rglob('*') if p.is_file())
result = dict(schema='agent45-wave2-task11-enum-settings-recovery-v1',
    status='BLOCKED_COMPILATION_NO_NEW_RECOVERY_PROOF', task=11,
    owned_directories=[label(OWN),label(BUILD)],
    ordinary_gains=0, adapted_gains=0, recovered_classes=0, complete_passing_source_units=0,
    admitted_classes=0, accepted_classes=[], new_recovery_proof_obtained=False,
    admission_baseline_checked=663, selected_admitted_overlap=[],
    attempted_owners=[dict(owner=x['owner'], original_closure=[n['entry'] for n in x['original_entries']],
       synthetic_methods=[m for m in x['header']['members'] if m['access'] & 0x1000]) for x in closures],
    trials=trials,
    strict_oracle=dict(policy='resolved-class-structure-v1', invoked=False, exit=None,
      source='tools/RecoveredClassVerifier.java', sha256=sha((OWN/'tools/RecoveredClassVerifier.java').read_bytes()),
      reason='Both isolated compilations emitted zero classfiles; no empty-scope pass or original-as-candidate comparison was performed.'),
    compiler=dict(version='Temurin 17.0.19', release=17, exact_invocations='commands-index.json'),
    original_jar_sha256='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',
    measured_commands=dict(target_compilations=2, static_original_javap=9, toolchain_version_probes=2, strict_oracles=0, transforms=0),
    dependencies=dict(h1_entries=380, h2_entries=382, genuine_unchanged_bytes=True, selected_implementations_excluded=True),
    blocker='Abstract original settings base exposes differently named synthetic erased generic bridges that javac does not accept as the required specialized interface implementation; enum adds lossy array-lambda typing and erased JSON bridge errors.',
    next_action='Solve the original generic-parent/synthetic-bridge compiler boundary in separately owned evidence without changing descriptors or dropping flags/methods; retry these bounded sources and require a nonempty complete strict comparison.',
    changed_files=changed,
    evidence=['REPORT.md','admission-check.json','owner-closures.json','extra-owner-closure.json','boundary-evidence.json',
              'source-repairs-h1.json','source-repairs-h2.json','dependency-inputs.json','dependency-inputs-h2.json',
              'commands-index.json','trial-results.json','protected-hashes.json','archive-readback.json','inventory.json'],
    safety=dict(network=False,target_execution=False,native_execution=False,nested_agents=False,git=False,gradle=False,shared_edits=False),
    qualifications=['No new recovery or strict-equivalence proof obtained.',
                    'Compiler failures and empty outputs preserved; no oracle outcome is invented.',
                    'Initial reads preceded first pins; wrapper bytes were not snapshotted for every child.',
                    'Static declaration/bytecode evidence is not original author-source identity or runtime equivalence.'])
dump('result.json', result)
dump('terminal-validation.json', dict(status='EVIDENCE_READBACK_PASS_ZERO_RECOVERY',
    checked_at=datetime.datetime.now(datetime.timezone.utc).isoformat(),
    commands=13, errors_preserved=8, classfiles_emitted=0, selected_owners=3,
    original_closures_complete=True, archive_readback=True, observed_inputs_unchanged=True,
    oracle_invocations=0, no_proof_claimed=True,
    owned_build_files=[label(p) for p in sorted(BUILD.rglob('*')) if p.is_file()]))
inventory = []
for base in (OWN, BUILD):
    for path in sorted(base.rglob('*')):
        if path.is_file() and path != OWN / 'inventory.json':
            data = path.read_bytes()
            inventory.append(dict(path=label(path), bytes=len(data), sha256=sha(data)))
dump('inventory.json', dict(schema='task11-owned-file-inventory-v1', self_excluded=True,
     owned_directories=[label(OWN), label(BUILD)], files=inventory, file_count=len(inventory)))
assert set(changed) == {x['path'] for x in inventory} | {label(OWN / 'inventory.json')}
print(json.dumps(dict(status=result['status'], files=len(inventory),
      protected_inputs=len(protected), trial_emitted=[x['emitted_classes'] for x in trials],
      result_sha256=sha((OWN/'result.json').read_bytes()),
      inventory_sha256=sha((OWN/'inventory.json').read_bytes())), indent=2))
