$ErrorActionPreference = 'Stop'
$owned = 'decompiled/roundtrip-candidates/dependency-inputs-v5'
$build = 'fabric-mod/build/dependency-inputs-v5-tool'
if (Test-Path "$owned/command-receipts.json") { throw 'Existing invocation receipt: refuse replay' }
New-Item -ItemType Directory -Path $build -Force | Out-Null
$java = (Get-Command java -ErrorAction Stop).Source
$javac = (Get-Command javac -ErrorAction Stop).Source
$receipts = [System.Collections.Generic.List[object]]::new()
function Invoke-Recorded([string]$label, [string]$executable, [string[]]$arguments) {
    $receipt = [ordered]@{ label = $label; executable_name = (Split-Path -Leaf $executable); arguments = $arguments; started = $true }
    $receipts.Add($receipt)
    ConvertTo-Json -InputObject @($receipts.ToArray()) -Depth 10 | Set-Content -LiteralPath "$owned/command-receipts.json" -Encoding utf8NoBOM
    & $executable @arguments 1> "$owned/$label.stdout.log" 2> "$owned/$label.stderr.log"
    $receipt.exit_code = $LASTEXITCODE
    $receipt.stdout_sha256 = (Get-FileHash -LiteralPath "$owned/$label.stdout.log" -Algorithm SHA256).Hash.ToLowerInvariant()
    $receipt.stderr_sha256 = (Get-FileHash -LiteralPath "$owned/$label.stderr.log" -Algorithm SHA256).Hash.ToLowerInvariant()
    ConvertTo-Json -InputObject @($receipts.ToArray()) -Depth 10 | Set-Content -LiteralPath "$owned/command-receipts.json" -Encoding utf8NoBOM
    if ($receipt.exit_code -ne 0) { throw "$label failed: inspect captured output; do not replay" }
}
Invoke-Recorded 'compile-helper-01' $javac @('-encoding', 'UTF-8', '-d', $build, 'fabric-mod/tools/deobfuscation/BytecodeIndex.java', 'fabric-mod/tools/deobfuscation/FindRecoveryDependencyInputsV5.java')
Invoke-Recorded 'measure-01' $java @('-Xmx1536m', '-cp', $build, 'FindRecoveryDependencyInputsV5', '--measure-once')
Get-Content -LiteralPath "$owned/measure-01.stdout.log"
