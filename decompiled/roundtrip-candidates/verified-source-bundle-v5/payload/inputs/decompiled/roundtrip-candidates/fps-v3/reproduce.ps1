param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run='names-run-01')
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $workspace
$scope='decompiled/roundtrip-candidates/fps-v3'
$prior='decompiled/roundtrip-candidates/fps-v2/alias-experiment'
$priorBuild='fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/alias-experiment/alias-run-01'
$build='fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/'+$Run
$evidence=$scope+'/evidence/'+$Run
$candidate=$priorBuild+'/restored-classes-02'
$renamed=$build+'/renamed-classes'
$tools=$build+'/tool-classes'
$tool='fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$mapping=$scope+'/method-names.tsv'
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe'
$javap='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
$owner='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$sourceRelative=$owner+'.java'
$source=$prior+'/experiments/02/sources/'+$sourceRelative
function Abs([string]$p){[IO.Path]::GetFullPath((Join-Path $workspace $p))}
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$p){[ordered]@{path=$p.Replace('\','/');sha256=(Hash $p);bytes=(Get-Item -LiteralPath $p).Length}}
function SaveJson([string]$p,$v){$v | ConvertTo-Json -Depth 80 | Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Stage([string]$id,[string]$executable,[string[]]$parameters,[string[]]$inputs,[int[]]$allowed=@(0)){
    $command=$evidence+'/'+$id+'-command.json';$receipt=$evidence+'/'+$id+'-result.json'
    if(Test-Path -LiteralPath $receipt){
        $old=Get-Content -LiteralPath $command -Raw | ConvertFrom-Json
        if(($old.arguments | ConvertTo-Json -Compress) -cne ($parameters | ConvertTo-Json -Compress)){throw ('Completed command drift '+$id)}
        foreach($i in $old.inputs){if((Hash $i.path) -ne $i.sha256){throw ('Completed input drift '+$i.path)}}
        $r=Get-Content -LiteralPath $receipt -Raw | ConvertFrom-Json
        if($r.exitCode -notin $allowed){throw ('Prior failed stage '+$id)}
        Write-Host ($id+': retained completed exit '+$r.exitCode);return
    }
    if(Test-Path -LiteralPath $command){throw ('Interrupted stage requires inspection; refusing replay '+$id)}
    $records=@($inputs | ForEach-Object {Record $_})
    SaveJson $command ([ordered]@{workingDirectory=$workspace;executable=$executable;arguments=@($parameters);inputs=$records})
    $psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=$executable;$psi.WorkingDirectory=$workspace;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
    foreach($a in $parameters){$psi.ArgumentList.Add($a)}
    $p=[Diagnostics.Process]::new();$p.StartInfo=$psi;$watch=[Diagnostics.Stopwatch]::StartNew()
    if(-not $p.Start()){throw ('Could not start '+$id)}
    $stdout=$p.StandardOutput.ReadToEndAsync();$stderr=$p.StandardError.ReadToEndAsync()
    if(-not $p.WaitForExit(180000)){$p.Kill($true);$p.WaitForExit();throw ('Bounded stage timeout '+$id)}
    [IO.File]::WriteAllText((Abs ($evidence+'/'+$id+'-stdout.log')),$stdout.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText((Abs ($evidence+'/'+$id+'-stderr.log')),$stderr.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));$watch.Stop()
    SaveJson $receipt ([ordered]@{exitCode=$p.ExitCode;elapsedMilliseconds=$watch.ElapsedMilliseconds;stdoutSha256=(Hash ($evidence+'/'+$id+'-stdout.log'));stderrSha256=(Hash ($evidence+'/'+$id+'-stderr.log'))})
    foreach($i in $records){if((Hash $i.path) -ne $i.sha256){throw ('Input changed during stage '+$i.path)}}
    Write-Host ($id+': exit '+$p.ExitCode)
    if($p.ExitCode -notin $allowed){throw ('Stage failed '+$id+'; saved stderr has the complete diagnostic')}
}
if((Hash 'lunar-original.jar') -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Original JAR pin mismatch'}
if((Hash $oracle) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Unchanged oracle pin mismatch'}
if((Hash ($candidate+'/'+$owner+'.class')) -ne 'cfb4a7a312c7ce3ef848a0e108374cd83975185d3b80fb6d4ac63d3fe062b528'){throw 'Prior restored candidate pin mismatch'}
if((Hash $source) -ne '15704515d71133bd5f3f468302b7f518ed2a5a7901866f5d03fb737eef8faac3'){throw 'Prior source association pin mismatch'}
New-Item -ItemType Directory -Path $evidence,$build,$tools,($scope+'/dependencies') -Force | Out-Null
$preservationFile=$evidence+'/preserved-before.json'
if(-not (Test-Path -LiteralPath $preservationFile)){
    $protected=@(Get-ChildItem -LiteralPath 'decompiled/roundtrip-candidates/fps-v2',$priorBuild -Recurse -File | ForEach-Object FullName)
    $protected+=@('lunar-original.jar',$oracle,'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java')
    SaveJson $preservationFile @($protected | Sort-Object -Unique | ForEach-Object {Record $_})
}
$deps=Get-Content -LiteralPath ($prior+'/evidence/dependencies.json') -Raw | ConvertFrom-Json
$dependencyEvidence=@(foreach($d in $deps){
    if((Hash $d.copy) -ne $d.sha256 -or (Hash $d.source) -ne $d.sha256){throw 'Cached ASM dependency drift'}
    $destination=$scope+'/dependencies/'+[IO.Path]::GetFileName($d.copy)
    if(-not (Test-Path -LiteralPath $destination)){Copy-Item -LiteralPath $d.copy -Destination $destination}
    if((Hash $destination) -ne $d.sha256){throw 'ASM copy not byte-identical'}
    [ordered]@{cachedSource=$d.source;priorCopy=$d.copy;copy=$destination;sha256=$d.sha256;copiedSha256=(Hash $destination);downloaded=$false}
})
SaveJson ($evidence+'/dependencies.json') $dependencyEvidence
$asm=(@($dependencyEvidence | ForEach-Object {Abs $_.copy}) -join [IO.Path]::PathSeparator)
$classpath=(Abs $tools)+[IO.Path]::PathSeparator+$asm
$helperSources=@($tool,($scope+'/tools/RestoreSyntheticMethodNamesTest.java'),($scope+'/tools/MethodNameProvenance.java'),($scope+'/tools/PipelineFacts.java'),$oracle)
# 01's failed API-constructor compile is retained in the measured run. 01b is
# the first successful compatible ASM 9.8 tool compile, never a source retrial.
Stage '01b-compile-offline-tools' $javac (@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',$asm,'-d',(Abs $tools))+@($helperSources | ForEach-Object {Abs $_})) (@($javac)+$helperSources+@($dependencyEvidence | ForEach-Object copy))
Stage '02-fixtures' $java @('-Xmx768m','-classpath',$classpath,'RestoreSyntheticMethodNamesTest',(Abs ($build+'/fixtures'))) (@($java)+$helperSources+@($dependencyEvidence | ForEach-Object copy))
Copy-Item -LiteralPath ($build+'/fixtures/fixtures.json') -Destination ($evidence+'/fixtures.json') -Force
Copy-Item -LiteralPath ($build+'/fixtures/audit.json') -Destination ($evidence+'/fixture-audit.json') -Force
Stage '03-fixture-independent-oracle' $java @('-Xmx768m',(Abs $oracle),'--original',(Abs ($build+'/fixtures/expected')),'--recompiled',(Abs ($build+'/fixtures/output')),'--output',(Abs ($build+'/fixtures-strict-full.json'))) @($java,$oracle) @(0)
# Read-only provenance and later independent oracle are the only original readers.
Stage '04-readonly-provenance' $java @('-Xmx768m','-classpath',$classpath,'MethodNameProvenance',(Abs 'lunar-original.jar'),(Abs $candidate),(Abs $mapping),(Abs ($evidence+'/method-name-provenance.json'))) @($java,'lunar-original.jar',$mapping,$tool,($scope+'/tools/MethodNameProvenance.java'),($candidate+'/'+$owner+'.class'))
# Exactly one bounded real name-restoration trial. Transformer input has no original.
Stage '05-restore-names-trial-01' $java @('-Xmx768m','-classpath',$classpath,'RestoreSyntheticMethodNames',(Abs $candidate),(Abs $mapping),(Abs $renamed),(Abs ($evidence+'/transformation-audit.json'))) (@($java,$tool,$mapping)+@(Get-ChildItem -LiteralPath $candidate -Recurse -File | ForEach-Object FullName))
$comparisons=@(
    @{label='raw-original';baseline='lunar-original.jar';generated=$candidate},
    @{label='raw-renamed';baseline=$candidate;generated=$renamed},
    @{label='renamed-original';baseline='lunar-original.jar';generated=$renamed}
)
foreach($c in $comparisons){
    $inputs=@($oracle,$java)+@(Get-ChildItem -LiteralPath $c.generated -Recurse -File | ForEach-Object FullName)
    if(Test-Path -LiteralPath $c.baseline -PathType Container){$inputs+=@(Get-ChildItem -LiteralPath $c.baseline -Recurse -File | ForEach-Object FullName)}else{$inputs+=@($c.baseline)}
    $report=$build+'/'+$c.label+'-strict-full.json'
    Stage ('06-oracle-'+$c.label) $java @('-Xmx768m',(Abs $oracle),'--original',(Abs $c.baseline),'--recompiled',(Abs $c.generated),'--output',(Abs $report)) $inputs @(0,1)
    $strict=Get-Content -LiteralPath $report -Raw | ConvertFrom-Json
    if($strict.selected -ne @(Get-ChildItem -LiteralPath $c.generated -Recurse -File -Filter '*.class').Count){throw 'Oracle omitted emitted classes'}
    if(@($strict.original_only).Count -ne $strict.original_only_count){throw 'Original-only count inconsistent'}
    $strict.PSObject.Properties.Remove('original_only');$strict | Add-Member -NotePropertyName original_only_list_omitted -NotePropertyValue $true
    SaveJson ($evidence+'/'+$c.label+'-strict.json') $strict
    Stage ('07-all-facts-'+$c.label) $java @('-Xmx768m','-classpath',$classpath,'PipelineFacts',(Abs $c.baseline),(Abs $c.generated),(Abs ($evidence+'/'+$c.label+'-all-differences.json')),$c.label) ($inputs+@($scope+'/tools/PipelineFacts.java'))
}
Stage '08-javap-original' $javap @('-J-Xmx768m','-p','-v','-c','-s','-classpath',(Abs 'lunar-original.jar'),$owner.Replace('/','.')) @($javap,'lunar-original.jar')
foreach($stage in @(@{name='raw';path=$candidate},@{name='renamed';path=$renamed})){
    Stage ('08-javap-'+$stage.name) $javap @('-J-Xmx768m','-p','-v','-c','-s',(Abs ($stage.path+'/'+$owner+'.class'))) @($javap,($stage.path+'/'+$owner+'.class'))
}
$fixtureStrict=Get-Content -LiteralPath ($build+'/fixtures-strict-full.json') -Raw | ConvertFrom-Json
if($fixtureStrict.matched -ne 3 -or $fixtureStrict.unresolved -ne 0 -or $fixtureStrict.mismatched -ne 0){throw 'Fixture oracle mismatch'}
SaveJson ($evidence+'/fixture-strict.json') $fixtureStrict
$priorCompile=Get-Content -LiteralPath ($prior+'/evidence/alias-run-01/05-source-compile-02-result.json') -Raw | ConvertFrom-Json
if($priorCompile.exitCode -ne 0){throw 'Prior compile proof missing'}
$association=[ordered]@{
    schema='explicit-postbuild-source-pipeline-association-v1';priorSource=(Record $source);priorCompileReceipt=(Record ($prior+'/evidence/alias-run-01/05-source-compile-02-result.json'));
    priorCompileCommand=(Record ($prior+'/evidence/alias-run-01/05-source-compile-02-command.json'));priorPipelineProof=(Record ($prior+'/evidence/alias-run-01/pipeline-evidence.json'));
    stages=@(
        [ordered]@{stage='prior source compile';source=(Record $source);compiledClass=(Record ($priorBuild+'/raw-classes-02/'+$owner+'.class'));compileView=(Record ($priorBuild+'/compile-view.jar'));completedPriorTrialRebuilt=$false},
        [ordered]@{stage='prior inverse type restoration';raw=(Record ($priorBuild+'/raw-classes-02/'+$owner+'.class'));restored=(Record ($candidate+'/'+$owner+'.class'));helper=(Record ($prior+'/tools/CompilationAlias.java'));spec=(Record ($prior+'/spec.properties'));completedPriorTrialRebuilt=$false},
        [ordered]@{stage='v3 explicit synthetic-name postbuild restoration';input=(Record ($candidate+'/'+$owner+'.class'));output=(Record ($renamed+'/'+$owner+'.class'));mapping=(Record $mapping);tool=(Record $tool);originalAnInput=$false}
    );ordinaryCompilationSourceManifestAdded=$false;postbuildProofSeparate=$true;plainJavacMatchClaim=$false;runtime=$false;fullclient=$false;sourceidentity=$false
}
SaveJson ($evidence+'/source-pipeline-association.json') $association
$allFacts=@{};$strictResults=@{}
foreach($c in $comparisons){$allFacts[$c.label]=Get-Content -LiteralPath ($evidence+'/'+$c.label+'-all-differences.json') -Raw | ConvertFrom-Json;$strictResults[$c.label]=Get-Content -LiteralPath ($evidence+'/'+$c.label+'-strict.json') -Raw | ConvertFrom-Json}
$summary=[ordered]@{schema='fps-v3-postbuild-name-restoration-proof-v1';status='NAME_RESTORED_STRICT_MISMATCH';realTrials=1;realTrialLimit=3;
    inputDirectory=$candidate;outputDirectory=$renamed;source=(Record $source);mapping=(Record $mapping);tool=(Record $tool);oracle=(Record $oracle);original=(Record 'lunar-original.jar');
    strict=$strictResults;allDifferences=$allFacts;fixtureAssertions=(Get-Content -LiteralPath ($evidence+'/fixtures.json') -Raw | ConvertFrom-Json).passed;
    fixtureIndependentOracle=[ordered]@{selected=$fixtureStrict.selected;matched=$fixtureStrict.matched;mismatched=$fixtureStrict.mismatched;unresolved=$fixtureStrict.unresolved};
    transformerReadsOriginal=$false;targetClassesLoaded=$false;originalCodeFramesFlagsGrafted=$false;priorSourceCompileRebuilt=$false;
    plainJavacMatchClaim=$false;runtime=$false;fullclient=$false;sourceidentity=$false;sourceToPipelineAssociation='source-pipeline-association.json'}
SaveJson ($evidence+'/summary.json') $summary
$preserved=Get-Content -LiteralPath $preservationFile -Raw | ConvertFrom-Json
$preservation=@(foreach($p in $preserved){$h=Hash $p.path;if($h -ne $p.sha256){throw ('Prior artifact changed '+$p.path)};[ordered]@{path=$p.path;beforeSha256=$p.sha256;afterSha256=$h;unchanged=$true}})
SaveJson ($evidence+'/preservation-final.json') $preservation
SaveJson ($evidence+'/build-artifact-inventory.json') @(Get-ChildItem -LiteralPath $build -Recurse -File | Sort-Object FullName | ForEach-Object {Record $_.FullName})
SaveJson ($evidence+'/tool-and-input-inventory.json') @((@($PSCommandPath,$mapping,$source,$tool,$oracle,'lunar-original.jar',$java,$javac,$javap)+$helperSources+@($dependencyEvidence | ForEach-Object copy)) | Sort-Object -Unique | ForEach-Object {Record $_})
Write-Output ('Completed '+$evidence+'/summary.json; postbuild output '+$renamed+'; unchanged-parser remaining differences '+$allFacts['renamed-original'].results[0].allDifferenceCount)
