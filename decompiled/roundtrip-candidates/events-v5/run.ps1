param([ValidateSet('result-event','registration-interface','registration-interface-fastutil','registration-interface-distinct','restore-interface','restore-distinct-interface')][string]$Stage)
. (Join-Path $PSScriptRoot 'common.ps1')
function Compile([string]$Name,[string]$File,[string]$Manifest,[string[]]$ExtraDependencies=@(),[string[]]$ExtraOptions=@()){
 $dest=Join-Path $build "$Name/classes";if(Test-Path $dest){throw 'Output already exists'}
 New-Item -ItemType Directory -Path $dest|Out-Null
 $source=Join-Path $scope "sources/$pkg/$File"
 $lombok=Join-Path $root 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'
 $dependencies=@($jar,$lombok)+$ExtraDependencies
 $a=@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',(Join-Path $build 'empty-sourcepath'),'-classpath',($dependencies-join ';'),'-d',$dest)+$ExtraOptions+@($source)
 Save (Join-Path $evidence "$Name-inputs.json") @{source=@{path=Rel $source;sha256=Hash $source};manifest=@{path=Rel $Manifest;sha256=Hash $Manifest};dependencies=@($dependencies|ForEach-Object{@{path=Rel $_;sha256=Hash $_}});options=$a;targetClassesLoadedOrExecuted=$false}
 $exit=Run "$Name-compile" $javac17 $a
 Save (Join-Path $evidence "$Name-compilation.json") @{exitCode=$exit;emitted=@(Get-ChildItem -LiteralPath $dest -Recurse -File -Filter '*.class').Count}
 Compare-All $Name $dest
}
switch($Stage){
 'result-event'{Compile '01-result-event' 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java' (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/events-v5.json')}
 'registration-interface'{Compile '02-registration-interface' 'OOOIOHCCCRHHIIRHHIORRIOIRORICO.java' (Join-Path $scope 'manifests/registration-interface.json')}
 'registration-interface-fastutil'{Compile '03-registration-interface-fastutil' 'OOOIOHCCCRHHIIRHHIORRIOIRORICO.java' (Join-Path $scope 'manifests/registration-interface-fastutil.json') @((Join-Path $root 'fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar'))}
 'registration-interface-distinct'{Compile '04-registration-interface-distinct' 'OOOIOHCCCRHHIIRHHIORRIOIRORICO.java' (Join-Path $scope 'manifests/registration-interface-distinct.json') @((Join-Path $root 'fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar')) @('-XDdeduplicateLambdas=false')}
 'restore-interface'{
  $inputDir=Join-Path $build '03-registration-interface-fastutil/classes';$map=Join-Path $scope 'synthetic-interface-names.tsv';$out=Join-Path $build '03-registration-interface-restored'
  if((Run 'interface-map-basis' $java21 @('-Xmx768m','-cp',$toolcp,'EventEvidence','mapping',$jar,$inputDir,$map,(Join-Path $evidence 'interface-map-basis.json'))) -ne 0){throw 'Mapping proof rejected'}
  if((Run 'interface-name-restore' $java21 @('-Xmx768m','-cp',$toolcp,'RestoreSyntheticMethodNames',$inputDir,$map,$out,(Join-Path $evidence 'interface-name-restore-audit.json'))) -ne 0){throw 'Synthetic restoration rejected'}
  Compare-All '03-registration-interface-restored' $out
 }
 'restore-distinct-interface'{
  $inputDir=Join-Path $build '04-registration-interface-distinct/classes';$map=Join-Path $scope 'synthetic-distinct-interface-names.tsv';$out=Join-Path $build '04-registration-interface-restored'
  if((Run 'distinct-interface-map-basis' $java21 @('-Xmx768m','-cp',$toolcp,'EventEvidence','mapping',$jar,$inputDir,$map,(Join-Path $evidence 'distinct-interface-map-basis.json'))) -ne 0){throw 'Mapping proof rejected'}
  if((Run 'distinct-interface-name-restore' $java21 @('-Xmx768m','-cp',$toolcp,'RestoreSyntheticMethodNames',$inputDir,$map,$out,(Join-Path $evidence 'distinct-interface-name-restore-audit.json'))) -ne 0){throw 'Synthetic restoration rejected'}
  Compare-All '04-registration-interface-restored' $out
 }
}
