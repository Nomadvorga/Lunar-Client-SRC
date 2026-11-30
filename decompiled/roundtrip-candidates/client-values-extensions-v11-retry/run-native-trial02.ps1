$ErrorActionPreference='Continue'
$root=(Resolve-Path -LiteralPath (Join-Path $PSScriptRoot '..\..\..')).Path
$java='C:\Program Files\Eclipse Adoptium\jdk-25.0.4.7-hotspot\bin\java.exe'
$javac='C:\Program Files\Eclipse Adoptium\jdk-25.0.4.7-hotspot\bin\javac.exe'
$out=Join-Path $root 'fabric-mod/build/client-values-extensions-v11-retry/trial02'
if(Test-Path -LiteralPath $out){if((Get-ChildItem -LiteralPath $out -Force | Measure-Object).Count -ne 0){throw 'Native output directory is not empty'}}else{[void](New-Item -ItemType Directory -Path $out -Force)}
$runnerClasses=Join-Path $out 'runner-classes';[void](New-Item -ItemType Directory -Path $runnerClasses -Force)
$runnerSource=Join-Path $root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$manifest=Join-Path $root 'decompiled/roundtrip-candidates/client-values-extensions-v11-retry/trial02-manifest.json'
$toolOutput=Join-Path $out 'tool-output'
$runnerArgs=@('-J-Xmx768m','-proc:none','-implicit:none','-encoding','UTF-8','-d',$runnerClasses,$runnerSource)
& $javac @runnerArgs *> (Join-Path $out 'runner-compile.log')
$runnerExit=$LASTEXITCODE
$processExit=$null
if($runnerExit -eq 0){& $java '-Xmx768m' '-cp' $runnerClasses 'OriginalRoundtrip' '--workspace-root' $root '--manifest' $manifest '--output' $toolOutput '--javac' $javac '--timeout-seconds' '180' *> (Join-Path $out 'launcher.log');$processExit=$LASTEXITCODE}
$report=Join-Path $toolOutput 'report.json';$reportSha=$null;$reportBytes=$null
if(Test-Path -LiteralPath $report){$h=Get-FileHash -Algorithm SHA256 -LiteralPath $report;$reportSha=$h.Hash.ToLowerInvariant();$reportBytes=(Get-Item -LiteralPath $report).Length}
$receipt=[ordered]@{schema='client-values-v11-native-invocation-receipt-v1';workingDirectory=$root;runnerCompile=@{executable=$javac;arguments=$runnerArgs;mergedOutput='runner-compile.log';exitCode=$runnerExit};roundtrip=@{executable=$java;arguments=@('-Xmx768m','-cp',$runnerClasses,'OriginalRoundtrip','--workspace-root',$root,'--manifest',$manifest,'--output',$toolOutput,'--javac',$javac,'--timeout-seconds','180');mergedOutput='launcher.log';exitCode=$processExit};outputRoot=$out;roundtripOutput=$toolOutput;report=@{path=$report;sha256=$reportSha;bytes=$reportBytes};targetCodeExecuted=$false;nativeLibraryLoaded=$false}
[IO.File]::WriteAllText((Join-Path $PSScriptRoot 'evidence/native-invocation-trial02.json'),($receipt|ConvertTo-Json -Depth 12)+[Environment]::NewLine,[Text.UTF8Encoding]::new($false))
$receipt|ConvertTo-Json -Depth 12 -Compress
