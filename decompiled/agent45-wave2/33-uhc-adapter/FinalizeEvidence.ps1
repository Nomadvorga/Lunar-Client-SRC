$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$out = Join-Path $PSScriptRoot 'evidence'
$result = Get-Content -Raw (Join-Path $PSScriptRoot 'result.json') | ConvertFrom-Json
$checks = [System.Collections.Generic.List[object]]::new()
function Check([string] $name, [bool] $ok) {
  $checks.Add([pscustomobject]@{ name = $name; passed = $ok })
  if (!$ok) { throw "Evidence validation failed: $name" }
}
Check 'unmatched_ownership_flags' ($result.native_match_status -eq 'UNMATCHED' -and $null -eq $result.native_owner -and !$result.runtimeOwnershipProven -and !$result.behavioralReviewCompleted)
Check 'original_jar_hash' ((Get-FileHash (Join-Path $repo 'lunar-original.jar') -Algorithm SHA256).Hash.ToLowerInvariant() -eq $result.original_jar.sha256)
Check 'complete_constant_pool_scan' ((Get-Content -Raw (Join-Path $out 'constant-pool-summary.txt')).Trim() -eq 'classes=17432 failures=0 matching_cp_rows=11')
$hits = @(Import-Csv (Join-Path $out 'constant-pool-hits.csv'))
Check 'pool_rows_and_classes' ($hits.Count -eq 11 -and @($hits.class_entry | Sort-Object -Unique).Count -eq 5)
$referenceRows = @(Import-Csv (Join-Path $out 'uhc-reference-rows.csv'))
$external = @($referenceRows | Where-Object source_class -ne 'com/lunarclient/apollo/mods/impl/ModUhcOverlay')
Check 'reference_count' ($referenceRows.Count -eq 97 -and $external.Count -eq 1)
Check 'only_external_reference_is_schema_class_literal' ($external[0].source_class -eq 'com/lunarclient/apollo/mods/Mods' -and $external[0].source_method -eq '<clinit>' -and $external[0].offset -eq '548' -and $external[0].kind -eq 'class_literal')
$bootstraps = @(Import-Csv (Join-Path $out 'selected-bootstrap-rows.csv'))
Check 'bootstrap_row_count' ($bootstraps.Count -eq 132)
$c = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$adapterOwner = "com/moonsworth/lunar/client/$c/$c/$c/$c/$c"
$binding = @($bootstraps | Where-Object { $_.source_class -eq $adapterOwner -and $_.bootstrap_index -eq '13' -and $_.argument_index -eq '1' })
Check 'native_filter_bootstrap_binding' ($binding.Count -eq 1 -and $binding[0].target_name -eq 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' -and $binding[0].handle_kind -eq 'invokeStatic')
$anchors = @(
  @('runtime_manager.javap.txt', '189: invokespecial #223'),
  @('runtime_adapter.javap.txt', '21: invokevirtual #160'),
  @('runtime_adapter.javap.txt', '13: invokevirtual #97'),
  @('apollo_loader.javap.txt', '141: invokevirtual #31'),
  @('options_impl.javap.txt', '86: invokeinterface #85'),
  @('configured_manager.javap.txt', '11: invokeinterface #96'),
  @('native_registry.javap.txt', '1172: invokespecial #280'),
  @('item_customizer.javap.txt', 'String ITEM_CUSTOMIZER'),
  @('item_customizer.javap.txt', 'String UhcOverlay'),
  @('uhc_schema.verbose.javap.txt', 'SHA-256 checksum 9cc10fd734e1b4983dfe731a98b0c9fef4238f6f9f2a0850c47536fda28e24fe')
)
foreach ($anchor in $anchors) {
  Check ("retained_anchor:" + $anchor[0] + ':' + $anchor[1]) ((Get-Content -Raw (Join-Path $out $anchor[0])).Contains($anchor[1]))
}
Check 'input_hash_count' (@(Get-Content -Raw (Join-Path $out 'input-hashes.json') | ConvertFrom-Json).Count -eq 30)
Check 'class_annotation_count' (@(Import-Csv (Join-Path $out 'uhc-class-annotations.csv')).Count -eq 1)
Check 'member_annotation_count' (@(Import-Csv (Join-Path $out 'uhc-member-annotations.csv')).Count -eq 6)
$actual = @(Get-ChildItem -File -Recurse $PSScriptRoot | ForEach-Object { [IO.Path]::GetRelativePath($PSScriptRoot, $_.FullName).Replace('\', '/') })
$expected = @($result.changed_files | Where-Object { $_ -ne 'evidence/verification.json' -and $_ -ne 'evidence/artifact-manifest.json' })
$actual = @($actual | Where-Object { $_ -ne 'evidence/verification.json' -and $_ -ne 'evidence/artifact-manifest.json' })
Check 'exact_owned_file_inventory' (@(Compare-Object ($expected | Sort-Object) ($actual | Sort-Object)).Count -eq 0)
@{ status = 'PASS'; target_classes_executed = $false; runtime_behavior_tested = $false; checks = $checks.ToArray() } | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 (Join-Path $out 'verification.json')
Add-Content -Encoding utf8 (Join-Path $out 'commands.txt') '& ./decompiled/agent45-wave2/33-uhc-adapter/FinalizeEvidence.ps1 (static retained-evidence validation, original JAR hash, JSON/file inventory, artifact hashes)'
Get-ChildItem -File -Recurse $PSScriptRoot | Where-Object Name -ne 'artifact-manifest.json' | Sort-Object FullName | ForEach-Object {
  [pscustomobject]@{
    path = [IO.Path]::GetRelativePath($PSScriptRoot, $_.FullName).Replace('\', '/')
    bytes = $_.Length
    sha256 = (Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant()
  }
} | ConvertTo-Json -Depth 4 | Set-Content -Encoding utf8 (Join-Path $out 'artifact-manifest.json')
Write-Output "PASS: $($checks.Count) static evidence checks; $($result.changed_files.Count) owned files; ownership remains UNMATCHED."
