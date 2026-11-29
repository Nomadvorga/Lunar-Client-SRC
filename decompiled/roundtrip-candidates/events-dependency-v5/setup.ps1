. (Join-Path $PSScriptRoot 'common.ps1')
if(Test-Path $evidence){throw 'Setup already started; inspect existing evidence'}
New-Item -ItemType Directory -Path $evidence,$work,$deps,$tools,(Join-Path $work 'empty-sourcepath'),(Join-Path $work 'fabric-mod/build')|Out-Null
$sealed=Join-Path $root 'decompiled/roundtrip-candidates/events-v5/inventory.json'
if((Hash $sealed) -ne '9b4507307ab54d9d442656ccfaec645ad31f5bbcc261e6122b8a459535408c4a'){throw 'Sealed own v5 inventory pin differs'}
$oldInventory=Get-Content -LiteralPath $sealed -Raw|ConvertFrom-Json
$protected=[Collections.Generic.List[object]]::new()
foreach($row in $oldInventory.artifacts){if((Hash (Join-Path $root $row.path)) -ne $row.sha256){throw "Sealed artifact drift: $($row.path)"};$protected.Add(@{path=$row.path;sha256=$row.sha256;reason='Sealed events-v5 immutable'})}
$oldView=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v4/namespace-view/view.jar'
$oldEvidence=Join-Path $root 'decompiled/roundtrip-candidates/events-v4/evidence/proof-01'
$oldSummary=Join-Path $oldEvidence 'namespace-view-summary.json';$ns=Get-Content -LiteralPath $oldSummary -Raw|ConvertFrom-Json
if((Hash $oldView) -ne $ns.viewJarSha256 -or !$ns.allForwardInverseCanonicalIdentity -or $ns.classEntries -ne 17432){throw 'Saved namespace-view provenance mismatch'}
if((Hash (Join-Path $oldEvidence 'namespace-view-audit.jsonl')) -ne $ns.auditSha256){throw 'Saved namespace-view audit mismatch'}
$sources=@("$pkg/$bus.java","$pkg/$listener.java")
$toolSources=@('RecoveredClassVerifier.java','CompilationNamespaceView.java','RestoreSyntheticMethodNames.java','PruneDeadFrameLocals.java'|ForEach-Object{Join-Path $root "fabric-mod/tools/deobfuscation/$_"})+@(Join-Path $root 'decompiled/roundtrip-candidates/events-v4/tools/EventEvidence.java')
$asmOriginal=@('asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar'|ForEach-Object{Join-Path $root "decompiled/roundtrip-candidates/events-v3/dependencies/$_"})+@((Join-Path $env:USERPROFILE '.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar'))
$external=@($sealed,$jar,$oldView,$oldSummary,(Join-Path $oldEvidence 'namespace-view-audit.jsonl'),(Join-Path $root 'decompiled/roundtrip-candidates/events-v4/namespace.json'),(Join-Path $root 'decompiled/roundtrip-candidates/dependency-inputs-v5/RESULT.md'),(Join-Path $root 'decompiled/roundtrip-candidates/dependency-inputs-v5/local-supplier-catalog.json'),(Join-Path $oldEvidence '02-adapted-eventbus-compile-stderr.log'),(Join-Path $root 'decompiled/roundtrip-candidates/events-v5/evidence/compiler-lambda-dedup-option.json'))+$toolSources+@($java17,$javac17,$javap17,$java21)+@($sources|ForEach-Object{Join-Path $root "decompiled/roundtrip-candidates/events-v4/adapted/$_"})+@('lombok-1.18.30.jar'|ForEach-Object{Join-Path $root "decompiled/roundtrip-candidates/events/dependencies/$_"})+@((Join-Path $root 'fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar'))
foreach($p in $external|Sort-Object -Unique){$protected.Add(@{path=if($p.StartsWith($root)){Rel $p}else{$p};sha256=Hash $p;reason='Measured original, source, tool, dependency, or no-replay evidence'})}
$protected.Add(@{path='${USERPROFILE}/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar';sha256=Hash $donor;reason='Real local Sentry donor'})
$protected.Add(@{path='${USERPROFILE}/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar';sha256=Hash $asmOriginal[3];reason='Real ASM analysis dependency'})
Save (Join-Path $evidence 'protected-before.json') @($protected)
if((Hash $jar) -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Wrong original archive'}
if((Hash $donor) -ne 'bb49964cb7458e618545b8981a1ee6b2deb81cf44ce8d79e0ce1eb96aeda12c0'){throw 'Wrong donor archive'}
if((Hash $toolSources[0]) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Wrong oracle source'}
for($i=0;$i -lt $asm.Count;$i++){Copy-Item -LiteralPath $asmOriginal[$i] -Destination $asm[$i];if((Hash $asm[$i]) -ne (Hash $asmOriginal[$i])){throw 'ASM copy hash differs'}}
foreach($name in @('lombok-1.18.30.jar')){Copy-Item -LiteralPath (Join-Path $root "decompiled/roundtrip-candidates/events/dependencies/$name") -Destination (Join-Path $deps $name)}
Copy-Item -LiteralPath (Join-Path $root 'fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar') -Destination (Join-Path $deps 'fastutil-8.5.15.jar')
Copy-Item -LiteralPath $oldView -Destination (Join-Path $deps 'original-namespace-view.jar')
Copy-Item -LiteralPath (Join-Path $root 'decompiled/roundtrip-candidates/events-v4/namespace.json') -Destination (Join-Path $scope 'namespace.json')
Copy-Item -LiteralPath $oldSummary -Destination (Join-Path $evidence 'imported-namespace-summary.json')
Copy-Item -LiteralPath (Join-Path $oldEvidence 'namespace-view-audit.jsonl') -Destination (Join-Path $evidence 'imported-namespace-audit.jsonl')
Save (Join-Path $evidence 'namespace-no-replay-receipt.json') @{originalView=Rel $oldView;originalViewSha256=Hash $oldView;importedView=Rel (Join-Path $deps 'original-namespace-view.jar');importedViewSha256=Hash (Join-Path $deps 'original-namespace-view.jar');savedSummary=Rel $oldSummary;savedSummarySha256=Hash $oldSummary;configSha256=Hash (Join-Path $scope 'namespace.json');all17432ClassesRetained=$true;namespaceBuildRepeated=$false;candidateOutputImported=$false;reason='Compiler-only dependency view reused from hash-validated prior completed measurement; no target compiler or old oracle replay'}
$derivation=@(foreach($s in $sources){$from=Join-Path $root "decompiled/roundtrip-candidates/events-v4/adapted/$s";$to=Join-Path $scope "sources/$s";[void](New-Item -ItemType Directory -Path (Split-Path $to -Parent) -Force);Copy-Item -LiteralPath $from -Destination $to;@{source=Rel $from;sourceSha256=Hash $from;candidate=Rel $to;candidateSha256=Hash $to;newSourceChanges='NONE; exact complete prior source copy';priorSourceAdaptations='Native record representations, actual existing namespace aliases, Lombok SneakyThrows; historical bytecode-backed typing/control-flow repairs retained'}})
Save (Join-Path $evidence 'source-derivation.json') $derivation
$newTools=@(Get-ChildItem -LiteralPath (Join-Path $scope 'tools') -File -Filter '*.java'|ForEach-Object FullName)
Save (Join-Path $evidence 'tool-inputs.json') @($toolSources+$newTools+$asm|ForEach-Object{@{path=Rel $_;sha256=Hash $_}})
if((Run 'compile-tools' $javac17 (@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-cp',($asm-join ';'),'-d',$tools)+$toolSources+$newTools)) -ne 0){throw 'Tool compilation failed'}
[void](Run 'javac17-version' $javac17 @('-version'));[void](Run 'java21-version' $java21 @('-version'))
if((Run 'extract-sentry-lookup' $java21 @('-Xmx768m','-cp',$toolcp,'ExactSentryLookupV5',(Join-Path $scope 'sentry-selection.properties'),$jar,(Join-Path $deps 'sentry-exact-package.jar'),(Join-Path $evidence 'sentry-entry-inventory.json'),(Join-Path $evidence 'sentry-extraction-verification.json'))) -ne 0){throw 'Exact lookup extraction rejected; no target compilation permitted'}
Save (Join-Path $evidence 'setup-result.json') @{status='COMPILER_SETUP_READY';sourceCount=2;genuineNewInput='Exact unchanged io/sentry package from genuine local donor';sealedEventsV5Unchanged=$true;targetCompilations=0}
