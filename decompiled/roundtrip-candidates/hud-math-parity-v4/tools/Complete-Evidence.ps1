param([string]$Run = 'run-01')
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
if ($Run -notmatch '^[a-z0-9][a-z0-9-]{0,39}$') { throw 'Invalid run name' }
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
$CandidateRel = 'decompiled/roundtrip-candidates/hud-math-parity-v4'
$Candidate = Join-Path $Root $CandidateRel
$BuildRel = 'fabric-mod/build/deobfuscation/roundtrip-agent-hud-math-parity-v4'
$Build = Join-Path $Root $BuildRel
$Evidence = Join-Path $Candidate "evidence/$Run"
$Helper = Join-Path $Build "helper-$Run"
$Final = Join-Path $Candidate 'evidence/completion'
$FixtureBuild = Join-Path $Build 'supplemental-fixtures'
foreach ($p in @($Final,$FixtureBuild)) { if (Test-Path -LiteralPath $p) { throw "Refusing existing completion path: $p" } }
New-Item -ItemType Directory -Path $Final,$FixtureBuild -Force | Out-Null
function Write-Json($Path,$Value) { $Value | ConvertTo-Json -Depth 40 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM }
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Equal-Map($A,$B) {
    $ak=@($A.PSObject.Properties.Name | Sort-Object)
    $bk=@($B.PSObject.Properties.Name | Sort-Object)
    if (($ak -join '|') -cne ($bk -join '|')) { return $false }
    foreach ($key in $ak) { if ($A.$key -cne $B.$key) { return $false } }
    return $true
}
$ReportPath = Join-Path $Evidence 'report.json'
$Report = Get-Content -LiteralPath $ReportPath -Raw | ConvertFrom-Json
$ReportSha = Get-Content -LiteralPath (Join-Path $Evidence 'report.sha256.json') -Raw | ConvertFrom-Json
if ((Hash $ReportPath) -cne $ReportSha.'report.json') { throw 'Report hash mismatch' }
foreach ($p in $Report.evidence_sha256.PSObject.Properties) {
    if ((Hash (Join-Path $Evidence $p.Name)) -cne $p.Value) { throw "Evidence hash mismatch: $($p.Name)" }
}
if ((Hash (Join-Path $Root $Report.source.path)) -cne $Report.source.sha256) { throw 'Measured helper source has changed' }
if ($Report.status -cne 'PASS' -or $Report.comparisons -ne 9376 -or $Report.failures -ne 0 -or
    $Report.vector_cases -ne 656 -or $Report.size_cases -ne 184 -or $Report.JVM_verified -or $Report.fullclient -or
    -not $Report.partial_puremethod_parity -or $Report.allowlist_counts.real_classes -ne 2 -or
    $Report.allowlist_counts.vector_methods -ne 4 -or $Report.allowlist_counts.size_methods -ne 14) { throw 'Unexpected bounded report scope/result' }
$Counts = @{}
$Controls = @{}
$MaxSteps = 0
$MaxWrites = 0
$Rows = 0
$TargetExceptions = 0
foreach ($line in [IO.File]::ReadLines((Join-Path $Evidence 'comparisons.jsonl'))) {
    $row = $line | ConvertFrom-Json
    if (-not $row.parity -or -not $row.control -or
        $row.original.return -cne $row.recovered.return -or $row.original.exception -cne $row.recovered.exception -or
        -not (Equal-Map $row.original.state $row.recovered.state) -or
        -not (Equal-Map $row.original.state $row.expected_state) -or $row.original.return -cne $row.expected_return) {
        throw "Invalid actual comparison: $($row.case)"
    }
    if ($null -ne $row.original.exception) { $TargetExceptions++ }
    $key = "$($row.owner).$($row.method)"
    if (-not $Counts.ContainsKey($key)) { $Counts[$key] = 0 }
    $Counts[$key]++
    $MaxSteps = [Math]::Max($MaxSteps,[Math]::Max($row.original.steps,$row.recovered.steps))
    $MaxWrites = [Math]::Max($MaxWrites,[Math]::Max($row.original.writes,$row.recovered.writes))
    if ($row.case -in @('vector-0/normalize','vector-21/normalize','vector-85/normalize','vector-120/normalize','vector-240/normalize','vector-280/normalize','vector-340/normalize')) { $Controls[$row.case] = $row }
    $Rows++
}
if ($Rows -ne $Report.comparisons -or $Counts.Count -ne 18 -or $MaxSteps -ne $Report.max_observed_steps -or $MaxWrites -ne $Report.max_observed_writes) { throw 'Comparison census mismatch' }
foreach ($p in $Report.method_comparison_counts.PSObject.Properties) {
    if (-not $Counts.ContainsKey($p.Name) -or $Counts[$p.Name] -ne $p.Value) { throw 'Method coverage mismatch' }
}
$IndependentChecks = @(
    @('vector-0/normalize','F:00000000','F:00000000'),
    @('vector-21/normalize','F:80000000','F:80000000'),
    @('vector-85/normalize','F:3f19999a','F:3f4ccccd'),
    @('vector-120/normalize','F:00000001','F:00000000'),
    @('vector-240/normalize','F:00000000','F:00000000'),
    @('vector-340/normalize','F:7fc12345','F:00000000')
)
foreach ($check in $IndependentChecks) {
    if (-not $Controls.ContainsKey($check[0]) -or $Controls[$check[0]].original.state.x -cne $check[1] -or
        $Controls[$check[0]].original.state.y -cne $check[2]) { throw "Independent numeric control failed: $($check[0])" }
}
$InfBits = [Convert]::ToUInt32($Controls['vector-280/normalize'].original.state.x.Substring(2),16)
if (($InfBits -band 0x7f800000) -ne 0x7f800000 -or ($InfBits -band 0x007fffff) -eq 0 -or
    $Controls['vector-280/normalize'].original.state.y -cne 'F:00000000') { throw 'Infinity normalization NaN control failed' }
$Preflight = Get-Content -LiteralPath (Join-Path $Evidence 'preflight.json') -Raw | ConvertFrom-Json
if (-not $Preflight.all_selected_methods_preflighted_before_evaluation -or
    @($Preflight.original_vector).Count -ne 4 -or @($Preflight.recovered_vector).Count -ne 4 -or
    @($Preflight.original_size).Count -ne 14 -or @($Preflight.recovered_size).Count -ne 14) { throw 'Preflight coverage mismatch' }
$Fixtures = Get-Content -LiteralPath (Join-Path $Evidence 'fixture-checks.json') -Raw | ConvertFrom-Json
if ($Fixtures.status -cne 'PASS' -or $Fixtures.count -ne 46 -or @($Fixtures.fixtures | Where-Object passed -NE $true).Count -ne 0) { throw 'Main fixture failure' }

# These NEW synthetic checks neither re-read nor re-evaluate any original/recovered class.
$Java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$Javac = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe'
$FixtureSource = Join-Path $PSScriptRoot 'CheckRestrictedFixtures.java'
$CompileArgs = @('--release','17','-proc:none','-encoding','UTF-8','-g:none','-cp',$Helper,'-d',$FixtureBuild,$FixtureSource)
$Output = Join-Path $FixtureBuild 'supplemental-fixture-checks.json'
$RunArgs = @('-Xint','-Xmx128m','-cp',"$FixtureBuild;$Helper",'CheckRestrictedFixtures',$Output)
Write-Json (Join-Path $Final 'commands.json') ([ordered]@{
    cwd=$Root; complete_evidence=@('pwsh','-NoProfile','-File',"$CandidateRel/tools/Complete-Evidence.ps1",'-Run',$Run);
    compile=[ordered]@{executable=$Javac;arguments=$CompileArgs}; evaluate_synthetic=[ordered]@{executable=$Java;arguments=$RunArgs};
    supplemental_source_sha256=(Hash $FixtureSource); no_repeated_real_class_trials=$true
})
& $Javac @CompileArgs *> (Join-Path $Final 'supplemental-compile.log')
$CompileExit=$LASTEXITCODE
Write-Json (Join-Path $Final 'supplemental-compile-exit.json') ([ordered]@{exit=$CompileExit})
if ($CompileExit -ne 0) { throw 'Supplemental fixture helper failed to compile' }
& $Java @RunArgs *> (Join-Path $Final 'supplemental-evaluate.log')
$FixtureExit=$LASTEXITCODE
Write-Json (Join-Path $Final 'supplemental-evaluate-exit.json') ([ordered]@{exit=$FixtureExit})
if ($FixtureExit -ne 0) { throw 'Supplemental synthetic fixtures failed' }
Copy-Item -LiteralPath $Output -Destination $Final
$Supplemental = Get-Content -LiteralPath $Output -Raw | ConvertFrom-Json
if ($Supplemental.status -cne 'PASS' -or $Supplemental.count -ne 13 -or $Supplemental.extra_real_class_trials -ne 0) { throw 'Supplemental result mismatch' }
$Before = @(Get-Content -LiteralPath (Join-Path $Evidence 'protected-before.json') -Raw | ConvertFrom-Json)
$After = foreach ($p in $Before) {
    $path = Join-Path $Root $p.path
    $hash = Hash $path
    if ($hash -cne $p.sha256) { throw "Protected input changed before completion: $($p.path)" }
    [ordered]@{path=$p.path;bytes=(Get-Item -LiteralPath $path).Length;sha256=$hash}
}
Write-Json (Join-Path $Final 'protected-after.json') @($After)
Write-Json (Join-Path $Final 'final-evidence.json') ([ordered]@{
    schema='hud-math-parity-v4-completion';status='PASS';real_class_trials=1;target_compilations=0;target_class_loading=$false;
    report_sha256=(Hash $ReportPath);helper_source_sha256=(Hash (Join-Path $Root $Report.source.path));
    comparisons=$Rows;exact_methods=$Counts.Count;vector_cases=$Report.vector_cases;size_cases=$Report.size_cases;
    mismatches=0;actual_target_exception_outcomes=$TargetExceptions;main_fixtures=$Fixtures.count;supplemental_fixtures=$Supplemental.count;
    supplemental_fixture_report_sha256=(Hash $Output);independent_raw_bit_controls=$IndependentChecks;infinity_nan_control=$true;
    deterministic_synthetic_pairs=128;real_class_replay_performed=$false;protected_files_unchanged=$Before.Count;
    partial_puremethod_parity=$true;JVM_verified=$false;fullclient=$false;max_observed_steps=$MaxSteps;max_observed_writes=$MaxWrites
})
Write-Output "PASS: verified $Rows durable comparison records; 46 + 13 fixtures; 16 protected files; no repeated real-class trial"
