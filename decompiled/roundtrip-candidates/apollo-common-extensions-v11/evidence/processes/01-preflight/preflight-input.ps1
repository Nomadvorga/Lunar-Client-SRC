$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$own=$PSScriptRoot
$ev=Join-Path $own 'evidence'
New-Item -ItemType Directory -Path $ev -Force | Out-Null
function Hash($p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save($o,$p) { $o | ConvertTo-Json -Depth 40 | Set-Content -LiteralPath $p -Encoding utf8NoBOM }
$paths=@(
    'decompiled/roundtrip-candidates/cycle-v10-coordination/README.md',
    'decompiled/roundtrip-candidates/cycle-v9-coordination/README.md',
    'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'
)
for($i=1;$i -le 8;$i++) { $paths+=('decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{0:D3}.json' -f $i) }
$paths+='decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json'
$records=@()
foreach($rel in $paths) {
    $p=Join-Path $root $rel
    if(-not (Test-Path -LiteralPath $p -PathType Leaf)) { throw "Required latest available input missing: $rel" }
    $records+=,@{path=$rel;resolved_path=(Resolve-Path $p).Path;bytes=(Get-Item $p).Length;sha256=(Hash $p);timing='after initial read; preflight observation only'}
}
$coord='decompiled/roundtrip-candidates/cycle-v11-coordination/README.md'
$reserve='decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'
$latestAdmission='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-008.json'
$admissionObjects=@()
for($i=1;$i -le 8;$i++) {
    $rel='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{0:D3}.json' -f $i
    $obj=Get-Content -Raw (Join-Path $root $rel) | ConvertFrom-Json -AsHashtable
    $admissionObjects+=,$obj
    if($i -gt 1) {
        $prev=$admissionObjects[$i-2]
        $prevPath='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{0:D3}.json' -f ($i-1)
        $rec=$records | Where-Object path -eq $prevPath
        if($obj.previous.path -cne $prevPath -or $obj.previous.sha256 -ne $rec.sha256 -or $obj.previous.ordinary -ne $prev.current.ordinary -or $obj.previous.adapted -ne $prev.current.adapted -or $obj.previous.union -ne $prev.current.union) { throw "Admission chain mismatch at $rel" }
    }
}
$first=$admissionObjects[0]
$v9rec=$records | Where-Object path -eq 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json'
if($first.previous.path -cne 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json' -or $first.previous.sha256 -ne $v9rec.sha256 -or $first.previous.union -ne 598) { throw 'v10 chain predecessor does not agree with latest v9 record' }
$latest=$admissionObjects[-1]
if($latest.current.union -ne ($latest.current.ordinary+$latest.current.adapted)) { throw 'Latest admitted counts do not sum' }
$missing=@($coord,$reserve | Where-Object { Test-Path -LiteralPath (Join-Path $root $_) })
if($missing.Count) { throw 'Unexpected v11 coordination input appeared during preflight' }
$phase=@{
    schema='apollo-common-extensions-v11-preflight-v1'
    status='BLOCKED_BEFORE_SOURCE_SELECTION'
    scope='common/model/value only; API/runtime excluded'
    latest_available_coordination='decompiled/roundtrip-candidates/cycle-v10-coordination/README.md'
    requested_v11_coordination=$coord
    requested_v11_coordination_present=$false
    requested_v11_reservations=$reserve
    requested_v11_reservations_present=$false
    only_available_reservations='decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'
    latest_available_admission=$latestAdmission
    v10_admission_chain_records=$admissionObjects.Count
    latest_admitted_counts=@{ordinary=$latest.current.ordinary;adapted=$latest.current.adapted;union=$latest.current.union}
    v9_starting_admitted_counts=@{ordinary=$first.previous.ordinary;adapted=$first.previous.adapted;union=$first.previous.union}
    all_v9_v10_accepted_identities_enumerated=$false
    active_peer_trees_inspected=0
    source_units_selected=0
    compiler_inputs_created=0
    full_nested_closure_measured=$false
    official_roundtrip_invoked=$false
    unchanged_strict_verifier_invoked=$false
    target_compiles=0
    strict_oracle_runs=0
    target_execution=0
    ordinary_additions=0
    adapted_additions=0
    complete_source_units=0
    blockers=@(
      'No v11 coordination instructions are present; latest available instructions are v10.',
      'No v11 reservation list is present; available v9 reservations do not enumerate the later v10 admitted identities.',
      'Enumerating later accepted identities from peer proposal trees could inspect active peer outputs; per request, active peer trees were not inspected.',
      'Without current complete reservations and compiler procedure, any source selection or official roundtrip could duplicate accepted work or violate current coordination.'
    )
    validations=@{admission_chain_records_checked=8;admission_chain_links_consistent=$true;v9_to_v10_baseline_link_consistent=$true;latest_admitted_identity_total=$latest.current.union;v11_coordination_absent=$true;v11_reservations_absent=$true}
    input_paths=$records
    limitations=@('Zero additions means zero validated by this blocked preflight, not an exhaustive survey of every common/model/value source.','No compiler, dependency, emitted-class, strict-report, or runtime claim is made.','All recorded input pins are after initial reads and do not prove historical timing.')
}
Save $records (Join-Path $ev 'input-hashes.json')
Save $phase (Join-Path $ev 'preflight.json')
$phase | ConvertTo-Json -Depth 40
