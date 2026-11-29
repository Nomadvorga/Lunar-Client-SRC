param([ValidateSet('tools','tools-fix','plain','plain-verify','adapted','adapted-verify','restore','names','frames','frames-from-types','debug-frames')][string]$Stage)
$ErrorActionPreference='Stop'
$scope=$PSScriptRoot
$paths=Get-Content (Join-Path $scope 'evidence/proof-01/paths.json') -Raw|ConvertFrom-Json
$root=$paths.root;$evidence=$paths.evidence;$build=$paths.build;$jar=$paths.original
$java17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe'
$javac17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$javap17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
$java21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$tools=Join-Path $build 'tool-classes-fixed';$empty=Join-Path $build 'empty-sourcepath'
$pkg='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO';$bus='CRRRHIIOROHIIOHRHHHRHOHIHCROHC';$listener='ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$toolcp=(@($tools)+@($paths.asm))-join ';'
function Hash($p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Save($p,$v){$v|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Run([string]$Name,[string]$Exe,[string[]]$ArgList){
 $base=Join-Path $evidence $Name
 if(Test-Path "$base-command.json"){throw "Completed or uncertain call exists; inspect before resuming: $Name"}
 Save "$base-command.json" ([ordered]@{executable=$Exe;sha256=(Hash $Exe);arguments=$ArgList;workingDirectory=$root;startedUtc=[DateTimeOffset]::UtcNow.ToString('o')})
 $pi=[Diagnostics.ProcessStartInfo]::new();$pi.FileName=$Exe;$pi.WorkingDirectory=$root;$pi.UseShellExecute=$false;$pi.RedirectStandardOutput=$true;$pi.RedirectStandardError=$true
 foreach($a in $ArgList){[void]$pi.ArgumentList.Add($a)}
 $p=[Diagnostics.Process]::new();$p.StartInfo=$pi;[void]$p.Start()
 $stdout=$p.StandardOutput.ReadToEndAsync();$stderr=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
 [IO.File]::WriteAllText("$base-stdout.log",$stdout.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));[IO.File]::WriteAllText("$base-stderr.log",$stderr.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
 Save "$base-result.json" ([ordered]@{exitCode=$p.ExitCode;finishedUtc=[DateTimeOffset]::UtcNow.ToString('o');stdoutSha256=(Hash "$base-stdout.log");stderrSha256=(Hash "$base-stderr.log")})
 Write-Host "$Name exit=$($p.ExitCode)";return $p.ExitCode
}
function Compare-EveryClass([string]$Name,[string]$Dir){
 $files=@(Get-ChildItem -LiteralPath $Dir -Recurse -File -Filter '*.class')
 $entries=@($files|ForEach-Object{[IO.Path]::GetRelativePath($Dir,$_.FullName).Replace('\','/')}|Sort-Object)
 Save (Join-Path $evidence "$Name-emitted.json") @($files|ForEach-Object{[ordered]@{entry=[IO.Path]::GetRelativePath($Dir,$_.FullName).Replace('\','/');sha256=(Hash $_.FullName);bytes=$_.Length}})
 if($files.Count -eq 0){Save (Join-Path $evidence "$Name-comparison.json") ([ordered]@{status='NO_EMITTED_CLASSES';emitted=0;compared=0;differences=$null});return}
 $full=Join-Path $evidence "$Name-strict-full.json"
 $exit=Run "$Name-strict" $java21 @('-Xmx768m','-cp',$tools,'RecoveredClassVerifier','--original',$jar,'--recompiled',$Dir,'--output',$full)
 if($exit -gt 1){throw 'Strict verifier infrastructure failure.'}
 $report=Get-Content $full -Raw|ConvertFrom-Json -AsHashtable
 $reported=@($report.results|ForEach-Object{$_.entry}|Sort-Object)
 if(($entries -join "`n") -ne ($reported -join "`n")){throw 'Not every emitted class compared.'}
 $report.original_only_count=$report.original_only.Count;$report.Remove('original_only');$report.emitted_entries=$entries;$report.every_emitted_class_reported=$true
 Save (Join-Path $evidence "$Name-strict.json") $report
 Remove-Item -LiteralPath $full
 if((Run "$Name-bytecode-evidence" $java21 @('-Xmx768m','-cp',$toolcp,'EventEvidence','evidence',$jar,$Dir,(Join-Path $evidence "$Name-bytecode.json"))) -ne 0){throw 'Read-only evidence failed.'}
 $classFiles=@($files|Sort-Object FullName|ForEach-Object FullName)
 if((Run "$Name-javap" $javap17 (@('-J-Xmx768m','-p','-v','-c','-s')+$classFiles)) -ne 0){throw 'javap failed.'}
}
function Compile([string]$Name,[string]$SourceDir,[string[]]$SourceFiles,[string[]]$ClassPath,[bool]$Lombok){
 $dest=Join-Path $build "$Name/classes";if(Test-Path $dest){throw 'Compiler output already exists.'};New-Item -ItemType Directory -Path $dest|Out-Null
 $sources=@($SourceFiles|ForEach-Object{Join-Path $SourceDir $_})
 $a=@('-implicit:none','-encoding','UTF-8','-g:none','--release','17','-sourcepath',$empty,'-classpath',($ClassPath-join ';'),'-d',$dest)
 if($Lombok){$a+=@('-processorpath',$paths.dependencies[0],'-processor','lombok.launch.AnnotationProcessorHider$AnnotationProcessor')}else{$a+=@('-proc:none')}
 $a+=$sources
 Save (Join-Path $evidence "$Name-inputs.json") ([ordered]@{sources=@($sources|ForEach-Object{[ordered]@{path=$_;sha256=(Hash $_)}});dependencies=@($ClassPath|ForEach-Object{[ordered]@{path=$_;sha256=(Hash $_)}});processorEnabled=$Lombok;compilerOptions=$a;targetRuntimeExecuted=$false})
 $argFile=Join-Path $build "$Name/compiler.args";$quoted=@($a|ForEach-Object{'"'+$_.Replace('\','\\').Replace('"','\"')+'"'});[IO.File]::WriteAllLines($argFile,$quoted,[Text.UTF8Encoding]::new($false))
 $exit=Run "$Name-compile" $javac17 @('-J-Xmx768m',"@$argFile")
 $stderr=[IO.File]::ReadAllText((Join-Path $evidence "$Name-compile-stderr.log"))
 Save (Join-Path $evidence "$Name-compilation.json") ([ordered]@{exitCode=$exit;diagnosticErrors=([regex]::Matches($stderr,': error:')).Count;emittedClasses=@(Get-ChildItem $dest -Recurse -Filter '*.class' -File).Count;actualJdk17=$true})
 Compare-EveryClass $Name $dest
}
switch($Stage){
 {$_ -in @('tools','tools-fix')}{
  New-Item -ItemType Directory -Path $tools|Out-Null
  if(-not(Test-Path $empty)){New-Item -ItemType Directory -Path $empty|Out-Null}
  if($Stage -eq 'tools'){[void](Run 'version-javac17' $javac17 @('-version'));[void](Run 'version-java17' $java17 @('-version'));[void](Run 'version-java21' $java21 @('-version'))}
  $src=@('RecoveredClassVerifier.java','CompilationNamespaceView.java','RestoreSyntheticMethodNames.java','PruneDeadFrameLocals.java'|ForEach-Object{Join-Path $root "fabric-mod/tools/deobfuscation/$_"})+@(Join-Path $scope 'tools/EventEvidence.java')
  Save (Join-Path $evidence "$Stage-inputs.json") @($src+@($paths.asm)|ForEach-Object{[ordered]@{path=$_;sha256=(Hash $_)}})
  if((Run "build-$Stage" $javac17 (@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-cp',(@($paths.asm)-join ';'),'-d',$tools)+$src)) -ne 0){throw 'Tool compilation failed.'}
  $orig=@(Get-ChildItem (Join-Path $build 'original-inputs') -Recurse -File -Filter '*.class'|Sort-Object FullName|ForEach-Object FullName)
  [void](Run 'original-javap' $javap17 (@('-J-Xmx768m','-p','-v','-c','-s')+$orig))
 }
 'plain'{Compile '01-plain-listener' (Join-Path $scope 'plain') @("$pkg/$listener.java") @($jar) $false}
 'plain-verify'{Compare-EveryClass '01-plain-listener' (Join-Path $build '01-plain-listener/classes')}
 'adapted-verify'{Compare-EveryClass '02-adapted-eventbus' (Join-Path $build '02-adapted-eventbus/classes')}
 'adapted'{
  $ns=Join-Path $build 'namespace-view'
  if((Run 'namespace-build' $java21 @('-Xmx768m','-cp',$toolcp,'CompilationNamespaceView','build-view','--config',(Join-Path $scope 'namespace.json'),'--input',$jar,'--output',$ns,'--tool-source',(Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'))) -ne 0){throw 'Namespace construction failed.'}
  Compile '02-adapted-eventbus' (Join-Path $scope 'adapted') @("$pkg/$bus.java","$pkg/$listener.java") (@((Join-Path $ns 'view.jar'))+@($paths.dependencies)) $true
 }
 'restore'{
  $out=Join-Path $build '02-types-restored'
  if((Run 'namespace-restore' $java21 @('-Xmx768m','-cp',$toolcp,'CompilationNamespaceView','restore','--config',(Join-Path $scope 'namespace.json'),'--input',(Join-Path $build '02-adapted-eventbus/classes'),'--output',$out,'--tool-source',(Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'))) -ne 0){throw 'Namespace restoration failed.'}
  Compare-EveryClass '02-types-restored' (Join-Path $out 'classes')
 }
 'names'{
  $inputDir=Join-Path $build '02-types-restored/classes';$map=Join-Path $scope 'synthetic-names.tsv'
  if((Run 'synthetic-map-evidence' $java21 @('-Xmx768m','-cp',$toolcp,'EventEvidence','mapping',$jar,$inputDir,$map,(Join-Path $evidence 'synthetic-mapping-basis.json'))) -ne 0){throw 'Mapping evidence failed.'}
  $out=Join-Path $build '02-names-restored'
  if((Run 'synthetic-restore' $java21 @('-Xmx768m','-cp',$toolcp,'RestoreSyntheticMethodNames',$inputDir,$map,$out,(Join-Path $evidence 'synthetic-restore-audit.json'))) -ne 0){throw 'Synthetic restoration failed.'}
  Compare-EveryClass '02-names-restored' $out
 }
 {$_ -in @('frames','frames-from-types')}{
  $inputDir=if($Stage -eq 'frames-from-types'){Join-Path $build '02-types-restored/classes'}else{Join-Path $build '02-names-restored'}
  $snapshot=Join-Path $build '02-frames-input.tsv';$out=Join-Path $build '02-frames-pruned';$report=Join-Path $build '02-frames-report.json'
  if((Run 'frames-snapshot' $java21 @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--snapshot','--input',$inputDir,'--report',$snapshot)) -ne 0){throw 'Frame snapshot failed.'}
  $exit=Run 'frames-prune' $java21 @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--input',$inputDir,'--expect-input',$snapshot,'--source',(Join-Path $root 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'),'--encoding','compact','--output',$out,'--report',$report)
  if(Test-Path $report){Copy-Item $report (Join-Path $evidence 'frames-report.json')}
  if($exit -eq 0){Compare-EveryClass '02-frames-pruned' $out}else{throw 'Frame transform rejected; inspect preserved diagnostic, do not rerun.'}
 }
 'debug-frames'{
  $inputDir=Join-Path $build 'saved-debug-input/classes';$snapshot=Join-Path $build 'debug-frames-input.tsv';$out=Join-Path $build 'debug-frames-pruned';$report=Join-Path $build 'debug-frames-report.json'
  if((Run 'debug-frames-snapshot' $java21 @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--snapshot','--input',$inputDir,'--report',$snapshot)) -ne 0){throw 'Debug frame snapshot failed.'}
  $exit=Run 'debug-frames-prune' $java21 @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--input',$inputDir,'--expect-input',$snapshot,'--source',(Join-Path $root 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'),'--encoding','compact','--output',$out,'--report',$report)
  if(Test-Path $report){Copy-Item $report (Join-Path $evidence 'debug-frames-report.json')}
  if($exit -eq 0){Compare-EveryClass 'debug-frames-pruned' $out}else{throw 'Debug frame transform rejected; inspect diagnostic, do not rerun.'}
 }
}
