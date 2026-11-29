$ErrorActionPreference = 'Stop'
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$Evidence = Join-Path $PSScriptRoot 'evidence'
$Target = Join-Path $Evidence 'initial-input-pins.json'
if (Test-Path $Target) { throw 'Refuse to overwrite initial observations' }
$Started = [DateTime]::UtcNow.ToString('o')
$Paths = [Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
@('lunar-original.jar', 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json', 'decompiled/roundtrip-candidates/cycle-v8-coordination/README.md', 'fabric-mod/docs/deobfuscation/roundtrip/SEVENTH-CYCLE.md') | ForEach-Object { [void]$Paths.Add((Join-Path $Root $_)) }
Get-ChildItem (Join-Path $Root 'decompiled/roundtrip-candidates') -Directory -Filter 'apollo-*' | Where-Object FullName -ne $PSScriptRoot | ForEach-Object { Get-ChildItem $_.FullName -Recurse -File | ForEach-Object { [void]$Paths.Add($_.FullName) } }
Get-ChildItem (Join-Path $Root 'fabric-mod/tools/deobfuscation') -Recurse -File | ForEach-Object { [void]$Paths.Add($_.FullName) }
Get-ChildItem (Join-Path $Root 'fabric-mod/docs/deobfuscation/roundtrip') -File -Filter 'apollo-*.md' | ForEach-Object { [void]$Paths.Add($_.FullName) }
$Rows = @($Paths | Sort-Object | ForEach-Object {
    $Path = [IO.Path]::GetFullPath($_)
    $Relative = [IO.Path]::GetRelativePath($Root, $Path).Replace('\','/')
    $Role = 'before-substantive-consumption candidate input superset'
    if ($Relative -eq 'decompiled/roundtrip-candidates/cycle-v8-coordination/README.md') { $Role = 'late observation: fully read before pinning, as first required action' }
    $Hash = (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($Relative -eq 'lunar-original.jar' -and $Hash -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Original SHA mismatch' }
    if ($Relative -eq 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java' -and $Hash -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') { throw 'Oracle SHA mismatch' }
    [ordered]@{path=$Relative;resolvedPath=$Path;sha256=$Hash;size=(Get-Item -LiteralPath $Path).Length;observedAtUtc=[DateTime]::UtcNow.ToString('o');role=$Role}
})
$Record = [ordered]@{startedAtUtc=$Started;finishedAtUtc=[DateTime]::UtcNow.ToString('o');scope='apollo-api-v8';rows=$Rows}
[IO.File]::WriteAllText($Target, ($Record | ConvertTo-Json -Depth 8) + "`n", [Text.UTF8Encoding]::new($false))
[ordered]@{pins=$Rows.Count;output=$Target;sha256=(Get-FileHash $Target -Algorithm SHA256).Hash.ToLowerInvariant()} | ConvertTo-Json -Compress
