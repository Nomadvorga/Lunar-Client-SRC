param([string]$Jar, [string]$Output, [string]$Prefix, [string]$Selected, [string]$Dependency)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$archive = [System.IO.Compression.ZipFile]::OpenRead($Jar)
try {
    $classes = @($archive.Entries | Where-Object FullName -Like '*.class' | Sort-Object FullName)
    [System.IO.File]::WriteAllLines((Join-Path $Output 'original-class-entries.txt'), [string[]]@($classes.FullName))
    $records = @()
    foreach ($entry in $classes) {
        if (-not ($entry.FullName.StartsWith($Prefix) -or $entry.FullName -eq $Dependency)) { continue }
        $stream = $entry.Open()
        $memory = [System.IO.MemoryStream]::new()
        try { $stream.CopyTo($memory); $bytes = $memory.ToArray() } finally { $stream.Dispose(); $memory.Dispose() }
        $sha = [Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
        $records += [ordered]@{ entry=$entry.FullName; bytes=$bytes.Length; sha256=$sha; minor=($bytes[4]*256+$bytes[5]); major=($bytes[6]*256+$bytes[7]) }
        if ($entry.FullName -eq $Selected -or $entry.FullName -eq $Dependency) {
            $destination = Join-Path (Join-Path $Output 'original-selected-and-dependency') $entry.FullName
            [System.IO.Directory]::CreateDirectory([System.IO.Path]::GetDirectoryName($destination)) | Out-Null
            [System.IO.File]::WriteAllBytes($destination, $bytes)
        }
    }
    $result = [ordered]@{ class_count=$classes.Count; records=$records; target_execution=$false; metadata_only=$true }
    [System.IO.File]::WriteAllText((Join-Path $Output 'original-metadata.json'), ($result | ConvertTo-Json -Depth 8), [System.Text.UTF8Encoding]::new($false))
    Write-Output "original_class_entries=$($classes.Count); bounded_metadata_entries=$($records.Count); target_execution=false"
} finally { $archive.Dispose() }
