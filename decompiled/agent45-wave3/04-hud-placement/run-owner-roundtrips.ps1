$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..')).Path
$task = (Resolve-Path $PSScriptRoot).Path
$javaHome = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot'
$java = Join-Path $javaHome 'bin\java.exe'
$javac = Join-Path $javaHome 'bin\javac.exe'
$runnerSource = Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$runnerClasses = Join-Path $task 'evidence/owner-roundtrip-tool'
$originalJar = Join-Path $root 'lunar-original.jar'
$lombok = Join-Path $root 'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar'
$inventoryPath = Join-Path $task 'evidence/original-closure-inventory.json'
$inventory = Get-Content -Raw -Encoding utf8 $inventoryPath | ConvertFrom-Json
$inputsRoot = Join-Path $task 'inputs/owner-roundtrips'
$commands = Join-Path $task 'evidence/owner-roundtrips'
$outputRoot = Join-Path $root 'fabric-mod/build/agent45-wave3/04-hud-placement'
$owners = @($inventory.owners | Where-Object { $_.key -in @('placement-base','placement-render-subclass','scale-owner','scale-settings','scale-ratio','scale-utility') })

function Hash([string] $path) { (Get-FileHash -Algorithm SHA256 -LiteralPath $path).Hash.ToLowerInvariant() }
function Rel([string] $path) { (Resolve-Path $path).Path.Substring($root.Length + 1).Replace('\', '/') }
function Run([string] $name, [string] $exe, [string[]] $arguments, [string[]] $inputs) {
    $stdout = Join-Path $commands ($name + '.stdout.txt')
    $stderr = Join-Path $commands ($name + '.stderr.txt')
    & $exe @arguments 1> $stdout 2> $stderr
    $exit = $LASTEXITCODE
    $receipt = [ordered]@{ name=$name; executable=$exe; arguments=$arguments; exit=$exit; inputs=@($inputs | ForEach-Object { [ordered]@{path=(Rel $_);sha256=(Hash $_)} }); stdout=(Rel $stdout); stdout_sha256=(Hash $stdout); stderr=(Rel $stderr); stderr_sha256=(Hash $stderr) }
    $receipt | ConvertTo-Json -Depth 12 | Set-Content -Encoding utf8 (Join-Path $commands ($name + '.command.json'))
    return $exit
}

New-Item -ItemType Directory -Force -Path $runnerClasses,$inputsRoot,$commands | Out-Null
if (Test-Path -LiteralPath (Join-Path $outputRoot 'roundtrip-placement-base')) { throw 'Roundtrip output exists; refusing replay.' }
foreach ($owner in $owners) {
    $output = Join-Path $outputRoot ('roundtrip-' + $owner.key)
    if (Test-Path -LiteralPath $output) { throw "Roundtrip output exists; refusing replay: $output" }
}

$runnerBuildExit = Run 'runner-compile' $javac @('-proc:none','-implicit:none','-encoding','UTF-8','-d',$runnerClasses,$runnerSource) @($runnerSource)
if ($runnerBuildExit -ne 0) { throw "OriginalRoundtrip compiler failed: $runnerBuildExit" }
$runnerClass = Join-Path $runnerClasses 'OriginalRoundtrip.class'

$records = @()
foreach ($owner in $owners) {
    $sourcePath = Join-Path $root ('decompiled/render-complete/readable/' + $owner.owner + '.java')
    if (!(Test-Path -LiteralPath $sourcePath)) { throw "Readable owner source missing: $sourcePath" }
    $sourceRelative = $owner.owner + '.java'
    $sourceRoot = Join-Path $inputsRoot $owner.key
    $sourceCopy = Join-Path $sourceRoot $sourceRelative
    New-Item -ItemType Directory -Force -Path (Split-Path $sourceCopy) | Out-Null
    Copy-Item -LiteralPath $sourcePath -Destination $sourceCopy
    $manifestPath = Join-Path $inputsRoot ($owner.key + '.manifest.json')
    $manifest = [ordered]@{
        schema='original-roundtrip-batch-v1'
        id=('hud-' + $owner.key)
        release=17
        sourceRoot=(Rel $sourceRoot)
        sources=@($sourceRelative)
        classpath=@('lunar-original.jar',(Rel $lombok))
    }
    $manifest | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 $manifestPath
    $output = Join-Path $outputRoot ('roundtrip-' + $owner.key)
    $runnerArgs = @('-Xmx768m','-cp',$runnerClasses,'OriginalRoundtrip','--workspace-root',$root,'--manifest',$manifestPath,'--output',$output,'--javac',$javac,'--timeout-seconds','180')
    $exit = Run ('roundtrip-' + $owner.key) $java $runnerArgs @($runnerClass,$runnerSource,$manifestPath,$sourceCopy,$originalJar,$lombok)
    $resultPath = Join-Path $output 'report.json'
    if (!(Test-Path -LiteralPath $resultPath)) { throw "Roundtrip did not produce a report for $($owner.key); exit $exit" }
    $result = Get-Content -Raw -Encoding utf8 $resultPath | ConvertFrom-Json
    $records += [ordered]@{
        key=$owner.key
        owner=$owner.owner
        originalClosureClassCount=$owner.closure_class_count
        head020Overlap=$owner.head020_overlap
        source=[ordered]@{path=(Rel $sourcePath);sha256=(Hash $sourcePath);snapshot=(Rel $sourceCopy);snapshotSha256=(Hash $sourceCopy)}
        manifest=[ordered]@{path=(Rel $manifestPath);sha256=(Hash $manifestPath)}
        runnerExit=$exit
        status=$result.status
        generatedClassEntries=$result.generated_class_entries
        result=[ordered]@{path=(Rel $resultPath);sha256=(Hash $resultPath)}
        compileLog=[ordered]@{path=(Rel (Join-Path $output 'compile.log'));sha256=(Hash (Join-Path $output 'compile.log'))}
        classEquivalence=if (Test-Path -LiteralPath (Join-Path $output 'class-equivalence.json')) { [ordered]@{path=(Rel (Join-Path $output 'class-equivalence.json'));sha256=(Hash (Join-Path $output 'class-equivalence.json'))} } else { $null }
    }
}
$summary = [ordered]@{
    schema='agent45-wave3-hud-placement-owner-roundtrips-v1'
    originalJar=[ordered]@{path='lunar-original.jar';sha256=(Hash $originalJar)}
    admissionBaseline=[ordered]@{path=(Rel (Join-Path $root $inventory.admission_baseline.path));sha256=(Hash (Join-Path $root $inventory.admission_baseline.path));counts=$inventory.admission_baseline.counts}
    runner=[ordered]@{source=(Rel $runnerSource);sourceSha256=(Hash $runnerSource);compiled=(Rel $runnerClass);compiledSha256=(Hash $runnerClass)}
    candidateCount=$records.Count
    candidates=$records
}
$summary | ConvertTo-Json -Depth 16 | Set-Content -Encoding utf8 (Join-Path $commands 'summary.json')
Write-Output "Owner roundtrips complete: $($records.Count) isolated reports at $(Rel (Join-Path $commands 'summary.json'))"
