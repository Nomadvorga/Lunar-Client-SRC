. (Join-Path $PSScriptRoot 'common.ps1')
if(Test-Path $evidence){throw 'Setup already started'}
New-Item -ItemType Directory -Path $evidence,$build,(Join-Path $build 'empty-sourcepath'),$tools|Out-Null
$protected=@($jar,$java,$javac,$javap,(Join-Path $jdkroot 'release'),(Join-Path $jdkroot 'lib/modules'),$lombok)+$asm
$protected+=@(Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')
$protected+=@(Join-Path $root 'decompiled/roundtrip-candidates/events-v4/tools/EventEvidence.java')
$protected+=@(Join-Path $root 'decompiled/roundtrip-candidates/cycle-v6-coordination/README.md')
$protected+=@('FIFTH-CYCLE.md','events-v5.md','events-dependency-v5.md','events-v4.md'|ForEach-Object{Join-Path $root "fabric-mod/docs/deobfuscation/roundtrip/$_"})
$protected+=@('ordinary-union-index.json','manual-ordinary-index.json'|ForEach-Object{Join-Path $root "decompiled/roundtrip-candidates/ordinary-cycle-index-v5/$_"})
$protected+=@(Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json')
foreach($old in @('events','events-v2','events-v3','events-v4','events-v5','events-dependency-v5')){
 $protected+=@(Get-ChildItem -LiteralPath (Join-Path $root "decompiled/roundtrip-candidates/$old") -Recurse -File|ForEach-Object FullName)
 foreach($x in @("fabric-mod/docs/deobfuscation/roundtrip/$old.md","fabric-mod/tools/deobfuscation/roundtrip-batches/$old.json")){
  $p=Join-Path $root $x;if(Test-Path $p){$protected+=$p}
 }
}
$protected+=@(Get-ChildItem -LiteralPath $readable -Recurse -File|ForEach-Object FullName)
$raw=Join-Path $root "decompiled/render-complete/raw/$payload"
if(Test-Path $raw){$protected+=@(Get-ChildItem -LiteralPath $raw -Recurse -File|ForEach-Object FullName)}
Save (Join-Path $evidence 'protected-before.json') @($protected|Sort-Object -Unique|ForEach-Object{[ordered]@{path=if($_.StartsWith($root)){Rel $_}else{$_};sha256=Hash $_}})
if((Hash $jar) -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Wrong original'}
if((Hash (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Wrong oracle'}
$base=Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json') -Raw|ConvertFrom-Json
$adapt=Get-Content (Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json') -Raw|ConvertFrom-Json
if($base.ordinary_entries.Count -ne 192 -or $adapt.cumulative_adapted_entries.Count -ne 41){throw 'Unexpected baseline counts'}
$accepted=@($base.ordinary_entries)+@($adapt.cumulative_adapted_entries)
$rows=@();$selected=@()
foreach($f in @(Get-ChildItem -LiteralPath $readable -Recurse -Filter '*.java'|Sort-Object FullName)){
 $text=Get-Content -LiteralPath $f.FullName -Raw
 $owner="$payload/$([IO.Path]::GetRelativePath($readable,$f.FullName).Replace('\','/') -replace '\.java$','')"
 $imports=@([regex]::Matches($text,'(?m)^import\s+([^;]+);')|ForEach-Object{$_.Groups[1].Value})
 $other=@($imports|Where-Object{$_ -notmatch '^java\.' -and $_ -ne 'lombok.Generated' -and $_ -notin @("$($event.Replace('/','.')).CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC","$($event.Replace('/','.')).OOCOIOIHCHOOHHROIHHRIRHIOCCOHO","$($event.Replace('/','.')).HRIIORRRCCIIHRRIOHOHHIHROCIOHI")})
 $reason=if("$owner.class" -in $accepted){'ACCEPTED_BASELINE'}elseif($f.DirectoryName -eq $readable){'INPUT_ACTION_ENUM_NEIGHBOR_BOUNDARY'}elseif($f.Length -gt 2000){'LARGER_DEPENDENT_SCOPE_NOT_SELECTED'}elseif($other.Count){'NON_JDK_PAYLOAD_DEPENDENCY_SCOPE_NOT_SELECTED'}elseif($text -match '@(?!Generated\b|Override\b)\w+'){'OTHER_ANNOTATION_SCOPE_NOT_SELECTED'}elseif($text -match '\brecord\b'){'RECORD_SCOPE_EXCLUDED'}elseif($text -notmatch '\bextends\b'){'NON_EVENT_HELPER_NOT_SELECTED'}else{'PREFLIGHT_CANDIDATE'}
 $rows+=[ordered]@{source=Rel $f.FullName;sourceSha256=Hash $f.FullName;owner=$owner;bytes=$f.Length;imports=$imports;decision=$reason}
 if($reason -eq 'PREFLIGHT_CANDIDATE'){$selected+=$owner}
}
Save (Join-Path $evidence 'source-discovery.json') $rows
[IO.File]::WriteAllLines((Join-Path $scope 'preflight-owners.txt'),[string[]]$selected,[Text.UTF8Encoding]::new($false))
Save (Join-Path $evidence 'baseline-dedup.json') @{ordinaryCount=$base.ordinary_entries.Count;adaptedCount=$adapt.cumulative_adapted_entries.Count;manualOrdinaryIncluded=$true;selectedPreflightCount=$selected.Count;overlaps=@($selected|Where-Object{"$_.class" -in $accepted});excludedAcceptedEntries=@($accepted|Where-Object{$_ -like "$event/*"})}
$src=@((Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),(Join-Path $root 'decompiled/roundtrip-candidates/events-v4/tools/EventEvidence.java'),(Join-Path $scope 'tools/PayloadOriginalScan.java'))
Save (Join-Path $evidence 'tool-inputs.json') @($src+$asm|ForEach-Object{@{path=Rel $_;sha256=Hash $_}})
if((Run 'build-tools' $javac (@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-cp',($asm-join ';'),'-d',$tools)+$src)) -ne 0){throw 'Tool compilation failed'}
[void](Run 'javac-version' $javac @('-version'))
[void](Run 'java-version' $java @('-version'))
if((Run 'original-preflight' $java @('-Xmx768m','-cp',$toolcp,'PayloadOriginalScan',$jar,(Join-Path $scope 'preflight-owners.txt'),(Join-Path $evidence 'original-preflight.json'))) -ne 0){throw 'Original scan failed'}
$scan=Get-Content (Join-Path $evidence 'original-preflight.json') -Raw|ConvertFrom-Json
$derivation=@();$exclusions=@()
foreach($u in $scan.sourceUnits){
 $unsupported=@($u.allOriginalClasses|Where-Object{!$_.parserSupported})
 if($unsupported.Count){$exclusions+=@{sourceOwner=$u.sourceOwner;reason='UNSUPPORTED_ORIGINAL_METADATA_NO_COMPILER_RETRY';classes=$unsupported};continue}
 $relative="$($u.sourceOwner).java";$from=Join-Path $root "decompiled/render-complete/readable/$relative";$to=Join-Path $scope "sources/$relative"
 New-Item -ItemType Directory -Path (Split-Path $to -Parent) -Force|Out-Null;Copy-Item -LiteralPath $from -Destination $to
 $derivation+=@{source=Rel $from;sourceSha256=Hash $from;candidate=Rel $to;candidateSha256=Hash $to;owner=$u.sourceOwner;expectedOriginalEntries=@($u.allOriginalClasses.entry);changes='NONE: exact complete readable Java unit'}
}
Save (Join-Path $evidence 'metadata-exclusions.json') $exclusions
Save (Join-Path $evidence 'source-derivation.json') $derivation
Save (Join-Path $evidence 'setup-result.json') @{status='COMPLETE';preflightUnits=$scan.sourceUnits.Count;supportedSourceUnits=$derivation.Count;excludedMetadataUnits=$exclusions.Count;targetClassesLoadedOrExecuted=$false}
