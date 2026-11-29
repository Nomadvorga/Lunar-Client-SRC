$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$evidence = Join-Path $PSScriptRoot 'evidence'
if (Test-Path (Join-Path $PSScriptRoot 'FINAL-SHA256.json')) { throw 'Scope already sealed.' }
function Write-Json($Path,$Value) { $Value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM }
function File-Sha($Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
$reports = @('events-saved-comparison','webosr-saved-comparison')
$summary = @()
$saved = @()
foreach ($report in $reports) {
    $data = Get-Content (Join-Path $evidence "$report.json") -Raw | ConvertFrom-Json
    if ($data.strict_match_proven -or $data.runtime -or $data.whole -or $data.target_classes_loaded_or_executed) { throw 'Invalid proof claim.' }
    foreach ($pair in $data.results) {
        foreach ($side in @('original','generation')) {
            $item = $pair.$side
            if ($item.status -eq 'MISSING') { continue }
            if ($item.status -ne 'PARSED') { throw "Unexpected parsed status: $($item.status)" }
            if ((File-Sha $item.input) -ne $item.sha256) { throw 'Saved input drifted after measurement.' }
            $destination = Join-Path $evidence "selected-inputs/$report/$side/$($pair.entry)"
            New-Item -ItemType Directory -Force (Split-Path $destination) | Out-Null
            if (Test-Path $destination) {
                if ((File-Sha $destination) -ne $item.sha256) { throw 'Existing durable copy drifted.' }
            } else { Copy-Item -LiteralPath $item.input -Destination $destination }
            if ((File-Sha $destination) -ne $item.sha256) { throw 'Durable copy mismatch.' }
            $saved += [ordered]@{ entry=$pair.entry; report=$report; side=$side; sha256=$item.sha256; bytes=$item.bytes; copy=[IO.Path]::GetRelativePath($repo,$destination).Replace('\','/') }
        }
        $o = $pair.original
        $summary += [ordered]@{
            entry=$pair.entry; comparison_status=$pair.status; original_status=$o.status; generation_status=$pair.generation.status;
            original_sha256=$o.sha256; generation_sha256=$pair.generation.sha256;
            representation=$o.representation; record_attribute_present=$o.facts.record_attribute_present;
            record_components=$o.facts.record_components; class_attributes=$o.facts.class_attributes;
            field_accessor_correlations=$o.field_accessor_correlations; constructor_store_recipes=$o.constructor_store_recipes;
            object_methods_recipes=$o.object_methods_recipes;
            generation_record_components=$pair.generation.facts.record_components;
            differences=$pair.differences; strict_match_proven=$false; runtime=$false; whole=$false
        }
    }
}
Write-Json (Join-Path $evidence 'durable-selected-inputs.json') $saved
Write-Json (Join-Path $evidence 'selected-summary.json') $summary
Add-Type -AssemblyName System.IO.Compression.FileSystem
$bindings = @()
foreach ($report in $reports) {
    $jar = if ($report -eq 'events-saved-comparison') { Join-Path $repo 'lunar-original.jar' } else { Join-Path $repo 'fabric-mod/tools/web-runtime/runtime/webosr.jar' }
    $zip = [IO.Compression.ZipFile]::OpenRead($jar)
    try {
        foreach ($item in @($saved | Where-Object { $_.report -eq $report -and $_.side -eq 'original' })) {
            $entry = $zip.GetEntry($item.entry)
            if ($null -eq $entry) { throw 'Container entry missing.' }
            $stream = $entry.Open()
            try { $hasher = [Security.Cryptography.SHA256]::Create(); try { $actual=[Convert]::ToHexString($hasher.ComputeHash($stream)).ToLowerInvariant() } finally { $hasher.Dispose() } } finally { $stream.Dispose() }
            if ($actual -ne $item.sha256) { throw 'Original container / saved class mismatch.' }
            $bindings += [ordered]@{ container=[IO.Path]::GetRelativePath($repo,$jar).Replace('\','/'); container_sha256=File-Sha $jar; entry=$item.entry; entry_sha256=$actual; saved_original_sha256=$item.sha256; exact_bytes_bound=$true }
        }
    } finally { $zip.Dispose() }
}
Write-Json (Join-Path $evidence 'original-container-binding.json') $bindings
$checks = @()
foreach ($resultFile in Get-ChildItem $evidence -Filter '*.result.json' -File | Sort-Object Name) {
    $result = Get-Content $resultFile.FullName -Raw | ConvertFrom-Json
    if ($result.exit_code -ne 0) { throw 'A saved command failed.' }
    $prefix=$resultFile.FullName.Substring(0,$resultFile.FullName.Length-'.result.json'.Length)
    if ((File-Sha "$prefix.stdout.log") -ne $result.stdout_sha256 -or (File-Sha "$prefix.stderr.log") -ne $result.stderr_sha256) { throw 'Saved log drift.' }
    $checks += [ordered]@{ result=$resultFile.Name; exit_code=0; log_hashes_verified=$true }
}
$tests=Get-Content (Join-Path $evidence 'selftest.json') -Raw | ConvertFrom-Json
if ($tests.passed -ne 18 -or $tests.failed -ne 0) { throw 'Unexpected persisted selftest.' }
$protectedBefore=Get-Content (Join-Path $evidence 'protected-before.json') -Raw | ConvertFrom-Json
$protectedAfter=Get-Content (Join-Path $evidence 'protected-after.json') -Raw | ConvertFrom-Json
if (($protectedBefore | ConvertTo-Json -Depth 10 -Compress) -ne ($protectedAfter | ConvertTo-Json -Depth 10 -Compress)) { throw 'Protected snapshots differ.' }
foreach ($p in $protectedAfter) { if ((File-Sha (Join-Path $repo $p.path)) -ne $p.sha256) { throw 'Protected input drift.' } }
Write-Json (Join-Path $evidence 'completion-proof.json') ([ordered]@{
    supplemental_record_facts_only=$true; strict_match_proven=$false; runtime=$false; whole=$false;
    no_measurements_repeated=$true; saved_selftests_passed=$tests.passed; saved_selftests_failed=$tests.failed;
    actual_compiler='javac 17.0.19'; actual_launcher='Temurin java 21.0.11+10-LTS';
    audited_original_classes=4; saved_generation_classes_present=2; saved_generation_classes_missing=2;
    saved_generation_mismatches=2; real_saved_scopes=2; durable_class_copies=$saved.Count;
    protected_inputs_unchanged=$true; commands=$checks;
    verification_scope='Byte copying, container entry SHA-256 binding, saved JSON/log consistency, and protected file hashes only. Does not rerun Java tests, prior trials, or record audits.'
})
