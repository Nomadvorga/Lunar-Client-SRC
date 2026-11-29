$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
Protect
$tools=Join-Path $build 'offline-tools'
$deps=@('decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-commons-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar','C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar')
$cp=$tools+[IO.Path]::PathSeparator+(@($deps | ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator)
$restorer='fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java'
$prune='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$facts='decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java'
$provenance='decompiled/roundtrip-candidates/fps-v3/tools/MethodNameProvenance.java'
[void](Stage 'method-identity-helper-compile' $javac @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-classpath',$cp,'-d',$tools,(Abs $provenance)) (@($provenance,$restorer)+$deps))
$out=Join-Path $build 'experiment-03'
$candidate=Join-Path $out 'restored/classes'
$mapping=Join-Path $scope 'synthetic-method-names.tsv'
$gui='com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$base=$gui+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$router=$gui+'/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
if(-not (Test-Path -LiteralPath $mapping)){
 $lines=@('synthetic-method-names-v1')
 foreach($f in (Get-ChildItem -LiteralPath $candidate -Recurse -File -Filter '*.class' | Sort-Object FullName)){
  $owner=[IO.Path]::GetRelativePath($candidate,$f.FullName).Replace('\','/');$owner=$owner.Substring(0,$owner.Length-6)
  $lines+=('class'+"`t"+$owner+"`t"+(Hash $f.FullName))
 }
 $rules=@(
  @($base,'lambda$new$0','HOORRIIIRORRORHRCIRCRCHROICCCC','()Z','100a'),
  @($router,'lambda$new$0','RHRIIIOICIOOICOHOIHHIIRORHORIR','(FFI)Z','1002'),
  @($router,'lambda$new$1','OIHIOOCCCHCCROOIHIRCOIIRRRHRCC','(FFI)Z','1002'),
  @($router,'lambda$new$2','IROOICRHIOHHCHCHOCCRCROCRRCOHR','(FFI)Z','1002'),
  @($router,'lambda$isEditing$3','ICOIIRIRRICCHHCCHRIHCHIROCOOHO',('L'+$base+';)Z'),'100a'),
  @($router,'lambda$isEditing$4','CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',('L'+$base+';)Z'),'100a')
 )
 foreach($r in $rules){$desc=$r[3];if($desc.StartsWith('L')){$desc='('+$desc};$lines+=(@('method',$r[0],$r[1],$r[2],$desc,$r[4]) -join "`t")}
 [IO.File]::WriteAllText($mapping,(($lines -join "`n")+"`n"),[Text.UTF8Encoding]::new($false))
 SaveJson (Join-Path $evidence 'method-map-basis.json') @{mapping=(Record $mapping);basis=@('Base <init> bootstrap 0: ()Z lambda$new$0 maps to HOORRIIIRORRORHRCIRCRCHROICCCC; both private static synthetic 0x100a.','Router <init> producer PCs18/28/38, bootstrap indices0/1/2: lambda$new$0/$1/$2 map respectively to RHRIIIOICIOOICOHOIHHIIRORHORIR, OIHIOOCCCHCCROOIHIRCOIIRRRHRCC, IROOICRHIOHHCHCHOCCRCROCRRCOHR; (FFI)Z and flags0x1002.','Router isEditing bootstrap3/4: filter then anyMatch; lambda$isEditing$3/$4 map to ICOIIRIRRICCHHCCHRIHCHIROCOOHO and CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC; exact same (Lbase;)Z descriptors and flags0x100a.','Original and generated javap dumps retained. Independent original metadata reader exports only names, descriptors, flags and hashes. Transformer reads only candidate bytes and this mapping.');selectedPinsCoverAllGenerated=$true}
}
$inputFiles=@(Get-ChildItem -LiteralPath $candidate -Recurse -File | ForEach-Object FullName)
[void](Stage 'experiment-03-method-name-provenance' $java @('-Xmx768m','-classpath',$cp,'MethodNameProvenance',(Abs 'lunar-original.jar'),$candidate,$mapping,(Join-Path $evidence 'method-name-provenance.json')) (@('lunar-original.jar',$provenance,$mapping)+$inputFiles+$deps))
$named=Join-Path $out 'named-classes'
[void](Stage 'experiment-03-restore-method-names' $java @('-Xmx768m','-classpath',$cp,'RestoreSyntheticMethodNames',$candidate,$mapping,$named,(Join-Path $evidence 'method-restoration-audit.json')) (@($restorer,$mapping)+$inputFiles+$deps))
function CompareStage([string]$label,[string]$baseline,[string]$generated){
 $generatedFiles=@(Get-ChildItem -LiteralPath $generated -Recurse -File | ForEach-Object FullName)
 $baselineFiles=if(Test-Path -LiteralPath $baseline -PathType Container){@(Get-ChildItem -LiteralPath $baseline -Recurse -File | ForEach-Object FullName)}else{@($baseline)}
 $full=Join-Path $out "$label-strict-full.json"
 [void](Stage "experiment-03-$label-strict" $java @('-Xmx768m','-classpath',$tools,'RecoveredClassVerifier','--original',$baseline,'--recompiled',$generated,'--output',$full) (@($oracle)+$baselineFiles+$generatedFiles) @(0,1))
 SaveStrict $full (Join-Path $evidence "experiment-03-$label-strict.json") $generated
 [void](Stage "experiment-03-$label-all-facts" $java @('-Xmx768m','-classpath',$cp,'PipelineFacts',$baseline,$generated,(Join-Path $evidence "experiment-03-$label-all-differences.json"),"render-input-v4-$label") (@($facts,$oracle)+$baselineFiles+$generatedFiles+$deps))
}
CompareStage 'named' (Abs 'lunar-original.jar') $named
$snapshot=Join-Path $out 'named-input.tsv'
[void](Stage 'experiment-03-frame-input-snapshot' $java @('-Xmx768m','-classpath',$cp,'PruneDeadFrameLocals','--snapshot','--input',$named,'--report',$snapshot) (@($prune)+@(Get-ChildItem -LiteralPath $named -Recurse -File | ForEach-Object FullName)+$deps))
$pruned=Join-Path $out 'pruned-classes'
$pruneReport=Join-Path $out 'frame-prune-report.json'
[void](Stage 'experiment-03-prune-dead-frame-locals' $java @('-Xmx768m','-classpath',$cp,'PruneDeadFrameLocals','--input',$named,'--expect-input',$snapshot,'--source',(Abs $prune),'--encoding','compact','--output',$pruned,'--report',$pruneReport) (@($prune,$snapshot)+@(Get-ChildItem -LiteralPath $named -Recurse -File | ForEach-Object FullName)+$deps) @(0,2))
if(-not (Test-Path -LiteralPath $pruned)){throw 'Pruning rejected; retain diagnostics and do not retry'}
if(-not (Test-Path -LiteralPath (Join-Path $evidence 'frame-prune-report.json'))){[IO.File]::Copy($pruneReport,(Join-Path $evidence 'frame-prune-report.json'),$false);[IO.File]::Copy($snapshot,(Join-Path $evidence 'frame-input.tsv'),$false)}
CompareStage 'pruned' (Abs 'lunar-original.jar') $pruned
CompareStage 'frame-only-gate' $named $pruned
$gate=Get-Content -LiteralPath (Join-Path $evidence 'experiment-03-frame-only-gate-all-differences.json') -Raw | ConvertFrom-Json
foreach($r in $gate.results){foreach($d in $r.allDifferences){if(-not $d.fact.EndsWith('/Code/StackMapTable')){throw "Non-frame difference $($d.fact)"}}}
Protect
Get-Content -LiteralPath (Join-Path $evidence 'experiment-03-pruned-strict.json') -Raw | ConvertFrom-Json | Select-Object selected,matched,mismatched,unresolved,original_missing | ConvertTo-Json
