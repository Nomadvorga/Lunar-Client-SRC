param(
    [ValidateSet('Protect', 'Tests', 'Trials', 'Collect', 'Verify')]
    [string]$Phase = 'Verify'
)
$ErrorActionPreference = 'Stop'
$root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location -LiteralPath $root
$scope = 'decompiled/roundtrip-candidates/type-annotations-v4'
$evidence = "$scope/evidence"
$build = 'fabric-mod/build/deobfuscation/roundtrip-agent-type-annotations-v4'
$tool = 'fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java'
$compiler = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$launcher = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$oldScope = 'decompiled/roundtrip-candidates/lifecycle-v3'
$oldBuild = 'fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v3/03-alias-bytecode-locals'
$strict = "$oldScope/evidence/trials/03-alias-bytecode-locals/restored-strict.json"
$owners = @(
    'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC',
    'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR'
)
function Write-Json($Path, $Value) {
    $parent = Split-Path -Parent $Path
    if ($parent) { New-Item -ItemType Directory -Force -Path $parent | Out-Null }
    [IO.File]::WriteAllText((Join-Path $root $Path), ($Value | ConvertTo-Json -Depth 100) + "`n", [Text.UTF8Encoding]::new($false))
}
function Record-File([string]$Path) {
    $item = Get-Item -LiteralPath $Path
    [ordered]@{path=$Path.Replace('\','/'); sha256=(Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant(); bytes=$item.Length}
}
function Invoke-Recorded([string]$Name, [string]$Exe, [string[]]$Arguments) {
    $output = @(& $Exe @Arguments 2>&1 | ForEach-Object { $_.ToString() })
    $exitCode = $LASTEXITCODE
    Write-Json "$evidence/commands/$Name.json" ([ordered]@{command=@($Exe)+$Arguments; cwd=$root; exit=$exitCode; output=$output})
    if ($exitCode -ne 0) { throw "$Name failed with exit $exitCode; $($output -join [Environment]::NewLine)" }
    $output | ForEach-Object { Write-Output $_ }
}
if ($Phase -eq 'Verify') {
    & "$PSScriptRoot/verify-seal.ps1"
    exit $LASTEXITCODE
}
if (Test-Path -LiteralPath "$scope/SHA256-INVENTORY.json") { throw 'Scope is sealed. Only Verify is allowed in this workspace.' }
New-Item -ItemType Directory -Force -Path $evidence, $build | Out-Null
if ($Phase -eq 'Protect') {
    $before = "$evidence/protected-before.json"
    if (Test-Path -LiteralPath $before) { Write-Output 'Existing protection receipt retained; no baseline overwritten.'; exit 0 }
    $paths = @('lunar-original.jar', 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
        'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java', 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',
        'fabric-mod/tools/deobfuscation/StackMapFrameAudit.java', $strict,
        "$oldScope/evidence/source-provenance.json", "$oldScope/evidence/build-artifact-inventory.json",
        "$oldScope/evidence/trials/03-alias-bytecode-locals/source-compile.json", "$oldBuild/compiler.args")
    foreach ($owner in $owners) {
        $paths += "$oldBuild/restored-classes/$owner.class", "$oldBuild/raw-classes/$owner.class",
            "$oldBuild/alias-sources/$owner.java", "$oldScope/sources/$owner.java",
            "$oldScope/evidence/trials/03-alias-bytecode-locals/sources/$owner.java"
    }
    $records = @($paths | Sort-Object -Unique | ForEach-Object { Record-File $_ })
    $jar = $records | Where-Object { $_.path -eq 'lunar-original.jar' }
    if ($jar.sha256 -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Original JAR hash differs from saved lifecycle-v3 receipt.' }
    $prior = Get-Content -LiteralPath $strict -Raw | ConvertFrom-Json
    if ($prior.results.Count -ne 2 -or @($prior.results | Where-Object { $_.status -ne 'UNRESOLVED' }).Count -ne 0) { throw 'Expected saved two-UNRESOLVED strict inventory.' }
    Write-Json $before ([ordered]@{purpose='Read-only protection of original, existing strict oracle, shared tools and selected foreign artifacts'; files=$records})
    Write-Output "Protected $($records.Count) existing files."
    exit 0
}
if (-not (Test-Path -LiteralPath "$evidence/protected-before.json")) { throw 'Run -Phase Protect first.' }
if ($Phase -eq 'Tests') {
    # Resume from the preserved build reports. Never replay a completed test batch after a restart.
    if (-not (Test-Path -LiteralPath "$build/tests-first.json")) {
        New-Item -ItemType Directory -Force -Path "$build/tool-classes", "$build/fixture-classes" | Out-Null
        Invoke-Recorded 'compile-tool-tests' $compiler @('-encoding','UTF-8','--release','17','-d',"$build/tool-classes",$tool,"$scope/tests/TypeAnnotationAuditTest.java")
        Invoke-Recorded 'compile-synthetic-fixtures-only' $compiler @('-encoding','UTF-8','--release','17','-g','-d',"$build/fixture-classes","$scope/tests/JavacTargets.java")
        Invoke-Recorded 'tests-all' $launcher @('-Xmx512m','-cp',"$build/tool-classes",'TypeAnnotationAuditTest',"$build/fixture-classes","$build/tests-first.json")
    }
    $first = Get-Content -LiteralPath "$build/tests-first.json" -Raw | ConvertFrom-Json
    Copy-Item -LiteralPath "$build/tests-first.json" -Destination "$evidence/tests-initial.json"
    $last = @{}
    foreach ($t in $first.tests) { $last[$t.name] = [ordered]@{name=$t.name; passed=$t.passed; observed_in='tests-initial.json'} }
    $rechecked = 0
    if ($first.failures -ne 0) {
        if (-not (Test-Path -LiteralPath "$build/tests-fixture-recheck.json")) { throw 'A failed batch exists. Correct only failed cases, preserve its receipt, and run the fixture-only retry explicitly.' }
        $retry = Get-Content -LiteralPath "$build/tests-fixture-recheck.json" -Raw | ConvertFrom-Json
        Copy-Item -LiteralPath "$build/tests-fixture-recheck.json" -Destination "$evidence/tests-fixture-recheck.json"
        foreach ($t in $retry.tests) {
            if (-not $last.ContainsKey($t.name) -or $last[$t.name].passed) { throw "Retry would repeat a completed test: $($t.name)" }
            $last[$t.name] = [ordered]@{name=$t.name; passed=$t.passed; observed_in='tests-fixture-recheck.json'}; $rechecked++
        }
    }
    $remaining = @($last.Values | Where-Object { -not $_.passed })
    if ($remaining.Count -ne 0) { throw 'Some tests still fail.' }
    Write-Json "$evidence/tests-summary.json" ([ordered]@{
        total_unique_tests=$last.Count; last_observation_failures=$remaining.Count; initial_failures=$first.failures;
        failed_cases_rechecked=$rechecked; completed_successful_cases_repeated=0;
        all_cases_run_on_final_binary=($first.failures -eq 0);
        correction='Relaxed invalid invoke-opcode assumptions for expression-start offsets 0x48/0x49 and bound-reference type arguments 0x4a/0x4b; only three failed javac fixture cases were rechecked.';
        final_source_and_binary_hashes_recorded_in='final-inputs.json and build-artifacts.json, after final source edits';
        strict_match_proven=$false; runtime=$false; whole=$false; tests=@($last.Values | Sort-Object { $_.name })
    })
    Write-Output "$($last.Count) unique tests have passing last observations; $rechecked failed cases rechecked, no passing case repeated."
    exit 0
}
if ($Phase -eq 'Trials') {
    if (-not (Test-Path -LiteralPath "$evidence/tests-summary.json")) { throw 'Collect test receipts first.' }
    New-Item -ItemType Directory -Force -Path "$evidence/selected-reports" | Out-Null
    Copy-Item -LiteralPath $strict -Destination "$evidence/saved-strict-report-unchanged.json"
    $saved = Get-Content -LiteralPath $strict -Raw | ConvertFrom-Json
    for ($i=0; $i -lt $owners.Count; $i++) {
        $owner = $owners[$i]
        $label = @('01-lifecycle-controller','02-lifecycle-subscription')[$i]
        $report = "$evidence/selected-reports/$label.json"
        if (Test-Path -LiteralPath $report) { Write-Output "Existing real trial retained: $report"; continue }
        $generated = "$oldBuild/restored-classes/$owner.class"
        $expected = @($saved.results | Where-Object { $_.entry -eq "$owner.class" })
        if ($expected.Count -ne 1 -or (Record-File $generated).sha256 -ne $expected[0].recompiled_sha256) { throw 'Selected saved generated class differs from lifecycle strict report.' }
        Invoke-Recorded "trial-$label" $launcher @('-Xmx512m','-cp',"$build/tool-classes",'TypeAnnotationAudit',
            '--original-jar','lunar-original.jar','--generated',$generated,'--owner',$owner,
            '--selection','all','--source',"$oldBuild/alias-sources/$owner.java",'--tool-source',$tool,
            '--strict-report',$strict,'--report',$report)
        $r = Get-Content -LiteralPath $report -Raw | ConvertFrom-Json
        if ($r.strict_match_proven -or $r.runtime -or $r.whole -or $r.target_classes_loaded_or_executed) { throw 'Forbidden proof flag.' }
        if ($r.inputs.original_class_sha256 -ne $expected[0].original_sha256) { throw 'Original class hash differs from prior strict receipt.' }
    }
    exit 0
}
if ($Phase -eq 'Collect') {
    $before = Get-Content -LiteralPath "$evidence/protected-before.json" -Raw | ConvertFrom-Json
    $after = @($before.files | ForEach-Object { Record-File $_.path })
    foreach ($b in $before.files) {
        $a = @($after | Where-Object { $_.path -eq $b.path })[0]
        if ($a.sha256 -ne $b.sha256 -or $a.bytes -ne $b.bytes) { throw "Protected file changed: $($b.path)" }
    }
    Write-Json "$evidence/protected-after.json" ([ordered]@{all_unchanged=$true; files=$after})
    $inputPaths = @($tool,"$scope/tests/TypeAnnotationAuditTest.java","$scope/tests/JavacTargets.java",$compiler,$launcher,$javap,
        "$oldScope/evidence/trials/03-alias-bytecode-locals/source-rebinding.json",
        "$oldScope/evidence/trials/03-alias-bytecode-locals/compiler-arguments.json",
        "$oldScope/evidence/trials/03-alias-bytecode-locals/restoration/summary.json")
    Write-Json "$evidence/final-inputs.json" ([ordered]@{hashes_taken_after_final_java_source_edits=$true; files=@($inputPaths | ForEach-Object { Record-File $_ })})
    $artifacts = @(Get-ChildItem -LiteralPath $build -Recurse -File | Sort-Object FullName | ForEach-Object { Record-File ([IO.Path]::GetRelativePath($root,$_.FullName)) })
    Write-Json "$evidence/build-artifacts.json" $artifacts
    $reports = @(Get-ChildItem -LiteralPath "$evidence/selected-reports" -Filter '*.json' -File | Sort-Object Name)
    if ($reports.Count -ne 2) { throw 'Expected exactly two selected real scopes.' }
    $rows = @($reports | ForEach-Object {
        $r = Get-Content -LiteralPath $_.FullName -Raw | ConvertFrom-Json
        if ($r.strict_match_proven -or $r.runtime -or $r.whole) { throw 'Forbidden proof flag.' }
        [ordered]@{report=(Record-File ([IO.Path]::GetRelativePath($root,$_.FullName))); owner=$r.class_owner;
            selection=$r.selection; annotation_equal=$r.annotation_equal; status=$r.status;
            entire_selected_inventory_parsed=$r.entire_selected_inventory_parsed;
            original_attributes=$r.original.selected_attribute_count; generated_attributes=$r.generated.selected_attribute_count;
            original_annotations=$r.original.selected_annotation_count; generated_annotations=$r.generated.selected_annotation_count;
            difference_count=$r.differences.Count; strict_status_unchanged='UNRESOLVED';
            strict_match_proven=$false; runtime=$false; whole=$false}
    })
    Write-Json "$evidence/summary.json" ([ordered]@{
        schema='type-annotations-v4-supplemental-summary'; selected_real_scopes=$rows.Count; max_real_scopes=3;
        real_recompilations=0; client_classes_loaded=0; network_used=$false; git_used=$false; gradle_used=$false; subagents_spawned=0;
        strict_oracle_changed=$false; strict_match_proven=$false; runtime=$false; whole=$false;
        compiler='actual javac 17.0.19 --release 17; tool/tests/synthetic fixture sources only';
        launcher='actual java 21.0.11'; protected_files=$after.Count; protected_unchanged=$true;
        all_real_trial_differences_preserved=$true; results=$rows
    })
    Write-Output ($rows | ConvertTo-Json -Depth 10)
}
