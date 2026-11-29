# Metadata-only completion after restart. Never compiles, transforms or runs tests.
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../../..'))
Set-Location $workspace
$scope='decompiled/roundtrip-candidates/fps-v3'
$fpsEvidence=$scope+'/evidence/names-run-01'
$configEvidence=$scope+'/evidence/config-handoff/trial-01'
$inventory=$scope+'/evidence/artifact-inventory.json'
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$p){[ordered]@{path=$p.Replace('\','/');sha256=(Hash $p);bytes=(Get-Item -LiteralPath $p).Length}}
function SaveJson([string]$p,$v){$v | ConvertTo-Json -Depth 80 | Set-Content -LiteralPath $p -Encoding utf8NoBOM}
foreach($r in (Get-Content -LiteralPath $inventory -Raw | ConvertFrom-Json)){if((Hash $r.path) -ne $r.sha256){throw ('Previously inventoried artifact drift '+$r.path)}}
$protectedChecks=0
foreach($file in @(($fpsEvidence+'/preserved-before.json'),($configEvidence+'/preserved-before.json'))){
    foreach($r in (Get-Content -LiteralPath $file -Raw | ConvertFrom-Json)){
        if((Hash $r.path) -ne $r.sha256){throw ('Protected artifact drift '+$r.path)};$protectedChecks++
    }
}
$buildChecks=0
foreach($file in @(($fpsEvidence+'/build-artifact-inventory.json'),($configEvidence+'/build-artifact-inventory.json'))){
    foreach($r in (Get-Content -LiteralPath $file -Raw | ConvertFrom-Json)){
        if((Hash $r.path) -ne $r.sha256){throw ('Build artifact drift '+$r.path)};$buildChecks++
    }
}
$fps=Get-Content -LiteralPath ($fpsEvidence+'/summary.json') -Raw | ConvertFrom-Json
$config=Get-Content -LiteralPath ($configEvidence+'/summary.json') -Raw | ConvertFrom-Json
$fpsAudit=Get-Content -LiteralPath ($fpsEvidence+'/transformation-audit.json') -Raw | ConvertFrom-Json
$fpsEntry=$fpsAudit.classes[0].entry
$paths=[ordered]@{
    fpsPriorJavacAliasRaw='fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/alias-experiment/alias-run-01/raw-classes-02/'+$fpsEntry
    fpsRenameRaw=$fps.inputDirectory+'/'+$fpsEntry
    fpsRenamed=$fps.outputDirectory+'/'+$fpsEntry
    configRaw=$config.inputClass.path
    configRenamed=$config.outputClass.path
}
$records=[ordered]@{}
foreach($entry in $paths.GetEnumerator()){$records[$entry.Key]=Record $entry.Value}
if($records.fpsPriorJavacAliasRaw.sha256 -ne '428dfca5992b30e3f898a59345442479ef3df311857fa303ec92eae48a3f397d' -or
   $records.fpsRenameRaw.sha256 -ne $fpsAudit.classes[0].inputSha256 -or $records.fpsRenamed.sha256 -ne $fpsAudit.classes[0].outputSha256 -or
   $records.configRaw.sha256 -ne $config.inputClass.sha256 -or $records.configRenamed.sha256 -ne $config.outputClass.sha256){throw 'Saved actual class hash drift'}
$completion=$configEvidence+'/final-frame-handoff.json'
if(Test-Path -LiteralPath $completion){throw 'Metadata completion already exists; read it instead of replaying'}
SaveJson $completion ([ordered]@{
    schema='agent1-third-cycle-final-frame-handoff-v1';trialsRepeatedAfterRestart=0;testsRepeatedAfterRestart=0;newTrialsTotal=2;
    protectedFileChecks=$protectedChecks;retainedBuildArtifactChecks=$buildChecks;allHashesVerified=$true;
    fpsRawDirectory=$fps.inputDirectory;fpsRenamedDirectory=$fps.outputDirectory;configRawDirectory=$config.inputDirectory;configRenamedDirectory=$config.outputDirectory;
    actualClasses=$records;tool=(Record $fps.tool.path);fpsMapping=(Record $fps.mapping.path);configMapping=(Record $config.mapping.path);
    fpsExactCLI=($fpsEvidence+'/05-restore-names-trial-01-command.json');configExactCLI=($configEvidence+'/02-restore-four-names-trial-01-command.json');
    fpsRawOriginalAllDifferences=$fps.allDifferences.'raw-original'.results[0].allDifferenceCount;
    fpsRawRenamedAllDifferences=$fps.allDifferences.'raw-renamed'.results[0].allDifferenceCount;
    fpsRenamedOriginalAllDifferences=$fps.allDifferences.'renamed-original'.results[0].allDifferenceCount;
    fpsRemaining=$fps.allDifferences.'renamed-original'.results[0].allDifferences;
    configRawOriginalAllDifferences=$config.allFacts.'raw-original'.results[0].allDifferenceCount;
    configRawRenamedAllDifferences=$config.allFacts.'raw-renamed'.results[0].allDifferenceCount;
    configRenamedOriginalAllDifferences=$config.allFacts.'renamed-original'.results[0].allDifferenceCount;
    configRemaining=$config.allFacts.'renamed-original'.results[0].allDifferences;
    runtime=$false;fullclient=$false;sourceidentity=$false;plainJavacMatchClaim=$false
})
$inventoryAbsolute=[IO.Path]::GetFullPath((Join-Path $workspace $inventory))
$files=@(Get-ChildItem -LiteralPath $scope -Recurse -File | Where-Object {$_.FullName -ne $inventoryAbsolute} | Sort-Object FullName | ForEach-Object {Record $_.FullName})
$files+=@(Record 'fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java';Record 'fabric-mod/docs/deobfuscation/roundtrip/fps-v3.md')
SaveJson $inventory $files
Write-Output ('Metadata completion only: '+$files.Count+' durable inventory records; '+$protectedChecks+' protected checks; '+$buildChecks+' retained build checks; zero replayed trials/tests.')
