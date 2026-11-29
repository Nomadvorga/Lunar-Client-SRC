param([string]$Output = 'decompiled/roundtrip-candidates/webosr-v3/build/inventory')
$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$out = [IO.Path]::GetFullPath((Join-Path $repo $Output))
if (Test-Path $out) { throw "Use a new output path: $out" }
[void](New-Item $out -ItemType Directory -Force)
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$jar = Join-Path $repo 'fabric-mod/tools/web-runtime/runtime/webosr.jar'
$extract = Join-Path $out 'original-classes'
[void](New-Item $extract -ItemType Directory)
$z = [IO.Compression.ZipFile]::OpenRead($jar)
$classes = @()
try {
    foreach ($e in $z.Entries) {
        if (-not $e.FullName.EndsWith('.class')) { continue }
        if ($e.FullName.Contains('..') -or $e.FullName.StartsWith('/') -or $e.FullName.Contains(':')) { throw 'Unsafe entry' }
        $dest = Join-Path $extract $e.FullName
        [void](New-Item (Split-Path $dest) -ItemType Directory -Force)
        [IO.Compression.ZipFileExtensions]::ExtractToFile($e, $dest, $false)
        $classes += $e.FullName.Substring(0,$e.FullName.Length-6).Replace('/','.')
    }
} finally { $z.Dispose() }
& "$jdk/bin/javap.exe" -classpath $jar -p -s -c -v @classes 2>&1 | Set-Content (Join-Path $out 'original-javap.txt') -Encoding utf8
if ($LASTEXITCODE -ne 0) { throw 'javap failed' }
& "$jdk/bin/jdeps.exe" --multi-release base -verbose:class -filter:none $jar 2>&1 | Set-Content (Join-Path $out 'original-jdeps.txt') -Encoding utf8
if ($LASTEXITCODE -ne 0) { throw 'jdeps failed' }
$inputs = @($jar, (Join-Path $repo 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'), "$jdk/bin/java.exe", "$jdk/bin/javac.exe", "$jdk/bin/javap.exe", "$jdk/release")
$inputs += @(Get-ChildItem (Join-Path $repo 'fabric-mod/tools/web-runtime/runtime/natives') -File | ForEach-Object FullName)
$inputs | ForEach-Object { $f=Get-Item $_; @{path=$f.FullName; bytes=$f.Length; sha256=(Get-FileHash $f.FullName -Algorithm SHA256).Hash.ToLowerInvariant()} } | ConvertTo-Json -Depth 5 | Set-Content (Join-Path $out 'input-hashes.json') -Encoding utf8
node (Join-Path $PSScriptRoot 'inventory.mjs') $extract $out
if ($LASTEXITCODE -ne 0) { throw 'class inventory failed' }
Write-Output "Static inventory complete: $out"
