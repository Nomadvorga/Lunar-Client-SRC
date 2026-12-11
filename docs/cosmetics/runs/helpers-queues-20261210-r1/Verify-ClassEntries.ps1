param([string]$Repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..')))
$ErrorActionPreference = 'Stop'
$manifestPath = Join-Path $PSScriptRoot 'runtime-source-manifest.json'
$manifest = Get-Content -LiteralPath $manifestPath -Raw | ConvertFrom-Json
$archivePath = Join-Path $Repo $manifest.archive
$archiveHash = (Get-FileHash -LiteralPath $archivePath -Algorithm SHA256).Hash.ToLowerInvariant()
if ($archiveHash -ne $manifest.archiveSha256) { throw 'Primary archive hash mismatch.' }
$archive = [IO.Compression.ZipFile]::OpenRead($archivePath)
$records = @()
try {
    foreach ($group in $manifest.evidence) {
        foreach ($record in $group.classes) {
            $entry = $archive.GetEntry($record.archiveEntry)
            if (!$entry -or $entry.Length -ne $record.classBytes) { throw ('Class entry/length mismatch: ' + $record.archiveEntry) }
            $entryStream = $entry.Open()
            try { $actualHash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($entryStream)).ToLowerInvariant() }
            finally { $entryStream.Dispose() }
            if ($actualHash -ne $record.classSha256) { throw ('Class hash mismatch: ' + $record.archiveEntry) }
            $records += [ordered]@{role=$group.role; archiveEntry=$record.archiveEntry; bytes=$entry.Length; sha256=$actualHash}
        }
    }
    if ($archive.GetEntry('assets/lunar/cosmetics/functions.molang')) { throw 'Unexpected embedded helper resource.' }
} finally { $archive.Dispose() }
[ordered]@{
    runTag='helpers-queues-20261210-r1'; validation='Independent ZIP entry lengths and SHA-256; no original classes loaded or executed'
    generator=[IO.Path]::GetRelativePath($Repo, $PSCommandPath).Replace('\','/')
    generatorSha256=(Get-FileHash -LiteralPath $PSCommandPath -Algorithm SHA256).Hash.ToLowerInvariant()
    manifestSha256=(Get-FileHash -LiteralPath $manifestPath -Algorithm SHA256).Hash.ToLowerInvariant()
    archive=$manifest.archive; archiveSha256=$archiveHash; evidenceGroups=$manifest.evidence.Count
    classRecordsVerified=$records.Count; originalClassesExecuted=$false; helperResourceEmbedded=$false; records=$records
} | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath (Join-Path $PSScriptRoot 'runtime-class-entry-verification.json') -Encoding utf8
'Verified ' + $records.Count + ' original class records across ' + $manifest.evidence.Count + ' evidence groups.'
