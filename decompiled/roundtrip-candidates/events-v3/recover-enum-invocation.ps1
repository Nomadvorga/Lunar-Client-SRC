# Recover proof-01's third experiment only. Its first worker rejected the invocation
# before obtaining ToolProvider or creating a CompilationTask. No source changes.
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$ev=Join-Path $PSScriptRoot 'evidence/proof-01'
$dir=Join-Path $ev '03-plain-enum-subset'
$receipt=Join-Path $ev '03-plain-enum-subset-javac-command.json'
if(Test-Path $receipt){throw 'Recovery command already recorded; do not repeat.'}
$failed=Get-Content (Join-Path $ev '03-plain-enum-subset-compile-stderr.log') -Raw
if($failed -notmatch 'invalid excluded binary name:'){throw 'Unexpected prior failure; inspect before recovery.'}
$argsList=Get-Content (Join-Path $dir 'compiler-arguments.json') -Raw | ConvertFrom-Json
$quoted=@($argsList | ForEach-Object {'"'+$_.Replace('\','\\').Replace('"','\"')+'"'})
$argsPath=Join-Path $dir 'compiler.args'
[IO.File]::WriteAllLines($argsPath,$quoted,[Text.UTF8Encoding]::new($false))
$javac='C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
$java21='C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$javap='C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javap.exe'
function Hash($p){(Get-FileHash -LiteralPath $p).Hash.ToLowerInvariant()}
function Save($p,$v){$v|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Call($label,$exe,[string[]]$arguments){
    $base=Join-Path $ev $label
    if(Test-Path "$base-command.json"){throw 'Existing receipt; no replay'}
    Save "$base-command.json" ([ordered]@{executable=$exe;executableSha256=(Hash $exe);arguments=$arguments;workingDirectory=$root})
    $s=[Diagnostics.ProcessStartInfo]::new();$s.FileName=$exe;$s.WorkingDirectory=$root;$s.UseShellExecute=$false;$s.RedirectStandardOutput=$true;$s.RedirectStandardError=$true
    foreach($a in $arguments){[void]$s.ArgumentList.Add($a)}
    $p=[Diagnostics.Process]::new();$p.StartInfo=$s;[void]$p.Start();$out=$p.StandardOutput.ReadToEndAsync();$err=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
    [IO.File]::WriteAllText("$base-stdout.log",$out.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));[IO.File]::WriteAllText("$base-stderr.log",$err.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
    Save "$base-result.json" ([ordered]@{exitCode=$p.ExitCode;stdoutSha256=(Hash "$base-stdout.log");stderrSha256=(Hash "$base-stderr.log")})
    Write-Host "$label exit=$($p.ExitCode)";return $p.ExitCode
}
$exit=Call '03-plain-enum-subset-javac' $javac @('-J-Xmx768m',"@$argsPath")
$classes=Join-Path $dir 'classes'
$files=@(Get-ChildItem $classes -Recurse -File -Filter '*.class')
$inventory=@($files|ForEach-Object{[ordered]@{entry=[IO.Path]::GetRelativePath($classes,$_.FullName).Replace('\','/');sha256=(Hash $_.FullName);bytes=$_.Length}})
Save (Join-Path $ev '03-enum-recovery-emitted.json') $inventory
Save (Join-Path $ev '03-enum-recovery.json') ([ordered]@{status= $(if($exit-eq 0){'COMPILE_SUCCESS'}else{'COMPILE_FAILED'});javacExitCode=$exit;emittedClasses=$files.Count;sourceChanged=$false;replayedCompletedTargetCompilations=$false;earlierWorkerCreatedCompilationTask=$false;compilerArgumentFileSha256=(Hash $argsPath)})
if($files.Count -gt 0){
    $tools=Join-Path $ev 'tool-classes';$jar=Join-Path $root 'lunar-original.jar';$report=Join-Path $ev '03-plain-enum-subset-strict-full.json'
    $strict=Call '03-plain-enum-subset-strict' $java21 @('-Xmx768m','-cp',$tools,'RecoveredClassVerifier','--original',$jar,'--recompiled',$classes,'--output',$report)
    if($strict-gt 1){throw 'Strict oracle tool failure'}
    $data=Get-Content $report -Raw|ConvertFrom-Json -AsHashtable
    $reported=@($data.results|ForEach-Object{$_.entry}|Sort-Object);$entries=@($inventory|ForEach-Object{$_.entry}|Sort-Object)
    if(($reported-join "`n")-ne($entries-join "`n")){throw 'Some emitted classes omitted by oracle'}
    $data.original_only_count=$data.original_only.Count;$data.Remove('original_only');$data.every_emitted_class_reported=$true
    Save (Join-Path $ev '03-plain-enum-subset-strict.json') $data;Remove-Item -LiteralPath $report
    if((Call '03-plain-enum-subset-all-facts' $java21 @('-Xmx768m','-cp',$tools,'FullStrictFacts',$jar,$classes,(Join-Path $ev '03-plain-enum-subset-all-facts.json'),'03-plain-enum-subset'))-ne 0){throw 'Full facts failed'}
    [void](Call '03-plain-enum-subset-metadata' $java21 @('-Xmx768m','-cp',$tools,'InspectMetadata',$classes))
    [void](Call '03-plain-enum-javap' $javap (@('-J-Xmx768m','-p','-v','-c','-s')+@($files|ForEach-Object FullName)))
}
