. (Join-Path $PSScriptRoot 'common.ps1')
$classes=@("$pkg/$bus","$pkg/$bus`$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC","$pkg/$bus`$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO","$pkg/$listener")
if((Run 'inspect-original-javap' $javap17 (@('-J-Xmx768m','-p','-v','-c','-s','-classpath',$jar)+@($classes|ForEach-Object{$_.Replace('/','.')}))) -ne 0){throw 'Original read-only inspection failed'}
$files=@(Get-ChildItem -LiteralPath (Join-Path $work '03-names') -Recurse -File -Filter '*.class'|Sort-Object FullName|ForEach-Object FullName)
if((Run 'inspect-candidate-javap' $javap17 (@('-J-Xmx768m','-p','-v','-c','-s')+$files)) -ne 0){throw 'Candidate read-only inspection failed'}
