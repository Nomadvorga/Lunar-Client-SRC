"""Collect existing v5 evidence and seal it. No compiler/oracle replay."""
from pathlib import Path
import hashlib
import json
import os
import shutil
import zipfile
import run as r

def redact_local_profile_paths():
    # Only evidence text is redacted. Strict reports and candidate bytecode have
    # no such paths. The untouched tool-produced reports stay in ignored build;
    # their exact hashes are preserved alongside the path-redacted durable copy.
    root = str(Path(os.environ['USERPROFILE']))
    variants = [root.replace('\\', '\\\\'), root, root.replace('\\', '/')]
    changed = []
    for p in sorted(r.OWN.rglob('*')):
        if not p.is_file() or p.suffix not in {'.json', '.log', '.args', '.tsv', '.md', '.txt', '.patch', '.py'}: continue
        original = p.read_bytes()
        try: text = original.decode('utf-8')
        except UnicodeDecodeError: continue
        redacted = text
        for v in variants: redacted = redacted.replace(v, '%USERPROFILE%')
        if redacted == text: continue
        p.write_text(redacted, encoding='utf-8', newline='\n')
        changed.append({'path': r.rel(p), 'rawToolReportSha256': hashlib.sha256(original).hexdigest(),
            'durablePathRedactedSha256': r.sha(p), 'onlyChange': 'Replace local user-profile prefix in paths with %USERPROFILE%.'})
    r.dump(r.EV / 'evidence-path-redactions.json', {'schema': 'config-v5-evidence-path-redactions-v1',
        'selectedStrictReportsChanged': False, 'candidateClassBytesChanged': False,
        'records': changed})

def compress_text_tree(source, output, suffixes):
    files = [p for p in source.rglob('*') if p.is_file() and p.suffix in suffixes]
    output.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(output, 'x', compression=zipfile.ZIP_DEFLATED) as z:
        for p in sorted(files): z.write(p, p.relative_to(source).as_posix())
    return {'archive': r.rel(output), 'sha256': r.sha(output),
            'entries': [{'path': p.relative_to(source).as_posix(), 'sha256': r.sha(p), 'bytes': p.stat().st_size} for p in sorted(files)]}

def main():
    assert not (r.OWN / 'inventory.json').exists()
    redact_local_profile_paths()
    ordinary = r.readj(r.BASE / 'cumulative-ledger.json')['structurally_matched_entries_any_batch']
    adapted = [x['entry'] for x in r.readj(r.BASE / 'adapted-class-index.json')['classes']]
    assert len(ordinary) == 155 and len(adapted) == 23 and not set(ordinary).intersection(adapted)
    trials = []
    final_paths = sorted(r.EV.glob('trial-*-strict-final-all-three.json'))
    subset_path = r.EV / 'final-subset-strict-final-all-two.json'
    if subset_path.exists(): final_paths.append(subset_path)
    for p in final_paths:
        label = p.name.split('-strict-final-all-')[0]
        report = r.readj(p)
        facts = r.readj(r.EV / (label + '-final-uncapped-facts.json'))
        expected = r.EXPECTED if label.startswith('trial-') else sorted([r.DISPATCH + '.class', r.DISPATCH + '$1.class'])
        assert sorted(x['entry'] for x in report['results']) == expected
        assert sorted(x['entry'] for x in facts['classes']) == expected
        trials.append({'trial': label, 'report': r.rel(p), 'reportSha256': r.sha(p),
            'selected': report['selected'], 'matched': report['matched'], 'mismatched': report['mismatched'],
            'unresolved': report['unresolved'], 'original_missing': report['original_missing'],
            'selectedScopeMatches': report['selected_scope_matches'], 'errors': report['errors'],
            'results': [{**x, 'uncappedDifferenceCount': next(f['canonical'].get('differenceCount') for f in facts['classes'] if f['entry'] == x['entry'])} for x in report['results']]})
    compiler_trials = [x for x in trials if x['trial'].startswith('trial-')]
    subset = [x for x in trials if x['trial'] == 'final-subset']
    assert len(compiler_trials) <= 3 and compiler_trials and len(subset) <= 1
    selected = trials[-1]
    successes = [x for x in selected['results'] if x['status'] == 'MATCH']
    new = [x for x in successes if x['entry'] not in set(ordinary + adapted)]
    duplicate = [x for x in successes if x['entry'] in set(ordinary + adapted)]
    failures = []
    observations = []
    strict_paths = sorted(r.EV.glob('trial-*-strict-*.json')) + sorted(r.EV.glob('final-subset-strict-*.json'))
    for p in strict_paths:
        if 'preservation' in p.name: continue
        report = r.readj(p)
        expected = r.EXPECTED if p.name.startswith('trial-') else sorted([r.DISPATCH + '.class', r.DISPATCH + '$1.class'])
        assert report['selected'] == len(expected) and sorted(x['entry'] for x in report['results']) == expected
        observations.append({'report': r.rel(p), 'sha256': r.sha(p), 'selected': report['selected'],
            'matched': report['matched'], 'mismatched': report['mismatched'], 'unresolved': report['unresolved'],
            'original_missing': report['original_missing'], 'errors': report['errors'],
            'selected_scope_matches': report['selected_scope_matches']})
        failures += [{'report': r.rel(p), 'reportSha256': r.sha(p), **x} for x in report['results'] if x['status'] != 'MATCH']
    r.dump(r.EV / 'all-selected-failure-observations.json', {'schema': 'config-v5-all-selected-failures-v1',
        'allStagesIncluded': True, 'preservationComparisonsExcludedFromOriginalFailureCounts': True,
        'observations': observations, 'failures': failures})
    r.dump(r.EV / 'new-identities.json', {'schema': 'config-v5-identity-dedup-v1',
        'baselineInputs': r.hashes([r.BASE / 'cumulative-ledger.json', r.BASE / 'adapted-class-index.json']),
        'baselineOrdinaryCount': 155, 'baselineNonoverlappingAdaptedCount': 23,
        'newOrdinary': [], 'newAdapted': new, 'alreadyAcceptedMatchesNotCounted': duplicate,
        'finalSubsetFailures': [x for x in selected['results'] if x['status'] != 'MATCH'],
        'finalFullScopeFailures': [x for x in compiler_trials[-1]['results'] if x['status'] != 'MATCH'],
        'fullSelectedScope': r.EXPECTED, 'finalReport': selected['report'],
        'finalReportSha256': selected['reportSha256']})
    v4 = r.readj(r.EV / 'v4-carried-evidence/final-uncapped-facts.json')
    latest = r.readj(r.EV / (compiler_trials[-1]['trial'] + '-final-uncapped-facts.json'))
    residuals = []
    for owner in r.SELECTED:
        entry = owner + '.class'
        old = next(x for x in v4['classes'] if x['entry'] == entry)['canonical']
        now = next(x for x in latest['classes'] if x['entry'] == entry)['canonical']
        oldkeys = {x['fact'] for x in old['differences']}
        newkeys = {x['fact'] for x in now['differences']}
        residuals.append({'entry': entry, 'v4DifferenceCount': old['differenceCount'],
            'v5DifferenceCount': now['differenceCount'], 'originalFactCount': now['originalFactCount'],
            'candidateFactCount': now['candidateFactCount'], 'finalDifferences': now['differences'],
            'resolvedV4FactKeys': sorted(oldkeys - newkeys), 'newResidualFactKeys': sorted(newkeys - oldkeys),
            'allNonFrameFactsExactlyEqual': all(x.endswith('/Code/StackMapTable') for x in newkeys)})
    r.dump(r.EV / 'residual-analysis.json', {'schema': 'config-v5-residual-analysis-v1',
        'classes': residuals, 'originalFramesOrCodeGrafted': False,
        'storeStopReason': 'Remaining Set versus LinkedHashSet live local frame type; existing liveness pruning cannot refine reference types. Installed javac derives frame types from declared local-symbol types. No proved source-only repair demonstrated within the bounded experiments.'})
    cmd_receipts = [r.readj(p) for p in sorted((r.EV / 'commands').glob('*.json'))]
    r.dump(r.EV / 'experiment-register.json', {'schema': 'config-v5-experiments-v1',
        'sourceTrialBudget': 3, 'compilerTrialsUsed': len(compiler_trials), 'extraFinalSubsetUsed': bool(subset),
        'totalTargetCompilerInvocationsIncludingPermittedFinalSubset': len(trials),
        'trials': trials, 'allCommandReceipts': [{'receipt': r.rel(p), 'sha256': r.sha(p), 'exit': r.readj(p)['exit']} for p in sorted((r.EV / 'commands').glob('*.json'))],
        'oldExperimentsOrFixturesReplayed': False, 'targetClassesLoadedOrExecuted': False,
        'dependencyDownloads': False, 'GitOrDelegationUsed': False})
    namespace_receipt = compress_text_tree(r.BUILD / 'namespace-view', r.EV / 'namespace-view-audits.zip', {'.json', '.jsonl'})
    r.dump(r.EV / 'namespace-view-audit-archive.json', namespace_receipt)
    # Copy any compiler auxiliary text not already collected. No loose class files.
    r.dump(r.EV / 'isolated-build-inventory.json', {'ignoredGeneratedBuildOnly': True,
        'durableCopiesAreExplicitlyListedElsewhere': True,
        'files': r.hashes([p for p in r.BUILD.rglob('*') if p.is_file()])})
    before = r.readj(r.EV / 'protected-before.json')
    after = []
    for x in before:
        text = x['path'].replace('%USERPROFILE%', os.environ['USERPROFILE'])
        p = Path(text)
        if not p.is_absolute(): p = r.ROOT / p
        after.append({'path': x['path'], 'sha256': r.sha(p), 'bytes': p.stat().st_size})
    deltas = [{'path': a['path'], 'before': a['sha256'], 'after': b['sha256']} for a,b in zip(before, after) if a != b]
    r.dump(r.OWN / 'protected-hashes.json', {'schema': 'config-v5-protected-inputs-v1',
        'allUnchanged': not deltas, 'count': len(before), 'before': before, 'after': after, 'deltas': deltas,
        'mainJarMatchesCoordinationPin': r.sha(r.ORIGINAL) == r.ORIGINAL_SHA,
        'oracleMatchesCoordinationPin': r.sha(r.TOOLS / 'RecoveredClassVerifier.java') == r.ORACLE_SHA})
    for inventory in sorted((r.EV / 'class-bytes').glob('*-inventory.json')):
        inv = r.readj(inventory)
        with zipfile.ZipFile(r.ROOT / inv['archive']) as z:
            assert sorted(z.namelist()) == inv['selectedEntries']
            assert set(z.namelist()).issubset(r.EXPECTED)
            for c in inv['classes']:
                entry = next(x for x in r.EXPECTED if c['path'].endswith('/' + x))
                assert hashlib.sha256(z.read(entry)).hexdigest() == c['sha256']
    assert not list(r.OWN.rglob('*.class'))
    r.dump(r.EV / 'cycle-summary.json', {'schema': 'config-v5-summary-v1', 'trials': trials,
        'sourceOwners': r.SELECTED, 'completeSelectedOutput': r.EXPECTED,
        'ordinaryNew': 0, 'adaptedNew': len(new), 'newAdaptedEntries': [x['entry'] for x in new],
        'acceptedDuplicateEntries': [x['entry'] for x in duplicate],
        'allFailureObservationsRetained': True, 'allRawRestoredNamedFinalClassArchivesValidated': True,
        'protectedUnchanged': not deltas, 'wholeClientParity': False, 'runtimeTested': False,
        'sourceTextIdentityProven': False, 'strictOracleUnchanged': r.sha(r.TOOLS / 'RecoveredClassVerifier.java') == r.ORACLE_SHA})
    print(json.dumps({'trials': [(x['trial'], x['matched'], x['mismatched'], x['unresolved']) for x in trials],
        'newAdapted': [x['entry'] for x in new], 'protectedDeltas': deltas}, indent=2))

def seal():
    assert (r.OWN / 'RESULT.md').exists()
    doc = r.ROOT / 'fabric-mod/docs/deobfuscation/roundtrip/config-v5.md'
    assert doc.exists() and (r.OWN / 'protected-hashes.json').exists()
    assert not (r.OWN / 'inventory.json').exists()
    assert r.readj(r.EV / 'validation.json')['passed']
    manifest = r.readj(r.OWN / 'manifest-final-subset.json')
    final_report = r.EV / 'final-subset-strict-final-all-two.json'
    archives = [r.EV / 'class-bytes' / ('final-subset-' + stage + '-all-two.zip') for stage in ['raw', 'restored', 'named', 'final']]
    r.dump(r.EV / 'final-source-closure.json', {'schema': 'config-v5-final-passing-source-closure-v1',
        'pipeline': 'source-derived-adapted', 'sourceOwners': [r.DISPATCH],
        'sourceRoot': manifest['sourceRoot'], 'sourceFiles': manifest['sourceHashes'],
        'sourcePatchFromOriginal': r.hashes([r.OWN / 'source-final-dispatcher-from-original.patch']),
        'manifest': r.hashes([r.OWN / 'manifest-final-subset.json']),
        'mainJarSha256': r.ORIGINAL_SHA, 'strictOracleSha256': r.ORACLE_SHA,
        'compiler': r.hashes([r.J17 / 'bin/javac.exe', r.J17 / 'lib/modules', r.J17 / 'release']),
        'compilerVersion': '17.0.19', 'compilerFlag': '-XDdeduplicateLambdas=false',
        'namespaceConfig': r.hashes([r.OWN / 'namespace.json']),
        'namespaceViewSummary': r.hashes([r.EV / 'namespace-summary.json']),
        'lookupViewPreservedAsRuntimeReplacement': False,
        'namespaceViewReproducibleFromProtectedMainJarAndUnchangedTool': True,
        'originalRealDependencyIdentities': r.hashes(r.DEPS),
        'unchangedToolSources': r.hashes([r.TOOLS / x for x in r.USED_TOOLS[:4]]),
        'orderedAdaptations': ['complete forward/inverse-audited compiler namespace lookup view',
            'actual javac with source sequencing/control-flow/receiver cast and no lambda deduplication',
            'candidate inverse type-name restoration with canonical round-trip audit',
            'four exact pinned owner/name/descriptor/access synthetic method-name restorations',
            'candidate-only uniform-compact-v1 dead-local pruning, preserving non-frame bytes'],
        'nameMap': r.hashes([r.OWN / 'final-subset/names.tsv']),
        'classStageArchives': r.hashes(archives),
        'allSelectedClassEntries': sorted([r.DISPATCH + '.class', r.DISPATCH + '$1.class']),
        'completeStrictReport': r.hashes([final_report]),
        'completeSelectedScopeMatches': r.readj(final_report)['selected_scope_matches'],
        'newAdaptedIdentities': [r.DISPATCH + '.class'], 'newOrdinaryIdentities': [],
        'alreadyAcceptedNotNew': [r.DISPATCH + '$1.class'],
        'fullScopeFailureReportRetained': r.hashes([r.EV / 'trial-03-strict-final-all-three.json']),
        'storeNotClaimedRecovered': True, 'targetClassesLoadedOrExecuted': False,
        'wholeClientParity': False, 'sourceTextIdentityProven': False})
    files = [p for p in r.OWN.rglob('*') if p.is_file()] + [doc]
    assert not any(p.suffix == '.class' for p in files)
    r.dump(r.OWN / 'inventory.json', {'schema': 'config-v5-terminal-inventory-v1', 'selfExcluded': True,
        'root': '.', 'files': r.hashes(files), 'ignoredBuildOutputsEnumeratedAsDurable': False})
    print('inventory_sha256=' + r.sha(r.OWN / 'inventory.json'))
    print('durable_files=' + str(len(files)))

if __name__ == '__main__':
    import sys
    assert len(sys.argv) == 2 and sys.argv[1] in ['collect', 'seal']
    {'collect': main, 'seal': seal}[sys.argv[1]]()
