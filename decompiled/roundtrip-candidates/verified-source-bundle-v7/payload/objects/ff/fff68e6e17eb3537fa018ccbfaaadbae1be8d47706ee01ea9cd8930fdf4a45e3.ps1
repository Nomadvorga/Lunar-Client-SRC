. "$PSScriptRoot/common.ps1"
$owner='com/moonsworth/lunar/client/util/RRHIROCICOCCHRIIOHHIIIOIHIRRHC'
$trial=Join-Path $build 'final-ordinary-subset'
if(Test-Path $trial){throw 'Final subset exists; do not replay'}
WriteJson (Join-Path $evidence 'final-subset-registration.json') @{schema='explicit-final-passing-subset-v6';purpose='Permitted one final subset compilation establishes an independently passing entire ordinary compiler scope, separating the accepted render-buffer unit from the failing texture parent trial. No new identity is claimed beyond trial01.';selected_source=@($owner);expected_emitted_classes=@($owner+'.class');ordinary_target_experiments_before=2;final_subset_compilations=1;no_source_change=$true}
$source=Join-Path $scope "sources/$owner.java"
$snapshot=Join-Path $trial "sources/$owner.java"
New-Item -ItemType Directory -Force (Join-Path $trial 'classes'),([IO.Path]::GetDirectoryName($snapshot))|Out-Null
Copy-Item $source $snapshot
$view=Join-Path $build 'dependency-view-03.jar'
InvokeMeasured 'final-subset-compile' $javac @('--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',(Join-Path $build 'empty-sourcepath'),'-classpath',$view,'-d',(Join-Path $trial 'classes'),$snapshot) @($view,$snapshot)
WriteJson (Join-Path $evidence 'final-subset-class-inventory.json') (ClassInventory (Join-Path $trial 'classes'))
$outputs=@(Get-ChildItem (Join-Path $trial 'classes') -Recurse -Filter '*.class'|ForEach-Object {$_.FullName})
InvokeMeasured 'final-subset-strict' $java @('-Xmx768m','-classpath',(Join-Path $build 'tools'),'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',(Join-Path $trial 'classes'),'--output',(Join-Path $evidence 'final-subset-strict-full.json')) (@('lunar-original.jar',$oracle)+$outputs)
InvokeMeasured 'final-subset-facts' $java @('-Xmx768m','-classpath',(Join-Path $build 'tools'),'FactExport',(Abs 'lunar-original.jar'),(Join-Path $trial 'classes'),(Join-Path $evidence 'final-subset-all-facts.json')) (@('lunar-original.jar',$oracle,(Join-Path $scope 'FactExport.java'))+$outputs)
