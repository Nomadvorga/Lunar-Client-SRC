"""Collect completed measurements; seal last. Never compiles target sources or reruns oracle."""
import collections
import difflib
import json
from pathlib import Path
import shutil
import sys
import zipfile
import run as r

def load(path): return json.loads(Path(path).read_text(encoding='utf-8'))
def copy(src, dst):
    dst = Path(dst)
    assert not dst.exists(), dst
    dst.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(src, dst)

def collect():
    stages = {'raw': r.BUILD / 'trial-03-adapted/coordinator/classes',
              'restored': r.BUILD / 'restored/classes', 'named': r.BUILD / 'named-classes',
              'final': r.BUILD / 'pruned-classes'}
    strict = load(r.EV / 'strict-final-all-seven.json')
    assert (strict['selected'], strict['matched'], strict['mismatched'], strict['unresolved'], strict['original_missing']) == (7,4,2,1,0)
    assert not strict['selected_scope_matches'] and not strict['errors']
    final = load(r.EV / 'final-uncapped-facts.json')
    original_facts = load(r.EV / 'restored-facts-and-name-correspondence.json')
    named = load(r.EV / 'named-uncapped-facts.json')
    named_by = {x['entry']: x for x in named['classes']}
    raw_by = {x['entry']: x for x in original_facts['classes']}
    rows = []
    for obj in final['classes']:
        entry = obj['entry']
        data = obj['canonical']
        row = {'entry': entry, 'strictStatus': next(x['status'] for x in strict['results'] if x['entry']==entry),
               'restoredDifferences': raw_by[entry]['canonical'].get('differenceCount'),
               'namedDifferences': named_by[entry]['canonical'].get('differenceCount'),
               'finalDifferences': data.get('differenceCount'), 'parserBlocker': data.get('error')}
        if data['parsed']:
            row['categories'] = dict(collections.Counter(
                'original-only' if x['candidate'] is None else 'candidate-only' if x['original'] is None else
                'stack-map' if x['fact'].endswith('/StackMapTable') else
                'instruction' if '/Code/instruction/' in x['fact'] else x['fact']
                for x in data['differences']))
            row['differences'] = data['differences']
        rows.append(row)
    r.dump(r.EV / 'residual-handoff.json', {'schema':'config-v4-residual-handoff-v1', 'classes':rows,
        'noFourthSourceTrial':True, 'sourceCandidatesForNextCycleOnly':[
            'Store: Set-typed captured variable instead of raw LinkedHashSet; descriptor and invokeinterface both differ.',
            'Dispatcher: split assignment from null condition (astore/aload rather than dup/astore).',
            'Dispatcher: List-typed aggregation instead of ArrayList declaration.',
            'Dispatcher: positive predicate guard to match ifeq branch and return/goto order.',
            'Deduplicated true predicates need source/compiler-level investigation; no one-to-many name restoration.',
            'Context: unchanged oracle rejects original RuntimeInvisibleTypeAnnotations; real annotation declarations differ.'
        ]})
    for stage, directory in stages.items():
        archive = r.EV / 'class-bytes' / (stage + '-all-seven.zip')
        archive.parent.mkdir(parents=True, exist_ok=True)
        assert not archive.exists()
        files = sorted(directory.rglob('*.class'))
        assert len(files)==7
        with zipfile.ZipFile(archive, 'x', compression=zipfile.ZIP_DEFLATED) as out:
            for path in files:
                info = zipfile.ZipInfo(path.relative_to(directory).as_posix(), date_time=(2026,11,29,0,0,0))
                info.compress_type = zipfile.ZIP_DEFLATED
                out.writestr(info, path.read_bytes())
    for trial in ['trial-01-plain','trial-02-lookup','trial-03-adapted']:
        for name in ['compiler.args','compile.log','javac-version.log','compiler-worker.args','compiler-worker-build.log']:
            source = r.BUILD / trial / 'coordinator' / name
            if source.is_file():copy(source,r.EV / 'compiler' / trial / name)
    for source, dest in [
        (r.BUILD / 'namespace-view/summary.json', r.EV / 'namespace-view-summary.json'),
        (r.BUILD / 'restored/summary.json', r.EV / 'type-restoration-summary.json'),
        (r.BUILD / 'restored/audit.jsonl', r.EV / 'type-restoration-audit.jsonl'),
        (r.BUILD / 'names-audit.json', r.EV / 'names-audit.json'),
        (r.BUILD / 'pruning.json', r.EV / 'pruning.json'),
        (r.BUILD / 'prune-input.tsv', r.EV / 'prune-input.tsv')]:copy(source,dest)
    selected = {o + '.class' for o in r.SELECTED} | {r.DISPATCH + '$1.class'}
    selected |= {x['original'] + '.class' for x in load(r.OWN / 'adapted/namespace.json')['aliases']}
    lines = []
    for line in (r.BUILD / 'namespace-view/audit.jsonl').read_text(encoding='utf-8').splitlines():
        item = json.loads(line)
        if item['inputEntry'] in selected:lines.append(line)
    r.write(r.EV / 'namespace-view-selected-audit.jsonl', '\n'.join(lines)+'\n')
    r.command('original-anonymous-javap', [r.J17 / 'javap.exe','-v','-p','-c','-s','-classpath',r.ORIGINAL,
        (r.DISPATCH+'$1').replace('/','.')])
    for i, path in enumerate(sorted(stages['final'].rglob('*.class'))):
        r.command(f'final-{i:02}-javap', [r.J17 / 'javap.exe','-v','-p','-c','-s',path])
    pruning = load(r.BUILD / 'pruning.json')
    blocks = set(original_facts['ambiguousCandidateHelpersBlocked'])
    effective = []
    for item in original_facts['correspondence']:
        row = dict(item)
        key = row['owner']+'.'+row['candidate']['name']+row['candidate']['descriptor']
        if key in blocks:row['effectiveDecision']='BLOCKED_ONE_TO_MANY'
        elif not row['exactDescriptorAndAccess']:row['effectiveDecision']='BLOCKED_DESCRIPTOR_OR_ACCESS'
        else:row['effectiveDecision']='NAME_ONLY_RULE_APPLIED'
        effective.append(row)
    r.dump(r.EV / 'effective-name-decisions.json', {'mappingRuleCount':3,'decisions':effective,
        'note':'Per-site preliminary decisions in the original export are overridden by its final ambiguousCandidateHelpersBlocked set.',
        'actualMapping':r.relative(r.OWN / 'adapted/names.tsv')})
    r.dump(r.EV / 'cycle-summary.json', {'schema':'config-v4-summary-v1','sourceExperiments':3,
        'distinctOriginalSources':6,'physicalTargetSourceFiles':12,'allEmittedClasses':7,
        'plain':{'status':'COMPILE_FAILED','diagnostics':57,'emitted':0},
        'lookup':{'status':'COMPILE_FAILED','compilerInternalException':'ClassCastException in TransTypes.visitApply','emitted':0},
        'adapted':{'rawMatched':3,'finalMatched':4,'finalMismatched':2,'finalUnresolved':1,
                   'originalMissing':0,'selectedScopeMatches':False,'ordinaryLedgerContribution':0},
        'nameRules':3,'ambiguousHelpersBlocked':2,'descriptorMismatchBlocked':1,
        'framePolicy':'uniform-compact-v1','changedFrames':sum(x['changed_frames'] for x in pruning['classes']),
        'prunedSlots':sum(x['pruned_slots'] for x in pruning['classes']),
        'allEmittedPreserved':True,'sourceOrRuntimeIdentityProven':False,'managerRetried':False,
        'strictPolicy':strict['policy'],'originalJarSha256':r.ORIGINAL_SHA,
        'results':[{k:v for k,v in row.items() if k in ['entry','strictStatus','restoredDifferences','namedDifferences','finalDifferences','parserBlocker']} for row in rows]})
    print(json.dumps(load(r.EV / 'cycle-summary.json'),indent=2))

def contracts():
    data = load(r.EV / 'final-uncapped-facts.json')
    classes = []
    for cls in data['classes']:
        canonical = cls['canonical']
        if not canonical['parsed']:continue
        a, b = canonical['originalFacts'], canonical['candidateFacts']
        methods = sorted({key.rsplit('/declaration',1)[0] for key in a if key.startswith('method/') and key.endswith('/declaration')})
        rows = []
        for prefix in methods:
            left = {k:v for k,v in a.items() if k.startswith(prefix+'/')}
            right = {k:v for k,v in b.items() if k.startswith(prefix+'/')}
            rows.append({'method':prefix,'originalInstructions':sum('/Code/instruction/' in k for k in left),
                'originalFactCount':len(left),'candidateFactCount':len(right),'everyMethodFactExact':left==right,
                'differingFactKeys':[k for k in sorted(left.keys() | right.keys()) if left.get(k)!=right.get(k)]})
        classes.append({'entry':cls['entry'],'methods':rows})
    r.dump(r.EV / 'exact-method-contracts.json', {'diagnosticOnly':True,'strictWholeClassDecisionsUnchanged':True,'classes':classes})
    final_source = (r.OWN / 'ConfigV4Evidence.java').read_text(encoding='utf-8')
    second = final_source.replace('"ambiguousCandidateHelpersBlocked",List.copyOf(blocked)', '"ambiguousCandidateHelpersBlocked",blocked')
    first = second.replace('Map<String,String> rules=new TreeMap<>();Set<String> blocked=new TreeSet<>();','Map<String,String> rules=new TreeMap<>();')
    first = first.replace('''                        String ruleKey=b.name+"."+key(fm);
                        if(!blocked.contains(ruleKey)) {
                            String prior=rules.putIfAbsent(ruleKey,rule);
                            if(prior!=null&&!prior.equals(rule)) {rules.remove(ruleKey);blocked.add(ruleKey);}
                        }''','''                        String prior=rules.putIfAbsent(b.name+"."+key(fm),rule);
                        if(prior!=null&&!prior.equals(rule))throw new IllegalStateException("ambiguous correspondence");''')
    first = first.replace('"ambiguousCandidateHelpersBlocked",blocked,','')
    # The reconstructed first version lacked the blocked-set field and its line prefix.
    first = first.replace('            "correspondence",correspondence,', '            "correspondence",correspondence,')
    patch = ''.join(difflib.unified_diff(first.splitlines(True),second.splitlines(True),fromfile='diagnostic-v1.java',tofile='diagnostic-v2.java'))
    patch += ''.join(difflib.unified_diff(second.splitlines(True),final_source.splitlines(True),fromfile='diagnostic-v2.java',tofile='ConfigV4Evidence.java'))
    r.write(r.EV / 'diagnostic-tool-repairs.patch', patch)
    r.dump(r.EV / 'diagnostic-tool-failures.json', {'targetSourceCompilationsAdded':0,'sharedToolsEdited':False,
        'failures':[
            {'receipt':'commands/metadata-name-correspondence.json','result':'Rejected ambiguous one-to-many candidate helper names before any output was written.'},
            {'receipt':'commands/metadata-name-correspondence-02.json','result':'Mapping written; JSON serialization rejected Set. Recovered with List.copyOf, fresh output and byte-identity check against retained mapping.'}],
        'successfulReceipt':'commands/metadata-name-correspondence-03.json','sourceRepairs':'diagnostic-tool-repairs.patch',
        'completedTargetCompilesOrOracleChecksRepeated':False})

def checks():
    protected = load(r.EV / 'protected-before.json')
    # Resume the completed hash observation; never replace the original baseline.
    after = load(r.EV / 'protected-after-observed.json')
    delta = load(r.EV / 'protected-delta.json')
    before_by = {item['path']:item for item in protected}
    after_by = {item['path']:item for item in after}
    assert len(protected)==len(after)==264 and before_by.keys()==after_by.keys()
    changed = [path for path in before_by if before_by[path]!=after_by[path]]
    unused_drift = 'fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java'
    assert changed==[unused_drift] and not delta['missing']
    assert delta['changed']==[{'before':before_by[unused_drift],'after':after_by[unused_drift]}]
    assert all(before_by[path]==after_by[path] for path in before_by if path!=unused_drift)
    assert after_by[r.relative(r.ORIGINAL)]['sha256']==r.ORIGINAL_SHA
    source = load(r.EV / 'source-provenance.json')
    assert len(source['selectedOriginalOwners'])==6
    targets = list((r.OWN/'plain/sources').rglob('*.java'))+list((r.OWN/'adapted/sources').rglob('*.java'))
    assert len(targets)==12
    for owner in r.SELECTED:
        assert r.sha(r.RAW/(owner+'.java'))==r.sha(r.OWN/'plain/sources'/(owner+'.java'))
    reports = [load(r.EV / ('trial-'+label+'.json')) for label in ['01-plain','02-lookup','03-adapted']]
    assert all(x['compiler_version']=='javac 17.0.19' for x in reports)
    assert all(x['generated_class_entries']==[] for x in reports[:2])
    emitted=set(reports[2]['generated_class_entries'])
    assert len(emitted)==7
    for label in ['strict-restored','strict-named','strict-final-all-seven','strict-named-to-pruned-preservation']:
        report=load(r.EV/(label+'.json'))
        assert report['selected']==7 and {x['entry'] for x in report['results']}==emitted
        assert report['original_missing']==0 and not report['errors']
        if label!='strict-named-to-pruned-preservation':assert report['original_jar_sha256']==r.ORIGINAL_SHA
    names=load(r.EV/'names-audit.json')
    assert names['mappingCount']==3 and names['selected']==7
    assert all(x['candidateInverseSerializationEqual'] for x in names['classes'])
    pruning=load(r.EV/'pruning.json')
    assert pruning['protected_inputs_unchanged']
    assert all(x['only_stackmap_attribute_bytes_and_lengths_changed'] and x['idempotent'] for x in pruning['classes'])
    assert pruning['input_sha256_before']==pruning['input_sha256_after']
    view=load(r.EV/'namespace-view-summary.json')
    assert view['classEntries']==17432 and view['allForwardInverseCanonicalIdentity']
    assert view['omittedClassEntries']==view['singleBitFlagChanges']==0
    for file in sorted((r.EV/'commands').glob('*.json')):
        command=load(file)
        assert r.sha(r.ROOT/command['log'])==command['logSha256']
        assert not any('TypeAnnotationAudit' in arg for arg in command['command'])
    invoked_sources = ['OriginalRoundtrip.java','CompilationNamespaceView.java',
                       'RestoreSyntheticMethodNames.java','PruneDeadFrameLocals.java','RecoveredClassVerifier.java']
    assert all('TypeAnnotationAudit' not in (r.TOOLS/name).read_text(encoding='utf-8') for name in invoked_sources)
    for stage, directory in [('raw',r.BUILD/'trial-03-adapted/coordinator/classes'),('restored',r.BUILD/'restored/classes'),
                             ('named',r.BUILD/'named-classes'),('final',r.BUILD/'pruned-classes')]:
        with zipfile.ZipFile(r.EV/'class-bytes'/(stage+'-all-seven.zip')) as archive:
            assert set(archive.namelist())==emitted
            for name in emitted:assert archive.read(name)==(directory/name).read_bytes()
    doc=r.ROOT/'fabric-mod/docs/deobfuscation/roundtrip/config-v4.md'
    assert doc.is_file()
    r.dump(r.EV/'protected-after.json', after)
    r.dump(r.EV/'finalization-recovery.json', {
        'initialChecksResult':'FAIL: Protected input changed, before any final validation or inventory was written.',
        'protectedHashObservation':'protected-after-observed.json','protectedDelta':'protected-delta.json',
        'baselineReplaced':False,'driftedFileEditedOrRestoredByConfigV4':False,
        'unusedSharedSource':unused_drift,'observedUnchangedProtectedFiles':263,
        'allRecordedCommandsExcludeDriftedTool':True,'invokedSharedSourcesDoNotReferenceDriftedTool':True,
        'targetCompilesOrOracleChecksRepeated':False,'protectedSetEqualityPassed':False})
    r.dump(r.EV/'validation.json', {'status':'OUTPUT_CHECKS_PASS_PROTECTED_SET_EQUALITY_FAIL',
        'protectedInputFiles':len(protected),'protectedInputsUnchanged':False,
        'unchangedProtectedFiles':263,'measuredInputsUnchanged':True,
        'unrelatedSharedSourceDrift':unused_drift,'protectedDelta':'protected-delta.json',
        'sourceExperiments':3,'distinctOriginalOwners':6,'physicalTargetSources':12,'allEmittedSetsExactlySeven':True,
        'durableClassArchivesByteIdentical':True,'allCommandLogsPinned':True,'unchangedStrictPolicy':True,
        'noManagerTrial':True,'noGitNetworkGradleTargetExecutionOrSubagents':True,
        'sourceFiles':r.hashes(targets),'finalEvidenceToolSource':r.hashes([r.OWN/'ConfigV4Evidence.java'])})
    r.dump(r.EV/'build-artifacts.json', {'buildRoot':r.relative(r.BUILD),'files':r.hashes(p for p in r.BUILD.rglob('*') if p.is_file())})
    print('CHECKS COMPLETE: output checks pass; 263/264 protected files unchanged; unused TypeAnnotationAudit.java drift retained explicitly.',flush=True)

def seal():
    assert (r.EV/'validation.json').is_file() and (r.EV/'build-artifacts.json').is_file()
    inventory=r.EV/'final-sha-inventory.json'
    files=[p for p in r.OWN.rglob('*') if p.is_file() and p!=inventory]
    files += [r.MANIFEST,r.ROOT/'fabric-mod/docs/deobfuscation/roundtrip/config-v4.md']
    entries=r.hashes(files)
    r.dump(inventory,{'schema':'config-v4-final-sha-inventory-v1','selfExcluded':True,
        'lastAuthoredWrite':True,'scope':'Owned sources/scripts/doc/manifest/evidence; build artifacts indexed by evidence/build-artifacts.json',
        'protectedSetEqualityPassed':False,'validation':'validation.json','protectedDelta':'protected-delta.json',
        'fileCount':len(entries),'files':entries})
    saved = load(inventory)
    assert saved['files']==entries and saved['fileCount']==len(entries)
    assert all((r.ROOT/item['path']).stat().st_size==item['bytes'] and r.sha(r.ROOT/item['path'])==item['sha256'] for item in entries)
    print('SEALED AND READ-BACK VERIFIED',r.relative(inventory),r.sha(inventory),'files='+str(len(entries)),flush=True)

if __name__ == '__main__':globals()[sys.argv[1]]()
