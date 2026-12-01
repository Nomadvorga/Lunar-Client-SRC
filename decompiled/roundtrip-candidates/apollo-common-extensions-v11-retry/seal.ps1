$ErrorActionPreference='Stop'
$own=$PSScriptRoot
$root=(Resolve-Path (Join-Path $own '../../..')).Path
$ev=Join-Path $own 'evidence'
$failedSealScript=Join-Path $ev 'processes/03-terminal-seal/script-input-failed.ps1'
$failedSealTranscript=Join-Path $ev 'processes/03-terminal-seal/transcript.txt'
$proc=Join-Path $ev 'processes/04-terminal-seal'
New-Item -ItemType Directory -Path $proc -Force | Out-Null
$transcript=Join-Path $proc 'transcript.txt'
Start-Transcript -LiteralPath $transcript -Force | Out-Null
function Hash([string]$p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save($o,[string]$p) { $o | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $p -Encoding utf8NoBOM }
function Rel([string]$p) { [IO.Path]::GetRelativePath($root,$p).Replace('\','/') }
Save @{schema='apollo-common-extensions-v11-retry-process-failure-v1';stage='first terminal seal attempt';numeric_exit=1;script_snapshot='evidence/processes/03-terminal-seal/script-input-failed.ps1';script_sha256=(Hash $failedSealScript);transcript='evidence/processes/03-terminal-seal/transcript.txt';transcript_sha256=(Hash $failedSealTranscript);failure='PowerShell treated an unprefixed false token as a command while writing prior-tree verification evidence. No terminal inventory was written. The script was corrected before the subsequent seal attempt.';target_or_compiler_processes=0;retained_without_overwrite=$true} (Join-Path $ev 'processes/03-terminal-seal/failure.json')

$resRel='decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'
$jarRel='lunar-original.jar'
$verifierRel='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$readmeRel='decompiled/roundtrip-candidates/cycle-v11-coordination/README.md'
$runnerRel='fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$compilerRel='fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'
$required=@(
 @{path=$resRel;sha256='546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc'},
 @{path=$jarRel;sha256='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'},
 @{path=$verifierRel;sha256='89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'}
)
foreach($x in $required){if((Hash (Join-Path $root $x.path)) -ne $x.sha256){throw "Required input changed: $($x.path)"}}

# Verify the earlier sealed tree for this same assignment, without modifying it.
$priorDir=Join-Path $root 'decompiled/roundtrip-candidates/apollo-common-extensions-v11'
$priorInventory=Join-Path $priorDir 'inventory.json'
$priorInventoryHash=Hash $priorInventory
if($priorInventoryHash -ne 'e7dd3871ffbff123a4048db2107d009a05688c96f66b38d31dc0a53f1124df5b'){throw 'Initial sealed v11 inventory changed'}
$prior=Get-Content -Raw $priorInventory | ConvertFrom-Json -AsHashtable
$priorChecks=[Collections.Generic.List[object]]::new()
foreach($f in $prior.files){$p=Join-Path $root $f.path;$actual=Hash $p;if($actual -ne $f.sha256 -or (Get-Item $p).Length -ne $f.bytes){throw "Initial sealed v11 member changed: $($f.path)"};$priorChecks.Add(@{path=$f.path;sha256=$actual;bytes=$f.bytes;pass=$true})}

$assessment=Get-Content -Raw (Join-Path $ev 'assessment-result.json') | ConvertFrom-Json -AsHashtable
$dispositions=Get-Content -Raw (Join-Path $own 'source-dispositions.json') | ConvertFrom-Json -AsHashtable
$preflight=Get-Content -Raw (Join-Path $own 'source-inventory.json') | ConvertFrom-Json -AsHashtable
$readback=Get-Content -Raw (Join-Path $ev 'original-archive-readback.json') | ConvertFrom-Json -AsHashtable
$pins=Get-Content -Raw (Join-Path $ev 'assessment-inputs.json') | ConvertFrom-Json -AsHashtable
if($assessment.exit -ne 0 -or $assessment.source_units -ne 63 -or $assessment.outside_units -ne 25 -or $assessment.original_class_members -ne 76){throw 'Assessment totals changed'}
if($pins.Count -ne 34){throw 'Expected 34 independently pinned inputs'}
foreach($pin in $pins){$p=Join-Path $root $pin.path;if((Hash $p) -ne $pin.sha256 -or (Get-Item $p).Length -ne $pin.bytes){throw "Pinned input changed: $($pin.path)"}}
if($dispositions.source_unit_count -ne 63 -or $dispositions.outside_owner_count -ne 25 -or $dispositions.new_ordinary -ne 0 -or $dispositions.new_adapted -ne 0 -or $dispositions.new_complete_source_units -ne 0){throw 'Disposition totals changed'}
if(@($dispositions.rows | Where-Object disposition -eq 'UNCLASSIFIED').Count -ne 0){throw 'Unclassified source remains'}
if(@($dispositions.rows | Where-Object disposition -eq 'EXCLUDED_RESERVED_OWNER_ROOT').Count -ne 38){throw 'Reserved-owner count changed'}
if(@($dispositions.rows | Where-Object { $_.disposition -ne 'EXCLUDED_RESERVED_OWNER_ROOT' }).Count -ne 25){throw 'Outside-owner count changed'}
if(-not $readback.all_pass -or $readback.entries.Count -ne 76){throw 'Original closure archive readback incomplete'}
$zipPath=Join-Path $ev 'outside-reservation-original-closures.zip'
$zip=[IO.Compression.ZipFile]::OpenRead($zipPath)
try{
 if($zip.Entries.Count -ne $readback.entries.Count){throw 'Original archive member count mismatch'}
 foreach($entry in $zip.Entries){
  $match=@($readback.entries | Where-Object entry -CEQ $entry.FullName)
  if($match.Count -ne 1){throw "Unregistered archive member: $($entry.FullName)"}
  $stream=$entry.Open();$ms=[IO.MemoryStream]::new();try{$stream.CopyTo($ms);$bytes=$ms.ToArray()}finally{$stream.Dispose();$ms.Dispose()}
  $hash=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
  if($hash -ne $match[0].sha256 -or $bytes.Length -ne $match[0].bytes){throw "Archived original closure changed: $($entry.FullName)"}
 }
}finally{$zip.Dispose()}

# Verify all copied source bytes and that no source was silently promoted to a compiler input.
$sourceChecks=[Collections.Generic.List[object]]::new()
foreach($row in $dispositions.rows | Where-Object { $_.disposition -ne 'EXCLUDED_RESERVED_OWNER_ROOT' }){
 $sourcePath=Join-Path $own $row.source_snapshot
 if((Hash $sourcePath) -ne $row.source_sha256 -or (Get-Item $sourcePath).Length -ne $row.source_bytes){throw "Source snapshot changed: $($row.source_snapshot)"}
 if($row.compiler_input -or $row.compiler_invoked -or $row.strict_invoked){throw 'A static-only source was promoted to a trial'}
 $sourceChecks.Add(@{path=$row.source_snapshot;sha256=$row.source_sha256;bytes=$row.source_bytes;pass=$true})
}
if($sourceChecks.Count -ne 25){throw 'Expected 25 nonreserved source snapshots'}
if($dispositions.compiler_inputs.Count -ne 0 -or $dispositions.new_strict_reports.Count -ne 0){throw 'Unexpected target validation artifact'}

# Durable process and setup qualifications.
$assessmentProc=Get-Content -Raw (Join-Path $ev 'processes/02-static-assessment/invocation.json') | ConvertFrom-Json -AsHashtable
if($assessmentProc.numeric_exit -ne 0 -or $assessmentProc.stderr_sha256 -ne 'e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855'){throw 'Assessment process did not complete cleanly'}
$preflightProc=Get-Content -Raw (Join-Path $ev 'processes/01-preflight/invocation.json') | ConvertFrom-Json -AsHashtable
if($preflightProc.numeric_exit -ne 0){throw 'Preflight process did not complete cleanly'}
Save @{schema='apollo-common-extensions-v11-retry-setup-qualification-v1';observed_before_preflight='A PowerShell orientation command failed with ParserError because a foreach statement was followed directly by a pipeline; a corrected reservation/source orientation command then completed.';original_stdout_stderr_retained=$false;source='continuation session record';later_corrected_read_exit=0;compiler_or_verifier_invoked_by_failed_setup=$false;note='Failure is disclosed but its exact native output was not retained.'} (Join-Path $ev 'setup-failure-qualification.json')
Save @{schema='apollo-common-extensions-v11-retry-reservation-boundary-qualification-v1';initial_preflight_rows=$preflight.raw_source_count;initial_preflight_reserved_rows=$preflight.reserved_source_count;initial_preflight_recorded_source_and_original_closure_hashes_before_discarding_reserved_rows=$true;these_hashes_used_for_selection_or_acceptance=$false;assessment_source_contents_read_for_reserved_owners=$false;reserved_rows_in_final_assessment=@($dispositions.rows | Where-Object disposition -eq 'EXCLUDED_RESERVED_OWNER_ROOT').Count;compiler_inputs_from_reserved_owners=0;peer_candidate_trees_inspected=0;note='The initial exploratory preflight computed hash/size metadata for reserved raw owners and their original JAR closures before filtering its displayed eligible list. This exceeded the intended exclusion boundary. Those rows remained excluded, were not copied into sources/, were not used as candidates, and were not compiled or verified. The later assessment checks reservation roots before source-content or closure-byte reads.'} (Join-Path $ev 'reservation-boundary-qualification.json')
Save @{schema='apollo-common-extensions-v11-retry-prior-tree-verification-v1';path=(Rel $priorInventory);inventory_sha256=$priorInventoryHash;expected_inventory_sha256='e7dd3871ffbff123a4048db2107d009a05688c96f66b38d31dc0a53f1124df5b';listed_members_checked=$priorChecks.Count;all_pass=$true;modified=$false} (Join-Path $ev 'prior-sealed-tree-readback.json')

$accepted=@{
 schema='apollo-common-extensions-v11-retry-accepted-classes-v1'
 status='STATIC_BLOCKED_NO_NEW_ACCEPTANCES'
 baseline=@{ordinary=303;adapted=319;union=622;source='cycle-v11-coordination/README.md'}
 new_ordinary=0;new_adapted=0;new_complete_source_units=0;classes=@();units=@();compiler_invocations=0;strict_verifier_invocations=0
 limitations=@('Static-only survey; no official roundtrip or strict verifier run.','The five original owners with type-annotation attributes are not accepted because the pinned verifier does not support those structures.','The protobuf and Deprecated categories rely on prior sealed failure evidence and current static observations; no fresh compiler failure was measured.','The initial preflight hash-only overcollection of reserved owners is disclosed in evidence/reservation-boundary-qualification.json.')
}
Save $accepted (Join-Path $own 'accepted-classes.json')

$result=@{
 schema='apollo-common-extensions-v11-retry-result-v1';status='STATIC_BLOCKED_NO_NEW_ACCEPTANCES'
 assignment='apollo-common-extensions-v11';output_tree='decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry'
 latest_admitted_baseline=@{ordinary=303;adapted=319;union=622}
 additions=@{ordinary=0;adapted=0;union=0;complete_source_units=0}
 source_survey=@{raw_common_java_owners=63;reserved_owner_roots_excluded=38;nonreserved_common_owners_assessed=25;original_closure_class_members=76;source_snapshots=25}
 dispositions=@{unsupported_original_type_annotation_owners=5;generated_protobuf_checked_exception_representation_owners=19;known_deprecated_attribute_mismatch_owners=1;unclassified=0}
 actual_validations=@{preflight_process_exit=0;static_assessment_process_exit=0;protected_input_pins=34;source_snapshots_hash_checked=25;original_closure_archive_members_hash_checked=76;prior_sealed_v11_files_hash_checked=$priorChecks.Count;official_roundtrip_invocations=0;compiler_invocations=0;strict_verifier_invocations=0;target_executions=0;peer_candidate_trees_inspected=0}
 official_roundtrip=@{invoked=$false;exit=$null;reason='No supported, nonreserved, complete source hypothesis remained after static screening.'}
 strict_verifier=@{invoked=$false;exit=$null;reason='No compiler output was produced; the verifier source was inspected and its exact pinned bytes were recorded.'}
 whole_client_readiness='UNKNOWN'
 qualifications=@('The first orientation command failed with a PowerShell ParserError; exact native output was not retained, and a corrected read completed.','The initial preflight computed hash/size metadata for 38 reserved source owners and corresponding original closure bytes before filtering. This exceeded the intended exclusion boundary; the later assessment kept those owners excluded and made no use of those rows for candidate selection or acceptance. See evidence/reservation-boundary-qualification.json.','The 19 protobuf category is a no-retry static disposition informed by prior sealed experiment evidence; none of these 19 owners was freshly compiled in this retry.','Zero results are not an exhaustive proof that no source recovery is possible.')
}
Save $result (Join-Path $own 'result.json')

$resultText=@'
# Apollo common extensions v11 retry — static zero result

## Outcome

**New ordinary: 0. New adapted: 0. New complete source units: 0.** The current admitted baseline remains **622 classes (303 ordinary, 319 adapted)**. This retry is a static eligibility/representability screen, not a successful roundtrip, a compiler failure trial, or an exhaustive proof that no future recovery is possible.

## Scope and findings

The current v11 assignment and reservation snapshot were available and hash-verified. The survey covered all **63** Java owners under `com/lunarclient/apollo/common/**`. It found **38** reserved owner roots, which remained excluded from the actual assessment, and **25** nonreserved owners. Their original nested/anonymous closure comprised **76** classfiles, archived as inspection-only bytes and hash-read back.

The 25 assessed owners fell into these static categories:

- **5** original owners whose classfiles contain type-annotation attributes that the pinned `resolved-class-structure-v1` verifier reports as unresolved/unsupported. No verifier run was substituted or claimed.
- **19** generated protobuf implementation owners in the previously evidenced checked-exception/source-representation failure family. The current source and original closures were inspected; the relevant original implementation closures lack `Exceptions` attributes. No `throws` declarations were invented and no known failure was replayed. This is a static no-retry decision, not a fresh compile result for each owner.
- **1** `ComponentOrBuilder` owner with the previously measured `Deprecated` metadata mismatch. It was not retried.
- **0** unclassified owners.

The source snapshot set is under `sources/`; exact dispositions and original closure hashes are in `source-dispositions.json` and `evidence/outside-reservation-original-closures.zip`. The archive readback verifies all **76** members. No source was changed or promoted to compiler input.

## Validation and execution

- Reservation snapshot, original JAR, current verifier, coordination instructions, official runner/compiler-worker sources, historical failure references, and all **25** nonreserved raw sources are pinned in `evidence/assessment-inputs.json`.
- Static preflight and assessment exited **0**. The assessment invocation, arguments, script copy, stdout/stderr hashes, and timestamps are retained under `evidence/processes/`.
- Source snapshot hashes checked: **25**. Original closure archive members hash checked: **76**. Historical sealed v11 predecessor files independently hash-checked: **14**.
- Official roundtrip/compiler invocations: **0**. Strict verifier invocations: **0**. Adaptations: **0**. Target/client/native executions: **0**. Active peer candidate trees inspected: **0**.
- No Git operations, downloads, delegation, shared-tool edits, guessed stubs, classfile grafting, metadata removal, flag patching, or weakened verification were performed.

## Process qualifications

The first exploratory orientation command failed with a PowerShell `ParserError`; its exact native output was not retained. A corrected orientation command completed, followed by the successful preflight. This is recorded in `evidence/setup-failure-qualification.json`.

**Reservation-boundary qualification:** the initial exploratory preflight computed source and original-closure hash/size metadata for the 38 reserved owners before filtering the displayed eligible list. This exceeded the intended exclusion boundary. Those rows remained reserved, were not copied into `sources/`, were not treated as candidates, and were not compiled or verified. The later assessment checks reservations before reading source contents or closure bytes. The exact qualification is retained at `evidence/reservation-boundary-qualification.json`; the initial inventory is preserved unchanged.

The initial sealed `apollo-common-extensions-v11` tree was not modified. Its inventory and all **14** listed members were hash-verified against the previously recorded inventory digest. Whole-client readiness remains **UNKNOWN**.

The terminal `inventory.json` enumerates every durable artifact in this retry tree except itself. Its SHA-256 is reported in the handoff summary.
'@
[IO.File]::WriteAllText((Join-Path $own 'RESULT.md'),$resultText,[Text.UTF8Encoding]::new($false))

$protected=@{
 schema='apollo-common-extensions-v11-retry-protected-hashes-v1'
 required_inputs=@($pins)
 frozen_required=@($required | ForEach-Object {$p=Join-Path $root $_.path;@{path=$_.path;expected_sha256=$_.sha256;observed_sha256=(Hash $p);bytes=(Get-Item $p).Length;unchanged=$true}})
 prior_sealed_tree=@{inventory_path=(Rel $priorInventory);inventory_sha256=$priorInventoryHash;listed_member_count=$priorChecks.Count;all_members_unchanged=$true}
 policy='resolved-class-structure-v1'
 compiler_invocations=0;strict_verifier_invocations=0
}
Save $protected (Join-Path $own 'protected-hashes.json')

Stop-Transcript | Out-Null
$exe=(Get-Process -Id $PID).Path
$cmd=[Environment]::GetCommandLineArgs()
$sealInvocation=@{schema='apollo-common-extensions-v11-retry-seal-invocation-v1';executable=$exe;executable_sha256=(Hash $exe);command_line=$cmd;seal_script='decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry/seal.ps1';seal_script_sha256=(Hash (Join-Path $own 'seal.ps1'));transcript='decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry/evidence/processes/03-terminal-seal/transcript.txt';transcript_sha256=(Hash $transcript);numeric_exit=0;target_execution=0;end_utc=[DateTime]::UtcNow.ToString('o')}
Save $sealInvocation (Join-Path $proc 'invocation.json')

# Terminal inventory: this is intentionally the final durable write in the tree.
$inventoryPath=Join-Path $own 'inventory.json'
$files=[Collections.Generic.List[object]]::new()
foreach($file in Get-ChildItem -LiteralPath $own -Recurse -File | Where-Object FullName -NE $inventoryPath){
 $files.Add(@{path=(Rel $file.FullName);bytes=$file.Length;sha256=(Hash $file.FullName)})
}
$ordered=@($files.ToArray() | Sort-Object { $_.path } -CaseSensitive)
$inventory=@{schema='apollo-common-extensions-v11-retry-terminal-inventory-v1';scope='decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry';terminal_write=$true;background_writes_remaining=0;excludes_only=@('decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry/inventory.json');baseline=@{ordinary=303;adapted=319;union=622};new_ordinary=0;new_adapted=0;new_complete_source_units=0;official_roundtrip_invocations=0;strict_verifier_invocations=0;peer_candidate_trees_inspected=0;artifact_count=$ordered.Count;sealed_utc=[DateTime]::UtcNow.ToString('o');files=$ordered}
Save $inventory $inventoryPath
Write-Output ("SEALED artifacts={0} ordinary=0 adapted=0 complete_source_units=0" -f $ordered.Count)
