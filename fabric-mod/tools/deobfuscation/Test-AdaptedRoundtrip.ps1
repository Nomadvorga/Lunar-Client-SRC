param(
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '../../..'),
    [string]$Java = (Get-Command java -ErrorAction Stop).Source,
    [string]$Javac = (Get-Command javac -ErrorAction Stop).Source,
    [string]$BuildOutput = '',
    [string]$ResumeFrom = '',
    [string]$AsmDirectory = 'decompiled/roundtrip-candidates/compiler-namespace-view/dependencies',
    [string]$AsmAnalysis = (Join-Path $env:USERPROFILE '.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar')
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$PSNativeCommandUseErrorActionPreference = $false
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$runner = Join-Path $PSScriptRoot 'Run-AdaptedRoundtrip.ps1'
$javaExe = (Resolve-Path -LiteralPath $Java).Path
$javacExe = (Resolve-Path -LiteralPath $Javac).Path
$pwsh = (Get-Process -Id $PID).Path
$base = Join-Path $workspace 'fabric-mod/build/deobfuscation/roundtrip-agent-adapted-roundtrip-v4'
if (-not $BuildOutput) { $BuildOutput = Join-Path $base ('fixtures-' + [Guid]::NewGuid().ToString('N').Substring(0,12)) }
$build = [IO.Path]::GetFullPath($BuildOutput)
if (-not [IO.Path]::IsPathRooted($BuildOutput)) { $build = [IO.Path]::GetFullPath((Join-Path $workspace $BuildOutput)) }
if (-not $build.StartsWith($base + [IO.Path]::DirectorySeparatorChar,[StringComparison]::OrdinalIgnoreCase) -or (Test-Path -LiteralPath $build)) { throw 'Tests require a NEW output below the agent build root.' }
$null = New-Item -ItemType Directory -Path $build -ErrorAction Stop
$checks = [Collections.Generic.List[object]]::new()
$previous = $null
if ($ResumeFrom) {
    $ResumeFrom = (Resolve-Path -LiteralPath $ResumeFrom).Path
    $previous = Get-Content -LiteralPath (Join-Path $ResumeFrom 'tests.json') -Raw | ConvertFrom-Json -AsHashtable -Depth 80
    if ($previous.schema -cne 'adapted-roundtrip-fixture-tests-v4') { throw 'Invalid resume report' }
    foreach ($check in $previous.tests) {
        if (-not $check.passed -or (Get-FileHash -LiteralPath $check.log.path -Algorithm SHA256).Hash.ToLowerInvariant() -cne $check.log.sha256) { throw 'Prior completed check drifted' }
        $check.carried_evidence = $true
        $checks.Add($check)
    }
}
$protected = [Collections.Generic.List[object]]::new()
function Need([bool]$OK,[string]$Message) { if (-not $OK) { throw $Message } }
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Pin([string]$Path) { [ordered]@{path=(Resolve-Path -LiteralPath $Path).Path;sha256=(Hash $Path)} }
function WriteJson([string]$Path,$Value) { Need (-not (Test-Path -LiteralPath $Path)) 'Test will not replace an artifact'; [IO.File]::WriteAllText($Path,($Value | ConvertTo-Json -Depth 80) + "`n") }
function Inventory([string]$Root) { @(Get-ChildItem -LiteralPath $Root -File -Recurse | Sort-Object FullName | ForEach-Object { [ordered]@{entry=[IO.Path]::GetRelativePath($Root,$_.FullName).Replace('\','/');sha256=(Hash $_.FullName)} }) }
function Tool([string]$Label,[string]$Exe,[string[]]$Argv) {
    & $Exe @Argv *> (Join-Path $build "$Label.log")
    Need ($LASTEXITCODE -eq 0) "Fixture command failed: $Label"
    [ordered]@{executable=(Pin $Exe);argv=$Argv;exit=0}
}
function CopyManifest($Value) { ConvertFrom-Json -InputObject ($Value | ConvertTo-Json -Depth 80) -AsHashtable -Depth 80 }
function Case([string]$Name,$Value,[bool]$Pass,[string]$Diagnostic = '',[string]$Reuse = '') {
    $completed = @($checks | Where-Object { $_.name -ceq $Name })
    if ($completed.Count -eq 1) { return $completed[0].output }
    $path = Join-Path $build "$Name.manifest.json"
    WriteJson $path $Value
    $dest = if ($Reuse) { $Reuse } else { Join-Path $build "run-$Name" }
    $log = Join-Path $build "$Name.log"
    & $pwsh -NoLogo -NoProfile -File $runner -Manifest $path -Output $dest -WorkspaceRoot $workspace -Java $javaExe -Javac $javacExe *> $log
    $code = $LASTEXITCODE
    Need (($code -eq 0) -eq $Pass) "Unexpected case result: $Name exit=$code; $log"
    if ($Diagnostic) { Need ([IO.File]::ReadAllText($log).Contains($Diagnostic,[StringComparison]::Ordinal)) "Wrong rejection reason: $Name; $log" }
    $receipt = Join-Path $dest 'receipt.json'
    if (Test-Path -LiteralPath $receipt) {
        $r = Get-Content -LiteralPath $receipt -Raw | ConvertFrom-Json -AsHashtable -Depth 80
        Need ($r.pipeline -ceq 'source-derived-adapted' -and $r.ordinaryOriginalRoundtrip -eq $false) "Ordinary-schema leak: $Name"
        $classes = @((Inventory $dest) | Where-Object { $_.entry.EndsWith('.class',[StringComparison]::Ordinal) })
        Need ($classes.Count -eq $r.generated_classes.Count) "Missing generated classes: $Name"
        foreach ($f in $classes) { Need (@($r.generated_classes | Where-Object { $_.entry -ceq $f.entry -and $_.sha256 -ceq $f.sha256 }).Count -eq 1) "Generated class hash missing: $Name" }
    }
    $checks.Add([ordered]@{name=$Name;passed=$true;exit=$code;expected_diagnostic=$Diagnostic;log=(Pin $log);output=$dest})
    return $dest
}
function Jar([string]$Classes,[string]$Output) {
    $stream = [IO.File]::Open($Output,[IO.FileMode]::CreateNew)
    $zip = [IO.Compression.ZipArchive]::new($stream,[IO.Compression.ZipArchiveMode]::Create,$false)
    try {
        foreach ($f in (Get-ChildItem -LiteralPath $Classes -Recurse -File | Sort-Object FullName)) {
            $entry = $zip.CreateEntry([IO.Path]::GetRelativePath($Classes,$f.FullName).Replace('\','/'))
            $inputStream = [IO.File]::OpenRead($f.FullName); $outputStream = $entry.Open()
            try { $inputStream.CopyTo($outputStream) } finally { $inputStream.Dispose(); $outputStream.Dispose() }
        }
    } finally { $zip.Dispose(); $stream.Dispose() }
}
$summary = [ordered]@{schema='adapted-roundtrip-fixture-tests-v4';pipeline='source-derived-adapted';status='FAILED';fixture_compilations=0;real_pipeline_trials=0;old_real_transformations_reexecuted=0;client_executed=$false;tests=$checks}
if ($ResumeFrom) { $summary.resumed_from = Pin (Join-Path $ResumeFrom 'tests.json'); $summary.fixture_compilations_carried = $previous.fixture_compilations }
try {
    # Capture immutable shared-tool files, excluding the two new owned scripts.
    foreach ($f in (Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File | Where-Object { $_.FullName -notin @($PSCommandPath,$runner) })) { $protected.Add((Pin $f.FullName)) }
    $protected.Add((Pin $runner)); $protected.Add((Pin $PSCommandPath))
    $oracle = Join-Path $PSScriptRoot 'RecoveredClassVerifier.java'
    $namesSource = Join-Path $PSScriptRoot 'RestoreSyntheticMethodNames.java'
    $framesSource = Join-Path $PSScriptRoot 'PruneDeadFrameLocals.java'
    $deps = @('asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar' | ForEach-Object { (Resolve-Path -LiteralPath (Join-Path (Join-Path $workspace $AsmDirectory) $_)).Path })
    $deps += (Resolve-Path -LiteralPath $AsmAnalysis).Path
    foreach ($p in $deps) { $protected.Add((Pin $p)) }
    WriteJson (Join-Path $build 'protected-before.json') @($protected.ToArray())
    $jdk = Split-Path (Split-Path $javaExe -Parent) -Parent
    $runtimeFiles = @('release','lib/modules','lib/jvm.cfg')
    if ($IsWindows) { $runtimeFiles += @(Get-ChildItem -LiteralPath (Join-Path $jdk 'bin') -Recurse -File -Filter '*.dll' | ForEach-Object { [IO.Path]::GetRelativePath($jdk,$_.FullName) }) } else { $runtimeFiles += 'lib/server/libjvm.so' }
    $jdkFiles = @($runtimeFiles | ForEach-Object { Pin (Join-Path $jdk $_) })
    if (-not $ResumeFrom) {
    $fixture = Join-Path $workspace 'decompiled/roundtrip-candidates/adapted-roundtrip-v4/fixtures/PureFixture.java'
    $sourceCopy = Join-Path $build 'PureFixture.java'
    [IO.File]::Copy($fixture,$sourceCopy,$false)
    $raw = Join-Path $build 'classes'; $toolClasses = Join-Path $build 'fixture-tools'
    $emptySource = Join-Path $build 'empty-sourcepath'; $emptyClass = Join-Path $build 'empty-classpath'
    $null = New-Item -ItemType Directory -Path $raw,$toolClasses,$emptySource,$emptyClass
    $compilerArgv = @('-proc:none','-implicit:none','-g:none','-encoding','UTF-8','--release','17','-sourcepath',$emptySource,'-classpath',$emptyClass,'-d',$raw,$sourceCopy)
    $compileCommand = Tool 'fixture-compile-once' $javacExe $compilerArgv
    $summary.fixture_compilations = 1
    $rawInventory = Inventory $raw
    Need ($rawInventory.Count -eq 2) 'Fixture must emit its primary and nested class'
    $compileReceipt = Join-Path $build 'compile-receipt.json'
    WriteJson $compileReceipt ([ordered]@{schema='source-derived-compilation-receipt-v4';pipeline='source-derived-adapted';status='COMPILED';compiler=(Pin $javacExe);sources=@((Pin $sourceCopy));dependencies=@();release=17;classes_root=$raw;classes=$rawInventory;command=$compileCommand})
    $cp = $deps -join [IO.Path]::PathSeparator
    $null = Tool 'compile-existing-fixture-tools' $javacExe (@('-proc:none','-implicit:none','-encoding','UTF-8','-sourcepath',$emptySource,'-cp',$cp,'-d',$toolClasses,$oracle,$namesSource,$framesSource))
    $runtime = $toolClasses + [IO.Path]::PathSeparator + $cp
    $nameSpec = Join-Path $build 'names.tsv'
    $lines = @('synthetic-method-names-v1')
    foreach ($r in $rawInventory) { $lines += "class`t$($r.entry.Substring(0,$r.entry.Length-6))`t$($r.sha256)" }
    $lines += 'method' + "`t" + 'PureFixture' + "`t" + 'lambda$value$0' + "`t" + 'lambda$adapted$0' + "`t(I)I`t100a"
    [IO.File]::WriteAllText($nameSpec,($lines -join "`n") + "`n")
    $named = Join-Path $build 'fixture-named'
    $null = Tool 'fixture-name-adapter' $javaExe @('-Xmx768m','-cp',$runtime,'RestoreSyntheticMethodNames',$raw,$nameSpec,$named,(Join-Path $build 'fixture-name-audit.json'))
    $frameSpec = Join-Path $build 'frames.tsv'
    $frameLines = @('# prune-dead-frame-locals-input-v1')
    foreach ($r in (Inventory $named)) { $frameLines += "$($r.sha256)`t$($r.entry)" }
    [IO.File]::WriteAllText($frameSpec,($frameLines -join "`n") + "`n")
    $expected = Join-Path $build 'fixture-expected'
    $null = Tool 'fixture-frame-adapter' $javaExe @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--input',$named,'--expect-input',$frameSpec,'--source',$framesSource,'--encoding','compact','--output',$expected,'--report',(Join-Path $build 'fixture-frame-audit.json'))
    $frameAudit = Get-Content -LiteralPath (Join-Path $build 'fixture-frame-audit.json') -Raw | ConvertFrom-Json -AsHashtable
    Need (($frameAudit.classes | Measure-Object -Property changed_frames -Sum).Sum -gt 0) 'Fixture did not exercise an actual frame change'
    $original = Join-Path $build 'fixture-original.jar'; Jar $expected $original
    $rawJar = Join-Path $build 'fixture-raw.jar'; Jar $raw $rawJar
    $manifest = [ordered]@{
        schema='adapted-roundtrip-manifest-v4';pipeline='source-derived-adapted';id='pure-fixture';mode='run';runner_sha256=(Hash $runner)
        java=(Pin $javaExe);javac=(Pin $javacExe);jdk_files=$jdkFiles
        tool_sources=@((Pin $oracle),(Pin $namesSource),(Pin $framesSource));dependencies=@($deps | ForEach-Object { Pin $_ });compile_dependencies=@();sources=@((Pin $sourceCopy));release=17
        input=[ordered]@{kind='compiled';receipt=(Pin $compileReceipt)};expected_classes=@($rawInventory.entry)
        stages=@([ordered]@{name='RestoreSyntheticMethodNames';spec=(Pin $nameSpec)},[ordered]@{name='PruneDeadFrameLocals';spec=(Pin $frameSpec)})
        original_jar=(Pin $original)
    }
    } else {
        # Reuse the single compiler invocation and completed measurements after a restart.
        $manifest = Get-Content -LiteralPath (Join-Path $ResumeFrom 'name-and-frame-full-inventory.manifest.json') -Raw | ConvertFrom-Json -AsHashtable -Depth 80
        $manifest.runner_sha256 = Hash $runner; $manifest.jdk_files = $jdkFiles
        $sourceCopy = $manifest.sources[0].path; $nameSpec = $manifest.stages[0].spec.path
        $rawJar = Join-Path $ResumeFrom 'fixture-raw.jar'
        $frameAudit = Get-Content -LiteralPath (Join-Path $ResumeFrom 'fixture-frame-audit.json') -Raw | ConvertFrom-Json -AsHashtable
    }
    $positiveName = if ($ResumeFrom) { 'current-runner-import-source' } else { 'name-and-frame-full-inventory' }
    $good = Case $positiveName $manifest $true
    $goodReceipt = Get-Content -LiteralPath (Join-Path $good 'receipt.json') -Raw | ConvertFrom-Json -AsHashtable -Depth 80
    Need ($goodReceipt.stages.Count -eq 2 -and $goodReceipt.final_classes.classes.Count -eq 2 -and $goodReceipt.compilation.carried_evidence -eq $true) 'Positive receipt incomplete'
    $null = Case 'reused-output' $manifest $false 'REUSED_OR_STALE_OUTPUT' $good
    $bad = CopyManifest $manifest; $bad.original_jar = Pin $rawJar
    $mismatch = Case 'strict-mismatch' $bad $false 'STRICT_GATE_MISMATCH'
    $bad = CopyManifest $manifest; $bad.sources[0].sha256 = '0' * 64
    $null = Case 'source-hash-drift' $bad $false 'HASH_DRIFT'
    $bad = CopyManifest $manifest; $bad.stages[0].name = 'Invoke-Expression'
    $null = Case 'unauthorized-stage' $bad $false 'UNAUTHORIZED_OR_UNORDERED_STAGE'
    $bad = CopyManifest $manifest; $bad.stages[0].name = 'CompilationNamespaceView'
    $null = Case 'unsupported-namespace-fails-closed' $bad $false 'UNAUTHORIZED_OR_UNORDERED_STAGE'
    $bad = CopyManifest $manifest; $bad.stages = @($bad.stages[1],$bad.stages[0])
    $null = Case 'unordered-stages' $bad $false 'UNAUTHORIZED_OR_UNORDERED_STAGE'
    $bad = CopyManifest $manifest; $bad.stages[0].command = 'should-never-execute.ps1'
    $null = Case 'arbitrary-command-field' $bad $false 'UNAUTHORIZED_KEY'
    $bad = CopyManifest $manifest; $bad.expected_classes = @('PureFixture.class')
    $null = Case 'unexpected-nested-class' $bad $false 'UNEXPECTED_CLASS_FULL_INVENTORY'
    $badSpec = Join-Path $build 'stale-names.tsv'
    [IO.File]::WriteAllText($badSpec,[regex]::Replace([IO.File]::ReadAllText($nameSpec),'(?m)(?<=\t)[0-9a-f]{64}$',('0' * 64)))
    $bad = CopyManifest $manifest; $bad.stages[0].spec = Pin $badSpec
    $stale = Case 'stale-adapter-input' $bad $false 'COMMAND_FAILED: stage-1-names'
    $failed = Get-Content -LiteralPath (Join-Path $stale 'receipt.json') -Raw | ConvertFrom-Json -AsHashtable -Depth 80
    Need ($failed.commands.Count -eq 2 -and $failed.stages.Count -eq 0 -and -not (Test-Path (Join-Path $stale 'stage-2-classes'))) 'Pipeline continued after a failed command'
    $carry = [ordered]@{schema='adapted-roundtrip-manifest-v4';pipeline='source-derived-adapted';id='carried-fixture';mode='carry';runner_sha256=(Hash $runner);receipt=(Pin (Join-Path $good 'receipt.json'));seal=(Pin (Join-Path $good 'seal.json'))}
    $carried = Case 'immutable-receipt-import' $carry $true
    $carriedReceipt = Get-Content -LiteralPath (Join-Path $carried 'receipt.json') -Raw | ConvertFrom-Json -AsHashtable -Depth 80
    Need ($carriedReceipt.carried_evidence -eq $true -and $carriedReceipt.commands.Count -eq 0 -and $carriedReceipt.status -ceq 'CARRIED_ADAPTED_EVIDENCE') 'Carried evidence presented as fresh'
    $bad = CopyManifest $carry; $bad.receipt = Pin (Join-Path $mismatch 'receipt.json')
    $null = Case 'prior-failure-receipt' $bad $false 'PRIOR_FAILURE_OR_INVALID_RECEIPT'
    # A disposable replica exercises current artifact checks; the sealed positive remains immutable.
    $replica = Join-Path $build 'tamper-replica'; Copy-Item -LiteralPath $good -Destination $replica -Recurse
    $replicaReceipt = Join-Path $replica 'receipt.json'
    $text = [IO.File]::ReadAllText($replicaReceipt).Replace(($good | ConvertTo-Json -Compress).Trim('"'),($replica | ConvertTo-Json -Compress).Trim('"'))
    [IO.File]::WriteAllText($replicaReceipt,$text)
    $replicaSeal = Join-Path $replica 'seal.json'
    $seal = Get-Content -LiteralPath $replicaSeal -Raw | ConvertFrom-Json -AsHashtable
    $seal.receipt_sha256 = Hash $replicaReceipt
    [IO.File]::WriteAllText($replicaSeal,($seal | ConvertTo-Json -Depth 80))
    $classToTamper = Get-ChildItem -LiteralPath $replica -Recurse -Filter '*.class' -File | Select-Object -First 1
    $stream = [IO.File]::Open($classToTamper.FullName,[IO.FileMode]::Append)
    try { $stream.WriteByte(0) } finally { $stream.Dispose() }
    $bad = CopyManifest $carry; $bad.receipt = Pin $replicaReceipt; $bad.seal = Pin $replicaSeal
    $null = Case 'carried-current-class-drift' $bad $false 'INVENTORY_HASH_DRIFT'
    foreach ($p in $protected) { Need ((Hash $p.path) -ceq $p.sha256) "Protected file changed: $($p.path)" }
    $summary.protected_unchanged = $true
    $summary.protected_inputs = @($protected.ToArray())
    $summary.successful_receipt = Pin (Join-Path $good 'receipt.json')
    $summary.fixture_frame_changes = ($frameAudit.classes | Measure-Object -Property changed_frames -Sum).Sum
    $summary.status = 'PASS'
} catch { $summary.error = $_.Exception.Message }
WriteJson (Join-Path $build 'tests.json') $summary
Write-Output "$($summary.status): $build"
if ($summary.status -cne 'PASS') { [Console]::Error.WriteLine($summary.error); exit 1 }
exit 0
