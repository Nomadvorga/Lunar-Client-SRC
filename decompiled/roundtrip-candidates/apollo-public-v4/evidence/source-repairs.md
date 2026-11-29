# Source-only typing repairs

Two of 29 selected source files have repairs; all 13 accepted sources remain exact byte copies of raw CFR. No classfile, annotation, original, shared tool, or verifier policy was changed.

`raw-options` produced 11 compiler errors and one emitted class. That class (`EmptyOptions`) was checked by the unchanged verifier in a supplemental invocation because the ordinary runner does not verify failed compilations. It is `UNRESOLVED` and is not counted as a match.

The candidate-only changes are the following eleven casts:

- `OptionsImpl`: four `(C)` casts on registry lookups assigned back to the `C extends Option<T,?,?>` parameter; two `(T)` casts on values passed to `Optional.of`; one `(T)` cast on `get(option)` assigned to `T`; one `(T)` cast on the map's previous `Object` value assigned to `T`; and two `(T)` casts on the second `BiFunction<Option<?,?,?>,T,T>.apply` argument.
- `NetworkOptions`: one raw `(Class)` cast passed to `Enum.valueOf`. A source `Class<?>` is not refined to `Class<T extends Enum<T>>` by `isEnum()`, while the original invocation descriptor is `(Class,String)Enum`.

The original method `Signature` attributes and erased instructions are retained in `original-jdk8-verbose.txt`. These casts repair source type checking, not behavior by assertion. `record-repairs.ps1` reconstructs the expected text from the original using exact replacement strings and occurrence counts, then checks the candidate. The only other differences are terminal newline normalization from the patch tool; both originals and candidates use LF. Raw and repaired SHA256 values and failed raw source snapshots are in `source-repairs.json`.

`typed-options` then compiles all five selected files with actual JDK8.0.492, emitting all five original classes. The unchanged strict verifier returns **five UNRESOLVED** for original `RuntimeInvisibleTypeAnnotations`. No repaired file is accepted, and no claim is made that annotations are their sole difference. The full original/candidate disassemblies remain available. The earlier 11 diagnostics, partial output comparison, exact commands, and hashes were retained without replay.
