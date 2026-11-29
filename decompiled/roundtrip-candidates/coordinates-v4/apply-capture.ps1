. "$PSScriptRoot/common.ps1"
$trial='trial-02-renderer-sequence';$dir="$evidence/$trial";$bd="$build/$trial"
$shared="$tools/RestoreCapturedFieldNames.java";$captureEvidence="$evidence/capture-tool"
$snapshot="$captureEvidence/RestoreCapturedFieldNames.java"
if(Test-Path $captureEvidence){
    $prior=Get-Content -Raw "$captureEvidence/provenance.json"|ConvertFrom-Json
    $sharedBefore=$prior.origin
    if((Hash $snapshot) -cne $sharedBefore.sha256){throw 'Snapshot drift'}
    $compiled=Get-Content -Raw "$captureEvidence/01-compile-unmodified-restorer-result.json"|ConvertFrom-Json
    if($compiled.exit -ne 0){throw 'Restorer compiler did not complete'}
    if((Test-Path "$dir/06-captured-field-identities-command.json") -or (Test-Path "$bd/captured-classes")){throw 'Existing transform state requires explicit inspection'}
    Json "$captureEvidence/recovery.json" ([ordered]@{failedDriverExit=1;completedCommand='01-compile-unmodified-restorer';completedMeasurementsRepeated=0;reason='PowerShell automatic input variable conflicted inside the input-pin pipeline after the mapping was saved; command invocation and output did not exist';additionalGuardStop='A conservative existing-map guard stopped the first recovery before writes; read-only inspection confirmed map complete and no transform invocation';fix='Use candidateRoot; reuse byte-pinned snapshot, compiled restorer and byte-equal saved mapping; transform was not started'})
}else{
    Fresh $captureEvidence;Fresh "$build/capture-tool-classes"
    $sharedBefore=Record $shared
    Copy-Item -LiteralPath $shared -Destination $snapshot
    if((Hash $snapshot) -cne $sharedBefore.sha256){throw 'Shared restorer changed during snapshot'}
    Json "$captureEvidence/provenance.json" ([ordered]@{origin=$sharedBefore;snapshot=(Record $snapshot);byteIdenticalSnapshot=$true;sourceModifiedByCoordinates=$false;transformerAuthor='Independent captured-fields workstream';originalCodeOrFramesInput=$false})
    [void](Run $captureEvidence '01-compile-unmodified-restorer' $jc21 @('--release','21','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-classpath',$asmcp,'-d',(Abs "$build/capture-tool-classes"),(Abs $snapshot)) (@($snapshot)+$asm))
}
$handoff=Get-Content -Raw "$dir/capture-handoff.json"|ConvertFrom-Json
$candidateRoot=$handoff.candidateDirectory
$pins=@($handoff.allEmittedClassPins)
$lines=@('captured-field-names-v1')
foreach($p in $pins){
    if((Hash (Join-Path $candidateRoot $p.entry)) -cne $p.candidateSha256){throw 'Candidate drift since prior strict measurement'}
    $classOwner=$p.entry.Substring(0,$p.entry.Length-6)
    $lines+=(@('class',$classOwner,$p.candidateSha256) -join "`t")
}
foreach($r in @($handoff.anonymous,$handoff.renderer)){
    $pin=$pins|Where-Object entry -eq "$($r.owner).class"
    if(@($pin).Count -ne 1){throw 'Mapped owner is not uniquely pinned'}
    $lines+=(@('field',$r.owner,$r.old,$r.new,$r.descriptor,$r.accessHex,$pin.candidateSha256) -join "`t")
}
$map="$dir/captured-field-names.tsv"
$mapText=($lines -join "`n")+"`n"
if(Test-Path $map){if([IO.File]::ReadAllText((Abs $map)) -cne $mapText){throw 'Saved mapping differs from independently regenerated exact tuple pins'}}
else{[IO.File]::WriteAllText((Abs $map),$mapText,[Text.UTF8Encoding]::new($false))}
$cp=(Abs "$build/capture-tool-classes")+[IO.Path]::PathSeparator+$asmcp
[void](Run $dir '06-captured-field-identities' $j21 @('-Xmx768m','-classpath',$cp,'RestoreCapturedFieldNames',(Abs $candidateRoot),(Abs $map),(Abs "$bd/captured-classes"),(Abs "$dir/captured-field-audit.json")) (@($snapshot,$map)+@($pins|ForEach-Object {Join-Path $candidateRoot $_.entry})))
$summary=Compare-Stage $trial 'captured' "$bd/captured-classes"
foreach($p in @(Get-ChildItem -LiteralPath "$bd/captured-classes" -Recurse -File -Filter '*.class')){
    $entry=$p.FullName.Substring((Abs "$bd/captured-classes").Length+1).Replace('\','/');$leaf=[IO.Path]::GetFileNameWithoutExtension($p.Name)
    [void](Run "$dir/javap-captured" $leaf $jp21 @('-p','-c','-s','-v','-classpath',(Abs "$bd/captured-classes"),$entry.Substring(0,$entry.Length-6).Replace('/','.')) @($p.FullName))
}
Json "$dir/capture-result.json" ([ordered]@{status=if($summary.matched -eq $summary.selected -and $summary.unresolved -eq 0){'STRUCTURAL_MATCH'}else{'VERIFICATION_FAILED'};stage=$summary;toolOrigin=$sharedBefore;toolSnapshot=(Record $snapshot);allEmittedClassesSelected=$true;ordinarySourceOnly=$false;adHocFieldRenaming=$false;fullCoordinatesRecovered=$false;sourceTextIdentityProven=$false;runtimeTested=$false})
Json "$captureEvidence/protected-after.json" @(Check-Protected)
$summary|ConvertTo-Json -Depth 8
