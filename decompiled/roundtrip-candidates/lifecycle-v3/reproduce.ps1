param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run = ('replay-' + (Get-Date -Format 'yyyyMMdd-HHmmss')))
$ErrorActionPreference = 'Stop'
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Push-Location $workspace
try {
    & py -3 -B (Join-Path $PSScriptRoot 'reproduce.py') replay $Run
    if ($LASTEXITCODE -ne 0) { throw ('Reproduction pipeline failed: ' + $LASTEXITCODE) }
    Write-Output 'Pipeline completed. Read the strict results: UNRESOLVED is a failed fidelity proof.'
} finally { Pop-Location }
