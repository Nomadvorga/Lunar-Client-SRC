$ErrorActionPreference = 'Stop'
$workspace = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
Set-Location $workspace
$scope = 'decompiled/roundtrip-candidates/fps-v2'
$evidence = $scope + '/evidence'
$build = 'fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2'
$sourceRel = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
$owner = $sourceRel.Substring(0, $sourceRel.Length - 5)
$baseline = 'decompiled/roundtrip-candidates/fps/sources/' + $sourceRel
$current = $scope + '/sources/' + $sourceRel
$launcher = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
function SaveJson($path, $value) {
    $value | ConvertTo-Json -Depth 40 | Set-Content -LiteralPath $path -Encoding utf8NoBOM
}
function Hash($path) {
    (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()
}
function FileRecord($path) {
    [ordered]@{ path = $path.Replace('\', '/'); sha256 = (Hash $path) }
}

# Immutable baseline sources make the preserved baseline replayable after local repairs.
$baselineSnapshot = $evidence + '/baseline-sources/' + $sourceRel
New-Item -ItemType Directory -Path (Split-Path -Parent $baselineSnapshot) -Force | Out-Null
Copy-Item -LiteralPath $baseline -Destination $baselineSnapshot
$baselineManifest = Get-Content -LiteralPath ($evidence + '/baseline-manifest.json') -Raw | ConvertFrom-Json
$baselineManifest.sourceRoot = $evidence + '/baseline-sources'
SaveJson ($evidence + '/baseline-replay-manifest.json') $baselineManifest

New-Item -ItemType Directory -Path ($evidence + '/source-snapshots') -Force | Out-Null
$baselineText = [IO.File]::ReadAllText((Join-Path $workspace $baseline))
$import = 'import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;'
$wildcard = 'import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.*;'
[IO.File]::WriteAllText((Join-Path $workspace ($evidence + '/source-snapshots/wildcard.java.txt')), $baselineText.Replace($import, $wildcard), [Text.UTF8Encoding]::new($false))
Copy-Item -LiteralPath $current -Destination ($evidence + '/source-snapshots/qualified.java.txt')

$attemptDefinitions = @(
    @{directory='baseline-01'; prefix='baseline'; manifest=($evidence + '/baseline-manifest.json'); snapshot=$baselineSnapshot; change='Unchanged first-cycle source and lookup filter, rebased into fps-v2.'},
    @{directory='hud-filter-02'; prefix='hud-filter'; manifest=($evidence + '/hud-filter-manifest.json'); snapshot=$baselineSnapshot; change='Hide exactly the unrelated HUD import-package collision class; source unchanged.'},
    @{directory='wildcard-import-03'; prefix='wildcard-import'; manifest=($evidence + '/hud-filter-manifest.json'); snapshot=($evidence + '/source-snapshots/wildcard.java.txt'); change='Rejected experiment: on-demand settings import still resolves through the required Boolean option class.'},
    @{directory='qualified-type-04'; prefix='qualified-type'; manifest='fabric-mod/tools/deobfuscation/roundtrip-batches/fps-v2.json'; snapshot=($evidence + '/source-snapshots/qualified.java.txt'); change='Retained: remove the failed single-type settings import; spell its exact bytecode parameter type in the existing method.'},
    @{directory='baseline-replay-05'; prefix='baseline-replay'; manifest=($evidence + '/baseline-replay-manifest.json'); snapshot=$baselineSnapshot; change='Reproduce the original ten-error baseline from its immutable source snapshot, using the fps-v2 reproducer.'}
)
$attempts = foreach ($a in $attemptDefinitions) {
    $dir = $build + '/' + $a.directory
    $r = Get-Content -LiteralPath ($dir + '/report.json') -Raw | ConvertFrom-Json
    $sourceInput = @($r.inputs | Where-Object { $_.path.EndsWith($sourceRel) })[0]
    if ((Hash $a.snapshot) -ne $sourceInput.sha256) { throw ('Source snapshot mismatch: ' + $a.directory) }
    $manifestInput = $r.inputs[0]
    if ((Hash $a.manifest) -ne $manifestInput.sha256) { throw ('Manifest snapshot mismatch: ' + $a.directory) }
    $log = [IO.File]::ReadAllText((Join-Path $workspace ($dir + '/compile.log')))
    $errors = [regex]::Matches($log, '(?m)^.*\.java:\d+: error:').Count
    $diagnostics = @([regex]::Matches($log, '(?ms)^D:[^\r\n]*\.java:(?<line>\d+): error: (?<text>.*?)(?=^D:[^\r\n]*\.java:\d+: error:|^\d+ errors?\r?$)') | ForEach-Object {
        [ordered]@{line=[int]$_.Groups['line'].Value; exactText=$_.Groups['text'].Value.TrimEnd()}
    })
    foreach ($name in @('compiler.args', 'compiler-worker.args', 'javac-version.log', 'compiler-worker-build.log')) {
        Copy-Item -LiteralPath ($dir + '/' + $name) -Destination ($evidence + '/' + $a.prefix + '-' + $name)
    }
    [ordered]@{
        attempt=$a.directory; change=$a.change; proofDirectory=$dir
        command=@($launcher,'-Xmx768m','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','--workspace-root','.', '--manifest',$manifestInput.path,'--output',$dir,'--javac',$javac,'--timeout-seconds','180')
        manifestSnapshot=$a.manifest
        workingDirectory=$workspace.Replace('\','/'); coordinatorExit=1
        status=$r.status; compilerVersion=$r.compiler_version; compileExit=$r.compile_exit; errorCount=$errors
        generatedClassEntries=@($r.generated_class_entries); emittedClassCount=@($r.generated_class_entries).Count
        verificationExecuted=$false; comparedClassCount=0; matchedClassCount=0
        selected=@([ordered]@{entry=($owner+'.class'); status='NOT_COMPILED'; originalSha256='592ae2bb2c161e73eb61b13353e02e08ee980d104a3ab1ae13b774adcc3cdb61'; sourceSha256=$sourceInput.sha256; sourceSnapshot=$a.snapshot; recompiledSha256=$null; differences=$null})
        diagnostics=$diagnostics
        compilerCommand=@($r.compiler_command)
        javacArguments=([IO.File]::ReadAllText((Join-Path $workspace ($dir + '/compiler-worker.args'))).Split([char]0))
        inputs=@($r.inputs)
        proofHashes=@((FileRecord ($dir + '/report.json')), (FileRecord ($dir + '/compile.log')), (FileRecord ($dir + '/compiler.args')), (FileRecord ($dir + '/compiler-worker.args')))
    }
}
$currentAttempt = @($attempts | Where-Object { $_.attempt -eq 'qualified-type-04' })[0]

$jar = [IO.Compression.ZipFile]::OpenRead((Join-Path $workspace 'lunar-original.jar'))
try {
    $classes = @($jar.Entries | Where-Object { $_.FullName.EndsWith('.class') } | ForEach-Object FullName | Sort-Object -Unique)
    $entryNames = @(
        ($owner + '.class'),
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class',
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class',
        'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class',
        'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class',
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class',
        'com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/RRHICHRIRRRCORIIIOICHIOIROCCRO.class',
        'com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class',
        'com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class',
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class',
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC.class',
        'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO.class'
    )
    $entryProof = foreach ($n in $entryNames) {
        $e = $jar.GetEntry($n)
        if ($null -eq $e) { throw ('Missing original entry: ' + $n) }
        $stream = $e.Open()
        try {
            [ordered]@{entry=$n; length=$e.Length; sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant()}
        } finally { $stream.Dispose() }
    }
    $archiveCounts = [ordered]@{zipEntryCount=$jar.Entries.Count; uniqueOriginalClassCount=$classes.Count; selectedOriginalClassCount=1; unselectedOriginalClassCount=($classes.Count-1); originalOnlyCountRelativeToEmittedClasses=$classes.Count; verifierOriginalOnlyCount=$null; explanation='Verifier did not run. These are exact ZIP set counts: zero emitted classes, one intended selected original. The giant names list is omitted.'}
} finally { $jar.Dispose() }
SaveJson ($evidence + '/original-entry-hashes.json') $entryProof

# Keep the exact inherited implementation, delegate, and overload evidence compact.
$superLines = Get-Content -LiteralPath ($build + '/inspection/superclass-javap.txt')
$blocks = [Collections.Generic.List[string]]::new()
foreach ($line in $superLines[0..9]) { $blocks.Add($line) }
for ($i=0; $i -lt $superLines.Count; $i++) {
    if ($superLines[$i] -match '^  public .* (RRHOIIORCCIIIOHRICCCOIRCCORIII|HRCHIIOIOHCCICORIOHHCRROCCOHIH)\(\);' -or $superLines[$i] -match '^  public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC\(com\.moonsworth\.lunar\.client\.OHICCRROROHOORIOHHOIHIHHIRCOHC\.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO\);') {
        $blocks.Add('')
        $blocks.Add($superLines[$i])
        $j=$i+1
        while ($j -lt $superLines.Count -and $superLines[$j] -notmatch '^  (public|protected|private) ' -and $superLines[$j] -ne '}') { $blocks.Add($superLines[$j]); $j++ }
    }
}
$blocks | Set-Content -LiteralPath ($evidence + '/superclass-relevant-jdk17-javap.txt') -Encoding utf8NoBOM

$preserved = @(
    @{original='fabric-mod/tools/deobfuscation/roundtrip-batches/fps.json'; copy=($evidence+'/prior/manifest.json')},
    @{original='fabric-mod/docs/deobfuscation/roundtrip/fps.md'; copy=($evidence+'/prior/fps.md')},
    @{original='decompiled/roundtrip-candidates/fps/reproduce.ps1'; copy=($evidence+'/prior/reproduce.ps1')},
    @{original=$baseline; copy=$baselineSnapshot}
)
foreach ($p in Get-ChildItem -LiteralPath 'decompiled/roundtrip-candidates/fps/evidence' -File) {
    $preserved += @{original=('decompiled/roundtrip-candidates/fps/evidence/'+$p.Name); copy=($evidence+'/prior/'+$p.Name)}
}
$preservation = foreach ($p in $preserved) {
    $same=(Hash $p.original) -eq (Hash $p.copy)
    if (-not $same) { throw ('First-cycle artifact mismatch: '+$p.original) }
    [ordered]@{path=$p.original; preservedCopy=$p.copy; sha256=(Hash $p.original); identical=$same}
}

$api = [ordered]@{
    implementationOwner='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
    name='RRHOIIORCCIIIOHRICCCOIRCCORIII'
    descriptor='()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;'
    implementationFlags='0x1001 ACC_PUBLIC | ACC_SYNTHETIC'
    interfaceOwner='com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/RRHICHRIRRRCORIIIOICHIOIROCCRO'
    interfaceFlags='0x0401 ACC_PUBLIC | ACC_ABSTRACT'
    exactImplementation=@('0: aload_0','1: invokevirtual #207 HRCHIIOIOHCCICORIOHHCRROCCOHIH()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;','4: areturn')
    delegateName='HRCHIIOIOHCCICORIOHHCRROCCOHIH'
    delegateDescriptor='()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;'
    delegateFlags='0x0001 ACC_PUBLIC'
    fpsReferencesEitherMethod=$false
    noOverrideAdded='The original FPS owner has four methods and no RRHOIIORCCIIIOHRICCCOIRCCORIII method. No FPS call can be redirected to the delegate. Adding an override or changing class abstractness would change the original owner.'
}
SaveJson ($evidence + '/synthetic-blocker.json') $api

$evidenceRecord = [ordered]@{
    schema='roundtrip-agent-recovery-cycle-v2'; id='fps-v2'; status='COMPILE_FAILED'; currentAttempt='qualified-type-04'
    currentManifest=(FileRecord 'fabric-mod/tools/deobfuscation/roundtrip-batches/fps-v2.json')
    baselineManifest=(FileRecord ($evidence+'/baseline-manifest.json'))
    baselineReplayManifest=(FileRecord ($evidence+'/baseline-replay-manifest.json'))
    originalArchive=(FileRecord 'lunar-original.jar'); archiveCounts=$archiveCounts
    source=(FileRecord $current); priorSource=(FileRecord $baseline); selectedRawSource=(FileRecord ('decompiled/render-complete/raw/'+$sourceRel))
    sourceChanges=[ordered]@{retained='Remove one single-type import and fully qualify only its existing settings parameter with the exact original descriptor type.'; justification='Original FPS javap: public settings method descriptor at lines 203-205; constant-pool class #10 and Methodref #30. No statements, inheritance, lambda, modifiers, field types, or method inventory changed.'; effect='After the HUD filter, 4 diagnostics become 3 by removing the duplicate failed import. The underlying settings type is still unresolved; this is not type-resolution or equivalence progress.'; rejected='On-demand settings import produced the same four diagnostics; snapshot and complete log retained.'}
    hiddenClasspathClasses=[ordered]@{
        retainedFromFirstCycle=[ordered]@{name='com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'; reason='Real source-package ancestor class; original selected FPS contains no reference to that type.'}
        added=[ordered]@{name='com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'; entrySha256='92531e745361ef5b4882c3f6a8b9418cd07bf03ed0b52296fdc6b278cd269332'; entrySize=837; reason='Original command abstraction blocks all three HUD package imports in baseline diagnostics. FPS has no superclass/interface/field/method descriptor, Class constant, or instruction targeting this command abstraction. The superclass has an unrelated overload accepting it; FPS uses the distinct original RHRIIIOICIOOICOHOIHHIIRORHORIR,Object overload (original CP32, PC57). Resolving that unused command overload type is unnecessary for the selected source. Removing only this lookup entry eliminates six diagnostics with unchanged source.'}
        explicitlyNotHidden=[ordered]@{name='com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'; entrySha256='c104217d2c40a7942950426ad64083f150c73e9668f30b60562a473d0714c1ea'; reason='This Boolean option class blocks the settings-group package, but its actual type is REQUIRED by the owned field descriptor, new instruction, constructor call, and reverseOrder accessor (original CP9, CP24, CP28, CP29). Hiding it is outside the permitted unused-type exception.'}
        classfileBytesRewritten=$false; originalJarBytesPreserved=$true
    }
    attempts=@($attempts)
    currentSelected=$currentAttempt.selected
    remainingSyntheticBlocker=$api
    otherRemainingBlockers=@('Exact settings-group parameter type cannot resolve through the required Boolean option class/package collision.', 'javac also emits the generic void-versus-T return diagnostic while the parameter remains unresolved; independence is not established.')
    verifier=[ordered]@{path='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'; sha256=(Hash 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'); policy='resolved-class-structure-v1'; modified=$false; executed=$false; comparedClassCount=0; reason='All attempts exited compilation with zero emitted classes. Every emitted class set is empty; no comparison is claimed and null differences means unmeasured.'}
    tools=@((FileRecord 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'), (FileRecord 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'), (FileRecord 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'), (FileRecord $launcher), (FileRecord $javac), (FileRecord $javap), (FileRecord 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'))
    dependencies=@((FileRecord 'lunar-original.jar'), (FileRecord 'fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar'))
    inspectionCommands=@(
        @($javap,'-J-Xmx768m','-p','-v','-c','-s','-classpath','lunar-original.jar',$owner.Replace('/','.')),
        @($javap,'-J-Xmx768m','-p','-v','-c','-s','-classpath','lunar-original.jar','com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'),
        @($javap,'-J-Xmx768m','-p','-v','-c','-s','-classpath','lunar-original.jar','com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.RRHICHRIRRRCORIIIOICHIOIROCCRO'),
        @($javap,'-J-Xmx768m','-p','-s','-classpath','lunar-original.jar','com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC'),
        @($javap,'-J-Xmx768m','-p','-s','-classpath','lunar-original.jar','com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO')
    )
    originalEntryHashes=($evidence+'/original-entry-hashes.json')
    firstCyclePreservation=@($preservation)
    limits=@('Not a structural, source-text, behavioral, or whole-client match.','Original FPS callback CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Z)Ljava/lang/String; has flags 0x1002 ACC_PRIVATE|ACC_SYNTHETIC. CFR lambda identity/metadata remain unmeasured.','No new FPS methods, source stubs, dependency replacements, byte/frame patches, remapping, shared-tool edits, Gradle, Git, downloads, nested agents, or target class execution.','Giant original_only names omitted; exact archive and set counts retained.')
}
SaveJson ($evidence + '/evidence.json') $evidenceRecord
SaveJson ($evidence + '/strict-comparison.json') ([ordered]@{schema='roundtrip-agent-strict-comparison-v2'; id='fps-v2'; status='NOT_RUN_COMPILE_BLOCKED'; originalJarSha256=(Hash 'lunar-original.jar'); archiveCounts=$archiveCounts; selected=$currentAttempt.selected; selectedOriginalClassCount=1; emittedClassCount=0; comparedClassCount=0; matchedClassCount=0; differences=$null; verifier=$evidenceRecord.verifier; blockers=$evidenceRecord.otherRemainingBlockers; syntheticBlocker=$api})
Write-Output ('Evidence collected: ' + $attempts.Count + ' attempts; current errors=' + $currentAttempt.errorCount + '; generated=' + $currentAttempt.emittedClassCount)
