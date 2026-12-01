param([string]$Repository = 'D:/projects/Lunar-client-crack')
$ErrorActionPreference = 'Stop'
$out = $PSScriptRoot
$jar = Join-Path $Repository 'lunar-original.jar'
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$utf8 = [Text.UTF8Encoding]::new($false)
$seedPath = Join-Path $out '../evidence/owners.json'
$seeds = @(Get-Content -LiteralPath $seedPath -Raw | ConvertFrom-Json)
$owners = [ordered]@{}
foreach ($seed in $seeds) { $owners[$seed.alias] = $seed.owner }
$owners['sharedRenderer'] = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$owners['hudContract'] = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
$owners['colorSetting'] = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
New-Item -ItemType Directory -Force (Join-Path $out 'evidence'), (Join-Path $out 'sources') | Out-Null
$commands = [Collections.Generic.List[string]]::new()
$version = ((& "$jdk/javap.exe" -version) -join ' ')
$commands.Add("& '$jdk/javap.exe' -version")
[IO.File]::WriteAllText((Join-Path $out 'evidence/javap-version.txt'), $version + "`n", $utf8)
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
$manifest = @()
try {
    foreach ($item in $owners.GetEnumerator()) {
        $entry = $zip.GetEntry($item.Value + '.class')
        if ($null -eq $entry) { throw "Missing original entry: $($item.Value)" }
        $stream = $entry.Open()
        try { $hash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() } finally { $stream.Dispose() }
        $name = $item.Value.Replace('/','.')
        $commands.Add("& '$jdk/javap.exe' -p -c -s -l -v -classpath '$jar' '$name'")
        $text = & "$jdk/javap.exe" -p -c -s -l -v -classpath $jar $name 2>&1
        if ($LASTEXITCODE -ne 0) { throw "javap failed for $($item.Key): $text" }
        $jp = Join-Path $out "evidence/$($item.Key).javap.txt"
        [IO.File]::WriteAllLines($jp, [string[]]$text, $utf8)
        $source = 'decompiled/render-complete/readable/' + (($item.Value -split '\$')[0]) + '.java'
        $sourcePath = Join-Path $Repository $source
        if (!(Test-Path $sourcePath)) { throw "Missing source navigation input: $source" }
        $sourceHash = (Get-FileHash $sourcePath -Algorithm SHA256).Hash.ToLowerInvariant()
        Copy-Item -LiteralPath $sourcePath -Destination (Join-Path $out "sources/$($item.Key).java.txt")
        $manifest += [ordered]@{alias=$item.Key;owner=$item.Value;entry=$entry.FullName;classBytes=$entry.Length;classSha256=$hash;source=$source;sourceSha256=$sourceHash;sourceCapture="sources/$($item.Key).java.txt";javap="evidence/$($item.Key).javap.txt";javapSha256=(Get-FileHash $jp -Algorithm SHA256).Hash.ToLowerInvariant()}
    }
} finally { $zip.Dispose() }
$manifest | ConvertTo-Json -Depth 5 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/owners.json')
$needles = @($owners.module, $owners.entry, $owners.event)
$indexDir = Join-Path $Repository 'fabric-mod/build/deobfuscation/bytecode'
$inputs = @($seedPath, $jar)
foreach ($name in @('references','inheritance','methods','fields','bootstrap-linkage')) {
    $inputPath = Join-Path $indexDir "$name.csv"
    $inputs += $inputPath
    $header = Get-Content -LiteralPath $inputPath -TotalCount 1
    $selected = @(Select-String -LiteralPath $inputPath -SimpleMatch -Pattern $needles | ForEach-Object { $_.Line })
    [IO.File]::WriteAllLines((Join-Path $out "evidence/$name.selected.csv"), [string[]](@($header) + $selected), $utf8)
}
$bindingDir = Join-Path $Repository 'fabric-mod/docs/generated/event-registration-flow'
$binding = Join-Path $bindingDir 'registration-sites.csv'
$inputs += $binding
$header = Get-Content -LiteralPath $binding -TotalCount 1
$selected = @(Select-String -LiteralPath $binding -SimpleMatch -Pattern $needles | ForEach-Object { $_.Line })
[IO.File]::WriteAllLines((Join-Path $out 'evidence/registration-sites.selected.csv'), [string[]](@($header) + $selected), $utf8)
$guides = @('decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md','fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md','fabric-mod/docs/deobfuscation/PROFILE-SETTINGS.md','fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v9.md')
foreach ($guide in $guides) { $inputs += Join-Path $Repository $guide }
$inputManifest = foreach ($inputPath in $inputs) { $file = Get-Item -LiteralPath $inputPath; [ordered]@{path=$file.FullName;bytes=$file.Length;sha256=(Get-FileHash -LiteralPath $inputPath -Algorithm SHA256).Hash.ToLowerInvariant()} }
$inputManifest | ConvertTo-Json -Depth 4 | Set-Content -Encoding utf8 (Join-Path $out 'evidence/input-manifest.json')
[IO.File]::WriteAllLines((Join-Path $out 'evidence/commands.txt'), [string[]]$commands, $utf8)
[ordered]@{jar='lunar-original.jar';bytes=(Get-Item $jar).Length;sha256=(Get-FileHash $jar -Algorithm SHA256).Hash.ToLowerInvariant();javapVersion=$version;capturedOwners=$manifest.Count;targetExecution=$false;network=$false;compilerInvoked=$false;baseline='667 identities, admissions-017, user-supplied context; no admissions/recovery changes';preservedPartial='../evidence/';migration24='excluded'} | ConvertTo-Json | Set-Content -Encoding utf8 (Join-Path $out 'evidence/collection.json')
Get-Content (Join-Path $out 'evidence/collection.json')
