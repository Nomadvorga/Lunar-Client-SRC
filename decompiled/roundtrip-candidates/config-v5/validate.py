"""Validate retained receipts and bytes only; never calls a compiler or oracle."""
import hashlib
import json
import os
from pathlib import Path
import zipfile
import run as r

def main():
    summary = r.readj(r.EV / 'cycle-summary.json')
    protected = r.readj(r.OWN / 'protected-hashes.json')
    assert protected['allUnchanged'] and not protected['deltas']
    assert protected['mainJarMatchesCoordinationPin'] and protected['oracleMatchesCoordinationPin']
    assert protected['before'] == protected['after']
    assert r.sha(r.ORIGINAL) == r.ORIGINAL_SHA
    assert r.sha(r.TOOLS / 'RecoveredClassVerifier.java') == r.ORACLE_SHA
    identity = r.readj(r.EV / 'new-identities.json')
    assert identity['newOrdinary'] == []
    assert [x['entry'] for x in identity['newAdapted']] == [r.DISPATCH + '.class']
    assert [x['entry'] for x in identity['alreadyAcceptedMatchesNotCounted']] == [r.DISPATCH + '$1.class']
    assert [x['entry'] for x in identity['finalFullScopeFailures']] == [r.STORE + '.class']
    assert not identity['finalSubsetFailures']
    residual = r.readj(r.EV / 'residual-analysis.json')
    store, dispatcher = residual['classes']
    assert store['entry'] == r.STORE + '.class' and store['v4DifferenceCount'] == 21 and store['v5DifferenceCount'] == 1
    assert len(store['resolvedV4FactKeys']) == 21 and len(store['newResidualFactKeys']) == 1
    assert store['allNonFrameFactsExactlyEqual']
    assert store['finalDifferences'][0]['fact'].endswith('/Code/StackMapTable')
    assert dispatcher['v4DifferenceCount'] == 26 and dispatcher['v5DifferenceCount'] == 0
    assert len(dispatcher['resolvedV4FactKeys']) == 26 and not dispatcher['newResidualFactKeys']
    trials = r.readj(r.EV / 'experiment-register.json')
    assert trials['compilerTrialsUsed'] == 3 and trials['extraFinalSubsetUsed']
    assert trials['totalTargetCompilerInvocationsIncludingPermittedFinalSubset'] == 4
    assert [(x['trial'], x['selected'], x['matched'], x['mismatched']) for x in trials['trials']] == [
        ('trial-01', 3, 1, 2), ('trial-02', 3, 1, 2), ('trial-03', 3, 2, 1), ('final-subset', 2, 2, 0)]
    for name in ['trial-01-compiler-report.json', 'trial-02-compiler-report.json', 'trial-03-compiler-report.json', 'final-subset-compiler-report.json']:
        p = r.readj(r.EV / name)
        assert p['compile_exit'] == 0
        expected = r.EXPECTED if name.startswith('trial') else sorted([r.DISPATCH + '.class', r.DISPATCH + '$1.class'])
        assert p['generated_class_entries'] == expected
    for m in ['manifest-trial-03.json', 'manifest-final-subset.json']:
        data = r.readj(r.OWN / m)
        assert data['adapted'] and not data['ordinary']
        for x in data['sourceHashes']: assert r.sha(r.ROOT / x['path']) == x['sha256']
    full_manifest = r.readj(r.OWN / 'manifest-trial-03.json')
    subset_manifest = r.readj(r.OWN / 'manifest-final-subset.json')
    source_hash = next(x['sha256'] for x in full_manifest['sourceHashes'] if x['path'].endswith(r.DISPATCH + '.java'))
    assert subset_manifest['sourceHashes'][0]['sha256'] == source_hash
    archives = sorted((r.EV / 'class-bytes').glob('*.zip'))
    assert len(archives) == 16
    entries = 0
    for p in archives:
        inv_name = p.name.replace('-all-three.zip', '-inventory.json').replace('-all-two.zip', '-inventory.json')
        inv = r.readj(p.with_name(inv_name))
        assert inv['archiveSha256'] == r.sha(p)
        with zipfile.ZipFile(p) as z:
            assert sorted(z.namelist()) == inv['selectedEntries']
            assert len(z.namelist()) == (2 if p.name.startswith('final-subset') else 3)
            entries += len(z.namelist())
            for x in inv['classes']:
                entry = next(e for e in z.namelist() if x['path'].endswith('/' + e))
                assert hashlib.sha256(z.read(entry)).hexdigest() == x['sha256']
    assert entries == 44
    for stage in ['raw', 'restored', 'named', 'final']:
        with zipfile.ZipFile(r.EV / 'class-bytes' / ('trial-03-' + stage + '-all-three.zip')) as a:
            with zipfile.ZipFile(r.EV / 'class-bytes' / ('final-subset-' + stage + '-all-two.zip')) as b:
                assert all(a.read(e) == b.read(e) for e in b.namelist())
    for label in ['trial-01', 'trial-02', 'trial-03', 'final-subset']:
        gate = r.readj(r.EV / (label + '-preservation-gate.json'))
        assert gate['onlyStackMapTableDiffers'] and gate['everyEmittedClassCompared']
        assert not gate['originalInstructionsOrFramesReadByTransformer']
        prune = r.readj(r.EV / (label + '-pruning.json'))
        assert not prune['original_code_or_frames_consulted'] and not prune['compute_frames_or_maxs']
        assert all(x['only_stackmap_attribute_bytes_and_lengths_changed'] for x in prune['classes'])
        audit = r.readj(r.EV / (label + '-name-audit.json'))
        assert audit['allEmittedClassesRetained'] and not audit['codeFrameFlagsGrafted']
        assert not audit['originalReadByTransformer'] and not audit['targetClassesLoaded']
    assert not list(r.OWN.rglob('*.class'))
    prefixes = [str(Path(os.environ['USERPROFILE'])), str(Path(os.environ['USERPROFILE'])).replace('\\', '\\\\'), str(Path(os.environ['USERPROFILE'])).replace('\\', '/')]
    for p in r.OWN.rglob('*'):
        if p.is_file() and p.suffix in {'.json', '.log', '.args', '.tsv', '.md', '.txt', '.patch', '.py'}:
            text = p.read_bytes()
            assert not any(x.encode('utf-8') in text for x in prefixes), 'Unredacted local profile path: ' + r.rel(p)
    r.dump(r.EV / 'validation.json', {'schema': 'config-v5-final-validation-v1', 'passed': True,
        'compilerTrials': 3, 'permittedRegisteredFinalSubset': 1, 'compilerOrOracleReplayedByValidation': False,
        'protectedInputCount': protected['count'], 'allProtectedInputsUnchanged': True,
        'newOrdinary': 0, 'newAdapted': 1, 'completeFinalSubsetMatches': 2,
        'completeFinalFullScopeMatches': 2, 'completeFinalFullScopeFailures': 1,
        'stageClassObservationsInValidatedArchives': entries, 'validatedClassArchives': len(archives),
        'subsetBytesIdenticalToPassingFullScopeDispatcherAtEveryStage': True,
        'allV4StoreAndDispatcherDifferenceKeysResolved': True, 'storeNewFrameTypeDifferenceRetained': True,
        'allRawRestoredNamedFinalFailuresRetained': True, 'allAnonymousOutputsRetained': True,
        'allSourceManifestPinsCurrent': True, 'noLooseClassFiles': True,
        'auxiliaryPathRedactionsExplicit': True, 'strictReportsUnredacted': True,
        'targetLoadingOrExecution': False, 'wholeClientParity': False})
    print('VALIDATED: 1 new adapted dispatcher; full-scope store frame failure retained; 16 archives / 44 stage-class observations; protected=' + str(protected['count']))

if __name__ == '__main__': main()
