. "$PSScriptRoot/common.ps1"
$prune='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$asm=@('decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar','C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar')
Pin $asm
$tools=Join-Path $build 'prune-tools'
New-Item -ItemType Directory -Force $tools|Out-Null
$asmcp=(@($asm|ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator)
InvokeMeasured 'bootstrap-prune-tool' $javac @('--release','17','-proc:none','-g:none','-classpath',$asmcp,'-d',$tools,(Abs $prune)) (@($prune)+$asm)
$cp=$tools+[IO.Path]::PathSeparator+$asmcp
$input=Join-Path $build 'trial02/classes'
$snapshot=Join-Path $build 'trial02/prune-input.tsv'
$output=Join-Path $build 'trial02/pruned-classes'
$report=Join-Path $build 'trial02/prune-report.json'
$before=@(Get-ChildItem $input -Recurse -Filter '*.class'|ForEach-Object {$_.FullName})
InvokeMeasured 'texture-prune-snapshot' $java @('-Xmx768m','-classpath',$cp,'PruneDeadFrameLocals','--snapshot','--input',$input,'--report',$snapshot) (@($prune)+$asm+$before)
Copy-Item $snapshot (Join-Path $evidence 'texture-prune-input.tsv')
InvokeMeasured 'texture-prune' $java @('-Xmx768m','-classpath',$cp,'PruneDeadFrameLocals','--input',$input,'--expect-input',$snapshot,'--source',(Abs $prune),'--encoding','compact','--output',$output,'--report',$report) (@($prune,$snapshot)+$asm+$before) @(0,2)
Copy-Item $report (Join-Path $evidence 'texture-prune-report.json')
if(Test-Path $output){
 WriteJson (Join-Path $evidence 'texture-pruned-class-inventory.json') (ClassInventory $output)
 $after=@(Get-ChildItem $output -Recurse -Filter '*.class'|ForEach-Object {$_.FullName})
 InvokeMeasured 'texture-pruned-strict' $java @('-Xmx768m','-classpath',(Join-Path $build 'tools'),'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',$output,'--output',(Join-Path $evidence 'texture-pruned-strict-full.json')) (@('lunar-original.jar',$oracle)+$after) @(0,1)
 InvokeMeasured 'texture-pruned-facts' $java @('-Xmx768m','-classpath',(Join-Path $build 'tools'),'FactExport',(Abs 'lunar-original.jar'),$output,(Join-Path $evidence 'texture-pruned-all-facts.json')) (@('lunar-original.jar',$oracle,(Join-Path $scope 'FactExport.java'))+$after)
 InvokeMeasured 'texture-frame-only-gate' $java @('-Xmx768m','-classpath',(Join-Path $build 'tools'),'RecoveredClassVerifier','--original',$input,'--recompiled',$output,'--output',(Join-Path $evidence 'texture-frame-only-gate.json')) (@($oracle)+$before+$after) @(0,1)
}
