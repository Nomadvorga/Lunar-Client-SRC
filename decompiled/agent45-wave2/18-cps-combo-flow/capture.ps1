param([string[]]$Only = @())
$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$out = Join-Path $PSScriptRoot 'evidence'
$jar = Join-Path $repo 'lunar-original.jar'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$utf8 = [Text.UTF8Encoding]::new($false)
[IO.Directory]::CreateDirectory($out) | Out-Null
[IO.Directory]::CreateDirectory((Join-Path $out 'javap')) | Out-Null
[IO.Directory]::CreateDirectory((Join-Path $out 'source')) | Out-Null
$p = 'com/moonsworth/lunar/client'
$resource = "$p/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
$module = "$p/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCIOCRRHIIRIROIHICIROOIIHCHIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
$eventRoot = "$p/OOOIOHCCCRHHIIRHHIORRIOIRORICO"
$classes = [ordered]@{
    resource = $resource
    module = $module
    hud = ($module + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')
    input_event = "$eventRoot/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
    cleanup_event = "$eventRoot/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC"
    input_state = "$eventRoot/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
    dynamic_base = "$p/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
    handler_store = "$p/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
    handler_record = ($p + '/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')
    event_bus = "$eventRoot/CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
    cancel_base = "$eventRoot/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
}
[IO.File]::WriteAllText((Join-Path $out 'identities.json'), ($classes | ConvertTo-Json), $utf8)
$commands = [Collections.Generic.List[string]]::new()
$oldManifestPath = Join-Path $out 'capture-manifest.json'
$oldCommandsPath = Join-Path $out 'capture-commands.txt'
if ($Only.Count -gt 0 -and [IO.File]::Exists($oldCommandsPath)) {
    $commands.AddRange([IO.File]::ReadAllLines($oldCommandsPath))
}
$commands.Add("Get-FileHash -Algorithm SHA256 '$jar'")
$commands.Add("& '$javap' -version")
$version = (& $javap -version 2>&1 | Out-String).Trim()
if ($LASTEXITCODE -ne 0) { throw 'javap version failed' }
$records = [Collections.Generic.List[object]]::new()
if ($Only.Count -gt 0 -and [IO.File]::Exists($oldManifestPath)) {
    $oldManifest = Get-Content -Raw $oldManifestPath | ConvertFrom-Json
    foreach ($record in $oldManifest.classes) { if ($record.id -notin $Only) { $records.Add($record) } }
}
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($id in $classes.Keys) {
        if ($Only.Count -gt 0 -and $id -notin $Only) { continue }
        $owner = $classes[$id]
        $entryName = "$owner.class"
        $entry = $zip.GetEntry($entryName)
        if ($null -eq $entry) { throw "Original class not found: $entryName" }
        $stream = $entry.Open()
        $sha = [Security.Cryptography.SHA256]::Create()
        try { $digest = [Convert]::ToHexString($sha.ComputeHash($stream)).ToLowerInvariant() }
        finally { $stream.Dispose(); $sha.Dispose() }
        $destination = Join-Path $out "javap/$id.txt"
        $dotName = $owner.Replace('/', '.')
        $commands.Add("& '$javap' -p -c -s -v -classpath '$jar' '$dotName'")
        $lines = @(& $javap -p -c -s -v -classpath $jar $dotName 2>&1)
        if ($LASTEXITCODE -ne 0) { throw "javap failed for $id : $($lines -join [Environment]::NewLine)" }
        [IO.File]::WriteAllLines($destination, [string[]]$lines, $utf8)
        $sourceOwner = if ($id -eq 'hud') { $module } elseif ($id -eq 'handler_record') { $classes.handler_store } else { $owner }
        $source = Join-Path $repo "decompiled/render-complete/readable/$sourceOwner.java"
        if (-not [IO.File]::Exists($source)) { throw "Source not found: $source" }
        $sourceLines = [IO.File]::ReadAllLines($source)
        $numbered = for ($i = 0; $i -lt $sourceLines.Length; $i++) { '{0}: {1}' -f ($i + 1), $sourceLines[$i] }
        [IO.File]::WriteAllLines((Join-Path $out "source/$id.txt"), @("SOURCE: decompiled/render-complete/readable/$sourceOwner.java") + [string[]]$numbered, $utf8)
        $records.Add([ordered]@{
            id = $id; owner = $owner; jarEntry = $entryName; classBytes = $entry.Length
            classSha256 = $digest
            javapPath = "evidence/javap/$id.txt"
            javapSha256 = (Get-FileHash -Algorithm SHA256 $destination).Hash.ToLowerInvariant()
            sourcePath = "decompiled/render-complete/readable/$sourceOwner.java"
            sourceSha256 = (Get-FileHash -Algorithm SHA256 $source).Hash.ToLowerInvariant()
            sourceLines = $sourceLines.Length
        })
    }
} finally { $zip.Dispose() }
$manifest = [ordered]@{
    originalJar = 'lunar-original.jar'
    originalJarSha256 = (Get-FileHash -Algorithm SHA256 $jar).Hash.ToLowerInvariant()
    javapVersion = $version
    targetExecution = $false
    classes = $records.ToArray()
}
[IO.File]::WriteAllText((Join-Path $out 'capture-manifest.json'), ($manifest | ConvertTo-Json -Depth 8), $utf8)
[IO.File]::WriteAllLines((Join-Path $out 'capture-commands.txt'), $commands.ToArray(), $utf8)
[ordered]@{ originalJarSha256 = $manifest.originalJarSha256; javapVersion = $manifest.javapVersion; classCount = $manifest.classes.Count } | ConvertTo-Json
