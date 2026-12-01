$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$ev=Join-Path $PSScriptRoot 'evidence'
function Hash($p) { (Get-FileHash -LiteralPath $p).Hash.ToLowerInvariant() }
function Json($o,$p) { $o | ConvertTo-Json -Depth 80 | Set-Content -LiteralPath $p -Encoding utf8NoBOM }
$carryDir=Join-Path $ev 'historical-context'
New-Item -ItemType Directory -Path $carryDir -Force | Out-Null
$carry=@()
foreach($item in @(
    @{scope='apollo-options-v5';trial='raw-support';files=@('strict-full.zip','strict.compact.json','report.json','trial.json','invocation.json','compile.log','compiler.args','source-inputs.json')},
    @{scope='apollo-protobuf-v6';trial='raw-messages';files=@('report.json','trial.json','invocation.json','compile.log','compiler.args','source-inputs.json','source-snapshots.zip')}
)) {
    foreach($f in $item.files) {
        $rel='decompiled/roundtrip-candidates/'+$item.scope+'/evidence/trials/'+$item.trial+'/'+$f
        $path=Join-Path $root $rel
        $dest=Join-Path $carryDir ($item.scope+'/'+$item.trial+'/'+$f)
        New-Item -ItemType Directory -Path (Split-Path $dest) -Force | Out-Null
        $before=Hash $path
        Copy-Item -LiteralPath $path -Destination $dest
        if((Hash $dest) -ne $before) { throw 'Historical carry changed' }
        $carry+=,@{source=$rel;sha256=$before;bytes=(Get-Item $path).Length;copy=[IO.Path]::GetRelativePath($PSScriptRoot,$dest).Replace('\','/');timing='before-copy current pin, historical provenance retained in copied records';role='context only; not new compiler/oracle measurement or admission'}
    }
}
Json @{files=$carry;new_measurements=0;exact_sources='Fresh selected compiler input set is empty; all 70 screened raw sources are snapshotted separately. Historical raw-messages source snapshots and raw-support source-input hashes retained.'} (Join-Path $ev 'historical-context.json')
$archiveChecks=@()
foreach($rel in @('evidence/original-inspection-only.zip','evidence/historical-context/apollo-options-v5/raw-support/strict-full.zip','evidence/historical-context/apollo-protobuf-v6/raw-messages/source-snapshots.zip')) {
    $p=Join-Path $PSScriptRoot $rel
    if(-not (Test-Path $p)) { throw 'Missing historical/partial archive' }
    $zip=[IO.Compression.ZipFile]::OpenRead($p)
    $entries=@()
    try {
        foreach($entry in $zip.Entries) {
            $s=$entry.Open();$ms=[IO.MemoryStream]::new()
            try { $s.CopyTo($ms);$b=$ms.ToArray() } finally { $s.Dispose();$ms.Dispose() }
            $entries+=,@{entry=$entry.FullName;bytes=$b.Length;sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($b)).ToLowerInvariant()}
        }
    } finally { $zip.Dispose() }
    $archiveChecks+=,@{path=$rel;sha256=(Hash $p);entries=$entries;complete_expanded_readback=$true;partial_setup_archive=($rel -eq 'evidence/original-inspection-only.zip')}
}
$sourceDir=Join-Path $PSScriptRoot 'sources'
$sourceZip=Join-Path $ev 'screened-raw-sources.zip'
$z=[IO.Compression.ZipFile]::Open($sourceZip,[IO.Compression.ZipArchiveMode]::Create)
$sourceEntries=@()
try {
    foreach($f in @(Get-ChildItem -LiteralPath $sourceDir -Recurse -File | Sort-Object FullName)) {
        $name=[IO.Path]::GetRelativePath($sourceDir,$f.FullName).Replace('\','/')
        $sourceEntries+=,@{entry=$name;bytes=$f.Length;sha256=(Hash $f.FullName)}
        $null=[IO.Compression.ZipFileExtensions]::CreateEntryFromFile($z,$f.FullName,$name,[IO.Compression.CompressionLevel]::Optimal)
    }
} finally { $z.Dispose() }
$z=[IO.Compression.ZipFile]::OpenRead($sourceZip)
try {
    foreach($entry in $z.Entries) {
        $s=$entry.Open();$ms=[IO.MemoryStream]::new()
        try { $s.CopyTo($ms);$b=$ms.ToArray() } finally { $s.Dispose();$ms.Dispose() }
        $actual=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($b)).ToLowerInvariant()
        $expected=@($sourceEntries | Where-Object { $_.entry -ceq $entry.FullName })
        if($expected.Count -ne 1 -or $actual -ne $expected[0].sha256 -or $b.Length -ne $expected[0].bytes) { throw 'Source archive readback failed' }
    }
    if($z.Entries.Count -ne 70) { throw 'Expected 70 complete screened sources' }
} finally { $z.Dispose() }
$archiveChecks+=,@{path='evidence/screened-raw-sources.zip';sha256=(Hash $sourceZip);entries=$sourceEntries;complete_expanded_readback=$true}
Json $archiveChecks (Join-Path $ev 'additional-archive-readbacks.json')
$inputs=Get-Content -Raw (Join-Path $ev 'input-pins-before-complete.json') | ConvertFrom-Json -AsHashtable
$after=@()
foreach($pin in $inputs) {
    $actual=Hash (Join-Path $root $pin.path)
    if($actual -ne $pin.sha256) { throw 'Protected audit input changed' }
    $after+=,@{path=$pin.path;before_sha256=$pin.sha256;after_sha256=$actual;unchanged=$true;timing=$pin.timing;observed_before_utc=$pin.observed_utc;observed_after_utc=[DateTime]::UtcNow.ToString('o')}
}
$sourceChecks=@()
$screen=Get-Content -Raw (Join-Path $PSScriptRoot 'source-dispositions.json') | ConvertFrom-Json -AsHashtable
foreach($u in $screen.units) {
    $h=Hash (Join-Path $PSScriptRoot $u.source_snapshot)
    if($h -ne $u.source_sha256) { throw 'Source snapshot mismatch' }
    $sourceChecks+=,@{unit=$u.unit;source_sha256=$h;pass=$true;compiler_input=$false}
}
Json @{protected_checks=$after;protected_count=$after.Count;source_snapshot_checks=$sourceChecks;source_snapshot_count=$sourceChecks.Count;all_pass=$true;timing_caveat='Orientation reads preceded pins as labeled. Current hashes do not prove historical timing. Resume rechecked hashes; no historical compiler/oracle execution was repeated.'} (Join-Path $ev 'protection-and-source-readback.json')
Json @{schema='apollo-common-v10-hypothesis-disposition-v1';maximum_new_hypotheses=3;used=0;optional_preregistered_complete_subset_used=0;complete_subset_preregistered=$false;reason='No complete novel source owner has a supported path through unchanged oracle. No fresh compiler input or subset was fabricated.';decisions=@(
    @{family='type annotations';decision='Do not invoke compiler: original attributes are unsupported by frozen parser, independent of source/compiler choice.'},
    @{family='ComponentOrBuilder';decision='Do not repeat known Deprecated mismatch; annotation removal or attribute stripping is not an authorized source recovery.'},
    @{family='protobuf implementation';decision='No new complete repair/declaration witness. Genuine local shaded protobuf context and saved failures do not justify invented checked Exceptions metadata or new throws declarations.'}
)} (Join-Path $PSScriptRoot 'hypotheses.json')
Json @{schema='apollo-common-v10-setup-failures-v1';failures=@(
    @{process='01-static-audit';numeric_exit=1;failure='Repeated Set-Content pin registry failed with transient Windows sharing error';preserved_input='evidence/processes/01-static-audit/audit-input.ps1.txt';effect='stopped before any target/compiler/oracle process; partial generated evidence retained';repair='unique immutable per-pin receipts'},
    @{process='02-static-audit-unique-pins';numeric_exit=1;failure='create-only inspection archive already existed from partial first audit';preserved_input='evidence/processes/02-static-audit-unique-pins/audit-input.ps1.txt';effect='641 sealed checks and reservation union completed; stopped before original metadata pass';repair='resume completed prerequisites, recheck pinned bytes, use distinct complete archive'}
);successful_continuation='03-resume-metadata';numeric_exit=0;target_hypotheses_consumed=0} (Join-Path $PSScriptRoot 'failure-index.json')
Json @{numeric_exit=0;protection_checks=$after.Count;source_checks=$sourceChecks.Count;historical_context_files=$carry.Count;additional_archives=$archiveChecks.Count;new_jvm_processes=0} (Join-Path $ev 'close-evidence-result.json')
Get-Content -Raw (Join-Path $ev 'close-evidence-result.json')
