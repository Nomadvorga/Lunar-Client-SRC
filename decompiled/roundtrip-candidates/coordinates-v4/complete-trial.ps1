param([Parameter(Mandatory=$true)][string]$Trial)
. "$PSScriptRoot/common.ps1"
$dir="$evidence/$Trial";$bd="$build/$Trial"
if(Test-Path "$dir/result.json"){throw 'Completed trial must not be repeated'}
$stages=@('raw','types','names','pruned'|ForEach-Object {Get-Content -Raw "$dir/$_-summary.json"|ConvertFrom-Json})
foreach($s in $stages){
    $r=Get-Content -Raw "$dir/$($s.stage)-strict-result.json"|ConvertFrom-Json
    if($r.exit -notin @(0,1)){throw 'Strict receipt is not complete'}
    foreach($c in $s.facts){if((Hash (Join-Path $s.classes $c.entry)) -cne $c.candidateSha256){throw 'Candidate class changed since measurement'}}
}
Json "$dir/supplement-recovery.json" ([ordered]@{reason='PowerShell variable names are case insensitive; javap loop assigned class leaf to validated source-trial parameter Name';completedCompilerInvocations=1;strictStagesCompleted=@('raw','types','names','pruned');completedMeasurementsRepeated=0;action='Read saved stage summaries and receipts; execute only missing javap exports, then write trial result and handoff';failedDriverExit=1;fix='Use distinct classLeaf variable in driver'})
foreach($s in $stages){
    foreach($p in @(Get-ChildItem -LiteralPath $s.classes -Recurse -File -Filter '*.class')){
        $entry=$p.FullName.Substring((Abs $s.classes).Length+1).Replace('\','/');$leaf=[IO.Path]::GetFileNameWithoutExtension($p.Name)
        $r="$dir/javap-$($s.stage)/$leaf-result.json"
        if(Test-Path $r){$receipt=Get-Content -Raw $r|ConvertFrom-Json;if($receipt.exit -ne 0){throw 'Existing failed javap requires explicit recovery'};continue}
        [void](Run "$dir/javap-$($s.stage)" $leaf $jp21 @('-p','-c','-s','-v','-classpath',(Abs $s.classes),$entry.Substring(0,$entry.Length-6).Replace('/','.')) @($p.FullName))
    }
}
$final=$stages[-1]
Json "$dir/capture-handoff.json" ([ordered]@{candidateDirectory=$final.classes;allEmittedClassPins=$final.facts;originalArchiveSha256=(Hash 'lunar-original.jar');anonymous=[ordered]@{owner=$owner+'$1';old='val$string3';new='OHHHHIOIRHIRORIHOOIOIORHIOOHIO';descriptor='Ljava/lang/String;';accessHex='1010'};renderer=[ordered]@{owner=$owner+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';old='this$0';new='RRRRIHIHRIHHHHIRIIICCCCOHCCHRO';descriptor="L$owner;";accessHex='1010'};adHocRenamePerformed=$false})
$compile=Get-Content -Raw "$dir/01-source-compile-result.json"|ConvertFrom-Json
$source="$scope/adaptation/$Trial/sources/$relative"
Json "$dir/result.json" ([ordered]@{trial=$Trial;source=(Record $source);compileExit=$compile.exit;emitted=$final.selected;adapted=$true;plainOrdinary=$false;stages=$stages;protectedInputsUnchanged=$true;sourceIdentityProven=$false;runtimeTested=$false;fullCoordinatesRecovered=$false;completedUsingSavedMeasurements=$true})
Json "$dir/protected-after.json" @(Check-Protected)
$stages|ForEach-Object {[pscustomobject]@{stage=$_.stage;matched=$_.matched;differentFacts=(@($_.facts|ForEach-Object differentFacts) -join ',')}}|Format-Table
