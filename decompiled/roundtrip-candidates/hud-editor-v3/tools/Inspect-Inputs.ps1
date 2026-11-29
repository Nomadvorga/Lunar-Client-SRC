$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $false
$root = 'D:/projects/Lunar-client-crack'
Set-Location $root
$p = 'decompiled/roundtrip-candidates/hud-editor-v3'
$h = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$c = "$h/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
$entries = [ordered]@{
  contract = "$h/HRIIORRRCCIIHRRIOHOHHIHROCIOHI"
  value = "$c/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
  context = "$c/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
  layout = "$c/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO"
  hidden = "$c/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO"
  generic = "$c/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
}
New-Item -ItemType Directory -Force "$p/evidence/original" | Out-Null
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
$inventory = foreach ($item in $entries.GetEnumerator()) {
  $args = @('-J-Xmx256m','-classpath','lunar-original.jar','-v','-p','-c','-s',$item.Value.Replace('/','.'))
  & $javap @args *> "$p/evidence/original/$($item.Key).javap.txt"
  if ($LASTEXITCODE -ne 0) { throw "javap failed: $($item.Key)" }
  [ordered]@{alias=$item.Key;entry="$($item.Value).class";command=@($javap)+$args;raw_path="decompiled/render-complete/raw/$($item.Value).java";raw_sha256=(Get-FileHash "decompiled/render-complete/raw/$($item.Value).java" -Algorithm SHA256).Hash.ToLowerInvariant();readable_sha256=(Get-FileHash "decompiled/render-complete/readable/$($item.Value).java" -Algorithm SHA256).Hash.ToLowerInvariant()}
}
$inventory | ConvertTo-Json -Depth 12 | Set-Content "$p/evidence/inspected-inputs.json" -Encoding utf8
$guarded = @('lunar-original.jar','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v2.json','fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v2.md') + @(Get-ChildItem decompiled/roundtrip-candidates/hud-editor-v2/sources -Recurse -File | ForEach-Object { [IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/') })
@($guarded | ForEach-Object { @{path=$_;sha256=(Get-FileHash $_ -Algorithm SHA256).Hash.ToLowerInvariant()} }) | ConvertTo-Json -Depth 8 | Set-Content "$p/evidence/protected-before.json" -Encoding utf8
