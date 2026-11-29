#requires -Version 7.0
[CmdletBinding()]
param([string]$RepoRoot=(Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference='Stop'
$RepoRoot=[IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $PSScriptRoot 'MaterializeVerifiedSourcesV5.ps1') -RepoRoot $RepoRoot -LibraryOnly
$own='decompiled/roundtrip-candidates/verified-source-bundle-v5'
Vsb-Require (-not (Test-Path (Join-Path $RepoRoot "$own/selection.json"))) 'v5 selection already frozen'
$script:files=@{}; $script:tracked=@{}; $script:commands=[Collections.Generic.List[object]]::new()
if (Test-Path Alias:r) { Remove-Item Alias:r }
function R([string]$Path,[string]$Expected='') {
    $Path=Vsb5-Relative $RepoRoot $Path
    $full=Vsb-Path $RepoRoot $Path -MustExist; $sha=Vsb-Hash $full
    if ($Expected) { Vsb-Require ($sha -ceq $Expected) "historical input drift: $Path" }
    $script:tracked[$Path]=$sha
    return [ordered]@{path=$Path;sha256=$sha}
}
function F($Ref,[string]$Role='evidence',[string]$Destination='',$Provenance=@()) {
    [void](Vsb-CheckRef $RepoRoot $Ref)
    if (-not $Destination) { $Destination='inputs/'+$Ref.path }
    if ($script:files.ContainsKey($Ref.path)) {
        Vsb-Require ($script:files[$Ref.path].sha256 -ceq $Ref.sha256 -and $script:files[$Ref.path].destination -ceq $Destination) 'conflicting copied input'
    } else {
        $f=[ordered]@{path=$Ref.path;sha256=$Ref.sha256;role=$Role;destination=$Destination}
        if ($Role -ceq 'dependency') { $f.provenance=@($Provenance) }
        $script:files[$Ref.path]=$f
    }
    return $Ref
}
function E([string]$Path,[string]$Expected='') { F (R $Path $Expected) }
function Tool([string]$Path,[string]$Expected='') { F (R $Path $Expected) 'tool' }
function Spec([string]$Path,[string]$Expected='') { F (R $Path $Expected) 'spec' }
function J([string]$Path) { Vsb-Json (Vsb-Path $RepoRoot $Path -MustExist) }
function Check($Ref,[string]$Pointer,$Value) { [ordered]@{report=$Ref;pointer=$Pointer;value=$Value} }
function Add-InputRecords($Inputs,$Proof) {
    foreach ($i in $Inputs) {
        $r=R $i.path $i.sha256
        if ($r.path -ceq 'lunar-original.jar' -or $r.path -match '(?i)(?:compile-view|/view)\.jar$') { continue }
        if ($r.path.EndsWith('.jar')) { [void](F $r 'dependency' '' @($Proof)) }
        elseif ($r.path.EndsWith('.java')) { if ($r.path -match '^fabric-mod/tools/|/tools/') { [void](F $r 'tool') } }
        else { [void](F $r 'spec') }
    }
}
function Add-DirectoryEvidence([string]$Directory) {
    foreach ($p in (Get-ChildItem -LiteralPath (Join-Path $RepoRoot $Directory) -File | Where-Object { $_.Extension -cin @('.json','.jsonl','.log','.args','.tsv','.patch','.md') })) {
        [void](E (Vsb5-Relative $RepoRoot $p.FullName))
    }
}
function Add-Compile($Ref) {
    $c=J $Ref.path
    if ($c.Contains('inputs')) { Add-InputRecords $c.inputs $Ref }
    $script:commands.Add([ordered]@{evidence=$Ref;authenticRecordUnchanged=$true;executedHere=$false;commandPathMapping='files[].path -> files[].destination; toolchains, original and lookup-view JARs remain external; full historical batch may include unselected sources.'})
    $directory=[IO.Path]::GetDirectoryName($Ref.path).Replace('\','/')
    foreach ($p in (Get-ChildItem -LiteralPath (Join-Path $RepoRoot $directory) -File | Where-Object { $_.Name -match 'compiler.*\.args$|javac.*\.log$|compiler.*\.log$' })) { [void](F (R (Vsb5-Relative $RepoRoot $p.FullName)) 'command') }
}
function New-Row([string]$Entry,[string]$Pipeline,$Compile,$Strict,$Raw,$Final,[array]$Transforms,$Extra=@(),[string]$Shape='inputs') {
    $c=J $Compile.path
    $inputs=if($Shape -ceq 'authentic-events-sources-array'){@($c.sources)}else{@($c.inputs)}
    $meta=Vsb-ClassSource (Vsb-Path $RepoRoot $Raw.path -MustExist)
    $bindings=@(foreach($i in $inputs) {
        $p=Vsb5-Relative $RepoRoot $i.path
        if(-not $p.EndsWith('.java') -or $p -match '^fabric-mod/tools/|/tools/') {continue}
        $ref=R $p $i.sha256
        foreach($owner in (Vsb-JavaOwners (Vsb-Path $RepoRoot $p -MustExist))) {
            if($meta.internalName -ceq $owner -or $meta.internalName.StartsWith($owner+'$',[StringComparison]::Ordinal)) { @{owner=$owner;source=$ref} }
        }
    })
    Vsb-Require ($bindings.Count -eq 1) "ambiguous or unrecorded source ownership: $Entry"
    $b=$bindings[0]; $representation=if($Pipeline -ceq 'adapted'){'raw-compiler-namespace'}else{'recorded-compilation-input'}
    $sourceDestination='sources/'+$Pipeline+'/'+$b.owner.Substring(0,$b.owner.LastIndexOf('/')+1)+[IO.Path]::GetFileName($b.source.path)
    [void](F $b.source 'source' $sourceDestination)
    $row=[ordered]@{
        entry=$Entry;pipeline=$Pipeline;source=$b.source;sourceChoices=@($b.source);explicitSourceSha256=$b.source.sha256
        sourceRepresentation=$representation;finalClassNamespace='original-binary-namespace'
        binding=[ordered]@{kind='recorded-input-declared-owner';candidateClass=$Raw;internalName=$meta.internalName;sourceFile=$meta.sourceFile;declaredOwner=$b.owner}
        compileEvidence=$Compile;verificationReport=$Strict;verifiedClass=$Final;provenance=@($Compile)+@($Extra);transforms=@($Transforms)
        disclosure=[ordered]@{plainJavacMatch=($Pipeline -ceq 'ordinary');sourceTextIdentity=$false;rawSourcePreserved=$true;historicalCommandsReplayed=$false;unselectedOwnersAndSiblingsRemainUnproven=$true}
    }
    if($Shape -ceq 'authentic-events-sources-array') { $row.compileInputShape=$Shape; $row.partialCompilationExplicit=$true }
    return $row
}
function T([string]$Name,$Raw,$Final,[array]$Tools,[array]$Specs,[array]$Evidence,[array]$Checks) {
    [ordered]@{name=$Name;inputClass=$Raw;outputClass=$Final;tools=$Tools;specs=$Specs;evidence=$Evidence;proofChecks=$Checks}
}
function T-Array([string]$Name,$Report,[string]$Array,[string]$Entry,[string]$InKey,[string]$OutKey,$Raw,$Final,[array]$Tools,[array]$Specs=@()) {
    $j=Vsb5-Data $RepoRoot $Report
    $items=if($Array){@($j[$Array])}else{@($j)}
    $indexes=@(for($i=0;$i -lt $items.Count;$i++){ $r=$items[$i]; $id=if($r.Contains('entry')){$r.entry}elseif($r.Contains('inputEntry')){$r.inputEntry}else{$r.owner+'.class'}; if($id -ceq $Entry){$i} })
    Vsb-Require ($indexes.Count -eq 1) "missing/duplicate transform class row: $Entry"
    $i=$indexes[0]; $prefix=if($Array){"/$Array/$i"}else{"/$i"}
    Vsb-Require ($items[$i][$InKey] -ceq $Raw.sha256 -and $items[$i][$OutKey] -ceq $Final.sha256) 'transform endpoint hash mismatch'
    T $Name $Raw $Final $Tools $Specs @($Report) @((Check $Report "$prefix/$InKey" $Raw.sha256),(Check $Report "$prefix/$OutKey" $Final.sha256))
}
function Namespace-Stage([string]$Entry,[string]$RawPath,[string]$RestoredPath,[string]$SummaryPath,[string]$AuditPath) {
    $summary=E $SummaryPath; $audit=E $AuditPath; $s=J $SummaryPath
    $tool=Tool $s.provenance.toolSource.path $s.provenance.toolSource.sha256
    $spec=Spec $s.provenance.config.path $s.provenance.config.sha256
    foreach($d in $s.provenance.toolAndDependencies) {if($d.path.EndsWith('.jar')){[void](F (R $d.path $d.sha256) 'dependency' '' @($summary))}}
    T-Array 'audited-compile-only-namespace-view/inverse-generated-class-type-restoration' $audit '' $Entry 'inputSha256' 'outputSha256' (R $RawPath) (R $RestoredPath) @($tool) @($spec)
}
function Name-Stage([string]$Entry,[string]$RawPath,[string]$FinalPath,[string]$AuditPath,[string]$MapPath) {
    $audit=E $AuditPath; $a=J $AuditPath
    $map=Spec $MapPath $a.mappingSha256
    T-Array 'explicit-synthetic-method-identity-restoration' $audit 'classes' $Entry 'inputSha256' 'outputSha256' (R $RawPath) (R $FinalPath) @((Tool 'fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java')) @($map)
}
function Prune-Stage([string]$Entry,[string]$RawPath,[string]$FinalPath,[string]$ReportPath) {
    $report=E $ReportPath; $j=J $ReportPath
    $tool=Tool $j.source $j.source_sha256
    Vsb-Require ($j.policy -ceq 'uniform-compact-v1' -and $j.original_code_or_frames_consulted -eq $false) 'unexpected prune policy'
    foreach($p in $j.asm_dependencies_sha256.Keys){
        if([IO.Path]::GetFullPath($p).StartsWith($RepoRoot+'\',[StringComparison]::OrdinalIgnoreCase)) { [void](F (R $p $j.asm_dependencies_sha256[$p]) 'dependency' '' @($report)) }
        else { Vsb-Require ((Vsb-Hash $p) -ceq $j.asm_dependencies_sha256[$p]) 'external ASM changed'; $snapshot=R 'decompiled/roundtrip-candidates/verified-source-bundle-v4/dependencies/asm-analysis-9.8.jar' $j.asm_dependencies_sha256[$p]; [void](F $snapshot 'dependency' '' @($report)) }
    }
    T-Array 'candidate-only-dead-frame-local-pruning/uniform-compact-v1' $report 'classes' $Entry 'input_sha256' 'output_sha256' (R $RawPath) (R $FinalPath) @($tool)
}

$base='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
$ordinaryRef=E "$base/cumulative-ledger.json" '61d4e1bae84da2e3a9a6bdc3a77b170e5753ad4f95047b3dcb4050ac091ab38b'
$adaptedRef=E "$base/adapted-class-index.json" 'b04b19bb60d22e1b45325504ce42b5d812cd0a8e35f46016b59babc42ef67300'
$priorRef=E "$base/baseline-source-bundle-selection.json" 'c293c2f4c6ff2e239bbead5efdf61ee52be6468886eaeab3f90cdd00c8dac3a7'
$prior=J $priorRef.path; $ledger=J $ordinaryRef.path; $adapted=J $adaptedRef.path
$original=R 'lunar-original.jar' '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
$oracle=Tool 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java' 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
$oldMaterializer=Tool 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1' '096d32667adb0921df1821141ef59f1718037a29fa146e39b2b5f90b0b9bc307'
$classes=[Collections.Generic.List[object]]::new()
foreach($f in $prior.files) { [void](F (R $f.path $f.sha256) $f.role $f.destination @($priorRef)) }
foreach($r in $prior.classes) { $classes.Add($r) }
# The 16 genuinely additional ordinary identities are frozen in the fourth ledger.
foreach($c in $ledger.classes) {
    if(-not $c.any_candidate_matches -or $c.entry -cin $classes.entry){continue}
    $obs=@($c.observations|Where-Object status -CEQ MATCH|Sort-Object batch)[0]
    $dir=$obs.run+'/'+$obs.batch
    $compile=E "$dir/report.json" $obs.report_sha256; $strict=E "$dir/class-equivalence.json" $obs.comparison_sha256
    Add-Compile $compile
    $raw=R "$dir/classes/$($c.entry)" $obs.recompiled_sha256
    $classes.Add((New-Row $c.entry 'ordinary' $compile $strict $raw $raw @() @($ordinaryRef)))
}
Vsb-Require (@($classes|Where-Object pipeline -CEQ ordinary).Count -eq 155) 'ordinary freeze is not 155'

# Five HUD helpers: genuine saved compiler records + candidate-only frame pass.
$hudRoot='decompiled/roundtrip-candidates/hud-editor-v4/evidence'
$hudProofRef=E "$hudRoot/saved-class-provenance.json"; $hudProof=J $hudProofRef.path
foreach($h in @($hudProof|Where-Object selected -EQ $true)) {
    $compile=E $h.compiler_report $h.compiler_report_sha256; Add-Compile $compile
    [void](E $h.prior_report $h.prior_report_sha256)
    $d="$hudRoot/$($h.experiment)"; Add-DirectoryEvidence $d
    $strictPath=@($adapted.classes|Where-Object entry -CEQ $h.entry)[0].observations[0].report
    $strict=E $strictPath
    $raw=R $h.saved_class $h.saved_sha256; $final=R "$d/pruned/$($h.entry)"
    $t=Prune-Stage $h.entry $raw.path $final.path "$d/pruning.json"
    $classes.Add((New-Row $h.entry 'adapted' $compile $strict $raw $final @($t) @($hudProofRef,$adaptedRef)))
}

# Coordinates renderer and both emitted nested classes: all four postbuild stages.
$coord='decompiled/roundtrip-candidates/coordinates-v4/evidence/trial-02-renderer-sequence'
$coordBuild='fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v4/trial-02-renderer-sequence'
Add-DirectoryEvidence $coord
$compile=E "$coord/01-source-compile-command.json"; Add-Compile $compile
$strict=E "$coord/captured-strict.json"; $cv=E 'decompiled/roundtrip-candidates/coordinates-v4/evidence/namespace-view/summary.json'
foreach($c in (J $strict.path).results) {
    $e=$c.entry; $raw=R "$coordBuild/raw-classes/$e"; $final=R "$coordBuild/captured-classes/$e" $c.recompiled_sha256
    $stages=@(
        (Namespace-Stage $e $raw.path "$coordBuild/types/classes/$e" "$coord/types-audit/summary.json" "$coord/types-audit/audit.jsonl")
        (Name-Stage $e "$coordBuild/types/classes/$e" "$coordBuild/names-classes/$e" "$coord/synthetic-method-names-audit.json" "$coord/synthetic-method-names.tsv")
        (Prune-Stage $e "$coordBuild/names-classes/$e" "$coordBuild/pruned-classes/$e" "$coord/frame-prune.json")
    )
    $audit=E "$coord/captured-field-audit.json"; $a=J $audit.path
    $map=Spec "$coord/captured-field-names.tsv" $a.mappingSha256
    $tool=Tool 'fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java' (J "$coord/capture-result.json").toolOrigin.sha256
    $stages+=T-Array 'generic-candidate-only-captured-field-identity-restoration' $audit 'classes' $e 'candidateSha256' 'restoredSha256' (R "$coordBuild/pruned-classes/$e") $final @($tool) @($map)
    $r=New-Row $e 'adapted' $compile $strict $raw $final $stages @($cv,$adaptedRef)
    $r.compileView=[ordered]@{evidence=$cv;jar=(R 'fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v4/namespace-view/view.jar');copied=$false;externalDerivedFromOriginal=$true}
    $classes.Add($r)
}

# Four configuration MATCH rows from an otherwise 4/2/1 final selected scope.
$config='decompiled/roundtrip-candidates/config-v4/evidence'; $configBuild='fabric-mod/build/deobfuscation/roundtrip-agent-config-v4'
Add-DirectoryEvidence $config
$compile=E "$config/trial-03-adapted.json"; Add-Compile $compile
$strict=E "$config/strict-final-all-seven.json"; $cv=E "$config/namespace-view-summary.json"
foreach($c in @((J $strict.path).results|Where-Object status -CEQ MATCH)) {
    $e=$c.entry; $raw=R "$configBuild/trial-03-adapted/coordinator/classes/$e"; $final=R "$configBuild/pruned-classes/$e" $c.recompiled_sha256
    $stages=@(
        (Namespace-Stage $e $raw.path "$configBuild/restored/classes/$e" "$config/type-restoration-summary.json" "$config/type-restoration-audit.jsonl")
        (Name-Stage $e "$configBuild/restored/classes/$e" "$configBuild/named-classes/$e" "$config/names-audit.json" "$config/names-recovery.tsv")
        (Prune-Stage $e "$configBuild/named-classes/$e" $final.path "$config/pruning.json")
    )
    $r=New-Row $e 'adapted' $compile $strict $raw $final $stages @($cv,$adaptedRef)
    $r.compileView=[ordered]@{evidence=$cv;jar=(R "$configBuild/namespace-view/view.jar");copied=$false;externalDerivedFromOriginal=$true}
    $classes.Add($r)
}

# Render marker contracts: inverse type serialization and identity name stage;
# the rejected frame pass did not publish classes and is not in this chain.
$render='decompiled/roundtrip-candidates/render-input-v4/evidence'; $renderBuild='fabric-mod/build/deobfuscation/roundtrip-agent-render-input-v4/experiment-03'
Add-DirectoryEvidence $render
$compile=E "$render/experiment-03-source-compile-command.json"; Add-Compile $compile
$strict=E "$render/experiment-03-named-strict.json"; $cv=E "$render/namespace-view-summary.json"
$nameCommand=J "$render/experiment-03-restore-method-names-command.json"
$nameToolIndex=@($nameCommand.arguments).IndexOf('RestoreSyntheticMethodNames'); $nameMap=$nameCommand.arguments[$nameToolIndex+2]
foreach($c in @((J $strict.path).results|Where-Object status -CEQ MATCH)) {
    $e=$c.entry; $raw=R "$renderBuild/classes/$e"; $final=R "$renderBuild/named-classes/$e" $c.recompiled_sha256
    $stages=@(
        (Namespace-Stage $e $raw.path "$renderBuild/restored/classes/$e" "$render/inverse-type-summary.json" "$render/inverse-type-audit.jsonl")
        (Name-Stage $e "$renderBuild/restored/classes/$e" $final.path "$render/method-restoration-audit.json" $nameMap)
    )
    $r=New-Row $e 'adapted' $compile $strict $raw $final $stages @($cv,$adaptedRef)
    $r.compileView=[ordered]@{evidence=$cv;jar=(R 'fabric-mod/build/deobfuscation/roundtrip-agent-render-input-v4/namespace-view/view.jar');copied=$false;externalDerivedFromOriginal=$true}
    $classes.Add($r)
}

# Event debug implementation: authentic prior successful compilation carried once.
$events='decompiled/roundtrip-candidates/events-v4/evidence/proof-01'; $eventsBuild='fabric-mod/build/deobfuscation/roundtrip-agent-events-v4'
Add-DirectoryEvidence $events
$compile=E "$events/saved-debug-compiler-report.json"; Add-Compile $compile
$strict=E "$events/debug-frames-pruned-strict.json"; $carry=E "$events/saved-debug-import.json"
foreach($c in @((J $strict.path).results|Where-Object { $_.status -ceq 'MATCH' -and $_.entry -cnotin $classes.entry })) {
    $e=$c.entry; $raw=R "$eventsBuild/saved-debug-input/classes/$e"; $final=R "$eventsBuild/debug-frames-pruned/$e" $c.recompiled_sha256
    $t=Prune-Stage $e $raw.path $final.path "$events/debug-frames-report.json"
    $classes.Add((New-Row $e 'adapted' $compile $strict $raw $final @($t) @($carry,$adaptedRef)))
}
# Event enum nested in ungenerated dispatcher: exact sources-array input evidence,
# enclosing javac exit 4, both emitted nested outputs retained in full reports.
$compile=E "$events/02-adapted-eventbus-inputs.json"
$authentic=J $compile.path; Add-InputRecords $authentic.dependencies $compile
$receipt=E "$events/02-adapted-eventbus-compilation.json"; $cmd=E "$events/02-adapted-eventbus-compile-command.json"
$strict=E "$events/02-frames-pruned-strict.json"; $cv=E "$events/namespace-view-summary.json"
foreach($c in @((J $strict.path).results|Where-Object status -CEQ MATCH)) {
    $e=$c.entry; $raw=R "$eventsBuild/02-adapted-eventbus/classes/$e"; $final=R "$eventsBuild/02-frames-pruned/$e" $c.recompiled_sha256
    $stages=@(
        (Namespace-Stage $e $raw.path "$eventsBuild/02-types-restored/classes/$e" "$events/namespace-restore-summary.json" "$events/namespace-restore-audit.jsonl")
        (Prune-Stage $e "$eventsBuild/02-types-restored/classes/$e" $final.path "$events/frames-report.json")
    )
    $r=New-Row $e 'adapted' $compile $strict $raw $final $stages @($receipt,$cmd,$cv,$adaptedRef) 'authentic-events-sources-array'
    $r.compileReceipt=$receipt
    $r.compileView=[ordered]@{evidence=$cv;jar=(R "$eventsBuild/namespace-view/view.jar");copied=$false;externalDerivedFromOriginal=$true}
    $classes.Add($r)
}
Vsb-Require ($classes.Count -eq 178 -and @($classes|Where-Object pipeline -CEQ adapted).Count -eq 23) 'actual source selection is not 155+23'

# Retain explicit baseline alternatives and no-replay historical command pointers.
foreach($p in @("$own/README.md","fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v5.md")) { [void](F (R $p) 'documentation') }
foreach($p in @("$own/Prepare-VerifiedSelectionV5.ps1","$own/MaterializeVerifiedSourcesV5.ps1","$own/Test-VerifiedBundleV5.ps1","$own/Audit-VerifiedBundleV5.ps1")) { [void](F (R $p) 'tool') }
Vsb-NewJson (Join-Path $RepoRoot "$own/historical-commands.json") ([ordered]@{schema='verified-source-historical-command-pointers-v5';executedHere=$false;compilations=0;oracleInvocations=0;commands=@($script:commands)})
[void](F (R "$own/historical-commands.json") 'command')
$selection=[ordered]@{
    schema='verified-source-selection-v5';originalJar=$original;baselines=@($ordinaryRef,$adaptedRef,$priorRef);protectedInputs=@($oracle,$oldMaterializer)
    scope=[ordered]@{ordinaryClasses=155;adaptedClasses=23;wholeClientBuild=$false;restIncomplete=$true;runtimeEquivalence=$false;sourceTextIdentity=$false;concurrentV5AdditionsExcluded=$true;omittedBaselineEntries=@();sourceUnitPresenceDoesNotProveUnselectedOwnersOrSiblings=$true}
    classes=@($classes|Sort-Object entry -CaseSensitive);files=@($script:files.Values|Sort-Object destination -CaseSensitive)
    originalJarExternalOnly=$true;allClassStagesExternalOnly=$true;lookupViewJarsExternalOnly=$true
    commandsLimit='Historical exact commands only; absolute machine paths require explicit remapping. Inputs of partially passing batches may name unselected Java sources. No standalone portable recompilation claim.'
    ownershipPolicy='Exact authentic compiler input path+SHA; lexically declared package/top-level owner; generated this_class; nested/anonymous suffix ownership; SourceFile checked when present. No prefix inference.'
}
Vsb-NewJson (Join-Path $RepoRoot "$own/selection.json") $selection
Vsb-NewJson (Join-Path $RepoRoot "$own/protected-inputs-before.json") ([ordered]@{schema='verified-source-protected-before-v5';files=@(foreach($p in @($script:tracked.Keys|Sort-Object -CaseSensitive)){[ordered]@{path=$p;sha256=$script:tracked[$p]}})})
[ordered]@{status='SELECTION_PREPARED';ordinary=155;adapted=23;sourceUnits=@($selection.files|Where-Object role -CEQ source).Count;files=$selection.files.Count;selectionSha256=(Vsb-Hash (Join-Path $RepoRoot "$own/selection.json"))}|ConvertTo-Json
