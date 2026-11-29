param(
    [Parameter(Mandatory=$true)][string]$RunName,
    [Parameter(Mandatory=$true)][string]$Manifest
)
$ErrorActionPreference = 'Stop'
$workspace = (Resolve-Path '.').Path
$own = 'decompiled/roundtrip-candidates/events-v2'
$proof = 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v2'
$java21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$output = "$proof/$RunName"
if (Test-Path $output) { throw "Run output must be fresh: $output" }
New-Item -ItemType Directory -Force -Path "$own/evidence/runs/$RunName" | Out-Null
$invocation = @('-Xmx768m','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','--workspace-root',$workspace.Replace('\','/'),'--manifest',$Manifest,'--output',$output,'--javac',$javac17,'--timeout-seconds','180')
$start = [Diagnostics.ProcessStartInfo]::new()
$start.FileName = $java21
$start.WorkingDirectory = $workspace
$start.UseShellExecute = $false
$start.RedirectStandardOutput = $true
$start.RedirectStandardError = $true
foreach ($item in $invocation) { $start.ArgumentList.Add($item) }
$process = [Diagnostics.Process]::new()
$process.StartInfo = $start
$command = [ordered]@{ executable=$java21; arguments=$invocation; working_directory=$workspace.Replace('\','/'); manifest_sha256=(Get-FileHash $Manifest -Algorithm SHA256).Hash.ToLowerInvariant(); coordinator_sha256=(Get-FileHash 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java' -Algorithm SHA256).Hash.ToLowerInvariant() }
$command | ConvertTo-Json -Depth 10 | Set-Content "$own/evidence/runs/$RunName/command.json" -Encoding utf8NoBOM
[void]$process.Start()
$stdout = $process.StandardOutput.ReadToEndAsync()
$stderr = $process.StandardError.ReadToEndAsync()
$process.WaitForExit()
$stdout.Result | Set-Content "$own/evidence/runs/$RunName/coordinator.stdout.log" -Encoding utf8NoBOM
$stderr.Result | Set-Content "$own/evidence/runs/$RunName/coordinator.stderr.log" -Encoding utf8NoBOM
[ordered]@{ exit_code=$process.ExitCode } | ConvertTo-Json | Set-Content "$own/evidence/runs/$RunName/exit.json" -Encoding utf8NoBOM
foreach ($name in @('report.json','compiler.args','compile.log','javac-version.log','compiler-worker-build.log','verifier-compile.log','class-equivalence.log')) {
    if (Test-Path "$output/$name") { Copy-Item "$output/$name" "$own/evidence/runs/$RunName/$name" }
}
if (Test-Path "$output/class-equivalence.json") {
    $strict = Get-Content "$output/class-equivalence.json" -Raw | ConvertFrom-Json -AsHashtable
    $strict.Remove('original_only') | Out-Null
    $strict | ConvertTo-Json -Depth 100 | Set-Content "$own/evidence/runs/$RunName/class-equivalence.json" -Encoding utf8NoBOM
}
if (Test-Path "$output/report.json") {
    $report = Get-Content "$output/report.json" -Raw | ConvertFrom-Json
    [ordered]@{ run=$RunName; exit=$process.ExitCode; status=$report.status; compile_exit=$report.compile_exit; selected=$report.selected; matched=$report.matched; mismatched=$report.mismatched; unresolved=$report.unresolved; emitted=@($report.generated_class_entries).Count } | ConvertTo-Json -Compress
} else {
    throw "Coordinator produced no report: $($stderr.Result)"
}
