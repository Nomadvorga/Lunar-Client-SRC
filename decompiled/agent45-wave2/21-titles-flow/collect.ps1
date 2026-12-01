$ErrorActionPreference = 'Stop'
$root = 'D:/projects/Lunar-client-crack'
$out = Join-Path $root 'decompiled/agent45-wave2/21-titles-flow'
$evidence = Join-Path $out 'evidence'
New-Item -ItemType Directory -Path $evidence -Force | Out-Null
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
$javap = Join-Path $jdk 'bin/javap.exe'
$jar = Join-Path $root 'lunar-original.jar'
$modulePrefix = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$eventPrefix = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$bridgePrefix = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$owners = [ordered]@{
    'titles-module' = "$modulePrefix/HIICRROROOHOHROORCHHCIIRRCIORC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
    'titles-hud' = "$modulePrefix/HIICRROROOHOHROORCHHCIIRRCIORC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    'titles-renderer' = "$modulePrefix/HIICRROROOHOHROORCHHCIIRRCIORC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
    'gui-bridge' = "$bridgePrefix/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/RHRIIIOICIOOICOHOIHHIIRORHORIR"
    'apollo-title-adapter' = 'com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRHHIHCRCCIORIOOIIHROOIIRHIOHH'
    'title-notification-event' = "$eventPrefix/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/CCIHRCIHIIRIRCCRORROORHRRRICCC"
    'server-switch-event' = "$eventPrefix/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR"
    'auto-text-actions' = "$modulePrefix/HRRIRIIHRHHHCHCRIHCRROCOOCOICI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
    'title-module-options' = 'com/lunarclient/apollo/module/title/TitleModule'
    'adventure-ticks' = 'net/kyori/adventure/util/Ticks'
}
$version = & $javap -version 2>&1
if ($LASTEXITCODE -ne 0) { throw 'javap -version failed' }
$commands = [System.Collections.Generic.List[object]]::new()
$commands.Add([ordered]@{ executable = $javap; arguments = @('-version'); exitCode = $LASTEXITCODE; stdout = @($version) })
$inputs = [System.Collections.Generic.List[object]]::new()
$inputs.Add([ordered]@{ path = 'lunar-original.jar'; size = (Get-Item -LiteralPath $jar).Length; sha256 = (Get-FileHash -LiteralPath $jar -Algorithm SHA256).Hash.ToLowerInvariant() })
$archive = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($pair in $owners.GetEnumerator()) {
        $entryPath = $pair.Value + '.class'
        $entry = $archive.GetEntry($entryPath)
        if ($null -eq $entry) { throw "Missing original class: $entryPath" }
        $stream = $entry.Open()
        try {
            $hash = [System.Security.Cryptography.SHA256]::HashData($stream)
            $entryHash = [Convert]::ToHexString($hash).ToLowerInvariant()
        } finally { $stream.Dispose() }
        $inputs.Add([ordered]@{ jarEntry = $entryPath; size = $entry.Length; sha256 = $entryHash })
        $outputPath = Join-Path $evidence ($pair.Key + '.javap.txt')
        $arguments = @('-classpath', $jar, '-p', '-c', '-s', '-v', $pair.Value.Replace('/', '.'))
        $disassembly = & $javap @arguments 2>&1
        $exitCode = $LASTEXITCODE
        $disassembly | Set-Content -LiteralPath $outputPath -Encoding utf8
        $commands.Add([ordered]@{ executable = $javap; arguments = $arguments; exitCode = $exitCode; output = ('evidence/' + $pair.Key + '.javap.txt') })
        if ($exitCode -ne 0) { throw "javap failed: $($pair.Key)" }
        $sourceOwner = $pair.Value.Split('$')[0]
        $source = 'decompiled/render-complete/readable/' + $sourceOwner + '.java'
        $sourcePath = Join-Path $root $source
        if ((Test-Path -LiteralPath $sourcePath) -and -not ($inputs.path -contains $source)) {
            $inputs.Add([ordered]@{ path = $source; size = (Get-Item -LiteralPath $sourcePath).Length; sha256 = (Get-FileHash -LiteralPath $sourcePath -Algorithm SHA256).Hash.ToLowerInvariant() })
        }
    }
    $declarations = [System.Collections.Generic.List[object]]::new()
    foreach ($entry in $archive.Entries) {
        if (-not $entry.FullName.EndsWith('.class')) { continue }
        $stream = $entry.Open()
        $memory = [System.IO.MemoryStream]::new()
        try { $stream.CopyTo($memory); $bytes = $memory.ToArray() } finally { $stream.Dispose(); $memory.Dispose() }
        # Latin-1 is a byte-preserving search of class payloads; candidates only,
        # not a classfile declaration parser or a proof of method invocation.
        $text = [System.Text.Encoding]::Latin1.GetString($bytes)
        $hits = @('bridge$displayTitle', 'bridge$clearTitle', 'bridge$getTitle', 'bridge$titlesTimer', 'bridge$interpolateTitle') | Where-Object { $text.Contains($_) }
        if ($hits.Count -gt 0) { $declarations.Add([ordered]@{ entry = $entry.FullName; byteStringCandidates = @($hits) }) }
    }
    $declarations | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'bridge-class-candidates.json') -Encoding utf8
} finally { $archive.Dispose() }
$docs = @('decompiled/agent45-wave2/README.md', 'fabric-mod/docs/deobfuscation/README.md', 'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md', 'fabric-mod/docs/MODULE-DEOBFUSCATION.md', 'fabric-mod/docs/generated/native-module-traces.csv')
foreach ($path in $docs) {
    $fullPath = Join-Path $root $path
    $inputs.Add([ordered]@{ path = $path; size = (Get-Item -LiteralPath $fullPath).Length; sha256 = (Get-FileHash -LiteralPath $fullPath -Algorithm SHA256).Hash.ToLowerInvariant() })
}
$inputs | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'inputs.json') -Encoding utf8
$commands | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'commands.json') -Encoding utf8
return [ordered]@{ selectedClasses = $owners.Count; originalJarSha256 = $inputs[0].sha256; javapVersion = @($version); candidateClasses = $declarations.Count; successfulJavapCommands = @($commands | Where-Object { $_.exitCode -eq 0 }).Count }
