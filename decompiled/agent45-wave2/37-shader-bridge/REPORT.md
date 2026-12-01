# Task 37 — original shader detection and provider boundary

Status: **STATIC_FLOW_RESOLVED_BACKEND_UNRESOLVED**. New original-bytecode proof was obtained. Both shader detection paths, their absence defaults, registration/lookup semantics, disable dispatch and representative visual consumers are resolved within the supplied main JAR. The actual shader backend implementations are absent from its original class hierarchy. No runtime, provider compatibility, source identity, or whole-client readiness is claimed.

Only `decompiled/agent45-wave2/37-shader-bridge/` was written. No shared source, admission, sealed candidate, or Task 09 helper was changed. Gamma calculation/restoration and confirmation-screen lifecycle remain Task 09's scope; this report stops at the calls into the existing apply helper.

## Evidence and identities

Original input: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The following are aliases for navigation only. They do not rename original identities. Full owners, descriptors, source hashes and exact operands are machine-readable in `evidence/inputs.json` and `evidence/verified-boundaries.json`.

| Alias | Original internal class name |
| --- | --- |
| L / lighting | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HHIICHROIRHHCIRCIIOCOOHICCRIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| B / bridge-facade | `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` |
| P / config-provider | `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` |
| C / config | `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` |
| S / shader-commands | `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/RRHICHRIRRRCORIIIOICHIOIROCCRO` |
| R / external-registry | `com/moonsworth/lunar/client/RRHICHRIRRRCORIIIOICHIOIROCCRO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` |
| M / external-marker | `com/moonsworth/lunar/client/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| X / external-shader | `com/moonsworth/lunar/client/RRHICHRIRRRCORIIIOICHIOIROCCRO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| G / gecko-gate | `com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH` |

All source paths in the next sections are `decompiled/render-complete/readable/<original-owner>.java`, unless otherwise stated. Source line numbers refer to CFR navigation sources; bytecode offsets refer to original Code. The JAR's LineNumberTable numbers are a separate coordinate system.

## 1. Lighting detection: two evaluated paths, both absent → false

Entry: `L.HIHIOORROORIICRIHCRIIHRRHIRHOR(Z)V`, source lines 47–51; original `evidence/lighting.javap.txt:640–685`.

| Step | Original offsets | Proven behavior |
| --- | --- | --- |
| Path A lookup | 4 | Call `B.OHHIIRHIHORROIHCOCCRIHCRRHRCHC()Ljava/util/Optional;`. |
| Path A map/default | 7, 12, 15–19, 25, 28 | Bootstrap 1 binds the config mapper; `Optional.map`, boxed `false`, `orElse`, unbox, store local 2. |
| Path B lookup | 29, 31 | Load **X.class**, call `R.ROHRORIOICHORHHHCRCIIRRHCCCOIR(Ljava/lang/Class;)Ljava/util/Optional;`. |
| Path B map/default | 34, 39, 42–46, 52, 55 | Bootstrap 2 binds the external mapper; same absent → false, store local 3. |
| Combine | 56–61 | `A || B` chooses confirmation at 64; both false jump to apply boundary at 98/99. |

Both lookups/maps execute before the combining branches. A true A value does **not** short circuit evaluation of B. A provider exception can therefore prevent confirmation even when the other path was already true. There is no exception handler in this method converting a failure into false.

Path A mapper is the original synthetic method:

```text
L.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)Ljava/lang/Boolean;
```

At offset 1 it calls `P.getConfig()` with return descriptor `Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;`; at 6 it calls `C.hasShaders()Z`, then boxes at 11. Evidence: `lighting.javap.txt:1150–1159`, bootstrap 1 at 1182–1186; source line 49. `getConfig()` returning null would throw at offset 6; the absence fallback does not cover that case.

Path B mapper is:

```text
L.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
(Lcom/moonsworth/lunar/client/RRHICHRIRRRCORIIIOICHIOIROCCRO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)Ljava/lang/Boolean;
```

At offset 1 it calls `X.lunar$areShadersEnabledInConfig()Z`. False jumps at 6 to false at 27 and never asks for the pack. Otherwise it loads the **case-sensitive literal `(off)`** at 9, calls `X.lunar$getShaderPack()Ljava/lang/String;` at 12, and calls `String.equals(Ljava/lang/Object;)Z` on the literal at 17. The predicate is `enabledInConfig && !"(off)".equals(pack)`. Evidence: `lighting.javap.txt:1122–1139`, bootstrap 2 at 1187–1191; source line 50.

Consequences of that exact predicate, without assumptions about possible backend return values:

| Registry result/config flag/pack | B result |
| --- | --- |
| No X entry | false |
| Present, enabled false, any pack | false; pack getter is not called |
| Present, enabled true, `(off)` | false |
| Present, enabled true, another string, including `OFF`, `(OFF)` or empty | true |
| Present, enabled true, null | true: literal-receiver `equals(null)` is false |
| Any getter throws | Exception propagates; no false fallback here |

These are config/provider predicates. They do not prove that a shader program is compiled, selected on the GPU, rendering a frame, or in a shadow pass. Neither is established as equivalent to Iris `isShaderPackInUse()`.

## 2. What the bridge implementation actually supplies

### Path A: nullable static bridge field, not auto-discovery

`B.OHHIIRHIHORROIHCOCCRIHCRRHRCHC()Ljava/util/Optional;` reads `B.OHIHHCRIHHOROCHIIICHCRIRROORII:LP;` at 0, calls `Optional.ofNullable` at 3, and returns at 6. Its setter is:

```text
B.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)V
```

The setter is only `aload_0; putstatic` at 1; `return` at 4. It has no one-time guard, detection, null check or initialization. The field has no explicit assignment in `<clinit>()V`, so its class-initialization default is null. This setter can replace or clear it. Evidence: `bridge-facade.javap.txt:175–180,383–388,592–602`; source lines 46, 98–100, 256–259 and the static initializer. The facade's separately guarded main bridge setter at source lines 69–76 must not be confused with this shader provider setter.

`P.getConfig()LC;`, `P.getShaders()LS;`, `C.hasShaders()Z` and `S.setShaderPack(Ljava/lang/String;)Z` are abstract, without Code. There is no shader-status default body in those declarations. The false default belongs to Lighting's Optional consumer.

### Path B: registered interface key, not classpath probing

`R.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LM;)V` enumerates `provider.getClass().getInterfaces()` at 3/6. It checks `M.class.isAssignableFrom(interface)` at 28–35 and retains the **last** matching direct interface at 38/40; it does not stop at the first match. With none, it throws `RuntimeException` at 51–70. Otherwise `Map.put` at 104 stores/replaces the provider under that selected `Class` key. Source lines 19–30; `external-registry.javap.txt:5–65`.

`R.ROHRORIOICHORHHHCRCIIRRHCCCOIR(Ljava/lang/Class;)Ljava/util/Optional;` performs `Map.get` at 4, casts to M at 9, wraps with `Optional.ofNullable` at 12, and returns at 15. It does not search assignable values or instantiate anything. Source lines 32–34; `external-registry.javap.txt:67–75`. The empty `ConcurrentHashMap` is allocated by `<clinit>()V` at 0–7 (`:102–109`). No public unregister method exists in this owner.

Thus an implementation registered under a different matching interface key does not satisfy the exact **X.class** lookup merely because its object is assignable to X. This closes a presence-vs-provider-key boundary that an Iris class-existence check cannot represent.

## 3. Confirmation dispatch and ignored returns

The confirmation consumer is `L.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ZLjava/lang/Boolean;)V`. Bootstrap 3 captures **only path A's boolean**, loaded at entry-method offset 78. It does not capture either provider or path B's boolean. Evidence: `lighting.javap.txt:674–679,1040–1074,1192–1196`; source lines 52–64.

On acceptance, offsets 31/32 branch on that captured A:

| Captured A | Acceptance operation | Return/default boundary |
| --- | --- | --- |
| true, including when B was also true | Re-read B's optional provider at 35; `Optional.map` at 43 invokes `L.OOOIOHCCCRHHIIRHHIORRIOIRORICO(LP;)Ljava/lang/Boolean;`. That helper calls `P.getShaders()LS;` at 1, loads **`OFF`** at 6, and calls `S.setShaderPack(Ljava/lang/String;)Z` at 8. | Its boolean is boxed at 13 and the mapped Optional is discarded with `pop` at consumer offset 46. False does not block the apply helper. If this optional is empty, disable is skipped and there is **no fallback to X**. |
| false | Re-read `R[X.class]` at 50/52; `Optional.ifPresent` at 60 invokes `L.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LX;)V`. | That helper loads false at 1 and calls `X.lunar$toggleShaders(Z)V` at 2. The API returns void. Empty lookup skips disable. |

Both normal-return branches reach the apply helper at consumer offsets 63/64, with no re-query of either active predicate and no disable-success verification. A thrown provider exception is not caught here and prevents subsequent instructions from running. Reject routes directly to module disable at offsets 12–28. Full helper descriptors and literal/return instructions are in `lighting.javap.txt:1096–1118` and `verified-boundaries.json`.

## 4. The inverse external shader-enable guard has a different boolean meaning

X also contains actual default Code for the shader-enable conflict UI. This is separate from its abstract status/mutation APIs.

The three-argument method is:

```text
X.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
(Ljava/lang/Runnable;Ljava/lang/Runnable;Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;)Z
```

It checks Apollo `DISABLE_SHADERS` first, then Lighting `isEnabled()` at 111. A blocking server rule displays the message, runs the first Runnable at 102 and returns true at 107/108. Enabled Lighting displays a confirmation, runs the first Runnable at 207 and returns true at 212/213. With neither block, it returns false at 214/215. True means the guard handled/intercepted the request, not "shaders active" or "shader enable succeeded". The positive Lighting-confirmation callback disables Lighting, restores the prior screen, then runs the second Runnable; no backend shader-toggle method is invoked by this default body. Source X lines 43–65; `external-shader.javap.txt:319–411,518–535`.

Two convenience methods preserve that result: `X.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/lang/Runnable;Ljava/lang/Runnable;)Z` passes the current screen at 23/returns at 28; `X.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Ljava/lang/Runnable;Ljava/lang/Runnable;)Z` passes null at 3/4 and returns at 9. Source X lines 33–41; javap lines 282–315.

`X.lunar$areShadersEnabledInConfig()Z`, `lunar$getShaderPack()Ljava/lang/String;`, `lunar$setShaderPack(Ljava/lang/String;)Z`, and `lunar$toggleShaders(Z)V` remain abstract with no Code. The unrelated default `lunar$isRenderingLevel()Z` is true (`iconst_1` at 0, `ireturn` at 1); it is not a shader-enabled fallback. Evidence: `external-shader.javap.txt:447–477`; source lines 67–80.

## 5. Representative visual consumers preserve the distinction

G's private `HCORIIHCICCOCIHRCIIHRRCHIOOORH()Z` uses the same X lookup/config-plus-pack predicate: `Optional.isPresent` at 7, config flag at 20, pack getter at 37, literal-receiver `equals` at 42, false at 52. Source G lines 33–36; `gecko-gate.javap.txt:9–33`.

Its rendering overload `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(<render-context>;<vertex-consumer>;)L<G>$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;` calls `visual-gate-rrh.IHHCRIICIIOHOROIIHOIIHHIOORIRI()Z` at 8, then G's X predicate at 14. True X activity jumps at 17 to the normal path at 48. With other preconditions satisfied, the compute branch returns `RENDERED_GECKO_COMPUTE` at 44/47. Full original descriptors are in `verified-boundaries.json`; source G lines 50–67 and `gecko-gate.javap.txt:76–101`.

The called `visual-gate-rrh.IHHCRIICIIOHOROIIHOIIHHIOORIRI()Z` separately checks path A after other capability/setting/program preconditions: Optional empty at 77–83 permits its shader tail; otherwise `getConfig` at 95, `hasShaders` at 100 and branch at 105 make that tail false for active shaders. Source `visual-gate-rrh` lines 366–380; `visual-gate-rrh.javap.txt:1109–1155`. Its full owner is the sibling of G named `RRHICHRIRRRCORIIIOICHIOIROCCRO`. The sibling `CRIHCRIRROOHHOHCCHOCIICHHIRRHR.IHHCRIICIIOHOROIIHOIIHHIOORIRI()Z` likewise calls `hasShaders` at 81; source lines 312–319, `visual-gate-cri.javap.txt:1010–1047`. Absence satisfies these shader conditions; it does not bypass their earlier unrelated conditions.

WorldEdit CUI provides a module consumer of path A alone. In owner `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCROIIRROOIHHCRIHOIOCRHRCHRORH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`, helpers `IHRRIHORRHOCOIOROOCIHROHHCOIRH(LP;)V` and `CRHICOOOCRHRIIHHOHHCRHICHIHROC(LP;)V` both call `hasShaders` at 6 and skip their program operations when false. The first calls `getProgramBasic` at 23 and `pushUseProgram` at 28; the second calls `popProgram` at 22. Source lines 48–63; `worldedit-cui.javap.txt:307–335`. These are static call/branch facts, not proof that callbacks execute or GPU state is restored on every exceptional exit.

## 6. Precisely unresolved implementation edge

`gather_evidence.py` statically parsed headers/member declarations from **17,432 original class entries, zero failures**. For P, C, S and X, each transitive subtype closure is empty. The five declarations named `hasShaders`, `lunar$areShadersEnabledInConfig`, `lunar$getShaderPack`, `lunar$setShaderPack`, `lunar$toggleShaders` are the interface declarations above: all `0x0401` (`ACC_PUBLIC | ACC_ABSTRACT`), all without Code. There are zero indexed symbolic invocation/handle operands calling either `B.CIOO…(LP;)V` or `R.CIOO…(LM;)V`. Evidence: `original-jar-audit.json`, `verified-boundaries.json`, and retained index rows.

This proves the original main JAR supplies contracts, nullable/registry plumbing and consumer/default-UI Code, but no original declared provider class for these four interfaces. It does **not** prove absence after runtime transformation, reflective registration, generated proxies, or loading additional adapter artifacts.

The exact open edge is **the external/version-specific registration or transformation that supplies P/C/S and X, followed by the concrete implementations of `hasShaders()Z`, `lunar$areShadersEnabledInConfig()Z`, `lunar$getShaderPack()Ljava/lang/String;`, `setShaderPack(Ljava/lang/String;)Z` and `lunar$toggleShaders(Z)V`**. Their backend fields, brand/version binding, state timing, mutation success, reload/save behavior, thrown failures and actual return values cannot be derived from absent method bodies. No claim that A is vanilla, or that X is exactly Iris/OptiFine, is made.

Next action: inspect a supplied repository version-adapter/transform artifact that populates those exact entry points; establish concrete classes and descriptors before claiming equivalence or replacing shared runtime integration. No additional artifact was fetched or executed for this task.

## 7. Comparison with existing guide and Fabric approximation

`fabric-mod/docs/deobfuscation/REAL-MODULE-FLOWS-BATCH-01.md:148–169` documents the broad confirmation/disable sequence and leaves bridge ownership open. `REMAINING-MODULE-FLOWS.md:44` explicitly lists shader-mod adapters as unresolved. This report adds original offsets/descriptors, exact defaults/sentinels, eager evaluation, captured-A priority, relookup behavior, ignored mutation return, exact registry-key behavior, inverse guard return meaning, and a measured original-JAR implementation boundary.

`fabric-mod/src/client/java/dev/renderhud/modules/lighting/LightingShaderIntegration.java:13–21` checks one reflected `IrisApi.isShaderPackInUse()` call and catches `ReflectiveOperationException | LinkageError` to return false. It does not implement the two original provider queries or their config/pack distinction; error-to-false also differs from the original consumer code's lack of a catch. Its `disable():29–37` tries `getConfig`/`setShadersEnabled(false)` on a reflected API/config and swallows optional failures. None of that establishes the original `OFF` boolean-returning path or X's void-toggle semantics. The method's existence and source behavior are evidence only for the current approximation, not an assessment of any specific installed Iris version. No shared Fabric source was changed.

## Commands, measurements and checks

Working directory for shell commands was `D:/projects/Lunar-client-crack`.

```powershell
py --version
py decompiled/agent45-wave2/37-shader-bridge/gather_evidence.py
py decompiled/agent45-wave2/37-shader-bridge/verify_evidence.py
```

The gather script was run twice; the second pass added explicit original Code-attribute presence and the native trace manifest hash. The verifier was run before and after completing the report. `evidence/commands.json` records the exact internally executed `java -version`, `javap -version`, and 13 `javap -classpath <original-jar> -p -s -c [-v] <owner>` argv arrays, exit codes, stdout and stderr paths. All 13 javap commands succeeded. JDK: Temurin **21.0.11+10**; javap **21.0.11**. Python launcher: **3.14.5**. No compiler, Gradle, target class, native library, client or service was run.

The initial command `python decompiled/agent45-wave2/37-shader-bridge/gather_evidence.py` failed before script execution because Windows' `python` command is an unconfigured Store alias. `Get-Command py, python3, python3.13, node -ErrorAction SilentlyContinue` and `py --version` identified the working `py` launcher; there was no install. Bounded PowerShell `Get-Content` inspected the four existing CSV schemas, and an in-memory `ConvertFrom-Json`/`Where-Object` query inspected retained registration and shader-method references. Repository reads/grep/glob were read-only; no network or nested agents were used.

Final measured checks and the complete changed-file inventory are in `result.json`. `evidence/inputs.json` records source and index hashes; `original-jar-audit.json` records the JAR and selected original class hashes. `evidence/output-hashes.json` hashes the other output files. The verifier checks instruction offsets/opcodes/operands, original abstract method/default boundaries and the registration boundary; these are **static evidence checks**, not runtime tests. No source unit was admitted or called recovered, and no strict source roundtrip was attempted.
