param([ValidateSet('prepare','fixtures','trial')][string]$Phase='prepare')
$ErrorActionPreference='Stop'
$root=(Get-Location).Path
$scope=Join-Path $root 'decompiled/roundtrip-candidates/captured-fields-v4'
$build=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-captured-fields-v4'
$jdk='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$java=Join-Path $jdk 'java.exe'
$javac=Join-Path $jdk 'javac.exe'
$deps=Join-Path $scope 'dependencies'
$classes=Join-Path $build 'tool-classes'
function Save-Json($path,$value) {
  if (Test-Path -LiteralPath $path) { throw "Already exists: $path" }
  [IO.File]::WriteAllText($path,($value | ConvertTo-Json -Depth 30)+"`n",[Text.UTF8Encoding]::new($false))
}
function Run-Recorded($name,$exe,$arguments,$expected) {
  $prefix=Join-Path $scope "commands/$name"
  if (Test-Path "$prefix-command.json") { throw "Command already started; inspect saved state instead of repeating: $name" }
  Save-Json "$prefix-command.json" ([ordered]@{workingDirectory=$root;executable=$exe;executableSha256=(Get-FileHash $exe -Algorithm SHA256).Hash.ToLowerInvariant();arguments=@($arguments)})
  & $exe @arguments 1> "$prefix-stdout.log" 2> "$prefix-stderr.log"
  $exit=$LASTEXITCODE
  Save-Json "$prefix-exit.json" ([ordered]@{exit=$exit;expectedExit=$expected})
  if ($exit -ne $expected) { throw "$name exit $exit (expected $expected)" }
}
if ($Phase -eq 'prepare') {
  if (!(Test-Path "$scope/protected-before.json")) { throw 'Protected snapshot required' }
  if (Test-Path $build) { throw 'Build scope already exists; do not repeat preparation' }
  [void](New-Item -ItemType Directory -Path $build,$classes,$deps,"$scope/commands")
  $sourceDeps='decompiled/roundtrip-candidates/compiler-namespace-view/dependencies'
  $witnessDeps='decompiled/roundtrip-candidates/fps-v3/dependencies'
  $records=@()
  foreach ($name in @('asm-9.8.jar','asm-tree-9.8.jar','asm-commons-9.8.jar')) {
    $source=Join-Path $sourceDeps $name; $witness=Join-Path $witnessDeps $name
    $sha=(Get-FileHash $source -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($sha -ne (Get-FileHash $witness -Algorithm SHA256).Hash.ToLowerInvariant()) { throw 'Trusted local dependency witnesses differ' }
    Copy-Item -LiteralPath $source -Destination (Join-Path $deps $name)
    $dest=Join-Path $deps $name
    if ($sha -ne (Get-FileHash $dest -Algorithm SHA256).Hash.ToLowerInvariant()) { throw 'Copied dependency mismatch' }
    $records += [ordered]@{name=$name;sha256=$sha;source=$source;independentExistingWitness=$witness;bytes=(Get-Item $dest).Length;byteIdentical=$true;downloaded=$false}
  }
  Save-Json "$scope/dependencies.json" $records
  Copy-Item 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java' "$scope/tools/RecoveredClassVerifier.java"
  Save-Json "$scope/toolchain.json" @(@($java,$javac) | ForEach-Object { [ordered]@{path=$_;sha256=(Get-FileHash $_ -Algorithm SHA256).Hash.ToLowerInvariant();bytes=(Get-Item $_).Length} })
  $cp="$deps/asm-9.8.jar;$deps/asm-tree-9.8.jar;$deps/asm-commons-9.8.jar"
  $sources=@('fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java',"$scope/tools/RecoveredClassVerifier.java","$scope/tools/OracleBridge.java","$scope/tools/FixtureSuite.java","$scope/tools/RealTrial.java")
  Run-Recorded '01-tool-compile' $javac (@('--release','17','-proc:none','-encoding','UTF-8','-cp',$cp,'-d',$classes)+$sources) 0
  Save-Json "$scope/PREPARED.json" ([ordered]@{toolCompilationOnly=$true;targetSourceCompilations=0;networkUsed=$false;gradleUsed=$false})
} else {
  if (!(Test-Path "$scope/PREPARED.json")) { throw 'Preparation incomplete; inspect compile log' }
  $cp="$classes;$deps/asm-9.8.jar;$deps/asm-tree-9.8.jar;$deps/asm-commons-9.8.jar"
  if ($Phase -eq 'fixtures') {
    Run-Recorded '02-fixtures' $java @('-Xmx768m','-cp',$cp,'FixtureSuite',"$scope/fixtures") 0
  } else {
    if (!(Test-Path "$scope/fixtures/summary.json")) { throw 'All fixtures must pass before the real trial' }
    $prior=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3/trial-02-direction-alias/restored-classes'
    Run-Recorded '03-one-real-trial' $java @('-Xmx768m','-cp',$cp,'RealTrial',$prior,(Join-Path $root 'lunar-original.jar'),"$scope/real-trial") 0
  }
}
