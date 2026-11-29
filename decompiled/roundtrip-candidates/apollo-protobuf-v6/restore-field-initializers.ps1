. "$PSScriptRoot/common.ps1"
if (Test-Path "$Own/evidence/field-initializer-repairs.json") { throw 'Source repair already recorded.' }
$Selection=Get-Content "$Own/selection.json" -Raw | ConvertFrom-Json
$Changes=@()
foreach ($s in $Selection.sources) {
    $p=$s.candidate; $Text=[IO.File]::ReadAllText((Join-Path $Root $p)); $Name=[IO.Path]::GetFileNameWithoutExtension($p)
    if ((Hash $p) -ne $s.raw_sha256) { throw 'Unexpected pre-repair source.' }
    $Pattern='(?s)    static \{\r?\n        internalValueMap = (new Internal\.EnumLiteMap<'+[regex]::Escape($Name)+'>\(\)\{.*?\r?\n        \});\r?\n        VALUES = '+[regex]::Escape($Name)+'\.values\(\);\r?\n    \}'
    $m=[regex]::Match($Text,$Pattern)
    if (-not $m.Success) { throw "Initializer source not exact $p" }
    $OldDeclaration="    private static final Internal.EnumLiteMap<$Name> internalValueMap;"
    if (-not $Text.Contains($OldDeclaration)) { throw 'Missing declaration.' }
    $NewDeclaration="    private static final Internal.EnumLiteMap<$Name> internalValueMap = $($m.Groups[1].Value);"
    $New=$Text.Replace($OldDeclaration,$NewDeclaration).Replace($m.Value,'    static {'+"`n"+"        VALUES = $Name.values();"+"`n"+'    }')
    [IO.File]::WriteAllText((Join-Path $Root $p),$New,[Text.UTF8Encoding]::new($false))
    $Changes += [ordered]@{source=$s.source;before_sha256=$s.raw_sha256;after_sha256=Hash $p;old_declaration=$OldDeclaration;new_declaration=$NewDeclaration;old_static_block=$m.Value;new_static_block='VALUES initialization retained after internalValueMap field initializer';bytecode_basis='Original <clinit> initializes enum constants, compiler values array, anonymous EnumLiteMap, then VALUES. Restoring the map initializer at its field declaration preserves this executable sequence while testing source traversal and InnerClasses encounter order. No annotations, methods, frames, or attributes are deleted.'}
}
Save "$Own/evidence/field-initializer-repairs.json" ([ordered]@{hypothesis='Moving the anonymous EnumLiteMap expression from the trailing static block to its original-style field initializer can change javac InnerClasses encounter order without changing enum operations or stripping metadata.';changes=$Changes;known_outer_frame_and_Deprecated_failures_left_intact=$true;complete_source_scope_required_for_full_acceptance=$true})
$Manifest=Get-Content "$Own/evidence/raw-enums-manifest.json" -Raw | ConvertFrom-Json
$Manifest.id='apollo-protobuf-v6-field-initializers'
Save "$Own/evidence/field-initializers-manifest.json" $Manifest
Write-Output "Restored $($Changes.Count) source field initializers."
