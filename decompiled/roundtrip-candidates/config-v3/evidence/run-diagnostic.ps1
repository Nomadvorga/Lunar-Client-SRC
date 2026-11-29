$ErrorActionPreference='Stop'
$PSNativeCommandUseErrorActionPreference=$false
$root=(Get-Location).Path
$scope='decompiled/roundtrip-candidates/config-v3'
$build='fabric-mod/build/deobfuscation/roundtrip-agent-config-v3'
$java='C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe'
$class='com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'
$source="$scope/evidence/ConfigV3FactsDiagnostic.java"
$arguments=@('-Xmx768m',"-Djava.io.tmpdir=$root\$build\tmp",'--class-path',"$root\$build\trial-01\coordinator\verifier-classes",$source,"$root\lunar-original.jar",$class,"$root\$build\baseline\coordinator\classes\$class","$root\$build\trial-01\coordinator\classes\$class","$root\$scope\evidence\uncapped-canonical-differences.json")
$output=@(& $java @arguments 2>&1 | ForEach-Object {$_.ToString()})
$exitCode=$LASTEXITCODE
$record=[ordered]@{executable=$java;arguments=$arguments;workingDirectory=$root;exitCode=$exitCode;output=$output;diagnosticSha256=(Get-FileHash -LiteralPath $source -Algorithm SHA256).Hash.ToLowerInvariant();supplementalOnly=$true;oraclePolicyUnchanged=$true}
[IO.File]::WriteAllText((Join-Path $root "$scope/evidence/uncapped-diagnostic-command.json"),($record | ConvertTo-Json -Depth 20)+"`n",[Text.UTF8Encoding]::new($false))
if($exitCode -ne 0){throw "Diagnostic failed: $output"}
$output
