$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $root
$owned = Join-Path $root 'decompiled/roundtrip-candidates/apollo-public-v2'
$evidence = Join-Path $owned 'evidence'
$proof = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v2'
$trial = Get-Content (Join-Path $evidence 'trial-evidence.json') -Raw | ConvertFrom-Json -Depth 100
$trialReport = Get-Content (Join-Path $evidence 'strict-trial.compact.json') -Raw | ConvertFrom-Json -Depth 100
$repairRoot = Join-Path $proof 'repair-platform-2'
if (Test-Path $repairRoot) { throw 'Refusing to overwrite repaired measurement.' }
$outputDir = Join-Path $repairRoot 'classes'
New-Item -ItemType Directory -Force $outputDir, (Join-Path $evidence 'excluded-raw') | Out-Null
function Hash([string]$path) { (Get-FileHash -Algorithm SHA256 $path).Hash.ToLowerInvariant() }
function Relative([string]$path) { $path.Substring($root.Length + 1).Replace('\', '/') }
function SaveJson($value, [string]$path) { $value | ConvertTo-Json -Depth 90 | Set-Content -Encoding utf8NoBOM $path }
$source = 'com/lunarclient/apollo/ApolloPlatform.java'
$originalSource = Join-Path $root ('decompiled/render-complete/raw/' + $source)
$candidate = Join-Path $owned ('sources/' + $source)
$excludedCopy = Join-Path $evidence 'excluded-raw/ApolloPlatform.java'
Copy-Item $originalSource $excludedCopy
$rawText = [IO.File]::ReadAllText($originalSource)
$newText = [IO.File]::ReadAllText($candidate)
$rawKind = [regex]::Match($rawText, '(?s)    public static enum Kind \{.*?\n    \}')
$rawPlatform = [regex]::Match($rawText, '(?s)    public static enum Platform \{.*?\n    \}')
$newKind = [regex]::Match($newText, '(?s)    public static enum Kind \{.*?\n    \}')
$newPlatform = [regex]::Match($newText, '(?s)    public static enum Platform \{.*?\n    \}')
if (-not $rawKind.Success -or -not $rawPlatform.Success -or $rawKind.Value -ne $newKind.Value -or $rawPlatform.Value -ne $newPlatform.Value) { throw 'Nested enum contents changed or could not be located.' }
$rawRest = $rawText.Remove($rawKind.Index, $rawKind.Length).Remove($rawPlatform.Index, $rawPlatform.Length)
$newRest = $newText.Remove($newPlatform.Index, $newPlatform.Length).Remove($newKind.Index, $newKind.Length)
if ($rawRest.TrimEnd("`n") -ne $newRest.TrimEnd("`n")) { throw 'Only the two declaration blocks and terminal newline formatting may change.' }
$failedNames = @($trialReport.results | Where-Object { $_.status -ne 'MATCH' } | ForEach-Object { $_.entry.Substring(0, $_.entry.Length - 6).Replace('/', '.') })
$originalArgs = @('-J-Xmx768m', '-classpath', (Join-Path $root 'lunar-original.jar'), '-p', '-c', '-s', '-verbose') + $failedNames
$originalLog = @(& $trial.javap.path @originalArgs 2>&1 | ForEach-Object { $_.ToString() })
$originalExit = $LASTEXITCODE
$originalEvidence = Join-Path $evidence 'original-failures-jdk8-verbose.txt'
$originalLog | Set-Content -Encoding utf8NoBOM $originalEvidence
$failedArgs = @('-J-Xmx768m', '-classpath', (Join-Path $proof 'trial-all-emitted'), '-p', '-c', '-s', '-verbose') + $failedNames
$failedLog = @(& $trial.javap.path @failedArgs 2>&1 | ForEach-Object { $_.ToString() })
$failedExit = $LASTEXITCODE
$failedEvidence = Join-Path $evidence 'candidate-failures-jdk8-verbose.txt'
$failedLog | Set-Content -Encoding utf8NoBOM $failedEvidence
if ($originalExit -ne 0 -or $failedExit -ne 0) { throw 'Failed class disassembly did not complete.' }
$compileArgs = @('-J-Xmx768m', '-source', '8', '-target', '8', '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-sourcepath', (Join-Path $proof 'empty-sourcepath'), '-classpath', ((Join-Path $root 'lunar-original.jar') + ';' + (Join-Path $root $trial.classpath[1])), '-d', $outputDir, $candidate)
$compileOutput = @(& $trial.compiler.path @compileArgs 2>&1 | ForEach-Object { $_.ToString() })
$compileExit = $LASTEXITCODE
$compileOutput | Set-Content -Encoding utf8NoBOM (Join-Path $repairRoot 'compile.log')
$verifyArgs = @('-Xmx768m', (Join-Path $root $trial.verifier.source), '--original', (Join-Path $root 'lunar-original.jar'), '--recompiled', $outputDir, '--output', (Join-Path $repairRoot 'strict-repair.json'))
$verifyOutput = @(& $trial.toolRuntime.path @verifyArgs 2>&1 | ForEach-Object { $_.ToString() })
$verifyExit = $LASTEXITCODE
$verifyOutput | Set-Content -Encoding utf8NoBOM (Join-Path $repairRoot 'strict-repair.log')
$strict = Get-Content (Join-Path $repairRoot 'strict-repair.json') -Raw | ConvertFrom-Json -Depth 100
$strict.PSObject.Properties.Remove('original_only')
SaveJson $strict (Join-Path $evidence 'strict-repair.compact.json')
$record = [ordered]@{
    source = $source; rawSource = Relative $originalSource; rawSha256 = Hash $originalSource; rejectedRawCopy = Relative $excludedCopy; rejectedRawCopySha256 = Hash $excludedCopy; candidateSource = Relative $candidate; candidateSha256 = Hash $candidate
    repair = [ordered]@{ change = 'Move unchanged Kind nested enum declaration before unchanged Platform nested enum declaration. The file patch also removes one terminal blank line. No statements, names, signatures, annotations, visibility, or constants change.'; basis = 'Original ApolloPlatform.class InnerClasses table lists Platform then Kind. The raw CFR declaration order emits Kind then Platform with actual javac 8. Reversing the two unchanged source declaration blocks restores the exact original class attribute and preserves both nested enum class structures.'; originalAndCandidateDetails = @((Relative $originalEvidence), (Relative $failedEvidence)); initialFailure = @($trialReport.results | Where-Object { $_.entry -eq 'com/lunarclient/apollo/ApolloPlatform.class' }); validation = 'Both enum declaration blocks and all characters outside the moved blocks apart from terminal newline formatting are proven unchanged before compilation.' }
    commands = @([ordered]@{ executable = $trial.javap.path; arguments = $originalArgs; exitCode = $originalExit; output = Relative $originalEvidence; sha256 = Hash $originalEvidence }, [ordered]@{ executable = $trial.javap.path; arguments = $failedArgs; exitCode = $failedExit; output = Relative $failedEvidence; sha256 = Hash $failedEvidence }, [ordered]@{ executable = $trial.compiler.path; arguments = $compileArgs; exitCode = $compileExit; output = $compileOutput }, [ordered]@{ executable = $trial.toolRuntime.path; arguments = $verifyArgs; exitCode = $verifyExit; output = $verifyOutput })
    emitted = @(Get-ChildItem $outputDir -Recurse -Filter '*.class' | ForEach-Object { [ordered]@{ entry = $_.FullName.Substring($outputDir.Length + 1).Replace('\', '/'); sha256 = Hash $_.FullName } })
    strictReport = $strict; rawReportSha256 = Hash (Join-Path $repairRoot 'strict-repair.json'); compactReportSha256 = Hash (Join-Path $evidence 'strict-repair.compact.json')
    preparationFailure = 'The initial repair-platform and repair-platform-1 attempts stopped at the exact outside-block text guard before javac or verification: the patch tool removes one trailing blank line even after a blank-line patch. Both empty build directories are retained. This fresh repair-platform-2 measurement permits only the terminal newline formatting difference, validates both unchanged declaration blocks and all other surrounding characters, then compiles and strictly compares every emitted class.'
}
SaveJson $record (Join-Path $evidence 'repair-evidence.json')
Write-Output ($verifyOutput -join "`n")
if ($compileExit -ne 0 -or $verifyExit -ne 0 -or -not $strict.selected_scope_matches -or $strict.selected -ne 3) { throw 'Source reorder failed; do not register repair.' }
