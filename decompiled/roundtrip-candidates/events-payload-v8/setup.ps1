param([switch]$ResumeAfterFailedToolBuild)
. (Join-Path $PSScriptRoot 'common.ps1')
if(-not $ResumeAfterFailedToolBuild){
 if(Test-Path $build){throw 'New build already exists'}
 New-Item -ItemType Directory -Path $build,$tools,(Join-Path $build 'empty-sourcepath')|Out-Null
}elseif(-not (Test-Path (Join-Path $evidence 'failed-build-tools-output.zip.entries.json'))){throw 'Missing failed-build preservation'}
$paths=@($java,$javac,(Join-Path $jdk 'release'),(Join-Path $jdk 'lib/modules'),$lombok)+$asm
Pin $(if($ResumeAfterFailedToolBuild){'compiler-dependency-resume-before'}else{'compiler-dependency-before'}) $paths
$src=@('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/CompilationNamespaceView.java','fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','decompiled/roundtrip-candidates/events-v4/tools/EventEvidence.java'|ForEach-Object{Join-Path $root $_})
$src+=Join-Path $scope 'tools/EventDonorClosure.java'
Pin $(if($ResumeAfterFailedToolBuild){'tool-source-resume-before'}else{'tool-source-before'}) $src
if((Run $(if($ResumeAfterFailedToolBuild){'build-tools-resume'}else{'build-tools'}) $javac (@('--release','17','-proc:none','-implicit:none','-cp',($asm -join ';'),'-d',$tools)+$src)) -ne 0){throw 'Tool build failed'}
[void](Run 'java-version' $java @('-version'))
[void](Run 'javac-version' $javac @('-version'))
$idx=Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json') -Raw|ConvertFrom-Json
$holders=@((Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/apollo-public-v4/evidence/preparation.json') -Raw|ConvertFrom-Json).historicalHolderEntries)
if($idx.classes.Count -ne 449 -or $holders.Count -ne 92){throw 'Frozen exclusion counts'}
$rows=@((Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/events-payload-v7/evidence/selection.json') -Raw|ConvertFrom-Json).rows)
$remaining=@($rows|Where-Object { $_.decision -eq 'SELECTED_NEW_COMPLETE_SOURCE_HYPOTHESIS' -and "$($_.owner).class" -notin $idx.classes.entry })
$sameFamily='/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/'
$selected=@($remaining|Where-Object { -not ($_.owner -match [regex]::Escape($sameFamily) -and $_.owner -match ('/(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC|OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)$')) })
if($remaining.Count -ne 45 -or $selected.Count -ne 43){throw 'Unexpected source scope'}
$units=@();$targets=@()
foreach($r in $selected){
 $es=@($r.originalClasses.entry)
 if(@($es|Where-Object {$_ -in $idx.classes.entry -or $_ -in $holders}).Count){throw 'Accepted/historical class escaped exclusion'}
 $from=Join-Path $root $r.source;if((Hash $from) -ne $r.sourceSha256){throw 'Source differs from saved receipt'}
 $to=Join-Path $scope "sources/$($r.owner).java";New-Item -ItemType Directory -Path (Split-Path $to -Parent) -Force|Out-Null;Copy-Item -LiteralPath $from -Destination $to
 $targets+=$es;$units+=@{owner=$r.owner;source=$r.source;sourceSha256=$r.sourceSha256;candidate=Rel $to;candidateSha256=Hash $to;expectedEntries=$es;originalClasses=$r.originalClasses}
}
Save (Join-Path $evidence 'selection.json') @{baselineOrdinary=251;baselineAdapted=198;baselineUnion=449;historicalHolderCount=92;baselineEntries=@($idx.classes.entry);historicalHolders=$holders;selected=$units;excludedSameNameFamily=@($remaining|Where-Object {$_ -notin $selected}|ForEach-Object owner);hypothesis='Forty-three previously unaccepted complete event payload units, materially expanded package-collision alias view. Exclude same-name enclosing/nested source family. No prior accepted class repeated.'}
[IO.File]::WriteAllLines((Join-Path $scope 'target-entries.txt'),[string[]]($targets|Sort-Object -Unique),[Text.UTF8Encoding]::new($false))
if((Run 'select-donors' $java @('-Xmx768m','-cp',$toolcp,'EventDonorClosure',$jar,(Join-Path $scope 'target-entries.txt'),(Join-Path $evidence 'donors'))) -ne 0){throw 'Donor selection failed'}
Archive $tools (Join-Path $evidence 'offline-tools.zip')
Write-Host "Selected $($units.Count) source units and $($targets.Count) original target classes"
