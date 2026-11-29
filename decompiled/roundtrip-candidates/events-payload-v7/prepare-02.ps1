. (Join-Path $PSScriptRoot 'common.ps1')
$s=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
$rows=@();$good=@()
$z=[IO.Compression.ZipFile]::OpenRead($jar)
try{
 $names=[Collections.Generic.HashSet[string]]::new([string[]]@($z.Entries.FullName))
 foreach($row in $s.rows|Where-Object decision -eq 'SELECTED_NEW_COMPLETE_SOURCE_HYPOTHESIS'){
  $bad=@()
  foreach($ref in $row.directReferences){$prefix=$ref.Replace('.','/');while($prefix.Contains('/')){$prefix=$prefix.Substring(0,$prefix.LastIndexOf('/'));if($names.Contains("$prefix.class")){$bad+=$prefix}}}
  $reason=if($bad.Count){'DIRECT_TYPE_PACKAGE_COLLISION_REQUIRES_UNTRIED_SOURCE_NAMESPACE_HYPOTHESIS'}elseif($row.owner.StartsWith("$payload/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/")){'ENCLOSING_NESTED_SAME_SIMPLE_NAME_AND_CYCLIC_REFERENCE_SOURCE_FAMILY_EXCLUDED'}else{'SELECTED_COMPLETE_UNCHANGED_UNIT'}
  $rows+=@{owner=$row.owner;decision=$reason;collisionPrefixes=@($bad|Sort-Object -Unique)}
  if($reason -eq 'SELECTED_COMPLETE_UNCHANGED_UNIT'){$good+=$row.owner}
 }
}finally{$z.Dispose()}
[IO.File]::WriteAllLines((Join-Path $scope '02-owners.txt'),[string[]]$good,[Text.UTF8Encoding]::new($false))
Save (Join-Path $evidence '02-source-hypothesis.json') @{hypothesis='Complete unchanged units whose direct non-JDK type packages contain no original class definitions. Exclude two-unit same-enclosing/nested-name family diagnosed by actual first compiler. All 81 original sources and failure retained; no dropped output because first compile emitted none.';sourceEdits='NONE';rows=$rows;selectedUnits=$good.Count;firstCompilerDiagnostics='100 errors displayed, 135 total; complete actual stderr retained without claiming an exhaustive shown list'}
Write-Host "Second hypothesis units=$($good.Count)"
