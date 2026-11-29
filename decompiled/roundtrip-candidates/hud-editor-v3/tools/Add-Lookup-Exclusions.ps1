$ErrorActionPreference='Stop'
$root='D:/projects/Lunar-client-crack'
Set-Location $root
$p='decompiled/roundtrip-candidates/hud-editor-v3'
$file='fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v3.json'
$m=Get-Content $file -Raw | ConvertFrom-Json
$more=@(
  'com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
  'com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
  'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',
  'com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
)
Add-Type -AssemblyName System.IO.Compression.FileSystem
$z=[IO.Compression.ZipFile]::OpenRead((Resolve-Path lunar-original.jar))
try {
  foreach ($n in $more) { if ($null -eq $z.GetEntry($n.Replace('.','/')+'.class')) { throw "Absent exclusion: $n" } }
} finally { $z.Dispose() }
$m.hiddenClasspathClasses=@($m.hiddenClasspathClasses)+$more
$m | ConvertTo-Json -Depth 12 | Set-Content $file -Encoding utf8
@{reason='Original namespace-owner classes shadow required top-level types in their namesake packages; compiler diagnostics retained in trial-02-helpers.';added=$more;source_edits=@()} | ConvertTo-Json -Depth 8 | Set-Content "$p/evidence/lookup-exclusion-change.json" -Encoding utf8
