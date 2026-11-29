. "$PSScriptRoot/common.ps1"
if(Test-Path (Join-Path $evidence 'trial02-start.json')){throw 'Trial 02 already started'}
$owner='com/moonsworth/lunar/client/util/COCCOICCHCIOHCHHOHOCIHOHOICIIH'
$source=Join-Path $scope "sources/$owner.java"
WriteJson (Join-Path $evidence 'trial02-start.json') @{hypothesis='Positive alpha<200 guard removes decompiler continue/goto; indexed compound OR inside descending for-loop reproduces original dup2/iaload/iastore and original five local slots. Compile only the failing texture source, preserving accepted render-buffer trial01 bytes.';source_scope=@($owner);target_compiler_invocation=2;bytecode_justification=@('Original alpha-check instructions 33..37: if_icmpge loop-tail; iconst_1; ireturn; iinc slot4 -1; goto loop-head.','Original alpha-fill instructions 23..31: aload_3; iload slot4; dup2; iaload; ldc ff000000; ior; iastore; iinc slot4 -1; goto. Original limits [8,5].');source_sha256=(Hash $source)}
$trial=Join-Path $build 'trial02'
$snapshot=Join-Path $trial "sources/$owner.java"
New-Item -ItemType Directory -Force (Join-Path $trial 'classes'),([IO.Path]::GetDirectoryName($snapshot))|Out-Null
Copy-Item $source $snapshot
$view=Join-Path $build 'dependency-view-03.jar'
$args=@('--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',(Join-Path $build 'empty-sourcepath'),'-classpath',((Abs 'lunar-original.jar')+[IO.Path]::PathSeparator+$view),'-d',(Join-Path $trial 'classes'),$snapshot)
InvokeMeasured 'trial02-compile' $javac $args @('lunar-original.jar',$view,$snapshot) @(0,1)
WriteJson (Join-Path $evidence 'trial02-class-inventory.json') (ClassInventory (Join-Path $trial 'classes'))
$outputs=@(Get-ChildItem (Join-Path $trial 'classes') -Recurse -Filter '*.class'|ForEach-Object {$_.FullName})
if($outputs.Count -gt 0){
 InvokeMeasured 'trial02-strict' $java @('-Xmx768m','-classpath',(Join-Path $build 'tools'),'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',(Join-Path $trial 'classes'),'--output',(Join-Path $evidence 'trial02-strict-full.json')) (@('lunar-original.jar',$oracle)+$outputs) @(0,1)
 InvokeMeasured 'trial02-facts' $java @('-Xmx768m','-classpath',(Join-Path $build 'tools'),'FactExport',(Abs 'lunar-original.jar'),(Join-Path $trial 'classes'),(Join-Path $evidence 'trial02-all-facts.json')) (@('lunar-original.jar',$oracle,(Join-Path $scope 'FactExport.java'))+$outputs)
}
