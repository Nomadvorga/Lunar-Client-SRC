#requires -Version 7.0
[CmdletBinding()]
param([Parameter(Mandatory)][ValidateSet('Preserve','Seal')][string]$Phase)
$ErrorActionPreference='Stop'
Set-StrictMode -Version Latest
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$own='decompiled/roundtrip-candidates/adapted-ledger-v5'
$baseline='fabric-mod/build/adapted-ledger-v5-baseline-04/ledger.json'
$fixtures='fabric-mod/build/adapted-ledger-v5-fixtures-03'
function Full([string]$p){Join-Path $root $p}
function Hash([string]$p){(Get-FileHash -LiteralPath (Full $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function Ref([string]$p){[ordered]@{path=$p;sha256=(Hash $p)}}
function ReadJson([string]$p){Get-Content -LiteralPath (Full $p) -Raw|ConvertFrom-Json -AsHashtable -Depth 100}
function NewJson([string]$p,$v){if(Test-Path -LiteralPath (Full $p)){throw "Refuse replacing sealed output $p"};[IO.File]::WriteAllText((Full $p),($v|ConvertTo-Json -Depth 100)+"`n",[Text.UTF8Encoding]::new($false))}
function CopyExact([string]$from,[string]$to){if(Test-Path -LiteralPath (Full $to)){throw "Refuse replacing preserved output $to"};[IO.File]::Copy((Full $from),(Full $to));if((Hash $from) -cne (Hash $to)){throw 'Preserved copy hash conflict'}}
function ProtectedRows {
    $before=ReadJson "$own/protected-before.json"
    return @(foreach($r in $before){$after=Hash $r.path;[ordered]@{path=$r.path;before_sha256=$r.sha256;after_sha256=$after;unchanged=($r.sha256 -ceq $after)}})
}
if($Phase -ceq 'Preserve'){
    $j=ReadJson $baseline;$f=ReadJson "$fixtures/summary.json"
    if($j.historical_adapted_unique -ne 23 -or $j.new_adapted_matches -ne 0 -or $j.new_ordinary_matches -ne 0 -or $j.final_selected_failures.Count -ne 8 -or $j.historical_not_selected.Count -ne 0){throw 'Baseline outcome changed'}
    if($f.status -cne 'PASS' -or $f.passed -ne 36 -or $f.failed -ne 0){throw 'Fixture outcome changed'}
    if($f.validator_sha256 -cne (Hash 'fabric-mod/tools/deobfuscation/New-AdaptedRoundtripLedgerV5.ps1') -or $f.test_script_sha256 -cne (Hash 'fabric-mod/tools/deobfuscation/Test-AdaptedRoundtripLedgerV5Evidence.ps1')){throw 'Validated tool snapshot changed'}
    CopyExact $baseline "$own/baseline-ledger.json"
    CopyExact "$fixtures/summary.json" "$own/fixtures-summary.json"
    CopyExact 'fabric-mod/build/adapted-ledger-v5-fixtures-01/progress.json' "$own/fixtures-attempt-01-progress.json"
    CopyExact 'fabric-mod/build/adapted-ledger-v5-fixtures-02/summary.json' "$own/fixtures-attempt-02-summary.json"
    if(@(Get-ChildItem -LiteralPath (Full $fixtures) -Recurse -File -Filter '*.class').Count -ne 0){throw 'Unexpected loose class fixture output'}
    [IO.Compression.ZipFile]::CreateFromDirectory((Full $fixtures),(Full "$own/fixture-evidence.zip"),[IO.Compression.CompressionLevel]::Optimal,$false)
    [void][IO.Directory]::CreateDirectory((Full "$own/historical-limitations"))
    $limits=@(foreach($name in @('validation.json','protected-delta.json','finalization-recovery.json')){
        $source="decompiled/roundtrip-candidates/config-v4/evidence/$name";$dest="$own/historical-limitations/config-v4-$name"
        CopyExact $source $dest
        [ordered]@{source=(Ref $source);preserved=(Ref $dest)}
    })
    NewJson "$own/historical-limitations/index.json" @{schema='adapted-ledger-v5-historical-limitations';config_v4_protected_set_equality=$false;historical_unrelated_shared_source_drift='fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java';measured_config_inputs_reported_unchanged=$true;evidence=$limits;disclosure='Preservation in this workstream does not retroactively repair the historical protected-set limitation.'}
    $finalObs=@($j.observations|Where-Object {$_.stage -ceq 'final-selected-scope'})
    NewJson "$own/baseline-result.json" ([ordered]@{
        schema='adapted-ledger-v5-baseline-result';status='PASS_WITH_HISTORICAL_LIMITATIONS';ledger=(Ref "$own/baseline-ledger.json");fixtures=(Ref "$own/fixtures-summary.json")
        original_jar_sha256=$j.original_jar_sha256;oracle_sha256=$j.oracle_sha256;ordinary_baseline=155;historical_nonordinary_adapted=23
        new_ordinary_match_entries=@();new_adapted_match_entries=@();historical_adapted_entries=$j.historical_adapted_entries
        profiles=$j.scopes.Count;final_observations=$finalObs.Count;final_matched=@($finalObs|Where-Object {$_.status -ceq 'MATCH'}).Count
        final_mismatched=@($finalObs|Where-Object {$_.status -ceq 'MISMATCH'}).Count;final_unresolved=@($finalObs|Where-Object {$_.status -ceq 'UNRESOLVED'}).Count
        ordinary_match_overlaps=$j.ordinary_overlapping_match_observations;duplicate_nonordinary_match_observations=$j.duplicate_nonordinary_match_observations
        complete_raw_emission_observations=@($j.observations|Where-Object {$_.stage -ceq 'complete-compiler-emission'}).Count
        complete_raw_failures=@($j.observations|Where-Object {$_.stage -ceq 'complete-compiler-emission' -and $_.status -cne 'MATCH'}).Count
        all_retained_failure_observations=@($j.observations|Where-Object {$_.status -cne 'MATCH'}).Count
        final_selected_failures=$j.final_selected_failures;scope_results=$j.scopes
        compiler_invocations=0;oracle_invocations=0;target_class_execution=$false;runtime_parity=$false;whole_client_parity=$false
        limits=$j.limits
    })
    $catalog=ReadJson "$own/baseline-trust-catalog.json"
    $sealed=@($catalog.source_origins|Where-Object {$_.storage -ceq 'pinned-sealed-input'})
    $selected=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach($r in $catalog.files){[void]$selected.Add($r.path)}
    $unused=@(Get-ChildItem -LiteralPath (Full "$own/payload") -File|ForEach-Object {[IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/')}|Where-Object {-not $selected.Contains($_)}|Sort-Object)
    NewJson "$own/evidence-closure.json" ([ordered]@{schema='adapted-ledger-v5-evidence-closure';selection=(Ref "$own/baseline-selection.json");catalog=(Ref "$own/baseline-trust-catalog.json");sealed_durable_audits_referenced_in_place=$sealed;ignored_build_files_required_by_final_selection=@($catalog.files|Where-Object {$_.path.StartsWith('fabric-mod/build/')}|ForEach-Object path);unselected_setup_payloads=@($unused|ForEach-Object {Ref $_});unselected_setup_payloads_are_proof=$false;fixture_evidence=(Ref "$own/fixture-evidence.zip");disclosure='Raw/final strict reports and candidate-only class archives are preserved exactly. Nine existing durable audits are pinned in place to avoid copying user-home paths. Unselected setup payloads left by adapter development are not evidence for added proof.'})
    NewJson "$own/historical-carry-receipt.json" ([ordered]@{schema='adapted-ledger-historical-carry-v5';prior_index=$j.historical_baseline;ledger=(Ref "$own/baseline-ledger.json");selection=$j.selection;trust_catalog=$j.trust_catalog;no_replay=$true;new_proof=$false;unique_nonordinary_entries=23;entries=$j.historical_adapted_entries;ordinary_overlap_observations=$j.ordinary_overlapping_match_observations;duplicate_nonordinary_observations=$j.duplicate_nonordinary_match_observations;compile_exit_4_scope='events-enum';events_enum_accepted_level='Original historical MATCH observation from partial failed compilation; not new proof';all_saved_failure_observations_retained=$true;report_difference_limit='Existing strict reports retain at most 40 differing facts and may truncate long fact values. No missing fact reconstruction is claimed.'})
    $rows=ProtectedRows
    if(@($rows|Where-Object {-not $_.unchanged}).Count){throw 'Protected input drift detected'}
    Write-Output "Preserved exact ledger, 36-test suite archive, carry receipt and historical limitations; $($rows.Count) original protected inputs unchanged."
    return
}
$rows=ProtectedRows
if(@($rows|Where-Object {-not $_.unchanged}).Count){throw 'Protected input drift detected'}
$j=ReadJson "$own/baseline-ledger.json"
$consumed=@(foreach($r in $j.protected_inputs){$after=Hash $r.path;if($after -cne $r.before_sha256){throw "Consumed evidence drift: $($r.path)"};[ordered]@{path=$r.path;before_sha256=$r.before_sha256;after_sha256=$after;unchanged=$true}})
$context=ReadJson "$own/compiler-context/index.json"
$contextRows=@(foreach($s in $context.scopes){foreach($r in $s.saved_context){if((Hash $r.source) -cne $r.sha256 -or (Hash $r.preserved) -cne $r.sha256){throw 'Supplementary compiler context changed'};[ordered]@{scope=$s.scope;source=$r.source;preserved=$r.preserved;before_sha256=$r.sha256;after_sha256=(Hash $r.source);unchanged=$true}}})
NewJson "$own/protected-hashes.json" ([ordered]@{schema='adapted-ledger-v5-protected-hashes';all_initial_protected_inputs_unchanged=$true;initial_protected_input_count=$rows.Count;initial_protected_inputs=$rows;all_consumed_evidence_unchanged=$true;consumed_evidence_count=$consumed.Count;consumed_evidence=$consumed;supplementary_saved_compiler_context=$contextRows;historical_config_v4_protected_set_limitation_retained=$true})
$extra=@('fabric-mod/tools/deobfuscation/New-AdaptedRoundtripLedgerV5.ps1','fabric-mod/tools/deobfuscation/Test-AdaptedRoundtripLedgerV5Evidence.ps1','fabric-mod/docs/deobfuscation/roundtrip/adapted-ledger-v5.md')
$files=@(Get-ChildItem -LiteralPath (Full $own) -File -Recurse|ForEach-Object {[IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/')})+ $extra
if(@($files|Where-Object {$_.EndsWith('.class',[StringComparison]::OrdinalIgnoreCase)}).Count){throw 'Loose class output in durable owned scope'}
if($files -contains "$own/inventory.json"){throw 'Inventory already sealed'}
$artifacts=@(foreach($p in @($files|Sort-Object -Unique -CaseSensitive)){[ordered]@{path=$p;sha256=(Hash $p);bytes=(Get-Item -LiteralPath (Full $p)).Length}})
NewJson "$own/inventory.json" ([ordered]@{schema='adapted-ledger-v5-terminal-inventory';artifact_count=$artifacts.Count;excluded_self="$own/inventory.json";path_base='repository root';artifacts=$artifacts})
$inventory=ReadJson "$own/inventory.json"
foreach($r in $inventory.artifacts){if((Hash $r.path) -cne $r.sha256){throw "Final inventory readback conflict: $($r.path)"}}
Write-Output "SEALED: $($artifacts.Count) durable artifacts; protected=$($rows.Count) unchanged; inventory SHA256=$(Hash "$own/inventory.json")"
