$ErrorActionPreference = 'Stop'
$started = [DateTimeOffset]::Now.ToString('o')
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$evidence = Join-Path $PSScriptRoot 'evidence'
$resultPath = Join-Path $PSScriptRoot 'result.json'
if (Test-Path -LiteralPath $resultPath) { throw 'A finalized result already exists; inspect it rather than overwriting.' }
$methodPath = Join-Path $evidence 'method-evidence.json'
$methods = @(Get-Content -LiteralPath $methodPath -Raw | ConvertFrom-Json)
$rangeBefore = (Get-FileHash -LiteralPath $methodPath -Algorithm SHA256).Hash.ToLowerInvariant()
$corrections = @()
foreach ($method in $methods) {
  if ($method.javap_lines.Count -eq 3 -and $method.javap_lines[2] -eq 1) {
    $before = @($method.javap_lines)
    $method.javap_lines = @([int]$before[0], ([int]$before[1] + 1))
    $corrections += @{ method = $method.id; before = $before; after = $method.javap_lines }
  }
}
$methods | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath $methodPath -Encoding utf8
@{ reason = 'Correct derived line-range serialization only; original disassembly and instruction offsets untouched.'; corrected_records = $corrections.Count; records = $corrections; before_sha256 = $rangeBefore; after_sha256 = (Get-FileHash -LiteralPath $methodPath -Algorithm SHA256).Hash.ToLowerInvariant(); analyzer_source_corrected = $true } | ConvertTo-Json -Depth 7 | Set-Content -LiteralPath (Join-Path $evidence 'method-range-correction.json') -Encoding utf8
$byId = @{}
foreach ($method in $methods) { $byId[$method.id] = $method }
function Method-Reference {
  param([string]$Id, [int[]]$Offsets)
  $m = $byId[$Id]
  if ($null -eq $m) { throw "Unknown method $Id" }
  foreach ($pc in $Offsets) { if (@($m.instructions | Where-Object { $_.offset -eq $pc }).Count -ne 1) { throw "Missing PC $pc in $Id" } }
  return [ordered]@{ method_id = $Id; owner = $m.owner; name = $m.name; descriptor = $m.descriptor; bytecode_offsets = $Offsets; disassembly = $m.javap; javap_lines = $m.javap_lines; source = $m.source; source_lines = $m.source_lines; source_snapshot = $m.source_snapshot }
}
function Finding {
  param([string]$Id, [string]$Conclusion, [object[]]$References)
  return [ordered]@{ id = $Id; conclusion = $Conclusion; confidence = 'HIGH_STATIC_ORIGINAL_CODE'; runtime_execution_proven = $false; references = $References }
}
$findings = @(
  (Finding 'parent-child-ownership' 'INVENTORY_MOD constructs/stores INVENTORY_HUD as a separate child; its parent cursor-timeout callback is separate.' @((Method-Reference 'parent-constructor' @(48,51,116,121)), (Method-Reference 'parent-children' @(16))))
  (Finding 'captured-refresh-receiver' 'Child constructor loads the exact event class and this child, creates a capturing Runnable at PC 171, and registers at PC 176. Bootstrap 0 points to the child refresh ()V. The binding itself was already indexed; this report corroborates it.' @((Method-Reference 'hud-constructor' @(126,128,131,144,147,160,163,168,170,171,176)), (Method-Reference 'hud-refresh' @(0,142))))
  (Finding 'default-priority-and-event-discard' 'Inherited Runnable registration supplies priority 100 and adapts to Consumer; the synthetic adapter only invokes Runnable.run() and ignores its event parameter.' @((Method-Reference 'runnable-default-priority' @(3,5)), (Method-Reference 'runnable-consumer-adapter' @(17,22,23)), (Method-Reference 'runnable-invoke-body' @(0,1,6))))
  (Finding 'conditional-listener-lifecycle' 'Support stores class/priority/Consumer and registers immediately only when active; conditional activation and deactivation paths register and remove the stored callback, with recursive parent gating.' @((Method-Reference 'lifecycle-store' @(11,14,21,24,33)), (Method-Reference 'lifecycle-update' @(23,64,73,80)), (Method-Reference 'lifecycle-parent-gate' @(46,51)), (Method-Reference 'lifecycle-register' @(86)), (Method-Reference 'lifecycle-unregister' @(78))))
  (Finding 'main-list-to-cache-slot' 'Refresh reads mainInventory indices starting at 9, normalizes null/empty/count<1, and stores the same reference at cache[i-9]. The cache has 27 entries; no size clamp or non-null-path tail clearing is present.' @((Method-Reference 'hud-constructor' @(126,128,131)), (Method-Reference 'hud-refresh' @(34,39,57,65,68,73,78,83,97,106,115,124,126,133))))
  (Finding 'cache-to-item-render-arguments' 'Renderer reads cache[j], rechecks null/empty/count, computes j%9 and j/9, scales (2,2,1), translates (1+column*17.75,0.5+row*18,0), and invokes item rendering with current context, cached stack, 0,0,true. The item matrix pop has a catch-all path.' @((Method-Reference 'renderer-draw' @(1,24,450,461,487,497,507,528,535,543,568,588,593,595,597,598,599,600,617,623,627,632))))
  (Finding 'visibility-dimensions' 'Visibility is incomingBoolean || showEmpty || !empty; dimensions are 0x0 when false and 320x107 when true. showEmpty constructor default is true; loaded value is unknown.' @((Method-Reference 'hud-constructor' @(22)), (Method-Reference 'renderer-constructor' @(0)), (Method-Reference 'renderer-visibility' @(1,17,27,43,53))))
  (Finding 'shared-render-handoff' 'Shared enabled-child selection conditionally reaches a helper passing the render event, resolved component x/y, and incoming boolean into the HUD draw contract after component scale and viewport dimensions.' @((Method-Reference 'shared-child-predicate' @(1,54,66)), (Method-Reference 'shared-draw-handoff' @(6,23,35,43,49,55))))
)
$pins = @(Get-Content -LiteralPath (Join-Path $evidence 'input-pins.json') -Raw | ConvertFrom-Json)
$extraPins = @(Get-Content -LiteralPath (Join-Path $evidence 'supplemental-input-pins.json') -Raw | ConvertFrom-Json)
$jarPin = @($pins | Where-Object { $_.path -eq 'lunar-original.jar' })[0]
$checks = @(Get-Content -LiteralPath (Join-Path $evidence 'static-checks.json') -Raw | ConvertFrom-Json)
$boundary = Get-Content -LiteralPath (Join-Path $evidence 'refresh-event-producer-boundary-v2.json') -Raw | ConvertFrom-Json
$classes = @(Get-Content -LiteralPath (Join-Path $evidence 'original-classes.json') -Raw | ConvertFrom-Json)
$prefix = 'decompiled/agent45-wave2/17-inventory-flow/'
function Relative-OwnedPath { param([string]$Path); return $prefix + [IO.Path]::GetRelativePath($PSScriptRoot, $Path).Replace('\', '/') }
$futurePaths = @('result.json','evidence/delivery-protected-readback.json','evidence/final-verification.json','evidence/finalization-command.json','evidence/artifact-manifest.json')
$changed = @(@(Get-ChildItem -LiteralPath $PSScriptRoot -File -Recurse | ForEach-Object { Relative-OwnedPath $_.FullName }) + @($futurePaths | ForEach-Object { $prefix + $_ }) | Sort-Object -Unique)
$result = [ordered]@{
  schema_version = 1; task = 17; status = 'COMPLETED_WITH_RUNTIME_UNKNOWNS'; new_proof_obtained = $true
  owned_directory = $prefix.TrimEnd('/'); focus = 'INVENTORY_MOD child INVENTORY_HUD refresh/cache/render argument flow'
  original_jar = @{ path = $jarPin.path; bytes = $jarPin.bytes; sha256 = $jarPin.sha256 }
  report = $prefix + 'REPORT.md'; changed_files = $changed
  proof_scope = 'Static original-JAR Code/bootstrap evidence with source and pre-existing index corroboration; no target execution.'
  baseline = @(
    @{ path = 'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md'; lines = @(61,68,99,108); relation = 'Parent cursor and sibling item-tracker behavior remain open.' }
    @{ path = 'fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md'; lines = @(98,109); relation = 'Common selection/render route was already reviewed; this result extends to concrete inventory arguments and inherited priority.' }
    @{ path = 'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv'; line = 219; relation = 'Child constructor PC 176 binding already present as PROVEN_STATIC_ARGUMENT_BINDING, not counted as newly discovered.' }
  )
  findings = $findings
  producer_boundary = @{ evidence = 'evidence/refresh-event-producer-boundary-v2.json'; status = $boundary.status; exact_target_rows = $boundary.exact_target_rows; excluded_source_only_rows = $boundary.excluded_source_only_rows; explicit_construction_rows = @($boundary.explicit_construction_rows).Count; emitter_resolved = $false; cadence_resolved = $false }
  measurements = @{ original_class_disassemblies = $classes.Count; selected_method_records = $methods.Count; static_checks_passed = @($checks | Where-Object passed).Count; static_checks_failed = @($checks | Where-Object { -not $_.passed }).Count; initially_pinned_inputs = $pins.Count; supplemental_pinned_inputs = $extraPins.Count; exact_event_target_references = $boundary.exact_target_rows; class_literal_references = 125; field_read_references = 20; explicit_event_construction_targets = 0 }
  commands_actually_run = @(
    @{ command = "& './decompiled/agent45-wave2/17-inventory-flow/collect.ps1'"; receipt = 'evidence/commands.json'; detail = 'Receipt expands javap -version and all eight exact class invocations.' }
    @{ command = "& './decompiled/agent45-wave2/17-inventory-flow/analyze.ps1'"; receipt = 'evidence/analysis-command.json' }
    @{ command = "& './decompiled/agent45-wave2/17-inventory-flow/finalize.ps1'"; receipt = 'evidence/finalization-command.json' }
  )
  evidence = @('evidence/owners.json','evidence/original-classes.json','evidence/input-pins.json','evidence/supplemental-input-pins.json','evidence/method-evidence.json','evidence/registration-sites.csv','evidence/invokedynamic-sites.csv','evidence/refresh-event-target-census.csv','evidence/refresh-event-excluded-source-rows.csv','evidence/refresh-event-producer-boundary-v2.json','evidence/bytecode-index-report.json','evidence/static-checks.json','evidence/method-range-correction.json','evidence/delivery-protected-readback.json','evidence/final-verification.json','evidence/artifact-manifest.json')
  corrections = @(
    @{ old = 'evidence/refresh-event-producer-boundary.json'; current = 'evidence/refresh-event-producer-boundary-v2.json'; reason = '146 textual candidates include one source-only constructor row; corrected exact target count is 145. Zero explicit target construction remains.' }
    @{ artifact = 'evidence/method-evidence.json'; receipt = 'evidence/method-range-correction.json'; reason = 'Correct three-integer line endpoint serialization to two endpoints; original instructions/disassemblies unchanged.' }
  )
  runtime = @{ invocation_proven = $false; event_registration_observed = $false; activation_proven = $false; delivery_proven = $false; runtime_ownership_proven = $false; teardown_observed = $false; cadence_proven = $false; framebuffer_parity_proven = $false }
  limitations = @(
    'No emitter/cadence established; negative construction census covers exact symbolic operands in the matching complete main-JAR index only.'
    'Reflection, native/generic construction, event reuse, external/version artifacts, and other dispatch mechanisms are not excluded.'
    'Main-list size 36 is not proven; shorter lists can retain unwritten cached tails and larger lists can reach an out-of-bounds store. Runtime occurrence is unknown.'
    'Repeated provider consistency, null main-list behavior, threading/mutation and refresh/render ordering are not resolved.'
    'Loaded settings, bridge final-boolean semantics, actual activation/teardown, world/disable cache cleanup, parent cursor behavior and sibling item diff/count behavior remain unresolved.'
    'No target execution, Fabric hook mapping, source recovery, compilation, strict bytecode comparison or whole-client readiness claim.'
  )
  safety_scope = @{ all_writes_owned = $true; shared_files_written = @(); network_used = $false; nested_agents_used = $false; target_executed = $false; commits = 0; pushes = 0; armorstatus_recovery_attempted = $false }
  next_action = 'Inspect separately supplied version-specific bridge/injection artifacts for the exact event producer/dispatch boundary, then prove inventory provider shape/stability and refresh/render ordering.'
}
$result | ConvertTo-Json -Depth 15 | Set-Content -LiteralPath $resultPath -Encoding utf8

$verification = [Collections.Generic.List[object]]::new()
function Verify { param([string]$Id, [bool]$Passed, [string]$Detail); $verification.Add([pscustomobject]@{ id = $Id; passed = $Passed; detail = $Detail }) }
foreach ($method in $methods) {
  $lines = [IO.File]::ReadAllLines((Join-Path $PSScriptRoot $method.javap))
  $valid = $method.javap_lines.Count -eq 2 -and $method.javap_lines[0] -ge 1 -and $method.javap_lines[1] -le $lines.Length
  if ($valid) { $valid = $lines[$method.javap_lines[0] - 1].Trim() -eq $method.declaration -and $lines[$method.javap_lines[0]].Trim() -eq ('descriptor: ' + $method.descriptor) }
  $source = [IO.File]::ReadAllLines((Join-Path $repo $method.source))
  $valid = $valid -and $method.source_lines.Count -eq 2 -and $method.source_lines[0] -ge 1 -and $method.source_lines[1] -le $source.Length
  Verify ('method-' + $method.id) $valid 'Full declaration/descriptor and two-endpoint original source/disassembly ranges verified.'
}
$protected = @(@($pins) + @($extraPins) | ForEach-Object {
  $path = if ([IO.Path]::IsPathRooted($_.path)) { $_.path } else { Join-Path $repo $_.path }
  $hash = (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()
  [pscustomobject]@{ path = $_.path; before = $_.sha256; after = $hash; unchanged = $hash -eq $_.sha256 }
})
$protected | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $evidence 'delivery-protected-readback.json') -Encoding utf8
Verify 'current-protected-inputs' (@($protected | Where-Object { -not $_.unchanged }).Count -eq 0 -and $protected.Count -eq 18) 'All 18 consumed, pinned input files match.'
$owners = Get-Content -LiteralPath (Join-Path $evidence 'owners.json') -Raw | ConvertFrom-Json -AsHashtable
foreach ($snapshot in Get-ChildItem -LiteralPath (Join-Path $evidence 'sources') -File) {
  $original = Join-Path $repo ('decompiled/render-complete/readable/' + $owners[$snapshot.BaseName] + '.java')
  Verify ('source-copy-' + $snapshot.BaseName) ((Get-FileHash -LiteralPath $original -Algorithm SHA256).Hash -eq (Get-FileHash -LiteralPath $snapshot.FullName -Algorithm SHA256).Hash) 'Source snapshot matches original input bytes.'
}
$rows = @(Import-Csv -LiteralPath (Join-Path $evidence 'refresh-event-target-census.csv'))
Verify 'exact-target-census' ($rows.Count -eq 145 -and @($rows | Where-Object { $_.target_owner -cne $owners['refresh_event'] }).Count -eq 0 -and @($rows | Where-Object { $_.opcode -eq 'new' -or ($_.kind -eq 'invoke' -and $_.target_name -eq '<init>') }).Count -eq 0) '145 exact target-owner rows and no explicit constructor/new target.'
Verify 'static-assertions' ($checks.Count -eq 33 -and @($checks | Where-Object { -not $_.passed }).Count -eq 0) 'All 33 saved static assertions passed.'
$parsedResult = Get-Content -LiteralPath $resultPath -Raw | ConvertFrom-Json
Verify 'result-readback' ($parsedResult.task -eq 17 -and $parsedResult.findings.Count -eq 8 -and $parsedResult.status -eq 'COMPLETED_WITH_RUNTIME_UNKNOWNS' -and -not $parsedResult.runtime.delivery_proven) 'Result reparsed with eight findings and runtime limits intact.'
$jsonFiles = @(Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File -Filter '*.json')
foreach ($json in $jsonFiles) { $null = Get-Content -LiteralPath $json.FullName -Raw | ConvertFrom-Json }
Verify 'json-parse' $true ("Parsed {0} existing JSON artifacts before final receipts." -f $jsonFiles.Count)
$failed = @($verification | Where-Object { -not $_.passed })
@{ status = $(if ($failed.Count) { 'FAIL' } else { 'PASS' }); checks_passed = $verification.Count - $failed.Count; checks_failed = $failed.Count; checks = $verification.ToArray(); static_only = $true } | ConvertTo-Json -Depth 9 | Set-Content -LiteralPath (Join-Path $evidence 'final-verification.json') -Encoding utf8
if ($failed.Count) { $failed | ConvertTo-Json; throw 'Final verification failed; inspect saved evidence.' }
@{ command = "& './decompiled/agent45-wave2/17-inventory-flow/finalize.ps1'"; started = $started; ended = [DateTimeOffset]::Now.ToString('o'); verification_status = 'PASS'; target_executed = $false; corrected_method_range_records = $corrections.Count; checks_passed = $verification.Count; checks_failed = 0; note = 'Manifest and result inventory are additionally checked before this process returns.' } | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $evidence 'finalization-command.json') -Encoding utf8
$manifestPath = Join-Path $evidence 'artifact-manifest.json'
$manifest = @(Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File | Where-Object { $_.FullName -ne $manifestPath } | Sort-Object FullName | ForEach-Object { [pscustomobject]@{ path = Relative-OwnedPath $_.FullName; bytes = $_.Length; sha256 = (Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant() } })
@{ self_excluded = $prefix + 'evidence/artifact-manifest.json'; artifacts = $manifest } | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath $manifestPath -Encoding utf8
$actual = @(Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File | ForEach-Object { Relative-OwnedPath $_.FullName } | Sort-Object -Unique)
if (@(Compare-Object -ReferenceObject $changed -DifferenceObject $actual).Count) { throw 'Final artifact inventory differs from result.changed_files.' }
$savedManifest = Get-Content -LiteralPath $manifestPath -Raw | ConvertFrom-Json
foreach ($artifact in $savedManifest.artifacts) { if ((Get-FileHash -LiteralPath (Join-Path $repo $artifact.path) -Algorithm SHA256).Hash.ToLowerInvariant() -ne $artifact.sha256) { throw "Artifact hash changed: $($artifact.path)" } }
Get-Content -LiteralPath (Join-Path $PSScriptRoot 'REPORT.md') -Raw | Out-Null
@{ status = $parsedResult.status; findings = $parsedResult.findings.Count; verification = 'PASS'; final_checks_passed = $verification.Count; static_checks_passed = $checks.Count; artifacts = $actual.Count; manifest_hashes_verified = $savedManifest.artifacts.Count; protected_inputs_unchanged = $protected.Count; exact_event_target_references = $rows.Count; method_range_records_corrected = $corrections.Count } | ConvertTo-Json
