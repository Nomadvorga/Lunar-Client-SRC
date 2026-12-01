$ErrorActionPreference = 'Stop'
$task = Split-Path -Parent $MyInvocation.MyCommand.Path
& (Join-Path $task 'finalize-evidence.ps1')
exit $LASTEXITCODE
