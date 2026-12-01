$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$out = Join-Path $PSScriptRoot 'evidence'
if (Test-Path $out) { throw 'Evidence already exists; use a new attempt directory.' }
[void][IO.Directory]::CreateDirectory($out)
$jar = Join-Path $repo 'lunar-original.jar'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$p = 'com/moonsworth/lunar/client'
$m = "$p/OHICCRROROHOORIOHHOIHIHHIRCOHC"
$parent = "$m/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CORCRIRHROCICICHRHCIRCIHRHCIIO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
$hud = "$parent/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
$event = "$p/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC"
$owners = [ordered]@{
  parent = $parent
  inventory_hud = $hud
  inventory_hud_renderer = $hud + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
  native_module_base = "$m/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
  event_support = "$m/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC"
  shared_hud_renderer = "$m/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
  hud_contract = "$m/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI"
  refresh_event = $event
}
$inputs = @(
  'lunar-original.jar',
  'decompiled/agent45-wave2/README.md',
  'fabric-mod/docs/deobfuscation/README.md',
  'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md',
  'fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md',
  'fabric-mod/docs/generated/native-module-traces.csv',
  'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv',
  'fabric-mod/docs/generated/lambda-links/invokedynamic-sites.csv',
  'fabric-mod/build/deobfuscation/bytecode/references.csv'
)
$sourceOwners = @($owners.Values | Where-Object { -not $_.Contains('$') })
foreach ($owner in $sourceOwners) { $inputs += "decompiled/render-complete/readable/$owner.java" }
$pins = @($inputs | ForEach-Object {
  $file = Join-Path $repo $_
  [pscustomobject]@{ path = $_; bytes = (Get-Item -LiteralPath $file).Length; sha256 = (Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash.ToLowerInvariant(); timing = 'after orientation reads, before disassembly/extraction' }
})
$pins += [pscustomobject]@{ path = $javap; bytes = (Get-Item -LiteralPath $javap).Length; sha256 = (Get-FileHash -LiteralPath $javap -Algorithm SHA256).Hash.ToLowerInvariant(); timing = 'before disassembly' }
$pins | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $out 'input-pins.json') -Encoding utf8
$owners | ConvertTo-Json | Set-Content -LiteralPath (Join-Path $out 'owners.json') -Encoding utf8
$receipts = @()
$versionOutput = (& $javap -version 2>&1 | Out-String)
$versionExit = $LASTEXITCODE
$receipts += [pscustomobject]@{ command = @($javap, '-version'); exitCode = $versionExit; output = $versionOutput.Trim() }
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
$classes = @()
try {
  foreach ($item in $owners.GetEnumerator()) {
    $entry = $zip.GetEntry($item.Value + '.class')
    if ($null -eq $entry) { throw "Missing original entry: $($item.Value)" }
    $stream = $entry.Open()
    $sha = [Security.Cryptography.SHA256]::Create()
    try { $hash = [Convert]::ToHexString($sha.ComputeHash($stream)).ToLowerInvariant() } finally { $sha.Dispose(); $stream.Dispose() }
    $classes += [pscustomobject]@{ label = $item.Key; entry = $entry.FullName; bytes = $entry.Length; sha256 = $hash }
    $argv = @('-classpath', $jar, '-p', '-c', '-s', '-v', $item.Value.Replace('/', '.'))
    $started = [DateTimeOffset]::Now.ToString('o')
    $text = (& $javap @argv 2>&1 | Out-String -Width 2000)
    $exit = $LASTEXITCODE
    $dest = Join-Path $out ($item.Key + '.javap.txt')
    [IO.File]::WriteAllText($dest, $text, [Text.UTF8Encoding]::new($false))
    $receipts += [pscustomobject]@{ command = @($javap) + $argv; started = $started; ended = [DateTimeOffset]::Now.ToString('o'); exitCode = $exit; output = 'evidence/' + $item.Key + '.javap.txt'; staticOnly = $true }
    if ($exit -ne 0) { throw "javap failed for $($item.Key): $exit" }
  }
} finally { $zip.Dispose() }
$classes | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $out 'original-classes.json') -Encoding utf8
$receipts | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $out 'commands.json') -Encoding utf8
$sourceDir = Join-Path $out 'sources'
[void][IO.Directory]::CreateDirectory($sourceDir)
foreach ($item in $owners.GetEnumerator()) {
  if ($item.Value.Contains('$')) { continue }
  Copy-Item -LiteralPath (Join-Path $repo "decompiled/render-complete/readable/$($item.Value).java") -Destination (Join-Path $sourceDir ($item.Key + '.java'))
}
$refFile = Join-Path $repo 'fabric-mod/build/deobfuscation/bytecode/references.csv'
$header = Get-Content -LiteralPath $refFile -TotalCount 1
$eventLines = @(Select-String -LiteralPath $refFile -SimpleMatch -Pattern (',' + '"' + $event + '",') | ForEach-Object { $_.Line })
@($header) + $eventLines | Set-Content -LiteralPath (Join-Path $out 'refresh-event-reference-census.csv') -Encoding utf8
$eventRows = @(@($header) + $eventLines | ConvertFrom-Csv)
$eventSummary = [ordered]@{ event = $event; totalTargetRows = $eventRows.Count; countsByKind = @($eventRows | Group-Object kind | ForEach-Object { @{ kind = $_.Name; count = $_.Count } }); explicitConstructionRows = @($eventRows | Where-Object { $_.opcode -eq 'new' -or ($_.target_name -eq '<init>' -and $_.source_class -ne $event) }); limitation = 'Exact symbolic target-owner rows in the saved main-JAR index only. Reflection, external version jars, and runtime producers are not excluded.' }
$eventSummary | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $out 'refresh-event-producer-boundary.json') -Encoding utf8
foreach ($csvName in @('event-registration-flow/registration-sites.csv', 'lambda-links/invokedynamic-sites.csv')) {
  $csv = Join-Path $repo ('fabric-mod/docs/generated/' + $csvName)
  $csvHeader = Get-Content -LiteralPath $csv -TotalCount 1
  $lines = @(Select-String -LiteralPath $csv -SimpleMatch -Pattern ($hud + '.class"') | ForEach-Object { $_.Line })
  @($csvHeader) + $lines | Set-Content -LiteralPath (Join-Path $out ([IO.Path]::GetFileName($csv))) -Encoding utf8
}
$after = @($pins | ForEach-Object {
  $file = if ([IO.Path]::IsPathRooted($_.path)) { $_.path } else { Join-Path $repo $_.path }
  $newHash = (Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash.ToLowerInvariant()
  [pscustomobject]@{ path = $_.path; before = $_.sha256; after = $newHash; unchanged = $_.sha256 -eq $newHash }
})
$after | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath (Join-Path $out 'protected-readback.json') -Encoding utf8
if (@($after | Where-Object { -not $_.unchanged }).Count) { throw 'Consumed input changed.' }
Write-Output (@{ originalClassesDisassembled = $classes.Count; allJavapExitZero = @($receipts | Where-Object { $_.exitCode -ne 0 }).Count -eq 0; eventTargetReferenceRows = $eventRows.Count; explicitEventConstructionRows = $eventSummary.explicitConstructionRows.Count; protectedInputsUnchanged = $after.Count } | ConvertTo-Json)
