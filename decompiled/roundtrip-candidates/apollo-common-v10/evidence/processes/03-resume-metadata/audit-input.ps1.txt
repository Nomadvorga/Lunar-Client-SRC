param([switch]$ResumeMetadata)
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$own=$PSScriptRoot
$ev=Join-Path $own 'evidence'
New-Item -ItemType Directory -Path $ev -Force | Out-Null
function Json($o,$p) { $o | ConvertTo-Json -Depth 80 | Set-Content -LiteralPath $p -Encoding utf8NoBOM }
function Hash($p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
$pins=[Collections.Generic.List[object]]::new()
$pinDir=Join-Path $ev 'input-pins'
New-Item -ItemType Directory -Path $pinDir -Force | Out-Null
function Pin($rel,$role,$timing='before-content-read-in-this-audit') {
    $p=Join-Path $root $rel
    $r=@{path=$rel;resolved_path=(Resolve-Path -LiteralPath $p).Path;role=$role;timing=$timing;sha256=(Hash $p);bytes=(Get-Item -LiteralPath $p).Length;observed_utc=[DateTime]::UtcNow.ToString('o')}
    $pins.Add($r)
    Json $r (Join-Path $pinDir ('{0:D4}.json' -f $pins.Count))
    return $r
}
function Load($rel,$role,$timing='before-content-read-in-this-audit') {
    $null=Pin $rel $role $timing
    Get-Content -Raw -LiteralPath (Join-Path $root $rel) | ConvertFrom-Json -AsHashtable
}
$started=[DateTime]::UtcNow.ToString('o')
if(-not $ResumeMetadata) {
$jarPin=Pin 'lunar-original.jar' 'original inspection only, no compiler or target execution'
if($jarPin.sha256 -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw 'Original hash mismatch' }
$oraclePin=Pin 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java' 'frozen oracle source, inspected only'
if($oraclePin.sha256 -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') { throw 'Oracle hash mismatch' }
foreach($rel in @('decompiled/roundtrip-candidates/cycle-v10-coordination/README.md','fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md','decompiled/roundtrip-candidates/apollo-common-v8/RESULT.md','decompiled/roundtrip-candidates/apollo-common-v9/RESULT.md','decompiled/roundtrip-candidates/apollo-common-v7/RESULT.md','decompiled/roundtrip-candidates/apollo-protobuf-v6/RESULT.md','decompiled/roundtrip-candidates/apollo-options-v5/RESULT.md')) {
    $null=Pin $rel 'coordination or sealed historical context' 'after-initial-orientation-read; before-audit-read'
}
$prior=Load 'decompiled/roundtrip-candidates/apollo-common-v9/source-dispositions.json' 'inherited screening' 'after-initial-orientation-read; before-audit-read'
$v8=Load 'decompiled/roundtrip-candidates/apollo-common-v8/source-dispositions.json' 'original metadata screening' 'after-initial-orientation-read; before-audit-read'
$index=Load 'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json' '502-class sealed index' 'after-initial-orientation-read; before-audit-read'
$admissions=Load 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json' '598-class launch admission ledger' 'after-initial-orientation-read; before-audit-read'
$reservations=Load 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json' 'conservative old reservations' 'after-initial-orientation-read; before-audit-read'
$baseline=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach($c in $index.classes) { $null=$baseline.Add($c.entry) }
foreach($contribution in $admissions.contributions) {
    $d=Load $contribution.path 'admitted ninth-cycle identities'
    foreach($c in $d.classes) { if($c.entry) { $null=$baseline.Add($c.entry) } }
}
if($baseline.Count -ne 598) { throw "Baseline union is $($baseline.Count), expected 598" }
$reserved=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach($c in $baseline) { $null=$reserved.Add($c) }
foreach($c in $reservations.reserved_entries) { $null=$reserved.Add($c) }
function CollectEntries($o) {
    if($null -eq $o) { return }
    if($o -is [string]) { if($o -cmatch '^com/.+\.class$') { $null=$reserved.Add($o) };return }
    if($o -is [Collections.IDictionary]) { foreach($k in $o.Keys) { CollectEntries $o[$k] };return }
    if($o -is [Collections.IEnumerable]) { foreach($v in $o) { CollectEntries $v } }
}
foreach($scope in @('client-values-v9','network-rules-v9','hud-modules-v9','render-resource-v9')) {
    $baseRel='decompiled/roundtrip-candidates/'+$scope
    foreach($f in @(Get-ChildItem -LiteralPath (Join-Path $root $baseRel) -File | Where-Object { $_.Name -match '^accepted-(entries|classes)\.json$|^selection\.json$' })) {
        $rel=$baseRel+'/'+$f.Name
        CollectEntries (Load $rel 'sealed pending ninth-cycle selections, conservative exclusions')
    }
}
Json @{schema='apollo-common-v10-reservations-v1';launch_baseline=598;baseline_entries=@($baseline | Sort-Object -CaseSensitive);reserved_entries=@($reserved | Sort-Object -CaseSensitive);reserved_owners=$reservations.reserved_owners;pending_scope_rule='accepted records and complete selection records conservatively traversed; no active v10 tree scanned'} (Join-Path $ev 'reservations.json')
$integrity=[Collections.Generic.List[object]]::new()
foreach($scope in @('apollo-common-v8','apollo-common-v9')) {
    $invRel='decompiled/roundtrip-candidates/'+$scope+'/inventory.json'
    $inv=Load $invRel 'sealed terminal artifact inventory' 'after-initial-orientation-read; before-audit-read'
    $records=if($inv.ContainsKey('artifacts')) { $inv.artifacts } else { $inv.files }
    foreach($rec in $records) {
        if($rec.path -like 'fabric-mod/build/*') { continue }
        $path=Join-Path $root $rec.path
        $exists=Test-Path -LiteralPath $path -PathType Leaf
        $actual=if($exists) { Hash $path } else { $null }
        $size=if($exists) { (Get-Item -LiteralPath $path).Length } else { $null }
        $expectedSize=if($rec.ContainsKey('bytes')) { $rec.bytes } else { $rec.size }
        $integrity.Add(@{scope=$scope;path=$rec.path;expected_sha256=$rec.sha256;actual_sha256=$actual;expected_bytes=$expectedSize;actual_bytes=$size;pass=($exists -and $actual -eq $rec.sha256 -and $size -eq $expectedSize)})
    }
}
Json @{scope='durable artifacts only; old scratch entries excluded';checks=@($integrity.ToArray());checked=$integrity.Count;failed=@($integrity | Where-Object { -not $_.pass }).Count} (Join-Path $ev 'sealed-integrity.json')
if(@($integrity | Where-Object { -not $_.pass }).Count) { throw 'Sealed durable inventory mismatch' }
} else {
    foreach($f in @(Get-ChildItem -LiteralPath $pinDir -File | Sort-Object Name)) { $pins.Add((Get-Content -Raw -LiteralPath $f.FullName | ConvertFrom-Json -AsHashtable)) }
    $prior=Get-Content -Raw (Join-Path $root 'decompiled/roundtrip-candidates/apollo-common-v9/source-dispositions.json') | ConvertFrom-Json -AsHashtable
    $r=Get-Content -Raw (Join-Path $ev 'reservations.json') | ConvertFrom-Json -AsHashtable
    $baseline=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    $reserved=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach($e in $r.baseline_entries) { $null=$baseline.Add($e) }
    foreach($e in $r.reserved_entries) { $null=$reserved.Add($e) }
    $reservations=@{reserved_owners=$r.reserved_owners}
    $i=Get-Content -Raw (Join-Path $ev 'sealed-integrity.json') | ConvertFrom-Json -AsHashtable
    $integrity=@($i.checks)
    if($baseline.Count -ne 598 -or $i.failed -ne 0) { throw 'Resume prerequisites invalid' }
    foreach($pin in $pins) { if((Hash (Join-Path $root $pin.path)) -ne $pin.sha256) { throw 'Pinned resume input changed' } }
}

# A byte parser only. UTF8 decoding is used for ASCII names/descriptors; raw bytes
# remain the authority. No assembly/class loading and no oracle substitution.
function U1 { if($script:pos -ge $script:bytes.Length) { throw 'EOF' }; $v=$script:bytes[$script:pos];$script:pos++;return [int]$v }
function U2 { $a=U1;$b=U1;return (($a -shl 8) -bor $b) }
function U4 { $a=[long](U2);$b=[long](U2);return (($a -shl 16) -bor $b) }
function Skip([long]$n) { if($n -lt 0 -or $script:pos+$n -gt $script:bytes.Length) { throw 'Bad range' };$script:pos+=$n }
function Attrs($location,[int]$count) {
    for($ai=0;$ai -lt $count;$ai++) {
        $name=$script:cp[(U2)];$len=U4;$start=$script:pos
        $script:attrs.Add(@{location=$location;name=$name;length=$len;offset=$start})
        if($name -eq 'Code') {
            $null=U2;$null=U2;$codeLen=U4;Skip $codeLen;$exc=U2;Skip (8*$exc);$nested=U2
            Attrs ($location+'/Code') $nested
        } else { Skip $len }
        if($script:pos -ne $start+$len) { throw 'Attribute framing mismatch' }
    }
}
function ParseClass([byte[]]$data) {
    $script:bytes=$data;$script:pos=0;$script:attrs=[Collections.Generic.List[object]]::new()
    if((U4) -ne 3405691582L) { throw 'Bad magic' }
    $minor=U2;$major=U2;$count=U2;$script:cp=@{}
    for($ci=1;$ci -lt $count;$ci++) {
        $tag=U1
        switch($tag) {
            1 { $len=U2;$script:cp[$ci]=[Text.Encoding]::UTF8.GetString($data,$script:pos,$len);Skip $len }
            {$_ -in 3,4} { Skip 4 }
            {$_ -in 5,6} { Skip 8;$ci++ }
            {$_ -in 7,8,16,19,20} { Skip 2 }
            {$_ -in 9,10,11,12,17,18} { Skip 4 }
            15 { Skip 3 }
            default { throw "Unknown CP tag $tag" }
        }
    }
    $flags=U2;$null=U2;$null=U2;$interfaces=U2;Skip (2*$interfaces)
    foreach($kind in @('field','method')) {
        $members=U2
        for($mi=0;$mi -lt $members;$mi++) {
            $null=U2;$name=$script:cp[(U2)];$desc=$script:cp[(U2)];$ac=U2
            Attrs ($kind+'/'+$name+$desc) $ac
        }
    }
    $ac=U2;Attrs 'class' $ac
    if($script:pos -ne $data.Length) { throw 'Trailing class bytes' }
    return @{major=$major;minor=$minor;flags=$flags;fully_framed=$true;attributes=@($script:attrs.ToArray());unsupported_metadata=@($script:attrs | Where-Object { $_.name -in @('RuntimeInvisibleTypeAnnotations','RuntimeVisibleTypeAnnotations','Record') })}
}
$units=@($prior.units | Where-Object { $_.unit -match '^com/lunarclient/apollo/(common/|util/|client/(mod|version)/|version/ApolloVersion\.java$)' })
$fresh=[Collections.Generic.List[object]]::new()
$classRecords=[Collections.Generic.List[object]]::new()
$zipPath=Join-Path $ev 'original-inspection-complete.zip'
$outputZip=[IO.Compression.ZipFile]::Open($zipPath,[IO.Compression.ZipArchiveMode]::Create)
$original=[IO.Compression.ZipFile]::OpenRead((Join-Path $root 'lunar-original.jar'))
$seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
try {
    foreach($entry in $original.Entries) { if(-not $seen.Add($entry.FullName)) { throw 'Exact duplicate original archive name' } }
    foreach($u in $units) {
        $rel='decompiled/render-complete/raw/'+$u.unit
        $sourcePin=Pin $rel 'current raw source for fresh domain screening'
        if($sourcePin.sha256 -ne $u.inherited_source_sha256) { throw "Raw source differs from sealed screening: $rel" }
        $sourceCopy=Join-Path $own ('sources/'+$u.unit)
        New-Item -ItemType Directory -Path (Split-Path $sourceCopy) -Force | Out-Null
        Copy-Item -LiteralPath (Join-Path $root $rel) -Destination $sourceCopy
        $owner=$u.unit -replace '\.java$',''
        $closure=@($original.Entries | Where-Object { $_.FullName -ceq ($owner+'.class') -or ($_.FullName.StartsWith($owner+'$',[StringComparison]::Ordinal) -and $_.FullName.EndsWith('.class',[StringComparison]::Ordinal)) })
        if(-not $closure.Count) { throw 'Missing original owner' }
        $unitClasses=@()
        foreach($entry in $closure) {
            $stream=$entry.Open();$memory=[IO.MemoryStream]::new()
            try { $stream.CopyTo($memory);$data=$memory.ToArray() } finally { $stream.Dispose();$memory.Dispose() }
            $hash=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($data)).ToLowerInvariant()
            $saved=@($u.inherited_original_closure | Where-Object { $_.entry -ceq $entry.FullName })
            if($saved.Count -ne 1 -or $saved[0].sha256 -ne $hash) { throw 'Original closure changed from sealed observation' }
            $parsed=ParseClass $data
            $record=@{entry=$entry.FullName;sha256=$hash;bytes=$data.Length;baseline=$baseline.Contains($entry.FullName);reserved=$reserved.Contains($entry.FullName);parsed=$parsed}
            $unitClasses+=,$record;$classRecords.Add($record)
            $ze=$outputZip.CreateEntry($entry.FullName,[IO.Compression.CompressionLevel]::Optimal);$zs=$ze.Open()
            try { $zs.Write($data,0,$data.Length) } finally { $zs.Dispose() }
        }
        if($closure.Count -ne @($u.inherited_original_closure).Count) { throw 'Original nested closure count changed' }
        $novel=@($unitClasses | Where-Object { -not $_.reserved })
        $unsupported=@($unitClasses | Where-Object { $_.parsed.unsupported_metadata.Count -gt 0 })
        $decision=if(-not $novel.Count -or $reservations.reserved_owners -ccontains $owner) { 'EXCLUDED_RESERVED_COMPLETE_OWNER' }
          elseif($unsupported.Count) { 'BLOCKED_FROZEN_ORACLE_TYPE_ANNOTATIONS' }
          elseif($u.unit -ceq 'com/lunarclient/apollo/common/v1/ComponentOrBuilder.java') { 'BLOCKED_KNOWN_DEPRECATED_ATTRIBUTE_MISMATCH_NO_NEW_REPRESENTATION' }
          elseif($u.unit -match '/common/v1/') { 'BLOCKED_GENERATED_PROTOBUF_NO_NEW_COMPLETE_SOURCE_REPAIR' }
          else { 'NEEDS_MANUAL_REVIEW' }
        $fresh.Add(@{unit=$u.unit;source_sha256=$sourcePin.sha256;source_snapshot='sources/'+$u.unit;original_closure=@($unitClasses | ForEach-Object { @{entry=$_.entry;sha256=$_.sha256;bytes=$_.bytes;baseline=$_.baseline;reserved=$_.reserved} });novel_entries=@($novel.entry);unsupported_locations=@($unsupported | ForEach-Object { $e=$_.entry;foreach($a in $_.parsed.unsupported_metadata) { @{entry=$e;location=$a.location;name=$a.name;length=$a.length} } });disposition=$decision;inherited_v8=$u.inherited_v8_disposition;inherited_v9=$u.v9_disposition;new_compiler_hypothesis=$false})
    }
} finally { $original.Dispose();$outputZip.Dispose() }
Json @{schema='apollo-common-v10-fresh-original-byte-metadata-v1';class_count=$classRecords.Count;classes=@($classRecords.ToArray());no_class_loading=$true} (Join-Path $ev 'original-class-metadata.json')
Json @{schema='apollo-common-v10-fresh-domain-screen-v1';unit_count=$fresh.Count;units=@($fresh.ToArray());excluded_api_runtime=$true;inherited_failure_scope_is_context_not_new_measurement=$true} (Join-Path $own 'source-dispositions.json')
$z=[IO.Compression.ZipFile]::OpenRead($zipPath)
$readbacks=@()
try {
    foreach($entry in $z.Entries) {
        $stream=$entry.Open();$memory=[IO.MemoryStream]::new()
        try { $stream.CopyTo($memory);$data=$memory.ToArray() } finally { $stream.Dispose();$memory.Dispose() }
        $hash=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($data)).ToLowerInvariant()
        $ref=@($classRecords | Where-Object { $_.entry -ceq $entry.FullName })
        $pass=($ref.Count -eq 1 -and $ref[0].sha256 -eq $hash -and $ref[0].bytes -eq $data.Length)
        $readbacks+=,@{entry=$entry.FullName;sha256=$hash;bytes=$data.Length;pass=$pass}
    }
} finally { $z.Dispose() }
Json @{archive='evidence/original-inspection-complete.zip';sha256=(Hash $zipPath);entries=$readbacks;all_pass=(@($readbacks | Where-Object { -not $_.pass }).Count -eq 0 -and $readbacks.Count -eq $classRecords.Count)} (Join-Path $ev 'original-archive-readback.json')
$counts=@($fresh | Group-Object disposition | ForEach-Object { @{disposition=$_.Name;count=$_.Count} })
Json @{started_utc=$started;finished_utc=[DateTime]::UtcNow.ToString('o');numeric_exit=0;baseline=$baseline.Count;screened_units=$fresh.Count;screened_original_classes=$classRecords.Count;sealed_integrity_checks=$integrity.Count;disposition_counts=$counts;unreviewed=@($fresh | Where-Object { $_.disposition -eq 'NEEDS_MANUAL_REVIEW' }).Count;target_compiles=0;oracle_runs=0;adaptations=0;new_ordinary=0;new_adapted=0;compiler_input_versions=@();emission_stages=@();new_jvm_processes=0} (Join-Path $ev 'audit-result.json')
Json @($pins.ToArray()) (Join-Path $ev 'input-pins-before-complete.json')
Get-Content -Raw (Join-Path $ev 'audit-result.json')
