$ErrorActionPreference='Stop'
$PSNativeCommandUseErrorActionPreference=$false
$root='D:/projects/Lunar-client-crack'
Set-Location $root
$p='decompiled/roundtrip-candidates/hud-editor-v3'
$w="$p/proof-workspace"
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
foreach ($run in @(Get-ChildItem "$w/fabric-mod/build" -Directory | Sort-Object Name)) {
  $report=Get-Content "$($run.FullName)/report.json" -Raw | ConvertFrom-Json
  if ($report.compile_exit -eq 0 -or $report.generated_class_entries.Count -eq 0) { continue }
  $durable="$p/evidence/$($run.Name)"
  $arguments=@('-Xmx768m',"$root/$w/fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java",'--original',"$root/$w/lunar-original.jar",'--recompiled',"$($run.FullName)/classes",'--output',"$($run.FullName)/class-equivalence.json")
  @{executable=$java;arguments=$arguments;reason='Strict verification of every class emitted before javac reported a candidate compile failure.'} | ConvertTo-Json -Depth 12 | Set-Content "$durable/partial-verifier-command.json" -Encoding utf8
  & $java @arguments *> "$durable/partial-verifier.log"
  @{exit_code=$LASTEXITCODE} | ConvertTo-Json | Set-Content "$durable/partial-verifier-exit.json" -Encoding utf8
  if (!(Test-Path "$($run.FullName)/class-equivalence.json")) { throw 'Partial-output verifier produced no report' }
  $proof=Get-Content "$($run.FullName)/class-equivalence.json" -Raw | ConvertFrom-Json
  $proof.PSObject.Properties.Remove('original_only')
  $proof | ConvertTo-Json -Depth 90 | Set-Content "$durable/class-equivalence.compact.json" -Encoding utf8
  if (@(Compare-Object @($report.generated_class_entries | Sort-Object) @($proof.results.entry | Sort-Object)).Count -ne 0) { throw 'Partial-output verification scope differs' }
  [pscustomobject]@{run=$run.Name;emitted=$report.generated_class_entries.Count;selected=$proof.selected;matched=$proof.matched;mismatched=$proof.mismatched;unresolved=$proof.unresolved}
}
