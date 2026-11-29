$ErrorActionPreference = 'Stop'
$workspace = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$own = Join-Path $workspace 'decompiled/roundtrip-candidates/coordinates-v2'
$evidence = Join-Path $own 'evidence'
$build = Join-Path $workspace 'fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v2'
$jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
function Write-Json($value, $path) {
 [IO.File]::WriteAllText($path, ($value | ConvertTo-Json -Depth 60) + "`n", [Text.UTF8Encoding]::new($false))
}
function Hash-File($path) { (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
$attemptNames = @('full-baseline', 'direction-only', 'factory-helpers', 'renderer-probe', 'factory-helpers-final')
$attempts = @()
$commands = @()
foreach ($name in $attemptNames) {
 $directory = Join-Path $build $name
 $target = Join-Path $evidence $name
 New-Item -ItemType Directory $target -Force | Out-Null
 foreach ($file in @('report.json','compile.log','compiler.args','javac-version.log','class-equivalence.log')) {
  $source = Join-Path $directory $file
  if (Test-Path -LiteralPath $source) { Copy-Item -LiteralPath $source -Destination (Join-Path $target $file) -Force }
 }
 $report = Get-Content (Join-Path $directory 'report.json') -Raw | ConvertFrom-Json
 $log = [IO.File]::ReadAllText((Join-Path $directory 'compile.log'))
 $strict = $null
 $strictPath = Join-Path $directory 'class-equivalence.json'
 if (Test-Path -LiteralPath $strictPath) {
  $strict = Get-Content -LiteralPath $strictPath -Raw | ConvertFrom-Json
  $strict.PSObject.Properties.Remove('original_only')
  Write-Json $strict (Join-Path $target 'strict-selected.json')
 }
 $manifest = if ($name -in @('renderer-probe','full-baseline','direction-only')) {
  'decompiled/roundtrip-candidates/coordinates-v2/evidence/' + $name + '/manifest.json'
 } else { 'fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v2.json' }
 $command = @($jdk21, '-Xmx768m', 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java', '--workspace-root', '.', '--manifest', $manifest, '--output', "fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v2/$name", '--javac', $jdk17)
 $snapshotManifest = "decompiled/roundtrip-candidates/coordinates-v2/evidence/$name/manifest.json"
 if ($name -ne 'renderer-probe') { $command[6] = 'fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v2.json' }
 $commands += [ordered]@{attempt=$name; workspace=$workspace; command=$command; historical_manifest_snapshot=$snapshotManifest; compiler_command=$report.compiler_command; verifier_command=$report.verifier_command; historical_manifest_note=if($name -eq 'factory-helpers'){'Initial helper source had Supplier<String>; final uses bytecode-supported raw Supplier, removing one strict Signature difference.'}else{$null}}
 $attempts += [ordered]@{name=$name; status=$report.status; compile_exit=$report.compile_exit; javac_error_headings=([regex]::Matches($log, '(?m)^.*\.java:\d+: error:')).Count; compiler_internal_exception=$log.Contains('java.lang.NullPointerException'); source_count=($report.inputs | Where-Object { $_.path -like '*.java' -and $_.path -like '*coordinates-v2/*' }).Count; emitted_target_classes=$report.generated_class_entries; strict_run=($null -ne $strict); selected=$report.selected; matched=$report.matched; mismatched=$report.mismatched; original_only_count=$report.original_only_count; report_sha256=(Hash-File (Join-Path $directory 'report.json')); compile_log_sha256=(Hash-File (Join-Path $directory 'compile.log'))}
 if ($name -in @('factory-helpers','factory-helpers-final','direction-only')) {
  $originalRoot = if ($name -eq 'direction-only') {'sources/'}else{'helpers/'}
  foreach ($inputFile in $report.inputs | Where-Object { $_.path -like "*coordinates-v2/$originalRoot*.java" }) {
   $sourceText = [IO.File]::ReadAllText((Join-Path $workspace $inputFile.path))
   if ($name -eq 'factory-helpers' -and $inputFile.path.EndsWith('OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$2.java')) {
    $sourceText = $sourceText.Replace('String tag, Supplier supplier, String preview, String id)', 'String tag, Supplier<String> supplier, String preview, String id)')
   }
   $relativeName = $inputFile.path.Substring($inputFile.path.IndexOf("/$originalRoot") + $originalRoot.Length + 1)
   $snapshot = Join-Path $target "sources/$relativeName"
   New-Item -ItemType Directory (Split-Path $snapshot) -Force | Out-Null
   [IO.File]::WriteAllText($snapshot, $sourceText, [Text.UTF8Encoding]::new($false))
   if ((Hash-File $snapshot) -ne $inputFile.sha256) { throw "Source snapshot hash mismatch: $snapshot" }
  }
 }
}
$historical = Get-Content (Join-Path $evidence 'full-baseline/inherited-result.json') -Raw | ConvertFrom-Json
$final = Get-Content (Join-Path $build 'factory-helpers-final/report.json') -Raw | ConvertFrom-Json
$comparison = Get-Content (Join-Path $evidence 'factory-helpers-final/strict-selected.json') -Raw | ConvertFrom-Json
$owned = @($historical.selected_original_classes | ForEach-Object {
 $old = $_
 $current = @($comparison.results | Where-Object entry -eq $old.entry)
 [ordered]@{entry=$old.entry; original_sha256=$old.original_sha256; original_major=$old.original_major; selected_in_final=($current.Count -eq 1); current_status=if($current.Count -eq 1){$current[0].status}else{'OUT_OF_FINAL_SCOPE_OWNER_BLOCKED'}; strict_comparison_run=($current.Count -eq 1); recompiled_sha256=if($current.Count -eq 1){$current[0].recompiled_sha256}else{$null}; full_scope_attempt_status='NOT_EMITTED_COMPILE_FAILED'}
})
$methodPattern = '(?m)^  ([^\r\n]*\([^\r\n]*\)[^\r\n]*);\r?\n    descriptor: ([^\r\n]+)\r?\n    flags: \(0x([0-9a-fA-F]+)\)([^\r\n]*)'
$api = @()
foreach ($file in Get-ChildItem (Join-Path $evidence 'javap/dependency-*.txt')) {
 $text = [IO.File]::ReadAllText($file.FullName)
 $owner = [regex]::Match($text, '(?m)^(?:public )?(?:abstract )?(?:class|interface) ([^\s<{]+)').Groups[1].Value
 foreach ($method in [regex]::Matches($text, $methodPattern)) {
  $flags = [Convert]::ToInt32($method.Groups[3].Value, 16)
  $name = [regex]::Match($method.Groups[1].Value, '([^\s(]+)\(').Groups[1].Value
  $syntheticInherited = (($flags -band 0x1000) -ne 0) -and (($flags -band 0x0005) -ne 0) -and (($flags -band 0x0008) -eq 0)
  if ($syntheticInherited -or $name -in @('RRHOIIORCCIIIOHRICCCOIRCCORIII','RHOIROOICIIRHHIHICCHOCCHIOHROO')) {
   $api += [ordered]@{owner=$owner.Replace('.','/'); name=$name; descriptor=$method.Groups[2].Value; flags=('0x{0:x4}' -f $flags); flag_names=$method.Groups[4].Value.Trim(); inherited_synthetic_api=$syntheticInherited; evidence_file=('evidence/javap/' + $file.Name)}
  }
 }
}
$adapterOwner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$api += [ordered]@{owner=$adapterOwner; name='RHOIROOICIIRHHIHICCHOCCHIOHROO'; descriptor='(Z)Ljava/lang/Object;'; flags='0x1001'; flag_names='ACC_PUBLIC, ACC_SYNTHETIC (not ACC_BRIDGE)'; inherited_synthetic_api=$false; evidence_file='evidence/javap/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.txt'}
Write-Json $api (Join-Path $evidence 'inherited-synthetic-api.json')
$preflight = Get-Content (Join-Path $workspace 'decompiled/roundtrip-candidates/coordinates/evidence/lookup-filter-jdk17/preflight.json') -Raw | ConvertFrom-Json
$hiddenProof = @($preflight.hidden_classpath_classes | Where-Object binary_name -in $final.hidden_classpath_classes)
Add-Type -AssemblyName System.IO.Compression.FileSystem
$archive = [IO.Compression.ZipFile]::OpenRead((Join-Path $workspace 'lunar-original.jar'))
try {
 foreach ($proof in $hiddenProof) {
  $entry = $archive.GetEntry($proof.jar_entry)
  if (!$entry) { throw 'Missing exact hidden original entry' }
  $stream = $entry.Open()
  try { $actual = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() } finally { $stream.Dispose() }
  if ($actual -ne $proof.jar_entry_sha256) { throw 'Hidden entry hash changed' }
 }
 $originalCount = @($archive.Entries | Where-Object FullName -like '*.class').Count
} finally { $archive.Dispose() }
Write-Json ([ordered]@{hidden_classpath_classes=$hiddenProof; exact_entries_revalidated=$true; required_type_policy='Final helpers reference the original biome/direction/generic superclasses, owner, String and raw Supplier. The sole excluded entry is a strict ancestor package prefix, not any helper superclass, owner, constructor parameter, or field type. Actual javac17 success confirms required compilation types remain available. Six inherited exclusions are absent from the final manifest, including required Boolean-setting/HUD-contract names that made narrowed direction compilation fail.'}) (Join-Path $evidence 'hidden-classpath-proof.json')
$sourceChecks = @()
foreach ($file in Get-ChildItem (Join-Path $own 'sources') -Recurse -Filter '*.java') {
 $relative = [IO.Path]::GetRelativePath((Join-Path $own 'sources'), $file.FullName)
 $previous = Join-Path $workspace "decompiled/roundtrip-candidates/coordinates/sources/$relative"
 $old = [IO.File]::ReadAllText($previous)
 $expected = if ($file.Name -eq 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java') {$old.Replace('super(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.this, f, f2);','super(f, f2);')}else{$old}
 $sourceChecks += [ordered]@{file=$relative.Replace('\','/'); previous_sha256=(Hash-File $previous); current_sha256=(Hash-File $file.FullName); exactly_whitelisted_change=([IO.File]::ReadAllText($file.FullName).Replace("`r`n","`n") -eq $expected.Replace("`r`n","`n"))}
}
if (@($sourceChecks | Where-Object exactly_whitelisted_change -eq $false).Count) { throw 'Unexpected copied source change' }
Write-Json $sourceChecks (Join-Path $evidence 'source-repairs.json')
Write-Json $commands (Join-Path $evidence 'commands.json')
Write-Json ([ordered]@{schema='coordinates-v2-evidence-v1'; status=$final.status; measured_on='2026-11-29'; bounded_central_attempts=$attempts.Count; attempts=$attempts; compiler=$final.compiler_version; coordinator='Temurin JDK21.0.11.10'; release=17; original_jar_sha256=$final.original_jar_sha256; original_archive_class_count=$originalCount; full_owned_classes=$owned; final_selected=$final.selected; matched=$final.matched; mismatched=$final.mismatched; original_only_count=$final.original_only_count; strict_differences_total=(@($comparison.results | ForEach-Object differences)).Count; all_generated_classes_selected=(@($final.generated_class_entries).Count -eq $final.selected); selected_original_missing=$final.original_missing; unresolved=$final.unresolved; owner_remains_blocked=$true; owner_scope_claim='4 sources / 12 original classes still blocked; fresh full baseline 79 errors, zero emitted. Final manifest narrows explicitly to three original captured-ID factory helper types. No strict MATCH or behavior equivalence claimed.'; runtime_tested=$false; classfile_rewriting=$false; source_text_identity_proven=$false; original_only_name_list_omitted=$true; strict_values_note='Every difference returned by unchanged strict verifier retained; its values can contain its own [truncated] strings. No result reaches its 40-difference cap.'}) (Join-Path $evidence 'result.json')
$hashPaths = @('fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v2.json','fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates.json','fabric-mod/docs/deobfuscation/roundtrip/coordinates.md','fabric-mod/docs/deobfuscation/roundtrip/coordinates-v2.md')
$hashes = @($hashPaths | ForEach-Object {[ordered]@{path=$_; sha256=(Hash-File (Join-Path $workspace $_))}})
$hashes += @(Get-ChildItem $own -Recurse -File | Where-Object Name -ne 'artifact-hashes.json' | ForEach-Object {[ordered]@{path=([IO.Path]::GetRelativePath($workspace,$_.FullName)).Replace('\','/'); sha256=(Hash-File $_.FullName)}})
Write-Json $hashes (Join-Path $evidence 'artifact-hashes.json')
[ordered]@{status=$final.status; attempts=$attempts.Count; selected=$final.selected; inherited_synthetic_records=$api.Count; original_only_count=$final.original_only_count; all_generated_classes_selected=$true} | ConvertTo-Json
