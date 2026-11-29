$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
if((Test-Path -LiteralPath $build) -or (Test-Path -LiteralPath $evidence)){throw 'Preparation refuses replay'}
[IO.Directory]::CreateDirectory($build) | Out-Null
[IO.Directory]::CreateDirectory($evidence) | Out-Null
$protected=@('lunar-original.jar',$oracle,$prune,$namespace,$restorer,$facts,$provenance,'fabric-mod/docs/deobfuscation/roundtrip/render-input-v4.md','decompiled/roundtrip-candidates/cycle-v5-coordination/README.md','fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/cumulative-ledger.json','fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json')+$deps+$targetDeps
$protected+=@(Get-ChildItem -LiteralPath $old -Recurse -File | ForEach-Object FullName)
$protected+=@(Join-Path $oldBuild 'namespace-view/view.jar')
$protected+=@(Join-Path $oldBuild "experiment-03/named-classes/$base.class")
$pins=@($protected | Sort-Object -Unique | ForEach-Object {Record $_})
if((Hash 'lunar-original.jar') -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Wrong main archive'}
if((Hash $oracle) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Wrong strict verifier'}
SaveJson (Join-Path $evidence 'protected-before.json') $pins
$oldFacts=Get-Content -LiteralPath (Join-Path $old 'evidence/experiment-03-named-all-differences.json') -Raw | ConvertFrom-Json
$oldBase=@($oldFacts.results | Where-Object entry -CEQ "$base.class")
if($oldBase.Count -ne 1 -or $oldBase[0].allDifferenceCount -ne 6){throw 'Historical base report drift'}
$baseClass=Join-Path $oldBuild "experiment-03/named-classes/$base.class"
if((Hash $baseClass) -ne $oldBase[0].candidateSha256){throw 'Carried base class/report hash mismatch'}
$baseSource=Join-Path $old "experiment-03-source/$base.java"
$compositeSource=Join-Path $old "adapted-sources/$composite.java"
foreach($pair in @(@($baseSource,"sources/$base.java"),@($compositeSource,"sources/$composite.java"))){
 $dest=Join-Path $scope $pair[1];[IO.Directory]::CreateDirectory((Split-Path $dest)) | Out-Null;[IO.File]::Copy($pair[0],$dest,$false)
}
[IO.File]::Copy((Join-Path $old 'namespace.json'),(Join-Path $scope 'namespace.json'),$false)
$baseInput=Join-Path $build 'base-input'
$baseDest=Join-Path $baseInput "$base.class"
[IO.Directory]::CreateDirectory((Split-Path $baseDest)) | Out-Null
[IO.File]::Copy($baseClass,$baseDest,$false)
foreach($name in @('HRIIORRRCCIIHRRIOHOHHIHROCIOHI.javap.txt','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.javap.txt','method-name-provenance.json','frame-prune-rejection-report.json','experiment-03-named-strict.json','experiment-03-named-all-differences.json','experiment-03-source-compile-command.json','experiment-03-source-compile-result.json')){
 [IO.File]::Copy((Join-Path $old "evidence/$name"),(Join-Path $evidence "historical-$name"),$false)
}
SaveJson (Join-Path $evidence 'historical-no-replay-receipt.json') @{
 schema='render-input-v5-historical-carry-v1';replayedCompiler=$false;replayedOracle=$false;usedRejectedPruningOutput=$false
 carriedClass=(Record $baseClass);carriedSource=(Record $baseSource);sourceCopy=(Record (Join-Path $scope "sources/$base.java"))
 historicalNamedReport=(Record (Join-Path $old 'evidence/experiment-03-named-strict.json'))
 historicalAllFacts=(Record (Join-Path $old 'evidence/experiment-03-named-all-differences.json'))
 historicalCompilerCommand=(Record (Join-Path $old 'evidence/experiment-03-source-compile-command.json'))
 historicalCompilerResult=(Record (Join-Path $old 'evidence/experiment-03-source-compile-result.json'))
 namespaceView=(Record (Join-Path $oldBuild 'namespace-view/view.jar'));namespaceConfiguration=(Record (Join-Path $scope 'namespace.json'))
 scopePolicy='Independently registered complete base source unit; composite separately compiled and retained; accepted callback owners excluded. No partial v4 rejected output used.'
}
$manifest=@{
 schema='render-input-v5-independent-source-units-v1';id='render-input-v5';originalJar=(Record 'lunar-original.jar');ordinaryNewMatches=@();compilerExperimentLimitPerSource=3
 selected=@(
  @{owner=$base;sourceRoot='decompiled/roundtrip-candidates/render-input-v5/sources';treatment='Historical complete named compiler output plus NEW complete one-class candidate-only compact frame-liveness pass';allEmittedEntries=@("$base.class");compileReplayForbidden=$true},
  @{owner=$composite;sourceRoot='decompiled/roundtrip-candidates/render-input-v5/sources';treatment='NEW precise bytecode-derived source trial; namespace inverse and explicit synthetic-name restoration; NO known-rejected composite pruning';allEmittedEntries=@("$composite.class")}
 );compilerNamespaceConfig='decompiled/roundtrip-candidates/render-input-v5/namespace.json';excluded=@('Coordinates','HUD-owned classes','accepted callback source owners','unsupported-attribute-only unchanged scopes')
}
SaveJson 'fabric-mod/tools/deobfuscation/render-input-v5.json' $manifest
Protect
Write-Host 'Prepared two independently registered complete source units; no historical measurement replayed.'
