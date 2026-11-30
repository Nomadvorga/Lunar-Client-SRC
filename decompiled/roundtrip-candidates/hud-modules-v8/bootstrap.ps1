$ErrorActionPreference = 'Stop'
$root = 'D:\projects\Lunar-client-crack'
$scope = Join-Path $root 'decompiled/roundtrip-candidates/hud-modules-v8'
$evidence = Join-Path $scope 'evidence'
New-Item -ItemType Directory -Force -Path $evidence | Out-Null
$paths = @(
 'lunar-original.jar',
 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
 'decompiled/roundtrip-candidates/cycle-v8-coordination/README.md',
 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json',
 'fabric-mod/docs/deobfuscation/roundtrip/SEVENTH-CYCLE.md'
)
$observations = foreach ($relative in $paths) {
 $absolute = [IO.Path]::GetFullPath((Join-Path $root $relative))
 $start = [DateTime]::UtcNow.ToString('o')
 $hash = (Get-FileHash -LiteralPath $absolute -Algorithm SHA256).Hash.ToLowerInvariant()
 [ordered]@{path=$relative; resolvedPath=$absolute; sha256=$hash; startedUtc=$start; finishedUtc=[DateTime]::UtcNow.ToString('o'); role='before-substantive-inspection'; qualification=$(if($relative.EndsWith('README.md')){'Coordination README was fully read first as explicitly required; this is not a before-first-read claim.'}else{'Before substantive content inspection in this session.'})}
}
if (($observations | Where-Object path -eq 'lunar-original.jar').sha256 -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Original hash mismatch' }
if (($observations | Where-Object path -eq 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java').sha256 -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') { throw 'Oracle hash mismatch' }
[ordered]@{scope='hud-modules-v8'; frozenHead='f6236bd3d781cfab851946397d3eccfc41320677'; observations=@($observations)} | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'protected-before.json') -Encoding utf8
Write-Output ($observations | ConvertTo-Json -Depth 8)
Get-ChildItem -LiteralPath (Join-Path $root 'decompiled/roundtrip-candidates') -Directory | Select-Object -ExpandProperty Name
Get-Command python,java,javac -ErrorAction SilentlyContinue | Select-Object Name,Source | Format-Table -AutoSize
