$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$root = (Resolve-Path "$PSScriptRoot/../../..").Path
$scope = $PSScriptRoot
$evidence = Join-Path $scope 'evidence'
New-Item -ItemType Directory -Force $evidence | Out-Null
$pinPath = Join-Path $evidence 'protected-before.json'
if (Test-Path $pinPath) { throw 'Preparation already complete; do not replay.' }
$paths = @(
 'lunar-original.jar', 'RENDER-RECOVERY.md',
 'decompiled/roundtrip-candidates/cycle-v6-coordination/README.md',
 'fabric-mod/docs/deobfuscation/roundtrip/FIFTH-CYCLE.md',
 'fabric-mod/docs/deobfuscation/roundtrip/render-input-v4.md',
 'fabric-mod/docs/deobfuscation/roundtrip/render-input-v5.md',
 'fabric-mod/docs/deobfuscation/roundtrip/dependency-inputs-v5.md'
)
$paths += Get-ChildItem (Join-Path $root 'fabric-mod/tools/deobfuscation') -File | ForEach-Object { [IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/') }
foreach ($tree in @('decompiled/render-complete/raw','decompiled/roundtrip-candidates/ordinary-cycle-index-v5','decompiled/roundtrip-candidates/dependency-inputs-v5','fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index')) {
 $paths += Get-ChildItem (Join-Path $root $tree) -File -Recurse | ForEach-Object { [IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/') }
}
$pins = foreach ($path in ($paths | Sort-Object -Unique)) { [ordered]@{path=$path;sha256=(Get-FileHash (Join-Path $root $path) -Algorithm SHA256).Hash.ToLowerInvariant()} }
$pins | ConvertTo-Json -Depth 8 | Set-Content $pinPath -Encoding utf8NoBOM
$results = foreach ($f in Get-ChildItem (Join-Path $root 'decompiled/render-complete/raw/com/moonsworth/lunar/client') -Recurse -Filter '*.java') {
 $text = [IO.File]::ReadAllText($f.FullName)
 if ($text -match '(?i)texture|resource|java\.awt\.Color|BufferedImage|org\.lwjgl\.opengl' -and $text.Length -lt 18000) {
  [ordered]@{path=[IO.Path]::GetRelativePath($root,$f.FullName).Replace('\','/');length=$text.Length;lines=($text.Split("`n")).Length;imports=@([regex]::Matches($text,'(?m)^import .+;') | ForEach-Object {$_.Value})}
 }
}
$results | Sort-Object length | ConvertTo-Json -Depth 8 | Set-Content (Join-Path $evidence 'resource-candidate-scan.json') -Encoding utf8NoBOM
@{schema='preparation-v1';protected_count=@($pins).Count;candidate_count=@($results).Count;diagnostics=@(@{command='python --version';exit=1;output='Microsoft Store execution alias, no Python interpreter; switched to installed PowerShell/.NET.'});target_compilations=0} | ConvertTo-Json -Depth 8 | Set-Content (Join-Path $evidence 'preparation.json') -Encoding utf8NoBOM
$results | Sort-Object length | Select-Object -First 50 path,length,lines | Format-Table -AutoSize
