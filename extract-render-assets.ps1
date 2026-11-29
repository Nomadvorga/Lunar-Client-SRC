param(
    [Parameter(Mandatory = $false)]
    [string]$Jar = "lunar-original.jar",

    [Parameter(Mandatory = $false)]
    [string]$Output = "decompiled\render-assets"
)

$ErrorActionPreference = "Stop"

if (-not (Test-Path -LiteralPath $Jar -PathType Leaf)) {
    throw "JAR not found: $Jar"
}

if (-not (Test-Path -LiteralPath $Output)) {
    New-Item -ItemType Directory -Path $Output -Force | Out-Null
}

$prefixes = @(
    "assets/",
    "bridge/bridgeConfig.json",
    "lunarBuildData.txt"
)

Add-Type -AssemblyName System.IO.Compression.FileSystem
$jarPath = (Resolve-Path -LiteralPath $Jar).Path
$outputRoot = (Resolve-Path -LiteralPath $Output).Path.TrimEnd([IO.Path]::DirectorySeparatorChar) + [IO.Path]::DirectorySeparatorChar
$archive = [IO.Compression.ZipFile]::OpenRead($jarPath)
$extracted = 0

try {
    foreach ($entry in $archive.Entries) {
        $name = $entry.FullName.Replace('\', '/')
        $selected = $false
        foreach ($prefix in $prefixes) {
            if ($name -eq $prefix -or $name.StartsWith($prefix, [StringComparison]::Ordinal)) {
                $selected = $true
                break
            }
        }
        if (-not $selected -or [string]::IsNullOrEmpty($entry.Name)) {
            continue
        }

        $target = [IO.Path]::GetFullPath((Join-Path $Output $name.Replace('/', [IO.Path]::DirectorySeparatorChar)))
        if (-not $target.StartsWith($outputRoot, [StringComparison]::OrdinalIgnoreCase)) {
            throw "Unsafe archive path: $name"
        }

        $parent = Split-Path -Parent $target
        if (-not (Test-Path -LiteralPath $parent)) {
            New-Item -ItemType Directory -Path $parent -Force | Out-Null
        }

        $input = $entry.Open()
        $outputStream = [IO.File]::Open($target, [IO.FileMode]::Create, [IO.FileAccess]::Write, [IO.FileShare]::None)
        try {
            $input.CopyTo($outputStream)
        }
        finally {
            $outputStream.Dispose()
            $input.Dispose()
        }
        $extracted++
    }
}
finally {
    $archive.Dispose()
}

Write-Host "Extracted render resources: $extracted"
