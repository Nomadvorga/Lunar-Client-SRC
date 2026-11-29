$ErrorActionPreference = 'Stop'
$workspace = (Resolve-Path '.').Path
$own = 'decompiled/roundtrip-candidates/events-v2'
$proof = 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v2'
$manifestPath = 'fabric-mod/tools/deobfuscation/roundtrip-batches/events-v2.json'
$docPath = 'fabric-mod/docs/deobfuscation/roundtrip/events-v2.md'
function Hash-File([string]$path) { (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Relative-Path([string]$path) { [IO.Path]::GetRelativePath($workspace, (Resolve-Path -LiteralPath $path).Path).Replace('\','/') }
function Assert($condition, [string]$message) { if (-not $condition) { throw $message } }
function Same-Set($left, $right) { (@($left | Sort-Object) -join "`n") -ceq (@($right | Sort-Object) -join "`n") }
function Write-Json($path, $value) { $value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $path -Encoding utf8NoBOM }

$protected = @(Get-Content "$own/evidence/protected-inputs-before.json" -Raw | ConvertFrom-Json)
$protectedChecks = @($protected | ForEach-Object {
    $now = Hash-File $_.path
    [ordered]@{ path=$_.path; before=$_.sha256; after=$now; unchanged=($now -ceq $_.sha256) }
})
Assert (@($protectedChecks | Where-Object { -not $_.unchanged }).Count -eq 0) 'A protected original/first-cycle/shared-tool input changed.'
$index = Get-Content "$own/evidence/original-index.json" -Raw | ConvertFrom-Json
$first = Get-Content 'decompiled/roundtrip-candidates/events/evidence/evidence.json' -Raw | ConvertFrom-Json
$metadata = @(Get-Content "$own/evidence/class-metadata.json" -Raw | ConvertFrom-Json)
$originalMetadata = @{}
foreach ($item in $metadata) { if ($item.path.StartsWith("$proof/originals/")) { $originalMetadata[$item.name] = $item } }
$runNames = @('selected-annotation','selected-marker','debug-concrete-local','raw-listener','raw-event-bus','joint-contracts-preserve-bound')
$expected = @{
    'selected-annotation'=@('STRUCTURAL_MATCH',0,3,3,0)
    'selected-marker'=@('STRUCTURAL_MATCH',0,1,1,0)
    'debug-concrete-local'=@('VERIFICATION_FAILED',0,3,2,1)
    'raw-listener'=@('COMPILE_FAILED',1,0,0,0)
    'raw-event-bus'=@('COMPILE_FAILED',1,0,0,0)
    'joint-contracts-preserve-bound'=@('COMPILE_FAILED',1,0,0,0)
}
$runChecks = [Collections.Generic.List[object]]::new()
$runEvidence = [Collections.Generic.List[object]]::new()
$allInputChecks = [Collections.Generic.List[object]]::new()
$allStrict = [Collections.Generic.List[object]]::new()
$emittedOccurrences = 0
foreach ($runName in $runNames) {
    $durable = "$own/evidence/runs/$runName"
    $report = Get-Content "$durable/report.json" -Raw | ConvertFrom-Json
    $exitResult = Get-Content "$durable/exit.json" -Raw | ConvertFrom-Json
    Assert ($report.status -ceq $expected[$runName][0]) "Unexpected status: $runName"
    Assert ($report.compile_exit -eq $expected[$runName][1]) "Unexpected compile exit: $runName"
    Assert ($report.compiler_version -ceq 'javac 17.0.19') "Wrong actual compiler: $runName"
    $disk = @(Get-ChildItem "$proof/$runName/classes" -File -Recurse -Filter '*.class' | ForEach-Object { [IO.Path]::GetRelativePath((Join-Path $workspace "$proof/$runName/classes"),$_.FullName).Replace('\','/') })
    $generated = @($report.generated_class_entries)
    Assert (Same-Set $disk $generated) "Compiler report omitted emitted classes: $runName"
    Assert ($generated.Count -eq $expected[$runName][2]) "Unexpected emitted class count: $runName"
    $emittedOccurrences += $generated.Count
    foreach ($inputHash in $report.inputs) {
        $actual = Hash-File $inputHash.path
        $allInputChecks.Add([ordered]@{ run=$runName; path=$inputHash.path; recorded=$inputHash.sha256; actual=$actual; unchanged=($actual -ceq $inputHash.sha256) })
        Assert ($actual -ceq $inputHash.sha256) "Run input changed after compilation: $($inputHash.path)"
    }
    $comparison = $null
    $differenceCount = 0
    if (Test-Path "$durable/class-equivalence.json") {
        $comparison = Get-Content "$durable/class-equivalence.json" -Raw | ConvertFrom-Json
        Assert (Same-Set $generated @($comparison.results.entry)) "Strict comparison omitted emitted nested/synthetic classes: $runName"
        Assert ($comparison.matched -eq $expected[$runName][3]) "Unexpected match count: $runName"
        Assert ($comparison.mismatched -eq $expected[$runName][4]) "Unexpected mismatch count: $runName"
        Assert ($comparison.unresolved -eq 0 -and $comparison.original_missing -eq 0) "Unresolved selected entries: $runName"
        Assert ($comparison.original_only_count -eq ($index.class_entry_count - $generated.Count)) "Original-only count drift: $runName"
        $raw = Get-Content "$proof/$runName/class-equivalence.json" -Raw | ConvertFrom-Json -AsHashtable
        $retained = Get-Content "$durable/class-equivalence.json" -Raw | ConvertFrom-Json -AsHashtable
        $raw.Remove('original_only') | Out-Null
        Assert (($raw | ConvertTo-Json -Depth 100 -Compress) -ceq ($retained | ConvertTo-Json -Depth 100 -Compress)) "Durable comparison omitted something besides original_only: $runName"
        foreach ($result in $comparison.results) {
            Assert (@($result.differences).Count -lt 40) "Strict difference-count cap reached: $runName"
            foreach ($difference in $result.differences) {
                Assert (-not ($difference.original.Contains('[truncated]') -or $difference.recompiled.Contains('[truncated]'))) "Strict fact clipping reached: $runName"
            }
            $differenceCount += @($result.differences).Count
            $allStrict.Add($result)
        }
    }
    $diagnostics = Get-Content "$durable/compile.log" -Raw
    $runChecks.Add([ordered]@{ run=$runName; status=$report.status; compiler=$report.compiler_version; disk_entries=$disk; reported_entries=$generated; compared_entries=if ($comparison) { @($comparison.results.entry) } else { @() }; emitted_count=$generated.Count; nested_emitted_count=@($generated | Where-Object { $_.Contains('$') }).Count; every_emitted_class_compared=($report.compile_exit -ne 0 -or (Same-Set $generated @($comparison.results.entry))); retained_difference_count=$differenceCount; complete_facts_without_clipping=$true; error_diagnostic_count=[regex]::Matches($diagnostics,': error:').Count })
    $runEvidence.Add([ordered]@{ run=$runName; status=$report.status; coordinator_exit=$exitResult.exit_code; compile_exit=$report.compile_exit; generated_class_count=$generated.Count; selected=if ($comparison) {$comparison.selected} else {$null}; matched=if ($comparison) {$comparison.matched} else {$null}; mismatched=if ($comparison) {$comparison.mismatched} else {$null}; unresolved=if ($comparison) {$comparison.unresolved} else {$null}; original_only_count=if ($comparison) {$comparison.original_only_count} else {$null}; command="$durable/command.json"; report="$durable/report.json"; strict_report=if ($comparison) {"$durable/class-equivalence.json"} else {$null}; compiler_log="$durable/compile.log"; compiler_log_sha256=(Hash-File "$durable/compile.log") })
}
$methodChecks = @($metadata | Where-Object { -not $_.path.StartsWith("$proof/originals/") } | ForEach-Object {
    $compiled = $_
    $original = $originalMetadata[$compiled.name]
    Assert ($null -ne $original) "Original metadata absent for emitted class: $($compiled.name)"
    $originalMethods = @($original.methods | ForEach-Object { "$($_.name)$($_.descriptor)|$($_.access)" })
    $compiledMethods = @($compiled.methods | ForEach-Object { "$($_.name)$($_.descriptor)|$($_.access)" })
    $absent = @($compiledMethods | Where-Object { $_ -cnotin $originalMethods })
    Assert ($absent.Count -eq 0) "Original-absent or differently flagged method emitted: $($compiled.name)"
    Assert (Same-Set $originalMethods $compiledMethods) "Method set drift: $($compiled.name)"
    [ordered]@{ path=$compiled.path; entry="$($compiled.name).class"; original_methods=$originalMethods; compiled_methods=$compiledMethods; original_absent_or_differently_flagged_methods=$absent; nested_class=$compiled.name.Contains('$'); synthetic_methods=@($compiled.methods | Where-Object synthetic | Select-Object name,descriptor,access); identical_method_inventory=$true }
})
Assert ($methodChecks.Count -eq $emittedOccurrences) 'Metadata inspection missed an emitted class occurrence.'
$sourceEvidence = @(Get-ChildItem "$own/sources","$own/blocked" -File -Recurse -Filter '*.java' | Sort-Object FullName | ForEach-Object {
    $candidate = Relative-Path $_.FullName
    $relative = ($candidate -split '/(?:sources|blocked)/',2)[1]
    $entry = $relative -replace '\.java$','.class'
    $raw = "decompiled/render-complete/raw/$relative"
    $rawHash = Hash-File $raw
    $previous = @($first.candidates | Where-Object { $_.original_entry -ceq $entry })[0]
    Assert ($rawHash -ceq $previous.raw_source_sha256) "Original raw source changed: $raw"
    $original = @($index.classes | Where-Object { $_.entry -ceq $entry })[0]
    Assert ($null -ne $original) "Original entry hash absent: $entry"
    [ordered]@{ path=$candidate; sha256=(Hash-File $candidate); original_entry=$entry; original_sha256=$original.sha256; original_major=$originalMetadata[($entry -replace '\.class$','')].major; raw_source=$raw; raw_sha256=$rawHash; raw_hash_matches_first_cycle=$true; raw_unchanged_copy=((Hash-File $candidate) -ceq $rawHash); final_manifest_selected=($relative -cin @( (Get-Content $manifestPath -Raw | ConvertFrom-Json).sources )); blocked_raw=$candidate.Contains('/blocked/') }
})
$manifestEvidence = @(@($manifestPath) + @(Get-ChildItem "$own/manifests" -File -Filter '*.json' | Sort-Object FullName | ForEach-Object { Relative-Path $_.FullName }) | ForEach-Object { [ordered]@{ path=$_; sha256=(Hash-File $_) } })
$classpath = @((Get-Content $manifestPath -Raw | ConvertFrom-Json).classpath)
$dependencies = @($classpath | ForEach-Object { [ordered]@{ path=$_; sha256=(Hash-File $_); existing_local_only=$true } })
$toolPaths = @(
    'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
    'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',
    'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
    'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe',
    'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe',
    'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/release',
    'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe',
    'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe',
    'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/release',
    'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/lib/modules'
)
$tools = @($toolPaths | ForEach-Object { [ordered]@{ path=$_; sha256=(Hash-File $_) } })
$collisions = @($index.classes | Where-Object { $_.entry -match '/IHRRIHORRHOCOIOROOCIHROHHCOIRH/[^/]+\.class$' } | ForEach-Object { [ordered]@{ entry=$_.entry; binary_name=($_.entry -replace '\.class$','').Replace('/','.'); sha256=$_.sha256; original_entry_proven=$true } })
$bus = $originalMetadata['com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC']
$recordBlockers = @($originalMetadata.Values | Where-Object { $_.superclass -ceq 'java/lang/Record' } | Sort-Object name | ForEach-Object { [ordered]@{ name=$_.name; superclass=$_.superclass; has_Record_attribute=$_.has_Record_attribute; class_attributes=@($_.attributes.name); fields=@($_.fields | Select-Object name,descriptor,access); methods=@($_.methods | Select-Object name,descriptor,access); reason='No original Record attribute; component accessor names do not match obfuscated fields. A Java record would add original-absent component accessors and alter metadata/bootstrap labels.' } })
Assert (@($recordBlockers | Where-Object has_Record_attribute).Count -eq 0) 'Unexpected original Record metadata; revisit proper record recovery.'
$validation = [ordered]@{
    schema='events-v2-validation-v1'
    status='PASS_WITH_EXPLICIT_DEBUG_AND_RAW_BLOCKERS'
    emitted_occurrences=$emittedOccurrences
    distinct_emitted_entries=@($allStrict.entry | Sort-Object -Unique).Count
    distinct_matched_entries=@($allStrict | Where-Object status -EQ 'MATCH' | Select-Object -ExpandProperty entry -Unique).Count
    all_compiler_output_occurrences_inspected=($methodChecks.Count -eq $emittedOccurrences)
    all_compiler_output_occurrences_strictly_compared=(@($runChecks | Where-Object { -not $_.every_emitted_class_compared }).Count -eq 0)
    run_checks=@($runChecks)
    emitted_method_checks=$methodChecks
    protected_first_cycle_and_shared_input_checks=$protectedChecks
    all_compiler_report_input_hashes_unchanged=@($allInputChecks)
    target_classes_loaded_or_executed=$false
    verifier_modified=$false
    classfile_or_frame_rewriting=$false
}
Write-Json "$own/evidence/validation.json" $validation
$evidence = [ordered]@{
    schema='original-roundtrip-events-evidence-v2'
    status='TWO_NEW_STRICT_MATCHES_WITH_BOUNDED_EXCLUDED_BLOCKERS'
    final_manifest=$manifestPath
    final_manifest_sha256=(Hash-File $manifestPath)
    final_status='STRUCTURAL_MATCH'
    final_selected=3
    final_matched=3
    final_mismatched=0
    supplementary_marker_selected=1
    supplementary_marker_matched=1
    new_strict_matches=@('DynamicEventMarker','TriggeredByAnnotation')
    total_distinct_matched_entries=4
    joint_compilation_claimed=$false
    compiler='Temurin javac 17.0.19; collision worker uses sibling JDK 17 Java and ToolProvider compiler'
    coordinator='Temurin JDK 21.0.11 Java source launcher; unchanged OriginalRoundtrip.java'
    release=17
    proof_root=$proof
    original_jar_sha256=(Hash-File 'lunar-original.jar')
    original_class_entry_count=$index.class_entry_count
    original_index="$own/evidence/original-index.json"
    original_metadata="$own/evidence/class-metadata.json"
    disassemblies="$own/evidence/disassembly"
    inspection_commands="$own/evidence/inspection-commands.json"
    sources=$sourceEvidence
    manifests=$manifestEvidence
    dependencies=$dependencies
    tools=$tools
    original_entry_proven_collisions=$collisions
    runs=@($runEvidence)
    repairs=@(
        [ordered]@{ source='DynamicEventMarker'; change='Original declaration unchanged. Independent marker-only batch hides only the original class colliding with its package.'; needed_type_erasure=$false },
        [ordered]@{ source='TriggeredByAnnotation'; change='Original declaration, runtime retention and exact generic bound unchanged. Final batch hides only its own package collision; required generic-bound class remains visible.'; needed_type_erasure=$false },
        [ordered]@{ source='DebuggingEventBus'; change='Concrete Object2IntOpenHashMap local and widening Object2IntMap cast at put restore concrete loop-header frame type without changing original invokeinterface or adding a checkcast.'; strict_status='MISMATCH'; remaining_facts=3; differences="$own/evidence/runs/debug-concrete-local/class-equivalence.json" }
    )
    record_blockers=$recordBlockers
    original_dispatcher_synthetic_methods=@($bus.methods | Where-Object synthetic | Select-Object name,descriptor,access)
    lambda_limit='Original has seven obfuscated ACC_SYNTHETIC lambda helpers. Ordinary javac lambda$ naming would differ; no dispatcher class emitted and no particular candidate lambda names claimed. No helper replacement or synthetic-flag rewriting.'
    exclusions=@(
        'DynamicEventMarker is a separate passing batch because a joint compile would collide with the annotation generic-bound class. Joint compile preserving that type failed with one diagnostic; no required type was hidden.',
        'DebuggingEventBus compiles and is compared completely in its own batch, but remains outside the passing final manifest because of three strict StackMapTable facts.',
        'Listener raw source is preserved byte-for-byte. It has no original Record attribute and differently named fields/accessors; javac fails with all 16 diagnostics retained.',
        'Dispatcher raw source is preserved byte-for-byte, including nested Record pseudo-source. All 47 real compiler diagnostics are retained, and it emits no target classfiles.'
    )
    all_emitted_nested_and_synthetic_classes_compared=$true
    strict_report_omission='Only the giant original_only name list; exact count, original class count, original-JAR hash, every selected result and every returned difference are retained. No selected difference reached verifier clipping/capping.'
    validation="$own/evidence/validation.json"
    preserved_input_count=$protectedChecks.Count
    original_sources_and_first_cycle_unchanged=$true
    shared_tools_unchanged=$true
    source_text_identity_proven=$false
    semantic_parity_proven=$false
    runtime_tested=$false
    network_or_downloads=$false
    gradle=$false
    nested_agents=$false
    git_operations=$false
    fabric_runtime_changes=$false
    target_classfile_rewriting=$false
    frame_patching=$false
    verifier_weakening=$false
}
Write-Json "$own/evidence/evidence.json" $evidence
$changedFiles = @(@(Get-ChildItem $own -File -Recurse | ForEach-Object { Relative-Path $_.FullName }) + @($manifestPath,$docPath,"$own/evidence/changed-files.json")) | Sort-Object -Unique
$fileEvidence = @($changedFiles | ForEach-Object { if ($_ -eq "$own/evidence/changed-files.json") { [ordered]@{ path=$_; sha256=$null; self_hash_omitted=$true } } else { [ordered]@{ path=$_; sha256=(Hash-File $_) } } })
Write-Json "$own/evidence/changed-files.json" ([ordered]@{ schema='events-v2-owned-files-v1'; durable_files=$fileEvidence; generated_outputs_root=$proof; external_files_written=@($manifestPath,$docPath); self_hash_omitted=$true })
[ordered]@{ validation=$validation.status; emitted_occurrences=$emittedOccurrences; distinct_entries=$validation.distinct_emitted_entries; distinct_matches=$validation.distinct_matched_entries; protected_unchanged=$protectedChecks.Count; durable_files=$changedFiles.Count; strict_debug_differences=(@($runChecks | Where-Object run -EQ 'debug-concrete-local')[0].retained_difference_count) } | ConvertTo-Json -Compress
