$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../../..')).Path
$out = Join-Path $PSScriptRoot 'evidence'
$probe = Join-Path $out 'probe-02'
$owners = Get-Content (Join-Path $out 'owners.json') -Raw | ConvertFrom-Json
$ref = Join-Path $repo 'fabric-mod/build/deobfuscation/bytecode/references.csv'
$header = Get-Content $ref -TotalCount 1
$raw = @(Select-String -Path $ref -SimpleMatch $owners.native_registry | ForEach-Object { $_.Line })
$selected = @((@($header) + $raw | ConvertFrom-Csv) | Where-Object { $_.source_class -eq $owners.native_registry -and $_.source_method -eq 'OOOCIICRRROIHORCROOOOOIRIHCHRO' -and $_.target_name -eq '<init>' })
$selected | Export-Csv (Join-Path $out 'registry-constructor-operands.csv') -NoTypeInformation -Encoding utf8
$otherCalls = @((@($header) + $raw | ConvertFrom-Csv) | Where-Object { $_.source_class -eq $owners.native_registry -and $_.source_method -eq 'OOOCIICRRROIHORCROOOOOIRIHCHRO' -and $_.kind -eq 'invoke' -and $_.target_name -ne '<init>' })
$otherCalls | Export-Csv (Join-Path $out 'registry-other-calls.csv') -NoTypeInformation -Encoding utf8
$types = @{}; Import-Csv (Join-Path $probe 'native-types.csv') | ForEach-Object { $types[$_.owner] = $_ }
$ids = @{}; Import-Csv (Join-Path $probe 'native-id-getters.csv') | ForEach-Object { $ids[$_.owner] = $_ }
$disasm = Get-Content (Join-Path $out 'native_registry.javap.txt') -Raw
$join = foreach ($r in $selected) {
    if (-not $types.ContainsKey($r.target_owner)) { continue }
    $type = $r.target_owner; $visited = @{}; $id = $null
    while ($type -and -not $visited.ContainsKey($type)) {
        $visited[$type] = $true
        if ($ids.ContainsKey($type)) { $id = $ids[$type]; break }
        if (-not $types.ContainsKey($type)) { break }
        $type = $types[$type].parent
    }
    $operand = [regex]::Escape($r.offset) + ':\s+invokespecial\s+#\d+\s+// Method ' + [regex]::Escape($r.target_owner) + '\."<init>":' + [regex]::Escape($r.target_descriptor)
    $matched = [regex]::IsMatch($disasm, $operand)
    if (-not $matched) { throw ('Constructor operand absent in original javap at PC ' + $r.offset) }
    [ordered]@{ constructor_owner=$r.target_owner; constructor_descriptor=$r.target_descriptor; source_method=$r.source_method; source_descriptor=$r.source_descriptor; constructor_pc=[int]$r.offset; javap_operand_verified=$matched; getter_owner=$type; getter_descriptor=$id.descriptor; getter_status=$id.status; literal_id=$id.literal_id; normalized_literal=$id.normalized_literal; matches_sba=($id.normalized_literal -eq 'sba') }
}
$join | ConvertTo-Json -Depth 6 | Set-Content (Join-Path $out 'registry-native-id-join.json') -Encoding utf8
$groups = @(Import-Csv (Join-Path $probe 'sba-option-key-overlap.csv') | Group-Object class_entry | ForEach-Object { [ordered]@{class_entry=$_.Name; count=$_.Count} })
$refs = @(Import-Csv (Join-Path $out 'sba-reference-rows.csv'))
$external = @($refs | Where-Object { $_.source_class -ne 'com/lunarclient/apollo/mods/impl/ModSba' })
$external | Export-Csv (Join-Path $out 'sba-external-references.csv') -NoTypeInformation -Encoding utf8
$nonliteral = @(Import-Csv (Join-Path $probe 'native-id-getters.csv') | Where-Object status -ne 'EXACT_LDC_ARETURN')
$nonliteral | Export-Csv (Join-Path $out 'unresolved-native-getters.csv') -NoTypeInformation -Encoding utf8
$summary = [ordered]@{
    registry_all_constructor_operands=$selected.Count
    registry_native_constructor_operands=@($join).Count
    registry_native_unique_owners=@($join.constructor_owner | Sort-Object -Unique).Count
    registry_native_literal_getters=@($join | Where-Object getter_status -eq 'EXACT_LDC_ARETURN').Count
    registry_native_sba_matches=@($join | Where-Object matches_sba).Count
    sba_reference_rows=$refs.Count
    sba_external_reference_rows=$external.Count
    option_key_classes=$groups
    option_key_outside_schema=@($groups | Where-Object class_entry -ne 'com/lunarclient/apollo/mods/impl/ModSba.class').Count
    nonliteral_native_getters=$nonliteral.Count
}
$summary | ConvertTo-Json -Depth 7 | Set-Content (Join-Path $out 'supplement-summary.json') -Encoding utf8
# Capture bootstrap targets only for this adapter; do not regenerate shared indexes.
$bootstrap = Join-Path $repo 'fabric-mod/build/deobfuscation/bytecode/bootstrap-linkage.csv'
$bootHeader = Get-Content $bootstrap -TotalCount 1
$bootRows = @(Select-String -Path $bootstrap -SimpleMatch $owners.adapter | ForEach-Object { $_.Line })
@($bootHeader) + $bootRows | Set-Content (Join-Path $out 'adapter-bootstrap-rows.csv') -Encoding utf8
$inputHashes = @(Get-Content (Join-Path $out 'input-hashes.json') -Raw | ConvertFrom-Json)
$f = Get-Item $bootstrap
$bootstrapRelative = 'fabric-mod/build/deobfuscation/bytecode/bootstrap-linkage.csv'
$bootstrapSha = (Get-FileHash $f.FullName -Algorithm SHA256).Hash.ToLowerInvariant()
$pinnedBootstrap = @($inputHashes | Where-Object path -eq $bootstrapRelative)
if ($pinnedBootstrap.Count -gt 1) { throw 'Duplicate bootstrap input pins' }
if ($pinnedBootstrap.Count -eq 1) {
    if ($pinnedBootstrap[0].length -ne $f.Length -or $pinnedBootstrap[0].sha256 -cne $bootstrapSha) { throw 'Pinned bootstrap input changed' }
} else {
    $inputHashes += [ordered]@{path=$bootstrapRelative;length=$f.Length;sha256=$bootstrapSha}
}
$inputHashes | ConvertTo-Json -Depth 5 | Set-Content (Join-Path $out 'input-hashes.json') -Encoding utf8
$summary | ConvertTo-Json -Depth 7
