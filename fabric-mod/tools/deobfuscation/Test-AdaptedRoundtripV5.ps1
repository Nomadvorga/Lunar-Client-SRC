param(
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '../../..'),
    [string]$Java = (Get-Command java -ErrorAction Stop).Source,
    [string]$Javac = (Get-Command javac -ErrorAction Stop).Source,
    [string]$BuildOutput = '',
    [string]$ResumeFrom = '',
    [string]$AsmDirectory = 'decompiled/roundtrip-candidates/verified-source-bundle-v4/dependencies'
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$PSNativeCommandUseErrorActionPreference = $false
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$runner = Join-Path $PSScriptRoot 'Run-AdaptedRoundtripV5.ps1'
$javaExe = (Resolve-Path -LiteralPath $Java).Path
$javacExe = (Resolve-Path -LiteralPath $Javac).Path
$pwsh = (Get-Process -Id $PID).Path
$base = Join-Path $workspace 'fabric-mod/build/adapted-runner-v5-evidence'
if (-not $BuildOutput) { $BuildOutput = Join-Path $base ('fixtures-' + [Guid]::NewGuid().ToString('N').Substring(0,12)) }
$build = if ([IO.Path]::IsPathRooted($BuildOutput)) { [IO.Path]::GetFullPath($BuildOutput) } else { [IO.Path]::GetFullPath((Join-Path $workspace $BuildOutput)) }
if (-not $build.StartsWith($base + [IO.Path]::DirectorySeparatorChar,[StringComparison]::OrdinalIgnoreCase) -or (Test-Path -LiteralPath $build)) { throw 'A NEW v5 build child is required' }
$null = New-Item -ItemType Directory -Path $build
$checks = [Collections.Generic.List[object]]::new()
$setup = [Collections.Generic.List[object]]::new()
$protected = [Collections.Generic.List[object]]::new()
function Need([bool]$OK,[string]$Message) { if (-not $OK) { throw $Message } }
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Pin([string]$Path) { [ordered]@{path=(Resolve-Path -LiteralPath $Path).Path;sha256=(Hash $Path)} }
function Json([string]$Path,$Value) { Need (-not (Test-Path -LiteralPath $Path)) 'STALE_TEST_ARTIFACT'; [IO.File]::WriteAllText($Path,($Value | ConvertTo-Json -Depth 80) + "`n") }
function Load([string]$Path) { ConvertFrom-Json -InputObject ([IO.File]::ReadAllText($Path)) -AsHashtable -Depth 80 }
function Clone($Value) { ConvertFrom-Json -InputObject ($Value | ConvertTo-Json -Depth 80) -AsHashtable -Depth 80 }
function Inventory([string]$Root) { return ,@(Get-ChildItem -LiteralPath $Root -Recurse -File | Sort-Object FullName | ForEach-Object { [ordered]@{entry=[IO.Path]::GetRelativePath($Root,$_.FullName).Replace('\','/');sha256=(Hash $_.FullName)} }) }
function Tool([string]$Label,[string]$Exe,[string[]]$Argv) {
    $log = Join-Path $build "$Label.log"
    & $Exe @Argv *> $log
    $record = [ordered]@{label=$Label;executable=(Pin $Exe);argv=$Argv;exit=$LASTEXITCODE;log=(Pin $log)}
    $setup.Add($record)
    Need ($record.exit -eq 0) "SETUP_COMMAND_FAILED: $Label"
}
function Jar([string]$Root,[string]$Path) {
    $stream = [IO.File]::Open($Path,[IO.FileMode]::CreateNew)
    $zip = [IO.Compression.ZipArchive]::new($stream,[IO.Compression.ZipArchiveMode]::Create,$false)
    try { foreach ($f in (Get-ChildItem -LiteralPath $Root -File -Recurse | Sort-Object FullName)) {
        $e = $zip.CreateEntry([IO.Path]::GetRelativePath($Root,$f.FullName).Replace('\','/')); $e.LastWriteTime = [DateTimeOffset]::new(2000,1,1,0,0,0,[TimeSpan]::Zero)
        $src = [IO.File]::OpenRead($f.FullName); $dst = $e.Open()
        try { $src.CopyTo($dst) } finally { $src.Dispose(); $dst.Dispose() }
    } } finally { $zip.Dispose(); $stream.Dispose() }
}
function Derive([string]$Name,[string]$Spec,[string]$Suffix) {
    $path = Join-Path $build "derive-$Suffix.json"
    Json $path ([ordered]@{schema='source-derived-stage-v5';stage=$Name;spec_sha256=(Hash $Spec);sources=@((Pin $hostSource));anchors=@([ordered]@{source_sha256=(Hash $hostSource);text='FixtureHost.this'});reason='Synthetic fixture source declares an enclosing-instance capture, typed Token lookup and lambda body; exact mapped bytecode identities and flags are independently inventoried.'})
    return (Pin $path)
}
function Rebind($Value,[int]$Index,[string]$Spec,[string]$Suffix) {
    $Value.stages[$Index].spec = Pin $Spec
    $Value.stages[$Index].derivation = Derive $Value.stages[$Index].name $Spec $Suffix
    if ($Index -eq 0) { $Value.namespace_view.config = Pin $Spec }
}
function Case([string]$Name,$Value,[bool]$Pass,[string]$Diagnostic = '',[string]$Reuse = '') {
    $previousCheck = @($checks | Where-Object { $_.name -ceq $Name })
    if ($previousCheck.Count) { return $previousCheck[0].output }
    $path = Join-Path $build "$Name.manifest.json"; Json $path $Value
    $dest = if ($Reuse) { $Reuse } else { Join-Path $build "run-$Name" }
    $log = Join-Path $build "$Name.log"
    & $pwsh -NoLogo -NoProfile -File $runner -Manifest $path -Output $dest -WorkspaceRoot $workspace -Java $javaExe -Javac $javacExe *> $log
    $code = $LASTEXITCODE
    Need (($code -eq 0) -eq $Pass) "UNEXPECTED_CASE_RESULT: $Name exit=$code log=$log"
    if ($Diagnostic) { Need ([IO.File]::ReadAllText($log).Contains($Diagnostic,[StringComparison]::Ordinal)) "WRONG_REJECTION: $Name log=$log" }
    $receiptPath = Join-Path $dest 'receipt.json'
    $commandCount = 0; $stageCount = 0
    if (Test-Path -LiteralPath $receiptPath) {
        $r = Load $receiptPath; $commandCount = $r.commands.Count; $stageCount = $r.stages.Count
        Need ($r.pipeline -ceq 'source-derived-adapted' -and $r.ordinaryOriginalRoundtrip -eq $false -and $r.target_classes_executed -eq $false) "CLAIM_LEAK: $Name"
        $actualClasses = @((Inventory $dest) | Where-Object { $_.entry.EndsWith('.class',[StringComparison]::Ordinal) })
        Need ($actualClasses.Count -eq $r.generated_classes.Count) "GENERATED_CLASS_INVENTORY_INCOMPLETE: $Name"
        foreach ($c in $actualClasses) { Need (@($r.generated_classes | Where-Object { $_.entry -ceq $c.entry -and $_.sha256 -ceq $c.sha256 }).Count -eq 1) "GENERATED_CLASS_HASH_MISSING: $Name" }
        if (-not $Pass -and -not $Reuse) { Need ($r.status -ceq 'FAILED' -and -not (Test-Path -LiteralPath (Join-Path $dest 'seal.json'))) "FAILURE_PUBLISHED_SUCCESS: $Name" }
    }
    $checks.Add([ordered]@{name=$Name;passed=$true;carried_evidence=$false;exit=$code;expected_diagnostic=$Diagnostic;log=(Pin $log);output=$dest;commands=$commandCount;completed_stages=$stageCount})
    # One record per completed case survives interruption; no completed check is replayed.
    Json (Join-Path $build "check-$Name.json") $checks[$checks.Count-1]
    return $dest
}
$summary = [ordered]@{schema='adapted-roundtrip-fixture-tests-v5';pipeline='source-derived-adapted';status='FAILED';fixture_source_compilations=0;real_client_trials=0;new_recovered_client_classes=0;old_real_pipelines_reexecuted=0;fixture_classes_executed=$false;tests=$checks;setup_commands=$setup}
try {
    $protectedPaths = @('lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/Run-AdaptedRoundtrip.ps1','fabric-mod/tools/deobfuscation/Test-AdaptedRoundtrip.ps1','fabric-mod/tools/deobfuscation/CompilationNamespaceView.java','fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java','fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java','fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java')
    foreach ($p in $protectedPaths) { $protected.Add((Pin (Join-Path $workspace $p))) }
    $protected.Add((Pin $runner)); $protected.Add((Pin $PSCommandPath))
    Json (Join-Path $build 'protected-before.json') @($protected.ToArray())
    $deps = @('asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar','asm-analysis-9.8.jar' | ForEach-Object { (Resolve-Path -LiteralPath (Join-Path (Join-Path $workspace $AsmDirectory) $_)).Path })
    $jdk = Split-Path (Split-Path $javaExe -Parent) -Parent
    $runtimeFiles = @('release','lib/modules','lib/jvm.cfg')
    if ($IsWindows) { $runtimeFiles += @(Get-ChildItem -LiteralPath (Join-Path $jdk 'bin') -Recurse -File -Filter '*.dll' | ForEach-Object { [IO.Path]::GetRelativePath($jdk,$_.FullName) }) } else { $runtimeFiles += 'lib/server/libjvm.so' }
    $jdkFiles = @($runtimeFiles | ForEach-Object { Pin (Join-Path $jdk $_) })
    $fixtureRoot = Join-Path $workspace 'decompiled/roundtrip-candidates/adapted-runner-v5/fixtures'
    $hostSource = Join-Path $fixtureRoot 'FixtureHost.java'
    $tokenSource = Join-Path $fixtureRoot 'Token.java'
    $toolNames = @('RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals','CompilationNamespaceView','RestoreCapturedFieldNames')
    $toolSources = @($toolNames | ForEach-Object { Join-Path $PSScriptRoot "$_`.java" })
    if ($ResumeFrom) {
        $prior = Load (Join-Path $ResumeFrom 'tests.json')
        foreach ($p in $prior.tests) { Need ($p.passed -and (Hash $p.log.path) -ceq $p.log.sha256) 'PRIOR_CHECK_DRIFT'; $p.carried_evidence=$true; $checks.Add($p) }
        $manifest = Load (Join-Path $ResumeFrom 'fresh-four-stage-chain.manifest.json')
        $manifest.runner_sha256 = Hash $runner
        $raw = (Load (Join-Path $ResumeFrom 'setup-paths.json')).raw
        $lookupJar = $manifest.namespace_view.input_jar.path
        $nameSpec = $manifest.stages[2].spec.path; $fieldSpec = $manifest.stages[1].spec.path
        $namespaceConfig = $manifest.stages[0].spec.path
        $summary.setup_carried = Pin (Join-Path $ResumeFrom 'tests.json')
        # A changed runner needs a separately named fresh validation; old checks remain carried.
        $positiveName = 'changed-runner-four-stage-chain'
        $manifest.input = @{kind='compiled';receipt=(Pin (Join-Path (Join-Path $ResumeFrom 'run-fresh-four-stage-chain') 'compilation-receipt.json'))}
    } else {
        $raw = Join-Path $build 'raw-candidate'; $lookupRaw = Join-Path $build 'raw-lookup'; $tools = Join-Path $build 'fixture-tools'
        $emptySource = Join-Path $build 'empty-sourcepath'; $emptyClass = Join-Path $build 'empty-classpath'
        $null = New-Item -ItemType Directory -Path $raw,$lookupRaw,$tools,$emptySource,$emptyClass
        $prefix = @('-proc:none','-implicit:none','-g:none','-encoding','UTF-8','--release','17','-sourcepath',$emptySource)
        Tool 'fixture-compile-lookup-source' $javacExe ($prefix + @('-classpath',$emptyClass,'-d',$lookupRaw,$tokenSource)); $summary.fixture_source_compilations++
        Tool 'fixture-compile-host-source' $javacExe ($prefix + @('-classpath',$lookupRaw,'-d',$raw,$hostSource)); $summary.fixture_source_compilations++
        Need ((Inventory $raw).Count -eq 2 -and (Inventory $lookupRaw).Count -eq 1) 'FIXTURE_CLASS_CLOSURE'
        $depCP = $deps -join [IO.Path]::PathSeparator
        Tool 'compile-fixed-fixture-tools' $javacExe (@('-proc:none','-implicit:none','-encoding','UTF-8','-sourcepath',$emptySource,'-cp',$depCP,'-d',$tools) + $toolSources + @((Join-Path $fixtureRoot 'BuildV5Fixtures.java')))
        $toolCP = $tools + [IO.Path]::PathSeparator + $depCP
        $union = Join-Path $build 'fixture-source-union'; $null = New-Item -ItemType Directory -Path $union
        Copy-Item -LiteralPath (Join-Path $raw 'v5temporary') -Destination $union -Recurse
        Copy-Item -LiteralPath (Join-Path $lookupRaw 'v5temporary/Token.class') -Destination (Join-Path $union 'v5temporary/Token.class')
        $expected = Join-Path $build 'independent-original'
        Tool 'build-independent-synthetic-original' $javaExe @('-cp',$toolCP,'BuildV5Fixtures',$union,$expected)
        $lookupJar = Join-Path $build 'fixture-lookup.jar'; Jar $expected $lookupJar
        $aliases = @((Inventory $expected) | ForEach-Object { $owner=$_.entry.Substring(0,$_.entry.Length-6); [ordered]@{original=$owner;temporary=$owner.Replace('v5original/','v5temporary/');originalClassSha256=$_.sha256} })
        $namespaceConfig = Join-Path $build 'namespace.json'
        $tokenRow = @((Inventory $expected) | Where-Object { $_.entry -ceq 'v5original/Token.class' })[0]
        Json $namespaceConfig ([ordered]@{schemaVersion=1;originalJarSha256=(Hash $lookupJar);aliases=$aliases;visibility=@([ordered]@{owner='v5original/Token';name='number';descriptor='()I';expectedOriginalClassSha256=$tokenRow.sha256});classEntries=@((Inventory $expected).entry)})
        $restoredRoot = Join-Path $build 'prepare-namespace'
        Tool 'prepare-synthetic-namespace-restoration' $javaExe @('-cp',$toolCP,'CompilationNamespaceView','restore','--config',$namespaceConfig,'--input',$raw,'--output',$restoredRoot,'--tool-source',(Join-Path $PSScriptRoot 'CompilationNamespaceView.java'))
        $restored = Join-Path $restoredRoot 'classes'
        $fieldSpec = Join-Path $build 'captured.tsv'; $lines = @('captured-field-names-v1')
        foreach ($r in (Inventory $restored)) { $lines += "class`t$($r.entry.Substring(0,$r.entry.Length-6))`t$($r.sha256)" }
        $captureHash = @((Inventory $restored) | Where-Object { $_.entry -ceq 'v5original/FixtureHost$Inner.class' })[0].sha256
        $lines += "field`tv5original/FixtureHost`$Inner`tthis`$0`tcapture`$host`tLv5original/FixtureHost;`t1010`t$captureHash"
        [IO.File]::WriteAllText($fieldSpec,($lines -join "`n") + "`n")
        $fieldOut = Join-Path $build 'prepare-fields'
        Tool 'prepare-synthetic-fields' $javaExe @('-cp',$toolCP,'RestoreCapturedFieldNames',$restored,$fieldSpec,$fieldOut,(Join-Path $build 'prepare-field-audit.json'))
        $nameSpec = Join-Path $build 'names.tsv'; $lines = @('synthetic-method-names-v1')
        foreach ($r in (Inventory $fieldOut)) { $lines += "class`t$($r.entry.Substring(0,$r.entry.Length-6))`t$($r.sha256)" }
        $lines += "method`tv5original/FixtureHost`tlambda`$value`$0`tlambda`$sourceBound`$0`t(I)I`t100a"
        [IO.File]::WriteAllText($nameSpec,($lines -join "`n") + "`n")
        $nameOut = Join-Path $build 'prepare-names'
        Tool 'prepare-synthetic-names' $javaExe @('-cp',$toolCP,'RestoreSyntheticMethodNames',$fieldOut,$nameSpec,$nameOut,(Join-Path $build 'prepare-name-audit.json'))
        $frameSpec = Join-Path $build 'frames.tsv'; $lines = @('# prune-dead-frame-locals-input-v1')
        foreach ($r in (Inventory $nameOut)) { $lines += "$($r.sha256)`t$($r.entry)" }
        [IO.File]::WriteAllText($frameSpec,($lines -join "`n") + "`n")
        $originalFrameSpec = Join-Path $build 'original-frames.tsv'; $lines = @('# prune-dead-frame-locals-input-v1')
        foreach ($r in (Inventory $expected)) { $lines += "$($r.sha256)`t$($r.entry)" }
        [IO.File]::WriteAllText($originalFrameSpec,($lines -join "`n") + "`n")
        $finalOriginal = Join-Path $build 'independent-original-compact'
        Tool 'prepare-original-compact-frames' $javaExe @('-cp',$toolCP,'PruneDeadFrameLocals','--input',$expected,'--expect-input',$originalFrameSpec,'--source',(Join-Path $PSScriptRoot 'PruneDeadFrameLocals.java'),'--encoding','compact','--output',$finalOriginal,'--report',(Join-Path $build 'prepare-original-frame-audit.json'))
        Need (((Load (Join-Path $build 'prepare-original-frame-audit.json')).classes | Measure-Object -Property changed_frames -Sum).Sum -gt 0) 'FIXTURE_MUST_CHANGE_FRAMES'
        $original = Join-Path $build 'fixture-original.jar'; Jar $finalOriginal $original
        $stageDefs = @(@('RestoreNamespace',$namespaceConfig),@('RestoreCapturedFieldNames',$fieldSpec),@('RestoreSyntheticMethodNames',$nameSpec),@('PruneDeadFrameLocals',$frameSpec))
        $manifest = [ordered]@{
            schema='adapted-roundtrip-manifest-v5';pipeline='source-derived-adapted';id='fresh-v5-fixture';mode='run';runner_sha256=(Hash $runner)
            java=(Pin $javaExe);javac=(Pin $javacExe);jdk_files=$jdkFiles;tool_sources=@($toolSources | ForEach-Object { Pin $_ });dependencies=@($deps | ForEach-Object { Pin $_ })
            compile_dependencies=@();sources=@((Pin $hostSource));release=17;input=@{kind='compile'};expected_classes=@((Inventory $raw).entry)
            namespace_view=@{input_jar=(Pin $lookupJar);config=(Pin $namespaceConfig);visibility_flags=@(@{owner='v5original/Token';name='number';descriptor='()I';before=4097;after=1})}
            stages=@($stageDefs | ForEach-Object { [ordered]@{name=$_[0];spec=(Pin $_[1]);derivation=(Derive $_[0] $_[1] $_[0])} });original_jar=(Pin $original)
        }
        Json (Join-Path $build 'setup-paths.json') @{raw=$raw}
        $positiveName = 'fresh-four-stage-chain'
    }
    $good = Case $positiveName $manifest $true
    $goodReceipt = Load (Join-Path $good 'receipt.json')
    Need ($goodReceipt.stages.Count -eq 4 -and $goodReceipt.final_classes.classes.Count -eq 2 -and $goodReceipt.namespace_forward.exact_visibility_flags.Count -eq 1) 'POSITIVE_CHAIN_INCOMPLETE'
    if (-not $ResumeFrom) { $summary.fixture_source_compilations++; $compiledReceipt = Join-Path $good 'compilation-receipt.json' }
    else { $compiledReceipt = $manifest.input.receipt.path }
    $manifest.input = @{kind='compiled';receipt=(Pin $compiledReceipt)}
    $null = Case 'compiled-input-four-stage-chain' $manifest $true
    $null = Case 'stale-output' $manifest $false 'REUSED_OR_STALE_OUTPUT' $good
    $bad = Clone $manifest; $bad.sources[0].sha256 = '0'*64
    $null = Case 'source-drift' $bad $false 'HASH_DRIFT'
    $bad = Clone $manifest; $bad.tool_sources[0].sha256 = '0'*64
    $null = Case 'oracle-source-drift' $bad $false 'HASH_DRIFT'
    $bad = Clone $manifest; $bad.stages[1].spec.sha256 = '0'*64
    $null = Case 'captured-spec-drift' $bad $false 'HASH_DRIFT'
    $bad = Clone $manifest; $bad.namespace_view.input_jar.sha256 = '0'*64
    $null = Case 'namespace-jar-drift' $bad $false 'HASH_DRIFT'
    $bad = Clone $manifest; $bad.stages = @($bad.stages[1],$bad.stages[0],$bad.stages[2],$bad.stages[3])
    $null = Case 'stage-order' $bad $false 'UNAUTHORIZED_OR_UNORDERED_STAGE'
    $bad = Clone $manifest; $bad.stages[2].name = 'ExecuteStageScript'
    $null = Case 'unsupported-stage' $bad $false 'UNAUTHORIZED_OR_UNORDERED_STAGE'
    $bad = Clone $manifest; $bad.stages[1].command = 'arbitrary.ps1'
    $null = Case 'arbitrary-stage-command' $bad $false 'UNAUTHORIZED_KEY'
    $bad = Clone $manifest; $bad.expected_classes = @('v5temporary/FixtureHost.class')
    $null = Case 'incomplete-emitted-class-inventory' $bad $false 'UNEXPECTED_CLASS_FULL_INVENTORY'
    $bad = Clone $manifest; $bad.Remove('namespace_view')
    $null = Case 'unpaired-namespace-restore' $bad $false 'NAMESPACE_VIEW_REQUIRED'
    $badConfig = Load $namespaceConfig; $badConfig.aliases[1].temporary = $badConfig.aliases[0].temporary
    $path = Join-Path $build 'namespace-collision.json'; Json $path $badConfig
    $bad = Clone $manifest; Rebind $bad 0 $path 'namespace-collision'
    $null = Case 'namespace-alias-collision' $bad $false 'COMMAND_FAILED: namespace-forward-view'
    $bad = Clone $manifest; $bad.namespace_view.visibility_flags[0].before = 4099; $bad.namespace_view.visibility_flags[0].after = 3
    $null = Case 'namespace-exact-flags' $bad $false 'NAMESPACE_EXACT_FLAG_GATE'
    $badConfig = Load $namespaceConfig; $badConfig.aliases[0].originalClassSha256 = '0'*64
    $path = Join-Path $build 'namespace-stale-class.json'; Json $path $badConfig
    $bad = Clone $manifest; Rebind $bad 0 $path 'namespace-class-drift'
    $null = Case 'namespace-class-hash-drift' $bad $false 'COMMAND_FAILED: namespace-forward-view'
    $fieldText = [IO.File]::ReadAllText($fieldSpec)
    $variants = @(
        @('captured-exact-flags',$fieldText.Replace("`t1010`t","`t1011`t")),
        @('captured-exact-descriptor',$fieldText.Replace("`tLv5original/FixtureHost;`t","`tLjava/lang/Object;`t")),
        @('captured-exact-owner',$fieldText.Replace("field`tv5original/FixtureHost`$Inner`t","field`tv5original/FixtureHost`t")),
        @('captured-destination-collision',$fieldText.Replace("`tcapture`$host`t","`tcollision`t")),
        @('captured-unsupported-operation',$fieldText.Replace("field`t","method`t")),
        @('captured-incomplete-class-pins',([regex]::Replace($fieldText,'(?m)^class\tv5original/FixtureHost\t[^\r\n]+\r?\n',''))),
        @('captured-stale-class-pins',([regex]::Replace($fieldText,'(?<=\t)[0-9a-f]{64}',('0'*64))))
    )
    foreach ($v in $variants) {
        $path = Join-Path $build "$($v[0]).tsv"; [IO.File]::WriteAllText($path,$v[1])
        $bad = Clone $manifest; Rebind $bad 1 $path $v[0]
        # The wrong-owner variant must preserve its rule/class SHA relation to reach owner lookup.
        if ($v[0] -ceq 'captured-exact-owner') {
            $hostHash = ([regex]::Match($fieldText,'(?m)^class\tv5original/FixtureHost\t([0-9a-f]{64})')).Groups[1].Value
            $badText = [regex]::Replace([IO.File]::ReadAllText($path),'(?m)(^field\t[^\r\n]*\t)[0-9a-f]{64}$',('${1}'+$hostHash))
            [IO.File]::WriteAllText($path,$badText)
            $bad.stages[1].spec = Pin $path
            $derive = Load $bad.stages[1].derivation.path; $derive.spec_sha256 = Hash $path
            $newD = Join-Path $build 'derive-captured-owner-final.json'; Json $newD $derive; $bad.stages[1].derivation = Pin $newD
        }
        $failedOut = Case $v[0] $bad $false 'COMMAND_FAILED: stage-2-captured-fields'
        $failed = Load (Join-Path $failedOut 'receipt.json')
        Need ($failed.stages.Count -eq 1 -and @($failed.commands | Where-Object { $_.label -match 'stage-[34]|final-' }).Count -eq 0) 'FAILED_STAGE_CONTINUED'
    }
    $bad = Clone $manifest; $bad.original_jar = Pin $lookupJar
    $null = Case 'strict-final-frame-mismatch' $bad $false 'STRICT_GATE_MISMATCH'
    $carry = @{schema='adapted-roundtrip-manifest-v5';pipeline='source-derived-adapted';id='v5-carried-fixture';mode='carry';runner_sha256=(Hash $runner);receipt=(Pin (Join-Path $good 'receipt.json'));seal=(Pin (Join-Path $good 'seal.json'))}
    $carried = Case 'sealed-receipt-import' $carry $true
    $carriedReceipt = Load (Join-Path $carried 'receipt.json')
    Need ($carriedReceipt.status -ceq 'CARRIED_ADAPTED_EVIDENCE' -and $carriedReceipt.commands.Count -eq 0) 'CARRY_EXECUTED_TOOLS'
    foreach ($p in $protected) { Need ((Hash $p.path) -ceq $p.sha256) "PROTECTED_DRIFT: $($p.path)" }
    $summary.protected_unchanged = $true
    $summary.successful_receipt = Pin (Join-Path $good 'receipt.json')
    $summary.status = 'PASS'
} catch { $summary.error = $_.Exception.Message }
$summary.fresh_checks = @($checks | Where-Object { -not $_.carried_evidence }).Count
$summary.carried_checks = @($checks | Where-Object { $_.carried_evidence }).Count
$summary.protected_after = @($protected | ForEach-Object { @{path=$_.path;before=$_.sha256;after=(Hash $_.path);unchanged=((Hash $_.path) -ceq $_.sha256)} })
Json (Join-Path $build 'tests.json') $summary
Write-Output "$($summary.status): $build"
if ($summary.status -cne 'PASS') { [Console]::Error.WriteLine($summary.error); exit 1 }
exit 0
