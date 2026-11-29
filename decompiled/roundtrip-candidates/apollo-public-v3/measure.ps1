param([ValidateSet('Prepare','Trial')][string]$Action = 'Prepare', [string]$TrialName, [string]$Group, [string[]]$Sources)
$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$owned = $PSScriptRoot
$proof = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3'
$evidence = Join-Path $owned 'evidence'
$sourceRoot = Join-Path $owned 'sources'
$rawRoot = Join-Path $root 'decompiled/render-complete/raw'
$original = Join-Path $root 'lunar-original.jar'
$lombok = Join-Path $root 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe'
$java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$runner = Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$verifier = Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
function Hash([string]$path) { (Get-FileHash -Algorithm SHA256 $path).Hash.ToLowerInvariant() }
function Relative([string]$path) { $path.Substring($root.Length + 1).Replace('\', '/') }
function SaveJson($value, [string]$path) { ConvertTo-Json -InputObject $value -Depth 100 | Set-Content -Encoding utf8NoBOM $path }
$selection = Get-Content (Join-Path $owned 'selection.json') -Raw | ConvertFrom-Json
$allSources = @($selection.groups.PSObject.Properties | ForEach-Object { $_.Value } | ForEach-Object { 'com/lunarclient/apollo/' + $_ })
if ($allSources.Count -ne 60 -or @($allSources | Sort-Object -Unique).Count -ne 60) { throw 'Selection must contain exactly 60 distinct sources.' }
if ($Action -eq 'Prepare') {
    if ((Test-Path $proof) -or (Test-Path $sourceRoot)) { throw 'Refusing to overwrite prior preparation.' }
    New-Item -ItemType Directory -Force $proof, $sourceRoot, $evidence, (Join-Path $evidence 'trials') | Out-Null
    $priorFiles = @('fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public.json','fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v2.json')
    $priorSources = @($priorFiles | ForEach-Object { (Get-Content (Join-Path $root $_) -Raw | ConvertFrom-Json).sources })
    if (@($allSources | Where-Object { $_ -in $priorSources -or $_ -match '/mods/impl/' }).Count) { throw 'Prior accepted or holder source selected.' }
    $sourceEvidence = @()
    Add-Type -AssemblyName System.IO.Compression.FileSystem
    $archive = [IO.Compression.ZipFile]::OpenRead($original)
    try {
        foreach ($source in $allSources) {
            $raw = Join-Path $rawRoot $source
            $target = Join-Path $sourceRoot $source
            New-Item -ItemType Directory -Force (Split-Path $target) | Out-Null
            Copy-Item $raw $target
            $stem = $source.Substring(0, $source.Length - 5)
            $entries = @($archive.Entries | Where-Object { $_.FullName -eq ($stem + '.class') -or ($_.FullName.StartsWith($stem + '$') -and $_.FullName.EndsWith('.class')) } | Sort-Object FullName | ForEach-Object {
                $stream = $_.Open(); $memory = [IO.MemoryStream]::new()
                try { $stream.CopyTo($memory); $bytes = $memory.ToArray() } finally { $stream.Dispose(); $memory.Dispose() }
                $major = ([int]$bytes[6] * 256) + [int]$bytes[7]
                if ($major -ne 52) { throw ('Expected actual JDK8 class major52: ' + $_.FullName + ' major=' + $major) }
                [ordered]@{ entry = $_.FullName; binaryName = $_.FullName.Substring(0, $_.FullName.Length - 6).Replace('/', '.'); major = $major; sha256 = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant() }
            })
            if (-not ($stem + '.class' -in $entries.entry)) { throw ('Original top-level class missing: ' + $stem) }
            $sourceEvidence += [ordered]@{ source = $source; rawPath = Relative $raw; candidatePath = Relative $target; rawSha256 = Hash $raw; candidateSha256 = Hash $target; byteIdenticalToRaw = (Hash $raw) -eq (Hash $target); priorAccepted = $false; originalClasses = $entries; repairs = @() }
        }
    } finally { $archive.Dispose() }
    $tools = @($runner,$verifier,$javac,$javap,$java,$original,$lombok) | ForEach-Object { [ordered]@{ path = $_; sha256 = Hash $_ } }
    $prep = [ordered]@{ schema = 'apollo-public-v3-preparation-v1'; measuredAtUtc = [DateTime]::UtcNow.ToString('o'); selectedSourceCount = $allSources.Count; compilerVersion = @(& $javac -version 2>&1 | ForEach-Object { $_.ToString() }); runtimeVersion = @(& $java -version 2>&1 | ForEach-Object { $_.ToString() }); tools = @($tools); previousManifests = @($priorFiles | ForEach-Object { [ordered]@{ path = $_; sha256 = Hash (Join-Path $root $_) } }); sourceEvidence = $sourceEvidence; inspectedNotTested = @([ordered]@{ source = 'com/lunarclient/apollo/option/config/CommonSerializers.java'; reason = 'Existing original JAR has no org/spongepowered/configurate classes and no Configurate dependency JAR is available locally; no stubs or network used.' },[ordered]@{ source = 'com/lunarclient/apollo/option/config/Serializers.java'; reason = 'Same missing local Configurate dependency; protobuf conversion helpers selected instead.' }); constraints = @('At most 60 distinct tested source files and 8 total compiler batch trials including final registered run.', 'Each trial uses ordinary unmodified OriginalRoundtrip; any emitted partial compilation output is also strictly compared by unchanged verifier.', 'No output rewriting, stripping annotations, hidden classpath entries, runtime candidate execution, Gradle, Git, network, or nested agents.') }
    SaveJson $prep (Join-Path $evidence 'preparation.json')
    $classes = @($sourceEvidence | ForEach-Object { $_.originalClasses } | ForEach-Object { $_.binaryName })
    $argsJavap = @('-J-Xmx768m','-classpath',$original,'-p','-c','-s','-verbose') + $classes
    $text = @(& $javap @argsJavap 2>&1 | ForEach-Object { $_.ToString() })
    $exit = $LASTEXITCODE
    $text | Set-Content -Encoding utf8NoBOM (Join-Path $evidence 'original-jdk8-verbose.txt')
    SaveJson ([ordered]@{ executable = $javap; arguments = $argsJavap; exitCode = $exit; output = Relative (Join-Path $evidence 'original-jdk8-verbose.txt') }) (Join-Path $evidence 'original-disassembly-command.json')
    if ($exit -ne 0) { throw 'Original disassembly failed.' }
    Write-Output ('preparedSources=' + $allSources.Count + ' originalClasses=' + $classes.Count)
    return
}
if (-not $TrialName -or $TrialName -notmatch '^[a-z][a-z0-9-]+$') { throw 'Provide unique trial name.' }
$existingTrials = @(Get-ChildItem (Join-Path $evidence 'trials') -Directory)
if ($existingTrials.Count -ge 7) { throw 'Reserve trial8 for final registered measurement.' }
if ($Group) { $Sources = @($selection.groups.$Group | ForEach-Object { 'com/lunarclient/apollo/' + $_ }) }
if (-not $Sources -or @($Sources | Where-Object { $_ -notin $allSources }).Count) { throw 'Trial must use only explicit bounded source selections.' }
$output = Join-Path $proof $TrialName
$durable = Join-Path $evidence ('trials/' + $TrialName)
if ((Test-Path $output) -or (Test-Path $durable)) { throw 'Refusing to overwrite trial.' }
New-Item -ItemType Directory $durable | Out-Null
$manifest = [ordered]@{ schema = 'original-roundtrip-batch-v1'; id = 'apollo-public-v3-' + $TrialName; release = 8; sourceRoot = Relative $sourceRoot; sources = @($Sources); classpath = @('lunar-original.jar','decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar') }
$manifestPath = Join-Path $durable 'manifest.json'
SaveJson $manifest $manifestPath
$sourceStates = @($Sources | ForEach-Object {
    $file = Join-Path $sourceRoot $_
    $snapshot = Join-Path $durable ('sources/' + $_)
    New-Item -ItemType Directory -Force (Split-Path $snapshot) | Out-Null
    Copy-Item $file $snapshot
    [ordered]@{ source = $_; sha256 = Hash $file; rawSha256 = Hash (Join-Path $rawRoot $_); snapshot = Relative $snapshot }
})
$runnerHash = Hash $runner; $verifierHash = Hash $verifier
$runnerArgs = @('-Xmx768m',$runner,'--workspace-root',$root,'--manifest',$manifestPath,'--output',$output,'--javac',$javac,'--timeout-seconds','120')
$runnerLog = @(& $java @runnerArgs 2>&1 | ForEach-Object { $_.ToString() }); $runnerExit = $LASTEXITCODE
$runnerLog | Set-Content -Encoding utf8NoBOM (Join-Path $durable 'runner.log')
$result = Get-Content (Join-Path $output 'report.json') -Raw | ConvertFrom-Json -Depth 100
foreach ($file in @('report.json','compiler.args','compile.log','javac-version.log','verifier-compile.log','class-equivalence.log')) { if (Test-Path (Join-Path $output $file)) { Copy-Item (Join-Path $output $file) (Join-Path $durable $file) } }
$compare = Join-Path $output 'class-equivalence.json'
$supplemental = $null
if ($result.generated_class_entries.Count -gt 0 -and -not (Test-Path $compare)) {
    $compare = Join-Path $output 'partial-class-equivalence.json'
    $compareArgs = @('-Xmx768m',$verifier,'--original',$original,'--recompiled',(Join-Path $output 'classes'),'--output',$compare)
    $compareLog = @(& $java @compareArgs 2>&1 | ForEach-Object { $_.ToString() }); $compareExit = $LASTEXITCODE
    $compareLog | Set-Content -Encoding utf8NoBOM (Join-Path $durable 'partial-class-equivalence.log')
    $supplemental = [ordered]@{ executable = $java; arguments = $compareArgs; exitCode = $compareExit; output = $compareLog }
}
$comparison = $null
if (Test-Path $compare) {
    $comparison = Get-Content $compare -Raw | ConvertFrom-Json -Depth 100
    $comparison.PSObject.Properties.Remove('original_only')
    SaveJson $comparison (Join-Path $durable 'strict.compact.json')
}
$emitted = @(Get-ChildItem (Join-Path $output 'classes') -Recurse -Filter '*.class' | ForEach-Object { [ordered]@{ entry = $_.FullName.Substring((Join-Path $output 'classes').Length + 1).Replace('\','/'); sha256 = Hash $_.FullName } } | Sort-Object { $_.entry })
if (($result.generated_class_entries.Count -ne $emitted.Count) -or ($emitted.Count -gt 0 -and @(Compare-Object @($result.generated_class_entries) @($emitted.entry)).Count)) { throw 'Runner and observed output inventory differ.' }
$prep = Get-Content (Join-Path $evidence 'preparation.json') -Raw | ConvertFrom-Json -Depth 100
$closures = @($Sources | ForEach-Object {
    $source = $_; $stem = $source.Substring(0, $source.Length - 5)
    $expected = @($prep.sourceEvidence | Where-Object { $_.source -eq $source } | ForEach-Object { $_.originalClasses.entry })
    $actual = @($emitted.entry | Where-Object { $_ -eq ($stem + '.class') -or $_.StartsWith($stem + '$') })
    [ordered]@{ source = $source; expectedOriginalEntries = $expected; emittedEntries = $actual; missingOriginalEntries = @($expected | Where-Object { $_ -notin $actual }); extraEmittedEntries = @($actual | Where-Object { $_ -notin $expected }) }
})
if ($emitted.Count) {
    $candidateNames = @($emitted.entry | ForEach-Object { $_.Substring(0,$_.Length - 6).Replace('/','.') })
    $candidateJavapArgs = @('-J-Xmx768m','-classpath',(Join-Path $output 'classes'),' -p'.Trim(),'-c','-s','-verbose') + $candidateNames
    $candidateText = @(& $javap @candidateJavapArgs 2>&1 | ForEach-Object { $_.ToString() }); $candidateExit = $LASTEXITCODE
    $candidateText | Set-Content -Encoding utf8NoBOM (Join-Path $durable 'candidate-jdk8-verbose.txt')
    $candidateDisassembly = [ordered]@{ executable = $javap; arguments = $candidateJavapArgs; exitCode = $candidateExit }
} else { $candidateDisassembly = $null }
$trial = [ordered]@{ schema = 'apollo-public-v3-trial-v1'; name = $TrialName; sourceCount = $Sources.Count; sourceStates = $sourceStates; executable = $java; arguments = $runnerArgs; runnerExit = $runnerExit; runnerResult = $result; supplementalPartialComparison = $supplemental; emittedClasses = $emitted; closures = $closures; candidateDisassembly = $candidateDisassembly; comparisonPath = if (Test-Path $compare) { Relative $compare } else { $null }; comparisonSha256 = if (Test-Path $compare) { Hash $compare } else { $null }; verifierSha256Before = $verifierHash; verifierSha256After = Hash $verifier; runnerSha256Before = $runnerHash; runnerSha256After = Hash $runner }
SaveJson $trial (Join-Path $durable 'trial.json')
if ((Hash $runner) -ne $runnerHash -or (Hash $verifier) -ne $verifierHash) { throw 'Shared tools changed.' }
Write-Output ($runnerLog -join "`n")
Write-Output ('compileExit=' + $result.compile_exit + ' emitted=' + $emitted.Count)
if ($comparison) { Write-Output ('selected=' + $comparison.selected + ' matched=' + $comparison.matched + ' mismatched=' + $comparison.mismatched + ' unresolved=' + $comparison.unresolved) }
