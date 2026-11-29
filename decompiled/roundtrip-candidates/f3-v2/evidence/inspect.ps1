param([string[]]$RunIds=@('run-01-baseline','run-02-lexical-scopes'))
$ErrorActionPreference='Stop'
$root='D:\projects\Lunar-client-crack'
$scope=Join-Path $root 'decompiled/roundtrip-candidates/f3-v2'
$ev=Join-Path $scope 'evidence'
$build=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-f3-v2'
$jdk17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
$manifest=Get-Content -Raw (Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/f3-v2.json') | ConvertFrom-Json
function Hash($p) {(Get-FileHash -Algorithm SHA256 -LiteralPath $p).Hash.ToLowerInvariant()}
function SaveJson($p,$v){[IO.File]::WriteAllText($p,(($v | ConvertTo-Json -Depth 100)+"`n"),[Text.UTF8Encoding]::new($false))}
$zip=[IO.Compression.ZipFile]::OpenRead("$jdk17/lib/src.zip")
try {
    $ranges=@(
        @('jdk.compiler/com/sun/tools/javac/jvm/Gen.java',1026,1104),
        @('jdk.compiler/com/sun/tools/javac/jvm/Code.java',1247,1277),
        @('jdk.compiler/com/sun/tools/javac/jvm/Code.java',1310,1340),
        @('jdk.compiler/com/sun/tools/javac/jvm/Code.java',2085,2106),
        @('jdk.compiler/com/sun/tools/javac/jvm/Code.java',2229,2235)
    )
    $excerpts=[Collections.Generic.List[string]]::new()
    foreach($spec in $ranges){
        $r=[IO.StreamReader]::new($zip.GetEntry($spec[0]).Open())
        $all=$r.ReadToEnd() -split '\r?\n';$r.Dispose()
        $excerpts.Add("LOCAL INSTALLED JDK17 src.zip: $($spec[0]) L$($spec[1])-$($spec[2])")
        for($i=$spec[1]-1;$i -lt $spec[2];$i++){$excerpts.Add(('L{0}: {1}' -f ($i+1),$all[$i]))}
        $excerpts.Add('')
    }
    [IO.File]::WriteAllLines((Join-Path $ev 'javac17-source-excerpts.txt'),$excerpts,[Text.UTF8Encoding]::new($false))
} finally {$zip.Dispose()}
$commands=[Collections.Generic.List[object]]::new()
$refs=[Collections.Generic.List[object]]::new()
$excerpts=[Collections.Generic.List[string]]::new()
$baseline=Get-Content -Raw (Join-Path $ev 'run-01-baseline.selected-results.json') | ConvertFrom-Json
foreach($source in $manifest.sources){
    $entry=$source.Replace('.java','.class')
    $binary=$source.Replace('.java','').Replace('/','.')
    $simple=[IO.Path]::GetFileNameWithoutExtension($source)
    $targets=@(@{id='original';classpath=(Join-Path $root 'lunar-original.jar')})
    foreach($id in $RunIds){$targets+=@{id=$id;classpath=(Join-Path $build "$id/classes")}}
    foreach($target in $targets){
        $dir=Join-Path $build "javap-$($target.id)";New-Item -ItemType Directory -Path $dir -Force | Out-Null
        $out=Join-Path $dir "$simple.txt"
        $args2=@('-J-Xmx512m','-p','-s','-c','-v','-classpath',$target.classpath,$binary)
        $lines=@(& "$jdk17/bin/javap.exe" @args2 2>&1 | ForEach-Object {"$_"})
        $exit=$LASTEXITCODE
        [IO.File]::WriteAllLines($out,$lines,[Text.UTF8Encoding]::new($false))
        $commands.Add(@{executable="$jdk17/bin/javap.exe";arguments=$args2;exit=$exit;output=$out;output_sha256=(Hash $out)})
        if($exit -ne 0){throw "javap failed: $out"}
        $row=@($baseline.results | Where-Object entry -eq $entry)[0]
        $members=@($row.differences | ForEach-Object { if($_.fact -match '^method/\["([^"]+)"'){ $Matches[1] } })
        for($i=0;$i -lt $lines.Count;$i++){
            if($lines[$i] -match '^  (?:public|protected|private) .*\('){
                $header=$lines[$i];$method=$null
                foreach($m in $members){if($header.Contains("$m(")){$method=$m;break}}
                if($null -eq $method){continue}
                $end=$i+1
                while($end -lt $lines.Count -and $lines[$end] -notmatch '^  (?:public|protected|private|static) ' -and $lines[$end] -notmatch '^}'){$end++}
                $excerpts.Add("$($target.id) | $entry | $method | $(($out.Substring($root.Length+1)).Replace('\','/')) L$($i+1)-L$end")
                for($j=$i;$j -lt $end;$j++){$excerpts.Add(('L{0}: {1}' -f ($j+1),$lines[$j]))}
                $refs.Add(@{variant=$target.id;entry=$entry;method=$method;full_javap_path=$out;full_javap_sha256=(Hash $out);start_line=$i+1;end_line=$end})
            }
        }
    }
}
[IO.File]::WriteAllLines((Join-Path $ev 'affected-methods-javap.txt'),$excerpts,[Text.UTF8Encoding]::new($false))
SaveJson (Join-Path $ev 'javap-commands.json') @($commands.ToArray())
SaveJson (Join-Path $ev 'bytecode-refs.json') @($refs.ToArray())
Write-Output "Saved $($commands.Count) exact javap commands and $($refs.Count) affected-method excerpts; local javac17 source excerpts retained."
