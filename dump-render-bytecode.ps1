param(
    [Parameter(Mandatory = $false)]
    [string]$Jar = "lunar-original.jar",

    [Parameter(Mandatory = $false)]
    [string]$Summary = "decompiled\render-complete\raw\.cfr-summaries",

    [Parameter(Mandatory = $false)]
    [string]$Output = "decompiled\render-complete\bytecode"
)

$ErrorActionPreference = "Stop"

if (-not (Test-Path -LiteralPath $Jar -PathType Leaf)) {
    throw "JAR not found: $Jar"
}

if (-not (Test-Path -LiteralPath $Summary)) {
    throw "CFR summary path not found: $Summary"
}

if (-not (Test-Path -LiteralPath $Output)) {
    New-Item -ItemType Directory -Path $Output -Force | Out-Null
}

$summaryFiles = if ((Get-Item -LiteralPath $Summary).PSIsContainer) {
    Get-ChildItem -LiteralPath $Summary -Filter '*.txt' -File
} else {
    @((Get-Item -LiteralPath $Summary))
}

$classes = @(
    $summaryFiles |
        ForEach-Object { Get-Content -LiteralPath $_.FullName } |
        Where-Object { $_ -match '^[A-Za-z_$][A-Za-z0-9_$]*(?:\.[A-Za-z_$][A-Za-z0-9_$]*)+$' } |
        Select-Object -Unique
)

if ($classes.Count -eq 0) {
    Write-Host "No CFR recovery warnings were listed in $Summary"
    exit 0
}

$count = 0
foreach ($className in $classes) {
    $relative = $className.Replace('.', [IO.Path]::DirectorySeparatorChar) + ".javap.txt"
    $target = Join-Path $Output $relative
    $parent = Split-Path -Parent $target
    if (-not (Test-Path -LiteralPath $parent)) {
        New-Item -ItemType Directory -Path $parent -Force | Out-Null
    }

    $text = & javap -classpath $Jar -c -p -v $className 2>&1 | Out-String
    [IO.File]::WriteAllText($target, $text)
    $count++
}

Write-Host "Saved bytecode fallback for $count class(es)"
