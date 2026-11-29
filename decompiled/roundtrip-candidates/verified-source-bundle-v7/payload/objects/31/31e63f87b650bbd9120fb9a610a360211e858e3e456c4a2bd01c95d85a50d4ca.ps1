$ErrorActionPreference='Stop'
Set-StrictMode -Version Latest
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$ev=Join-Path $PSScriptRoot 'evidence'
$build=Join-Path $root 'fabric-mod/build/render-composite-v6-trial-01'
$old='decompiled/roundtrip-candidates/render-input-v5'
$gui='com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$owner=$gui+'/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$toolDir=Join-Path $root 'fabric-mod/build/render-input-v5-recovery/offline-tools'
$deps=@('decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-commons-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar','C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar')
$targetDeps=@('decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/fastutil-8.5.15.jar')
$view='fabric-mod/build/deobfuscation/roundtrip-agent-render-input-v4/namespace-view/view.jar'
$toolSources=@('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/CompilationNamespaceView.java','fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java','fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java','decompiled/roundtrip-candidates/fps-v3/tools/MethodNameProvenance.java')
function Abs([string]$p){if([IO.Path]::IsPathRooted($p)){$p}else{Join-Path $root $p}}
function Rel([string]$p){[IO.Path]::GetRelativePath($root,(Abs $p)).Replace('\','/')}
function Hash([string]$p){(Get-FileHash -LiteralPath (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function Pin([string]$p){[ordered]@{path=(Rel $p);sha256=(Hash $p);bytes=(Get-Item -LiteralPath (Abs $p)).Length}}
function Save([string]$name,$o){$p=Join-Path $ev $name;if(Test-Path -LiteralPath $p){throw "Refuse overwrite: $name"};[IO.File]::WriteAllText($p,($o|ConvertTo-Json -Depth 100),[Text.UTF8Encoding]::new($false))}
function Classes([string]$dir){,@(Get-ChildItem -LiteralPath $dir -Recurse -File -Filter '*.class'|Sort-Object FullName|ForEach-Object FullName)}
function Stage([string]$id,[string]$exe,[string[]]$argv,[string[]]$inputs,[int[]]$allowed=@(0)){
 if((Test-Path -LiteralPath (Join-Path $ev "$id-command.json")) -or (Test-Path -LiteralPath (Join-Path $ev "$id-result.json"))){throw "Refuse repeated or uncertain stage: $id"}
 $pins=@(@($inputs)+@($toolClassPaths)|Sort-Object -Unique|ForEach-Object {Pin $_})
 Save "$id-command.json" ([ordered]@{workingDirectory='repository root';executable=$exe;executableSha256=(Hash $exe);arguments=$argv;inputs=$pins;hypothesis=(Pin (Join-Path $PSScriptRoot 'HYPOTHESES.md'));script=(Pin $PSCommandPath);targetClassesLoaded=$false})
 $psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=$exe;$psi.WorkingDirectory=$root;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
 foreach($a in $argv){$psi.ArgumentList.Add($a)}
 $p=[Diagnostics.Process]::new();$p.StartInfo=$psi;$clock=[Diagnostics.Stopwatch]::StartNew()
 if(-not $p.Start()){throw "Failed to start $id"}
 $stdout=$p.StandardOutput.ReadToEndAsync();$stderr=$p.StandardError.ReadToEndAsync();$timeout=-not $p.WaitForExit(120000)
 if($timeout){$p.Kill($true);$p.WaitForExit()}
 [IO.File]::WriteAllText((Join-Path $ev "$id-stdout.log"),$stdout.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
 [IO.File]::WriteAllText((Join-Path $ev "$id-stderr.log"),$stderr.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));$clock.Stop()
 Save "$id-result.json" ([ordered]@{exitCode=$p.ExitCode;timedOut=$timeout;elapsedMilliseconds=$clock.ElapsedMilliseconds;stdout=(Pin (Join-Path $ev "$id-stdout.log"));stderr=(Pin (Join-Path $ev "$id-stderr.log"))})
 foreach($r in $pins){if((Hash $r.path) -cne $r.sha256){throw "Input drift in $id : $($r.path)"}}
 Write-Host "$id exit $($p.ExitCode)"
 if($timeout -or $p.ExitCode -notin $allowed){throw "Failed stage $id; all diagnostics and partial outputs retained"}
 return [int]$p.ExitCode
}
if(Test-Path -LiteralPath $build){throw 'New compiler experiment refuses replay'}
if(-not(Test-Path -LiteralPath (Join-Path $ev 'analysis-complete.json'))){throw 'Mandatory analysis not complete'}
$initial=Get-Content -LiteralPath (Join-Path $ev 'protected-before.json') -Raw|ConvertFrom-Json
foreach($r in $initial){if((Hash $r.path) -cne $r.sha256){throw "Protected input drift: $($r.path)"}}
$toolClassPaths=Classes $toolDir
$oldOutputManifest=Get-Content -LiteralPath (Abs "$old/evidence/build-output-manifest.json") -Raw|ConvertFrom-Json
$toolCarry=@()
foreach($t in $toolClassPaths){$rp=Rel $t;$m=@($oldOutputManifest|Where-Object {$_.path -ceq $rp});if($m.Count -ne 1 -or (Hash $t) -cne $m[0].sha256){throw "Unbound existing tool class: $rp"};$toolCarry+=Pin $t}
Save 'trial-01-additional-protected-before.json' @(@($toolClassPaths)+$toolSources|Sort-Object -Unique|ForEach-Object {Pin $_})
Save 'trial-01-tool-no-replay-receipt.json' ([ordered]@{historicalManifest=(Pin "$old/evidence/build-output-manifest.json");historicalArchive=(Pin "$old/evidence/all-build-outputs.zip");historicalBootstrapCommand=(Pin "$old/evidence/offline-tools-compile-command.json");historicalBootstrapResult=(Pin "$old/evidence/offline-tools-compile-result.json");toolClasses=$toolCarry;newToolCompiles=0;historicalToolsRebuilt=$false;targetLoading=$false})
$sourceOld=Abs "$old/sources/$owner.java"
$source=Join-Path $PSScriptRoot "sources/$owner.java"
$text=[IO.File]::ReadAllText($sourceOld)
$replacements=@(
 @('List<C> arrayList = new ArrayList<C>();','ArrayList<C> arrayList = new ArrayList<C>();'),
 @('arrayList.add((C)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);','((List<C>) arrayList).add((C)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);'),
 @('arrayList.addAll(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(','((List<C>) arrayList).addAll(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(')
)
foreach($pair in $replacements){if(([regex]::Matches($text,[regex]::Escape($pair[0]))).Count -ne 1){throw "Unexpected source anchor: $($pair[0])"};$text=$text.Replace($pair[0],$pair[1])}
[void][IO.Directory]::CreateDirectory((Split-Path $source));[IO.File]::WriteAllText($source,$text,[Text.UTF8Encoding]::new($false))
Save 'trial-01-source-change.json' ([ordered]@{hypothesis='H1';priorSource=(Pin $sourceOld);newSource=(Pin $source);replacements=$replacements;onlySelectedOwner=$owner;compilerTrialsAuthorizedByHypothesis=1})
$classes=Join-Path $build 'classes';$empty=Join-Path $build 'empty-sourcepath';[void][IO.Directory]::CreateDirectory($classes);[void][IO.Directory]::CreateDirectory($empty)
$compiledSource=Join-Path $build "source/$owner.java";[void][IO.Directory]::CreateDirectory((Split-Path $compiledSource));[IO.File]::Copy($source,$compiledSource,$false)
[IO.File]::Copy($source,(Join-Path $ev 'trial-01-source.java.txt'),$false)
$cp=$toolDir+[IO.Path]::PathSeparator+(@($deps|ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator)
$targetCp=(@((Abs $view))+@($targetDeps|ForEach-Object {Abs $_})) -join [IO.Path]::PathSeparator
$ce=Stage 'trial-01-compile' $javac @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',$empty,'-classpath',$targetCp,'-d',$classes,$compiledSource) (@($compiledSource,$view)+$targetDeps) @(0,1)
$emitted=Classes $classes
Save 'trial-01-source-closure.json' ([ordered]@{compileExitCode=$ce;explicitSourceOwners=@($owner);source=(Pin $source);allEmittedClasses=@($emitted|ForEach-Object {Pin $_});nestedAnonymousSyntheticClassEntries=@($emitted|Where-Object {$_ -match '\$'}|ForEach-Object {Pin $_});allEmittedSelected=$true;ordinary=$false;sourcepath='explicit empty directory';implicitCompilation=$false;dependenciesAreRecoveredSourceGains=$false})
if($ce -ne 0){throw 'Compilation failure retained; no second trial or silent subset'}
if($emitted.Count -ne 1 -or [IO.Path]::GetRelativePath($classes,$emitted[0]).Replace('\','/') -cne "$owner.class"){throw 'Unexpected complete source closure; all outputs retained'}
$config=Join-Path $ev 'historical-receipts/namespace.json'
$restored=Join-Path $build 'restored'
[void](Stage 'trial-01-inverse-types' $java @('-Xmx768m','-classpath',$cp,'CompilationNamespaceView','restore','--config',$config,'--input',$classes,'--output',$restored,'--tool-source',(Abs $toolSources[1])) (@($config,$toolSources[1])+$emitted+$deps))
$restoredClasses=Join-Path $restored 'classes'
$mapping=Join-Path $PSScriptRoot 'trial-01-synthetic-method-names.tsv'
$rules=@(Get-Content -LiteralPath (Abs "$old/composite-trial-01-synthetic-method-names.tsv")|Where-Object {$_.StartsWith("method`t$owner`t")})
if($rules.Count -ne 5){throw 'Unexpected historical method mapping'}
$lines=@('synthetic-method-names-v1',("class`t$owner`t"+(Hash (Join-Path $restoredClasses "$owner.class"))))+$rules
[IO.File]::WriteAllText($mapping,(($lines -join "`n")+"`n"),[Text.UTF8Encoding]::new($false))
[void](Stage 'trial-01-name-provenance' $java @('-Xmx768m','-classpath',$cp,'MethodNameProvenance',(Abs 'lunar-original.jar'),$restoredClasses,$mapping,(Join-Path $ev 'trial-01-method-name-provenance.json')) (@('lunar-original.jar',$toolSources[5],$mapping)+(Classes $restoredClasses)+$deps))
$named=Join-Path $build 'named-classes'
[void](Stage 'trial-01-name-restoration' $java @('-Xmx768m','-classpath',$cp,'RestoreSyntheticMethodNames',$restoredClasses,$mapping,$named,(Join-Path $ev 'trial-01-method-restoration-audit.json')) (@($toolSources[2],$mapping)+(Classes $restoredClasses)+$deps))
$full=Join-Path $ev 'trial-01-named-strict-full.json'
[void](Stage 'trial-01-strict' $java @('-Xmx768m','-classpath',$toolDir,'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',$named,'--output',$full) (@('lunar-original.jar',$toolSources[0])+(Classes $named)) @(0,1))
$strict=Get-Content -LiteralPath $full -Raw|ConvertFrom-Json
$strict.PSObject.Properties.Remove('original_only');$strict|Add-Member -NotePropertyName fullReport -NotePropertyValue (Pin $full);Save 'trial-01-named-strict.json' $strict
[void](Stage 'trial-01-facts' $java @('-Xmx768m','-classpath',$cp,'PipelineFacts',(Abs 'lunar-original.jar'),$named,(Join-Path $ev 'trial-01-all-differences.json'),'render-composite-v6-trial-01') (@('lunar-original.jar',$toolSources[0],$toolSources[4],$toolSources[2])+(Classes $named)+$deps))
$javap='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
[void](Stage 'trial-01-javap' $javap @('-c','-p','-s','-v','-classpath',$named,$owner.Replace('/','.')) (Classes $named))
$newFacts=Get-Content -LiteralPath (Join-Path $ev 'trial-01-all-differences.json') -Raw|ConvertFrom-Json
$nr=$newFacts.results[0]
Save 'trial-01-completed.json' ([ordered]@{targetCompilerInvocations=1;newToolCompiles=0;subprocessInvocations=7;selected=$strict.selected;matched=$strict.matched;mismatched=$strict.mismatched;unresolved=$strict.unresolved;newFactCounts=[ordered]@{baseline=$nr.baselineFactCount;candidate=$nr.candidateFactCount;equal=$nr.equalFactCount;allDifferences=$nr.allDifferenceCount};newNonFrameResiduals=@($nr.allDifferences|Where-Object {$_.fact -notlike '*/Code/StackMapTable'}).Count;prunerInvocations=0;constantPoolInsertion=$false;targetClassLoading=$false;newOrdinaryEntries=@();newAdaptedEntries=@();noFinalPassingSubset=$true})
Get-Content -LiteralPath (Join-Path $ev 'trial-01-completed.json') -Raw
