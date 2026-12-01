# Task 19 — native CHAT transform/cancel → mention-ping arguments

Status: **NEW_STATIC_BOUNDARY_PROVEN**. One previously open boundary is resolved: the native Chat callback passes the same mutable text event into its filter, consumes the filter's boolean return as an immediate exit, and otherwise passes the event's **current, possibly transformed component** into mention detection. This is original-JAR bytecode evidence, not an implementation or runtime-activation claim.

Work is confined to `decompiled/agent45-wave2/19-chat-flow/attempt-01/`. The owned directory did not exist when inspected; this fresh attempt preserves any work outside it. No shared docs, sources, admissions or generated indexes were modified. No nested agents, network, profiles, private logs, client/native execution, builds or target-class loading were used.

## What was already known, and what is new

`fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:53` explicitly leaves Chat filter order and exact-match ping behavior open. Its lines 99–117 retain hook ownership, activation and provider boundaries. `fabric-mod/docs/generated/native-module-traces.csv:10` already identifies the native CHAT candidate and settings keys. The existing registration index already binds constructor PC 908 to callback producer PC 903, bootstrap 2, and the exact event class. Those are **baseline facts, not new discoveries**; the selected original row is retained in `evidence/existing-registration-site.json`.

The new proof continues inside that callback: caller PC 75 → filter return/cancel PCs 295/308/333/337 → caller branch PCs 78/81 → ping call PC 120 → component/name/nickname operands at ping PCs 38–66 or 74–102. It also distinguishes the original text snapshot used for the Hypixel JSON guard from the mutable component used for ping.

## Exact identities

Aliases below are report-local abbreviations, never renamed class identities. Every `result.json` method record contains a fully expanded owner and descriptor.

```text
P = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
F = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
E = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
I = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
T = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
NC = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
N = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CROHIIIHCIROOIIIRHORHOIIHOICHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

Core methods, with complete JVM descriptors:

```text
P.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V

F.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)Z

F.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
(Lnet/kyori/adventure/text/Component;Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)Lnet/kyori/adventure/text/Component;

P.HRIIORRRCCIIHRRIOHOHHIHROCIOHI
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V

E.ICOIIRIRRICCHHCCHRIHCHIROCOOHO (Lnet/kyori/adventure/text/Component;)V
E.HICRCRHCRIICORHHIRICCRCOOCOOOH ()Lnet/kyori/adventure/text/Component;
E.CCRRROIROCHOHCCCHCIIICHRICCCRC ()Ljava/lang/String;
T.doesComponentContain (Lnet/kyori/adventure/text/Component;[Ljava/lang/String;)Z
T.doesComponentContainWord (Lnet/kyori/adventure/text/Component;[Ljava/lang/String;)Z
NC.setCancelled (Z)V
```

## Original Code proof

All PCs are bytecode offsets within the named original method. CFR line numbers below are navigation corroboration, not original debug-line numbers.

| Boundary | Original-JAR operands and branch | Consequence |
| --- | --- | --- |
| Constructor → callback | `P.<init>()V`: PC 900 loads `I.class`; 902 loads `this`; 903 is `invokedynamic #411`, bootstrap 2; 908 invokes `handle(Ljava/lang/Class;Ljava/util/function/Consumer;)V`. Bootstrap 2 supplies erased SAM `(Ljava/lang/Object;)V`, `REF_invokeVirtual P.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(I)V`, and instantiated `(I)V`. | Exact static event/callback binding. The registered consumer captures the constructor's receiver; execution and later delivery are unproven. |
| Entry guards | Callback PCs 1/4 check cancellation; 7/10 check player availability; 24 reads `CCRRROIROCHOHCCCHCIIICHRICCCRC()`, followed by `startsWith("{")` at 29 under the Hypixel gate. | Already cancelled/no-player events exit. The JSON guard reads the construction-time plain-text snapshot, not the current component. |
| Conditional filter call | Callback PCs 36–65 compute local 3, here called `B`: external native owner's `isEnabled() && RCHHROCCOHOHOCCIOCRRORRORIRHIH()`. PC 67 skips filtering when `B` is true. Otherwise 71 loads `this.CIRCCOCOOORHIHORCHCRRHCOOHRHOH`, 74 loads the **same event from local 1**, 75 invokes `F.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(E)Z`. PC 78 jumps to 82 if false; true falls through to `return` at 81. | Filter `true` stops this callback before disable-chat, ping, timestamp or stacking code. No reconstructed matching algorithm is substituted. `B`'s wider meaning is deliberately not guessed. |
| Transform argument/result | `F.OOCO…(E)Z` performs optional own-name styling at 136–286 first. It then loads the event's current component at 291 and the same event at 294, calling `F.CIOO…(Component,E)Component` at 295. A non-null result is passed to `E.ICOIIR…(Component)V` at 308. | Profanity transformation receives text **after** any local name styling. A null return means no replacement is applied by this caller. |
| Transform completion | Inner `F.CIOO…`: list-null path returns null at 7–8; each transformer consumes the previous component via `ComponentTransformer.transform(Component)Component` at 47; final `Object.equals` is at 56; equal returns null at 62–63. Unequal writes `event.ORIHRCOHCICICRHCIOHIIROOHRHOII=true` at 64–66 and returns the transformed component at 69–70. | The filter flag is set by structural component change. It is separate from the event's general `changed` flag. |
| Cancel/return | Outer filter PC 312 reads `E.IROHCCCORIIRICOCIHHROIOCRRRHOO()Z`; 319/322/325 read/unbox `stopProfaneMessages`; 333 calls `setCancelled(true)`; 336/337 return true. Other paths return false at 338/339. `NC.setCancelled(Z)V` stores its input into `cancelled` at PC 2. | **Event filter flag AND effective stop setting** controls cancellation and the caller's early exit. A previous listener can have set the public flag; the branch is not restricted to a change made during this one invocation. |
| Event mutation vs snapshots | `E.<init>(Component)V` stores current component at 21, original component at 26, current plain text at 39, original plain text at 47, and another original text extraction at 55. Setter `(Component)V` writes `changed=true` at 2, current component at 7, current plain text at 20; it does not update the original fields or clear the filter flag. Getter `HICR…()` reads the current field at 1; `CCRR…()` reads the original plain field at 1. | After transformation, downstream ping sees the updated component; the guard still has original text. Equality and flag semantics cannot be replaced with string-only assumptions. |
| Remaining caller order | Callback 83–100 checks `disableChat`, cancels at 97 and returns at 100. Only `!B && chatPingSound` reaches ping call PC 120. Timestamps are called at 138; stacking at 159. | The proven local order is **name styling → profanity transformation/cancellation → disable-chat → ping → timestamp → stack** when the filter is not bypassed. `B` skips both filter and ping; it does not itself skip timestamp/stack. |

Supporting files: `native-chat.javap.txt` (497 lines), `native-filter.javap.txt` (205), `native-text-event.javap.txt` (140), `native-cancellation.javap.txt` (41), and the 13-line `native-chat.bootstrap.txt`, all under `evidence/`.

Source navigation is fully rooted in `decompiled/render-complete/readable/`: `P.java:103–120,207–244,283–299`; `F.java:46–104`; `E.java:19–92,139–151`; `NC.java:12–32`. Exact paths, full-file SHA-256 and retained line ranges are in `evidence/sources.json`; `.source.txt` excerpts include original line numbers.

## Mention arguments and defaults

In `P.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(I)V`, PCs 4–12 reject an unavailable player. The exact-match setting is read at 25–34. Both branches build the **same two-entry String array** in the same order:

1. Entry 0: `OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName()`, stored at 55 (exact) or 91 (non-exact).
2. Entry 1: native nickname owner getter `RHRIOOCROOHCRCOHCROROOCOIIIHOI()` followed by `N.CICIICHRIOIIOOIORHICORCRORCRRI()Ljava/lang/String;`, stored at 65 or 101. `N`'s constructor initializes the returned field to `""` at PC 25; its getter reads that field at PC 1. No live nickname or player data were read.

Exact mode obtains the current event component at PC 38 and calls `T.doesComponentContainWord(Component,String[])Z` at 66. Non-exact mode obtains it at 74 and calls `T.doesComponentContain(Component,String[])Z` at 102. Thus the sound predicate does not consume the original component or original plain-text snapshot.

`T.doesComponentContainWord` skips null/empty candidates at PCs 22–25, calls `Pattern.quote` at 30, uses StringConcatFactory at 33, then `ComponentMatcher.regex` at 38 and `.matches(Component)Z` at 42. Original helper bootstrap 0 has the recipe `(^|\\W)\u0001(\\W|$)` as printed by javap; the actual assembled regex is `(^|\W)` + `Pattern.quote(candidate)` + `(\W|$)`. This proves a quoted name with word-boundary-style regex guards, **not whole-message equality**. The non-exact helper uses `ComponentMatcher.literal` at 38 and the same matches signature at 42; it also rejects null/empty candidates.

When the positive name/nickname predicate is true, ping PCs 111–139 test the current component again against four **literal alternatives**: static field `P.RRRHIRRCORCORIOIOCCOCOHRIRCICI`, `"spooked into the lobby!"`, `"joined the lobby!"`, and `"has joined"`. A true result branches over playback at 142. Otherwise `bridge$playSound` occurs at 157, using `P.ICCOORRIHCCROORCCOCCHIIIRHCRIO`. There is no local throttle or sender-identity test in this method. The static field has a setter `P.HOCOICHCHHHCIOHCIIIOOCCRHOHCCO(Ljava/lang/String;)V`, PC 1; its producers/value remain unresolved here.

Constructor defaults below come from native `P.<init>()V`, **not Apollo schema inference**. They are construction-time arguments, not a claim about effective loaded/server-overridden state.

| Native key | Default | Native field | Value / setting-constructor / field-store PCs |
| --- | --- | --- | --- |
| `chatPingSound` | true | `IOOOHRCOIIRROOHORIOCROCROCCHCR` | 378 / 382 / 385 |
| `chatPingExactMatch` | false | `RRRHOCCIHRRRCIRHHCHICIIOIHROOC` | 395 / 399 / 402 |
| `profanity` | enum `OFF` | `HOOIIOHRIRIOOOCICICRCHOCCHIOOI` | 318 / 321 / 324 |
| `stopProfaneMessages` | false | `RRIHRROIRCRIRRICOCIIIORICOHCIR` | 334 / 338 / 341 |
| `disableChat` | false | `IOOOIHIICOCHRCCIIHIIRIHOHRCHII` | 183 / 187 / 190 |
| `chatTimestamps` | false | `IIHCCHIIOIRHOCCIIHOIOHOHCRHCRR` | 456 / 460 / 463 |
| `stackMessages` | false | `CCRORIIOIRCROICOHIHIIHIORRCOIC` | 29 / 33 / 36 |

`chatNameColor` starts at enum OFF (217/220/223); five decoration switches are false (233,250,267,284,301), corroborated by their field stores and accessors. `F.<init>()V` initializes its transformer list to null at PC 6. Settings loading/callback timing and actual pattern contents remain outside this proof. `ModChat.java:24–25,41–42` is retained only for comparison; its declarations do not establish native event behavior.

## Native text and Apollo network domains remain distinct

The native path above passes `net/kyori/adventure/text/Component` and the concrete local `E/I` event, mutates its current-text fields and calls the sound bridge. It does not invoke Apollo packet builders in these inspected methods.

Separately, original `com/lunarclient/apollo/module/chat/ChatModuleImpl.displayLiveChatMessage(Lcom/lunarclient/apollo/recipients/Recipients;Lnet/kyori/adventure/text/Component;I)V` serializes its component with `ApolloComponent.toJson` at PC 32, sets `adventureJsonLines` at 35 and message ID at 39, builds a `DisplayLiveChatMessageMessage` at 42, and creates a recipient Consumer at 50 (bootstrap 0), then calls `Recipients.forEach` at 55. Its exact linked `lambda$displayLiveChatMessage$0(DisplayLiveChatMessageMessage,Recipients)V` casts the recipient and calls `AbstractApolloPlayer.sendPacket(Lcom/google/protobuf/Message;)V` at PC 5. Remove-message uses its own builder and bootstrap 1. These bounded excerpts identify the **different message-producing domain**; they do not prove that Apollo delivery enters this native filter/ping callback.

## Hashes, reproduction and validation

Original `lunar-original.jar` SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

| Main evidence input | Original class SHA-256 | Readable source SHA-256 |
| --- | --- | --- |
| P | `5904d7c7b2139940336d9e1476240b24cf77a6a5c627a8788ce1a1df56f2ccc8` | `786d578536b7d9669e553ff940f2466f4aebfaa8ee8a6b078d62c6c6aa17630a` |
| F | `16d22608de2d0c8100216ac1dd09d116dab0273e9aca2b35fed5405da6f7c4ac` | `9ce42eb410d9a3159fa3261f9b06b353d6a4b92662371735443a2fc56aa71072` |
| E | `4030bfdae0e8731225c76d588055fb0dac8edf6760dd0116d5c4328a66081cfd` | `20484e676a418d1d7ea7b87cf5fecda25bf9143eb5e3d06a8e039a8fbe1ad07b` |
| T | `021b62d4e50b91b2b8c939890ce219b9b8f2e974df9ad2d8147d1c703328d927` | `292bdc285ca31623f292fb7f1d1eec57916ac596044ed16cf8b1eb93bd915693` |

All **12 original class hashes**, their byte lengths and exact source hashes are in `evidence/inputs.json`. Nested classes are hashed as separate original JAR entries, with their containing readable source identified. `evidence/sources.json` also hashes the guide and existing registration index. `SHA256SUMS` covers every final artifact except itself.

Commands actually run, including the failed Python availability probe and local excerpt-export corrections, are recorded in `SESSION-COMMANDS.md`. Exact successful final javap executable/arguments/exit codes are recorded in `evidence/commands.json`: JDK **21.0.11**, `javap -p -c -s -classpath lunar-original.jar <selected owner>` for 12 owners, and `javap -p -v` for the three selected BootstrapMethods attributes. Class bytes were hashed by opening ZIP entries as streams; nothing was loaded by a target class loader. No compiler was needed for this flow task.

Reproduction, from the repository root in PowerShell:

```powershell
& './decompiled/agent45-wave2/19-chat-flow/attempt-01/collect-evidence.ps1'
& './decompiled/agent45-wave2/19-chat-flow/attempt-01/finalize-evidence.ps1'
```

`evidence/checks.json` records static evidence consistency checks for the exact call PCs, cancellation branches, mutable component accesses, default values and bootstrap recipes. It also verifies every method record's owner, descriptor and listed PC against the saved excerpt. These checks inspect saved disassembly; they are not runtime tests or a behavioral approximation. The local exporter was corrected to require a descriptor for each selected method and exactly two integers per source range; a final inventory review corrected an unused PC 6 reference to the actual null-path PC 7. Final artifacts and every hash-manifest entry were re-read after those corrections.

## Limits and next boundary

Confidence is **high for the inspected original Code operands and intramethod ordering**. New proof count is one composite native transform/cancel-to-ping boundary; constructor registration was already known. Static binding is not runtime activation. Original source-text identity, whole-client readiness, runtime delivery, enable/disable lifecycle, listener priority across other owners, concrete version-specific GUI event production, profile/server overrides, pattern resource contents and actual playback are unproven.

Exact-match regex construction is proven. Complete Adventure matcher traversal, behavior for names split across sibling text components, translation components, and every Unicode/case edge are not certified by this bounded pass. The native bypass predicate and static exclusion-string producers were not expanded. A filter flag set by another listener can affect cancellation; no cross-listener ordering was inferred. Apollo protocol-to-native event wiring remains separate and unproven.

Next bounded task: follow one original native GUI/message-insertion producer of `I.<init>(Lnet/kyori/adventure/text/Component;I)V` through event dispatch, cancellation observation and final stored/displayed component, retaining the version gate and listener ordering. That would connect this local proof to its producer without treating Apollo schema or a lambda handle as activation evidence.
