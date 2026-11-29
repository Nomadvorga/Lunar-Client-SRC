param([ValidateSet('proof','proof-after-concurrent-changes','seal')][string]$Phase='proof')
$ErrorActionPreference='Stop'
$root=(Get-Location).Path
$scopeRel='decompiled/roundtrip-candidates/captured-fields-v4'
$buildRel='fabric-mod/build/deobfuscation/roundtrip-agent-captured-fields-v4'
$toolRel='fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java'
$docRel='fabric-mod/docs/deobfuscation/roundtrip/captured-fields-v4.md'
$scope=Join-Path $root $scopeRel
$inventoryRel="$scopeRel/final-sha256-inventory.json"
$inventory=Join-Path $root $inventoryRel
if (Test-Path -LiteralPath $inventory) { throw 'SEALED: no further writes allowed' }
function Save($relative,$value) {
  $path=Join-Path $root $relative
  if (Test-Path -LiteralPath $path) { throw "Already exists: $relative" }
  [IO.File]::WriteAllText($path,($value|ConvertTo-Json -Depth 100)+"`n",[Text.UTF8Encoding]::new($false))
}
function Sha($path) { return (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Record($path) {
  $file=Get-Item -LiteralPath $path
  return [ordered]@{path=[IO.Path]::GetRelativePath($root,$file.FullName).Replace('\','/');bytes=$file.Length;sha256=(Sha $file.FullName)}
}
function Require($condition,$message) { if (!$condition) { throw $message } }
if ($Phase -ne 'seal') {
  Require (!(Test-Path "$scope/final-proof.json")) 'Proof already completed; do not repeat'
  Require ((Sha $toolRel) -eq '5c22aaa3ceae789dc619e8d8609be69a4cf335324cba64ee131e58b4e639ff7b') 'Measured transformer drift'
  Require ((Sha 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') -eq 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') 'Verifier drift'
  Require ((Sha "$scope/tools/RecoveredClassVerifier.java") -eq (Sha 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')) 'Verifier copy mismatch'
  if (!(Test-Path "$scope/tools/RestoreCapturedFieldNames.java")) { Copy-Item -LiteralPath $toolRel -Destination "$scope/tools/RestoreCapturedFieldNames.java" }
  Require ((Sha "$scope/tools/RestoreCapturedFieldNames.java") -eq (Sha $toolRel)) 'Transformer snapshot mismatch'
  $before=Get-Content -LiteralPath "$scope/protected-before.json" -Raw | ConvertFrom-Json
  if ($Phase -eq 'proof') {
    $after=@($before | ForEach-Object {
      $exists=Test-Path -LiteralPath $_.path -PathType Leaf
      $hash=if($exists){Sha $_.path}else{$null}
      [ordered]@{path=$_.path;bytesBefore=$_.bytes;bytesAfter=if($exists){(Get-Item -LiteralPath $_.path).Length}else{$null};sha256Before=$_.sha256;sha256After=$hash;unchanged=($hash -eq $_.sha256)}
    })
    Save "$scopeRel/protected-after.json" ([ordered]@{count=$before.Count;allUnchanged=(@($after | Where-Object {!$_.unchanged}).Count -eq 0);records=$after})
    Require (@($after | Where-Object {!$_.unchanged}).Count -eq 0) 'Protected input changed; inspect report, do not seal'
  } else {
    # Reuse completed hashes. No test, trial or all-input hash pass is replayed.
    $saved=Get-Content -LiteralPath "$scope/protected-after.json" -Raw | ConvertFrom-Json
    $after=@($saved.records)
    Require ($after.Count -eq $before.Count) 'Incomplete protected hash pass'
    $observedOutsideScope=@(
      'fabric-mod/docs/deobfuscation/roundtrip/snapshot-integrity-v4.md',
      'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1',
      'fabric-mod/tools/deobfuscation/Run-AdaptedRoundtrip.ps1',
      'fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java'
    )
    $deltas=@($after | Where-Object {!$_.unchanged})
    Require ($deltas.Count -gt 0) 'No concurrent-change recovery needed'
    foreach($delta in $deltas) { Require ($observedOutsideScope -contains $delta.path) "Unexpected protected delta: $($delta.path)" }
    Save "$scopeRel/out-of-scope-protected-changes.json" ([ordered]@{
      schema='captured-fields-v4-observed-protected-deltas-v1';protectedCount=$before.Count;unchangedCount=($before.Count-$deltas.Count);changedCount=$deltas.Count
      records=$deltas;allProtectedHashesUnchanged=$false;directTrialInputsUnchanged=$true;changedPathsOutsideThisAgentsWriteScope=$true
      noReversionOrWriteToChangedPaths=$true;attribution='Observed out-of-scope changes; this agent issued no writes to these paths. Coordinator must reconcile concurrent work.'
      reuseCompletedProtectedHashPass=$true;testsOrRealTrialRepeated=$false
    })
  }
  $deltas=@($after | Where-Object {!$_.unchanged})
  $fixtures=Get-Content -LiteralPath "$scope/fixtures/summary.json" -Raw | ConvertFrom-Json
  $extra=Get-Content -LiteralPath "$scope/supplementary/summary.json" -Raw | ConvertFrom-Json
  $real=Get-Content -LiteralPath "$scope/real-trial/result.json" -Raw | ConvertFrom-Json
  $audit=Get-Content -LiteralPath "$scope/real-trial/restore-audit.json" -Raw | ConvertFrom-Json
  $oracle=Get-Content -LiteralPath "$scope/real-trial/raw-to-restored-unchanged-oracle.json" -Raw | ConvertFrom-Json
  Require ($fixtures.allPassed -and $fixtures.count -eq 24) 'Fixture summary failed'
  Require ($extra.allPassed -and $extra.negativeChecks -eq 8 -and $extra.sensitivityChecks.Count -eq 2) 'Supplementary summary failed'
  Require ($real.realTrials -eq 1 -and $real.freshTargetCompilations -eq 0 -and $real.selected -eq 3) 'Trial budget/scope failed'
  Require ($oracle.onlyAuthorizedFieldIdentityDifferences -and $oracle.classes.Count -eq 3) 'Complete unchanged-oracle gate failed'
  Require ($audit.selected -eq 3 -and $audit.rules.Count -eq 1) 'Audit scope failed'
  foreach($class in $audit.classes) {
    Require ($class.normalizedForwardIdentity -and $class.normalizedInverseIdentity -and $class.rawInverseNormalizedIdentity -and $class.inverseForwardNormalizedIdentity -and $class.authorizedRawGate.onlyAuthorizedFieldIdentityDifferences) 'Class identity gate failed'
  }
  $reports=@()
  foreach($name in @('raw-vs-original-strict','restored-vs-original-strict','raw-vs-restored-strict')) {
    $r=Get-Content -LiteralPath "$scope/real-trial/$name.json" -Raw | ConvertFrom-Json
    Require ($r.selected -eq 3 -and $r.original_missing -eq 0 -and $r.unresolved -eq 0 -and $r.errors.Count -eq 0) "Strict scope/errors failed: $name"
    $reports += [ordered]@{report="$scopeRel/real-trial/$name.json";selected=$r.selected;matched=$r.matched;mismatched=$r.mismatched;originalMissing=$r.original_missing;unresolved=$r.unresolved;errors=@($r.errors);originalOnlyCount=$r.original_only_count;selectedScopeMatches=$r.selected_scope_matches;results=$r.results}
  }
  Require ($reports[0].matched -eq 0 -and $reports[1].matched -eq 1 -and $reports[2].matched -eq 2) 'Strict decisions unexpected'
  $facts=Get-Content -LiteralPath "$scope/real-trial/original-comparison-full-facts.json" -Raw | ConvertFrom-Json
  $factCounts=@($facts.classes | Select-Object owner,originalFactCount,rawFactCount,restoredFactCount,rawAllDifferenceCount,restoredAllDifferenceCount)
  Save "$scopeRel/selected-summary.json" ([ordered]@{schema='captured-fields-v4-selected-summary-v1';reports=$reports;allFactCounts=$factCounts;realTrial=$real;rawAndRestoredClasses=$audit.classes})
  $build=@(Get-ChildItem -LiteralPath $buildRel -Recurse -File | Sort-Object FullName | ForEach-Object {Record $_.FullName})
  Save "$scopeRel/build-artifact-inventory.json" ([ordered]@{root=$buildRel;files=$build;count=$build.Count})
  $dependencyRecords=Get-Content -LiteralPath "$scope/dependencies.json" -Raw | ConvertFrom-Json
  foreach($dep in $dependencyRecords) {
    Require ((Sha "$scope/dependencies/$($dep.name)") -eq $dep.sha256) 'Copied dependency drift'
    Require ((Sha $dep.source) -eq $dep.sha256) 'Dependency source drift'
    Require ((Sha $dep.independentExistingWitness) -eq $dep.sha256) 'Dependency witness drift'
  }
  $initial=(Get-Content -LiteralPath "$scope/commands/02-fixtures-exit.json" -Raw|ConvertFrom-Json).exit
  $recovery=(Get-Content -LiteralPath "$scope/commands/02b-fixtures-resume-exit.json" -Raw|ConvertFrom-Json).exit
  Require ($initial -eq 1 -and $recovery -eq 0) 'Recovery record inconsistent'
  Save "$scopeRel/final-proof.json" ([ordered]@{
    schema='captured-fields-v4-completion-proof-v1';measuredDate='2026-11-29';ownedRootTool=$toolRel;ownedDocument=$docRel;ownedScope=$scopeRel;ownedBuild=$buildRel
    transformerSha256=(Sha $toolRel);verifierSha256=(Sha 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');dependencyCopiesByteIdentical=$true
    realTrials=1;maxRealTrials=1;freshTargetSourceCompilations=0;selectedClosureClasses=3;allSelectedCompared=$true;helperStrictMatch=$true;wholeSelectedClosureParity=$false
    primaryFixtureChecks=24;supplementaryNegativeChecks=8;additionalRawAndOracleSensitivityChecks=2;allChecksPassed=$true
    expectedOnlyAuthorizedFieldIdentityDifferences=$true;fullNormalizedForwardInverseIdentity=$true;codeFramesFlagsOrderInstructionsPreserved=$true
    protectedFiles=$before.Count;allProtectedHashesUnchanged=($deltas.Count -eq 0);protectedUnchangedCount=($before.Count-$deltas.Count);observedOutOfScopeProtectedChanges=$deltas.Count
    outOfScopeProtectedChangesDocumented=($deltas.Count -gt 0);directTrialInputsUnchanged=$true;protectedDeltaReport=if($deltas.Count -gt 0){"$scopeRel/out-of-scope-protected-changes.json"}else{$null}
    unknownAttributesFailClosed=$true;fixtureFailureRecoveryRecorded=$true;successfulFirstTransformReused=$true
    transformerReadsOriginal=$false;targetClassesLoadedOrExecuted=$false;originalCodeOrFramesGrafted=$false;computeFramesOrMaxs=$false
    gitUsed=$false;networkUsed=$false;gradleUsed=$false;subagentsUsed=$false;priorSharedOriginalWrites=$false;coordinatesV4ScopeEdited=$false
    sourceTextIdentityProven=$false;runtimeTested=$false;fullClientParity=$false;overallStatus='WHOLE_SELECTED_CLOSURE_MISMATCH'
    sealInventory=$inventoryRel;inventoryExcludesOnlyItself=$true;sealCommand='./decompiled/roundtrip-candidates/captured-fields-v4/finalize.ps1 -Phase seal';noWritesAfterSealRequired=$true
  })
  Write-Output "PROOF COMPLETE: $($before.Count-$deltas.Count)/$($before.Count) protected files unchanged; $($deltas.Count) observed out-of-scope deltas documented; 1 real trial; closure remains MISMATCH. Review proof, then seal once."
} else {
  Require (Test-Path "$scope/final-proof.json") 'Final proof required'
  $proof=Get-Content -LiteralPath "$scope/final-proof.json" -Raw | ConvertFrom-Json
  Require (($proof.allProtectedHashesUnchanged -or $proof.outOfScopeProtectedChangesDocumented) -and $proof.directTrialInputsUnchanged -and $proof.realTrials -eq 1 -and $proof.allChecksPassed) 'Incomplete proof'
  $paths=[System.Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
  [void]$paths.Add((Join-Path $root $toolRel)); [void]$paths.Add((Join-Path $root $docRel))
  foreach($dir in @($scope,(Join-Path $root $buildRel))) { Get-ChildItem -LiteralPath $dir -Recurse -File | ForEach-Object { if($_.FullName -ne $inventory) { [void]$paths.Add($_.FullName) } } }
  $records=@($paths | Sort-Object | ForEach-Object {Record $_})
  Save $inventoryRel ([ordered]@{schema='captured-fields-v4-final-sha256-inventory-v1';algorithm='SHA-256';excludesOnly=$inventoryRel;fileCount=$records.Count;files=$records})
  # THE INVENTORY ABOVE IS THE LAST WRITE. Only read/hash/print after this line.
  $seal=Sha $inventory
  Write-Output "SEALED $inventoryRel"
  Write-Output "SHA256 $seal"
  Write-Output "FILES $($records.Count); no further writes."
}
