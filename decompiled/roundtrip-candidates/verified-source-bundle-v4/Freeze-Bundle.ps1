#requires -Version 7.0
[CmdletBinding()]
param([string]$RepoRoot = (Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
$RepoRoot = [IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$own = 'decompiled/roundtrip-candidates/verified-source-bundle-v4'
$receiptPath = Join-Path $RepoRoot "$own/freeze-result.json"
Vsb-Require (-not (Test-Path $receiptPath)) 'actual freeze already completed; do not repeat'
$test = Vsb-Json (Join-Path $RepoRoot "$own/tests-result.json")
Vsb-Require ($test.failed -eq 0 -and $test.passed -ge 17) 'completed passing tests required'
Vsb-Require ($test.materializerSha256 -ceq (Vsb-Hash (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1'))) 'materializer changed since completed tests'
$adaptedTests = Vsb-Json (Join-Path $RepoRoot "$own/adapted-tests-result.json")
Vsb-Require ($adaptedTests.failed -eq 0 -and $adaptedTests.passed -eq 3 -and $adaptedTests.materializerSha256 -ceq $test.materializerSha256) 'three additional adapted checks required for same materializer'
$selection = "$own/selection.json"
$manifest = Vsb-Json (Join-Path $RepoRoot $selection)
Vsb-Require ($manifest.scope.ordinaryClasses -eq 139 -and $manifest.scope.adaptedClasses -eq 7) '139+7 proof baseline required'
$out = 'fabric-mod/build/verified-source-bundle-v4-freeze-01'
$result = Vsb-Materialize $RepoRoot $selection $out
$buildReceipt = Vsb-Json (Join-Path $RepoRoot "$out/receipt.json")
Vsb-Require ($buildReceipt.ordinaryClasses -eq 139 -and $buildReceipt.adaptedClasses -eq 7 -and $buildReceipt.classFilesCopied -eq 0) 'unexpected freeze scope'
$inventory = Vsb-Json (Join-Path $RepoRoot "$out/inventory.json")
foreach ($f in $inventory.files) {
    Vsb-Require ((Vsb-Hash (Vsb-Path (Join-Path $RepoRoot $out) $f.path -MustExist)) -ceq $f.sha256) 'final output inventory read-back failed'
}
Vsb-NewJson (Join-Path $RepoRoot "$own/bundle-receipt.json") $buildReceipt
Vsb-NewJson (Join-Path $RepoRoot "$own/bundle-inventory.json") $inventory
Vsb-NewJson $receiptPath ([ordered]@{
    schema = 'verified-source-bundle-freeze-v4'; status = 'FROZEN'; result = $result
    ordinaryBaselinePreserved = $true; adaptedBaselinePreserved = $true
    originalJarCopied = $false; compilationPerformed = $false; oracleReexecuted = $false; clientExecuted = $false
    inputSelectionSha256 = (Vsb-Hash (Join-Path $RepoRoot $selection)); testsReceiptSha256 = (Vsb-Hash (Join-Path $RepoRoot "$own/tests-result.json"))
    completedSyntheticChecks = 20; additionalAdaptedTestsReceiptSha256 = (Vsb-Hash (Join-Path $RepoRoot "$own/adapted-tests-result.json"))
    limitations = @('Selected scope only; rest incomplete.', 'No fresh class build or runtime equivalence claim.', 'Existing strict proofs are imported references, not newly run verification.')
})
$result | ConvertTo-Json
