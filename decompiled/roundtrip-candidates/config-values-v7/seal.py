"""Validate and seal the one completed config-values-v7 trial, without replay.

No target compiler, oracle, old experiment, fixture or target code is invoked.
New controls check only archive selection metadata and frozen evidence bytes.
"""
from pathlib import Path
import collections
import json
import re
import sys
import traceback
import zipfile
import run as r

ROOT, OWN, EV, BUILD = r.ROOT, r.OWN, r.EV, r.BUILD

def validate_names(names, selected):
    if len(names) != len(set(names)): raise ValueError('duplicate donor ZIP entry')
    if len(selected) != len(set(selected)): raise ValueError('duplicate selected owner')
    for e in selected:
        if e.startswith('com/moonsworth/'): raise ValueError('client owner forbidden in annotation view')
        if names.count(e) != 1: raise ValueError('missing exact base entry')
        if any(n.startswith('META-INF/versions/') and n.endswith('/' + e) for n in names):
            raise ValueError('ambiguous multi-release owner')

def controls_and_view_audit():
    spec = r.load(EV / 'dependency-view.json')
    receipts = []
    def expect_reject(name, names, selected, message):
        try: validate_names(names, selected)
        except ValueError as exc:
            assert str(exc) == message
            receipts.append({'control': name, 'result': 'REJECT', 'reason': str(exc),
                'scope': 'new post-compile seal validator; in-memory name-list perturbation only; no class bytes fabricated or executed'})
        else: raise AssertionError('Expected rejection: ' + name)
    for key, entries in r.DEP_ENTRIES.items():
        with zipfile.ZipFile(r.DONORS[key]) as z:
            validate_names(z.namelist(), entries)
            for entry in entries:
                row = next(x for x in spec['entries'] if x['entry'] == entry)
                assert r.digest(z.read(entry)) == row['sha256']
                assert r.pin(r.DONORS[key]) == row['donor']
    entry = r.DEP_ENTRIES['gson'][0]
    with zipfile.ZipFile(r.DONORS['gson']) as z: actual_names = z.namelist()
    expect_reject('duplicate-real-donor-name', actual_names + [entry], [entry], 'duplicate donor ZIP entry')
    expect_reject('duplicate-real-selected-owner', actual_names, [entry, entry], 'duplicate selected owner')
    expect_reject('missing-base-owner', [n for n in actual_names if n != entry], [entry], 'missing exact base entry')
    expect_reject('multi-release-owner-alternative', actual_names + ['META-INF/versions/17/' + entry], [entry], 'ambiguous multi-release owner')
    owner = r.OWNERS[0] + '.class'
    expect_reject('original-client-owner-as-annotation', [owner], [owner], 'client owner forbidden in annotation view')
    view = ROOT / spec['view']['path']
    assert r.pin(view) == spec['view']
    with zipfile.ZipFile(view) as z:
        assert sorted(z.namelist()) == spec['exactSelectedOwners']
        for row in spec['entries']: assert r.digest(z.read(row['entry'])) == row['sha256']
    r.dump(EV / 'dependency-rejection-controls.json', {'status': 'PASS', 'controls': receipts,
        'timing': 'After trial01; independent sealing validation, not a retroactive claim about the already saved extraction invocation.',
        'realViewUnchanged': r.pin(view), 'existingFixturesReplayed': False})

def late_pins():
    candidates = set()
    for glob in ['*.py', '*.json']:
        candidates.update((ROOT / 'decompiled/roundtrip-candidates/verified-source-bundle-v6').glob(glob))
    for name in ['assemble.py', 'finalize.py', 'scan.py', 'verify.py']:
        candidates.add(ROOT / 'decompiled/roundtrip-candidates/cycle-index-v6' / name)
    for name in ['enum-parity.md', 'apollo-public.md', 'apollo-public-v2.md', 'apollo-public-v3.md', 'apollo-public-v4.md']:
        candidates.add(ROOT / 'fabric-mod/docs/deobfuscation/roundtrip' / name)
    migration = ROOT / 'decompiled/render-complete/raw/com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    candidates.update(migration.rglob('*.java'))
    before = r.load(EV / 'protected-before.json')
    previous = {x['path'] for x in before['files']}
    late = [r.pin(p) for p in sorted(candidates) if p.is_file() and r.rel(p) not in previous]
    r.dump(EV / 'late-inspection-pins.json', {'time': r.now(),
        'timing': 'After target trial; orientation-only consumed files omitted from initial pins. These are explicitly late inspection pins, never pre-target protection evidence.',
        'files': late})
    return before, late

def source_bytecode_witnesses(selection):
    witnesses = []
    for i, row in enumerate(selection['sourceUnits']):
        log = EV / 'commands' / f'original-{i:02}-javap.stdout.log'
        lines = log.read_text(encoding='utf-8', errors='replace').splitlines()
        kinds = ['major version:', 'descriptor:', 'ACC_BRIDGE', 'ACC_SYNTHETIC', 'SerializedName(', 'javax.annotation.Nullable', 'lombok.Generated']
        relevant = [{'line': n + 1, 'text': line} for n, line in enumerate(lines)
                    if any(x in line for x in kinds)]
        assert not any(re.search(r'^\s*(RuntimeVisibleTypeAnnotations|RuntimeInvisibleTypeAnnotations|Record):', line) for line in lines)
        src = ROOT / row['source']['path']
        raw = ROOT / row['rawSource']['path']
        assert r.pin(src) == row['source'] and r.pin(raw) == row['rawSource']
        assert src.read_bytes() == raw.read_bytes()
        witnesses.append({'owner': row['owner'], 'source': r.pin(src), 'rawSource': r.pin(raw),
            'sourceRepairCount': 0, 'originalJavap': r.pin(log), 'selectedWitnessLines': relevant,
            'allOriginalClassBytesComparedByStrictOracle': True,
            'sourceIdentityLimit': 'Byte equality here concerns retained CFR source copies, not unavailable original author source.',
            'generatedBridgeCountInOriginalJavap': sum('ACC_BRIDGE' in line for line in lines)})
    manager = r.RAW / (r.STATS + 'CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java')
    lines = manager.read_text(encoding='utf-8').splitlines()
    r.dump(EV / 'source-bytecode-witnesses.json', {'sourceRepairs': [], 'witnesses': witnesses,
        'persistenceRelationship': {'source': r.pin(manager), 'selectedForCompilation': False,
            'lines': [{'line': n + 1, 'text': line} for n, line in enumerate(lines)
                      if any(x in line for x in ['statistics.json', 'daily_stats', 'fromJson(', 'toJsonTree(', 'CROHHOCHHCIRIICIRIRHCRROORCRII'])],
            'claim': 'These seven value/support units belong to the statistics.json serialized data closure; no statistics manager or file IO method is newly proved.'}})

def inspect_archives_and_sources():
    selection = r.load(EV / 'selection.json')
    scope = r.load(EV / 'trial01-scope.json')
    report_path = EV / 'trial01-strict-full.json'
    report = r.load(report_path)
    assert scope['compilerExit'] == 0 and scope['oracleExit'] == 0 and scope['exactCompleteOutputSet']
    assert report['selected'] == report['matched'] == 9
    assert report['mismatched'] == report['unresolved'] == report['original_missing'] == 0 and not report['errors']
    assert report['original_only_count'] == 17423
    assert len(report['original_only']) == 17423
    assert r.pin(report_path) == scope['strictReport']
    expected = sorted(x['originalEntry'] for x in selection['sourceUnits'])
    assert expected == scope['expectedEntries'] == scope['emittedEntries']
    assert expected == sorted(x['entry'] for x in report['results'])
    baseline = r.load(r.INDEX)
    old = {x['entry'] for x in baseline['classes']}
    holders = {x['entry'] for x in r.load(r.HOLDERS)['results']}
    assert len(old) == 330 and len(holders) == 92 and not (set(expected) & (old | holders))
    archives = []
    for path in sorted((EV / 'classes').glob('*.inventory.json')):
        metadata = r.load(path)
        archive = ROOT / metadata['archive']['path']
        assert r.pin(archive) == metadata['archive']
        with zipfile.ZipFile(archive) as z:
            assert sorted(z.namelist()) == [x['entry'] for x in metadata['classes']]
            for row in metadata['classes']: assert r.digest(z.read(row['entry'])) == row['sha256']
        archives.append({'inventory': r.pin(path), 'archive': r.pin(archive), 'classes': len(metadata['classes']), 'fullReadback': True})
    inv = r.load(EV / 'classes/trial01-raw-compiler.inventory.json')
    assert [x['entry'] for x in inv['classes']] == expected
    by_entry = {x['entry']: x for x in inv['classes']}
    proof = []
    with zipfile.ZipFile(r.ORIGINAL) as z:
        for source in selection['sourceUnits']:
            entry = source['originalEntry']
            result = next(x for x in report['results'] if x['entry'] == entry)
            emitted = by_entry[entry]
            assert result['status'] == 'MATCH' and result['differences'] == []
            assert r.digest(z.read(entry)) == source['originalSha256'] == result['original_sha256']
            assert emitted['sha256'] == result['recompiled_sha256']
            assert r.sha(BUILD / 'trial01/classes' / entry) == emitted['sha256']
            proof.append({'entry': entry, 'pipeline': 'ordinary', 'provenanceKind': 'new-manual-compiler-command-v7',
                'completeSourceUnit': True, 'source': source['source'], 'rawSource': source['rawSource'],
                'originalArchive': r.pin(r.ORIGINAL), 'originalClassSha256': source['originalSha256'],
                'spec': r.pin(OWN / 'spec-trial01.json'),
                'compilerCommand': r.pin(EV / 'commands/trial01-target-javac.json'),
                'compilerArchive': inv['archive'], 'compilerClassSha256': emitted['sha256'],
                'sourceToRaw': {'repairCount': 0, 'equalRetainedDecompiledSourceBytes': True},
                'classStages': [{'stage': 'raw-javac', 'sha256': emitted['sha256']},
                    {'stage': 'oracle-input-noop', 'sha256': emitted['sha256'], 'byteIdenticalToPrevious': True}],
                'adaptations': [], 'strictReport': r.pin(report_path), 'strictCommand': r.pin(EV / 'commands/trial01-strict.json'),
                'strictResult': result, 'runtimeOrSaveEquivalenceClaimed': False})
    r.dump(EV / 'accepted-entries.json', {'schema': 'config-values-v7-new-ordinary-identities-v1',
        'newOrdinary': 9, 'newAdaptedExcludingOrdinary': 0, 'newCompleteSourceUnits': 9,
        'newCompleteOrdinarySourceUnits': 9, 'individuallyPassingClassesFromFailedUnits': 0,
        'baseline': {'ordinary': 204, 'adaptedExcludingOrdinary': 126, 'union': 330},
        'isolatedBaselinePlusScope': {'ordinary': 213, 'adaptedExcludingOrdinary': 126, 'union': 339},
        'concurrentCycleSevenResultsIncluded': False,
        'toolchainBindings': {
            'compilerAndOracleJdk': [r.pin(r.JDK / x) for x in ['bin/java.exe', 'bin/javac.exe', 'bin/javap.exe', 'bin/server/jvm.dll', 'lib/modules', 'lib/ct.sym', 'release']],
            'unchangedOracleSource': r.pin(r.ORACLE),
            'oracleHelperCompilerCommand': r.pin(EV / 'commands/compile-oracle-helper.json'),
            'oracleHelperClassArchive': r.load(EV / 'classes/oracle-helper.inventory.json'),
            'targetCompilerHelperVersion': r.pin(EV / 'helper-snapshots/trial01-run.py'),
            'dependencyViewAndAllDonorClassBindings': r.load(EV / 'dependency-view.json')},
        'entries': proof})
    r.dump(EV / 'final-validation.json', {'status': 'PASS', 'at': r.now(), 'archives': archives,
        'originalExpectedEmittedStrictEntriesEqual': True, 'sourceUnits': 9, 'sourceRepairs': 0,
        'newCompilerHypotheses': 1, 'optionalFinalSubsetCompilations': 0,
        'failedTargetCompilerScopes': [], 'failedSelectedStrictScopes': [], 'allSelectedResultsRetained': True,
        'strictOriginalOnlyListRetainedInFull': True, 'allGeneratedBridgesRetained': True,
        'nestedAnonymousClassOutputs': 0, 'ordinary': 9, 'adapted': 0,
        'existingExperimentsReplayed': False, 'noTransformationOrFrameOrMetadataToolRun': True})
    source_bytecode_witnesses(selection)
    return proof

def protect_after(before, late):
    rows = []
    for timing, files in [('pre-substantive', before['files']), ('late-inspection-after-trial', late)]:
        for item in files:
            path = Path(item['path'])
            if not path.is_absolute(): path = ROOT / path
            after = r.pin(path)
            assert after == item, 'Protected input changed: ' + item['path']
            rows.append({'path': item['path'], 'beforeSha256': item['sha256'], 'afterSha256': after['sha256'],
                'bytes': after['bytes'], 'unchanged': True, 'pinTiming': timing})
    r.dump(OWN / 'protected-hashes.json', {'schema': 'config-values-v7-protected-hashes-v1',
        'initialTime': before['time'], 'afterTime': r.now(), 'initialTiming': before['timing'],
        'lateTiming': 'Late orientation pins taken after the target run; not retrospective pre-target protection claims.',
        'allUnchanged': True, 'initialCount': len(before['files']), 'lateCount': len(late), 'files': rows})
    return len(rows)

def docs(proof, protected_count):
    entries = '\n'.join('- `' + x['entry'] + '`' for x in proof)
    commands = '\n'.join('py -3 -B decompiled/roundtrip-candidates/config-values-v7/' + x for x in ['run.py setup', 'run.py trial01', 'seal.py'])
    text = f'''# Configuration and persistence values v7

Assignment 13 of exactly fifteen, seventh cycle, November 29, 2026.
**PASS: 9 new ordinary identities from 9 complete ordinary source units;
0 new adapted identities; 0 mismatches; 0 unresolved selected entries.**

Exactly one materially new target compiler hypothesis ran, using the actual
installed Eclipse Adoptium JDK 17.0.19.10 javac with `--release 17`, `-g:none`,
`-proc:none`, `-implicit:none`, UTF-8 and an empty sourcepath. The compiler exit
was 0 and it emitted exactly the complete expected nine-class set. The unchanged
strict verifier exit was 0: selected 9, matched 9, mismatched 0, unresolved 0,
original missing 0, errors 0. All 17,423 original-only names remain in the full
strict report; those entries were not proved. No optional final subset was needed.

## Exact newly accepted entries

{entries}

The top-level lifecycle contract defines `init`/`close`; the adjacent registry
stores lowercased pattern keys. The seven statistics value/support units comprise
the mergeable value contract, successes/failures ratio, floating accumulator,
integer maximum, integer counter, aggregate statistics object, and dated
statistics object. The retained manager-source witness links these types to
`statistics.json` / `daily_stats`. No statistics manager or file IO method is
newly proved. These are persistence data values, not per-feature HUD setting
owners, generic reactive framework owners, Apollo classes, or profile/session units.

## Source closure and evidence boundaries

All nine candidate source files are byte-identical copies of the retained raw CFR
decompilation. There are zero source repairs, namespace views, lambda renamings,
frame passes, metadata grafts, or other bytecode adaptations. Source-copy equality
does not establish identity to unavailable author source. The four javac-generated
generic bridges are retained inside their complete classes and strictly compared.
No source emits a nested or anonymous sibling. The original archive's owner-plus-
`$` closure, complete javac output inventory and complete selected strict results
agree. No old anonymous helper is promoted into a complete source-owner claim.

The compiler classpath contains only a seven-entry annotation view: unchanged
`SerializedName` from local Gson 2.11.0, `Generated` from local Lombok 1.18.30,
and `Nullable`, `Nonnull`, `TypeQualifier`, `TypeQualifierNickname`, `When` from
local JSR305 3.0.2. Neither original client code nor a whole donor JAR is on that
classpath. Duplicate ZIP entries, duplicate selections, selected multi-release
alternatives and unexpected client owners are rejected. Donor/archive/class SHA
pins and complete view readback are durable. Five new metadata-only rejection
controls validate the sealing auditor after compilation; they are not claimed
as pre-compilation tests or old fixture reruns. No dependency was downloaded.

These are manual-command ordinary results. No authentic coordinator record is
invented and no registered ordinary manifest is created. The complete full
`trial01` compiler spec, exact argv, observed stdout/stderr and exits are retained.
Every emitted target/helper class is preserved in ZIPs with checked readback;
the raw-javac-to-oracle-input byte-identical no-op chain is explicit for each
target entry. There are no failed target compiler or strict scopes in this new
block. Orientation tool/lookup failures are separately recorded and are not
reclassified as compiler trials.

The frozen `class-index-v6` baseline is 204 ordinary plus 126 adapted = 330.
Every new identity was checked against all 330 and the separate historical 92
metadata-restored holder results, with zero overlap. Baseline plus this scope
alone is **213 ordinary plus 126 adapted = 339**; concurrent seventh-cycle work
is excluded. The known live `Set` versus `LinkedHashSet` store frame is untouched.
Accepted managers, migrations, dispatcher and setting helpers are not recounted.
The four historical configuration plain-audit JSONL streams remain unavailable;
they were not reconstructed or relabeled verified. No original client classes
were loaded or executed; no save/runtime/JVM verification or whole-client
equivalence claim is made. Strict structural equality has the unchanged oracle's
documented ignored-debug and unsupported-metadata limitations.

## Actual entry-point invocations

```text
{commands}
```

All child-tool argv, exact output and exit receipts are in `evidence/commands/`.
`evidence/selection.json` preregisters the first hypothesis and exact full owner
set before target compilation; `spec-trial01.json` freezes its actual command.
`evidence/source-bytecode-witnesses.json` supplies original disassembly line
witnesses and the absence of source repairs. `evidence/accepted-entries.json`
binds each source/spec/toolchain/dependency/class stage to its strict result.
`evidence/trial01-strict-full.json` is the complete original selected report,
without dropped failures, hashes, differences, errors or original-only names.
`evidence/final-validation.json` records the independent post-run checks.

`protected-hashes.json` contains {protected_count} unchanged before/after pairs.
Core source, original, oracle, baseline, real dependency and installed JDK inputs
were pinned before materialization/compilation; orientation-only extra pins are
explicitly labeled late inspection after the trial. No timing is backdated.
`inventory.json` lists every durable owned artifact, including this matching
Fabric document and all ignored evidence/dependency archives, except itself.
Its SHA is returned outside the inventory to avoid a circular seal. Disposable
owned build outputs have all class bytes archived; they are not durable evidence.

All writes are confined to the new `config-values-v7` candidate subtree, matching
new Fabric document and uniquely prefixed ignored build directory. No shared or
historical input was edited. No Git command, delegation, client execution or
background process was used. The block is sealed; no background mutations remain.
'''
    r.put(OWN / 'RESULT.md', text)
    r.put(r.DOC, text)

def seal():
    r.dump(EV / 'sealing-start.json', {'time': r.now(), 'command': [sys.executable, '-B', r.rel(__file__)],
        'helper': r.pin(__file__), 'readOnlyWithRespectToCompletedTargetTrial': True})
    before, late = late_pins()
    controls_and_view_audit()
    proof = inspect_archives_and_sources()
    protected_count = protect_after(before, late)
    docs(proof, protected_count)
    commands = [r.pin(p) for p in sorted((EV / 'commands').glob('*.json')) if not p.name.endswith('.started.json')]
    r.dump(EV / 'command-inventory.json', {'commands': commands, 'completedChildCommands': len(commands),
        'targetCompilerInvocations': 1, 'helperCompilerInvocations': 1, 'targetStrictOracleInvocations': 1,
        'targetJavapInvocations': 9, 'versionQueries': 2, 'historicalCallsReplayed': 0,
        'optionalFinalSubsetInvocations': 0, 'targetCodeExecutionInvocations': 0})
    r.dump(EV / 'sealing-complete.json', {'time': r.now(), 'status': 'SEALED', 'ordinary': 9, 'adapted': 0,
        'completeSourceUnits': 9, 'noBackgroundProcessesOrMutations': True, 'failedTargetScopes': [],
        'writesAfterTerminalInventory': 'None; this process only reads back inventory hashes and prints its terminal digest afterward.'})
    artifacts = sorted([p for p in OWN.rglob('*') if p.is_file()] + [r.DOC])
    assert not any(p.suffix == '.class' for p in artifacts), 'Loose durable class bytes forbidden'
    inventory = OWN / 'inventory.json'
    assert inventory not in artifacts
    rows = [r.pin(p) for p in artifacts]
    r.dump(inventory, {'schema': 'config-values-v7-terminal-inventory-v1', 'sealedAt': r.now(),
        'artifactCount': len(rows), 'excludedOnly': [r.rel(inventory)], 'files': rows})
    saved = r.load(inventory)
    for row in saved['files']: assert r.pin(ROOT / row['path']) == row
    actual = {r.rel(p) for p in OWN.rglob('*') if p.is_file()} | {r.rel(r.DOC)}
    assert actual == {x['path'] for x in rows} | {r.rel(inventory)}
    print(json.dumps({'status': 'SEALED', 'newOrdinary': 9, 'newAdapted': 0, 'newCompleteSourceUnits': 9,
        'terminalInventory': r.pin(inventory), 'durableArtifactsExcludingInventory': len(rows),
        'protectedUnchangedPairs': protected_count, 'noBackgroundMutationsRemain': True}), flush=True)

if __name__ == '__main__':
    try: seal()
    except BaseException:
        failure = EV / 'sealing-failure-001.json'
        if not failure.exists() and not (OWN / 'inventory.json').exists():
            r.dump(failure, {'time': r.now(), 'traceback': traceback.format_exc(), 'helper': r.pin(__file__)})
        raise
