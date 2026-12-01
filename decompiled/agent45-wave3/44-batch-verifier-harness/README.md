# Isolated batch strict-verifier harness prototype

This harness reads an explicit JSON list of emitted class closures, makes a separate
read-only copy of each listed class set for each verifier, then invokes the named
current and historical `RecoveredClassVerifier.java` sources directly with Java's
source-file launcher. It does not copy, patch, wrap, or edit verifier source;
the Java launcher may compile the source transiently as part of normal source-file
execution.

The runner hashes the original JAR, closure manifest, every declared emitted class,
and both verifier sources. It checks the emitted class pins before and after each
invocation, confirms each isolated copy, and records verifier stdout, stderr, the
complete strict JSON report, and a command receipt under a unique run directory.
No source text is recompiled and no target class is loaded or executed by the
harness.

## Manifest format

Paths are relative to `-EmittedRoot`; each closure is listed explicitly. Every class
requires its exact entry path and SHA-256. The manifest does not certify that the
listed entries are a complete owner closure; that remains an upstream evidence
responsibility.

```json
{
  "schema": "batch-emitted-closures-v1",
  "closures": [
    {
      "id": "sample-owner",
      "entries": [
        {
          "entry": "example/Sample.class",
          "sha256": "0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"
        },
        {
          "entry": "example/Sample$Nested.class",
          "sha256": "abcdef0123456789abcdef0123456789abcdef0123456789abcdef0123456789"
        }
      ]
    }
  ]
}
```

## Use

From the repository root, on JDK 17 or later:

```powershell
powershell -ExecutionPolicy Bypass -File decompiled/agent45-wave3/44-batch-verifier-harness/Run-BatchVerifier.ps1 `
  -OriginalJar lunar-original.jar `
  -EmittedRoot path/to/emitted/classes `
  -ClosuresManifest path/to/closures.json
```

Defaults select the current verifier in `fabric-mod/tools/deobfuscation` and the
historical verifier retained under `decompiled/agent45-wave2/52-buffered-stream-recovery`.
Override the source paths only to identify another existing verifier pair. Results
are written to a unique child of
`fabric-mod/build/agent45-wave3/44-batch-verifier-harness/`; prior runs are not
overwritten. `-SelfTest` creates JDK-compiled synthetic fixtures in that build area,
checks one match and one deliberate mismatch with both verifiers, and is the only
validation performed for this prototype.

`COMPLETED_REPORTS_ONLY` means invocations and reports were collected, not that all
classes matched, that closures are complete, or that anything is accepted. Mismatches
remain visible and do not stop later invocations. Tool errors are reported separately.
The summary always sets `admission_decision` to `NOT_EVALUATED`; the harness does not
change oracle policy, merge results into admissions, or infer closure completeness.
