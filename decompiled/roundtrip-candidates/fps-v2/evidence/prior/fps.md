# FPS original roundtrip batch

**COMPILE_BLOCKED: latest filtered JDK17 attempt has 10 errors, 1 selected
original class, 0 emitted classes and 0 verified matches.** A controlled plain
JDK17 run has 11 errors. No source or behavioral equivalence is claimed.

`docs/generated/native-module-traces.csv:25` uniquely identifies FPS by its
original ID. `HUD-EVENT-FLOWS.md:116-142,182-187` agrees with the original JAR:
the FPS package contains one physical class with four methods and no owned
helper classes. Its exact owner is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

The original class is major **61**, so the manifest uses **release 17**. No
recovered-overlay file exists for this owner. The candidate preserves the raw
CFR source, apart from one redundant final newline. No speculative source
repair was applied. The original shared HUD/config/lifecycle classes remain
dependencies in `lunar-original.jar`.

The original constructor attaches the typed renderer at `(70,46)`, `TOP_LEFT`,
with option-factory arguments `(10,18,22,50,56,62)`. Constructor PC49/CP43 creates
the Boolean2ObjectFunction whose original target is private synthetic
`CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Z)Ljava/lang/String;`. That method reads
`reverseOrder` at PC5, calls `bridge$getDebugFPS()` at PC34, updates the `fps`
translation argument at PC42 and formats at PC46. The selected CFR source
inlines the callback into a lambda; its exact original method identity and
metadata remain unverified.

The historical unfiltered run can be reproduced from the repository root:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps/reproduce.ps1
```

That historical script does not implement the new optional lookup filter. It
reads `tools/deobfuscation/roundtrip-batches/fps.json`, runs javac
25.0.4 with `-J-Xmx768m --release 17 -proc:none -implicit:none` and an empty
sourcepath, and writes proof only below
`build/deobfuscation/roundtrip-agent-fps/`. The classpath consists of the original
JAR and the existing repository Fastutil 8.5.15 JAR, evidenced by the original
callback descriptor. The exact absolute command is in `compile-command.json`.

Historical compilation exits **1** with **11 errors** and **zero classes**. Its principal
exact error is:

```text
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC clashes with class of same name
```

That class exists in the original JAR alongside the FPS package using the same
prefix. Further class/package overlaps obstruct the settings-group and shared
HUD imports. javac also reports an unimplemented inherited
`RRHOIIORCCIIIOHRICCCOIRCCORIII()` method. The original superclass contains that
method with `ACC_PUBLIC, ACC_SYNTHETIC`; the retained verbose javap evidence
shows its delegating body at PCs 0-4. The secondary incompatible generic-return
diagnostic is recorded without claiming it is independent of unresolved types.

Full exact errors are in `compile.txt`; original disassembly is in
`original-javap.txt`, `dependency-javap.txt` and `dependency-base-javap.txt`.
The original-JAR-only baseline produced the same 11 errors and zero classes
(`compile-initial.txt`). No dependency filtering, metadata changes, renames,
invented overrides or stubs were used to suppress these blockers.

`RecoveredClassVerifier.java` was unchanged and was not run because compilation
failed. The reproducer invokes it conditionally after successful compilation.
Original/candidate/dependency hashes, original method PCs, result, blockers and
proof hashes are recorded in
`decompiled/roundtrip-candidates/fps/evidence/evidence.json` relative to the
repository root. The same durable directory contains `compile-result.json`
(all 11 diagnostics and the invocation) and `strict-comparison.json` (one
selected class, all selected hashes, null unmeasured differences and blockers).
The original JAR contains 18,610 ZIP entries and 17,432 unique class entries;
the durable comparison omits the original-only names. Resolving the original
dependency namespace/synthetic-API obstacles is
necessary before an FPS roundtrip can be measured.

## Filtered lookup follow-up

The manifest now adds exactly one `hiddenClasspathClasses` value:

```text
com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
```

An exact scan of all seven ancestor packages of the selected FPS source finds
only that class entry in the original JAR (3,085 bytes, SHA-256
`91c124b4865724934530fcd430055abf74778e43dc54fac2670f9aa6488ad2a6`). The
pre-change manifest is preserved byte-for-byte as
`evidence/manifest-before-classpath-filter.json`, SHA-256
`f2d77631f26f8c908edd9072a31826e10dfd20b1e3b4591eee379861b9e6877d`, under the
FPS candidate directory. The current manifest hash is
`16aa5dea5c82c07b215baf6cb15e6bfce4538c219af12228952b7813660ca294`.

`OriginalRoundtrip.java` was invoked with the JDK21 launcher and the actual
JDK17 compiler. A fresh reproduction requires a fresh output directory:

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' -Xmx768m fabric-mod/tools/deobfuscation/OriginalRoundtrip.java --workspace-root . --manifest fabric-mod/tools/deobfuscation/roundtrip-batches/fps.json --output fabric-mod/build/deobfuscation/roundtrip-agent-fps/filtered-jdk17-rerun --javac 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe' --timeout-seconds 180
```

The completed filtered run is in
`build/deobfuscation/roundtrip-agent-fps/filtered-jdk17-attempt-01/`. Its worker
uses javac **17.0.19**, `--release 17 -proc:none -implicit:none -g:none`, UTF-8,
an empty sourcepath and a 768 MiB heap limit. The compiler confirms the one
requested class was observed and hidden; classfile rewriting and target-class
execution are false. Compilation exits **1**, with **10 errors** and **zero
classes**. The unchanged verifier consequently does not run.

The controlled comparison in `plain-jdk17-attempt-01/` uses the same coordinator,
JDK21 launcher, JDK17 compiler and source, with the preserved manifest. It exits
**1** with **11 errors** and zero classes. Thus the filter removes exactly the
source-package clash; this is a measured diagnostic improvement, not compiled
or structural parity. The other ten diagnostics retain their original messages,
locations and source lines. The colliding classes for settings and HUD imports
are not selected-source package ancestors and were not hidden.

The remaining abstract-method error was traced through the original interface
and superclass. Interface
`ORHHHIOORROROCCHCIRHHCIHHHIHRC/RRHICHRIRRRCORIIIOICHIOIROCCRO` requires
`RRHOIIORCCIIIOHRICCCOIRCCORIII()` returning
`ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI`. The shared
superclass's existing implementation is `ACC_PUBLIC|ACC_SYNTHETIC`; its PC1
invokes `HRCHIIOIOHCCICORIOHHCRROCCOHIH()`, whose nonsynthetic implementation
returns the original field at PC1. The delegate's narrower return interface
extends the required return interface.

Neither method is referenced by the original FPS class or candidate. There is
therefore no FPS invocation to rewrite to the nonsynthetic delegate. Adding a
new forwarding override in FPS would introduce a method absent from the
original four-method owner. No such override, abstract-class change or other
source repair was applied. The candidate hash remains
`6920bd0e2dd7a2a10b1903961f1b8a6526943bbb72c75a0ccaaa1cb3074c0d53`.

The durable FPS `evidence/` directory now also contains
`hidden-classpath-derivation.json` and `filtered-jdk17-attempt-01.json`, including
the complete command boundaries, input/tool/compiler hashes, selected
hashes/status/null unmeasured differences, exact diagnostic references,
controlled-baseline result, original synthetic API instructions and limits.
Historical evidence and failed build attempts are retained. Full logs remain in
the assigned build directory; no original-only class-name list is duplicated.
