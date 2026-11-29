param([ValidateSet('compile-once','restore-types','restore-names','prune-frames')][string]$Stage)
. (Join-Path $PSScriptRoot 'common.ps1')
switch($Stage){
 'compile-once'{
  $dest=Join-Path $work '01-raw/classes';if(Test-Path $dest){throw 'Target output exists; one compiler experiment only'}
  New-Item -ItemType Directory -Path $dest|Out-Null
  $sources=@($bus,$listener|ForEach-Object{Join-Path $scope "sources/$pkg/$_.java"})
  $classpath=@('original-namespace-view.jar','lombok-1.18.30.jar','fastutil-8.5.15.jar','sentry-exact-package.jar'|ForEach-Object{Join-Path $deps $_})
  $lombok=Join-Path $deps 'lombok-1.18.30.jar'
  $a=@('-J-Xmx768m','--release','17','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',(Join-Path $work 'empty-sourcepath'),'-classpath',($classpath-join ';'),'-processorpath',$lombok,'-processor','lombok.launch.AnnotationProcessorHider$AnnotationProcessor','-XDdeduplicateLambdas=false','-d',$dest)+$sources
  Save (Join-Path $evidence 'target-inputs.json') @{sources=@($sources|ForEach-Object{@{path=Rel $_;sha256=Hash $_}});dependencies=@($classpath|ForEach-Object{@{path=Rel $_;sha256=Hash $_}});manifest=@{path=Rel (Join-Path $scope 'experiment.json');sha256=Hash (Join-Path $scope 'experiment.json')};options=$a;wholeDonorJarOnClasspath=$false;targetClassesLoadedOrExecuted=$false;priorCompilerRepeated=$false;targetCompilerBudget=1}
  $exit=Run '01-target-compile' $javac17 $a
  Save (Join-Path $evidence '01-compilation.json') @{exitCode=$exit;emitted=@(Get-ChildItem -LiteralPath $dest -Recurse -File -Filter '*.class').Count;experiment=1;budget=1}
  Compare-All '01-raw' $dest
 }
 'restore-types'{
  if((Run '02-restore-types' $java21 @('-Xmx768m','-cp',$toolcp,'CompilationNamespaceView','restore','--config',(Join-Path $scope 'namespace.json'),'--input',(Join-Path $work '01-raw/classes'),'--output',(Join-Path $work '02-types'),'--tool-source',(Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'))) -ne 0){throw 'Namespace restoration rejected; stop chain'}
  Compare-All '02-types' (Join-Path $work '02-types/classes')
 }
 'restore-names'{
  $inputDir=Join-Path $work '02-types/classes';$map=Join-Path $scope 'synthetic-names.tsv'
  if((Run '03-map-basis' $java21 @('-Xmx768m','-cp',$toolcp,'DispatcherMapV5',$jar,$inputDir,$map,(Join-Path $evidence '03-mapping-basis.json'))) -ne 0){throw 'Synthetic mapping rejected; stop chain'}
  $out=Join-Path $work '03-names'
  if((Run '03-restore-names' $java21 @('-Xmx768m','-cp',$toolcp,'RestoreSyntheticMethodNames',$inputDir,$map,$out,(Join-Path $evidence '03-name-restoration-audit.json'))) -ne 0){throw 'Synthetic restoration rejected; stop chain'}
  Compare-All '03-names' $out
 }
 'prune-frames'{
  $inputDir=Join-Path $work '03-names';$frameRoot=Join-Path $work 'fabric-mod/build';$snapshot=Join-Path $frameRoot 'frame-input.tsv';$out=Join-Path $frameRoot '04-frames';$report=Join-Path $frameRoot 'frame-report.json'
  if((Run '04-frame-snapshot' $java21 @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--snapshot','--input',$inputDir,'--report',$snapshot)) -ne 0){throw 'Frame snapshot rejected; stop chain'}
  if((Run '04-frame-prune' $java21 @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--input',$inputDir,'--expect-input',$snapshot,'--source',(Join-Path $root 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'),'--encoding','compact','--output',$out,'--report',$report)) -ne 0){throw 'Frame transform rejected; no partial output consumed'}
  Copy-Item -LiteralPath $report -Destination (Join-Path $evidence '04-frame-report.json')
  Copy-Item -LiteralPath $snapshot -Destination (Join-Path $evidence '04-frame-input.tsv')
  Compare-All '04-frames' $out
 }
}
