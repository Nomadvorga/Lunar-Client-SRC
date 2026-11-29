$ErrorActionPreference='Stop'
$root='D:/projects/Lunar-client-crack'
Set-Location $root
$p='decompiled/roundtrip-candidates/hud-editor-v3'
$target="$p/evidence/artifact-inventory.json"
$files=@(Get-ChildItem $p -Recurse -File | Where-Object { [IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/') -ne $target })
$files += Get-Item fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v3.json,fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v3.md
@($files | Sort-Object FullName | ForEach-Object { [ordered]@{path=[IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/');length=$_.Length;sha256=(Get-FileHash $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant()} }) | ConvertTo-Json -Depth 8 | Set-Content $target -Encoding utf8
