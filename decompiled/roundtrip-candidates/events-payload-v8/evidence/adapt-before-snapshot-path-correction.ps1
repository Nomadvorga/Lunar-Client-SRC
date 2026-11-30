param([Parameter(Mandatory)][string]$Stage)
. (Join-Path $PSScriptRoot 'common.ps1')
$raw=Join-Path $build "$Stage-raw"
if(@(Get-ChildItem -LiteralPath $raw -Recurse -File -Filter '*.class').Count -eq 0){throw 'No emitted class to adapt'}
$ns=Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
$out=Join-Path $build "$Stage-types"
if((Run "$Stage-types" $java @('-Xmx768m','-cp',$toolcp,'CompilationNamespaceView','restore','--config',(Join-Path $scope 'namespace-config-v2.json'),'--input',$raw,'--output',$out,'--tool-source',$ns)) -ne 0){throw 'Candidate type stage failed'}
$ev=Join-Path $evidence "$Stage-types";New-Item -ItemType Directory -Path $ev|Out-Null
foreach($f in @('summary.json','audit.jsonl','artifacts.json')){Copy-Item (Join-Path $out $f) (Join-Path $ev $f)}
$typed=Join-Path $out 'classes';Compare-All "$Stage-types" $typed
$pruner=Join-Path $root 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$snap=Join-Path $scope "$Stage-frame-inputs.tsv"
if((Run "$Stage-frame-snapshot" $java @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--snapshot','--input',$typed,'--report',$snap)) -ne 0){throw 'Frame snapshot failed'}
$frame=Join-Path $build "$Stage-frames"
$code=Run "$Stage-frames" $java @('-Xmx768m','-cp',$toolcp,'PruneDeadFrameLocals','--input',$typed,'--expect-input',$snap,'--source',$pruner,'--encoding','compact','--output',$frame,'--report',(Join-Path $evidence "$Stage-frame-report.json"))
if($code -ne 0){if(Test-Path $frame){Archive $frame (Join-Path $evidence "$Stage-failed-frames.zip")};throw 'Frame adaptation rejected; no CP bypass or retry authorized'}
Compare-All "$Stage-frames" $frame
foreach($kind in @('raw','types','frames')){
 $p=if($kind -eq 'raw'){$raw}elseif($kind -eq 'types'){$typed}else{$frame}
 if((Run "$Stage-$kind-bytecode" $java @('-Xmx768m','-cp',$toolcp,'EventEvidence','evidence',$jar,$p,(Join-Path $evidence "$Stage-$kind-bytecode.json"))) -ne 0){throw 'Read-only bytecode evidence failed'}
}
