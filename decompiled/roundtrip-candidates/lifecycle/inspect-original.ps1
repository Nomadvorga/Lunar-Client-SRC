$ErrorActionPreference = 'Stop'
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '..\..\..'))
Set-Location -LiteralPath $workspace
$output = Join-Path $workspace 'fabric-mod\build\deobfuscation\roundtrip-agent-lifecycle'
New-Item -ItemType Directory -Path $output -Force | Out-Null
Add-Type -AssemblyName System.IO.Compression.FileSystem
$jar = [IO.Compression.ZipFile]::OpenRead((Join-Path $workspace 'lunar-original.jar'))
try {
    $owners = @(
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR',
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC',
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    )
    $summary = foreach ($owner in $owners) {
        $entry = $jar.GetEntry($owner + '.class')
        if ($null -eq $entry) { throw "Original entry missing: $owner" }
        $target = Join-Path $output ('original-classes/' + $owner + '.class')
        New-Item -ItemType Directory -Path (Split-Path -Parent $target) -Force | Out-Null
        [IO.Compression.ZipFileExtensions]::ExtractToFile($entry, $target, $true)
        $bytes = [IO.File]::ReadAllBytes($target)
        [pscustomobject]@{
            entry = $entry.FullName
            majorVersion = ([int]$bytes[6] * 256 + [int]$bytes[7])
            sha256 = (Get-FileHash -LiteralPath $target -Algorithm SHA256).Hash.ToLowerInvariant()
        }
    }
    $dependencies = @('com/google/gson/JsonElement.class', 'com/google/common/cache/Cache.class', 'lombok/Generated.class', 'org/jetbrains/annotations/Nullable.class', 'it/unimi/dsi/fastutil/Pair.class') | ForEach-Object {
        [pscustomobject]@{ entry = $_; presentInOriginal = ($null -ne $jar.GetEntry($_)) }
    }
    $collisionPairs = @(
        @{
            prefixClass = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class'
            packageMember = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC.class'
        },
        @{
            prefixClass = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class'
            packageMember = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class'
        }
    ) | ForEach-Object {
        [ordered]@{
            prefixClassEntry = $_.prefixClass
            prefixClassExists = ($null -ne $jar.GetEntry($_.prefixClass))
            packageMemberEntry = $_.packageMember
            packageMemberExists = ($null -ne $jar.GetEntry($_.packageMember))
        }
    }
    [pscustomobject]@{ classes = @($summary); dependencyClasses = @($dependencies); namespaceCollisions = @($collisionPairs) } |
        ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $output 'original-inventory.json') -Encoding utf8
    $summary | Format-Table -AutoSize
    $dependencies | Format-Table -AutoSize
} finally {
    $jar.Dispose()
}
