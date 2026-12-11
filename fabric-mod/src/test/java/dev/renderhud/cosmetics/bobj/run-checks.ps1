param(
    [string] $RepositoryRoot = (Resolve-Path (Join-Path $PSScriptRoot '../../../../../../../..')).Path
)
$ErrorActionPreference = 'Stop'
$bobjMain = Join-Path $RepositoryRoot 'fabric-mod/src/main/java/dev/renderhud/cosmetics/bobj'
$bobjTests = Join-Path $RepositoryRoot 'fabric-mod/src/test/java/dev/renderhud/cosmetics/bobj'
$bobjJar = Join-Path $RepositoryRoot 'lunar-original.jar'
$bobjCache = Join-Path $RepositoryRoot 'fabric-mod/.gradle-user/caches/modules-2/files-2.1'
$bobjGson = Get-ChildItem (Join-Path $bobjCache 'com.google.code.gson/gson') -Filter '*.jar' -Recurse | Select-Object -First 1 -ExpandProperty FullName
$bobjLang = Get-ChildItem (Join-Path $bobjCache 'org.apache.commons/commons-lang3') -Filter '*.jar' -Recurse | Select-Object -First 1 -ExpandProperty FullName
if (!$bobjGson -or !$bobjLang -or !(Test-Path $bobjJar)) { throw 'Original JAR and cached Gson/commons-lang3 are required for standalone reference checks' }
$bobjOut = Join-Path $env:LOCALAPPDATA 'Temp/opencode/bobj-checks'
[IO.Directory]::CreateDirectory($bobjOut) | Out-Null
$bobjReference = Join-Path $bobjOut 'BobjCorpusCheck.java'
Copy-Item (Join-Path $bobjTests 'reference/BobjCorpusCheck.java.source') $bobjReference
$bobjSources = @(Get-ChildItem $bobjMain -Filter '*.java' | Select-Object -ExpandProperty FullName)
& javac --release 21 -d $bobjOut @bobjSources (Join-Path $bobjTests 'BobjCheck.java')
if ($LASTEXITCODE -ne 0) { throw 'Portable BOBJ compilation failed' }
& java -cp $bobjOut dev.renderhud.cosmetics.bobj.BobjCheck
if ($LASTEXITCODE -ne 0) { throw 'Portable BOBJ checks failed' }
& javac --release 21 -cp "$bobjOut;$bobjJar;$bobjGson;$bobjLang" -d $bobjOut $bobjReference
if ($LASTEXITCODE -ne 0) { throw 'Original-reference harness compilation failed' }
& java -Xmx1g -cp "$bobjOut;$bobjJar;$bobjGson;$bobjLang" dev.renderhud.cosmetics.bobj.BobjCorpusCheck `
    (Join-Path $RepositoryRoot 'fabric-mod/src/main/resources') $bobjJar (Join-Path $RepositoryRoot 'docs/cosmetics/BOBJ-CHECK.json')
if ($LASTEXITCODE -ne 0) { throw 'Original BOBJ corpus parity checks failed' }
