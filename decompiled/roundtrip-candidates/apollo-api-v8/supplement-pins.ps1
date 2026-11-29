$ErrorActionPreference = 'Stop'
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$Target = Join-Path $PSScriptRoot 'evidence/supplemental-before-pins.json'
if (Test-Path $Target) { throw 'Refuse to overwrite supplemental pins' }
$Started = [DateTime]::UtcNow.ToString('o')
$Paths = [Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
Get-ChildItem (Join-Path $Root 'decompiled/render-complete/raw/com/lunarclient/apollo') -Recurse -File | ForEach-Object { [void]$Paths.Add($_.FullName) }
$NodePath = (Get-Command node -ErrorAction Stop).Source
[void]$Paths.Add($NodePath)
[void]$Paths.Add((Join-Path $Root 'decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'))
@('C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot','C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot') | ForEach-Object {
    $Jdk = $_
    @('release','bin/java.exe','bin/javac.exe','bin/javap.exe','jre/lib/rt.jar','lib/tools.jar','lib/modules','bin/server/jvm.dll','jre/bin/server/jvm.dll') | ForEach-Object {
        $File = Join-Path $Jdk $_
        if (Test-Path -LiteralPath $File -PathType Leaf) { [void]$Paths.Add($File) }
    }
}
$Rows = @($Paths | Sort-Object | ForEach-Object {
    $File = [IO.Path]::GetFullPath($_)
    $Relative = [IO.Path]::GetRelativePath($Root,$File).Replace('\','/')
    [ordered]@{path=$Relative;resolvedPath=$File;sha256=(Get-FileHash -LiteralPath $File -Algorithm SHA256).Hash.ToLowerInvariant();size=(Get-Item -LiteralPath $File).Length;observedAtUtc=[DateTime]::UtcNow.ToString('o');role='before substantive source reads or Java use; Node pin precedes first Node invocation'}
})
[IO.File]::WriteAllText($Target,([ordered]@{startedAtUtc=$Started;finishedAtUtc=[DateTime]::UtcNow.ToString('o');rows=$Rows} | ConvertTo-Json -Depth 8) + "`n",[Text.UTF8Encoding]::new($false))
[ordered]@{pins=$Rows.Count;output=$Target;sha256=(Get-FileHash $Target -Algorithm SHA256).Hash.ToLowerInvariant()} | ConvertTo-Json -Compress
