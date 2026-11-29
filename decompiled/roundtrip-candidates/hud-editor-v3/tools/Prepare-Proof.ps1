$ErrorActionPreference = 'Stop'
$root = 'D:/projects/Lunar-client-crack'
Set-Location $root
$p = 'decompiled/roundtrip-candidates/hud-editor-v3'
$w = "$p/proof-workspace"
if (Test-Path $w) { throw 'Private proof workspace must be fresh' }
$h = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$c = "$h/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
$units = [ordered]@{
  value = "$c/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
  generic = "$c/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
  layout = "$c/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO"
  hidden = "$c/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO"
  contract = "$h/HRIIORRRCCIIHRRIOHOHHIHROCIOHI"
  context = "$c/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
  vector = 'com/moonsworth/lunar/client/util/IROHHIRHRCOOHRHIOOCRHCHHIIRRII'
  resolution = 'com/moonsworth/lunar/client/util/IICICHCOORCHOCOHHHRIICIRCOOROC'
}
$sourceInventory = foreach ($u in $units.GetEnumerator()) {
  $raw = "decompiled/render-complete/raw/$($u.Value).java"
  $relative = "$($u.Value).java"
  $dest = if ($u.Key -in @('layout','hidden')) { "$p/experiments/layout/sources/$relative" } else { "$p/sources/$relative" }
  New-Item -ItemType Directory -Force (Split-Path $dest) | Out-Null
  Copy-Item $raw $dest
  $archive = "$p/evidence/raw/$relative"
  New-Item -ItemType Directory -Force (Split-Path $archive) | Out-Null
  Copy-Item $raw $archive
  [ordered]@{alias=$u.Key;owner=$u.Value;raw_path=$raw;raw_sha256=(Get-FileHash $raw -Algorithm SHA256).Hash.ToLowerInvariant();readable_path="decompiled/render-complete/readable/$relative";readable_sha256=(Get-FileHash "decompiled/render-complete/readable/$relative" -Algorithm SHA256).Hash.ToLowerInvariant();candidate=$dest}
}
$sourceInventory | ConvertTo-Json -Depth 12 | Set-Content "$p/evidence/source-provenance.json" -Encoding utf8
New-Item -ItemType Directory -Force "$p/dependencies","$w/fabric-mod/tools/deobfuscation" | Out-Null
$deps = @(
  'decompiled/roundtrip-candidates/hud-editor-v2/dependencies/lombok-1.18.30.jar',
  "$env:USERPROFILE/.gradle/caches/modules-2/files-2.1/com.google.guava/guava/33.3.1-jre/852f8b363da0111e819460021ca693cacca3e8db/guava-33.3.1-jre.jar",
  "$env:USERPROFILE/.gradle/caches/modules-2/files-2.1/it.unimi.dsi/fastutil/8.5.15/1e885b40c9563ab0d3899b871fd0b30e958705dc/fastutil-8.5.15.jar"
)
$depInventory = foreach ($dep in $deps) {
  $dest = "$p/dependencies/$(Split-Path $dep -Leaf)"
  Copy-Item $dep $dest
  [ordered]@{source=$dep;candidate=$dest;sha256=(Get-FileHash $dep -Algorithm SHA256).Hash.ToLowerInvariant()}
}
$depInventory | ConvertTo-Json -Depth 8 | Set-Content "$p/evidence/dependencies.json" -Encoding utf8
Copy-Item lunar-original.jar "$w/lunar-original.jar"
foreach ($tool in @('OriginalRoundtrip.java','OriginalSourceCompiler.java','RecoveredClassVerifier.java')) {
  Copy-Item "fabric-mod/tools/deobfuscation/$tool" "$w/fabric-mod/tools/deobfuscation/$tool"
}
$sourceRoot = "$p/sources"
$manifest = [ordered]@{
  schema='original-roundtrip-batch-v1'; id='hud-editor-v3'; release=17; sourceRoot=$sourceRoot
  sources=@($sourceInventory | Where-Object { $_.alias -notin @('layout','hidden') } | ForEach-Object { "$($_.owner).java" })
  classpath=@('lunar-original.jar') + @($depInventory.candidate)
  hiddenClasspathClasses=@($h.Replace('/','.'),$c.Replace('/','.'))
}
$manifest | ConvertTo-Json -Depth 12 | Set-Content fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v3.json -Encoding utf8
$trial = [ordered]@{
  schema='original-roundtrip-batch-v1';id='hud-editor-v3-layout';release=17;sourceRoot="$p/experiments/layout/sources"
  sources=@("$($units.layout).java","$($units.hidden).java")
  classpath=$manifest.classpath;hiddenClasspathClasses=$manifest.hiddenClasspathClasses
}
$trial | ConvertTo-Json -Depth 12 | Set-Content "$p/experiments/layout/manifest.json" -Encoding utf8
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
foreach ($alias in @('vector','resolution')) {
  & $javap '-J-Xmx256m' -classpath lunar-original.jar -v -p -c -s $units[$alias].Replace('/','.') *> "$p/evidence/original/$alias.javap.txt"
  if ($LASTEXITCODE -ne 0) { throw "javap failed: $alias" }
}
