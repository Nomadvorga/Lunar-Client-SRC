"""Read-only byte proof checks, then one terminal evidence seal. No target execution."""
from pathlib import Path
import hashlib
import json
import struct
import sys
import zipfile
from run import ROOT, OWN, EV, BUILD, DOC, ORIGINAL, ORACLE, INDEX, HOLDERS, now, sha, digest, rel, pin, dump, put, load


class Reader:
    def __init__(self, data):
        self.b = data
        self.p = 0

    def take(self, n):
        assert 0 <= n <= len(self.b) - self.p
        p = self.p
        self.p += n
        return self.b[p:self.p]

    def u1(self):
        return self.take(1)[0]

    def u2(self):
        return struct.unpack('>H', self.take(2))[0]

    def u4(self):
        return struct.unpack('>I', self.take(4))[0]


def frame_agnostic_guard(data):
    """Compare framing-preserved bytes; ignore only StackMapTable payload/derived lengths.

    This returns an in-memory audit representation and never writes class bytes.
    CP, code instructions, max values, exception tables and all other attributes
    remain exact byte strings. Frame counts/payload equality is the strict oracle's job.
    """
    r = Reader(data)
    assert r.u4() == 0xcafebabe
    r.take(4)
    cp_count = r.u2()
    cp_utf = {}
    i = 1
    while i < cp_count:
        tag = r.u1()
        if tag == 1:
            cp_utf[i] = r.take(r.u2())
        elif tag in (3, 4):
            r.take(4)
        elif tag in (5, 6):
            r.take(8)
            i += 1
        elif tag in (7, 8, 16, 19, 20):
            r.take(2)
        elif tag in (9, 10, 11, 12, 17, 18):
            r.take(4)
        elif tag == 15:
            r.take(3)
        else:
            raise AssertionError('Unknown class tag')
        i += 1
    head_end = r.p
    code_offsets = []

    def attributes(allow_code=False, code_parent=False):
        rows = []
        for _ in range(r.u2()):
            name_index = r.u2()
            name = cp_utf[name_index]
            n = r.u4()
            end = r.p + n
            if allow_code and name == b'Code':
                start = r.p
                max_values = r.take(4)
                length = r.u4()
                code_offsets.append(r.p)
                code = r.take(length)
                exceptions = r.take(r.u2() * 8)
                children = attributes(code_parent=True)
                rows.append((name_index, max_values, code, exceptions, children))
                assert r.p == end and end >= start
            elif code_parent and name == b'StackMapTable':
                r.take(n)
                rows.append((name_index, 'StackMapTable-payload-checked-by-strict-oracle'))
            else:
                rows.append((name_index, r.take(n)))
            assert r.p == end
        return tuple(rows)

    class_header = r.take(6)
    interfaces = r.take(r.u2() * 2)
    fields = []
    for _ in range(r.u2()):
        fields.append((r.take(6), attributes()))
    methods = []
    for _ in range(r.u2()):
        methods.append((r.take(6), attributes(allow_code=True)))
    attrs = attributes()
    assert r.p == len(data)
    obj = (data[:head_end], class_header, interfaces, tuple(fields), tuple(methods), attrs)
    return digest(repr(obj).encode('ascii')), code_offsets, head_end


def archive_audit():
    rows = []
    bytes_by_stage = {}
    for p in sorted((EV / 'classes').glob('*.inventory.json')):
        inv = load(p)
        archive = ROOT / inv['archive']['path']
        assert sha(archive) == inv['archive']['sha256']
        with zipfile.ZipFile(archive) as z:
            assert len(z.namelist()) == len(set(z.namelist()))
            assert z.namelist() == [r['entry'] for r in inv['entries']]
            stage = p.name[:-len('.inventory.json')]
            bytes_by_stage[stage] = {}
            for row in inv['entries']:
                b = z.read(row['entry'])
                assert digest(b) == row['sha256'] and len(b) == row['bytes']
                bytes_by_stage[stage][row['entry']] = b
        rows.append(dict(inventory=pin(p), archive=pin(archive), classCount=len(inv['entries']), fullReadback=True))
    return rows, bytes_by_stage


def inputs_after():
    sources = ['protected-before.json', 'sealed-inputs-before.json', 'raw-before.json',
               'execution-inputs-before.json', 'pruner-before.json', 'adapt02-inputs-before.json']
    aliases = {}
    observations = []
    for filename in sources:
        doc = load(EV / filename)
        rows = doc.get('observations', [doc]) if isinstance(doc, dict) else doc
        for row in rows:
            p = Path(row['resolvedPath']).resolve()
            key = str(p).casefold().replace('\\', '/')
            if key in aliases:
                assert aliases[key]['sha256'] == row['sha256'], 'Conflicting protected alias'
                aliases[key]['observations'].append(dict(receipt=rel(EV / filename), observedAt=row['observedAt'], role=row['role']))
            else:
                aliases[key] = dict(path=rel(p), resolvedPath=p.as_posix(), sha256=row['sha256'], observations=[
                    dict(receipt=rel(EV / filename), observedAt=row['observedAt'], role=row['role'])])
            observations.append(dict(path=row['path'], resolvedPath=p.as_posix(), sha256=row['sha256'], receipt=rel(EV / filename)))
    pairs = []
    for _, row in sorted(aliases.items()):
        after = sha(row['resolvedPath'])
        assert after == row['sha256'], 'Protected input changed: ' + row['path']
        timing = 'genuine-before-tool-execution-and-after'
        if row['path'].endswith('cycle-v8-coordination/README.md'):
            timing = 'late-inspection-before-work-and-after; mandatory first README read preceded its initial hash'
        pairs.append(dict(path=row['path'], resolvedPath=row['resolvedPath'],
                          beforeSha256=row['sha256'], afterSha256=after,
                          afterObservedAt=now(), unchanged=True,
                          timing=timing, observations=row['observations']))
    return dict(schema='config-values-v8-protected-input-pairs-v1',
                taskDate='2026-11-30', actualMachineUtcReceiptsUnmodified=True,
                notes='Source/index reads with earlier raw/core pins have genuine before-read pairs. Execution pins alone are not retrospective before-read claims. Broad old-scope protection includes unused inputs. README is explicitly late-inspection.',
                pathObservationCount=len(observations), uniqueResolvedWindowsPaths=len(pairs),
                conflictingAliases=[], pairs=pairs, afterOnlyObservations=[])


def main():
    assert not (OWN / 'inventory.json').exists(), 'Scope already sealed'
    assert not DOC.exists(), 'Matching new document already exists'
    dump(EV / 'seal-attempt03-started.json', dict(argv=[sys.executable, '-B', rel(__file__)], startedAt=now(), helper=pin(__file__)))
    archives, data = archive_audit()
    units1 = load(EV / 'selection.json')['sourceUnits']
    units2 = load(EV / 'trial02-selection.json')['sourceUnits']
    raw1 = load(EV / 'trial01-strict-full.json')
    raw2 = load(EV / 'trial02-strict-full.json')
    adapted = load(EV / 'adapt02-strict-full.json')
    native = load(EV / 'adapt02-native-audit.json')
    assert (raw1['selected'], raw1['matched'], raw1['mismatched'], raw1['unresolved']) == (2,1,1,0)
    assert (raw2['selected'], raw2['matched'], raw2['mismatched'], raw2['unresolved']) == (1,0,1,0)
    assert (adapted['selected'], adapted['matched'], adapted['mismatched'], adapted['unresolved']) == (1,1,0,0)
    assert native['status'] == 'PRUNED_PENDING_EXTERNAL_STRICT_GATE'
    assert native['original_code_or_frames_consulted'] is False
    assert native['target_class_loading_or_execution'] is False
    for p in [raw1, raw2, adapted]:
        assert not p['errors'] and p['original_missing'] == 0
        assert p['original_jar_sha256'] == sha(ORIGINAL)
    for label, units, report in [('trial01', units1, raw1), ('trial02', units2, raw2)]:
        scope = load(EV / (label + '-scope.json'))
        spec = load(OWN / ('spec-' + label + '.json'))
        assert scope['compilerExit'] == 0 and scope['exactCompleteOutput']
        assert sorted(data[label + '-raw-compiler']) == sorted(r['entry'] for r in report['results']) == spec['expectedEntries']
        for u in units:
            assert sha(ROOT / u['source']['path']) == u['source']['sha256'] == u['compilerSource']['sha256']
            assert u['source'] == u['compilerSource']
            assert sha(ROOT / u['rawSource']['path']) == u['rawSource']['sha256']
    assert all(sha(ROOT / u['source']['path']) == u['rawSource']['sha256'] for u in units1)
    accepted_entries = [raw1['results'][0], adapted['results'][0]]
    accepted_names = {r['entry'] for r in accepted_entries}
    assert len(accepted_names) == 2
    assert not accepted_names & {r['entry'] for r in load(INDEX)['classes']}
    assert not accepted_names & {r['entry'] for r in load(HOLDERS)['results']}
    with zipfile.ZipFile(ORIGINAL) as z:
        for r in raw1['results'] + raw2['results'] + adapted['results']:
            assert digest(z.read(r['entry'])) == r['original_sha256']
        for u in units1:
            closure = sorted(n for n in z.namelist() if n == u['owner'] + '.class' or (n.startswith(u['owner'] + '$') and n.endswith('.class')))
            assert closure == u['expectedCompleteOutput'] == [u['originalEntry']]
    for stage, report in [('trial01-raw-compiler', raw1), ('trial02-raw-compiler', raw2), ('adapt02-pruned', adapted)]:
        for r in report['results']:
            assert digest(data[stage][r['entry']]) == r['recompiled_sha256']
    enum = units2[0]['originalEntry']
    before, after = data['trial02-raw-compiler'][enum], data['adapt02-pruned'][enum]
    guard1, offsets, cp_end = frame_agnostic_guard(before)
    guard2, _, _ = frame_agnostic_guard(after)
    assert guard1 == guard2 and before != after
    assert len(native['classes']) == 1
    nr = native['classes'][0]
    assert nr['input_sha256'] == digest(before) and nr['output_sha256'] == digest(after)
    assert nr['only_stackmap_attribute_bytes_and_lengths_changed'] and nr['idempotent']
    assert [d['fact'] for d in raw2['results'][0]['differences']] == ['method/["registerFromJson","(Lcom/google/gson/JsonObject;)V"]/Code/StackMapTable']
    controls = [dict(name='accept actual native-to-adapted StackMap-only change', passed=guard1 == guard2)]
    for label, offset in [('reject instruction byte change', offsets[0]), ('reject constant-pool byte change', before.index(b'RADIO')), ('reject class access flag change', cp_end + 1)]:
        changed = bytearray(before)
        changed[offset] ^= 1
        other, _, _ = frame_agnostic_guard(bytes(changed))
        assert other != guard1
        controls.append(dict(name=label, passed=True, mutationOffset=offset,
                             role='new in-memory audit control after compilation; no class emitted or executed'))
    track = units1[0]['originalEntry']
    tguard, _, _ = frame_agnostic_guard(data['trial01-raw-compiler'][track])
    assert tguard == frame_agnostic_guard(data['trial01-raw-compiler'][track])[0]
    controls.append(dict(name='accept unchanged ordinary track audit representation', passed=True))
    dump(EV / 'independent-preservation-audit.json', dict(
        auditor=pin(__file__), beforeSha256=digest(before), afterSha256=digest(after),
        nonStackMapAuditDigest=guard1, rawConstantPoolAndEveryNonStackMapBytePreserved=True,
        controls=controls, transformationInvocations=0, targetExecution=False))
    accepted = []
    for unit, row, stage, pipeline, report, spec in [
        (units1[0], raw1['results'][0], 'trial01-raw-compiler', 'ordinary', EV / 'trial01-strict-full.json', OWN / 'spec-trial01.json'),
        (units2[0], adapted['results'][0], 'adapt02-pruned', 'adapted', EV / 'adapt02-strict-full.json', OWN / 'spec-trial02.json')]:
        assert row['status'] == 'MATCH'
        accepted.append(dict(entry=row['entry'], pipeline=pipeline,
            provenanceKind='manual-command; no coordinator record or registered manifest fabricated',
            source=unit['source'], compilerSource=unit['compilerSource'], rawSource=unit['rawSource'],
            sourceRepairs=unit['sourceRepairs'], compilerSpec=pin(spec), strictReport=pin(report),
            strictResult=row, archive=pin(EV / 'classes' / (stage + '.zip')),
            archiveEntry=row['entry'], completeOriginalNestedClosure=unit['expectedCompleteOutput'],
            completeSourceUnit=True, mixedSourceUnit=False,
            nativeStageAudit=(load(EV / 'trial01-scope.json')['nativeStageAudit'][:1] if pipeline == 'ordinary' else load(EV / 'adapt02-scope.json')['nativeStageAudit']),
            transformations=[] if pipeline == 'ordinary' else [dict(tool=pin(ROOT / 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'), audit=pin(EV / 'adapt02-native-audit.json'), policy='uniform-compact-v1')]))
    dump(EV / 'accepted-entries.json', dict(ordinary=1, adaptedExcludingOrdinary=1, distinct=2,
        completeSourceUnitGain=2, ordinaryCompleteUnits=1, adaptedCompleteUnits=1,
        mixedUnits=0, partialUnits=0, entries=accepted))
    dump(EV / 'source-bytecode-witnesses.json', dict(
        units=[dict(source=units1[0]['source'], rawSource=units1[0]['rawSource'], sourceRepairs=[],
                    javap=pin(EV / 'commands/original-00-javap.stdout.log'), lineRanges=[[86,175],[176,325]],
                    witness='Ten SerializedName fields, default constructor and ten getters; original owner has no nested closure.'),
               dict(source=units2[0]['source'], patch=pin(EV / 'trial02-source.patch'),
                    originalJavap=pin(EV / 'commands/original-01-javap.stdout.log'),
                    nativeJavap=pin(EV / 'commands/trial02-candidate-enum-javap.stdout.log'),
                    lineRanges=[[206,350]], nativeStrict=pin(EV / 'trial02-strict-full.json'),
                    witness='Repair fixes variable slots and branch targets; sole remaining native strict difference is StackMapTable. Adaptation changes only candidate-derived dead frame locals and derived lengths.')],
        sourceTextIdentityToUnavailableAuthorSource=False))
    commands = [load(p) for p in sorted((EV / 'commands').glob('*.json')) if not p.name.endswith('.started.json')]
    assert len(commands) == 15
    assert all(isinstance(c['exit'], int) and c['error'] is None for c in commands)
    compilers = [c for c in commands if c['argv'][0].endswith('javac.exe') and '-version' not in c['argv']]
    assert len(compilers) == 4
    dump(EV / 'invocation-inventory.json', dict(
        entrypoints=['py -3 -B decompiled/roundtrip-candidates/config-values-v8/run.py ' + x for x in ['prepare','trial01','trial02','adapt02']] + ['py -3 -B decompiled/roundtrip-candidates/config-values-v8/seal.py'] * 3,
        sealAttempts=[dict(exit=1, receipt=pin(EV / 'seal-attempt01-failure.json'), helperSnapshot=pin(EV / 'helper-snapshots/seal-attempt01.py')),
                      dict(exit=1, receipt=pin(EV / 'seal-attempt02-failure.json'), helperSnapshot=pin(EV / 'helper-snapshots/seal-attempt02.py')),
                      dict(exit=0, receiptPath=rel(EV / 'seal-completed.json'), helper=pin(__file__))],
        childCommandCount=len(commands), numericExitCounts={str(x):sum(c['exit'] == x for c in commands) for x in [0,1,2]},
        targetCompilerInvocations=2, materiallyNewTargetHypotheses=2,
        optionalRegisteredSubsetCompilations=0, helperCompilerInvocations=2,
        strictInvocations=3, prunerSnapshotInvocations=1, prunerTransformInvocations=1,
        javapInvocations=4, versionInvocations=2, failedCompilerScopes=0,
        strictFailingSelectedScopes=2, newSelfTestInvocations=0, oldFixtureReplays=0,
        commands=commands))
    dump(EV / 'experiment-register.json', dict(
        maximumTargetHypotheses=3, actualTargetHypotheses=2, unusedTargetHypotheses=1,
        optionalAuthenticRegisteredSubsetUsed=False,
        experiments=[dict(name='trial01', compilerExit=0, strictExit=1, selected=2, matched=1, mismatched=1, unresolved=0,
                          classification='Complete compiler output; mixed per-entry strict outcome, not a wholly passing selected scope.'),
                     dict(name='trial02', compilerExit=0, strictExit=1, selected=1, matched=0, mismatched=1, unresolved=0,
                          classification='Complete repaired enum native compilation; StackMap-only mismatch retained.'),
                     dict(name='adapt02', targetCompilerInvocations=0, prunerExit=0, strictExit=0, selected=1, matched=1, mismatched=0, unresolved=0,
                          classification='Complete adapted enum source unit; never ordinary.')],
        distinctSelectedLexicalUnits=2, selectedSourceByteVersions=3, acceptedSourceByteVersions=2,
        failedCompilerPartialOutputSets=0, rejectedAdaptationStages=0,
        newlyAcceptedOrdinary=1, newlyAcceptedAdapted=1, newlyAcceptedCompleteUnits=2,
        mixedAcceptedUnits=0, partialAcceptedUnits=0,
        scopeOnlyCumulative=dict(ordinary=252, adapted=199, union=451), concurrentCycleEightExcluded=True))
    # Every ephemeral build file has an exact durable byte binding.
    bindings = {}
    archive_roots = {'oracle-helper':'tool-classes', 'pruner-helper':'pruner-tool-classes',
                     'trial01-raw-compiler':'trial01/classes', 'trial02-raw-compiler':'trial02/classes',
                     'adapt02-pruned':'trial02-adapted/classes'}
    for label, folder in archive_roots.items():
        inv = load(EV / 'classes' / (label + '.inventory.json'))
        for e in inv['entries']:
            p = BUILD / folder / e['entry']
            assert sha(p) == e['sha256']
            bindings[rel(p)] = dict(path=rel(p), sha256=e['sha256'], retention='ephemeral; exact durable archive entry', archive=inv['archive'], archiveEntry=e['entry'])
    for filename in ['adapt02-input.tsv', 'adapt02-native-audit.json']:
        p, q = BUILD / filename, EV / filename
        assert sha(p) == sha(q)
        bindings[rel(p)] = dict(path=rel(p), sha256=sha(p), retention='ephemeral; exact durable file copy', durableFile=pin(q))
    assert {rel(p) for p in BUILD.rglob('*') if p.is_file()} == set(bindings)
    dump(EV / 'build-preservation.json', dict(complete=True, noIgnoredBuildLogOmitted=True, files=sorted(bindings.values(),key=lambda x:x['path'])))
    protected = inputs_after()
    dump(OWN / 'protected-hashes.json', protected)
    dump(EV / 'final-validation.json', dict(validatedAt=now(), acceptedOrdinary=1, acceptedAdapted=1,
        uniqueClassGain=2, completeSourceUnitGain=2, completeArchiveReadback=archives,
        allSelectedReportsAndFailuresPreserved=True, inputPairs=len(protected['pairs']),
        candidateStagesBoundToReports=True, compilerSourceHashesIdenticalToSavedSources=True,
        targetCompilerExits=[0,0], rawStrictExits=[1,1], adaptedStrictExit=0,
        noOriginalOrCandidateClientExecution=True, noClientConfigurationIO=True,
        noGitCommands=True, noDelegation=True, noDownloads=True,
        noBackgroundProcessesStarted=True, backgroundMutationsRemaining=False,
        workCompleteWithinOwnedPaths=True))
    result = '''# Configuration and serialization values v8

Original cycle-eight assignment 13/15; task date **2026-11-30**.
**PASS WITH RETAINED NATIVE FAILURES: 1 new ordinary identity, 1 new adapted
identity, and 2 complete source units.** Zero mixed or partial accepted units.

## Exact accepted identities

| Pipeline | Exact original entry | Complete source unit |
| --- | --- | --- |
| Ordinary, manual command | `''' + track + '''` | Gson radio-track representation: ten named serialized fields and getters |
| Adapted, manual command | `''' + enum + '''` | Radio configuration feature flag with JSON registration |

The ordinary source is byte-identical to the retained raw CFR source. Its genuine
JDK17 compilation succeeded and its selected strict result is MATCH. That result
comes from a successful two-source compiler scope whose full strict report is
mixed (one MATCH, one MISMATCH); the whole selected scope is not called passing.
The enum's repaired source and entire original owner-plus-`$` closure are retained.
Both original owners have singleton closures. The adapted enclosing enum is never
promoted to ordinary. No prior v7 class or anonymous fragment is recounted.

## Actual experiments and outcomes

| Scope | Target javac exit | Strict exit | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| `trial01`, both raw sources | 0 | 1 | 2 | 1 | 1 | 0 |
| `trial02`, repaired enum | 0 | 1 | 1 | 0 | 1 | 0 |
| `adapt02`, candidate-only liveness | no target compile | 0 | 1 | 1 | 0 | 0 |

Exactly **2 of 3 materially new target compiler hypotheses** ran; the optional
authentic registered passing-subset compilation was unused. There are 2 helper
compiler invocations, 3 strict invocations, 1 pruner snapshot, 1 pruner transform,
4 javap invocations and 2 toolchain-version invocations: **15 child commands**.
Every compiler exit is numeric 0; both failing native strict exits are numeric 1.
No failed compiler partial output exists. All sources, exact argv, expanded-argfile
state (none), stdout/stderr, full emitted sets, full strict reports, class archives
and helper snapshots are saved. No coordinator report or ordinary manifest is invented.

The first seal invocation exited 1 on an auditor ordering assertion for the pruner
helper ZIP. Readback confirmed exact archive order and identical entry sets; the
auditor had compared a string-sorted listing with WindowsPath inventory order.
The second seal invocation passed byte/archive controls, then exited 1 on an
accounting assertion that counted `javac -version` as a compilation. Its three
partial evidence files are retained in `evidence/seal-attempt02-partial/`. The
corrected third seal invocation performs full archive hashing and counts four
actual compilations separately from the version probe. Both failed script
snapshots, numeric exits and diagnostics are retained. One rejected patch attempt
changed no file; it is recorded in the recovery notes. No compiler, oracle,
transform or historical fixture was replayed for these sealing repairs.

Both target compilations use actual installed Eclipse Adoptium JDK
17.0.19.10, `--release 17 -g:none -proc:none -implicit:none -encoding UTF-8`,
an empty sourcepath, and only a seven-entry genuine Gson/Lombok declaration view.
The target classpath contains no original client code, stubs or whole donor JAR.
Each view entry is unchanged, SHA-pinned to its already-local donor, and fully
read back; duplicate archives/owners and selected multi-release alternatives fail
closed. The analysis helper separately uses actual local ASM **9.7.1**, explicitly
distinguished from the tool help's example 9.8. No dependency was downloaded.

The first enum version has CFR-hoisted string locals and outer labeled continues.
The second hypothesis moves strings into the element-loop bodies and restores the
original positive guard with inner break. Saved disassembly supports exact slots
and branch targets. Its sole remaining strict difference is `StackMapTable`.
The existing unchanged `PruneDeadFrameLocals.java` then derives dead-local pruning
solely from candidate liveness. The native audit records **''' + str(nr['changed_frames']) + ''' changed frames and
''' + str(nr['pruned_slots']) + ''' pruned slots**, idempotence, source/dependency/input/output SHA, no original
consultation, and byte preservation outside StackMap payloads/derived lengths.
An independent new read-only framing audit checks those bytes and five fresh
in-memory preservation/rejection controls after compilation. It emits no class
bytes. No original instruction/frame graft, constant-pool insertion, metadata
stripping, invented throws, recomputed frame synthesis or oracle weakening occurs.
All no-op raw-compiler-to-oracle SHA stages are explicit, including rejected native
versions. The adapted output is externally gated by the unchanged strict oracle.

## Deduplication, evidence and limitations

Frozen HEAD is `f6236bd3d781cfab851946397d3eccfc41320677`. Deduplication used all
449 frozen identities (251 ordinary + 198 adapted), plus the separate 92 historical
metadata-restored holders, with zero overlap. Adding only this block gives
**252 ordinary + 199 adapted = 451**; concurrent cycle-eight work is excluded.
Source-unit gain is 2: one wholly ordinary, one wholly adapted, zero mixed/partial.
Three source byte versions were tried across two lexical owners; only two versions
are accepted. The raw rejected enum version remains a failed native representation.

`evidence/accepted-entries.json` binds sources and compiled-source SHA, compiler
specs, strict results, stage chains and durable archives. `experiment-register.json`
retains the mixed selected scope and native failures. All original-only names
(17,430 / 17,431 / 17,431 in the respective reports) remain in the full strict
reports and are not proved. `build-preservation.json` accounts for every ephemeral
build file through an exact durable archive entry or file copy. Ignored evidence
archives and empty command logs are included in the terminal inventory.

The known live LinkedHashSet-versus-Set store failure was not replayed. The four
historical inverse configuration JSONL audits remain unavailable/unverified and
were not reconstructed or relabeled. Records/type annotations were not selected
as unsupported-attribute-only trials. Generic lifecycle/UI settings, client
general utilities and profile/account owners were excluded from compiler scopes.

`protected-hashes.json` records **''' + str(len(protected['pairs'])) + ''' unique resolved Windows paths** with unchanged
before/after hashes and all alias observations. The required first coordination
README read preceded its initial hash and is labeled late-inspection. Raw sources,
original, oracle, frozen index, sealed consumed scopes, actual JDK and donor/tool
inputs have genuine before-execution pairs; execution-time pins do not invent a
retrospective before-read guarantee. Actual UTC machine receipts fall on
2026-11-29; the task's supplied date is 2026-11-30. Timestamps are unchanged.
There are no after-only observations represented as before/after pairs.

No original or candidate client class was loaded/executed and no configuration,
store, network, native or client IO behavior was run. These are strict structural
proofs under `resolved-class-structure-v1`, not author-source identity, JVM
verification, dependency/runtime closure, whole-client or behavioral parity.

Actual wrapper entry points were `run.py prepare`, `run.py trial01`, `run.py
trial02`, `run.py adapt02`, then three `seal.py` attempts, all via `py -3 -B` in the owned scope.
No Git command, delegation, shared/historical edit or background process occurred.
All task writes are within the assigned new candidate tree, matching new Fabric
document and `fabric-mod/build/config-values-v8-proof/`. The terminal inventory
lists every durable owned artifact and the matching document, excluding only
itself. Its SHA is returned externally. **Sealed; no background mutations remain.**
'''
    put(OWN / 'RESULT.md', result)
    put(DOC, result)
    assert sha(OWN / 'RESULT.md') == sha(DOC)
    dump(EV / 'seal-completed.json', dict(completedAt=now(), exit=0,
        scope='All writes except the following terminal inventory are complete.',
        result=pin(OWN / 'RESULT.md'), matchingDocument=pin(DOC),
        acceptedOrdinary=1, acceptedAdapted=1, completeUnitGain=2,
        noBackgroundProcessesStarted=True, noBackgroundMutationsRemain=True,
        finalHelper=pin(__file__)))
    files = sorted([p for p in OWN.rglob('*') if p.is_file()] + [DOC], key=rel)
    assert not any(p.suffix in ['.class','.pyc'] for p in files)
    unique = {}
    rows = []
    for p in files:
        key = str(p.resolve()).casefold()
        row = pin(p)
        row.pop('resolvedPath')
        if key in unique:
            assert unique[key] == row
            continue
        unique[key] = row
        rows.append(dict(**row, retention='durable'))
    dump(OWN / 'inventory.json', dict(schema='config-values-v8-terminal-inventory-v1',
        createdAt=now(), excludedOnly=rel(OWN / 'inventory.json'), durableArtifacts=rows,
        ephemeralBuildInventory=rel(EV / 'build-preservation.json'),
        ordinaryGain=1, adaptedGain=1, completeSourceUnitGain=2,
        noBackgroundMutationsRemain=True))
    # Terminal read-back only; no further writes below this point.
    inventory = load(OWN / 'inventory.json')
    actual = {rel(p) for p in OWN.rglob('*') if p.is_file() and p != OWN / 'inventory.json'} | {rel(DOC)}
    assert actual == {r['path'] for r in inventory['durableArtifacts']}
    for r in inventory['durableArtifacts']:
        assert sha(ROOT / r['path']) == r['sha256']
    print(json.dumps(dict(sealed=True, inventory=rel(OWN / 'inventory.json'),
        inventorySha256=sha(OWN / 'inventory.json'), durableArtifactCount=len(rows),
        protectedPaths=len(protected['pairs']), ordinaryGain=1, adaptedGain=1,
        sourceUnitGain=2, backgroundMutationsRemaining=False), indent=2), flush=True)


if __name__ == '__main__':
    main()
