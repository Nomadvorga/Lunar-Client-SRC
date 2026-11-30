param([Parameter(Mandatory)][ValidateSet('01','02','03','04')][string]$Stage,[string]$Owners='')
. (Join-Path $PSScriptRoot 'common.ps1')
$selection=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
$suffix=if($Stage -eq '01'){''}else{'-v2'}
$bridge=Get-Content (Join-Path $evidence "source-bridge$suffix.json") -Raw|ConvertFrom-Json
$units=@($selection.selected)
if($Owners){$wanted=@(Get-Content -LiteralPath $Owners|Where-Object {$_});$units=@($units|Where-Object {$_.owner -in $wanted});if($units.Count -ne $wanted.Count){throw 'Requested subset count'}}
$dir=Join-Path $build "$Stage-raw";if(Test-Path $dir){throw 'Existing trial output'};New-Item -ItemType Directory -Path $dir|Out-Null
$sources=@($units|ForEach-Object {Join-Path $root (@($bridge.rows|Where-Object owner -eq $_.owner)[0].compilerInput)})
Archive (Join-Path $scope 'sources') (Join-Path $evidence "$Stage-sources.zip")
Archive (Join-Path $scope "compiler-input$suffix") (Join-Path $evidence "$Stage-compiler-inputs.zip")
$cp=@((Join-Path $build "namespace-view$suffix/view.jar"),$lombok)
$argv=@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-Xmaxerrs','1000','-sourcepath',(Join-Path $build 'empty-sourcepath'),'-classpath',($cp -join ';'),'-d',$dir)+$sources
Save (Join-Path $evidence "$Stage-inputs.json") @{sourceUnits=@($units.owner);expectedEntries=@($units.expectedEntries);sources=@($sources|ForEach-Object {@{path=Rel $_;sha256=Hash $_}});sourceSnapshots=@{archive="$Stage-sources.zip";sha256=Hash (Join-Path $evidence "$Stage-sources.zip")};compilerInputSnapshots=@{archive="$Stage-compiler-inputs.zip";sha256=Hash (Join-Path $evidence "$Stage-compiler-inputs.zip")};dependencies=@($cp|ForEach-Object {@{path=Rel $_;sha256=Hash $_}});actualArgv=$argv;sourceBridgeSha256=Hash (Join-Path $evidence "source-bridge$suffix.json");wholeScope=$true}
$exit=Run "$Stage-compile" $javac $argv
Save (Join-Path $evidence "$Stage-compilation.json") @{exitCode=$exit;sourceUnitCount=$units.Count;expectedEntries=@($units.expectedEntries);emittedClassCount=@(Get-ChildItem -LiteralPath $dir -Recurse -File -Filter '*.class').Count;wholeScopePassed=$exit -eq 0}
Compare-All "$Stage-raw" $dir
Write-Host "Source count=$($units.Count); compile exit=$exit"
