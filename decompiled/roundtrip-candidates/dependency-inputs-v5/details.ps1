$ErrorActionPreference = 'Stop'
$owned = 'decompiled/roundtrip-candidates/dependency-inputs-v5'
if (Test-Path "$owned/detail-command-receipts.json") { throw 'Existing detail receipt: refuse replay' }
$javap = Join-Path (Split-Path (Get-Command javac).Source) 'javap.exe'
$donor = Join-Path $env:USERPROFILE 'Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar'
$expected = 'bb49964cb7458e618545b8981a1ee6b2deb81cf44ce8d79e0ce1eb96aeda12c0'
if ((Get-FileHash -LiteralPath $donor -Algorithm SHA256).Hash.ToLowerInvariant() -ne $expected) { throw 'donor changed' }
$jobs = @(
    @{ label='sentry-buildconfig'; args=@('-p','-constants','-classpath',$donor,'io.sentry.BuildConfig') },
    @{ label='ichor-exact-annotation'; args=@('-v','-p','-classpath',$donor,'com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO') }
)
$receipts = [System.Collections.Generic.List[object]]::new()
foreach ($job in $jobs) {
    $record = [ordered]@{ label=$job.label; executable_name='javap.exe'; arguments=@($job.args | ForEach-Object { if ($_ -eq $donor) { '${USERPROFILE}/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar' } else { $_ } }); supplier_sha256=$expected; started=$true; path_redaction_only=$true }
    $receipts.Add($record)
    ConvertTo-Json -InputObject @($receipts.ToArray()) -Depth 10 | Set-Content "$owned/detail-command-receipts.json" -Encoding utf8NoBOM
    $argsForJob = $job.args
    $lines = & $javap @argsForJob 2>&1
    $record.exit_code = $LASTEXITCODE
    $clean = @($lines | ForEach-Object { $line = $_.ToString(); if ($line.StartsWith('Classfile ')) { 'Classfile ${USERPROFILE}/Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar!/<exact-selected-class>' } else { $line } })
    $clean | Set-Content "$owned/$($job.label).javap.log" -Encoding utf8NoBOM
    $record.output_sha256 = (Get-FileHash "$owned/$($job.label).javap.log" -Algorithm SHA256).Hash.ToLowerInvariant()
    ConvertTo-Json -InputObject @($receipts.ToArray()) -Depth 10 | Set-Content "$owned/detail-command-receipts.json" -Encoding utf8NoBOM
}
$javaHome = Split-Path (Split-Path (Get-Command javac).Source)
$jdkInputs = @('bin/java.exe','bin/javac.exe','bin/javap.exe','lib/modules','release') | ForEach-Object {
    $p = Join-Path $javaHome $_
    @{ path_template = "`${SELECTED_JDK}/$_"; bytes = (Get-Item $p).Length; sha256 = (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
}
@{ schema='dependency-inputs-v5-selected-jdk'; selector='Installed Eclipse Adoptium JDK 25.0.4.7-hotspot selected by PATH'; actual_platform_image_post_measurement_pin=$true; inputs=$jdkInputs } | ConvertTo-Json -Depth 8 | Set-Content "$owned/jdk-inputs.json" -Encoding utf8NoBOM
if ((Get-FileHash -LiteralPath $donor -Algorithm SHA256).Hash.ToLowerInvariant() -ne $expected) { throw 'donor changed after javap' }
$receipts | ForEach-Object { [pscustomobject]@{ label=$_.label; exit_code=$_.exit_code; output_sha256=$_.output_sha256 } } | ConvertTo-Json -Depth 5
