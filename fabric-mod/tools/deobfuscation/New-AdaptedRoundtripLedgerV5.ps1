#requires -Version 7.0
<#
Read-only aggregation of SHA-bound saved measurements. The separately supplied
catalog SHA is a trust anchor, not a signature or evidence of process execution.
Never invokes Java, javac, the oracle, target code, or an adaptation tool.
#>
[CmdletBinding()]
param(
    [Parameter(Mandatory)][string]$Selection,
    [Parameter(Mandatory)][string]$TrustCatalog,
    [Parameter(Mandatory)][ValidatePattern('^[a-f0-9]{64}$')][string]$CatalogSha256,
    [Parameter(Mandatory)][string]$OutputFile,
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '../../..')
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$root = [IO.Path]::GetFullPath((Resolve-Path -LiteralPath $WorkspaceRoot).Path)
$tracked = [Collections.Generic.Dictionary[string,string]]::new([StringComparer]::OrdinalIgnoreCase)
$jsonCache = [Collections.Generic.Dictionary[string,object]]::new([StringComparer]::Ordinal)
function Need([bool]$Value,[string]$Code) { if (-not $Value) { throw "AdaptedLedgerV5: $Code" } }
function Sha([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function PathOf([string]$Name) {
    Need (-not [string]::IsNullOrWhiteSpace($Name) -and -not [IO.Path]::IsPathRooted($Name) -and $Name -notmatch '[\\:\x00-\x1f<>"|?*]') 'UNSAFE_RELATIVE_PATH'
    foreach ($part in $Name.Split('/')) { Need ($part -notin @('', '.', '..') -and $part -notmatch '[. ]$|^(?i:CON|PRN|AUX|NUL|COM[0-9]|LPT[0-9])(?:\.|$)') 'UNSAFE_PATH_SEGMENT' }
    $p = [IO.Path]::GetFullPath((Join-Path $root $Name))
    Need ($p.StartsWith($root + [IO.Path]::DirectorySeparatorChar,[StringComparison]::OrdinalIgnoreCase)) 'PATH_ESCAPE'
    for ($q=$p; $q; $q=[IO.Path]::GetDirectoryName($q)) {
        if (Test-Path -LiteralPath $q) { Need (((Get-Item -LiteralPath $q -Force).Attributes -band [IO.FileAttributes]::ReparsePoint) -eq 0) 'REPARSE_PATH' }
    }
    return $p
}
function Pin($Ref) {
    Need ($Ref -is [Collections.IDictionary] -and $Ref.path -is [string] -and $Ref.sha256 -cmatch '^[0-9a-f]{64}$') 'INVALID_PIN'
    $p=PathOf $Ref.path
    Need ([IO.File]::Exists($p)) 'MISSING_PIN'
    Need ((Sha $p) -ceq $Ref.sha256) 'HASH_DRIFT'
    if ($tracked.ContainsKey($Ref.path)) { Need ($tracked[$Ref.path] -ceq $Ref.sha256) 'CONFLICTING_PIN' }
    $tracked[$Ref.path]=$Ref.sha256
    return $p
}
function JsonKeys($Element) {
    if ($Element.ValueKind -eq [Text.Json.JsonValueKind]::Object) {
        $seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
        foreach($p in $Element.EnumerateObject()) { Need ($seen.Add($p.Name)) 'DUPLICATE_JSON_KEY'; JsonKeys $p.Value }
    } elseif($Element.ValueKind -eq [Text.Json.JsonValueKind]::Array) { foreach($v in $Element.EnumerateArray()) { JsonKeys $v } }
}
function JsonFile([string]$Path) {
    Need ((Get-Item -LiteralPath $Path).Length -le 32MB) 'JSON_SIZE_BOUND'
    $text=[IO.File]::ReadAllText($Path)
    $doc=[Text.Json.JsonDocument]::Parse($text)
    try { JsonKeys $doc.RootElement } finally { $doc.Dispose() }
    return ConvertFrom-Json -InputObject $text -AsHashtable -Depth 100
}
function ReadPin($Ref) {
    $p=Pin $Ref
    if (-not $jsonCache.ContainsKey($Ref.path)) {
        if($Ref.path.EndsWith('.jsonl',[StringComparison]::Ordinal)) {
            $rows=@(foreach($line in [IO.File]::ReadAllLines($p)) {
                $doc=[Text.Json.JsonDocument]::Parse($line)
                try { JsonKeys $doc.RootElement } finally { $doc.Dispose() }
                ConvertFrom-Json -InputObject $line -AsHashtable -Depth 100
            })
            $jsonCache[$Ref.path]=$rows
        } else { $jsonCache[$Ref.path]=JsonFile $p }
    }
    return $jsonCache[$Ref.path]
}
function Check($Check) {
    $actual=Vsb-JsonPointer (ReadPin $Check.report) $Check.pointer
    Need (($actual|ConvertTo-Json -Compress -Depth 80) -ceq ($Check.value|ConvertTo-Json -Compress -Depth 80)) 'PROJECTION_MISMATCH'
    return $actual
}
function Entry([string]$Name) { Need ($Name -cmatch '^[A-Za-z0-9_$]+(?:/[A-Za-z0-9_$]+)*\.class$') 'INVALID_CLASS_ENTRY' }
function ByteSha([byte[]]$Bytes) { [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant() }
# Metadata only. Bounded CP traversal reads this_class without loading a class.
function ClassName([byte[]]$Bytes) {
    $s=@{b=$Bytes;at=0}
    function U1($s) { Need ($s.at -lt $s.b.Length) 'TRUNCATED_CLASS'; $v=[int]$s.b[$s.at]; $s.at++; return $v }
    function U2($s) { ((U1 $s) -shl 8) -bor (U1 $s) }
    function Skip($s,[int]$n) { Need ($n -ge 0 -and $s.at+$n -le $s.b.Length) 'TRUNCATED_CLASS'; $s.at+=$n }
    Need ((U2 $s) -eq 51966 -and (U2 $s) -eq 47806) 'CLASS_MAGIC'
    Skip $s 4
    $count=U2 $s; $cp=[object[]]::new($count)
    for($i=1;$i -lt $count;$i++) {
        $tag=U1 $s
        switch($tag) {
            1 { $n=U2 $s; Need ($s.at+$n -le $Bytes.Length) 'CLASS_UTF8_BOUND'; $cp[$i]=[Text.Encoding]::UTF8.GetString($Bytes,$s.at,$n); Skip $s $n }
            7 { $cp[$i]=@{name=(U2 $s)} }
            {$_ -in 3,4,9,10,11,12,17,18} { Skip $s 4 }
            {$_ -in 5,6} { Skip $s 8; $i++ }
            {$_ -in 8,16,19,20} { Skip $s 2 }
            15 { Skip $s 3 }
            default { throw 'AdaptedLedgerV5: UNKNOWN_CONSTANT_TAG' }
        }
    }
    Skip $s 2; $index=U2 $s
    Need ($index -gt 0 -and $index -lt $count -and $cp[$index] -is [Collections.IDictionary]) 'INVALID_THIS_CLASS'
    $ni=$cp[$index].name
    Need ($ni -gt 0 -and $ni -lt $count -and $cp[$ni] -is [string]) 'INVALID_CLASS_NAME'
    return $cp[$ni]
}
function Inventory($Inv) {
    $path=Pin $Inv.archive
    $expected=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
    foreach($r in $Inv.classes) { Entry $r.entry; Need ($r.sha256 -cmatch '^[a-f0-9]{64}$' -and -not $expected.ContainsKey($r.entry)) 'DUPLICATE_OR_INVALID_INVENTORY'; $expected.Add($r.entry,$r.sha256) }
    Need ($expected.Count -gt 0 -and $expected.Count -le 16384) 'EMPTY_OR_OVERSIZED_INVENTORY'
    $zip=[IO.Compression.ZipFile]::OpenRead($path)
    try {
        $seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
        Need ($zip.Entries.Count -eq $expected.Count) 'INVENTORY_COUNT_MISMATCH'
        foreach($e in $zip.Entries) {
            Entry $e.FullName
            Need ($seen.Add($e.FullName) -and $expected.ContainsKey($e.FullName) -and $e.Length -gt 0 -and $e.Length -le 16MB) 'UNEXPECTED_OR_DUPLICATE_ARCHIVE_ENTRY'
            $stream=$e.Open(); $memory=[IO.MemoryStream]::new()
            try { $stream.CopyTo($memory); $bytes=$memory.ToArray() } finally { $stream.Dispose(); $memory.Dispose() }
            Need ((ByteSha $bytes) -ceq $expected[$e.FullName]) 'CLASS_HASH_MISMATCH'
            Need (((ClassName $bytes)+'.class') -ceq $e.FullName) 'CLASS_INTERNAL_NAME_MISMATCH'
        }
    } finally { $zip.Dispose() }
    return ,$expected
}
function StrictReport($Ref,$Inv,[string]$Scope,[string]$Stage) {
    $r=ReadPin $Ref
    Need ($r.schema_version -eq 1 -and $r.tool -ceq 'RecoveredClassVerifier' -and $r.policy -ceq 'resolved-class-structure-v1') 'STRICT_REPORT_IDENTITY'
    Need ($r.original_jar_sha256 -ceq $originalHash -and $r.target_classes_loaded_or_executed -ceq $false -and $r.whole_original_jar_proven -ceq $false) 'STRICT_REPORT_DISCLOSURE'
    foreach($key in @('selected','matched','mismatched','unresolved','original_missing')) { Need (($r[$key] -is [int] -or $r[$key] -is [long]) -and $r[$key] -ge 0) 'STRICT_INTEGER_COUNTER_REQUIRED' }
    Need ($r.errors -is [array] -and $r.errors.Count -eq 0 -and $r.results -is [array] -and $r.selected -eq $r.results.Count -and $r.results.Count -eq $Inv.Count) 'INCOMPLETE_STRICT_REPORT'
    $counts=@{MATCH=0;MISMATCH=0;UNRESOLVED=0;ORIGINAL_MISSING=0}
    $seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach($row in $r.results) {
        Entry $row.entry
        Need ($seen.Add($row.entry) -and $Inv.ContainsKey($row.entry) -and $Inv[$row.entry] -ceq $row.recompiled_sha256 -and $row.status -cin @('MATCH','MISMATCH','UNRESOLVED','ORIGINAL_MISSING')) 'STRICT_ENTRY_OR_CANDIDATE_CONFLICT'
        $oe=$original.GetEntry($row.entry)
        if($row.status -ceq 'ORIGINAL_MISSING') { Need ($null -eq $oe -and [string]::IsNullOrEmpty($row.original_sha256)) 'FALSE_ORIGINAL_MISSING' }
        else {
            Need ($null -ne $oe -and $row.original_sha256 -cmatch '^[a-f0-9]{64}$') 'MISSING_ORIGINAL_CLASS'
            if(-not $originalClasses.ContainsKey($row.entry)) {
                $stream=$oe.Open(); $h=[Security.Cryptography.SHA256]::Create()
                try { $originalClasses[$row.entry]=[Convert]::ToHexString($h.ComputeHash($stream)).ToLowerInvariant() } finally { $h.Dispose(); $stream.Dispose() }
            }
            Need ($originalClasses[$row.entry] -ceq $row.original_sha256) 'ORIGINAL_CLASS_HASH_MISMATCH'
        }
        Need ($row.differences -is [array]) 'DIFFERENCES_REQUIRED'
        if($row.status -ceq 'MATCH') { Need ($row.differences.Count -eq 0 -and $row.reason -ceq '') 'MATCH_WITH_FAILURE_FACTS' }
        if($row.status -ceq 'MISMATCH') { Need ($row.differences.Count -gt 0) 'MISMATCH_WITHOUT_FACTS' }
        if($row.status -ceq 'UNRESOLVED') { Need (-not [string]::IsNullOrWhiteSpace($row.reason)) 'UNRESOLVED_WITHOUT_REASON' }
        $counts[$row.status]++
        $observations.Add([ordered]@{scope=$Scope;stage=$Stage;report=$Ref;entry=$row.entry;status=$row.status;original_sha256=$row.original_sha256;candidate_sha256=$row.recompiled_sha256;reason=$row.reason;differences=$row.differences})
        $identity=$row.entry+':'+$row.recompiled_sha256
        if($candidateStatuses.ContainsKey($identity)) { Need ($candidateStatuses[$identity] -ceq $row.status) 'IDENTICAL_CANDIDATE_STATUS_CONFLICT' } else { $candidateStatuses[$identity]=$row.status }
    }
    Need ($r.matched -eq $counts.MATCH -and $r.mismatched -eq $counts.MISMATCH -and $r.unresolved -eq $counts.UNRESOLVED -and $r.original_missing -eq $counts.ORIGINAL_MISSING) 'STRICT_COUNTER_MISMATCH'
    $all=($counts.MATCH -eq $r.selected -and $r.selected -gt 0)
    Need ($r.selected_scope_matches -is [bool] -and $r.selected_scope_matches -eq $all) 'FALSE_SCOPE_SUCCESS'
    return $r
}

# Reuse only lexical Java ownership and JSON-pointer utilities, pinned unchanged.
$libraryRef=@{path='fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1';sha256='096d32667adb0921df1821141ef59f1718037a29fa146e39b2b5f90b0b9bc307'}
. (Pin $libraryRef) -LibraryOnly -Selection $Selection
$catalogPath=PathOf $TrustCatalog
Need ((Sha $catalogPath) -ceq $CatalogSha256) 'TRUST_CATALOG_HASH_MISMATCH'
$catalogRef=@{path=$TrustCatalog;sha256=$CatalogSha256}; $null=Pin $catalogRef
$catalog=JsonFile $catalogPath
Need ($catalog.schema -ceq 'adapted-ledger-trust-catalog-v5' -and $catalog.kind -cin @('reviewed-saved-measurements','synthetic-fixture')) 'UNTRUSTED_CATALOG_KIND'
Need ($catalog.selection.path -ceq $Selection) 'CATALOG_SELECTION_MISMATCH'
$m=ReadPin $catalog.selection
Need ($m.schema -ceq 'adapted-ledger-selection-v5' -and $m.pipeline -ceq 'source-derived-adapted' -and $m.scopes.Count -gt 0) 'INVALID_SELECTION'
$originalHash='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
$oracleHash='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
Need ($m.original_jar.path -ceq 'lunar-original.jar' -and $m.original_jar.sha256 -ceq $originalHash -and $m.oracle.sha256 -ceq $oracleHash) 'PROTECTED_IDENTITY_MISMATCH'
$originalPath=Pin $m.original_jar; $null=Pin $m.oracle
# A catalog explicitly authenticates every consumed evidence file. A selection
# cannot authenticate a forged report merely by giving that report a fresh SHA.
$approved=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
foreach($p in $catalog.files) { Need (-not $approved.ContainsKey($p.path)) 'DUPLICATE_CATALOG_PIN'; $approved.Add($p.path,$p.sha256); $null=Pin $p }
$ordinary=ReadPin $m.ordinary_ledger
Need ($ordinary.schema -ceq 'original-roundtrip-cumulative-ledger-v1' -or $ordinary.schema -ceq 'original-roundtrip-ledger-v1') 'INVALID_ORDINARY_LEDGER'
Need ($ordinary.original_jar_sha256 -ceq $originalHash -and $ordinary.oracle_sha256 -ceq $oracleHash) 'ORDINARY_IDENTITY_MISMATCH'
$ordinarySet=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach($e in $ordinary.structurally_matched_entries_any_batch) { Entry $e; Need ($ordinarySet.Add($e)) 'DUPLICATE_ORDINARY_ENTRY' }
Need ($ordinarySet.Count -eq $ordinary.unique_structurally_matched_classes_any_batch) 'ORDINARY_COUNTER_MISMATCH'
$historical=ReadPin $m.historical_index
Need ($historical.schema -ceq 'recovery-adapted-class-index-v1' -and $historical.original_jar_sha256 -ceq $originalHash -and $historical.oracle_sha256 -ceq $oracleHash) 'INVALID_HISTORICAL_INDEX'
$prior=[Collections.Generic.Dictionary[string,object]]::new([StringComparer]::Ordinal)
foreach($r in $historical.classes) { Entry $r.entry; Need (-not $prior.ContainsKey($r.entry) -and -not $ordinarySet.Contains($r.entry)) 'HISTORICAL_ENTRY_CONFLICT'; $prior.Add($r.entry,$r) }
Need ($prior.Count -eq $historical.counts.current_unique_excluding_ordinary) 'HISTORICAL_COUNTER_MISMATCH'
$output=PathOf $OutputFile
Need ($OutputFile.StartsWith('fabric-mod/build/',[StringComparison]::Ordinal) -and -not (Test-Path -LiteralPath $output)) 'FRESH_BUILD_OUTPUT_REQUIRED'
$observations=[Collections.Generic.List[object]]::new(); $scopes=[Collections.Generic.List[object]]::new(); $accepted=[Collections.Generic.List[object]]::new()
$originalClasses=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
$candidateStatuses=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
$scopeIds=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$original=[IO.Compression.ZipFile]::OpenRead($originalPath)
try {
foreach($scope in $m.scopes) {
    Need ($scope.id -cmatch '^[a-z][a-z0-9-]{0,95}$' -and $scopeIds.Add($scope.id)) 'DUPLICATE_OR_INVALID_SCOPE'
    Need ($scope.mode -cin @('historical-carry','saved-measurement','observation-only')) 'INVALID_EVIDENCE_MODE'
    $c=$scope.compilation
    $command=ReadPin $c.command; $result=ReadPin $c.result; $inputs=ReadPin $c.inputs
    $exit=Vsb-JsonPointer $result $c.exit_pointer
    Need (($exit -is [int] -or $exit -is [long]) -and $exit -eq $c.exit_code) 'COMPILE_EXIT_MISMATCH'
    $sourceRecords=@(Vsb-JsonPointer $inputs $c.sources_pointer)
    $owners=[Collections.Generic.Dictionary[string,object]]::new([StringComparer]::Ordinal)
    foreach($o in $scope.source_owners) {
        $sourcePath=Pin $o.source
        Need ($o.source.path.EndsWith('.java',[StringComparison]::Ordinal) -and $o.declared_owner -cin (Vsb-JavaOwners $sourcePath)) 'SOURCE_OWNER_NOT_DECLARED'
        Need (-not $owners.ContainsKey($o.declared_owner)) 'DUPLICATE_SOURCE_OWNER'
        $found=@($sourceRecords|Where-Object { ($_.path.Replace('\','/') -ceq $o.origin_path -or $_.path.Replace('\','/') -ceq ($root.Replace('\','/')+'/'+$o.origin_path)) -and $_.sha256 -ceq $o.source.sha256 })
        Need ($found.Count -eq 1) 'SOURCE_NOT_RECORDED_COMPILER_INPUT'
        $owners.Add($o.declared_owner,$o)
    }
    $javaInputs=@($sourceRecords|Where-Object {$_.path.EndsWith('.java',[StringComparison]::Ordinal) -and $_.path -notmatch '/tools/|\\tools\\'})
    Need ($javaInputs.Count -eq $scope.source_owners.Count) 'INCOMPLETE_COMPILER_SOURCE_SCOPE'
    $emitted=Inventory $c.emitted_inventory
    if($result.Contains('generated_class_entries')) { Need ($result.generated_class_entries.Count -eq $emitted.Count -and @($result.generated_class_entries|Sort-Object -Unique -CaseSensitive).Count -eq $emitted.Count -and @($result.generated_class_entries|Where-Object {-not $emitted.ContainsKey($_)}).Count -eq 0) 'COMPILER_EMISSION_RECORD_MISMATCH' }
    $rawProof=StrictReport $c.raw_report $emitted $scope.id 'complete-compiler-emission'
    foreach($e in $emitted.Keys) {
        $matchedOwners=@($owners.Keys|Where-Object {$e -ceq ($_+'.class') -or $e.StartsWith(($_+'$'),[StringComparison]::Ordinal)})
        Need ($matchedOwners.Count -eq 1) 'EMITTED_CLASS_WITHOUT_UNIQUE_SOURCE_OWNER'
    }
    $invMaps=[Collections.Generic.List[object]]::new()
    foreach($inv in $scope.inventories) { $invMaps.Add((Inventory $inv)) }
    Need ($invMaps.Count -ge 1 -and $scope.chain.Count -eq ($invMaps.Count-1)) 'MISSING_TRANSFORMATION_CHAIN_LINK'
    $first=$invMaps[0]
    foreach($e in $first.Keys) { Need ($emitted.ContainsKey($e) -and $emitted[$e] -ceq $first[$e]) 'RAW_CLASS_NOT_FROM_COMPILER_SCOPE' }
    for($i=0;$i -lt $scope.chain.Count;$i++) {
        $s=$scope.chain[$i]; $before=$invMaps[$i]; $after=$invMaps[$i+1]
        Need ($s.name -is [string] -and $s.name.Length -gt 0 -and $s.tools.Count -gt 0 -and $s.evidence.Count -gt 0 -and $s.policy_checks.Count -gt 0) 'UNDOCUMENTED_TRANSFORMATION'
        Need (($s.spec_policy -ceq 'external-spec' -and $s.specs.Count -gt 0) -or ($s.spec_policy -ceq 'tool-embedded-policy' -and $s.specs.Count -eq 0)) 'MISSING_OR_UNJUSTIFIED_STAGE_SPEC'
        foreach($p in @($s.tools)+@($s.specs)+@($s.evidence)) { $null=Pin $p }
        foreach($check in $s.policy_checks) { $null=Check $check }
        Need ($before.Count -eq $after.Count -and $s.links.Count -eq $before.Count) 'INCOMPLETE_TRANSFORMATION_SCOPE'
        $linked=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
        foreach($link in $s.links) {
            Need ($linked.Add($link.entry) -and $before.ContainsKey($link.entry) -and $after.ContainsKey($link.entry)) 'TRANSFORM_ENTRY_CONFLICT'
            Need ((Check $link.input) -ceq $before[$link.entry] -and (Check $link.output) -ceq $after[$link.entry]) 'BROKEN_CLASS_HASH_CHAIN'
            foreach($check in @($link.input,$link.output)) { Need (@($s.evidence|Where-Object {$_.path -ceq $check.report.path -and $_.sha256 -ceq $check.report.sha256}).Count -eq 1) 'CHAIN_CHECK_OUTSIDE_AUDIT' }
        }
    }
    $final=$invMaps[$invMaps.Count-1]
    $proof=StrictReport $scope.report $final $scope.id 'final-selected-scope'
    Need ($scope.bindings.Count -eq $final.Count) 'INCOMPLETE_FINAL_BINDINGS'
    $bound=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach($b in $scope.bindings) {
        Need ($bound.Add($b.entry) -and $final.ContainsKey($b.entry) -and $owners.ContainsKey($b.owner)) 'MISSING_OR_CONFLICTING_SOURCE_BINDING'
        Need ($b.entry -ceq ($b.owner+'.class') -or $b.entry.StartsWith($b.owner+'$',[StringComparison]::Ordinal)) 'WRONG_SOURCE_BINDING'
    }
    if($scope.mode -ceq 'historical-carry') {
        Need ($scope.carry.schema -ceq 'adapted-ledger-historical-carry-v5' -and $scope.carry.no_replay -ceq $true -and $scope.carry.new_proof -ceq $false -and $scope.carry.prior_index.sha256 -ceq $m.historical_index.sha256) 'UNJUSTIFIED_HISTORICAL_CARRY'
    }
    foreach($r in $proof.results) {
        if($r.status -cne 'MATCH') { continue }
        $ordinaryOverlap=$ordinarySet.Contains($r.entry)
        if($scope.mode -ceq 'historical-carry' -and -not $ordinaryOverlap) {
            Need ($prior.ContainsKey($r.entry) -and $prior[$r.entry].original_sha256 -ceq $r.original_sha256) 'UNJUSTIFIED_HISTORICAL_CLASS'
            Need (@($prior[$r.entry].observations|Where-Object {$_.report_sha256 -ceq $scope.report.sha256 -and $_.recompiled_sha256 -ceq $r.recompiled_sha256}).Count -eq 1) 'HISTORICAL_REPORT_NOT_ATTESTED'
        }
        # A partial failed compiler run may preserve observations, never new proof.
        $countNew=($catalog.kind -ceq 'reviewed-saved-measurements' -and $scope.mode -ceq 'saved-measurement' -and $exit -eq 0 -and $proof.selected_scope_matches -and -not $ordinaryOverlap -and -not $prior.ContainsKey($r.entry))
        $binding=@($scope.bindings|Where-Object entry -CEQ $r.entry)[0]
        $accepted.Add([ordered]@{entry=$r.entry;scope=$scope.id;mode=$scope.mode;original_sha256=$r.original_sha256;candidate_sha256=$r.recompiled_sha256;report=$scope.report;source_owner=$owners[$binding.owner];compilation_exit=$exit;ordinary_overlap=$ordinaryOverlap;new_proof=$countNew;historical_carry=($scope.mode -ceq 'historical-carry');chain=$scope.chain;inventories=$scope.inventories})
    }
    $scopes.Add([ordered]@{id=$scope.id;mode=$scope.mode;compilation_exit=$exit;complete_compiler_emitted=$emitted.Count;selected=$proof.selected;matched=$proof.matched;mismatched=$proof.mismatched;unresolved=$proof.unresolved;original_missing=$proof.original_missing;selected_scope_matches=$proof.selected_scope_matches;report=$scope.report;compilation=$c;source_owners=$scope.source_owners;bindings=$scope.bindings})
}
} finally { $original.Dispose() }
# Every non-toolchain pin must be covered by the independently pinned catalog.
foreach($name in $tracked.Keys) {
    if($name -cin @($TrustCatalog,$Selection,$libraryRef.path,$m.original_jar.path,$m.oracle.path)) { continue }
    Need ($approved.ContainsKey($name) -and $approved[$name] -ceq $tracked[$name]) 'EVIDENCE_NOT_AUTHENTICATED_BY_CATALOG'
}
$classes=@($accepted | Group-Object { $_.entry } -CaseSensitive | Sort-Object Name -CaseSensitive | ForEach-Object {
    $g=@($_.Group)
    Need (@($g.original_sha256|Sort-Object -Unique -CaseSensitive).Count -eq 1) 'DUPLICATE_ORIGINAL_IDENTITY_CONFLICT'
    [ordered]@{entry=$_.Name;ordinary_overlap=$g[0].ordinary_overlap;historical_carry=(@($g|Where-Object historical_carry).Count -gt 0);new_proof=(@($g|Where-Object new_proof).Count -gt 0);observation_count=$g.Count;observations=$g}
})
$carried=@($classes|Where-Object {$_.historical_carry -and -not $_.ordinary_overlap}|ForEach-Object entry)
$new=@($classes|Where-Object new_proof|ForEach-Object entry)
if($catalog.kind -ceq 'synthetic-fixture') { $new=@() }
$failures=@($observations|Where-Object status -CNE MATCH)
$after=@(foreach($name in @($tracked.Keys|Sort-Object -CaseSensitive)) { $h=Sha (PathOf $name); Need ($h -ceq $tracked[$name]) 'INPUT_CHANGED_DURING_VALIDATION'; [ordered]@{path=$name;before_sha256=$tracked[$name];after_sha256=$h;unchanged=$true} })
$out=[ordered]@{
    schema='adapted-roundtrip-ledger-v5';pipeline='source-derived-adapted';evidence_kind=$catalog.kind
    original_jar_sha256=$originalHash;oracle_sha256=$oracleHash;selection=$catalog.selection;trust_catalog=$catalogRef
    ordinary_baseline=$m.ordinary_ledger;historical_baseline=$m.historical_index
    ordinary_baseline_unique=$ordinarySet.Count;historical_baseline_unique=$prior.Count;historical_adapted_unique=$carried.Count
    ordinary_overlapping_match_observations=@($accepted|Where-Object ordinary_overlap).Count
    duplicate_nonordinary_match_observations=(@($accepted|Where-Object {-not $_.ordinary_overlap}).Count-@($classes|Where-Object {-not $_.ordinary_overlap}).Count)
    new_ordinary_matches=0;new_adapted_matches=$new.Count;new_adapted_entries=$new;historical_adapted_entries=$carried
    historical_not_selected=@($prior.Keys|Where-Object {$_ -cnotin $carried}|Sort-Object -CaseSensitive)
    final_selected_observations=@($observations|Where-Object stage -CEQ 'final-selected-scope').Count
    final_selected_failures=@($failures|Where-Object stage -CEQ 'final-selected-scope')
    observations=@($observations.ToArray());classes=$classes;scopes=@($scopes.ToArray());protected_inputs=$after
    source_compilation_repeated=$false;oracle_execution_repeated=$false;target_classes_executed=$false;runtime_tested=$false;whole_client_parity=$false
    limits=@('Externally supplied catalog SHA authenticates reviewed file identities, not measurement execution; no digital signatures or oracle replay.', 'Historical carry retains its original evidence level. Failed/partial compilation MATCH observations never become new proof.', 'Every selected emitted class and every complete raw compiler emission is retained, including all reported failures. Scope selection is explicit.', 'Lexical source ownership plus this_class and SHA checks are not Java compilation or source text identity.', 'Only unchanged selected entry names are supported across transformations; other namespace mappings fail closed.')
}
[void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($output))
$bytes=[Text.UTF8Encoding]::new($false).GetBytes(($out|ConvertTo-Json -Depth 100)+"`n")
$stream=[IO.File]::Open($output,[IO.FileMode]::CreateNew)
try {$stream.Write($bytes,0,$bytes.Length)} finally {$stream.Dispose()}
Need ((JsonFile $output).schema -ceq 'adapted-roundtrip-ledger-v5') 'OUTPUT_READBACK_FAILED'
Write-Output "Ledger validated: historical=$($carried.Count); new adapted=$($new.Count); final failures=$(@($out.final_selected_failures).Count); $OutputFile"
