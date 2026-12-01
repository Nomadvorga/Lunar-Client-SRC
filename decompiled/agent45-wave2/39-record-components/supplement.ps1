param([string]$Attempt='attempt-02')
$ErrorActionPreference='Stop'
if($Attempt -notmatch '^attempt-[0-9][0-9]$'){throw 'Use attempt-NN'}
$repo=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$evidence=Join-Path $PSScriptRoot "evidence/$Attempt"
$build=Join-Path $repo "fabric-mod/build/agent45-wave2/39-record-components/$Attempt"
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javap='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$commands=@(
    @{name='baseline-duplicate-inspect';exe=$java;arguments=@('-Xmx256m','-cp',(Join-Path $build 'baseline'),'RecordStructureAudit','inspect',(Join-Path $evidence 'baseline-duplicate-audit.json'),(Join-Path $evidence 'baseline/duplicate-unknown.class'))},
    @{name='duplicate-unknown-javap';exe=$javap;arguments=@('-v','-p',(Join-Path $evidence 'patched/duplicate-unknown.class'))}
)
foreach($command in $commands){
    $name=$command.name
    $resultPath=Join-Path $evidence "$name.result.json"
    if(Test-Path $resultPath){throw 'Supplement result already exists; inspect instead of replaying'}
    $command | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $evidence "$name.command.json") -Encoding utf8
    $arguments=$command.arguments
    & $command.exe @arguments 1> (Join-Path $evidence "$name.stdout.log") 2> (Join-Path $evidence "$name.stderr.log")
    $exit=$LASTEXITCODE
    @{name=$name;exit_code=$exit} | ConvertTo-Json | Set-Content -LiteralPath $resultPath -Encoding utf8
    if($exit -ne 0){throw "$name failed: $exit"}
}
$baseline=Get-Content -Raw -LiteralPath (Join-Path $evidence 'baseline-duplicate-audit.json') | ConvertFrom-Json
if($baseline.results[0].status -ne 'INVALID'){throw 'Unexpected baseline status'}
$javapText=Get-Content -Raw -LiteralPath (Join-Path $evidence 'duplicate-unknown-javap.stdout.log')
if(([regex]::Matches($javapText,'Vendor39: length =')).Count -ne 2){throw 'javap did not retain both unknown occurrences'}
Write-Output 'PASS supplemental static checks'
