. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
$destination=Join-Path $evidence 'evidence-readback.json'
if(Test-Path $destination){throw 'Read-back receipt already exists.'}
$prep=Get-Content (Join-Path $evidence 'preparation.json') -Raw | ConvertFrom-Json -Depth 100
$final=Get-Content (Join-Path $evidence 'evidence.json') -Raw | ConvertFrom-Json -Depth 100
$index=Get-Content (Join-Path $evidence 'trial-index.json') -Raw | ConvertFrom-Json -Depth 100
$dispositions=Get-Content (Join-Path $evidence 'source-dispositions.json') -Raw | ConvertFrom-Json -Depth 100
$originalClasses=@($prep.sourceEvidence | ForEach-Object {$_.originalClasses})
$originalHashChecks=0; $emittedHashChecks=0; $strictResultChecks=0
$archive=[IO.Compression.ZipFile]::OpenRead($original)
try{
    foreach($class in $originalClasses){
        $entry=$archive.GetEntry($class.entry)
        if(-not $entry){throw 'Original entry missing.'}
        $stream=$entry.Open(); $memory=[IO.MemoryStream]::new()
        try{$stream.CopyTo($memory);$bytes=$memory.ToArray()}finally{$stream.Dispose();$memory.Dispose()}
        $sha=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
        if($sha -ne $class.sha256 -or ([int]$bytes[6]*256+[int]$bytes[7]) -ne 52){throw 'Original class hash/major differs.'}
        $originalHashChecks++
    }
}finally{$archive.Dispose()}
foreach($trial in $index.trials){
    $receipt=Get-Content (Join-Path $root $trial.receipts) -Raw | ConvertFrom-Json -Depth 100
    $strict=Get-Content (Join-Path $root $trial.strictCompact) -Raw | ConvertFrom-Json -Depth 100
    $full=Get-Content (Join-Path $root $trial.fullReport) -Raw | ConvertFrom-Json -Depth 100
    if((Hash (Join-Path $root $trial.fullReport)) -ne $trial.fullReportSha256){throw 'Full report changed.'}
    if($strict.selected -ne $receipt.emittedClasses.Count -or $strict.results.Count -ne $strict.selected){throw 'Incomplete selected strict report.'}
    foreach($property in $full.PSObject.Properties){
        if($property.Name -eq 'original_only'){continue}
        $a=ConvertTo-Json -InputObject $property.Value -Depth 100 -Compress
        $b=ConvertTo-Json -InputObject $strict.($property.Name) -Depth 100 -Compress
        if($a -cne $b){throw ('Compact report changed property '+$property.Name)}
    }
    foreach($class in $receipt.emittedClasses){
        $file=Join-Path $proof ($trial.name+'/classes/'+$class.entry)
        $sha=Hash $file
        if($sha -ne $class.sha256){throw 'Emitted class changed.'}
        $bytes=[IO.File]::ReadAllBytes($file)
        if(([int]$bytes[6]*256+[int]$bytes[7]) -ne 52){throw 'Emitted class major differs.'}
        $result=@($strict.results | Where-Object {$_.entry -eq $class.entry})
        $originalClass=@($originalClasses | Where-Object {$_.entry -eq $class.entry})
        if($result.Count -ne 1 -or $originalClass.Count -ne 1 -or $result[0].recompiled_sha256 -ne $sha -or $result[0].original_sha256 -ne $originalClass[0].sha256){throw 'Strict/original/emitted hashes disagree.'}
        $emittedHashChecks++;$strictResultChecks++
    }
}
if($originalHashChecks -ne 34 -or $emittedHashChecks -ne 51){throw 'Unexpected original/emitted read-back count.'}
$classes=@($dispositions.sources | ForEach-Object {$_.lastResults})
$matches=@($classes | Where-Object {$_.status -eq 'MATCH'})
$mismatches=@($classes | Where-Object {$_.status -eq 'MISMATCH'})
$unresolved=@($classes | Where-Object {$_.status -eq 'UNRESOLVED'})
if($classes.Count -ne 34 -or $matches.Count -ne 16 -or $mismatches.Count -ne 2 -or $unresolved.Count -ne 16){throw 'Final source dispositions incomplete.'}
if(@($dispositions.sources | Where-Object {$_.disposition -eq 'ACCEPTED_COMPLETE_MATCH_CLOSURE' -and -not $_.byteIdenticalToRaw}).Count){throw 'Accepted source unexpectedly repaired.'}
if((Hash $registeredManifest) -ne $final.manifestSha256){throw 'Manifest hash differs.'}
SaveJson ([ordered]@{schema='apollo-public-v4-evidence-readback-v1';readAtUtc=[DateTime]::UtcNow.ToString('o');measurementReruns=0;action='Read saved reports and bytes only; no compiler/verifier invocation.';originalClassHashAndMajorChecks=$originalHashChecks;emittedClassHashAndMajorChecks=$emittedHashChecks;strictSelectedHashChecks=$strictResultChecks;compactReportsPreserveEveryPropertyExceptOriginalOnlyArray=$true;uniqueSelectedOriginalClasses=$classes.Count;latestMatch=$matches.Count;latestMismatch=$mismatches.Count;latestUnresolved=$unresolved.Count;acceptedSourcesAllRawByteIdentical=$true;manifestSha256=$final.manifestSha256;passed=$true}) $destination
Write-Output ('evidenceReadback PASS original='+$originalHashChecks+' emitted='+$emittedHashChecks+' strictSavedResults='+$strictResultChecks)
