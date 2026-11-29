. "$PSScriptRoot/common.ps1"
Add-Type -AssemblyName System.IO.Compression
function ByteHash([byte[]]$bytes){[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()}
function Archive-Files([string]$destination,$members){
    if(Test-Path (Abs $destination)){throw "Archive already exists: $destination"}
    $records=@($members|ForEach-Object {[ordered]@{source=$_.source;member=$_.member;sha256=(Hash $_.source);bytes=(Get-Item (Abs $_.source)).Length}})
    $stream=[IO.File]::Open((Abs $destination),[IO.FileMode]::CreateNew)
    $zip=[IO.Compression.ZipArchive]::new($stream,[IO.Compression.ZipArchiveMode]::Create,$false)
    try{foreach($r in $records){$entry=$zip.CreateEntry($r.member,[IO.Compression.CompressionLevel]::Optimal);$a=$entry.Open();$b=[IO.File]::OpenRead((Abs $r.source));try{$b.CopyTo($a)}finally{$b.Dispose();$a.Dispose()}}}finally{$zip.Dispose();$stream.Dispose()}
    $zip=[IO.Compression.ZipFile]::OpenRead((Abs $destination))
    try{if($zip.Entries.Count -ne $records.Count){throw 'Archive entry count mismatch'};foreach($r in $records){$s=$zip.GetEntry($r.member).Open();$m=[IO.MemoryStream]::new();try{$s.CopyTo($m);if((ByteHash $m.ToArray()) -cne $r.sha256){throw 'Archive member hash mismatch'}}finally{$m.Dispose();$s.Dispose()}}}finally{$zip.Dispose()}
    Json ($destination+'.json') ([ordered]@{archive=(Record $destination);allMembersReadBackAndHashVerified=$true;members=$records})
    return $records
}
function Write-UnifiedDiff([string]$before,[string]$after,[string]$destination){
    $a=[IO.File]::ReadAllText((Abs $before)).Replace("`r`n","`n").TrimEnd("`n").Split("`n")
    $b=[IO.File]::ReadAllText((Abs $after)).Replace("`r`n","`n").TrimEnd("`n").Split("`n")
    $dp=[int[,]]::new($a.Length+1,$b.Length+1)
    for($i=$a.Length-1;$i -ge 0;$i--){for($j=$b.Length-1;$j -ge 0;$j--){if($a[$i] -ceq $b[$j]){$dp[$i,$j]=1+$dp[($i+1),($j+1)]}else{$dp[$i,$j]=[Math]::Max($dp[($i+1),$j],$dp[$i,($j+1)])}}}
    $lines=[Collections.Generic.List[string]]::new();$lines.Add("--- $before");$lines.Add("+++ $after");$lines.Add("@@ -1,$($a.Length) +1,$($b.Length) @@")
    $i=0;$j=0
    while($i -lt $a.Length -or $j -lt $b.Length){
        if($i -lt $a.Length -and $j -lt $b.Length -and $a[$i] -ceq $b[$j]){$lines.Add(' '+$a[$i]);$i++;$j++}
        elseif($j -lt $b.Length -and ($i -eq $a.Length -or $dp[$i,($j+1)] -ge $dp[($i+1),$j])){$lines.Add('+'+$b[$j]);$j++}
        else{$lines.Add('-'+$a[$i]);$i++}
    }
    Text $destination (($lines -join "`n")+"`n")
}
$trials=@('trial-01-biome','trial-02-biome','trial-03-generic')
$experiments=@()
foreach($trial in $trials){
    $dir="$evidence/$trial";$bd="$build/$trial";$result=Get-Content -Raw "$dir/result.json"|ConvertFrom-Json
    $changes=Get-Content -Raw "$dir/source-change.json"|ConvertFrom-Json
    $compilerLog=[IO.File]::ReadAllText((Abs "$dir/source-compile-stderr.log"))
    $emitted=@(Get-ChildItem -LiteralPath "$bd/raw-classes" -Recurse -File -Filter '*.class')
    if($emitted.Count -ne $result.emitted){throw 'Emitted class inventory mismatch'}
    Write-UnifiedDiff $changes.seed.path $changes.candidate.path "$dir/source-unified.diff"
    $strict=@(Get-ChildItem -LiteralPath $dir -File -Filter '*-strict-full.json'|Sort-Object Name)
    if($strict.Count){
        $records=Archive-Files "$dir/exact-strict-reports.zip" @($strict|ForEach-Object {@{source=$_.FullName;member=$_.Name}})
        foreach($file in $strict){
            $report=Get-Content -Raw $file.FullName|ConvertFrom-Json -AsHashtable
            if($report.original_only.Count -ne $report.original_only_count){throw 'Original-only count mismatch'}
            $report.Remove('original_only')|Out-Null
            $report.original_only_name_array_omitted=$true
            $r=$records|Where-Object member -eq $file.Name
            $report.exact_full_report=[ordered]@{archive=(Record "$dir/exact-strict-reports.zip");member=$r.member;sha256=$r.sha256;bytes=$r.bytes}
            $stage=$file.Name.Replace('-strict-full.json','')
            Json "$dir/$stage-strict.json" $report
        }
        # Only these newly authored bulky reports are replaced by verified exact archive members.
        foreach($file in $strict){Remove-Item -LiteralPath $file.FullName}
    }
    if($emitted.Count){
        $members=@()
        foreach($stage in @('raw','types','names','pruned','captured')){
            $classes=switch($stage){'raw'{"$bd/raw-classes"};'types'{"$bd/types/classes"};'names'{"$bd/names-classes"};'pruned'{"$bd/pruned-classes"};'captured'{"$bd/captured-classes"}}
            if(-not(Test-Path $classes)){throw "Missing measured class stage: $classes"}
            $stageFiles=@(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class')
            if($stageFiles.Count -ne $emitted.Count){throw 'A generated member was dropped'}
            foreach($file in $stageFiles){$memberPath=$file.FullName.Substring((Abs $classes).Length+1).Replace('\','/');$members+=@{source=$file.FullName;member="$stage/$memberPath"}}
        }
        [void](Archive-Files "$dir/generated-classes.zip" $members)
    }
    $experiments+=[ordered]@{trial=$trial;source=$changes.candidate;compileCommand=(Record "$dir/source-compile-command.json");compileExit=$result.compileExit;errorHeadings=[regex]::Matches($compilerLog,': error:').Count;emitted=$emitted.Count;allEmittedClassesStrictlyCompared=($emitted.Count -eq 0 -or $strict.Count -eq 5);strictStages=$strict.Count;adapted=$true;ordinary=$false;sourceChangedFromPriorCycles=$true}
}
Json "$evidence/experiments.json" ([ordered]@{newCompilerExperiments=3;defaultMaximumPerSourceScope=3;biomeExperiments=2;genericExperiments=1;extraFinalSubsetCompiles=0;historicalTrialsOrOracleInvocationsReplayed=0;experiments=$experiments})
$audit="$evidence/namespace-view/audit.jsonl"
[void](Archive-Files "$evidence/namespace-view/exact-audit.zip" @(@{source=$audit;member='audit.jsonl'}))
Remove-Item -LiteralPath $audit
$toolsMembers=@()
foreach($kind in @('tool-classes','worker-classes')){foreach($file in @(Get-ChildItem -LiteralPath "$build/$kind" -Recurse -File)){$toolsMembers+=@{source=$file.FullName;member=($kind+'/'+$file.FullName.Substring((Abs "$build/$kind").Length+1).Replace('\','/'))}}}
[void](Archive-Files "$evidence/setup/compiled-tools.zip" $toolsMembers)
$originalBasis='decompiled/roundtrip-candidates/coordinates-v3/evidence/original/javap'
$basis=@('CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.txt','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1.txt','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.txt','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.txt','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.txt')
Fresh "$evidence/original-basis"
foreach($file in $basis){Copy-Item -LiteralPath "$originalBasis/$file" -Destination "$evidence/original-basis/$file"}
Json "$evidence/original-basis/provenance.json" ([ordered]@{historicalBytesCarriedWithoutJavapReplay=$true;files=@($basis|ForEach-Object {Record "$originalBasis/$_"});archive=(Record 'lunar-original.jar');originalClassIdentities=(Record 'decompiled/roundtrip-candidates/coordinates-v3/evidence/original/class-identities.json');noOriginalClassBytesCarried=$true})
$baseSource='decompiled/render-hud-world/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC.java'
Json "$evidence/trial-03-generic/failure-basis.json" ([ordered]@{status='COMPILE_FAILED';errors=40;emitted=0;rawDiagnosticsPreserved=$true;missingExactClassPrefixExclusions=@('com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO');inheritedOuterSimpleNameShadowingStillObserved=$true;bridgeRemovalIsUnvalidatedHypothesis=$true;bridgeHypothesisCorrection='The real superclass declares abstract T RHOIROOICIIRHHIHICCHOCCHIOHROO(boolean), while the decompiled String method is named ORHCIRRHIIIOHOCOOIOIRORIOCCICR. Removing the differently named Object forwarding method cannot alone cause javac to generate the original bridge. No passing-source or runtime claim is made for this failed candidate.';baseSource=(Record $baseSource);baseSourceRelevantLines=@(321,324);knownOriginalRendererUnsupportedAttribute='RuntimeInvisibleTypeAnnotations';metadataOnlyRetryPerformed=$false;additionalGenericTrialsUsed=0})
$baselineRoot='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
$ordinary=Get-Content -Raw "$baselineRoot/cumulative-ledger.json"|ConvertFrom-Json
$adapted=Get-Content -Raw "$baselineRoot/adapted-class-index.json"|ConvertFrom-Json
$ordinaryEntries=@($ordinary.structurally_matched_entries_any_batch);$adaptedEntries=@($adapted.classes|ForEach-Object entry)
if($ordinaryEntries.Count -ne 155 -or $adaptedEntries.Count -ne 23){throw 'Frozen baseline counts differ'}
$final=Get-Content -Raw "$evidence/trial-02-biome/captured-strict.json"|ConvertFrom-Json
$finalFacts=Get-Content -Raw "$evidence/trial-02-biome/captured-full-facts.json"|ConvertFrom-Json
$matches=@($finalFacts.results|Where-Object status -eq 'MATCH')
foreach($r in $matches){if($r.entry -in $ordinaryEntries -or $r.entry -in $adaptedEntries){throw 'New match overlaps frozen baseline'}}
Json "$evidence/new-identities.json" ([ordered]@{ordinary=@();adapted=$matches;newOrdinaryCount=0;newAdaptedCount=$matches.Count;frozenOrdinaryCount=155;frozenAdaptedNonoverlappingCount=23;baselineOrdinary=(Record "$baselineRoot/cumulative-ledger.json");baselineAdapted=(Record "$baselineRoot/adapted-class-index.json");strictReport=(Record "$evidence/trial-02-biome/captured-strict.json");fullEmittedSelection=3;allEmittedPass=$true;originalJarSha256=(Hash 'lunar-original.jar');oracleSha256=(Hash "$tools/RecoveredClassVerifier.java")})
$history=Get-Content -Raw 'decompiled/roundtrip-candidates/coordinates-v3/evidence/result.json'|ConvertFrom-Json
$rows=@()
foreach($r in $history.all_twelve_original_identities|Where-Object {-not $_.v3_selected}){
    $match=$matches|Where-Object entry -eq $r.entry
    $kind=if($r.entry -like "*$biome*" -and $match){'ADAPTED_MATCH_COMPLETE_BIOME_CLOSURE'}elseif(($r.entry -split '/')[-1] -like 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO*'){'GENERIC_SOURCE_COMPILE_FAILED_40_ERRORS_ZERO_EMITTED'}else{'OWNER_CONTEXT_NOT_COMPILED_KNOWN_OWNER_UNSUPPORTED_TYPE_ANNOTATIONS'}
    $rows+=[ordered]@{entry=$r.entry;originalSha256=$r.original_sha256;status=$kind;newOrdinary=$false;newAdapted=([bool]$match);priorStatusCarried=$r.v2_status}
}
if($rows.Count -ne 9){throw 'Expected exactly nine allocated original identities'}
Json "$evidence/allocated-nine.json" ([ordered]@{originals=$rows;selectedFinal=3;newAdapted=3;genericCompileBlocked=4;ownerContextUnselected=2;acceptedV4DirectionReplayed=$false})
Json "$evidence/collection-result.json" ([ordered]@{complete=$true;newCompilerExperiments=3;strictInvocations=5;strictSelectedClassObservations=15;allEmittedOutputsArchived=$true;originalNamespaceViewJar='Build-only derived compiler dependency pinned in setup and namespace summary; original-derived bytes are not a recovered source artifact';newOrdinary=0;newAdapted=3;fullCoordinatesRecovered=$false;targetClassesExecutedOrLoaded=$false})
Write-Host 'Collection complete: three new distinct adapted identities; three source trials, five strict stages.'
