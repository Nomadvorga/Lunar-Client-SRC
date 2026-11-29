param(
    [Parameter(Mandatory)][string]$Manifest,
    [Parameter(Mandatory)][string]$Output,
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '../../..'),
    [string]$Java = (Get-Command java -ErrorAction Stop).Source,
    [string]$Javac = (Get-Command javac -ErrorAction Stop).Source,
    [ValidateRange(1,900)][int]$TimeoutSeconds = 120
)
# V5 is an independent, narrow coordinator. Existing adapters/oracle stay unchanged.
# Manifests contain data only. Namespace lookup bytes never become candidate output.
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$PSNativeCommandUseErrorActionPreference = $false
$pipeline = 'source-derived-adapted'
$commands = [Collections.Generic.List[object]]::new()
$stages = [Collections.Generic.List[object]]::new()
$protected = [Collections.Generic.Dictionary[string,string]]::new([StringComparer]::OrdinalIgnoreCase)
$frozen = [Collections.Generic.Dictionary[string,string]]::new([StringComparer]::OrdinalIgnoreCase)
$frozenTrees = [Collections.Generic.Dictionary[string,object]]::new([StringComparer]::OrdinalIgnoreCase)
$created = $false
function Need([bool]$OK,[string]$Message) { if (-not $OK) { throw $Message } }
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function WriteJson([string]$Path,$Value) {
    Need (-not (Test-Path -LiteralPath $Path)) "STALE_ARTIFACT: $Path"
    [IO.File]::WriteAllText($Path, ($Value | ConvertTo-Json -Depth 80) + "`n", [Text.UTF8Encoding]::new($false))
}
function JsonKeys($Element) {
    if ($Element.ValueKind -eq [Text.Json.JsonValueKind]::Object) {
        $seen = [Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
        foreach ($p in $Element.EnumerateObject()) {
            Need ($seen.Add($p.Name)) "DUPLICATE_JSON_KEY: $($p.Name)"
            JsonKeys $p.Value
        }
    } elseif ($Element.ValueKind -eq [Text.Json.JsonValueKind]::Array) {
        foreach ($v in $Element.EnumerateArray()) { JsonKeys $v }
    }
}
function ReadJson([string]$Path) {
    Need ((Get-Item -LiteralPath $Path).Length -le 32MB) 'JSON_TOO_LARGE'
    $text = [IO.File]::ReadAllText($Path)
    $doc = [Text.Json.JsonDocument]::Parse($text)
    try { JsonKeys $doc.RootElement } finally { $doc.Dispose() }
    ConvertFrom-Json -InputObject $text -AsHashtable -Depth 80
}
function Keys($Object,[string[]]$Required,[string[]]$Optional = @()) {
    Need ($Object -is [Collections.IDictionary]) 'EXPECTED_JSON_OBJECT'
    foreach ($k in $Required) { Need ($Object.Keys -ccontains $k) "MISSING_KEY: $k" }
    foreach ($k in $Object.Keys) { Need (($Required + $Optional) -ccontains $k) "UNAUTHORIZED_KEY: $k" }
}
function SafePath([string]$Path) {
    Need (-not [string]::IsNullOrWhiteSpace($Path)) 'EMPTY_PATH'
    $p = if ([IO.Path]::IsPathRooted($Path)) { [IO.Path]::GetFullPath($Path) } else { [IO.Path]::GetFullPath((Join-Path $workspace $Path)) }
    Need ($p -notmatch '[*?\x00-\x1f]' -and $p.Substring([IO.Path]::GetPathRoot($p).Length) -notmatch ':') 'UNSAFE_PATH'
    for ($q = $p; $q; $q = [IO.Path]::GetDirectoryName($q)) {
        if (Test-Path -LiteralPath $q) {
            Need (((Get-Item -LiteralPath $q -Force).Attributes -band [IO.FileAttributes]::ReparsePoint) -eq 0) "REPARSE_PATH: $q"
        }
    }
    return $p
}
function Pin($File) {
    Keys $File @('path','sha256')
    Need ($File.sha256 -cmatch '^[0-9a-f]{64}$') 'INVALID_SHA256'
    $p = SafePath $File.path
    Need (Test-Path -LiteralPath $p -PathType Leaf) "MISSING_PIN: $p"
    Need ((Hash $p) -ceq $File.sha256) "HASH_DRIFT: $p"
    if ($protected.ContainsKey($p)) { Need ($protected[$p] -ceq $File.sha256) 'CONFLICTING_PIN' }
    $protected[$p] = $File.sha256
    return $p
}
function FilePin([string]$Path) { [ordered]@{path=$Path;sha256=(Hash $Path)} }
function Pins($Dictionary) { @($Dictionary.Keys | Sort-Object | ForEach-Object { [ordered]@{path=$_;sha256=$Dictionary[$_]} }) }
function CheckProtected {
    foreach ($d in @($protected,$frozen)) {
        foreach ($p in $d.Keys) {
            $null = SafePath $p
            Need ((Test-Path -LiteralPath $p -PathType Leaf) -and (Hash $p) -ceq $d[$p]) "PRESERVED_INPUT_DRIFT: $p"
        }
    }
    foreach ($root in $frozenTrees.Keys) { SameInventory $frozenTrees[$root] (Inventory $root) }
}
function Inventory([string]$Root,[bool]$ClassesOnly = $false) {
    $rootPath = SafePath $Root
    Need (Test-Path -LiteralPath $rootPath -PathType Container) "MISSING_DIRECTORY: $rootPath"
    $rows = [Collections.Generic.List[object]]::new()
    foreach ($f in (Get-ChildItem -LiteralPath $rootPath -Recurse -Force | Sort-Object FullName)) {
        Need (($f.Attributes -band [IO.FileAttributes]::ReparsePoint) -eq 0) 'REPARSE_INVENTORY'
        if ($f.PSIsContainer) { continue }
        $entry = [IO.Path]::GetRelativePath($rootPath,$f.FullName).Replace('\','/')
        Need ($entry -notmatch '(^|/)\.\.?(/|$)|[\x00-\x1f:]') 'UNSAFE_ENTRY'
        if ($ClassesOnly) { Need ($entry.EndsWith('.class',[StringComparison]::Ordinal)) "UNEXPECTED_NONCLASS: $entry" }
        Need ($rows.Count -lt 16384 -and $f.Length -le 64MB) 'INVENTORY_BOUND'
        $rows.Add([ordered]@{entry=$entry;sha256=(Hash $f.FullName)})
    }
    if ($ClassesOnly) { Need ($rows.Count -gt 0) 'EMPTY_CLASS_INVENTORY' }
    return ,@($rows.ToArray())
}
function SameInventory($Expected,$Actual,[bool]$Hashes = $true) {
    Need (@($Expected).Count -eq @($Actual).Count) 'FULL_INVENTORY_COUNT_MISMATCH'
    $map = [Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
    foreach ($r in $Expected) {
        Keys $r @('entry','sha256')
        Need ($r.sha256 -cmatch '^[0-9a-f]{64}$' -and -not $map.ContainsKey($r.entry)) 'INVALID_INVENTORY'
        $map.Add($r.entry,$r.sha256)
    }
    foreach ($r in $Actual) {
        Need ($map.ContainsKey($r.entry)) "UNEXPECTED_CLASS_OR_FILE: $($r.entry)"
        if ($Hashes) { Need ($map[$r.entry] -ceq $r.sha256) "INVENTORY_HASH_DRIFT: $($r.entry)" }
    }
}
function FreezeDirectory([string]$Root) {
    $rows = Inventory $Root
    foreach ($r in $rows) { $frozen[(Join-Path $Root $r.entry)] = $r.sha256 }
    $frozenTrees[$Root] = $rows
}
function NamespaceAudit([string]$Root,$Before,$After,[bool]$Forward) {
    $summary = ReadJson (Join-Path $Root 'summary.json')
    Need ($summary.schema -ceq 'compiler-namespace-view-report-v1' -and $summary.targetClassesLoadedOrExecuted -eq $false -and $summary.computeFrames -eq $false -and $summary.literalStringsChanged -eq $false -and $summary.methodNamesChanged -eq $false) 'NAMESPACE_POLICY_GATE'
    $rows = @(Get-Content -LiteralPath (Join-Path $Root 'audit.jsonl') | ForEach-Object { ConvertFrom-Json -InputObject $_ -AsHashtable -Depth 80 })
    $rows = @($rows | Where-Object { -not $_.Contains('status') -or $_.status -ceq 'TRANSFORMED' })
    Need ($rows.Count -eq $Before.Count -and $rows.Count -eq $After.Count -and $summary.classEntries -eq $Before.Count) 'NAMESPACE_AUDIT_INCOMPLETE'
    $seenInput = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    $seenOutput = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($r in $rows) {
        Need ($seenInput.Add($r.inputEntry) -and $seenOutput.Add($r.outputEntry)) 'NAMESPACE_AUDIT_DUPLICATE'
        Need (@($Before | Where-Object { $_.entry -ceq $r.inputEntry -and $_.sha256 -ceq $r.inputSha256 }).Count -eq 1 -and @($After | Where-Object { $_.entry -ceq $r.outputEntry -and $_.sha256 -ceq $r.outputSha256 }).Count -eq 1) 'NAMESPACE_CLASS_HASH_GATE'
        if ($Forward) { Need ($r.forwardInverseCanonicalIdentity -eq $true -and $r.canonicalInputSha256 -ceq $r.canonicalInverseSha256) 'NAMESPACE_FORWARD_INVERSE_GATE' }
        else { Need ($r.inverseForwardCanonicalIdentity -eq $true -and $r.canonicalInputSha256 -ceq $r.canonicalForwardSha256 -and $r.flagChanges.Count -eq 0) 'NAMESPACE_INVERSE_FORWARD_GATE' }
    }
    if ($Forward) { Need ($summary.allForwardInverseCanonicalIdentity -eq $true -and $summary.allInputEntriesAudited -eq $true) 'NAMESPACE_FORWARD_POLICY_GATE' }
    else { Need ($summary.originalJarRead -eq $false -and $summary.originalClassBytesRead -eq $false -and $summary.flagsChanged -eq $false -and $summary.codeOrFramesGrafted -eq $false -and $summary.visibilityConfigApplied -eq $false) 'NAMESPACE_RESTORE_POLICY_GATE' }
    return $rows
}
function JarInventory([string]$Path) {
    $zip = [IO.Compression.ZipFile]::OpenRead($Path)
    $rows = [Collections.Generic.List[object]]::new()
    $seen = [Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
    try {
        foreach ($e in $zip.Entries) {
            Need ($e.FullName -cmatch '^[A-Za-z0-9_$/-]+\.class$' -and $e.FullName -notmatch '(^|/)\.\.?(/|$)' -and $seen.Add($e.FullName) -and $e.Length -le 64MB) 'NAMESPACE_JAR_ENTRY_COLLISION_OR_UNSUPPORTED'
            $s = $e.Open()
            try { $h = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($s)).ToLowerInvariant() } finally { $s.Dispose() }
            $rows.Add([ordered]@{entry=$e.FullName;sha256=$h})
        }
    } finally { $zip.Dispose() }
    Need ($rows.Count -gt 0 -and $rows.Count -le 4096) 'NAMESPACE_JAR_INVENTORY_BOUND'
    return ,@($rows.ToArray() | Sort-Object entry)
}
function Derivation($Stage,[string]$SpecHash) {
    $d = ReadJson (Pin $Stage.derivation)
    Keys $d @('schema','stage','spec_sha256','sources','anchors','reason')
    Need ($d.schema -ceq 'source-derived-stage-v5' -and $d.stage -ceq $Stage.name -and $d.spec_sha256 -ceq $SpecHash -and $d.reason -is [string] -and $d.reason.Length -ge 24) 'SOURCE_DERIVATION_REQUIRED'
    Need ($d.sources.Count -gt 0 -and $d.anchors.Count -gt 0) 'SOURCE_DERIVATION_EMPTY'
    $paths = @($d.sources | ForEach-Object { Pin $_ })
    foreach ($p in $paths) { Need ($sources -ccontains $p) 'DERIVATION_SOURCE_NOT_IN_COMPILATION' }
    foreach ($a in $d.anchors) {
        Keys $a @('source_sha256','text')
        Need ($a.text -is [string] -and $a.text.Length -ge 4 -and @($d.sources | Where-Object { $_.sha256 -ceq $a.source_sha256 -and [IO.File]::ReadAllText((SafePath $_.path)).Contains($a.text,[StringComparison]::Ordinal) }).Count -eq 1) 'SOURCE_DERIVATION_ANCHOR_MISSING'
    }
}
function InvokeFixed([string]$Label,[string]$Executable,[string[]]$Argv,[int[]]$Allowed = @(0)) {
    CheckProtected
    $index = $commands.Count + 1
    $stem = Join-Path $out ('command-{0:d3}-{1}' -f $index,$Label)
    $record = [ordered]@{label=$Label;executable=(FilePin $Executable);argv=@($Argv);preserved_inputs_before=@((Pins $protected)+(Pins $frozen));exit=$null;timed_out=$false}
    $info = [Diagnostics.ProcessStartInfo]::new()
    $info.FileName = $Executable; $info.WorkingDirectory = $workspace
    $info.UseShellExecute = $false; $info.RedirectStandardOutput = $true; $info.RedirectStandardError = $true
    foreach ($key in @('JAVA_TOOL_OPTIONS','JDK_JAVA_OPTIONS','_JAVA_OPTIONS','CLASSPATH','JDK_JAVAC_OPTIONS')) { $null = $info.Environment.Remove($key) }
    foreach ($a in $Argv) { $info.ArgumentList.Add($a) }
    $process = [Diagnostics.Process]::new(); $process.StartInfo = $info
    try {
        Need ($process.Start()) 'PROCESS_START_FAILED'
        $stdout = $process.StandardOutput.ReadToEndAsync(); $stderr = $process.StandardError.ReadToEndAsync()
        if (-not $process.WaitForExit($TimeoutSeconds * 1000)) {
            $record.timed_out = $true; $process.Kill($true); $process.WaitForExit()
        }
        [IO.File]::WriteAllText("$stem.stdout.log",$stdout.GetAwaiter().GetResult())
        [IO.File]::WriteAllText("$stem.stderr.log",$stderr.GetAwaiter().GetResult())
        $record.exit = $process.ExitCode
    } finally { $process.Dispose() }
    $record.stdout = FilePin "$stem.stdout.log"; $record.stderr = FilePin "$stem.stderr.log"
    CheckProtected
    $record.preserved_inputs_after = @((Pins $protected)+(Pins $frozen))
    $commands.Add($record)
    WriteJson "$stem.json" $record
    Need (-not $record.timed_out -and $Allowed -contains $record.exit) "COMMAND_FAILED: $Label exit=$($record.exit)"
    return $record.exit
}
function Gate([string]$Before,[string]$After,[string]$Label,[bool]$FrameOnly = $false) {
    $path = Join-Path $out "$Label.json"
    Need (-not (Test-Path -LiteralPath $path)) 'STALE_GATE_OUTPUT'
    $exit = InvokeFixed $Label $javaExe @('-Xmx768m','-cp',$toolClasses,'RecoveredClassVerifier','--original',$Before,'--recompiled',$After,'--output',$path) @(0,1)
    $g = ReadJson $path
    $actual = Inventory $After $true
    Need ($g.selected -eq $actual.Count -and $g.results.Count -eq $actual.Count -and $g.unresolved -eq 0 -and $g.original_missing -eq 0 -and $g.errors.Count -eq 0) 'STRICT_GATE_INCOMPLETE'
    $seen = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($r in $g.results) {
        Need ($seen.Add($r.entry) -and @($actual.entry) -ccontains $r.entry) 'STRICT_GATE_ENTRY_MISMATCH'
        Need (@('MATCH','MISMATCH') -ccontains $r.status) 'STRICT_GATE_INVALID_STATUS'
        if ($FrameOnly) {
            foreach ($difference in $r.differences) { Need ($difference.fact -cmatch '/StackMapTable$') "UNAUTHORIZED_FRAME_DIFFERENCE: $($difference.fact)" }
        } else { Need ($r.status -ceq 'MATCH' -and $r.differences.Count -eq 0) 'STRICT_GATE_MISMATCH' }
    }
    if (-not $FrameOnly) { Need ($exit -eq 0 -and $g.selected_scope_matches -eq $true -and $g.matched -eq $actual.Count -and $g.mismatched -eq 0) 'FINAL_STRICT_MISMATCH' }
    return (FilePin $path)
}
function CheckStageAudit($Audit,$Before,$After,[string]$Name) {
    Need ($Audit.classes.Count -eq $Before.Count) 'STAGE_AUDIT_INCOMPLETE'
    $inMap = @{}; $outMap = @{}; $seen = @{}
    foreach ($r in $Before) { $inMap[$r.entry] = $r.sha256 }
    foreach ($r in $After) { $outMap[$r.entry] = $r.sha256 }
    foreach ($r in $Audit.classes) {
        Need (-not $seen.ContainsKey($r.entry) -and $inMap.ContainsKey($r.entry)) 'STAGE_AUDIT_UNEXPECTED_CLASS'
        $seen[$r.entry] = $true
        if ($Name -ceq 'RestoreSyntheticMethodNames') {
            Need ($r.inputSha256 -ceq $inMap[$r.entry] -and $r.outputSha256 -ceq $outMap[$r.entry] -and $r.candidateInverseSerializationEqual -eq $true) 'NAME_STAGE_HASH_OR_INVERSE_GATE'
        } else {
            Need ($r.input_sha256 -ceq $inMap[$r.entry] -and $r.output_sha256 -ceq $outMap[$r.entry] -and $r.only_stackmap_attribute_bytes_and_lengths_changed -eq $true -and $r.idempotent -eq $true) 'FRAME_STAGE_AUTHORIZED_DIFFERENCES_GATE'
        }
    }
}
$workspace = [IO.Path]::GetFullPath((Resolve-Path -LiteralPath $WorkspaceRoot).Path)
$out = SafePath $Output
$build = SafePath 'fabric-mod/build/adapted-runner-v5-evidence'
Need ($out.StartsWith($build + [IO.Path]::DirectorySeparatorChar,[StringComparison]::OrdinalIgnoreCase)) 'OUTPUT_MUST_BE_BELOW_AGENT_BUILD'
Need (-not (Test-Path -LiteralPath $out)) 'REUSED_OR_STALE_OUTPUT'
$manifestPath = SafePath $Manifest
$m = ReadJson $manifestPath
Need ($m.schema -ceq 'adapted-roundtrip-manifest-v5' -and $m.pipeline -ceq $pipeline) 'ADAPTED_SCHEMA_REQUIRED'
Need ($m.id -cmatch '^[a-z][a-z0-9-]{0,63}$') 'INVALID_ID'
Need ($m.runner_sha256 -ceq (Hash $PSCommandPath)) 'RUNNER_HASH_DRIFT'
$protected[$manifestPath] = Hash $manifestPath
$protected[$PSCommandPath] = Hash $PSCommandPath
$report = [ordered]@{schema='adapted-roundtrip-receipt-v5';pipeline=$pipeline;id=$m.id;status='FAILED';carried_evidence=$false;ordinaryOriginalRoundtrip=$false;original_code_or_frames_used_for_output=$false;target_classes_executed=$false;runtime_equivalence_proven=$false;source_text_identity_proven=$false;commands=$commands;stages=$stages}
try {
    if ($m.mode -ceq 'carry') {
        Keys $m @('schema','pipeline','id','mode','runner_sha256','receipt','seal')
        $receiptPath = Pin $m.receipt; $sealPath = Pin $m.seal
        $receipt = ReadJson $receiptPath; $seal = ReadJson $sealPath
        Need ($receipt.schema -ceq 'adapted-roundtrip-receipt-v5' -and $receipt.pipeline -ceq $pipeline -and $receipt.status -ceq 'ADAPTED_STRUCTURAL_MATCH') 'PRIOR_FAILURE_OR_INVALID_RECEIPT'
        Need ($seal.schema -ceq 'adapted-roundtrip-seal-v5' -and $seal.pipeline -ceq $pipeline -and $seal.receipt_sha256 -ceq $m.receipt.sha256 -and $seal.status -ceq $receipt.status) 'INVALID_PRIOR_SEAL'
        $priorRoot = Split-Path -Parent $receiptPath
        Need ((SafePath $sealPath) -ceq (Join-Path $priorRoot 'seal.json') -and (Split-Path -Leaf $receiptPath) -ceq 'receipt.json') 'RECEIPT_LAYOUT_REQUIRED'
        $priorFiles = Inventory $priorRoot
        $existing = @($priorFiles | Where-Object { $_.entry -cnotin @('receipt.json','seal.json') })
        SameInventory $receipt.artifacts $existing
        FreezeDirectory $priorRoot
        foreach ($p in $receipt.protected_inputs) { $null = Pin $p }
        foreach ($inventory in $receipt.class_inventories) {
            $root = SafePath $inventory.root
            Need ($root.StartsWith($priorRoot + [IO.Path]::DirectorySeparatorChar,[StringComparison]::OrdinalIgnoreCase)) 'CARRIED_CLASS_ROOT_OUTSIDE_RECEIPT'
            SameInventory $inventory.classes (Inventory $root $true)
        }
        CheckProtected
        $null = New-Item -ItemType Directory -Path $out -ErrorAction Stop; $created = $true
        $report.carried_evidence = $true
        $report.prior_receipt = FilePin $receiptPath; $report.prior_seal = FilePin $sealPath
        $report.original_jar_sha256 = $receipt.original_jar_sha256
        $report.final_classes = $receipt.final_classes
        $report.class_inventories = @()
        $report.carried_class_inventories = $receipt.class_inventories
        $report.evidence_not_reexecuted = $true
        $report.status = 'CARRIED_ADAPTED_EVIDENCE'
    } elseif ($m.mode -ceq 'run') {
        Keys $m @('schema','pipeline','id','mode','runner_sha256','java','javac','jdk_files','tool_sources','dependencies','compile_dependencies','sources','release','input','expected_classes','stages','original_jar') @('namespace_view')
        $javaExe = Pin $m.java; $javacExe = Pin $m.javac
        Need ($javaExe -eq (SafePath $Java) -and $javacExe -eq (SafePath $Javac)) 'TOOL_EXECUTABLE_MUST_MATCH_CALLER'
        Need ((Split-Path $javaExe -Leaf) -cmatch '^java(\.exe)?$' -and (Split-Path $javacExe -Leaf) -cmatch '^javac(\.exe)?$') 'JAVA_EXECUTABLE_NAMES_REQUIRED'
        Need ((Split-Path $javaExe -Parent) -eq (Split-Path $javacExe -Parent)) 'SINGLE_PINNED_JDK_REQUIRED'
        $jdk = Split-Path (Split-Path $javaExe -Parent) -Parent
        $runtimeFiles = @('release','lib/modules','lib/jvm.cfg')
        if ($IsWindows) {
            $runtimeFiles += @(Get-ChildItem -LiteralPath (Join-Path $jdk 'bin') -Recurse -File -Filter '*.dll' | ForEach-Object { [IO.Path]::GetRelativePath($jdk,$_.FullName) })
        } else { $runtimeFiles += 'lib/server/libjvm.so' }
        $jdkPaths = @($m.jdk_files | ForEach-Object { Pin $_ })
        foreach ($file in $runtimeFiles) { Need ($jdkPaths -contains (SafePath (Join-Path $jdk $file))) "MISSING_COMPILER_RUNTIME_PIN: $file" }
        $toolNames = @('RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals','CompilationNamespaceView','RestoreCapturedFieldNames')
        Need ($m.tool_sources.Count -eq $toolNames.Count) 'EXACT_TOOL_SOURCE_SET_REQUIRED'
        $toolSources = @($m.tool_sources | ForEach-Object { Pin $_ })
        foreach ($name in $toolNames) { Need ($toolSources -contains (SafePath "fabric-mod/tools/deobfuscation/$name.java")) "FIXED_TOOL_SOURCE_REQUIRED: $name" }
        $deps = @($m.dependencies | ForEach-Object { Pin $_ })
        $depNames = @('asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar','asm-analysis-9.8.jar')
        Need ($deps.Count -eq 4) 'EXACT_ASM_DEPENDENCIES_REQUIRED'
        foreach ($name in $depNames) { Need (@($deps | Where-Object { (Split-Path $_ -Leaf) -ceq $name }).Count -eq 1) "ASM_DEPENDENCY_REQUIRED: $name" }
        $compileDeps = @($m.compile_dependencies | ForEach-Object { $p = Pin $_; Need ($p.EndsWith('.jar',[StringComparison]::Ordinal)) 'COMPILE_DEP_MUST_BE_JAR'; $p })
        $sources = @($m.sources | ForEach-Object { $p = Pin $_; Need ($p.EndsWith('.java',[StringComparison]::Ordinal)) 'SOURCE_MUST_BE_JAVA'; $p })
        Need ($sources.Count -ge 1 -and $sources.Count -le 512 -and @($sources | Sort-Object -Unique).Count -eq $sources.Count) 'INVALID_SOURCE_SET'
        Need ($m.release -is [long] -or $m.release -is [int]) 'INTEGER_RELEASE_REQUIRED'
        Need ($m.release -ge 8 -and $m.release -le 25) 'UNSUPPORTED_RELEASE'
        $original = Pin $m.original_jar
        Need ($original.EndsWith('.jar',[StringComparison]::Ordinal) -and $compileDeps -notcontains $original -and $deps -notcontains $original) 'ORIGINAL_IS_COMPARISON_ONLY'
        Need ($m.stages.Count -ge 1 -and $m.stages.Count -le 4) 'BOUNDED_STAGE_SEQUENCE_REQUIRED'
        $lastRank = 0
        foreach ($s in $m.stages) {
            Keys $s @('name','spec','derivation')
            $rank = switch -CaseSensitive ($s.name) { 'RestoreNamespace' { 1 } 'RestoreCapturedFieldNames' { 2 } 'RestoreSyntheticMethodNames' { 3 } 'PruneDeadFrameLocals' { 4 } default { 0 } }
            Need ($rank -gt $lastRank) "UNAUTHORIZED_OR_UNORDERED_STAGE: $($s.name)"
            $lastRank = $rank; $null = Pin $s.spec
            Derivation $s $s.spec.sha256
        }
        $namespace = $null
        $restoreStages = @($m.stages | Where-Object { $_.name -ceq 'RestoreNamespace' })
        if ($m.Contains('namespace_view')) {
            $namespace = $m.namespace_view
            Keys $namespace @('input_jar','config','visibility_flags')
            $lookup = Pin $namespace.input_jar; $configPath = Pin $namespace.config
            Need ($lookup.EndsWith('.jar',[StringComparison]::Ordinal)) 'NAMESPACE_INPUT_MUST_BE_JAR'
            Need ($restoreStages.Count -eq 1 -and (SafePath $restoreStages[0].spec.path) -ceq $configPath -and $restoreStages[0].spec.sha256 -ceq $namespace.config.sha256) 'PAIRED_NAMESPACE_STAGE_REQUIRED'
            $config = ReadJson $configPath
            Keys $config @('schemaVersion','originalJarSha256','aliases','visibility','classEntries')
            Need ($config.schemaVersion -eq 1 -and $config.originalJarSha256 -ceq $namespace.input_jar.sha256 -and $config.classEntries.Count -gt 0 -and $config.aliases.Count -gt 0) 'PINNED_NAMESPACE_CONFIG_REQUIRED'
            Need ($namespace.visibility_flags.Count -eq $config.visibility.Count) 'EXACT_NAMESPACE_FLAGS_REQUIRED'
            foreach ($f in $namespace.visibility_flags) {
                Keys $f @('owner','name','descriptor','before','after')
                Need ($f.before -is [long] -or $f.before -is [int]) 'INTEGER_NAMESPACE_FLAGS_REQUIRED'
                Need (($f.before -band 0x1001) -eq 0x1001 -and $f.after -eq ($f.before -bxor 0x1000) -and @($config.visibility | Where-Object { $_.owner -ceq $f.owner -and $_.name -ceq $f.name -and $_.descriptor -ceq $f.descriptor }).Count -eq 1) 'EXACT_NAMESPACE_FLAGS_REQUIRED'
            }
        } else { Need ($restoreStages.Count -eq 0) 'NAMESPACE_VIEW_REQUIRED' }
        $classNames = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
        foreach ($entry in $m.expected_classes) { Need ($entry -cmatch '^(?!/)(?!.*(?:^|/)\.\.?/)[A-Za-z0-9_$/-]+\.class$' -and $classNames.Add($entry)) 'INVALID_EXPECTED_CLASS' }
        Need ($classNames.Count -ge 1 -and $classNames.Count -le 4096) 'EXPECTED_FULL_CLASS_SET_REQUIRED'
        Keys $m.input @('kind') @('receipt')
        Need (@('compile','compiled') -ccontains $m.input.kind) 'INVALID_COMPILATION_KIND'
        $priorCompilation = $null
        if ($m.input.kind -ceq 'compiled') {
            Need ($m.input.Contains('receipt')) 'COMPILATION_RECEIPT_REQUIRED'
            $compileReceiptPath = Pin $m.input.receipt; $priorCompilation = ReadJson $compileReceiptPath
            Keys $priorCompilation @('schema','pipeline','status','compiler','sources','dependencies','release','classes_root','classes','command') @('namespace_view')
            Need ($priorCompilation.schema -ceq 'source-derived-compilation-receipt-v5' -and $priorCompilation.pipeline -ceq $pipeline -and $priorCompilation.status -ceq 'COMPILED') 'PRIOR_COMPILATION_FAILURE'
            Need ((Pin $priorCompilation.compiler) -eq $javacExe -and $priorCompilation.release -eq $m.release) 'COMPILER_RECEIPT_MISMATCH'
            $receiptSources = @($priorCompilation.sources | ForEach-Object { Pin $_ }); $receiptDeps = @($priorCompilation.dependencies | ForEach-Object { Pin $_ })
            Need (($receiptSources -join "`0") -ceq ($sources -join "`0") -and ($receiptDeps -join "`0") -ceq ($compileDeps -join "`0")) 'COMPILATION_INPUT_SET_MISMATCH'
            $compiledRoot = SafePath $priorCompilation.classes_root
            SameInventory $priorCompilation.classes (Inventory $compiledRoot $true)
            FreezeDirectory $compiledRoot
            foreach ($r in $priorCompilation.classes) { $null = Pin @{path=(Join-Path $compiledRoot $r.entry);sha256=$r.sha256} }
            Keys $priorCompilation.command @('executable','argv','exit')
            Need ((Pin $priorCompilation.command.executable) -eq $javacExe -and $priorCompilation.command.exit -eq 0) 'PRIOR_COMPILER_COMMAND_FAILED'
            $priorCP = @($compileDeps)
            if ($null -ne $namespace) { Need ($priorCompilation.Contains('namespace_view')) 'COMPILATION_NAMESPACE_RECEIPT_REQUIRED'; $priorCP += (Pin $priorCompilation.namespace_view) }
            else { Need (-not $priorCompilation.Contains('namespace_view')) 'UNEXPECTED_COMPILATION_NAMESPACE' }
            $expectedArgv = @('-proc:none','-implicit:none','-g:none','-encoding','UTF-8','--release',"$($m.release)",'-sourcepath',(Join-Path (Split-Path $compiledRoot -Parent) 'empty-sourcepath'),'-classpath',$(if ($priorCP.Count) { $priorCP -join [IO.Path]::PathSeparator } else { Join-Path (Split-Path $compiledRoot -Parent) 'empty-classpath' }),'-d',$compiledRoot) + $sources
            Need (($priorCompilation.command.argv -join "`0") -ceq ($expectedArgv -join "`0")) 'UNAUTHORIZED_COMPILER_RECEIPT_COMMAND'
        } else { Need (-not $m.input.Contains('receipt')) 'UNEXPECTED_COMPILATION_RECEIPT' }
        CheckProtected
        $null = New-Item -ItemType Directory -Path $out -ErrorAction Stop; $created = $true
        Need (@(Get-ChildItem -LiteralPath $out -Force).Count -eq 0) 'OUTPUT_NOT_EMPTY'
        $toolClasses = Join-Path $out 'tool-classes'; $null = New-Item -ItemType Directory -Path $toolClasses
        $emptySource = Join-Path $out 'empty-sourcepath'; $emptyClass = Join-Path $out 'empty-classpath'
        $null = New-Item -ItemType Directory -Path $emptySource,$emptyClass
        $depCP = $deps -join [IO.Path]::PathSeparator
        $null = InvokeFixed 'compile-fixed-tools' $javacExe (@('-proc:none','-implicit:none','-encoding','UTF-8','-sourcepath',$emptySource,'-cp',$depCP,'-d',$toolClasses) + $toolSources)
        FreezeDirectory $toolClasses
        $toolCP = $toolClasses + [IO.Path]::PathSeparator + $depCP
        $effectiveCompileDeps = @($compileDeps)
        if ($null -ne $namespace) {
            $viewRoot = Join-Path $out 'namespace-view'
            $null = InvokeFixed 'namespace-forward-view' $javaExe @('-Xmx768m','-cp',$toolCP,'CompilationNamespaceView','build-view','--config',$configPath,'--input',$lookup,'--output',$viewRoot,'--tool-source',(SafePath 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'))
            $viewJar = Join-Path $viewRoot 'view.jar'
            $viewClasses = JarInventory $viewJar
            $viewAuditRows = @(Get-Content -LiteralPath (Join-Path $viewRoot 'audit.jsonl') | ForEach-Object { ConvertFrom-Json -InputObject $_ -AsHashtable -Depth 80 } | Where-Object { $_.status -ceq 'TRANSFORMED' })
            $lookupClasses = @($viewAuditRows | ForEach-Object { [ordered]@{entry=$_.inputEntry;sha256=$_.inputSha256} })
            Need ((($lookupClasses.entry | Sort-Object) -join "`0") -ceq (($config.classEntries | Sort-Object) -join "`0")) 'NAMESPACE_VIEW_SCOPE_INCOMPLETE'
            $null = NamespaceAudit $viewRoot $lookupClasses $viewClasses $true
            $flagDeltas = @($viewAuditRows | ForEach-Object { $_.flagChanges })
            Need ($flagDeltas.Count -eq $namespace.visibility_flags.Count) 'NAMESPACE_UNAUTHORIZED_FLAG_DELTA'
            foreach ($f in $namespace.visibility_flags) {
                $member = 'method:' + $f.name + $f.descriptor
                Need (@($flagDeltas | Where-Object { $_.owner -ceq $f.owner -and $_.member -ceq $member -and $_.before -eq $f.before -and $_.after -eq $f.after -and $_.xor -eq 4096 }).Count -eq 1) 'NAMESPACE_EXACT_FLAG_GATE'
            }
            FreezeDirectory $viewRoot
            $effectiveCompileDeps += $viewJar
            if ($null -ne $priorCompilation) { Need ((Hash $viewJar) -ceq $priorCompilation.namespace_view.sha256) 'CARRIED_NAMESPACE_VIEW_MISMATCH' }
            $report.namespace_forward = [ordered]@{input_jar=(FilePin $lookup);config=(FilePin $configPath);view_jar=(FilePin $viewJar);classes=$viewClasses;audit=(FilePin (Join-Path $viewRoot 'audit.jsonl'));summary=(FilePin (Join-Path $viewRoot 'summary.json'));exact_visibility_flags=$namespace.visibility_flags;original_bytes_lookup_only=$true}
        }
        $current = Join-Path $out 'compiled'
        $null = New-Item -ItemType Directory -Path $current
        if ($null -ne $priorCompilation) {
            foreach ($r in $priorCompilation.classes) {
                $target = Join-Path $current $r.entry; $null = New-Item -ItemType Directory -Path (Split-Path $target -Parent) -Force
                [IO.File]::Copy((Join-Path $compiledRoot $r.entry),$target,$false)
            }
            SameInventory $priorCompilation.classes (Inventory $current $true)
            $report.compilation = [ordered]@{carried_evidence=$true;receipt=(FilePin $compileReceiptPath);command=$priorCompilation.command}
        } else {
            $cp = if ($effectiveCompileDeps.Count) { $effectiveCompileDeps -join [IO.Path]::PathSeparator } else { $emptyClass }
            $argv = @('-proc:none','-implicit:none','-g:none','-encoding','UTF-8','--release',"$($m.release)",'-sourcepath',$emptySource,'-classpath',$cp,'-d',$current) + $sources
            $null = InvokeFixed 'compile-sources' $javacExe $argv
            $report.compilation = [ordered]@{carried_evidence=$false;command=$commands[$commands.Count-1]}
            $cr = [ordered]@{schema='source-derived-compilation-receipt-v5';pipeline=$pipeline;status='COMPILED';compiler=(FilePin $javacExe);sources=$m.sources;dependencies=$m.compile_dependencies;release=$m.release;classes_root=$current;classes=(Inventory $current $true);command=[ordered]@{executable=(FilePin $javacExe);argv=$argv;exit=0}}
            if ($null -ne $namespace) { $cr.namespace_view = FilePin $viewJar }
            WriteJson (Join-Path $out 'compilation-receipt.json') $cr
        }
        $before = Inventory $current $true
        Need ($before.Count -eq $classNames.Count -and @($before | Where-Object { -not $classNames.Contains($_.entry) }).Count -eq 0) 'UNEXPECTED_CLASS_FULL_INVENTORY'
        FreezeDirectory $current
        $classInventories = [Collections.Generic.List[object]]::new()
        $classInventories.Add([ordered]@{root=$toolClasses;classes=(Inventory $toolClasses $true)})
        $classInventories.Add([ordered]@{root=$current;classes=$before})
        foreach ($s in $m.stages) {
            $ordinal = $stages.Count + 1; $name = $s.name; $spec = SafePath $s.spec.path
            $next = Join-Path $out "stage-$ordinal-classes"; $auditPath = Join-Path $out "stage-$ordinal-audit.json"
            Need (-not (Test-Path $next) -and -not (Test-Path $auditPath)) 'STALE_STAGE_OUTPUT'
            $gate = $null
            if ($name -ceq 'RestoreNamespace') {
                $nsRoot = Join-Path $out "stage-$ordinal-namespace"
                $null = InvokeFixed "stage-$ordinal-namespace-restore" $javaExe @('-Xmx768m','-cp',$toolCP,'CompilationNamespaceView','restore','--config',$spec,'--input',$current,'--output',$nsRoot,'--tool-source',(SafePath 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'))
                $next = Join-Path $nsRoot 'classes'; $auditPath = Join-Path $nsRoot 'summary.json'
                $after = Inventory $next $true
                $null = NamespaceAudit $nsRoot $before $after $false
                FreezeDirectory $nsRoot
                # Apply the converse mapping to CANDIDATE output only, with no original JAR.
                # restore() never consults lookup SHA/visibility/scope data.
                $inverseConfig = Join-Path $out "stage-$ordinal-forward-config.json"
                WriteJson $inverseConfig ([ordered]@{schemaVersion=1;originalJarSha256=$config.originalJarSha256;aliases=@($config.aliases | ForEach-Object { [ordered]@{original=$_.temporary;temporary=$_.original;originalClassSha256=$_.originalClassSha256} });visibility=@()})
                $frozen[$inverseConfig] = Hash $inverseConfig
                $inverseRoot = Join-Path $out "stage-$ordinal-forward-audit"
                $null = InvokeFixed "stage-$ordinal-candidate-forward" $javaExe @('-Xmx768m','-cp',$toolCP,'CompilationNamespaceView','restore','--config',$inverseConfig,'--input',$next,'--output',$inverseRoot,'--tool-source',(SafePath 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'))
                $inverse = Join-Path $inverseRoot 'classes'; $inverseInventory = Inventory $inverse $true
                $null = NamespaceAudit $inverseRoot $after $inverseInventory $false
                SameInventory $before $inverseInventory $false
                FreezeDirectory $inverseRoot
                $classInventories.Add([ordered]@{root=$inverse;classes=$inverseInventory})
                $gate = Gate $current $inverse "stage-$ordinal-namespace-inverse-strict"
            } elseif ($name -ceq 'RestoreCapturedFieldNames') {
                $null = InvokeFixed "stage-$ordinal-captured-fields" $javaExe @('-Xmx768m','-cp',$toolCP,$name,$current,$spec,$next,$auditPath)
                $audit = ReadJson $auditPath
                Need ($audit.schema -ceq 'captured-field-restoration-v1' -and $audit.mappingSha256 -ceq $s.spec.sha256 -and $audit.rules.Count -gt 0 -and $audit.originalInputRequired -eq $false -and $audit.originalReadByTransformer -eq $false -and $audit.targetClassesLoaded -eq $false -and $audit.unknownAttributesRejected -eq $true -and $audit.hierarchyRemapping -eq $false -and $audit.codeFramesFlagsOrderInstructionsPreserved -eq $true -and $audit.literalReplacement -eq $false -and $audit.computeFramesOrMaxs -eq $false) 'CAPTURED_FIELD_POLICY_GATE'
                $after = Inventory $next $true; SameInventory $before $after $false
                Need ($audit.classes.Count -eq $before.Count -and $audit.selected -eq $before.Count) 'CAPTURED_FIELD_AUDIT_INCOMPLETE'
                $seenFields = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
                foreach ($r in $audit.classes) {
                    $entry = $r.owner + '.class'; $rawGate = $r.authorizedRawGate
                    Need ($seenFields.Add($entry) -and @($before | Where-Object { $_.entry -ceq $entry -and $_.sha256 -ceq $r.candidateSha256 }).Count -eq 1 -and @($after | Where-Object { $_.entry -ceq $entry -and $_.sha256 -ceq $r.restoredSha256 }).Count -eq 1) 'CAPTURED_FIELD_HASH_GATE'
                    Need ($r.normalizedForwardIdentity -eq $true -and $r.normalizedInverseIdentity -eq $true -and $r.rawInverseNormalizedIdentity -eq $true -and $r.inverseForwardNormalizedIdentity -eq $true -and $rawGate.onlyAuthorizedFieldIdentityDifferences -eq $true -and $rawGate.allOtherPoolEntriesByteIdentical -eq $true -and $rawGate.allOtherPostPoolBytesByteIdentical -eq $true) 'CAPTURED_FIELD_RAW_INVERSE_GATE'
                }
                FreezeDirectory $next
                $inverseSpec = Join-Path $out "stage-$ordinal-inverse.tsv"; $lines = @('captured-field-names-v1')
                foreach ($r in $after) { $lines += "class`t$($r.entry.Substring(0,$r.entry.Length-6))`t$($r.sha256)" }
                foreach ($r in $audit.rules) {
                    $ownerRow = @($after | Where-Object { $_.entry -ceq ($r.owner + '.class') })
                    Need ($ownerRow.Count -eq 1) 'CAPTURED_FIELD_RULE_OWNER_MISSING'
                    $lines += "field`t$($r.owner)`t$($r.newName)`t$($r.oldName)`t$($r.descriptor)`t$($r.exactFlags)`t$($ownerRow[0].sha256)"
                }
                [IO.File]::WriteAllText($inverseSpec,($lines -join "`n") + "`n"); $frozen[$inverseSpec] = Hash $inverseSpec
                $inverse = Join-Path $out "stage-$ordinal-inverse-classes"
                $null = InvokeFixed "stage-$ordinal-field-inverse" $javaExe @('-Xmx768m','-cp',$toolCP,$name,$next,$inverseSpec,$inverse,(Join-Path $out "stage-$ordinal-inverse-audit.json"))
                $inverseInventory = Inventory $inverse $true; SameInventory $before $inverseInventory $false
                FreezeDirectory $inverse
                $classInventories.Add([ordered]@{root=$inverse;classes=$inverseInventory})
                $gate = Gate $current $inverse "stage-$ordinal-field-inverse-strict"
            } elseif ($name -ceq 'RestoreSyntheticMethodNames') {
                $null = InvokeFixed "stage-$ordinal-names" $javaExe @('-Xmx768m','-cp',$toolCP,$name,$current,$spec,$next,$auditPath)
                $audit = ReadJson $auditPath
                Need ($audit.schema -ceq 'synthetic-method-name-restoration-v1' -and $audit.mappingSha256 -ceq $s.spec.sha256 -and $audit.mappingCount -gt 0 -and $audit.originalReadByTransformer -eq $false -and $audit.targetClassesLoaded -eq $false -and $audit.codeFrameFlagsGrafted -eq $false -and $audit.computeFramesOrMaxs -eq $false -and $audit.allEmittedClassesRetained -eq $true) 'NAME_STAGE_POLICY_GATE'
            } else {
                $null = InvokeFixed "stage-$ordinal-frames" $javaExe @('-Xmx768m','-cp',$toolCP,$name,'--input',$current,'--expect-input',$spec,'--source',(SafePath 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'),'--encoding','compact','--output',$next,'--report',$auditPath)
                $audit = ReadJson $auditPath
                Need ($audit.schema -ceq 'candidate-frame-liveness-v1' -and $audit.status -ceq 'PRUNED_PENDING_EXTERNAL_STRICT_GATE' -and $audit.protected_inputs_unchanged -eq $true -and $audit.original_code_or_frames_consulted -eq $false -and $audit.target_class_loading_or_execution -eq $false -and $audit.compute_frames_or_maxs -eq $false) 'FRAME_STAGE_POLICY_GATE'
            }
            $after = Inventory $next $true
            if ($name -cnotin @('RestoreNamespace','RestoreCapturedFieldNames')) { SameInventory $before $after $false; CheckStageAudit $audit $before $after $name; FreezeDirectory $next }
            if ($name -ceq 'RestoreSyntheticMethodNames') {
                $inverseSpec = Join-Path $out "stage-$ordinal-inverse.tsv"
                $lines = @('synthetic-method-names-v1')
                foreach ($r in $after) { $lines += "class`t$($r.entry.Substring(0,$r.entry.Length-6))`t$($r.sha256)" }
                foreach ($r in $audit.rules) { $lines += ('method' + "`t" + $r.owner + "`t" + $r.newName + "`t" + $r.oldName + "`t" + $r.descriptor + "`t" + ('{0:x4}' -f [int]$r.access)) }
                [IO.File]::WriteAllText($inverseSpec,($lines -join "`n") + "`n")
                $frozen[$inverseSpec] = Hash $inverseSpec
                $inverse = Join-Path $out "stage-$ordinal-inverse-classes"
                $null = InvokeFixed "stage-$ordinal-name-inverse" $javaExe @('-Xmx768m','-cp',$toolCP,$name,$next,$inverseSpec,$inverse,(Join-Path $out "stage-$ordinal-inverse-audit.json"))
                $inverseInventory = Inventory $inverse $true
                SameInventory $before $inverseInventory $false
                FreezeDirectory $inverse
                $classInventories.Add([ordered]@{root=$inverse;classes=$inverseInventory})
                $gate = Gate $current $inverse "stage-$ordinal-inverse-strict"
            } elseif ($name -ceq 'PruneDeadFrameLocals') { $gate = Gate $current $next "stage-$ordinal-frame-preservation" $true }
            $stages.Add([ordered]@{name=$name;spec=(FilePin $spec);derivation=(FilePin (SafePath $s.derivation.path));input_root=$current;input_classes=$before;output_root=$next;output_classes=$after;audit=(FilePin $auditPath);authorized_differences_gate=$gate;carried_evidence=$false})
            $classInventories.Add([ordered]@{root=$next;classes=$after})
            $current = $next; $before = $after
        }
        # The original is supplied only to this unchanged, final comparison command.
        $report.final_gate = Gate $original $current 'final-unchanged-RecoveredClassVerifier'
        CheckProtected
        $report.final_classes = [ordered]@{root=$current;classes=$before}
        $report.class_inventories = @($classInventories.ToArray())
        $report.original_jar_sha256 = $m.original_jar.sha256
        $report.status = 'ADAPTED_STRUCTURAL_MATCH'
    } else { throw 'UNAUTHORIZED_MODE' }
    CheckProtected
    $report.protected_inputs = Pins $protected
    $report.artifacts = Inventory $out
    $report.generated_classes = @($report.artifacts | Where-Object { $_.entry.EndsWith('.class',[StringComparison]::Ordinal) })
    WriteJson (Join-Path $out 'receipt.json') $report
    WriteJson (Join-Path $out 'seal.json') ([ordered]@{schema='adapted-roundtrip-seal-v5';pipeline=$pipeline;receipt_sha256=(Hash (Join-Path $out 'receipt.json'));status=$report.status;self_excluded=$true})
    Write-Output "$($report.status): $out"
    exit 0
} catch {
    $message = $_.Exception.Message
    if ($created) {
        $report.status = 'FAILED'; $report.error = $message
        $report.protected_inputs = Pins $protected
        $report.artifacts = Inventory $out
        $report.generated_classes = @($report.artifacts | Where-Object { $_.entry.EndsWith('.class',[StringComparison]::Ordinal) })
        if (-not (Test-Path -LiteralPath (Join-Path $out 'receipt.json'))) { WriteJson (Join-Path $out 'receipt.json') $report }
    }
    [Console]::Error.WriteLine($message)
    exit 1
}
