$ErrorActionPreference = 'Stop'
$started = [DateTimeOffset]::Now.ToString('o')
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$evidence = Join-Path $PSScriptRoot 'evidence'
$owners = Get-Content -LiteralPath (Join-Path $evidence 'owners.json') -Raw | ConvertFrom-Json -AsHashtable
$methodPath = Join-Path $evidence 'method-evidence.json'
if (Test-Path -LiteralPath $methodPath) { throw 'Analysis already exists; preserve it and use another attempt.' }
$allLines = @{}
foreach ($key in $owners.Keys) { $allLines[$key] = [IO.File]::ReadAllLines((Join-Path $evidence ($key + '.javap.txt'))) }
$methods = [Collections.Generic.List[object]]::new()
function Add-Method {
  param([string]$Id, [string]$OwnerKey, [int]$FirstLine, [string]$SourceKey, [int]$SourceFirst, [int]$SourceLast)
  $lines = $allLines[$OwnerKey]
  $first = $FirstLine - 1
  $declaration = $lines[$first].Trim()
  if ($lines[$first] -notmatch '^  .+\(.*\);$') { throw "Invalid method start: $Id" }
  if ($lines[$first + 1] -notmatch '^    descriptor: (.+)$') { throw "Missing descriptor: $Id" }
  $descriptor = $Matches[1]
  $last = $first + 1
  while ($last + 1 -lt $lines.Length -and $lines[$last + 1] -notmatch '^  (?:.+\(.*\);|static \{\};)$' -and $lines[$last + 1] -ne '}') { $last++ }
  $prefix = $declaration.Substring(0, $declaration.IndexOf('('))
  $name = ($prefix -split '\s+')[-1]
  if ($name -eq $owners[$OwnerKey].Replace('/', '.')) { $name = '<init>' }
  $instructions = @(
    for ($i = $first; $i -le $last; $i++) {
      if ($lines[$i] -match '^\s+(\d+):\s+([a-z][a-z0-9_]*)(.*)$') {
        [pscustomobject]@{ offset = [int]$Matches[1]; opcode = $Matches[2]; operand = $Matches[3].Trim(); javap_line = $i + 1 }
      }
    }
  )
  $sourcePath = 'decompiled/render-complete/readable/' + $owners[$SourceKey] + '.java'
  $methods.Add([pscustomobject]@{
    id = $Id; owner = $owners[$OwnerKey]; name = $name; descriptor = $descriptor
    declaration = $declaration; javap = 'evidence/' + $OwnerKey + '.javap.txt'
    javap_lines = @($FirstLine, ($last + 1)); source = $sourcePath
    source_snapshot = 'evidence/sources/' + $SourceKey + '.java'; source_lines = @($SourceFirst, $SourceLast)
    instructions = $instructions
  })
}
function Find-Header {
  param([string]$Key, [string]$Pattern)
  $hits = @(for ($i = 0; $i -lt $allLines[$Key].Length; $i++) { if ($allLines[$Key][$i] -match $Pattern) { $i + 1 } })
  if ($hits.Count -ne 1) { throw "Expected one header: $Key / $Pattern; got $($hits.Count)" }
  return $hits[0]
}
Add-Method 'parent-constructor' 'parent' 230 'parent' 18 36
Add-Method 'parent-id' 'parent' (Find-Header 'parent' '^  public java.lang.String getId\(') 'parent' 39 43
Add-Method 'parent-children' 'parent' (Find-Header 'parent' '^  protected .* HHCCRHOIRORIHIHRHIIHHIHRHROOOO\(') 'parent' 45 48
Add-Method 'hud-constructor' 'inventory_hud' 322 'inventory_hud' 21 35
Add-Method 'hud-id' 'inventory_hud' (Find-Header 'inventory_hud' '^  public java.lang.String getId\(') 'inventory_hud' 38 41
Add-Method 'hud-refresh' 'inventory_hud' 481 'inventory_hud' 54 71
Add-Method 'renderer-constructor' 'inventory_hud_renderer' 301 'inventory_hud' 76 80
Add-Method 'renderer-draw' 'inventory_hud_renderer' 320 'inventory_hud' 85 151
Add-Method 'renderer-pass-flag' 'inventory_hud_renderer' 704 'inventory_hud' 153 156
Add-Method 'renderer-visibility' 'inventory_hud_renderer' 714 'inventory_hud' 158 168
Add-Method 'runnable-default-priority' 'native_module_base' 1863 'native_module_base' 229 232
Add-Method 'runnable-consumer-adapter' 'native_module_base' 1900 'native_module_base' 239 242
Add-Method 'runnable-invoke-body' 'native_module_base' 3185 'native_module_base' 240 241
Add-Method 'lifecycle-update' 'event_support' 625 'event_support' 67 88
Add-Method 'lifecycle-parent-gate' 'event_support' 765 'event_support' 90 99
Add-Method 'lifecycle-register' 'event_support' 900 'event_support' 119 130
Add-Method 'lifecycle-unregister' 'event_support' 972 'event_support' 132 140
Add-Method 'lifecycle-store' 'event_support' 1062 'event_support' 150 156
Add-Method 'shared-child-predicate' 'shared_hud_renderer' 1861 'shared_hud_renderer' 271 283
Add-Method 'shared-draw-handoff' 'shared_hud_renderer' 1741 'shared_hud_renderer' 290 298
$methods.ToArray() | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath $methodPath -Encoding utf8

# The collector's broad textual prefilter also retained a row in which the event
# was only source_class. Keep the original artifacts, then apply parsed equality.
$candidateRows = @(Import-Csv -LiteralPath (Join-Path $evidence 'refresh-event-reference-census.csv'))
$event = $owners['refresh_event']
$targetRows = @($candidateRows | Where-Object { $_.target_owner -ceq $event })
$excludedRows = @($candidateRows | Where-Object { $_.target_owner -cne $event })
$targetRows | Export-Csv -LiteralPath (Join-Path $evidence 'refresh-event-target-census.csv') -NoTypeInformation -Encoding utf8
$excludedRows | Export-Csv -LiteralPath (Join-Path $evidence 'refresh-event-excluded-source-rows.csv') -NoTypeInformation -Encoding utf8
$constructors = @($targetRows | Where-Object { $_.opcode -eq 'new' -or ($_.kind -eq 'invoke' -and $_.target_name -eq '<init>') })
$indexPath = Join-Path $repo 'fabric-mod/build/deobfuscation/bytecode/report.json'
$indexBefore = (Get-FileHash -LiteralPath $indexPath -Algorithm SHA256).Hash.ToLowerInvariant()
$index = Get-Content -LiteralPath $indexPath -Raw | ConvertFrom-Json
Copy-Item -LiteralPath $indexPath -Destination (Join-Path $evidence 'bytecode-index-report.json')
$pins = @(Get-Content -LiteralPath (Join-Path $evidence 'input-pins.json') -Raw | ConvertFrom-Json)
$jarPin = @($pins | Where-Object { $_.path -eq 'lunar-original.jar' })[0]
$producerBoundary = [ordered]@{
  status = 'NO_EXPLICIT_CONSTRUCTION_OPERAND_IN_MATCHED_MAIN_JAR_INDEX'
  event = $event; input_prefilter_rows = $candidateRows.Count; exact_target_rows = $targetRows.Count
  excluded_source_only_rows = $excludedRows.Count
  counts_by_kind = @($targetRows | Group-Object kind | ForEach-Object { @{ kind = $_.Name; count = $_.Count } })
  explicit_construction_rows = $constructors
  scope = 'Parsed exact target_owner equality over all textual candidates from references.csv; the all-class index input hash matches the disassembled original JAR.'
  index_complete = $index.complete; index_classes_parsed = $index.counters.parsed; index_classes_failed = $index.counters.failed
  index_jar_sha256 = $index.input.sha256
  supersedes = @('evidence/refresh-event-producer-boundary.json')
  correction = 'The earlier totalTargetRows=146 was a broad textual candidate count. One event-source constructor row targets the base event, leaving 145 actual target-owner rows. The zero explicit construction result is unchanged.'
  limitations = @('Does not exclude reflection, native code, external/version JARs, event reuse, generic construction, or another delivery mechanism.', 'No event emitter, cadence, runtime activation, dispatch, or execution has been established.')
}
$producerBoundary | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $evidence 'refresh-event-producer-boundary-v2.json') -Encoding utf8
$extraPins = @([pscustomobject]@{ path = 'fabric-mod/build/deobfuscation/bytecode/report.json'; sha256 = $indexBefore; bytes = (Get-Item -LiteralPath $indexPath).Length; unchanged_after_copy = $indexBefore -eq (Get-FileHash -LiteralPath $indexPath -Algorithm SHA256).Hash.ToLowerInvariant() })
$extraPins | ConvertTo-Json -AsArray -Depth 5 | Set-Content -LiteralPath (Join-Path $evidence 'supplemental-input-pins.json') -Encoding utf8

$checks = [Collections.Generic.List[object]]::new()
function Check-Value { param([string]$Id, [bool]$Passed, [string]$Detail); $checks.Add([pscustomobject]@{ id = $Id; passed = $Passed; detail = $Detail }) }
function Check-Instruction {
  param([string]$Method, [int]$Offset, [string]$Opcode, [string]$OperandPattern)
  $methodObject = @($methods | Where-Object { $_.id -eq $Method })[0]
  $hits = @($methodObject.instructions | Where-Object { $_.offset -eq $Offset -and $_.opcode -eq $Opcode -and $_.operand -match $OperandPattern })
  Check-Value "$Method@$Offset" ($hits.Count -eq 1) "$Opcode / $OperandPattern"
}
Check-Value 'index-input-identity' ($index.input.sha256 -eq $jarPin.sha256 -and $index.complete -and $index.counters.failed -eq 0) 'Saved complete 17,432-class index refers to the freshly hashed original JAR.'
Check-Value 'target-census-correction' ($candidateRows.Count -eq 146 -and $targetRows.Count -eq 145 -and $excludedRows.Count -eq 1 -and $constructors.Count -eq 0) 'Parsed target-owner census; no explicit construction target.'
Check-Instruction 'hud-constructor' 126 'bipush' '^27$'
Check-Instruction 'hud-constructor' 168 'ldc' ([regex]::Escape($event))
Check-Instruction 'hud-constructor' 170 'aload_0' '^$'
Check-Instruction 'hud-constructor' 171 'invokedynamic' 'InvokeDynamic #0:run:'
Check-Instruction 'hud-constructor' 176 'invokevirtual' 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:\(Ljava/lang/Class;Ljava/lang/Runnable;\)V'
Check-Instruction 'runnable-default-priority' 3 'bipush' '^100$'
Check-Instruction 'runnable-default-priority' 5 'invokevirtual' 'Ljava/lang/Runnable;I\)V'
Check-Instruction 'runnable-consumer-adapter' 17 'invokedynamic' '#15:accept:\(Ljava/lang/Runnable;\)Ljava/util/function/Consumer;'
Check-Instruction 'runnable-consumer-adapter' 23 'invokeinterface' 'Ljava/util/function/Consumer;I\)V'
Check-Instruction 'runnable-invoke-body' 1 'invokeinterface' 'java/lang/Runnable.run:\(\)V'
$adapter = @($methods | Where-Object { $_.id -eq 'runnable-invoke-body' })[0]
Check-Value 'adapter-does-not-load-event-argument' (@($adapter.instructions | Where-Object { $_.opcode -match '^aload' -and ($_.opcode -eq 'aload_1' -or $_.operand -eq '1') }).Count -eq 0 -and $adapter.instructions.Count -eq 3) 'The three-instruction body loads Runnable only, invokes run(), and returns.'
Check-Instruction 'hud-refresh' 34 'invokestatic' 'java/util/Arrays.fill:'
Check-Instruction 'hud-refresh' 57 'invokeinterface' 'bridge\$getMainInventory:\(\)Ljava/util/List;'
Check-Instruction 'hud-refresh' 68 'bipush' '^9$'
Check-Instruction 'hud-refresh' 73 'invokeinterface' 'java/util/List.size:\(\)I'
Check-Instruction 'hud-refresh' 83 'invokeinterface' 'java/util/List.get:\(I\)Ljava/lang/Object;'
Check-Instruction 'hud-refresh' 124 'isub' '^$'
Check-Instruction 'hud-refresh' 126 'aastore' '^$'
Check-Instruction 'renderer-draw' 487 'aaload' '^$'
Check-Instruction 'renderer-draw' 528 'irem' '^$'
Check-Instruction 'renderer-draw' 535 'idiv' '^$'
Check-Instruction 'renderer-draw' 543 'invokevirtual' 'scale:\(FFF\)V'
Check-Instruction 'renderer-draw' 568 'invokevirtual' 'translate:\(DDD\)V'
Check-Instruction 'renderer-draw' 597 'iconst_0' '^$'
Check-Instruction 'renderer-draw' 598 'iconst_0' '^$'
Check-Instruction 'renderer-draw' 599 'iconst_1' '^$'
Check-Instruction 'renderer-draw' 600 'invokeinterface' 'bridge\$renderItemAndEffectIntoGUI:.*;IIZ\)V'
Check-Instruction 'lifecycle-store' 14 'invokeinterface' 'java/util/Map.put:'
Check-Instruction 'lifecycle-store' 24 'ifeq' '^36$'
Check-Instruction 'lifecycle-store' 33 'invokevirtual' 'Ljava/util/function/Consumer;I\)V'
$protected = @($pins | ForEach-Object {
  $path = if ([IO.Path]::IsPathRooted($_.path)) { $_.path } else { Join-Path $repo $_.path }
  $hash = (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()
  [pscustomobject]@{ path = $_.path; before = $_.sha256; after = $hash; unchanged = $hash -eq $_.sha256 }
})
$protected | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath (Join-Path $evidence 'final-protected-readback.json') -Encoding utf8
Check-Value 'protected-inputs-unchanged' (@($protected | Where-Object { -not $_.unchanged }).Count -eq 0 -and $extraPins[0].unchanged_after_copy) 'All 17 previously pinned inputs plus the index report remained unchanged.'
$checks.ToArray() | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $evidence 'static-checks.json') -Encoding utf8
$failed = @($checks | Where-Object { -not $_.passed })
$receipt = @{ command = "& './decompiled/agent45-wave2/17-inventory-flow/analyze.ps1'"; started = $started; ended = [DateTimeOffset]::Now.ToString('o'); exitCode = [int]($failed.Count -gt 0); staticOnly = $true; disassembly_reused = $true; method_count = $methods.Count; checks_passed = $checks.Count - $failed.Count; checks_failed = $failed.Count }
$receipt | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath (Join-Path $evidence 'analysis-command.json') -Encoding utf8
if ($failed.Count) { $failed | ConvertTo-Json; throw 'Static evidence checks failed.' }
$receipt | ConvertTo-Json
