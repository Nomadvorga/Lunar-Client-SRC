$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
$CandidateRel = 'decompiled/roundtrip-candidates/hud-math-parity-v4'
$BuildRel = 'fabric-mod/build/deobfuscation/roundtrip-agent-hud-math-parity-v4'
$DocRel = 'fabric-mod/docs/deobfuscation/roundtrip/hud-math-parity-v4.md'
$ToolRel = 'fabric-mod/tools/deobfuscation/PureHudMathParity.java'
$Candidate = Join-Path $Root $CandidateRel
$InventoryRel = "$CandidateRel/evidence/artifact-inventory.json"
$Inventory = Join-Path $Root $InventoryRel
if (Test-Path -LiteralPath $Inventory) { throw 'Sealed inventory already exists; refusing to reseal' }
function Hash([string]$p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
$Completion = Get-Content -LiteralPath (Join-Path $Candidate 'evidence/completion/final-evidence.json') -Raw | ConvertFrom-Json
if ($Completion.status -cne 'PASS' -or $Completion.real_class_trials -ne 1 -or $Completion.JVM_verified -or $Completion.fullclient) { throw 'Completion guard failed' }
$Report = Join-Path $Candidate 'evidence/run-01/report.json'
if ((Hash $Report) -cne $Completion.report_sha256 -or (Hash (Join-Path $Root $ToolRel)) -cne $Completion.helper_source_sha256) { throw 'Measured report/tool changed' }
$Inputs = Get-Content -LiteralPath (Join-Path $Candidate 'inputs/manifest.json') -Raw | ConvertFrom-Json
foreach ($p in $Inputs.files) { if ((Hash (Join-Path $Root $p.path)) -cne $p.sha256) { throw 'Frozen input changed' } }
$Before = @(Get-Content -LiteralPath (Join-Path $Candidate 'evidence/run-01/protected-before.json') -Raw | ConvertFrom-Json)
$After = foreach ($p in $Before) {
    $path = Join-Path $Root $p.path
    $hash = Hash $path
    if ($hash -cne $p.sha256) { throw "Protected input changed at seal: $($p.path)" }
    [ordered]@{path=$p.path;bytes=(Get-Item -LiteralPath $path).Length;sha256=$hash}
}
if (-not (Test-Path -LiteralPath (Join-Path $Root $DocRel))) { throw 'Final document missing' }
$Seal = Join-Path $Candidate 'evidence/seal.json'
if (Test-Path -LiteralPath $Seal) { throw 'Seal record already exists' }
[ordered]@{
    schema='hud-math-parity-v4-seal';status='SEALED';real_class_trials=1;target_compilations=0;
    tool_sha256=$Completion.helper_source_sha256;report_sha256=$Completion.report_sha256;
    documentation=[ordered]@{path=$DocRel;sha256=(Hash (Join-Path $Root $DocRel))};
    comparisons=9376;main_fixtures=46;supplemental_fixtures=13;partial_puremethod_parity=$true;JVM_verified=$false;fullclient=$false;
    protected_files_unchanged=@($After);write_scope=@($ToolRel,"$CandidateRel/**",$DocRel,"$BuildRel/**");
    command=@('pwsh','-NoProfile','-File',"$CandidateRel/tools/Seal-Evidence.ps1");
    final_inventory=$InventoryRel;stop_after_inventory=$true
} | ConvertTo-Json -Depth 20 | Set-Content -LiteralPath $Seal -Encoding utf8NoBOM
$Files = @(
    Get-ChildItem -LiteralPath $Candidate -Recurse -File -Force
    Get-ChildItem -LiteralPath (Join-Path $Root $BuildRel) -Recurse -File -Force
    Get-Item -LiteralPath (Join-Path $Root $ToolRel)
    Get-Item -LiteralPath (Join-Path $Root $DocRel)
) | Sort-Object -Property FullName -Unique
$Rows = foreach ($file in $Files) {
    $relative = [IO.Path]::GetRelativePath($Root,$file.FullName).Replace('\','/')
    if ($relative -ceq $InventoryRel) { continue }
    [ordered]@{path=$relative;bytes=$file.Length;sha256=(Hash $file.FullName)}
}
# The inventory is the final authored file. It excludes only itself, including all build output.
[ordered]@{
    schema='hud-math-parity-v4-artifact-inventory';sealed=$true;self_excluded=$InventoryRel;
    includes_all_authored_files_in_declared_scope=$true;includes_build_outputs=$true;count=@($Rows).Count;files=@($Rows)
} | ConvertTo-Json -Depth 12 | Set-Content -LiteralPath $Inventory -Encoding utf8NoBOM
# Read-back is read-only; do not write any other artifact after this point.
$ReadBack = Get-Content -LiteralPath $Inventory -Raw | ConvertFrom-Json
if (@($ReadBack.files).Count -ne $ReadBack.count) { throw 'Inventory read-back count mismatch' }
foreach ($p in $ReadBack.files) { if ((Hash (Join-Path $Root $p.path)) -cne $p.sha256) { throw "Inventory verification failure: $($p.path)" } }
Write-Output "SEALED $($ReadBack.count) files; inventory SHA256 $(Hash $Inventory); STOP"
