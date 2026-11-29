$ErrorActionPreference = 'Stop'
$root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$scope = $PSScriptRoot
$build = Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-render-input-v4'
$evidence = Join-Path $scope 'evidence'
if (Test-Path (Join-Path $evidence 'prepared.json')) { throw 'Already prepared: use saved receipts, do not replay.' }
[IO.Directory]::CreateDirectory($build) | Out-Null
[IO.Directory]::CreateDirectory($evidence) | Out-Null
function Hash([string]$p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
function Rel([string]$p) { [IO.Path]::GetRelativePath($root,$p).Replace('\','/') }
function Json($v,[string]$p) { [IO.File]::WriteAllText($p,($v | ConvertTo-Json -Depth 30),[Text.UTF8Encoding]::new($false)) }
$expected = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
$jar = Join-Path $root 'lunar-original.jar'
if ((Hash $jar) -ne $expected) { throw 'Original JAR hash mismatch' }
$gui = 'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$owners = @(
 "$gui/HRIIORRRCCIIHRRIOHOHHIHROCIOHI",
 "$gui/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
 "$gui/CRRRHIIOROHIIOHRHHHRHOHIHCROHC",
 'com/moonsworth/lunar/client/util/ORICIOIIIIIORCHCICCRHRORRRCCHR'
)
$protected = @($jar)
$protected += @('RecoveredClassVerifier.java','OriginalRoundtrip.java','OriginalSourceCompiler.java','CompilationNamespaceView.java','RestoreSyntheticMethodNames.java','PruneDeadFrameLocals.java') | ForEach-Object { Join-Path $root "fabric-mod/tools/deobfuscation/$_" } | Where-Object { Test-Path -LiteralPath $_ }
$jdk21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin'
$jdk17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin'
$records = @()
$commands = @()
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
try {
 foreach ($owner in $owners) {
  $entry = $zip.GetEntry("$owner.class")
  if ($null -eq $entry) { throw "Missing original owner $owner" }
  $ms = [IO.MemoryStream]::new(); $stream = $entry.Open(); $stream.CopyTo($ms); $stream.Dispose(); $bytes = $ms.ToArray(); $ms.Dispose()
  $sha = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
  $major = [int]$bytes[6]*256+[int]$bytes[7]
  $raw = Join-Path $root "decompiled/render-complete/raw/$owner.java"
  $protected += $raw
  $dest = Join-Path $scope "sources/$owner.java"
  [IO.Directory]::CreateDirectory((Split-Path $dest)) | Out-Null
  [IO.File]::Copy($raw,$dest,$false)
  $out = Join-Path $evidence ((Split-Path $owner -Leaf)+'.javap.txt')
  $args = @('-classpath',$jar,'-c','-p','-s','-v',$owner.Replace('/','.'))
  & "$jdk21/javap.exe" @args 2>&1 | Out-File -LiteralPath $out -Encoding utf8
  $exit = $LASTEXITCODE
  $commands += @{executable="$jdk21/javap.exe"; arguments=$args; exitCode=$exit; output=(Rel $out)}
  if ($exit -ne 0) { throw "javap failed for $owner" }
  $records += @{owner=$owner; originalEntry="$owner.class"; originalClassSha256=$sha; major=$major; rawSource=(Rel $raw); rawSourceSha256=(Hash $raw); selectedSource=(Rel $dest); selectedSourceSha256=(Hash $dest); bytecode=(Rel $out)}
 }
} finally { $zip.Dispose() }
$protectedRecords = @($protected | ForEach-Object { @{path=(Rel $_); sha256=(Hash $_)} })
Json $protectedRecords (Join-Path $evidence 'protected-before.json')
Json $commands (Join-Path $evidence 'identification-commands.json')
Json @{schema='render-input-v4-state-1'; stage='PREPARED_NO_COMPILE'; experimentLimit=3; sourceOwnerLimit=8; selectedSourceCount=$owners.Count; originalJarSha256=$expected; coordinatorJava="$jdk21/java.exe"; actualJavac17="$jdk17/javac.exe"; selected=$records; exploration=@('Read THIRD-CYCLE.md, RENDER-RECOVERY.md, SOURCE-RECOVERY.md, ORIGINAL-ROUNDTRIP.md, HUD-EVENT-FLOWS.md, HUD-EDITOR.md, fps-v3.md and compiler-namespace-view.md.','rg unavailable: initial read-only search failed; two broad source searches were interrupted by server restarts. No compile or strict trial was started.','Read-only javap -p -s identified original GUI composite callback owner. No Git, network, Gradle, client execution, shared edits or subagents.')} (Join-Path $evidence 'prepared.json')
$records | Select-Object owner,major,originalClassSha256 | ConvertTo-Json
