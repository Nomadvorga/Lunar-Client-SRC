$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression
$ownedRoot = Join-Path $PSScriptRoot 'attempt-02'
$manifest = Get-Content -LiteralPath (Join-Path $ownedRoot 'evidence/archives/readbacks.json') -Raw | ConvertFrom-Json
$repoRoot = [System.IO.Path]::GetFullPath((Join-Path $ownedRoot '../../../..'))
$archiveRows = @()
foreach ($archive in $manifest.archives) {
    $archivePath = Join-Path $repoRoot $archive.path
    $wholeHash = (Get-FileHash -LiteralPath $archivePath -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($wholeHash -ne $archive.sha256) { throw "Archive hash differs: $archivePath" }
    $stream = [System.IO.File]::OpenRead($archivePath)
    $zip = [System.IO.Compression.ZipArchive]::new($stream, [System.IO.Compression.ZipArchiveMode]::Read)
    try {
        if ($zip.Entries.Count -ne $archive.members.Count) { throw "Member count differs: $archivePath" }
        $members = @()
        foreach ($expected in $archive.members) {
            $matches = @($zip.Entries | Where-Object { $_.FullName -ceq $expected.entry })
            if ($matches.Count -ne 1) { throw "Member missing/ambiguous: $($expected.entry)" }
            $memberStream = $matches[0].Open()
            $memory = [System.IO.MemoryStream]::new()
            try {
                $memberStream.CopyTo($memory)
                $raw = $memory.ToArray()
                $digest = [System.Security.Cryptography.SHA256]::HashData($raw)
                $hash = [Convert]::ToHexString($digest).ToLowerInvariant()
                if ($hash -ne $expected.sha256 -or $raw.Length -ne $expected.bytes) { throw "Expanded member differs: $($expected.entry)" }
                $isClass = $expected.entry.EndsWith('.class')
                if ($isClass -and ($raw.Length -lt 8 -or [Convert]::ToHexString($raw[0..3]) -ne 'CAFEBABE')) { throw "Not binary class: $($expected.entry)" }
                $members += [ordered]@{ entry=$expected.entry; bytes=$raw.Length; sha256=$hash; binary_class_magic=if($isClass){$true}else{$null}; status='PASS' }
            } finally {
                $memberStream.Dispose()
                $memory.Dispose()
            }
        }
        $archiveRows += [ordered]@{ path=$archive.path; sha256=$wholeHash; member_count=$members.Count; members=$members; status='PASS' }
    } finally {
        $zip.Dispose()
        $stream.Dispose()
    }
}
$result = [ordered]@{ schema='task43-independent-dotnet-zip-readback-v1'; observed_utc=[DateTime]::UtcNow.ToString('o'); reader='System.IO.Compression.ZipArchive'; runtime=[System.Runtime.InteropServices.RuntimeInformation]::FrameworkDescription; status='PASS'; archives=$archiveRows; target_classes_loaded_or_executed=$false }
$resultPath = Join-Path $ownedRoot 'evidence/independent-archive-readback.json'
if (Test-Path -LiteralPath $resultPath) { throw 'Refuse to overwrite readback evidence' }
[System.IO.File]::WriteAllText($resultPath, ($result | ConvertTo-Json -Depth 12) + [Environment]::NewLine, [System.Text.UTF8Encoding]::new($false))
[ordered]@{ status='PASS'; archives=$archiveRows.Count; members=($archiveRows | Measure-Object -Property member_count -Sum).Sum; report=$resultPath } | ConvertTo-Json
