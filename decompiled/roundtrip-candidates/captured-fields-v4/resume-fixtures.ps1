$ErrorActionPreference='Stop'
$root=(Get-Location).Path
$scope=Join-Path $root 'decompiled/roundtrip-candidates/captured-fields-v4'
$classes=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-captured-fields-v4/tool-classes'
$jdk='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$cp="$classes;$scope/dependencies/asm-9.8.jar;$scope/dependencies/asm-tree-9.8.jar;$scope/dependencies/asm-commons-9.8.jar"
function Run($name,$exe,$arguments) {
  $prefix=Join-Path $scope "commands/$name"
  if (Test-Path "$prefix-command.json") { throw "Already started: $name" }
  [IO.File]::WriteAllText("$prefix-command.json",([ordered]@{executable=$exe;executableSha256=(Get-FileHash $exe -Algorithm SHA256).Hash.ToLowerInvariant();arguments=@($arguments);reason='Resume supplementary oracle prediction after bootstrap JSON adapter fix; reuse existing successful transformed fixture'} | ConvertTo-Json -Depth 20)+"`n")
  & $exe @arguments 1> "$prefix-stdout.log" 2> "$prefix-stderr.log"
  $exit=$LASTEXITCODE
  [IO.File]::WriteAllText("$prefix-exit.json",(@{exit=$exit}|ConvertTo-Json)+"`n")
  if ($exit -ne 0) { throw "$name exit $exit" }
}
Run '01b-oracle-adapter-compile' "$jdk/javac.exe" @('--release','17','-proc:none','-encoding','UTF-8','-cp',$cp,'-d',$classes,"$scope/tools/OracleBridge.java","$scope/tools/FixtureSuite.java")
Run '02b-fixtures-resume' "$jdk/java.exe" @('-Xmx768m','-cp',$cp,'FixtureSuite',"$scope/fixtures")
