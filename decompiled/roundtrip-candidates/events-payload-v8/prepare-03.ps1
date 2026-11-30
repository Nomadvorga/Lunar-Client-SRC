. (Join-Path $PSScriptRoot 'common.ps1')
$old=@(Get-Content (Join-Path $scope 'owners-02.txt'))
$blocked='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
$units=@($old|Where-Object {$_ -ne $blocked});if($units.Count -ne 41){throw 'Unexpected third scope'}
[IO.File]::WriteAllLines((Join-Path $scope 'owners-03.txt'),[string[]]$units,[Text.UTF8Encoding]::new($false))
Save (Join-Path $evidence 'hypothesis-03.json') @{compilerHypothesisOrdinal=3;sourceUnits=41;materialChange='Exclude entire event payload owning the static EventBus register invocation whose genuine method signature needs unavailable it.unimi.dsi.fastutil.Pair; all remaining source and compiler-input bytes unchanged';excludedSource=$blocked;missingAbi='it.unimi.dsi.fastutil.Pair';newSourceEdits=@();previousFailedFullScope='02';optionalPassingSubsetUsed=$false}
