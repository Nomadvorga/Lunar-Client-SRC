param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run='trial-01')
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../../..'))
Set-Location $workspace
$scope='decompiled/roundtrip-candidates/fps-v3'
$handoff=$scope+'/evidence/config-handoff'
$evidence=$handoff+'/'+$Run
$build='fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/config-handoff/'+$Run
$candidate='fabric-mod/build/deobfuscation/roundtrip-agent-config-v3/trial-01/coordinator/classes'
$coordinator='fabric-mod/build/deobfuscation/roundtrip-agent-config-v3/trial-01/coordinator'
$renamed=$build+'/renamed-classes'
$correspondence='decompiled/roundtrip-candidates/config-v3/evidence/synthetic-helper-correspondence.json'
$tool='fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$mapping=$evidence+'/method-names.tsv'
$tools='fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/names-run-01/tool-classes'
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$owner='com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
function Abs([string]$p){[IO.Path]::GetFullPath((Join-Path $workspace $p))}
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$p){[ordered]@{path=$p.Replace('\','/');sha256=(Hash $p);bytes=(Get-Item -LiteralPath $p).Length}}
function SaveJson([string]$p,$v){$v | ConvertTo-Json -Depth 80 | Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Stage([string]$id,[string[]]$parameters,[string[]]$inputs,[int[]]$allowed=@(0)){
    $command=$evidence+'/'+$id+'-command.json';$receipt=$evidence+'/'+$id+'-result.json'
    if(Test-Path -LiteralPath $receipt){
        $old=Get-Content -LiteralPath $command -Raw | ConvertFrom-Json
        if(($old.arguments | ConvertTo-Json -Compress) -cne ($parameters | ConvertTo-Json -Compress)){throw ('Completed command drift '+$id)}
        foreach($i in $old.inputs){if((Hash $i.path) -ne $i.sha256){throw ('Completed input drift '+$i.path)}}
        $r=Get-Content -LiteralPath $receipt -Raw | ConvertFrom-Json;if($r.exitCode -notin $allowed){throw ('Prior failure '+$id)}
        Write-Host ($id+': retained completed exit '+$r.exitCode);return
    }
    if(Test-Path -LiteralPath $command){throw ('Interrupted command requires inspection; no replay '+$id)}
    $records=@($inputs | Sort-Object -Unique | ForEach-Object {Record $_})
    SaveJson $command ([ordered]@{workingDirectory=$workspace;executable=$java;arguments=@($parameters);inputs=$records})
    $psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=$java;$psi.WorkingDirectory=$workspace;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
    foreach($a in $parameters){$psi.ArgumentList.Add($a)}
    $p=[Diagnostics.Process]::new();$p.StartInfo=$psi;$watch=[Diagnostics.Stopwatch]::StartNew();if(-not $p.Start()){throw 'Could not start java'}
    $stdout=$p.StandardOutput.ReadToEndAsync();$stderr=$p.StandardError.ReadToEndAsync()
    if(-not $p.WaitForExit(180000)){$p.Kill($true);$p.WaitForExit();throw ('Bounded timeout '+$id)}
    [IO.File]::WriteAllText((Abs ($evidence+'/'+$id+'-stdout.log')),$stdout.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText((Abs ($evidence+'/'+$id+'-stderr.log')),$stderr.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));$watch.Stop()
    SaveJson $receipt ([ordered]@{exitCode=$p.ExitCode;elapsedMilliseconds=$watch.ElapsedMilliseconds;stdoutSha256=(Hash ($evidence+'/'+$id+'-stdout.log'));stderrSha256=(Hash ($evidence+'/'+$id+'-stderr.log'))})
    foreach($i in $records){if((Hash $i.path) -ne $i.sha256){throw ('Input changed '+$i.path)}}
    Write-Host ($id+': exit '+$p.ExitCode);if($p.ExitCode -notin $allowed){throw ('Stage failed '+$id)}
}
if((Hash 'lunar-original.jar') -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Original JAR drift'}
if((Hash $oracle) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Oracle drift'}
if((Hash $tool) -ne '8bcea0fb3a6e982c4dde21fa4e8377d45aac8af96b4a2843560c020085fbc922'){throw 'Stable tested tool drift'}
$candidateFiles=@(Get-ChildItem -LiteralPath $candidate -Recurse -File)
if($candidateFiles.Count -ne 1 -or (Hash ($candidate+'/'+$owner+'.class')) -ne 'ad5f6417082888c555c031c54af3951d8c1052b6b1f84aeb232f7981756a7c3a'){throw 'Config candidate set/hash mismatch'}
$corr=Get-Content -LiteralPath $correspondence -Raw | ConvertFrom-Json
if($corr.helpers.Count -ne 4 -or $corr.rawCandidateClassSha256 -ne 'ad5f6417082888c555c031c54af3951d8c1052b6b1f84aeb232f7981756a7c3a'){throw 'Correspondence mismatch'}
$priorReport=Get-Content -LiteralPath ($coordinator+'/report.json') -Raw | ConvertFrom-Json
if($priorReport.compile_exit -ne 0 -or $priorReport.generated_class_entries.Count -ne 1){throw 'Completed successful config compilation association missing'}
if((Hash $corr.rawCandidateSource.path) -ne $corr.rawCandidateSource.sha256){throw 'Config source drift'}
New-Item -ItemType Directory -Path $evidence,$build -Force | Out-Null
$preservationFile=$evidence+'/preserved-before.json'
if(-not (Test-Path -LiteralPath $preservationFile)){
    $protected=@(Get-ChildItem -LiteralPath 'decompiled/roundtrip-candidates/config-v3',$coordinator -Recurse -File | ForEach-Object FullName)
    $protected+=@('lunar-original.jar',$tool,$oracle,'fabric-mod/tools/deobfuscation/roundtrip-batches/config-v3.json')
    SaveJson $preservationFile @($protected | Sort-Object -Unique | ForEach-Object {Record $_})
}
$mappingText="synthetic-method-names-v1`nclass`t"+$owner+"`t"+$corr.rawCandidateClassSha256+"`n"
foreach($helper in $corr.helpers){
    if($helper.owner -cne $owner -or $helper.declarationFlags -cne '0x100a ACC_PRIVATE ACC_STATIC ACC_SYNTHETIC'){throw 'Unexpected helper owner/access'}
    # Only explicit identity/descriptor metadata is read for mapping generation;
    # originalFacts/javacFacts bodies and frames are never mapping/output input.
    $mappingText+='method'+"`t"+$helper.owner+"`t"+$helper.javacName+"`t"+$helper.originalName+"`t"+$helper.descriptor+"`t100a`n"
}
if(Test-Path -LiteralPath $mapping){if([IO.File]::ReadAllText((Abs $mapping)) -cne $mappingText){throw 'Existing mapping drift'}}
else{[IO.File]::WriteAllText((Abs $mapping),$mappingText,[Text.UTF8Encoding]::new($false))}
if(-not (Test-Path -LiteralPath ($evidence+'/synthetic-helper-correspondence.json'))){Copy-Item -LiteralPath $correspondence -Destination ($evidence+'/synthetic-helper-correspondence.json')}
$deps=Get-Content -LiteralPath ($scope+'/evidence/names-run-01/dependencies.json') -Raw | ConvertFrom-Json
$asm=(@($deps | ForEach-Object {if((Hash $_.copy) -ne $_.sha256){throw 'ASM dependency drift'};Abs $_.copy}) -join [IO.Path]::PathSeparator)
$classpath=(Abs $tools)+[IO.Path]::PathSeparator+$asm
$compiledInputs=@(Get-ChildItem -LiteralPath $tools -Recurse -File | ForEach-Object FullName)
$allToolInputs=@($tool,$oracle,$java,$mapping)+$compiledInputs+@($deps | ForEach-Object copy)
Stage '01-readonly-provenance' @('-Xmx768m','-classpath',$classpath,'MethodNameProvenance',(Abs 'lunar-original.jar'),(Abs $candidate),(Abs $mapping),(Abs ($evidence+'/method-name-provenance.json'))) ($allToolInputs+@('lunar-original.jar')+@($candidateFiles | ForEach-Object FullName))
# The sole additional bounded real trial. No original is passed to this process.
Stage '02-restore-four-names-trial-01' @('-Xmx768m','-classpath',$classpath,'RestoreSyntheticMethodNames',(Abs $candidate),(Abs $mapping),(Abs $renamed),(Abs ($evidence+'/transformation-audit.json'))) ($allToolInputs+@($candidateFiles | ForEach-Object FullName))
$comparisons=@(
    @{label='raw-original';baseline='lunar-original.jar';generated=$candidate},
    @{label='raw-renamed';baseline=$candidate;generated=$renamed},
    @{label='renamed-original';baseline='lunar-original.jar';generated=$renamed}
)
$strictResults=@{};$allFacts=@{}
foreach($c in $comparisons){
    $inputs=@($oracle,$java)+@(Get-ChildItem -LiteralPath $c.generated -Recurse -File | ForEach-Object FullName)
    if(Test-Path -LiteralPath $c.baseline -PathType Container){$inputs+=@(Get-ChildItem -LiteralPath $c.baseline -Recurse -File | ForEach-Object FullName)}else{$inputs+=@($c.baseline)}
    $report=$build+'/'+$c.label+'-strict-full.json'
    Stage ('03-oracle-'+$c.label) @('-Xmx768m',(Abs $oracle),'--original',(Abs $c.baseline),'--recompiled',(Abs $c.generated),'--output',(Abs $report)) $inputs @(0,1)
    $strict=Get-Content -LiteralPath $report -Raw | ConvertFrom-Json
    if($strict.selected -ne @(Get-ChildItem -LiteralPath $c.generated -Recurse -File -Filter '*.class').Count){throw 'Oracle omitted class'}
    if(@($strict.original_only).Count -ne $strict.original_only_count){throw 'Original-only count inconsistent'}
    $strict.PSObject.Properties.Remove('original_only');$strict | Add-Member -NotePropertyName original_only_list_omitted -NotePropertyValue $true
    SaveJson ($evidence+'/'+$c.label+'-strict.json') $strict;$strictResults[$c.label]=$strict
    Stage ('04-all-facts-'+$c.label) @('-Xmx768m','-classpath',$classpath,'PipelineFacts',(Abs $c.baseline),(Abs $c.generated),(Abs ($evidence+'/'+$c.label+'-all-differences.json')),$c.label) ($allToolInputs+$inputs)
    $allFacts[$c.label]=Get-Content -LiteralPath ($evidence+'/'+$c.label+'-all-differences.json') -Raw | ConvertFrom-Json
}
$residual=$allFacts['renamed-original'].results[0]
$frameOnly=@($residual.allDifferences | Where-Object {-not $_.fact.EndsWith('/Code/StackMapTable',[StringComparison]::Ordinal)}).Count -eq 0
$summary=[ordered]@{
    schema='config-handoff-explicit-four-name-postbuild-proof-v1';status='RENAMED_STRICT_MISMATCH';realTrials=1;additionalRealTrialLimit=1;
    totalAgentRealTrialsIncludingFPS=2;allEmittedClassesRetained=$true;inputDirectory=$candidate;outputDirectory=$renamed;
    inputClass=(Record ($candidate+'/'+$owner+'.class'));outputClass=(Record ($renamed+'/'+$owner+'.class'));
    source=(Record $corr.rawCandidateSource.path);priorCoordinatorReport=(Record ($coordinator+'/report.json'));priorOrdinaryCompilationManifest=(Record 'fabric-mod/tools/deobfuscation/roundtrip-batches/config-v3.json');
    correspondence=(Record $correspondence);mapping=(Record $mapping);tool=(Record $tool);oracle=(Record $oracle);original=(Record 'lunar-original.jar');
    selectedStrict=$strictResults;allFacts=$allFacts;remainingFrameOnly=$frameOnly;remainingAllDifferenceCount=$residual.allDifferenceCount;
    transformationCommand=(Get-Content -LiteralPath ($evidence+'/02-restore-four-names-trial-01-command.json') -Raw | ConvertFrom-Json);
    postbuildProofSeparate=$true;ordinaryCompilationManifestEdited=$false;sourceRecompiled=$false;transformerReadsOriginal=$false;originalCodeFrameFlagsGrafted=$false;
    targetClassesLoaded=$false;runtime=$false;fullclient=$false;sourceidentity=$false;plainJavacMatchClaim=$false
}
SaveJson ($evidence+'/summary.json') $summary
$preserved=Get-Content -LiteralPath $preservationFile -Raw | ConvertFrom-Json
$preservation=@(foreach($p in $preserved){$h=Hash $p.path;if($h -ne $p.sha256){throw ('Config protected artifact changed '+$p.path)};[ordered]@{path=$p.path;beforeSha256=$p.sha256;afterSha256=$h;unchanged=$true}})
SaveJson ($evidence+'/preservation-final.json') $preservation
SaveJson ($evidence+'/build-artifact-inventory.json') @(Get-ChildItem -LiteralPath $build -Recurse -File | Sort-Object FullName | ForEach-Object {Record $_.FullName})
SaveJson ($evidence+'/reused-toolchain-inventory.json') @($allToolInputs | Sort-Object -Unique | ForEach-Object {Record $_})
Write-Output ('Config additional trial complete: remaining='+$residual.allDifferenceCount+'; allFrameOnly='+$frameOnly+'; output='+$renamed)
