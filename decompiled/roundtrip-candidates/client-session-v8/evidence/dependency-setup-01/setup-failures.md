# Dependency construction failure, actual numeric exit 1

Command: `node decompiled/roundtrip-candidates/client-session-v8/dependencies.mjs`

The first construction assumed FilenameUtils was present in the original archive. It was absent. Fail-closed exact-supplier selection stopped before any compiler invocation. The 16 partially extracted genuine dependency entries are retained in `partial-view.zip` with a full checked inventory. `dependencies.mjs` beside this report is the exact source used by this failed attempt.

Complete stderr returned by the shell:

```
file:///D:/projects/Lunar-client-crack/decompiled/roundtrip-candidates/client-session-v8/dependencies.mjs:46
  if (matches.length !== 1) throw Error('Missing/ambiguous genuine supplier '+entry+' matches='+matches.length);
                                  ^

Error: Missing/ambiguous genuine supplier org/apache/commons/io/FilenameUtils.class matches=0
    at file:///D:/projects/Lunar-client-crack/decompiled/roundtrip-candidates/client-session-v8/dependencies.mjs:46:35
    at ModuleJob.run (node:internal/modules/esm/module_job:343:25)
    at async onImport.tracePromise.__proto__ (node:internal/modules/esm/loader:681:26)
    at async asyncRunEntryPointWithESMLoader (node:internal/modules/run_main:117:5)

Node.js v22.22.3
```

This is a dependency setup failure, not a target compiler hypothesis. A genuine existing Commons IO 2.15.1 cache archive was subsequently found by a filename-only search of the known Gradle dependency cache, pinned before reading, and selected solely for its unchanged FilenameUtils declaration. No runtime behavior or version equivalence is claimed. The corrected construction has a separate working output path and captured invocation.
