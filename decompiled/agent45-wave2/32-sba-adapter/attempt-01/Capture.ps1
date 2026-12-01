$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../../..')).Path
$out = Join-Path $PSScriptRoot 'evidence'
[void](New-Item -ItemType Directory -Force -Path $out)
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$jar = Join-Path $repo 'lunar-original.jar'
$expected = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
if ((Get-FileHash $jar -Algorithm SHA256).Hash.ToLowerInvariant() -ne $expected) { throw 'Original JAR hash changed' }
$owners = [ordered]@{
    sba_schema = 'com/lunarclient/apollo/mods/impl/ModSba'
    apollo_mods = 'com/lunarclient/apollo/mods/Mods'
    adapter = 'com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    skyblock_parent = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RRRHHRIRCHOHIRORRCRCHIROOHCHRO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
    native_base = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
    native_registry = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC'
}
$commands = [System.Collections.Generic.List[string]]::new()
$commands.Add('& "' + $jdk + '/java.exe" -version')
(& "$jdk/java.exe" -version 2>&1 | Out-String) | Set-Content (Join-Path $out 'jdk-version.txt') -Encoding utf8
$probeOut = Join-Path $out 'probe-02'
$commands.Add('& "' + $jdk + '/java.exe" "' + $PSScriptRoot + '/SbaStaticProbe.java" "' + $jar + '" "' + $probeOut + '"')
& "$jdk/java.exe" (Join-Path $PSScriptRoot 'SbaStaticProbe.java') $jar $probeOut | Set-Content (Join-Path $out 'probe-02-stdout.txt') -Encoding utf8
if ($LASTEXITCODE -ne 0) { throw 'Static probe failed' }
foreach ($item in $owners.GetEnumerator()) {
    $commands.Add('& "' + $jdk + '/javap.exe" -classpath "' + $jar + '" -p -s -c -l ' + $item.Value)
    & "$jdk/javap.exe" -classpath $jar -p -s -c -l $item.Value | Set-Content (Join-Path $out ($item.Key + '.javap.txt')) -Encoding utf8
    if ($LASTEXITCODE -ne 0) { throw ('javap failed: ' + $item.Key) }
}
$idx = Join-Path $repo 'fabric-mod/build/deobfuscation/bytecode'
$ref = Join-Path $idx 'references.csv'
$commands.Add('Select-String references.csv for exact ModSba owner; decode only selected CSV rows')
$header = Get-Content $ref -TotalCount 1
$matches = Select-String -Path $ref -SimpleMatch 'com/lunarclient/apollo/mods/impl/ModSba' | ForEach-Object { $_.Line }
@($header) + @($matches) | Set-Content (Join-Path $out 'sba-reference-rows.csv') -Encoding utf8
$commands.Add('Import-Csv module-options.csv | Where-Object moduleId -eq sba')
$optionsPath = Join-Path $repo 'fabric-mod/docs/generated/module-options.csv'
$options = @(Import-Csv $optionsPath | Where-Object { $_.moduleId -eq 'sba' })
if ($options.Count -ne 90) { throw ('Unexpected SBA schema count: ' + $options.Count) }
$options | Export-Csv (Join-Path $out 'sba-options.csv') -NoTypeInformation -Encoding utf8
$owners | ConvertTo-Json | Set-Content (Join-Path $out 'owners.json') -Encoding utf8
$commands | Set-Content (Join-Path $out 'commands.txt') -Encoding utf8
$inputs = @('lunar-original.jar','decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md','fabric-mod/docs/deobfuscation/CORE-SYSTEMS.md','decompiled/agent45-wave2/33-uhc-adapter/REPORT.md','fabric-mod/docs/generated/module-options.csv','fabric-mod/docs/generated/native-module-traces.csv','fabric-mod/docs/generated/deobfuscation-links/module-coverage.csv','fabric-mod/docs/generated/deobfuscation-links/module-constructions.csv','fabric-mod/build/deobfuscation/bytecode/classes.csv','fabric-mod/build/deobfuscation/bytecode/inheritance.csv','fabric-mod/build/deobfuscation/bytecode/methods.csv','fabric-mod/build/deobfuscation/bytecode/references.csv')
foreach ($o in $owners.Values) { $inputs += 'decompiled/render-complete/readable/' + $o + '.java' }
$hashes = foreach ($p in $inputs) {
    $f = Get-Item (Join-Path $repo $p)
    [ordered]@{ path=$p; length=$f.Length; sha256=(Get-FileHash $f.FullName -Algorithm SHA256).Hash.ToLowerInvariant() }
}
$hashes | ConvertTo-Json -Depth 5 | Set-Content (Join-Path $out 'input-hashes.json') -Encoding utf8
[ordered]@{captured_owners=$owners.Count; options=$options.Count; original_jar_sha256=$expected; evidence_directory=$out} | ConvertTo-Json
