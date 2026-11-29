param(
    [Parameter(Mandatory = $false)]
    [string]$Jar = "lunar-original.jar",

    [Parameter(Mandatory = $false)]
    [string]$Root = "decompiled\render-complete",

    [Parameter(Mandatory = $false)]
    [string]$Assets = "decompiled\render-assets"
)

$ErrorActionPreference = "Stop"

if (-not (Test-Path -LiteralPath $Jar -PathType Leaf)) {
    throw "JAR not found: $Jar"
}

$raw = Join-Path $Root "raw"
$readable = Join-Path $Root "readable"
$summaryDirectory = Join-Path $raw ".cfr-summaries"
$bytecode = Join-Path $Root "bytecode"

foreach ($path in @($raw, $readable, $summaryDirectory, $Assets)) {
    if (-not (Test-Path -LiteralPath $path)) {
        throw "Required output path not found: $path"
    }
}

$scopeRoots = @(
    'com/moonsworth/lunar/client/',
    'com/moonsworth/lunar/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/',
    'com/moonsworth/lunar/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/',
    'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/',
    'com/moonsworth/lunar/OOOIOHCCCRHHIIRHHIORRIOIRORICO/',
    'com/moonsworth/lunar/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/',
    'com/lunarclient/apollo/',
    'com/lunarclient/adventure/',
    'com/lunarclient/common/',
    'com/lunarclient/items/item/skin/',
    'com/lunarclient/websocket/cosmetic/',
    'com/lunarclient/websocket/emote/',
    'mchorse/emoticons/',
    'software/bernie/geckolib3/'
)

$classEntries = @(& jar tf $Jar | Where-Object { $_ -like '*.class' })
$selected = @($classEntries | Where-Object {
    $entry = $_
    $scopeRoots | Where-Object { $entry.StartsWith($_, [StringComparison]::Ordinal) }
})
$topLevel = @($selected | Where-Object { $_ -notmatch '\$[^/]+\.class$' })
$rawJava = @(Get-ChildItem -LiteralPath $raw -Filter '*.java' -Recurse -File)
$readableJava = @(Get-ChildItem -LiteralPath $readable -Filter '*.java' -Recurse -File)
$summaryFiles = @(Get-ChildItem -LiteralPath $summaryDirectory -Filter '*.txt' -File)
$failedPasses = @($summaryFiles | Where-Object { $_.Name -like '*.failed.txt' })
$warnings = @($summaryFiles | ForEach-Object { Get-Content -LiteralPath $_.FullName } | Where-Object {
    $_ -match 'Unable to fully structure|Could not resolve type clashes|Cannot process'
})
$bytecodeFiles = @(Get-ChildItem -LiteralPath $bytecode -Filter '*.javap.txt' -Recurse -File)
$assetFiles = @(Get-ChildItem -LiteralPath $Assets -File -Recurse)
$expectedResources = @(
    'assets/lunar/shaders/font.fsh',
    'assets/minecraft/shaders/post/menu_blur.json',
    'assets/minecraft/shaders/program/lunar_motionblur.fsh',
    'assets/profiles/UHC/performance.json',
    'bridge/bridgeConfig.json',
    'lunarBuildData.txt'
)
$missingResources = @($expectedResources | Where-Object {
    -not (Test-Path -LiteralPath (Join-Path $Assets $_.Replace('/', [IO.Path]::DirectorySeparatorChar)))
})

$report = [ordered]@{
    jar = (Resolve-Path -LiteralPath $Jar).Path
    rawJavaFiles = $rawJava.Count
    readableJavaFiles = $readableJava.Count
    selectedTopLevelClasses = $topLevel.Count
    selectedClassEntriesIncludingInnerClasses = $selected.Count
    rawMatchesTopLevelClassCount = ($rawJava.Count -eq $topLevel.Count)
    readableMatchesTopLevelClassCount = ($readableJava.Count -eq $topLevel.Count)
    cfrPassSummaries = $summaryFiles.Count
    failedCfrPasses = $failedPasses.Count
    cfrRecoveryWarningLines = $warnings.Count
    bytecodeFallbackFiles = $bytecodeFiles.Count
    extractedResourceFiles = $assetFiles.Count
    missingExpectedResources = $missingResources
    buildMetadata = (Get-Content -LiteralPath (Join-Path $Assets 'lunarBuildData.txt') | Where-Object { $_ -like 'lunarVersion=*' })
}

$reportPath = Join-Path $Root 'verification.json'
[IO.File]::WriteAllText($reportPath, ($report | ConvertTo-Json -Depth 5))
$report | ConvertTo-Json -Depth 5
