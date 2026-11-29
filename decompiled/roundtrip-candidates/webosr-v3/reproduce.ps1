param(
    [string]$Sources = 'raw/cfr',
    [string]$Trial = 'trial-01-raw'
)
$ErrorActionPreference = 'Stop'
if ($Trial -notmatch '^trial-0[1-4]-[a-z0-9-]+$') { throw 'Use one of four bounded trial slots.' }
$prior = @(Get-ChildItem (Join-Path $PSScriptRoot 'build') -Directory -Filter 'trial-*' -ErrorAction SilentlyContinue)
if ($prior.Count -ge 4) { throw 'The four-compile-trial ceiling has been reached.' }
$slot = $Trial.Substring(0,9)
if (@($prior | Where-Object { $_.Name.StartsWith($slot) }).Count -gt 0) { throw 'That compile-trial slot was already used.' }
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$source = (Resolve-Path (Join-Path $PSScriptRoot $Sources)).Path
$out = Join-Path $PSScriptRoot "build/$Trial"
if (Test-Path $out) { throw 'Use a new trial directory; existing evidence is immutable.' }
[void](New-Item $out -ItemType Directory -Force)
$classes = Join-Path $out 'all-classes'
$empty = Join-Path $out 'empty-lookup'
[void](New-Item $classes,$empty -ItemType Directory)
$headers = Join-Path $out 'jni-headers'
[void](New-Item $headers -ItemType Directory)
if ($Sources -eq 'source-overlay') {
    $assembled = Join-Path $out 'assembled-sources'
    [void](New-Item $assembled -ItemType Directory)
    Copy-Item (Join-Path $PSScriptRoot 'raw/cfr/com') $assembled -Recurse
    foreach ($f in Get-ChildItem $source -Recurse -File -Filter '*.java') {
        $relative = [IO.Path]::GetRelativePath($source, $f.FullName)
        Copy-Item $f.FullName (Join-Path $assembled $relative) -Force
    }
    $source = $assembled
}
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$original = Join-Path $repo 'fabric-mod/tools/web-runtime/runtime/webosr.jar'
$verifier = Join-Path $repo 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$javaFiles = @(Get-ChildItem $source -Recurse -File -Filter '*.java' | Sort-Object FullName)
$argsFile = Join-Path $out 'sources.args'
$javaFiles | ForEach-Object { '"' + $_.FullName.Replace('\','/') + '"' } | Set-Content $argsFile -Encoding utf8NoBOM
$compile = @('-J-Xmx512m','--release','16','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',$empty,'-sourcepath',$empty,'-d',$classes,'-h',$headers,"@$argsFile")
$verify = @('-Xmx512m',$verifier,'--original',$original,'--recompiled',$classes,'--output',(Join-Path $out 'verification.json'))
@{scope='webosr.jar only; never registered in Lunar 17432-class metric'; compiler="$jdk/bin/javac.exe"; compile_arguments=$compile; verifier_launcher="$jdk/bin/java.exe"; verifier_arguments=$verify; compiler_version=(& "$jdk/bin/javac.exe" -version 2>&1 | Out-String).Trim(); original_jar_sha256=(Get-FileHash $original -Algorithm SHA256).Hash.ToLowerInvariant(); verifier_sha256=(Get-FileHash $verifier -Algorithm SHA256).Hash.ToLowerInvariant(); source_count=$javaFiles.Count; dependencies='Only real JDK 17 --release 16 java.base platform; empty user classpath and sourcepath; no target JAR on compile classpath; no stubs'; sources=@($javaFiles | ForEach-Object { @{path=$_.FullName; sha256=(Get-FileHash $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant()} })} | ConvertTo-Json -Depth 8 | Set-Content (Join-Path $out 'command.json') -Encoding utf8
& "$jdk/bin/javac.exe" @compile 2>&1 | Set-Content (Join-Path $out 'javac.log') -Encoding utf8
$compileExit=$LASTEXITCODE
# Always verify every class emitted by this attempt, including partial compilation.
& "$jdk/bin/java.exe" @verify 2>&1 | Set-Content (Join-Path $out 'verifier.log') -Encoding utf8
$verifyExit=$LASTEXITCODE
$emitted=@(Get-ChildItem $classes -Recurse -File -Filter '*.class')
$emitted | ForEach-Object { @{entry=[IO.Path]::GetRelativePath($classes,$_.FullName).Replace('\','/'); bytes=$_.Length; sha256=(Get-FileHash $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant()} } | ConvertTo-Json -Depth 5 | Set-Content (Join-Path $out 'emitted-classes.json') -Encoding utf8
@{compile_exit=$compileExit; verifier_exit=$verifyExit; emitted_count=$emitted.Count; source_count=$javaFiles.Count; target_classes_loaded_or_executed=$false} | ConvertTo-Json | Set-Content (Join-Path $out 'result.json') -Encoding utf8
Get-Content (Join-Path $out 'result.json')
Get-Content (Join-Path $out 'verifier.log')
