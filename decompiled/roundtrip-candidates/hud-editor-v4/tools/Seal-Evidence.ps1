param()
$ErrorActionPreference='Stop'
$workspace=(Resolve-Path (Join-Path $PSScriptRoot '../../../..')).Path
Set-Location $workspace
$owned=Join-Path $workspace 'decompiled/roundtrip-candidates/hud-editor-v4'
$evidence=Join-Path $owned 'evidence'
$doc=Join-Path $workspace 'fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v4.md'
$inventoryPath=Join-Path $evidence 'artifact-inventory.json'
$sealPath=Join-Path $evidence 'FINAL-SEAL.json'
if((Test-Path $inventoryPath) -or (Test-Path $sealPath)){throw 'Already inventoried/sealed. Do not rewrite.'}
function Hash([string]$Path){(Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()}
function Relative([string]$Path){[IO.Path]::GetRelativePath($workspace,[IO.Path]::GetFullPath($Path)).Replace('\','/')}
function Require([bool]$Condition,[string]$Message){if(-not $Condition){throw $Message}}
function Json([string]$Path,$Value){ConvertTo-Json -InputObject $Value -Depth 100|Set-Content -LiteralPath $Path -Encoding utf8}
$summary=Get-Content (Join-Path $evidence 'summary.json') -Raw|ConvertFrom-Json
Require ($summary.experiments.Count -eq 2) 'Two bounded experiments must have completed before sealing'
Require ($summary.candidate_source_compilations -eq 0 -and $summary.previous_strict_runs_repeated -eq 0) 'Unexpected old work replay'
$before=Get-Content (Join-Path $evidence 'protected-before.json') -Raw|ConvertFrom-Json -AsHashtable
$protectedChanges=@()
foreach($path in $before.Keys){
 $actual=Hash $path
 if($actual -ne $before[$path]){$protectedChanges+=@{path=$path;before=$before[$path];after=$actual}}
}
Require ($protectedChanges.Count -eq 0) 'Protected inputs changed after measurement'
$selected=@()
foreach($experiment in $summary.experiments){
 $strictPath=Join-Path $evidence "$($experiment.experiment)/original-to-pruned.json"
 $strict=Get-Content $strictPath -Raw|ConvertFrom-Json
 Require ($strict.selected -eq $experiment.selected -and $strict.results.Count -eq $experiment.classes.Count) 'Strict/classes set differs'
 foreach($class in $experiment.classes){
  $root=Join-Path $evidence $experiment.experiment
  Require ((Hash (Join-Path $root "raw/$($class.entry)")) -eq $class.input_sha256) 'Durable raw changed'
  Require ((Hash (Join-Path $root "pruned/$($class.entry)")) -eq $class.output_sha256) 'Durable output changed'
  $result=@($strict.results|Where-Object entry -eq $class.entry)
  Require ($result.Count -eq 1 -and $result[0].recompiled_sha256 -eq $class.output_sha256) 'Strict output SHA differs'
  $selected+=@{experiment=$experiment.experiment;entry=$class.entry;input_sha256=$class.input_sha256;output_sha256=$class.output_sha256;original_sha256=$result[0].original_sha256;status=$result[0].status;residual_strict_facts=$result[0].differences}
 }
}
Require ($selected.Count -eq 5) 'Not all five generated scoped classes accounted'
Require ((Hash 'lunar-original.jar') -eq '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') 'Original identity changed'
Require ((Hash 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') -eq 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') 'Oracle identity changed'
foreach($name in @('PruneDeadFrameLocals.java','RecoveredClassVerifier.java','StackMapFrameAudit.java')){
 Require ((Hash (Join-Path $evidence "tool-sources/$name")) -eq (Hash "fabric-mod/tools/deobfuscation/$name")) "Durable tool source changed: $name"
}
$buildFiles=Get-Content (Join-Path $evidence 'build-artifact-inventory.json') -Raw|ConvertFrom-Json
foreach($file in $buildFiles){Require ((Hash $file.path) -eq $file.sha256) "Build artifact changed: $($file.path)"}
$finalCheck=[ordered]@{schema='hud-editor-v4-final-check-v1';protected_unchanged=$true;protected_files_checked=$before.Count;build_files_checked=$buildFiles.Count;selected_generated_classes=$selected.Count;classes=$selected;document=(Relative $doc);document_sha256=(Hash $doc);candidate_source_compilations=0;old_strict_runs_repeated=0;ordinary_manifest_created=$false}
Json (Join-Path $evidence 'final-check.json') $finalCheck
$files=@(Get-ChildItem $owned -Recurse -File)+@(Get-Item $doc)
$optionalManifest=Join-Path $workspace 'fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v4.json'
if(Test-Path $optionalManifest){throw 'No ordinary compilation was performed: ordinary manifest would be misleading'}
$inventory=@($files|Sort-Object FullName|ForEach-Object{[ordered]@{path=(Relative $_.FullName);length=$_.Length;sha256=(Hash $_.FullName)}})
Json $inventoryPath ([ordered]@{schema='hud-editor-v4-artifact-inventory-v1';coverage='All authored tools, imported source snapshots, documentation and durable evidence; build artifacts covered by included build-artifact-inventory.json.';excluded=@((Relative $inventoryPath),(Relative $sealPath));files=$inventory})
$seal=[ordered]@{schema='hud-editor-v4-final-seal-v1';sealed_utc=[DateTime]::UtcNow.ToString('o');status=$summary.status;new_adapted_matches=$summary.new_adapted_matches;ordinary_new_matches=0;experiments=2;selected=5;inventory=(Relative $inventoryPath);inventory_sha256=(Hash $inventoryPath);inventoried_files=$inventory.Count;document=(Relative $doc);document_sha256=(Hash $doc);final_check='decompiled/roundtrip-candidates/hud-editor-v4/evidence/final-check.json';final_check_sha256=(Hash (Join-Path $evidence 'final-check.json'));instruction='No authored, document, evidence, or build changes after this seal. Coordinator verifies before block commit and push.'}
Json $sealPath $seal
# No writes after this point.
[pscustomobject]@{seal=(Relative $sealPath);sha256=(Hash $sealPath);inventory_sha256=$seal.inventory_sha256;files=$inventory.Count;new_adapted_matches=$summary.new_adapted_matches}|ConvertTo-Json
