param([Parameter(Mandatory)][ValidateSet('01-raw-payloads','02-source-representation','03-new-scope','04-final-subset')][string]$Stage,[string]$SelectionFile='')
. (Join-Path $PSScriptRoot 'common.ps1')
$dir=Join-Path $build "$Stage/classes"
if(Test-Path $dir){throw 'Completed or uncertain target compile directory exists'}
New-Item -ItemType Directory -Path $dir|Out-Null
$derivation=@(Get-Content (Join-Path $evidence 'source-derivation.json') -Raw|ConvertFrom-Json)
if($SelectionFile){$selection=@(Get-Content -LiteralPath $SelectionFile|Where-Object{$_});$derivation=@($derivation|Where-Object{$_.owner -in $selection});if($derivation.Count -ne $selection.Count){throw 'Missing requested source unit'}}
$sources=@($derivation|ForEach-Object{Join-Path $root $_.candidate})
$lookup=if($Stage -eq '01-raw-payloads'){$jar}else{Join-Path $build 'namespace-view/view.jar'}
$argsList=@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',(Join-Path $build 'empty-sourcepath'),'-classpath',(@($lookup,$lombok)-join ';'),'-d',$dir)+$sources
Save (Join-Path $evidence "$Stage-inputs.json") @{hypothesis=if($Stage -eq '01-raw-payloads'){'New complete event source units copied unchanged from readable decompilation; actual original JAR and Lombok classpath, no postbuild adaptation'}else{'Exact unchanged complete source units with all-class collision-only namespace view; see namespace-source-selection and namespace-config'};sources=@($sources|ForEach-Object{@{path=Rel $_;sha256=Hash $_}});expectedOriginalEntries=@($derivation.expectedOriginalEntries|Sort-Object);dependencies=@($lookup,$lombok|ForEach-Object{@{path=Rel $_;sha256=Hash $_}});options=$argsList;targetClassesLoadedOrExecuted=$false}
$exit=Run "$Stage-compile" $javac $argsList
$emitted=@(Get-ChildItem -LiteralPath $dir -Recurse -Filter '*.class' -File)
Save (Join-Path $evidence "$Stage-compilation.json") @{exitCode=$exit;sourceUnitCount=$sources.Count;expectedOriginalClassCount=@($derivation.expectedOriginalEntries).Count;emittedCount=$emitted.Count;sourceUnitOwners=@($derivation.owner)}
Compare-All $Stage $dir
