$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$scope = 'decompiled/roundtrip-candidates/apollo-common-v7'
$rows = @()
foreach ($file in @(Get-ChildItem -LiteralPath $scope -Recurse -Filter '*.zip' -File | Sort-Object FullName)) {
    $archive = [IO.Compression.ZipFile]::OpenRead($file.FullName)
    try {
        $names = @{}
        $entries = @()
        foreach ($entry in $archive.Entries) {
            if ($names.ContainsKey($entry.FullName)) { throw "Duplicate ZIP entry $($entry.FullName)" }
            $names[$entry.FullName] = $true
            $stream = $entry.Open()
            try {
                $memory = [IO.MemoryStream]::new()
                try {
                    $stream.CopyTo($memory)
                    $bytes = $memory.ToArray()
                    if ($bytes.Length -ne $entry.Length) { throw 'ZIP readback length mismatch' }
                    $entries += [ordered]@{
                        entry = $entry.FullName
                        bytes = $bytes.Length
                        sha256 = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
                    }
                } finally { $memory.Dispose() }
            } finally { $stream.Dispose() }
        }
        $rows += [ordered]@{
            path = [IO.Path]::GetRelativePath((Get-Location).Path, $file.FullName).Replace('\', '/')
            sha256 = (Get-FileHash -LiteralPath $file.FullName -Algorithm SHA256).Hash.ToLowerInvariant()
            entries = $entries
            independent_readback = $true
        }
    } finally { $archive.Dispose() }
}
ConvertTo-Json -InputObject $rows -Depth 20
