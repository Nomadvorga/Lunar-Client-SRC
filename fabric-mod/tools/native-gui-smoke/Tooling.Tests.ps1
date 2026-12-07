# Exercises only the launcher's restoration function against synthetic files. Never starts Java.
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$parseTokens = $null
$parseErrors = $null
$launcher = [Management.Automation.Language.Parser]::ParseFile(
    (Join-Path $PSScriptRoot 'Invoke-Evidence.ps1'), [ref]$parseTokens, [ref]$parseErrors)
if ($parseErrors.Count) { throw ($parseErrors | Out-String) }
$restore = $launcher.Find({ param($node)
    $node -is [Management.Automation.Language.FunctionDefinitionAst] -and $node.Name -eq 'Restore-OriginalFiles'
}, $true)
if ($null -eq $restore) { throw 'Restoration function missing.' }
. ([scriptblock]::Create($restore.Extent.Text))

$run = Join-Path $PSScriptRoot ('run/tooling-' + [guid]::NewGuid().ToString('N'))
$game = Join-Path $run 'game'
$evidence = Join-Path $run 'evidence'
$runId = '012345abcdef'
$hash = 'a' * 64
function Assert-Check([bool] $passed, [string] $message) { if (-not $passed) { throw $message } }
try {
    [void][IO.Directory]::CreateDirectory((Join-Path $evidence 'originals/config'))
    [void][IO.Directory]::CreateDirectory((Join-Path $game 'config'))
    $originals = @(
        @{ path = 'options.txt'; existed = $true; backup = 'originals/options.txt'; bytes = [Text.Encoding]::UTF8.GetBytes("original options`n") },
        @{ path = 'config/empty.json'; existed = $true; backup = 'originals/config/empty.json'; bytes = [byte[]]::new(0) },
        @{ path = 'config/absent.json'; existed = $false }
    )
    $manifestFiles = foreach ($item in $originals) {
        $record = @{ path = $item.path; existed = $item.existed }
        if ($item.existed) {
            $backup = Join-Path $evidence $item.backup
            [IO.File]::WriteAllBytes($backup, $item.bytes)
            $record.backup = $item.backup
            $record.sha256 = (Get-FileHash -LiteralPath $backup -Algorithm SHA256).Hash.ToLowerInvariant()
        }
        [IO.File]::WriteAllText((Join-Path $game $item.path), 'synthetic shutdown rewrite')
        $record
    }
    $manifest = @{ runId = $runId; artifactSha256 = $hash; gameDir = $game; files = @($manifestFiles) }
    $manifestFile = Join-Path $evidence 'restoration-manifest.json'
    $manifest | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath $manifestFile -Encoding utf8NoBOM
    [IO.File]::WriteAllText((Join-Path $game 'config/created.json'), 'synthetic created config')
    Restore-OriginalFiles
    Assert-Check ([IO.File]::ReadAllText((Join-Path $game 'options.txt')) -eq "original options`n") 'Options bytes were not restored.'
    Assert-Check ((Get-Item -LiteralPath (Join-Path $game 'config/empty.json')).Length -eq 0) 'Empty original file was lost.'
    Assert-Check (-not (Test-Path -LiteralPath (Join-Path $game 'config/absent.json'))) 'Originally absent file survived.'
    Assert-Check (-not (Test-Path -LiteralPath (Join-Path $game 'config/created.json'))) 'Created config survived.'
    $receipt = Get-Content -LiteralPath (Join-Path $evidence 'post-shutdown-restoration.json') -Raw | ConvertFrom-Json
    Assert-Check ($receipt.passed -and $receipt.files.Count -eq 3) 'Restoration receipt is incomplete.'

    # A corrupt backup must fail before another file is restored or a new config is removed.
    [IO.File]::WriteAllText((Join-Path $game 'options.txt'), 'must remain on validation failure')
    [IO.File]::WriteAllText((Join-Path $game 'config/created.json'), 'must remain on validation failure')
    [IO.File]::WriteAllText((Join-Path $evidence 'originals/config/empty.json'), 'corrupt backup')
    $rejected = $false
    try { Restore-OriginalFiles } catch { $rejected = $_.Exception.Message -match 'Backup hash mismatch' }
    Assert-Check $rejected 'Corrupt backup was accepted.'
    Assert-Check ([IO.File]::ReadAllText((Join-Path $game 'options.txt')) -eq 'must remain on validation failure') 'Validation failure partially restored options.'
    Assert-Check (Test-Path -LiteralPath (Join-Path $game 'config/created.json')) 'Validation failure removed a created config.'
    'PASS launcher syntax and synthetic restoration: exact bytes, empty files, absence, created files, corrupt-backup rejection'
} finally {
    # Only this test's uniquely named fixture, under the ignored tools run directory.
    if (Test-Path -LiteralPath $run) { Remove-Item -LiteralPath $run -Recurse -Force }
}
