param([Parameter(Mandatory)][ValidateSet('raw-support','registered')][string]$Trial)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $Root
$Own = 'decompiled/roundtrip-candidates/apollo-options-v5'
$Evidence = "$Own/evidence/trials/$Trial"
$Build = "fabric-mod/build/apollo-options-v5-$Trial"
if ((Test-Path $Evidence) -or (Test-Path $Build)) { throw 'Completed or partial trial exists; inspect without replay.' }
New-Item -ItemType Directory -Path $Evidence -Force | Out-Null
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save([string]$Path, $Value) { $Value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM }
$Java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$Compiler = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe'
$Javap = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe'
$Manifest = if ($Trial -eq 'registered') { 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-options-v5.json' } else { "$Own/evidence/raw-support-manifest.json" }
$Selection = Get-Content "$Own/selection.json" -Raw | ConvertFrom-Json
$Batch = Get-Content $Manifest -Raw | ConvertFrom-Json
Copy-Item $Manifest "$Evidence/manifest.json"
$SourceHashes = @($Batch.sources | ForEach-Object { $p = "$($Batch.sourceRoot)/$_"; [ordered]@{source=$_;path=$p;sha256=Hash $p} })
Save "$Evidence/source-inputs.json" $SourceHashes
$RunnerArgs = @('-Xmx768m',(Join-Path $Root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'),'--workspace-root',$Root,'--manifest',(Join-Path $Root $Manifest),'--output',(Join-Path $Root $Build),'--javac',$Compiler,'--timeout-seconds','120')
Save "$Evidence/invocation.json" ([ordered]@{ command=@($Java)+$RunnerArgs; invocation_count=1; status='STARTED'; output=$Build; compiler=$Compiler; oracle_unchanged=$true; target_classes_loaded_or_executed=$false })
& $Java @RunnerArgs 2>&1 | Set-Content "$Evidence/runner.log" -Encoding utf8NoBOM
$RunnerExit = $LASTEXITCODE
$Report = Get-Content "$Build/report.json" -Raw | ConvertFrom-Json
$SeparateVerifier = $null
if ($Report.compile_exit -ne 0 -and @($Report.generated_class_entries).Count -gt 0) {
    $VerifierArgs = @('-Xmx768m',(Join-Path $Root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),'--original',(Join-Path $Root 'lunar-original.jar'),'--recompiled',(Join-Path $Root "$Build/classes"),'--output',(Join-Path $Root "$Build/class-equivalence.json"))
    & $Java @VerifierArgs 2>&1 | Set-Content "$Build/class-equivalence.log" -Encoding utf8NoBOM
    $SeparateVerifier = [ordered]@{command=@($Java)+$VerifierArgs;exit=$LASTEXITCODE;reason='Strictly compare every emitted sibling despite failed compilation';invocation_count=1}
}
foreach ($Name in @('report.json','compiler.args','compile.log','javac-version.log','verifier-compile.log','class-equivalence.log')) {
    if (Test-Path "$Build/$Name") { Copy-Item "$Build/$Name" "$Evidence/$Name" }
}
$Generated = @($Report.generated_class_entries | Sort-Object)
$Expected = @($Selection.sources | Where-Object {$Batch.sources -ccontains $_.source} | ForEach-Object {$_.original_entries} | Sort-Object)
$EmittedRecords = @($Generated | ForEach-Object { [ordered]@{entry=$_;sha256=Hash "$Build/classes/$_";bytes=(Get-Item "$Build/classes/$_").Length} })
$StrictSummary = $null
$StrictHash = $null
if (Test-Path "$Build/class-equivalence.json") {
    $Strict = Get-Content "$Build/class-equivalence.json" -Raw | ConvertFrom-Json -AsHashtable
    $StrictHash = Hash "$Build/class-equivalence.json"
    $Strict.Remove('original_only') | Out-Null
    Save "$Evidence/strict.compact.json" $Strict
    $StrictSummary = [ordered]@{selected=$Strict.selected;matched=$Strict.matched;mismatched=$Strict.mismatched;unresolved=$Strict.unresolved;original_missing=$Strict.original_missing;errors=$Strict.errors;selected_scope_matches=$Strict.selected_scope_matches;original_only_count=$Strict.original_only_count}
    if (@($Strict.results).Count -ne $Generated.Count) { throw 'Emitted/report coverage mismatch' }
    foreach ($Row in $EmittedRecords) {
        $r = @($Strict.results | Where-Object {$_.entry -ceq $Row.entry})
        if ($r.Count -ne 1 -or $r[0].recompiled_sha256 -ne $Row.sha256) { throw "Strict report/output identity mismatch: $($Row.entry)" }
    }
    Compress-Archive -LiteralPath "$Build/class-equivalence.json" -DestinationPath "$Evidence/strict-full.zip" -CompressionLevel Optimal
}
if ($Generated.Count -gt 0) {
    [IO.Compression.ZipFile]::CreateFromDirectory((Join-Path $Root "$Build/classes"),(Join-Path $Root "$Evidence/emitted-classes.zip"))
    $ClassNames = @($Generated | ForEach-Object {$_.Substring(0,$_.Length-6).Replace('/','.')})
    $JavapArgs = @('-classpath',(Join-Path $Root "$Build/classes"),'-p','-c','-s','-verbose') + $ClassNames
    & $Javap @JavapArgs 2>&1 | Set-Content "$Evidence/candidate-jdk8-verbose.txt" -Encoding utf8NoBOM
    $JavapExit = $LASTEXITCODE
    Save "$Evidence/disassembly-invocation.json" ([ordered]@{command=@($Javap)+$JavapArgs;exit=$JavapExit})
    if ($JavapExit -ne 0) { throw 'Candidate disassembly failed' }
}
foreach ($s in $SourceHashes) { if ((Hash $s.path) -ne $s.sha256) { throw 'Source changed during measurement' } }
$ClosureDiff = @(Compare-Object -ReferenceObject $Expected -DifferenceObject $Generated -CaseSensitive)
Save "$Evidence/trial.json" ([ordered]@{ schema='apollo-options-v5-trial-v1';trial=$Trial;runner_exit=$RunnerExit;compile_exit=$Report.compile_exit;status=$Report.status;source_count=@($Batch.sources).Count;generated_count=$Generated.Count;expected_count=$Expected.Count;closure_matches=($ClosureDiff.Count -eq 0);closure_differences=$ClosureDiff;emitted=$EmittedRecords;strict=$StrictSummary;strict_full_sha256=$StrictHash;strict_full_archive='strict-full.zip';all_emitted_classes_preserved=($Generated.Count -eq 0 -or (Test-Path "$Evidence/emitted-classes.zip"));separate_verifier=$SeparateVerifier;no_replay=$true;candidate_only_adaptations=@() })
Write-Output "$Trial runner_exit=$RunnerExit compile_exit=$($Report.compile_exit) status=$($Report.status) generated=$($Generated.Count)"
if ($null -ne $StrictSummary) { $StrictSummary | ConvertTo-Json -Compress -Depth 5 }
