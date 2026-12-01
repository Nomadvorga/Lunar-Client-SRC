# Render math source recovery v11 — zero-addition handoff

**Sealed proposal: 0 ordinary + 0 adapted identities.**

The v11 pass tested one untouched, unreserved transform-source scope. The source's complete original-JAR prefix closure contains 14 class entries, but the official JDK 17 roundtrip compiler exited 1 and emitted no classes. The strict verifier was consequently not run; no entries are accepted or certified.

The retained attempt is under `decompiled/roundtrip-candidates/render-math-v11/`, with runner output in `evidence/attempt-01/` and source/closure/exclusion evidence in `evidence/scope-audit.json`. Its unique build scratch is `fabric-mod/build/deobfuscation/original-roundtrip/render-math-v11-transform/`. The compile diagnostics include unresolved nested client declarations and an invalid decompiler-produced `extends Record` class. No speculative edits, stubs, classpath exclusions, verifier changes, target execution, or runtime test were used.

The recorded exclusion check found no exact class overlap with the inspected reservation ledger or named prior render-math, render-resource, and HUD proposal records. This is a bounded check, not evidence of exhaustive source discovery. No whole-client or runtime-readiness claim is made. The candidate's `inventory.json` is the terminal file for this sealed handoff; its hash is reported separately to avoid a circular inventory hash.
