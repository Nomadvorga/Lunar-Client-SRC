param([string]$Attempt = 'attempt-01')
$ErrorActionPreference = 'Stop'
$repo = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
if ($Attempt -notmatch '^attempt-[0-9][0-9]$') { throw 'Use attempt-NN' }
$build = Join-Path $repo "fabric-mod/build/agent45-wave2/39-record-components/$Attempt"
$evidence = Join-Path $PSScriptRoot "evidence/$Attempt"
if ((Test-Path $build) -or (Test-Path $evidence)) { throw 'Attempt already exists; inspect it and select a new attempt.' }
New-Item -ItemType Directory -Path $build,$evidence | Out-Null
$java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe'
$javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe'
$shared = Join-Path $repo 'fabric-mod/tools/deobfuscation/RecordStructureAudit.java'
$strict = Join-Path $repo 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$memberSource = Join-Path $repo 'fabric-mod/tools/deobfuscation/MemberAnnotationIndex.java'
$typeSource = Join-Path $repo 'fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java'
$memberReport = Join-Path $repo 'fabric-mod/docs/generated/member-annotations/report.json'
$v4 = Join-Path $repo 'decompiled/roundtrip-candidates/record-structure-v4'
$protected = @($shared,$strict,$memberSource,$typeSource,$memberReport,
    (Join-Path $v4 'evidence/events-saved-comparison.json'),
    (Join-Path $v4 'evidence/webosr-saved-comparison.json'),
    (Join-Path $v4 'evidence/selftest.json'),
    (Join-Path $v4 'evidence/fixture-full-facts.json'))
function FileFact([string]$Path) {
    $item = Get-Item -LiteralPath $Path
    [ordered]@{path=$item.FullName.Replace('\','/');bytes=$item.Length;sha256=(Get-FileHash -Algorithm SHA256 -LiteralPath $Path).Hash.ToLowerInvariant()}
}
function SaveJson([string]$Path, $Value) {
    $Value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $Path -Encoding utf8
}
$before = @($protected | ForEach-Object {FileFact $_})
SaveJson (Join-Path $evidence 'protected-before.json') $before
$commands = [Collections.Generic.List[object]]::new()
function Run([string]$Name,[string]$Exe,[string[]]$Arguments) {
    $command = [ordered]@{name=$Name;executable=(FileFact $Exe);arguments=$Arguments;working_directory=$repo.Replace('\','/')}
    SaveJson (Join-Path $evidence "$Name.command.json") $command
    $watch = [Diagnostics.Stopwatch]::StartNew()
    & $Exe @Arguments 1> (Join-Path $evidence "$Name.stdout.log") 2> (Join-Path $evidence "$Name.stderr.log")
    $exit = $LASTEXITCODE
    $watch.Stop()
    $result = [ordered]@{name=$Name;exit_code=$exit;elapsed_ms=$watch.ElapsedMilliseconds}
    SaveJson (Join-Path $evidence "$Name.result.json") $result
    $commands.Add($result)
    SaveJson (Join-Path $evidence 'commands.json') $commands.ToArray()
    if ($exit -ne 0) { throw "$Name failed (exit $exit); inspect saved logs before choosing a fresh attempt" }
}
Run 'java-version' $java @('-version')
Run 'javac-version' $javac @('-version')
$fixtures = Join-Path $build 'fixtures'
$baseline = Join-Path $build 'baseline'
$patched = Join-Path $build 'patched'
New-Item -ItemType Directory -Path $fixtures,$baseline,$patched | Out-Null
Run 'compile-fixtures' $javac @('--release','17','-g:none','-proc:none','-implicit:none','-d',$fixtures,
    (Join-Path $PSScriptRoot 'fixtures/Fixtures.java'),(Join-Path $PSScriptRoot 'fixtures/Fixtures39.java'))
Run 'compile-baseline' $javac @('--release','17','-proc:none','-implicit:none','-d',$baseline,$shared,(Join-Path $PSScriptRoot 'RecordComponentProbe39.java'))
Run 'baseline-probe' $java @('-Xmx256m','-cp',$baseline,'RecordComponentProbe39','baseline',$fixtures,(Join-Path $evidence 'baseline'))
Run 'baseline-selftest' $java @('-Xmx256m','-cp',$baseline,'RecordStructureAudit','selftest',$fixtures,(Join-Path $evidence 'baseline-selftest.json'))
Run 'compile-patched' $javac @('--release','17','-proc:none','-implicit:none','-d',$patched,(Join-Path $PSScriptRoot 'src/RecordStructureAudit.java'),(Join-Path $PSScriptRoot 'RecordComponentProbe39.java'))
Run 'patched-probe' $java @('-Xmx256m','-cp',$patched,'RecordComponentProbe39','patched',$fixtures,(Join-Path $evidence 'patched'))
Run 'patched-selftest' $java @('-Xmx256m','-cp',$patched,'RecordStructureAudit','selftest',$fixtures,(Join-Path $evidence 'patched-selftest.json'))
Run 'synthetic-javap' $javap @('-v','-p',(Join-Path $fixtures 'ValuesRecord39.class'),(Join-Path $fixtures 'PathsRecord39.class'))
Run 'fixture-facts' $java @('-Xmx256m','-cp',$patched,'RecordStructureAudit','inspect',(Join-Path $evidence 'fixture-facts.json'),
    (Join-Path $fixtures 'ValuesRecord39.class'),(Join-Path $fixtures 'PathsRecord39.class'),(Join-Path $fixtures 'Plain39.class'),(Join-Path $fixtures 'Zero39.class'))

# Existing complete inventory is sufficient to establish a zero Record-attribute
# count in its exact original-JAR input. No original-JAR regeneration is run.
$report = Get-Content -Raw -LiteralPath $memberReport | ConvertFrom-Json
$csvFacts = foreach ($name in $report.artifacts.PSObject.Properties.Name) {
    $actual = FileFact (Join-Path (Split-Path $memberReport) $name)
    $expected = $report.artifacts.$name
    if ($actual.sha256 -ne $expected.sha256 -or $actual.bytes -ne $expected.bytes) { throw "Existing inventory artifact hash mismatch: $name" }
    [ordered]@{artifact=$name;verified=$true;bytes=$actual.bytes;sha256=$actual.sha256}
}
$recordProp = $report.unsupported_or_opaque_attributes.PSObject.Properties['class.Record']
if ($null -ne $recordProp) { $recordCount = [long]$recordProp.Value } else { $recordCount = 0 }
$selected = foreach ($name in @('events-saved-comparison','webosr-saved-comparison')) {
    $saved = Get-Content -Raw -LiteralPath (Join-Path $v4 "evidence/$name.json") | ConvertFrom-Json
    foreach ($item in $saved.results) {
        [ordered]@{evidence="decompiled/roundtrip-candidates/record-structure-v4/evidence/$name.json";entry=$item.entry;
            comparison_status=$item.status;original_status=$item.original.status;generation_status=$item.generation.status;
            original_sha256=$item.original.sha256;original_record_attribute_present=$item.original.facts.record_attribute_present;
            generation_sha256=$item.generation.sha256;generation_record_attribute_present=$item.generation.facts.record_attribute_present;
            original_component_count=if($null -eq $item.original.facts.record_components){$null}else{@($item.original.facts.record_components).Count};
            generation_component_count=if($null -eq $item.generation.facts.record_components){$null}else{@($item.generation.facts.record_components).Count}}
    }
}
SaveJson (Join-Path $evidence 'existing-coverage.json') ([ordered]@{
    inventory_input=$report.input;complete=$report.complete;counters=$report.counters;
    observed_class_Record_attributes=$recordCount;
    inference='MemberAnnotationIndex treats Record as a known opaque class attribute; every class-level occurrence is counted at attributes() lines 404..439. A complete 17432/17432 report with zero failures and no class.Record key gives zero occurrences for that exact hashed JAR.';
    caveat='Persisted inventory inference, not a fresh all-JAR parse. No record components can be present without a Record attribute; no whole-JAR record annotation parser validation is implied.';
    verified_inventory_artifacts=@($csvFacts);selected_saved_comparisons=@($selected)})
$after = @($protected | ForEach-Object {FileFact $_})
SaveJson (Join-Path $evidence 'protected-after.json') $after
if (($before | ConvertTo-Json -Depth 10 -Compress) -cne ($after | ConvertTo-Json -Depth 10 -Compress)) { throw 'Protected input changed during run' }
$inputs = @($shared,$strict,$memberSource,$typeSource,$memberReport,
    (Join-Path $PSScriptRoot 'src/RecordStructureAudit.java'),
    (Join-Path $PSScriptRoot 'RecordComponentProbe39.java'),
    (Join-Path $PSScriptRoot 'fixtures/Fixtures.java'),(Join-Path $PSScriptRoot 'fixtures/Fixtures39.java'),
    (Join-Path $PSScriptRoot 'reproduce.ps1')) | ForEach-Object {FileFact $_}
SaveJson (Join-Path $evidence 'inputs.json') @($inputs)
$outputs = Get-ChildItem -LiteralPath $build -Recurse -File | Sort-Object FullName | ForEach-Object {FileFact $_.FullName}
SaveJson (Join-Path $evidence 'build-outputs.json') @($outputs)
SaveJson (Join-Path $evidence 'completion.json') ([ordered]@{status='PASS';commands=$commands.ToArray();protected_inputs_unchanged=$true;
    target_classes_loaded_or_executed=$false;fixture_classes_loaded_or_executed=$false;network_used=$false;
    shared_outputs_modified=$false;build_directory=$build.Replace('\','/');evidence_directory=$evidence.Replace('\','/')})
Write-Output "PASS $Attempt"
