$ErrorActionPreference = 'Stop'
$Root = (Resolve-Path '.').Path
$Base = Join-Path $Root 'decompiled/roundtrip-candidates/render-math-v11-retry'
$Evidence = Join-Path $Base 'evidence'
$Doc = Join-Path $Root 'fabric-mod/docs/deobfuscation/roundtrip/RENDER-MATH-V11-RETRY.md'

function Hash-File([string]$Path) {
    (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()
}

function Rel([string]$Path) {
    [IO.Path]::GetRelativePath($Root, (Resolve-Path -LiteralPath $Path).Path).Replace('\', '/')
}

function Record-File([string]$Path) {
    $item = Get-Item -LiteralPath $Path
    [ordered]@{ path = Rel $Path; bytes = $item.Length; sha256 = Hash-File $Path }
}

function Write-Json([string]$Path, $Value) {
    $parent = Split-Path -Parent $Path
    New-Item -ItemType Directory -Path $parent -Force | Out-Null
    $Value | ConvertTo-Json -Depth 30 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM
}

if (Test-Path -LiteralPath (Join-Path $Base 'inventory.json')) { throw 'Terminal inventory already exists' }
if (Test-Path -LiteralPath $Doc) { throw 'Matching document already exists' }

$reservationPath = Join-Path $Root 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'
if ((Hash-File $reservationPath) -ne '546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc') { throw 'Reservation snapshot hash changed' }
$snapshot = Get-Content -LiteralPath $reservationPath -Raw | ConvertFrom-Json
$pins = @((Record-File $reservationPath))
foreach ($key in @('original_jar', 'verifier')) {
    $pinned = $snapshot.$key
    $path = Join-Path $Root $pinned.path
    if ((Hash-File $path) -ne $pinned.sha256) { throw "$key pin changed" }
    $pins += Record-File $path
}
if ($snapshot.verifier.policy -ne 'resolved-class-structure-v1') { throw 'Verifier policy changed' }
$pins += Record-File (Join-Path $Root 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java')

New-Item -ItemType Directory -Path $Evidence -Force | Out-Null
Copy-Item -LiteralPath $reservationPath -Destination (Join-Path $Evidence 'reserved-inputs.json')

$oldInventoryPath = Join-Path $Root 'decompiled/roundtrip-candidates/render-math-v11/inventory.json'
if ((Hash-File $oldInventoryPath) -ne '36344eab07dd8ca5545cb9461c19f38b6c3d13a168822a1c8102c5a0150fadc8') { throw 'Prior inventory changed' }
$oldInventory = Get-Content -LiteralPath $oldInventoryPath -Raw | ConvertFrom-Json
foreach ($row in $oldInventory.files) {
    $path = Join-Path $Root ($row.path -replace '/', '\')
    if ((Get-Item $path).Length -ne $row.bytes -or (Hash-File $path) -ne $row.sha256) { throw "Prior inventory mismatch: $path" }
}
$oldDoc = Join-Path $Root 'fabric-mod/docs/deobfuscation/roundtrip/RENDER-MATH-V11.md'
if ((Hash-File $oldDoc) -ne 'f1b274d53ae67fea60d5b47a9e14536c90723e82472f987e72a1f9a2189dca84') { throw 'Prior document changed' }
$priorSeal = [ordered]@{
    inventory = Record-File $oldInventoryPath
    matching_document = Record-File $oldDoc
    all_prior_inventory_files_verified = @($oldInventory.files).Count
    modified_by_retry = $false
}

$admitted = @{}
foreach ($row in $snapshot.admitted_entries) { $admitted[$row.entry] = $true }
$pending = @{}
foreach ($row in $snapshot.unadmitted_v10_proposal_entries) { $pending[$row.entry] = $true }
$reserved = @{}
foreach ($reservedName in $snapshot.reserved_source_owner_roots) { $reserved[$reservedName] = $true }
$rawRoot = Join-Path $Root 'decompiled/render-complete/raw'
$owners = @(
    'com/moonsworth/lunar/client/util/IIHCHIIHCOIICRRCIOCOIRHHHHHRHR',
    'com/moonsworth/lunar/client/util/OCHHHHHRIHRHHOORORCIHOOOIOHIRC'
)
$batches = @('render-math-v11-retry-camera-projection', 'render-math-v11-retry-vector-conversion')
$manifests = @('roundtrip-batch.json', 'roundtrip-batch-attempt-02.json')
$attempts = @()
$scratchRoots = @()
$zipPath = Join-Path $Root $snapshot.original_jar.path
$zip = [IO.Compression.ZipFile]::OpenRead((Resolve-Path -LiteralPath $zipPath).Path)
try {
    for ($i = 0; $i -lt $owners.Count; $i++) {
        $number = $i + 1
        $owner = $owners[$i]
        $batch = $batches[$i]
        $manifestPath = Join-Path $Base $manifests[$i]
        $manifest = Get-Content -LiteralPath $manifestPath -Raw | ConvertFrom-Json
        $sourcePath = Join-Path $Root (($manifest.sourceRoot + '/' + ($owner + '.java')) -replace '/', '\')
        $rawPath = Join-Path $rawRoot ($owner + '.java')
        if ((Hash-File $sourcePath) -ne (Hash-File $rawPath)) { throw "Source changed: $owner" }
        $closure = @($zip.Entries | Where-Object { $_.FullName -eq ($owner + '.class') -or ($_.FullName.StartsWith($owner + '$') -and $_.FullName.EndsWith('.class')) } | Sort-Object FullName)
        if ($closure.Count -ne 1) { throw "Unexpected closure for $owner" }
        $closureNames = @($closure | ForEach-Object { $_.FullName })
        $rootNames = @($closureNames | ForEach-Object { ($_.Substring(0, $_.Length - 6) -split '\$', 2)[0] })
        $overlap = [ordered]@{
            admitted = @($closureNames | Where-Object { $admitted.ContainsKey($_) })
            pending_proposals = @($closureNames | Where-Object { $pending.ContainsKey($_) })
            reserved_owner_roots = @($rootNames | Where-Object { $reserved.ContainsKey($_) })
        }
        if (@($overlap.admitted).Count -or @($overlap.pending_proposals).Count -or @($overlap.reserved_owner_roots).Count) { throw "Exclusion overlap for $owner" }
        $saved = Join-Path $Evidence ('attempt-{0:D2}' -f $number)
        New-Item -ItemType Directory -Path $saved -Force | Out-Null
        $closureRows = @()
        foreach ($entry in $closure) {
            $target = Join-Path $saved (('original-classes/' + $entry.FullName) -replace '/', '\')
            New-Item -ItemType Directory -Path (Split-Path -Parent $target) -Force | Out-Null
            $stream = $entry.Open()
            try { $out = [IO.File]::Open($target, [IO.FileMode]::Create, [IO.FileAccess]::Write); try { $stream.CopyTo($out) } finally { $out.Dispose() } } finally { $stream.Dispose() }
            $closureRows += [ordered]@{ entry = $entry.FullName; bytes = $entry.Length; sha256 = Hash-File $target; preserved_at = Rel $target }
        }
        $scratch = Join-Path $Root ('fabric-mod/build/deobfuscation/original-roundtrip/' + $batch)
        $scratchRoots += $scratch
        Get-ChildItem -LiteralPath $scratch -File | ForEach-Object { Copy-Item -LiteralPath $_.FullName -Destination $saved }
        $reportPath = Join-Path $scratch 'report.json'
        $report = Get-Content -LiteralPath $reportPath -Raw | ConvertFrom-Json
        $expectedStatus = if ($number -eq 1) { 'VERIFICATION_FAILED' } else { 'COMPILE_FAILED' }
        if ($report.status -ne $expectedStatus) { throw "Unexpected report status for $batch" }
        foreach ($input in $report.inputs) {
            $inputPath = Join-Path $Root ($input.path -replace '/', '\')
            if ((Hash-File $inputPath) -ne $input.sha256) { throw "Runner input hash mismatch: $($input.path)" }
        }
        $classDir = Join-Path $scratch 'classes'
        $generated = if (Test-Path -LiteralPath $classDir) { @(Get-ChildItem -LiteralPath $classDir -Recurse -File -Filter '*.class' | ForEach-Object { $_.FullName.Substring($classDir.Length + 1).Replace('\', '/') } | Sort-Object) } else { @() }
        $reportedGenerated = @($report.generated_class_entries | Sort-Object)
        if (($generated -join '|') -ne ($reportedGenerated -join '|')) { throw "Generated class list mismatch: $batch" }
        $strict = $null
        if ($number -eq 1) {
            $strictReport = Get-Content -LiteralPath (Join-Path $scratch 'class-equivalence.json') -Raw | ConvertFrom-Json
            $strict = [ordered]@{}
            foreach ($key in @('policy','selected','matched','mismatched','original_missing','unresolved','errors','results','selected_scope_matches','target_classes_loaded_or_executed')) { $strict[$key] = $strictReport.$key }
            if ($strict.unresolved -ne 1 -or $strict.matched -ne 0 -or $strict.results[0].reason -ne 'unsupported method attribute RuntimeInvisibleTypeAnnotations') { throw 'Strict result changed' }
        }
        $java = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe'
        $javac = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
        $command = @($java, '-Xmx768m', 'tools/deobfuscation/OriginalRoundtrip.java', '--workspace-root', '..', '--manifest', '../' + (Rel $manifestPath), '--output', 'build/deobfuscation/original-roundtrip/' + $batch, '--javac', $javac)
        $attempts += [ordered]@{
            attempt = $number; owner = $owner; manifest = Record-File $manifestPath; raw_source = Record-File $rawPath; copied_source = Record-File $sourcePath; copy_is_byte_identical = $true; complete_original_closure = $closureRows; exclusion_overlaps = $overlap; scratch = Rel $scratch; runner_command = $command; working_directory = Rel (Join-Path $Root 'fabric-mod'); runner_exit = 1; compiler_command = @($report.compiler_command); compiler_version = $report.compiler_version; compile_exit = $report.compile_exit; generated_class_entries = $generated; status = $report.status; strict_verification = $strict; accepted_entries = @()
        }
    }
} finally { $zip.Dispose() }

$excludedOwner = 'com/moonsworth/lunar/client/util/RCOROIRCCIOOIOHIOICHOHIHCRIRRO'
if (-not $admitted.ContainsKey($excludedOwner + '.class') -or -not $reserved.ContainsKey($excludedOwner)) { throw 'Excluded owner check changed' }
$discovery = [ordered]@{
    exhaustive = $false
    scope = 'Heuristic searches of decompiled/render-complete/raw, initially utility sources, then broader raw math/JOML hits.'
    terms = @('org.joml','Matrix4','Quaternion','Vector2/3/4','camera','projection','rotation','transform','frustum','ray','angle','geometry')
    limits = @('JOML-filtered shortlist omits non-JOML math sources.','Final compact-class scan limited sources to at most 16000 bytes and displayed the first 50 eligible rows by size.','Generic terms can match unrelated APIs or variable names; shortlist eligibility is not certification.','No exhaustive historical untried-source proof or absence claim is made.','No further qualifying complete source was established within this bounded retry.')
    excluded_candidate = [ordered]@{ owner = $excludedOwner; reason = 'Already admitted; reserved source owner root.'; attempted = $false; files_created = $false }
    other_inspections = @(
        [ordered]@{ owner = 'com/moonsworth/lunar/client/util/RRHICHRIRRRCORIIIOICHIOIROCCRO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'; reason = 'Broad rendering hierarchy and external dependencies; not attempted.' }
        [ordered]@{ owner = 'com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR'; reason = 'Rendering hierarchy dependencies; not attempted.' }
        [ordered]@{ owner = 'com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OHICCRROROHOORIOHHOIHIHHIRCOHC'; reason = 'Rendering hierarchy dependencies and annotations; not attempted.' }
        [ordered]@{ owner = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'; reason = 'Bounding-box bridge source declares an identically named nested class; unchanged source not established as compilable; not attempted.' }
    )
}
$audit = [ordered]@{
    schema = 'render-math-v11-retry-scope-audit-v1'; pinned_inputs = $pins
    reservation_counts = [ordered]@{ admitted = $admitted.Count; pending_proposals = $pending.Count; reserved_owner_roots = $reserved.Count }
    baseline = $snapshot.baseline; qualification = $snapshot.qualification; prior_seal = $priorSeal; attempts = $attempts; discovery = $discovery
    dependencies = @(Get-ChildItem -LiteralPath (Join-Path $Base 'dependencies') -File -Filter '*.jar' | Sort-Object Name | ForEach-Object { Record-File $_.FullName })
    compiler_executables = @('C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe','C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe' | ForEach-Object { $x = Get-Item $_; [ordered]@{ path = $_; bytes = $x.Length; sha256 = Hash-File $_ } })
    constraints = [ordered]@{ source_edits = $false; shared_tool_edits = $false; stubs = $false; downloads = $false; target_execution = $false; git_commands = $false; peer_proposal_contents_read = $false; verifier_policy_changed = $false }
}
Write-Json (Join-Path $Evidence 'scope-audit.json') $audit

$result = [ordered]@{
    schema = 'render-math-v11-retry-result-v1'; status = 'SEALED_ZERO_ADDITION_HANDOFF'; ordinary_additions = 0; adapted_additions = 0; union_additions = 0; accepted_entries = @(); whole_client_readiness = 'UNKNOWN'; whole_client_parity = $false; source_discovery_exhaustive = $false; attempts = $attempts; audit = (Rel (Join-Path $Evidence 'scope-audit.json')); inventory = 'decompiled/roundtrip-candidates/render-math-v11-retry/inventory.json'; matching_document = 'fabric-mod/docs/deobfuscation/roundtrip/RENDER-MATH-V11-RETRY.md'; prior_seal = $priorSeal
}
Write-Json (Join-Path $Base 'RESULT.json') $result

$text = @'
# Render/math v11 retry — sealed zero-addition handoff

The retry adds **0 ordinary, 0 adapted, and 0 union identities**. Neither attempted complete source unit qualifies for admission under the unchanged `resolved-class-structure-v1` policy. Whole-client readiness remains **UNKNOWN**.

| Attempt | Complete source owner (under `com/moonsworth/lunar/client/util/`) | Compilation | Strict result | Accepted |
| --- | --- | --- | --- | --- |
| 01 | `IIHCHIIHCOIICRRCIOCOIRHHHHHRHR` | javac 17.0.19, exit 0; exactly one expected class | `UNRESOLVED`: `unsupported method attribute RuntimeInvisibleTypeAnnotations` | 0 |
| 02 | `OCHHHHHRIHRHHOORORCIHOOOIOHIRC` | javac 17.0.19, exit 1; seven errors; no generated classes | Not run after compilation failure | 0 |

Attempt 01 selected 1 class: matched 0, mismatched 0, original missing 0, unresolved 1, verifier errors 0. Its empty differences list does not certify equivalence. Attempt 02 failed on obfuscated nested imports and dependent member/type resolution. Both official runner invocations exited 1. Each source was copied byte for byte from the raw tree, and each exact original owner closure contains one class with no nested siblings. Both closures have zero overlaps with admitted entries, pending v10 proposal entries, and reserved source owner roots.

The reservation snapshot SHA-256 is `546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc`: 622 admitted entries, 43 pending proposal entries, and 517 reserved owner roots. Its original JAR pin is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; its verifier pin is `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`. These pins were checked against current files when sealing. Baseline counts remain 303 ordinary + 319 adapted = 622 union; this retry admits nothing.

Dependencies are the pinned original JAR and locally copied genuine JOML 1.10.5 and Lombok 1.18.30 JARs. Source, dependency, manifest, original closure, runner and verifier hashes, explicit command argument arrays, working directory, compiler arguments, and outcomes are recorded in `decompiled/roundtrip-candidates/render-math-v11-retry/evidence/scope-audit.json`. The official compiler arguments use `-proc:none`, `-implicit:none`, `-g:none`, release 17, and an empty sourcepath. No source repair, annotation removal, stubs, class hiding, classfile rewriting, tool/policy edits, target execution, Git commands, downloads, or peer proposal content reads were used.

Discovery was heuristic and bounded. Initial utility and broader raw-source scans used JOML/math/camera terms; a final compact-class scan limited source size to 16,000 bytes and displayed the first 50 eligible rows by size. Generic search terms also produce unrelated hits. Inspected rendering variants depended on broad game hierarchies; other hits were interfaces or unsuitable decompiler output. The matrix-conversion owner `RCOROIRCCIOOIOHIOICHOHIHCRIRRO` was excluded because its class and source root are already reserved/admitted. No files or runner attempt were created for that owner. No further qualifying complete source was established in this retry. This is **not an exhaustive absence claim**, and historical untried-source coverage is not proven.

Both runner scratch directories remain under `fabric-mod/build/deobfuscation/original-roundtrip/render-math-v11-retry-*`. Reports, compiler commands/logs, verifier output, and original class bytes are also retained under this retry's `evidence/attempt-01` and `evidence/attempt-02`. The camera output class and compiled verifier classes remain in scratch and are covered by the terminal inventory.

The prior `render-math-v11` seal and `RENDER-MATH-V11.md` were left untouched. Its inventory SHA-256 remains `36344eab07dd8ca5545cb9461c19f38b6c3d13a168822a1c8102c5a0150fadc8`; all 17 inventoried files were verified. Its matching document SHA-256 remains `f1b274d53ae67fea60d5b47a9e14536c90723e82472f987e72a1f9a2189dca84`.

`decompiled/roundtrip-candidates/render-math-v11-retry/RESULT.json` is the machine-readable outcome. `inventory.json` is written last and covers every retry file, both scratch directories, and the matching retry document; it excludes itself. Neither this result nor its reproduction script should be rerun over the sealed artifact. The reservation snapshot is a selection boundary, not an admission: rebuild/recheck exclusions if its pinned ledgers or proposal manifests change before any future selection.
'@
Set-Content -LiteralPath (Join-Path $Base 'RESULT.md') -Value $text -Encoding utf8NoBOM
New-Item -ItemType Directory -Path (Split-Path -Parent $Doc) -Force | Out-Null
Set-Content -LiteralPath $Doc -Value $text -Encoding utf8NoBOM

$files = @()
foreach ($scanRoot in @($Base) + $scratchRoots) { $files += @(Get-ChildItem -LiteralPath $scanRoot -Recurse -File | ForEach-Object { $_.FullName }) }
$files += $Doc
$rows = @($files | Sort-Object -Unique | ForEach-Object { Record-File $_ })
$inventory = [ordered]@{ schema = 'render-math-v11-retry-terminal-inventory-v1'; status = 'SEALED_ZERO_ADDITION_HANDOFF'; inventoryExcludesItself = $true; fileCount = $rows.Count; totalBytes = ($rows | Measure-Object -Property bytes -Sum).Sum; files = $rows }
Write-Json (Join-Path $Base 'inventory.json') $inventory
$check = Get-Content -LiteralPath (Join-Path $Base 'inventory.json') -Raw | ConvertFrom-Json
foreach ($row in $check.files) {
    $path = Join-Path $Root ($row.path -replace '/', '\')
    if ((Get-Item $path).Length -ne $row.bytes -or (Hash-File $path) -ne $row.sha256) { throw "Terminal inventory mismatch: $path" }
}
if (([IO.File]::ReadAllBytes((Join-Path $Base 'RESULT.md')) -join ',') -ne ([IO.File]::ReadAllBytes($Doc) -join ',')) { throw 'Matching document differs' }
$inventoryRecord = Record-File (Join-Path $Base 'inventory.json')
$documentRecord = Record-File $Doc
[ordered]@{ status = $inventory.status; ordinary = 0; adapted = 0; union = 0; fileCount = $inventory.fileCount; totalBytes = $inventory.totalBytes; inventory = $inventoryRecord; document = $documentRecord } | ConvertTo-Json -Depth 10
