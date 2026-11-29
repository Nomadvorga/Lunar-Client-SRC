. (Join-Path $PSScriptRoot 'common.ps1')
if(Test-Path $evidence){throw 'Setup already started'}
New-Item -ItemType Directory -Path $evidence,$build,(Join-Path $build 'empty-sourcepath'),$tools|Out-Null
$protected=@($jar,(Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),(Join-Path $root 'fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java'))
foreach($old in @('events','events-v2','events-v3','events-v4')){
 $protected+=@(Get-ChildItem -LiteralPath (Join-Path $root "decompiled/roundtrip-candidates/$old") -Recurse -File|ForEach-Object FullName)
 $doc=Join-Path $root "fabric-mod/docs/deobfuscation/roundtrip/$old.md";if(Test-Path $doc){$protected+=$doc}
 $manifest=Join-Path $root "fabric-mod/tools/deobfuscation/roundtrip-batches/$old.json";if(Test-Path $manifest){$protected+=$manifest}
}
$baseline=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
$protected+=@(Get-ChildItem -LiteralPath $baseline -File -Filter '*.json'|ForEach-Object FullName)
$raw=Join-Path $root "decompiled/render-complete/readable/$pkg"
$names=@('HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java','OOOIOHCCCRHHIIRHHIORRIOIRORICO.java')
$protected+=@($names|ForEach-Object{Join-Path $raw $_})
$protected+=@($asm)+@($java17,$javac17,$javap17,$java21)
$pins=@($protected|Sort-Object -Unique|ForEach-Object{[ordered]@{path=if($_.StartsWith($root)){Rel $_}else{$_};sha256=Hash $_}})
Save (Join-Path $evidence 'protected-before.json') $pins
if((Hash $jar) -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Wrong original JAR'}
if((Hash (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Wrong verifier'}
$dest=Join-Path $scope "sources/$pkg";New-Item -ItemType Directory -Path $dest|Out-Null
$derivations=@(foreach($n in $names){$from=Join-Path $raw $n;$to=Join-Path $dest $n;Copy-Item -LiteralPath $from -Destination $to;[ordered]@{source=Rel $from;sourceSha256=Hash $from;candidate=Rel $to;candidateSha256=Hash $to;change='NONE; exact complete readable-source copy'}})
Save (Join-Path $evidence 'source-derivation.json') $derivations
$src=@('RecoveredClassVerifier.java','RestoreSyntheticMethodNames.java'|ForEach-Object{Join-Path $root "fabric-mod/tools/deobfuscation/$_"})+@(Join-Path $root 'decompiled/roundtrip-candidates/events-v4/tools/EventEvidence.java')
Save (Join-Path $evidence 'tool-inputs.json') @($src+$asm|ForEach-Object{@{path=Rel $_;sha256=Hash $_}})
if((Run 'build-tools' $javac17 (@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-cp',($asm-join ';'),'-d',$tools)+$src)) -ne 0){throw 'Tool compilation failed'}
[void](Run 'javac-version' $javac17 @('-version'))
[void](Run 'java21-version' $java21 @('-version'))
$selected=@("$pkg/HRIIORRRCCIIHRRIOHOHHIHROCIOHI","$pkg/HRIIORRRCCIIHRRIOHOHHIHROCIOHI`$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC","$pkg/OOOIOHCCCRHHIIRHHIORRIOIRORICO")
[void](Run 'helpers-original-javap' $javap17 (@('-J-Xmx768m','-p','-v','-c','-s','-classpath',$jar)+@($selected|ForEach-Object{$_.Replace('/','.')})))
Save (Join-Path $evidence 'setup-result.json') @{status='COMPLETE';newHelperSelected=$selected;targetExecution=$false;protectedCount=$pins.Count}
