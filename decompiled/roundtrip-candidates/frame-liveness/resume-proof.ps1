param([string]$BuildOutput)
$ErrorActionPreference = 'Stop'
$workspace = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $workspace
$runId = 'agent2-cycle3-resume-' + (Get-Date -Format 'yyyyMMdd-HHmmss') + '-' + [Guid]::NewGuid().ToString('N').Substring(0,8)
if (-not $BuildOutput) { $BuildOutput = "fabric-mod/build/deobfuscation/frame-liveness/$runId" }
$build = [IO.Path]::GetFullPath((Join-Path $workspace $BuildOutput))
$buildRoot = [IO.Path]::GetFullPath((Join-Path $workspace 'fabric-mod/build')) + [IO.Path]::DirectorySeparatorChar
if (-not $build.StartsWith($buildRoot,[StringComparison]::OrdinalIgnoreCase) -or (Test-Path $build)) { throw 'BuildOutput must be NEW below fabric-mod/build' }
$accepted = (Resolve-Path (Join-Path $PSScriptRoot 'evidence/agent2-cycle3-20261129-175547-085dba6e')).Path
$prior = Get-Content (Join-Path $accepted 'summary.json') -Raw | ConvertFrom-Json
$source = (Resolve-Path 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java').Path
$oracle = (Resolve-Path 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java').Path
$original = (Resolve-Path 'lunar-original.jar').Path
$inputClasses = $prior.candidate
$depRoot = (Resolve-Path 'decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies').Path
$analysis = Join-Path $env:USERPROFILE '.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar'
$deps = @((Join-Path $depRoot 'asm-9.8.jar'),(Join-Path $depRoot 'asm-tree-9.8.jar'),(Join-Path $depRoot 'asm-commons-9.8.jar'),(Resolve-Path $analysis).Path)
$java = (Get-Command java).Source
$javac = (Get-Command javac).Source
function Require([bool]$Ok,[string]$Message) { if (-not $Ok) { throw $Message } }
function Hash([string]$Path) { (Get-FileHash -Algorithm SHA256 -LiteralPath $Path).Hash.ToLowerInvariant() }
function Hashes([string[]]$Paths) {
    $result = [ordered]@{}
    foreach ($p in ($Paths | Sort-Object -Unique)) { $result[$p] = Hash $p }
    return $result
}
function Run([string[]]$Arguments,[string]$Log) {
    & $java @Arguments *> $Log
    Require ($LASTEXITCODE -eq 0) "Java command failed; see $Log"
}
$protected = @($original,$oracle,$source,$java,$javac,$PSCommandPath) + $deps
$protected += @(Get-ChildItem 'fabric-mod/tools/deobfuscation' -File -Recurse | ForEach-Object FullName)
$protected += @(Get-ChildItem $inputClasses -File -Recurse | ForEach-Object FullName)
$protected += @((Join-Path $accepted 'summary.json'),(Join-Path $accepted 'original-to-pruned.json'),(Join-Path $accepted 'raw-to-pruned.json'),(Join-Path $accepted 'raw-to-pruned-frame-audit.json'),(Join-Path $accepted 'original-to-pruned-frame-audit.json'))
New-Item -ItemType Directory -Path $build | Out-Null
Write-Host "Resume proof: $runId; collecting protected hashes"
$before = Hashes $protected
$before | ConvertTo-Json -Depth 20 | Set-Content -Encoding UTF8 (Join-Path $build 'protected-before.json')
$result = [ordered]@{
    schema='frame-liveness-resumed-proof-v1'; run=$runId; status='TOOL_ERROR'; build=$build;
    source_sha256=(Hash $source); original_jar_sha256=(Hash $original); oracle_sha256=(Hash $oracle);
    original_frames_or_code_used_to_choose_output=$false; target_client_loaded_or_executed=$false;
    strict_oracle_reexecuted=$false; original_bytes_copied=$false;
    frame_encoding_policy='uniform-compact-v1'; protected_before=$before;
    plain_javac_match=$false; source_identity_proven=$false; runtime_equivalence_proven=$false;
    config_or_fps_compilation_or_renaming=$false;
    interrupted_run='agent2-cycle3-20261129-175847-8a6e135e';
    interrupted_run_completed_tests=0
}
$exit = 2
try {
    Require ($prior.status -eq 'STRUCTURAL_MATCH_POSTBUILD_ONLY' -and $prior.protected_inputs_unchanged) 'Prior proof is not accepted'
    Require ($prior.oracle_sha256 -eq (Hash $oracle) -and $prior.original_jar_sha256 -eq (Hash $original)) 'Prior oracle or original input changed; cannot reuse proof'
    $strictOriginalPath = Join-Path $accepted 'original-to-pruned.json'
    $strictRawPath = Join-Path $accepted 'raw-to-pruned.json'
    $strictOriginal = Get-Content $strictOriginalPath -Raw | ConvertFrom-Json
    $strictRaw = Get-Content $strictRawPath -Raw | ConvertFrom-Json
    Require ($strictOriginal.selected -eq 5 -and $strictOriginal.matched -eq 5 -and $strictOriginal.mismatched -eq 0 -and $strictOriginal.unresolved -eq 0 -and $strictOriginal.original_missing -eq 0 -and $strictOriginal.errors.Count -eq 0 -and $strictOriginal.selected_scope_matches) 'Prior original gate is not a complete five-class match'
    Require ($strictRaw.selected -eq 5 -and $strictRaw.unresolved -eq 0 -and $strictRaw.original_missing -eq 0 -and $strictRaw.original_only_count -eq 0 -and $strictRaw.errors.Count -eq 0) 'Prior preservation gate is incomplete'
    foreach ($r in $strictRaw.results) { foreach ($d in $r.differences) { Require ($d.fact -match '/StackMapTable$') 'Prior preservation gate has a nonframe difference' } }
    $toolClasses = New-Item -ItemType Directory -Path (Join-Path $build 'tool-classes')
    $cp = $deps -join [IO.Path]::PathSeparator
    Write-Host 'Compiling current candidate-only liveness tool'
    & $javac -proc:none -implicit:none -encoding UTF-8 -cp $cp -d $toolClasses.FullName $source *> (Join-Path $build 'tool-compile.log')
    Require ($LASTEXITCODE -eq 0) 'Current source did not compile'
    $runtime = $toolClasses.FullName + [IO.Path]::PathSeparator + $cp
    Write-Host 'Running current synthetic safety controls'
    Run @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--self-test','--source',$source,'--output',(Join-Path $build 'synthetic'),'--report',(Join-Path $build 'synthetic.json')) (Join-Path $build 'synthetic.log')
    $synthetic = Get-Content (Join-Path $build 'synthetic.json') -Raw | ConvertFrom-Json
    Require ($synthetic.status -eq 'SELF_TEST_PASSED' -and $synthetic.passed -eq 39) 'Current safety controls did not pass'
    $result.synthetic_passed = $synthetic.passed
    $snapshot = Join-Path $build 'candidate-input.tsv'
    Write-Host 'Pruning current F3 bytes and linking completed strict proof'
    Run @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--snapshot','--input',$inputClasses,'--report',$snapshot) (Join-Path $build 'snapshot.log')
    $pruned = Join-Path $build 'pruned'
    Run @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--input',$inputClasses,'--expect-input',$snapshot,'--source',$source,'--encoding','compact','--output',$pruned,'--report',(Join-Path $build 'pruning.json')) (Join-Path $build 'pruning.log')
    $pruning = Get-Content (Join-Path $build 'pruning.json') -Raw | ConvertFrom-Json
    Require ($pruning.status -eq 'PRUNED_PENDING_EXTERNAL_STRICT_GATE' -and $pruning.protected_inputs_unchanged -and $pruning.classes.Count -eq 5) 'Current pruning failed'
    $checks = @()
    foreach ($c in $pruning.classes) {
        $old = @($prior.selected_hashes | Where-Object entry -eq $c.entry)
        $raw = @($strictRaw.results | Where-Object entry -eq $c.entry)
        $originalRow = @($strictOriginal.results | Where-Object entry -eq $c.entry)
        Require ($old.Count -eq 1 -and $raw.Count -eq 1 -and $originalRow.Count -eq 1) 'Selected set differs from proven set'
        Require ($c.input_sha256 -eq $old[0].input_sha256 -and $c.input_sha256 -eq $raw[0].original_sha256) 'Raw candidate bytes differ from preservation proof'
        Require ($c.output_sha256 -eq $old[0].output_sha256 -and $c.output_sha256 -eq $raw[0].recompiled_sha256 -and $c.output_sha256 -eq $originalRow[0].recompiled_sha256) 'Current output bytes differ from strict proven output'
        Require ($c.output_sha256 -eq (Hash (Join-Path $pruned $c.entry))) 'Published output hash differs'
        Require ($c.only_stackmap_attribute_bytes_and_lengths_changed -and $c.idempotent) 'Internal safety guard failed'
        $checks += [ordered]@{entry=$c.entry; raw_sha256=$c.input_sha256; pruned_sha256=$c.output_sha256; non_stackmap_bytes_sha256=$c.non_stackmap_bytes_sha256; byte_identical_to_accepted_strict_output=$true; idempotent=$true}
    }
    $result.selected_hashes = $checks
    $result.strict_proof_mode = 'CARRIED_FORWARD_BYTE_IDENTICAL_INPUTS'
    $result.strict_reports = @(
        [ordered]@{kind='raw-to-pruned'; path=$strictRawPath; sha256=(Hash $strictRawPath); selected=5; only_stackmap_facts=$true; unresolved=0; original_missing=0},
        [ordered]@{kind='original-to-pruned'; path=$strictOriginalPath; sha256=(Hash $strictOriginalPath); selected=5; matched=5; mismatched=0; unresolved=0; original_missing=0; selected_scope_matches=$true}
    )
    $result.prior_negative_cli_checks = $prior.negative_cli_checks
    $result.raw_to_pruned_frame_audit = $prior.raw_to_pruned_frame_audit
    $result.original_to_pruned_frame_audit = $prior.original_to_pruned_frame_audit
    $result.changed_frames = ($pruning.classes | Measure-Object -Property changed_frames -Sum).Sum
    $result.pruned_slots = ($pruning.classes | Measure-Object -Property pruned_slots -Sum).Sum
    $result.status = 'STRUCTURAL_MATCH_POSTBUILD_ONLY'
    $exit = 0
} catch {
    $result.error = $_.Exception.Message
    Write-Host $result.error
} finally {
    $after = Hashes $protected
    $result.protected_after = $after
    $changed = @($before.Keys | Where-Object { -not $after.Contains($_) -or $before[$_] -ne $after[$_] })
    $result.protected_inputs_unchanged = ($changed.Count -eq 0)
    $result.protected_changes = $changed
    if ($changed.Count -gt 0) { $result.status='PROTECTED_INPUT_CHANGED'; $exit=2 }
    $result | ConvertTo-Json -Depth 100 | Set-Content -Encoding UTF8 (Join-Path $build 'summary.json')
    $evidence = Join-Path $PSScriptRoot "evidence/$runId"
    Require (-not (Test-Path $evidence)) 'Evidence path already exists'
    New-Item -ItemType Directory -Path $evidence | Out-Null
    Get-ChildItem $build -File | Where-Object Extension -in @('.json','.tsv','.log') | Copy-Item -Destination $evidence
    $artifacts = @(Get-ChildItem $build -File -Recurse | ForEach-Object { [ordered]@{path=$_.FullName; sha256=(Hash $_.FullName)} })
    $artifacts | ConvertTo-Json -Depth 8 | Set-Content -Encoding UTF8 (Join-Path $evidence 'build-artifact-sha256.json')
    Write-Host "$($result.status): $build"
    Write-Host "Durable evidence: $evidence"
}
exit $exit
