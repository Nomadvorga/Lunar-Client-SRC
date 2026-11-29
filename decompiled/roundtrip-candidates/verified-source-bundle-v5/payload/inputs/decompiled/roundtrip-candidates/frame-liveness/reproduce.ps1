param(
    [string]$BuildOutput,
    [string]$Candidate = 'fabric-mod/build/deobfuscation/original-roundtrip/20261129-170643-7fe15a36/f3-v2/classes'
)
$ErrorActionPreference = 'Stop'
$workspace = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $workspace
$runId = 'agent2-cycle3-' + (Get-Date -Format 'yyyyMMdd-HHmmss') + '-' + [Guid]::NewGuid().ToString('N').Substring(0,8)
if (-not $BuildOutput) { $BuildOutput = "fabric-mod/build/deobfuscation/frame-liveness/$runId" }
$build = [IO.Path]::GetFullPath((Join-Path $workspace $BuildOutput))
$buildRoot = [IO.Path]::GetFullPath((Join-Path $workspace 'fabric-mod/build')) + [IO.Path]::DirectorySeparatorChar
if (-not $build.StartsWith($buildRoot,[StringComparison]::OrdinalIgnoreCase) -or (Test-Path $build)) { throw 'BuildOutput must be NEW below fabric-mod/build' }
$candidatePath = (Resolve-Path $Candidate).Path
$original = (Resolve-Path 'lunar-original.jar').Path
$source = (Resolve-Path 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java').Path
$oracle = (Resolve-Path 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java').Path
$auditSource = (Resolve-Path 'fabric-mod/tools/deobfuscation/StackMapFrameAudit.java').Path
$depRoot = (Resolve-Path 'decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies').Path
$analysis = Join-Path $env:USERPROFILE '.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar'
$deps = @((Join-Path $depRoot 'asm-9.8.jar'),(Join-Path $depRoot 'asm-tree-9.8.jar'),(Join-Path $depRoot 'asm-commons-9.8.jar'),(Resolve-Path $analysis).Path)
$java = (Get-Command java).Source
$javac = (Get-Command javac).Source
function Hash([string]$Path) { (Get-FileHash -Algorithm SHA256 -LiteralPath $Path).Hash.ToLowerInvariant() }
function FileHashes([string[]]$Paths) {
    $result = [ordered]@{}
    foreach ($p in ($Paths | Sort-Object -Unique)) { $result[$p] = Hash $p }
    return $result
}
function Require([bool]$Condition,[string]$Message) { if (-not $Condition) { throw $Message } }
function SameHashes($Before,$After) {
    Require ($Before.Count -eq $After.Count) 'Protected file set changed'
    foreach ($p in $Before.Keys) { Require ($After.Contains($p) -and $Before[$p] -eq $After[$p]) "Protected input changed: $p" }
}
function RunJava([string[]]$Arguments,[string]$Log,[int[]]$Allowed = @(0)) {
    & $java @Arguments *> $Log
    $exit = $LASTEXITCODE
    Require ($Allowed -contains $exit) "Unexpected Java exit $exit; see $Log"
    return $exit
}
function PackageClasses([string]$Directory,[string]$Jar) {
    # Only the candidate's bytes are packaged; this is not a Java client invocation.
    $stream = [IO.File]::Open($Jar,[IO.FileMode]::CreateNew)
    $zip = [IO.Compression.ZipArchive]::new($stream,[IO.Compression.ZipArchiveMode]::Create,$false)
    try {
        foreach ($f in (Get-ChildItem $Directory -Recurse -File | Sort-Object FullName)) {
            Require ($f.Extension -eq '.class') 'Nonclass packaging input'
            $name = [IO.Path]::GetRelativePath($Directory,$f.FullName).Replace('\','/')
            $entry = $zip.CreateEntry($name,[IO.Compression.CompressionLevel]::Optimal)
            $out = $entry.Open(); $inputStream = [IO.File]::OpenRead($f.FullName)
            try { $inputStream.CopyTo($out) } finally { $inputStream.Dispose(); $out.Dispose() }
        }
    } finally { $zip.Dispose(); $stream.Dispose() }
}
function Strict([string]$OriginalJar,[string]$Classes,[string]$Label) {
    $report = Join-Path $build "$Label.json"
    $exit = RunJava @('-Xmx768m','-cp',(Join-Path $build 'oracle-classes'),'RecoveredClassVerifier','--original',$OriginalJar,'--recompiled',$Classes,'--output',$report) (Join-Path $build "$Label.log") @(0,1)
    $value = Get-Content $report -Raw | ConvertFrom-Json
    Require ($value.unresolved -eq 0 -and $value.original_missing -eq 0 -and $value.errors.Count -eq 0) "Strict oracle unresolved/missing/error: $Label"
    [pscustomobject]@{ exit=$exit; report=$report; value=$value }
}
function Preservation($Gate,[int]$Selected) {
    Require ($Gate.value.selected -eq $Selected) 'Preservation selected set differs'
    foreach ($r in $Gate.value.results) {
        Require ($r.status -eq 'MATCH' -or $r.status -eq 'MISMATCH') 'Unexpected preservation status'
        foreach ($d in $r.differences) { Require ($d.fact -match '/StackMapTable$') "NONFRAME preservation difference: $($d.fact)" }
    }
}
function FrameAudit([string]$Jar,[string]$Classes,[string]$Label) {
    $report = Join-Path $build "$Label.json"
    $null = RunJava @('-Xmx768m','-cp',(Join-Path $build 'oracle-classes'),'StackMapFrameAudit','--original',$Jar,'--recompiled',$Classes,'--output',$report) (Join-Path $build "$Label.log")
    $value = Get-Content $report -Raw | ConvertFrom-Json
    Require ($value.summary.unavailable_or_unaligned_units -eq 0 -and $value.summary.stack_different_frame_pairs -eq 0 -and $value.summary.missing_frame_positions -eq 0) "Frame position/stack audit failed: $Label"
    return $value.summary
}
New-Item -ItemType Directory -Path $build | Out-Null
$toolClasses = New-Item -ItemType Directory -Path (Join-Path $build 'tool-classes')
$oracleClasses = New-Item -ItemType Directory -Path (Join-Path $build 'oracle-classes')
$protected = @($original,$java,$javac) + $deps
$protected += @(Get-ChildItem 'fabric-mod/tools/deobfuscation' -File -Recurse | ForEach-Object FullName)
$protected += @(Get-ChildItem (Split-Path $candidatePath -Parent) -File -Recurse | ForEach-Object FullName)
$protected += @(Get-ChildItem 'decompiled/roundtrip-candidates/f3-v2' -File -Recurse | ForEach-Object FullName)
$protected += $PSCommandPath
$before = FileHashes $protected
$summary = [ordered]@{
    schema='frame-liveness-strict-evidence-v1'; run=$runId; status='TOOL_ERROR'; build=$build;
    candidate=$candidatePath; source_sha256=(Hash $source); oracle_sha256=(Hash $oracle);
    original_jar_sha256=(Hash $original); frame_encoding_policy='uniform-compact-v1';
    original_frames_or_code_used_to_choose_output=$false; original_bytes_copied=$false;
    target_client_loaded_or_executed=$false; git_gradle_downloads_nested_agents=$false;
    plain_javac_match=$false; runtime_equivalence_proven=$false; source_identity_proven=$false;
    protected_before=$before
}
$finalExit = 2
try {
    $cp = $deps -join [IO.Path]::PathSeparator
    & $javac -proc:none -implicit:none -encoding UTF-8 -cp $cp -d $toolClasses.FullName $source *> (Join-Path $build 'tool-compile.log')
    Require ($LASTEXITCODE -eq 0) 'Liveness tool compile failed'
    & $javac -proc:none -implicit:none -encoding UTF-8 -d $oracleClasses.FullName $oracle $auditSource *> (Join-Path $build 'oracle-compile.log')
    Require ($LASTEXITCODE -eq 0) 'Unchanged oracle compile failed'
    $runtime = $toolClasses.FullName + [IO.Path]::PathSeparator + $cp
    $null = RunJava @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--self-test','--source',$source,'--output',(Join-Path $build 'synthetic'),'--report',(Join-Path $build 'synthetic.json')) (Join-Path $build 'synthetic.log')
    $fixture = Get-Content (Join-Path $build 'synthetic.json') -Raw | ConvertFrom-Json
    $summary.synthetic_passed = $fixture.passed
    PackageClasses (Join-Path $build 'synthetic/raw') (Join-Path $build 'synthetic-raw.jar')
    $fixtureGate = Strict (Join-Path $build 'synthetic-raw.jar') (Join-Path $build 'synthetic/pruned') 'synthetic-preservation'
    Preservation $fixtureGate 1
    $summary.synthetic_preservation_only_stackmap = $true
    $snapshot = Join-Path $build 'candidate-input.tsv'
    $null = RunJava @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--snapshot','--input',$candidatePath,'--report',$snapshot) (Join-Path $build 'snapshot.log')
    $pruned = Join-Path $build 'pruned'
    $null = RunJava @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--input',$candidatePath,'--expect-input',$snapshot,'--source',$source,'--encoding','compact','--output',$pruned,'--report',(Join-Path $build 'pruning.json')) (Join-Path $build 'pruning.log')
    $negativeChecks = @()
    $negativeCases = @(
        @{name='existing-output'; manifest=$snapshot; output=$pruned; expected='existing/stale destination'},
        @{name='input-output-overlap'; manifest=$snapshot; output=(Join-Path $candidatePath 'must-not-be-created'); expected='overlapping paths'},
        @{name='stale-manifest'; manifest=(Join-Path $build 'stale-input.tsv'); output=(Join-Path $build 'must-not-publish-stale'); expected='stale input snapshot'},
        @{name='missing-manifest-metadata'; manifest=(Join-Path $build 'missing-metadata.tsv'); output=(Join-Path $build 'must-not-publish-missing-metadata'); expected='missing/invalid input manifest metadata'}
    )
    $snapshotText = [IO.File]::ReadAllText($snapshot)
    $staleText = [regex]::Replace($snapshotText,'(?m)^[0-9a-f]{64}',('0' * 64))
    [IO.File]::WriteAllText((Join-Path $build 'stale-input.tsv'),$staleText)
    [IO.File]::WriteAllText((Join-Path $build 'missing-metadata.tsv'),'invalid-header')
    foreach ($negative in $negativeCases) {
        $log = Join-Path $build ("negative-" + $negative.name + '.log')
        $negativeReport = Join-Path $build ("negative-" + $negative.name + '.json')
        $null = RunJava @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--input',$candidatePath,'--expect-input',$negative.manifest,'--source',$source,'--encoding','compact','--output',$negative.output,'--report',$negativeReport) $log @(2)
        Require ((Get-Content $log -Raw) -match [regex]::Escape($negative.expected)) "Negative case failed for another reason: $($negative.name)"
        if ($negative.name -ne 'existing-output') { Require (-not (Test-Path $negative.output)) 'Rejected output was published' }
        $negativeChecks += [ordered]@{name=$negative.name; exit=2; expected=$negative.expected; passed=$true}
    }
    $summary.negative_cli_checks = $negativeChecks
    $selected = @(Get-ChildItem $candidatePath -Filter '*.class' -Recurse -File).Count
    Require ($selected -eq 5) 'This baseline proof requires all five F3 v2 classes'
    PackageClasses $candidatePath (Join-Path $build 'candidate-raw.jar')
    $preserve = Strict (Join-Path $build 'candidate-raw.jar') $pruned 'raw-to-pruned'
    Preservation $preserve $selected
    $summary.raw_to_pruned_frame_audit = FrameAudit (Join-Path $build 'candidate-raw.jar') $pruned 'raw-to-pruned-frame-audit'
    $summary.raw_to_pruned = [ordered]@{ selected=$selected; matched=$preserve.value.matched; mismatched=$preserve.value.mismatched; only_stackmap_facts=$true; unresolved=0; original_missing=0; report=$preserve.report }
    # The policy and complete candidate output exist before the first original comparison.
    $originalGate = Strict $original $pruned 'original-to-pruned'
    Require ($originalGate.value.selected -eq 5) 'Original gate did not select all five classes'
    $summary.original_to_pruned = [ordered]@{ selected=5; matched=$originalGate.value.matched; mismatched=$originalGate.value.mismatched; unresolved=0; original_missing=0; selected_scope_matches=$originalGate.value.selected_scope_matches; exit=$originalGate.exit; report=$originalGate.report }
    $summary.original_to_pruned_frame_audit = FrameAudit $original $pruned 'original-to-pruned-frame-audit'
    $pruneReport = Get-Content (Join-Path $build 'pruning.json') -Raw | ConvertFrom-Json
    $summary.changed_frames = ($pruneReport.classes | Measure-Object -Property changed_frames -Sum).Sum
    $summary.pruned_slots = ($pruneReport.classes | Measure-Object -Property pruned_slots -Sum).Sum
    $summary.selected_hashes = @($pruneReport.classes | Select-Object entry,input_sha256,output_sha256,non_stackmap_bytes_sha256,idempotent)
    foreach ($c in $pruneReport.classes) { Require ((Hash (Join-Path $pruned $c.entry)) -eq $c.output_sha256) 'Published output changed during external gates' }
    $summary.strict_differences = @($originalGate.value.results | Select-Object entry,status,differences)
    $summary.status = if ($originalGate.exit -eq 0 -and $originalGate.value.selected_scope_matches) { 'STRUCTURAL_MATCH_POSTBUILD_ONLY' } else { 'FIDELITY_FAILED' }
    $finalExit = if ($summary.status -eq 'FIDELITY_FAILED') { 1 } else { 0 }
} catch {
    $summary.error = $_.Exception.Message
    Write-Host $summary.error
} finally {
    try {
        $after = FileHashes $protected
        $summary.protected_after = $after
        SameHashes $before $after
        $summary.protected_inputs_unchanged = $true
    } catch { $summary.status='PROTECTED_INPUT_CHANGED'; $summary.protected_error=$_.Exception.Message; $finalExit=2 }
    $summary | ConvertTo-Json -Depth 100 | Set-Content -Encoding UTF8 (Join-Path $build 'summary.json')
    $evidence = Join-Path $PSScriptRoot "evidence/$runId"
    Require (-not (Test-Path $evidence)) 'Durable evidence destination already exists'
    New-Item -ItemType Directory -Path $evidence | Out-Null
    Get-ChildItem $build -File | Where-Object { $_.Extension -in @('.json','.log','.tsv') } | Copy-Item -Destination $evidence
    $artifacts = @((Get-ChildItem $build -Recurse -File | ForEach-Object { [ordered]@{ path=$_.FullName; sha256=(Hash $_.FullName) } }))
    $artifacts | ConvertTo-Json -Depth 6 | Set-Content -Encoding UTF8 (Join-Path $evidence 'build-artifact-sha256.json')
    Write-Host "$($summary.status): $build"
    Write-Host "Durable evidence: $evidence"
}
exit $finalExit
