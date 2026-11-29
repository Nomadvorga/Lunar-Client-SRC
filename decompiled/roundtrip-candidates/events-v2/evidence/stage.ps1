$ErrorActionPreference = 'Stop'
$workspace = (Resolve-Path '.').Path
$own = 'decompiled/roundtrip-candidates/events-v2'
$proof = 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v2'
$eventPackage = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
$triggerPackage = 'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH'
$base = "$eventPackage/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java"
$cancel = "$eventPackage/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java"
$debug = "$eventPackage/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java"
$listener = "$eventPackage/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java"
$bus = "$eventPackage/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java"
$marker = "$triggerPackage/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java"
$annotation = "$triggerPackage/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java"
$copies = @(
    @{ from="decompiled/roundtrip-candidates/events/sources/$base"; to="$own/sources/$base" },
    @{ from="decompiled/roundtrip-candidates/events/sources/$cancel"; to="$own/sources/$cancel" },
    @{ from="decompiled/roundtrip-candidates/events/sources/$debug"; to="$own/sources/$debug" },
    @{ from="decompiled/roundtrip-candidates/events/blocked/$marker"; to="$own/sources/$marker" },
    @{ from="decompiled/roundtrip-candidates/events/blocked/$annotation"; to="$own/sources/$annotation" },
    @{ from="decompiled/roundtrip-candidates/events/blocked/$listener"; to="$own/blocked/$listener" },
    @{ from="decompiled/roundtrip-candidates/events/blocked/$bus"; to="$own/blocked/$bus" }
)
foreach ($copy in $copies) {
    if (Test-Path $copy.to) { throw "Refusing to overwrite staged file: $($copy.to)" }
    New-Item -ItemType Directory -Force -Path (Split-Path $copy.to) | Out-Null
    Copy-Item -LiteralPath $copy.from -Destination $copy.to
}
$protected = @(
    'fabric-mod/docs/deobfuscation/roundtrip/events.md',
    'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
    'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',
    'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
    'fabric-mod/tools/deobfuscation/roundtrip-batches/events.json',
    'lunar-original.jar'
) + @(Get-ChildItem 'decompiled/roundtrip-candidates/events' -File -Recurse | ForEach-Object { [IO.Path]::GetRelativePath($workspace, $_.FullName).Replace('\','/') })
$protected | ForEach-Object {
    [ordered]@{ path=$_; sha256=(Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant() }
} | ConvertTo-Json -Depth 8 | Set-Content "$own/evidence/protected-inputs-before.json" -Encoding utf8NoBOM
Add-Type -AssemblyName System.IO.Compression.FileSystem
$jar = [IO.Compression.ZipFile]::OpenRead((Join-Path $workspace 'lunar-original.jar'))
try {
    $entries = @($copies | ForEach-Object { ($_.from -split '/(?:sources|blocked)/',2)[1] -replace '\.java$','.class' })
    $entries += "$triggerPackage/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class"
    $entries += "$triggerPackage/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class"
    $entries += "$eventPackage/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class"
    $entries += "$eventPackage/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class"
    $originals = foreach ($entryName in ($entries | Sort-Object -Unique)) {
        $entry = $jar.GetEntry($entryName)
        if ($null -eq $entry) { throw "Original class absent: $entryName" }
        $destination = Join-Path "$proof/originals" $entryName
        New-Item -ItemType Directory -Force -Path (Split-Path $destination) | Out-Null
        [IO.Compression.ZipFileExtensions]::ExtractToFile($entry, $destination, $false)
        [ordered]@{ entry=$entryName; size=$entry.Length; sha256=(Get-FileHash $destination -Algorithm SHA256).Hash.ToLowerInvariant() }
    }
    [ordered]@{ class_entry_count=@($jar.Entries | Where-Object FullName -Like '*.class').Count; classes=@($originals) } | ConvertTo-Json -Depth 8 | Set-Content "$own/evidence/original-index.json" -Encoding utf8NoBOM
} finally { $jar.Dispose() }
$classpath = @('lunar-original.jar','decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar','fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar')
function Write-Batch($path, $id, $sourceRoot, $sources, $hidden) {
    $value = [ordered]@{ schema='original-roundtrip-batch-v1'; id=$id; release=17; sourceRoot=$sourceRoot; sources=@($sources); classpath=$classpath }
    if ($hidden.Count -gt 0) { $value.hiddenClasspathClasses = @($hidden) }
    New-Item -ItemType Directory -Force -Path (Split-Path $path) | Out-Null
    $value | ConvertTo-Json -Depth 8 | Set-Content $path -Encoding utf8NoBOM
}
$triggerBinary = $triggerPackage.Replace('/','.')
Write-Batch 'fabric-mod/tools/deobfuscation/roundtrip-batches/events-v2.json' 'events-v2' "$own/sources" @($base,$cancel,$annotation) @("$triggerBinary.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC")
Write-Batch "$own/manifests/dynamic-marker.json" 'events-v2-dynamic-marker' "$own/sources" @($marker) @("$triggerBinary.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC")
Write-Batch "$own/manifests/debugging-event-bus.json" 'events-v2-debugging-event-bus' "$own/sources" @($base,$cancel,$debug) @()
Write-Batch "$own/manifests/raw-listener.json" 'events-v2-raw-listener' "$own/blocked" @($listener) @()
Write-Batch "$own/manifests/raw-event-bus.json" 'events-v2-raw-event-bus' "$own/blocked" @($bus) @()
Write-Output 'Staged seven source candidates, five explicit manifests and original evidence.'
