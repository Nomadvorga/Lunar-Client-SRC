. (Join-Path $PSScriptRoot 'common.ps1')
$node=(Get-Command node.exe -ErrorAction Stop).Source
Save (Join-Path $evidence 'audit-tool-before.json') @{capturedUtc=[DateTimeOffset]::UtcNow.ToString('o');timing='Before saved-byte audit helper and Node consumption';files=@($node,(Join-Path $scope 'audit.cjs')|ForEach-Object{@{path=Rel $_;sha256=Hash $_}})}
[void](Run 'node-version' $node @('--version'))
if((Run 'saved-byte-audit' $node @((Join-Path $scope 'audit.cjs'))) -ne 0){throw 'Audit rejected; preserve full failure, no replay'}
