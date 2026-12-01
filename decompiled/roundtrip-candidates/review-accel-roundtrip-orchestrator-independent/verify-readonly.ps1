param([string]$WorkspaceRoot = (Join-Path $PSScriptRoot '../../..'))
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
function Absolute([string]$Relative) { Join-Path $workspace $Relative }
function Pin([string]$Relative) {
    $path = Absolute $Relative
    [ordered]@{ path=$Relative; bytes=(Get-Item -LiteralPath $path).Length; sha256=(Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
}
$published = 'fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1'
$baseline = 'fabric-mod/build/deobfuscation/join-checks-98371bc4/fixture/fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1'
$fixture = 'fabric-mod/build/deobfuscation/roundtrip-self-test-18222474843740290416'
$run = "$fixture/fabric-mod/build/deobfuscation/original-roundtrip/20261129-165042-5ecc92a9"
$tokens = $null
$parseErrors = $null
$ast = [System.Management.Automation.Language.Parser]::ParseFile((Absolute $published), [ref]$tokens, [ref]$parseErrors)
if ($parseErrors.Count) { throw 'Published script has parse errors.' }
$definition = $ast.Find({ param($node) $node -is [System.Management.Automation.Language.FunctionDefinitionAst] -and $node.Name -eq 'Get-Sha256' }, $true)
if ($null -eq $definition) { throw 'Hash function not found.' }
# Define only the inspected hash helper in this scope. Never invoke the wrapper.
. ([scriptblock]::Create($definition.Extent.Text))
$hashChecks = @(foreach ($relative in @($published, 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java', "$fixture/lunar-original.jar")) {
    $path = Absolute $relative
    $direct = Get-Sha256 $path
    $reference = (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($direct -cne $reference) { throw "Hash mismatch: $relative" }
    [ordered]@{ path=$relative; equal=$true; sha256=$direct }
})
$jsonPaths = @((Get-ChildItem -LiteralPath (Absolute 'fabric-mod/tools/deobfuscation/roundtrip-batches') -File -Filter '*.json').FullName)
$jsonPaths += @((Get-ChildItem -LiteralPath (Absolute $run) -Recurse -File | Where-Object { $_.Name -in 'report.json','class-equivalence.json','summary.json','toolchain.json' }).FullName)
$jsonChecks = @(foreach ($path in $jsonPaths) {
    $old = Get-Content -LiteralPath $path -Raw | ConvertFrom-Json
    $new = ConvertFrom-Json -InputObject ([IO.File]::ReadAllText($path))
    if (($old | ConvertTo-Json -Depth 100 -Compress) -cne ($new | ConvertTo-Json -Depth 100 -Compress)) { throw "JSON value mismatch: $path" }
    [ordered]@{ path=[IO.Path]::GetRelativePath($workspace,$path).Replace('\','/'); equal=$true }
})
$toolchain = ConvertFrom-Json -InputObject ([IO.File]::ReadAllText((Absolute "$run/toolchain.json")))
$receipt = ConvertFrom-Json -InputObject ([IO.File]::ReadAllText((Absolute "$fixture/self-test.json")))
$pinPaths = @($published,$baseline,'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',"$fixture/self-test.json",'fabric-mod/build/deobfuscation/join-checks-98371bc4/checks.json')
$pinPaths += @($jsonPaths | ForEach-Object { [IO.Path]::GetRelativePath($workspace,$_).Replace('\','/') })
$pinPaths += @((Get-ChildItem -LiteralPath (Absolute $run) -Recurse -File).FullName | ForEach-Object { [IO.Path]::GetRelativePath($workspace,$_).Replace('\','/') })
$result = [ordered]@{
    schema='roundtrip-orchestrator-readonly-checks-v1'
    powershell_version=$PSVersionTable.PSVersion.ToString()
    syntax=[ordered]@{tokens=$tokens.Count;errors=$parseErrors.Count}
    hash_checks=$hashChecks
    json_value_checks=$jsonChecks
    historical_fixture=[ordered]@{self_test_passed=$receipt.passed;runner_script_sha256=$toolchain.runner_script_sha256;matches_saved_baseline=($toolchain.runner_script_sha256 -ceq (Get-FileHash -LiteralPath (Absolute $baseline)).Hash.ToLowerInvariant());matches_published=($toolchain.runner_script_sha256 -ceq (Get-FileHash -LiteralPath (Absolute $published)).Hash.ToLowerInvariant())}
    evidence_pins=@($pinPaths | Sort-Object -Unique | ForEach-Object { Pin $_ })
    whole_wrapper_measured=$false
    project_pipeline_executed=$false
    invocation="pwsh -NoProfile -NonInteractive -File decompiled/roundtrip-candidates/review-accel-roundtrip-orchestrator-independent/verify-readonly.ps1"
}
# Only this generated audit receipt is written, beside this script.
$destination = Join-Path $PSScriptRoot 'check-results.json'
[IO.File]::WriteAllText($destination, ($result | ConvertTo-Json -Depth 15) + [Environment]::NewLine, [Text.UTF8Encoding]::new($false))
[ordered]@{ receipt=$destination; syntax_errors=$parseErrors.Count; hash_checks=$hashChecks.Count; json_value_checks=$jsonChecks.Count; historical_self_test_passed=$receipt.passed; saved_run_matches_published=$result.historical_fixture.matches_published; pinned_files=$result.evidence_pins.Count } | ConvertTo-Json
