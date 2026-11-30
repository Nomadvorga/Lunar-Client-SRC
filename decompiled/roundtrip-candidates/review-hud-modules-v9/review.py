"""Independent read-only audit of saved v9 measurements; never launches Java."""
import collections
import difflib
import hashlib
import io
import json
import pathlib
import struct
from datetime import datetime, timezone
from zipfile import ZipFile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
SEALED = ROOT / 'decompiled/roundtrip-candidates/hud-modules-v9'
ORIGINAL = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
ORACLE = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
observations = {}
checks = []


def now():
    return datetime.now(timezone.utc).isoformat()


def sha(b):
    return hashlib.sha256(b).hexdigest()


def path(p):
    p = pathlib.Path(p)
    return p if p.is_absolute() else ROOT / p


def label(p):
    p = path(p).resolve()
    try:
        return p.relative_to(ROOT).as_posix()
    except ValueError:
        return str(p)


def data(p):
    p = path(p)
    b = p.read_bytes()
    key = str(p.resolve())
    row = dict(path=label(p), resolvedPath=key, sha256=sha(b), bytes=len(b))
    if key in observations:
        assert observations[key]['sha256'] == row['sha256'], ('review input drift', key)
    else:
        observations[key] = dict(row, observedUtc=now(), timing='current-independent-review-observation-only')
    return b


def ref(p):
    b = data(p)
    return dict(path=label(p), sha256=sha(b), bytes=len(b))


def load(p):
    return json.loads(data(p))


def saved(n):
    return load(SEALED / n)


def bound(row):
    b = data(row['path'])
    assert sha(b) == row['sha256'], row['path']
    assert len(b) == row.get('bytes', row.get('length', len(b))), row['path']
    return b


def check(name, **facts):
    checks.append(dict(check=name, status='PASS', **facts))


def write(n, value):
    p = OWN / n
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(value, indent=2, ensure_ascii=False) + '\n', encoding='utf-8')


def archive(b):
    z = ZipFile(io.BytesIO(b))
    names = z.namelist()
    assert len(names) == len(set(names)), 'duplicate archive members'
    assert all(not n.startswith(('/', '\\')) and '..' not in pathlib.PurePosixPath(n).parts for n in names)
    return z


def declaration(b):
    """Small nonexecuting class-file declaration parser, independent of Java oracle."""
    pos = 0

    def take(n):
        nonlocal pos
        out = b[pos:pos+n]
        assert len(out) == n
        pos += n
        return out

    def u1():
        return take(1)[0]

    def u2():
        return struct.unpack('>H', take(2))[0]

    def u4():
        return struct.unpack('>I', take(4))[0]

    assert u4() == 0xcafebabe
    minor, major, count = u2(), u2(), u2()
    cp = [None] * count
    i = 1
    while i < count:
        tag = u1()
        if tag == 1:
            cp[i] = take(u2()).decode('utf-8', errors='replace')
        elif tag in (7, 8, 16, 19, 20):
            cp[i] = (tag, u2())
        elif tag in (3, 4):
            take(4)
        elif tag in (5, 6):
            take(8)
            i += 1
        elif tag in (9, 10, 11, 12, 17, 18):
            take(4)
        elif tag == 15:
            take(3)
        else:
            raise AssertionError(('cp tag', tag))
        i += 1

    def owner(index):
        return cp[cp[index][1]] if index else None

    def attrs():
        return [(cp[u2()], take(u4())) for _ in range(u2())]

    access, name, superclass = u2(), owner(u2()), owner(u2())
    interfaces = [owner(u2()) for _ in range(u2())]

    def members():
        rows = []
        for _ in range(u2()):
            flags, n, desc = u2(), cp[u2()], cp[u2()]
            a = attrs()
            rows.append(dict(name=n, descriptor=desc, access=flags, attributes=[k for k, _ in a]))
        return rows

    fields, methods = members(), members()
    a = attrs()
    assert pos == len(b)
    nests = []
    inner = []
    for k, v in a:
        if k == 'NestMembers':
            n = struct.unpack('>H', v[:2])[0]
            nests = [owner(struct.unpack('>H', v[2+j*2:4+j*2])[0]) for j in range(n)]
        elif k == 'InnerClasses':
            n = struct.unpack('>H', v[:2])[0]
            for j in range(n):
                ix, ox, nx, flags = struct.unpack('>HHHH', v[2+j*8:10+j*8])
                inner.append(dict(owner=owner(ix), outer=owner(ox), name=cp[nx] if nx else None, access=flags))
    return dict(owner=name, superclass=superclass, access=access, major=major, minor=minor,
                interfaces=interfaces, fields=fields, methods=methods,
                attributes=[k for k, _ in a], nestMembers=nests, innerClasses=inner)


def main():
    assert not (OWN / 'inventory.json').exists(), 'Sealed review must not be replayed'
    coordination = ref(ROOT / 'decompiled/roundtrip-candidates/cycle-v10-coordination/README.md')
    inventory = saved('inventory.json')
    for row in inventory['files']:
        bound(row)
    expected = {r['path'] for r in inventory['files'] if r['path'].startswith(label(SEALED) + '/')}
    actual = {label(p) for p in SEALED.rglob('*') if p.is_file() and p.name != 'inventory.json'}
    assert expected == actual
    assert inventory['artifactCount'] == len(inventory['files']) == 221
    check('sealed inventory exact hash and file coverage', artifacts=221, inventory=ref(SEALED/'inventory.json'))

    original_bytes = data(ROOT/'lunar-original.jar')
    assert sha(original_bytes) == ORIGINAL
    assert ref(ROOT/'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')['sha256'] == ORACLE
    original = archive(original_bytes)
    orig_classes = {n for n in original.namelist() if n.endswith('.class')}
    assert len(orig_classes) == 17432
    selection = saved('evidence/selection-active.json')['selected']
    unit = next(u for u in selection if u['module'] == '2d-items')
    closure = sorted(n for n in orig_classes if n == unit['owner']+'.class' or n.startswith(unit['owner']+'$'))
    assert len(closure) == 2 and closure == sorted(r['entry'] for r in unit['originalClosure'])
    for row in unit['originalClosure']:
        assert sha(original.read(row['entry'])) == row['sha256']
        assert len(original.read(row['entry'])) == row['length']
    outer = declaration(original.read(unit['owner']+'.class'))
    assert set(outer['nestMembers']) == {e[:-6] for e in closure if '$' in e}
    check('original archive, frozen oracle and full owner/nested closure', originalClassCount=17432, closure=closure)

    baseline_path = ROOT/'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json'
    baseline = load(baseline_path)
    admitted = {r['entry'] for r in baseline['classes']}
    latest = load(ROOT/'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json')
    assert ref(baseline_path)['sha256'] == latest['baseline']['sha256']
    ledgers = []
    for c in latest['contributions']:
        d = load(c['path'])
        rows = d.get('classes', d.get('accepted', []))
        admitted.update(r['entry'] for r in rows)
        ledgers.append(ref(c['path']))
    assert len(admitted) == 598
    assert not (set(closure) & admitted)
    check('deduplication against immutable 598 accepted original identities', identities=598, overlap=[], ledgers=ledgers)

    bridge = next(u for u in saved('evidence/source-compiler-bridges.json')['units'] if u['module']=='2d-items')
    upstream, snapshot, compiler = (bound(bridge[k]) for k in ('upstream','sourceSnapshot','compilerInput'))
    assert upstream == snapshot
    diff = ''.join(difflib.unified_diff(snapshot.decode('utf-8-sig').replace('\r\n','\n').splitlines(True), compiler.decode('utf-8-sig').replace('\r\n','\n').splitlines(True), fromfile='exact-upstream-snapshot', tofile='actual-final-compiler-input'))
    assert diff == bridge['diff']
    for row in bridge['repairedSourceVersions']:
        bound(row)
    source = next((SEALED/'evidence/trial-04-final/source-snapshot').rglob('*.java'))
    assert data(source) == compiler
    assert len(list((SEALED/'evidence/trial-04-final/source-snapshot').rglob('*.java'))) == 1
    sealed_accepted = saved('accepted-classes.json')['accepted']
    assert data(sealed_accepted[0]['sourceUnit']['path']) == compiler
    check('exact upstream, saved versions, full repair diff, actual compiler source and accepted source bridge',
          upstream=bridge['upstream'], compilerInput=bridge['compilerInput'], actualSnapshot=ref(source), diffBytes=len(diff.encode()))

    index = saved('evidence/native-invocation-index.json')
    commands = {}
    driver_hashes = {p.stem for p in (SEALED/'evidence/driver-revisions').glob('*.py')}
    for row in index['commands']:
        command = json.loads(bound(row['command']))
        stdout, stderr = bound(row['stdout']), bound(row['stderr'])
        assert sha(stdout) == command['stdoutSha256'] and sha(stderr) == command['stderrSha256']
        assert command['argv'] == row['actualArgv'] and command['exitCode'] == row['exitCode']
        assert command['childExitKnown'] and isinstance(command['exitCode'], int)
        assert command['expandedArgfiles'] == []
        assert command['startUtc'] <= command['finishUtc']
        assert command['driverSha256'] in driver_hashes
        commands[row['label']] = command
    assert len(commands) == index['recordedNativeChildInvocations'] == 35
    assert commands['trial-01-compile']['exitCode'] == commands['trial-02-compile']['exitCode'] == 1
    assert commands['trial-03-compile']['exitCode'] == commands['trial-04-final-compile']['exitCode'] == 0
    subset = saved('evidence/subset-preregistration.json')
    compile_receipt = commands['trial-04-final-compile']
    assert subset['preregisteredUtc'] < compile_receipt['startUtc']
    assert compile_receipt['argv'][-1] == str(path(bridge['compilerInput']['path']))
    assert bound(subset['source']) == compiler
    check('all saved native receipts and streams, failures and successful preregistered subset',
          invocations=35, nonzeroNativeExits=index['nonzeroNativeExits'], finalCompilerExit=0,
          compiler=compile_receipt['executable'], finalCompilerArgv=compile_receipt['argv'],
          historicalCompilerHeap='-J-Xmx768m retained exactly; no new compiler launched',
          receiptRoleQualification='Final subset generic role says material hypothesis; distinct hypothesis and preregistration establish optional subset')

    build_inventory = saved('evidence/build-archive-inventory.json')
    build = archive(bound(build_inventory['archive']))
    expanded = []
    assert set(build.namelist()) == {r['entry'] for r in build_inventory['entries']}
    for row in build_inventory['entries']:
        b = build.read(row['entry'])
        assert sha(b) == row['expandedSha256'] and len(b) == row['expandedBytes']
        expanded.append(dict(entry=row['entry'], sha256=sha(b), bytes=len(b)))
    assert len(expanded) == 80
    check('every archived build member expanded and SHA checked', members=80, archive=build_inventory['archive'])

    cp = compile_receipt['argv'][compile_receipt['argv'].index('-classpath')+1].split(';')
    assert cp == [r['container']['path'] for r in subset['orderedClasspath']]
    dependencies = [archive(bound(r['container'])) for r in subset['orderedClasspath']]
    owners = collections.Counter()
    selected_all = {r['entry'] for u in selection for r in u['originalClosure']}
    aliases = saved('candidate-namespace-02.json')['aliases']
    for a in aliases:
        assert sha(original.read(a['original']+'.class')) == a['originalClassSha256']
    selected_aliases = {a['temporary']+'.class' for a in aliases if a['original']+'.class' in selected_all}
    for z, row in zip(dependencies, subset['orderedClasspath']):
        entries = {n for n in z.namelist() if n.endswith('.class')}
        assert len(entries) == row['classCount']
        assert len(entries) == len({n.casefold() for n in entries})
        assert not any(n.startswith('META-INF/versions/') for n in entries)
        assert not entries & (selected_all | selected_aliases)
        owners.update(entries)
    assert all(n == 1 for n in owners.values())
    view = archive(build.read('namespace-02/view.jar'))
    dep_view = saved('evidence/original-dependency-view-02.json')
    assert sha(build.read('namespace-02/view.jar')) == dep_view['input']['sha256']
    assert set(dependencies[0].namelist()) == {r['entry'] for r in dep_view['entries']}
    for row in dep_view['entries']:
        b = dependencies[0].read(row['entry'])
        assert sha(b) == row['sha256'] and len(b) == row['length']
        assert b == view.read(row['entry'])
    view_audit = [json.loads(line) for line in build.read('namespace-02/audit.jsonl').splitlines()]
    class_rows = [r for r in view_audit if r['inputEntry'].endswith('.class')]
    assert len(class_rows) == len(orig_classes)
    for row in class_rows:
        assert sha(original.read(row['inputEntry'])) == row['inputSha256']
        assert sha(view.read(row['outputEntry'])) == row['outputSha256']
    suppliers = saved('evidence/external-declarations.json')
    donor_count = 0
    for supplier in suppliers['suppliers']:
        donor = archive(bound(supplier['donor']))
        if 'view' in supplier:
            carried = archive(bound(supplier['view']))
            bound(supplier['savedAudit'])
        else:
            carried = None
        for row in supplier['entries']:
            b = donor.read(row['entry'])
            assert sha(b) == row['sha256'] and len(b) == row['length']
            assert b == dependencies[1].read(row['entry'])
            if carried:
                assert b == carried.read(row['entry'])
            donor_count += 1
    joml = saved('evidence/joml-declaration-view.json')
    donor = archive(bound(joml['donor']))
    for row in joml['entries']:
        b = donor.read(row['entry'])
        assert sha(b) == row['sha256'] and len(b) == row['length']
        assert b == dependencies[2].read(row['entry'])
        donor_count += 1
    assert donor_count == 149
    check('genuine static dependencies, namespace audit and selected implementation exclusions',
          orderedClasspath=[ref(p) for p in cp], classCounts=[17428,105,44], duplicateOwners=0,
          originalToViewNativeRowsChecked=17432, filteredViewEntriesChecked=17428,
          genuineExternalDonorEntriesCompared=149, excludedCanonicalAndTemporaryEntries=sorted(selected_all|selected_aliases),
          declarationOnlyBoundary=True, runtimeDependencyClosureClaim=False)

    reports = []
    links_all = {}
    member_evidence = {}
    for trial in ('03','04-final'):
        links = saved('evidence/trial-'+trial+'-ordered-stage-links.json')['classes']
        links_all[trial] = links
        inverse_native = [json.loads(line) for line in data(SEALED/('evidence/native-stages/trial-'+trial+'/inverse-audit.jsonl')).splitlines()]
        assert inverse_native == [json.loads(line) for line in build.read('trial-'+trial+'/inverse/audit.jsonl').splitlines()]
        name_audit = saved('evidence/trial-'+trial+'-names.audit.json')
        prune_audit = saved('evidence/trial-'+trial+'-prune.audit.json')
        inv = {r['outputEntry']:r for r in inverse_native}
        names = {r['entry']:r for r in name_audit['classes']}
        prune = {r['entry']:r for r in prune_audit['classes']}
        stage_bytes = {}
        for row in links:
            stages = {}
            for stage in ('raw','inverse','named','pruned'):
                old = row[stage]
                member = old['path'].split('fabric-mod/build/hud-modules-v9/',1)[1]
                b = build.read(member)
                assert sha(b) == old['sha256'] and len(b) == old['bytes']
                stages[stage] = b
                stage_bytes[(stage, row['entry'])] = b
                if trial == '04-final':
                    member_evidence.setdefault(row['entry'],{})[stage] = dict(archive=ref(SEALED/'artifacts/build-snapshot.zip'),member=member,sha256=sha(b),bytes=len(b))
            a = inv[row['entry']]
            assert row['nativeInverseAudit'] == a
            assert a['inputSha256'] == sha(stages['raw']) and a['outputSha256'] == sha(stages['inverse'])
            assert a['inverseForwardCanonicalIdentity'] and a['canonicalInputSha256'] == a['canonicalForwardSha256']
            assert a['flagChanges'] == []
            a = names[row['entry']]
            assert row['nativeNamesAudit'] == a
            assert a['inputSha256'] == sha(stages['inverse']) and a['outputSha256'] == sha(stages['named'])
            assert a['candidateInverseSerializationEqual']
            a = prune[row['entry']]
            assert row['nativePruneAudit'] == a
            assert a['input_sha256'] == sha(stages['named']) and a['output_sha256'] == sha(stages['pruned'])
            if trial == '04-final':
                assert stages['named'] == stages['pruned'] and a['changed_frames'] == a['pruned_slots'] == 0
        for stage in ('raw','inverse','named','pruned'):
            report_path = SEALED/('evidence/trial-'+trial+'-'+stage+'.strict-full.json')
            d = load(report_path)
            assert d['policy'] == 'resolved-class-structure-v1' and d['original_jar_sha256'] == ORIGINAL
            assert d['target_classes_loaded_or_executed'] is False and not d['errors']
            assert d['selected'] == len(links) == len(d['results'])
            cmd = commands['trial-'+trial+'-'+stage+'-strict']
            assert str(report_path) in cmd['argv']
            assert cmd['exitCode'] == (0 if d['selected_scope_matches'] else 1)
            for row, link in zip(sorted(d['results'],key=lambda r:r['entry']),sorted(links,key=lambda r:r['rawCompilerEntry'] if stage=='raw' else r['entry'])):
                entry = link['rawCompilerEntry'] if stage == 'raw' else link['entry']
                assert row['entry'] == entry
                assert row['recompiled_sha256'] == sha(stage_bytes[(stage,link['entry'])])
                if row['status'] != 'ORIGINAL_MISSING':
                    assert row['original_sha256'] == sha(original.read(entry))
            if trial == '04-final' and stage in ('named','pruned'):
                assert (d['selected'],d['matched'],d['mismatched'],d['unresolved'],d['original_missing']) == (2,2,0,0,0)
                assert all(r['status']=='MATCH' and r['differences']==[] for r in d['results'])
                assert set(d['original_only']) == orig_classes-set(closure)
            reports.append(dict(trial=trial,stage=stage,report=ref(report_path),receipt=ref(SEALED/('evidence/commands/trial-'+trial+'-'+stage+'-strict.json')),
                                **{k:d[k] for k in ('selected','matched','mismatched','original_missing','unresolved')}))
    check('all eight full saved strict reports bound to stage bytes and actual oracle receipts', reports=reports)
    check('native namespace/name audits and frame NOOP validated against archived bytes', finalClasses=2, frameNoops=2,
          rawSubsetEqualsTrial03=all(build.read(member_evidence[e]['raw']['member']) == build.read(member_evidence[e]['raw']['member'].replace('trial-04-final/','trial-03/')) for e in closure))
    assert checks[-1]['rawSubsetEqualsTrial03']

    basis = saved('evidence/trial-04-final-method-name-basis.json')
    name_audit = saved('evidence/trial-04-final-names.audit.json')
    assert len(basis['mappings']) == name_audit['mappingCount'] == 4 and basis['unmappedAmbiguities'] == []
    for row in basis['mappings']:
        e = row['owner']+'.class'
        orig = declaration(original.read(e))
        candidate = declaration(build.read(member_evidence[e]['inverse']['member']))
        matching_original = [m for m in orig['methods'] if m['descriptor']==row['descriptor'] and m['access']==row['access']]
        matching_candidate = [m for m in candidate['methods'] if m['descriptor']==row['descriptor'] and m['access']==row['access']]
        assert len(matching_original) == len(matching_candidate) == 1
        assert matching_original[0]['name'] == row['originalName'] and matching_candidate[0]['name'] == row['candidateName']
        assert row['access'] & 0x1000
    declarations = {}
    accepted_jar = archive(data(SEALED/'accepted/classes.jar'))
    assert sorted(accepted_jar.namelist()) == closure
    for row in sealed_accepted:
        e = row['entry']
        b = accepted_jar.read(e)
        assert b == build.read(member_evidence[e]['pruned']['member']) and sha(b) == row['candidateSha256']
        assert sha(original.read(e)) == row['originalSha256']
        orig, final = declaration(original.read(e)), declaration(b)
        assert orig['owner'] == final['owner'] == e[:-6]
        assert orig['access'] == final['access'] and orig['fields'] == final['fields']
        assert sorted((m['name'],m['descriptor'],m['access']) for m in orig['methods']) == sorted((m['name'],m['descriptor'],m['access']) for m in final['methods'])
        declarations[e] = dict(original=orig,final=final)
    check('four unique genuine synthetic method declarations and complete final class declarations', mappings=4, classes=2)

    protection = saved('protected-hashes.json')
    current_protection = []
    for row in protection['files']:
        current = ref(row['resolvedPath'])
        current_protection.append(dict(recorded=row,current=current,endpointEqual=current['sha256']==row['sha256']))
    drift = [r for r in current_protection if not r['endpointEqual']]
    assert not [r for r in drift if pathlib.Path(r['current']['path']).name != '.gitignore'], drift
    failures = {n:saved('evidence/'+n+'.json') for n in ('setup-failures','orchestration-failures','finalization-failures','trial-03-raw-facts-failure')}
    pins = [json.loads(line) for line in data(SEALED/'evidence/pins.jsonl').splitlines()]
    late = [r for r in pins if 'late' in r.get('timingCategory','').lower()]
    qualifications = saved('result.json')['limitations'] + [
        'Review adds zero native measurements: no javac, transforms, oracle comparisons, target loading or execution were replayed.',
        'Historical compiler receipt uses -J-Xmx768m; retained exactly. Tenth-cycle smaller heap guidance does not describe the prior invocation.',
        'Historical final subset emitted.json retains stale two-module scope text; actual argv, hypothesis, one source snapshot and exactly two archived outputs establish the real subset.',
        'Historical external-declarations.json classpathOrder describes an earlier view; final actual compiler argv and preregistration pin original-dependency-view-02.jar plus both genuine external views.',
        'Current independent hashes establish endpoint equality only; they do not repair earlier first-read pin timing or attribute ignore drift.',
        'Review deduplicates against the immutable 598 accepted identities. Coordinator remains responsible for admission and publication.'
    ]
    check('historical failures, ignore drift and late observations preserved', historicalProtectedPaths=54,
          historicalIgnoreExceptions=protection['changedProtectedFiles'], currentEndpointDrift=drift,
          lateObservations=late, failures={k:ref(SEALED/('evidence/'+k+'.json')) for k in failures})

    native_records = [ref(SEALED/n) for n in (
        'accepted-classes.json','accepted/classes.jar','inventory.json','result.json','evidence/source-compiler-bridges.json',
        'evidence/subset-preregistration.json','evidence/trial-04-final/hypothesis.json','evidence/trial-04-final/emitted.json',
        'evidence/trial-04-final-ordered-stage-links.json','evidence/trial-04-final-method-name-basis.json',
        'evidence/trial-04-final-names.audit.json','evidence/trial-04-final-prune.audit.json',
        'evidence/native-stages/trial-04-final/inverse-audit.jsonl','evidence/native-stages/trial-04-final/inverse-summary.json',
        'evidence/commands/trial-04-final-compile.json','evidence/commands/trial-04-final-compile.stdout.txt',
        'evidence/commands/trial-04-final-compile.stderr.txt','artifacts/build-snapshot.zip','evidence/build-archive-inventory.json')]
    complete_unit = dict(id=unit['owner'], module='2d-items', sourceUnitComplete=True, source=sealed_accepted[0]['sourceUnit'],
                         upstream=bridge['upstream'], upstreamSnapshot=bridge['sourceSnapshot'], compilerInput=bridge['compilerInput'],
                         actualCompilerSourceSnapshot=ref(source), sourceVersions=bridge['repairedSourceVersions'],
                         completeOriginalClosure=closure, completeEmittedClosure=[r['rawCompilerEntry'] for r in links_all['04-final']],
                         compilerReceipt=ref(SEALED/'evidence/commands/trial-04-final-compile.json'), compilerExit=0,
                         orderedClasspath=[ref(p) for p in cp], staticCompilationBoundaryOnly=True,
                         namespaceConfig=bridge['namespaceConfig'], dependencyNamespaceConfig=bridge['dependencyNamespaceConfig'],
                         sourceBridge=ref(SEALED/'evidence/source-compiler-bridges.json'), methodIdentifierBridge=bridge['methodIdentifierBridge'],
                         ordinary=0, adapted=2, partialOwnerPromotion=False)
    rows = []
    final_report_path = SEALED/'evidence/trial-04-final-pruned.strict-full.json'
    for native in sealed_accepted:
        e = native['entry']
        row = dict(native)
        row.update(pipeline='adapted',status='MATCH',differences=[],sourceClosureComplete=True,
                   fullSourceUnitAdmitted=True,coordinatorReviewPending=True,reservationOverlap=False,
                   originalArchive=ref(ROOT/'lunar-original.jar'), originalArchiveEntry=e,
                   candidateArchiveIdentity=ref(SEALED/'accepted/classes.jar'), candidateArchiveEntry=e,
                   fullStrictReport=ref(final_report_path),
                   namedStrictReport=ref(SEALED/'evidence/trial-04-final-named.strict-full.json'),
                   compilerReceipt=ref(SEALED/'evidence/commands/trial-04-final-compile.json'),
                   stages=member_evidence[e],sourceUnitMetadata=complete_unit,
                   nativeInverseAuditReference=dict(**ref(SEALED/'evidence/native-stages/trial-04-final/inverse-audit.jsonl'),selector=dict(outputEntry=e)),
                   nativeNamesAuditReference=dict(**ref(SEALED/'evidence/trial-04-final-names.audit.json'),selector=dict(entry=e)),
                   nativePruneAuditReference=dict(**ref(SEALED/'evidence/trial-04-final-prune.audit.json'),selector=dict(entry=e)),
                   adaptation=['typed namespace inverse'] + ([] if '$' in e else ['four genuine synthetic method names restored']),
                   frameAdapter='native byte-identical NOOP', reviewCheckArtifact=label(OWN/'evidence/checks.json'))
        rows.append(row)
    ledger = dict(schema='independent-hud-modules-v9-review-admission-v1', scope='review-hud-modules-v9',
                  status='INDEPENDENTLY_SUPPORTED_WITH_TIMING_AND_PROTECTION_QUALIFICATIONS',policy='resolved-class-structure-v1',
                  baseline=598,new_ordinary=0,new_adapted=2,new_complete_source_units=1,
                  original_jar_sha256=ORIGINAL,oracle_source_sha256=ORACLE,counts=dict(classes=2,ordinary=0,adapted=2,sourceUnits=1),
                  accepted=rows,source_units=[complete_unit],native_records=native_records,qualifications=qualifications,
                  rejectedSourceUnits=saved('accepted-classes.json')['rejectedSourceUnits'],coordinatorAdmissionPending=True)
    write('evidence/checks.json',dict(schema='independent-static-saved-evidence-checks-v1',checkedUtc=now(),checks=checks,
                                   nativeMeasurementsReplayed=0,reviewTargetExecutions=0))
    write('evidence/archive-members.json',dict(archive=ref(SEALED/'artifacts/build-snapshot.zip'),members=expanded))
    write('evidence/declarations.json',declarations)
    write('evidence/protection-comparison.json',dict(historicalProtection=ref(SEALED/'protected-hashes.json'),files=current_protection,
                                                  lateObservations=late,qualification='Current observations do not establish missing historical timing'))
    write('accepted-classes.json',ledger)
    result = dict(schema='review-hud-modules-v9-result-v1',status=ledger['status'],createdUtc=now(),
                  counts=ledger['counts'],baselineIdentities=598,baselineOverlap=[],reviewChecks=len(checks),
                  nativeMeasurementsReplayed=0,newTargetCompiles=0,newOracleRuns=0,newTransforms=0,targetExecutions=0,
                  savedNativeReceiptsChecked=35,fullStrictReportsChecked=8,expandedArchiveMembersChecked=80,
                  genuineExternalDonorEntriesCompared=149,originalToDependencyViewAuditRowsChecked=17432,
                  finalStrictResults=dict(selected=2,matched=2,mismatched=0,unresolved=0,originalMissing=0),
                  qualification=qualifications,coordination=coordination,acceptedClasses=ref(OWN/'accepted-classes.json'),
                  checks=ref(OWN/'evidence/checks.json'),noGit=True,noDelegation=True,noNetwork=True,
                  noBackgroundWrites=True,coordinatorAdmissionPending=True,
                  reviewToolSetupFailure='Initial python launcher was unavailable (exit 1); py -3 used for static review. No target measurement attempted.')
    md = ('# Independent HUD modules v9 review — 03/15\n\n'
          'Supported for coordinator admission: **2 adapted classes, 0 ordinary classes, 1 complete 2D Items source unit**. '
          'Both original identities are absent from the immutable 598-class admitted baseline. Bossbar remains excluded in full; Audio Subtitles remains excluded before compilation.\n\n'
          'Independent static checks read and hash all 221 sealed inventory artifacts, expand and hash all 80 build archive members, '
          'bind 35 actual saved native receipts to argv, numeric exits, streams and driver revisions, and check all eight complete strict reports against archived stage bytes. '
          'The separately preregistered final subset has actual compiler exit 0, one actual source snapshot and exactly two emitted classes. '
          'Final named and pruned full reports each have 2 MATCH, 0 MISMATCH, 0 unresolved and 0 missing. '
          'The source bridge includes exact upstream/snapshot hashes, all repaired source versions, the full saved patch and actual compiler input.\n\n'
          'The original archive and frozen oracle hashes match the campaign constants. Original ZIP enumeration and NestMembers prove the complete two-class owner closure. '
          'Native inverse/name audit rows bind every archived stage; an independent declaration parser checks four unique genuine synthetic mappings. '
          'Both named/pruned payloads are byte-identical and both native frame rows report zero changes. '
          'All 17,432 original-to-dependency-view class audit rows and all 17,428 filtered dependency members were checked; '
          '149 genuine external donor entries were compared byte-for-byte. Ordered classpaths exclude selected canonical and temporary implementations and have zero duplicate class owners.\n\n'
          'This review ran **zero compilers, zero oracle measurements and zero transforms**, and never loaded or executed target code. '
          'It independently inspects saved native evidence; no old measurement was replayed. '
          'The machine-readable ledger supplies exact source, candidate/original, archive/member, compiler, report and native audit references.\n\n'
          'Qualifications remain attached to every admission through the ledger:\n\n' +
          '\n'.join('- '+q for q in qualifications) + '\n\n'
          'The prior .gitignore exception and failed initial finalizer remain historical evidence with unknown attribution. '
          'Late observations remain late; current endpoint hashes do not reconstruct earlier protection. '
          'The old 453-class launch figure is superseded by the pinned 598-class admission baseline. '
          'No runtime, rendering, JVM verification, original text or whole-client readiness claim is made.\n\n'
          'Writes are restricted to this new review tree. No Git, delegation, network or background writers. '
          'Terminal inventory excludes only itself; its SHA is returned in the handoff.\n')
    (OWN/'RESULT.md').write_text(md,encoding='utf-8')
    write('result.json',result)
    terminal = []
    for row in list(observations.values()):
        p = pathlib.Path(row['resolvedPath'])
        b = p.read_bytes()
        assert sha(b) == row['sha256'], ('current endpoint drift',str(p))
        terminal.append(dict(row,terminalSha256=sha(b),unchangedDuringRecordedReview=True))
    write('protected-hashes.json',dict(schema='independent-review-current-endpoint-protection-v1',checkedUtc=now(),
                                     timingQualification='Observations start during this review; not historical first-use proof. Early interactive reads preceded durable script pins.',
                                     files=terminal,filesChecked=len(terminal),changed=[],historicalIgnoreException=protection['changedProtectedFiles']))
    files = []
    for p in sorted(OWN.rglob('*')):
        if p.is_file() and p.name != 'inventory.json':
            b = p.read_bytes()
            files.append(dict(path=label(p),sha256=sha(b),bytes=len(b)))
    write('inventory.json',dict(schema='review-hud-modules-v9-terminal-inventory-v1',sealedUtc=now(),
                                selfExcludedOnly=True,artifactCount=len(files),files=files))
    inventory_sha = sha((OWN/'inventory.json').read_bytes())
    print(json.dumps(dict(status=ledger['status'],ordinary=0,adapted=2,sourceUnits=1,checks=len(checks),
                          artifactCount=len(files),inventorySha256=inventory_sha,nativeMeasurementsReplayed=0)))


if __name__ == '__main__':
    main()
