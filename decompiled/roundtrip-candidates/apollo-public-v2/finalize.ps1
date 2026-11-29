$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $root
$owned = Join-Path $root 'decompiled/roundtrip-candidates/apollo-public-v2'
$evidenceRoot = Join-Path $owned 'evidence'
$proof = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v2'
$trialPath = Join-Path $evidenceRoot 'trial-evidence.json'
$trial = Get-Content $trialPath -Raw | ConvertFrom-Json -Depth 100
$comparison = Get-Content (Join-Path $evidenceRoot 'strict-trial.compact.json') -Raw | ConvertFrom-Json -Depth 100
$manifestRelative = 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v2.json'
$manifestPath = Join-Path $root $manifestRelative
$registered = Join-Path $proof 'registered'
if ((Test-Path $manifestPath) -or (Test-Path $registered)) { throw 'Refusing to overwrite registered measurement.' }
function Hash([string]$path) { (Get-FileHash -Algorithm SHA256 $path).Hash.ToLowerInvariant() }
function Relative([string]$path) { $path.Substring($root.Length + 1).Replace('\', '/') }
function SaveJson($value, [string]$path) { $value | ConvertTo-Json -Depth 90 | Set-Content -Encoding utf8NoBOM $path }
$lookup = @{}
foreach ($item in $comparison.results) { $lookup[$item.entry] = $item }
$repairPath = Join-Path $evidenceRoot 'repair-evidence.json'
$repair = $null
if (Test-Path $repairPath) {
    $repair = Get-Content $repairPath -Raw | ConvertFrom-Json -Depth 100
    foreach ($item in $repair.strictReport.results) { $lookup[$item.entry] = $item }
}
Add-Type -AssemblyName System.IO.Compression.FileSystem
$archive = [IO.Compression.ZipFile]::OpenRead((Join-Path $root 'lunar-original.jar'))
try { $allOriginal = @($archive.Entries | Where-Object { $_.FullName.EndsWith('.class') } | ForEach-Object { $_.FullName }) } finally { $archive.Dispose() }
$sourceStatuses = @()
$accepted = @()
foreach ($compile in $trial.compileResults) {
    $stem = $compile.source.Substring(0, $compile.source.Length - 5)
    $originalEntries = @($allOriginal | Where-Object { $_ -eq ($stem + '.class') -or $_.StartsWith($stem + '$') } | Sort-Object)
    $generated = @($compile.emitted | ForEach-Object { $_.entry } | Sort-Object)
    $unemitted = @($originalEntries | Where-Object { $_ -notin $generated })
    $unexpected = @($generated | Where-Object { $_ -notin $originalEntries })
    $results = @($generated | ForEach-Object { if (-not $lookup.ContainsKey($_)) { throw "Uncompared emitted class $_" }; $lookup[$_] })
    $failed = @($results | Where-Object { $_.status -ne 'MATCH' })
    $pass = $compile.exitCode -eq 0 -and $generated.Count -gt 0 -and $failed.Count -eq 0 -and $unemitted.Count -eq 0 -and $unexpected.Count -eq 0
    $reason = if ($compile.exitCode -ne 0) { 'Compilation failed; full compiler diagnostics retained in trial-evidence.json.' } elseif ($unemitted.Count -or $unexpected.Count) { 'Original/emitted class closure differs; retain outside manifest.' } elseif ($failed.Count) { ($failed | ForEach-Object { $_.entry + ': ' + $_.status + ': ' + $_.reason }) -join '; ' } else { 'Every emitted class matches and exact original top-level/nested class closure is preserved.' }
    $sourceStatuses += [ordered]@{ source = $compile.source; includedInManifest = $pass; status = $(if ($pass) { 'MATCH' } elseif ($compile.exitCode -ne 0) { 'COMPILE_FAILED' } elseif ($failed.Count) { ($failed.status | Sort-Object -Unique) -join '+' } else { 'CLASS_CLOSURE_MISMATCH' }); reason = $reason; compileExit = $compile.exitCode; originalClassEntries = $originalEntries; emittedClassEntries = $generated; originalNotEmitted = $unemitted; unexpectedEmitted = $unexpected; strictResults = $results }
    if ($pass) { $accepted += $compile.source }
}
if ($accepted.Count -eq 0) { throw 'No meaningful verified subset; inspect trial evidence before registration.' }
$nestedNames = @($sourceStatuses.originalClassEntries | Where-Object { $_ -like '*$*' } | Sort-Object -Unique | ForEach-Object { $_.Substring(0, $_.Length - 6).Replace('/', '.') })
$nestedArgs = @('-J-Xmx768m', '-classpath', (Join-Path $root 'lunar-original.jar'), '-p', '-s') + $nestedNames
$nestedOutput = @(& $trial.javap.path @nestedArgs 2>&1 | ForEach-Object { $_.ToString() })
$nestedExit = $LASTEXITCODE
if ($nestedExit -ne 0) { throw 'Nested original header inventory failed.' }
$nestedOutput | Set-Content -Encoding utf8NoBOM (Join-Path $evidenceRoot 'original-jdk8-nested-headers.txt')
$manifest = [ordered]@{ schema = 'original-roundtrip-batch-v1'; id = 'apollo-public-v2'; release = 8; sourceRoot = 'decompiled/roundtrip-candidates/apollo-public-v2/sources'; sources = $accepted; classpath = @($trial.classpath) }
SaveJson $manifest $manifestPath
$tool = Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$toolHash = Hash $tool
$verifier = Join-Path $root $trial.verifier.source
$verifierBefore = Hash $verifier
$arguments = @('-Xmx768m', $tool, '--workspace-root', $root, '--manifest', $manifestPath, '--output', $registered, '--javac', $trial.compiler.path, '--timeout-seconds', '120')
$output = @(& $trial.toolRuntime.path @arguments 2>&1 | ForEach-Object { $_.ToString() })
$exit = $LASTEXITCODE
$output | Set-Content -Encoding utf8NoBOM (Join-Path $proof 'registered.log')
$resultPath = Join-Path $registered 'report.json'
if (-not (Test-Path $resultPath)) {
    $choices = @(Get-ChildItem $registered -Filter '*.json' | Select-Object -ExpandProperty FullName)
    throw ('Runner report.json absent. JSON files: ' + ($choices -join ', ') + '; output: ' + ($output -join "`n"))
}
$result = Get-Content $resultPath -Raw | ConvertFrom-Json -Depth 100
$rawStrict = Join-Path $registered 'class-equivalence.json'
$strict = Get-Content $rawStrict -Raw | ConvertFrom-Json -Depth 100
$strict.PSObject.Properties.Remove('original_only')
$compactPath = Join-Path $evidenceRoot 'strict-registered.compact.json'
SaveJson $strict $compactPath
Copy-Item $resultPath (Join-Path $evidenceRoot 'registered-result.json')
Copy-Item (Join-Path $registered 'compiler.args') (Join-Path $evidenceRoot 'registered-compiler.args')
$expectedEntries = @($sourceStatuses | Where-Object { $_.includedInManifest } | ForEach-Object { $_.emittedClassEntries } | Sort-Object)
$actualEntries = @($result.generated_class_entries | Sort-Object)
$entryDifference = @(Compare-Object $expectedEntries $actualEntries)
$prior = Get-Content 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public.json' -Raw | ConvertFrom-Json
$priorEntries = @($prior.sources | ForEach-Object { $_.Substring(0, $_.Length - 5) + '.class' })
$newEntries = @($actualEntries | Where-Object { $_ -notin $priorEntries -and $_ -notmatch '^com/lunarclient/apollo/mods/impl/' } | Sort-Object -Unique)
$sourceFinal = @($trial.sourceEvidence | ForEach-Object {
    $item = $_
    $now = Hash (Join-Path $root $item.candidateSource)
    if ((Hash (Join-Path $root $item.rawSource)) -ne $item.rawSha256) { throw ('Raw source changed: ' + $item.source) }
    if ($null -ne $repair -and $item.source -eq $repair.source) {
        if ($now -ne $repair.candidateSha256) { throw 'Repaired source drifted.' }
        $item.candidateSha256 = $now
        $item.byteIdenticalToRaw = $false
        $item.repairs = @($repair.repair)
    } elseif ($now -ne $item.candidateSha256) { throw ('Candidate changed: ' + $item.source) }
    $item
})
$evidence = [ordered]@{
    schema = 'apollo-public-v2-final-evidence-v1'; measuredAtUtc = [DateTime]::UtcNow.ToString('o')
    manifest = $manifestRelative; manifestSha256 = Hash $manifestPath; manifestStatus = $result.status
    selectedSourceCount = $sourceStatuses.Count; registeredSourceCount = $accepted.Count; excludedSourceCount = $sourceStatuses.Count - $accepted.Count
    trulyNewDistinctClassCount = $newEntries.Count; newDistinctClassEntries = $newEntries
    firstCycleRecounted = 0; priorOptionHoldersRecounted = 0
    compiler = $trial.compiler; toolRuntime = $trial.toolRuntime; javap = $trial.javap; originalJar = $trial.originalJar; originalJarSha256 = $trial.originalJarSha256
    dependencies = $trial.dependencyHashes; sourceEvidence = $sourceFinal; selectedSourceStatuses = $sourceStatuses
    commands = @([ordered]@{ executable = $trial.javap.path; arguments = $nestedArgs; exitCode = $nestedExit; output = Relative (Join-Path $evidenceRoot 'original-jdk8-nested-headers.txt') }, [ordered]@{ executable = $trial.toolRuntime.path; arguments = $arguments; exitCode = $exit; output = $output })
    registeredResult = $result; registeredEntriesEqualPerSourceVerifiedClosure = $entryDifference.Count -eq 0
    strictReport = [ordered]@{ raw = Relative $rawStrict; rawSha256 = Hash $rawStrict; compact = Relative $compactPath; compactSha256 = Hash $compactPath; omittedProperty = 'original_only only; original_only_count preserved; all selected results/differences/ignored/limits preserved' }
    unchangedTools = @([ordered]@{ source = Relative $tool; before = $toolHash; after = Hash $tool }, [ordered]@{ source = Relative $verifier; before = $verifierBefore; after = Hash $verifier; initialTrialHash = $trial.verifier.sha256Before })
    trialEvidence = [ordered]@{ path = Relative $trialPath; sha256 = Hash $trialPath; compileCommands = 'All 40 per-source argument arrays, exit codes, full diagnostics, and every emitted class SHA256 are retained here.' }
    repairEvidence = $repair
    limitations = @('Strict resolved-class-structure-v1 structural equality, not byte-identical classfiles, whole-JAR parity, source identity, dependency linkage, JVM type-flow validation, or runtime behavioral proof.', 'No candidate classes were executed. No downloads, Gradle, Git, nested agents, guessed behavior, stubs, bytecode patching, annotation removal, metadata stripping, or verifier changes.', 'Raw sources are unchanged. One bytecode-backed source declaration reorder is explicitly recorded; its rejected raw form and verdict remain preserved. All other candidates are byte-identical raw copies. Failed or unresolved sources remain in the candidate tree but are absent from the explicit registered manifest.', 'Generated build outputs are disposable. Durable evidence retains every selected result and difference; only huge original_only name arrays are omitted, with their exact counts retained.', 'The manifest release 8 is insufficient to guarantee matching compiler lowering: pass the exact installed actual javac 1.8.0_492 explicitly. Both tool launchers use JDK 21.')
}
SaveJson $evidence (Join-Path $evidenceRoot 'evidence.json')
Write-Output ($output -join "`n")
Write-Output ('acceptedSources=' + $accepted.Count + ' trulyNewDistinctClasses=' + $newEntries.Count + ' excludedSources=' + ($sourceStatuses.Count - $accepted.Count))
$sourceStatuses | Select-Object source,status,includedInManifest | Format-Table -AutoSize | Out-String -Width 180 | Write-Output
if ($toolHash -ne (Hash $tool) -or $verifierBefore -ne (Hash $verifier) -or $verifierBefore -ne $trial.verifier.sha256Before) { throw 'Shared tools changed during measurement.' }
if ($exit -ne 0 -or $result.status -ne 'STRUCTURAL_MATCH' -or -not $strict.selected_scope_matches -or $entryDifference.Count) { throw 'Registered manifest does not match. Preserved report and manifest honestly record the failure.' }
