param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run='alias-run-01')
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
Set-Location $workspace
$scope='decompiled/roundtrip-candidates/fps-v2/alias-experiment'
$evidence=$scope+'/evidence/'+$Run+'/inspection'
$build='fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/alias-experiment/'+$Run
$inspectionClasses=$build+'/inspection-tool-classes'
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe'
$javap='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$tool=$scope+'/tools/FullStrictFacts.java'
$owner='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
function Abs([string]$p){[IO.Path]::GetFullPath((Join-Path $workspace $p))}
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function SaveJson([string]$p,$v){$v | ConvertTo-Json -Depth 60 | Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Step([string]$id,[string]$executable,[string[]]$parameters,[string[]]$inputs){
    $command=$evidence+'/'+$id+'-command.json';$receipt=$evidence+'/'+$id+'-result.json'
    if(Test-Path -LiteralPath $receipt){$r=Get-Content -LiteralPath $receipt -Raw | ConvertFrom-Json;if($r.exitCode -ne 0){throw ('Prior failed inspection '+$id)};Write-Host ($id+': retained');return}
    if(Test-Path -LiteralPath $command){throw ('Interrupted inspection requires checking: '+$id)}
    $records=@($inputs | ForEach-Object {[ordered]@{path=$_;sha256=(Hash $_)}})
    SaveJson $command ([ordered]@{executable=$executable;arguments=$parameters;workingDirectory=$workspace;inputs=$records})
    $psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=$executable;$psi.WorkingDirectory=$workspace;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
    foreach($p in $parameters){$psi.ArgumentList.Add($p)}
    $process=[Diagnostics.Process]::new();$process.StartInfo=$psi
    if(-not $process.Start()){throw 'Could not start inspection'}
    $out=$process.StandardOutput.ReadToEndAsync();$err=$process.StandardError.ReadToEndAsync()
    if(-not $process.WaitForExit(180000)){$process.Kill($true);throw 'Inspection timeout'}
    [IO.File]::WriteAllText((Abs ($evidence+'/'+$id+'-stdout.log')),$out.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
    [IO.File]::WriteAllText((Abs ($evidence+'/'+$id+'-stderr.log')),$err.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
    SaveJson $receipt ([ordered]@{exitCode=$process.ExitCode;stdoutSha256=(Hash ($evidence+'/'+$id+'-stdout.log'));stderrSha256=(Hash ($evidence+'/'+$id+'-stderr.log'))})
    foreach($i in $records){if((Hash $i.path) -ne $i.sha256){throw ('Inspection input changed '+$i.path)}}
    if($process.ExitCode -ne 0){throw ('Inspection failed '+$id)}
    Write-Host ($id+': exit 0')
}
New-Item -ItemType Directory -Path $evidence,$inspectionClasses -Force | Out-Null
Step '01-compile-fact-export' $javac @('-J-Xmx768m','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-d',(Abs $inspectionClasses),(Abs $oracle),(Abs $tool)) @($oracle,$tool,$javac)
Step '02-original-javap' $javap @('-J-Xmx768m','-p','-v','-c','-s','-classpath',(Abs 'lunar-original.jar'),$owner.Replace('/','.')) @('lunar-original.jar',$javap)
foreach($kind in @('raw','restored')){
    $classes=$build+'/'+$kind+'-classes-02';$file=$classes+'/'+$owner+'.class'
    Step ('03-'+$kind+'-javap') $javap @('-J-Xmx768m','-p','-v','-c','-s',(Abs $file)) @($file,$javap)
    Step ('04-'+$kind+'-all-facts') $java @('-Xmx768m','-classpath',(Abs $inspectionClasses),'FullStrictFacts',(Abs 'lunar-original.jar'),(Abs $classes),(Abs ($evidence+'/'+$kind+'-all-differences.json')),$kind) @($tool,$oracle,'lunar-original.jar',$file,$java)
}
$raw=Get-Content -LiteralPath ($evidence+'/raw-all-differences.json') -Raw | ConvertFrom-Json
$restored=Get-Content -LiteralPath ($evidence+'/restored-all-differences.json') -Raw | ConvertFrom-Json
Write-Output ('Full unchanged-parser differing facts: raw='+$raw.results[0].allDifferenceCount+'; restored='+$restored.results[0].allDifferenceCount)
