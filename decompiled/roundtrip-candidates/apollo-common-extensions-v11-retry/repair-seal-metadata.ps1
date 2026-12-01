$ErrorActionPreference='Stop'
$own=$PSScriptRoot
$root=(Resolve-Path (Join-Path $own '../../..')).Path
$ev=Join-Path $own 'evidence'
$proc=Join-Path $ev 'processes/05-seal-metadata-repair'
New-Item -ItemType Directory -Path $proc -Force | Out-Null
$transcript=Join-Path $proc 'transcript.txt'
Start-Transcript -LiteralPath $transcript -Force | Out-Null
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Save($o,[string]$p){$o|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Rel([string]$p){[IO.Path]::GetRelativePath($root,$p).Replace('\','/')}

$inventoryPath=Join-Path $own 'inventory.json'
$priorInventory=Get-Content -Raw $inventoryPath|ConvertFrom-Json -AsHashtable
$priorInventoryHash=Hash $inventoryPath
foreach($f in $priorInventory.files){$p=Join-Path $root $f.path;if((Hash $p) -ne $f.sha256 -or (Get-Item $p).Length -ne $f.bytes){throw "Prior terminal inventory member mismatch: $($f.path)"}}
$priorCopies=Join-Path $ev 'processes/05-seal-metadata-repair'
Copy-Item -LiteralPath $inventoryPath -Destination (Join-Path $priorCopies 'superseded-terminal-inventory.json')

$invocationPath=Join-Path $ev 'processes/04-terminal-seal/invocation.json'
$invocation=Get-Content -Raw $invocationPath|ConvertFrom-Json -AsHashtable
Copy-Item -LiteralPath $invocationPath -Destination (Join-Path $priorCopies 'superseded-seal-invocation.json')
$actualTranscript='decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry/evidence/processes/04-terminal-seal/transcript.txt'
$transcriptPath=Join-Path $root $actualTranscript
if(-not (Test-Path -LiteralPath $transcriptPath)){throw 'Successful seal transcript is missing'}
$actualTranscriptHash=Hash $transcriptPath
$oldTranscriptPath=[string]$invocation.transcript
$oldTranscriptHash=[string]$invocation.transcript_sha256
$invocation.transcript=$actualTranscript
$invocation.transcript_sha256=$actualTranscriptHash
Save $invocation $invocationPath

$failureReport=@{
 schema='apollo-common-extensions-v11-retry-seal-attempts-v1'
 attempts=@(
  @{attempt=1;numeric_exit=1;stage='03-terminal-seal';failure='PowerShell parsed an unprefixed false token as a command while writing the prior-tree verification receipt.';native_transcript='evidence/processes/03-terminal-seal/transcript.txt';script_snapshot='evidence/processes/03-terminal-seal/script-input-failed.ps1';target_or_compiler_processes=0},
  @{attempt=2;numeric_exit=1;stage='04-terminal-seal bootstrap';failure='A follow-up script version referenced the Hash helper before defining it. The invocation exited before the seal stage initialized; no target compiler or verifier was run.';native_output_preserved=$false;script_snapshot_preserved=$false;target_or_compiler_processes=0},
  @{attempt=3;numeric_exit=0;stage='04-terminal-seal';failure=$null;transcript='evidence/processes/04-terminal-seal/transcript.txt';target_or_compiler_processes=0}
 )
 superseded_invocation_transcript_path=$oldTranscriptPath
 superseded_invocation_transcript_sha256=$oldTranscriptHash
 corrected_invocation_transcript_path=$actualTranscript
 corrected_invocation_transcript_sha256=$actualTranscriptHash
}
Save $failureReport (Join-Path $ev 'seal-attempts.json')

$resultPath=Join-Path $own 'result.json'
$result=Get-Content -Raw $resultPath|ConvertFrom-Json -AsHashtable
$result['sealing']=[ordered]@{attempts=@(1,1,0);successful_attempt=3;metadata_repair_exit=0;initial_inventory_sha256=$priorInventoryHash;seal_transcript_path_corrected=$true}
$result['qualifications']=@($result.qualifications)+@('Two terminal-seal script starts failed before a successful seal: the first had a boolean-token parsing error; the second referenced a hash helper before definition. The successful run exited 0. The original inventory and superseded invocation are retained in evidence/processes/05-seal-metadata-repair/.')
Save $result $resultPath

$resultMd=Join-Path $own 'RESULT.md'
$md=[IO.File]::ReadAllText($resultMd)
$addition=@'

The first terminal-seal script attempt exited **1** on a PowerShell boolean-token parsing error. A second bootstrap attempt exited **1** because a helper was referenced before definition; its native output and script snapshot were not retained. The corrected third attempt exited **0**. These non-target failures and the corrected transcript path are recorded in `evidence/seal-attempts.json`; the superseded inventory and invocation are retained under `evidence/processes/05-seal-metadata-repair/`.
'@
if(-not $md.Contains('The first terminal-seal script attempt exited')){[IO.File]::AppendAllText($resultMd,$addition,[Text.UTF8Encoding]::new($false))}

Stop-Transcript|Out-Null
$exe=(Get-Process -Id $PID).Path
$repairReceipt=@{schema='apollo-common-extensions-v11-retry-seal-metadata-repair-v1';executable=$exe;executable_sha256=(Hash $exe);command_line=[Environment]::GetCommandLineArgs();script='decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry/repair-seal-metadata.ps1';script_sha256=(Hash (Join-Path $own 'repair-seal-metadata.ps1'));numeric_exit=0;previous_inventory_sha256=$priorInventoryHash;corrected_seal_transcript=$actualTranscript;corrected_seal_transcript_sha256=$actualTranscriptHash;repair_transcript=(Rel $transcript);repair_transcript_sha256=(Hash $transcript);target_execution=0;end_utc=[DateTime]::UtcNow.ToString('o')}
Save $repairReceipt (Join-Path $proc 'invocation.json')

# Rebuild the terminal inventory as the final durable write.
$files=[Collections.Generic.List[object]]::new()
foreach($file in Get-ChildItem -LiteralPath $own -Recurse -File | Where-Object FullName -NE $inventoryPath){$files.Add(@{path=(Rel $file.FullName);bytes=$file.Length;sha256=(Hash $file.FullName)})}
$ordered=@($files.ToArray()|Sort-Object { $_.path } -CaseSensitive)
$terminal=@{schema='apollo-common-extensions-v11-retry-terminal-inventory-v1';scope='decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry';terminal_write=$true;background_writes_remaining=0;excludes_only=@('decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry/inventory.json');baseline=@{ordinary=303;adapted=319;union=622};new_ordinary=0;new_adapted=0;new_complete_source_units=0;official_roundtrip_invocations=0;strict_verifier_invocations=0;peer_candidate_trees_inspected=0;artifact_count=$ordered.Count;supersedes_inventory_sha256=$priorInventoryHash;sealed_utc=[DateTime]::UtcNow.ToString('o');files=$ordered}
Save $terminal $inventoryPath
Write-Output ("RESEALED artifacts={0} supersedes={1}" -f $ordered.Count,$priorInventoryHash)
