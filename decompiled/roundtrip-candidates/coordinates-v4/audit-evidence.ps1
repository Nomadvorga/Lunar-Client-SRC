. "$PSScriptRoot/common.ps1"
$audit="$evidence/selected-audit.json"
if(Test-Path $audit){throw 'Completed audit must not be repeated'}
$records=@()
foreach($trial in @('trial-01-renderer-locals','trial-02-renderer-sequence')){
    $dir="$evidence/$trial"
    $names=Get-Content -Raw "$dir/names-full-facts.json"|ConvertFrom-Json
    $pruned=Get-Content -Raw "$dir/pruned-full-facts.json"|ConvertFrom-Json
    $changed=@()
    foreach($left in $names.results){
        $right=$pruned.results|Where-Object entry -eq $left.entry
        if(@($right).Count -ne 1){throw 'Frame selection changed'}
        $a=@{};$b=@{}
        foreach($d in $left.allDifferences){$a[$d.fact]=$d}
        foreach($d in $right.allDifferences){$b[$d.fact]=$d}
        foreach($key in @(@($a.Keys)+@($b.Keys)|Sort-Object -Unique)){
            $original=if($a.ContainsKey($key)){$a[$key].original}else{$b[$key].original}
            if($a.ContainsKey($key) -and $b.ContainsKey($key) -and $a[$key].original -cne $b[$key].original){throw 'Original comparison base changed'}
            $av=if($a.ContainsKey($key)){$a[$key].recompiled}else{$original}
            $bv=if($b.ContainsKey($key)){$b[$key].recompiled}else{$original}
            if($av -cne $bv){
                if(-not $key.EndsWith('/Code/StackMapTable')){throw "Frame pass changed non-frame fact: $key"}
                $changed+=[ordered]@{entry=$left.entry;fact=$key;candidateBefore=$av;candidateAfter=$bv}
            }
        }
    }
    $strict=@()
    foreach($stage in @('raw','types','names','pruned')){
        $r=Get-Content -Raw "$dir/$stage-strict.json"|ConvertFrom-Json
        $s=Get-Content -Raw "$dir/$stage-summary.json"|ConvertFrom-Json
        $selected=@(Get-ChildItem -LiteralPath $s.classes -Recurse -File -Filter '*.class')
        if($selected.Count -ne 3 -or $r.selected -ne $selected.Count -or $r.unresolved -ne 0 -or $r.original_missing -ne 0){throw 'Invalid emitted-scope strict gate'}
        foreach($p in $s.facts){if((Hash (Join-Path $s.classes $p.entry)) -cne $p.candidateSha256){throw 'Measured candidate drift'}}
        $strict+=[ordered]@{stage=$stage;selected=$r.selected;matched=$r.matched;mismatched=$r.mismatched;unresolved=$r.unresolved;originalMissing=$r.original_missing;originalOnlyCount=$r.original_only_count;allEmittedClassHashesVerified=$true}
    }
    $records+=[ordered]@{trial=$trial;strict=$strict;namesToPruned=[ordered]@{onlyStackMapTableChanged=$true;allChangedFacts=$changed;internalRawBytePreservationReport=(Record "$dir/frame-prune.json")}}
}
$capture=Get-Content -Raw "$evidence/trial-02-renderer-sequence/capture-result.json"|ConvertFrom-Json
$captureStrict=Get-Content -Raw "$evidence/trial-02-renderer-sequence/captured-strict.json"|ConvertFrom-Json
if($capture.status -cne 'STRUCTURAL_MATCH' -or $captureStrict.selected -ne 3 -or $captureStrict.matched -ne 3 -or $captureStrict.mismatched -ne 0 -or $captureStrict.unresolved -ne 0 -or $captureStrict.original_missing -ne 0){throw 'Final selected capture gate failed'}
foreach($r in $captureStrict.results){if((Hash (Join-Path $capture.stage.classes $r.entry)) -cne $r.recompiled_sha256){throw 'Final captured class drift'}}
$fieldGate=Get-Content -Raw "$evidence/trial-02-renderer-sequence/captured-field-audit.json"|ConvertFrom-Json
if($fieldGate.selected -ne 3 -or $fieldGate.rules.Count -ne 2){throw 'Capture gate selection mismatch'}
foreach($r in $fieldGate.classes){if(-not $r.normalizedForwardIdentity -or -not $r.normalizedInverseIdentity -or -not $r.authorizedRawGate.allOtherPostPoolBytesByteIdentical){throw 'Captured-field identity gate failed'}}
$identities=Get-Content -Raw "$evidence/original-identities.json"|ConvertFrom-Json
$allOriginals=@($identities|Where-Object {$_.entry -like "$prefix*"}|ForEach-Object {
    $id=$_;$selected=$captureStrict.results|Where-Object entry -eq $id.entry
    [ordered]@{entry=$id.entry;originalSha256=$id.originalSha256;major=$id.major;status=if($selected){$selected.status}else{'NOT_SELECTED_IN_V4'};selectedCandidateSha256=if($selected){$selected.recompiled_sha256}else{$null};ordinaryMatchClaim=$false}
})
if($allOriginals.Count -ne 12){throw 'Original Coordinates inventory incomplete'}
$plain='decompiled/roundtrip-candidates/coordinates-v3/evidence/trial-03-plain-exact-prefixes/report.json'
Json "$evidence/plain-prior-status.json" ([ordered]@{source='Existing v3 ordinary measurement; imported status only, not rerun';receipt=(Record $plain);report=(Get-Content -Raw $plain|ConvertFrom-Json);newOrdinaryTrial=$false;ordinaryManifestCreated=$false;adaptedResultsNotCountedAsOrdinary=$true})
Json $audit ([ordered]@{schema='coordinates-v4-selected-evidence-audit-v1';sourceTrials=2;maximum=3;completedMeasurementsRepeated=0;trialAudits=$records;capture=[ordered]@{selected=3;matched=3;mismatched=0;unresolved=0;originalMissing=0;originalOnlyCount=$captureStrict.original_only_count;twoExactRules=$fieldGate.rules;classIdentityGates=$fieldGate.classes};allTwelveOriginals=$allOriginals;ordinaryLedgerAdded=0;sharedToolSourcesModified=$false;protectedInputsUnchanged=$true})
Json "$evidence/protected-after-audit.json" @(Check-Protected)
[ordered]@{audit=(Record $audit);sourceTrials=2;selected=3;matched=3;allOriginals=$allOriginals.Count}|ConvertTo-Json -Depth 4
