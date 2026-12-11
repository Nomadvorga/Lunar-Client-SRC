$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$names = @('sigmoid','interval','movewave_cos','set_tick_step_value','movewave_sin','get_light_level',
    'lopsided_wave','random_integer','speed_vibration','smoothmin','smoothclamp','easeinback','linear_wave',
    'movewave','easeinoutquint','easeoutback','easeinoutquad','easeinoutsine','easeinoutback')
$results = @{}
foreach ($name in $names) { $results[$name] = [ordered]@{name=('lunar.' + $name); classMatches=@(); readableMatches=@()} }
$jarPath = Join-Path $repo 'lunar-original.jar'
$archive = [IO.Compression.ZipFile]::OpenRead($jarPath)
$classes = 0
try {
    foreach ($entry in $archive.Entries) {
        if (!$entry.FullName.EndsWith('.class')) { continue }
        $stream = $entry.Open()
        $memory = [IO.MemoryStream]::new()
        try { $stream.CopyTo($memory); $bytes = $memory.ToArray() }
        finally { $memory.Dispose(); $stream.Dispose() }
        $text = [Text.Encoding]::Latin1.GetString($bytes)
        foreach ($name in $names) {
            if ($text.Contains($name, [StringComparison]::OrdinalIgnoreCase)) {
                $results[$name].classMatches += [ordered]@{entry=$entry.FullName; sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()}
            }
        }
        $classes++
    }
} finally { $archive.Dispose() }
$readable = Join-Path $repo 'decompiled/render-complete/readable'
$sources = @(Get-ChildItem -LiteralPath $readable -Filter '*.java' -File -Recurse | Sort-Object FullName)
$tree = [Security.Cryptography.IncrementalHash]::CreateHash([Security.Cryptography.HashAlgorithmName]::SHA256)
try {
    foreach ($source in $sources) {
        $bytes = [IO.File]::ReadAllBytes($source.FullName)
        $text = [Text.Encoding]::UTF8.GetString($bytes)
        $relative = [IO.Path]::GetRelativePath($repo, $source.FullName).Replace('\','/')
        $hash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
        $tree.AppendData([Text.Encoding]::UTF8.GetBytes($relative + "`n" + $hash + "`n"))
        foreach ($name in $names) {
            if ($text.Contains($name, [StringComparison]::OrdinalIgnoreCase)) {
                $results[$name].readableMatches += [ordered]@{path=$relative; sha256=$hash}
            }
        }
    }
    $treeHash = [Convert]::ToHexString($tree.GetHashAndReset()).ToLowerInvariant()
} finally { $tree.Dispose() }
[ordered]@{
    scope='case-insensitive ASCII helper-name substrings in every archive class and every render-complete readable Java source'
    originalClassesExecuted=$false
    archive='lunar-original.jar'; archiveSha256=(Get-FileHash -LiteralPath $jarPath -Algorithm SHA256).Hash.ToLowerInvariant()
    classFilesScanned=$classes; readableSourcesScanned=$sources.Count; readableTreeSha256=$treeHash
    treeDigestFormat='sorted relative path + LF + lowercase source SHA256 + LF for every Java source'
    generator='tools/cosmetics-recovery/Scan-RuntimeHelpers.ps1'; generatorSha256=(Get-FileHash -LiteralPath $PSCommandPath -Algorithm SHA256).Hash.ToLowerInvariant()
    interpretation='Matches are candidates, not proof of Lunar registration or argument semantics. Zero matches establish absence of the searched ASCII name only.'
    helpers=@($names | ForEach-Object { $results[$_] })
} | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $repo 'docs/cosmetics/runtime-helper-search.json') -Encoding utf8
'Searched ' + $classes + ' original classes and ' + $sources.Count + ' readable sources.'
foreach ($name in $names) { $name + ': ' + $results[$name].classMatches.Count + ' class candidates, ' + $results[$name].readableMatches.Count + ' source candidates' }
