$ErrorActionPreference = 'Stop'
$owned = 'decompiled/roundtrip-candidates/dependency-inputs-v5'
if (Test-Path "$owned/focused-supplier-details.json") { throw 'Existing focused detail result: refuse replay' }
$donor = Join-Path $env:USERPROFILE 'Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar'
$expected = 'bb49964cb7458e618545b8981a1ee6b2deb81cf44ce8d79e0ce1eb96aeda12c0'
if ((Get-FileHash $donor -Algorithm SHA256).Hash.ToLowerInvariant() -ne $expected) { throw 'supplier hash differs' }
$utility = 'com/moonsworth/lunar/ichor/util/RRHICHRIRRRCORIIIOICHIOIROCCRO'
$zip = [System.IO.Compression.ZipFile]::OpenRead($donor)
try {
    $selected = @('io/sentry/BuildConfig.class', "$utility.class")
    $rows = foreach ($name in $selected) {
        $entries = @($zip.Entries | Where-Object FullName -CEQ $name)
        if ($entries.Count -ne 1) { throw "missing or duplicate selected entry: $name" }
        $entry = $entries[0]
        if ($entry.Length -gt 8388608) { throw 'class exceeds bound' }
        $stream = $entry.Open()
        $mem = [System.IO.MemoryStream]::new()
        try { $stream.CopyTo($mem); $bytes = $mem.ToArray() } finally { $stream.Dispose(); $mem.Dispose() }
        if ([Convert]::ToHexString($bytes[0..3]) -cne 'CAFEBABE') { throw 'class magic differs' }
        @{ entry=$name; bytes=$bytes.Length; class_sha256=([Convert]::ToHexString([System.Security.Cryptography.SHA256]::HashData($bytes))).ToLowerInvariant(); class_major=(256*[int]$bytes[6]+[int]$bytes[7]); exact_entry_count=$entries.Count }
    }
} finally { $zip.Dispose() }
$javap = Join-Path (Split-Path (Get-Command javac).Source) 'javap.exe'
@{ label='ichor-meta-annotation-only'; executable_name='javap.exe'; args=@('-v','-p','-classpath','${USERPROFILE}/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar',$utility.Replace('/','.')); archive_sha256=$expected; started=$true } | ConvertTo-Json -Depth 6 | Set-Content "$owned/ichor-meta-command.json" -Encoding utf8NoBOM
$lines = & $javap -v -p -classpath $donor $utility.Replace('/','.') 2>&1
$exit = $LASTEXITCODE
$clean = @($lines | ForEach-Object { $line=$_.ToString(); if ($line.StartsWith('Classfile ')) { 'Classfile ${USERPROFILE}/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar!/<exact-selected-meta-annotation>' } else { $line } })
$clean | Set-Content "$owned/ichor-meta-annotation.javap.log" -Encoding utf8NoBOM
$record=Get-Content "$owned/ichor-meta-command.json" -Raw | ConvertFrom-Json -AsHashtable
$record.exit_code=$exit
$record.output_sha256=(Get-FileHash "$owned/ichor-meta-annotation.javap.log" -Algorithm SHA256).Hash.ToLowerInvariant()
$record.path_redaction_only=$true
$record | ConvertTo-Json -Depth 6 | Set-Content "$owned/ichor-meta-command.json" -Encoding utf8NoBOM
if ($exit -ne 0) { throw 'focused utility javap failed' }
if ((Get-FileHash $donor -Algorithm SHA256).Hash.ToLowerInvariant() -ne $expected) { throw 'supplier changed' }
@{ schema='dependency-inputs-v5-focused-supplier-details'; path_template='${USERPROFILE}/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar'; archive_sha256=$expected; archive_after_sha256=$expected; selected_classes=@($rows); sentry_version=@{value='7.18.1'; evidence='sentry-buildconfig.javap.log'; kind='io.sentry.BuildConfig.VERSION_NAME constant from the selected archive; not original build version proof'}; ichor_annotation_defaults=@{value=@(); min=-1; max=-1; inverted=$false; onReturn=$false}; ichor_annotation_retention='RUNTIME'; supplementary_annotation_owner=$utility; recursive_closure_performed=$false; limit='Main supplier expansion deliberately left annotation payloads opaque. This focused observation adds the exact ichor meta-annotation and its javap evidence only.' } | ConvertTo-Json -Depth 10 | Set-Content "$owned/focused-supplier-details.json" -Encoding utf8NoBOM
@{exit_code=$exit; selected_classes=@($rows)} | ConvertTo-Json -Depth 6
