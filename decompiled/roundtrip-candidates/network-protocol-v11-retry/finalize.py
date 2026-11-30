"""Validate and seal this retry; inventory.json is the final durable write."""
from __future__ import annotations

import datetime as dt
import gzip
import hashlib
import json
from pathlib import Path
import re
import shutil
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
BUILD = ROOT / 'fabric-mod/build/network-protocol-v11-retry'
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/NETWORK-PROTOCOL-V11-RETRY.md'
SNAPSHOT = ROOT / 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'
SNAPSHOT_SHA = '546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc'
JAR_SHA = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
VERIFIER_SHA = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'
ALIASES = ['RefreshEmotesPushOrBuilder', 'StopEmoteRequestOrBuilder',
           'StopEmoteResponseOrBuilder', 'UpdateEquippedEmotesResponseOrBuilder']


def now() -> str:
    return dt.datetime.now(dt.timezone.utc).isoformat()


def sha_bytes(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def sha_file(path: Path) -> str:
    h = hashlib.sha256()
    with path.open('rb') as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b''):
            h.update(block)
    return h.hexdigest()


def rel(path: Path) -> str:
    return path.resolve().relative_to(ROOT).as_posix()


def save(path: Path, value: object) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + '\n', encoding='utf-8')


def copy_exact(source: Path, destination: Path) -> dict:
    destination.parent.mkdir(parents=True, exist_ok=True)
    data = source.read_bytes()
    if destination.exists():
        if destination.read_bytes() != data:
            raise RuntimeError('Refusing to overwrite differing durable evidence: ' + str(destination))
    else:
        destination.write_bytes(data)
    return dict(source=rel(source), durable=rel(destination), bytes=len(data), sha256=sha_bytes(data))


def class_tree(root: Path) -> list[Path]:
    return sorted(p for p in root.rglob('*.class') if p.is_file())


def archive_classes(trial: str, out: Path) -> dict:
    source_root = BUILD / trial
    classes = class_tree(source_root)
    if not classes:
        raise RuntimeError('No emitted classes in ' + trial)
    emitted = []
    out.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(out, 'w', compression=zipfile.ZIP_STORED) as zf:
        for path in classes:
            entry = source_root.relative_to(BUILD).as_posix() + '/' + path.relative_to(source_root).as_posix()
            data = path.read_bytes()
            info = zipfile.ZipInfo(entry, date_time=(1980, 1, 1, 0, 0, 0))
            info.compress_type = zipfile.ZIP_STORED
            zf.writestr(info, data)
            emitted.append(dict(entry=entry, bytes=len(data), sha256=sha_bytes(data)))
    with zipfile.ZipFile(out, 'r') as zf:
        names = zf.namelist()
        if len(names) != len(set(names)) or len(names) != len(emitted):
            raise RuntimeError('Archive member verification failed: ' + trial)
        for item in emitted:
            if sha_bytes(zf.read(item['entry'])) != item['sha256']:
                raise RuntimeError('Archive readback mismatch: ' + item['entry'])
    return dict(path=rel(out), sha256=sha_file(out), bytes=out.stat().st_size,
                entries=emitted, target_entries=[x for x in emitted if '/classes/' in x['entry']])


def main() -> None:
    if (OWN / 'inventory.json').exists():
        raise RuntimeError('Already sealed; refusing to rewrite terminal inventory')
    prep = json.loads((OWN / 'preparation.json').read_bytes())
    second_pre = json.loads((OWN / 'preregistration-trial-02.json').read_bytes())
    snapshot = json.loads(SNAPSHOT.read_bytes())
    if sha_file(SNAPSHOT) != SNAPSHOT_SHA:
        raise RuntimeError('Authoritative owner-reservation snapshot changed')
    if sha_file(ROOT / 'lunar-original.jar') != JAR_SHA:
        raise RuntimeError('Original archive hash mismatch')
    if sha_file(ROOT / 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') != VERIFIER_SHA:
        raise RuntimeError('Verifier hash mismatch')
    if (len(snapshot['admitted_entries']), len(snapshot['unadmitted_v10_proposal_entries']),
            len(snapshot['reserved_source_owner_roots'])) != (622, 43, 517):
        raise RuntimeError('Reservation snapshot counts changed')

    outcomes = []
    all_emissions = []
    copied_build_files = []
    class_archives = []
    strict_records = []
    for trial, expected_status in [('trial-01', 'VERIFICATION_FAILED'),
                                   ('trial-02-release8', 'STRUCTURAL_MATCH')]:
        folder = BUILD / trial
        report_path = folder / 'report.json'
        strict_path = folder / 'class-equivalence.json'
        report = json.loads(report_path.read_bytes())
        strict = json.loads(strict_path.read_bytes())
        expected_entries = sorted(u['owner'] + '.class' for u in prep['selected_units'])
        generated = sorted(report['generated_class_entries'])
        if generated != expected_entries:
            raise RuntimeError(f'{trial}: emitted closure differs: {generated}')
        if (report['original_jar_sha256'] != JAR_SHA or report['status'] != expected_status or
                strict['policy'] != 'resolved-class-structure-v1' or
                strict['original_jar_sha256'] != JAR_SHA or strict['selected'] != 4 or
                strict['unresolved'] != 0 or strict['original_missing'] != 0 or strict['errors']):
            raise RuntimeError('Unexpected strict status/identity: ' + trial)
        rows = strict['results']
        if len(rows) != 4 or {x['entry'] for x in rows} != set(expected_entries):
            raise RuntimeError('Strict report selected identities do not equal the complete source closure')
        if trial == 'trial-01':
            if (report['compile_exit'], report['verification_exit'], strict['matched'],
                    strict['mismatched'], strict['selected_scope_matches']) != (0, 1, 0, 4, False):
                raise RuntimeError('First compiler hypothesis failure changed')
            for row in rows:
                differences = row.get('differences', [])
                if (row['status'] != 'MISMATCH' or len(differences) != 1 or
                        differences[0].get('fact') != 'class/version' or
                        differences[0].get('original') != '[52,0]' or
                        differences[0].get('recompiled') != '[61,0]'):
                    raise RuntimeError('Unexpected first-hypothesis discrepancy')
        else:
            if (report['release'], report['compile_exit'], report['verification_exit'],
                    strict['matched'], strict['mismatched'], strict['selected_scope_matches']) != (8, 0, 0, 4, 0, True):
                raise RuntimeError('Passing strict report changed')
            if any(x['status'] != 'MATCH' or x.get('differences') for x in rows):
                raise RuntimeError('A selected class did not match exactly')
        if strict['selected'] != strict['matched'] + strict['mismatched']:
            raise RuntimeError('Strict result counts do not reconcile')

        class_archive = OWN / 'evidence/archives' / (trial + '-class-outputs.zip')
        archive = archive_classes(trial, class_archive)
        class_archives.append(archive)
        target_map = {x['entry'].split('/classes/', 1)[-1]: x for x in archive['target_entries']}
        if set(target_map) != set(expected_entries):
            raise RuntimeError('Class archive target entries differ from report emission')
        for row in rows:
            local_path = folder / 'classes' / Path(row['entry'])
            emitted_hash = sha_file(local_path)
            if emitted_hash != row['recompiled_sha256'] or emitted_hash != target_map[row['entry']]['sha256']:
                raise RuntimeError('Candidate class archive hash disagrees with strict report: ' + row['entry'])
            row_copy = dict(entry=row['entry'], status=row['status'],
                            original_sha256=row.get('original_sha256'),
                            candidate_sha256=row.get('recompiled_sha256'),
                            differences=row.get('differences', []))
            all_emissions.append(row_copy)

        durable_trial = OWN / 'evidence/official-output' / trial
        for path in sorted(p for p in folder.rglob('*') if p.is_file() and p.suffix != '.class'):
            relpath = path.relative_to(folder)
            copied = copy_exact(path, durable_trial / relpath)
            copied_build_files.append(dict(**copied, ephemeral_classification='runner text/binary output copied byte-for-byte'))
        # Lossless full reports preserve the exact 17,428-entry original-only arrays.
        for path, name in [(report_path, 'report.json'), (strict_path, 'class-equivalence.json')]:
            raw = path.read_bytes()
            gz = gzip.compress(raw, compresslevel=9, mtime=0)
            dest = OWN / 'evidence/full-reports' / trial / (name + '.gz')
            dest.parent.mkdir(parents=True, exist_ok=True)
            dest.write_bytes(gz)
            if gzip.decompress(dest.read_bytes()) != raw:
                raise RuntimeError('Lossless report compression readback failed')
            strict_records.append(dict(trial=trial, source=rel(path), compressed=rel(dest),
                                       compressed_sha256=sha_file(dest), compressed_bytes=dest.stat().st_size,
                                       expanded_sha256=sha_bytes(raw), expanded_bytes=len(raw)))
        outcomes.append(dict(trial=trial, batch=report['batch'], release=report['release'],
                             status=report['status'], compile_exit=report['compile_exit'],
                             verifier_exit=report['verification_exit'], selected=strict['selected'],
                             matched=strict['matched'], mismatched=strict['mismatched'],
                             unresolved=strict['unresolved'], original_missing=strict['original_missing'],
                             strict_scope_match=strict['selected_scope_matches'],
                             class_archive=archive['path'], class_archive_sha256=archive['sha256']))

    first = outcomes[0]
    passed = outcomes[1]
    if passed['matched'] != 4 or len(prep['selected_units']) != 4:
        raise RuntimeError('No complete passing result')
    if any(x['pipeline'] if 'pipeline' in x else False for x in []):
        raise RuntimeError('unreachable')

    acceptance = []
    source_units = []
    for unit in prep['selected_units']:
        original_entry = unit['original_closure'][0]
        result = next(x for x in all_emissions if x['entry'] == original_entry and x['status'] == 'MATCH')
        acceptance.append(dict(entry=original_entry, classification='ordinary',
                               source_owner=unit['owner'], source_alias=unit['alias'],
                               original_sha256=unit['original_class_sha256'],
                               candidate_sha256=result['candidate_sha256'],
                               raw_javac_match=True, adapter_stages=[], complete_source_unit=True))
        source_units.append(dict(owner=unit['owner'], alias=unit['alias'], source=unit['source'],
                                 source_sha256=unit['source_sha256'], compiler_input=unit['compiler_input'],
                                 compiler_input_sha256=unit['compiler_input_sha256'],
                                 source_equals_compiler_input=unit['source_equals_compiler_input'],
                                 original_closure=unit['original_closure'], emitted_closure=[original_entry],
                                 original_closure_complete=True, emitted_closure_complete=True,
                                 classification='ordinary'))

    # Retain the independently generated complete genuine protobuf declaration inventory.
    donor_path = OWN/'evidence/protobuf-supplier-members.json'
    donor = json.loads(donor_path.read_bytes())
    if donor['container_sha256'] != JAR_SHA or not donor['members']:
        raise RuntimeError('Genuine supplier inventory missing or mispinned')

    final_evidence = dict(schema='network-protocol-retry-evidence-v1', created_at=now(),
                          reservation_snapshot_sha256=SNAPSHOT_SHA, original_jar_sha256=JAR_SHA,
                          verifier_sha256=VERIFIER_SHA, policy='resolved-class-structure-v1',
                          target_source_classes_executed=False, original_classes_executed=False,
                          external_network_access=False, outcomes=outcomes, accepted=acceptance,
                          source_units=source_units, strict_reports=strict_records,
                          class_archives=class_archives, copied_build_outputs=copied_build_files,
                          protobuf_supplier_inventory=rel(donor_path),
                          qualification='Structural equality of exact selected class output only; does not establish source-text identity, JVM verification, runtime linking/behavior, a full-client build, or whole-client readiness.',
                          old_tree_note='The prior decompiled/roundtrip-candidates/network-protocol-v11 tree was not read or modified during this retry.')
    save(OWN/'evidence/retry-measurements.json', final_evidence)
    save(OWN/'accepted-classes.json', dict(schema='independent-roundtrip-accepted-classes-v1',
         scope='network-protocol-v11-retry', baseline=dict(admitted=622, reserved_proposal=43),
         original_jar_sha256=JAR_SHA, verifier_source_sha256=VERIFIER_SHA,
         policy='resolved-class-structure-v1', new_ordinary=len(acceptance), new_adapted=0,
         new_union=len(acceptance), complete_source_units=len(source_units),
         classes=acceptance, source_units=source_units,
         strict_report='evidence/full-reports/trial-02-release8/class-equivalence.json.gz',
         qualification='Retry worker evidence only; coordinator review/admission remains pending.'))
    save(OWN/'result.json', dict(schema='network-protocol-retry-result-v1', status='PASS_COMPLETE_SELECTED_SCOPE',
         assignment='network-protocol-v11', output_scope='decompiled/roundtrip-candidates/network-protocol-v11-retry',
         reservation_snapshot_sha256=SNAPSHOT_SHA, baseline_admitted=622, excluded_unadmitted_v10_proposals=43,
         excluded_owner_roots=517, additions=dict(ordinary=4, adapted=0, union=4, complete_source_units=4),
         compiler_hypotheses_used=2, first_trial_exit=1, first_trial_mismatches=4,
         final_trial='trial-02-release8', final_compile_exit=0, final_verifier_exit=0,
         final_selected=4, final_matched=4, final_mismatched=0, final_unresolved=0,
         final_original_missing=0, final_errors=[], final_archive=class_archives[1]['path'],
         final_archive_sha256=class_archives[1]['sha256'], policy='resolved-class-structure-v1',
         whole_client_readiness='UNKNOWN', runtime_tested=False, source_text_identity_proven=False,
         coordinator_admission='PENDING'))

    result_text = f'''# Network protocol v11 retry — same-session continuation

**PASS for the complete selected scope:** four new ordinary singleton protocol-interface source units, four exact original classes, zero adapted classes, zero partial units. The worker ran the existing assignment in `decompiled/roundtrip-candidates/network-protocol-v11-retry/`; the earlier `network-protocol-v11/` tree was left untouched.

## Reservations and pins

- Verified `cycle-v11-coordination/reserved-inputs.json`: SHA-256 `{SNAPSHOT_SHA}`.
- The reservation snapshot accounts for **622 admitted entries, 43 unadmitted v10 proposal entries, and 517 reserved source-owner roots**. A selected owner is rejected if it equals or is nested under any reserved root. All four source owner closures have zero overlap with admitted entries, proposal entries, and roots.
- Original JAR SHA-256: `{JAR_SHA}`. Unchanged verifier source SHA-256: `{VERIFIER_SHA}`. Policy: `resolved-class-structure-v1`.
- The selected sources are four singleton interfaces from `com/lunarclient/websocket/emote/v1`; source snapshots equal actual compiler inputs byte-for-byte. The compiler classpath is only `lunar-original.jar`; the exact selected implementations are hidden from lookup. Genuine protobuf class members from that JAR are inventoried separately as declaration suppliers.

## Compiler and verifier trials

1. **Trial 01, release 17:** target compilation exit 0; strict verifier exit 1; 0/4 matches. All four discrepancies were exactly `class/version` (`[52,0]` original vs `[61,0]` compiled), with no other differences, unresolved classes, missing originals, or errors. This complete failed result is retained.
2. **Trial 02, release 8:** same four source files, same JDK 17.0.19+10, same classpath and hidden selected implementations; only `--release` changed to `8`, based on the measured version-only mismatches. Target compilation exit 0; unchanged strict verifier exit 0; selected 4, matched 4, mismatched 0, unresolved 0, missing 0, errors empty. The complete outer-class emissions equal the four original owner closures.

No source patches, classfile rewriting, adapters, pruning, or transformations were used. Actual argv, logs, class outputs, compiler arguments, full strict reports and hashes are in `evidence/`. Full reports are also losslessly gzip-preserved with expanded/compressed digest and length readback. `protected-hashes.json` records pre-run and post-run input identities and timing qualifications. The terminal `inventory.json` covers durable owned files and the unique ignored build scratch tree; class output archives preserve emitted target and runner infrastructure class files.

## Accepted complete units

The ordinary entries and complete unit/source/compiler-input mapping are machine-readable in `accepted-classes.json` and `result.json`. Each selected source emits exactly its one original class; there are no nested or anonymous siblings in the original owner closure.

## Limits

These are static structural matches only. Original source text/comments, JVM verification, runtime linking/behavior, network behavior, a full-client build, and whole-client readiness are not established. The result is a worker handoff and remains pending coordinator review/admission. No client/original target classes were loaded or executed, no peer output was inspected, no shared tools were changed, and no Git or download operation was used.
'''
    if DOC.exists():
        raise RuntimeError('Matching documentation path already exists; refusing overwrite')
    DOC.parent.mkdir(parents=True, exist_ok=True)
    DOC.write_text(result_text, encoding='utf-8')
    # Hash every explicitly protected pre-run input again and preserve the exact
    # observation category; changed/missing inputs fail the final seal.
    protections = []
    changed = []
    for before in prep['protected_before']:
        path = Path(before['resolved_path'])
        after_sha = sha_file(path) if path.is_file() else None
        after_bytes = path.stat().st_size if path.is_file() else None
        unchanged = after_sha == before['sha256'] and after_bytes == before['bytes']
        if not unchanged:
            changed.append(before['path'])
        protections.append(dict(path=before['path'], resolved_path=before['resolved_path'],
                                role=before['role'], timing_category=before['timing'],
                                before_sha256=before['sha256'], before_bytes=before['bytes'],
                                before_observed_at=before['observed_at'], after_sha256=after_sha,
                                after_bytes=after_bytes, after_observed_at=now(), unchanged=unchanged))
    if changed:
        raise RuntimeError('Protected inputs changed during retry: ' + ', '.join(changed))
    save(OWN/'protected-hashes.json', dict(schema='network-protocol-retry-protected-hashes-v1',
         snapshot_sha256=SNAPSHOT_SHA, original_jar_sha256=JAR_SHA, verifier_source_sha256=VERIFIER_SHA,
         observations=len(protections), unique_resolved_paths=len({x['resolved_path'].casefold() for x in protections}),
         changed_paths=[], timing_note='Current pre/post equality is recorded per resolved path; late/after-first-read pins are not retroactive execution-time proofs.',
         pairs=protections))

    # Terminal inventory: enumerate every durable owned file and each exact ignored
    # build output; no writes occur after inventory.json is persisted.
    durable = []
    for path in sorted(p for p in OWN.rglob('*') if p.is_file() and p.name != 'inventory.json'):
        durable.append(dict(path=rel(path), bytes=path.stat().st_size, sha256=sha_file(path), kind='durable-owned'))
    durable.append(dict(path=rel(DOC), bytes=DOC.stat().st_size, sha256=sha_file(DOC), kind='matching-document'))
    scratch = []
    if BUILD.exists():
        for path in sorted(p for p in BUILD.rglob('*') if p.is_file()):
            scratch.append(dict(path=rel(path), bytes=path.stat().st_size, sha256=sha_file(path),
                                kind='ignored-build-scratch',
                                durable_mapping='evidence/official-output or evidence/archives; see evidence/retry-measurements.json'))
    inventory = dict(schema='network-protocol-retry-terminal-inventory-v1', created_at=now(),
                     owned_root=rel(OWN), matching_document=rel(DOC), durable_files=durable,
                     ignored_build_files=scratch, terminal_write='inventory.json',
                     excluded_only=['inventory.json itself'])
    save(OWN/'inventory.json', inventory)
    print(json.dumps(dict(status='SEALED', scope=rel(OWN), result=rel(OWN/'result.json'),
                          ordinary=4, adapted=0, complete_units=4,
                          inventory_sha256=sha_file(OWN/'inventory.json'),
                          inventory_entries=len(durable)+len(scratch)), indent=2))


if __name__ == '__main__':
    main()
