param(
    [string]$Repository = 'D:/projects/Lunar-client-crack',
    [string]$Jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
)
$ErrorActionPreference = 'Stop'
$owned = [IO.Path]::GetFullPath($PSScriptRoot)
$evidence = Join-Path $owned 'evidence'
[IO.Directory]::CreateDirectory($evidence) | Out-Null
$jar = Join-Path $Repository 'lunar-original.jar'
$javap = Join-Path $Jdk 'bin/javap.exe'
$encoding = [Text.UTF8Encoding]::new($false)
function Write-Utf8([string]$Path, [string]$Text) {
    [IO.File]::WriteAllText($Path, $Text, $encoding)
}
function Hash-Bytes([byte[]]$Bytes) {
    $sha = [Security.Cryptography.SHA256]::Create()
    try { return [Convert]::ToHexString($sha.ComputeHash($Bytes)).ToLowerInvariant() }
    finally { $sha.Dispose() }
}
$owners = [ordered]@{
    'motion-module' = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HIHIOORROORIICRIHCRIIHRRHIRHOR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    'motion-type' = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HIHIOORROORIICRIHCRIIHRRHIRHOR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    'enabled-dispatch' = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OHICCRROROHOORIOHHOIHIHHIRCOHC'
    'renderer-bridge' = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
    'identifier-bridge' = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR'
    'particle-definition' = 'com/moonsworth/lunar/client/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
    'world-reference' = 'com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC'
}
$classFacts = @()
$commands = @()
$versionOutput = @(& $javap -version 2>&1)
if ($LASTEXITCODE -ne 0) { throw 'javap -version failed' }
Write-Utf8 (Join-Path $evidence 'javap-version.txt') (($versionOutput -join "`n") + "`n")
Add-Type -AssemblyName System.IO.Compression.FileSystem
$archive = [IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($item in $owners.GetEnumerator()) {
        $entry = $archive.GetEntry($item.Value + '.class')
        if ($null -eq $entry) { throw "Missing original class: $($item.Value)" }
        $stream = $entry.Open()
        $memory = [IO.MemoryStream]::new()
        try { $stream.CopyTo($memory); $bytes = $memory.ToArray() }
        finally { $stream.Dispose(); $memory.Dispose() }
        $classFacts += [ordered]@{ role = $item.Key; owner = $item.Value; entry = $entry.FullName; size = $entry.Length; sha256 = (Hash-Bytes $bytes) }
        $className = $item.Value.Replace('/', '.')
        $output = @(& $javap -classpath $jar -c -p -s -v $className 2>&1)
        $exitCode = $LASTEXITCODE
        Write-Utf8 (Join-Path $evidence ($item.Key + '.javap.txt')) (($output -join "`n") + "`n")
        $commands += [ordered]@{ executable = $javap; arguments = @('-classpath', $jar, '-c', '-p', '-s', '-v', $className); exitCode = $exitCode; output = ('evidence/' + $item.Key + '.javap.txt') }
        if ($exitCode -ne 0) { throw "javap failed for $className" }
    }
    $resourceMatches = @($archive.Entries | Where-Object { $_.FullName -match '(?i)motionblur|default_particles' } | ForEach-Object {
        [ordered]@{ entry = $_.FullName; size = $_.Length }
    })
    $exactPaths = @(
        'assets/lunar/particles/textures/default_particles.webp',
        'assets/minecraft/shaders/post/lunar_motionblur.json',
        'assets/minecraft/shaders/post/lunar_motionblur_core.json',
        'assets/minecraft/lunar_motionblur_core',
        'assets/minecraft/post_effect/lunar_motionblur_core.json',
        'assets/minecraft/post_effect/lunar_motionblur_core_v1_12_5.json'
    )
    $exactChecks = @($exactPaths | ForEach-Object {
        $entry = $archive.GetEntry($_)
        [ordered]@{ entry = $_; present = ($null -ne $entry) }
    })
    $copiedResources = @()
    foreach ($match in $resourceMatches) {
        if ($match.entry -notmatch '^assets/minecraft/.+\.(json|fsh)$') { continue }
        $entry = $archive.GetEntry($match.entry)
        $stream = $entry.Open()
        $memory = [IO.MemoryStream]::new()
        try { $stream.CopyTo($memory); $bytes = $memory.ToArray() }
        finally { $stream.Dispose(); $memory.Dispose() }
        $relativeOutput = 'evidence/resources/' + $entry.FullName
        $destination = Join-Path $owned $relativeOutput
        [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($destination)) | Out-Null
        [IO.File]::WriteAllBytes($destination, $bytes)
        $copiedResources += [ordered]@{ entry = $entry.FullName; size = $bytes.Length; sha256 = (Hash-Bytes $bytes); output = $relativeOutput }
    }
    $resourceFacts = [ordered]@{
        entryCount = $archive.Entries.Count
        searchPattern = '(?i)motionblur|default_particles'
        matchingEntryCount = $resourceMatches.Count
        matchingEntries = $resourceMatches
        exactChecks = $exactChecks
        copiedTextResources = $copiedResources
        caveat = 'Archive-entry inventory only. Does not resolve external resource packs, generated resources, selected bridge implementation, or runtime load success.'
    }
    Write-Utf8 (Join-Path $evidence 'archive-resources.json') (($resourceFacts | ConvertTo-Json -Depth 8) + "`n")
}
finally { $archive.Dispose() }
$sourceSelections = @(
    @{ path = 'decompiled/render-complete/readable/' + $owners['motion-module'] + '.java'; first = 23; last = 151; label = 'motion-module' },
    @{ path = 'decompiled/render-complete/readable/' + $owners['enabled-dispatch'] + '.java'; first = 26; last = 105; label = 'enabled-dispatch' },
    @{ path = 'decompiled/render-complete/readable/' + $owners['renderer-bridge'] + '.java'; first = 15; last = 23; label = 'renderer-bridge' },
    @{ path = 'decompiled/render-complete/readable/' + $owners['identifier-bridge'] + '.java'; first = 1; last = 120; label = 'identifier-bridge' },
    @{ path = 'decompiled/render-complete/readable/' + $owners['particle-definition'] + '.java'; first = 30; last = 60; label = 'particle-default-constructor' },
    @{ path = 'decompiled/render-complete/readable/' + $owners['particle-definition'] + '.java'; first = 164; last = 194; label = 'particle-default-static' },
    @{ path = 'decompiled/render-complete/readable/' + $owners['world-reference'] + '.java'; first = 97; last = 106; label = 'world-reference' },
    @{ path = 'fabric-mod/docs/deobfuscation/RESOURCE-LOADING.md'; first = 66; last = 70; label = 'existing-resource-guide' }
)
$sourceFacts = @()
foreach ($selection in $sourceSelections) {
    $path = Join-Path $Repository $selection.path
    $lines = [IO.File]::ReadAllLines($path)
    $last = [Math]::Min($selection.last, $lines.Length)
    $excerpt = for ($line = $selection.first; $line -le $last; $line++) { '{0}: {1}' -f $line, $lines[$line - 1] }
    Write-Utf8 (Join-Path $evidence ($selection.label + '.source.txt')) (($excerpt -join "`n") + "`n")
    $sourceFacts += [ordered]@{ path = $selection.path; firstLine = $selection.first; lastLine = $last; sha256 = (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant(); excerpt = ('evidence/' + $selection.label + '.source.txt') }
}
$registration = Join-Path $Repository 'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv'
$registrationRows = @(Select-String -LiteralPath $registration -SimpleMatch ($owners['motion-module'] + '.class') | ForEach-Object { "line $($_.LineNumber): $($_.Line)" })
Write-Utf8 (Join-Path $evidence 'existing-registration.txt') (($registrationRows -join "`n") + "`n")
$inheritance = Join-Path $Repository 'fabric-mod/build/deobfuscation/bytecode/inheritance.csv'
$rendererTarget = '"' + $owners['renderer-bridge'] + '"'
$directImplementations = @(Select-String -LiteralPath $inheritance -SimpleMatch $rendererTarget | Where-Object { $_.Line.EndsWith(',' + $rendererTarget) } | ForEach-Object { "line $($_.LineNumber): $($_.Line)" })
Write-Utf8 (Join-Path $evidence 'renderer-direct-implementations.txt') ((@(('Exact direct inheritance target: ' + $owners['renderer-bridge']), ('Matching direct inheritance rows: ' + $directImplementations.Count)) + $directImplementations) -join "`n")
$manifest = [ordered]@{
    task = 26
    scope = 'Static original-JAR MOTION_BLUR lifecycle/resource argument proof; particle default lookup caveat'
    originalJar = 'lunar-original.jar'
    originalJarSha256 = (Get-FileHash -LiteralPath $jar -Algorithm SHA256).Hash.ToLowerInvariant()
    javapVersion = ($versionOutput -join "`n")
    commands = $commands
    originalClasses = $classFacts
    sources = $sourceFacts
    existingRegistration = @{ path = 'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv'; matchingRows = $registrationRows.Count; evidence = 'evidence/existing-registration.txt' }
    rendererDirectImplementations = @{ path = 'fabric-mod/build/deobfuscation/bytecode/inheritance.csv'; matchingRows = $directImplementations.Count; evidence = 'evidence/renderer-direct-implementations.txt'; caveat = 'Index absence does not exclude transformed or external implementations.' }
    targetExecuted = $false
    networkUsed = $false
    compilerUsed = $false
    compilerReason = 'Flow task: javap static disassembly only; no source compilation or recovery claimed.'
}
Write-Utf8 (Join-Path $evidence 'input-manifest.json') (($manifest | ConvertTo-Json -Depth 10) + "`n")
Write-Output ([pscustomobject]$manifest | Select-Object task, originalJarSha256, javapVersion, targetExecuted, networkUsed | ConvertTo-Json)
Write-Output "Disassembled classes: $($classFacts.Count); resource matches: $($resourceMatches.Count); registration rows: $($registrationRows.Count)"
