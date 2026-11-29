#requires -Version 7.0
<#
Narrow, read-only adapter for existing original-roundtrip-result-v1 and
resolved-class-structure-v1 evidence. SourceRecovery.java was reviewed first:
its parser/whole-tree/replace-owned-output contract is deliberately not invoked.
This tool does not compile, parse Java with javac, run an oracle or load a client.
#>
[CmdletBinding()]
param(
    [string]$RepoRoot = (Join-Path $PSScriptRoot '../../..'),
    [string]$Selection = 'decompiled/roundtrip-candidates/verified-source-bundle-v4/selection.json',
    [string]$Output,
    [switch]$LibraryOnly
)
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

function Vsb-Require([bool]$Condition, [string]$Message) {
    if (-not $Condition) { throw "VerifiedSourceBundle: $Message" }
}
function Vsb-Hash([string]$Path) {
    (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()
}
function Vsb-SafeRelative([string]$Path) {
    Vsb-Require (-not [string]::IsNullOrWhiteSpace($Path)) 'empty path'
    Vsb-Require (-not [IO.Path]::IsPathRooted($Path) -and $Path -notmatch '[\\:\x00-\x1f<>"|?*]') "unsafe relative path: $Path"
    foreach ($part in $Path.Split('/')) {
        Vsb-Require ($part -notin @('', '.', '..') -and $part -notmatch '[. ]$' -and $part -notmatch '^(?i:CON|PRN|AUX|NUL|COM[0-9]|LPT[0-9])(?:\.|$)') "unsafe path segment: $Path"
    }
}
function Vsb-NoLinks([string]$Path) {
    $p = [IO.Path]::GetFullPath($Path)
    while ($p) {
        if (Test-Path -LiteralPath $p) {
            $item = Get-Item -Force -LiteralPath $p
            Vsb-Require (($item.Attributes -band [IO.FileAttributes]::ReparsePoint) -eq 0) "symlink/reparse point: $p"
        }
        $p = [IO.Path]::GetDirectoryName($p)
    }
}
function Vsb-Path([string]$Root, [string]$Relative, [switch]$MustExist) {
    Vsb-SafeRelative $Relative
    $rootFull = [IO.Path]::GetFullPath($Root).TrimEnd([char[]]'\/')
    $full = [IO.Path]::GetFullPath((Join-Path $rootFull $Relative))
    Vsb-Require ($full.StartsWith($rootFull + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase)) "escape: $Relative"
    Vsb-NoLinks $full
    if ($MustExist) { Vsb-Require ([IO.File]::Exists($full)) "missing file: $Relative" }
    return $full
}
function Vsb-CheckRef([string]$Root, $Ref) {
    Vsb-Require ($null -ne $Ref -and $Ref.sha256 -cmatch '^[a-f0-9]{64}$') 'missing/invalid SHA-256 reference'
    $p = Vsb-Path $Root $Ref.path -MustExist
    Vsb-Require ((Vsb-Hash $p) -ceq $Ref.sha256) "changed hash: $($Ref.path)"
    return $p
}
function Vsb-CheckJsonKeys($Element) {
    if ($Element.ValueKind -eq [Text.Json.JsonValueKind]::Object) {
        $seen = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
        foreach ($p in $Element.EnumerateObject()) {
            Vsb-Require ($seen.Add($p.Name)) "duplicate JSON key: $($p.Name)"
            Vsb-CheckJsonKeys $p.Value
        }
    } elseif ($Element.ValueKind -eq [Text.Json.JsonValueKind]::Array) {
        foreach ($p in $Element.EnumerateArray()) { Vsb-CheckJsonKeys $p }
    }
}
function Vsb-Json([string]$Path) {
    $text = [IO.File]::ReadAllText($Path)
    $doc = [Text.Json.JsonDocument]::Parse($text)
    try { Vsb-CheckJsonKeys $doc.RootElement } finally { $doc.Dispose() }
    return ConvertFrom-Json -InputObject $text -AsHashtable -Depth 100
}
function Vsb-NewJson([string]$Path, $Value) {
    Vsb-Require (-not (Test-Path -LiteralPath $Path)) "refuse overwrite: $Path"
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($Path))
    $bytes = [Text.UTF8Encoding]::new($false).GetBytes(($Value | ConvertTo-Json -Depth 100) + "`n")
    $stream = [IO.File]::Open($Path, [IO.FileMode]::CreateNew)
    try { $stream.Write($bytes, 0, $bytes.Length) } finally { $stream.Dispose() }
}
function Vsb-NewText([string]$Path, [string]$Text) {
    Vsb-Require (-not (Test-Path -LiteralPath $Path)) "refuse overwrite: $Path"
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($Path))
    $stream = [IO.File]::Open($Path, [IO.FileMode]::CreateNew)
    $bytes = [Text.UTF8Encoding]::new($false).GetBytes($Text)
    try { $stream.Write($bytes, 0, $bytes.Length) } finally { $stream.Dispose() }
}
function Vsb-JsonPointer($Value, [string]$Pointer) {
    Vsb-Require ($Pointer.StartsWith('/')) 'proof pointer must start with /'
    foreach ($part in $Pointer.Substring(1).Split('/')) {
        $key = $part.Replace('~1','/').Replace('~0','~')
        if ($Value -is [Collections.IDictionary]) {
            Vsb-Require ($Value.Contains($key)) "missing proof pointer component: $key"
            $Value = $Value[$key]
        } elseif ($Value -is [array]) {
            Vsb-Require ($key -cmatch '^(0|[1-9][0-9]*)$' -and [int]$key -lt $Value.Count) 'bad proof array index'
            $Value = $Value[[int]$key]
        } else { throw 'proof pointer traverses a scalar' }
    }
    return $Value
}

# Classfile metadata only; no instructions, frames, JVM, original class or parser.
function Vsb-ClassSource([string]$Path) {
    $b = [IO.File]::ReadAllBytes($Path)
    $s = @{ bytes = $b; at = 0 }
    function Read-VsbU1($s) { Vsb-Require ($s.at -lt $s.bytes.Length) 'truncated class'; $v = $s.bytes[$s.at]; $s.at++; return [int]$v }
    function Read-VsbU2($s) { ((Read-VsbU1 $s) -shl 8) -bor (Read-VsbU1 $s) }
    function Read-VsbU4($s) { [long]((Read-VsbU2 $s) * 65536L + (Read-VsbU2 $s)) }
    function Skip-Vsb($s, [long]$n) { Vsb-Require ($n -ge 0 -and ($s.at + $n) -le $s.bytes.Length) 'truncated class attribute'; $s.at += $n }
    Vsb-Require ((Read-VsbU4 $s) -eq 3405691582L) 'not a classfile'
    Skip-Vsb $s 4
    $count = Read-VsbU2 $s
    $cp = [object[]]::new($count)
    for ($i = 1; $i -lt $count; $i++) {
        $tag = Read-VsbU1 $s
        switch ($tag) {
            1 { $n = Read-VsbU2 $s; Vsb-Require (($s.at + $n) -le $b.Length) 'bad UTF8 constant'; $cp[$i] = [Text.Encoding]::UTF8.GetString($b, $s.at, $n); Skip-Vsb $s $n }
            7 { $cp[$i] = @{ name = (Read-VsbU2 $s) } }
            { $_ -in 3,4,9,10,11,12,17,18 } { Skip-Vsb $s 4 }
            { $_ -in 5,6 } { Skip-Vsb $s 8; $i++ }
            { $_ -in 8,16,19,20 } { Skip-Vsb $s 2 }
            15 { Skip-Vsb $s 3 }
            default { throw "unknown constant tag $tag" }
        }
    }
    Skip-Vsb $s 2
    $thisClass = Read-VsbU2 $s
    $name = $cp[$cp[$thisClass].name]
    Vsb-Require ($name -is [string] -and $name -cmatch '^[A-Za-z0-9_$/]+$') 'unsupported internal class name'
    Skip-Vsb $s 2
    $interfaces = Read-VsbU2 $s
    Skip-Vsb $s ($interfaces * 2)
    for ($kind = 0; $kind -lt 2; $kind++) {
        $members = Read-VsbU2 $s
        for ($j = 0; $j -lt $members; $j++) {
            Skip-Vsb $s 6
            $attrs = Read-VsbU2 $s
            for ($a = 0; $a -lt $attrs; $a++) { Skip-Vsb $s 2; $n = Read-VsbU4 $s; Skip-Vsb $s $n }
        }
    }
    $source = $null
    $attrs = Read-VsbU2 $s
    for ($a = 0; $a -lt $attrs; $a++) {
        $attr = $cp[(Read-VsbU2 $s)]
        $n = Read-VsbU4 $s
        if ($attr -ceq 'SourceFile') {
            Vsb-Require ($n -eq 2 -and $null -eq $source) 'invalid/repeated SourceFile'
            $source = $cp[(Read-VsbU2 $s)]
        } else { Skip-Vsb $s $n }
    }
    Vsb-Require ($s.at -eq $b.Length) 'trailing classfile bytes'
    if ($null -ne $source) { Vsb-Require ($source -is [string] -and $source -cmatch '^[A-Za-z0-9_$]+\.java$') 'unsupported SourceFile' }
    return @{ internalName = $name; sourceFile = $source }
}

# Lexical ownership only. Unlike a filename/package guess, the owner must be an
# actual top-level declaration in exact hash-pinned compiler input bytes.
# Anonymous and member classes share that one owner; no javac is invoked.
function Vsb-JavaOwners([string]$Path) {
    $text = [IO.File]::ReadAllText($Path)
    $pattern = '(?s)"""(?:\\.|(?!""").)*"""|"(?:\\.|[^"\\])*"|''(?:\\.|[^''\\])*''|/\*.*?\*/|//[^\r\n]*'
    $code = [regex]::Replace($text, $pattern, ' ')
    Vsb-Require ($code -notmatch '\\u[0-9a-fA-F]') 'Unicode-escaped Java structure requires an explicit different binding adapter'
    $packages = [regex]::Matches($code, '(?m)^\s*package\s+([A-Za-z0-9_$.]+)\s*;')
    Vsb-Require ($packages.Count -eq 1) 'exactly one explicit package declaration is required'
    $package = $packages[0].Groups[1].Value.Replace('.', '/')
    $tokens = [regex]::Matches($code, '[A-Za-z_$][A-Za-z0-9_$]*|[{}.;@]')
    $depth = 0
    $owners = [Collections.Generic.List[string]]::new()
    for ($i = 0; $i -lt $tokens.Count; $i++) {
        $token = $tokens[$i].Value
        if ($token -eq '{') { $depth++ }
        elseif ($token -eq '}') { $depth--; Vsb-Require ($depth -ge 0) 'unbalanced Java structure' }
        elseif ($depth -eq 0 -and $token -cin @('class','interface','enum','record')) {
            Vsb-Require (($i + 1) -lt $tokens.Count -and $tokens[$i + 1].Value -cmatch '^[A-Za-z_$][A-Za-z0-9_$]*$') 'unrecognized top-level declaration'
            $owners.Add($package + '/' + $tokens[$i + 1].Value)
        }
    }
    Vsb-Require ($depth -eq 0 -and $owners.Count -gt 0) 'unbalanced/empty Java declaration set'
    return ,@($owners)
}

function Vsb-Materialize([string]$Root, [string]$ManifestPath, [string]$Destination) {
    $rootFull = [IO.Path]::GetFullPath($Root)
    Vsb-NoLinks $rootFull
    $manifestFile = Vsb-Path $rootFull $ManifestPath -MustExist
    $m = Vsb-Json $manifestFile
    Vsb-Require ($m.schema -ceq 'verified-source-selection-v4') 'unsupported selection schema'
    Vsb-SafeRelative $Destination
    Vsb-Require ($Destination.StartsWith('fabric-mod/build/', [StringComparison]::Ordinal)) 'outputs must be below fabric-mod/build'
    $out = Vsb-Path $rootFull $Destination
    Vsb-Require (-not (Test-Path -LiteralPath $out)) 'destination already exists (including empty directories)'
    Vsb-Require ($m.classes.Count -gt 0) 'empty selected class scope'
    Vsb-Require ($m.scope.wholeClientBuild -eq $false -and $m.scope.restIncomplete -eq $true) 'incomplete scope must be explicit'
    [void](Vsb-CheckRef $rootFull $m.originalJar)
    $tracked = @{}
    $tracked[$ManifestPath] = Vsb-Hash $manifestFile
    $tracked[$m.originalJar.path] = $m.originalJar.sha256
    $reports = @{}
    $sources = @{}
    $classNames = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($row in $m.classes) {
        Vsb-SafeRelative $row.entry
        Vsb-Require ($row.entry.EndsWith('.class') -and $classNames.Add($row.entry)) "duplicate/invalid class entry: $($row.entry)"
        Vsb-Require ($row.pipeline -cin @('ordinary', 'adapted')) 'pipeline must be ordinary/adapted'
        [void](Vsb-CheckRef $rootFull $row.source)
        Vsb-Require ($row.source.path.EndsWith('.java')) 'source must be Java'
        $tracked[$row.source.path] = $row.source.sha256
        $choices = @($row.sourceChoices)
        Vsb-Require ($choices.Count -gt 0) 'source choices must be explicit'
        $distinct = @($choices | ForEach-Object { $_.sha256 } | Sort-Object -Unique)
        if ($distinct.Count -gt 1) {
            Vsb-Require ($row.Contains('explicitSourceSha256') -and $row.explicitSourceSha256 -ceq $row.source.sha256) 'source-choice conflict: explicit SHA choice required'
        }
        Vsb-Require (@($choices | Where-Object { $_.path -ceq $row.source.path -and $_.sha256 -ceq $row.source.sha256 }).Count -eq 1) 'selected source absent/duplicated in choices'
        foreach ($ref in @($row.verificationReport) + @($row.provenance)) {
            $p = Vsb-CheckRef $rootFull $ref
            $tracked[$ref.path] = $ref.sha256
            if (-not $reports.ContainsKey($ref.path) -and $ref.path.EndsWith('.json')) { $reports[$ref.path] = Vsb-Json $p }
        }
        $proof = $reports[$row.verificationReport.path]
        Vsb-Require ($proof.policy -ceq 'resolved-class-structure-v1' -and $proof.original_jar_sha256 -ceq $m.originalJar.sha256) 'wrong verification policy/original identity'
        $matches = @($proof.results | Where-Object { $_.entry -ceq $row.entry })
        Vsb-Require ($matches.Count -eq 1 -and $matches[0].status -ceq 'MATCH' -and $matches[0].differences.Count -eq 0) "not a proven MATCH: $($row.entry)"
        Vsb-Require ($matches[0].recompiled_sha256 -ceq $row.verifiedClass.sha256) 'strict proof/output hash mismatch'
        [void](Vsb-CheckRef $rootFull $row.verifiedClass)
        $tracked[$row.verifiedClass.path] = $row.verifiedClass.sha256
        [void](Vsb-CheckRef $rootFull $row.binding.candidateClass)
        $tracked[$row.binding.candidateClass.path] = $row.binding.candidateClass.sha256
        $meta = Vsb-ClassSource (Vsb-Path $rootFull $row.binding.candidateClass.path -MustExist)
        Vsb-Require ($meta.internalName -ceq $row.binding.internalName -and $meta.sourceFile -ceq $row.binding.sourceFile) 'candidate SourceFile binding changed'
        Vsb-Require (($meta.internalName + '.class') -ceq $row.entry) 'candidate namespace requires a separate explicit binding adapter'
        $owners = Vsb-JavaOwners (Vsb-Path $rootFull $row.source.path -MustExist)
        Vsb-Require ($row.binding.kind -ceq 'recorded-input-declared-owner' -and $row.binding.declaredOwner -cin $owners) 'source owner is not explicitly declared'
        Vsb-Require ($meta.internalName -ceq $row.binding.declaredOwner -or $meta.internalName.StartsWith($row.binding.declaredOwner + '$', [StringComparison]::Ordinal)) 'class is outside declared source owner'
        if ($null -ne $meta.sourceFile) { Vsb-Require ([IO.Path]::GetFileName($row.source.path) -ceq $meta.sourceFile) 'SourceFile/source filename mismatch' }
        $compile = $reports[$row.compileEvidence.path]
        Vsb-Require ($null -ne $compile) 'compile evidence not in provenance'
        Vsb-Require (@($compile.inputs | Where-Object { $_.path -ceq $row.source.path -and $_.sha256 -ceq $row.source.sha256 }).Count -eq 1) 'source not an exact recorded compiler input'
        if ($row.pipeline -ceq 'ordinary') {
            Vsb-Require ($compile.schema -ceq 'original-roundtrip-result-v1' -and $compile.compile_exit -eq 0 -and $compile.classfile_rewriting -eq $false -and $row.transforms.Count -eq 0) 'ordinary pipeline disclosure invalid'
            Vsb-Require ($row.verifiedClass.sha256 -ceq $row.binding.candidateClass.sha256 -and $row.sourceRepresentation -ceq 'recorded-compilation-input') 'ordinary source/output identity invalid'
        } else {
            Vsb-Require ($row.transforms.Count -gt 0 -and $row.disclosure.plainJavacMatch -eq $false -and $row.disclosure.sourceTextIdentity -eq $false) 'adapted disclosure required'
            Vsb-Require ($row.sourceRepresentation -cin @('recorded-compilation-input', 'raw-compiler-namespace')) 'adapted raw/final namespace disclosure required'
            $previous = $row.binding.candidateClass.sha256
            foreach ($t in $row.transforms) {
                Vsb-Require (-not [string]::IsNullOrWhiteSpace($t.name) -and $t.tools.Count -gt 0 -and $t.evidence.Count -gt 0) 'adapted transform lacks tools/evidence'
                foreach ($ref in @($t.tools) + @($t.specs) + @($t.evidence)) { [void](Vsb-CheckRef $rootFull $ref); $tracked[$ref.path] = $ref.sha256 }
                foreach ($ref in @($t.inputClass, $t.outputClass)) { [void](Vsb-CheckRef $rootFull $ref); $tracked[$ref.path] = $ref.sha256 }
                Vsb-Require ($t.inputClass.sha256 -ceq $previous -and $t.proofChecks.Count -ge 2) 'broken/undocumented adapted class hash chain'
                foreach ($check in $t.proofChecks) {
                    $p = Vsb-CheckRef $rootFull $check.report
                    Vsb-Require (@($t.evidence | Where-Object { $_.path -ceq $check.report.path -and $_.sha256 -ceq $check.report.sha256 }).Count -eq 1) 'transform check outside declared evidence'
                    $actual = Vsb-JsonPointer (Vsb-Json $p) $check.pointer
                    Vsb-Require (($actual | ConvertTo-Json -Compress -Depth 30) -ceq ($check.value | ConvertTo-Json -Compress -Depth 30)) "transform proof projection changed: $($check.pointer)"
                }
                $previous = $t.outputClass.sha256
            }
            Vsb-Require ($previous -ceq $row.verifiedClass.sha256) 'adapted final output does not match strict proof'
        }
        $sources[$row.source.path] = $row.source.sha256
    }
    $destinations = [Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
    $copiedSources = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($file in $m.files) {
        $p = Vsb-CheckRef $rootFull $file
        $tracked[$file.path] = $file.sha256
        Vsb-SafeRelative $file.destination
        Vsb-Require ($destinations.Add($file.destination)) "colliding destination: $($file.destination)"
        Vsb-Require ($file.destination -notin @('selection.json','receipt.json','inventory.json','README.md')) 'reserved destination'
        Vsb-Require ($file.role -cin @('source','tool','dependency','spec','evidence','command','documentation')) 'unknown copied input role'
        Vsb-Require (-not $file.path.EndsWith('.class', [StringComparison]::OrdinalIgnoreCase) -and -not $file.destination.EndsWith('.class', [StringComparison]::OrdinalIgnoreCase)) 'class files are never copied'
        Vsb-Require ($file.sha256 -cne $m.originalJar.sha256 -and $file.path -cne $m.originalJar.path -and $file.path -notmatch '(?i)compile-view\.jar$') 'original/derived-original JAR is external only'
        if ($file.role -ceq 'source') {
            Vsb-Require ($sources.ContainsKey($file.path) -and $sources[$file.path] -ceq $file.sha256 -and $copiedSources.Add($file.path)) 'unselected/repeated source copy'
        } elseif ($file.path.EndsWith('.java')) {
            Vsb-Require ($file.role -ceq 'tool') 'Java source outside selected scope is not a tool'
            Vsb-Require ($file.path.StartsWith('fabric-mod/tools/') -or $file.path -match '/tools/') 'only authored tool Java may be copied as tool'
        }
        [void](Vsb-Path $out $file.destination)
    }
    Vsb-Require ($copiedSources.Count -eq $sources.Count) 'not all selected source units have one output'
    foreach ($row in $m.classes) {
        foreach ($ref in @($row.verificationReport) + @($row.provenance) + @($row.transforms | ForEach-Object { @($_.tools) + @($_.specs) + @($_.evidence) })) {
            Vsb-Require (@($m.files | Where-Object { $_.path -ceq $ref.path -and $_.sha256 -ceq $ref.sha256 }).Count -eq 1) "required proof/tool/spec not copied: $($ref.path)"
        }
    }
    # No generated output exists until all paths, choices, identities and proofs pass.
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($out))
    Vsb-NoLinks ([IO.Path]::GetDirectoryName($out))
    Vsb-Require (-not (Test-Path -LiteralPath $out)) 'destination appeared during preflight'
    [void][IO.Directory]::CreateDirectory($out)
    foreach ($file in $m.files) {
        $from = Vsb-Path $rootFull $file.path -MustExist
        $to = Vsb-Path $out $file.destination
        [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($to))
        Vsb-NoLinks $to
        [IO.File]::Copy($from, $to, $false)
        Vsb-Require ((Vsb-Hash $to) -ceq $file.sha256) "copy read-back mismatch: $($file.destination)"
    }
    [IO.File]::Copy($manifestFile, (Join-Path $out 'selection.json'), $false)
    $protected = @(
        foreach ($key in @($tracked.Keys | Sort-Object -CaseSensitive)) {
            $after = Vsb-Hash (Vsb-Path $rootFull $key -MustExist)
            Vsb-Require ($after -ceq $tracked[$key]) "input changed while copying: $key"
            [ordered]@{ path = $key; beforeSha256 = $tracked[$key]; afterSha256 = $after; unchanged = $true }
        }
    )
    $receipt = [ordered]@{
        schema = 'verified-source-bundle-receipt-v4'; selectionSha256 = (Vsb-Hash $manifestFile)
        ordinaryClasses = @($m.classes | Where-Object pipeline -CEQ ordinary).Count
        adaptedClasses = @($m.classes | Where-Object pipeline -CEQ adapted).Count
        sourceUnits = $sources.Count; copiedFiles = $m.files.Count
        compilationPerformed = $false; oracleExecuted = $false; clientExecuted = $false
        classFilesCopied = 0; originalJarCopied = $false; wholeClientBuild = $false
        allCopiesReadBack = $true; protectedInputs = $protected
    }
    Vsb-NewJson (Join-Path $out 'receipt.json') $receipt
    Vsb-NewText (Join-Path $out 'README.md') "# Verified source bundle v4`n`nExact selected source scope only. See selection.json for every class -> source SHA -> historical strict proof and every adapted transform. Rest of the client is incomplete. No compilation, oracle or client execution was performed during materialization. Original JAR is an external hash-pinned dependency only. Raw compiler namespace source is preserved as raw; final namespace refers to class identity after the declared transforms, not rewritten original Java.`n"
    $inventory = @(Get-ChildItem -LiteralPath $out -File -Recurse | Sort-Object FullName | ForEach-Object { [ordered]@{ path = [IO.Path]::GetRelativePath($out, $_.FullName).Replace('\','/'); sha256 = (Vsb-Hash $_.FullName) } })
    Vsb-NewJson (Join-Path $out 'inventory.json') ([ordered]@{ schema = 'verified-source-bundle-inventory-v4'; excludes = @('inventory.json'); files = $inventory })
    return [ordered]@{ output = $Destination; receiptSha256 = (Vsb-Hash (Join-Path $out 'receipt.json')); inventorySha256 = (Vsb-Hash (Join-Path $out 'inventory.json')); ordinaryClasses = $receipt.ordinaryClasses; adaptedClasses = $receipt.adaptedClasses; sourceUnits = $receipt.sourceUnits; files = $m.files.Count }
}

if (-not $LibraryOnly) {
    Vsb-Require (-not [string]::IsNullOrWhiteSpace($Output)) '-Output is required and must name a fresh directory below fabric-mod/build'
    Vsb-Materialize $RepoRoot $Selection $Output | ConvertTo-Json -Depth 10
}
