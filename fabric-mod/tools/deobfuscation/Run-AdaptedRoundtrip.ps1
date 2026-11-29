param(
    [Parameter(Mandatory)][string]$Manifest,
    [Parameter(Mandatory)][string]$Output,
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '../../..'),
    [string]$Java = (Get-Command java -ErrorAction Stop).Source,
    [string]$Javac = (Get-Command javac -ErrorAction Stop).Source,
    [ValidateRange(1,900)][int]$TimeoutSeconds = 120
)
# This coordinator accepts data, never command lines or script paths, from JSON.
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
$build = SafePath 'fabric-mod/build/deobfuscation/roundtrip-agent-adapted-roundtrip-v4'
Need ($out.StartsWith($build + [IO.Path]::DirectorySeparatorChar,[StringComparison]::OrdinalIgnoreCase)) 'OUTPUT_MUST_BE_BELOW_AGENT_BUILD'
Need (-not (Test-Path -LiteralPath $out)) 'REUSED_OR_STALE_OUTPUT'
$manifestPath = SafePath $Manifest
$m = ReadJson $manifestPath
Need ($m.schema -ceq 'adapted-roundtrip-manifest-v4' -and $m.pipeline -ceq $pipeline) 'ADAPTED_SCHEMA_REQUIRED'
Need ($m.id -cmatch '^[a-z][a-z0-9-]{0,63}$') 'INVALID_ID'
Need ($m.runner_sha256 -ceq (Hash $PSCommandPath)) 'RUNNER_HASH_DRIFT'
$protected[$manifestPath] = Hash $manifestPath
$protected[$PSCommandPath] = Hash $PSCommandPath
$report = [ordered]@{schema='adapted-roundtrip-receipt-v4';pipeline=$pipeline;id=$m.id;status='FAILED';carried_evidence=$false;ordinaryOriginalRoundtrip=$false;original_code_or_frames_used_for_output=$false;target_classes_executed=$false;runtime_equivalence_proven=$false;source_text_identity_proven=$false;commands=$commands;stages=$stages}
try {
    if ($m.mode -ceq 'carry') {
        Keys $m @('schema','pipeline','id','mode','runner_sha256','receipt','seal')
        $receiptPath = Pin $m.receipt; $sealPath = Pin $m.seal
        $receipt = ReadJson $receiptPath; $seal = ReadJson $sealPath
        Need ($receipt.schema -ceq 'adapted-roundtrip-receipt-v4' -and $receipt.pipeline -ceq $pipeline -and $receipt.status -ceq 'ADAPTED_STRUCTURAL_MATCH') 'PRIOR_FAILURE_OR_INVALID_RECEIPT'
        Need ($seal.schema -ceq 'adapted-roundtrip-seal-v4' -and $seal.pipeline -ceq $pipeline -and $seal.receipt_sha256 -ceq $m.receipt.sha256 -and $seal.status -ceq $receipt.status) 'INVALID_PRIOR_SEAL'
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
        Keys $m @('schema','pipeline','id','mode','runner_sha256','java','javac','jdk_files','tool_sources','dependencies','compile_dependencies','sources','release','input','expected_classes','stages','original_jar')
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
        $toolNames = @('RecoveredClassVerifier','RestoreSyntheticMethodNames','PruneDeadFrameLocals')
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
        Need ($m.stages.Count -ge 1 -and $m.stages.Count -le 2) 'BOUNDED_STAGE_SEQUENCE_REQUIRED'
        $lastRank = 0
        foreach ($s in $m.stages) {
            Keys $s @('name','spec')
            # Namespace build-view reads an original JAR. It is deliberately unsupported here.
            $rank = switch -CaseSensitive ($s.name) { 'RestoreSyntheticMethodNames' { 2 } 'PruneDeadFrameLocals' { 3 } default { 0 } }
            Need ($rank -gt $lastRank) "UNAUTHORIZED_OR_UNORDERED_STAGE: $($s.name)"
            $lastRank = $rank; $null = Pin $s.spec
        }
        $classNames = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
        foreach ($entry in $m.expected_classes) { Need ($entry -cmatch '^(?!/)(?!.*(?:^|/)\.\.?/)[A-Za-z0-9_$/-]+\.class$' -and $classNames.Add($entry)) 'INVALID_EXPECTED_CLASS' }
        Need ($classNames.Count -ge 1 -and $classNames.Count -le 4096) 'EXPECTED_FULL_CLASS_SET_REQUIRED'
        Keys $m.input @('kind') @('receipt')
        Need (@('compile','compiled') -ccontains $m.input.kind) 'INVALID_COMPILATION_KIND'
        $priorCompilation = $null
        if ($m.input.kind -ceq 'compiled') {
            Need ($m.input.Contains('receipt')) 'COMPILATION_RECEIPT_REQUIRED'
            $compileReceiptPath = Pin $m.input.receipt; $priorCompilation = ReadJson $compileReceiptPath
            Keys $priorCompilation @('schema','pipeline','status','compiler','sources','dependencies','release','classes_root','classes','command')
            Need ($priorCompilation.schema -ceq 'source-derived-compilation-receipt-v4' -and $priorCompilation.pipeline -ceq $pipeline -and $priorCompilation.status -ceq 'COMPILED') 'PRIOR_COMPILATION_FAILURE'
            Need ((Pin $priorCompilation.compiler) -eq $javacExe -and $priorCompilation.release -eq $m.release) 'COMPILER_RECEIPT_MISMATCH'
            $receiptSources = @($priorCompilation.sources | ForEach-Object { Pin $_ }); $receiptDeps = @($priorCompilation.dependencies | ForEach-Object { Pin $_ })
            Need (($receiptSources -join "`0") -ceq ($sources -join "`0") -and ($receiptDeps -join "`0") -ceq ($compileDeps -join "`0")) 'COMPILATION_INPUT_SET_MISMATCH'
            $compiledRoot = SafePath $priorCompilation.classes_root
            SameInventory $priorCompilation.classes (Inventory $compiledRoot $true)
            FreezeDirectory $compiledRoot
            foreach ($r in $priorCompilation.classes) { $null = Pin @{path=(Join-Path $compiledRoot $r.entry);sha256=$r.sha256} }
            Keys $priorCompilation.command @('executable','argv','exit')
            Need ((Pin $priorCompilation.command.executable) -eq $javacExe -and $priorCompilation.command.exit -eq 0) 'PRIOR_COMPILER_COMMAND_FAILED'
            $expectedArgv = @('-proc:none','-implicit:none','-g:none','-encoding','UTF-8','--release',"$($m.release)",'-sourcepath',(Join-Path (Split-Path $compiledRoot -Parent) 'empty-sourcepath'),'-classpath',$(if ($compileDeps.Count) { $compileDeps -join [IO.Path]::PathSeparator } else { Join-Path (Split-Path $compiledRoot -Parent) 'empty-classpath' }),'-d',$compiledRoot) + $sources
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
            $cp = if ($compileDeps.Count) { $compileDeps -join [IO.Path]::PathSeparator } else { $emptyClass }
            $argv = @('-proc:none','-implicit:none','-g:none','-encoding','UTF-8','--release',"$($m.release)",'-sourcepath',$emptySource,'-classpath',$cp,'-d',$current) + $sources
            $null = InvokeFixed 'compile-sources' $javacExe $argv
            $report.compilation = [ordered]@{carried_evidence=$false;command=$commands[$commands.Count-1]}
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
            if ($name -ceq 'RestoreSyntheticMethodNames') {
                $null = InvokeFixed "stage-$ordinal-names" $javaExe @('-Xmx768m','-cp',$toolCP,$name,$current,$spec,$next,$auditPath)
                $audit = ReadJson $auditPath
                Need ($audit.schema -ceq 'synthetic-method-name-restoration-v1' -and $audit.mappingSha256 -ceq $s.spec.sha256 -and $audit.mappingCount -gt 0 -and $audit.originalReadByTransformer -eq $false -and $audit.targetClassesLoaded -eq $false -and $audit.codeFrameFlagsGrafted -eq $false -and $audit.computeFramesOrMaxs -eq $false -and $audit.allEmittedClassesRetained -eq $true) 'NAME_STAGE_POLICY_GATE'
            } else {
                $null = InvokeFixed "stage-$ordinal-frames" $javaExe @('-Xmx768m','-cp',$toolCP,$name,'--input',$current,'--expect-input',$spec,'--source',(SafePath 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'),'--encoding','compact','--output',$next,'--report',$auditPath)
                $audit = ReadJson $auditPath
                Need ($audit.schema -ceq 'candidate-frame-liveness-v1' -and $audit.status -ceq 'PRUNED_PENDING_EXTERNAL_STRICT_GATE' -and $audit.protected_inputs_unchanged -eq $true -and $audit.original_code_or_frames_consulted -eq $false -and $audit.target_class_loading_or_execution -eq $false -and $audit.compute_frames_or_maxs -eq $false) 'FRAME_STAGE_POLICY_GATE'
            }
            $after = Inventory $next $true
            SameInventory $before $after $false
            CheckStageAudit $audit $before $after $name
            FreezeDirectory $next
            $gate = $null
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
            } else { $gate = Gate $current $next "stage-$ordinal-frame-preservation" $true }
            $stages.Add([ordered]@{name=$name;spec=(FilePin $spec);input_root=$current;input_classes=$before;output_root=$next;output_classes=$after;audit=(FilePin $auditPath);authorized_differences_gate=$gate;carried_evidence=$false})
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
    WriteJson (Join-Path $out 'seal.json') ([ordered]@{schema='adapted-roundtrip-seal-v4';pipeline=$pipeline;receipt_sha256=(Hash (Join-Path $out 'receipt.json'));status=$report.status;self_excluded=$true})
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
