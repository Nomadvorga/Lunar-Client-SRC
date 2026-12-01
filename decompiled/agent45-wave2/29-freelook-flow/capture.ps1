$ErrorActionPreference = 'Stop'
$repo = 'D:/projects/Lunar-client-crack'
$owned = Join-Path $repo 'decompiled/agent45-wave2/29-freelook-flow'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$jar = Join-Path $repo 'lunar-original.jar'
$classes = [ordered]@{
    freelook = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    snaplook = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCCROCCCIOOCIORICICOICCCCIIIOI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    dispatcher = 'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
    keybase = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COIRICIRIIORIRCORHOHICHOHHHRHO'
    keysetting = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COOCOOOHIOOOOCHRIRIRORHOHIOCHR'
}
$commands = [System.Collections.Generic.List[object]]::new()
$manifest = [System.Collections.Generic.List[object]]::new()
$utf8 = [System.Text.UTF8Encoding]::new($false)
$version = (& $javap -version | Out-String).Trim()
if ($LASTEXITCODE -ne 0) { throw 'javap version failed' }
$commands.Add([ordered]@{ executable = $javap; arguments = @('-version'); exit_code = $LASTEXITCODE; stdout = $version })
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($entry in $classes.GetEnumerator()) {
        $argsForTool = @('-classpath', $jar, '-c', '-p', '-s', '-v', $entry.Value.Replace('/', '.'))
        $output = & $javap @argsForTool 2>&1 | Out-String -Width 4096
        $exitCode = $LASTEXITCODE
        $destination = Join-Path $owned ($entry.Key + '.javap.txt')
        [System.IO.File]::WriteAllText($destination, $output, $utf8)
        $commands.Add([ordered]@{ executable = $javap; arguments = $argsForTool; exit_code = $exitCode; output = $destination.Substring($repo.Length + 1).Replace('\', '/') })
        if ($exitCode -ne 0) { throw ('javap failed: ' + $entry.Key) }
        $classEntry = $zip.GetEntry($entry.Value + '.class')
        if ($null -eq $classEntry) { throw ('Missing class: ' + $entry.Value) }
        $stream = $classEntry.Open()
        $sha = [System.Security.Cryptography.SHA256]::Create()
        try { $classHash = [Convert]::ToHexString($sha.ComputeHash($stream)).ToLowerInvariant() }
        finally { $stream.Dispose(); $sha.Dispose() }
        $manifest.Add([ordered]@{ kind = 'original-class-entry'; path = 'lunar-original.jar!/' + $classEntry.FullName; bytes = $classEntry.Length; sha256 = $classHash })
        $sourceRelative = 'decompiled/render-complete/readable/' + $entry.Value + '.java'
        $sourcePath = Join-Path $repo $sourceRelative
        $manifest.Add([ordered]@{ kind = 'navigation-source'; path = $sourceRelative; bytes = (Get-Item $sourcePath).Length; sha256 = (Get-FileHash -Algorithm SHA256 $sourcePath).Hash.ToLowerInvariant() })
    }
} finally { $zip.Dispose() }
$otherInputs = @(
    'lunar-original.jar',
    'decompiled/agent45-wave2/README.md',
    'fabric-mod/docs/deobfuscation/README.md',
    'fabric-mod/docs/deobfuscation/RESTORED-MODULE-BATCH-02.md',
    'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md',
    'fabric-mod/build/deobfuscation/bytecode/report.json'
)
foreach ($relative in $otherInputs) {
    $fullPath = Join-Path $repo $relative
    $manifest.Add([ordered]@{ kind = 'input-file'; path = $relative; bytes = (Get-Item $fullPath).Length; sha256 = (Get-FileHash -Algorithm SHA256 $fullPath).Hash.ToLowerInvariant() })
}
[System.IO.File]::WriteAllText((Join-Path $owned 'inputs.json'), (ConvertTo-Json -InputObject $manifest.ToArray() -Depth 6), $utf8)
[System.IO.File]::WriteAllText((Join-Path $owned 'commands.json'), (ConvertTo-Json -InputObject $commands.ToArray() -Depth 6), $utf8)
[ordered]@{ tool = $version; classes = $classes.Count; inputs = $manifest.Count; commands = $commands.Count; target_executed = $false } | ConvertTo-Json
