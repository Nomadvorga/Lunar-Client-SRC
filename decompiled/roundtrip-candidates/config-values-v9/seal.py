"""Read-only proof review, then terminal handoff; never invokes the target/toolchain."""
import collections
import json
from pathlib import Path
import struct
import sys
import traceback
import zipfile
import run as r

HERE, ROOT, EV, BUILD = r.HERE, r.ROOT, r.EVIDENCE, r.BUILD
DOC = ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/config-values-v9.md'
ENTRY = r.OWNER + '.class'

def load(path):
    return json.loads(Path(path).read_text(encoding='utf-8-sig'))

def rel(path):
    return Path(path).relative_to(ROOT).as_posix()

def row(path):
    value = r.identity(path)
    value['path'] = rel(path)
    return value

class Reader:
    def __init__(self, data): self.data, self.pos = data, 0
    def take(self, size):
        if size < 0 or self.pos + size > len(self.data): raise ValueError('truncated class')
        out = self.data[self.pos:self.pos+size]; self.pos += size
        return out
    def u1(self): return self.take(1)[0]
    def u2(self): return struct.unpack('>H', self.take(2))[0]
    def u4(self): return struct.unpack('>I', self.take(4))[0]
    def end(self):
        if self.pos != len(self.data): raise ValueError('trailing class bytes')

def normalize_framing(data):
    """Independent parser: erase only existing StackMapTable payloads/derived lengths."""
    s = Reader(data)
    if s.take(4) != b'\xca\xfe\xba\xbe': raise ValueError('bad class magic')
    s.take(4)
    count = s.u2(); utf, i = {}, 1
    while i < count:
        tag = s.u1()
        if tag == 1: utf[i] = s.take(s.u2()).decode('utf-8', errors='replace')
        elif tag in (3,4,9,10,11,12,17,18): s.take(4)
        elif tag in (5,6): s.take(8); i += 1
        elif tag in (7,8,16,19,20): s.take(2)
        elif tag == 15: s.take(3)
        else: raise ValueError('unsupported pool tag')
        i += 1
    prefix_end = s.pos
    out = bytearray(data[:s.pos]); frames, code_offsets = [], []
    s.take(6); s.take(s.u2()*2)
    out.extend(data[prefix_end:s.pos])

    def attributes(stream, count, method=None, nested=False, absolute_offset=0):
        result = bytearray()
        for _ in range(count):
            name_index, size = stream.u2(), stream.u4()
            start = stream.pos; payload = stream.take(size); name = utf[name_index]
            if name == 'StackMapTable':
                if not nested or method is None: raise ValueError('StackMap outside method Code')
                frames.append(dict(method=method, sha256=r.sha(payload), bytes=len(payload)))
                payload = b''
            elif name == 'Code':
                if nested or method is None: raise ValueError('unexpected Code')
                code = Reader(payload)
                code.take(4); code_size = code.u4()
                code_offsets.append(absolute_offset+start+code.pos)
                code.take(code_size)
                code.take(code.u2()*8)
                n = code.u2(); header = payload[:code.pos]
                payload = header + attributes(code, n, method, True, absolute_offset+start)
                code.end()
            result.extend(struct.pack('>HI', name_index, len(payload))); result.extend(payload)
        return bytes(result)

    member_flags_offsets = []
    for kind in ('field','method'):
        n = s.u2(); out.extend(struct.pack('>H', n))
        for _ in range(n):
            start = s.pos; member_flags_offsets.append(start)
            s.u2(); name_index, descriptor_index, attrs = s.u2(), s.u2(), s.u2()
            out.extend(data[start:s.pos])
            method = utf[name_index]+utf[descriptor_index] if kind == 'method' else None
            out.extend(attributes(s, attrs, method=method))
    n = s.u2(); out.extend(struct.pack('>H', n)); out.extend(attributes(s, n))
    s.end()
    return dict(bytes=bytes(out), frames=frames, prefixEnd=prefix_end,
                codeOffsets=code_offsets, memberFlagsOffsets=member_flags_offsets)

def archive_readback(path):
    with zipfile.ZipFile(path) as z:
        names = z.namelist()
        assert len(names) == len(set(names))
        assert len(names) == len({n.casefold() for n in names})
        assert z.testzip() is None
        return [dict(entry=n, sha256=r.sha(z.read(n)), bytes=len(z.read(n))) for n in names]

def review():
    assert not (HERE/'RESULT.json').exists()
    reservation_path = ROOT/'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'
    index_path = ROOT/'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json'
    holder_path = ROOT/'fabric-mod/build/deobfuscation/apollo-recompile/original-metadata/equivalence.json'
    index = json.loads(r.pin(index_path,'terminal deduplication, not a pretrial pin','before-terminal-deduplication'))
    holders = json.loads(r.pin(holder_path,'historical holder terminal deduplication, not a pretrial pin','before-terminal-deduplication'))
    reservation = load(reservation_path)
    frozen = {c['entry'] for c in index['classes']}
    confirmed = {c['entry'] for c in reservation['confirmed_entries']}
    historical = {c['entry'] for c in holders['results']}
    assert len(frozen)==449 and len(confirmed)==453 and len(historical)==92
    assert frozen <= confirmed and all(c['status']=='MATCH' for c in holders['results'])
    assert ENTRY not in (confirmed | historical | set(reservation['reserved_entries']))
    assert r.OWNER not in reservation['reserved_owners']
    dedup = dict(checkedUtc=r.now(), confirmedCount=len(confirmed), frozenIndexCount=len(frozen),
        historicalHoldersCount=len(historical), reservedEntriesCount=len(reservation['reserved_entries']),
        reservedOwnerCount=len(reservation['reserved_owners']), overlaps=[],
        reservation=row(reservation_path), index=row(index_path), historicalHolders=row(holder_path),
        timing='Reservations were checked before compilation. Direct frozen-index and historical-92 checks occurred only at terminal review; no retrospective pretrial claim.')
    r.write_json(EV/'deduplication.json',dedup)

    native = load(EV/'adapt01-native-audit.json')
    rawscope, scope = load(EV/'trial01-scope.json'), load(EV/'adapt01-scope.json')
    rawreport, report = load(EV/'trial01-strict-full.json'), load(EV/'adapt01-strict-full.json')
    assert rawscope['compilerExit']==0 and rawscope['strictExit']==1 and rawscope['completeEmissions']
    assert (rawreport['selected'],rawreport['matched'],rawreport['mismatched'],rawreport['unresolved'])==(1,0,1,0)
    assert len(rawreport['results'][0]['differences'])==3
    assert all(x['fact'].endswith('/Code/StackMapTable') for x in rawreport['results'][0]['differences'])
    assert scope['adapterExit']==scope['strictExit']==0 and scope['accepted']
    assert report['policy']=='resolved-class-structure-v1'
    assert (report['selected'],report['matched'],report['mismatched'],report['unresolved'],report['original_missing'])==(1,1,0,0,0)
    assert report['errors']==[] and rawreport['errors']==[]
    assert report['original_only_count']==len(report['original_only'])==17431
    assert report['target_classes_loaded_or_executed'] is False
    assert native['protected_inputs_unchanged'] and native['original_code_or_frames_consulted'] is False
    assert native['target_class_loading_or_execution'] is native['compute_frames_or_maxs'] is False
    assert len(native['classes'])==1
    nc = native['classes'][0]
    assert nc['only_stackmap_attribute_bytes_and_lengths_changed'] and nc['idempotent']
    assert (nc['changed_frames'],nc['pruned_slots'])==(16,23)
    rawpath, adaptedpath = BUILD/'trial01/classes'/ENTRY, BUILD/'adapt01/classes'/ENTRY
    rawdata, adapteddata = rawpath.read_bytes(), adaptedpath.read_bytes()
    a, b = normalize_framing(rawdata), normalize_framing(adapteddata)
    assert a['bytes']==b['bytes']
    assert rawdata[:a['prefixEnd']]==adapteddata[:b['prefixEnd']]
    changes = [dict(method=x['method'],before=x,after=y) for x,y in zip(a['frames'],b['frames']) if x!=y]
    assert len(a['frames'])==len(b['frames']) and len(changes)==3
    controls = [dict(name='identity preservation',passed=normalize_framing(rawdata)['bytes']==a['bytes'])]
    for name, offset in [('opcode mutation detected',a['codeOffsets'][0]),
                         ('constant-pool mutation detected',a['prefixEnd']-1),
                         ('member access mutation detected',a['memberFlagsOffsets'][0]+1)]:
        altered=bytearray(rawdata); altered[offset]^=1
        controls.append(dict(name=name,passed=normalize_framing(bytes(altered))['bytes']!=a['bytes']))
    for name, data in [('truncation rejected',rawdata[:-1]),('bad magic rejected',b'BAD!'+rawdata[4:])]:
        try: normalize_framing(data)
        except (ValueError,KeyError,struct.error): passed=True
        else: passed=False
        controls.append(dict(name=name,passed=passed))
    assert all(c['passed'] for c in controls)
    r.write_json(EV/'independent-framing-check.json',dict(checkedUtc=r.now(),reviewer=row(__file__),
        raw=row(rawpath),adapted=row(adaptedpath),sameConstantPoolBytes=True,
        normalizedNonFrameSha256=r.sha(a['bytes']), normalizedNonFrameBytes=len(a['bytes']),
        onlyExistingStackMapPayloadsAndDerivedLengthsDiffer=True,changedMethods=changes,controls=controls,
        classBytesEmitted=False,targetLoaded=False,doesNotProveJvmVerification=True))

    commands=[]
    for path in sorted((EV/'commands').glob('*.json')):
        if path.name.endswith('.started.json'): continue
        c=load(path); start=load(path.with_suffix('.started.json'))
        assert c['argv']==start['argv'] and c['error'] is None
        assert isinstance(c['exit'],int)
        for key in ('stdout','stderr'):
            assert r.identity(c[key]['path'])==c[key]
        label=path.stem
        assert c['exit']==(1 if label=='trial01-strict' else 0)
        commands.append(dict(label=label,exit=c['exit'],argv=c['argv'],receipt=row(path)))
    assert len(commands)==14
    types=collections.Counter()
    for c in commands:
        label=c['label']
        category=('toolchainVersion' if label in ('java-version','javac-version') else
                  'javap' if label.endswith('-javap') else
                  'targetCompiler' if label.endswith('-target-javac') else
                  'helperCompiler' if label.startswith('compile-') else
                  'strictOracle' if label.endswith('-strict') else
                  'prunerSnapshot' if label.endswith('-snapshot') else 'prunerTransform')
        types[category]+=1
    assert dict(types)==dict(toolchainVersion=2,javap=5,targetCompiler=1,helperCompiler=2,strictOracle=2,prunerSnapshot=1,prunerTransform=1)
    r.write_json(HERE/'experiment-register.json',dict(schema='config-values-v9-experiments-v1',
        counts=dict(types),totalPipelineChildCommands=len(commands),commands=commands,
        materiallyNewTargetCompilerHypotheses=1,maximum=3,optionalSubsetUsed=False,
        wrappersKnownFromHarness=['run.py '+x for x in ['inspect','witnesses','declarations','prepare','dependencies','trial01','inspect_adapter','adapt01']],
        retainedFailure=dict(stage='trial01-strict',exit=1,report=row(EV/'trial01-strict-full.json'),
                             compilerExit=0,selected=1,matched=0,mismatched=1,unresolved=0),
        failedCompilerPromotion=False,replayedCompletedPipelineJobs=False))

    # Complete preservation of the scope's ignored build, including helper classes and native reports.
    build_zip=EV/'build-complete.zip'
    build_files=sorted(p for p in BUILD.rglob('*') if p.is_file())
    with zipfile.ZipFile(build_zip,'x',zipfile.ZIP_DEFLATED) as z:
        for p in build_files: z.writestr(p.relative_to(BUILD).as_posix(),p.read_bytes())
    build_rows=archive_readback(build_zip)
    assert {x['entry'] for x in build_rows}=={p.relative_to(BUILD).as_posix() for p in build_files}
    for p,x in zip(build_files,build_rows):
        assert p.relative_to(BUILD).as_posix()==x['entry'] and r.identity(p)['sha256']==x['sha256']
    r.write_json(HERE/'build-preservation.json',dict(buildRoot=str(BUILD),archive=row(build_zip),entries=build_rows,
        completeFileCount=len(build_files),completeReadback=True,emptySourcepathEntries=list((BUILD/'empty-sourcepath').iterdir()),
        ignoredLoosePayloadsHaveDurableArchive=True))
    archive_checks=[]
    for path in sorted((EV/'classes').glob('*.zip')):
        inventory=load(path.with_suffix('.inventory.json'))
        entries=archive_readback(path)
        assert entries==inventory['entries'] and r.identity(path)==inventory['archive']
        archive_checks.append(dict(archive=row(path),entries=entries))
    original_zip=EV/'classes/original-selected.zip'
    with zipfile.ZipFile(r.ORIGINAL) as original:
        closure=sorted(n for n in original.namelist() if n==ENTRY or n.startswith(r.OWNER+'$') and n.endswith('.class'))
        assert closure==[ENTRY]
        with zipfile.ZipFile(original_zip,'x',zipfile.ZIP_DEFLATED) as z: z.writestr(ENTRY,original.read(ENTRY))
    original_entries=archive_readback(original_zip)
    assert original_entries[0]['sha256']==report['results'][0]['original_sha256']
    r.write_json(original_zip.with_suffix('.inventory.json'),dict(archive=r.identity(original_zip),entries=original_entries,completeReadback=True))
    r.write_json(EV/'archive-checks.json',dict(checkedUtc=r.now(),classArchives=archive_checks,
        originalArchive=row(original_zip),originalSelectedEntries=original_entries,completeBuildArchive=row(build_zip)))

    selection=load(EV/'trial01-selection.json')
    spec=load(HERE/'spec-trial01.json')
    for key in ('source','compilerSource'): assert r.identity(selection[key]['path'])==selection[key]
    assert selection['source']==selection['compilerSource']==spec['source']
    assert (HERE/'sources-raw'/ (r.OWNER+'.java')).read_bytes()==(r.RAW/(r.OWNER+'.java')).read_bytes()
    dep=load(EV/'dependency-view.json')
    dep_entries=archive_readback(dep['archive']['path'])
    assert {x['entry']:x['sha256'] for x in dep_entries}=={x['entry']:x['sha256'] for x in dep['entries']}
    assert len(dep_entries)==10 and not any(x['entry']==ENTRY or x['entry'].startswith(r.OWNER+'$') for x in dep_entries)
    with zipfile.ZipFile(dep['archive']['path']) as z:
        for item in dep['entries']:
            with zipfile.ZipFile(item['donor']['path']) as donor:
                assert z.read(item['entry'])==donor.read(item['entry'])
    accepted=dict(entry=ENTRY,pipeline='adapted',admission='complete-singleton-source-unit-external-strict-MATCH',
        sourceOwner=r.OWNER,rawSource=selection['rawSource'],source=selection['source'],compilerSource=selection['compilerSource'],
        identifierBridge=dict(identity=True,renamedIdentifiers=[],namespaceChanges=[]),sourcePatch=row(EV/'trial01-source.patch'),
        compilerSpec=row(HERE/'spec-trial01.json'),compilerExit=0,expectedCompleteClosure=[ENTRY],emittedCompleteClosure=[ENTRY],
        rawCompilerArchive=row(EV/'classes/trial01-raw-compiler.zip'),adaptedArchive=row(EV/'classes/adapt01-output.zip'),
        originalSelectedArchive=row(original_zip),originalSha256=report['results'][0]['original_sha256'],
        rawCompilerSha256=r.sha(rawdata),acceptedSha256=r.sha(adapteddata),
        strictExit=0,strictReport=row(EV/'adapt01-strict-full.json'),strictResult=report['results'][0],
        failedNativeStrict=row(EV/'trial01-strict-full.json'),frameAudit=row(EV/'adapt01-native-audit.json'),
        independentFramingCheck=row(EV/'independent-framing-check.json'),stages=scope['stages'],deduplication=row(EV/'deduplication.json'),
        ordinary=False,partial=False,mixed=False,requiresCoordinatorReview=True)
    r.write_json(HERE/'accepted-entries.json',dict(schema='config-values-v9-accepted-ledger-v1',ordinary=[],adapted=[accepted],
        disjointUnion=[ENTRY],sourceUnits=[dict(owner=r.OWNER,closure=[ENTRY],complete=True,classification='adapted')],
        qualifiedOrdinaryMatches=[],failedCompilerPartialPromotions=[],counts=dict(ordinary=0,adapted=1,union=1,completeSourceUnits=1)))

    # Protected inputs: retain every actual observation and distinguish timing categories.
    observations=[json.loads(line) for line in r.PINS.read_text().splitlines()]
    groups=collections.defaultdict(list)
    for observation in observations: groups[str(Path(observation['path']).resolve()).casefold()].append(observation)
    protected=[]
    for key, seen in sorted(groups.items()):
        p=Path(seen[0]['path']).resolve(strict=True)
        identities={(v['sha256'],v['bytes']) for v in seen}
        assert len(identities)==1, f'conflicting temporal/alias observations: {p}'
        after=r.identity(p)
        assert (after['sha256'],after['bytes'])==next(iter(identities)), f'protected input changed: {p}'
        protected.append(dict(resolvedWindowsPath=str(p),casefoldKey=key,aliases=sorted({v['path'] for v in seen}),
            observations=seen,after=after,afterObservedUtc=r.now(),unchanged=True,
            timingCategories=sorted({v['timing'] for v in seen}),
            timingCaveat=('Mandatory read preceded first recorded hash.' if any(v['timing']=='late-first-read' for v in seen) else
                          'Direct baseline check first consumed at terminal review, after experiments.' if any(v['timing']=='before-terminal-deduplication' for v in seen) else
                          'Current paired hashes establish stability since recorded observation; do not establish earlier unrecorded timing.')))
    r.write_json(HERE/'protected-hashes.json',dict(schema='config-values-v9-temporal-protected-hashes-v1',
        sealedAtUtc=r.now(),observationCount=len(observations),uniqueResolvedWindowsPaths=len(protected),
        timingCategoryCounts=dict(collections.Counter(v['timing'] for v in observations)),
        conflictingAliases=[],afterOnlyPaths=[],unavailableHistoricalAuditStreams=dict(count=4,status='unavailable/unverified; not opened, reconstructed or relabeled'),
        unavailableEnvironmentPaths=[dict(path='D:/projects/Lunar-client-crack/cycle-v9-coordination/README.md',
            role='Initial incorrect root-relative coordination lookup',result='file not found',childExit=None,
            timing='setup tool error before corrected coordination-path discovery; retained from harness, no child exit invented')],
        inputs=protected))

    limitations=list(report['limits'])+[
        'Structural equality is neither source/comment identity nor JVM verification, runtime/dependency closure, full-client build, behavioral, native or pixel parity.',
        'Four historical inverse configuration-audit JSONL streams remain unavailable/unverified.',
        'Raw javac scope remains MISMATCH; the sole accepted entry is adapted only.',
        'No main-session class index or shared project totals were modified; coordinator review is pending.',
        'Mandatory coordination/reservation reads predate their first recorded hashes; direct baseline/historical checks were terminal only.']
    result=dict(schema='config-values-v9-result-v1',assignment='13/15',taskDate='2026-11-30',status='PASS_WITH_RETAINED_NATIVE_MISMATCH',
        ordinaryGain=0,adaptedGain=1,identityGain=1,completeSourceUnitGain=1,mixedSourceUnits=0,partialSourceUnits=0,
        exactOrdinaryEntries=[],exactAdaptedEntries=[ENTRY],acceptedLedger=row(HERE/'accepted-entries.json'),
        sourceUnits=[dict(owner=r.OWNER,rawSource=selection['rawSource'],source=selection['source'],compilerSource=selection['compilerSource'],closure=[ENTRY],complete=True,classification='adapted')],
        baseline=dict(ordinary=254,adapted=199,union=453),blockOnlyProjectedTotals=dict(ordinary=254,adapted=200,union=454),
        projectedTotalsAreNotCoordinatorAdmission=True,wholeClientReadiness='UNKNOWN',
        targetCompilerHypotheses=1,maximumTargetCompilerHypotheses=3,optionalSubsetUsed=False,
        commandCounts=dict(types),pipelineChildCommandCount=14,
        rawStrict=dict(exit=1,selected=1,matched=0,mismatched=1,unresolved=0,errors=0,report=row(EV/'trial01-strict-full.json')),
        adaptedStrict=dict(exit=0,selected=1,matched=1,mismatched=0,unresolved=0,errors=0,report=row(EV/'adapt01-strict-full.json')),
        protectedUniquePaths=len(protected),protectedObservations=len(observations),
        actualJdk='Eclipse Adoptium 17.0.19.10; release 17',actualAsm='9.7.1',
        nativeFrameChanges=dict(frames=16,slots=23,idempotent=True,onlyStackMapPayloadsAndDerivedLengths=True),
        selectedOriginalImplementationsOnCompilerClasspath=False,noOriginalFramesConsulted=True,
        targetLoadedOrExecuted=False,gitCommands=0,delegation=0,downloads=0,sharedOrSealedMutations=0,backgroundWriters=0,
        limitations=limitations,terminalInventory='inventory.json',terminalShaReportedExternally=True)
    r.write_json(HERE/'RESULT.json',result)
    text=f'''# Configuration feature values v9

Assignment 13/15, ninth cycle, **November 30, 2026**.
**PASS WITH RETAINED NATIVE MISMATCH: 0 ordinary gains, 1 adapted identity,
1 complete source unit; zero mixed or partial accepted units.**

## Exact accepted source unit

`{ENTRY}`

This feature-override value holds nullable feature/category/language sets and a
language-path prefix. Its entire original owner-plus-`$` closure is the singleton
entry above. The accepted compiler source preserves every identifier and namespace.
The raw CFR source and actual compiler-input byte versions, complete original,
raw-javac and adapted class archives, source patch and explicit bridges are retained.
No ordinary identity is claimed.

## Actual bounded experiments

| Scope | Target compiler exit | Strict exit | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| `trial01`, repaired source | 0 | 1 | 1 | 0 | 1 | 0 |
| `adapt01`, unchanged candidate-only liveness | no new target compile | 0 | 1 | 1 | 0 | 0 |

Exactly **1 of at most 3 materially new target compiler hypotheses** ran. The
optional preregistered subset was unused. The one target compilation emitted exactly
the expected singleton closure. All compiler outputs were successful; there is no
promotion of partial failed-compiler output. Both full strict reports preserve all
17,431 original-only entries, errors, policy limits and original/candidate hashes.

There are **14 recorded pipeline child commands**: 1 target compiler, 2 helper
compilers, 2 strict comparisons, 1 native pruner snapshot, 1 transform, 5 javap
disassemblies/declaration witnesses and 2 version probes. The native strict failure
has actual numeric exit 1; all other recorded pipeline child exits are numeric 0.
No completed compiler, oracle, transform, historical fixture or hashing job was
replayed merely to recover its existing result. Review/seal wrappers are separately
identified and do not compile or execute targets.

## Compiler and evidence-backed repair

The actual local Eclipse Adoptium **JDK 17.0.19.10** compiled with `--release 17`,
`-g:none -proc:none -implicit:none -encoding UTF-8`, an empty sourcepath, and the
single exact ten-entry genuine supplier archive. It contains two Guava hierarchy
declarations, six genuine annotation/meta declarations, and one nonselected client
category declaration plus its genuine interface. Entry bytes and donor-container
hashes are preserved and read back; duplicate/case-aliased entries and selected
multi-release alternatives are rejected. No selected implementation substitutes
for source, and the selected source extends only `java/lang/Object`. The classpath
is not a claim of runtime dependency closure.

The source repair removes CFR's extra alias/incorrect generic Set local and restores
two witnessed if/else loop joins. Retained original disassembly supports the generic
signature, local slots, maxima and branch joins. The raw successful javac version
still differs in exactly three `StackMapTable` facts, so its failed strict result
remains explicit and is never labeled ordinary.

The existing unchanged `PruneDeadFrameLocals.java` uses candidate liveness with
uniform compact encoding and actual local **ASM 9.7.1**. The transform receives no
original archive/code/frames. Its native audit records **16 changed frames, 23 pruned
slots**, idempotence, protected input/source/dependency hashes and byte preservation
outside StackMap payloads and derived lengths. Explicit per-class raw, namespace,
synthetic-name, captured-field, frame and oracle stages retain every NOOP and SHA.
An independent read-only class parser confirms identical constant-pool bytes and
all non-frame bytes, with six in-memory preservation/rejection controls. It emits
no classes. There is no metadata stripping, frame/code graft, COMPUTE_FRAMES/MAXS,
constant-pool insertion, pruner rejection bypass or oracle modification.

The adapted complete scope passes the unchanged `resolved-class-structure-v1`
oracle: selected 1, matched 1, mismatched 0, unresolved 0, missing 0, errors 0,
strict exit 0. `accepted-entries.json` binds this result to complete sources,
compiler inputs/specs, original and candidate hashes, durable archives and stages.

## Deduplication, protection and limits

The selected owner is absent from all **621 reserved entries / 429 reserved owners**,
the confirmed **453 identities**, frozen 449 index and separate 92 historical
holders. Reservations were checked before compilation; direct frozen-index and
historical-holder checks occurred only during terminal review and are not described
as pretrial pins. Only this block would yield **254 ordinary + 200 adapted = 454**;
this is a projection pending coordinator admission, excluding concurrent v9 work.
Readiness remains **UNKNOWN**. No main-session index or shared totals were edited.

`protected-hashes.json` retains **{len(observations)} observations across {len(protected)} unique resolved
Windows paths**, aliases, roles, UTC timestamps, timing categories and unchanged
terminal checks. Mandatory coordination/reservation reads occurred before their
first recorded hashes and are labeled late-first-read. Earlier tool-pin claims
remain distinguished from direct before-read and before-execution observations.
Current hashes do not retrospectively establish an earlier unrecorded timestamp.
An initial incorrect root-level coordination-path lookup returned file-not-found;
the correct nested path was then used. That tool error has no invented child exit.
No target compiler or adaptation setup failed; the one native strict mismatch is
preserved in full. No unavailable stream was reconstructed or relabeled.

The known live config-store LinkedHashSet/Set frame failure was excluded, as were
reserved v8 radio/enum owners. Four historical configuration inverse-audit JSONL
streams remain unavailable/unverified. No active-peer tree, Git command, delegated
agent, download, target/client execution, shared/old-sealed mutation or background
writer was used. Actual machine timestamps are retained without backdating.

Structural matches establish neither original author text/comments, JVM type-flow
verification, runtime/dependency closure, behavior, full-client builds, native nor
pixel parity. Unknown or unsupported metadata is not weakened into acceptance.

## Durable terminal handoff

`build-preservation.json` maps all {len(build_files)} ignored build files to the fully
read-back `evidence/build-complete.zip`, in addition to checked class-specific ZIPs.
Raw sources, compiler versions, full command argv/logs/exits, complete emissions,
native audits, failed and passing strict reports, ledger and structured result are
durable. The matching Fabric document contains the same handoff text.

All writes finish before handoff. The terminal `inventory.json` includes every file
in the owned candidate tree and the matching Fabric document, including ignored
archives and empty command logs, excluding only the inventory itself. Ignored build
files are preserved by exact archive entry rather than silently omitted. Its SHA
is returned externally. Coordinator review and Git admission remain separate.
'''
    assert not (HERE/'RESULT.md').exists() and not DOC.exists()
    (HERE/'RESULT.md').write_text(text,encoding='utf-8',newline='\n')
    DOC.write_text(text,encoding='utf-8',newline='\n')
    print(json.dumps(dict(review='PASS',ordinaryGain=0,adaptedGain=1,completeSourceUnits=1,
        pipelineCommands=14,protectedPaths=len(protected),buildFiles=len(build_files))))

def terminal():
    assert not (HERE/'inventory.json').exists()
    assert (HERE/'RESULT.md').read_bytes()==DOC.read_bytes()
    result=load(HERE/'RESULT.json')
    assert (result['ordinaryGain'],result['adaptedGain'],result['identityGain'])==(0,1,1)
    assert load(EV/'review.finished.json')['exit']==0
    assert not list(HERE.rglob('*.class'))
    preservation=load(HERE/'build-preservation.json')
    assert row(EV/'build-complete.zip')==preservation['archive']
    protected=load(HERE/'protected-hashes.json')
    assert all(x['unchanged'] for x in protected['inputs'])
    r.write_json(EV/'seal-preflight.json',dict(checkedUtc=r.now(),status='ALL_PREINVENTORY_CHECKS_COMPLETED',
        argv=[sys.executable,'-B',str(Path(__file__).resolve()),'terminal'],runner=row(__file__),
        result=row(HERE/'RESULT.json'),document=row(DOC),allTaskWritesPrecedeInventory=True,
        backgroundWriters=0,terminalWrapperExit='Reported by invoking harness; no anticipatory numeric exit receipt.'))
    paths=sorted([p for p in HERE.rglob('*') if p.is_file()]+[DOC],key=lambda p:rel(p).casefold())
    items=[row(p) for p in paths]
    assert len(items)==len({x['path'].casefold() for x in items})
    inventory=dict(schema='config-values-v9-terminal-inventory-v1',createdUtc=r.now(),
        root=str(ROOT),scope=rel(HERE),fileCount=len(items),files=items,
        includedDocument=rel(DOC),excludedOnly=rel(HERE/'inventory.json'),
        ignoredBuildRepresentation='build-preservation.json and complete read-back evidence/build-complete.zip; loose build is ephemeral',
        backgroundWriters=0)
    r.write_json(HERE/'inventory.json',inventory)
    # No writes after inventory. Verify persisted bytes and the complete live durable file set.
    sealed=load(HERE/'inventory.json')
    assert sealed==inventory
    for item in sealed['files']: assert row(ROOT/item['path'])==item
    actual={rel(p) for p in HERE.rglob('*') if p.is_file()}|{rel(DOC)}
    assert actual=={x['path'] for x in sealed['files']}|{rel(HERE/'inventory.json')}
    print(json.dumps(dict(status='SEALED',ordinaryGain=0,adaptedGain=1,identityGain=1,completeSourceUnitGain=1,
        fileCount=len(items),inventory=row(HERE/'inventory.json'),remainingBackgroundWrites=0)))

if __name__=='__main__':
    action=sys.argv[1]
    if action=='terminal':
        terminal()
    elif action=='review':
        r.write_json(EV/'review.started.json',dict(startedUtc=r.now(),argv=[sys.executable,'-B',str(Path(__file__).resolve()),action],runner=row(__file__)))
        try:
            review()
        except BaseException:
            r.write_json(EV/'review.failed.json',dict(endedUtc=r.now(),exit=1,traceback=traceback.format_exc()))
            raise
        r.write_json(EV/'review.finished.json',dict(endedUtc=r.now(),exit=0))
    else: raise ValueError('unknown review action')
