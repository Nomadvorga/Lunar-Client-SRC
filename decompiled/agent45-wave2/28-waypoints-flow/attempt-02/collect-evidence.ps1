param([string]$Repository = 'D:/projects/Lunar-client-crack')
$ErrorActionPreference = 'Stop'
$owned = [System.IO.Path]::GetFullPath($PSScriptRoot)
$evidence = Join-Path $owned 'evidence'
$jar = Join-Path $Repository 'lunar-original.jar'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$prefix = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/'
$minimapPackage = $prefix + 'COCRHOOHOCCIIRORRHHCRCHOHHCHCI/'
$minimapOwner = $minimapPackage + 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$sourceRoot = 'decompiled/render-complete/readable/'
$specifications = @(
    @{ Label = 'minimap'; Owner = $minimapOwner; Source = $minimapOwner + '.java'; Verbose = $false },
    @{ Label = 'minimap-renderer'; Owner = $minimapOwner + '$CRRRHIIOROHIIOHRHHHRHOHIHCROHC'; Source = $minimapOwner + '.java'; Verbose = $true },
    @{ Label = 'minimap-origin'; Owner = $minimapPackage + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'; Source = $minimapPackage + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'; Verbose = $false },
    @{ Label = 'waypoint-model'; Owner = $prefix + 'CHRCRHIHIIIHCRIHHOHHCCCHHHICOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'; Source = $prefix + 'CHRCRHIHIIIHCRIHHOHHCCCHHHICOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'; Verbose = $false }
)
New-Item -ItemType Directory -Force -Path $evidence | Out-Null
$utf8 = [System.Text.UTF8Encoding]::new($false)
function Write-Json([string]$Path, $Value) {
    [System.IO.File]::WriteAllText($Path, ($Value | ConvertTo-Json -Depth 15) + "`n", $utf8)
}
$manifest = [ordered]@{
    schemaVersion = 1
    repository = [System.IO.Path]::GetFullPath($Repository)
    inputJar = 'lunar-original.jar'
    inputJarSha256 = (Get-FileHash -LiteralPath $jar -Algorithm SHA256).Hash.ToLowerInvariant()
    javapExecutable = $javap
    javapVersion = ((& $javap -version) -join "`n").Trim()
    execution = 'Original-JAR static javap only; no supplied or recovered target classes are executed.'
    classes = @()
    baselines = @()
}
$commands = @()
$archive = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($spec in $specifications) {
        $entryPath = $spec.Owner + '.class'
        $entry = $archive.GetEntry($entryPath)
        if ($null -eq $entry) { throw "Missing original JAR entry: $entryPath" }
        $stream = $entry.Open()
        try { $classHash = [System.Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
        finally { $stream.Dispose() }
        $sourcePath = $sourceRoot + $spec.Source
        $sourceAbsolute = Join-Path $Repository $sourcePath
        $sourceHash = (Get-FileHash -LiteralPath $sourceAbsolute -Algorithm SHA256).Hash.ToLowerInvariant()
        $ownerDotted = $spec.Owner.Replace('/', '.')
        $arguments = @('-classpath', $jar, '-p', '-c', '-s', $ownerDotted)
        $outputRelative = 'evidence/' + $spec.Label + '.javap.txt'
        $outputAbsolute = Join-Path $owned $outputRelative
        $text = & $javap @arguments 2>&1
        $code = $LASTEXITCODE
        if ($code -ne 0) { throw "javap failed ($code): $ownerDotted" }
        [System.IO.File]::WriteAllText($outputAbsolute, ($text -join "`n") + "`n", $utf8)
        $commands += [ordered]@{ executable = $javap; arguments = $arguments; exitCode = $code; output = $outputRelative }
        $class = [ordered]@{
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
        if ($spec.Verbose) {
            $verboseArguments = @('-classpath', $jar, '-p', '-c', '-s', '-v', $ownerDotted)
            $verboseRelative = 'evidence/' + $spec.Label + '.verbose.txt'
            $verboseAbsolute = Join-Path $owned $verboseRelative
            $verboseText = & $javap @verboseArguments 2>&1
            $verboseCode = $LASTEXITCODE
            if ($verboseCode -ne 0) { throw "Verbose javap failed ($verboseCode): $ownerDotted" }
            [System.IO.File]::WriteAllText($verboseAbsolute, ($verboseText -join "`n") + "`n", $utf8)
            $commands += [ordered]@{ executable = $javap; arguments = $verboseArguments; exitCode = $verboseCode; output = $verboseRelative }
            $class.verbosePath = $verboseRelative
            $class.verboseSha256 = (Get-FileHash -LiteralPath $verboseAbsolute -Algorithm SHA256).Hash.ToLowerInvariant()
        }
        $manifest.classes += $class
    }
} finally { $archive.Dispose() }
$baselinePaths = @(
    'decompiled/agent45-wave2/README.md',
    'fabric-mod/docs/deobfuscation/README.md',
    'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md',
    'fabric-mod/docs/deobfuscation/PROFILE-SETTINGS.md',
    'fabric-mod/docs/generated/native-module-traces.csv'
)
foreach ($path in $baselinePaths) {
    $manifest.baselines += [ordered]@{ path = $path; sha256 = (Get-FileHash -LiteralPath (Join-Path $Repository $path) -Algorithm SHA256).Hash.ToLowerInvariant() }
}
Write-Json (Join-Path $evidence 'input-manifest.json') $manifest
Write-Json (Join-Path $evidence 'javap-commands.json') $commands
$manifest.classes | ForEach-Object { [pscustomobject]@{ label = $_.label; classBytes = $_.originalClassBytes; sha256 = $_.originalClassSha256 } }
