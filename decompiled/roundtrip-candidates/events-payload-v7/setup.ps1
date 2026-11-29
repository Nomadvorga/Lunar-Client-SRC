. (Join-Path $PSScriptRoot 'common.ps1')
if(Test-Path $evidence){throw 'Setup already started'}
New-Item -ItemType Directory -Path $evidence,$build,$tools,(Join-Path $build 'empty-sourcepath')|Out-Null
$protected=@($jar,$java,$javac,$javap,(Join-Path $jdk 'release'),(Join-Path $jdk 'lib/modules'),$lombok)+$asm
$protected+=@('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/CompilationNamespaceView.java','decompiled/roundtrip-candidates/events-v4/tools/EventEvidence.java','decompiled/roundtrip-candidates/events-payload-v6/tools/PayloadOriginalScan.java','decompiled/roundtrip-candidates/cycle-v7-coordination/README.md','decompiled/roundtrip-candidates/cycle-index-v6/class-index.json','fabric-mod/docs/deobfuscation/roundtrip/SIXTH-CYCLE.md'|ForEach-Object{Join-Path $root $_})
$protected+=@(Get-ChildItem -LiteralPath $old -Recurse -File|ForEach-Object FullName)
$protected+=@(Get-ChildItem -LiteralPath (Join-Path $root "decompiled/render-complete/readable/$payload") -Recurse -File|ForEach-Object FullName)
Save (Join-Path $evidence 'protected-before.json') @{timing='Before substantive source selection, tool compilation, or target experiments; initial coordination/disposition/source inspection already occurred';capturedUtc=[DateTimeOffset]::UtcNow.ToString('o');files=@($protected|Sort-Object -Unique|ForEach-Object{@{path=Rel $_;sha256=Hash $_}})}
if((Hash $jar) -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Original hash'}
$idx=Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json') -Raw|ConvertFrom-Json
if($idx.classes.Count -ne 330 -or $idx.summary.ordinary -ne 204 -or $idx.summary.adapted -ne 126){throw 'Frozen baseline counts'}
$d=Get-Content (Join-Path $old 'evidence/source-discovery.json') -Raw|ConvertFrom-Json
$prior=Get-Content (Join-Path $old 'evidence/source-derivation.json') -Raw|ConvertFrom-Json
$rows=@($d|ForEach-Object{[ordered]@{owner=$_.owner;source=$_.source;sha256=Hash (Join-Path $root $_.source);v6Decision=$_.decision;v6Attempted=$_.owner -in $prior.owner;accepted="$($_.owner).class" -in $idx.classes.entry;v7Disposition=if($_.owner -in $prior.owner){'CARRY_NO_REPLAY_ALL_61_V6_UNITS'}elseif("$($_.owner).class" -in $idx.classes.entry){'FROZEN_BASELINE_EXCLUDED'}elseif($_.decision -eq 'INPUT_ACTION_ENUM_NEIGHBOR_BOUNDARY'){'INPUT_AGENT_BOUNDARY'}else{'NEW_ORIGINAL_PREFLIGHT_ONLY'}}})
Save (Join-Path $evidence 'dispositions.json') $rows
$owners=@($rows|Where-Object v7Disposition -eq 'NEW_ORIGINAL_PREFLIGHT_ONLY'|ForEach-Object owner)
[IO.File]::WriteAllLines((Join-Path $scope 'preflight-owners.txt'),[string[]]$owners,[Text.UTF8Encoding]::new($false))
$src=@('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/CompilationNamespaceView.java','decompiled/roundtrip-candidates/events-v4/tools/EventEvidence.java','decompiled/roundtrip-candidates/events-payload-v6/tools/PayloadOriginalScan.java'|ForEach-Object{Join-Path $root $_})
Save (Join-Path $evidence 'tool-inputs.json') @($src+$asm|ForEach-Object{@{path=Rel $_;sha256=Hash $_}})
if((Run 'build-tools' $javac (@('--release','17','-proc:none','-implicit:none','-cp',($asm-join ';'),'-d',$tools)+$src)) -ne 0){throw 'Tool compile failed'}
[void](Run 'java-version' $java @('-version'))
[void](Run 'javac-version' $javac @('-version'))
if((Run 'new-original-preflight' $java @('-Xmx768m','-cp',$toolcp,'PayloadOriginalScan',$jar,(Join-Path $scope 'preflight-owners.txt'),(Join-Path $evidence 'new-original-preflight.json'))) -ne 0){throw 'Preflight failed'}
Save (Join-Path $evidence 'carry-no-replay.json') @{all61PriorAttemptedOwners=@($prior.owner);eightBlockedOwners=@((Get-Content (Join-Path $old 'evidence/namespace-source-selection.json') -Raw|ConvertFrom-Json).excludedUnits.owner);receipt='Read historical dispositions and saved source ownership only. No prior target compile, strict comparison, transformation or original metadata-only failure replayed. Full EventBus excluded. Reactive/settings and feature owners excluded as source scope.';historicalConfigurationStreams='Unavailable historical JSONL streams remain unavailable and are not reconstructed.';initialInspectionNotes=@('One read of a nonexistent v6 metadata-exclusions.json reported missing file; no file created or experiment replayed. Actual original support is measured only for new owners here.')}
Write-Host "New owner preflight=$($owners.Count)"
