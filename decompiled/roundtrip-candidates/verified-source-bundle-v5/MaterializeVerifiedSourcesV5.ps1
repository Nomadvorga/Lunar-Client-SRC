#requires -Version 7.0
[CmdletBinding()]
param(
    [string]$RepoRoot = (Join-Path $PSScriptRoot '../../..'),
    [string]$Selection = 'decompiled/roundtrip-candidates/verified-source-bundle-v5/selection.json',
    [string]$Output,
    [switch]$ValidateOnly,
    [switch]$LibraryOnly
)
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
$v5Invocation = @{RepoRoot=$RepoRoot;Selection=$Selection;Output=$Output;ValidateOnly=[bool]$ValidateOnly;LibraryOnly=[bool]$LibraryOnly}
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$RepoRoot=$v5Invocation.RepoRoot; $Selection=$v5Invocation.Selection; $Output=$v5Invocation.Output
$ValidateOnly=$v5Invocation.ValidateOnly; $LibraryOnly=$v5Invocation.LibraryOnly
$script:vsb5ClassMetadata=@{}
$script:vsb5SourceDeclarations=@{}
$script:vsb5Verified=@{}
$script:vsb5Parsed=@{}
function Vsb5-Checked([string]$Root,$Ref) {
    $key=[IO.Path]::GetFullPath($Root)+'|'+$Ref.path
    if ($script:vsb5Verified.ContainsKey($key)) {
        Vsb-Require ($script:vsb5Verified[$key] -ceq $Ref.sha256) 'conflicting references to one input path'
        return Vsb-Path $Root $Ref.path -MustExist
    }
    $p=Vsb-CheckRef $Root $Ref
    $script:vsb5Verified[$key]=$Ref.sha256
    return $p
}

function Vsb5-Relative([string]$Root, [string]$Path) {
    if ([IO.Path]::IsPathRooted($Path)) {
        $Path = [IO.Path]::GetRelativePath([IO.Path]::GetFullPath($Root), [IO.Path]::GetFullPath($Path)).Replace('\','/')
    }
    Vsb-SafeRelative $Path
    return $Path
}
function Vsb5-Data([string]$Root, $Ref) {
    $p = Vsb5-Checked $Root $Ref
    if ($script:vsb5Parsed.ContainsKey($Ref.sha256)) { return $script:vsb5Parsed[$Ref.sha256] }
    if ($Ref.path.EndsWith('.jsonl')) {
        $value=@(Get-Content -LiteralPath $p | Where-Object { $_.Trim() } | ForEach-Object {
            $doc=[Text.Json.JsonDocument]::Parse($_)
            try { Vsb-CheckJsonKeys $doc.RootElement } finally { $doc.Dispose() }
            ConvertFrom-Json -AsHashtable -Depth 100 -InputObject $_
        })
        $script:vsb5Parsed[$Ref.sha256]=$value
        return ,$value
    }
    $value=Vsb-Json $p
    $script:vsb5Parsed[$Ref.sha256]=$value
    return $value
}
function Vsb5-Validate([string]$Root, [string]$Manifest, [string]$Destination) {
    $script:vsb5Verified=@{}
    $rootFull = [IO.Path]::GetFullPath($Root)
    $manifestFile = Vsb-Path $rootFull $Manifest -MustExist
    $m = Vsb-Json $manifestFile
    Vsb-Require ($m.schema -ceq 'verified-source-selection-v5') 'unsupported v5 selection schema'
    Vsb-Require ($m.originalJar.sha256 -ceq '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') 'wrong protected original archive'
    Vsb-Require ($m.baselines[0].sha256 -ceq '61d4e1bae84da2e3a9a6bdc3a77b170e5753ad4f95047b3dcb4050ac091ab38b' -and $m.baselines[1].sha256 -ceq 'b04b19bb60d22e1b45325504ce42b5d812cd0a8e35f46016b59babc42ef67300' -and $m.baselines[2].sha256 -ceq 'c293c2f4c6ff2e239bbead5efdf61ee52be6468886eaeab3f90cdd00c8dac3a7') 'baseline identities changed'
    Vsb-SafeRelative $Destination
    Vsb-Require ($Destination -ceq 'decompiled/roundtrip-candidates/verified-source-bundle-v5/payload' -or $Destination.StartsWith('fabric-mod/build/verified-source-bundle-v5-', [StringComparison]::Ordinal)) 'v5 destination outside owned payload/build scope'
    $out = Vsb-Path $rootFull $Destination
    Vsb-Require (-not (Test-Path -LiteralPath $out)) 'destination already exists'
    Vsb-Require ($m.classes.Count -gt 0 -and $m.scope.wholeClientBuild -eq $false -and $m.scope.restIncomplete -eq $true) 'scope disclosure missing'
    $tracked = @{}
    $tracked[$Manifest] = Vsb-Hash $manifestFile
    foreach ($ref in @($m.originalJar) + @($m.protectedInputs) + @($m.baselines)) {
        [void](Vsb5-Checked $rootFull $ref); $tracked[$ref.path] = $ref.sha256
    }
    $ordinary = Vsb5-Data $rootFull $m.baselines[0]
    $adapted = Vsb5-Data $rootFull $m.baselines[1]
    $prior = Vsb5-Data $rootFull $m.baselines[2]
    $expectedOrdinary = @($ordinary.structurally_matched_entries_any_batch | Sort-Object -CaseSensitive)
    $expectedAdapted = @($adapted.classes.entry | Sort-Object -CaseSensitive)
    Vsb-Require ($expectedOrdinary.Count -eq 155 -and $expectedAdapted.Count -eq 23) 'not the sealed 155+23 baseline'
    foreach ($pipeline in @('ordinary','adapted')) {
        $actual = @($m.classes | Where-Object pipeline -CEQ $pipeline | ForEach-Object entry | Sort-Object -CaseSensitive)
        $expected = if ($pipeline -ceq 'ordinary') { $expectedOrdinary } else { $expectedAdapted }
        Vsb-Require (($actual -join "`n") -ceq ($expected -join "`n")) "baseline selection differs: $pipeline"
    }
    $files = @{}; $destinations = [Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
    $sources = @{}; $owners = @{}; $entries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($f in $m.files) {
        [void](Vsb5-Checked $rootFull $f); $tracked[$f.path] = $f.sha256
        Vsb-SafeRelative $f.destination
        Vsb-Require ($destinations.Add($f.destination) -and -not $files.ContainsKey($f.path)) 'duplicate source path or case-insensitive output collision'
        Vsb-Require ($f.destination -cnotin @('selection.json','receipt.json','inventory.json','README.md')) 'reserved destination'
        Vsb-Require ($f.role -cin @('source','tool','dependency','spec','evidence','command','documentation')) 'unknown file role'
        Vsb-Require (-not $f.path.EndsWith('.class',[StringComparison]::OrdinalIgnoreCase) -and -not $f.destination.EndsWith('.class',[StringComparison]::OrdinalIgnoreCase)) 'target class copies forbidden'
        Vsb-Require ($f.sha256 -cne $m.originalJar.sha256 -and $f.path -cne $m.originalJar.path -and $f.path -notmatch '(?i)(?:compile-view|/view)\.jar$') 'original/lookup-view bytes forbidden'
        $bytes = [IO.File]::ReadAllBytes((Vsb-Path $rootFull $f.path -MustExist))
        Vsb-Require (-not ($bytes.Length -ge 4 -and $bytes[0] -eq 202 -and $bytes[1] -eq 254 -and $bytes[2] -eq 186 -and $bytes[3] -eq 190)) 'disguised class bytes forbidden'
        if ($f.path -match '(?i)\.(jar|zip)$' -or ($bytes.Length -ge 4 -and $bytes[0] -eq 80 -and $bytes[1] -eq 75)) {
            Vsb-Require ($f.role -ceq 'dependency' -and $f.path.EndsWith('.jar') -and $f.Contains('provenance') -and $f.provenance.Count -gt 0) 'only explicitly proven third-party dependency archives may be copied'
            foreach ($r in $f.provenance) { [void](Vsb5-Checked $rootFull $r); $tracked[$r.path] = $r.sha256 }
        }
        if ($f.path.EndsWith('.java') -and $f.role -cne 'source') {
            Vsb-Require ($f.role -ceq 'tool' -and ($f.path.StartsWith('fabric-mod/tools/') -or $f.path -match '/tools/|/evidence/tool-sources/')) 'unselected Java source disguised as support'
        }
        [void](Vsb-Path $out $f.destination)
        $files[$f.path] = $f
    }
    foreach ($row in $m.classes) {
        Vsb-SafeRelative $row.entry
        Vsb-Require ($entries.Add($row.entry) -and $row.entry.EndsWith('.class')) 'duplicate/invalid selected identity'
        Vsb-Require ($row.sourceChoices.Count -gt 0 -and $row.explicitSourceSha256 -ceq $row.source.sha256) 'explicit source selection required'
        Vsb-Require (@($row.sourceChoices | Where-Object { $_.path -ceq $row.source.path -and $_.sha256 -ceq $row.source.sha256 }).Count -eq 1) 'selected source absent or duplicated in choices'
        $required = @($row.source,$row.compileEvidence,$row.verificationReport) + @($row.provenance)
        foreach ($t in $row.transforms) { $required += @($t.tools) + @($t.specs) + @($t.evidence) }
        foreach ($r in $required) {
            [void](Vsb5-Checked $rootFull $r); $tracked[$r.path] = $r.sha256
            Vsb-Require ($files.ContainsKey($r.path) -and $files[$r.path].sha256 -ceq $r.sha256) "required selected input not copied: $($r.path)"
        }
        Vsb-Require ($files[$row.source.path].role -ceq 'source') 'selected source not copied as a source'
        $sources[$row.source.path] = $row.source.sha256
        if (-not $script:vsb5SourceDeclarations.ContainsKey($row.source.sha256)) { $script:vsb5SourceDeclarations[$row.source.sha256]=Vsb-JavaOwners (Vsb-Path $rootFull $row.source.path -MustExist) }
        $declarations = $script:vsb5SourceDeclarations[$row.source.sha256]
        Vsb-Require ($row.binding.kind -ceq 'recorded-input-declared-owner' -and $row.binding.declaredOwner -cin $declarations) 'source owner not explicitly declared'
        $owner = $row.binding.declaredOwner
        if ($owners.ContainsKey($owner)) { Vsb-Require ($owners[$owner] -ceq $row.source.sha256) "conflicting source bytes for owner: $owner" }
        $owners[$owner] = $row.source.sha256
        $compile = Vsb5-Data $rootFull $row.compileEvidence
        if ($row.Contains('compileInputShape') -and $row.compileInputShape -ceq 'authentic-events-sources-array') {
            Vsb-Require ($row.pipeline -ceq 'adapted' -and $row.partialCompilationExplicit -eq $true) 'failed enclosing compilation must be explicit adapted evidence'
            $inputs = @($compile.sources)
            $status = Vsb5-Data $rootFull $row.compileReceipt
            Vsb-Require ($status.exitCode -eq 4 -and $status.emittedClasses -eq 2) 'event partial compilation receipt changed'
        } else { $inputs = @($compile.inputs) }
        if ($compile.Contains('compiler_command')) {
            $launcher=$compile.compiler_command[0]
            $sha=if($compile.Contains('compiler_java_launcher_sha256')){$compile.compiler_java_launcher_sha256}else{$compile.compiler_launcher_sha256}
            Vsb-NoLinks $launcher
            Vsb-Require ((Vsb-Hash $launcher) -ceq $sha) 'actual historical compiler launcher changed'
        } elseif ($compile.Contains('executable')) {
            if ($compile.executable -is [Collections.IDictionary]) { $launcher=$compile.executable.path; $sha=$compile.executable.sha256 }
            else {
                $launcher=$compile.executable
                if ($compile.Contains('executableSha256')) { $sha=$compile.executableSha256 }
                else {
                    $executableInputs=@($inputs|Where-Object { $_.path.Replace('\','/') -ieq $launcher.Replace('\','/') })
                    Vsb-Require ($executableInputs.Count -eq 1) 'missing exact compiler executable input hash'
                    $sha=$executableInputs[0].sha256
                }
            }
            Vsb-NoLinks $launcher
            Vsb-Require ((Vsb-Hash $launcher) -ceq $sha) 'actual historical direct compiler launcher changed'
        }
        $inputBindings = @($inputs | Where-Object { $_.path.EndsWith('.java') -and (Vsb5-Relative $rootFull $_.path) -ceq $row.source.path -and $_.sha256 -ceq $row.source.sha256 })
        Vsb-Require ($inputBindings.Count -eq 1) 'source is not an exact authentic compiler input'
        $proof = Vsb5-Data $rootFull $row.verificationReport
        Vsb-Require ($proof.policy -ceq 'resolved-class-structure-v1' -and $proof.original_jar_sha256 -ceq $m.originalJar.sha256 -and $proof.selected -eq $proof.results.Count) 'strict policy/original/complete selected scope invalid'
        $match = @($proof.results | Where-Object entry -CEQ $row.entry)
        Vsb-Require ($match.Count -eq 1 -and $match[0].status -ceq 'MATCH' -and @($match[0].differences).Count -eq 0 -and $match[0].recompiled_sha256 -ceq $row.verifiedClass.sha256) 'selected identity is not the exact strict MATCH'
        foreach ($r in @($row.binding.candidateClass,$row.verifiedClass)) { [void](Vsb5-Checked $rootFull $r); $tracked[$r.path] = $r.sha256 }
        if (-not $script:vsb5ClassMetadata.ContainsKey($row.binding.candidateClass.sha256)) { $script:vsb5ClassMetadata[$row.binding.candidateClass.sha256]=Vsb-ClassSource (Vsb-Path $rootFull $row.binding.candidateClass.path -MustExist) }
        $meta = $script:vsb5ClassMetadata[$row.binding.candidateClass.sha256]
        Vsb-Require ($meta.internalName -ceq $row.binding.internalName -and $meta.sourceFile -ceq $row.binding.sourceFile -and ($meta.internalName + '.class') -ceq $row.entry) 'raw class binding changed'
        Vsb-Require ($meta.internalName -ceq $owner -or $meta.internalName.StartsWith($owner + '$',[StringComparison]::Ordinal)) 'class outside owner namespace'
        if ($null -ne $meta.sourceFile) { Vsb-Require ([IO.Path]::GetFileName($row.source.path) -ceq $meta.sourceFile) 'SourceFile mismatch' }
        if ($row.pipeline -ceq 'ordinary') {
            Vsb-Require ($compile.schema -ceq 'original-roundtrip-result-v1' -and $compile.compile_exit -eq 0 -and $compile.classfile_rewriting -eq $false -and $row.transforms.Count -eq 0 -and $row.binding.candidateClass.sha256 -ceq $row.verifiedClass.sha256) 'ordinary compilation/output contract violated'
        } else {
            Vsb-Require ($row.transforms.Count -gt 0 -and $row.disclosure.plainJavacMatch -eq $false -and $row.disclosure.sourceTextIdentity -eq $false) 'adapted disclosure missing'
            $priorRows=@($prior.classes|Where-Object { $_.pipeline -ceq 'adapted' -and $_.entry -ceq $row.entry })
            $ns='audited-compile-only-namespace-view/inverse-generated-class-type-restoration'
            $names='explicit-synthetic-method-identity-restoration'
            $prune='candidate-only-dead-frame-local-pruning/uniform-compact-v1'
            if ($priorRows.Count -eq 1) { $expectedStages=@($priorRows[0].transforms.name) }
            elseif ($row.compileEvidence.path -match 'hud-editor') { $expectedStages=@($prune) }
            elseif ($row.compileEvidence.path -match 'coordinates-v4') { $expectedStages=@($ns,$names,$prune,'generic-candidate-only-captured-field-identity-restoration') }
            elseif ($row.compileEvidence.path -match 'config-v4') { $expectedStages=@($ns,$names,$prune) }
            elseif ($row.compileEvidence.path -match 'render-input-v4') { $expectedStages=@($ns,$names) }
            elseif ($row.compileEvidence.path -match 'saved-debug') { $expectedStages=@($prune) }
            elseif ($row.compileEvidence.path -match '02-adapted-eventbus-inputs') { $expectedStages=@($ns,$prune) }
            else { throw 'unknown adapted compiler scope' }
            Vsb-Require ((@($row.transforms.name) -join "`n") -ceq ($expectedStages -join "`n")) 'complete historical transformation sequence required, including byte-identical stages'
            if ($priorRows.Count -eq 0 -and $ns -cin $expectedStages) {
                Vsb-Require ($row.Contains('compileView') -and $row.compileView.copied -eq $false) 'external compiler lookup-view stage missing'
                $view=Vsb5-Data $rootFull $row.compileView.evidence
                [void](Vsb5-Checked $rootFull $row.compileView.jar); $tracked[$row.compileView.jar.path]=$row.compileView.jar.sha256
                Vsb-Require ($view.status -ceq 'VIEW_BUILT' -and $view.originalJar.sha256 -ceq $m.originalJar.sha256 -and $view.viewJarSha256 -ceq $row.compileView.jar.sha256 -and $view.targetClassesLoadedOrExecuted -eq $false) 'lookup-view original/output identities changed'
                foreach ($ref in @($view.provenance.config,$view.provenance.toolSource)) {
                    $r=@{path=(Vsb5-Relative $rootFull $ref.path);sha256=$ref.sha256}
                    [void](Vsb5-Checked $rootFull $r); $tracked[$r.path]=$r.sha256
                    Vsb-Require ($files.ContainsKey($r.path) -and $files[$r.path].sha256 -ceq $r.sha256) 'lookup-view source/config not preserved'
                }
            }
            $previous = $row.binding.candidateClass.sha256
            foreach ($t in $row.transforms) {
                Vsb-Require ($t.inputClass.sha256 -ceq $previous -and $t.tools.Count -gt 0 -and $t.evidence.Count -gt 0 -and $t.proofChecks.Count -ge 2) 'broken or unsupported transformation chain'
                foreach ($r in @($t.inputClass,$t.outputClass)) { [void](Vsb5-Checked $rootFull $r); $tracked[$r.path] = $r.sha256 }
                $boundInput = $false; $boundOutput = $false
                foreach ($check in $t.proofChecks) {
                    Vsb-Require (@($t.evidence | Where-Object { $_.path -ceq $check.report.path -and $_.sha256 -ceq $check.report.sha256 }).Count -eq 1) 'projection outside transformation evidence'
                    $actual = Vsb-JsonPointer (Vsb5-Data $rootFull $check.report) $check.pointer
                    Vsb-Require (($actual | ConvertTo-Json -Compress -Depth 40) -ceq ($check.value | ConvertTo-Json -Compress -Depth 40)) 'transformation proof projection changed'
                    if ($check.value -is [string] -and $check.value -ceq $t.inputClass.sha256) { $boundInput = $true }
                    if ($check.value -is [string] -and $check.value -ceq $t.outputClass.sha256) { $boundOutput = $true }
                }
                Vsb-Require ($boundInput -and $boundOutput) 'projection does not bind both transformation endpoint hashes'
                $previous = $t.outputClass.sha256
            }
            Vsb-Require ($previous -ceq $row.verifiedClass.sha256) 'adapted final output does not reach strict proof'
        }
    }
    Vsb-Require (@($m.files | Where-Object role -CEQ source).Count -eq $sources.Count) 'unselected/duplicate source unit copies'
    # Check original entry streams before copying any archive. Never extract entries.
    Add-Type -AssemblyName System.IO.Compression
    $original = [IO.Compression.ZipFile]::OpenRead((Vsb-Path $rootFull $m.originalJar.path -MustExist))
    $originalHashes = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    try {
        foreach ($entry in $original.Entries) {
            if (-not $entry.FullName.EndsWith('.class')) { continue }
            $s=$entry.Open()
            try { [void]$originalHashes.Add([Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($s)).ToLowerInvariant()) } finally { $s.Dispose() }
        }
        foreach ($dep in @($m.files | Where-Object role -CEQ dependency)) {
            $zip = [IO.Compression.ZipFile]::OpenRead((Vsb-Path $rootFull $dep.path -MustExist))
            try {
                foreach ($entry in $zip.Entries) {
                    if (-not $entry.FullName.EndsWith('.class')) { continue }
                    $s=$entry.Open(); try { $sha=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($s)).ToLowerInvariant() } finally { $s.Dispose() }
                    Vsb-Require (-not $originalHashes.Contains($sha)) "original class bytes in dependency: $($entry.FullName)"
                }
            } finally { $zip.Dispose() }
        }
    } finally { $original.Dispose() }
    return @{ manifest=$m; tracked=$tracked; destination=$out; manifestFile=$manifestFile; sourceUnits=$sources.Count }
}
function Vsb5-Materialize([string]$Root,[string]$Manifest,[string]$Destination,[bool]$OnlyValidate=$false) {
    $v=Vsb5-Validate $Root $Manifest $Destination
    if ($OnlyValidate) { return @{status='VALIDATED'; ordinary=155; adapted=23; sourceUnits=$v.sourceUnits; copiedFiles=$v.manifest.files.Count} }
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($v.destination))
    Vsb-NoLinks ([IO.Path]::GetDirectoryName($v.destination))
    Vsb-Require (-not (Test-Path -LiteralPath $v.destination)) 'destination appeared after preflight'
    [void][IO.Directory]::CreateDirectory($v.destination)
    foreach ($f in $v.manifest.files) {
        $target=Vsb-Path $v.destination $f.destination
        [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($target)); Vsb-NoLinks $target
        [IO.File]::Copy((Vsb-Path $Root $f.path -MustExist),$target,$false)
        Vsb-Require ((Vsb-Hash $target) -ceq $f.sha256) 'copy read-back mismatch'
    }
    [IO.File]::Copy($v.manifestFile,(Join-Path $v.destination 'selection.json'),$false)
    $protected=@(foreach($p in @($v.tracked.Keys|Sort-Object -CaseSensitive)) { $after=Vsb-Hash (Vsb-Path $Root $p -MustExist); Vsb-Require ($after -ceq $v.tracked[$p]) "input drift: $p"; [ordered]@{path=$p;beforeSha256=$v.tracked[$p];afterSha256=$after;unchanged=$true} })
    Vsb-NewJson (Join-Path $v.destination 'receipt.json') ([ordered]@{schema='verified-source-bundle-receipt-v5';ordinaryClasses=155;adaptedClasses=23;sourceUnits=$v.sourceUnits;copiedFiles=$v.manifest.files.Count;selectionSha256=(Vsb-Hash $v.manifestFile);compilationPerformed=$false;oracleExecuted=$false;clientExecuted=$false;classFilesCopied=0;originalJarCopied=$false;lookupViewJarCopied=$false;protectedInputs=$protected})
    Vsb-NewText (Join-Path $v.destination 'README.md') "# Stable fourth-cycle verified source bundle`n`n155 ordinary + 23 adapted class identities. All actual selected compilation-unit bytes and complete strict reports are present. Source units can also declare unproven owners or siblings: selection.json is the only class coverage claim. All class stages remain external hash-pinned historical evidence, not copied binaries. No compiler, oracle, target loading/execution or historical command replay occurred. Original JAR, lookup-view JARs and installed JDKs remain external. Commands contain historical absolute paths, partial batch inputs and external dependencies; they are evidence, not a portable tested standalone build. Concurrent v5 additions excluded.`n"
    $files=@(Get-ChildItem -LiteralPath $v.destination -File -Recurse | Sort-Object FullName | ForEach-Object { [ordered]@{path=[IO.Path]::GetRelativePath($v.destination,$_.FullName).Replace('\','/');sha256=(Vsb-Hash $_.FullName)} })
    Vsb-NewJson (Join-Path $v.destination 'inventory.json') ([ordered]@{schema='verified-source-bundle-inventory-v5';excludes=@('inventory.json');files=$files})
    return [ordered]@{status='FROZEN';output=$Destination;ordinary=155;adapted=23;sourceUnits=$v.sourceUnits;files=$files.Count;selectionSha256=(Vsb-Hash $v.manifestFile);inventorySha256=(Vsb-Hash (Join-Path $v.destination 'inventory.json'));receiptSha256=(Vsb-Hash (Join-Path $v.destination 'receipt.json'))}
}
if (-not $LibraryOnly) {
    Vsb-Require (-not [string]::IsNullOrWhiteSpace($Output)) '-Output required'
    Vsb5-Materialize $RepoRoot $Selection $Output ([bool]$ValidateOnly) | ConvertTo-Json -Depth 10
}
