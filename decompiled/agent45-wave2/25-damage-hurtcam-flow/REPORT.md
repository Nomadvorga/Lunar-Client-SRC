# Task 25 — HIT_COLOR gate precedence and concrete glint-event arguments

Status: **STATIC_GATING_RESOLVED**. New proof was obtained for the permitted **HIT_COLOR gating-argument** branch of the assignment. A new external HURT_CAM camera provider was **not** proved. This is a flow/evidence task, not a recovered-source admission or runtime implementation.

Only `decompiled/agent45-wave2/25-damage-hurtcam-flow/` was written. No shared files, candidate admissions, build outputs or original inputs were changed. No nested agents, network requests, target execution, client/native/service launch, dependency installation, commit, reset or clean were used.

## Result and difference from the available baseline

The bytecode proves two behavioral boundaries beyond an owner/ID mapping:

1. `HIT_COLOR`'s color helpers give **Overlay's enabled `disableDamageOverlay` option precedence over HIT_COLOR enablement**. The int helper returns the supplied caller int when Hit Color is unavailable/disabled only **after** testing that overlay gate. With the gate true it returns `-16777216` (`0xFF000000`) even when Hit Color is disabled. The four float helpers similarly return `1f, 1f, 1f, 0f` before testing Hit Color enablement. `shouldColorArmor` does not gate those helper bodies.
2. All **three explicit glint-event constructor sites in the indexed main JAR** create the event with `ITEM` and a **null fourth/entity argument**. Original-JAR constructor stores and accessors connect these exact arguments to the fields read by the HIT_COLOR callback. Consequently these three concrete event values fail the callback's `EQUIPPED_ARMOR` test; even a different enum would still encounter the null-entity guard. They cannot be used as evidence that the armor cancellation path activates. One of the producer paths also shows cancellation changing only a local glint-selection flag from true to false before choosing `NORMAL_GLINT` versus `NORMAL`.

The available baseline inspected was:

- `fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:37,42,101–110`: Damage Tint vignette/heartbeat versus Hit Color armor callback/color helpers; the event producer, disabled/default semantics, and caller scope are expressly open.
- `fabric-mod/docs/deobfuscation/roundtrip/hud-modules-v8.md:23,31–32,53–55`: previous Hurt Cam/Hit Color compilation and comparison work. That is existing method-body/recovery evidence, not this new producer-argument proof.
- `fabric-mod/docs/generated/native-module-traces.csv:19,28,31`: existing mappings and setting/bridge inventory, treated only as navigation.

**Baseline limitation:** no separately named visual-effects guide was found in this checkout. Filename enumeration under `docs/`, `fabric-mod/docs/`, `decompiled/`, and `evidence/`, plus bounded content searches of the documentation for `HURT_CAM`, `DAMAGE_TINT`, `HIT_COLOR`, `hurt`, `damage`, and `vignette`, did not locate one. Therefore novelty is claimed relative to the exact available baseline above; comparison against the coordinator's possibly external/unavailable visual-effects guide remains unknown. The report does not re-count the existing owner mappings or Hurt Cam intensity formula as new proof.

## Exact identity and source convention

The following aliases are local navigation labels, not recovered original names. Full original owners, original class SHA-256 values, input paths/hashes, and unmodified readable-source paths/hashes are retained in `evidence/input-manifest.json`. The full method descriptors and reviewed offsets are machine-readable in `evidence/method-facts.json` and expanded with original disassembly in `evidence/METHODS.md`.

| Label | Exact internal owner |
| --- | --- |
| `hit_color` | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| `overlay` | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HHRORCOIORCORROCIRORIIOROOCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` |
| `glint_event` | `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OCOIRIOIHHHOOIRICRIOCRORIIOROI` |
| `held_cosmetic` | `com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` |
| `cosmetic` | `com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` |

Source references below use `sources/<label>.java.txt:<line>`. These are byte-for-byte snapshots of `decompiled/render-complete/readable/<exact-owner>.java`, not edited hypotheses. Their line numbers match the repository source. `javap`'s source/debug `line` column in the old index is a different coordinate system and was not substituted for readable-source line numbers. All bytecode offsets below are method-local offsets from `lunar-original.jar`.

## A. Overlay gate → HIT_COLOR helper return values

`overlay.IHCRRIIOHHHCOROCCORCHHRIIRROIR()Z` is exactly:

```text
overlay.isEnabled() && overlay.disableDamageOverlay.effectiveBoolean()
```

Evidence: `sources/overlay.java.txt:107,327–328`; `evidence/overlay.javap.txt` in `<init>()V` at **1157** loads `disableDamageOverlay`, **1159** supplies false, **1163** calls the Boolean-setting constructor, and **1166** stores `IOOCRCCCHHOHIHOOIICHORHCIIHCRO`. In `IHCRRIIOHHHCOROCCORCHHRIIRROIR()Z`, **1** calls `isEnabled`, **4** skips to false at **24** if disabled, **8** reads that field, **11–17** reads/unboxes/tests the setting, and **20/24–25** return true/false. The option's construction default is false; this is not a claim about persisted user or server configuration or Overlay's startup enabled state.

`hit_color.HIICRROROOHOHROORCHHCIIRRCIORC(I)I` then follows this order:

| Condition, in evaluation order | Returned value / next action | Original offsets |
| --- | --- | --- |
| Global client is null | Caller int unchanged | **5**, **8–9** |
| Module registry is null | Caller int unchanged | **16**, **19–20** |
| Overlay suppression gate true | `-16777216` | gate invoke **25**, branch **28**, constant/return **31–33** |
| Hit Color object null or disabled | Caller int unchanged | registry getter **35**, null test **40**, enabled invoke/test **44–47**, return **50–51** |
| Otherwise | Private transformed-color calculation | invoke **53**, return **56** |

Source: `sources/hit_color.java.txt:42–59`. The Overlay gate occurs before fetching/testing Hit Color. Thus an enabled Overlay with the option true overrides the **input argument** even when Hit Color is off; turning the option off or disabling Overlay removes that early override.

The private helper `HRRIHOCIICCRHRCOCHCCRHOOCCHCOH()I` contains a disabled fallback created with `(255,0,0,77)` at **22–29**, then further color transformations at **38–47**. **That fallback must not be substituted for the public helper's disabled behavior**: the public helper returns its input at **50–51** and reaches the private method only on the enabled branch. The private method checks enablement again; concurrent state changes were not modeled. Source: `sources/hit_color.java.txt:61–65`.

The four public float methods all have descriptor **`(F)F`**:

| Original method | Overlay gate true | Gate false, Hit Color disabled | Gate false, enabled |
| --- | --- | --- | --- |
| `RCOROIRCCIOOIOHIOICHOHIHCRIRRO` | `1f` | Original float argument | Setting helper sampled with `0f` |
| `ROOHICICCOOOCHOHCCRCCIRHCHOHCI` | `1f` | Original float argument | Setting helper sampled with `0f` |
| `RRIRRIHICRHRRHORRCIRIRRCRHHROR` | `1f` | Original float argument | Setting helper sampled with `0f` |
| `HCIOHOHIHCHRRCORCCHRICCRRHICII` | `0f` | Original float argument | Setting helper sampled with `0f` |

For each method: gate invoke **9**, branch **12**, forced constant/return **15–16**, enabled check **18–21**, original argument/return **24–25**, setting argument `0f` at **30**, setting call **31**, return **34**. Source: `sources/hit_color.java.txt:67–105`. Unlike the int helper, these float methods do not contain singleton/registry null guards. Neither these bodies nor the public int helper reads `shouldColorArmor`; that option belongs to the cancellation predicate below. The int sentinel and the float constants are reported separately; their eventual rendering/packing equivalence is not assumed.

Confidence: **high for static branch/argument semantics**. Actual external renderer calls to these helpers, version-specific format interpretation and runtime activation remain unproved.

## B. Concrete constructor arguments → armor predicate cannot match

The HIT_COLOR constructor registers the glint event with a captured `this` Consumer: `<init>()V`, event class literal **42**, invokedynamic **45**, integer **130** at **50**, registration call **53**. The retained lambda-link row resolves bootstrap **0** to the exact callback below. Priority execution order/registration lifecycle is not inferred from the integer alone. Source: `sources/hit_color.java.txt:25–28`; `evidence/hit_color.javap.txt`; `evidence/selected-lambda-links.csv`.

The callback's full identity is:

```text
owner: com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
method: HRIIORRRCCIIHRRIOHOHHIHROCIOHI
descriptor: (Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OCOIRIOIHHHOOIRICRIOCRORIIOROI;)V
```

It calls `setCancelled(true)` at **60** only after:

- **1–7**: event enum equals `EQUIPPED_ARMOR`;
- **11–14**: event entity is non-null;
- **18–27**: `shouldColorArmor` effective Boolean is true;
- **34–37**: entity casts to the living-entity bridge;
- **39–44**: `bridge$getHurtTime()I > 0`, or **48–55**: `bridge$getDeathTime()F > 0f`.

Source: `sources/hit_color.java.txt:30–35`. `shouldColorArmor` is constructed true at `<init>()V` **29–38**, source **23**. There is no `isEnabled` invocation inside this callback body, and no Overlay suppression check there. This does **not** prove that the disabled module receives callbacks: the generic registration/lifecycle gate was not analyzed in this task. The cast is not preceded by an `instanceof`; an external non-null producer must meet the living-bridge contract.

The event constructor has six reference arguments. Its full descriptor is retained in `evidence/glint_event.javap.txt:75–98` and in every constructor row of `evidence/reference-measurements.json`. It stores argument **1** into `HIOCRRICHHIRIIIOICHCIIIIOORCIO` at **5–6**, and argument **4** into `COOHOHORCCRRCRHIHCIIRIRCOIORII` at **20–22**. `COCRRRICRRROHHRROIIHOCRCICIRRH()` and `CHIICOIHCROIIOIICRCHCCHORROIIC()` each return the corresponding field at **1–4**. Source: `sources/glint_event.java.txt:31–34,47–50,63–70`.

These are all three explicit constructor sites found in the whole-main-JAR Code reference index:

| Original factory owner label / method | Full factory descriptor location | Constructor argument evidence | Readable source |
| --- | --- | --- | --- |
| `held_cosmetic.HHHIHHHCCHIORIOORIHOICHOORCOOR` | `evidence/held_cosmetic.javap.txt:521–533`, `evidence/METHODS.md` | **4** loads `ITEM`; **7,8,9,10** load null for arguments 2–5; **11** loads matrix/context; **12** invokes event constructor | `sources/held_cosmetic.java.txt:179–191`, specifically **188** |
| `cosmetic.IROOICRHIOHHCHCHOCCRCROCRRCOHR` | `evidence/cosmetic.javap.txt`, `evidence/METHODS.md` | Same **4,7,8,9,10,11,12** sequence | `sources/cosmetic.java.txt:167–170` |
| `cosmetic.HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | `evidence/cosmetic.javap.txt`, `evidence/METHODS.md` | Same **4,7,8,9,10,11,12** sequence | `sources/cosmetic.java.txt:269–272` |

The original factory names were preserved; no synthetic `lambda$...` names were invented. The lambda-link rows bind the suppliers at `held_cosmetic` **706 / bootstrap 14**, `cosmetic` **390 / bootstrap 1**, and `cosmetic` **416 / bootstrap 3** to those exact original methods. Their **full enclosing method descriptors and implementation descriptors** are in `evidence/selected-lambda-links.csv`.

For the concrete held-cosmetic producer, the enclosing `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` method (full descriptor in that CSV) tests local slot **24** at **695–697**, supplies the event at **706–711**, checks non-null/cancelled at **721–729**, and writes false to slot **24** at **732–733** only when cancelled. It selects `NORMAL_GLINT` at **745** versus `NORMAL` at **751**. This is a concrete cancellation **consumer**, with an observed glint-only local effect at that decision, not proof of cancelling every entity layer. Source: `sources/held_cosmetic.java.txt:179–192`; `evidence/held_cosmetic.javap.txt:425–457`.

The separate old-glint consumer corroborates the narrow branch: `old_glint.OOOIOHCCCRHHIIRHHIORRIOIRORICO` with the same callback descriptor checks `EQUIPPED_ARMOR` at **86–92**, Hit Color enabled at **115–118**, `shouldColorArmor` at **123–132**, hurt/death at **146–163**, and cancellation at **168**. It has additional earlier cancellation/setting/glint/Overlay-location guards, source `sources/old_glint.java.txt:27–44`. Its enabled guard is separate from the HIT_COLOR callback body's lifecycle question. Exact owner is in the manifest and complete bytecode in `evidence/old_glint.javap.txt`.

Confidence: **high for these three explicit argument constructions and callback mismatch**; **no proof of the actual equipped-armor producer or its final engine-layer cancellation effect**. Other JARs, generated hooks, reflection and transformed game code are outside the negative search's scope.

## C. Keep the three effects separate

**HURT_CAM** is a camera-intensity setting provider, not a vignette or entity-color provider in the observed source. Its `IHHORIOHRRIOROCHHRCOICOCHIOHHO()F` starts with `1f` at **0**, checks the registry's Hurt Cam enabled state at **11–14**, returns the disabled-camera choice `0f` via **26–40** or the configured Float via **52–64**, and returns at **66**. This is supporting baseline only, source `sources/hurt_cam.java.txt:43–49`. There are **zero exact symbolic Code invocations of this owner/name/descriptor** in the whole-main-JAR index, so this task did not recover a concrete external camera consumer. Absence of a direct operand is not absence of runtime use.

**DAMAGE_TINT** is the low-health screen-vignette/heartbeat path, exact owner recorded as `damage_tint` in the manifest. Source `sources/damage_tint.java.txt:42–68` reads current local-player health/max-health and schedules the heartbeat; **71–98** renders the vignette; **111–112** gates creative/spectator; **115–117** bind `textures/misc/vignette.png` and `lunar:sound/heartbeat.ogg`. Corresponding original descriptors/offsets are retained in `evidence/damage_tint.javap.txt`. No new alpha/cadence/cleanup/runtime claim is made here. Its health fraction, vignette threshold, and heartbeat cooldown were **not** substituted for HIT_COLOR's hurt/death predicate or Overlay's `disableDamageOverlay` Boolean.

**HIT_COLOR / Overlay damage suppression** is the entity/armor-color helper and glint-event predicate described in A/B. The observed Overlay Boolean feeds HIT_COLOR's color helpers. The reviewed Damage Tint source contains no read of that Boolean or call to those helpers. That is a distinction between these reviewed method bodies, not a whole-runtime independence guarantee.

## Measurements, commands and verification

- Original `lunar-original.jar`: **58,984,756 bytes**, SHA-256 **`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`**.
- Existing bytecode index: **17,432 parsed / 17,432 selected classes**, **0 failed**, no prefixes, **1,139,661** instruction-reference rows. Its `references.csv` is **569,468,608 bytes** and the freshly computed SHA-256 matches its report: **`114fd44d2131c45a372fce54b5db68366723a667e517e3adfca572ff5a801d52`**.
- **10 original classes** disassembled with JDK `javap 21.0.11`; **9 unmodified readable sources** snapshotted with hashes; **2,885 selected reference rows** retained with original CSV line numbers.
- **14 exact method/descriptor facts** checked against saved original-JAR disassembly, including all listed instruction offsets; **4 lambda rows** retained. Verification is static evidence checking, not executing target code or testing a port.
- **3** external invocations whose symbolic owner is Hit Color: one registry constructor and the old-glint `isEnabled` / `shouldColorArmor` accessor calls. **0** explicit external calls to the int/four float color helpers were found in this exact-owner set. Virtual calls whose symbolic owner differs are not resolved by this count.
- **3** explicit glint-event constructor calls, all reviewed above. **0** exact explicit Hurt Cam intensity invocations. These are operand-index measurements, not runtime reachability claims.

The two persisted scripts were actually executed from `D:/projects/Lunar-client-crack`:

```powershell
& './decompiled/agent45-wave2/25-damage-hurtcam-flow/collect-evidence.ps1'
& './decompiled/agent45-wave2/25-damage-hurtcam-flow/analyze-evidence.ps1'
```

`collect-evidence.ps1` runs `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe -classpath lunar-original.jar -p -s -c <exact-owner>` once per manifest class and uses static ZIP reads for hashes. Exact expanded invocations are in `evidence/commands.txt`. `analyze-evidence.ps1` checks input/index hashes, whole-JAR coverage flags, exact method descriptors and instruction-offset existence, then reads the existing lambda index. The collector's first console summary accidentally displayed nulls because `Select-Object` received an ordered dictionary; the saved JSON measurements were correct and read back. Only the summary projection was corrected to a `PSCustomObject`; no evidence was regenerated or hidden.

Other commands actually used during bounded exploration included `git status --short`, `git ls-files '*VISUAL*' '*visual*' '*damage*' '*hurt*'`, `Get-ChildItem` filename enumeration, and `Select-String ... | ConvertFrom-Csv` exact-owner filtering. `python --version` found only the Windows Store shim, so no Python was used. `javap.exe -version` reported `21.0.11`. Dedicated read/grep tools inspected the exact files and spans cited above. No Gradle/compiler/source-recovery run occurred; no classes were emitted and no strict equivalence/admission claim is made.

## Remaining unknowns and next action

1. **Unavailable guide comparison:** obtain the exact path/content of the coordinator's visual-effects guide and compare these two specific gate/argument findings before declaring global novelty.
2. **External HURT_CAM provider:** locate the supplied version-specific game hook/transformer input that calls the exact intensity method and passes that value to camera math. The main-JAR direct-call search did not close this boundary.
3. **Equipped-armor event producer:** locate an actual `EQUIPPED_ARMOR` event constructor or equivalent transformed hook with a living entity. All three explicit main-JAR factories are `ITEM`/null-entity and do not close that branch.
4. **Helper renderer consumers:** exact game-version callers, int packing interpretation, shader interaction and actual entity-layer coverage are still unknown. Do not turn the helper constants into an assertion of a final framebuffer color.
5. **Lifecycle and order:** the Hit Color callback's own body lacks an enabled check; the generic subscription lifecycle/dispatch guard and the execution order represented by the registration value `130` were not proved here. Do not conclude disabled delivery from body inspection alone.
6. **Vignette/heartbeat:** event cadence, threshold boundary behavior under runtime inputs, sound cleanup and render-state restoration remain their existing independent questions.

The next useful static input is the external version-specific armor/camera hook provider, not another module-ID/setting-name map. All changed files are enumerated in `result.json`; evidence artifacts and input identities remain under this worker's owned directory.
