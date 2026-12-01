param(
    [string]$Repository = 'D:/projects/Lunar-client-crack'
)
$ErrorActionPreference = 'Stop'
$owned = [System.IO.Path]::GetFullPath($PSScriptRoot)
$jar = Join-Path $Repository 'lunar-original.jar'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$prefix = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/'
$waypointPackage = $prefix + 'CHRCRHIHIIIHCRIHHOHHCCCHHHICOC/'
$minimapOwner = $prefix + 'COCRHOOHOCCIIRORRHHCRCHOHHCHCI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$specifications = @(
    @{ Label = 'waypoint-model'; Owner = $waypointPackage + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'; Source = $waypointPackage + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java' },
    @{ Label = 'waypoint-renderer'; Owner = $waypointPackage + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC'; Source = $waypointPackage + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java' },
    @{ Label = 'minimap'; Owner = $minimapOwner; Source = $minimapOwner + '.java' },
    @{ Label = 'minimap-renderer'; Owner = $minimapOwner + '$CRRRHIIOROHIIOHRHHHRHOHIHCROHC'; Source = $minimapOwner + '.java' },
    @{ Label = 'client-world-match'; Owner = 'com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'; Source = 'com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java' }
)
$evidence = Join-Path $owned 'evidence'
New-Item -ItemType Directory -Force -Path $evidence | Out-Null
$utf8 = [System.Text.UTF8Encoding]::new($false)
$manifest = [ordered]@{
    repository = [System.IO.Path]::GetFullPath($Repository)
    inputJar = 'lunar-original.jar'
    inputJarSha256 = (Get-FileHash -LiteralPath $jar -Algorithm SHA256).Hash.ToLowerInvariant()
    javapExecutable = $javap
    javapVersion = ((& $javap -version) -join "`n").Trim()
    execution = 'Static javap only. No class loading or target execution.'
    classes = @()
}
$commands = @()
$archive = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($spec in $specifications) {
        $entryPath = $spec.Owner + '.class'
        $entry = $archive.GetEntry($entryPath)
        if ($null -eq $entry) { throw "Original class entry not found: $entryPath" }
        $stream = $entry.Open()
        try {
            $classHash = [System.Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant()
        } finally { $stream.Dispose() }
        $sourcePath = 'decompiled/render-complete/readable/' + $spec.Source
        $sourceAbsolute = Join-Path $Repository $sourcePath
        $sourceHash = (Get-FileHash -LiteralPath $sourceAbsolute -Algorithm SHA256).Hash.ToLowerInvariant()
        $ownerDotted = $spec.Owner.Replace('/', '.')
        $outputRelative = 'evidence/' + $spec.Label + '.javap.txt'
        $outputAbsolute = Join-Path $owned $outputRelative
        $arguments = @('-classpath', $jar, '-p', '-c', '-s', $ownerDotted)
        $text = & $javap @arguments 2>&1
        if ($LASTEXITCODE -ne 0) { throw "javap failed for $($spec.Owner): $text" }
        [System.IO.File]::WriteAllText($outputAbsolute, ($text -join "`n") + "`n", $utf8)
        $commands += [ordered]@{ executable = $javap; arguments = $arguments; exitCode = $LASTEXITCODE; output = $outputRelative }
        $manifest.classes += [ordered]@{
            label = $spec.Label
            owner = $spec.Owner
            originalEntry = $entryPath
            originalClassSha256 = $classHash
            originalClassBytes = $entry.Length
            sourcePath = $sourcePath
            sourceSha256 = $sourceHash
            javapPath = $outputRelative
            javapSha256 = (Get-FileHash -LiteralPath $outputAbsolute -Algorithm SHA256).Hash.ToLowerInvariant()
        }
    }
} finally { $archive.Dispose() }
[System.IO.File]::WriteAllText((Join-Path $evidence 'input-manifest.json'), ($manifest | ConvertTo-Json -Depth 10) + "`n", $utf8)
[System.IO.File]::WriteAllText((Join-Path $evidence 'javap-commands.json'), ($commands | ConvertTo-Json -Depth 10) + "`n", $utf8)
$manifest.classes | Select-Object label, originalClassBytes, originalClassSha256
