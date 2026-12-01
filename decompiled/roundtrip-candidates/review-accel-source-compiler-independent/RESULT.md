# Independent read-only audit: `OriginalSourceCompiler.java` performance change

## Conclusion

Static comparison finds the published optimization **behavior-preserving for the bounded runner invocation contract**: ordered compiler options, encoding, source/classpath values, lookup-only exact-name exclusions, requested/observed logs, compile exit signaling, partial-output inventory, and coordinator failure/status handling are unchanged. The changed `list` fast path only avoids binary-name inference when the requested classpath package (including recursive descendants) cannot contain any validated excluded binary name. The NUL-argument parser replacement preserves empty, leading, repeated, and trailing fields.

This is a source audit plus narrow synthetic wrapper differential, not a Lunar build, project-input replay, oracle run, or speed benchmark. It does **not** establish measured speedup. Saved production evidence shows that the current path was used successfully for one selected implementation: one exact hidden class was requested and observed, compile and strict-verifier exits were zero, and the selected comparison matched. That receipt is a single current-path success, not a before/after performance comparison.

## Change under review

- Current worker: `fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java` (126 lines; SHA-256 `b5570cceed5760e6ad32ab914e955ce8cf11da2c5de4074baa6955427b98f21b`).
- Pinned previous worker: `decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/c4a5854fe3a42fa87518b83a26be410466ac60ced9de6717852675c6ea6baa1b/OriginalSourceCompiler.java` (76 lines; SHA-256 `c4a5854fe3a42fa87518b83a26be410466ac60ced9de6717852675c6ea6baa1b`).
- The current worker and the `render-resource-extensions-v11` and `render-resource-extensions-v11-retry` saved source snapshots are byte-identical at SHA-256 `b5570cceed5760e6ad32ab914e955ce8cf11da2c5de4074baa6955427b98f21b`.
- Material code deltas: (1) move compiler/task execution into package-private `compileSources`; (2) compute exact hidden packages and their ancestors, and bypass wrapping/filtering `StandardJavaFileManager.list` unless that classpath lookup could contain a hidden class; (3) replace regex `String.split("\\x00", -1)` with a direct NUL scan preserving the terminal empty field. Exclusion validation, `getJavaFileForInput`, `getFileForInput`, compiler construction/task arguments, completion logs, and process exit remain the same.

## Invocation contract and evidence pins

`OriginalRoundtrip.java:146-172` builds the target arguments in this order:

1. Launcher-only `-J-Xmx768m` (removed before writing the compiler argument file).
2. `-proc:none -implicit:none -encoding UTF-8 -g:none`.
3. Java 8 compiler: `-source <release> -target <release>`; newer compiler: `--release <release>`.
4. `-sourcepath <fresh empty-sourcepath>`.
5. `-classpath <classpath entries joined in manifest order using the platform path separator>`.
6. `-d <fresh classes directory>`.
7. Explicit sources in manifest order.

With no hidden classes, the external command is `<javac> -J-Xmx768m @<compiler.args>`. With hidden classes, the coordinator compiles the worker via host `ToolProvider` using `--release 8 -proc:none -implicit:none -encoding UTF-8 -d <worker-classes> <worker-source>`, writes the exact target args as UTF-8 NUL-delimited fields, and invokes `<java beside selected javac> -Xmx768m -cp <worker-classes> OriginalSourceCompiler --arguments <file> --source-count <N> --hidden-classes <ordered comma-separated names>`. The worker passes the extracted options and sources without modification to `JavaCompiler.getTask`; classpath order, encoding, source order and all target options are identical to the direct path. `-J-Xmx768m` is correctly limited to the direct javac launcher and is not a compiler option in the worker path.

Concrete saved invocation: `render-resource-extensions-v11-retry/evidence/original-roundtrip/run/compiler.args` records `-proc:none`, `-implicit:none`, UTF-8, `-g:none`, `--release 17`, the empty source path, original JAR as the sole classpath entry, fresh output directory, and one explicit source in that order. Its `command-receipts.json#/commands/2` records the worker command and exit 0. `compile.log` records the same exact hidden binary name under requested and observed, then unchanged `classfile_rewriting=false` / `target_classes_loaded_or_executed=false` markers. `report.json` records `STRUCTURAL_MATCH`; `command-receipts.json#/commands/3` records strict verifier exit 0. `evidence/validation.json` passes all 38 listed checks, while explicitly leaving coordinator admission false.

The worker continues to reject missing `-proc:none` or `-implicit:none`, and its option whitelist still admits only the existing flags and option/value pairs (`-encoding`, release/source/target, sourcepath, classpath, destination). The runner fixes the exact option order before the worker is called. Classpath class exclusions are exact binary-name matches only and are limited to `StandardLocation.CLASS_PATH`; returned files are not rewritten. Other locations, kinds, packages, and compiler lookups are delegated unchanged.

## Failure, log, and gate behavior

- Compiler diagnostics still use the task's default diagnostic handling; coordinator `ProcessBuilder` merges worker stdout/stderr into `compile.log`.
- After task return the worker still prints requested and sorted observed exclusions plus the two unchanged false markers, then exits 0 for success or 1 for compile failure. Exceptions still escape `main` and produce a failed worker process.
- The coordinator still stores the compiler exit and complete generated `.class` inventory (including partial compiler-failure outputs), assigns `COMPILE_FAILED` on nonzero exit, and only invokes the verifier after exit zero. Verifier exit, nonempty output, selected-scope success, and unchanged input/launcher checks still control final status.
- Annotation processing remains disabled by `-proc:none`; implicit compilation remains disabled by `-implicit:none`; `-sourcepath` remains an explicitly created empty directory. The supplied source objects remain only the manifest-selected explicit paths. This preserves the existing contract but is not a general proof that every compiler or environment can never discover source through ambient mechanisms.
- The optimization does not hide source implementations or filter boot/module/platform lookup. It filters only the exact requested binary names returned through the three existing `CLASS_PATH` file-manager methods; source units are passed separately as explicit compilation units. The manifest preflight still verifies every hidden name exists in the untouched original JAR.

## Test scope and limitations

- Synthetic wrapper test attempt: the available test JDK is Temurin 25.0.4. It built the current worker and synthetic-only sources in isolated review-directory outputs. The differential did **not** complete: `javac` returned “file not found” for the pinned prior-worker snapshot path when asked to build that snapshot, despite read-only inspection of that snapshot succeeding. The harness therefore did not produce a complete paired exit/log/class-inventory comparison; no equivalence result is claimed from this attempt. No Lunar source/class, original JAR, or project candidate was an input.
- Existing harmless acceleration-suite tests: Node's `node --test` over `strict-json.test.cjs`, `plan.test.cjs`, `order-source.test.cjs`, and `throughput-bench.test.cjs` completed **76/76 passing**. This suite does not exercise `OriginalSourceCompiler`; it creates synthetic metadata and temporary files only. Benchmark numbers printed by the suite concern other synthetic tools and are not compiler-worker speedup evidence.
- The repository's `OriginalRoundtrip --self-test` was not run because it writes to the shared `fabric-mod/build` tree. No project compiler, oracle, target execution, Git, download, or shared-file edit was performed.
- The incomplete wrapper attempt's fixture sources and class outputs were removed after recording the failure. Only this report and `pins.json` remain in the review directory.
- No before/after timing was collected for the worker. Existing saved evidence (`acceleration-research-v1/05-tool-and-parse-cache/RESULT.md:29-37,103-107`) explicitly distinguishes saved receipts from new measurements and says production wall-time/speedup was not measured.

## Pins and locations

`pins.json` records the hashes, byte counts, paths, and line ranges used for this review, including the exact worker/coordinator sources, previous worker snapshot, saved invocation receipts and current tool-evidence report. All audit artifacts are confined to `decompiled/roundtrip-candidates/review-accel-source-compiler-independent/`.
