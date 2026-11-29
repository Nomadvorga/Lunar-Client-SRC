#requires -Version 7.0
<# Freeze an explicit selection from existing reports only; never execute Java. #>
[CmdletBinding()]
param([string]$RepoRoot = (Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
$RepoRoot = [IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$own = 'decompiled/roundtrip-candidates/verified-source-bundle-v4'
$selectionPath = "$own/selection.json"
Vsb-Require (-not (Test-Path (Join-Path $RepoRoot $selectionPath))) 'selection already frozen'
$script:files = @{}
$script:protected = @{}
$script:commands = [Collections.Generic.List[object]]::new()
function Ref([string]$Path, [string]$Expected = '') {
    $p = Vsb-Path $RepoRoot $Path -MustExist
    $sha = Vsb-Hash $p
    if ($Expected) { Vsb-Require ($sha -ceq $Expected) "historical hash changed: $Path" }
    $script:protected[$Path] = $sha
    return [ordered]@{ path = $Path; sha256 = $sha }
}
function Copy-Ref($Ref, [string]$Role = 'evidence', [string]$Destination = '') {
    [void](Vsb-CheckRef $RepoRoot $Ref)
    if (-not $Destination) { $Destination = 'inputs/' + $Ref.path }
    if ($script:files.ContainsKey($Ref.path)) {
        Vsb-Require ($script:files[$Ref.path].sha256 -ceq $Ref.sha256 -and $script:files[$Ref.path].destination -ceq $Destination) "conflicting file selection: $($Ref.path)"
    } else {
        $script:files[$Ref.path] = [ordered]@{ path = $Ref.path; sha256 = $Ref.sha256; role = $Role; destination = $Destination }
    }
    return $Ref
}
function Evidence([string]$Path, [string]$Expected = '') { Copy-Ref (Ref $Path $Expected) }
function Tool([string]$Path, [string]$Expected = '') { Copy-Ref (Ref $Path $Expected) 'tool' }
function Spec([string]$Path, [string]$Expected = '') { Copy-Ref (Ref $Path $Expected) 'spec' }
function Json([string]$Path) { Vsb-Json (Vsb-Path $RepoRoot $Path -MustExist) }
function Rel([string]$Path) {
    $full = [IO.Path]::GetFullPath($Path)
    $relative = [IO.Path]::GetRelativePath($RepoRoot, $full).Replace('\','/')
    Vsb-SafeRelative $relative
    return $relative
}
function Record-Inputs($Report) {
    foreach ($input in $Report.inputs) {
        $r = Ref $input.path $input.sha256
        if ($input.path -eq 'lunar-original.jar') { continue }
        if ($input.path -match '\.jar$') { [void](Copy-Ref $r 'dependency') }
        elseif ($input.path -match '^fabric-mod/tools/.*\.java$|/tools/.*\.java$') { [void](Copy-Ref $r 'tool') }
        elseif ($input.path -notmatch '\.java$') { [void](Copy-Ref $r 'spec') }
    }
}
function Check([object]$ReportRef, [string]$Pointer, $Value) {
    return [ordered]@{ report = $ReportRef; pointer = $Pointer; value = $Value }
}
function Transform([string]$Name, $InputRef, $OutputRef, [array]$Tools, [array]$Specs, [array]$Evidence, [array]$Checks) {
    return [ordered]@{ name = $Name; inputClass = $InputRef; outputClass = $OutputRef; tools = $Tools; specs = $Specs; evidence = $Evidence; proofChecks = $Checks }
}

$checkpoint = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-third-cycle'
$ledgerRef = Evidence "$checkpoint/cumulative-ledger.json"
$ledger = Json $ledgerRef.path
Vsb-Require ($ledger.schema -ceq 'original-roundtrip-cumulative-ledger-v1' -and $ledger.unique_structurally_matched_classes_any_batch -eq 139) 'expected unchanged 139 ordinary baseline'
$original = Ref 'lunar-original.jar' $ledger.original_jar_sha256
[void](Tool 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java' $ledger.oracle_sha256)
[void](Tool 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java')
[void](Tool 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java')
[void](Tool 'fabric-mod/tools/deobfuscation/SourceRecovery.java')
[void](Copy-Ref (Ref 'fabric-mod/tools/deobfuscation/SOURCE-RECOVERY.md') 'documentation')
foreach ($run in $ledger.runs) {
    [void](Evidence "$checkpoint/$($run.checked_ledger)" $run.checked_ledger_sha256)
    [void](Evidence "$($run.run)/summary.json" $run.summary_sha256)
}
$reportCache = @{}
$classRows = [Collections.Generic.List[object]]::new()
$allCandidates = [Collections.Generic.List[object]]::new()
foreach ($class in $ledger.classes) {
    if (-not $class.any_candidate_matches) { continue }
    $alternatives = [Collections.Generic.List[object]]::new()
    foreach ($observation in $class.observations) {
        if ($observation.status -cne 'MATCH') { continue }
        $base = "$($observation.run)/$($observation.batch)"
        if (-not $reportCache.ContainsKey($base)) {
            Write-Host "Read-only selection: $($observation.batch)"
            $reportRef = Evidence "$base/report.json" $observation.report_sha256
            $comparisonRef = Evidence "$base/class-equivalence.json" $observation.comparison_sha256
            $report = Json $reportRef.path
            Vsb-Require ($report.schema -ceq 'original-roundtrip-result-v1' -and $report.compile_exit -eq 0 -and $report.classfile_rewriting -eq $false) 'not ordinary successful compilation'
            Record-Inputs $report
            $declared = [Collections.Generic.List[object]]::new()
            foreach ($input in $report.inputs) {
                if ($input.path -notmatch '\.java$' -or $input.path -match '^fabric-mod/tools/|/tools/') { continue }
                foreach ($owner in (Vsb-JavaOwners (Vsb-Path $RepoRoot $input.path -MustExist))) {
                    $declared.Add(@{ owner = $owner; source = (Ref $input.path $input.sha256) })
                }
            }
            [void](Copy-Ref (Ref "$base/compiler.args") 'command')
            [void](Evidence "$base/javac-version.log")
            $script:commands.Add([ordered]@{ pipeline = 'ordinary'; batch = $report.batch; release = $report.release; compilerVersion = $report.compiler_version; originalCommand = $report.compiler_command; originalVerifierCommand = $report.verifier_command; args = (Ref "$base/compiler.args"); inputReport = $reportRef; replayedHere = $false })
            $reportCache[$base] = @{ reportRef = $reportRef; comparisonRef = $comparisonRef; report = $report; declared = $declared; results = (Json $comparisonRef.path).results }
        }
        $cached = $reportCache[$base]
        Vsb-Require ($cached.reportRef.sha256 -ceq $observation.report_sha256 -and $cached.comparisonRef.sha256 -ceq $observation.comparison_sha256) 'observation/report disagreement'
        $classRef = Ref "$base/classes/$($class.entry)" $observation.recompiled_sha256
        $meta = Vsb-ClassSource (Vsb-Path $RepoRoot $classRef.path -MustExist)
        Vsb-Require (($meta.internalName + '.class') -ceq $class.entry) 'classfile this_class mismatch'
        $owners = @($cached.declared | Where-Object { $meta.internalName -ceq $_.owner -or $meta.internalName.StartsWith($_.owner + '$', [StringComparison]::Ordinal) })
        Vsb-Require ($owners.Count -eq 1) "ambiguous declared source ownership: $($class.entry)"
        $owner = $owners[0]
        $unprovenSiblings = @($cached.results | Where-Object { ($_.entry -ceq ($owner.owner + '.class') -or $_.entry.StartsWith($owner.owner + '$', [StringComparison]::Ordinal)) -and $_.status -cne 'MATCH' })
        Vsb-Require ($unprovenSiblings.Count -eq 0) "source would bring unproven sibling classes: $($owner.source.path)"
        $alternatives.Add(@{ source = $owner.source; classRef = $classRef; meta = $meta; owner = $owner.owner; cached = $cached; batch = $observation.batch; complete = $observation.complete_batch_match })
    }
    Vsb-Require ($alternatives.Count -gt 0) "no source for $($class.entry)"
    # Every choice is frozen by exact SHA, including overlapping v1/v2 sources.
    $chosen = @($alternatives | Sort-Object @{ Expression = { if ($_.complete) { 0 } else { 1 } } }, @{ Expression = { $_.source.path } } -CaseSensitive)[0]
    $choices = @($alternatives | ForEach-Object { [ordered]@{ path = $_.source.path; sha256 = $_.source.sha256; compilationReport = $_.cached.reportRef; verificationReport = $_.cached.comparisonRef } } | Sort-Object path -CaseSensitive -Unique)
    $sourceRelative = $chosen.owner.Substring(0, $chosen.owner.LastIndexOf('/') + 1) + [IO.Path]::GetFileName($chosen.source.path)
    [void](Copy-Ref $chosen.source 'source' ('sources/ordinary/' + $sourceRelative))
    $classRows.Add([ordered]@{
        entry = $class.entry; pipeline = 'ordinary'; source = $chosen.source; sourceChoices = $choices
        explicitSourceSha256 = $chosen.source.sha256; choiceReason = 'Complete passing batch preferred, then ordinal source path; exact selected SHA is authoritative.'
        sourceRepresentation = 'recorded-compilation-input'; finalClassNamespace = 'original-binary-namespace'
        binding = [ordered]@{ kind = 'recorded-input-declared-owner'; candidateClass = $chosen.classRef; internalName = $chosen.meta.internalName; sourceFile = $chosen.meta.sourceFile; declaredOwner = $chosen.owner }
        compileEvidence = $chosen.cached.reportRef; verificationReport = $chosen.cached.comparisonRef; verifiedClass = $chosen.classRef
        provenance = @($chosen.cached.reportRef, $ledgerRef); transforms = @()
        historicalBatch = $chosen.batch; historicalWholeBatchPassed = $chosen.complete
    })
    foreach ($a in $alternatives) { $allCandidates.Add([ordered]@{ entry = $class.entry; source = $a.source; verificationReport = $a.cached.comparisonRef; compilationReport = $a.cached.reportRef }) }
}
Vsb-Require ($classRows.Count -eq 139) 'ordinary selection is not exactly 139'
Write-Host 'Ordinary 139 source bindings resolved; selecting seven adapted proof chains.'

# The seven adapted proofs are deliberately separate from the ordinary ledger.
$finalRef = Evidence 'decompiled/roundtrip-candidates/frame-liveness/evidence/final-result.json'
$final = Json $finalRef.path
Vsb-Require ($final.selected_classes -eq 7 -and $final.matched -eq 7 -and $final.mismatched -eq 0 -and $final.unresolved -eq 0 -and $final.original_jar_sha256 -ceq $original.sha256) 'seven-class final checkpoint changed'
$pruneTool = Tool 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java' $final.tool_source_sha256
$namesTool = Tool 'fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java'
$f3ExecutedRef = Evidence $final.f3.executed_strict_gate_evidence
$f3ResumeRef = Evidence $final.f3.current_safety_and_byte_identity_evidence
$f3Executed = Json $f3ExecutedRef.path
$f3Resume = Json $f3ResumeRef.path
$f3StrictRef = @($f3Resume.strict_reports | Where-Object kind -eq 'original-to-pruned')[0]
$f3ProofRef = Evidence (Rel $f3StrictRef.path) $f3StrictRef.sha256
$f3Proof = Json $f3ProofRef.path
$f3Base = 'fabric-mod/build/deobfuscation/original-roundtrip/20261129-170643-7fe15a36/f3-v2'
$f3CompileRef = Evidence "$f3Base/report.json"
$f3Compile = Json $f3CompileRef.path
Record-Inputs $f3Compile
[void](Copy-Ref (Ref "$f3Base/compiler.args") 'command')
$script:commands.Add([ordered]@{ pipeline = 'adapted'; batch = 'f3'; compilerVersion = $f3Compile.compiler_version; originalCommand = $f3Compile.compiler_command; args = (Ref "$f3Base/compiler.args"); replayedHere = $false })
foreach ($r in $f3Proof.results) {
    Vsb-Require ($r.status -ceq 'MATCH' -and $r.differences.Count -eq 0) 'F3 strict failure'
    $raw = Ref "$f3Base/classes/$($r.entry)"
    $meta = Vsb-ClassSource (Vsb-Path $RepoRoot $raw.path -MustExist)
    $owners = @(
        foreach ($input in $f3Compile.inputs) {
            if ($input.path -match '\.java$' -and $input.path -notmatch '^fabric-mod/tools/') {
                foreach ($o in (Vsb-JavaOwners (Vsb-Path $RepoRoot $input.path -MustExist))) { if ($o -ceq $meta.internalName) { @{ owner = $o; source = (Ref $input.path $input.sha256) } } }
            }
        }
    )
    Vsb-Require ($owners.Count -eq 1) 'F3 ambiguous exact declared source'
    $source = $owners[0].source
    $pruned = Ref "$($final.f3.output)/$($r.entry)" $r.recompiled_sha256
    $idx = @($f3Resume.selected_hashes.entry).IndexOf($r.entry)
    Vsb-Require ($idx -ge 0) 'F3 missing resumed identity row'
    $hashRow = $f3Resume.selected_hashes[$idx]
    Vsb-Require ($hashRow.raw_sha256 -ceq $raw.sha256 -and $hashRow.pruned_sha256 -ceq $pruned.sha256 -and $hashRow.byte_identical_to_accepted_strict_output -eq $true) 'F3 resumed byte identity changed'
    $checks = @((Check $f3ResumeRef "/selected_hashes/$idx/raw_sha256" $raw.sha256), (Check $f3ResumeRef "/selected_hashes/$idx/pruned_sha256" $pruned.sha256))
    $t = Transform 'candidate-only-dead-frame-local-pruning/uniform-compact-v1' $raw $pruned @($pruneTool) @() @($f3ResumeRef, $f3ExecutedRef) $checks
    [void](Copy-Ref $source 'source' ('sources/adapted/f3/' + $r.entry.Replace('.class','.java')))
    $classRows.Add([ordered]@{
        entry = $r.entry; pipeline = 'adapted'; source = $source; sourceChoices = @($source); explicitSourceSha256 = $source.sha256
        sourceRepresentation = 'recorded-compilation-input'; finalClassNamespace = 'original-binary-namespace'
        binding = [ordered]@{ kind = 'recorded-input-declared-owner'; candidateClass = $raw; internalName = $meta.internalName; sourceFile = $meta.sourceFile; declaredOwner = $owners[0].owner }
        compileEvidence = $f3CompileRef; verificationReport = $f3ProofRef; verifiedClass = $pruned
        provenance = @($f3CompileRef, $f3ExecutedRef, $f3ResumeRef, $finalRef); transforms = @($t)
        disclosure = [ordered]@{ plainJavacMatch = $false; sourceTextIdentity = $false; proofMode = 'CARRIED_FORWARD_BYTE_IDENTICAL_INPUTS'; namespaceRewriteOfSource = $false }
    })
}

$handoffRef = Evidence $final.handoffs.evidence
$handoff = Json $handoffRef.path
for ($i = 0; $i -lt $handoff.results.Count; $i++) {
    $h = $handoff.results[$i]
    $kind = @('fps','config')[$i]
    $nameSummaryPath = if ($kind -ceq 'fps') { 'decompiled/roundtrip-candidates/fps-v3/evidence/names-run-01/summary.json' } else { 'decompiled/roundtrip-candidates/fps-v3/evidence/config-handoff/trial-01/summary.json' }
    $nameSummaryRef = Evidence $nameSummaryPath
    $ns = Json $nameSummaryPath
    $source = Ref $ns.source.path $ns.source.sha256
    $map = Spec $ns.mapping.path $ns.mapping.sha256
    [void](Tool $ns.tool.path $ns.tool.sha256)
    $nameSummaryDir = $nameSummaryPath.Substring(0, $nameSummaryPath.LastIndexOf('/'))
    if ($kind -ceq 'fps') {
        $assocRef = Evidence "$nameSummaryDir/source-pipeline-association.json"
        $assoc = Json $assocRef.path
        foreach ($key in @('priorCompileReceipt','priorCompileCommand','priorPipelineProof')) { [void](Evidence $assoc[$key].path $assoc[$key].sha256) }
        $compileRef = Ref $assoc.priorCompileCommand.path $assoc.priorCompileCommand.sha256
        $compile = Json $compileRef.path
        $compileReceipt = Json $assoc.priorCompileReceipt.path
        Vsb-Require ($compileReceipt.exitCode -eq 0) 'FPS missing recorded successful compiler receipt'
        $raw = Ref $assoc.stages[0].compiledClass.path $assoc.stages[0].compiledClass.sha256
        $restored = Ref $assoc.stages[1].restored.path $assoc.stages[1].restored.sha256
        $renamed = Ref $assoc.stages[2].output.path $assoc.stages[2].output.sha256
        $aliasTool = Tool $assoc.stages[1].helper.path $assoc.stages[1].helper.sha256
        $aliasSpec = Spec $assoc.stages[1].spec.path $assoc.stages[1].spec.sha256
        foreach ($input in $compile.inputs) {
            if ($input.path.StartsWith('C:')) { continue }
            [void](Ref $input.path $input.sha256)
            if ($input.path -match '\.jar$' -and $input.path -notmatch 'compile-view\.jar$') { [void](Copy-Ref (Ref $input.path $input.sha256) 'dependency') }
            elseif ($input.path -notmatch '\.jar$|\.java$') { [void](Copy-Ref (Ref $input.path $input.sha256) 'command') }
        }
        $transformList = @(
            (Transform 'audited-compiler-type-view-and-inverse-class-type-restoration' $raw $restored @($aliasTool) @($aliasSpec) @($assocRef) @((Check $assocRef '/stages/1/raw/sha256' $raw.sha256), (Check $assocRef '/stages/1/restored/sha256' $restored.sha256)))
            (Transform 'explicit-synthetic-method-name-restoration' $restored $renamed @($namesTool) @($map) @($assocRef) @((Check $assocRef '/stages/2/input/sha256' $restored.sha256), (Check $assocRef '/stages/2/output/sha256' $renamed.sha256)))
        )
        $extra = @($assocRef, (Ref $assoc.priorCompileReceipt.path), (Ref $assoc.priorCompileCommand.path), (Ref $assoc.priorPipelineProof.path))
        $representation = 'raw-compiler-namespace'
        $script:commands.Add([ordered]@{ pipeline = 'adapted'; batch = 'fps'; originalCompileCommand = $compile; replayedHere = $false; originalDerivedCompileViewExternalOnly = $assoc.stages[0].compileView })
    } else {
        $compileRef = Evidence $ns.priorCoordinatorReport.path $ns.priorCoordinatorReport.sha256
        $compile = Json $compileRef.path
        Record-Inputs $compile
        $raw = Ref $ns.inputClass.path $ns.inputClass.sha256
        $renamed = Ref $ns.outputClass.path $ns.outputClass.sha256
        $transformList = @(
            (Transform 'explicit-four-synthetic-method-name-restoration' $raw $renamed @($namesTool) @($map) @($nameSummaryRef) @((Check $nameSummaryRef '/inputClass/sha256' $raw.sha256), (Check $nameSummaryRef '/outputClass/sha256' $renamed.sha256)))
        )
        $extra = @($compileRef, (Evidence $ns.correspondence.path $ns.correspondence.sha256))
        $representation = 'recorded-compilation-input'
        $argsPath = $ns.priorCoordinatorReport.path.Replace('/report.json','/compiler.args')
        [void](Copy-Ref (Ref $argsPath) 'command')
        $script:commands.Add([ordered]@{ pipeline = 'adapted'; batch = 'config'; compilerVersion = $compile.compiler_version; originalCommand = $compile.compiler_command; transformationCommand = $ns.transformationCommand; args = (Ref $argsPath); replayedHere = $false })
    }
    $meta = Vsb-ClassSource (Vsb-Path $RepoRoot $raw.path -MustExist)
    $sourceOwners = Vsb-JavaOwners (Vsb-Path $RepoRoot $source.path -MustExist)
    Vsb-Require ($meta.internalName -cin $sourceOwners -and ($meta.internalName + '.class') -ceq $h.entry) 'adapted source owner is not exact'
    $pruned = Ref "$(Rel $handoff.build)/$kind/pruned/$($h.entry)" $h.pruned_sha256
    $strictRef = Evidence "$(Rel $handoff.build)/$kind/original-to-pruned.json"
    $checks = @((Check $handoffRef "/results/$i/input_sha256" $renamed.sha256), (Check $handoffRef "/results/$i/pruned_sha256" $pruned.sha256))
    $transformList += Transform 'candidate-only-dead-frame-local-pruning/uniform-compact-v1' $renamed $pruned @($pruneTool) @() @($handoffRef) $checks
    [void](Copy-Ref $source 'source' ("sources/adapted/$kind/$representation/" + $h.entry.Replace('.class','.java')))
    $classRows.Add([ordered]@{
        entry = $h.entry; pipeline = 'adapted'; source = $source; sourceChoices = @($source); explicitSourceSha256 = $source.sha256
        sourceRepresentation = $representation; finalClassNamespace = 'original-binary-namespace'
        binding = [ordered]@{ kind = 'recorded-input-declared-owner'; candidateClass = $raw; internalName = $meta.internalName; sourceFile = $meta.sourceFile; declaredOwner = $meta.internalName }
        compileEvidence = $compileRef; verificationReport = $strictRef; verifiedClass = $pruned
        provenance = @($extra) + @($nameSummaryRef, $handoffRef, $finalRef); transforms = $transformList
        disclosure = [ordered]@{ plainJavacMatch = $false; sourceTextIdentity = $false; namespaceRewriteOfSource = $false; rawSourcePreserved = $true; compilerNamespaceDiffersFromFinalDependencyNamespace = ($kind -ceq 'fps') }
    })
}

# Copy exact authored support, dependency/spec and command inputs, not class outputs.
foreach ($dir in @('decompiled/roundtrip-candidates/fps-v2/alias-experiment/evidence/alias-run-01', 'decompiled/roundtrip-candidates/fps-v3/evidence/names-run-01', 'decompiled/roundtrip-candidates/fps-v3/evidence/config-handoff/trial-01', (Rel $f3Executed.build), (Rel $f3Resume.build), "$(Rel $handoff.build)/fps", "$(Rel $handoff.build)/config")) {
    foreach ($cmd in (Get-ChildItem -LiteralPath (Join-Path $RepoRoot $dir) -File | Where-Object { $_.Name -match '(?:-command|\.command)\.json$|\.args$' })) {
        [void](Copy-Ref (Ref (Rel $cmd.FullName)) 'command')
    }
}
foreach ($depDir in @('decompiled/roundtrip-candidates/fps-v3/dependencies', 'decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies')) {
    foreach ($dep in (Get-ChildItem -LiteralPath (Join-Path $RepoRoot $depDir) -Filter '*.jar' -File)) { [void](Copy-Ref (Ref (Rel $dep.FullName)) 'dependency') }
}
foreach ($docPath in @('fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v4.md', "$own/README.md")) { [void](Copy-Ref (Ref $docPath) 'documentation') }
foreach ($p in @('decompiled/roundtrip-candidates/frame-liveness/reproduce.ps1', 'decompiled/roundtrip-candidates/frame-liveness/complete-handoffs.ps1', 'decompiled/roundtrip-candidates/fps-v3/reproduce.ps1')) {
    if (Test-Path (Join-Path $RepoRoot $p) -PathType Leaf) { [void](Copy-Ref (Ref $p) 'tool') }
}
foreach ($inputPath in $handoff.asm_dependencies_sha256.Keys) {
    $sha = $handoff.asm_dependencies_sha256[$inputPath]
    if ([IO.Path]::GetFullPath($inputPath).StartsWith($RepoRoot + '\', [StringComparison]::OrdinalIgnoreCase)) {
        [void](Copy-Ref (Ref (Rel $inputPath) $sha) 'dependency')
    } else {
        Vsb-NoLinks $inputPath
        Vsb-Require ((Vsb-Hash $inputPath) -ceq $sha) 'external ASM dependency changed'
        # External dependency is snapshotted only in this owned durable scope.
        $snapshot = "$own/dependencies/" + [IO.Path]::GetFileName($inputPath)
        $target = Vsb-Path $RepoRoot $snapshot
        Vsb-Require (-not (Test-Path $target)) 'dependency snapshot already exists'
        [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($target))
        [IO.File]::Copy($inputPath, $target, $false)
        [void](Copy-Ref (Ref $snapshot $sha) 'dependency')
    }
}
Vsb-Require (@($classRows | Where-Object pipeline -eq ordinary).Count -eq 139 -and @($classRows | Where-Object pipeline -eq adapted).Count -eq 7) 'expected 139+7'
$ordinaryEntries = @($classRows | Where-Object pipeline -eq ordinary | ForEach-Object entry | Sort-Object -CaseSensitive)
Vsb-Require (($ordinaryEntries -join "`n") -ceq ((@($ledger.structurally_matched_entries_any_batch | Sort-Object -CaseSensitive)) -join "`n")) 'ordinary baseline changed'
Vsb-NewJson (Join-Path $RepoRoot "$own/historical-commands.json") ([ordered]@{ schema = 'verified-source-bundle-historical-commands-v4'; executedHere = $false; commands = @($script:commands) })
[void](Copy-Ref (Ref "$own/historical-commands.json") 'command')
foreach ($p in @('fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1', "$own/Prepare-Selection.ps1", "$own/Test-MaterializeVerifiedSources.ps1")) { [void](Copy-Ref (Ref $p) 'tool') }
$manifest = [ordered]@{
    schema = 'verified-source-selection-v4'; originalJar = $original
    scope = [ordered]@{ ordinaryClasses = 139; adaptedClasses = 7; sourceUnits = @($script:files.Values | Where-Object role -eq source).Count; wholeClientBuild = $false; restIncomplete = $true; runtimeEquivalence = $false; sourceTextIdentity = $false; omittedProvenBaselineEntries = @(); outsideScope = 'All original main-JAR entries outside these 146 unique identities, all failed/unresolved candidates, historical 92 metadata-restored Apollo classes, and separate WebOSR archive.' }
    ordinaryBaseline = $ledgerRef; adaptedBaseline = $finalRef
    sourceOwnershipPolicy = 'Exact recorded compiler input hash plus lexically declared fully qualified top-level owner and generated this_class; nested/anonymous suffixes share the declaration owner. SourceFile is cross-checked if present; -g:none often omits it. Paths are never inferred from obfuscated package prefixes.'
    classes = @($classRows | Sort-Object entry -CaseSensitive)
    files = @($script:files.Values | Sort-Object destination -CaseSensitive)
    externalDependencies = @($original, [ordered]@{ kind = 'toolchains'; requirement = 'PowerShell 7+ for materialization; historical JDK8/JDK17/JDK21/JDK25 exact versions and launcher hashes are in unchanged commands/reports. Java is not invoked by this adapter.' })
}
Vsb-NewJson (Join-Path $RepoRoot $selectionPath) $manifest
Vsb-NewJson (Join-Path $RepoRoot "$own/source-alternatives.json") ([ordered]@{ schema = 'verified-source-alternatives-v4'; selectionPolicy = 'Explicit exact SHA per class; conflicts are retained and are never resolved by last-write-wins.'; candidates = @($allCandidates) })
$protectRows = @(foreach ($p in @($script:protected.Keys | Sort-Object -CaseSensitive)) { [ordered]@{ path = $p; sha256 = $script:protected[$p] } })
Vsb-NewJson (Join-Path $RepoRoot "$own/protected-inputs-before.json") ([ordered]@{ schema = 'verified-source-bundle-protected-inputs-v4'; files = $protectRows })
[ordered]@{ status = 'SELECTION_FROZEN'; ordinary = 139; adapted = 7; sourceUnits = $manifest.scope.sourceUnits; files = $manifest.files.Count; selectionSha256 = (Vsb-Hash (Join-Path $RepoRoot $selectionPath)) } | ConvertTo-Json
