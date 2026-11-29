param([Parameter(Mandatory)][ValidateSet('01','02','03','04')][string]$Stage,[string]$Selection='')
. (Join-Path $PSScriptRoot 'common.ps1')
$s=@((Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json).selected)
if($Selection){$names=@(Get-Content -LiteralPath $Selection|Where-Object{$_});$s=@($s|Where-Object{$_.owner -in $names});if($s.Count -ne $names.Count){throw 'Source selection count'}}
$dir=Join-Path $build "$Stage-raw"
if(Test-Path $dir){throw 'Prior or uncertain output directory'}
New-Item -ItemType Directory -Path $dir|Out-Null
$src=@($s|ForEach-Object{Join-Path $root $_.candidate})
Archive (Join-Path $scope 'sources') (Join-Path $evidence "$Stage-all-candidate-sources.zip")
$cp=@((Join-Path $build 'namespace-view/view.jar'),$lombok)
$opts=@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',(Join-Path $build 'empty-sourcepath'),'-classpath',($cp-join ';'),'-d',$dir)+$src
Save (Join-Path $evidence "$Stage-inputs.json") @{hypothesis=if($Stage -eq '01'){'New unmodified complete payload sources with direct genuine original/JDK/Lombok types and collision-only compiler namespace view'}else{'See explicit source-change receipt or complete-subset selection; same immutable compiler dependencies'};sources=@($src|ForEach-Object{@{path=Rel $_;sha256=Hash $_}});sourceUnits=@($s.owner);expectedEntries=@($s.expectedEntries);dependencies=@($cp|ForEach-Object{@{path=Rel $_;sha256=Hash $_}});options=$opts;targetClassesExecuted=$false}
$exit=Run "$Stage-compile" $javac $opts
Save (Join-Path $evidence "$Stage-compilation.json") @{exitCode=$exit;sourceUnits=@($s.owner);sourceCount=$s.Count;expectedEntries=@($s.expectedEntries);emittedCount=@(Get-ChildItem -LiteralPath $dir -Recurse -Filter '*.class' -File).Count;wholeCompilerScopePassed=$exit -eq 0}
. (Join-Path $scope 'compare.ps1')
Compare-All "$Stage-raw" $dir
