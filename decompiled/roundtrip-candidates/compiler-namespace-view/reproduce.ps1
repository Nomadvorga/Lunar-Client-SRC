param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run='run-01')
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $workspace
$scope='decompiled/roundtrip-candidates/compiler-namespace-view'
$build='fabric-mod/build/deobfuscation/compiler-namespace-view/'+$Run
$evidence=$scope+'/evidence/'+$Run
$prior='decompiled/roundtrip-candidates/fps-v2/alias-experiment'
$priorBuild='fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/alias-experiment/alias-run-01'
$source='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
function Abs([string]$p){[IO.Path]::GetFullPath((Join-Path $workspace $p))}
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$p){[ordered]@{path=$p.Replace('\','/');sha256=(Hash $p);bytes=(Get-Item -LiteralPath $p).Length}}
function Save([string]$p,$v){if(Test-Path -LiteralPath $p){throw ('Refusing existing evidence '+$p)};[IO.File]::WriteAllText((Abs $p),($v|ConvertTo-Json -Depth 80)+"`n",[Text.UTF8Encoding]::new($false))}
foreach($p in @($build,$evidence)){if(Test-Path -LiteralPath $p){throw ('Fresh run required; existing path '+$p)}}
New-Item -ItemType Directory -Path $build,$evidence -Force|Out-Null
$protected=@('lunar-original.jar',$oracle)+@(Get-ChildItem -LiteralPath $prior -Recurse -File|ForEach-Object FullName)
$before=@($protected|ForEach-Object{Record $_})
Save ($evidence+'/protected-before.json') $before
if((Hash 'lunar-original.jar') -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Pinned original JAR mismatch'}
if((Hash $oracle) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Pinned unchanged strict oracle mismatch'}
$depSource=Get-Content -LiteralPath ($prior+'/evidence/dependencies.json') -Raw|ConvertFrom-Json
$depDir=$scope+'/dependencies'
New-Item -ItemType Directory -Path $depDir -Force|Out-Null
$deps=@(foreach($d in $depSource){
    if((Hash $d.copy) -ne $d.sha256){throw 'Prior cached dependency drift'}
    $dest=$depDir+'/'+[IO.Path]::GetFileName($d.copy)
    if(Test-Path -LiteralPath $dest){if((Hash $dest) -ne $d.sha256){throw 'Owned dependency drift'}}else{Copy-Item -LiteralPath $d.copy -Destination $dest}
    [ordered]@{localSource=(Record $d.copy);ownedCopy=(Record $dest);downloaded=$false;identical=((Hash $dest) -eq $d.sha256)}
})
Save ($evidence+'/dependencies.json') $deps
function Stage([string]$id,[string]$exe,[string[]]$arguments,[string[]]$inputs,[int[]]$allowed=@(0)){
    Save ($evidence+'/'+$id+'-command.json') ([ordered]@{executable=(Record $exe);workingDirectory=$workspace;arguments=@($arguments);inputs=@($inputs|ForEach-Object{Record $_})})
    $psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=$exe;$psi.WorkingDirectory=$workspace;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
    foreach($arg in $arguments){$psi.ArgumentList.Add($arg)}
    $p=[Diagnostics.Process]::new();$p.StartInfo=$psi;$watch=[Diagnostics.Stopwatch]::StartNew()
    if(-not $p.Start()){throw 'Failed to start process'}
    $out=$p.StandardOutput.ReadToEndAsync();$err=$p.StandardError.ReadToEndAsync()
    if(-not $p.WaitForExit(240000)){$p.Kill($true);$p.WaitForExit();throw ('Timed out '+$id)}
    $stdout=$out.GetAwaiter().GetResult();$stderr=$err.GetAwaiter().GetResult();$watch.Stop()
    [IO.File]::WriteAllText((Abs ($evidence+'/'+$id+'-stdout.log')),$stdout,[Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText((Abs ($evidence+'/'+$id+'-stderr.log')),$stderr,[Text.UTF8Encoding]::new($false))
    Save ($evidence+'/'+$id+'-result.json') ([ordered]@{exitCode=$p.ExitCode;elapsedMilliseconds=$watch.ElapsedMilliseconds;stdout=(Record ($evidence+'/'+$id+'-stdout.log'));stderr=(Record ($evidence+'/'+$id+'-stderr.log'))})
    Write-Host ($id+': exit '+$p.ExitCode)
    if($p.ExitCode -notin $allowed){throw ('Failed '+$id+': '+$stderr)}
}
$asm=(@($deps|ForEach-Object{Abs $_.ownedCopy.path}) -join [IO.Path]::PathSeparator)
$toolClasses=$build+'/tool-classes';$testClasses=$build+'/test-classes';$fixtureClasses=$build+'/fixture-classes'
New-Item -ItemType Directory -Path $toolClasses,$testClasses,$fixtureClasses -Force|Out-Null
Stage '01-compile-tool' $javac @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',$asm,'-d',(Abs $toolClasses),(Abs $source)) (@($source)+@($deps|ForEach-Object{$_.ownedCopy.path}))
$toolCp=(Abs $toolClasses)+[IO.Path]::PathSeparator+$asm
$fixtureSources=@(Get-ChildItem -LiteralPath ($scope+'/fixtures') -Recurse -File -Filter '*.java'|ForEach-Object FullName)
Stage '02-compile-fixtures' $javac (@('-J-Xmx256m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-d',(Abs $fixtureClasses))+$fixtureSources) $fixtureSources
$testSource=$scope+'/tools/NamespaceViewTest.java'
Stage '03-compile-tests' $javac @('-J-Xmx256m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',$toolCp,'-d',(Abs $testClasses),(Abs $testSource)) @($testSource,$source)
$testCp=(Abs $testClasses)+[IO.Path]::PathSeparator+$toolCp
Stage '04-offline-tests' $java @('-Xmx768m','-cp',$testCp,'NamespaceViewTest',(Abs ($build+'/tests')),(Abs $source),(Abs $fixtureClasses)) @($source,$testSource)
Copy-Item -LiteralPath ($build+'/tests/test-results.json') -Destination ($evidence+'/test-results.json')

# Read-only bounded real trial: three definitions transformed; all ZIP entries hashed/audited.
# The raw FPS class and successful source are reused, never recompiled or overwritten.
$option='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$base='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$fps='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$raw=$priorBuild+'/raw-classes-02'
$successful=$prior+'/experiments/02/sources/'+$fps+'.java'
$rawFiles=@(Get-ChildItem -LiteralPath $raw -Recurse -File -Filter '*.class'|ForEach-Object FullName)
if($rawFiles.Count -ne 1 -or (Hash $rawFiles[0]) -ne '428dfca5992b30e3f898a59345442479ef3df311857fa303ec92eae48a3f397d' -or (Hash $successful) -ne '15704515d71133bd5f3f468302b7f518ed2a5a7901866f5d03fb737eef8faac3'){throw 'Read-only successful FPS inputs drifted'}
$realHashes=@{}
$zip=[IO.Compression.ZipFile]::OpenRead((Abs 'lunar-original.jar'))
try{foreach($owner in @($option,$base,$fps)){$stream=$zip.GetEntry($owner+'.class').Open();try{$sha=[Security.Cryptography.SHA256]::Create();$realHashes[$owner]=[Convert]::ToHexString($sha.ComputeHash($stream)).ToLowerInvariant()}finally{$stream.Dispose();$sha.Dispose()}}}finally{$zip.Dispose()}
$spec=[ordered]@{schemaVersion=1;originalJarSha256=(Hash 'lunar-original.jar');aliases=@([ordered]@{original=$option;temporary='recovery/compileview/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';originalClassSha256=$realHashes[$option]});visibility=@([ordered]@{owner=$base;name='RRHOIIORCCIIIOHRICCCOIRCCORIII';descriptor='()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;';expectedOriginalClassSha256=$realHashes[$base]});classEntries=@(($option+'.class'),($base+'.class'),($fps+'.class'))}
$realConfig=$evidence+'/real-config.json';Save $realConfig $spec
Stage '05-bounded-real-view' $java @('-Xmx768m','-cp',$toolCp,'CompilationNamespaceView','build-view','--config',(Abs $realConfig),'--input',(Abs 'lunar-original.jar'),'--output',(Abs ($build+'/real-view')),'--tool-source',(Abs $source)) @($source,$realConfig,'lunar-original.jar')
Stage '06-restore-real-generated' $java @('-Xmx768m','-cp',$toolCp,'CompilationNamespaceView','restore','--config',(Abs $realConfig),'--input',(Abs $raw),'--output',(Abs ($build+'/real-restored')),'--tool-source',(Abs $source)) (@($source,$realConfig,$successful)+$rawFiles)
$restored=$build+'/real-restored/classes';$restoredFiles=@(Get-ChildItem -LiteralPath $restored -Recurse -File -Filter '*.class'|ForEach-Object FullName)
foreach($kind in @('raw','restored')){
    $dir=if($kind -eq 'raw'){$raw}else{$restored}
    $full=$build+'/'+$kind+'-strict-full.json'
    $classInputs=if($kind -eq 'raw'){$rawFiles}else{$restoredFiles}
    Stage ('07-strict-'+$kind) $java @('-Xmx768m',(Abs $oracle),'--original',(Abs 'lunar-original.jar'),'--recompiled',(Abs $dir),'--output',(Abs $full)) (@($oracle,'lunar-original.jar')+$classInputs) @(0,1)
    $report=Get-Content -LiteralPath $full -Raw|ConvertFrom-Json
    if($report.selected -ne @($classInputs).Count){throw 'Strict oracle did not select every generated class'}
    $report.PSObject.Properties.Remove('original_only');$report|Add-Member -NotePropertyName original_only_list_omitted -NotePropertyValue $true
    Save ($evidence+'/'+$kind+'-strict.json') $report
}
foreach($stage in @('real-view','real-restored')){
    New-Item -ItemType Directory -Path ($evidence+'/'+$stage) -Force|Out-Null
    foreach($name in @('summary.json','artifacts.json')){Copy-Item -LiteralPath ($build+'/'+$stage+'/'+$name) -Destination ($evidence+'/'+$stage+'/'+$name)}
    if($stage -eq 'real-restored'){Copy-Item -LiteralPath ($build+'/'+$stage+'/audit.jsonl') -Destination ($evidence+'/'+$stage+'/audit.jsonl')}
    else{
        $selected=@(Get-Content -LiteralPath ($build+'/'+$stage+'/audit.jsonl')|ForEach-Object{$v=$_|ConvertFrom-Json;if($v.status -eq 'TRANSFORMED'){$v}})
        Save ($evidence+'/'+$stage+'/selected-entry-audit.json') $selected
    }
}
$after=@(foreach($r in $before){$h=Hash $r.path;if($h -ne $r.sha256){throw ('Protected input changed '+$r.path)};[ordered]@{path=$r.path;beforeSha256=$r.sha256;afterSha256=$h;unchanged=$true}})
Save ($evidence+'/preservation.json') $after
$restoredStrict=Get-Content -LiteralPath ($evidence+'/restored-strict.json') -Raw|ConvertFrom-Json
$testResults=Get-Content -LiteralPath ($evidence+'/test-results.json') -Raw|ConvertFrom-Json
$viewSummary=Get-Content -LiteralPath ($build+'/real-view/summary.json') -Raw|ConvertFrom-Json
Save ($evidence+'/summary.json') ([ordered]@{schema='compiler-namespace-view-proof-v1';status='TOOL_TESTED_REAL_RESTORE_STRICT_MISMATCH';testsPassed=$testResults.passed;testsSkipped=$testResults.skipped;realViewTransformedClasses=$viewSummary.classEntries;realViewOmittedClasses=$viewSummary.omittedClassEntries;allJarEntriesAudited=$true;realSourceRecompiled=$false;successfulPriorSource=(Record $successful);rawGenerated=@($rawFiles|ForEach-Object{Record $_});restoredGenerated=@($restoredFiles|ForEach-Object{Record $_});strictSelected=$restoredStrict.selected;strictMatched=$restoredStrict.matched;strictMismatched=$restoredStrict.mismatched;strictUnresolved=$restoredStrict.unresolved;ordinarySourceOnlyMatch=$false;runtimeClaim=$false;protectedArtifacts=$after.Count;oracle=(Record $oracle);toolSource=(Record $source);reproduction=(Record ($scope+'/reproduce.ps1'));build=$build;scope='Bounded original view: Option + base + FPS; inverse restoration and unchanged strict comparison cover EVERY reused generated class (one FPS class). All other original classes are omitted and audited; this subset is not claimed to compile the FPS source on its own.'})
Save ($evidence+'/build-artifact-inventory.json') @(Get-ChildItem -LiteralPath $build -Recurse -File|ForEach-Object{Record $_.FullName})
Save ($evidence+'/artifact-inventory.json') @(Get-ChildItem -LiteralPath $scope -Recurse -File|Where-Object{$_.FullName -ne (Abs ($evidence+'/artifact-inventory.json'))}|ForEach-Object{Record $_.FullName})
Write-Output ('Completed '+$evidence+'/summary.json')
