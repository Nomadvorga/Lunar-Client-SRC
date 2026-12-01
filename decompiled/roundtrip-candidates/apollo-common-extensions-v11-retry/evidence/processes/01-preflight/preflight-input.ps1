$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$own=$PSScriptRoot
$ev=Join-Path $own 'evidence'
New-Item -ItemType Directory -Path $ev -Force | Out-Null
function Hash($p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save($o,$p) { $o | ConvertTo-Json -Depth 80 | Set-Content -LiteralPath $p -Encoding utf8NoBOM }
$reservationRel='decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'
$reservationPath=Join-Path $root $reservationRel
$reservationHash=Hash $reservationPath
if($reservationHash -ne '546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc') { throw "Reservation hash mismatch: $reservationHash" }
$jarRel='lunar-original.jar';$jarPath=Join-Path $root $jarRel;$jarHash=Hash $jarPath
if($jarHash -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') { throw "Original JAR hash mismatch: $jarHash" }
$verifierRel='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';$verifierPath=Join-Path $root $verifierRel;$verifierHash=Hash $verifierPath
if($verifierHash -ne '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87') { throw "Verifier hash mismatch: $verifierHash" }
$r=Get-Content -Raw $reservationPath | ConvertFrom-Json -AsHashtable
if($r.schema -ne 'cycle-v11-owner-reservations-v1' -or $r.baseline.union -ne 622 -or @($r.admitted_entries).Count -ne 622 -or @($r.unadmitted_v10_proposal_entries).Count -ne 43 -or @($r.reserved_source_owner_roots).Count -ne 517) { throw 'Reservation counts/schema mismatch' }
$reserved=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach($x in $r.reserved_source_owner_roots) { $null=$reserved.Add([string]$x) }
$rawRoot=(Resolve-Path (Join-Path $root 'decompiled/render-complete/raw')).Path
$scopeRoot=Join-Path $rawRoot 'com/lunarclient/apollo/common'
$jar=[IO.Compression.ZipFile]::OpenRead($jarPath)
$jarEntries=@($jar.Entries | ForEach-Object { $_.FullName })
$jar.Dispose()
$jarSet=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach($e in $jarEntries) { $null=$jarSet.Add($e) }
$rows=[Collections.Generic.List[object]]::new()
foreach($f in @(Get-ChildItem -LiteralPath $scopeRoot -Recurse -File -Filter '*.java' | Sort-Object FullName)) {
    $rel=$f.FullName.Substring($rawRoot.Length+1).Replace('\','/')
    $owner=$rel.Substring(0,$rel.Length-5)
    $reservedRoot=@($reserved | Where-Object { $owner -eq $_ -or $owner.StartsWith($_+'$',[StringComparison]::Ordinal) }) | Select-Object -First 1
    $closure=@($jarEntries | Where-Object { $_ -ceq ($owner+'.class') -or ($_.StartsWith($owner+'$',[StringComparison]::Ordinal) -and $_.EndsWith('.class',[StringComparison]::Ordinal)) } | Sort-Object)
    $sourceHash=Hash $f.FullName
    $rows.Add(@{owner=$owner;source_rel=$rel;source_sha256=$sourceHash;source_bytes=$f.Length;reserved=($null -ne $reservedRoot);reserved_root=$reservedRoot;closure=@($closure);closure_count=$closure.Count;closure_hashes=@($closure | ForEach-Object { $entry=$_;$stream=$null;$ms=$null;try{$jar=[IO.Compression.ZipFile]::OpenRead($jarPath);$entryObj=$jar.GetEntry($entry);$stream=$entryObj.Open();$ms=[IO.MemoryStream]::new();$stream.CopyTo($ms);$bytes=$ms.ToArray();[pscustomobject]@{entry=$entry;bytes=$bytes.Length;sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()}}finally{if($ms){$ms.Dispose()};if($stream){$stream.Dispose()};if($jar){$jar.Dispose()}}});assigned_domain='apollo-common/model/value';selection_eligible=($null -eq $reservedRoot -and $closure.Count -gt 0)})
}
$eligible=@($rows | Where-Object selection_eligible)
Save @{schema='apollo-common-extensions-v11-retry-preflight-v1';reservation=@{path=$reservationRel;sha256=$reservationHash;bytes=(Get-Item $reservationPath).Length;admitted=622;unadmitted_v10=43;owner_roots=517};original_jar=@{path=$jarRel;sha256=$jarHash;bytes=(Get-Item $jarPath).Length};verifier=@{path=$verifierRel;sha256=$verifierHash;policy='resolved-class-structure-v1'};scope='com/lunarclient/apollo/common/** only; API/runtime excluded';raw_source_count=$rows.Count;eligible_source_count=$eligible.Count;reserved_source_count=@($rows|Where-Object reserved).Count;rows=@($rows.ToArray());active_peer_trees_inspected=0;compiler_invocations=0;strict_invocations=0;target_execution=0} (Join-Path $own 'source-inventory.json')
Save @(
    @{path=$reservationRel;sha256=$reservationHash;bytes=(Get-Item $reservationPath).Length;role='v11 owner reservation snapshot; verified before candidate inventory';timing='before-substantive-read-in-this-preflight'},
    @{path=$jarRel;sha256=$jarHash;bytes=(Get-Item $jarPath).Length;role='original inspection and official roundtrip input';timing='before-substantive-read-in-this-preflight'},
    @{path=$verifierRel;sha256=$verifierHash;bytes=(Get-Item $verifierPath).Length;role='unchanged strict verifier input';timing='before-substantive-read-in-this-preflight'},
    @{path='decompiled/roundtrip-candidates/cycle-v11-coordination/README.md';sha256=(Hash (Join-Path $root 'decompiled/roundtrip-candidates/cycle-v11-coordination/README.md'));bytes=(Get-Item (Join-Path $root 'decompiled/roundtrip-candidates/cycle-v11-coordination/README.md')).Length;role='current v11 coordination';timing='after-orientation-read; before-current-inventory-read'}
) (Join-Path $ev 'protected-before.json')
$eligible | Select-Object owner,source_rel,source_bytes,closure_count,closure,reserved_root | ConvertTo-Json -Depth 20
