. (Join-Path $PSScriptRoot 'common.ps1')
Compare-All '01-raw' (Join-Path $build '01-raw')
Pin 'closure-correction-before' @((Join-Path $scope 'tools/EventDonorClosure.java'),$java,$javac)
$src=Join-Path $scope 'tools/EventDonorClosure.java'
if((Run 'build-closure-v2' $javac @('--release','17','-proc:none','-implicit:none','-cp',($asm -join ';'),'-d',$tools,$src)) -ne 0){throw 'Closure tool build failed'}
Archive $tools (Join-Path $evidence 'offline-tools-v2.zip')
$sel=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
$prior=Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/events-payload-v7/evidence/selection.json') -Raw|ConvertFrom-Json
$seeds=@($prior.rows|Where-Object {$_.owner -in $sel.selected.owner}|ForEach-Object {$_.directReferences}|ForEach-Object {$_.Replace('.','/')+'.class'}|Sort-Object -Unique)
[IO.File]::WriteAllLines((Join-Path $scope 'source-dependency-entries.txt'),[string[]]$seeds,[Text.UTF8Encoding]::new($false))
if((Run 'select-donors-v2' $java @('-Xmx768m','-cp',$toolcp,'EventDonorClosure',$jar,(Join-Path $scope 'target-entries.txt'),(Join-Path $evidence 'donors-v2'),(Join-Path $scope 'source-dependency-entries.txt'))) -ne 0){throw 'Corrected donor selection failed'}
$blocked='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
$units=@($sel.selected|Where-Object {$_.owner -ne $blocked})
if($units.Count -ne 42){throw 'Expected 42 remaining source units'}
[IO.File]::WriteAllLines((Join-Path $scope 'owners-02.txt'),[string[]]$units.owner,[Text.UTF8Encoding]::new($false))
Save (Join-Path $evidence 'hypothesis-02.json') @{materialChange='Correct ClassRemapper visitor sink to retain method/annotation visitors; additionally seed genuine source-import donor classes; full code-reference traversal for original target inspections, declaration-only recursion for donors';firstFailed26DiagnosticsPreserved=$true;excludedSource=$blocked;excludedReason='Unresolved io.netty.buffer.ByteBuf ABI return supplier; no fabrication or source signature change';selectedSourceCount=42;compilerHypothesisOrdinal=2;comparisonWrapperCorrection='Rename Compare to Compare-All because built-in compare alias intercepted the original call. No previous strict report was produced; corrected comparison invoked once on preserved empty output, no compiler replay.'}
& (Join-Path $scope 'namespace.ps1') -Suffix '-v2'
