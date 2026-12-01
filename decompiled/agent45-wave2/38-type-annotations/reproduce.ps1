param([string]$Attempt = 'run-01')
$ErrorActionPreference = 'Stop'
if ($Attempt -notmatch '^run-[0-9]{2}$') { throw 'Attempt must be run-NN.' }
$root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$scope = 'decompiled/agent45-wave2/38-type-annotations'
$build = "fabric-mod/build/agent45-wave2/38-type-annotations/$Attempt"
$evidence = "$scope/evidence/$Attempt"
$jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin'
$tool = 'fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java'
$prior = 'decompiled/roundtrip-candidates/type-annotations-v4'
$originalTest = "$prior/tests/TypeAnnotationAuditTest.java"
$fixture = "$prior/tests/JavacTargets.java"
$protected = @($tool, $originalTest, $fixture, "$prior/evidence/tests-summary.json",
    'decompiled/agent45-wave2/README.md', 'fabric-mod/docs/deobfuscation/README.md',
    'fabric-mod/tools/deobfuscation/README.md', 'fabric-mod/tools/deobfuscation/CLASS-ANNOTATIONS.md',
    'fabric-mod/tools/deobfuscation/MEMBER-ANNOTATIONS.md', 'fabric-mod/docs/generated/member-annotations/report.json')
Set-Location -LiteralPath $root
if ((Test-Path -LiteralPath $build) -or (Test-Path -LiteralPath $evidence)) { throw 'Attempt already exists; use a new attempt instead of overwriting evidence.' }
New-Item -ItemType Directory -Path $build, $evidence | Out-Null
New-Item -ItemType Directory -Path "$build/tool-classes", "$build/fixture21-classes", "$build/fixture17-classes", "$evidence/commands" | Out-Null
function Write-Json([string]$Path, $Value) {
    [IO.File]::WriteAllText((Join-Path $root $Path), ($Value | ConvertTo-Json -Depth 100) + "`n", [Text.UTF8Encoding]::new($false))
}
function Record-File([string]$Path) {
    $item = Get-Item -LiteralPath $Path
    [ordered]@{path=$Path.Replace('\','/'); sha256=(Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant(); bytes=$item.Length}
}
$before = @($protected | ForEach-Object { Record-File $_ })
Write-Json "$evidence/protected-before.json" $before
function Invoke-Recorded([string]$Name, [string]$Exe, [string[]]$Arguments) {
    $output = @(& $Exe @Arguments 2>&1 | ForEach-Object { $_.ToString() })
    $exitCode = $LASTEXITCODE
    Write-Json "$evidence/commands/$Name.json" ([ordered]@{command=@($Exe)+$Arguments; cwd=$root; exit=$exitCode; output=$output})
    if ($exitCode -ne 0) { throw "$Name failed with exit $exitCode; see evidence command receipt." }
    if ($Name -notlike 'javap-*') { $output | ForEach-Object { Write-Output $_ } }
}
Invoke-Recorded 'java21-version' "$jdk21/java.exe" @('-version')
Invoke-Recorded 'javac21-version' "$jdk21/javac.exe" @('-version')
Invoke-Recorded 'javac17-version' "$jdk17/javac.exe" @('-version')
Invoke-Recorded 'compile-audit-and-tests' "$jdk21/javac.exe" @('-encoding','UTF-8','--release','17','-d',"$build/tool-classes",$tool,$originalTest,"$scope/tests/ScopeRegression.java")
Invoke-Recorded 'compile-fixture21' "$jdk21/javac.exe" @('-encoding','UTF-8','--release','17','-g','-d',"$build/fixture21-classes",$fixture)
Invoke-Recorded 'compile-fixture17' "$jdk17/javac.exe" @('-encoding','UTF-8','--release','17','-g','-d',"$build/fixture17-classes",$fixture)
Invoke-Recorded 'existing-tests-current-binary' "$jdk21/java.exe" @('-Xmx512m','-cp',"$build/tool-classes",'TypeAnnotationAuditTest',"$build/fixture21-classes","$evidence/existing-tests.json")
Invoke-Recorded 'scope-regression' "$jdk21/java.exe" @('-Xmx512m','-cp',"$build/tool-classes",'ScopeRegression',"$build/fixture21-classes","$build/fixture17-classes",$evidence)
Invoke-Recorded 'javap-fixture21' "$jdk21/javap.exe" @('-p','-v',"$build/fixture21-classes/JavacTargets.class")
Invoke-Recorded 'javap-fixture17' "$jdk21/javap.exe" @('-p','-v',"$build/fixture17-classes/JavacTargets.class")
$targetNames = @('CLASS_TYPE_PARAMETER','METHOD_TYPE_PARAMETER','CLASS_EXTENDS','CLASS_TYPE_PARAMETER_BOUND',
    'METHOD_TYPE_PARAMETER_BOUND','FIELD','METHOD_RETURN','METHOD_RECEIVER','METHOD_FORMAL_PARAMETER','THROWS',
    'LOCAL_VARIABLE','RESOURCE_VARIABLE','EXCEPTION_PARAMETER','INSTANCEOF','NEW','CONSTRUCTOR_REFERENCE','METHOD_REFERENCE',
    'CAST','CONSTRUCTOR_INVOCATION_TYPE_ARGUMENT','METHOD_INVOCATION_TYPE_ARGUMENT',
    'CONSTRUCTOR_REFERENCE_TYPE_ARGUMENT','METHOD_REFERENCE_TYPE_ARGUMENT')
$oracle = @()
foreach ($label in @('21','17')) {
    $receipt = Get-Content -LiteralPath "$evidence/commands/javap-fixture$label.json" -Raw | ConvertFrom-Json
    $text = $receipt.output -join "`n"
    $missing = @($targetNames | Where-Object { $text -notmatch ('(?m)^\s+\d+: #[^\r\n]*: ' + [regex]::Escape($_) + '(?=,|\r?$)') })
    if ($missing.Count -ne 0) { throw "javap fixture$label missing targets: $($missing -join ', ')" }
    foreach ($kind in @('ARRAY','INNER_TYPE','WILDCARD','TYPE_ARGUMENT')) {
        if ($text -notmatch ('\b' + $kind + '\b')) { throw "javap fixture$label missing path kind $kind" }
    }
    $oracle += [ordered]@{compiler=$label; javap_exit=$receipt.exit; target_names=$targetNames; target_names_found=22;
        type_path_names_found=4; both_visibilities=($text.Contains('RuntimeVisibleTypeAnnotations:') -and $text.Contains('RuntimeInvisibleTypeAnnotations:'));
        fixture_class_executed=$false; receipt="commands/javap-fixture$label.json"}
}
Write-Json "$evidence/javap-oracle.json" $oracle
$after = @($protected | ForEach-Object { Record-File $_ })
foreach ($item in $before) {
    $matching = @($after | Where-Object { $_.path -eq $item.path })
    if ($matching.Count -ne 1 -or $matching[0].sha256 -ne $item.sha256 -or $matching[0].bytes -ne $item.bytes) { throw "Protected input changed: $($item.path)" }
}
Write-Json "$evidence/protected-after.json" ([ordered]@{all_unchanged=$true; files=$after})
$inputs = @($tool, $originalTest, $fixture, "$scope/tests/ScopeRegression.java", "$scope/reproduce.ps1",
    "$jdk21/java.exe", "$jdk21/javac.exe", "$jdk21/javap.exe", "$jdk17/javac.exe")
Write-Json "$evidence/input-hashes.json" @($inputs | ForEach-Object { Record-File $_ })
Write-Json "$evidence/build-inventory.json" @(Get-ChildItem -LiteralPath $build -Recurse -File | Sort-Object FullName | ForEach-Object {
    Record-File ([IO.Path]::GetRelativePath($root,$_.FullName))
})
$member = Get-Content -LiteralPath 'fabric-mod/docs/generated/member-annotations/report.json' -Raw | ConvertFrom-Json
$opaque = $member.unsupported_or_opaque_attributes
$counts = [ordered]@{'class.RuntimeVisibleTypeAnnotations'=$opaque.'class.RuntimeVisibleTypeAnnotations';
    'field.RuntimeVisibleTypeAnnotations'=$opaque.'field.RuntimeVisibleTypeAnnotations';
    'field.RuntimeInvisibleTypeAnnotations'=$opaque.'field.RuntimeInvisibleTypeAnnotations';
    'method.RuntimeVisibleTypeAnnotations'=$opaque.'method.RuntimeVisibleTypeAnnotations';
    'method.RuntimeInvisibleTypeAnnotations'=$opaque.'method.RuntimeInvisibleTypeAnnotations'}
$existing = Get-Content -LiteralPath "$evidence/existing-tests.json" -Raw | ConvertFrom-Json
$scoped = Get-Content -LiteralPath "$evidence/scope-tests.json" -Raw | ConvertFrom-Json
Write-Json "$evidence/summary.json" ([ordered]@{
    status='PASS_SYNTHETIC_EXISTING_AUDIT'; attempt=$Attempt; new_extractor_needed=$false;
    existing_tests=$existing.test_count; existing_failures=$existing.failures; scope_tests=$scoped.test_count; scope_failures=$scoped.failures;
    total_test_cases=($existing.test_count + $scoped.test_count); all_current_tests_on_same_final_binary=$true;
    wrong_scope_target_tests=$scoped.wrong_scope_target_tests; selection_matrix_tests=$scoped.scope_matrix_tests;
    target_types_per_compiler_fixture=22; path_kinds_per_compiler_fixture=4; annotation_element_tags_per_compiler_fixture=13;
    compiler_fixtures=$scoped.compiler_fixtures; javap_oracles=$oracle;
    saved_member_report=[ordered]@{provenance='existing artifact, not regenerated'; original_jar_sha256=$member.input.sha256;
        parsed_classes=$member.counters.parsed_classes; type_annotation_attribute_envelopes=$counts;
        type_annotation_attribute_envelope_total=($counts.Values | Measure-Object -Sum).Sum;
        code_attribute_envelopes=$opaque.'method.Code'; code_nested_type_annotation_count=$null;
        note='Counts are attributes, not annotations or unique owners. Code internals were not visited by MemberAnnotationIndex.'};
    protected_files=$before.Count; protected_files_unchanged=$true; full_jar_scans=0; original_jar_read=$false;
    target_or_fixture_classes_loaded_or_executed=0; network_used=$false; gradle_runs=0; nested_agents=0;
    strict_match_proven=$false; runtime_proven=$false; whole_jar_type_use_coverage_proven=$false
})
Write-Output "PASS: $($existing.test_count + $scoped.test_count) test cases, two static javap oracles; $($before.Count) protected inputs unchanged."
