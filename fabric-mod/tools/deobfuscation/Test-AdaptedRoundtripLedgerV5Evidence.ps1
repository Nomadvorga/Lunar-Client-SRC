#requires -Version 7.0
<# New ledger-only fixtures. No historical fixture suite/compiler/oracle replay. #>
[CmdletBinding()]
param(
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '../../..'),
    [string]$OutputDirectory = ('fabric-mod/build/adapted-ledger-v5-fixtures-'+[guid]::NewGuid().ToString('N'))
)
$ErrorActionPreference='Stop'
Set-StrictMode -Version Latest
$root=[IO.Path]::GetFullPath((Resolve-Path -LiteralPath $WorkspaceRoot).Path)
$validator=Join-Path $PSScriptRoot 'New-AdaptedRoundtripLedgerV5.ps1'
$basePath=Join-Path $root 'decompiled/roundtrip-candidates/adapted-ledger-v5/baseline-selection.json'
$base=Get-Content -LiteralPath $basePath -Raw|ConvertFrom-Json -AsHashtable -Depth 100
$base.scopes=@($base.scopes|Where-Object {$_.id -cin @('coordinates','captured-fields')})
if($base.scopes.Count -ne 2){throw 'Expected two authentic source scopes for ledger fixtures'}
if($OutputDirectory -notmatch '^fabric-mod/build/adapted-ledger-v5-[a-zA-Z0-9-]+$'){throw 'Fresh owned build directory required'}
$out=Join-Path $root $OutputDirectory
if(Test-Path -LiteralPath $out){throw 'Refuse reused fixtures directory'}
[void][IO.Directory]::CreateDirectory($out)
$rows=[Collections.Generic.List[object]]::new()
$counter=0
function Hash([string]$Path){(Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()}
function Clone($Value){ConvertFrom-Json -InputObject ($Value|ConvertTo-Json -Depth 100) -AsHashtable -Depth 100}
function WriteJson([string]$Relative,$Value){$full=Join-Path $root $Relative;[IO.File]::WriteAllText($full,($Value|ConvertTo-Json -Depth 100)+"`n",[Text.UTF8Encoding]::new($false));return @{path=$Relative;sha256=(Hash $full)}}
function Pin([string]$Relative){@{path=$Relative;sha256=(Hash (Join-Path $root $Relative))}}
function ReadRef($Ref){Get-Content -LiteralPath (Join-Path $root $Ref.path) -Raw|ConvertFrom-Json -AsHashtable -Depth 100}
function AllRefs($Value,$Map){
    if($Value -is [Collections.IDictionary]){
        if($Value.Contains('path') -and $Value.Contains('sha256') -and $Value.path -is [string]){$Map[$Value.path]=@{path=$Value.path;sha256=$Value.sha256}}
        foreach($v in $Value.Values){AllRefs $v $Map}
    }elseif($Value -is [array]){foreach($v in $Value){AllRefs $v $Map}}
}
function MutateFinal($m,$dir,[scriptblock]$Change){$j=ReadRef $m.scopes[0].report;& $Change $j;$m.scopes[0].report=WriteJson "$dir/changed-strict.json" $j}
function Case([string]$Name,[scriptblock]$Change,[string]$Expected='PASS'){
    $script:counter++
    $dir="$OutputDirectory/$('{0:d2}' -f $script:counter)-$Name"
    [void][IO.Directory]::CreateDirectory((Join-Path $root $dir))
    $m=Clone $base
    $null=& $Change $m $dir
    $selection=WriteJson "$dir/selection.json" $m
    $refs=@{};AllRefs $m $refs
    # This is a fixture trust anchor. Synthetic output is explicitly never new proof.
    $catalog=@{schema='adapted-ledger-trust-catalog-v5';kind='synthetic-fixture';selection=$selection;files=@($refs.Values|Sort-Object path)}
    if($Name -ceq 'rehashed-report-outside-authority'){$catalog.files=@($catalog.files|Where-Object {$_.path -cne $m.scopes[0].report.path})}
    $catalogPin=WriteJson "$dir/trust.json" $catalog
    $output="$dir/ledger.json";$actual='PASS';$message='';$success=$false
    try{
        $log=& $validator -Selection $selection.path -TrustCatalog $catalogPin.path -CatalogSha256 $catalogPin.sha256 -OutputFile $output -WorkspaceRoot $root 2>&1
        $message=($log|Out-String).Trim()
        if($Expected -cne 'PASS'){throw "Fixture unexpectedly accepted: $Name"}
        $j=Get-Content -LiteralPath (Join-Path $root $output) -Raw|ConvertFrom-Json
        if($j.evidence_kind -cne 'synthetic-fixture' -or $j.new_adapted_matches -ne 0 -or $j.new_ordinary_matches -ne 0){throw 'Synthetic fixture acquired a production proof claim'}
        if($Name -ceq 'positive-complete-scopes-and-dedup'){
            if($j.historical_adapted_unique -ne 3 -or $j.duplicate_nonordinary_match_observations -ne 1 -or $j.final_selected_failures.Count -ne 2 -or $j.final_selected_observations -ne 6){throw 'Expected exact complete-scope dedup/failure totals'}
        }
        $success=$true
    }catch{
        $message=$_.Exception.Message
        if($Expected -cne 'PASS' -and $message.Contains($Expected,[StringComparison]::Ordinal) -and -not (Test-Path -LiteralPath (Join-Path $root $output))){$actual=$Expected;$success=$true}
        else{$actual='UNEXPECTED_FAILURE'}
    }
    $rows.Add([ordered]@{name=$Name;expected=$Expected;actual=$actual;passed=$success;message=$message;selection=$selection;catalog=$catalogPin;output_exists=(Test-Path -LiteralPath (Join-Path $root $output))})
    $null=WriteJson "$OutputDirectory/progress.json" @{schema='adapted-ledger-v5-fixture-progress';tests=@($rows.ToArray())}
    if(-not $success){throw "Fixture failed $Name : $message"}
}
Case 'positive-complete-scopes-and-dedup' {param($m,$d)}
Case 'positive-observation-only-no-promotion' {param($m,$d) $m.scopes[1].mode='observation-only'}
Case 'counter-forgery' {param($m,$d) MutateFinal $m $d {param($r) $r.matched=99}} 'STRICT_COUNTER_MISMATCH'
Case 'fractional-counter-forgery' {param($m,$d) MutateFinal $m $d {param($r) $r.selected=3.0}} 'STRICT_INTEGER_COUNTER_REQUIRED'
Case 'incomplete-strict-report' {param($m,$d) MutateFinal $m $d {param($r) $r.results=@($r.results|Select-Object -Skip 1);$r.selected=2;$r.matched=2}} 'INCOMPLETE_STRICT_REPORT'
Case 'unknown-oracle-policy' {param($m,$d) MutateFinal $m $d {param($r) $r.policy='forged-lenient-policy'}} 'STRICT_REPORT_IDENTITY'
Case 'false-scope-success' {param($m,$d) MutateFinal $m $d {param($r) $r.selected_scope_matches=$false}} 'FALSE_SCOPE_SUCCESS'
Case 'match-containing-difference' {param($m,$d) MutateFinal $m $d {param($r) $r.results[0].differences=@(@{fact='forged';original='x';recompiled='y'})}} 'MATCH_WITH_FAILURE_FACTS'
Case 'mutated-original-class-hash' {param($m,$d) MutateFinal $m $d {param($r) $r.results[0].original_sha256=('0'*64)}} 'ORIGINAL_CLASS_HASH_MISMATCH'
Case 'mutated-candidate-class-hash' {param($m,$d) MutateFinal $m $d {param($r) $r.results[0].recompiled_sha256=('0'*64)}} 'STRICT_ENTRY_OR_CANDIDATE_CONFLICT'
Case 'rehashed-report-outside-authority' {param($m,$d) $m.scopes[0].mode='observation-only';$m.scopes[0].report=WriteJson "$d/forged-location.json" (ReadRef $m.scopes[0].report)} 'EVIDENCE_NOT_AUTHENTICATED_BY_CATALOG'
Case 'missing-source-owner' {param($m,$d) $m.scopes[0].source_owners=@()} 'INCOMPLETE_COMPILER_SOURCE_SCOPE'
Case 'wrong-declared-owner' {param($m,$d) $m.scopes[0].source_owners[0].declared_owner='forged/Owner'} 'SOURCE_OWNER_NOT_DECLARED'
Case 'source-not-compiler-input' {param($m,$d) $m.scopes[0].source_owners[0].origin_path='forged/Owner.java'} 'SOURCE_NOT_RECORDED_COMPILER_INPUT'
Case 'missing-final-owner-binding' {param($m,$d) $m.scopes[0].bindings=@($m.scopes[0].bindings|Select-Object -Skip 1)} 'INCOMPLETE_FINAL_BINDINGS'
Case 'missing-chain-link' {param($m,$d) $m.scopes[0].chain=@($m.scopes[0].chain|Select-Object -Skip 1)} 'MISSING_TRANSFORMATION_CHAIN_LINK'
Case 'missing-stage-specification' {param($m,$d) $m.scopes[0].chain[0].specs=@()} 'MISSING_OR_UNJUSTIFIED_STAGE_SPEC'
Case 'missing-transform-tool' {param($m,$d) $m.scopes[0].chain[0].tools=@()} 'UNDOCUMENTED_TRANSFORMATION'
Case 'missing-class-link' {param($m,$d) $m.scopes[0].chain[0].links=@($m.scopes[0].chain[0].links|Select-Object -Skip 1)} 'INCOMPLETE_TRANSFORMATION_SCOPE'
Case 'mutated-chain-projection' {param($m,$d) $m.scopes[0].chain[0].links[0].input.value=('0'*64)} 'PROJECTION_MISMATCH'
Case 'duplicate-scope-id' {param($m,$d) $m.scopes[1].id=$m.scopes[0].id} 'DUPLICATE_OR_INVALID_SCOPE'
Case 'duplicate-final-entry' {param($m,$d) MutateFinal $m $d {param($r) $r.results[1]=Clone $r.results[0]}} 'STRICT_ENTRY_OR_CANDIDATE_CONFLICT'
Case 'duplicate-ordinary-entry' {param($m,$d) $o=ReadRef $m.ordinary_ledger;$o.structurally_matched_entries_any_batch+=@($o.structurally_matched_entries_any_batch[0]);$o.unique_structurally_matched_classes_any_batch++;$m.ordinary_ledger=WriteJson "$d/ordinary.json" $o} 'DUPLICATE_ORDINARY_ENTRY'
Case 'candidate-status-conflict' {
    param($m,$d)
    $copy=Clone $m.scopes[0];$copy.id='same-bytes-conflicting-status';$copy.mode='observation-only'
    $r=ReadRef $copy.report;$r.results[0].status='MISMATCH';$r.results[0].reason='synthetic conflicting observation';$r.results[0].differences=@(@{fact='synthetic';original='x';recompiled='y'});$r.matched--;$r.mismatched++;$r.selected_scope_matches=$false
    $copy.report=WriteJson "$d/conflicting.json" $r;$m.scopes+=@($copy)
} 'IDENTICAL_CANDIDATE_STATUS_CONFLICT'
Case 'unjustified-historical-receipt' {param($m,$d) $m.scopes[0].carry.no_replay=$false} 'UNJUSTIFIED_HISTORICAL_CARRY'
Case 'historical-blob-upgraded-by-new-report' {
    param($m,$d)
    $r=ReadRef $m.scopes[1].report
    foreach($x in $r.results){$x.status='MATCH';$x.reason='';$x.differences=@()};$r.matched=$r.selected;$r.mismatched=0;$r.selected_scope_matches=$true
    $m.scopes[1].report=WriteJson "$d/upgraded.json" $r
} 'HISTORICAL_REPORT_NOT_ATTESTED'
Case 'compiler-exit-forgery' {param($m,$d) $m.scopes[0].compilation.exit_code=0.5} 'COMPILE_EXIT_MISMATCH'
Case 'incomplete-emitted-inventory' {param($m,$d) $m.scopes[0].compilation.emitted_inventory.classes=@($m.scopes[0].compilation.emitted_inventory.classes|Select-Object -Skip 1)} 'INVENTORY_COUNT_MISMATCH'
Case 'duplicate-emitted-inventory' {param($m,$d) $m.scopes[0].compilation.emitted_inventory.classes[1]=Clone $m.scopes[0].compilation.emitted_inventory.classes[0]} 'DUPLICATE_OR_INVALID_INVENTORY'
Case 'unresolved-observation-retained' {
    param($m,$d)
    $m.scopes=@($m.scopes[1]);$m.scopes[0].mode='observation-only'
    MutateFinal $m $d {param($r) $x=@($r.results|Where-Object status -CEQ MISMATCH)[0];$x.status='UNRESOLVED';$x.reason='synthetic unsupported attribute';$x.differences=@();$r.mismatched--;$r.unresolved++}
}
Case 'positive-saved-baseline-cannot-become-new' {param($m,$d) foreach($s in $m.scopes){$s.mode='saved-measurement'}}
Case 'case-forged-status' {param($m,$d) MutateFinal $m $d {param($r) $r.results[0].status='match'}} 'STRICT_ENTRY_OR_CANDIDATE_CONFLICT'
Case 'hash-mutated-report-without-repin' {
    param($m,$d)
    $ref=WriteJson "$d/changed-bytes.json" (ReadRef $m.scopes[0].report)
    $ref.sha256=$m.scopes[0].report.sha256;$m.scopes[0].report=$ref
} 'HASH_DRIFT'
Case 'duplicate-json-keys' {
    param($m,$d)
    $p="$d/duplicate.json";[IO.File]::WriteAllText((Join-Path $root $p),'{"schema_version":1,"schema_version":1}')
    $m.scopes[0].report=Pin $p
} 'DUPLICATE_JSON_KEY'
Case 'absent-source-file' {param($m,$d) $m.scopes[0].source_owners[0].source.path="$d/missing.java"} 'MISSING_PIN'
Case 'path-traversal-source' {param($m,$d) $m.scopes[0].source_owners[0].source.path='../outside.java'} 'UNSAFE_PATH_SEGMENT'
$summary=[ordered]@{schema='adapted-ledger-v5-fixture-summary';status='PASS';tests=$rows.Count;passed=@($rows|Where-Object passed).Count;failed=@($rows|Where-Object {-not $_.passed}).Count;validator_sha256=(Hash $validator);test_script_sha256=(Hash $PSCommandPath);source_compilations=0;oracle_invocations=0;target_executions=0;synthetic_only=$true;results=@($rows.ToArray())}
$null=WriteJson "$OutputDirectory/summary.json" $summary
Write-Output "PASS: $($rows.Count) new ledger-only fixtures; $OutputDirectory/summary.json"
