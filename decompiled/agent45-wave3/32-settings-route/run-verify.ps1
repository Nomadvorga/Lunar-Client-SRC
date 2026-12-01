$ErrorActionPreference = 'Stop'
$taskDir = $PSScriptRoot
$output = & node (Join-Path $taskDir 'verify-static.mjs') 2>&1
$exit = $LASTEXITCODE
$output | Set-Content -Encoding utf8NoBOM -LiteralPath (Join-Path $taskDir 'receipts/static-verification.txt')
$receipt = [ordered]@{
    command = 'node decompiled/agent45-wave3/32-settings-route/verify-static.mjs'
    working_directory = (Resolve-Path (Join-Path $taskDir '../../..')).Path
    executable = 'node'
    exit_code = $exit
    output = 'receipts/static-verification.txt'
    output_sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath (Join-Path $taskDir 'receipts/static-verification.txt')).Hash.ToLowerInvariant()
}
$receipt | ConvertTo-Json -Depth 5 | Set-Content -Encoding utf8NoBOM -LiteralPath (Join-Path $taskDir 'receipts/static-verification.json')
if ($exit -ne 0) { throw "Static verification failed ($exit)" }
$receipt | ConvertTo-Json -Depth 5
