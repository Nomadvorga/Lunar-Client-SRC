param([ValidateSet('03','04')][string]$Prefix='03',[switch]$ResumeFrames)
. (Join-Path $PSScriptRoot 'common.ps1')
$namespaceTool=Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
$frameTool=Join-Path $root 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$analysis=Join-Path $root 'decompiled/roundtrip-candidates/events-dependency-v5/dependencies/asm-analysis-9.8.jar'
$asm+=@($analysis);$toolcp=(@($tools)+$asm)-join ';'
$raw=if($Prefix -eq '03'){Join-Path $build '03-new-scope/classes'}else{Join-Path $build '04-final-subset/classes'}
if($Prefix -eq '03' -and !$ResumeFrames){
 Save (Join-Path $evidence 'frame-complete-protected-before.json') @(@{path=Rel $frameTool;sha256=Hash $frameTool},@{path=Rel $analysis;sha256=Hash $analysis})
 if((Run 'build-frame-tool-complete' $javac @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-cp',($asm-join ';'),'-d',$tools,$frameTool)) -ne 0){throw 'Frame tool compile failed'}
}
$types=Join-Path $build "$Prefix-types"
if(!$ResumeFrames){
if((Run "$Prefix-inverse-types" $java @('-Xmx768m','-cp',$toolcp,'CompilationNamespaceView','restore','--config',(Join-Path $scope 'namespace-config.json'),'--input',$raw,'--output',$types,'--tool-source',$namespaceTool)) -ne 0){throw 'Inverse namespace rejected'}
$audit=Join-Path $evidence "$Prefix-inverse-types";New-Item -ItemType Directory -Path $audit|Out-Null
foreach($f in @('summary.json','artifacts.json','audit.jsonl')){Copy-Item -LiteralPath (Join-Path $types $f) -Destination (Join-Path $audit $f)}
}
$classes=Join-Path $types 'classes'
if(!(Test-Path $classes)){throw 'Inverse namespace class directory not found'}
if(!$ResumeFrames){
Compare-All "$Prefix-types" $classes
}
$snapshot=Join-Path $build "$Prefix-frame-inputs.tsv"
if((Run "$Prefix-frame-snapshot-root" $java @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--snapshot','--input',$classes,'--report',$snapshot) $root) -ne 0){throw 'Frame snapshot failed'}
Copy-Item -LiteralPath $snapshot -Destination (Join-Path $scope "$Prefix-frame-inputs.tsv")
$frames=Join-Path $build "$Prefix-frames"
$frameReport=Join-Path $build "$Prefix-frames-report.json"
$exit=Run "$Prefix-frame-prune" $java @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--input',$classes,'--expect-input',$snapshot,'--source',$frameTool,'--encoding','compact','--output',$frames,'--report',$frameReport) $root
if(Test-Path $frameReport){Copy-Item -LiteralPath $frameReport -Destination (Join-Path $evidence "$Prefix-frames-report.json")}
if($exit -ne 0){throw 'Frame pass rejected; no partial output used'}
Compare-All "$Prefix-frames" $frames
