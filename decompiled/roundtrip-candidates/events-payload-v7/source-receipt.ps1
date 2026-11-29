. (Join-Path $PSScriptRoot 'common.ps1')
$sel=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
$bytecode=Get-Content (Join-Path $evidence '02-frames-bytecode.json') -Raw|ConvertFrom-Json
$changed=@()
foreach($u in $sel.selected){
 $from=Join-Path $root $u.source;$to=Join-Path $root $u.candidate
 if((Hash $from) -eq (Hash $to)){continue}
 $a=Join-Path $evidence "source-before/$($u.owner).java";$b=Join-Path $evidence "source-after/$($u.owner).java"
 New-Item -ItemType Directory -Path (Split-Path $a -Parent),(Split-Path $b -Parent) -Force|Out-Null
 Copy-Item $from $a;Copy-Item $to $b
 $witness=$bytecode.results|Where-Object entry -eq "$($u.owner).class"
 $changed+=@{owner=$u.owner;before=Rel $a;beforeSha256=Hash $a;after=Rel $b;afterSha256=Hash $b;candidateSha256=Hash $to;change='Reverse complete static nested subclass declarations without changing their names, fields, methods or bodies. Retain entire source closure.';extra=if($u.owner -like '*/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOIRIOIHHHOOIRICRIOCRORIIOROI'){'Replace final Float.compare(...) == 0 boolean expression with if (Float.compare(...) != 0) return false; return true. Original equals instructions 56..60 are IFEQ 59, ICONST_0, IRETURN, ICONST_1, IRETURN. Existing primitive comparisons and hashCode unchanged.'}else{'NONE'};originalInnerClasses=$witness.originalSnapshot.innerClasses;candidateBeforeInnerClasses=$witness.candidateSnapshot.innerClasses;originalNestMembers=$witness.originalSnapshot.nestMembers;candidateBeforeNestMembers=$witness.candidateSnapshot.nestMembers;allPriorDifferences=$witness.strictParserSupplement.allDifferences;originalEquals=@($witness.originalSnapshot.methods|Where-Object name -eq equals);candidateBeforeEquals=@($witness.candidateSnapshot.methods|Where-Object name -eq equals);lineEndingDisclosure='Patch tool normalizes edited files to LF; complete before/after bytes pinned. No other candidate file changes.'}
}
if($changed.Count -ne 3){throw 'Unexpected changed source count'}
Save (Join-Path $evidence '03-source-changes.json') @{hypothesis='Three complete source declaration-order repairs and one explicit primitive-comparison early-return repair justified by new original/candidate strict and physical bytecode witnesses';changed=$changed;stage02SourceSnapshot=Rel (Join-Path $evidence '02-all-candidate-sources.zip');stage02SourceSnapshotSha256=Hash (Join-Path $evidence '02-all-candidate-sources.zip');originalCodeOrFramesCopied=$false;classMetadataGrafted=$false}
