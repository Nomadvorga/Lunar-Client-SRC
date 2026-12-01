$ErrorActionPreference = 'Stop'
$root = 'D:/projects/Lunar-client-crack'
$out = Join-Path $root 'decompiled/agent45-wave2/19-chat-flow/attempt-01'
$evidence = Join-Path $out 'evidence'
$null = New-Item -ItemType Directory -Force -Path $evidence
$jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
$jar = Join-Path $root 'lunar-original.jar'
$readable = 'decompiled/render-complete/readable/'
$nativePackage = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/'
$chatPackage = $nativePackage + 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO/'
$event = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
$helper = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$targets = @(
    @{name='native-chat'; owner=($chatPackage+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'); methods=@('^  public .*\.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC\(\);$','\(com\.moonsworth\.lunar\.client\.OOOIOHCCCRHHIIRHHIORRIOIRORICO\..*\.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(?:\$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO|\$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)?\);$','HCCOIRCCRORRHOOHCCICHRRHOCCOHC\(','RHCRHOCIOHICCOIICCCIOIHOROCOOI\(','RIRCHRCHORHOORICRRHHIHRCCIROII\(','ICRHRRHIHIIHROCIOORCHCIICCRIRI\(','ICHCOOHRIIORIRHRRHCORRORHOHORI\(','CIICIRHOHHOIRHOHIHRRIIRIIOHIRH\(','OCICCHCHRHRIORHCOHCCORHOHRRHIH\(','HOCOICHCHHHCIOHCIIIOOCCRHOHCCO\(','static \{'); constructorRanges=@(@(0,3),@(20,36),@(175,342),@(370,403),@(448,463),@(841,851),@(899,910))},
    @{name='native-filter'; owner=($chatPackage+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO'); methods=@('^  .*\.ICOIIRIRRICCHHCCHRIHCHIROCOOHO\(\);$','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO\(','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC\(net\.kyori')},
    @{name='native-text-event'; owner=$event; methods=@('.*')},
    @{name='native-cancellation'; owner='com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'; methods=@('.*')},
    @{name='native-incoming-event'; owner=($event+'$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'); methods=@('.*')},
    @{name='native-outgoing-event'; owner=($event+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'); methods=@('.*')},
    @{name='text-match-helpers'; owner=$helper; methods=@('doesComponentContain\(','doesComponentContainWord\(')},
    @{name='nickname-tracker'; owner=($nativePackage+'CROHIIIHCIROOIIIRHORHOIIHOICHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'); methods=@('^  public .*\.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO\(','CICIICHRIOIIOOIORHICORCRORCRRI\(')},
    @{name='nickname-owner-getter'; owner=($nativePackage+'CROHIIIHCIROOIIIRHORHOIIHOICHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'); methods=@('RHRIOOCROOHCRCOHCROROOCOIIIHOI\(')},
    @{name='component-matcher'; owner='com/lunarclient/adventure/matcher/ComponentMatcher'; methods=@('matches\(','literal\(','regex\(')},
    @{name='component-pattern-builder'; owner='com/lunarclient/adventure/pattern/ComponentPattern$Builder'; methods=@('literal\(','regex\(','build\(')},
    @{name='apollo-chat-network'; owner='com/lunarclient/apollo/module/chat/ChatModuleImpl'; methods=@('.*')}
)

function Write-MethodExcerpt($lines, $target, $path) {
    $selected = [System.Collections.Generic.List[string]]::new()
    $selected.Add('# javap -p -c -s; original JAR, selected method blocks only')
    $selected.Add('# owner: ' + $target.owner)
    foreach ($line in $lines) { if ($line -match '^(public |class |interface |final |abstract )') { $selected.Add($line) } }
    $starts = @()
    for ($i=0; $i -lt $lines.Count; $i++) {
        if ($lines[$i] -match '^  (?:\S.*\(|static \{)') { $starts += $i }
    }
    for ($m=0; $m -lt $starts.Count; $m++) {
        $start = $starts[$m]
        $end = if ($m+1 -lt $starts.Count) { $starts[$m+1]-1 } else { $lines.Count-1 }
        $keep = $false
        foreach ($pattern in $target.methods) { if ($lines[$start] -match $pattern) { $keep=$true; break } }
        if ($keep) {
            if (-not ($lines[($start+1)..$end] -match '^    descriptor:')) { throw ('Missing descriptor for '+$lines[$start]) }
            $selected.Add('')
            $selected.Add('# original javap output lines ' + ($start+1) + '-' + ($end+1))
            $isConstructor = $lines[$start] -match ('\.'+[regex]::Escape(($target.owner.Split('/')[-1]))+'\(')
            $omitting = $false
            for ($i=$start; $i -le $end; $i++) {
                if ($isConstructor -and $target.constructorRanges -and $lines[$i] -match '^\s+(\d+):') {
                    $pc = [int]$Matches[1]
                    $within = $false
                    foreach ($bounds in $target.constructorRanges) { if ($pc -ge $bounds[0] -and $pc -le $bounds[1]) { $within=$true; break } }
                    if (-not $within) { if (-not $omitting) { $selected.Add('      # unrelated constructor instructions omitted') }; $omitting=$true; continue }
                }
                $omitting=$false
                $selected.Add($lines[$i])
            }
        }
    }
    if ($selected.Count -lt 5) { throw ('No selected methods for ' + $target.owner) }
    [IO.File]::WriteAllLines($path, $selected, [Text.UTF8Encoding]::new($false))
}

$commands = [System.Collections.Generic.List[object]]::new()
$version = @(& (Join-Path $jdk 'bin/javap.exe') -version 2>&1 | ForEach-Object { $_.ToString() })
$commands.Add(@{executable=($jdk+'/bin/javap.exe'); args=@('-version'); exit_code=$LASTEXITCODE; output=$version})
$classes = [System.Collections.Generic.List[object]]::new()
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [IO.Compression.ZipFile]::OpenRead($jar)
try {
    foreach ($target in $targets) {
        $entryName = $target.owner+'.class'
        $entry = $zip.GetEntry($entryName)
        if ($null -eq $entry) { throw ('Missing original entry '+$entryName) }
        $stream = $entry.Open()
        try { $hash = [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant() } finally { $stream.Dispose() }
        $args = @('-p','-c','-s','-classpath',$jar,$target.owner.Replace('/','.'))
        $lines = @(& (Join-Path $jdk 'bin/javap.exe') @args 2>&1 | ForEach-Object { $_.ToString() })
        $exit = $LASTEXITCODE
        $commands.Add(@{executable=($jdk+'/bin/javap.exe'); args=$args; exit_code=$exit; output_file=('evidence/'+$target.name+'.javap.txt')})
        if ($exit -ne 0) { throw ('javap failed: '+$target.owner+': '+($lines -join "`n")) }
        Write-MethodExcerpt $lines $target (Join-Path $evidence ($target.name+'.javap.txt'))
        $sourceOwner = $target.owner.Split('$')[0]
        $sourceRelative = $readable+$sourceOwner+'.java'
        $sourcePath = Join-Path $root $sourceRelative
        $sourceHash = if (Test-Path -LiteralPath $sourcePath) { (Get-FileHash -Algorithm SHA256 -LiteralPath $sourcePath).Hash.ToLowerInvariant() } else { $null }
        $classes.Add(@{owner=$target.owner; original_jar_entry=$entryName; original_class_sha256=$hash; original_class_bytes=$entry.Length; source_path=$sourceRelative; source_sha256=$sourceHash; evidence=('evidence/'+$target.name+'.javap.txt'); javap_output_lines=$lines.Count})
    }
} finally { $zip.Dispose() }

$bootstrapTargets = @(
    @{owner=$targets[0].owner; name='native-chat'; indices=@(0,2)},
    @{owner=$helper; name='text-match-helpers'; indices=@(0)},
    @{owner='com/lunarclient/apollo/module/chat/ChatModuleImpl'; name='apollo-chat-network'; indices=@(0,1)}
)
foreach ($bt in $bootstrapTargets) {
    $verboseArgs = @('-p','-v','-classpath',$jar,$bt.owner.Replace('/','.'))
    $verbose = @(& (Join-Path $jdk 'bin/javap.exe') @verboseArgs 2>&1 | ForEach-Object { $_.ToString() })
    $commands.Add(@{executable=($jdk+'/bin/javap.exe'); args=$verboseArgs; exit_code=$LASTEXITCODE; output_file=('evidence/'+$bt.name+'.bootstrap.txt')})
    if ($LASTEXITCODE -ne 0) { throw 'Verbose javap failed' }
    $bootstrapStart = -1
    for ($i=0; $i -lt $verbose.Count; $i++) { if ($verbose[$i] -eq 'BootstrapMethods:') { $bootstrapStart=$i; break } }
    if ($bootstrapStart -lt 0) { throw 'BootstrapMethods not found' }
    $bootstrap = [System.Collections.Generic.List[string]]::new()
    $bootstrap.Add('# owner: '+$bt.owner)
    $bootstrap.Add('# selected original BootstrapMethods entries; original attribute starts at javap -p -v line '+($bootstrapStart+1))
    $bootstrap.Add('BootstrapMethods:')
    $keep=$false
    for ($i=$bootstrapStart+1; $i -lt $verbose.Count; $i++) {
        if ($verbose[$i] -match '^\S') { break }
        if ($verbose[$i] -match '^  (\d+):') { $keep = ([int]$Matches[1] -in $bt.indices) }
        if ($keep) { $bootstrap.Add($verbose[$i]) }
    }
    [IO.File]::WriteAllLines((Join-Path $evidence ($bt.name+'.bootstrap.txt')), $bootstrap, [Text.UTF8Encoding]::new($false))
}

$sourceSpecs = @(
    @{name='native-chat'; path=($readable+$targets[0].owner+'.java'); ranges=@(@(48,75),@(103,120),@(207,244),@(283,299),@(390,426),@(594,597))},
    @{name='native-filter'; path=($readable+$targets[1].owner+'.java'); ranges=@(,@(37,104))},
    @{name='native-text-event'; path=($readable+$event+'.java'); ranges=@(@(19,92),@(132,151))},
    @{name='text-match-helpers'; path=($readable+$helper+'.java'); ranges=@(,@(157,171))},
    @{name='native-cancellation'; path=($readable+'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java'); ranges=@(,@(12,32))},
    @{name='nickname-tracker'; path=($readable+$nativePackage+'CROHIIIHCIROOIIIRHORHOIIHOICHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java'); ranges=@(@(23,35),@(91,99))},
    @{name='nickname-owner-getter'; path=($readable+$nativePackage+'CROHIIIHCIROOIIIRHORHOIIHOICHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java'); ranges=@(,@(505,511))},
    @{name='apollo-chat-network'; path=($readable+'com/lunarclient/apollo/module/chat/ChatModuleImpl.java'); ranges=@(,@(18,43))},
    @{name='existing-guide'; path='fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md'; ranges=@(@(46,54),@(99,117))},
    @{name='apollo-schema-comparison-only'; path=($readable+'com/lunarclient/apollo/mods/impl/ModChat.java'); ranges=@(@(22,25),@(41,42))}
)
$sourceManifest = [System.Collections.Generic.List[object]]::new()
foreach ($spec in $sourceSpecs) {
    $file = Join-Path $root $spec.path
    $lines = [IO.File]::ReadAllLines($file)
    $sha = (Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash.ToLowerInvariant()
    $excerpt = [System.Collections.Generic.List[string]]::new()
    $excerpt.Add('# input: '+$spec.path)
    $excerpt.Add('# input SHA-256: '+$sha)
    foreach ($bounds in $spec.ranges) {
        if ($bounds.Count -ne 2) { throw ('Invalid source bounds for '+$spec.path) }
        $excerpt.Add('')
        for ($line=$bounds[0]; $line -le $bounds[1]; $line++) {
            if ($line -gt $lines.Count) { throw ('Source range exceeds '+$file) }
            $excerpt.Add(('{0}: {1}' -f $line,$lines[$line-1]))
        }
    }
    $relative='evidence/'+$spec.name+'.source.txt'
    [IO.File]::WriteAllLines((Join-Path $out $relative), $excerpt, [Text.UTF8Encoding]::new($false))
    $sourceManifest.Add(@{path=$spec.path; sha256=$sha; ranges=$spec.ranges; evidence=$relative})
}
$registrationPath = Join-Path $root 'fabric-mod/docs/generated/event-registration-flow/registration-sites.csv'
$registered = @(Import-Csv -LiteralPath $registrationPath | Where-Object { $_.source_class -eq $targets[0].owner -and $_.pc -eq '908' })
if ($registered.Count -ne 1) { throw 'Expected one existing registration-site row' }
$registered | ConvertTo-Json -Depth 5 | Set-Content -Encoding utf8 (Join-Path $evidence 'existing-registration-site.json')
$sourceManifest.Add(@{path='fabric-mod/docs/generated/event-registration-flow/registration-sites.csv'; sha256=(Get-FileHash -LiteralPath $registrationPath -Algorithm SHA256).Hash.ToLowerInvariant(); selected_source_class=$targets[0].owner; selected_pc=908; evidence='evidence/existing-registration-site.json'})
$sourceManifest.ToArray() | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 (Join-Path $evidence 'sources.json')

$metadata = [ordered]@{
    schema='task19-chat-static-evidence-inputs-v1'
    jar_path='lunar-original.jar'
    jar_sha256=(Get-FileHash -Algorithm SHA256 -LiteralPath $jar).Hash.ToLowerInvariant()
    javap_version=$version
    javap_executable_sha256=(Get-FileHash -Algorithm SHA256 -LiteralPath (Join-Path $jdk 'bin/javap.exe')).Hash.ToLowerInvariant()
    no_target_classes_loaded_or_executed=$true
    no_network=$true
    classes=$classes.ToArray()
}
$metadata | ConvertTo-Json -Depth 12 | Set-Content -Encoding utf8 (Join-Path $evidence 'inputs.json')
$commands.ToArray() | ConvertTo-Json -Depth 12 | Set-Content -Encoding utf8 (Join-Path $evidence 'commands.json')
$classes.ToArray() | Select-Object owner,original_class_bytes,evidence | ConvertTo-Json -Depth 3
