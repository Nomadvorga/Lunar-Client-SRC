param(
    [Parameter(Mandatory = $false)]
    [string]$Jar = "lunar-original.jar",

    [Parameter(Mandatory = $true)]
    [string]$CfrJar,

    [Parameter(Mandatory = $false)]
    [string]$Output = "decompiled\render-hud-world",

    [Parameter(Mandatory = $false)]
    [switch]$Full,

    [Parameter(Mandatory = $false)]
    [switch]$Readable,

    [Parameter(Mandatory = $false)]
    [switch]$Resilient,

    [Parameter(Mandatory = $false)]
    [switch]$CleanSummaries
)

$ErrorActionPreference = "Stop"

if (-not (Test-Path -LiteralPath $Jar -PathType Leaf)) {
    throw "JAR not found: $Jar"
}

if (-not (Test-Path -LiteralPath $CfrJar -PathType Leaf)) {
    throw "CFR JAR not found: $CfrJar"
}

if (-not (Test-Path -LiteralPath $Output)) {
    New-Item -ItemType Directory -Path $Output -Force | Out-Null
}

# The focused profile is useful for quick iteration. The full profile keeps
# every Lunar client/bridge class in scope, plus the readable Apollo and model
# namespaces that supply state or rendering code. No names are invented here.
$focusedFilters = @(
    '^com\.moonsworth\.lunar\.client\.OHICCRROROHOORIOHHOIHIHHIRCOHC(?:\..*)?$',
    '^com\.moonsworth\.lunar\.client\.ORHHHIOORROROCCHCIRHHCIHHHIHRC(?:\..*)?$',
    '^com\.moonsworth\.lunar\.client\.RRHICHRIRRRCORIIIOICHIOIROCCRO(?:\..*)?$',
    '^com\.moonsworth\.lunar\.client\.util\.(?:HRIIORRRCCIIHRRIOHOHHIHROCIOHI|OCOCOCCRHCHOHCCHOROCHRHOIIIIRR|HHIICHROIRHHCIRCIIOCOOHICCRIOC|OCCCRIOCCCOCOHHROCOICRIIHCICIC|HCROIIRROOIHHCRIHOIOCRHRCHRORH|CHROIIOOOOICOOOROICIRHHOOORHHR|RIHOOHIRHCIOROHICIIRRRHOICHOCC)(?:\..*)?$',
    '^com\.lunarclient\.apollo\.module\.(?:nametag|waypoint|entity|inventory|limb|hologram|glow|beam|border|vignette|title|notification|cooldown|stopwatch|tntcountdown|team)\..*$',
    '^com\.lunarclient\.apollo\.mods\.impl\..*$'
)

$fullFilters = @(
    '^com\.moonsworth\.lunar\..*$',
    '^com\.lunarclient\.apollo\..*$',
    '^com\.lunarclient\.adventure\..*$',
    '^com\.lunarclient\.common\..*$',
    '^com\.lunarclient\.items\.item\.skin\..*$',
    '^com\.lunarclient\.websocket\.(?:cosmetic|emote)\..*$',
    '^mchorse\.emoticons\..*$',
    '^software\.bernie\.geckolib3\..*$'
)

$filters = if ($Full) { $fullFilters } else { $focusedFilters }

function Convert-PathPrefixToFilter([string]$pathPrefix) {
    $fqcnPrefix = $pathPrefix.Replace('/', '.')
    $escaped = [regex]::Escape($fqcnPrefix)
    return '^' + $escaped + '(?:[.$].*)?$'
}

function Get-ChildPackagePrefixes([string[]]$entries, [string]$basePath, [int]$maxEntries = 2500) {
    $base = $basePath.TrimEnd('/')
    $matching = @($entries | Where-Object {
        $_.StartsWith($base + '/', [StringComparison]::Ordinal) -or $_ -eq ($base + '.class')
    })
    if ($matching.Count -eq 0) {
        return @()
    }

    if ($matching.Count -le $maxEntries) {
        return @($base)
    }

    $children = @{}
    foreach ($entry in $matching) {
        $remainder = if ($entry.StartsWith($base + '/', [StringComparison]::Ordinal)) {
            $entry.Substring($base.Length + 1)
        } else {
            ''
        }
        $parts = $remainder -split '/'
        if ($parts.Count -le 1 -or [string]::IsNullOrEmpty($parts[0])) {
            $child = $base
        } else {
            $child = $base + '/' + $parts[0]
        }
        if (-not $children.ContainsKey($child)) {
            $children[$child] = @()
        }
        $children[$child] += $entry
    }

    if ($children.Count -eq 1 -and $children.ContainsKey($base)) {
        return @($base)
    }

    $result = @()
    foreach ($child in ($children.Keys | Sort-Object)) {
        $childEntries = [string[]]$children[$child]
        if ($child -eq $base) {
            $result += $child
        } else {
            $result += Get-ChildPackagePrefixes $entries $child $maxEntries
        }
    }
    return $result
}

function Get-ResilientFilters([string]$archivePath) {
    $entries = @(& jar tf $archivePath | Where-Object { $_ -like '*.class' })
    $roots = @(
        'com/moonsworth/lunar/client',
        'com/moonsworth/lunar/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
        'com/moonsworth/lunar/ICOIIRIRRICCHHCCHRIHCHIROCOOHO',
        'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
        'com/moonsworth/lunar/OOOIOHCCCRHHIIRHHIORRIOIRORICO',
        'com/moonsworth/lunar/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
        'com/lunarclient/apollo',
        'com/lunarclient/adventure',
        'com/lunarclient/common',
        'com/lunarclient/items/item/skin',
        'com/lunarclient/websocket/cosmetic',
        'com/lunarclient/websocket/emote',
        'mchorse/emoticons',
        'software/bernie/geckolib3'
    )

    $prefixes = @()
    foreach ($root in $roots) {
        $prefixes += Get-ChildPackagePrefixes $entries $root 2500
    }

    return @($prefixes | Sort-Object -Unique | ForEach-Object {
        Convert-PathPrefixToFilter $_
    })
}

if ($Full) {
    Write-Host "Decompiling complete Lunar render/HUD dependency scope from $Jar"
} else {
    Write-Host "Decompiling focused render/HUD scope from $Jar"
}
Write-Host "Output: $Output"

$rename = if ($Readable) { "true" } else { "false" }
$antiObf = if ($Readable) { "true" } else { "false" }

$passFilters = if ($Full -and $Resilient) {
    Get-ResilientFilters $Jar
} else {
    @('(?:' + ($filters -join '|') + ')')
}

$summaryDirectory = Join-Path $Output ".cfr-summaries"
if ($CleanSummaries -and (Test-Path -LiteralPath $summaryDirectory)) {
    [IO.Directory]::Delete((Resolve-Path -LiteralPath $summaryDirectory).Path, $true)
}
if (-not (Test-Path -LiteralPath $summaryDirectory)) {
    New-Item -ItemType Directory -Path $summaryDirectory -Force | Out-Null
}

$failedPasses = @()
$passNumber = 0
foreach ($jarFilter in $passFilters) {
    $passNumber++
    $passLabel = ('{0:D4}' -f $passNumber)
    Write-Host "CFR pass $passLabel/$($passFilters.Count)"

    & java -Xmx2G -jar $CfrJar $Jar `
        --outputdir $Output `
        --jarfilter $jarFilter `
        --comments true `
        --rename $rename `
        --antiobf $antiObf `
        --removeboilerplate false `
        --removedeadmethods false `
        --relinkconst false `
        --silent true `
        --clobber true

    $exitCode = $LASTEXITCODE
    $summary = Join-Path $Output "summary.txt"
    if (Test-Path -LiteralPath $summary) {
        Copy-Item -LiteralPath $summary -Destination (Join-Path $summaryDirectory "$passLabel.txt") -Force
    }
    if ($exitCode -ne 0) {
        $failedPasses += $jarFilter
        [IO.File]::WriteAllText((Join-Path $summaryDirectory "$passLabel.failed.txt"), "CFR exit code: $exitCode`r`nFilter: $jarFilter`r`n")
        Write-Warning "CFR pass $passLabel failed; source/bytecode fallback will be recorded separately."
    }
}

$javaCount = (Get-ChildItem -LiteralPath $Output -Filter '*.java' -Recurse).Count
Write-Host "Decompilation completed. Java files: $javaCount"
Write-Host "Passes: $($passFilters.Count); failed passes: $($failedPasses.Count)"
