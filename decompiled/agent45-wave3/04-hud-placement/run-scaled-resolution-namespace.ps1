$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..')).Path
$task = (Resolve-Path $PSScriptRoot).Path
$javaHome = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot'
$java = Join-Path $javaHome 'bin\java.exe'
$javac = Join-Path $javaHome 'bin\javac.exe'
$jar = Join-Path $root 'lunar-original.jar'
$asm = Join-Path $root 'decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar'
$asmCommons = Join-Path $root 'decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-commons-9.8.jar'
$asmTree = Join-Path $root 'decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar'
$lombok = Join-Path $root 'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar'
$viewSource = Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
$verifierSource = Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$ratio = 'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$ratioTemporary = 'recovery/hudplacement/ratio/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$rawSource = Join-Path $root 'decompiled/render-complete/readable/com/moonsworth/lunar/client/util/IICICHCOORCHOCOHHHRIICIRCOOROC.java'
$sourceRoot = Join-Path $task 'inputs/scaled-resolution-namespace/source'
$sourcePath = Join-Path $sourceRoot 'com/moonsworth/lunar/client/util/IICICHCOORCHOCOHHHRIICIRCOOROC.java'
$evidence = Join-Path $task 'evidence/scaled-resolution-namespace'
$toolBuild = Join-Path $evidence 'tool-classes'
$viewOutput = Join-Path $root 'fabric-mod/build/agent45-wave3/04-hud-placement/scaled-resolution-namespace-view'
$classes = Join-Path $root 'fabric-mod/build/agent45-wave3/04-hud-placement/scaled-resolution-namespace-classes'
$restored = Join-Path $root 'fabric-mod/build/agent45-wave3/04-hud-placement/scaled-resolution-namespace-restored'
$strict = Join-Path $evidence 'strict.json'
$commands = Join-Path $task 'evidence/commands'
$config = Join-Path $evidence 'namespace.json'
$sourceSnapshot = Join-Path $evidence 'source-original.java'
$sourceCandidate = Join-Path $evidence 'source-candidate.java'

function Hash([string] $path) {
    if (Test-Path -LiteralPath $path -PathType Container) {
        $records = @(Get-ChildItem -LiteralPath $path -File -Recurse | Sort-Object { $_.FullName.Substring($path.Length).Replace('\\','/') } | ForEach-Object { $_.FullName.Substring($path.Length).Replace('\\','/') + ' ' + (Get-FileHash -Algorithm SHA256 -LiteralPath $_.FullName).Hash.ToLowerInvariant() })
        return [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData([Text.Encoding]::UTF8.GetBytes(($records -join "`n")))).ToLowerInvariant()
    }
    return (Get-FileHash -Algorithm SHA256 -LiteralPath $path).Hash.ToLowerInvariant()
}
function Rel([string] $path) { (Resolve-Path $path).Path.Substring($root.Length + 1).Replace('\', '/') }
function Run([string] $name, [string] $exe, [string[]] $arguments, [string[]] $inputs) {
    $stdout = Join-Path $commands ($name + '.stdout.txt')
    $stderr = Join-Path $commands ($name + '.stderr.txt')
    & $exe @arguments 1> $stdout 2> $stderr
    $exit = $LASTEXITCODE
    $receipt = [ordered]@{ name=$name; executable=$exe; arguments=$arguments; exit=$exit; inputs=@($inputs | ForEach-Object { [ordered]@{path=(Rel $_); sha256=(Hash $_)} }); stdout=(Rel $stdout); stdout_sha256=(Hash $stdout); stderr=(Rel $stderr); stderr_sha256=(Hash $stderr) }
    $receipt | ConvertTo-Json -Depth 12 | Set-Content -Encoding utf8 (Join-Path $commands ($name + '.json'))
    if ($exit -ne 0) { throw "$name failed: $exit" }
}

New-Item -ItemType Directory -Force -Path (Split-Path $sourcePath), $evidence, $toolBuild, $commands | Out-Null
if ((Test-Path $classes) -or (Test-Path $restored)) { throw 'A candidate output already exists; refusing replay.' }
if ((Test-Path $viewOutput) -and (!(Test-Path (Join-Path $viewOutput 'summary.json')) -or !(Test-Path (Join-Path $viewOutput 'artifacts.json')))) { throw 'Existing namespace view is incomplete; refusing reuse.' }
Copy-Item -LiteralPath $rawSource -Destination $sourceSnapshot -Force
Copy-Item -LiteralPath $viewSource -Destination (Join-Path $evidence 'CompilationNamespaceView.java') -Force

$originalHash = Hash $jar
$zipEntries = @{}
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [System.IO.Compression.ZipFile]::OpenRead($jar)
try {
    $entry = $zip.GetEntry($ratio + '.class')
    if ($null -eq $entry) { throw 'Ratio owner is absent from original JAR.' }
    $stream = $entry.Open(); try { $memory = [System.IO.MemoryStream]::new(); try { $stream.CopyTo($memory); $ratioHash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($memory.ToArray())).ToLowerInvariant() } finally { $memory.Dispose() } } finally { $stream.Dispose() }
} finally { $zip.Dispose() }
$namespace = [ordered]@{
    schemaVersion = 1
    originalJarSha256 = $originalHash
    aliases = @([ordered]@{ original=$ratio; temporary=$ratioTemporary; originalClassSha256=$ratioHash })
}
$namespace | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 $config

# Apply only the exact dependency-type alias to non-package source text.
$raw = Get-Content -Raw -Encoding utf8 $rawSource
$temporaryDotted = $ratioTemporary.Replace('/', '.')
$originalDotted = $ratio.Replace('/', '.')
$candidate = $raw.Replace($originalDotted, $temporaryDotted)
Set-Content -Encoding utf8 $sourcePath $candidate
Set-Content -Encoding utf8 $sourceCandidate $candidate

Run 'namespace-tool-compile' $javac @('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17','-classpath',($asm+';'+$asmCommons+';'+$asmTree),'-d',$toolBuild,$viewSource) @($viewSource,$asm,$asmCommons,$asmTree)
if (!(Test-Path $viewOutput)) {
    Run 'namespace-build-view' $java @('-Xmx1024m','-cp',($toolBuild+';'+$asm+';'+$asmCommons+';'+$asmTree),'CompilationNamespaceView','build-view','--config',$config,'--input',$jar,'--output',$viewOutput,'--tool-source',(Join-Path $evidence 'CompilationNamespaceView.java')) @($config,$jar,$viewSource,$asm,$asmCommons,$asmTree)
}

New-Item -ItemType Directory -Force -Path (Split-Path $classes) | Out-Null
$emptySourcepath = Join-Path $evidence 'empty-sourcepath'
New-Item -ItemType Directory -Force -Path $emptySourcepath | Out-Null
$viewJar = Join-Path $viewOutput 'view.jar'
$compileArgs = @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',$emptySourcepath,'-classpath',($viewJar + ';' + $lombok),'-d',$classes,$sourcePath)
Run 'candidate-compile' $javac $compileArgs @($sourcePath,$viewOutput,$lombok)

New-Item -ItemType Directory -Force -Path (Split-Path $restored) | Out-Null
$restoreArgs = @('-Xmx1024m','-cp',($toolBuild+';'+$asm+';'+$asmCommons+';'+$asmTree),'CompilationNamespaceView','restore','--config',$config,'--input',$classes,'--output',$restored,'--tool-source',(Join-Path $evidence 'CompilationNamespaceView.java'))
Run 'namespace-restore' $java $restoreArgs @($config,$classes,(Join-Path $evidence 'CompilationNamespaceView.java'),$asm,$asmCommons,$asmTree)

$verifierClasses = Join-Path $evidence 'verifier-classes'
New-Item -ItemType Directory -Force -Path $verifierClasses | Out-Null
Run 'verifier-compile' $javac @('-proc:none','-implicit:none','-encoding','UTF-8','-d',$verifierClasses,$verifierSource) @($verifierSource)
Run 'strict-verifier' $java @('-Xmx1024m','-cp',$verifierClasses,'RecoveredClassVerifier','--original',$jar,'--recompiled',(Join-Path $restored 'classes'),'--output',$strict) @($jar,(Join-Path $restored 'classes'),$verifierSource)

$summary = [ordered]@{
    schema='agent45-wave3-hud-placement-scaled-resolution-namespace-v1'
    owner=$ratio
    originalJarSha256=$originalHash
    sourceOriginal=[ordered]@{path=(Rel $sourceSnapshot);sha256=(Hash $sourceSnapshot)}
    sourceCandidate=[ordered]@{path=(Rel $sourceCandidate);sha256=(Hash $sourceCandidate)}
    namespace=[ordered]@{path=(Rel $config);sha256=(Hash $config);alias=$ratioTemporary;originalClassSha256=$ratioHash}
    outputs=@([ordered]@{stage='view';path=(Rel $viewOutput);summarySha256=(Hash (Join-Path $viewOutput 'summary.json'));artifactInventorySha256=(Hash (Join-Path $viewOutput 'artifacts.json'))},[ordered]@{stage='compiled';path=(Rel $classes)},[ordered]@{stage='restored';path=(Rel $restored)},[ordered]@{stage='strict';path=(Rel $strict);sha256=(Hash $strict)})
}
$summary | ConvertTo-Json -Depth 12 | Set-Content -Encoding utf8 (Join-Path $evidence 'summary.json')
Write-Output 'Scaled-resolution namespace candidate compiled, restored, and strictly verified.'
