$ErrorActionPreference = 'Stop'
$root = (Resolve-Path '.').Path
$task = Join-Path $root 'decompiled\agent30-wave4\10-transfer-serverlink'
$build = Join-Path $root 'fabric-mod\build\agent30-wave4\10-transfer-serverlink'
$classes = Join-Path $build 'classes-attempt-03'
$jarPath = Join-Path $root 'lunar-original.jar'

$selection = Get-Content (Join-Path $task 'selection.json') -Raw | ConvertFrom-Json
$selection.units.entry | Set-Content (Join-Path $task 'selected-entries.txt') -Encoding utf8

$pinPaths = @(
  'lunar-original.jar',
  'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
  'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java',
  'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json',
  'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json',
  'decompiled/render-complete/readable/com/lunarclient/apollo/transfer/v1/PingDataOrBuilder.java',
  'decompiled/render-complete/readable/com/lunarclient/apollo/transfer/v1/PingRequestOrBuilder.java',
  'decompiled/render-complete/readable/com/lunarclient/apollo/transfer/v1/PingResponseOrBuilder.java',
  'decompiled/render-complete/readable/com/lunarclient/apollo/transfer/v1/TransferRequestOrBuilder.java',
  'decompiled/render-complete/readable/com/lunarclient/apollo/transfer/v1/TransferResponseOrBuilder.java',
  'decompiled/render-complete/readable/com/lunarclient/apollo/serverlink/v1/ServerLinkOrBuilder.java'
)
function Get-Pins($label) {
  $rows = @($pinPaths | ForEach-Object {
    $p = Join-Path $root $_
    $h = Get-FileHash $p -Algorithm SHA256
    [ordered]@{ path = $_; bytes = (Get-Item $p).Length; sha256 = $h.Hash.ToLower() }
  })
  [ordered]@{ schema = 'agent30-wave4-task10-input-pins-v1'; captured = $label; inputs = $rows; target_execution_or_loading = $false }
}
$pinsBefore = Get-Pins 'before-final-materialization'
$pinsBefore | ConvertTo-Json -Depth 10 | Set-Content (Join-Path $task 'evidence\input-pins-before.json') -Encoding utf8

$currentStrictPath = Join-Path $task 'evidence\current-strict.json'
$historicalStrictPath = Join-Path $task 'evidence\historical-strict.json'
$current = Get-Content $currentStrictPath -Raw | ConvertFrom-Json
$historical = Get-Content $historicalStrictPath -Raw | ConvertFrom-Json
$units = @($selection.units | ForEach-Object {
  $u = $_
  $orig = Join-Path $task ('evidence\original\' + $u.entry.Replace('/', '\'))
  $out = Join-Path $build ('classes-attempt-03\' + $u.entry.Replace('/', '\'))
  $imports = @(Get-Content (Join-Path $root ($u.source_copy -replace '/', '\')) | Where-Object { $_ -match '^import ' })
  [ordered]@{
    owner = $u.owner
    entry = $u.entry
    classification = 'ordinary'
    source = [ordered]@{
      original_readable = $u.source_original
      original_raw = $u.source_raw
      task_copy = $u.source_copy
      readable_sha256 = $u.readable_sha256
      raw_sha256 = $u.raw_sha256
      compiler_input_sha256 = $u.compiler_input_sha256
      byte_identical_raw_readable = ($u.readable_sha256 -eq $u.raw_sha256)
    }
    original = [ordered]@{
      jar = 'lunar-original.jar'
      sha256 = $u.original_class_sha256
      bytes = (Get-Item $orig).Length
      task_copy = ('decompiled/agent30-wave4/10-transfer-serverlink/evidence/original/' + $u.entry)
      owner_closure = @($u.original_owner_closure)
      complete = $u.closure_complete
    }
    output = [ordered]@{
      path = ('fabric-mod/build/agent30-wave4/10-transfer-serverlink/classes-attempt-03/' + $u.entry)
      sha256 = (Get-FileHash $out -Algorithm SHA256).Hash.ToLower()
      bytes = (Get-Item $out).Length
    }
    strict = [ordered]@{ current = 'MATCH'; historical = 'MATCH' }
    dependencies = [ordered]@{ imports = $imports; compile_suppliers = 'evidence/dependency-provenance.json'; counted_as_recovery = $false }
  }
})

$result = [ordered]@{
  schema = 'agent30-wave4-task10-result-v1'
  status = 'QUALIFIED_COMPLETE_OWNER_RECOVERY_PENDING_COORDINATOR_ADMISSION'
  task = '10-transfer-serverlink'
  scope = @('com/lunarclient/apollo/transfer', 'com/lunarclient/apollo/serverlink')
  baseline = [ordered]@{
    path = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json'
    sha256 = (Get-FileHash (Join-Path $root 'decompiled\roundtrip-candidates\coordinator-admissions-v10\admissions-021.json') -Algorithm SHA256).Hash.ToLower()
    ordinary = 359
    adapted = 346
    union = 705
    whole_client_readiness = 'UNKNOWN'
  }
  additions = [ordered]@{ ordinary = 6; adapted = 0; distinct_classes = 6; complete_source_units = 6; complete_original_owner_closures = 6; partial_source_units = 0; dependencies_counted = 0 }
  selected_entries = @($selection.units.entry)
  source_and_original_units = $units
  compilation = [ordered]@{
    status = 'PASS'
    attempt = 3
    receipt = 'evidence/commands/javac-selected-attempt-03.json'
    compiler = 'javac 1.8.0_492'
    compiler_executable = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe'
    compiler_sha256 = (Get-FileHash 'C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin\javac.exe' -Algorithm SHA256).Hash.ToLower()
    flags = @('-source 1.8', '-target 1.8', '-proc:none', '-implicit:none', '-sourcepath empty')
    output_root = 'fabric-mod/build/agent30-wave4/10-transfer-serverlink/classes-attempt-03'
    emitted_class_count = 6
    emitted_only_selected = $true
  }
  strict = [ordered]@{
    current = [ordered]@{ report = 'evidence/current-strict.json'; sha256 = (Get-FileHash $currentStrictPath -Algorithm SHA256).Hash.ToLower(); verifier_source = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'; verifier_source_sha256 = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'; selected = $current.selected; matched = $current.matched; mismatched = $current.mismatched; unresolved = $current.unresolved; exit_code = 0 }
    historical = [ordered]@{ report = 'evidence/historical-strict.json'; sha256 = (Get-FileHash $historicalStrictPath -Algorithm SHA256).Hash.ToLower(); verifier_source = 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java'; verifier_source_sha256 = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'; selected = $historical.selected; matched = $historical.matched; mismatched = $historical.mismatched; unresolved = $historical.unresolved; exit_code = 0 }
    policy = 'resolved-class-structure-v1'
    target_classes_loaded_or_executed = $false
  }
  negative_controls = [ordered]@{
    parser_rejection = [ordered]@{ reports = @('evidence/negative-parser-rejection-current.json', 'evidence/negative-parser-rejection-historical.json'); both_exit_code = 1; both_selected = 6; both_matched = 5; both_unresolved = 1; outcome = 'fail-closed-unresolved' }
    structural_mismatch = [ordered]@{ reports = @('evidence/negative-structural-mismatch-correct-current.json', 'evidence/negative-structural-mismatch-correct-historical.json'); both_exit_code = 1; both_selected = 6; both_matched = 5; both_mismatched = 1; outcome = 'mismatch-rejected' }
    acceptance_effect = 'none'
  }
  static_inspection = [ordered]@{ original_javap = 'evidence/original-javap.txt'; original_javap_sha256 = (Get-FileHash (Join-Path $task 'evidence\original-javap.txt') -Algorithm SHA256).Hash.ToLower(); emitted_javap = 'evidence/emitted-javap.txt'; emitted_javap_sha256 = (Get-FileHash (Join-Path $task 'evidence\emitted-javap.txt') -Algorithm SHA256).Hash.ToLower(); receipts = 'evidence/commands/javap.json'; target_execution_or_loading = $false }
  original_metadata = 'evidence/original-metadata.json'
  source_integrity = 'evidence/source-integrity.json'
  provenance = 'evidence/dependency-provenance.json'
  input_pins_before = 'evidence/input-pins-before.json'
  admission = 'No coordinator admission or shared ledger edit performed; pending coordinator review.'
  limits = @('Structural MATCH is not source-text identity, byte identity, runtime equivalence, JVM verification, native equivalence or whole-client readiness.', 'Compile-time supplier classes from the original JAR/JDK are lookup-only and are excluded from recovery counts.', 'Only transfer/v1 and serverlink/v1 were considered; distinct apollo/module transfer/serverlink reservations were retained as historical evidence.', 'No target/client/native code, recovered class, runtime behavior, network or service was executed.')
}
$result | ConvertTo-Json -Depth 20 | Set-Content (Join-Path $task 'result.json') -Encoding utf8
$pinsAfter = Get-Pins 'after-final-materialization'
$same = (($pinsBefore.inputs | ConvertTo-Json -Compress -Depth 5) -eq ($pinsAfter.inputs | ConvertTo-Json -Compress -Depth 5))
$pinsAfter | Add-Member unchanged $same
$pinsAfter | ConvertTo-Json -Depth 10 | Set-Content (Join-Path $task 'evidence\input-pins-after.json') -Encoding utf8
Write-Output ('result.json written; input_pins_unchanged=' + $same)
