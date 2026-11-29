. (Join-Path $PSScriptRoot 'common.ps1')
$rows=@(Get-Content (Join-Path $evidence 'source-derivation.json') -Raw|ConvertFrom-Json)
$changed=@()
foreach($r in $rows){
 $candidate=Join-Path $root $r.candidate
 if((Hash $candidate) -eq $r.candidateSha256){continue}
 $from=Join-Path $root $r.source
 if((Hash $from) -ne $r.sourceSha256){throw 'Original readable input drifted'}
 $prior=Get-Content -LiteralPath $from -Raw;$now=Get-Content -LiteralPath $candidate -Raw
 $a='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';$b='OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
 $tail=$prior.Substring($prior.IndexOf('    public static class '))
 $expected=$prior.Substring(0,$prior.IndexOf('    public static class '))+$tail.Replace($a,'__SWAP_DECLARATION__').Replace($b,$a).Replace('__SWAP_DECLARATION__',$b)
 if(($expected -replace "`r`n","`n").TrimEnd("`n") -cne ($now -replace "`r`n","`n").TrimEnd("`n")){throw 'Unexpected source change beyond two equivalent nested declaration blocks'}
 $out=Join-Path $evidence "source-v1/$($r.owner).java";New-Item -ItemType Directory -Path (Split-Path $out -Parent) -Force|Out-Null;Copy-Item -LiteralPath $from -Destination $out
 $changed+=@{owner=$r.owner;originalReadable=$r.source;beforeSource=Rel $out;beforeSha256=Hash $out;afterSource=$r.candidate;afterSha256=Hash $candidate;change='Reverse the order of two static nested subclass declarations; constructors and all bodies unchanged; preserve full enclosing unit and both nested outputs';formattingChange='Patch uses LF and removes one trailing empty line; source and bytecode pins record exact bytes';basis='02-source-representation-bytecode.json proves only ordered InnerClasses and NestMembers differ for these two enclosing owners, with all declarations/instructions/handlers equal. Actual javac emitted reverse declaration order.'}
}
if($changed.Count -ne 2){throw 'Expected exactly two source declaration-order repairs'}
Save (Join-Path $evidence 'source-changes.json') @{changedUnits=$changed;otherSourceChanges='NONE';scope='Complete 53-unit namespace scope retained for third genuinely new source configuration'}
