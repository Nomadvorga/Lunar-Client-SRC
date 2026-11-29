. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
if(Test-Path (Join-Path $evidence 'source-repairs.json')){throw 'Repairs already recorded.'}
$specs=@(
    [ordered]@{source='com/lunarclient/apollo/option/OptionsImpl.java';basis='Original method Signature attributes retain C extends Option<T,?,?>, T return and Optional<T>/BiFunction<Option<?,?,?>,T,T> types; erased code uses Option/Object. Explicit unchecked casts repair only lost source typing; they do not establish parity.';replacements=@(
        [ordered]@{old='object = this.registry.get(((Option)object).getKey())';new='object = (C)this.registry.get(((Option)object).getKey())';count=4},
        [ordered]@{old='Optional.of(object2)';new='Optional.of((T)object2)';count=1},
        [ordered]@{old='Optional.of(v)';new='Optional.of((T)v)';count=1},
        [ordered]@{old='T t4 = this.get(option);';new='T t4 = (T)this.get(option);';count=1},
        [ordered]@{old='T t3 = this.playerOptions.computeIfAbsent';new='T t3 = (T)this.playerOptions.computeIfAbsent';count=1},
        [ordered]@{old='biFunction.apply(option2, object)';new='biFunction.apply(option2, (T)object)';count=2}
    )},
    [ordered]@{source='com/lunarclient/apollo/network/NetworkOptions.java';basis='Class<?> cannot satisfy Enum.valueOf generic bound even after clazz.isEnum(); original invocation descriptor is (Class,String)Enum. A raw Class cast retains that erased invocation. No branch or annotation removed.';replacements=@(
        [ordered]@{old='Enum.valueOf(clazz, value.getStringValue())';new='Enum.valueOf((Class)clazz, value.getStringValue())';count=1}
    )}
)
$records=@(foreach($spec in $specs){
    $raw=Join-Path $rawRoot $spec.source; $candidate=Join-Path $sourceRoot $spec.source
    $before=[IO.File]::ReadAllText($raw); $after=[IO.File]::ReadAllText($candidate); $expected=$before
    foreach($replacement in $spec.replacements){
        $count=[regex]::Matches($expected,[regex]::Escape($replacement.old)).Count
        if($count -ne $replacement.count){throw ('Unexpected replacement occurrences: '+$replacement.old)}
        $expected=$expected.Replace($replacement.old,$replacement.new)
    }
    $normalExpected=$expected.Replace("`r`n","`n").TrimEnd("`n")
    $normalAfter=$after.Replace("`r`n","`n").TrimEnd("`n")
    if($normalExpected -cne $normalAfter){throw 'Changes beyond recorded casts/newline normalization.'}
    [ordered]@{source=$spec.source;rawPath=(Relative $raw);rawSha256=(Hash $raw);candidatePath=(Relative $candidate);candidateSha256=(Hash $candidate);basis=$spec.basis;replacements=$spec.replacements;exactReplacementTextEqual=($expected -ceq $after);newlineNormalizationOnlyBeyondReplacements=($expected -cne $after);rawCrlfCount=[regex]::Matches($before,"`r`n").Count;candidateCrlfCount=[regex]::Matches($after,"`r`n").Count;failedRawSnapshot='decompiled/roundtrip-candidates/apollo-public-v4/evidence/trials/raw-options/sources/'+$spec.source;compilerFailureLog='decompiled/roundtrip-candidates/apollo-public-v4/evidence/trials/raw-options/compile.log'}
})
SaveJson ([ordered]@{schema='apollo-public-v4-source-repairs-v1';repairs=$records;unchangedAnnotations=$true;classfileRepairs=$false;originalBasis='evidence/original-jdk8-verbose.txt';note='Source typing repairs only, not claims of structural match. Final dispositions retain every strict UNRESOLVED/MISMATCH.'}) (Join-Path $evidence 'source-repairs.json')
Write-Output ('recordedRepairedSources='+$records.Count)
