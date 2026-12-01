$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$scope = 'render-resource-extensions-v11'
$candidate = "decompiled/roundtrip-candidates/$scope"
$scratch = "fabric-mod/build/$scope"
$doc = "fabric-mod/docs/deobfuscation/roundtrip/$scope.md"
$owner = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
$expectedOracle = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
$expectedOriginal = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
function Abs([string]$p) { Join-Path $workspace $p }
function Hash([string]$p) { (Get-FileHash -LiteralPath (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant() }
function Pin([string]$p) { [ordered]@{path=$p;bytes=(Get-Item -LiteralPath (Abs $p)).Length;sha256=(Hash $p)} }
function Json([string]$p, $v) {
    $f = Abs $p
    if (Test-Path -LiteralPath $f) { throw "Refusing existing output: $p" }
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($f))
    [IO.File]::WriteAllText($f, ($v | ConvertTo-Json -Depth 80) + "`n", [Text.UTF8Encoding]::new($false))
}
function Text([string]$p,[string]$v) {
    if (Test-Path -LiteralPath (Abs $p)) { throw "Refusing existing output: $p" }
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName((Abs $p)))
    [IO.File]::WriteAllText((Abs $p),$v,[Text.UTF8Encoding]::new($false))
}
function ReadJson([string]$p) { Get-Content -LiteralPath (Abs $p) -Raw | ConvertFrom-Json }
function Tree([string]$p) {
    @(Get-ChildItem -LiteralPath (Abs $p) -Recurse -File -Force | Sort-Object FullName | ForEach-Object {
        if ($_.Attributes -band [IO.FileAttributes]::ReparsePoint) { throw 'Reparse point in owned tree' }
        Pin ([IO.Path]::GetRelativePath($workspace,$_.FullName).Replace('\','/'))
    })
}
function ZipTree([string]$source,[string]$output) {
    $rows = Tree $source
    $zip = [IO.Compression.ZipFile]::Open((Abs $output),[IO.Compression.ZipArchiveMode]::Create)
    try {
        foreach ($r in $rows) {
            $member = $r.path.Substring($source.Length+1)
            [void][IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip,(Abs $r.path),$member,[IO.Compression.CompressionLevel]::Optimal)
        }
    } finally { $zip.Dispose() }
    $readback = [Collections.Generic.List[object]]::new()
    $zip = [IO.Compression.ZipFile]::OpenRead((Abs $output))
    try {
        $names = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
        foreach ($e in $zip.Entries) {
            if (-not $names.Add($e.FullName)) { throw 'Duplicate archive entry' }
            $s = $e.Open()
            try { $h = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($s)).ToLowerInvariant() } finally { $s.Dispose() }
            $r = @($rows | Where-Object { $_.path -ceq "$source/$($e.FullName)" })
            if ($r.Count -ne 1 -or $r[0].sha256 -cne $h -or $r[0].bytes -ne $e.Length) { throw 'Archive readback mismatch' }
            $readback.Add([ordered]@{entry=$e.FullName;bytes=$e.Length;sha256=$h})
        }
        if ($readback.Count -ne $rows.Count) { throw 'Incomplete archive' }
    } finally { $zip.Dispose() }
    [ordered]@{archive=(Pin $output);members=@($readback.ToArray());complete_member_hash_readback=$true}
}

$protected = [Collections.Generic.List[object]]::new()
foreach ($p in @('lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1',"decompiled/render-complete/raw/$owner.java","$candidate/sources/$owner.java", "$candidate/evidence/original-roundtrip.json",'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe','C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe')) {
    if ([IO.Path]::IsPathRooted($p)) {
        $protected.Add([ordered]@{path=$p;bytes=(Get-Item -LiteralPath $p).Length;sha256=(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant();timing='AFTER_FIRST_USE_CURRENT_ONLY'})
    } else { $protected.Add((Pin $p)) }
}
$actualOracle = Hash 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
if ((Hash 'lunar-original.jar') -cne $expectedOriginal) { throw 'Original JAR drift' }
$run = "$scratch/original-roundtrip"
$durableRun = "$candidate/evidence/original-roundtrip/run"
$report = ReadJson "$durableRun/report.json"
$strict = ReadJson "$durableRun/class-equivalence.json"
if ($report.compile_exit -ne 0 -or $report.verification_exit -ne 1 -or $strict.selected -ne 1 -or $strict.unresolved -ne 1 -or $strict.matched -ne 0) { throw 'Unexpected diagnostic run' }
if ($strict.results[0].reason -cne 'unsupported method attribute RuntimeInvisibleTypeAnnotations') { throw 'Unexpected diagnostic reason' }

$reserved = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$references = [Collections.Generic.List[object]]::new()
function AddEntries($v) {
    if ($null -eq $v -or $v -is [string] -or $v -is [ValueType]) { return }
    foreach ($r in $v) {
        $s = if ($r -is [string]) { $r } elseif ($null -ne $r.PSObject.Properties['entry']) { $r.entry } elseif ($null -ne $r.PSObject.Properties['owner']) { $r.owner } else { $null }
        if ($s) { [void]$reserved.Add(($s -replace '\.class$','')) }
    }
}
function Reference([string]$p) {
    $references.Add((Pin $p)); $protected.Add((Pin $p)); ReadJson $p
}
$rv = Reference 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'
AddEntries $rv.confirmed_entries
AddEntries $rv.reserved_entries
$idx = Reference 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json'
AddEntries $idx.classes
# Follow the immutable previous links through both admission cycles, including every contribution.
$admission = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-008.json'
$seen = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
while ($admission -and $seen.Add($admission)) {
    $a = Reference $admission
    if ($null -ne $a.PSObject.Properties['contribution'] -and $null -ne $a.contribution.PSObject.Properties['path']) {
        $c = Reference $a.contribution.path
        if ($null -ne $c.PSObject.Properties['classes']) { AddEntries $c.classes }
        if ($null -ne $c.PSObject.Properties['entries']) { AddEntries $c.entries }
        if ($null -ne $c.PSObject.Properties['archive']) { AddEntries $c.archive.entries }
    }
    $admission = if ($null -ne $a.PSObject.Properties['previous'] -and $null -ne $a.previous.PSObject.Properties['path'] -and (Test-Path -LiteralPath (Abs $a.previous.path))) { $a.previous.path } else { $null }
}
foreach ($p in @('decompiled/roundtrip-candidates/render-resource-v9/evidence/accepted-classes.json','decompiled/roundtrip-candidates/render-resource-v10/accepted-classes.json','decompiled/roundtrip-candidates/render-math-v9/evidence/accepted-entries.json')) {
    $r = Reference $p
    if ($null -ne $r.PSObject.Properties['archive']) { AddEntries $r.archive.entries }
    if ($null -ne $r.PSObject.Properties['entries']) { AddEntries $r.entries }
}
Json "$candidate/evidence/reservations.json" ([ordered]@{
    schema='render-resource-extensions-v11-reservations-v1';recorded_after_diagnostic_run=$true
    baseline=[ordered]@{ordinary=303;adapted=319;union=622};known_excluded_identity_count=$reserved.Count
    candidate_owner=$owner;candidate_exact_identity_excluded=$reserved.Contains($owner)
    sources=@($references.ToArray());excluded_identities=@($reserved | Sort-Object)
    limitation='No usable v11 reservation/admission registry was identified. This is a bounded known-record deduplication check, not a claim of complete concurrent-worker coordination.'
})

$source = "$candidate/sources/$owner.java"
$snapshotRoot = "$candidate/evidence/tool-sources"
[void][IO.Directory]::CreateDirectory((Abs $snapshotRoot))
foreach ($p in @('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1')) {
    Copy-Item -LiteralPath (Abs $p) -Destination (Abs "$snapshotRoot/$([IO.Path]::GetFileName($p))")
    if ((Hash $p) -cne (Hash "$snapshotRoot/$([IO.Path]::GetFileName($p))")) { throw 'Tool snapshot mismatch' }
}
$supplierEntries = @(
    'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class',
    'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR.class',
    'org/jetbrains/annotations/Nullable.class'
)
$supplierRows = [Collections.Generic.List[object]]::new()
$originalRows = [Collections.Generic.List[object]]::new()
$jar = [IO.Compression.ZipFile]::OpenRead((Abs 'lunar-original.jar'))
try {
    foreach ($entry in $supplierEntries + "$owner.class") {
        $entries = @($jar.Entries | Where-Object FullName -CEQ $entry)
        if ($entries.Count -ne 1) { throw "Absent or duplicate donor: $entry" }
        $stream = $entries[0].Open()
        $ms = [IO.MemoryStream]::new()
        try { $stream.CopyTo($ms);$bytes=$ms.ToArray() } finally { $stream.Dispose();$ms.Dispose() }
        $h = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
        if ($entry -ceq "$owner.class") {
            $target = "$candidate/evidence/original-inspection/$entry"
            [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName((Abs $target)))
            [IO.File]::WriteAllBytes((Abs $target),$bytes)
            $originalRows.Add([ordered]@{entry=$entry;sha256=$h;bytes=$bytes.Length;inspection_copy=$target;role='ORIGINAL_INSPECTION_ONLY_NEVER_CANDIDATE'})
        } else {
            $supplierRows.Add([ordered]@{entry=$entry;sha256=$h;bytes=$bytes.Length;donor='lunar-original.jar';donor_sha256=$expectedOriginal;role='GENUINE_NONSELECTED_COMPILER_DECLARATION'})
        }
    }
    $closure = @($jar.Entries | Where-Object { $_.FullName -ceq "$owner.class" -or $_.FullName.StartsWith(($owner+'$'),[StringComparison]::Ordinal) } | ForEach-Object FullName | Sort-Object)
} finally { $jar.Dispose() }
Json "$candidate/evidence/dependencies.json" ([ordered]@{
    schema='render-resource-extensions-v11-dependencies-v1';ordered_classpath=@((Pin 'lunar-original.jar'))
    source_import_suppliers=@($supplierRows.ToArray());selected_binary_hidden=$report.hidden_classpath_classes
    exclusion_observed_in_compile_log=((Get-Content -LiteralPath (Abs "$run/compile.log") -Raw).Contains('hidden_classpath_classes_observed=['+$owner.Replace('/','.')+']'))
    platform='JDK 17 --release 17; java.lang, java.util.List and java.util.Set supplied by compiler platform'
    closure_claim='Direct source import suppliers only; transitive declaration/runtime closure is not established. Selected implementation was hidden through OriginalSourceCompiler lookup filtering.'
})
$classes = Tree "$run/classes"
Json "$candidate/evidence/stages.json" ([ordered]@{
    schema='render-resource-extensions-v11-stages-v1';source=(Pin $source)
    source_text_edits=0;actual_compiler_input=(Pin $source);original_closure=$closure
    original_inspection=@($originalRows.ToArray());raw_emitted_complete_class_files=$classes
    namespace_stage='NOT_INVOKED';member_name_stage='NOT_INVOKED';frame_stage='NOT_INVOKED'
    accepted_stage='NONE';strict=(Pin "$durableRun/class-equivalence.json")
    compiler_exit=$report.compile_exit;strict_exit=$report.verification_exit
    run_qualification='Diagnostic only: current shared verifier hash differs from mandated frozen pin; no acceptance is based on this comparison.'
})
$archive1 = ZipTree "$scratch" "$candidate/evidence/complete-build-snapshot.zip"
$archive2 = ZipTree "$run/classes" "$candidate/evidence/raw-emitted-classes.zip"
Json "$candidate/evidence/archives.json" @($archive1,$archive2)

Json "$candidate/evidence/command-receipts.json" ([ordered]@{
    schema='render-resource-extensions-v11-command-receipts-v1';timing='Reconstructed from saved native report and observed shell results; no claim of pre-execution receipts.'
    rejected_wrapper=[ordered]@{script='fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1';batch=$scope;exit=1;reason='Unknown batch: render-resource-extensions-v11';target_compiler_started=$false;qualification='Console diagnostic retained by reconstruction; no durable original wrapper log was captured.'}
    successful_dispatch=[ordered]@{executable='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe';argv=@('-Xmx768m','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','--workspace-root',$workspace,'--manifest',"$candidate/evidence/original-roundtrip.json",'--output',(Abs $run),'--javac','C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe','--timeout-seconds','180');exit=1;log=(Pin "$durableRun/original-roundtrip-launcher.log")}
    compiler=[ordered]@{argv=$report.compiler_command;exit=$report.compile_exit;log=(Pin "$durableRun/compile.log");arguments=(Pin "$durableRun/compiler-worker.args")}
    comparison=[ordered]@{argv=$report.verifier_command;exit=$report.verification_exit;log=(Pin "$durableRun/class-equivalence.log");report=(Pin "$durableRun/class-equivalence.json")}
    version_query=[ordered]@{argv=@('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe','-version');observed_version=$report.compiler_version;exit=0;exit_evidence='Runner proceeds only after version query exit 0.';log=(Pin "$durableRun/javac-version.log")}
    known_deviations=@('Official runner fixed -Xmx768m exceeds the inherited 512 MiB compiler / 256-512 MiB tool guidance.','Mandated frozen verifier SHA was not checked before compilation. Current verifier was used as-is and has a different hash.','Wrapper dispatcher rejects owned manifest because it reads only shared roundtrip-batches. Shared manifest/tool directories were not edited.','Initial read-only schema probes and one PowerShell syntax probe failed; their shell diagnostics exist in session history, not as original durable native logs.','Some broad file-name/content discovery queries returned active v11 peer names and a few matching JSON lines. No active peer evidence was used for recovery or admission; no claim that every discovery query was restricted to sealed trees is made.')
})

$reason = 'No qualified candidate: current shared verifier differs from the mandated frozen hash; its diagnostic run also reports unsupported method attribute RuntimeInvisibleTypeAnnotations. No bytes are accepted.'
$limitations = @(
    'Bounded one-owner diagnostic result; does not prove that the entire rendering/resource domain has no recoverable owners.',
    'Frozen-verifier identity prerequisite failed; the diagnostic report is not a qualifying unchanged-frozen-oracle result.',
    'Unsupported metadata remains unresolved; differences may be hidden by unresolved parsing.',
    'No complete v11 registry was available; known-record deduplication is not full concurrent coordination.',
    'Pins and tool snapshots were recorded after first read/use. Current equality is not historical protection proof.',
    'Official runner used a 768 MiB heap; this exceeds inherited worker heap guidance.',
    'No claim of source-text identity, runtime linkage/behavior, Fabric closure, JVM verification, pixel parity or whole-client readiness.',
    'Discovery queries included some active peer filenames/matching lines; those were not used for selection evidence or admission.'
)
Json "$candidate/accepted-classes.json" ([ordered]@{
    schema='render-resource-extensions-v11-accepted-classes-v1';status='ZERO_ADDITION_BLOCKED';reason=$reason
    policy='resolved-class-structure-v1';baseline=622;new_ordinary=0;new_adapted=0;new_complete_source_units=0
    classes=@();ordinary=@();adapted=@();accepted_archive=$null
    mandated_oracle_sha256=$expectedOracle;actual_diagnostic_oracle_sha256=$actualOracle
})
Json "$candidate/result.json" ([ordered]@{
    schema='render-resource-extensions-v11-result-v1';scope=$scope;status='ZERO_ADDITION_BLOCKED';reason=$reason
    baseline=[ordered]@{ordinary=303;adapted=319;union=622};new_ordinary=0;new_adapted=0;new_union=0;new_complete_source_units=0
    attempted_source_units=1;attempted_original_classes=$closure.Count;emitted_classes=$classes.Count;accepted_classes=0
    diagnostic=[ordered]@{compiler_exit=$report.compile_exit;strict_exit=$report.verification_exit;dispatcher_exit=1;matched=$strict.matched;mismatched=$strict.mismatched;unresolved=$strict.unresolved;errors=@($strict.errors);reason=$strict.results[0].reason;qualifying_frozen_verifier_run=$false}
    oracle=[ordered]@{mandated_sha256=$expectedOracle;actual_sha256=$actualOracle;pin_match=($expectedOracle -ceq $actualOracle);source_unmodified_by_worker=$true}
    compiler_hypotheses_used=1;target_compiler_invocations=1;diagnostic_comparison_invocations=1;qualified_comparison_invocations=0
    optional_subset_compilations=0;adaptations=0;target_execution=$false;git_operations=0;downloads=0;delegation=0
    evidence=@('evidence/stages.json','evidence/reservations.json','evidence/dependencies.json','evidence/archives.json','evidence/command-receipts.json')
    limitations=$limitations;global_totals_modified=$false;whole_client_readiness='UNKNOWN';background_writes_remaining=0
})
Json "$candidate/protected-hashes.json" ([ordered]@{
    schema='render-resource-extensions-v11-protected-hashes-v1';timing='AFTER_FIRST_READ_AND_USE_CURRENT_ONLY'
    qualification='Input hashes from the native report bind inputs at runner invocation. Additional pins and source snapshots were recorded after the run. These do not prove before-first-read protection.'
    files=@($protected.ToArray());mandated_oracle_sha256=$expectedOracle;actual_oracle_sha256=$actualOracle;frozen_oracle_pin_matches=($expectedOracle -ceq $actualOracle)
})
$md = @"
# Render resource extensions v11

**Zero additions: 0 ordinary, 0 adapted, 0 accepted complete source units.** The known admission snapshot remains 622 identities (303 ordinary + 319 adapted). Whole-client readiness is unknown.

One unchanged CFR resource-manager bridge source was compiled with JDK 17.0.19, release 17, annotation processing and implicit compilation disabled, an empty sourcepath, and the selected implementation hidden from genuine original-JAR lookup. It emitted the complete one-class owner, with no nested members. Source SHA-256: d8a651800c454d4a27abc734bcf52b50cbf044181c477d07bed15862c347d886.

The official OriginalRoundtrip implementation completed compilation with exit 0, then comparison with exit 1: 0 MATCH, 0 MISMATCH, 1 UNRESOLVED, reason **unsupported method attribute RuntimeInvisibleTypeAnnotations**. No adapter was invoked and no class is promoted. The saved full strict report and all native compiler/verifier classes, arguments and logs remain under evidence/original-roundtrip/run/. Complete scratch and emission archives have per-member SHA-256 readback records.

The comparison is **diagnostic only**. The shared verifier was used unchanged by this worker, but its actual SHA-256 is $actualOracle, different from the mandated $expectedOracle. The required pin was checked too late. The official runner also hardcodes a 768 MiB heap, exceeding inherited worker heap guidance. Neither deviation is waived. Zero additions require no acceptance from that comparison.

The PowerShell batch wrapper first rejected the owned manifest as an unknown batch (exit 1, no compilation). Direct invocation of the official Java coordinator then used the owned manifest and scratch directory. No shared tool or batch manifest was edited. The rejected wrapper receipt is reconstructed from the observed console, not an original durable log.

Known-record reservation checks follow the prior admission chain and exclude render-resource v9/v10 and render-math v9 accepted identities. No complete v11 coordination registry was available. Discovery included broad queries that returned active peer filenames and a few matching JSON lines; those results supplied no candidate evidence or admission. This handoff makes no claim of complete concurrent coordination or exhaustive domain recovery.

Original inspection bytes are labeled separately and never used as candidate output. Exact source/compiler inputs, genuine direct import supplier hashes, full failed comparison and all emissions are preserved. Current tool snapshots and protection pins were taken after first read/use and do not prove historical protection timing. No Git, downloads, delegation, target execution, byte grafting, metadata removal or shared edits occurred.

RESULT and accepted-class JSON records report zero classes. inventory.json is the terminal write and covers the owned candidate, matching document and uniquely named scratch tree, excluding only itself. The seal validation checks saved evidence and packaging; it is not a successful structural comparison.
"@
Text "$candidate/RESULT.md" ($md + "`n")
Text $doc ($md + "`n")

$checks = [Collections.Generic.List[object]]::new()
function Check([string]$name,[bool]$ok) { $checks.Add([ordered]@{check=$name;pass=$ok});if(-not $ok){throw "Seal check failed: $name"} }
Check 'raw source exactly equals compiler input' ((Hash "decompiled/render-complete/raw/$owner.java") -ceq (Hash $source))
Check 'original archive pin' ((Hash 'lunar-original.jar') -ceq $expectedOriginal)
Check 'diagnostic report binds current oracle input' (@($report.inputs | Where-Object { $_.path -ceq 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java' })[0].sha256 -ceq $actualOracle)
Check 'complete original owner closure' ($closure.Count -eq 1 -and $closure[0] -ceq "$owner.class")
Check 'complete raw emitted owner closure' ($classes.Count -eq 1 -and $classes[0].path -ceq "$run/classes/$owner.class")
Check 'raw class report binding' ($classes[0].sha256 -ceq $strict.results[0].recompiled_sha256)
Check 'original inspection report binding' ($originalRows[0].sha256 -ceq $strict.results[0].original_sha256)
Check 'known reservation records exclude no attempted owner' (-not $reserved.Contains($owner))
Check 'zero accepted classes' (@((ReadJson "$candidate/accepted-classes.json").classes).Count -eq 0)
foreach ($p in $protected) {
    $file = if ([IO.Path]::IsPathRooted($p.path)) { $p.path } else { Abs $p.path }
    Check ("current protected input: " + $p.path) ((Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash.ToLowerInvariant() -ceq $p.sha256)
}
foreach ($p in (Tree $scratch)) {
    $relative = $p.path.Substring(($run+'/').Length)
    $copy = if ($p.path -ceq "$scratch/original-roundtrip-launcher.log") { "$durableRun/original-roundtrip-launcher.log" } else { "$durableRun/$relative" }
    Check ("scratch durable copy: " + $p.path) ((Hash $copy) -ceq $p.sha256)
}
Json "$candidate/evidence/validation.json" ([ordered]@{schema='render-resource-extensions-v11-seal-validation-v1';status='SAVED_EVIDENCE_PACKAGING_PASS_WITH_DECLARED_DEVIATIONS';check_count=$checks.Count;checks=@($checks.ToArray());structural_acceptance=$false;frozen_oracle_pin_status='FAIL_RECORDED_NOT_WAIVED';runtime_tested=$false})
$files = @((Tree $candidate) + (Tree $scratch) + (Pin $doc) | Sort-Object path)
$inventory = [ordered]@{
    schema='render-resource-extensions-v11-terminal-inventory-v1';scope=$scope;terminal_write=$true
    sealed_utc=[DateTime]::UtcNow.ToString('o');owned_paths=@($candidate,$scratch,$doc)
    excludes_only=@("$candidate/inventory.json");new_ordinary=0;new_adapted=0;new_complete_source_units=0
    attempted_source_units=1;emitted_classes=1;accepted_classes=0;artifact_count=$files.Count
    background_writes_remaining=0;files=$files
}
Json "$candidate/inventory.json" $inventory
Write-Output (([ordered]@{inventory="$candidate/inventory.json";sha256=(Hash "$candidate/inventory.json");artifacts=$files.Count;new_ordinary=0;new_adapted=0;new_complete_source_units=0;seal_checks=$checks.Count} | ConvertTo-Json -Compress))
