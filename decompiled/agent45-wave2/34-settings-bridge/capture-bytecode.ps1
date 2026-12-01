$ErrorActionPreference = 'Stop'
$taskDir = $PSScriptRoot
$repo = (Resolve-Path (Join-Path $taskDir '../../..')).Path
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$jar = Join-Path $repo 'lunar-original.jar'
$proof = Get-Content -Raw -LiteralPath (Join-Path $taskDir 'index-evidence.json') | ConvertFrom-Json
$id = $proof.identities
$webBase = 'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$targets = [ordered]@{
    'bridge-interface' = $id.bridge
    'bridge-holder' = $id.holder
    'options-screen-interface' = $id.screen
    'parent-screen-interface' = $id.parent
    'main-menu-route' = $id.route
    'screen-dispatcher' = "$webBase/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO"
    'main-menu-navigation' = "$webBase/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO"
}
$records = @()
foreach ($target in $targets.GetEnumerator()) {
    $argsForJavap = @('-p', '-c', '-s', '-v', '-classpath', $jar, $target.Value.Replace('/', '.'))
    $output = & $javap @argsForJavap 2>&1
    $exit = $LASTEXITCODE
    $fileName = "$($target.Key).javap.txt"
    $output | Set-Content -Encoding utf8NoBOM -LiteralPath (Join-Path $taskDir $fileName)
    $records += [ordered]@{ executable=$javap; arguments=$argsForJavap; exit_code=$exit; output=$fileName; sha256=(Get-FileHash -Algorithm SHA256 -LiteralPath (Join-Path $taskDir $fileName)).Hash.ToLowerInvariant() }
    if ($exit -ne 0) { throw "javap failed for $($target.Key): $exit" }
}

Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    $entries = @()
    foreach ($target in $targets.GetEnumerator()) {
        $name = "$($target.Value).class"
        $entry = $zip.GetEntry($name)
        if ($null -eq $entry) { throw "Missing original class: $name" }
        $stream = $entry.Open()
        try { $hash = [Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() }
        finally { $stream.Dispose() }
        $expected = @($proof.classes | Where-Object { $_.entry -eq $name })
        $entries += [ordered]@{ entry=$name; bytes=$entry.Length; sha256=$hash; index_sha256= $(if ($expected.Count -eq 1) { $expected[0].sha256 } else { $null }); index_hash_match=$(if ($expected.Count -eq 1) { $expected[0].sha256 -eq $hash } else { $null }) }
    }
    $configEntry = $zip.GetEntry('bridge/bridgeConfig.json')
    $reader = [System.IO.StreamReader]::new($configEntry.Open())
    try { $config = $reader.ReadToEnd() | ConvertFrom-Json }
    finally { $reader.Dispose() }
    $configRecord = [ordered]@{ entry='bridge/bridgeConfig.json'; bridge_count=$config.bridges.Count; contains_factory_interface=($config.bridges -contains $id.bridge); contains_options_screen_interface=($config.bridges -contains $id.screen); role='Configured bridge names only; no provider allocation inferred' }
    $classCount = @($zip.Entries | Where-Object { $_.FullName.EndsWith('.class') }).Count
} finally { $zip.Dispose() }

$sourceHashes = @()
foreach ($target in $targets.GetEnumerator()) {
    $relative = "decompiled/render-complete/readable/$($target.Value).java"
    $sourceHashes += [ordered]@{ path=$relative; sha256=(Get-FileHash -Algorithm SHA256 -LiteralPath (Join-Path $repo $relative)).Hash.ToLowerInvariant() }
}
$version = (& $javap '-version' 2>&1 | Out-String).Trim()
$jarHash = (Get-FileHash -Algorithm SHA256 -LiteralPath $jar).Hash.ToLowerInvariant()
$record = [ordered]@{
    operation='Static javap disassembly and ZIP entry hashing only; no target class loading or execution'
    compiler_invoked=$false
    javap_version=$version
    jar=[ordered]@{ path='lunar-original.jar'; sha256=$jarHash; bytes=(Get-Item -LiteralPath $jar).Length; class_entries=$classCount; matches_index_report=($jarHash -eq '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') }
    commands=$records
    original_entries=$entries
    source_inputs=$sourceHashes
    bridge_config=$configRecord
}
$record | ConvertTo-Json -Depth 10 | Set-Content -Encoding utf8NoBOM -LiteralPath (Join-Path $taskDir 'original-bytecode-evidence.json')
[ordered]@{ javap_version=$version; javap_commands=$records.Count; jar_matches=$record.jar.matches_index_report; indexed_class_hash_checks=@($entries | Where-Object { $null -ne $_.index_hash_match } | ForEach-Object { $_.index_hash_match }); bridge_config=$configRecord } | ConvertTo-Json -Depth 5
