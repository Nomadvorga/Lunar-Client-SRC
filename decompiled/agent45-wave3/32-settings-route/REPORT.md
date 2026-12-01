# Task 32 — main-menu SETTINGS route boundary

Status: **COMPLETE_SCOPE_LIMITED_ABSENCE**. This is a static, main-JAR-only result; no concrete runtime implementation was recovered or claimed.

## Result

The supplied `lunar-original.jar` proves the main-menu SETTINGS route and its dispatch boundary:

- the main-menu callback selects the SETTINGS route;
- the route is allocated at ordinal 3 with authentication disabled;
- the route lambda obtains the bridge holder's stored reference and invokes the bridge's abstract factory;
- the queued display helper supplies a null parent to that factory path;
- the holder setter stores the incoming bridge and calls `enable()` after storage.

The supplied main JAR does **not** prove the concrete provider. The complete original-byte indexes measured zero bridge descendants, zero screen descendants, zero exact setter invocations, zero setter bootstrap handles, zero factory code providers, and zero screen allocations. The only factory declaration is abstract, and the only exact factory invocation is the SETTINGS route lambda.

`Optional.of("Options")` remains a marker method on the screen interface, not the SETTINGS factory result. The 13 module option controls and the general native settings panel were not connected to this route.

## Exact unresolved boundary

Within the supplied main JAR, the following remain unresolved:

1. the object allocated or otherwise supplied to the bridge-holder setter;
2. the concrete bridge implementation;
3. the concrete Options-screen implementation;
4. the body/provider behind the abstract factory;
5. any route connection to the separate module-controls/native-settings subsystem.

This absence claim is limited to ordinary declarations, Code operands, and bootstrap rows in the supplied indexed main JAR. It does not assert absence from an external loader, version-specific archive, native entry point, reflection/proxy path, transformed class, or runtime-generated class.

## Evidence and reproduction

The task directory contains:

- `static-manifest.json`: SHA-256/size records for the original JAR, pinned local Vineflower JAR, seven extracted original classes, and seven `javap` outputs;
- `index-evidence.json`: independent full-stream reproduction of the complete-index predicates;
- `javap/`: original-byte `javap -p -c -s -v` output for the bridge, holder, screen interfaces, route, dispatcher, and navigation owners, with stable semantic filenames;
- `vineflower-selected/`: task-owned Vineflower output, when the local decompiler emitted selected source files;
- `static-verification.json`: isolated evidence/hash/predicate verification;
- `trace-indexes.mjs` and `run-index.ps1`: complete-index reproduction and receipt generation;
- `run-static.ps1`: local original-byte extraction, `javap`, and pinned Vineflower comparison command;
- `result.json` and `inventory.json`: durable result and owned-file inventory.

The pinned local Vineflower artifact was used read-only: `decompiled/tools/vineflower/vineflower-1.12.0.jar`, SHA-256 `1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d`, 1,633,863 bytes. Vineflower output is comparison evidence only and is not treated as original-source identity.

The five complete index hashes match `fabric-mod/build/deobfuscation/bytecode/report.json`: `classes.csv`, `inheritance.csv`, `methods.csv`, `references.csv`, and `bootstrap-linkage.csv`. The complete index reports 17,432 class entries, 25,198 inheritance rows, 227,207 methods, 1,139,661 instruction-reference sites, and 47,198 bootstrap rows.

No target/client/native code was launched; no compiler or network was used; no shared files were modified; no external provider was investigated or named.

## Commands

```text
node decompiled/agent45-wave3/32-settings-route/trace-indexes.mjs
& decompiled/agent45-wave3/32-settings-route/run-static.ps1
node decompiled/agent45-wave3/32-settings-route/verify-static.mjs
```

The command receipts and output hashes are retained under `receipts/` and in `static-manifest.json`.
