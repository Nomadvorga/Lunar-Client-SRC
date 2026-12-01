$ErrorActionPreference = 'Stop'
$root = 'D:/projects/Lunar-client-crack'
$out = Join-Path $root 'decompiled/agent45-wave2/23-bossbar-flow'
$jar = Join-Path $root 'lunar-original.jar'
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$owners = [ordered]@{
    module = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    display = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    entry = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    event = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/RHRIIIOICIOOICOHOIHHIIRORHORIR'
    cancellable = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
    facade = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    clientBridge = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    textColor = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
    moduleBase = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
}
New-Item -ItemType Directory -Force (Join-Path $out 'evidence'), (Join-Path $out 'sources') | Out-Null
$utf8 = [Text.UTF8Encoding]::new($false)
[IO.File]::WriteAllText((Join-Path $out 'evidence/javap-version.txt'), ((& "$jdk/javap.exe" -version) -join "`n") + "`n", $utf8)
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
$manifest = @()
try {
    foreach ($item in $owners.GetEnumerator()) {
        $entry = $zip.GetEntry($item.Value + '.class')
        if ($null -eq $entry) { throw "Missing original entry: $($item.Value)" }
        $stream = $entry.Open()
        try { $hash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() } finally { $stream.Dispose() }
        $text = & "$jdk/javap.exe" -p -c -s -l -v -classpath $jar ($item.Value.Replace('/','.')) 2>&1
        if ($LASTEXITCODE -ne 0) { throw "javap failed for $($item.Key): $text" }
        $jp = Join-Path $out "evidence/$($item.Key).javap.txt"
        [IO.File]::WriteAllLines($jp, [string[]]$text, $utf8)
        $source = 'decompiled/render-complete/readable/' + (($item.Value -split '\$')[0]) + '.java'
        $sourcePath = Join-Path $root $source
        $sourceHash = $null
        if (Test-Path $sourcePath) {
            $sourceHash = (Get-FileHash $sourcePath -Algorithm SHA256).Hash.ToLowerInvariant()
            Copy-Item -LiteralPath $sourcePath -Destination (Join-Path $out "sources/$($item.Key).java.txt")
        }
        $manifest += [ordered]@{alias=$item.Key;owner=$item.Value;entry=$entry.FullName;classBytes=$entry.Length;classSha256=$hash;source=$source;sourceSha256=$sourceHash;javap="evidence/$($item.Key).javap.txt";javapSha256=(Get-FileHash $jp -Algorithm SHA256).Hash.ToLowerInvariant()}
    }
} finally { $zip.Dispose() }
$manifest | ConvertTo-Json -Depth 5 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/owners.json')
$needles = @($owners.module, $owners.entry, $owners.event)
$indexDir = Join-Path $root 'fabric-mod/build/deobfuscation/bytecode'
foreach ($name in @('references','inheritance','methods','fields','bootstrap-linkage')) {
    $inputPath = Join-Path $indexDir "$name.csv"
    $header = Get-Content -LiteralPath $inputPath -TotalCount 1
    $selected = @(Select-String -LiteralPath $inputPath -SimpleMatch -Pattern $needles | ForEach-Object { $_.Line })
    [IO.File]::WriteAllLines((Join-Path $out "evidence/$name.selected.csv"), [string[]](@($header) + $selected), $utf8)
}
$bindingDir = Join-Path $root 'fabric-mod/docs/generated/event-registration-flow'
Get-ChildItem -LiteralPath $bindingDir -Filter '*.csv' | ForEach-Object {
    $header = Get-Content -LiteralPath $_.FullName -TotalCount 1
    $selected = @(Select-String -LiteralPath $_.FullName -SimpleMatch -Pattern $needles | ForEach-Object { $_.Line })
    if ($selected.Count -gt 0) { [IO.File]::WriteAllLines((Join-Path $out ('evidence/registration-' + $_.Name)), [string[]](@($header) + $selected), $utf8) }
}
[ordered]@{jar='lunar-original.jar';bytes=(Get-Item $jar).Length;sha256=(Get-FileHash $jar -Algorithm SHA256).Hash.ToLowerInvariant();javapVersion=((& "$jdk/javap.exe" -version) -join ' ');owners=$manifest.Count;targetExecution=$false;network=$false} | ConvertTo-Json | Set-Content -Encoding utf8 (Join-Path $out 'evidence/collection.json')
Get-Content (Join-Path $out 'evidence/collection.json')
