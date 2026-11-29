param([string]$WorkspaceRoot = (Join-Path $PSScriptRoot '..\..\..'))

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$root = Join-Path $workspace ('fabric-mod/build/deobfuscation/snapshot-integrity-checks-' + [Guid]::NewGuid().ToString('N').Substring(0, 8))
$fixture = Join-Path $root 'workspace'
$saved = Join-Path $fixture 'fabric-mod/docs/deobfuscation/roundtrip/evidence/fixture'
$out = Join-Path $fixture 'fabric-mod/build/receipts'
[void](New-Item -ItemType Directory -Path $saved -Force)
[void](New-Item -ItemType Directory -Path $out -Force)
$verifier = Join-Path $PSScriptRoot 'Verify-RecoverySnapshot.ps1'
$text = [Text.UTF8Encoding]::new($false)
function Write-Json([string]$Path, $Value) { [IO.File]::WriteAllText($Path, ($Value | ConvertTo-Json -Depth 10) + "`n", $text) }
function Sha([string]$Path) { return (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
$artifact = Join-Path $saved 'proof.txt'
[IO.File]::WriteAllText($artifact, "immutable proof`r`n", $text)
$supplement = Join-Path $saved 'supplement.txt'
[IO.File]::WriteAllText($supplement, "second proof`n", $text)
$index = [ordered]@{ schema = 'original-roundtrip-evidence-v1'; files = @([ordered]@{ path = 'proof.txt'; saved_sha256 = Sha $artifact }) }
$extra = [ordered]@{ schema = 'recovery-evidence-supplement-v1'; files = @([ordered]@{ path = 'supplement.txt'; sha256 = Sha $supplement }) }
$indexPath = Join-Path $saved 'index.json'
$extraPath = Join-Path $saved 'extra-index.json'
Write-Json $indexPath $index
Write-Json $extraPath $extra
$original = [IO.File]::ReadAllBytes($artifact)
$checks = [Collections.Generic.List[object]]::new()
function Verify([string]$Name, [switch]$Tracked) {
    & $verifier -WorkspaceRoot $fixture -SnapshotDirectory $saved -AdditionalIndex @('extra-index.json') -RequireTracked:$Tracked -OutputFile (Join-Path $out ($Name + '.json')) | Out-Null
}
function Reject([string]$Name, [scriptblock]$Action) {
    $rejected = $false
    try { & $Action } catch { $rejected = $true }
    if (-not $rejected) { throw "Expected rejection: $Name" }
    $checks.Add([pscustomobject]@{ name = $Name; passed = $true })
}
Verify 'valid'
$receipt = Get-Content -LiteralPath (Join-Path $out 'valid.json') -Raw | ConvertFrom-Json
if ($receipt.verified_saved_files -ne 2 -or $receipt.total_files -ne 4 -or $receipt.strict_match_proven -or $receipt.oracle_execution_repeated) { throw 'Receipt counts or proof limits differ.' }
$checks.Add([pscustomobject]@{ name = 'complete supplemented inventory with explicit limits'; passed = $true })
Reject 'existing receipt' { Verify 'valid' }
[IO.File]::WriteAllText($artifact, 'changed', $text)
Reject 'changed saved artifact' { Verify 'mutated' }
[IO.File]::WriteAllBytes($artifact, $original)
[IO.File]::WriteAllText((Join-Path $saved 'unindexed.txt'), 'extra', $text)
Reject 'unindexed saved file' { Verify 'unindexed' }
Remove-Item -LiteralPath (Join-Path $saved 'unindexed.txt')
$oldName = $index.files[0].path
$index.files[0].path = '../proof.txt'
Write-Json $indexPath $index
Reject 'traversal claim' { Verify 'traversal' }
$index.files[0].path = $oldName
Write-Json $indexPath $index
$oldExtra = $extra.files[0].path
$extra.files[0].path = 'proof.txt'
Write-Json $extraPath $extra
Reject 'duplicate claim across indices' { Verify 'duplicate' }
$extra.files[0].path = $oldExtra
Write-Json $extraPath $extra
$extra.files[0].path = 'missing.txt'
Write-Json $extraPath $extra
Reject 'missing saved artifact' { Verify 'missing' }
$extra.files[0].path = $oldExtra
Write-Json $extraPath $extra
git --no-pager -C $fixture init --quiet
if ($LASTEXITCODE -ne 0) { throw 'Cannot initialize the isolated Git fixture.' }
[IO.File]::WriteAllText((Join-Path $fixture '.gitattributes'), "* -text`n", $text)
git --no-pager -C $fixture add -- .gitattributes fabric-mod/docs
if ($LASTEXITCODE -ne 0) { throw 'Cannot stage the isolated fixture.' }
git --no-pager -C $fixture -c user.name=RecoveryFixture -c user.email=fixture@invalid.example commit --quiet -m 'Isolated snapshot fixture'
if ($LASTEXITCODE -ne 0) { throw 'Cannot commit the isolated fixture.' }
Verify 'tracked' -Tracked
$checks.Add([pscustomobject]@{ name = 'tracked bytes verified in isolated repository'; passed = $true })
[IO.File]::WriteAllText($artifact, "index drift`n", $text)
$index.files[0].saved_sha256 = Sha $artifact
Write-Json $indexPath $index
Reject 'current indices cannot conceal drift from Git index' { Verify 'git-drift' -Tracked }
$result = [ordered]@{
    schema = 'recovery-snapshot-checks-v1'; checks = @($checks.ToArray()); passed = $checks.Count; failed = 0
    fixture = [IO.Path]::GetRelativePath($workspace, $fixture).Replace('\', '/')
    verifier_sha256 = Sha $verifier; test_sha256 = Sha $PSCommandPath
    source_compilation_repeated = $false; oracle_execution_repeated = $false
}
$resultPath = Join-Path $root 'checks.json'
Write-Json $resultPath $result
Write-Output "Snapshot integrity checks passed: $($checks.Count); receipt=$resultPath"
