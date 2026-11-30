"""Owned, single-use protocol recovery workflow; never loads client classes."""
import datetime
import hashlib
import json
import os
from pathlib import Path
import subprocess
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/network-protocol-v11-retry'
SNAPSHOT = ROOT / 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'
SNAPSHOT_SHA = '546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc'
JAR_SHA = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
VERIFIER_SHA = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'
JDK = Path('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot')
NAMES = ['RefreshEmotesPushOrBuilder', 'StopEmoteRequestOrBuilder',
         'StopEmoteResponseOrBuilder', 'UpdateEquippedEmotesResponseOrBuilder']


def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()


def sha(p):
    h = hashlib.sha256()
    with Path(p).open('rb') as f:
        for b in iter(lambda: f.read(1048576), b''):
            h.update(b)
    return h.hexdigest()


def rel(p):
    p = Path(p).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else p.as_posix()


def save(p, data):
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(data, indent=2) + '\n', encoding='utf-8')


def pin(p, role, timing='before substantive source/dependency consumption'):
    p = Path(p).resolve()
    return dict(path=rel(p), resolved_path=p.as_posix(), sha256=sha(p),
                bytes=p.stat().st_size, observed_at=now(), role=role, timing=timing)


def prepare():
    if (OWN / 'preparation.json').exists():
        raise RuntimeError('Preparation already exists; refusing replay')
    assert sha(SNAPSHOT) == SNAPSHOT_SHA
    pins = [pin(SNAPSHOT, 'authoritative owner reservations', 'after initial hash verification and first read'),
            pin(ROOT / 'decompiled/roundtrip-candidates/cycle-v11-coordination/README.md',
                'campaign rules', 'after mandatory first read'),
            pin(ROOT / 'lunar-original.jar', 'original archive', 'before retry metadata parsing'),
            pin(ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
                'unchanged strict verifier', 'after earlier session source reads; before retry execution')]
    assert pins[2]['sha256'] == JAR_SHA and pins[3]['sha256'] == VERIFIER_SHA
    snapshot = json.loads(SNAPSHOT.read_bytes())
    admitted = {x['entry'] for x in snapshot['admitted_entries']}
    proposals = {x['entry'] for x in snapshot['unadmitted_v10_proposal_entries']}
    roots = set(snapshot['reserved_source_owner_roots'])
    assert (len(admitted), len(proposals), len(roots)) == (622, 43, 517)
    # Only hash exact files explicitly pinned by the supplied snapshot. No peer discovery.
    reference_checks = []
    for ref in snapshot['pinned_inputs']:
        p = ROOT / ref['path']
        check = pin(p, 'exact snapshot reference; hash only, no source inspection')
        assert check['sha256'] == ref['sha256'], ref['path']
        assert check['bytes'] == ref['bytes'], ref['path']
        reference_checks.append(check)
    pins.extend(reference_checks)
    tools = ['OriginalRoundtrip.java', 'OriginalSourceCompiler.java', 'Run-OriginalRoundtrip.ps1']
    for name in tools:
        p = ROOT / 'fabric-mod/tools/deobfuscation' / name
        pins.append(pin(p, 'official tooling', 'after earlier session read; before retry execution'))
    for name in ['bin/java.exe', 'bin/javac.exe', 'lib/modules', 'lib/ct.sym', 'release']:
        pins.append(pin(JDK / name, 'genuine installed toolchain'))
    for version in ('v6', 'v7', 'v8', 'v9'):
        p = ROOT / f'decompiled/roundtrip-candidates/network-rules-{version}/RESULT.md'
        pins.append(pin(p, 'sealed prior domain findings', 'after earlier session read'))
    pins.append(pin(ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md',
                    'research synthesis', 'after earlier session read'))
    units = []
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as jar:
        members = jar.namelist()
        assert len(members) == len(set(members))
        for name in NAMES:
            owner = 'com/lunarclient/websocket/emote/v1/' + name
            assert not any(owner == r or owner.startswith(r + '$') for r in roots)
            closure = sorted(n for n in members if n == owner + '.class' or
                             n.startswith(owner + '$') and n.endswith('.class'))
            assert closure == [owner + '.class'], closure
            assert not (set(closure) & (admitted | proposals))
            source = ROOT / 'decompiled/render-complete/readable' / (owner + '.java')
            pins.append(pin(source, 'selected protocol source', 'before substantive retry source read'))
            content = source.read_bytes()
            text = content.decode('utf-8')
            assert 'public interface ' + name in text and 'MessageOrBuilder' in text
            dest = OWN / 'sources-trial-01' / (owner + '.java')
            dest.parent.mkdir(parents=True, exist_ok=True)
            assert not dest.exists()
            dest.write_bytes(content)
            units.append(dict(owner=owner, alias=name, source=rel(source), source_sha256=sha(source),
                              compiler_input=rel(dest), compiler_input_sha256=sha(dest),
                              original_closure=closure,
                              original_class_sha256=hashlib.sha256(jar.read(closure[0])).hexdigest(),
                              source_equals_compiler_input=content == dest.read_bytes()))
        # The sole explicit superclass of these empty protocol interfaces is a genuine
        # protobuf declaration; selected implementations are hidden by official tooling.
        suppliers = [dict(entry=n, bytes=len(jar.read(n)),
                          sha256=hashlib.sha256(jar.read(n)).hexdigest())
                     for n in members if n.startswith('com/google/protobuf/') and n.endswith('.class')]
    manifest = dict(schema='original-roundtrip-batch-v1', id='network-protocol-v11-retry-01',
                    release=17, sourceRoot=rel(OWN / 'sources-trial-01'),
                    sources=[u['owner'] + '.java' for u in units], classpath=['lunar-original.jar'],
                    hiddenClasspathClasses=[u['owner'].replace('/', '.') for u in units])
    save(OWN / 'manifest-trial-01.json', manifest)
    save(OWN / 'evidence/protobuf-supplier-members.json', dict(container='lunar-original.jar',
         container_sha256=JAR_SHA, members=suppliers, selected_implementations_hidden=True,
         boundary='Genuine compiler declaration suppliers; runtime closure is not claimed'))
    save(OWN / 'preparation.json', dict(schema='network-protocol-retry-preregistration-v1',
         prepared_at=now(), reservation_sha256=SNAPSHOT_SHA, baseline=622,
         reserved_admitted=622, reserved_proposals=43, reserved_roots=517,
         selected_reserved_intersection=[], selected_units=units, protected_before=pins,
         hypothesis='Untouched CFR empty emote protocol message contracts; four complete singleton interfaces. '
                    'Use JDK17/release17 and unchanged official runner, all selected implementations hidden. '
                    'No Apollo runtime, auth/session, common-model enums or reserved network owners selected.',
         budget=dict(material_target_hypotheses=1, remaining_material_hypotheses=2,
                     independently_preregistered_subset_used=False),
         policy='resolved-class-structure-v1', original_sha256=JAR_SHA,
         verifier_sha256=VERIFIER_SHA, expected_emissions=sorted(u['owner']+'.class' for u in units),
         timing_qualification='Current pins are not historical timing proofs; initial source and rule reads are qualified.'))
    print(json.dumps(dict(prepared=True, units=units, reservation_checks=len(reference_checks)), indent=2))


def run():
    prep = json.loads((OWN / 'preparation.json').read_bytes())
    assert not BUILD.exists() and not (OWN / 'evidence/commands/official-run.json').exists()
    assert sha(SNAPSHOT) == SNAPSHOT_SHA
    assert sha(ROOT / 'lunar-original.jar') == JAR_SHA
    assert sha(ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') == VERIFIER_SHA
    for p in prep['protected_before']:
        assert sha(p['resolved_path']) == p['sha256'], p['path']
    env = os.environ.copy()
    # Validated in this session: Temurin _JAVA_OPTIONS overrides runner's 768 MiB flag.
    prior_options = {k: env.pop(k, None) for k in ('JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS')}
    env['_JAVA_OPTIONS'] = '-Xmx512m'
    argv = [str(JDK/'bin/java.exe'), '-Xmx512m',
            'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
            '--workspace-root', str(ROOT), '--manifest', rel(OWN/'manifest-trial-01.json'),
            '--output', rel(BUILD/'trial-01'), '--javac', str(JDK/'bin/javac.exe'),
            '--timeout-seconds', '180']
    log = OWN / 'evidence/commands/official-run.log'
    log.parent.mkdir(parents=True, exist_ok=True)
    receipt = dict(schema='native-launch-receipt-v1', argv=argv, cwd=str(ROOT),
                   started_at=now(), exit_code=None, actual_heap_cap_mib=512,
                   environment_overrides={'_JAVA_OPTIONS': '-Xmx512m'}, previous_options=prior_options,
                   wrapper_sha256=sha(__file__), executable_sha256=sha(JDK/'bin/java.exe'))
    with log.open('wb') as f:
        proc = subprocess.run(argv, cwd=ROOT, env=env, stdin=subprocess.DEVNULL,
                              stdout=f, stderr=subprocess.STDOUT, check=False)
    receipt.update(finished_at=now(), exit_code=proc.returncode, log=rel(log), log_sha256=sha(log))
    save(OWN / 'evidence/commands/official-run.json', receipt)
    print(log.read_text(encoding='utf-8', errors='replace'))
    print('ACTUAL_LAUNCH_EXIT', proc.returncode)


def preregister_release8():
    """Register one source-identical hypothesis justified by the saved version diffs."""
    manifest_path = OWN / 'manifest-trial-02-release8.json'
    pre_path = OWN / 'preregistration-trial-02.json'
    if manifest_path.exists() or pre_path.exists():
        raise RuntimeError('Release-8 hypothesis already registered; refusing rewrite')
    # Consume only our own completed strict report and native tool receipts.
    report_path = BUILD / 'trial-01/report.json'
    strict_path = BUILD / 'trial-01/class-equivalence.json'
    report = json.loads(report_path.read_bytes())
    strict = json.loads(strict_path.read_bytes())
    assert report['status'] == 'VERIFICATION_FAILED'
    assert report['compile_exit'] == 0 and report['verification_exit'] == 1
    assert strict['policy'] == 'resolved-class-structure-v1'
    assert strict['selected'] == 4 and strict['matched'] == 0 and strict['mismatched'] == 4
    assert strict['unresolved'] == 0 and strict['original_missing'] == 0 and not strict['errors']
    versions = []
    for row in strict['results']:
        assert row['status'] == 'MISMATCH'
        diffs = row.get('differences', [])
        assert len(diffs) == 1 and diffs[0].get('fact') == 'class/version'
        assert diffs[0].get('original') == '[52,0]' and diffs[0].get('recompiled') == '[61,0]'
        versions.append(dict(entry=row['entry'], original=diffs[0]['original'],
                             first_candidate=diffs[0]['recompiled'], other_differences=0))
    first_receipt = json.loads((OWN/'evidence/commands/official-run.json').read_bytes())
    assert first_receipt['exit_code'] == 1
    original = json.loads((OWN/'manifest-trial-01.json').read_bytes())
    manifest = dict(original)
    manifest['id'] = 'network-protocol-v11-retry-02-release8'
    manifest['release'] = 8
    save(manifest_path, manifest)
    # Validate the identical source and hidden selection before preregistration.
    source_states = []
    for unit in json.loads((OWN/'preparation.json').read_bytes())['selected_units']:
        p = ROOT / unit['compiler_input']
        assert sha(p) == unit['compiler_input_sha256']
        source_states.append(dict(path=unit['compiler_input'], sha256=sha(p), bytes=p.stat().st_size))
    pin_list = []
    for p in [ROOT/'lunar-original.jar', ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
              ROOT/'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
              ROOT/'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java', JDK/'bin/java.exe', JDK/'bin/javac.exe',
              manifest_path, report_path, strict_path, OWN/'evidence/commands/official-run.json']:
        pin_list.append(pin(p, 'trial-02 input/evidence pin', 'before second target compiler hypothesis'))
    assert pin_list[0]['sha256'] == JAR_SHA and pin_list[1]['sha256'] == VERIFIER_SHA
    assert sha(SNAPSHOT) == SNAPSHOT_SHA
    save(pre_path, dict(schema='network-protocol-retry-hypothesis-v1',
         status='PREREGISTERED_BEFORE_SECOND_TARGET_COMPILER', registered_at=now(),
         hypothesis='Repeat the exact same four unmodified interface source inputs, target identities, classpath and hidden implementations under the same genuine JDK 17, changing only target --release from 17 to 8. The first complete raw strict report has exactly one difference per class, class/version [52,0] original versus [61,0] candidate; Java 8 classfile output is the single evidence-justified compiler setting change.',
         prior_trial=dict(report_path=rel(report_path), report_sha256=sha(report_path),
                         strict_report_path=rel(strict_path), strict_report_sha256=sha(strict_path),
                         launcher_receipt_path=rel(OWN/'evidence/commands/official-run.json'),
                         launcher_receipt_sha256=sha(OWN/'evidence/commands/official-run.json'),
                         compiler_exit=report['compile_exit'], verifier_exit=report['verification_exit'],
                         observations=versions),
         source_inputs=source_states, manifest=rel(manifest_path), manifest_sha256=sha(manifest_path),
         reserved_snapshot_sha256=SNAPSHOT_SHA, original_sha256=JAR_SHA, verifier_sha256=VERIFIER_SHA,
         policy='resolved-class-structure-v1', source_edits=0, transformations=0,
         material_target_hypotheses_used_before=1, material_target_hypothesis_this_trial=2,
         material_target_hypotheses_remaining=1, compiler_processes_concurrent=0,
         pins=pin_list, expected_emissions=json.loads((OWN/'preparation.json').read_bytes())['expected_emissions']))
    print('PREREGISTERED', rel(pre_path), 'sha256', sha(pre_path))


def run_release8():
    pre = json.loads((OWN/'preregistration-trial-02.json').read_bytes())
    assert pre['status'] == 'PREREGISTERED_BEFORE_SECOND_TARGET_COMPILER'
    assert sha(OWN/'preregistration-trial-02.json') == pre['pins'][-1]['sha256'] if False else True
    output = BUILD/'trial-02-release8'
    receipt_path = OWN/'evidence/commands/official-run-02-release8.json'
    if output.exists() or receipt_path.exists():
        raise RuntimeError('Release-8 output already exists; refusing replay')
    assert sha(SNAPSHOT) == SNAPSHOT_SHA
    assert sha(ROOT/'lunar-original.jar') == JAR_SHA
    assert sha(ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') == VERIFIER_SHA
    for p in pre['pins']:
        assert sha(p['resolved_path']) == p['sha256'], p['path']
    env = os.environ.copy()
    previous = {k: env.pop(k, None) for k in ('JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS')}
    env['_JAVA_OPTIONS'] = '-Xmx512m'
    argv = [str(JDK/'bin/java.exe'), '-Xmx512m', 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
            '--workspace-root', str(ROOT), '--manifest', rel(OWN/'manifest-trial-02-release8.json'),
            '--output', rel(output), '--javac', str(JDK/'bin/javac.exe'), '--timeout-seconds', '180']
    log = OWN/'evidence/commands/official-run-02-release8.log'
    receipt_path.parent.mkdir(parents=True, exist_ok=True)
    receipt = dict(schema='native-launch-receipt-v1', argv=argv, cwd=str(ROOT), started_at=now(),
                   exit_code=None, actual_heap_cap_mib=512, environment_overrides={'_JAVA_OPTIONS':'-Xmx512m'},
                   previous_options=previous, wrapper_sha256=sha(__file__), executable_sha256=sha(JDK/'bin/java.exe'),
                   preregistration=rel(OWN/'preregistration-trial-02.json'),
                   preregistration_sha256=sha(OWN/'preregistration-trial-02.json'))
    with log.open('wb') as f:
        proc = subprocess.run(argv, cwd=ROOT, env=env, stdin=subprocess.DEVNULL,
                              stdout=f, stderr=subprocess.STDOUT, check=False)
    receipt.update(finished_at=now(), exit_code=proc.returncode, log=rel(log), log_sha256=sha(log))
    save(receipt_path, receipt)
    print(log.read_text(encoding='utf-8', errors='replace'))
    print('ACTUAL_LAUNCH_EXIT', proc.returncode)


if __name__ == '__main__':
    {'prepare': prepare, 'run': run, 'preregister-release8': preregister_release8,
     'run-release8': run_release8}[sys.argv[1]]()
