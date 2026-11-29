# Dependency frontier v4: selected measurement

Exactly one real invocation: **13 exact roots, 40 expanded ORIGINAL classfiles**, `--max-depth 1 --max-classes 64` (hard CLI maximum 200 expanded classes).
The 334 owner inventory includes 294 terminal references: 200 ORIGINAL at the depth boundary, 77 actual JDK names, 12 names in real supplied JARs and 5 MISSING. It is not a 334-class recovery or closure claim.

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Input manifest SHA-256: `3f2b7e1fe40274b824726a0728bc391a61fe8bd51af2efff1481c05c0999b7a4`.

Root evidence: **11 matchedplain** (7 lifecycle, 4 events), **2 adapted** (FPS/config). No FPS/config plain-javac match is asserted. Expanded set: 11 matchedplain, 2 adapted, 5 candidateonly, 22 unresolved.

The complete exact root list, source files and original batch manifests are in `../../selection.json` and `roots.txt`. `report.json` retains every measured edge and per-class observation. `source-origin-paths.json` adds exact existing raw .java path/hash lookups for these already measured owners; it changes no status or graph.

## Exact missing input barriers

Priority is deterministic: MISSING, AMBIGUOUS, then ORIGINAL source-recovery evidence gaps; shortest typed witness, then exact owner. The following five are static input gaps under the supplied files, not demonstrated runtime failures.

### 1. `com/mojang/authlib/minecraft/MinecraftSessionService`

Kinds: `descriptor`; structural occurrences: 1.

Exact typed witness:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  -> com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
  -> com/mojang/authlib/minecraft/MinecraftSessionService
```

Referring class origin: `lunar-original.jar!/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class`.

Raw source origin (unverified): `decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java`; SHA-256 `f35983c59ad066c427ae5c93f5053d6c3bd81928618caf4187d356a07229b625`.

### 2. `com/mojang/authlib/properties/PropertyMap`

Kinds: `descriptor`; structural occurrences: 1.

Exact typed witness:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  -> com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
  -> com/mojang/authlib/properties/PropertyMap
```

Referring class origin: `lunar-original.jar!/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class`.

Raw source origin (unverified): `decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java`; SHA-256 `f35983c59ad066c427ae5c93f5053d6c3bd81928618caf4187d356a07229b625`.

### 3. `com/moonsworth/lunar/ichor/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`

Kinds: `annotation`; structural occurrences: 7.

Exact typed witness:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  -> com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
  -> com/moonsworth/lunar/ichor/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

Referring class origin: `lunar-original.jar!/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class`.

Raw source origin (unverified): `decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java`; SHA-256 `f35983c59ad066c427ae5c93f5053d6c3bd81928618caf4187d356a07229b625`.

### 4. `io/sentry/Attachment`

Kinds: `methodcode`; structural occurrences: 4.

Exact typed witness:

```text
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  -> com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO
  -> io/sentry/Attachment
```

Referring class origin: `lunar-original.jar!/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.class`.

Raw source origin (unverified): `decompiled/render-complete/raw/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java`; SHA-256 `18bc47150482709df478260dc5477a0c94fa1a200ce6fefd5cb8999b98824e31`.

### 5. `io/sentry/Hint`

Kinds: `methodcode`; structural occurrences: 3.

Exact typed witness:

```text
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  -> com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO
  -> io/sentry/Hint
```

Referring class origin: `lunar-original.jar!/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.class`.

Raw source origin (unverified): `decompiled/render-complete/raw/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java`; SHA-256 `18bc47150482709df478260dc5477a0c94fa1a200ce6fefd5cb8999b98824e31`.

## Next source-recovery evidence gaps

These classes exist in the original JAR. Their status concerns recovered-source proof, not missing class bytes. The full ranked list has 226 such gaps and remains separate from the five MISSING input barriers.

- `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO`: **unresolved**; exact archive `lunar-original.jar!/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class`; source origin `decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java`.
- `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRIHCRIRROOHHOHCCHOCIICHHIRRHR`: **unresolved**; exact archive `lunar-original.jar!/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.class`; source origin `decompiled/render-complete/raw/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java`.
- `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`: **unresolved**; exact archive `lunar-original.jar!/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`; source origin `decompiled/render-complete/raw/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
- `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HHIICHROIRHHCIRCIIOCOOHICCRIOC`: **unresolved**; exact archive `lunar-original.jar!/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HHIICHROIRHHCIRCIIOCOOHICCRIOC.class`; source origin `decompiled/render-complete/raw/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HHIICHROIRHHCIRCIIOCOOHICCRIOC.java`.
- `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`: **unresolved**; exact archive `lunar-original.jar!/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class`; source origin `decompiled/render-complete/raw/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java`.
- `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`: **unresolved**; exact archive `lunar-original.jar!/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class`; source origin `decompiled/render-complete/raw/com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java`.

## Bounds and interpretation

Edges (distinct source/target/kind): `inheritance` 40, `interfaces` 27, `annotation` 63, `descriptor` 253, `methodcode` 520, `metadata` 87, `bootstrap` 145. There are zero class-shaped reflection strings in this real scope; fixtures include both an existing-class string and a false missing-class string.

40 expansions reached the depth bound with no class-budget exhaustion. Cycles are visited once. Supplied/JDK entries are leaves. Generic Signature and StackMapTable attributes remain opaque. Bootstrap rows and code operands prove symbolic references only; dispatch, execution, reflection targets and full JVM verification remain unproven.

**27 self-test checks and 50 independent readback checks passed.** No target client execution, shared-input write, Git, network, Gradle or subagent operation occurred. Receipts preserve command arguments, source hashes, exits, stdout/stderr and output hashes. Completed tests and the selected graph were not replayed.
