$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$owned = Join-Path $repo 'decompiled/agent45-wave2/06-hitbox-recovery'
$member = 'com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'
$jar = Join-Path $repo 'lunar-original.jar'
$jarHash = (Get-FileHash -LiteralPath $jar -Algorithm SHA256).Hash.ToLowerInvariant()
if ($jarHash -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Original jar pin mismatch' }
$destination = Join-Path $owned "evidence/blocker-original-classes/$member"
if (Test-Path -LiteralPath $destination) { throw 'Refuse to overwrite blocker evidence' }
[IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($destination)) | Out-Null
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
try {
    $entries = @($zip.Entries | Where-Object { $_.FullName -ceq $member })
    if ($entries.Count -ne 1) { throw 'Missing or duplicate member' }
    $stream = $entries[0].Open(); $buffer = [IO.MemoryStream]::new()
    try { $stream.CopyTo($buffer); [IO.File]::WriteAllBytes($destination,$buffer.ToArray()) }
    finally { $stream.Dispose(); $buffer.Dispose() }
}
finally { $zip.Dispose() }
$pin = [ordered]@{ schema='task06-blocker-original-presence-v1'; jar='lunar-original.jar'; jarSha256=$jarHash; entry=$member; sha256=(Get-FileHash -LiteralPath $destination -Algorithm SHA256).Hash.ToLowerInvariant(); bytes=(Get-Item -LiteralPath $destination).Length; usedForCompilation=$false; reason='Verify the H4 missing compiler supplier is present in the original archive; this is an incomplete declaration-view frontier, not proof of an absent original class.' }
$pin | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $owned 'evidence/blocker-original-presence.json') -Encoding utf8NoBOM
$classpath = @((Join-Path $owned 'evidence/blocker-original-classes'),(Join-Path $owned 'dependencies/h4-builder/classes')) -join [IO.Path]::PathSeparator
& node (Join-Path $owned 'run-tool.cjs') 'blocker-javap' 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe' '-v' '-p' '-c' '-s' '-classpath' $classpath 'com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' 'com.moonsworth.lunar.client.util.RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI'
if ($LASTEXITCODE -ne 0) { throw 'Static blocker disassembly failed' }
