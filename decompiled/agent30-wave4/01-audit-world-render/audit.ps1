$ErrorActionPreference = 'Stop'
$ProgressPreference = 'SilentlyContinue'
$task = (Resolve-Path (Split-Path -Parent $MyInvocation.MyCommand.Path)).Path
$repo = (Resolve-Path (Join-Path $task '..\..\..')).Path
$buildRoot = Join-Path $repo 'fabric-mod\build\agent30-wave4\01-audit-world-render'
$replayRoot = Join-Path $buildRoot 'replay-05'
$upstream = Join-Path $repo 'decompiled\agent45-wave3\13-world-render-batch'
$jar = Join-Path $repo 'lunar-original.jar'
$currentVerifier = Join-Path $repo 'fabric-mod\tools\deobfuscation\RecoveredClassVerifier.java'
$historicalVerifier = Join-Path $repo 'decompiled\roundtrip-candidates\verified-source-bundle-v6\payload\evidence\cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991\RecoveredClassVerifier.java'
$sealVerifier = Join-Path $repo 'fabric-mod\tools\deobfuscation\VerifyRecoverySeal.cjs'
$owners = @(
    'com/lunarclient/apollo/beam/v1/ResetBeaconBeamsMessageOrBuilder',
    'com/lunarclient/apollo/border/v1/ResetBordersMessageOrBuilder',
    'com/lunarclient/apollo/hologram/v1/ResetHologramsMessageOrBuilder',
    'com/lunarclient/apollo/nametag/v1/ResetNametagsMessageOrBuilder',
    'com/lunarclient/apollo/vignette/v1/ResetVignetteMessageOrBuilder'
)
$selectedEntries = @($owners | ForEach-Object { $_ + '.class' })
$expectedJarHash = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
$expectedCurrentVerifierHash = '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'
$expectedHistoricalVerifierHash = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
$utf8 = [System.Text.UTF8Encoding]::new($false)
$evidence = Join-Path $task 'evidence'
$sourcesRoot = Join-Path $task 'sources'
$emptySourcePath = Join-Path $task 'build\empty-sourcepath'

function Get-Sha([string]$Path) {
    return (Get-FileHash -Algorithm SHA256 -LiteralPath $Path).Hash.ToLowerInvariant()
}

function Get-Relative([string]$Path) {
    return $Path.Substring($repo.Length + 1).Replace('\', '/')
}

function Write-Json([string]$Path, $Value) {
    $text = ConvertTo-Json -InputObject $Value -Depth 30
    [System.IO.File]::WriteAllText($Path, $text + "`n", $utf8)
}

function Invoke-Captured([string]$Name, [string]$Executable, [string[]]$Arguments, [string]$WorkingDirectory, [string]$StdoutPath, [string]$StderrPath) {
    $started = [DateTime]::UtcNow.ToString('o')
    $process = Start-Process -FilePath $Executable -ArgumentList $Arguments -WorkingDirectory $WorkingDirectory -NoNewWindow -Wait -PassThru -RedirectStandardOutput $StdoutPath -RedirectStandardError $StderrPath
    $ended = [DateTime]::UtcNow.ToString('o')
    $stdoutBytes = [System.IO.File]::ReadAllBytes($StdoutPath)
    $stderrBytes = [System.IO.File]::ReadAllBytes($StderrPath)
    return [ordered]@{
        name = $Name
        executable = $Executable
        executableSha256 = Get-Sha $Executable
        arguments = @($Arguments)
        workingDirectory = $WorkingDirectory
        startedUtc = $started
        endedUtc = $ended
        exitCode = [int]$process.ExitCode
        stdout = [ordered]@{path = Get-Relative $StdoutPath; bytes = $stdoutBytes.Length; sha256 = (Get-Sha $StdoutPath)}
        stderr = [ordered]@{path = Get-Relative $StderrPath; bytes = $stderrBytes.Length; sha256 = (Get-Sha $StderrPath)}
    }
}

if ((Get-Sha $jar) -ne $expectedJarHash) { throw 'Original JAR hash differs from the pinned expected input.' }
if ((Get-Sha $currentVerifier) -ne $expectedCurrentVerifierHash) { throw 'Current strict verifier is not the pinned unchanged source.' }
if ((Get-Sha $historicalVerifier) -ne $expectedHistoricalVerifierHash) { throw 'Historical strict verifier is not the pinned unchanged source.' }
if (Test-Path -LiteralPath $replayRoot) { throw 'Refusing to overwrite an existing isolated replay output.' }
New-Item -ItemType Directory -Force -Path $replayRoot | Out-Null

# Validate the entire upstream owned inventory without changing it.
$node = (Get-Command node.exe -ErrorAction Stop).Source
$upstreamOwned = @(Get-ChildItem -LiteralPath $upstream -Force | Where-Object { $_.Name -ne 'inventory.json' } | ForEach-Object { $_.Name })
$upstreamSealArgs = @($sealVerifier, $upstream, 'inventory.json') + $upstreamOwned
$upstreamSealReceipt = Invoke-Captured 'upstream-inventory-seal' $node $upstreamSealArgs $repo `
    (Join-Path $evidence 'upstream-seal.stdout.log') (Join-Path $evidence 'upstream-seal.stderr.log')
if ($upstreamSealReceipt.exitCode -ne 0) { throw 'Upstream owned inventory failed VerifyRecoverySeal.' }
$upstreamSealResult = Get-Content -Raw -LiteralPath (Join-Path $evidence 'upstream-seal.stdout.log') | ConvertFrom-Json
if ($upstreamSealResult.status -ne 'INTEGRITY_AND_COMPLETENESS_PASS') { throw 'Upstream seal did not return an integrity/completeness pass.' }
$upstreamSealReceipt | Add-Member -NotePropertyName parsedResult -NotePropertyValue ([ordered]@{
    status = $upstreamSealResult.status
    files = [int]$upstreamSealResult.files
    bytes = [long]$upstreamSealResult.bytes
    inventorySha256 = [string]$upstreamSealResult.inventory_sha256
})
Write-Json (Join-Path $evidence 'upstream-inventory-seal-receipt.json') $upstreamSealReceipt

# Copy only the five assigned source pairs, byte for byte, into the audit-owned tree.
$sourceRows = @()
foreach ($owner in $owners) {
    $relative = $owner.Replace('/', '\') + '.java'
    foreach ($kind in @('readable', 'raw')) {
        $source = Join-Path $upstream (Join-Path ('sources\final\' + $kind) $relative)
        $destination = Join-Path (Join-Path $sourcesRoot $kind) $relative
        New-Item -ItemType Directory -Force -Path (Split-Path -Parent $destination) | Out-Null
        Copy-Item -LiteralPath $source -Destination $destination
        $sourceRows += [ordered]@{
            owner = $owner
            version = $kind
            sourcePath = Get-Relative $source
            auditPath = Get-Relative $destination
            bytes = (Get-Item -LiteralPath $destination).Length
            sha256 = Get-Sha $destination
        }
    }
}
foreach ($owner in $owners) {
    $readable = Join-Path (Join-Path $sourcesRoot 'readable') ($owner.Replace('/', '\') + '.java')
    $raw = Join-Path (Join-Path $sourcesRoot 'raw') ($owner.Replace('/', '\') + '.java')
    if ((Get-Sha $readable) -ne (Get-Sha $raw)) { throw "Audited source pair differs: $owner" }
}

# Re-extract original selected class entries as data (never load or initialize them).
Add-Type -AssemblyName System.IO.Compression.FileSystem
$upstreamClosure = Get-Content -Raw -LiteralPath (Join-Path $upstream 'evidence\original-protocol-closure.json') | ConvertFrom-Json
if ($upstreamClosure.jarSha256 -ne $expectedJarHash) { throw 'Upstream original-closure manifest points at a different JAR.' }
$zip = [System.IO.Compression.ZipFile]::OpenRead($jar)
$originalRows = @()
try {
    foreach ($entryName in $selectedEntries) {
        $zipEntry = $zip.GetEntry($entryName)
        if ($null -eq $zipEntry) { throw "Original JAR is missing $entryName" }
        $destination = Join-Path (Join-Path $evidence 'original-jar-entries') ($entryName.Replace('/', '\'))
        New-Item -ItemType Directory -Force -Path (Split-Path -Parent $destination) | Out-Null
        [System.IO.Compression.ZipFileExtensions]::ExtractToFile($zipEntry, $destination, $true)
        $sourceRow = @($upstreamClosure.entries | Where-Object { $_.entry -ceq $entryName }) | Select-Object -First 1
        if ($null -eq $sourceRow) { throw "Upstream closure lacks $entryName" }
        $actualHash = Get-Sha $destination
        $actualBytes = (Get-Item -LiteralPath $destination).Length
        if ($actualHash -ne $sourceRow.sha256 -or $actualBytes -ne [long]$sourceRow.bytes) { throw "Original JAR closure mismatch: $entryName" }
        $originalRows += [ordered]@{entry = $entryName; auditPath = Get-Relative $destination; bytes = $actualBytes; sha256 = $actualHash; agreesWithUpstream = $true}
    }
} finally { $zip.Dispose() }
Write-Json (Join-Path $evidence 'original-closure-replay.json') ([ordered]@{
    schema = 'agent30-world-render-original-closure-replay-v1'
    originalJar = [ordered]@{path = 'lunar-original.jar'; bytes = (Get-Item -LiteralPath $jar).Length; sha256 = Get-Sha $jar}
    extraction = 'Read-only ZIP entry extraction to data files; no class loading, initialization or execution.'
    entries = $originalRows
})

# Preserve upstream command receipts as read-only provenance inputs.
foreach ($name in @('javac-jdk17-final-protocol-release8.json', 'javac-jdk21-final-protocol-release8.json')) {
    Copy-Item -LiteralPath (Join-Path $upstream (Join-Path 'evidence' $name)) -Destination (Join-Path $evidence ('upstream-' + $name))
}
$upstreamCompileReceipts = @()
foreach ($jdk in @('17', '21')) {
    $receiptPath = Join-Path $evidence ("upstream-javac-jdk$jdk-final-protocol-release8.json")
    $receipt = Get-Content -Raw -LiteralPath $receiptPath | ConvertFrom-Json
    if ($receipt.exitCode -ne 0 -or $receipt.sourceCount -ne 5 -or $receipt.release -ne '8') { throw "Invalid upstream JDK $jdk compiler receipt." }
    if ($receipt.arguments -notcontains '-proc:none' -or $receipt.arguments -notcontains '-implicit:none' -or $receipt.arguments -notcontains '-sourcepath') { throw "Compiler flags incomplete in upstream JDK $jdk receipt." }
    $upstreamCompileReceipts += [ordered]@{jdk = $jdk; receiptPath = Get-Relative $receiptPath; receiptSha256 = Get-Sha $receiptPath; exitCode = [int]$receipt.exitCode; sourceCount = [int]$receipt.sourceCount; release = [string]$receipt.release; arguments = @($receipt.arguments); emitted = @($receipt.emitted)}
}

# Record exact JDK identities and versions used by this independent replay.
$toolRows = @()
$compileRuns = @()
$sourceArguments = @($owners | ForEach-Object { Join-Path (Join-Path $sourcesRoot 'readable') ($_.Replace('/', '\') + '.java') })
foreach ($jdk in @('17', '21')) {
    $versionSuffix = if ($jdk -eq '17') { '0.19.10' } else { '0.11.10' }
    $javaHome = "C:\Program Files\Eclipse Adoptium\jdk-$jdk.$versionSuffix-hotspot"
    $javac = Join-Path $javaHome 'bin\javac.exe'
    $java = Join-Path $javaHome 'bin\java.exe'
    if (-not (Test-Path -LiteralPath $javac -PathType Leaf) -or -not (Test-Path -LiteralPath $java -PathType Leaf)) { throw "Pinned JDK $jdk tools not found." }
    $versionOut = Join-Path $evidence "javac-jdk$jdk-version.stdout.log"
    $versionErr = Join-Path $evidence "javac-jdk$jdk-version.stderr.log"
    $version = Invoke-Captured "javac-jdk$jdk-version" $javac @('-version') $repo $versionOut $versionErr
    if ($version.exitCode -ne 0) { throw "JDK $jdk javac -version failed." }
    $toolRows += [ordered]@{jdk = $jdk; javaHome = $javaHome; javac = $javac; javacSha256 = Get-Sha $javac; java = $java; javaSha256 = Get-Sha $java; javacVersionReceipt = $version}

    $outputDir = Join-Path $replayRoot "classes-jdk$jdk"
    New-Item -ItemType Directory -Force -Path $outputDir | Out-Null
    $stdout = Join-Path $evidence "javac-jdk$jdk.stdout.log"
    $stderr = Join-Path $evidence "javac-jdk$jdk.stderr.log"
    $args = @('--release', '8', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-cp', $jar, '-sourcepath', $emptySourcePath, '-d', $outputDir) + $sourceArguments
    $run = Invoke-Captured "javac-jdk$jdk-release8" $javac $args $repo $stdout $stderr
    $classRows = @()
    foreach ($entryName in $selectedEntries) {
        $classPath = Join-Path $outputDir ($entryName.Replace('/', '\'))
        if (-not (Test-Path -LiteralPath $classPath -PathType Leaf)) { throw "JDK $jdk did not emit $entryName" }
        $classRows += [ordered]@{entry = $entryName; path = Get-Relative $classPath; bytes = (Get-Item -LiteralPath $classPath).Length; sha256 = Get-Sha $classPath}
    }
    $allClasses = @(Get-ChildItem -LiteralPath $outputDir -Recurse -File -Filter '*.class')
    if ($run.exitCode -ne 0 -or $allClasses.Count -ne 5) { throw "JDK $jdk compile did not produce exactly the five selected class files." }
    $compileRuns += [ordered]@{jdk = $jdk; release = '8'; compiler = $run; sourceCount = $sourceArguments.Count; sources = @($sourceRows | Where-Object version -eq 'readable'); classFiles = $classRows}
}

# Independently inspect selected original-JAR declarations with JDK 21 javap.
$javap = Join-Path (($toolRows | Where-Object jdk -eq '21' | Select-Object -First 1).javaHome) 'bin\javap.exe'
if (-not (Test-Path -LiteralPath $javap -PathType Leaf)) { throw 'Pinned JDK 21 javap executable not found.' }
$javapRuns = @()
$javapDir = Join-Path $evidence 'javap-original'
New-Item -ItemType Directory -Force -Path $javapDir | Out-Null
foreach ($owner in $owners) {
    $binaryName = $owner.Replace('/', '.')
    $safeName = $owner.Replace('/', '.')
    $stdout = Join-Path $javapDir ($safeName + '.txt')
    $stderr = Join-Path $javapDir ($safeName + '.stderr.log')
    $run = Invoke-Captured "javap-original-$safeName" $javap @('-classpath', $jar, '-private', '-s', '-v', $binaryName) $repo $stdout $stderr
    if ($run.exitCode -ne 0) { throw "javap failed for $binaryName" }
    $text = Get-Content -Raw -LiteralPath $stdout
    if ($text -notmatch [regex]::Escape($owner) -or $text -notmatch 'interfaces:\s+1, fields:\s+0, methods:\s+0') {
        throw "javap did not confirm the expected singleton interface shape: $binaryName"
    }
    $javapRuns += [ordered]@{owner = $owner; binaryName = $binaryName; originalEntry = $owner + '.class'; tool = $javap; toolSha256 = Get-Sha $javap; outputPath = Get-Relative $stdout; outputSha256 = Get-Sha $stdout; command = $run; checked = 'declaring class and one interface / zero fields / zero methods'}
}

# Run both unchanged verifier sources against both fresh compiler outputs.
$verifierRows = @(
    [ordered]@{name = 'current'; path = $currentVerifier; sha256 = Get-Sha $currentVerifier; expectedSha256 = $expectedCurrentVerifierHash},
    [ordered]@{name = 'historical'; path = $historicalVerifier; sha256 = Get-Sha $historicalVerifier; expectedSha256 = $expectedHistoricalVerifierHash}
)
$strictRuns = @()
foreach ($jdk in @('17', '21')) {
    $java = ($toolRows | Where-Object jdk -eq $jdk | Select-Object -First 1).java
    foreach ($verifier in $verifierRows) {
        $reportName = "strict-$($verifier.name)-jdk$jdk.json"
        $reportPath = Join-Path $evidence $reportName
        $tempPath = Join-Path $replayRoot "java-tmp-$($verifier.name)-jdk$jdk"
        New-Item -ItemType Directory -Force -Path $tempPath | Out-Null
        $outputDir = Join-Path $replayRoot "classes-jdk$jdk"
        $stdout = Join-Path $evidence "strict-$($verifier.name)-jdk$jdk.stdout.log"
        $stderr = Join-Path $evidence "strict-$($verifier.name)-jdk$jdk.stderr.log"
        $args = @("-Djava.io.tmpdir=$tempPath", $verifier.path, '--original', $jar, '--recompiled', $outputDir, '--output', $reportPath)
        $run = Invoke-Captured "strict-$($verifier.name)-jdk$jdk" $java $args $repo $stdout $stderr
        if ($run.exitCode -ne 0) { throw "Strict verifier $($verifier.name) on JDK $jdk failed with exit $($run.exitCode)." }
        $report = Get-Content -Raw -LiteralPath $reportPath | ConvertFrom-Json
        if ($report.selected -ne 5 -or $report.matched -ne 5 -or $report.mismatched -ne 0 -or $report.unresolved -ne 0 -or -not $report.selected_scope_matches) {
            throw "Strict verifier $($verifier.name) on JDK $jdk did not match all five selected classes."
        }
        foreach ($entryName in $selectedEntries) {
            if (-not (@($report.results | Where-Object { $_.entry -ceq $entryName -and $_.status -ceq 'MATCH' }).Count -eq 1)) { throw "Strict report missing a MATCH for $entryName" }
        }
        $strictRuns += [ordered]@{
            verifier = $verifier.name
            verifierPath = Get-Relative $verifier.path
            verifierSha256 = $verifier.sha256
            verifierExpectedSha256 = $verifier.expectedSha256
            jdk = $jdk
            compilerOutput = Get-Relative $outputDir
            report = Get-Relative $reportPath
            reportSha256 = Get-Sha $reportPath
            summary = [ordered]@{selected = [int]$report.selected; matched = [int]$report.matched; mismatched = [int]$report.mismatched; unresolved = [int]$report.unresolved; selectedScopeMatches = [bool]$report.selected_scope_matches; wholeOriginalJarProven = [bool]$report.whole_original_jar_proven}
            command = $run
        }
    }
}

# Save the replay matrix and auditable tool/source pins.
$compileHashes = @{}
foreach ($run in $compileRuns) { foreach ($class in $run.classFiles) { $compileHashes["$($run.jdk):$($class.entry)"] = $class.sha256 } }
$classComparisons = @($selectedEntries | ForEach-Object {
    $entry = $_
    $a = $compileRuns[0].classFiles | Where-Object entry -eq $entry | Select-Object -First 1
    $b = $compileRuns[1].classFiles | Where-Object entry -eq $entry | Select-Object -First 1
    [ordered]@{entry = $entry; jdk17Sha256 = $a.sha256; jdk21Sha256 = $b.sha256; compilerOutputsIdentical = ($a.sha256 -eq $b.sha256)}
})
$replay = [ordered]@{
    schema = 'agent30-world-render-replay-v1'
    status = 'PASS_BOTH_COMPILERS_AND_BOTH_UNCHANGED_VERIFIERS'
    originalJar = [ordered]@{path = 'lunar-original.jar'; bytes = (Get-Item -LiteralPath $jar).Length; sha256 = Get-Sha $jar}
    verifierSources = $verifierRows
    upstreamInventorySeal = $upstreamSealReceipt
    upstreamCompileReceipts = $upstreamCompileReceipts
    currentCompilerTools = $toolRows
    isolatedCompileRuns = $compileRuns
    originalJarJavapInspections = $javapRuns
    crossCompilerClassHashes = $classComparisons
    strictRuns = $strictRuns
    invocationConstraints = @('No dependency installation or network access.', 'Compiler sourcepath was empty; classpath contained only lunar-original.jar.', 'Only the five selected .java files were compiled; exactly five .class files were emitted per JDK.', 'Neither recovered candidate classes nor the client were loaded, initialized or executed.')
}
Write-Json (Join-Path $evidence 'independent-replay.json') $replay

$selectedLines = ($selectedEntries -join "`n") + "`n"
[System.IO.File]::WriteAllText((Join-Path $task 'selected-entries.txt'), $selectedLines, $utf8)

$candidateRows = @($owners | ForEach-Object {
    [ordered]@{owner = $_; entry = $_ + '.class'; pipeline = 'adapted'; closure = @($_ + '.class'); source = (Get-Relative (Join-Path (Join-Path $sourcesRoot 'readable') ($_.Replace('/', '\') + '.java'))); jdk17Match = $true; jdk21Match = $true; currentVerifierMatch = $true; historicalVerifierMatch = $true}
})
$result = [ordered]@{
    schema = 'agent30-wave4-world-render-audit-result-v1'
    task = '01-audit-world-render'
    status = 'PASS_WITH_ADAPTED_CLASSIFICATION_RATIONALE_UNDOCUMENTED'
    recommendation = 'Five adapted identities are independently disjoint, have complete singleton closures, compile in isolation and match structurally under both unchanged verifiers. Preserve adapted classification; defer classification rationale to coordinator because no source-level patch or separate transformation is recorded.'
    baseline = [ordered]@{path = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json'; ordinary = 359; adapted = 346; union = 705; reconstructed = 705; duplicateAppendRows = 0; candidateAdmissionOverlap = 0}
    reservations = [ordered]@{snapshotsChecked = 2; candidateReservedOwnerOrEntryOverlaps = 0; snapshotsPredateAdmission021 = $true}
    candidates = $candidateRows
    compilation = [ordered]@{jdk17Release8Exit = 0; jdk21Release8Exit = 0; sourcesPerJdk = 5; emittedClassesPerJdk = 5; crossCompilerClassHashesIdentical = [bool](@($classComparisons | Where-Object { -not $_.compilerOutputsIdentical }).Count -eq 0); dependencyClassFilesUsed = 0; sourcePatches = 0}
    strictVerification = [ordered]@{verifierSources = 2; compilerBuilds = 2; matrixRuns = $strictRuns.Count; eachRunSelected = 5; eachRunMatched = 5; eachRunMismatched = 0; eachRunUnresolved = 0; toolPolicy = 'resolved-class-structure-v1'}
    adaptedRationale = 'The proposal labels all five rows adapted and its result records sourcePatches=[]; readable/raw sources are byte-identical. No adaptation operation or reason is identified in the reviewed artifacts. This audit preserves the upstream adapted label and does not silently reclassify.'
    qualifications = @('Structural matching is limited to the five selected entries and is not classfile byte identity or proof of original source-text identity.', 'No runtime behavior, target execution, whole-client readiness or dependency completeness claim.', 'Admission and reservation snapshots were read-only; no admission ledger was changed.')
    evidence = [ordered]@{report = 'REPORT.md'; selectedEntries = 'selected-entries.txt'; provenanceAndAdmission = 'evidence/provenance-and-admission-reconstruction.json'; sourceAndClosure = 'evidence/original-closure-replay.json'; replay = 'evidence/independent-replay.json'; inventory = 'inventory.json'}
}
Write-Json (Join-Path $task 'result.json') $result

$report = @'
# Independent audit — five world/render reset interfaces

## Outcome

**Five of five proposed identities pass the independent bounded checks**: all five are absent from the reconstructed 705-entry admissions chain and checked reservation snapshots; each has a complete one-class owner closure; both isolated release-8 compiler runs emit the expected five classes; and both unchanged strict verifier sources match all five outputs under both JDKs.

Recommendation: retain the upstream `adapted` classification for coordinator review. The current proposal does not document why these five unchanged source pairs are adapted: `result.json` records `sourcePatches: []`, and the readable/raw source files are byte-identical. This audit does not infer an adaptation rationale or silently reclassify the identities. The qualification is therefore a **classification-provenance gap**, not a structural-match or disjointness failure.

## Identity and reservation checks

The independent reconstruction starts with 502 unique entries in the frozen cycle index, adds 96 non-overlapping entries from the v9 contribution manifests, and follows all 21 hash-linked v10 admissions through admission 021. Every predecessor path/hash and cumulative count reconciles; each manifest contributes exactly its declared unique identities, with zero duplicate append rows. The terminal set is 359 ordinary + 346 adapted = **705**. None of the five candidate entries occurs in that set or in admission 021's 23-row manifest.

The five candidates were also tested against both available reservation snapshots: the cycle-v11 snapshot (622 admitted entries, 43 pending entries, 517 owner roots) and the wave2 refreshed snapshot (663 admitted entries, 9 pending entries, 524 owner roots). Neither exact entries nor exact/ancestor/descendant owner roots overlap. These reservation snapshots predate admission 021; the 705 identity check separately includes admission 021. The earlier proposal's five chunk-border/waypoint reference reservations also do not overlap.

Full hash-linked chain, manifest pins, candidate-by-candidate membership results and snapshot details: `evidence/provenance-and-admission-reconstruction.json`.

## Source, closure and provenance

The upstream owned inventory was checked with the unchanged `VerifyRecoverySeal.cjs`; its inventory covers 325 files / 18,634,327 bytes and passes integrity and completeness. This validates the upstream seal only, not the adaptation rationale.

The audit copies the five final readable/raw Java source pairs unchanged and independently verifies their hashes and equality. JDK 21 `javap -private -s -v` on the original JAR confirms each selected class is a public interface with one superinterface, zero fields, and zero methods. Each selected closure is exactly its own `.class`. The original-JAR entries were re-extracted as data and match the proposal's closure hashes. Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The saved upstream JDK 17/21 `--release 8` receipts report exit 0 and five sources each. Their classpath also includes a task-local stub directory; the independent replay removes that ambiguity and compiles from only the original JAR with empty sourcepath, `-proc:none`, and `-implicit:none`. Both local compilers emit exactly the five selected classes, and corresponding output hashes are identical across JDKs. Compiler executables, versions, arguments, logs and output hashes are in `evidence/independent-replay.json`.

## Strict verification

The current verifier (`fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java`, SHA-256 `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`) and historical verifier source (SHA-256 `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`) were run unchanged against both isolated compiler outputs. All four runs report selected=5, matched=5, mismatched=0, unresolved=0, exit=0. Full JSON reports, stdout/stderr, executable hashes and exact arguments are retained in `evidence/`.

Reproduction command for each verifier run is recorded as an argument array in `evidence/independent-replay.json`. The source-launch `java` invocation supplies the verifier source, `--original lunar-original.jar`, the isolated classes directory, and its report path.

## Classification and limitations

The upstream machine-readable result explicitly assigns `pipeline: adapted` and says `sourcePatches: []`; its final readable and raw sources are identical. No separate adaptation step, changed source, changed classfile, or explanation that would ground the adapted category is recorded for these interfaces. The adapted classification is preserved without asserting a reason. Coordinator review should resolve this provenance gap before treating the classification as fully supported.

These results establish only the specified entry-level structural comparison under `resolved-class-structure-v1`. They do not establish original classfile byte identity, original source-text identity, runtime behavior, full dependency closure, target/client execution, or whole-client readiness. No admission was made and no upstream or shared files were modified.

## Owned deliverables

- `result.json` — machine-readable audit outcome and qualified recommendation.
- `selected-entries.txt` — exact five selected entries.
- `evidence/provenance-and-admission-reconstruction.json` — 705-chain and reservations.
- `evidence/original-closure-replay.json` — static original-JAR entry replay.
- `evidence/independent-replay.json` — exact compiler and four verifier receipts.
- `inventory.json` — complete owned-file inventory, excluding itself.
- `reconstruct.cjs` and `audit.ps1` — audit/replay implementation.

To verify this task's final inventory from the repository root:

```powershell
node fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs . decompiled/agent30-wave4/01-audit-world-render/inventory.json decompiled/agent30-wave4/01-audit-world-render fabric-mod/build/agent30-wave4/01-audit-world-render
```
'@
[System.IO.File]::WriteAllText((Join-Path $task 'REPORT.md'), $report + "`n", $utf8)

# Seal every task-owned file and isolated build output except the inventory itself.
$ownedRoots = @($task, $buildRoot)
$inventoryFiles = @()
foreach ($ownedRoot in $ownedRoots) {
    foreach ($file in Get-ChildItem -LiteralPath $ownedRoot -Recurse -File) {
        if ($file.FullName -eq (Join-Path $task 'inventory.json')) { continue }
        $inventoryFiles += [ordered]@{path = Get-Relative $file.FullName; bytes = [long]$file.Length; sha256 = Get-Sha $file.FullName}
    }
}
$inventoryFiles = @($inventoryFiles | Sort-Object path)
$totalBytes = [long]0
foreach ($file in $inventoryFiles) { $totalBytes += [long]$file.bytes }
$inventory = [ordered]@{schema = 'agent30-world-render-audit-inventory-v1'; task = '01-audit-world-render'; root = 'decompiled/agent30-wave4/01-audit-world-render'; selfExcluded = $true; files = $inventoryFiles; fileCount = $inventoryFiles.Count; totalBytes = $totalBytes}
Write-Json (Join-Path $task 'inventory.json') $inventory

$ownSealArgs = @($sealVerifier, '.', (Get-Relative (Join-Path $task 'inventory.json')), (Get-Relative $task), (Get-Relative $buildRoot))
$ownSealStdout = Join-Path $env:TEMP 'agent30-world-render-own-seal.stdout.log'
$ownSealStderr = Join-Path $env:TEMP 'agent30-world-render-own-seal.stderr.log'
$ownSeal = Invoke-Captured 'audit-owned-inventory-seal' $node $ownSealArgs $repo $ownSealStdout $ownSealStderr
if ($ownSeal.exitCode -ne 0) { throw 'Audit-owned inventory failed VerifyRecoverySeal.' }
$ownSealResult = Get-Content -Raw -LiteralPath $ownSealStdout
if ($ownSealResult -notmatch 'INTEGRITY_AND_COMPLETENESS_PASS') { throw 'Audit inventory seal output was not a pass.' }
Write-Output $ownSealResult
