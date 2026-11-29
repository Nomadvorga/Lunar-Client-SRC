param([Parameter(Mandatory)][ValidateSet('raw-enums','field-initializers','raw-messages','registered')][string]$Trial)
. "$PSScriptRoot/common.ps1"
$Evidence="$Own/evidence/trials/$Trial"
$Build="fabric-mod/build/apollo-protobuf-v6-$Trial"
if ((Test-Path $Evidence) -or (Test-Path $Build)) { throw 'Completed/partial trial exists; never replay.' }
New-Item -ItemType Directory -Path $Evidence -Force | Out-Null
$Manifest=if ($Trial -eq 'registered') {'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-protobuf-v6.json'} else {"$Own/evidence/$Trial-manifest.json"}
$Selection=Get-Content "$Own/selection.json" -Raw | ConvertFrom-Json
if ($Trial -eq 'raw-messages') { $Selection=Get-Content "$Own/implementation-selection.json" -Raw | ConvertFrom-Json }
$Batch=Get-Content $Manifest -Raw | ConvertFrom-Json
Copy-Item $Manifest "$Evidence/manifest.json"
$Sources=@($Batch.sources | ForEach-Object { $p="$($Batch.sourceRoot)/$_"; [ordered]@{source=$_;path=$p;sha256=Hash $p} })
Save "$Evidence/source-inputs.json" $Sources
$Args=@('-Xmx768m',(Join-Path $Root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'),'--workspace-root',$Root,'--manifest',(Join-Path $Root $Manifest),'--output',(Join-Path $Root $Build),'--javac',$Compiler,'--timeout-seconds','120')
Save "$Evidence/invocation.json" ([ordered]@{command=@($Java)+$Args;invocation_count=1;status='STARTED';output=$Build;compiler=$Compiler;target_classes_loaded_or_executed=$false})
& $Java @Args 2>&1 | Set-Content "$Evidence/runner.log" -Encoding utf8NoBOM
$RunnerExit=$LASTEXITCODE
$Report=Get-Content "$Build/report.json" -Raw | ConvertFrom-Json
$Separate=$null
if ($Report.compile_exit -ne 0 -and @($Report.generated_class_entries).Count -gt 0) {
    $VArgs=@('-Xmx768m',(Join-Path $Root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),'--original',(Join-Path $Root 'lunar-original.jar'),'--recompiled',(Join-Path $Root "$Build/classes"),'--output',(Join-Path $Root "$Build/class-equivalence.json"))
    & $Java @VArgs 2>&1 | Set-Content "$Build/class-equivalence.log" -Encoding utf8NoBOM
    $Separate=@{command=@($Java)+$VArgs;exit=$LASTEXITCODE;invocation_count=1;reason='Compare every output despite failed compiler.'}
}
foreach ($n in @('report.json','compiler.args','compile.log','javac-version.log','verifier-compile.log','class-equivalence.log')) { if (Test-Path "$Build/$n") { Copy-Item "$Build/$n" "$Evidence/$n" } }
$Generated=@($Report.generated_class_entries | Sort-Object)
$Expected=@($Selection.sources | Where-Object {$Batch.sources -ccontains $_.source} | ForEach-Object {$_.original_entries} | Sort-Object)
$Emitted=@($Generated | ForEach-Object { [ordered]@{entry=$_;sha256=Hash "$Build/classes/$_";bytes=(Get-Item "$Build/classes/$_").Length} })
$StrictSummary=$null; $StrictHash=$null
if (Test-Path "$Build/class-equivalence.json") {
    $Strict=Get-Content "$Build/class-equivalence.json" -Raw | ConvertFrom-Json -AsHashtable
    $StrictHash=Hash "$Build/class-equivalence.json"
    $Strict.Remove('original_only') | Out-Null
    Save "$Evidence/strict.compact.json" $Strict
    $StrictSummary=[ordered]@{selected=$Strict.selected;matched=$Strict.matched;mismatched=$Strict.mismatched;unresolved=$Strict.unresolved;original_missing=$Strict.original_missing;errors=$Strict.errors;selected_scope_matches=$Strict.selected_scope_matches;original_only_count=$Strict.original_only_count}
    if (@($Strict.results).Count -ne $Generated.Count) { throw 'Output/report coverage mismatch.' }
    foreach ($r in $Emitted) { $v=@($Strict.results | Where-Object {$_.entry -ceq $r.entry}); if ($v.Count -ne 1 -or $v[0].recompiled_sha256 -ne $r.sha256) { throw 'Output/report hash mismatch.' } }
    Compress-Archive -LiteralPath "$Build/class-equivalence.json" -DestinationPath "$Evidence/strict-full.zip" -CompressionLevel Optimal
}
if ($Generated.Count -gt 0) {
    [IO.Compression.ZipFile]::CreateFromDirectory((Join-Path $Root "$Build/classes"),(Join-Path $Root "$Evidence/emitted-classes.zip"))
    $Names=@($Generated | ForEach-Object {$_.Substring(0,$_.Length-6).Replace('/','.')})
    $DArgs=@('-classpath',(Join-Path $Root "$Build/classes"),'-p','-c','-s','-verbose')+$Names
    & $Javap @DArgs 2>&1 | Set-Content "$Evidence/candidate-jdk8-verbose.txt" -Encoding utf8NoBOM
    $DExit=$LASTEXITCODE
    Save "$Evidence/disassembly-invocation.json" @{command=@($Javap)+$DArgs;exit=$DExit}
    if ($DExit -ne 0) { throw 'Disassembly failed.' }
}
$Snapshot="$Build/source-snapshots"
New-Item -ItemType Directory -Path $Snapshot -Force | Out-Null
foreach ($s in $Sources) { if ((Hash $s.path) -ne $s.sha256) { throw 'Source changed during trial.' }; $p="$Snapshot/$($s.source)"; New-Item -ItemType Directory -Path (Split-Path $p) -Force | Out-Null; Copy-Item -LiteralPath $s.path -Destination $p }
[IO.Compression.ZipFile]::CreateFromDirectory((Join-Path $Root $Snapshot),(Join-Path $Root "$Evidence/source-snapshots.zip"))
$Diff=@(Compare-Object -ReferenceObject $Expected -DifferenceObject $Generated -CaseSensitive)
Save "$Evidence/trial.json" ([ordered]@{schema='apollo-protobuf-v6-trial-v1';trial=$Trial;runner_exit=$RunnerExit;compile_exit=$Report.compile_exit;status=$Report.status;source_count=@($Batch.sources).Count;generated_count=$Generated.Count;expected_count=$Expected.Count;closure_matches=($Diff.Count -eq 0);closure_differences=$Diff;emitted=$Emitted;strict=$StrictSummary;strict_full_sha256=$StrictHash;separate_verifier=$Separate;no_replay=$true;adaptations=@()})
Write-Output "$Trial runner=$RunnerExit compiler=$($Report.compile_exit) generated=$($Generated.Count)"
$StrictSummary | ConvertTo-Json -Compress
