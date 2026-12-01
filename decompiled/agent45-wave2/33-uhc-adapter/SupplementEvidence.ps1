$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$out = Join-Path $PSScriptRoot 'evidence'
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$c = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$o = 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$adapter = "com/moonsworth/lunar/client/$c/$c/$c/$c/$c"
$helper = "com/moonsworth/lunar/client/$c/$c/$c/$c/$o"
$configured = "com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/$c"
$schema = 'com/lunarclient/apollo/mods/impl/ModUhcOverlay'
function Select-StaticRows([string] $relativeInput, [string] $file, [scriptblock] $keep) {
  $reader = [System.IO.File]::OpenText((Join-Path $repo $relativeInput))
  $writer = [System.IO.StreamWriter]::new((Join-Path $out $file), $false, [System.Text.UTF8Encoding]::new($false))
  $count = 0
  try {
    $writer.WriteLine($reader.ReadLine())
    while (($line = $reader.ReadLine()) -ne $null) {
      if (& $keep $line) { $writer.WriteLine($line); $count++ }
    }
  } finally { $reader.Dispose(); $writer.Dispose() }
  Write-Output "$file rows=$count"
}
Select-StaticRows 'fabric-mod/build/deobfuscation/bytecode/references.csv' 'uhc-reference-rows.csv' { param($line) $line.Contains($schema) }
Select-StaticRows 'fabric-mod/build/deobfuscation/bytecode/bootstrap-linkage.csv' 'selected-bootstrap-rows.csv' {
  param($line)
  $line.StartsWith('"' + $adapter + '.class",') -or
  $line.StartsWith('"' + $helper + '.class",') -or
  $line.StartsWith('"' + $configured + '.class",')
}
Select-StaticRows 'fabric-mod/docs/generated/member-annotations/member-annotations.csv' 'uhc-member-annotations.csv' { param($line) $line.Contains($schema) }
Select-StaticRows 'fabric-mod/docs/generated/class-annotations/annotations.csv' 'uhc-class-annotations.csv' { param($line) $line.Contains($schema) }
& "$jdk/javap.exe" -classpath (Join-Path $repo 'lunar-original.jar') -p -s -c -l -v $schema.Replace('/', '.') 2>&1 | Set-Content -Encoding utf8 (Join-Path $out 'uhc_schema.verbose.javap.txt')
if ($LASTEXITCODE -ne 0) { throw 'Verbose UHC disassembly failed' }
$additionalInputs = @(
  'fabric-mod/build/deobfuscation/bytecode/bootstrap-linkage.csv',
  'fabric-mod/docs/generated/member-annotations/member-annotations.csv',
  'fabric-mod/docs/generated/class-annotations/annotations.csv',
  'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md',
  'fabric-mod/docs/deobfuscation/core-system-symbols.csv')
$hashPath = Join-Path $out 'input-hashes.json'
$hashes = @(Get-Content -Raw $hashPath | ConvertFrom-Json)
$hashes += $additionalInputs | ForEach-Object {
  $path = Join-Path $repo $_
  [pscustomobject]@{ path = $_; bytes = (Get-Item -LiteralPath $path).Length; sha256 = (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
}
$hashes | ConvertTo-Json -Depth 4 | Set-Content -Encoding utf8 $hashPath
@(
  '& ./decompiled/agent45-wave2/33-uhc-adapter/SupplementEvidence.ps1',
  '& javap.exe -classpath lunar-original.jar -p -s -c -l -v com.lunarclient.apollo.mods.impl.ModUhcOverlay > evidence/uhc_schema.verbose.javap.txt',
  'Static StreamReader selection of UHC references, adapter/helper/configured-manager bootstrap rows, and UHC declaration/member annotations; no shared index regeneration.'
) | Add-Content -Encoding utf8 (Join-Path $out 'commands.txt')
