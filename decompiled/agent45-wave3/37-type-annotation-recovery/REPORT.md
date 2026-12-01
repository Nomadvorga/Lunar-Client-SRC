# Task 37 — type-annotation recovery

Date: **2026-12-01**. Final disposition: **verified annotation-placement evidence for two candidates; no strict class recovery claimed**.

## Outcome

The task-local source set contains two small non-record candidates, copied from the readable CFR sources and kept under `sources/recovered/`:

| Candidate | Original type annotations | Compatibility-stub audit | Exact-target compile |
| --- | ---: | --- | --- |
| `CCCIIRCCRROOHRROOHRICOCRRIIHOO` | 4 `Nullable` field annotations | `SUPPLEMENTAL_ANNOTATION_EQUAL`, 4/4, no differences | Compiles, but emits 0 type annotations; audit reports 4 differences |
| `CCHCCRIHHCROOCROOIHHOOORCOOHIO` | 1 `Nullable` return and 1 `NotNull` return annotation | `SUPPLEMENTAL_ANNOTATION_EQUAL`, 2/2, no differences | Compiles, but emits 0 type annotations; audit reports 2 differences |

The compatibility compile uses task-local annotation stubs that add `ElementType.TYPE_USE`. Under those stubs the existing audit parses the full selected inventories and confirms equal annotation descriptors, values, target types, and type paths. Those results establish annotation-inventory equality only; the audit explicitly does not prove strict class parity, annotation declaration equivalence, runtime behavior, or whole-JAR parity.

The queue source contains two minimal compile normalizations from the readable decompilation: the raw `new LinkedList()` initializer was changed to `new LinkedList<>()`, and the decompiler's `Object` return in the generic iterator was retained with an explicit cast plus `@SuppressWarnings("unchecked")`. These changes are recorded in the task-owned source and are not presented as bytecode identity evidence.

The original JAR's `org.jetbrains.annotations.Nullable` and `NotNull` declarations allow `METHOD`, `FIELD`, `PARAMETER`, and `LOCAL_VARIABLE`, but not `TYPE_USE` (see `evidence/original-annotation-declarations.javap.txt`). Recompiling the same sources with task-local declarations that match those original targets compiles cleanly but puts the annotations only in `RuntimeInvisibleAnnotations`, not `RuntimeInvisibleTypeAnnotations`. The exact-target audit consequently finds the original 4 and 2 type annotations missing. This is the verified source-reproduction blocker: the source annotations alone cannot regenerate the original type-use attributes with the declarations supplied by the JAR.

## Strict verifier results

The unchanged `RecoveredClassVerifier` was run on the two generated top-level classes. It selected 2, matched 0, and returned `UNRESOLVED` for both because their field/method `RuntimeInvisibleTypeAnnotations` attributes are unsupported by that verifier. Its exit code is 1; the result is preserved at `evidence/strict/strict-result.json`.

A separate three-class closure run included the compiler-generated iterator inner class. It selected 3, matched 0, left the two annotated top-level classes unresolved, and reported the inner class as a mismatch. The differences include the synthetic outer-reference field name, constructor parameter metadata, and stack-map representation. The receipt is `evidence/strict/strict-closure-result.json`. This confirms the current source closure is not a strict structural recovery; it is not an annotation-audit failure.

## Compilation and evidence

- Compatibility-stub compile: `javac --release 17 -proc:none -Xlint:all -Werror`; exit **0**, no warnings or errors. Compiler/runtime versions and receipts are under `evidence/commands/` and `evidence/compile*`.
- Original-target compile: same strict options; exit **0**. Its output is separate under `evidence/compiled-exact-target/` and was not substituted for the compatibility-stub output.
- Original and generated `javap -p -s -c -v` dumps are retained under `evidence/javap/`.
- Per-candidate original/generated inventories and comparison reports are under `evidence/type-audit/`; original class hashes and source hashes are embedded in the reports.
- `evidence/original-type-use-inventory.json` inventories the original JAR using the existing `TypeAnnotationAudit` parser. Summary: **17,432** class entries, **15,651** parsed, **1,781** unresolved, **1,578** with type annotations.
- No target classes were loaded or executed. No shared tools or files outside this task directory were modified.

## Final claim boundary

Two plausible sources and their annotation placements were isolated and tested. Both candidates have a positive supplemental comparison only when compiled with deliberately widened task-local annotation targets. Since the original annotation declarations do not permit `TYPE_USE`, and strict structural verification is unresolved (with an additional inner-class mismatch), this task does **not** claim recovered bytecode identities or successful reproduction using the original declarations. The evidence supports a bounded, verified blocker rather than strict class recovery.

See `result.json` for the machine-readable disposition and `inventory.json` for task-owned file hashes.
