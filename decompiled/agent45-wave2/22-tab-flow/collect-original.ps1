$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$jar = Join-Path $root 'lunar-original.jar'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$evidence = Join-Path $PSScriptRoot 'evidence'
[System.IO.Directory]::CreateDirectory($evidence) | Out-Null
$owners = [ordered]@{
    tab = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCCHCOOHHRCRCCOROCHHCHRIIRCIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    keybind = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COOCOOOHIOOOOCHRIRIRORHOHIOCHR'
    keybindBase = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/COIRICIRIIORIRCORHOHICHOHHHRHO'
    keybindDispatcher = 'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
    replayKeySnapshot = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ROOHICICCOOOCHOHCCRCCIRHCHOHCI/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
    generalSettings = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    locationResource = 'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
    locationState = 'com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    apolloModTab = 'com/lunarclient/apollo/mods/impl/ModTab'
}
$before = (Get-FileHash -Algorithm SHA256 -LiteralPath $jar).Hash.ToLowerInvariant()
$version = (& $javap -version 2>&1 | Out-String).Trim()
$results = @()
Add-Type -AssemblyName System.IO.Compression.FileSystem
$archive = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($item in $owners.GetEnumerator()) {
        $entryName = $item.Value + '.class'
        $entry = $archive.GetEntry($entryName)
        if ($null -eq $entry) { throw "Missing original entry $entryName" }
        $stream = $entry.Open()
        try {
            $hasher = [System.Security.Cryptography.SHA256]::Create()
            try { $classHash = [Convert]::ToHexString($hasher.ComputeHash($stream)).ToLowerInvariant() }
            finally { $hasher.Dispose() }
        } finally { $stream.Dispose() }
        $out = Join-Path $evidence ($item.Key + '.javap.txt')
        $err = Join-Path $evidence ($item.Key + '.javap.stderr.txt')
        & $javap -classpath $jar -p -s -c -v ($item.Value.Replace('/', '.')) 1> $out 2> $err
        $exit = $LASTEXITCODE
        $source = Join-Path $root ('decompiled/render-complete/readable/' + $item.Value + '.java')
        $results += [ordered]@{
            alias = $item.Key; owner = $item.Value; entry = $entryName; classLength = $entry.Length
            classSha256 = $classHash; javapExit = $exit
            command = ('"' + $javap + '" -classpath lunar-original.jar -p -s -c -v ' + $item.Value.Replace('/', '.'))
            evidence = 'evidence/' + $item.Key + '.javap.txt'
            source = 'decompiled/render-complete/readable/' + $item.Value + '.java'
            sourceSha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $source).Hash.ToLowerInvariant()
        }
        if ($exit -ne 0) { throw "javap failed for $($item.Value): $exit" }
    }
} finally { $archive.Dispose() }
$after = (Get-FileHash -Algorithm SHA256 -LiteralPath $jar).Hash.ToLowerInvariant()
$manifest = [ordered]@{
    tool = 'javap'; toolVersion = $version; jar = 'lunar-original.jar'; jarLength = (Get-Item -LiteralPath $jar).Length
    jarSha256Before = $before; jarSha256After = $after; unchanged = ($before -eq $after)
    targetExecution = $false; classes = $results
}
$manifest | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $evidence 'original-manifest.json') -Encoding utf8
$manifest | ConvertTo-Json -Depth 10
if ($before -ne $after) { throw 'Original JAR changed' }
