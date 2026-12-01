$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../../..')).Path
$out = Join-Path $PSScriptRoot 'evidence'
$probe = Join-Path $out 'probe-02'
function Assert-True($condition, [string]$message) { if (-not $condition) { throw $message } }
$checks = [System.Collections.Generic.List[string]]::new()
$inputs = @(Get-Content (Join-Path $out 'input-hashes.json') -Raw | ConvertFrom-Json)
foreach ($f in $inputs) {
    $p = Join-Path $repo $f.path
    Assert-True ((Get-Item $p).Length -eq $f.length) ('Input length drift: ' + $f.path)
    Assert-True ((Get-FileHash $p -Algorithm SHA256).Hash.ToLowerInvariant() -eq $f.sha256) ('Input hash drift: ' + $f.path)
}
$checks.Add('All pinned repository input lengths and SHA-256 values unchanged')
$summary = Get-Content (Join-Path $probe 'probe-summary.json') -Raw | ConvertFrom-Json
Assert-True ($summary.parsed_classes -eq 17432 -and $summary.failures -eq 0) 'Incomplete original class scan'
$classes = @(Import-Csv (Join-Path $repo 'fabric-mod/build/deobfuscation/bytecode/classes.csv'))
$base = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
$native = [System.Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
[void]$native.Add($base)
do {
    $added = 0
    foreach ($c in $classes) {
        if ($native.Contains($c.class)) { continue }
        $match = $native.Contains($c.super)
        foreach ($i in ($c.interfaces -split ';')) { if ($native.Contains($i)) { $match = $true } }
        if ($match -and $native.Add($c.class)) { $added++ }
    }
} while ($added -gt 0)
$types = @(Import-Csv (Join-Path $probe 'native-types.csv'))
Assert-True ($native.Count -eq 408 -and $types.Count -eq 408) 'Native interface closure mismatch'
$byName = @{}; foreach ($c in $classes) { $byName[$c.class] = $c }
foreach ($t in $types) {
    Assert-True ($native.Contains($t.owner)) ('Not in independently computed index closure: ' + $t.owner)
    $c = $byName[$t.owner]
    Assert-True ($c.sha256 -eq $t.class_sha256 -and $c.super -eq $t.parent -and $c.interfaces -eq $t.interfaces) ('Original class/index disagreement: ' + $t.owner)
}
$checks.Add('Independent classes.csv superclass/interface closure agrees for all 408 identities and original class hashes')
$join = @(Get-Content (Join-Path $out 'registry-native-id-join.json') -Raw | ConvertFrom-Json)
Assert-True ($join.Count -eq 107) 'Expected all 107 factory constructor operands'
Assert-True (@($join | Where-Object { -not $_.javap_operand_verified -or $_.getter_status -ne 'EXACT_LDC_ARETURN' -or $_.matches_sba }).Count -eq 0) 'Constructor/getter evidence unresolved or unexpected SBA match'
Assert-True (@($join | Where-Object { $_.literal_id -cnotmatch '^[A-Z0-9_]+$' }).Count -eq 0) 'Registry ID outside checked ASCII UPPER_UNDERSCORE format'
Assert-True (@($join | Where-Object constructor_descriptor -eq '()V').Count -eq 105) 'No-argument constructor count changed'
Assert-True (@($join | Where-Object constructor_descriptor -eq '(Z)V').Count -eq 2) 'Boolean constructor count changed'
$ids = @{}; Import-Csv (Join-Path $probe 'native-id-getters.csv') | ForEach-Object { $ids[$_.owner] = $_ }
foreach ($j in $join) {
    $id = $ids[$j.getter_owner]
    Assert-True ($id.literal_id -ceq $j.literal_id -and $id.descriptor -eq '()Ljava/lang/String;') 'Getter join changed'
    Assert-True (($id.code_hex -match '^12[0-9a-f]{2}b0$') -or ($id.code_hex -match '^13[0-9a-f]{4}b0$')) 'Getter is not exact ldc/ldc_w followed by areturn'
    Assert-True ($j.normalized_literal -ceq $j.literal_id.Replace('_','-').ToLowerInvariant()) 'ASCII ID normalization mismatch'
}
$checks.Add('107 original constructor operands and exact String getId bytecode checked; 105 ()V and two (Z)V; zero SBA matches')
$cp = @(Import-Csv (Join-Path $probe 'sba-constant-pool.csv'))
Assert-True ($cp.Count -eq 3) 'SBA token/owner CP count changed'
Assert-True (@($cp | Where-Object { $_.value -eq 'sba' -and $_.class_entry -eq 'com/lunarclient/apollo/mods/impl/ModSba.class' }).Count -eq 1) 'SBA literal location changed'
$overlap = @(Import-Csv (Join-Path $probe 'sba-option-key-overlap.csv'))
Assert-True ($overlap.Count -eq 176 -and @($overlap | Where-Object class_entry -ne 'com/lunarclient/apollo/mods/impl/ModSba.class').Count -eq 0) 'SBA option key native overlap unexpectedly found'
$checks.Add('SBA CP whitelist and all 89 multiword option keys with camel/underscore variants remain confined to schema')
$external = @(Import-Csv (Join-Path $out 'sba-external-references.csv'))
Assert-True ($external.Count -eq 1 -and $external[0].offset -eq '27' -and $external[0].source_class -eq 'com/lunarclient/apollo/mods/Mods') 'Unexpected external schema reference'
$schema = Get-Content (Join-Path $out 'sba_schema.javap.txt') -Raw
Assert-True (([regex]::Matches($schema, '// String sba\r?\n')).Count -eq 90) 'Not all 90 schema paths have literal sba'
Assert-True (([regex]::Matches($schema, 'putstatic\s+#\d+\s+// Field [A-Z0-9_]+:Lcom/lunarclient/apollo/option/')).Count -eq 90) 'Schema option stores changed'
Assert-True ($schema -match '9:\s+ldc\s+#61\s+// String sba' -and $schema -match '53:\s+putstatic\s+#132\s+// Field ENABLED:') 'First schema argument/store operands changed'
$adapter = Get-Content (Join-Path $out 'adapter.javap.txt') -Raw
Assert-True ($adapter -match '2:\s+invokestatic\s+#172\s+// Method com/moonsworth/lunar/ichor/api/IchorAPI.getPipeline:\(Ljava/lang/Object;\)Ljava/util/Optional;') 'External API boundary changed'
Assert-True ($adapter -match '11:\s+invokevirtual\s+#168\s+// Method com/moonsworth/lunar/ichor/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RIRIRRORIOIRRRRIHORHIIOCRROOCC:\(\)Ljava/util/stream/Stream;') 'External stream boundary changed'
Assert-True ($adapter -match '7:\s+invokevirtual\s+#108\s+// Method com/lunarclient/apollo/modsetting/v1/Mod\$Builder.setId:\(Ljava/lang/String;\)') 'External IDs no longer directly serialized'
Assert-True ($summary.ichor_implementation_classes -eq 0) 'Unexpected main-JAR external implementation'
$checks.Add('90 literal SBA option paths, sole external schema reference and exact Ichor inventory request/ID serialization operands checked')
$registry = Get-Content (Join-Path $out 'native_registry.javap.txt') -Raw
foreach ($pc in @(1319,1353)) { Assert-True ($registry -match ([string]$pc + ':\s+iconst_0')) ('Missing false constructor argument at PC ' + $pc) }
$sky = Get-Content (Join-Path $out 'skyblock_parent.javap.txt') -Raw
Assert-True ($sky -match 'getId\(\);\s+descriptor: \(\)Ljava/lang/String;\s+Code:\s+0:\s+ldc\s+#7\s+// String SKYBLOCK\s+2:\s+areturn') 'SKYBLOCK getter changed'
$checks.Add('Both conditional boolean constructor arguments are false; exact SKYBLOCK getter excludes parent substitution')
[ordered]@{status='PASS';scope='static artifact and operand verification only';target_execution=$false;input_files_verified=$inputs.Count;independent_native_closure=$native.Count;constructor_sites_verified=$join.Count;checks=@($checks)} | ConvertTo-Json -Depth 5 | Set-Content (Join-Path $out 'verification.json') -Encoding utf8
Get-Content (Join-Path $out 'verification.json') -Raw
