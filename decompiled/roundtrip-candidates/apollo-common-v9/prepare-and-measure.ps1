. (Join-Path $PSScriptRoot 'Evidence.ps1')
$build=Join-Path $script:Root 'fabric-mod/build/apollo-common-v9'
$j8='C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot'
$j21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
$unit='com/lunarclient/apollo/client/version/MinecraftVersion.java'
$entry=$unit -replace '\.java$','.class'
$owner=$unit -replace '\.java$',''
$reserved=Get-Content -Raw (Join-Path $script:Root 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json') | ConvertFrom-Json -AsHashtable
if($reserved.reserved_entries -contains $entry -or $reserved.reserved_owners -contains $owner) { throw 'Target reserved' }
$source=Join-Path $script:Root ('decompiled/render-complete/raw/'+$unit)
$null=Pin-Input $source 'selected unmodified enum source'
foreach($rel in @('bin/java.exe','bin/javac.exe','bin/server/jvm.dll','lib/modules','lib/ct.sym','release')) { $null=Pin-Input (Join-Path $j21 $rel) 'tool JDK21 runtime/compiler implementation and platform' }
foreach($rel in @('jre/bin/server/jvm.dll','jre/lib/jce.jar','jre/lib/charsets.jar','jre/lib/resources.jar')) { $null=Pin-Input (Join-Path $j8 $rel) 'JDK8 implementation and platform supplement' }
$empty=Join-Path $build 'empty-path';New-Item -ItemType Directory -Path $empty -Force | Out-Null
$rawCopy=Join-Path $script:Own ('sources/'+$unit)
$compileCopy=Join-Path $script:Own ('evidence/compiler-input/'+$unit)
foreach($dest in @($rawCopy,$compileCopy)) {
    if(Test-Path $dest) {
        if((Get-FileHash $dest).Hash -ne (Get-FileHash $source).Hash) { throw 'Existing source snapshot differs' }
    } else {
        New-Item -ItemType Directory -Path (Split-Path $dest) -Force | Out-Null
        Copy-Item -LiteralPath $source -Destination $dest
    }
    $null=Pin-Input $dest 'raw selected source or actual immutable compiler input'
}
$jar=[IO.Compression.ZipFile]::OpenRead((Join-Path $script:Root 'lunar-original.jar'))
try {
    $names=@($jar.Entries.FullName)
    $duplicates=@($names | Group-Object -CaseSensitive | Where-Object Count -gt 1)
    if($duplicates.Count) { throw 'Original duplicate entries' }
    $closure=@($jar.Entries | Where-Object { $_.FullName -eq $entry -or $_.FullName.StartsWith($owner+'$') -and $_.FullName.EndsWith('.class') })
    $mr=@($names | Where-Object { $_ -match '^META-INF/versions/[0-9]+/' -and ($_ -like "*/$entry" -or $_ -like ('*/'+$owner+'$*.class')) })
    if($closure.Count -ne 1 -or $mr.Count) { throw 'Unexpected nested or multi-release closure' }
    $originalDir=Join-Path $build 'original-inspection-only'
    $dest=Join-Path $originalDir $entry
    New-Item -ItemType Directory -Path (Split-Path $dest) -Force | Out-Null
    [IO.Compression.ZipFileExtensions]::ExtractToFile($closure[0],$dest,$false)
    Save-Json @{unit=$unit;owner=$owner;original_archive_sha256=(Get-FileHash (Join-Path $script:Root 'lunar-original.jar')).Hash.ToLowerInvariant();original_closure=@(@{entry=$entry;sha256=(Get-FileHash $dest).Hash.ToLowerInvariant();bytes=(Get-Item $dest).Length});duplicate_entries=@();multi_release_alternatives=@();reserved=$false;raw_sha256=(Get-FileHash $source).Hash.ToLowerInvariant();selected_sha256=(Get-FileHash $rawCopy).Hash.ToLowerInvariant();compiler_input_sha256=(Get-FileHash $compileCopy).Hash.ToLowerInvariant();identifier_bridge=@();source_patches=@();external_target_suppliers=@();target_classpath=@();platform='genuine-pinned-JDK8-only'} (Join-Path $script:Own 'selection.json')
    $originalArchive=Save-CheckedArchive $originalDir (Join-Path $script:Own 'evidence/original-inspection-only.zip')
    Save-Json $originalArchive (Join-Path $script:Own 'evidence/original-archive-readback.json')
} finally { $jar.Dispose() }
$r=Invoke-Proof '02-javac8-version' (Join-Path $j8 'bin/javac.exe') @('-version') 'compiler version query'
if($r.numeric_exit -ne 0) { throw 'Compiler version query failed' }
$targetOut=Join-Path $build 'h1-javac8-classes';New-Item -ItemType Directory -Path $targetOut | Out-Null
$targetArgs=@('-source','8','-target','8','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',$empty,'-classpath',$empty,'-d',$targetOut,$compileCopy)
$argfile=Join-Path $script:Own 'evidence/h1-compiler.args'
($targetArgs | ForEach-Object { '"'+$_.Replace('\','/')+'"' }) | Set-Content -LiteralPath $argfile -Encoding utf8NoBOM
Save-Json @{ordered_arguments=$targetArgs;source_order=@($compileCopy);classpath_lookup=@();classpath_is_empty_directory=$empty;sourcepath=$empty;original_target_implementation_available_to_compiler=$false;argfile_sha256=(Get-FileHash $argfile).Hash.ToLowerInvariant()} (Join-Path $script:Own 'evidence/expanded-compiler-arguments.json')
$null=Pin-Input $argfile 'actual compiler argfile before invocation'
$r=Invoke-Proof '03-h1-target-compile' (Join-Path $j8 'bin/javac.exe') @('@'+$argfile) 'H1 sole target compiler invocation'
$archive=Save-CheckedArchive $targetOut (Join-Path $script:Own 'evidence/h1-entire-emitted-output.zip')
Save-Json @{compiler_numeric_exit=$r.numeric_exit;archive=$archive;expected_closure=@($entry);actual_closure=@($archive.entries.entry);complete=($r.numeric_exit -eq 0 -and $archive.entries.Count -eq 1 -and $archive.entries[0].entry -eq $entry)} (Join-Path $script:Own 'evidence/h1-emitted-inventory.json')
if($r.numeric_exit -ne 0) { throw 'Target compilation failed; entire output preserved' }
$tools=Join-Path $build 'strict-verifier-tool-classes';New-Item -ItemType Directory -Path $tools | Out-Null
$oracle=Join-Path $script:Root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$r=Invoke-Proof '04-strict-tool-compile' (Join-Path $j21 'bin/javac.exe') @('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',$empty,'-classpath',$empty,'-d',$tools,$oracle) 'unchanged strict verifier tool compilation, not target compilation'
$archive=Save-CheckedArchive $tools (Join-Path $script:Own 'evidence/strict-verifier-tool-classes.zip')
Save-Json $archive (Join-Path $script:Own 'evidence/strict-tool-emitted-inventory.json')
if($r.numeric_exit -ne 0) { throw 'Strict tool compilation failed' }
$r=Invoke-Proof '05-h1-ordinary-strict' (Join-Path $j21 'bin/java.exe') @('-cp',$tools,'RecoveredClassVerifier','--original',(Join-Path $script:Root 'lunar-original.jar'),'--recompiled',$targetOut,'--output',(Join-Path $script:Own 'evidence/h1-ordinary-full-strict.json')) 'full selected unchanged strict comparison of untouched javac output'
$report=Get-Content -Raw (Join-Path $script:Own 'evidence/h1-ordinary-full-strict.json') | ConvertFrom-Json -AsHashtable
Save-Json @{numeric_exit=$r.numeric_exit;report_keys=@($report.Keys);report_path='evidence/h1-ordinary-full-strict.json'} (Join-Path $script:Own 'evidence/h1-ordinary-observation.json')
$r | ConvertTo-Json -Depth 15
$report.Keys | ConvertTo-Json
foreach($k in @('selected','matched','mismatched','unresolved','errors','results')) { if($report.ContainsKey($k)) { $k; $report[$k] | ConvertTo-Json -Depth 30 } }
