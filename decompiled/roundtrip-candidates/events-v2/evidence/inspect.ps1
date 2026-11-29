$ErrorActionPreference = 'Stop'
$workspace = (Resolve-Path '.').Path
$own = 'decompiled/roundtrip-candidates/events-v2'
$proof = 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v2'
$java21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javap21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
New-Item -ItemType Directory -Force -Path "$own/evidence/disassembly" | Out-Null
$commands = [Collections.Generic.List[object]]::new()
function Invoke-Inspection($exe, $invocation, $stdoutFile, $stderrFile) {
    $start = [Diagnostics.ProcessStartInfo]::new()
    $start.FileName = $exe
    $start.WorkingDirectory = $workspace
    $start.UseShellExecute = $false
    $start.RedirectStandardOutput = $true
    $start.RedirectStandardError = $true
    foreach ($item in $invocation) { $start.ArgumentList.Add($item) }
    $process = [Diagnostics.Process]::new()
    $process.StartInfo = $start
    [void]$process.Start()
    $stdout = $process.StandardOutput.ReadToEndAsync()
    $stderr = $process.StandardError.ReadToEndAsync()
    $process.WaitForExit()
    [IO.File]::WriteAllText((Join-Path $workspace $stdoutFile), $stdout.Result)
    [IO.File]::WriteAllText((Join-Path $workspace $stderrFile), $stderr.Result)
    $commands.Add([ordered]@{ executable=$exe; arguments=$invocation; exit_code=$process.ExitCode; stdout=$stdoutFile; stderr=$stderrFile })
    if ($process.ExitCode -ne 0) { throw "Inspection failed: $stderrFile" }
}
$originals = @(Get-ChildItem "$proof/originals" -File -Recurse -Filter '*.class' | Sort-Object FullName | ForEach-Object { [IO.Path]::GetRelativePath($workspace,$_.FullName).Replace('\','/') })
Invoke-Inspection $javap21 (@('-J-Xmx768m','-p','-s','-c','-v') + $originals) "$own/evidence/disassembly/originals.javap.txt" "$own/evidence/disassembly/originals.stderr.log"
$compiled = @(Get-ChildItem "$proof/debug-concrete-local/classes" -File -Recurse -Filter '*.class' | Sort-Object FullName | ForEach-Object { [IO.Path]::GetRelativePath($workspace,$_.FullName).Replace('\','/') })
Invoke-Inspection $javap21 (@('-J-Xmx768m','-p','-s','-c','-v') + $compiled) "$own/evidence/disassembly/debug-recompiled.javap.txt" "$own/evidence/disassembly/debug-recompiled.stderr.log"
$roots = @("$proof/originals","$proof/selected-annotation/classes","$proof/selected-marker/classes","$proof/debug-concrete-local/classes")
Invoke-Inspection $java21 (@('-Xmx384m',"$own/evidence/InspectMetadata.java") + $roots) "$own/evidence/class-metadata.json" "$own/evidence/metadata.stderr.log"
$commands | ConvertTo-Json -Depth 12 | Set-Content "$own/evidence/inspection-commands.json" -Encoding utf8NoBOM
$metadata = Get-Content "$own/evidence/class-metadata.json" -Raw | ConvertFrom-Json
$metadata | Where-Object { $_.superclass -eq 'java/lang/Record' } | ForEach-Object { [ordered]@{ name=$_.name; Record_attribute=$_.has_Record_attribute; fields=@($_.fields).Count; methods=@($_.methods).Count; attributes=@($_.attributes.name) } } | ConvertTo-Json -Depth 5
