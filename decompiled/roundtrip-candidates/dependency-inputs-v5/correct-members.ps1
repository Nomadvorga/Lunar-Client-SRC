$ErrorActionPreference = 'Stop'
$owned = 'decompiled/roundtrip-candidates/dependency-inputs-v5'
$build = 'fabric-mod/build/dependency-inputs-v5-corrected-tool'
if (Test-Path "$owned/correction-command-receipts.json") { throw 'Existing correction receipt: refuse replay' }
New-Item -ItemType Directory -Path $build -Force | Out-Null
$receipts = [System.Collections.Generic.List[object]]::new()
function Invoke-Correction([string]$label, [string]$executable, [string[]]$arguments) {
    $receipt = [ordered]@{ label = $label; executable_name = (Split-Path -Leaf $executable); arguments = $arguments; started = $true }
    $receipts.Add($receipt)
    ConvertTo-Json -InputObject @($receipts.ToArray()) -Depth 10 | Set-Content -LiteralPath "$owned/correction-command-receipts.json" -Encoding utf8NoBOM
    & $executable @arguments 1> "$owned/$label.stdout.log" 2> "$owned/$label.stderr.log"
    $receipt.exit_code = $LASTEXITCODE
    $receipt.stdout_sha256 = (Get-FileHash -LiteralPath "$owned/$label.stdout.log" -Algorithm SHA256).Hash.ToLowerInvariant()
    $receipt.stderr_sha256 = (Get-FileHash -LiteralPath "$owned/$label.stderr.log" -Algorithm SHA256).Hash.ToLowerInvariant()
    ConvertTo-Json -InputObject @($receipts.ToArray()) -Depth 10 | Set-Content -LiteralPath "$owned/correction-command-receipts.json" -Encoding utf8NoBOM
    if ($receipt.exit_code -ne 0) { throw "$label failed: inspect output" }
}
Invoke-Correction 'compile-helper-correction-01' (Get-Command javac).Source @('-encoding','UTF-8','-d',$build,'fabric-mod/tools/deobfuscation/BytecodeIndex.java','fabric-mod/tools/deobfuscation/FindRecoveryDependencyInputsV5.java')
Invoke-Correction 'referrer-members-only-01' (Get-Command java).Source @('-Xmx256m','-cp',$build,'FindRecoveryDependencyInputsV5','--referrers-only')
Get-Content -LiteralPath "$owned/referrer-members-only-01.stdout.log"
