$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..\..')).Path
$task = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$build = Join-Path $repo 'fabric-mod\build\agent45-wave3\21-texture-image-batch'
$java = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$javac17 = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$javac21 = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javac.exe'
$historicalClasses = Join-Path $task 'evidence\historical-tools\classes'
$currentTool = 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$currentVerifier = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$compilerWorker = 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'

function Hash-File([string]$Path) {
    return (Get-FileHash -Algorithm SHA256 -LiteralPath $Path).Hash.ToLowerInvariant()
}
function Repo-Path([string]$Path) {
    return $Path.Substring($repo.Length + 1).Replace('\', '/')
}

$attemptSpecs = @(
    @{ name='attempt-01-full-batch'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-01/batch.json'; output='current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-current.log'; kind='current' },
    @{ name='attempt-02-admitted-alpha'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-02/batch.json'; output='attempt-02-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-02-current.log'; kind='current' },
    @{ name='attempt-03-mime-unmodified'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-03/batch.json'; output='attempt-03-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-03-current.log'; kind='current' },
    @{ name='attempt-04-resize-initial'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-04/batch.json'; output='attempt-04-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-04-current.log'; kind='current' },
    @{ name='attempt-04-resize-retry'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-04/batch.json'; output='attempt-04-retry-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-04-retry-current.log'; kind='current' },
    @{ name='attempt-05-decoder-original'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-05/batch.json'; output='attempt-05-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-05-current.log'; kind='current' },
    @{ name='attempt-06-download-invalid-classpath'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-06/batch.json'; output='attempt-06-current'; log=''; kind='manifest-error'; error='missing or escaping path: D:\projects\Lunar-client-crack\decompiled\agent45-wave3\21-texture-image-batch\dependencies\netty-buffer-4.1.115.Final.jar'; exit=2 },
    @{ name='attempt-06-download-retry'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-06/batch.json'; output='attempt-06-retry-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-06-retry-current.log'; kind='current' },
    @{ name='attempt-07-cursor-invalid-exclusion'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-07/batch.json'; output='attempt-07-current'; log=''; kind='manifest-error'; error='excluded class is absent from original JAR: com.moonsworth.lunar.client.util.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'; exit=2 },
    @{ name='attempt-07-cursor-retry'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-07/batch.json'; output='attempt-07-retry-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-07-retry-current.log'; kind='current' },
    @{ name='attempt-08-decoder-object-array'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-08/batch.json'; output='attempt-08-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-08-current.log'; kind='current' },
    @{ name='attempt-09-mime-throws-repair'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-09/batch.json'; output='attempt-09-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-09-current.log'; kind='current' },
    @{ name='attempt-10-decoder-array-cast-repair'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-10/batch.json'; output='attempt-10-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-10-current.log'; kind='current' },
    @{ name='attempt-11-download-genuine-sentry'; manifest='decompiled/agent45-wave3/21-texture-image-batch/attempt-11/batch.json'; output='attempt-11-current'; log='decompiled/agent45-wave3/21-texture-image-batch/evidence/run-attempt-11-current.log'; kind='current' }
)

$attempts = [System.Collections.Generic.List[object]]::new()
$commands = [System.Collections.Generic.List[object]]::new()
foreach ($spec in $attemptSpecs) {
    $manifestPath = Join-Path $repo ($spec.manifest -replace '/', '\')
    $entry = [ordered]@{ name=$spec.name; manifest=$spec.manifest; manifest_sha256=(Hash-File $manifestPath); output=$spec.output }
    if ($spec.kind -eq 'manifest-error') {
        $entry.status = 'TOOL_ARGUMENT_REJECTED'
        $entry.exit_code = $spec.exit
        $entry.diagnostic = $spec.error
        $command = @($java,'-Xmx768m',$currentTool,'--workspace-root',$repo,'--manifest',$manifestPath,'--output',(Join-Path $build $spec.output),'--javac',$javac17,'--timeout-seconds','300')
        $commands.Add([ordered]@{ name=$spec.name; executable=$java; arguments=@($command | Select-Object -Skip 1); working_directory=$repo; exit_code=$spec.exit; stdout_stderr='tool rejected manifest before report creation'; output_report=$null })
        $attempts.Add($entry)
        continue
    }
    $outputPath = Join-Path $build $spec.output
    $reportPath = Join-Path $outputPath 'report.json'
    $logPath = Join-Path $repo ($spec.log -replace '/', '\')
    $report = Get-Content -Raw -LiteralPath $reportPath | ConvertFrom-Json
    $entry.status = $report.status
    $entry.compile_exit = $report.compile_exit
    $entry.verification_exit = $report.verification_exit
    $entry.generated_class_entries = @($report.generated_class_entries)
    $entry.report = Repo-Path $reportPath
    $entry.report_sha256 = Hash-File $reportPath
    $entry.compiler_log = Repo-Path (Join-Path $outputPath 'compile.log')
    $entry.compiler_log_sha256 = Hash-File (Join-Path $outputPath 'compile.log')
    if (Test-Path -LiteralPath (Join-Path $outputPath 'class-equivalence.json')) {
        $comparisonPath = Join-Path $outputPath 'class-equivalence.json'
        $comparison = Get-Content -Raw -LiteralPath $comparisonPath | ConvertFrom-Json
        $entry.current_verifier = [ordered]@{ selected=$comparison.selected; matched=$comparison.matched; mismatched=$comparison.mismatched; unresolved=$comparison.unresolved; selected_scope_matches=$comparison.selected_scope_matches; result_sha256=(Hash-File $comparisonPath) }
    }
    if (Test-Path -LiteralPath $logPath) {
        $entry.runner_log = $spec.log
        $entry.runner_log_sha256 = Hash-File $logPath
    } else {
        $entry.runner_log = $null
        $entry.runner_log_sha256 = $null
    }
    $commands.Add([ordered]@{
        name=$spec.name
        executable=$java
        arguments=@('-Xmx768m',$currentTool,'--workspace-root',$repo,'--manifest',$manifestPath,'--output',$outputPath,'--javac',$javac17,'--timeout-seconds','300')
        working_directory=$repo
        exit_code=$(if ($report.status -eq 'COMPILE_FAILED' -or $report.status -eq 'VERIFICATION_FAILED') { 1 } else { 0 })
        runner_log=$(if (Test-Path -LiteralPath $logPath) { $spec.log } else { $null })
        output_report=(Repo-Path $reportPath)
    })
    $attempts.Add($entry)
}

$historicalRuns = [System.Collections.Generic.List[object]]::new()
foreach ($n in @('02','04','07','09')) {
    $classes = Join-Path $build ("attempt-{0}-retry-current\classes" -f $n)
    if ($n -eq '02') { $classes = Join-Path $build 'attempt-02-current\classes' }
    if ($n -eq '09') { $classes = Join-Path $build 'attempt-09-current\classes' }
    $comparisonPath = Join-Path $task ("evidence\historical-attempt-{0}.json" -f $n)
    $logPath = Join-Path $task ("evidence\run-historical-attempt-{0}.log" -f $n)
    $comparison = Get-Content -Raw -LiteralPath $comparisonPath | ConvertFrom-Json
    $log = Get-Content -Raw -LiteralPath $logPath
    $match = [regex]::Match($log, 'exit=(\d+)')
    $exit = if ($match.Success) { [int]$match.Groups[1].Value } else { 1 }
    $run = [ordered]@{ attempt=$n; command=@($java,'-Xmx768m','-cp',$historicalClasses,'RecoveredClassVerifier','--original',(Join-Path $repo 'lunar-original.jar'),'--recompiled',$classes,'--output',$comparisonPath); exit_code=$exit; selected=$comparison.selected; matched=$comparison.matched; mismatched=$comparison.mismatched; unresolved=$comparison.unresolved; selected_scope_matches=$comparison.selected_scope_matches; result=(Repo-Path $comparisonPath); result_sha256=(Hash-File $comparisonPath); log=(Repo-Path $logPath); log_sha256=(Hash-File $logPath) }
    $historicalRuns.Add($run)
    $commands.Add([ordered]@{ name="historical-verifier-attempt-$n"; executable=$java; arguments=@('-Xmx768m','-cp',$historicalClasses,'RecoveredClassVerifier','--original',(Join-Path $repo 'lunar-original.jar'),'--recompiled',$classes,'--output',$comparisonPath); working_directory=$repo; exit_code=$exit; output_report=(Repo-Path $comparisonPath); runner_log=(Repo-Path $logPath) })
}
$commands.Add([ordered]@{ name='compile-retained-historical-verifier'; executable=$javac21; arguments=@('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-d',$historicalClasses,(Join-Path $task 'evidence\historical-tools\RecoveredClassVerifier.java')); working_directory=$repo; exit_code=0; compiler_log='decompiled/agent45-wave3/21-texture-image-batch/evidence/historical-verifier-compile.log'; source_sha256=(Hash-File (Join-Path $task 'evidence\historical-tools\RecoveredClassVerifier.java')); class_sha256=(Hash-File (Join-Path $historicalClasses 'RecoveredClassVerifier.class')) })

$reconciliationPath = Join-Path $task 'evidence\admission-reconciliation.json'
$reconciliation = Get-Content -Raw -LiteralPath $reconciliationPath | ConvertFrom-Json
$jarPath = Join-Path $repo 'lunar-original.jar'
$candidateSummary = @(
    [ordered]@{ owner='com.moonsworth.lunar.client.util.RRIRRIHICRHRRHORRCIRIRRCRHHROR'; admitted=$false; closure_count=1; closure_sha256=@('0d15ceeda70645087fd1fae8cc1fe36ca8d3bb8fb60e9e2dbeeaad266061aa9c'); attempts=@('attempt-03-mime-unmodified','attempt-09-mime-throws-repair'); disposition='Not recovered: unchanged source is rejected for an unhandled checked exception; the compile repair adds Exceptions metadata and does not pass either strict verifier.' },
    [ordered]@{ owner='com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'; admitted=$false; closure_count=1; closure_sha256=@('27c7fa0426909cc319ce9154f68a98c4db7653aa76d3a037fe3462e1e6867175'); attempts=@('attempt-04-resize-initial','attempt-04-resize-retry'); disposition='Not recovered: initial dependency-type resolution failed; with genuine original class references excluded from lookup, compilation succeeds but current and historical strict comparisons reject structural differences.' },
    [ordered]@{ owner='com.moonsworth.lunar.client.util.RCIHRICOHHRRCHICIICHOHCCIROROH'; admitted=$false; closure_count=1; closure_sha256=@('793a075f36206f6f18fcf3020c147909249b947ac3d00de30b4baded897e51fe'); attempts=@('attempt-05-decoder-original','attempt-08-decoder-object-array','attempt-10-decoder-array-cast-repair'); disposition='Not recovered: source requires syntax and checked-exception/control-flow repairs; the final preserved repair still fails compilation.' },
    [ordered]@{ owner='com.moonsworth.lunar.client.util.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI'; admitted=$false; closure_count=1; closure_sha256=@('e35e55d9e23488e3aea3d0465e7151c78dcc614839024a8bce48fa544c8810d7'); attempts=@('attempt-06-download-invalid-classpath','attempt-06-download-retry','attempt-11-download-genuine-sentry'); disposition='Not recovered: after local genuine Netty and Sentry dependencies were supplied, decompiled checked-exception mismatches remain and compilation fails.' },
    [ordered]@{ owner='com.moonsworth.lunar.client.util.IHRRIHORRHOCOIOROOCIHROHHCOIRH'; admitted=$false; closure_count=2; closure_sha256=@('d7b5d9538e81a76f5f9a604ae729e7267b8f894987650a861d2538af0de45f06','00dcff4d1f3b024f76643ef977609f5064bcdd7cec5493a7d8e459a7198639a3'); attempts=@('attempt-07-cursor-invalid-exclusion','attempt-07-cursor-retry'); disposition='Not recovered: outer cursor manager has instruction and stack-map differences; its generated enum matches, but the owner closure fails both strict verifier runs.' }
)

$result = [ordered]@{
    schema='agent45-texture-image-recovery-result-v1'
    status='BLOCKED_NO_CANDIDATE_PASSED_BOTH_VERIFIERS'
    scope='Static JAR analysis and isolated compilation/verifier comparisons only; target code was not loaded or executed.'
    original_jar=[ordered]@{ path='lunar-original.jar'; bytes=(Get-Item -LiteralPath $jarPath).Length; sha256=(Hash-File $jarPath); class_entries=17432 }
    admission_reconciliation=[ordered]@{ status=$reconciliation.status; ordinary=$reconciliation.reconstruction.final.ordinary; adapted=$reconciliation.reconstruction.final.adapted; union=$reconciliation.reconstruction.final.union; exact_pinned_head_match=$reconciliation.reconstruction.pinned_head_exact_match; evidence='decompiled/agent45-wave3/21-texture-image-batch/evidence/admission-reconciliation.json' }
    candidates=$candidateSummary
    attempts=@($attempts)
    historical_verifier_runs=@($historicalRuns)
    excluded_admitted_owner=[ordered]@{ owner='com.moonsworth.lunar.client.util.COCCOICCHCIOHCHHOHOCIHOHOICIIH'; admitted=$true; credited=$false; current_verifier_status='VERIFICATION_FAILED'; reason='Owner is already in the reconciled admission head.' }
    outcome=[ordered]@{ credited_candidates=0; current_verifier_passes=0; historical_verifier_passes=0; runtime_tested=$false; whole_client_parity_proven=$false; source_text_identity_proven=$false; recommendation='Do not admit a candidate from this batch. Preserve the attempts as blockers; further source reconstruction is needed before either verifier gate can pass.' }
    verifier_pins=[ordered]@{ current_sha256='89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'; historical_source_sha256='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'; historical_compiled_class_sha256=(Hash-File (Join-Path $historicalClasses 'RecoveredClassVerifier.class')) }
    inventory='decompiled/agent45-wave3/21-texture-image-batch/evidence/inventory.json'
}
$resultPath = Join-Path $task 'result.json'
$result | ConvertTo-Json -Depth 35 | Set-Content -Encoding utf8 -LiteralPath $resultPath

$commandsDocument = [ordered]@{ schema='texture-image-command-receipts-v1'; constraints=@('No network access','No target execution or class loading','No GPU/native use','Only genuine local dependency JARs'); commands=@($commands); original_jar_sha256=(Hash-File $jarPath); current_roundtrip_tool_sha256=(Hash-File (Join-Path $repo $currentTool)); current_verifier_sha256=(Hash-File (Join-Path $repo $currentVerifier)); compiler_worker_sha256=(Hash-File (Join-Path $repo $compilerWorker)); historical_verifier_source_sha256=(Hash-File (Join-Path $task 'evidence\historical-tools\RecoveredClassVerifier.java')) }
$commandsDocument | ConvertTo-Json -Depth 30 | Set-Content -Encoding utf8 -LiteralPath (Join-Path $task 'evidence\commands.json')

$report = @'
# Texture and image helper recovery report

## Outcome

**No candidate passed both unchanged strict verifier gates. No class is credited from this task.** The final result is recorded in `result.json`; exact run arguments, exit codes, and output references are in `evidence/commands.json`.

Work remained static: the original JAR was inspected and recompiled outputs were compared structurally. No target class was loaded or executed; no native/GPU code or network was used.

## Admission and source scope

`evidence/admission-reconciliation.json` reconstructs the current admission set as 336 ordinary plus 346 adapted identities (682 total) and records an exact match to the pinned admission-head identity file. Five unadmitted owners were attempted. The alpha-normalization owner was already admitted and is excluded from credit.

## Candidate outcomes

| Candidate | Outcome |
| --- | --- |
| MIME lookup | The retained source fails compilation because `URL(String)` throws an undeclared checked exception. A separate `throws MalformedURLException` repair compiles, but adds an `Exceptions` attribute absent from the original class; current and historical verifiers both reject it. |
| Image resize | Initial compile could not resolve colliding original interface names. With lookup-only exclusions for genuine original types, compilation succeeds, but both verifiers report code/stack-map structural differences. |
| Image decoding and conversion | The decompiled primitive-array switch does not compile as `Object[]`; syntax-only repairs expose additional checked-exception and control-flow issues. The final preserved repair still fails compilation. |
| Downloaded-image helper | Initial manifest had missing local Netty paths. Genuine local Netty and Sentry JARs were then used; compilation still fails on decompiled checked-exception inconsistencies. |
| Cursor lifecycle | The corrected isolated compile emits both the owner and nested enum. The enum matches, but the outer owner differs in instructions/stack maps; both verifiers reject the closure. |

All failed attempts, source variants, compiler logs, verifier JSON, and historical-verifier outputs are retained. The previous full-batch and admitted-alpha attempts remain uncredited.

## Verification and evidence

- Original archive SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Current verifier SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
- Historical verifier source SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
- Historical verifier was compiled locally and run unchanged on each emitted candidate output (admitted alpha helper, resize, cursor, MIME repair); all four selected scopes failed.
- `evidence/inventory.json` lists every retained task file and every file in the task-owned build output subtree with size and SHA-256. Its own hash is omitted to avoid a self-reference.

## Decision

Do not admit a candidate from this batch. Retain all artifacts and diagnostics; the compile repairs and partial structural matches do not satisfy both verifier gates.
'@
Set-Content -Encoding utf8 -LiteralPath (Join-Path $task 'REPORT.md') -Value $report

$inventoryFiles = [System.Collections.Generic.List[object]]::new()
$inventoryDirs = [System.Collections.Generic.List[object]]::new()
foreach ($base in @($task,$build)) {
    if (!(Test-Path -LiteralPath $base)) { continue }
    Get-ChildItem -LiteralPath $base -Force -Recurse | ForEach-Object {
        $relative = Repo-Path $_.FullName
        if ($_.PSIsContainer) { $inventoryDirs.Add($relative); return }
        if ($_.FullName -eq (Join-Path $task 'evidence\inventory.json')) { return }
        $inventoryFiles.Add([ordered]@{ path=$relative; bytes=$_.Length; sha256=(Hash-File $_.FullName) })
    }
}
$inventory = [ordered]@{
    schema='texture-image-owned-inventory-v1'
    roots=@('decompiled/agent45-wave3/21-texture-image-batch','fabric-mod/build/agent45-wave3/21-texture-image-batch')
    generated_at_utc=[DateTime]::UtcNow.ToString('yyyy-MM-ddTHH:mm:ssZ')
    self_hash_omitted='evidence/inventory.json is omitted from its own file list to avoid recursive hashing.'
    directories=@($inventoryDirs | Sort-Object -Unique)
    files=@($inventoryFiles | Sort-Object path)
}
$inventory | ConvertTo-Json -Depth 20 | Set-Content -Encoding utf8 -LiteralPath (Join-Path $task 'evidence\inventory.json')
Write-Output "Wrote REPORT.md, result.json, evidence/commands.json and evidence/inventory.json"
Write-Output "Inventory files=$($inventoryFiles.Count) directories=$(@($inventoryDirs | Sort-Object -Unique).Count)"
