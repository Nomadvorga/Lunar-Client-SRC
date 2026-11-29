param(
    [Parameter(Mandatory=$true)][ValidateSet('Prepare','Analyze','Seal')][string]$Mode,
    [ValidatePattern('^[a-z0-9-]+$')][string]$Attempt='01'
)
$ErrorActionPreference='Stop'
Set-StrictMode -Version Latest
$repo=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$scope='decompiled/roundtrip-candidates/coordinates-v6'
$doc='fabric-mod/docs/deobfuscation/roundtrip/coordinates-v6.md'
$ev="$scope/evidence"
$v3='decompiled/roundtrip-candidates/coordinates-v3'
$v5='decompiled/roundtrip-candidates/coordinates-v5'
$tools='fabric-mod/tools/deobfuscation'
$prefix='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/'
$generic='OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$member='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$owner='CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$base='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC'
$ordinaryPath='decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'
$manualPath='decompiled/roundtrip-candidates/ordinary-cycle-index-v5/manual-ordinary-index.json'
$adaptedPath='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json'
function Abs([string]$p){ if([IO.Path]::IsPathRooted($p)){return [IO.Path]::GetFullPath($p)}; return [IO.Path]::GetFullPath((Join-Path $repo $p)) }
function Relative([string]$p){return [IO.Path]::GetRelativePath($repo,(Abs $p)).Replace('\','/')}
function Hash([string]$p){return (Get-FileHash -LiteralPath (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function Pin([string]$p){return [ordered]@{path=(Relative $p);sha256=(Hash $p);bytes=(Get-Item -LiteralPath (Abs $p)).Length}}
function BytesHash([byte[]]$bytes){return [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()}
function Json([string]$p,$data){
    $absolute=Abs $p
    if(Test-Path -LiteralPath $absolute){throw "Refusing to replace existing output: $p"}
    [IO.Directory]::CreateDirectory((Split-Path $absolute))|Out-Null
    [IO.File]::WriteAllText($absolute,($data|ConvertTo-Json -Depth 100)+"`n",[Text.UTF8Encoding]::new($false))
}
function ReadJson([string]$p){return Get-Content -LiteralPath (Abs $p) -Raw|ConvertFrom-Json}
function Require([bool]$condition,[string]$message){if(-not $condition){throw $message}}
function CheckProtected(){
    $prior=ReadJson "$ev/protected-before.json"
    $records=@(foreach($record in $prior.records){
        $now=Pin $record.path
        Require ($record.sha256 -ceq $now.sha256 -and $record.bytes -eq $now.bytes) "Protected input drift: $($record.path)"
        [ordered]@{path=$record.path;beforeSha256=$record.sha256;afterSha256=$now.sha256;bytes=$now.bytes;equal=$true}
    })
    return ,$records
}

# Strictly bounded byte reader for this audit only. It is not the strict oracle,
# does not write classes, and never interprets instructions or loads target types.
class ByteCursor {
    [byte[]]$Bytes
    [int]$Position=0
    ByteCursor([byte[]]$bytes){$this.Bytes=$bytes}
    [byte[]] Take([int]$count){
        if($count -lt 0 -or $count -gt $this.Bytes.Length-$this.Position){throw 'Truncated class input'}
        $out=[byte[]]::new($count)
        [Array]::Copy($this.Bytes,$this.Position,$out,0,$count)
        $this.Position+=$count
        return $out
    }
    [int] U1(){return [int]$this.Take(1)[0]}
    [int] U2(){ $b=$this.Take(2);return ([int]$b[0]*256+[int]$b[1]) }
    [long] U4(){ $b=$this.Take(4);return ([long]$b[0]*16777216+[long]$b[1]*65536+[long]$b[2]*256+[long]$b[3]) }
}
function PoolUtf($pool,[int]$index){
    Require ($index -gt 0 -and $index -lt $pool.Length -and $pool[$index].tag -eq 1) 'Expected Utf8 constant'
    # Every identity consumed by this bounded audit is ASCII, hence also MUTF-8.
    $bytes=$pool[$index].bytes
    Require (@($bytes|Where-Object {$_ -gt 127 -or $_ -eq 0}).Count -eq 0) 'Non-ASCII identity outside bounded audit scope'
    return [Text.Encoding]::ASCII.GetString($bytes)
}
function PoolClass($pool,[int]$index){
    Require ($index -gt 0 -and $index -lt $pool.Length -and $pool[$index].tag -eq 7) 'Expected Class constant'
    return PoolUtf $pool $pool[$index].a
}
function Attributes([ByteCursor]$reader,$pool){
    $attrs=[Collections.Generic.List[object]]::new()
    $count=$reader.U2()
    for($n=0;$n -lt $count;$n++){
        $name=PoolUtf $pool $reader.U2()
        $length=$reader.U4()
        Require ($length -le 8388608) 'Attribute exceeds audit bound'
        $offset=$reader.Position
        $data=$reader.Take([int]$length)
        $attrs.Add([pscustomobject]@{name=$name;offset=$offset;length=$length;data=$data})
    }
    return ,$attrs.ToArray()
}
function ParseClass([byte[]]$bytes){
    Require ($bytes.Length -le 8388608) 'Class exceeds audit bound'
    $r=[ByteCursor]::new($bytes)
    Require ($r.U4() -eq 3405691582) 'Invalid class magic'
    $minor=$r.U2();$major=$r.U2();$count=$r.U2()
    $pool=[object[]]::new($count)
    for($i=1;$i -lt $count;$i++){
        $tag=$r.U1()
        switch($tag){
            1 {$pool[$i]=@{tag=$tag;bytes=$r.Take($r.U2())}}
            {$_ -in 3,4} {$null=$r.Take(4);$pool[$i]=@{tag=$tag}}
            {$_ -in 5,6} {$null=$r.Take(8);$pool[$i]=@{tag=$tag};$i++}
            {$_ -in 7,8,16,19,20} {$pool[$i]=@{tag=$tag;a=$r.U2()}}
            {$_ -in 9,10,11,12,17,18} {$pool[$i]=@{tag=$tag;a=$r.U2();b=$r.U2()}}
            15 {$pool[$i]=@{tag=$tag;a=$r.U1();b=$r.U2()}}
            default {throw "Unsupported constant tag $tag"}
        }
    }
    $access=$r.U2();$thisClass=PoolClass $pool $r.U2();$superIndex=$r.U2()
    $super=if($superIndex){PoolClass $pool $superIndex}else{$null}
    $interfaces=$r.U2();$null=$r.Take(2*$interfaces)
    $fields=$r.U2()
    for($i=0;$i -lt $fields;$i++){$null=$r.Take(6);$null=Attributes $r $pool}
    $methods=[Collections.Generic.List[object]]::new()
    $methodCount=$r.U2()
    for($i=0;$i -lt $methodCount;$i++){
        $flags=$r.U2();$name=PoolUtf $pool $r.U2();$descriptor=PoolUtf $pool $r.U2()
        $attrs=Attributes $r $pool
        $methods.Add([pscustomobject]@{name=$name;descriptor=$descriptor;access=$flags;accessHex=('{0:x4}' -f $flags);attributes=$attrs})
    }
    $attrs=Attributes $r $pool
    Require ($r.Position -eq $bytes.Length) 'Trailing class bytes'
    return [pscustomobject]@{name=$thisClass;superName=$super;access=$access;major=$major;minor=$minor;pool=$pool;methods=$methods.ToArray();attributes=$attrs}
}
function Method($parsed,[string]$name,[string]$descriptor){
    $found=@($parsed.methods|Where-Object {$_.name -ceq $name -and $_.descriptor -ceq $descriptor})
    Require ($found.Count -eq 1) "Missing or ambiguous method: $name$descriptor"
    return $found[0]
}
function Code($method){
    $found=@($method.attributes|Where-Object name -CEQ 'Code')
    Require ($found.Count -eq 1) 'Expected one Code attribute'
    $r=[ByteCursor]::new($found[0].data)
    $maxStack=$r.U2();$maxLocals=$r.U2();$length=$r.U4()
    $code=$r.Take([int]$length)
    return [pscustomobject]@{maxStack=$maxStack;maxLocals=$maxLocals;code=$code;codeOffset=($found[0].offset+8);codeSha256=(BytesHash $code);codeHex=[Convert]::ToHexString($code).ToLowerInvariant()}
}
function MethodSummary($method){
    return [ordered]@{name=$method.name;descriptor=$method.descriptor;accessHex=$method.accessHex;synthetic=(($method.access -band 0x1000) -ne 0);bridge=(($method.access -band 0x0040) -ne 0);attributes=@($method.attributes|ForEach-Object {[ordered]@{name=$_.name;offset=$_.offset;length=$_.length;sha256=(BytesHash $_.data)}})}
}
function MethodRef($pool,[int]$index){
    Require ($index -gt 0 -and $index -lt $pool.Length -and $pool[$index].tag -eq 10) 'Expected exact invokevirtual Methodref'
    $ref=$pool[$index];$nat=$pool[$ref.b]
    Require ($nat.tag -eq 12) 'Expected NameAndType'
    return [ordered]@{owner=(PoolClass $pool $ref.a);name=(PoolUtf $pool $nat.a);descriptor=(PoolUtf $pool $nat.b)}
}
function ForwarderShape([int]$flags,[string]$name,[string]$descriptor,$target){
    return ($flags -eq 0x1001 -and $name -ceq 'RHOIROOICIIRHHIHICCHOCCHIOHROO' -and $descriptor -ceq '(Z)Ljava/lang/Object;' -and $target.name -ceq 'ORHCIRRHIIIOHOCOOIOIRORIOCCICR' -and $target.descriptor -ceq '(Z)Ljava/lang/String;')
}

$commandId=($Mode.ToLowerInvariant()+'-'+$Attempt)
$commandPath="$ev/commands/$commandId-command.json"
$resultPath="$ev/commands/$commandId-result.json"
$receiptExists=Test-Path -LiteralPath (Abs $commandPath)
Require (-not $receiptExists) 'Invocation already exists; inspect it rather than replaying'
$exe=(Get-Process -Id $PID).Path
$inputPins=@((Pin $PSCommandPath))
if($Mode -ne 'Prepare'){$inputPins+=Pin "$ev/protected-before.json"}
Json $commandPath ([ordered]@{schema='coordinates-v6-command-v1';workingDirectory='.';executable=[ordered]@{fileName=[IO.Path]::GetFileName($exe);sha256=(Hash $exe)};arguments=@('-NoProfile','-File',"$scope/audit.ps1",'-Mode',$Mode,'-Attempt',$Attempt);inputs=$inputPins;targetClassesLoaded=$false;targetCompilerInvocation=$false;oracleInvocation=$false})
$started=[Diagnostics.Stopwatch]::StartNew()
try {
    if($Mode -eq 'Prepare'){
        $protected=@('lunar-original.jar',"$tools/RecoveredClassVerifier.java", "$tools/CompilationNamespaceView.java", "$tools/RestoreSyntheticMethodNames.java", "$tools/RestoreCapturedFieldNames.java", "$tools/PruneDeadFrameLocals.java", "$tools/OriginalSourceCompiler.java", "$tools/roundtrip-batches/coordinates-v3.json", 'decompiled/roundtrip-candidates/cycle-v6-coordination/README.md', 'fabric-mod/docs/deobfuscation/roundtrip/FIFTH-CYCLE.md', 'fabric-mod/docs/deobfuscation/roundtrip/coordinates-v5.md', 'docs/deobfuscation/roundtrip/coordinates-v4.md', 'fabric-mod/docs/deobfuscation/roundtrip/coordinates-v3.md', $ordinaryPath,$manualPath,$adaptedPath, 'decompiled/render-hud-world/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC.java')
        foreach($oldScope in @('coordinates-v2','coordinates-v3','coordinates-v4','coordinates-v5')){
            $protected+=@(Get-ChildItem -LiteralPath (Abs "decompiled/roundtrip-candidates/$oldScope") -Recurse -File|ForEach-Object FullName)
        }
        $records=@($protected|ForEach-Object {Relative $_}|Sort-Object -Unique|ForEach-Object {Pin $_})
        Require ((Hash 'lunar-original.jar') -ceq '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441') 'Original JAR pin mismatch'
        Require ((Hash "$tools/RecoveredClassVerifier.java") -ceq 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991') 'Strict verifier pin mismatch'
        Json "$ev/protected-before.json" ([ordered]@{schema='coordinates-v6-protected-before-v1';count=$records.Count;records=$records})
        Json "$ev/environment-probes.json" ([ordered]@{schema='coordinates-v6-probes-v1';probes=@([ordered]@{command="Get-Command python, py -ErrorAction SilentlyContinue | Select-Object Name, Source; Test-Path -LiteralPath 'decompiled/roundtrip-candidates/coordinates-v6'; Test-Path -LiteralPath 'fabric-mod/docs/deobfuscation/roundtrip/coordinates-v6.md'";exit=0;result='Store execution aliases found; both owned output paths absent before first write';rawExternalTranscriptRetained=$false},[ordered]@{command='python -c "import sys; print(sys.version); print(sys.executable)"';exit=1;stdout='Python was not found; run without arguments to install from the Microsoft Store, or disable this shortcut from Settings > Apps > Advanced app settings > App execution aliases.';result='No Python execution, no installation, no target compilation; use installed PowerShell/.NET byte reader';receiptKind='verbatim text from client tool result; no original stdout file was produced'});sourceOrToolCompilationCount=0;networkOrInstallCount=0})
        $outcome=[ordered]@{prepared=$true;protectedCount=$records.Count}
    } elseif($Mode -eq 'Analyze'){
        $checks=CheckProtected
        $allocated=ReadJson "$v5/evidence/allocated-nine.json"
        $remaining=@($allocated.originals|Where-Object {-not $_.newAdapted})
        Require ($remaining.Count -eq 6) 'Expected six remaining Coordinates identities'
        $oldIdentities=ReadJson "$v3/evidence/original/class-identities.json"
        $originalZip=[IO.Compression.ZipFile]::OpenRead((Abs 'lunar-original.jar'))
        try {
            $names=@($originalZip.Entries|ForEach-Object FullName)
            Require (@($names|Group-Object -CaseSensitive|Where-Object Count -GT 1).Count -eq 0) 'Duplicate archive entries'
            $parsed=@{};$originalRecords=@()
            foreach($item in $remaining){
                $entry=$originalZip.GetEntry($item.entry)
                Require ($null -ne $entry -and $entry.Length -le 8388608) 'Original entry missing or oversized'
                $stream=$entry.Open();$memory=[IO.MemoryStream]::new()
                try{$stream.CopyTo($memory);$bytes=$memory.ToArray()}finally{$stream.Dispose();$memory.Dispose()}
                Require ((BytesHash $bytes) -ceq $item.originalSha256) 'Remaining original identity drift'
                $class=ParseClass $bytes
                Require (($class.name+'.class') -ceq $item.entry) 'Original entry/owner mismatch'
                $parsed[$class.name]=$class
                $originalRecords+=[ordered]@{entry=$item.entry;sha256=(BytesHash $bytes);bytes=$bytes.Length;accessHex=('{0:x4}' -f $class.access);superName=$class.superName;methodCount=$class.methods.Count;methodTypeAnnotationOwners=@($class.methods|Where-Object {@($_.attributes|Where-Object name -CEQ 'RuntimeInvisibleTypeAnnotations').Count -gt 0}|ForEach-Object {[ordered]@{name=$_.name;descriptor=$_.descriptor}})}
            }
            $baseEntry=$originalZip.GetEntry($base+'.class')
            Require ($null -ne $baseEntry -and $baseEntry.Length -le 8388608) 'Superclass original unavailable'
            $stream=$baseEntry.Open();$memory=[IO.MemoryStream]::new()
            try{$stream.CopyTo($memory);$baseBytes=$memory.ToArray()}finally{$stream.Dispose();$memory.Dispose()}
            $baseParsed=ParseClass $baseBytes
            Require ($baseParsed.name -ceq $base) 'Superclass entry/owner mismatch'
            $abstract=Method $baseParsed 'RHOIROOICIIRHHIHICCHOCCHIOHROO' '(Z)Ljava/lang/Object;'
            Require (($abstract.access -band 0x0400) -ne 0) 'Superclass target must be abstract'
            $sigAttrs=@($abstract.attributes|Where-Object name -CEQ 'Signature')
            Require ($sigAttrs.Count -eq 1 -and $sigAttrs[0].length -eq 2) 'Superclass generic method Signature missing'
            $sigCursor=[ByteCursor]::new($sigAttrs[0].data);$methodSignature=PoolUtf $baseParsed.pool $sigCursor.U2()
            Require ($methodSignature -ceq '(Z)TT;') 'Superclass generic method signature differs'
            $renderer=$parsed[$prefix+$generic+'$'+$member]
            $stringMethod=Method $renderer 'ORHCIRRHIIIOHOCOOIOIRORIOCCICR' '(Z)Ljava/lang/String;'
            $forwarder=Method $renderer 'RHOIROOICIIRHHIHICCHOCCHIOHROO' '(Z)Ljava/lang/Object;'
            $stringCode=Code $stringMethod;$forwardCode=Code $forwarder
            Require ($stringMethod.access -eq 1 -and $stringCode.codeHex -ceq '01b0') 'Unexpected original String implementation'
            $forwardBytes=$forwardCode.code
            Require ($forwardBytes.Length -eq 6 -and $forwardBytes[0] -eq 0x2a -and $forwardBytes[1] -eq 0x1b -and $forwardBytes[2] -eq 0xb6 -and $forwardBytes[5] -eq 0xb0) 'Unexpected Object forwarding instruction shape'
            $refIndex=[int]$forwardBytes[3]*256+[int]$forwardBytes[4]
            $target=MethodRef $renderer.pool $refIndex
            Require ($target.owner -ceq $renderer.name) 'Forwarder target owner differs'
            Require (ForwarderShape $forwarder.access $forwarder.name $forwarder.descriptor $target) 'Original forwarder fact mismatch'
            $signatureAttrs=@($renderer.attributes|Where-Object name -CEQ 'Signature')
            Require ($signatureAttrs.Count -eq 1 -and $signatureAttrs[0].length -eq 2) 'Renderer class generic Signature missing'
            $sigCursor=[ByteCursor]::new($signatureAttrs[0].data);$rendererSignature=PoolUtf $renderer.pool $sigCursor.U2()
            Require ($rendererSignature -ceq ('L'+$base+'<Ljava/lang/String;>;')) 'Renderer does not specialize superclass to String'
            $controls=@()
            foreach($control in @(@{name='bad-magic';bytes=[byte[]]@(0,0,0,0)},@{name='truncated-class';bytes=[byte[]]@(202,254,186,190,0)})){
                $rejected=$false
                try{$null=ParseClass $control.bytes}catch{$rejected=$true}
                Require $rejected "Negative parser control accepted: $($control.name)"
                $controls+=[ordered]@{name=$control.name;expected='REJECT';actual='REJECT';syntheticBytesOnly=$true}
            }
            foreach($flags in @(0x1041,0x0001)){
                Require (-not (ForwarderShape $flags $forwarder.name $forwarder.descriptor $target)) 'Incorrect flags accepted'
                $controls+=[ordered]@{name=('wrong-forwarder-flags-{0:x4}' -f $flags);expected='REJECT';actual='REJECT';syntheticTupleOnly=$true}
            }
            $wrongTarget=@{name=$forwarder.name;descriptor='(Z)Ljava/lang/String;'}
            Require (-not (ForwarderShape $forwarder.access $forwarder.name $forwarder.descriptor $wrongTarget)) 'Wrong target name accepted'
            $controls+=[ordered]@{name='same-name-forwarder-target';expected='REJECT';actual='REJECT';syntheticTupleOnly=$true}
            Json "$ev/original-byte-audit.json" ([ordered]@{schema='coordinates-v6-read-only-byte-audit-v1';archive=(Pin 'lunar-original.jar');tool=(Pin $PSCommandPath);boundedAuditNotStrictOracle=$true;remainingClasses=$originalRecords;superclass=[ordered]@{entry=($base+'.class');sha256=(BytesHash $baseBytes);bytes=$baseBytes.Length;method=(MethodSummary $abstract);methodSignature=$methodSignature;dependencyOnly=$true};renderer=[ordered]@{entry=($renderer.name+'.class');classSignature=$rendererSignature;stringMethod=(MethodSummary $stringMethod);stringCode=$stringCode;objectForwarder=(MethodSummary $forwarder);forwarderCode=$forwardCode;invokevirtualConstantPoolIndex=$refIndex;target=$target};negativeControls=$controls;conclusions=@('Original forwarder is public synthetic 0x1001, not ACC_BRIDGE 0x1041.','Original String implementation and Object forwarder have different names.','Superclass abstract generic method has the Object descriptor and (Z)TT; signature; renderer specializes it to String.','Removing the explicit Object forwarder does not make the differently named String method override the superclass method.','Raw/Object specialization changes the original generic representation and is not a complete-source proof under unchanged permitted transformations.');targetClassesLoaded=$false;classesWritten=0;originalCodeOrFramesCopiedToCandidates=$false})
        } finally {$originalZip.Dispose()}
        $ordinary=ReadJson $ordinaryPath;$adapted=ReadJson $adaptedPath
        $ordinaryEntries=@($ordinary.ordinary_entries);$adaptedEntries=@($adapted.cumulative_adapted_entries)
        Require ($ordinaryEntries.Count -eq 192 -and @($ordinaryEntries|Sort-Object -Unique -CaseSensitive).Count -eq 192) 'Ordinary 192 baseline changed'
        Require ($adaptedEntries.Count -eq 41 -and @($adaptedEntries|Sort-Object -Unique -CaseSensitive).Count -eq 41) 'Adapted 41 baseline changed'
        Require (@($adaptedEntries|Where-Object {$_ -cin $ordinaryEntries}).Count -eq 0) 'Frozen ordinary/adapted overlap'
        $historical=ReadJson "$v5/evidence/unsupported-originals-carried.json"
        Require ((Hash $historical.sourceReport.path) -ceq $historical.sourceReport.sha256) 'Historical unsupported source report changed'
        $remainingStatuses=@(foreach($item in $remaining){
            Require ($item.entry -cnotin $ordinaryEntries -and $item.entry -cnotin $adaptedEntries) 'Remaining target is already accepted'
            $unsupported=@($historical.results|Where-Object entry -CEQ $item.entry)
            $unit=if($item.entry.StartsWith($prefix+$generic,[StringComparison]::Ordinal)){'generic-complete-four-class-unit'}else{'owner-complete-two-class-unit'}
            $status=if($unsupported.Count){'UNRESOLVED_UNSUPPORTED_ORIGINAL_METADATA_NO_RETRY'}elseif($unit -ceq 'generic-complete-four-class-unit'){'UNRESOLVED_COMPLETE_SOURCE_REPRESENTATION_NOT_ESTABLISHED'}else{'UNRESOLVED_ENCLOSING_OWNER_METADATA_BLOCKED_NO_ISOLATED_PROMOTION'}
            [ordered]@{entry=$item.entry;originalSha256=$item.originalSha256;unit=$unit;disposition=$status;strictMeasurementThisCycle=$false;newOrdinary=$false;newAdapted=$false;entireUnitProven=$false;individualClassProvenThisCycle=$false;historicalStatus=$item.status}
        })
        $direction='CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
        $accepted=@($prefix+$direction+'.class';$prefix+$direction+'$1.class';$prefix+$direction+'$'+$member+'.class';$prefix+$member+'.class';$prefix+$member+'$1.class';$prefix+$member+'$'+$member+'.class')
        Require ($accepted.Count -eq 6) 'Accepted Coordinates selection size differs'
        foreach($entry in $accepted){Require ($entry -cin $adaptedEntries) 'Accepted Coordinates identity missing from adapted baseline'}
        Json "$ev/dispositions-and-dedup.json" ([ordered]@{schema='coordinates-v6-dispositions-v1';ordinaryBaseline=(Pin $ordinaryPath);manualOrdinaryBaseline=(Pin $manualPath);adaptedBaseline=(Pin $adaptedPath);ordinaryCount=192;adaptedCount=41;unionCount=233;baselineOverlap=0;excludedAcceptedEntries=$accepted;excludedAcceptedPipelinesReplayed=0;remaining=$remainingStatuses;newOrdinaryEntries=@();newAdaptedEntries=@();newOrdinaryCount=0;newAdaptedCount=0;newEntireSourceUnits=0;newIndividualClassMatches=0;newStrictReports=@()})
        $failurePaths=@('compiler-arguments.json','compiler-worker.args','failure-basis.json','result.json','source-change.json','source-compile-command.json','source-compile-result.json','source-compile-stderr.log','source-compile-stdout.log','source-unified.diff','source.diff')|ForEach-Object {"$v5/evidence/trial-03-generic/$_"}
        $failureSource=@(Get-ChildItem -LiteralPath (Abs "$v5/sources/trial-03-generic") -Recurse -File)
        Require ($failureSource.Count -eq 1) 'Unexpected failed source closure'
        $compilerResult=ReadJson "$v5/evidence/trial-03-generic/source-compile-result.json"
        Require ($compilerResult.exit -eq 1) 'Historical compiler failure missing'
        $diagnostics=[IO.File]::ReadAllText((Abs "$v5/evidence/trial-03-generic/source-compile-stderr.log"))
        Require ($diagnostics -match '40 errors' -and ([regex]::Matches($diagnostics,': error:')).Count -eq 40) 'Historical failure scope differs'
        Json "$ev/historical-carry-no-replay.json" ([ordered]@{schema='coordinates-v6-historical-carry-v1';oldCompilerInvocationsReplayed=0;oldOracleInvocationsReplayed=0;oldTransformsReplayed=0;oldJavapInvocationsReplayed=0;failedGenericScope=[ordered]@{completeSource=(Pin $failureSource[0].FullName);exit=1;diagnosticCount=40;emitted=0;exactFailureChain=@($failurePaths|ForEach-Object {Pin $_});copiedOrReconstructed=$false;allHistoricalDiagnosticsRetainedAtSealedPaths=$true};unsupportedSource=(Pin "$v5/evidence/unsupported-originals-carried.json");unsupportedExactReport=(Pin $historical.sourceReport.path);unsupportedOriginals=$historical.results;historicalEvidenceIsNotNewMeasurement=$true;priorAcceptedV4andV5Recompiled=$false})
        Json "$ev/hypothesis-gate.json" ([ordered]@{schema='coordinates-v6-hypothesis-gate-v1';newSourceChanges=@();newCandidateSources=@();compilerInputs=@();dependencyInputs=@();newHypothesisQualifiedForCompilation=$false;maximumTargetCompilations=3;actualTargetCompilations=0;maximumAdditionalFinalPassingCompleteSubset=1;actualFinalSubsetCompilations=0;checks=@([ordered]@{hypothesis='Remove explicit Object forwarder and let javac infer the bridge';decision='REJECT_PRIOR_UNVALIDATED';evidence='original-byte-audit.json';reason='Different method names; original forwarder lacks ACC_BRIDGE. No source override of the real abstract method follows.'},[ordered]@{hypothesis='Rename String source method to superclass abstract method';decision='REJECT_UNSUPPORTED_INVERSE';reason='Would change the nonsynthetic String method name and compiler bridge flags. Existing method-name tool requires exact synthetic access; namespace tool changes no method names.'},[ordered]@{hypothesis='Use raw superclass or Object specialization and explicit Object forwarder';decision='REJECT_NONCLOSING_REPRESENTATION';reason='Changes original String generic Signature and method access flags; no permitted existing inverse establishes the original complete unit.'},[ordered]@{hypothesis='Repair package-prefix exclusions and lexical owner references alone';decision='INSUFFICIENT_FOR_NEW_COMPLETE_GENERIC_TRIAL';reason='Known v5 lookup failures are genuine but fixing them does not establish the renderer generic/forwarder representation. No namespace or compile replay.'},[ordered]@{hypothesis='Recompile metadata-blocked Coordinates owner or generic renderer alone';decision='REJECT_METADATA_ONLY_RETRY';reason='Original RuntimeInvisibleTypeAnnotations remain unsupported by the unchanged strict oracle.'});toolConstraints=@([ordered]@{tool=(Pin "$tools/CompilationNamespaceView.java");sourceLines=@('23-28','98-139','223','254-275');constraint='Type aliases and bounded original dependency synthetic-visibility view only; candidate restoration changes no method names or access flags.'},[ordered]@{tool=(Pin "$tools/RestoreSyntheticMethodNames.java");sourceLines=@('10-16','98','132-141');constraint='Every mapped source must already be synthetic and access must equal the rule exactly; no access or bridge-bit edits.'});noUniversalImpossibilityClaim=$true;futureRequirement='A genuinely new original-bytecode-backed compiler/source representation within the permitted tool invariants, plus supported strict metadata handling for a complete renderer/owner proof.'})
        $outcome=[ordered]@{remainingClasses=6;sourceUnits=2;newOrdinary=0;newAdapted=0;targetCompilations=0;oracleInvocations=0;protectedCompared=$checks.Count;negativeControls=5}
    } else {
        $checks=CheckProtected
        Require (Test-Path -LiteralPath (Abs $doc)) 'Matching Fabric documentation must exist before terminal seal'
        Require (Test-Path -LiteralPath (Abs "$scope/RESULT.md")) 'RESULT must exist before terminal seal'
        foreach($required in @('original-byte-audit.json','dispositions-and-dedup.json','historical-carry-no-replay.json','hypothesis-gate.json')){Require (Test-Path -LiteralPath (Abs "$ev/$required")) "Required evidence missing: $required"}
        Json "$scope/protected-hashes.json" ([ordered]@{schema='coordinates-v6-protected-hashes-v1';before=(Pin "$ev/protected-before.json");count=$checks.Count;allEqual=$true;records=$checks})
        $outcome=[ordered]@{protectedCompared=$checks.Count;allEqual=$true;terminalInventoryFollows=$true}
    }
    $started.Stop()
    Json $resultPath ([ordered]@{exit=0;milliseconds=$started.ElapsedMilliseconds;script=(Pin $PSCommandPath);outcome=$outcome;stdout='Completed; compact outcome returned by command';stderr='';targetCompilerInvocations=0;oracleInvocations=0})
    if($Mode -eq 'Seal'){
        $commands=@(Get-ChildItem -LiteralPath (Abs "$ev/commands") -File -Filter '*-command.json'|Sort-Object Name|ForEach-Object {Pin $_.FullName})
        $results=@(Get-ChildItem -LiteralPath (Abs "$ev/commands") -File -Filter '*-result.json'|Sort-Object Name|ForEach-Object {Pin $_.FullName})
        Require ($commands.Count -eq $results.Count) 'Unfinished command receipt exists'
        Json "$ev/invocations.json" ([ordered]@{schema='coordinates-v6-invocations-v1';commands=$commands;results=$results;preparatoryExternalProbes=(Pin "$ev/environment-probes.json");newTargetCompilations=0;finalPassingSubsetCompilations=0;toolCompilations=0;strictOracleInvocations=0;javapInvocations=0;namespaceTransforms=0;methodNameTransforms=0;frameTransforms=0;captureTransforms=0;emittedCandidateClasses=0;generatedNestedOrAnonymousClasses=0;classArchives=@();strictReports=@();sourceChanges=@();registeredManifest=$null;manifestNotNeededReason='No compiler trial or accepted source; optional manifest not registered';allFailedNewCompilerScopes=@();historicalFailureCarry=(Pin "$ev/historical-carry-no-replay.json")})
        $files=@(Get-ChildItem -LiteralPath (Abs $scope) -Recurse -File|Where-Object FullName -CNE (Abs "$scope/inventory.json")|ForEach-Object FullName)+@((Abs $doc))
        $records=@($files|Sort-Object -Unique|ForEach-Object {Pin $_})
        Json "$scope/inventory.json" ([ordered]@{schema='coordinates-v6-terminal-inventory-v1';selfExcluded=$true;count=$records.Count;registeredManifest=$null;matchingFabricDoc=$doc;allOwnedDurableArtifacts=$records})
        $inventory=ReadJson "$scope/inventory.json"
        foreach($record in $inventory.allOwnedDurableArtifacts){Require ((Hash $record.path) -ceq $record.sha256) "Terminal inventory readback failed: $($record.path)"}
        $outcome=[ordered]@{sealed=$true;inventory=(Pin "$scope/inventory.json");protectedCount=$checks.Count;allProtectedEqual=$true;artifacts=$records.Count;newOrdinary=0;newAdapted=0;targetCompilations=0}
    }
    $outcome|ConvertTo-Json -Depth 20
} catch {
    $started.Stop()
    if(-not (Test-Path -LiteralPath (Abs $resultPath))){Json $resultPath ([ordered]@{exit=1;milliseconds=$started.ElapsedMilliseconds;script=(Pin $PSCommandPath);error=$_.Exception.Message;position=$_.InvocationInfo.PositionMessage;targetCompilerInvocations=0;oracleInvocations=0;retryPolicy='Read affected outputs and use a distinct invocation id; never replay completed compiler/oracle work'})}
    throw
}
