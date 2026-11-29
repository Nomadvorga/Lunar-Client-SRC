$ErrorActionPreference='Stop'
$root='D:\projects\Lunar-client-crack'
$scope=Join-Path $root 'decompiled/roundtrip-candidates/f3-v2'
$ev=Join-Path $scope 'evidence'
$manifestPath=Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/f3-v2.json'
$manifest=Get-Content -Raw $manifestPath | ConvertFrom-Json
function Hash($p){(Get-FileHash -Algorithm SHA256 -LiteralPath $p).Hash.ToLowerInvariant()}
function SaveJson($p,$v){[IO.File]::WriteAllText($p,(($v | ConvertTo-Json -Depth 100)+"`n"),[Text.UTF8Encoding]::new($false))}
$previous=Get-Content -Raw (Join-Path $ev 'previous-run-02.selected-results.json') | ConvertFrom-Json
$baseline=Get-Content -Raw (Join-Path $ev 'run-01-baseline.selected-results.json') | ConvertFrom-Json
$experiment=Get-Content -Raw (Join-Path $ev 'run-02-lexical-scopes.selected-results.json') | ConvertFrom-Json
$final=Get-Content -Raw (Join-Path $ev 'run-03-final.selected-results.json') | ConvertFrom-Json
$report=Get-Content -Raw (Join-Path $ev 'run-03-final.report.json') | ConvertFrom-Json
$factChanges=[Collections.Generic.List[object]]::new()
$classChecks=[Collections.Generic.List[object]]::new()
foreach($r in $final.results){
    $p=@($previous.results | Where-Object entry -eq $r.entry)[0]
    $b=@($baseline.results | Where-Object entry -eq $r.entry)[0]
    $x=@($experiment.results | Where-Object entry -eq $r.entry)[0]
    $classChecks.Add(@{entry=$r.entry;prior_to_baseline_class_hash_equal=($p.recompiled_sha256 -eq $b.recompiled_sha256);scoped_to_final_class_hash_equal=($x.recompiled_sha256 -eq $r.recompiled_sha256);original_class_sha256=$r.original_sha256;baseline_class_sha256=$b.recompiled_sha256;final_class_sha256=$r.recompiled_sha256;final_differing_facts=@($r.differences).Count})
    foreach($d in $r.differences){
        $bd=@($b.differences | Where-Object fact -eq $d.fact)[0]
        $factChanges.Add(@{entry=$r.entry;fact=$d.fact;original=$d.original;baseline=$bd.recompiled;final=$d.recompiled;changed_by_source_scope=($bd.recompiled -ne $d.recompiled);strict_fact_resolved=$false})
    }
}
$changes=@(
    @{helper='CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC';method='ROCIORCCCCHRRRORROICROOIHRRHCH';change='Scope n and threshold-return before final fallback';original_evidence='original javap bci20 chop1: locals []';baseline_locals='[this,int]';final_locals='[this]';remaining='Implicit receiver is retained'},
    @{helper='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';method='ROCIORCCCCHRRRORROICROOIHRRHCH';change='Scope n and threshold-return before final fallback';original_evidence='original javap bci22 chop1: locals []';baseline_locals='[this,int]';final_locals='[this]';remaining='Implicit receiver is retained'},
    @{helper='CRRRHIIOROHIIOHRHHHRHOHIHCROHC';method='ROCIORCCCCHRRRORROICROOIHRRHCH';change='Scope n and all threshold-returns before final fallback';original_evidence='original full frame [top,int], terminal chop2 to locals []';baseline_locals='[this,int]';final_locals='[this]';remaining='Original early receiver TOP and terminal removal cannot be reproduced by these source scopes'},
    @{helper='ICOIIRIRRICCHHCCHRIHCHIROCOOHO';method='ROCIORCCCCHRRRORROICROOIHRRHCH';change='Scope n and all threshold-returns before final fallback';original_evidence='original full frame [top,int], terminal chop2 to locals []';baseline_locals='[this,int]';final_locals='[this]';remaining='Original early receiver TOP and terminal removal cannot be reproduced by these source scopes'},
    @{helper='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';method='CRHIOOHRROIRHIOCIOCIOCIOHHOOCO';change='Scope timestamp and elapsed-time locals before implicit terminal return';original_evidence='original first append long, terminal chop2 to locals []';baseline_locals='[this,long,long]';final_locals='[this]';remaining='Implicit receiver is retained'},
    @{helper='CRRRHIIOROHIIOHRHHHRHOHIHCROHC';method='CIRRCIHCOOOOCCHRIRCHCOICCIHOHO';change='Scope timestamp and elapsed-time locals before implicit terminal return';original_evidence='original first append long, terminal chop2 to locals []';baseline_locals='[this,long,long]';final_locals='[this]';remaining='Implicit receiver is retained'}
)
$sourceChanges=@($manifest.sources | ForEach-Object {
    $b=Join-Path $ev "baseline-sources/$_";$f=Join-Path $scope "sources/$_"
    @{source=$_;baseline_sha256=(Hash $b);final_sha256=(Hash $f);changed=((Hash $b) -ne (Hash $f));changes=@($changes | Where-Object helper -eq ([IO.Path]::GetFileNameWithoutExtension($_)))}
})
SaveJson (Join-Path $ev 'source-changes.json') $sourceChanges
SaveJson (Join-Path $ev 'all-strict-differences.json') @($factChanges.ToArray())
SaveJson (Join-Path $ev 'class-hash-checks.json') @($classChecks.ToArray())
$zip=[IO.Compression.ZipFile]::OpenRead((Join-Path $root 'lunar-original.jar'))
try{
    $classes=@($manifest.sources | ForEach-Object {$_.Replace('.java','.class')}) + @($manifest.hiddenClasspathClasses | ForEach-Object {$_.Replace('.','/')+'.class'})
    $metadata=@(foreach($entry in $classes){
        $z=$zip.GetEntry($entry);if($null -eq $z){throw "Missing original $entry"}
        $s=$z.Open();$ms=[IO.MemoryStream]::new();$s.CopyTo($ms);$s.Dispose();$bytes=$ms.ToArray();$ms.Dispose()
        $sha=[Security.Cryptography.SHA256]::Create();$digest=[Convert]::ToHexString($sha.ComputeHash($bytes)).ToLowerInvariant();$sha.Dispose()
        @{entry=$entry;sha256=$digest;size=$bytes.Length;major=([int]$bytes[6]*256+[int]$bytes[7]);minor=([int]$bytes[4]*256+[int]$bytes[5]);hidden_from_compiler=($manifest.hiddenClasspathClasses -contains $entry.Replace('.class','').Replace('/','.'))}
    })
    SaveJson (Join-Path $ev 'original-class-hashes.json') $metadata
}finally{$zip.Dispose()}
$differentFacts=@($final.results | ForEach-Object {$_.differences})
$expectedEntries=@($manifest.sources | ForEach-Object {$_.Replace('.java','.class')} | Sort-Object)
$actualEntries=@($report.generated_class_entries | Sort-Object)
$emissionComplete=(($expectedEntries | ConvertTo-Json -Compress) -eq ($actualEntries | ConvertTo-Json -Compress))
$finalSnapshotMatches=@($manifest.sources | Where-Object {
    (Hash (Join-Path $scope "sources/$_")) -ne (Hash (Join-Path $ev "run-03-final-sources/$_"))
}).Count -eq 0
$toolchain=Get-Content -Raw (Join-Path $ev 'toolchain.json') | ConvertFrom-Json
if(-not $emissionComplete -or -not $finalSnapshotMatches){throw 'Final manifest emission or source snapshot drift'}
if($report.compiler_java_launcher_sha256 -ne $toolchain.java17.sha256 -or $report.compiler_launcher_sha256 -ne $toolchain.javac17.sha256){throw 'Compiler identity differs from JDK17 baseline'}
if($differentFacts.Count -ne 11 -or @($differentFacts | Where-Object {$_.fact -notlike '*/Code/StackMapTable'}).Count -ne 0){throw 'Unexpected final strict differences'}
if(@($classChecks | Where-Object {-not $_.prior_to_baseline_class_hash_equal -or -not $_.scoped_to_final_class_hash_equal}).Count -ne 0){throw 'Class hash baseline or final replay mismatch'}
$unexpectedList=@(Get-ChildItem $ev -File -Filter '*.json' | Select-String -Pattern '"original_only"\s*:')
if($unexpectedList.Count -ne 0){throw 'Durable compact evidence contains original_only list'}
$summary=@{
    schema='f3-v2-source-only-roundtrip-evidence-v1';status=$report.status
    compilation=@{release=$manifest.release;compiler=$report.compiler_version;compile_exit=$report.compile_exit;emitted_classes=@($report.generated_class_entries).Count;compiler_java_launcher_sha256=$report.compiler_java_launcher_sha256;compiler_launcher_sha256=$report.compiler_launcher_sha256}
    strict=@{policy=$final.policy;selected=$final.selected;matched=$final.matched;mismatched=$final.mismatched;unresolved=$final.unresolved;original_missing=$final.original_missing;original_only_count=$final.original_only_count;differing_facts=$differentFacts.Count;all_differing_facts_are_stackmaps=(@($differentFacts | Where-Object {$_.fact -notlike '*/Code/StackMapTable'}).Count -eq 0);returned_differences_truncated=$false}
    experiment=@{independent_baseline_reproduces_prior_class_hashes=(@($classChecks | Where-Object {-not $_.prior_to_baseline_class_hash_equal}).Count -eq 0);final_class_hashes_equal_scoped_run=(@($classChecks | Where-Object {-not $_.scoped_to_final_class_hash_equal}).Count -eq 0);source_lifetime_changes=6;changed_stackmap_facts=@($factChanges | Where-Object changed_by_source_scope).Count;strict_facts_resolved=0;source_experiment_count=1;independent_baseline_runs=1;final_recheck_runs=1}
    limitation='Installed javac17 Gen.initCode defines implicit this and parameters before visitBlock establishes lexical scope boundaries; endScopes drops only later registers. All five original helpers require receiver TOP/removal in at least one frame. Retained source scopes remove six locations of obsolete explicit locals but cannot end the receiver or parameter scope while preserving original instance contracts and exact instructions. No further source-only permutation is justified.'
    original_jar_sha256=$final.original_jar_sha256;original_class_entries=$final.original_class_entries
    hiddenClasspathClasses=$manifest.hiddenClasspathClasses;classpath=$manifest.classpath
    actual_dependency_inputs=@($report.inputs | Where-Object {$_.path -like '*.jar'})
    target_classes_loaded_or_executed=$false;output_classfile_or_frame_rewriting=$false;verifier_relaxed=$false;owner_investigated=$false;agent9_dependency=$false
    source_text_identity_proven=$false;whole_client_parity=$false;runtime_tested=$false
    final_manifest_emits_every_source=$emissionComplete;final_source_snapshot_matches=$finalSnapshotMatches;actual_jdk17_identity_confirmed=$true;durable_original_only_list_omitted=$true
    final_notes_sha256=(Hash (Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/f3-v2.md'));final_manifest_sha256=(Hash $manifestPath)
}
SaveJson (Join-Path $ev 'evidence.json') $summary
SaveJson (Join-Path $ev 'artifact-hashes.json') @(Get-ChildItem $ev -File | Where-Object {$_.Name -notin @('artifact-hashes.json','checks.json')} | Sort-Object Name | ForEach-Object {@{path=$_.Name;sha256=(Hash $_.FullName);bytes=$_.Length}})
& (Join-Path $ev 'cycle.ps1') -Mode Check
Write-Output ($summary | ConvertTo-Json -Depth 10)
