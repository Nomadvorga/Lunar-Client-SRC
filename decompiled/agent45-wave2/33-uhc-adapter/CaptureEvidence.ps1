$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$jar = Join-Path $repo 'lunar-original.jar'
$out = Join-Path $PSScriptRoot 'evidence'
New-Item -ItemType Directory -Force -Path $out | Out-Null
$c = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$o = 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$a = "com.moonsworth.lunar.client.$c"
$adapterPackage = "$a.$c.$c.$c"
$nativePackage = 'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC'
$managerPackage = 'com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI'
$migrationPackage = "com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.$c.$c"
$targets = [ordered]@{
  apollo_mods = 'com.lunarclient.apollo.mods.Mods'
  apollo_loader = 'com.lunarclient.apollo.mods.ApolloModsManager'
  apollo_container = 'com.lunarclient.apollo.mods.ApolloModsManager$Container'
  uhc_schema = 'com.lunarclient.apollo.mods.impl.ModUhcOverlay'
  mod_setting_contract = 'com.lunarclient.apollo.module.modsetting.ModSettingModule'
  runtime_manager = "$a.$o"
  runtime_adapter = "$adapterPackage.$c"
  status_helper = "$adapterPackage.$o"
  runtime_base = "$a.$c.$c"
  client_options = "$a.$o.$c"
  options_impl = 'com.lunarclient.apollo.option.OptionsImpl'
  native_registry = "$managerPackage.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CCIHRCIHIIRIRCCRORROORHRRRICCC"
  configured_manager = "$managerPackage.$c"
  native_manager_base = "$managerPackage.$o"
  native_contract = "$nativePackage.CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
  item_customizer = "$nativePackage.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
  migration_move = "$migrationPackage.CRIHCRIRROOHHOHCCHOCIICHHIRRHR"
  migration_scales = "$migrationPackage.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH"
}
& "$jdk/javap.exe" -version | Set-Content -Encoding utf8 (Join-Path $out 'javap-version.txt')
& "$jdk/java.exe" '-Xmx512m' (Join-Path $PSScriptRoot 'ConstantPoolProbe.java') $jar (Join-Path $out 'constant-pool-hits.csv') 2>&1 | Set-Content -Encoding utf8 (Join-Path $out 'constant-pool-summary.txt')
if ($LASTEXITCODE -ne 0) { throw 'ConstantPoolProbe failed' }
$commands = [System.Collections.Generic.List[string]]::new()
$commands.Add('& javap.exe -version')
$commands.Add('& java.exe -Xmx512m decompiled/agent45-wave2/33-uhc-adapter/ConstantPoolProbe.java lunar-original.jar decompiled/agent45-wave2/33-uhc-adapter/evidence/constant-pool-hits.csv')
foreach ($entry in $targets.GetEnumerator()) {
  $dest = Join-Path $out ($entry.Key + '.javap.txt')
  & "$jdk/javap.exe" -classpath $jar -p -s -c -l $entry.Value 2>&1 | Set-Content -Encoding utf8 $dest
  if ($LASTEXITCODE -ne 0) { throw "javap failed: $($entry.Value)" }
  $commands.Add("& javap.exe -classpath lunar-original.jar -p -s -c -l '$($entry.Value)' > evidence/$($entry.Key).javap.txt")
}
$commands | Set-Content -Encoding utf8 (Join-Path $out 'commands.txt')
$inputs = @('lunar-original.jar', 'decompiled/agent45-wave2/README.md', 'fabric-mod/docs/deobfuscation/README.md',
  'fabric-mod/docs/deobfuscation/CORE-SYSTEMS.md', 'fabric-mod/docs/generated/native-module-traces.csv',
  'fabric-mod/docs/generated/deobfuscation-links/module-coverage.csv',
  'fabric-mod/build/deobfuscation/bytecode/references.csv', 'fabric-mod/build/deobfuscation/bytecode/methods.csv')
$inputs += $targets.Values | ForEach-Object { 'decompiled/render-complete/readable/' + $_.Replace('.', '/').Split('$')[0] + '.java' } | Sort-Object -Unique
$inputs | ForEach-Object {
  $path = Join-Path $repo $_
  if (Test-Path -LiteralPath $path) {
    [pscustomobject]@{ path = $_; bytes = (Get-Item -LiteralPath $path).Length; sha256 = (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
  }
} | ConvertTo-Json -Depth 4 | Set-Content -Encoding utf8 (Join-Path $out 'input-hashes.json')
Write-Output "Captured $($targets.Count) original-JAR disassemblies and full constant-pool probe into $out"
