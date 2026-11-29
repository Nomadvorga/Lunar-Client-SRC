param([Parameter(Mandatory)][ValidateSet('02','03','04')][string]$Stage,[switch]$BuildFrameTool)
. (Join-Path $PSScriptRoot 'common.ps1')
. (Join-Path $scope 'compare.ps1')
$namespaceTool=Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
$frameTool=Join-Path $root 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$analysis=Join-Path $root 'decompiled/roundtrip-candidates/events-dependency-v5/dependencies/asm-analysis-9.8.jar'
$asm+=@($analysis);$toolcp=(@($tools)+$asm)-join ';'
if($BuildFrameTool){
 Save (Join-Path $evidence 'frame-tool-before.json') @{capturedUtc=[DateTimeOffset]::UtcNow.ToString('o');timing='Before first frame-tool consumption, compilation or execution';files=@($frameTool,$analysis|ForEach-Object{@{path=Rel $_;sha256=Hash $_}})}
 if((Run 'build-frame-tool' $javac @('--release','17','-proc:none','-implicit:none','-cp',($asm-join ';'),'-d',$tools,$frameTool)) -ne 0){throw 'Frame tool compile failed'}
}
$types=Join-Path $build "$Stage-types"
if((Run "$Stage-inverse-types" $java @('-Xmx768m','-cp',$toolcp,'CompilationNamespaceView','restore','--config',(Join-Path $scope 'namespace-config.json'),'--input',(Join-Path $build "$Stage-raw"),'--output',$types,'--tool-source',$namespaceTool)) -ne 0){throw 'Namespace inverse failed'}
$dst=Join-Path $evidence "$Stage-inverse-types";New-Item -ItemType Directory -Path $dst|Out-Null
foreach($f in @('summary.json','artifacts.json','audit.jsonl')){Copy-Item (Join-Path $types $f) (Join-Path $dst $f)}
$classes=Join-Path $types 'classes'
Compare-All "$Stage-types" $classes
$snapshot=Join-Path $build "$Stage-frame-inputs.tsv"
if((Run "$Stage-frame-snapshot" $java @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--snapshot','--input',$classes,'--report',$snapshot)) -ne 0){throw 'Frame snapshot rejected'}
Copy-Item $snapshot (Join-Path $scope "$Stage-frame-inputs.tsv")
$frames=Join-Path $build "$Stage-frames"
$report=Join-Path $build "$Stage-frames-report.json"
$exit=Run "$Stage-frame-prune" $java @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--input',$classes,'--expect-input',$snapshot,'--source',$frameTool,'--encoding','compact','--output',$frames,'--report',$report)
if(Test-Path $report){Copy-Item $report (Join-Path $evidence "$Stage-frames-report.json")}
if($exit -ne 0){if(Test-Path $frames){Archive $frames (Join-Path $evidence "$Stage-rejected-frames.zip")};throw 'Whole frame stage rejected; no partial output promoted'}
Compare-All "$Stage-frames" $frames
