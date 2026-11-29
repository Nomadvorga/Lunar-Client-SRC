$ErrorActionPreference = 'Stop'
$root = (Get-Location).Path
$scope = 'decompiled/roundtrip-candidates/captured-fields-v4'
$build = 'fabric-mod/build/deobfuscation/roundtrip-agent-captured-fields-v4'
if (Test-Path "$scope/protected-before.json") { throw 'Snapshot already exists' }
$paths = [System.Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
foreach ($dir in @('fabric-mod/tools/deobfuscation','fabric-mod/docs/deobfuscation/roundtrip','decompiled/roundtrip-candidates/coordinates-v3','decompiled/roundtrip-candidates/fps-v3','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies','fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3')) {
  Get-ChildItem -LiteralPath $dir -Recurse -File | ForEach-Object {
    $rel = [IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/')
    if ($rel -notmatch '(?:captured-fields-v4|coordinates-v4)' -and $rel -ne 'fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java') { [void]$paths.Add($rel) }
  }
}
[void]$paths.Add('lunar-original.jar')
$records = @($paths | Sort-Object | ForEach-Object { $f=Get-Item -LiteralPath $_; [ordered]@{path=$_;bytes=$f.Length;sha256=(Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant()} })
[IO.File]::WriteAllText((Join-Path $root "$scope/protected-before.json"),($records | ConvertTo-Json -Depth 8)+"`n",[Text.UTF8Encoding]::new($false))
Write-Output "Protected $($records.Count) existing files; concurrent coordinates-v4 scope excluded."
