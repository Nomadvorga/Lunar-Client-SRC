. (Join-Path $PSScriptRoot 'common.ps1')
$out=Join-Path $evidence 'local-archive-scan.json';if(Test-Path $out){throw 'Archive scan completed; do not replay'}
Add-Type -AssemblyName System.IO.Compression
$locations=@(@{label='WORKSPACE';path=$root},@{label='GRADLE_MODULE_CACHE';path=(Join-Path $env:USERPROFILE '.gradle/caches/modules-2/files-2.1')},@{label='MAVEN_CACHE';path=(Join-Path $env:USERPROFILE '.m2/repository')},@{label='MINECRAFT_LIBRARIES';path=(Join-Path $env:APPDATA '.minecraft/libraries')})
$rows=[Collections.Generic.List[object]]::new();$hits=[Collections.Generic.List[object]]::new();$errors=[Collections.Generic.List[object]]::new()
foreach($loc in $locations){
 if(!(Test-Path $loc.path)){continue}
 $opts=[IO.EnumerationOptions]::new();$opts.RecurseSubdirectories=$true;$opts.IgnoreInaccessible=$true;$opts.AttributesToSkip=[IO.FileAttributes]::ReparsePoint
 $paths=[IO.Directory]::EnumerateFiles($loc.path,'*',$opts)
 foreach($p in $paths){
  if([IO.Path]::GetExtension($p) -notin @('.jar','.zip')){continue}
  $relative=[IO.Path]::GetRelativePath($loc.path,$p).Replace('\','/')
  # Other concurrent v5 outputs are not stable local dependency inputs.
  if($loc.label -eq 'WORKSPACE' -and ($relative -match '(?:^|/)[^/]*-v5[^/]*(?:/|$)' -or $relative.StartsWith('fabric-mod/build/'))){continue}
  $z=$null
  try{
   $z=[IO.Compression.ZipFile]::OpenRead($p)
   $h=$z.GetEntry('io/sentry/Hint.class');$s=$z.GetEntry('io/sentry/Sentry.class');$a=$z.GetEntry('io/sentry/Attachment.class')
   $row=[ordered]@{location=$loc.label;path=$relative;bytes=(Get-Item -LiteralPath $p).Length;hintPresent=($null -ne $h);sentryPresent=($null -ne $s);attachmentPresent=($null -ne $a)}
   if($h -or $s -or $a){$row.sha256=Hash $p;$hits.Add($row)}
   $rows.Add($row)
  }catch{$errors.Add(@{location=$loc.label;path=$relative;error=$_.Exception.GetType().Name})}
  finally{if($z){$z.Dispose()}}
 }
}
Save $out ([ordered]@{schema='events-v5-local-dependency-content-scan-v1';scope='Exact ZIP entries, existing workspace archives excluding v5 and ignored build trees, Gradle module cache, Maven cache, Minecraft libraries';networkUsed=$false;downloads=$false;archiveCount=$rows.Count;hintArchives=@($hits|Where-Object hintPresent);sentryArchives=@($hits);errors=@($errors);archives=@($rows)})
Write-Host "Archives=$($rows.Count) Hint=$(@($hits|Where-Object hintPresent).Count) Sentry=$($hits.Count) Errors=$($errors.Count)"
