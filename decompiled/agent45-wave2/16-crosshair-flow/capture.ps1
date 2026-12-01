$ErrorActionPreference = 'Stop'
$root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$jar = Join-Path $root 'lunar-original.jar'
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
$evidence = Join-Path $PSScriptRoot 'evidence'
[void][IO.Directory]::CreateDirectory($evidence)
$utf8 = [Text.UTF8Encoding]::new($false)
$module = 'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH'
$bridge = 'com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
$texture = "$bridge.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC"
$owners = [ordered]@{
    'texture-lifetime' = "$module.ICOIIRIRRICCHHCCHRIHCHIROCOOHO"
    'crosshair-child' = "$module.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    'dispatch' = 'com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH'
    'texture-manager' = "$texture.OICHIRCRICRRCCOCCIRIIOCOOHOHCR"
    'texture-factory' = "$bridge.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    'dynamic-texture' = "$texture.CRIHCRIRROOHHOHCCHOCIICHHIRRHR"
    'identifier' = "$bridge.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR"
    'bridge-accessor' = "$bridge.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
}
$commands = [Collections.Generic.List[string]]::new()
$version = (& "$jdk/bin/javap.exe" -version 2>&1 | Out-String).Trim()
$commands.Add('& "C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe" -version')
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
$records = @()
try {
    foreach ($label in $owners.Keys) {
        $owner = $owners[$label]
        $capturePath = Join-Path $evidence "$label.javap.txt"
        $commands.Add('& "' + $jdk + '/bin/javap.exe" -classpath "' + $jar + '" -p -s -c -v "' + $owner + '"')
        $capture = (& "$jdk/bin/javap.exe" -classpath $jar -p -s -c -v $owner 2>&1 | Out-String)
        if ($LASTEXITCODE -ne 0) { throw "javap failed for $owner : $capture" }
        [IO.File]::WriteAllText($capturePath, $capture, $utf8)
        $entryName = $owner.Replace('.', '/') + '.class'
        $entry = $zip.GetEntry($entryName)
        if ($null -eq $entry) { throw "Missing original class: $entryName" }
        $stream = $entry.Open()
        $sha = [Security.Cryptography.SHA256]::Create()
        try { $classHash = [Convert]::ToHexString($sha.ComputeHash($stream)).ToLowerInvariant() }
        finally { $stream.Dispose(); $sha.Dispose() }
        $sourceRelative = 'decompiled/render-complete/readable/' + $owner.Replace('.', '/') + '.java'
        $sourcePath = Join-Path $root $sourceRelative
        $records += [ordered]@{
            label = $label
            owner = $owner.Replace('.', '/')
            original_entry = $entryName
            original_class_bytes = $entry.Length
            original_class_sha256 = $classHash
            navigation_source = $sourceRelative
            navigation_source_sha256 = (Get-FileHash -LiteralPath $sourcePath -Algorithm SHA256).Hash.ToLowerInvariant()
            capture = "evidence/$label.javap.txt"
            capture_sha256 = (Get-FileHash -LiteralPath $capturePath -Algorithm SHA256).Hash.ToLowerInvariant()
        }
    }
} finally { $zip.Dispose() }
$manifest = [ordered]@{
    kind = 'STATIC_ORIGINAL_BYTECODE_CAPTURE'
    tool = "javap $version"
    options = @('-p', '-s', '-c', '-v')
    original_jar = 'lunar-original.jar'
    original_jar_bytes = (Get-Item -LiteralPath $jar).Length
    original_jar_sha256 = (Get-FileHash -LiteralPath $jar -Algorithm SHA256).Hash.ToLowerInvariant()
    target_executed = $false
    compilation_performed = $false
    records = $records
}
[IO.File]::WriteAllText((Join-Path $evidence 'input-manifest.json'), ($manifest | ConvertTo-Json -Depth 8), $utf8)
[IO.File]::WriteAllText((Join-Path $evidence 'commands.txt'), ($commands -join [Environment]::NewLine), $utf8)
[ordered]@{ captured_classes = $records.Count; javap = $version; jar_sha256 = $manifest.original_jar_sha256; output = $evidence } | ConvertTo-Json
