$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$own=$PSScriptRoot;$ev=Join-Path $own 'evidence'
function Hash($p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save($o,$p) { $o | ConvertTo-Json -Depth 90 | Set-Content -LiteralPath $p -Encoding utf8NoBOM }
$pins=[Collections.Generic.List[object]]::new()
function Pin($rel,$role,$timing='before-substantive-read-by-this-stage') {
 $p=Join-Path $root $rel
 $record=@{path=$rel;sha256=(Hash $p);bytes=(Get-Item $p).Length;role=$role;timing=$timing;observed_utc=[DateTime]::UtcNow.ToString('o')}
 $pins.Add($record)
 $dir=Join-Path $ev 'assessment-pins';New-Item -ItemType Directory -Path $dir -Force | Out-Null
 Save $record (Join-Path $dir ('{0:D4}.json' -f $pins.Count))
 return $record
}
$reservationRel='decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'
$jarRel='lunar-original.jar';$oracleRel='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
foreach($p in @(@($reservationRel,'546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc'),@($jarRel,'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'),@($oracleRel,'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87'))) { $pin=Pin $p[0] 'required frozen input';if($pin.sha256 -ne $p[1]){throw 'Frozen input hash mismatch'} }
$null=Pin 'decompiled/roundtrip-candidates/cycle-v11-coordination/README.md' 'current instructions' 'after-orientation-read'
$null=Pin 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java' 'official runner inspected only, not invoked' 'after-orientation-read'
$null=Pin 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java' 'official lookup-only compiler worker inspected only, not invoked' 'after-orientation-read'
$null=Pin 'decompiled/roundtrip-candidates/apollo-options-v5/RESULT.md' 'known ComponentOrBuilder failure' 'after-prior-session-read'
$null=Pin 'decompiled/roundtrip-candidates/apollo-protobuf-v6/RESULT.md' 'known protobuf failure-family context' 'after-prior-session-read'
$null=Pin 'decompiled/roundtrip-candidates/apollo-protobuf-v6/evidence/implementation-hypothesis-review.json' 'prior absence of Exceptions witness; context only' 'after-prior-session-read'
$r=Get-Content -Raw (Join-Path $root $reservationRel)|ConvertFrom-Json -AsHashtable
$reserved=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach($e in $r.reserved_source_owner_roots){if(-not $reserved.Add([string]$e)){throw 'Duplicate reserved root'}}
if($reserved.Count -ne 517 -or @($r.admitted_entries).Count -ne 622 -or @($r.unadmitted_v10_proposal_entries).Count -ne 43){throw 'Reservation count mismatch'}
$rawRoot=(Resolve-Path (Join-Path $root 'decompiled/render-complete/raw')).Path
$files=@(Get-ChildItem -LiteralPath (Join-Path $rawRoot 'com/lunarclient/apollo/common') -Recurse -File -Filter '*.java')

# Static classfile parser. No class loading or compiler/oracle substitution.
function U1 { if($script:pos -ge $script:b.Length){throw 'Class EOF'};$v=$script:b[$script:pos];$script:pos++;return [int]$v }
function U2 { $a=U1;$c=U1;return (($a -shl 8) -bor $c) }
function U4 { $a=[long](U2);$c=[long](U2);return (($a -shl 16) -bor $c) }
function Skip([long]$n){if($n -lt 0 -or $script:pos+$n -gt $script:b.Length){throw 'Class bounds'};$script:pos+=$n}
function Attrs($location,[int]$count){
 for($i=0;$i -lt $count;$i++){
  $name=$script:utf[(U2)];$len=U4;$start=$script:pos
  $script:attributes.Add(@{location=$location;name=$name;length=$len;offset=$start})
  if($name -eq 'Code'){$null=U2;$null=U2;$codeLen=U4;Skip $codeLen;$exc=U2;Skip (8*$exc);$nested=U2;Attrs ($location+'/Code') $nested}else{Skip $len}
  if($script:pos -ne $start+$len){throw 'Attribute framing'}
 }
}
function ParseClass([byte[]]$data){
 $script:b=$data;$script:pos=0;$script:utf=@{};$script:classRefs=@{};$script:attributes=[Collections.Generic.List[object]]::new()
 if((U4) -ne 3405691582L){throw 'Class magic'};$minor=U2;$major=U2;$cpCount=U2
 for($c=1;$c -lt $cpCount;$c++){
  $tag=U1
  switch($tag){
   1 {$len=U2;$script:utf[$c]=[Text.Encoding]::UTF8.GetString($data,$script:pos,$len);Skip $len}
   7 {$script:classRefs[$c]=(U2)}
   {$_ -in 3,4}{Skip 4}
   {$_ -in 5,6}{Skip 8;$c++}
   {$_ -in 8,16,19,20}{Skip 2}
   {$_ -in 9,10,11,12,17,18}{Skip 4}
   15 {Skip 3}
   default {throw "Unknown constant tag $tag"}
  }
 }
 $flags=U2;$thisIndex=U2;$superIndex=U2;$thisName=$script:utf[$script:classRefs[$thisIndex]];$superName=if($superIndex){$script:utf[$script:classRefs[$superIndex]]}else{$null}
 $interfaces=U2;Skip (2*$interfaces)
 foreach($kind in @('field','method')){$n=U2;for($m=0;$m -lt $n;$m++){$null=U2;$name=$script:utf[(U2)];$desc=$script:utf[(U2)];$ac=U2;Attrs ($kind+'/'+$name+$desc) $ac}}
 $ac=U2;Attrs 'class' $ac;if($script:pos -ne $data.Length){throw 'Trailing class bytes'}
 return @{this=$thisName;super=$superName;major=$major;minor=$minor;flags=$flags;fully_framed=$true;attributes=@($script:attributes.ToArray());unsupported_type_annotations=@($script:attributes|Where-Object{$_.name -in @('RuntimeInvisibleTypeAnnotations','RuntimeVisibleTypeAnnotations')});exceptions_attributes=@($script:attributes|Where-Object{$_.name -eq 'Exceptions'})}
}
$jar=[IO.Compression.ZipFile]::OpenRead((Join-Path $root $jarRel))
$names=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach($e in $jar.Entries){if(-not $names.Add($e.FullName)){throw 'Exact duplicate archive entry'}}
$archive=Join-Path $ev 'outside-reservation-original-closures.zip'
$out=[IO.Compression.ZipFile]::Open($archive,[IO.Compression.ZipArchiveMode]::Create)
$rows=[Collections.Generic.List[object]]::new();$members=[Collections.Generic.List[object]]::new()
try{
 foreach($f in @($files|Sort-Object FullName)){
  $rel=$f.FullName.Substring($rawRoot.Length+1).Replace('\','/');$owner=$rel.Substring(0,$rel.Length-5)
  $rootMatch=@($reserved|Where-Object{$owner -ceq $_ -or $owner.StartsWith($_+'$',[StringComparison]::Ordinal)})|Select-Object -First 1
  if($null -ne $rootMatch){$rows.Add(@{unit=$rel;owner=$owner;disposition='EXCLUDED_RESERVED_OWNER_ROOT';reserved_root=$rootMatch;source_contents_read=$false});continue}
  $pin=Pin ('decompiled/render-complete/raw/'+$rel) 'nonreserved raw source' $(if($rel -eq 'com/lunarclient/apollo/common/v1/Uuid.java'){'after-orientation-content-read'}else{'before-substantive-source-read'})
  $text=Get-Content -Raw -LiteralPath $f.FullName
  $dest=Join-Path $own ('sources/'+$rel);New-Item -ItemType Directory -Path (Split-Path $dest) -Force|Out-Null;Copy-Item -LiteralPath $f.FullName -Destination $dest
  if((Hash $dest) -ne $pin.sha256){throw 'Raw source snapshot mismatch'}
  $closure=@($jar.Entries|Where-Object{$_.FullName -ceq ($owner+'.class') -or ($_.FullName.StartsWith($owner+'$',[StringComparison]::Ordinal) -and $_.FullName.EndsWith('.class',[StringComparison]::Ordinal))}|Sort-Object FullName)
  if(-not $closure.Count){throw 'Original owner missing'}
  $mr=@($jar.Entries|Where-Object{$_.FullName -cmatch '^META-INF/versions/[0-9]+/' -and ($_.FullName.EndsWith('/'+$owner+'.class',[StringComparison]::Ordinal) -or $_.FullName.Contains('/'+$owner+'$'))})
  if($mr.Count){throw 'Multi-release original owner requires separate selection'}
  $classes=@()
  foreach($entry in $closure){
   $s=$entry.Open();$ms=[IO.MemoryStream]::new();try{$s.CopyTo($ms);$data=$ms.ToArray()}finally{$s.Dispose();$ms.Dispose()}
   $hash=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($data)).ToLowerInvariant();$parsed=ParseClass $data
   if(($parsed.this+'.class') -cne $entry.FullName){throw 'Class owner mismatch'}
   $record=@{entry=$entry.FullName;sha256=$hash;bytes=$data.Length;parsed=$parsed};$classes+=,$record;$members.Add(@{entry=$entry.FullName;sha256=$hash;bytes=$data.Length})
   $ze=$out.CreateEntry($entry.FullName,[IO.Compression.CompressionLevel]::Optimal);$zs=$ze.Open();try{$zs.Write($data,0,$data.Length)}finally{$zs.Dispose()}
  }
  $annotations=@($classes|Where-Object{$_.parsed.unsupported_type_annotations.Count})
  $exceptionAttrs=@($classes|ForEach-Object{$_.parsed.exceptions_attributes})
  $decision=if($annotations.Count){'BLOCKED_UNSUPPORTED_ORIGINAL_TYPE_ANNOTATIONS'}elseif($rel -ceq 'com/lunarclient/apollo/common/v1/ComponentOrBuilder.java'){'KNOWN_DEPRECATED_ATTRIBUTE_MISMATCH_NO_NEW_REPAIR'}elseif($rel -clike 'com/lunarclient/apollo/common/v1/*'){'GENERATED_PROTOBUF_CHECKED_EXCEPTION_REPRESENTATION_NO_NEW_REPAIR'}else{'UNCLASSIFIED'}
  $evidence=@()
  if($rel -clike 'com/lunarclient/apollo/common/v1/*' -and $rel -cne 'com/lunarclient/apollo/common/v1/ComponentOrBuilder.java'){
   $lines=[IO.File]::ReadAllLines($f.FullName)
   for($i=0;$i -lt $lines.Length;$i++){if($lines[$i] -match 'parsePartialFrom\(|catch \((InvalidProtocolBufferException|IOException)|throw invalidProtocolBufferException|throws '){$evidence+=,@{line=$i+1;text=$lines[$i]}}}
   if($exceptionAttrs.Count -ne 0){throw 'Fresh protobuf Exceptions attributes require new review'}
   if($text -notmatch 'catch \(InvalidProtocolBufferException' -or $text -notmatch 'throw invalidProtocolBufferException' -or $text -match '\) throws '){throw 'Protobuf source does not fit reviewed failure boundary'}
  }
  $rows.Add(@{unit=$rel;owner=$owner;disposition=$decision;source_sha256=$pin.sha256;source_bytes=$pin.bytes;source_snapshot='sources/'+$rel;compiler_input=$false;original_closure=$classes;original_closure_count=$classes.Count;checked_exception_source_witnesses=$evidence;no_original_exceptions_attributes=($exceptionAttrs.Count -eq 0);source_patches=@();compiler_invoked=$false;strict_invoked=$false;closure_is_full=$true})
 }
 # Genuine existing supplier identity for the reviewed source checked-exception boundary.
 $suppliers=@()
 foreach($name in @('com/google/protobuf/InvalidProtocolBufferException.class','com/google/protobuf/UninitializedMessageException.class','com/google/protobuf/AbstractParser.class','com/google/protobuf/Parser.class','com/google/protobuf/GeneratedMessageV3.class')){
  $entry=$jar.GetEntry($name);if($null -eq $entry){throw 'Genuine protobuf declaration absent'}
  $s=$entry.Open();$ms=[IO.MemoryStream]::new();try{$s.CopyTo($ms);$bytes=$ms.ToArray()}finally{$s.Dispose();$ms.Dispose()}
  $parsed=ParseClass $bytes;$suppliers+=,@{archive=$jarRel;archive_sha256=$pins[1].sha256;entry=$name;bytes=$bytes.Length;sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant();this=$parsed.this;super=$parsed.super;exceptions_attributes=$parsed.exceptions_attributes;used_by_target_compiler=$false}
 }
 $ipbe=@($suppliers|Where-Object entry -ceq 'com/google/protobuf/InvalidProtocolBufferException.class')
 if($ipbe[0].super -cne 'java/io/IOException'){throw 'Checked exception superclass changed'}
 Save @{suppliers=$suppliers;role='static source representation review only; no new dependency closure or target compilation claim';checked_exception_superclass_verified=$true} (Join-Path $ev 'genuine-protobuf-supplier-review.json')
}finally{$jar.Dispose();$out.Dispose()}
$z=[IO.Compression.ZipFile]::OpenRead($archive);$readbacks=@()
try{foreach($e in $z.Entries){$s=$e.Open();$ms=[IO.MemoryStream]::new();try{$s.CopyTo($ms);$bytes=$ms.ToArray()}finally{$s.Dispose();$ms.Dispose()};$h=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant();$ref=@($members|Where-Object{$_.entry -ceq $e.FullName});if($ref.Count -ne 1 -or $h -ne $ref[0].sha256 -or $bytes.Length -ne $ref[0].bytes){throw 'Original closure archive readback failed'};$readbacks+=,@{entry=$e.FullName;bytes=$bytes.Length;sha256=$h;pass=$true}};if($z.Entries.Count -ne $members.Count){throw 'Archive member count failed'}}finally{$z.Dispose()}
Save @{schema='apollo-common-extensions-v11-retry-dispositions-v1';scope='com/lunarclient/apollo/common/**; excludes API/options/runtime and adjacent client utility assignments';source_unit_count=$rows.Count;outside_owner_count=@($rows|Where-Object{$_.disposition -ne 'EXCLUDED_RESERVED_OWNER_ROOT'}).Count;rows=@($rows.ToArray());counts=@($rows|Group-Object disposition|ForEach-Object{@{disposition=$_.Name;units=$_.Count}});new_compiler_hypotheses=0;optional_subsets=0;no_exhaustive_source_representability_impossibility_claim=$true;compiler_inputs=@();new_strict_reports=@();new_ordinary=0;new_adapted=0;new_complete_source_units=0} (Join-Path $own 'source-dispositions.json')
Save @{path='evidence/outside-reservation-original-closures.zip';sha256=(Hash $archive);bytes=(Get-Item $archive).Length;entries=$readbacks;all_pass=$true;original_inspection_only=$true} (Join-Path $ev 'original-archive-readback.json')
Save @($pins.ToArray()) (Join-Path $ev 'assessment-inputs.json')
$verifierLines=[IO.File]::ReadAllLines((Join-Path $root $oracleRel));$support=@();for($i=0;$i -lt $verifierLines.Length;$i++){if($verifierLines[$i] -match 'type-annotation structures|default -> throw new Problem\("unsupported " \+ context \+ " attribute'){$support+=,@{line=$i+1;text=$verifierLines[$i]}}}
Save @{path=$oracleRel;sha256=$pins[2].sha256;policy='resolved-class-structure-v1';source_witness=$support;type_annotation_support_extended=$false;oracle_runs=0} (Join-Path $ev 'oracle-support-review.json')
if(@($rows|Where-Object disposition -eq 'UNCLASSIFIED').Count){throw 'Unclassified owner remains'}
Save @{exit=0;source_units=$rows.Count;outside_units=@($rows|Where-Object{$_.disposition -ne 'EXCLUDED_RESERVED_OWNER_ROOT'}).Count;original_class_members=$members.Count;counts=@($rows|Group-Object disposition|ForEach-Object{@{disposition=$_.Name;units=$_.Count}});protected_inputs=$pins.Count;new_ordinary=0;new_adapted=0;new_complete_source_units=0;compiler_invocations=0;strict_runs=0;active_peer_reads=0;target_executions=0} (Join-Path $ev 'assessment-result.json')
Get-Content -Raw (Join-Path $ev 'assessment-result.json')
