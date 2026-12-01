$ErrorActionPreference = 'Stop'
$taskDir = $PSScriptRoot
$repo = (Resolve-Path (Join-Path $taskDir '../../..')).Path
$script = Join-Path $taskDir 'trace-indexes.mjs'
$output = & node $script 2>&1
$exit = $LASTEXITCODE
$output | Set-Content -Encoding utf8NoBOM -LiteralPath (Join-Path $taskDir 'receipts/index-scan.txt')
$receipt = [ordered]@{
    command = 'node decompiled/agent45-wave3/32-settings-route/trace-indexes.mjs'
    working_directory = $repo
    executable = 'node'
    exit_code = $exit
    output = 'receipts/index-scan.txt'
    output_sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath (Join-Path $taskDir 'receipts/index-scan.txt')).Hash.ToLowerInvariant()
}
$receipt | ConvertTo-Json -Depth 5 | Set-Content -Encoding utf8NoBOM -LiteralPath (Join-Path $taskDir 'receipts/index-scan.json')
if ($exit -ne 0) { throw "Index scan failed ($exit)" }
$receipt | ConvertTo-Json -Depth 5
