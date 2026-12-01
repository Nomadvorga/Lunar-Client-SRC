$ErrorActionPreference = 'Stop'
$repo = 'D:/projects/Lunar-client-crack'
$owned = Join-Path $repo 'decompiled/agent45-wave2/20-scoreboard-flow'
$jar = Join-Path $repo 'lunar-original.jar'
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$candidate = 'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCIOHOHIHCHRRCORCCHRICCRRHICII.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$hud = 'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$bridge = 'com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH'
$targets = [ordered]@{
    candidate = $candidate
    renderer = $candidate + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    hud_base = $hud + '.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    hud_interface = $hud + '.HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
    snapshot_resource = 'com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO'
    scoreboard_bridge = $bridge + '.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
    objective_bridge = $bridge + '.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
    score_bridge = $bridge + '.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
}
$version = (& (Join-Path $jdk 'javap.exe') -version 2>&1 | Out-String).Trim()
Add-Type -AssemblyName System.IO.Compression.FileSystem
$archive = [System.IO.Compression.ZipFile]::OpenRead($jar)
$rows = @()
try {
    foreach ($item in $targets.GetEnumerator()) {
        $entryName = $item.Value.Replace('.', '/') + '.class'
        $entry = $archive.GetEntry($entryName)
        if ($null -eq $entry) { throw "Missing original class: $entryName" }
        $stream = $entry.Open()
        try { $sha = [Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
        finally { $stream.Dispose() }
        $output = Join-Path $owned ($item.Key + '.javap.txt')
        & (Join-Path $jdk 'javap.exe') -classpath $jar -p -c -s -l $item.Value 2>&1 | Set-Content -Encoding utf8 $output
        if ($LASTEXITCODE -ne 0) { throw "javap failed: $($item.Value)" }
        $rows += [ordered]@{ label=$item.Key; owner=$item.Value.Replace('.', '/'); entry=$entryName; sha256=$sha; bytes=$entry.Length; evidence=($item.Key + '.javap.txt'); command=('javap -classpath lunar-original.jar -p -c -s -l ' + $item.Value) }
    }
} finally { $archive.Dispose() }
$manifest = [ordered]@{ javap_version=$version; target_classes_executed=$false; jar='lunar-original.jar'; jar_sha256=(Get-FileHash $jar -Algorithm SHA256).Hash.ToLowerInvariant(); classes=$rows }
$manifest | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 (Join-Path $owned 'input-manifest.json')
$rows | Select-Object label, bytes, sha256 | Format-Table -AutoSize
