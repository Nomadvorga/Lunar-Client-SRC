$ErrorActionPreference = 'Stop'
$own = Join-Path $PSScriptRoot 'evidence'
[IO.Directory]::CreateDirectory($own) | Out-Null
$node = 'C:/Program Files/nodejs/node.exe'
$script = Join-Path $PSScriptRoot 'measure.cjs'
$before = @($node, $script, $PSCommandPath) | ForEach-Object {
    $item = Get-Item -LiteralPath $_
    [ordered]@{ path = $item.FullName; bytes = $item.Length; sha256 = (Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant(); observed_utc = [DateTime]::UtcNow.ToString('o'); timing = 'Before controlled Node measurement invocation; after script authoring.' }
}
$before | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $own 'measurement-attempt-04-execution-pins.json') -Encoding utf8
$start = [DateTime]::UtcNow.ToString('o')
& $node $script 1> (Join-Path $own 'measurement-attempt-04.stdout.log') 2> (Join-Path $own 'measurement-attempt-04.stderr.log')
$code = $LASTEXITCODE
[ordered]@{ schema='actual-node-invocation-v1'; executable=$node; argv=@($script); working_directory=(Get-Location).Path; started_utc=$start; finished_utc=[DateTime]::UtcNow.ToString('o'); numeric_exit=$code; stdout='evidence/measurement-attempt-04.stdout.log'; stderr='evidence/measurement-attempt-04.stderr.log' } | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $own 'measurement-attempt-04-command.json') -Encoding utf8
exit $code
