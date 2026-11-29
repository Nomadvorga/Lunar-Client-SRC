param([string]$WorkspaceRoot = 'D:\projects\Lunar-client-crack')
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
Set-Location -LiteralPath $WorkspaceRoot
$root = Join-Path $WorkspaceRoot 'fabric-mod/build/deobfuscation/roundtrip-third-cycle-20261129-import-01'
if (Test-Path -LiteralPath $root) { throw 'Choose a new assembly root; never overwrite partial evidence.' }
[void](New-Item -ItemType Directory -Path $root)
$hudSource = Join-Path $WorkspaceRoot 'decompiled/roundtrip-candidates/hud-editor-v3/proof-workspace/fabric-mod/build/trial-05-final'
$hudStage = Join-Path $root 'hud-source'
[void](New-Item -ItemType Directory -Path $hudStage)
function Sha([string]$p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
$hudReport = Get-Content -LiteralPath (Join-Path $hudSource 'report.json') -Raw | ConvertFrom-Json
$files = @('report.json', 'compile.log', 'javac-version.log', 'compiler.args', 'class-equivalence.json')
$files += @($hudReport.generated_class_entries | ForEach-Object { "classes/$_" })
$origin = @($files | ForEach-Object {
    $source = Join-Path $hudSource $_
    $target = Join-Path $hudStage $_
    $hash = Sha $source
    [void](New-Item -ItemType Directory -Force -Path (Split-Path -Parent $target))
    [IO.File]::Copy($source, $target, $false)
    if ((Sha $source) -cne $hash -or (Sha $target) -cne $hash) { throw 'HUD measurement copy differs.' }
    [ordered]@{ source = [IO.Path]::GetRelativePath($WorkspaceRoot, $source).Replace('\','/'); copied = [IO.Path]::GetRelativePath($WorkspaceRoot, $target).Replace('\','/'); sha256 = $hash }
})
$originFile = Join-Path $root 'hud-measurement-origin.json'
[IO.File]::WriteAllText($originFile, (([ordered]@{ schema = 'unchanged-private-workspace-measurement-copy-v1'; compilation_repeated = $false; oracle_execution_repeated = $false; files = $origin } | ConvertTo-Json -Depth 10) + "`n"), [Text.UTF8Encoding]::new($false))
$imported = Join-Path $root 'imported'
$reports = @(
    (Join-Path $WorkspaceRoot 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3/registered/report.json'),
    (Join-Path $WorkspaceRoot 'fabric-mod/build/deobfuscation/roundtrip-agent-config-v3/trial-01/coordinator/report.json'),
    (Join-Path $WorkspaceRoot 'fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3/trial-03-plain-exact-prefixes/report.json'),
    (Join-Path $hudStage 'report.json')
)
& 'fabric-mod/tools/deobfuscation/Import-OriginalRoundtripReports.ps1' -Report $reports -OutputDirectory $imported -WorkspaceRoot $WorkspaceRoot
if (-not (Test-Path -LiteralPath (Join-Path $imported 'import-provenance.json'))) { throw 'Import is not finalized.' }
$joined = Join-Path $root 'joined'
$baseline = Join-Path $WorkspaceRoot 'fabric-mod/build/deobfuscation/roundtrip-cycle3-baseline-340c9f20/cumulative-ledger.json'
& 'fabric-mod/tools/deobfuscation/Join-OriginalRoundtripLedgers.ps1' -RunDirectory @((Join-Path $WorkspaceRoot 'fabric-mod/build/deobfuscation/original-roundtrip/20261129-170643-7fe15a36'), $imported) -OutputDirectory $joined -BaselineLedger $baseline -WorkspaceRoot $WorkspaceRoot
$cumulative = Join-Path $joined 'cumulative-ledger.json'
if (-not (Test-Path -LiteralPath $cumulative)) { throw 'Cumulative ledger is not finalized.' }
$output = Join-Path $WorkspaceRoot 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-third-cycle'
& 'fabric-mod/tools/deobfuscation/Save-OriginalRoundtripEvidence.ps1' -RunDirectory $imported -OutputDirectory $output -LedgerFile (Join-Path $imported 'ledger.json') -WorkspaceRoot $WorkspaceRoot
$additional = [Collections.Generic.List[object]]::new()
$extraSources = [ordered]@{
    'import-provenance.json' = (Join-Path $imported 'import-provenance.json')
    'cumulative-ledger.json' = $cumulative
    'baseline-cumulative-ledger.json' = $baseline
    'hud-measurement-origin.json' = $originFile
    'assemble-checkpoint.ps1' = $PSCommandPath
}
foreach ($entry in $extraSources.GetEnumerator()) {
    $target = Join-Path $output $entry.Key
    [IO.File]::Copy($entry.Value, $target, $false)
    $hash = Sha $entry.Value
    if ((Sha $target) -cne $hash) { throw 'Supplemental evidence copy differs.' }
    $additional.Add([ordered]@{ path = $entry.Key; source = $entry.Value; sha256 = $hash })
}
$extraTools = @('Import-OriginalRoundtripReports.ps1','Test-OriginalRoundtripImport.ps1','Join-OriginalRoundtripLedgers.ps1','Test-OriginalRoundtripJoin.ps1','CompilationNamespaceView.java','RestoreSyntheticMethodNames.java','PruneDeadFrameLocals.java')
$toolRecords = @($extraTools | ForEach-Object { $p = "fabric-mod/tools/deobfuscation/$_"; [ordered]@{ path = $p; sha256 = Sha (Join-Path $WorkspaceRoot $p) } })
$supplement = [ordered]@{ schema = 'third-cycle-evidence-supplement-v1'; ordinary_report_count = 4; ordinary_class_compilation_repeated = $false; ordinary_oracle_execution_repeated = $false; adapted_pipeline_in_plain_ledger = $false; separate_webosr_in_main_ledger = $false; files = @($additional.ToArray()); tools = $toolRecords }
[IO.File]::WriteAllText((Join-Path $output 'supplement-index.json'), (($supplement | ConvertTo-Json -Depth 12) + "`n"), [Text.UTF8Encoding]::new($false))
$index = Get-Content -LiteralPath (Join-Path $output 'index.json') -Raw | ConvertFrom-Json
foreach ($r in $index.files) { if ((Sha (Join-Path $output $r.path)) -cne $r.saved_sha256 -or (Sha (Join-Path $WorkspaceRoot $r.source)) -cne $r.source_sha256) { throw 'Saved evidence differs.' } }
foreach ($r in $index.tools) { if ((Sha (Join-Path $WorkspaceRoot $r.path)) -cne $r.sha256) { throw 'Saved tool identity differs.' } }
foreach ($r in $additional) { if ((Sha (Join-Path $output $r.path)) -cne $r.sha256) { throw 'Saved supplement differs.' } }
foreach ($r in $toolRecords) { if ((Sha (Join-Path $WorkspaceRoot $r.path)) -cne $r.sha256) { throw 'Supplement tool identity differs.' } }
Write-Output "THIRD_CYCLE_ASSEMBLY_VERIFIED: $output"
Get-Content -LiteralPath $cumulative -Raw | ConvertFrom-Json | Select-Object schema,selected_runs,unique_structurally_matched_classes,unique_classes_matched_in_any_verified_batch,delta | ConvertTo-Json -Depth 5
