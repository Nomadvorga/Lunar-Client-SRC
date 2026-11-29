param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run='names-run-01')
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $workspace
$scope='decompiled/roundtrip-candidates/fps-v3'
$evidence=$scope+'/evidence/'+$Run
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$p){[ordered]@{path=$p.Replace('\','/');sha256=(Hash $p);bytes=(Get-Item -LiteralPath $p).Length}}
function SaveJson([string]$p,$v){$v | ConvertTo-Json -Depth 80 | Set-Content -LiteralPath $p -Encoding utf8NoBOM}
$summary=Get-Content -LiteralPath ($evidence+'/summary.json') -Raw | ConvertFrom-Json
if((Hash $summary.tool.path) -ne $summary.tool.sha256 -or (Hash $summary.oracle.path) -ne $summary.oracle.sha256 -or (Hash $summary.original.path) -ne $summary.original.sha256){throw 'Final tool/oracle/original drift'}
foreach($p in (Get-Content -LiteralPath ($evidence+'/preserved-before.json') -Raw | ConvertFrom-Json)){if((Hash $p.path) -ne $p.sha256){throw ('Preserved artifact drift '+$p.path)}}
$sources=@(
    'fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java',
    'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
    'fabric-mod/docs/deobfuscation/roundtrip/fps-v3.md',
    ($scope+'/README.md'),($scope+'/method-names.tsv'),($scope+'/reproduce.ps1'),($scope+'/finalize-evidence.ps1'),($scope+'/audit-name-only-delta.ps1'),
    ($scope+'/tools/RestoreSyntheticMethodNamesTest.java'),($scope+'/tools/MethodNameProvenance.java'),($scope+'/tools/PipelineFacts.java')
)
$snapshots=$evidence+'/source-snapshots';New-Item -ItemType Directory -Path $snapshots -Force | Out-Null
$records=@(foreach($source in $sources){
    $destination=$snapshots+'/'+[IO.Path]::GetFileName($source)
    if(Test-Path -LiteralPath $destination){if((Hash $destination) -ne (Hash $source)){throw ('Snapshot changed '+$source)}}
    else{Copy-Item -LiteralPath $source -Destination $destination}
    [ordered]@{source=(Record $source);snapshot=(Record $destination);byteIdentical=$true}
})
SaveJson ($evidence+'/source-snapshots.json') $records
$build='fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/'+$Run
SaveJson ($evidence+'/build-artifact-inventory.json') @(Get-ChildItem -LiteralPath $build -Recurse -File | Sort-Object FullName | ForEach-Object {Record $_.FullName})
$inventory=$scope+'/evidence/artifact-inventory.json'
$files=@(Get-ChildItem -LiteralPath $scope -Recurse -File | Where-Object { $_.FullName -ne [IO.Path]::GetFullPath((Join-Path $workspace $inventory)) } | Sort-Object FullName | ForEach-Object {Record $_.FullName})
$files+=@(Record 'fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java';Record 'fabric-mod/docs/deobfuscation/roundtrip/fps-v3.md')
SaveJson $inventory $files
Write-Output ('Finalized '+$files.Count+' durable files; every prior artifact, original, oracle and final tool hash verified.')
