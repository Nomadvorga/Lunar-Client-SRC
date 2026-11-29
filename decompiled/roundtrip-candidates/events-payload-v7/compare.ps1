function Compare-All([string]$Name,[string]$Dir){
 $files=@(Get-ChildItem -LiteralPath $Dir -Recurse -Filter '*.class' -File|Sort-Object FullName)
 $entries=@($files|ForEach-Object{[IO.Path]::GetRelativePath($Dir,$_.FullName).Replace('\','/')})
 Save (Join-Path $evidence "$Name-emitted.json") @($files|ForEach-Object{@{entry=[IO.Path]::GetRelativePath($Dir,$_.FullName).Replace('\','/');sha256=Hash $_.FullName;bytes=$_.Length}})
 Archive $Dir (Join-Path $evidence "$Name-classes.zip")
 if(-not $files.Count){Save (Join-Path $evidence "$Name-no-output.json") @{selected=0;strictNotInvoked=$true};return}
 $full=Join-Path $evidence "$Name-strict-full.json"
 $exit=Run "$Name-strict" $java @('-Xmx768m','-cp',$tools,'RecoveredClassVerifier','--original',$jar,'--recompiled',$Dir,'--output',$full)
 if($exit -gt 1){throw 'Strict infrastructure failed'}
 $report=Get-Content $full -Raw|ConvertFrom-Json -AsHashtable
 if((($entries|Sort-Object)-join "`n") -ne ((@($report.results.entry)|Sort-Object)-join "`n")){throw 'Every emitted class not compared'}
 $report.original_only_count=$report.original_only.Count;$report.Remove('original_only');$report.everyEmittedClassCompared=$true
 Save (Join-Path $evidence "$Name-strict.json") $report
 if((Run "$Name-bytecode" $java @('-Xmx768m','-cp',$toolcp,'EventEvidence','evidence',$jar,$Dir,(Join-Path $evidence "$Name-bytecode.json"))) -ne 0){throw 'Bytecode export failed'}
}
