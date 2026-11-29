$ErrorActionPreference='Stop'
$scope=$PSScriptRoot;$root=(Resolve-Path (Join-Path $scope '../../..')).Path
$evidence=Join-Path $scope 'evidence/proof-01';$build=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v4'
$prior=Join-Path $root 'decompiled/roundtrip-candidates/events-v2/evidence/runs/debug-concrete-local'
$inputDir=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v2/debug-concrete-local/classes'
$output=Join-Path $build 'saved-debug-input/classes';$receipt=Join-Path $evidence 'saved-debug-import.json'
if((Test-Path $output)-or(Test-Path $receipt)){throw 'Fresh import output required.'}
function Hash($p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Save($p,$v){$v|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
$report=Get-Content (Join-Path $prior 'report.json') -Raw|ConvertFrom-Json -AsHashtable
$strict=Get-Content (Join-Path $prior 'class-equivalence.json') -Raw|ConvertFrom-Json -AsHashtable
if($report.compiler_version -ne 'javac 17.0.19'-or $report.compile_exit -ne 0){throw 'Saved compiler provenance not the required successful JDK17 result.'}
$protected=@()
foreach($p in $report.inputs){$full=Join-Path $root $p.path;$sha=Hash $full;if($sha -ne $p.sha256){throw "Saved input changed: $($p.path)"};$protected+=[ordered]@{path=$full;sha256=$sha;kind='REVALIDATED_SAVED_REPORT_INPUT'}}
if((Hash 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe') -ne $report.compiler_launcher_sha256){throw 'Saved compiler launcher changed.'}
$files=@(Get-ChildItem $inputDir -Recurse -File -Filter '*.class'|Sort-Object FullName)
$entries=@($files|ForEach-Object{[IO.Path]::GetRelativePath($inputDir,$_.FullName).Replace('\','/')}|Sort-Object)
if(($entries-join "`n") -ne (@($strict.results.entry|Sort-Object)-join "`n")){throw 'Saved reported/emitted entry sets differ.'}
foreach($f in $files){$entry=[IO.Path]::GetRelativePath($inputDir,$f.FullName).Replace('\','/');$r=@($strict.results|Where-Object{$_.entry -eq $entry});if($r.Count-ne 1-or(Hash $f.FullName)-ne $r[0].recompiled_sha256){throw "Saved candidate bytes changed: $entry"};$protected+=[ordered]@{path=$f.FullName;sha256=(Hash $f.FullName);kind='SAVED_JAVAC_OUTPUT'}}
foreach($name in @('report.json','class-equivalence.json','command.json','compiler.args','compile.log','exit.json')){$p=Join-Path $prior $name;$protected+=[ordered]@{path=$p;sha256=(Hash $p);kind='SAVED_PROVENANCE_RECEIPT'}}
Save (Join-Path $evidence 'saved-debug-protected-before.json') $protected
New-Item -ItemType Directory -Path $output|Out-Null
$copies=foreach($f in $files){$entry=[IO.Path]::GetRelativePath($inputDir,$f.FullName).Replace('\','/');$to=Join-Path $output $entry;New-Item -ItemType Directory -Path (Split-Path $to) -Force|Out-Null;[IO.File]::Copy($f.FullName,$to,$false);if((Hash $to)-ne(Hash $f.FullName)){throw 'Copy not identical.'};[ordered]@{entry=$entry;inputPath=$f.FullName;outputPath=$to;sha256=(Hash $to);byteIdentical=$true}}
Copy-Item (Join-Path $prior 'report.json') (Join-Path $evidence 'saved-debug-compiler-report.json')
Copy-Item (Join-Path $prior 'class-equivalence.json') (Join-Path $evidence 'saved-debug-strict-report.json')
Save $receipt ([ordered]@{kind='EXISTING_MEASUREMENT_IMPORT_NOT_NEW_COMPILATION_OR_STRICT_RUN';newSourceExperiments=0;compilerRerun=$false;strictOracleRerun=$false;allSavedInputsAndOutputHashesRevalidated=$true;allEmittedClasses=$entries;copies=@($copies);previousCounts=[ordered]@{selected=$strict.selected;matched=$strict.matched;mismatched=$strict.mismatched;unresolved=$strict.unresolved};reason='Actual complete DebuggingEventBus implementation previously differed only in three frame facts; candidate-only liveness is now available.'})
Write-Output "Imported $($files.Count) byte-identical saved JDK17 outputs; no compiler or raw strict rerun."
