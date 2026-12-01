$ErrorActionPreference = 'Stop'
$taskRoot = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$taskAttempt = Join-Path $PSScriptRoot 'attempt-01-navigation'
if (Test-Path -LiteralPath $taskAttempt) { throw 'Attempt exists; use a new owned attempt rather than overwrite evidence.' }
$taskOwner = 'com/moonsworth/lunar/genesis/OROIHROHIRIOOOCCICOOOICHRCOCHI'
$taskSource = Join-Path $taskRoot ('decompiled/genesis/' + $taskOwner + '.java')
$taskFork = Join-Path $taskAttempt ('sources/' + $taskOwner + '.java')
$taskClasses = Join-Path $taskAttempt 'classes'
$taskEmpty = Join-Path $taskAttempt 'empty-lookup'
foreach ($taskDirectory in @((Split-Path $taskFork -Parent), $taskClasses, $taskEmpty)) {
    New-Item -ItemType Directory -Force -Path $taskDirectory | Out-Null
}
[System.IO.File]::Copy($taskSource, $taskFork, $false)
$taskSourceHash = (Get-FileHash -LiteralPath $taskSource -Algorithm SHA256).Hash.ToLowerInvariant()
$taskForkHash = (Get-FileHash -LiteralPath $taskFork -Algorithm SHA256).Hash.ToLowerInvariant()
if ($taskSourceHash -ne $taskForkHash) { throw 'Navigation fork is not byte exact.' }
$taskJavac = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe'
$taskCommands = [System.Collections.Generic.List[object]]::new()
function Invoke-TaskNative([string] $TaskLabel, [string[]] $TaskArguments) {
    $taskInfo = [System.Diagnostics.ProcessStartInfo]::new()
    $taskInfo.FileName = $taskJavac
    $taskInfo.WorkingDirectory = $taskRoot
    $taskInfo.UseShellExecute = $false
    $taskInfo.RedirectStandardOutput = $true
    $taskInfo.RedirectStandardError = $true
    foreach ($taskArgument in $TaskArguments) { $taskInfo.ArgumentList.Add($taskArgument) }
    $taskStart = [DateTime]::UtcNow
    $taskWatch = [System.Diagnostics.Stopwatch]::StartNew()
    $taskProcess = [System.Diagnostics.Process]::new()
    $taskProcess.StartInfo = $taskInfo
    if (-not $taskProcess.Start()) { throw 'Native process did not start.' }
    $taskOutRead = $taskProcess.StandardOutput.ReadToEndAsync()
    $taskErrRead = $taskProcess.StandardError.ReadToEndAsync()
    $taskProcess.WaitForExit()
    $taskWatch.Stop()
    $taskExit = $taskProcess.ExitCode
    $taskStdout = $taskOutRead.GetAwaiter().GetResult()
    $taskStderr = $taskErrRead.GetAwaiter().GetResult()
    [System.IO.File]::WriteAllText((Join-Path $taskAttempt ($TaskLabel + '-stdout.log')), $taskStdout)
    [System.IO.File]::WriteAllText((Join-Path $taskAttempt ($TaskLabel + '-stderr.log')), $taskStderr)
    $taskRecord = [ordered]@{label=$TaskLabel;executable=$taskJavac;arguments=$TaskArguments;working_directory=$taskRoot;started_utc=$taskStart.ToString('o');elapsed_ms=$taskWatch.ElapsedMilliseconds;exit_code=$taskExit;stdout=$TaskLabel+'-stdout.log';stderr=$TaskLabel+'-stderr.log'}
    $taskCommands.Add($taskRecord)
    $taskProcess.Dispose()
    return $taskExit
}
$taskVersionExit = Invoke-TaskNative 'javac-version' @('-version')
$taskCompileExit = Invoke-TaskNative 'compile' @('--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-Xdiags:verbose','-Xlint:unchecked','-classpath',$taskEmpty,'-sourcepath',$taskEmpty,'-d',$taskClasses,$taskFork)
$taskEmitted = @(Get-ChildItem -LiteralPath $taskClasses -Recurse -File -Filter '*.class' | ForEach-Object {
    [ordered]@{entry=[System.IO.Path]::GetRelativePath($taskClasses,$_.FullName).Replace('\','/');sha256=(Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant();bytes=$_.Length}
})
$taskReceipt = [ordered]@{
    schema='task15-isolated-navigation-compile-v1'
    status= $(if ($taskCompileExit -eq 0) {'COMPILED_NAVIGATION_ONLY'} else {'COMPILE_FAILED'})
    source_origin='decompiled/genesis/'+$taskOwner+'.java'
    source_origin_sha256=$taskSourceHash
    compiler_input=[System.IO.Path]::GetRelativePath($taskRoot,$taskFork).Replace('\','/')
    compiler_input_sha256=$taskForkHash
    exact_source_fork=$true
    original_class_sha256=$null
    original_class_available=$false
    original_owner_closure_verified=$false
    expected_navigation_emission=@($taskOwner+'.class')
    dependencies=@('JDK 17 API supplied by javac --release 17')
    lookup_policy='Explicit empty classpath and sourcepath; annotation processing disabled; implicit compilation disabled.'
    commands=$taskCommands
    compiler_version_exit=$taskVersionExit
    compile_exit=$taskCompileExit
    emitted_classes=$taskEmitted
    strict_comparison='NOT_RUN: no original Genesis bytecode supplied in allowed repository inputs; compiler result is navigation-source evidence only.'
    recovered_identities=0
    target_classes_executed=$false
}
$taskReceipt | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $taskAttempt 'compile-receipt.json') -Encoding utf8
$taskReceipt | ConvertTo-Json -Depth 10
