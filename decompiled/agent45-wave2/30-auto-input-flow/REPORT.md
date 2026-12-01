# Task 30 — auto-input dispatch, gates and reset arguments

Status: **STATIC_FLOW_RESOLVED_WITH_EXPLICIT_LIMITS**. New static proof was
obtained for six bounded findings. Date: 2026-12-01. Confidence is high for the
identified original-Code operands and callback bindings; runtime activation is
unproven.

The main results are the meaning of the hotkey factory's `true` argument, the
absence of an edge/repeat check in its shared dispatcher, exact policy/send
ordering, and the separate sneak/sprint release windows and screen-reset writes.
This is an evidence report, not a recovery candidate or runtime implementation.

## Scope and comparison with existing evidence

Only `decompiled/agent45-wave2/30-auto-input-flow/` was written. Camera task 29,
shared sources, generated indexes, admissions and other worker directories were
not edited. `AUTO_TEXT_ACTIONS` full behavior was not reviewed.

The entry guides were inspected before analysis. The useful deltas are:

| Existing guide | Previously stated boundary | Additional proof here |
| --- | --- | --- |
| `fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:52` | Hotkey creation and 100 ms / 1 s guards known; actual event source/repeats, policy and persistence unresolved | Exact downstream `(key,binding,action==DOWN)` arguments, screen-gate field, callback implementation, throttle/policy ordering, unchanged command/chat operands, reset/removal calls |
| `fabric-mod/docs/deobfuscation/RESTORED-MODULE-BATCH-02.md:45–65` | Toggle-sneak option contracts only; native owner outside the older render dependency graph | Native owner found in the supplied readable tree and original JAR; exact `(action,effectiveKey)` helper, inclusive 200/400 ms gates, cancellation, screen bookkeeping reset and version-deferred writes |
| `fabric-mod/docs/deobfuscation/NATIVE-SETTINGS-CONTROLS.md:45` | Settings/control inventory | Hotkey reset's actual `(KEY_NONE,false,false,false)` call and separate removal from the setting set and dispatcher list |

The old guides remain unchanged. Partial policy/reset proof does not close the
remaining producer, persistence edge-case or lifecycle questions.

## Inputs, identities and evidence convention

Original input: `lunar-original.jar`, 58,984,756 bytes, SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Javap version: `21.0.11`; Node version: `v22.22.3`. No compiler was used and no
target identities were emitted.

[manifest.json](evidence/manifest.json) records all 16 exact owner aliases,
source paths/hashes, the first 12 class-entry hashes, index hashes and exact
`javap` argument arrays. Original-JAR bytecode is authoritative; CFR 0.152 source
is supporting navigation. All source line ranges below refer to the readable
Java tree, not original debug lines. Bytecode offsets are decimal, relative to
the named method. Names below are descriptive aliases, not recovered names.

These literal internal-name definitions make the signatures below unambiguous.
Expand `/`-joined definitions recursively; in descriptors, `LA;` means `L` plus
the entire expansion of `A` plus `;`. `$` would indicate a binary nested class.
Full, unabridged owner/method/descriptors and exact instruction operands are also
stored in [method-locations.json](evidence/method-locations.json) and `result.json`.

```text
P  = com/moonsworth/lunar/client
M  = P/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
E  = P/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
S  = P/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH
A  = M/HRHHIHCRCCIORIOOIIHROOIIRHIOHH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
T  = M/COCCOICCHCIOHCHHOHOCIHOHOICIIH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
D  = P/IHRRIHORRHOCOIOROOCIHROHHCOIRH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
B  = S/COIRICIRIIORIRCORHOHICHOHHHRHO
H  = S/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
KS = S/ROHRORIOICHORHHHCRCIIRRHCCCOIR
KE = E/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
ME = E/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
IA = E/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
SE = E/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH
TE = E/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC
K  = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

For example, source `A:177–212` means the expansion of `A`, plus `.java`, under
`decompiled/render-complete/readable/`, readable lines 177–212. The report's `F1`
through `F6` identifiers match `result.json`.

## F1 — exact hotkey dispatch and screen-gate argument

`A.RHOOIOOIORIIOOICHOOIICOHORIIHI(I)LH;` supplies this module, numeric ID,
`ID + "hotkey"`, `/Command`, and `KEY_NONE` to the option constructor at pc 19.
Pc 27 loads `true`; pc 28 calls `RCOHCIHCCCHCRORRCRIIIRHRRHORIR(Z)LB;`.
The latter writes `B.HOHRRIHROCOROCHCIRIIRCCOICIRIR:Z` at pc 2. Its getter,
`HHCRHRHIIHOICOIIHOOHRHRICCRCHI()Z`, is read by the dispatcher at pc 33:
when true and the current-screen-class helper is non-null, dispatch returns at
pc 45. This argument controls the screen gate, not repeat handling.

The same factory captures `(this, option)` in its pc 33 `invokedynamic #10` and
appends the resulting `Runnable` at pc 38. Bootstrap 10's implementation handle
is exactly `A.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LH;)V`.

The downstream path is:

| Owner and method | Descriptor | Verified operands / offsets |
| --- | --- | --- |
| `D.HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | `(LKE;)V` | Event key pc 30; action pc 35; compare with `DOWN` pc 38; call helper pc 49 with `(key,binding,action==DOWN)` |
| `D.ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | `(LME;)V` | Negative mouse buttons return at 0–7; `button+1` at 37–42 and `KEY_MOUSE` concat; action comparison at 57–70; helper pc 71 |
| `D.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(LK;LB;Z)V` | Key equality 0–11; owner-enabled gate 12–31; screen gate 32–45; optional secondary suppression 46–59; physical key / modifiers / supplied boolean 60–77; timestamp write pc 82, `isDown=true` pc 87, `Runnable.run()` pc 133 |

The dispatcher constructor's bootstrap 0 and 1 handles bind the exact keyboard
and mouse methods above. The screen helper calls `bridge$getCurrentScreen` and
returns the underlying screen class through wrapper-unwrapping branches.

Evidence: [dispatcher bytecode](evidence/keybind-dispatcher.javap.txt):5–224,
[factory bytecode](evidence/auto-text-hotkey.javap.txt):398–423,
[factory bootstrap](evidence/auto-text-hotkey.bootstraps.txt):47–54,
[dispatcher bootstraps](evidence/keybind-dispatcher.bootstraps.txt):1–14,
[screen helper](evidence/client-util.javap.txt):124–161.
Supporting source: `A:177–212`, `B:64–67,149–156`, `D:20–88`;
`P/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC.java:116–134`.

## F2 — downstream repeat boundary and throttle ordering

The qualifying DOWN path in `D.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LK;LB;Z)V`
does not read the old `isDown()` value before `Runnable.run()`. The first
`isDown()` read is pc 143, on the alternative release path. The dispatcher also
does not read `KE.RCOHIROHORIIHHOHHRIHRCIOROOIOC()Z`, although that event stores
and exposes a boolean. Its producer-side meaning is not inferred as a repeat
flag here. Thus this dispatcher itself supplies no down-edge/repeat suppression.

For `A.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LH;)V`:

| Offsets | Static behavior |
| --- | --- |
| 0–41 | Return for missing player, using item, blocking, or blocking-age `<100 ms` |
| 42–83 | Return for blank, empty, or case-insensitive `/Command` placeholder |
| 84–118 | Check whether a per-option previous timestamp exists and is `<1000 ms` old |
| 121–162 | On that rapid-attempt path, increment counter from default zero and return if `>2` |
| 163–173 | With no previous timestamp or an age `>=1000 ms`, remove the counter |
| 174–187 | Store the new attempt timestamp |
| 196–223 | Evaluate blocked-prefix policy and possibly return |
| 224–262 | Command branch or block-chat check and chat branch |

Starting from empty maps, three rapid attempts can pass the limiter: the first
sets a timestamp without incrementing, then counters 1 and 2 pass. Actual sends
can be fewer because policy comes later. A policy-blocked attempt still updates
the timestamp. The interval is relative to the last attempt that passed this
counter check, not necessarily the last send. The compared ages are sampled
with `System.currentTimeMillis()`; exactly 100 ms passes the age guard and
exactly 1000 ms takes the counter-reset branch.

`A.lambda$new$0(LTE;)V` writes the blocking timestamp at pc 21 only when a
player exists and `bridge$isBlocking()` is true. The constructor's pc 64
bootstrap 0 binds that callback. Its real delivery cadence remains unproven.

The shared release path, pc 142–287, requires prior `isDown`, valid modifiers and
the supplied boolean false, then clears `isDown`. It calls `BooleanConsumer`
with true for elapsed `<=` the configurable threshold and false otherwise. The
base default threshold is 200 ms. These release consumers are separate from the
hotkey factory's `Runnable`.

Evidence: [dispatcher](evidence/keybind-dispatcher.javap.txt):106–224;
[callback](evidence/auto-text-hotkey.javap.txt):792–907,1042–1053;
[base default](evidence/keybind-base.javap.txt):28–104;
[event getter](evidence/key-event.javap.txt).
Supporting source: `D:52–88`, `A:57–63,180–211`, `B:34–41`;
`KE:116–127`.

## F3 — prefix policy and exact send arguments

`A.CROOHRCORICIRCHOCRRCCCOCHCROHC()Ljava/util/List;` filters the optional
provider through `BLOCK_TEXT_INPUTS`, maps `BLOCKED_TEXT_INPUTS`, and falls back
to an empty list. `A.OCCOOHCOCHHIHRCRIIRHHIOIIOHICH()Z` separately filters
`BLOCK_CHAT_MESSAGE_TEXT_INPUTS`. Bootstrap 6/7/8 resolve these option-access
implementations; their full provider descriptors are retained in `result.json`.

The captured input is argument 0 of
`A.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Ljava/lang/String;Ljava/lang/String;)Z`.
Pc 1 lowercases it, pc 5 lowercases the configured prefix, and pc 8 calls
`startsWith`. Neither this matcher nor the callback trims whitespace, strips a
slash, checks a command-token boundary, or specifies a locale for lowercasing.

A match returns before either send call. Otherwise the callback tests `/` at
pc 225–230. The original local string is loaded at pc 234 and passed unchanged
to `bridge$sendCommand(Ljava/lang/String;)V` at pc 235. The slash remains in this
caller's argument. Only the other branch reads the block-chat predicate at
pc 244, then passes the same unchanged string to
`bridge$sendChatMessage(Ljava/lang/String;)V` at pc 257 if allowed.

Both policy rejection paths call `A.OHOIHIRCIRCHIOIHCIIHCRCRCICHCC()V`.
Its `notifyOnBlockedInput` option gates translation of
`hotkeyBlockedByServerPopup` and the notification-manager request at pc 28.
This establishes a request path, not successful display or a live server value.

Evidence: [policy and notification bytecode](evidence/auto-text-hotkey.javap.txt):356–396,
792–949; [bootstrap bindings](evidence/auto-text-hotkey.bootstraps.txt):32–59.
Supporting source: `A:159–174,196–209`. Confidence: high for local argument flow;
provider availability and downstream bridge implementations remain external.

## F4 — sneak/sprint dispatch, clocks and inclusive windows

The native owner is `T`, whose `getId()Ljava/lang/String;` returns
`TOGGLE_SNEAK`. Metadata contains `Toggle Sprint` and `ToggleSprint` aliases.
No separate `TOGGLE_SPRINT` owner is established by this report.

| Owner and method | Descriptor | Verified operands / offsets |
| --- | --- | --- |
| `T.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | `(LKE;)V` | Pass action pc 2 and event key pc 6 to helper pc 9; cancel original event pc 16 only if helper returns true |
| `T.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | `(LME;)V` | Ignore button `-1`; map `KEY_MOUSE+(button+1)`; pass action and mapped key pc 29; conditional cancellation pc 36 |
| `T.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(LIA;LK;)Z` | World-helper / replay-module predicate 0–22; screen handling 23–69; DOWN 70–139; other actions 140–383 |
| `T.CCCRIOHHOCCORRHCCOOOIHCCIRCHHI` | `()LK;` | Override value pc 17 when sprint override enabled; otherwise game sprint key pc 25–30 |
| `T.HRCCICOCIRIHIRHIHOHHIHOOOCOCRH` | `()LK;` | Override value pc 17 when sneak override enabled; otherwise game sneak key pc 25–30 |

The input helper returns false if the world helper returns null or the replay
module's `HRHHOCROHHIOHRRHIHRICRIOORICRO()Z` predicate is true. The world helper
can return null because of its own static suppression flag as well as a missing
world. The replay predicate depends on resource/provider state; it is not just
the module's enabled option.

With no screen, matching enabled DOWN updates the sneak timestamp at pc 102,
or sprint timestamp at pc 130 and sprint-held flag at pc 135. Every such DOWN
overwrites that timestamp. This branch returns false. On the other action
branch, the matching enabled sprint-held flag clears at pc 163. The enum has
only `UP` and `DOWN`; the helper itself tests `!=DOWN`, rather than comparing
explicitly with `UP`.

When not flying, matching enabled sneak flips `sneak:Z` at pc 231 if elapsed
`<=200 ms` (constant pc 211; `ifgt` pc 215). Sprint flips
`RRCRHIOHOORHIHOIICIIHOIORRCHCR:Z` at pc 342 if elapsed `<=400 ms` (constant
pc 322; `ifgt` pc 326). A successful sneak branch returns before sprint is
checked. The helper returns true on either successful toggle and the wrapper
cancels the original event. The elapsed check uses the stored timestamp; each
matching DOWN overwrites it. There is no separate initial-edge timestamp or
explicit prior-DOWN flag check in this helper.

Overrides change the effective trigger key. The writes still target the game
sneak or sprint binding, rather than the override option itself.

Evidence: [toggle bytecode](evidence/toggle-sneak.javap.txt):150–188,460–715,734–758;
[implementation handles](evidence/toggle-sneak.bootstraps.txt):1–29;
[world helper](evidence/client-util.javap.txt):99–108;
[replay predicate](evidence/replay-module.javap.txt):295–315.
Supporting source: `T:46–55,131–210,225–228`;
`P/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC.java:102–105`.

## F5 — screen bookkeeping reset and exact state-write operands

In `T.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LIA;LK;)Z`, a non-null screen-helper
result, after the earlier world/replay gates, writes:

| Offset | Field | Operand |
| --- | --- | --- |
| 31 | `RCHROCOCICRIROCRIHRRHHIRIICCRR:J` (sneak press time) | `0L` |
| 36 | `ORHRCHRHCHROCHOIRICRRCOORRHHCI:J` (sprint press time) | `0L` |
| 41 | `HCRHHCIIOCHRRORHHORCRRRRCORHHC:Z` (sprint-held marker) | `false` |

This block does not clear either stored toggle flag. It returns
`storedSneak && containerAllowed && eventKey==effectiveSneakKey` at pc 44–69.
`containerAllowed` is `toggleSneakContainer && !serverClassifier(HYPIXEL)`, as
resolved by `T.HRROIRCOCCOROIIOIRHICICHIHHHII()Z`, pc 0–27.

`T.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(LSE;)V` writes stored sprint to the game
sprint binding at pc 26 when its option is true, and stored sneak at pc 64 when
its option is true and the stored state differs from the game's binding state.
It separately supplies literal `false` at pc 119–120 when the event-carried
screen is non-null, is not the specific Lunar screen-wrapper type, sneak is
currently down and `containerAllowed` is false. The logical `sneak` field is
not cleared by that binding write.

For Minecraft-version enum member `HIIOHORROIOIHRIIHRHIOORHICRCCO`, a successful
toggle clears its applied flag instead of immediately writing the binding:
sneak pc 244–245, sprint pc 355–356. The constructor registers the separate
`T.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(LTE;)V` callback only for that same member
(pc 242–260, bootstrap 4). That callback passes stored sprint/sneak to the game
binding at pc 20 / 50 and sets the corresponding applied flags true at pc 27 /
57. No Minecraft version name or event cadence is guessed for this enum value.

`T.OCHOROORRCCHCOIHRRIHIRRROROROO()V`, pc 0–14, assigns the stored sprint flag
from the `toggleSprint` option. It neither unconditionally clears state nor
directly writes a game binding. The supplied reference index has zero direct
calls to this method. Thus a default option of true does not establish that this
method initializes the stored sprint flag in a running client.

Evidence: [toggle bytecode](evidence/toggle-sneak.javap.txt):150–181,200–227,
364–458,498–715; [bootstrap 4](evidence/toggle-sneak.bootstraps.txt):22–26;
[selected inbound references](evidence/inbound-selected.csv).
Supporting source: `T:46–55,68–76,111–133,150–191,208–210`.
No disconnect, module-disable or exception-release guarantee follows from these
local writes.

## F6 — hotkey reset and registry removal are separate operations

`H.reset()V` invokes inherited value reset at pc 1, then calls the nested
binding setter with `(KEY_NONE,false,false,false)` at pc 8–14. This method does
not unregister the binding.

`A.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Ljava/util/ArrayList;)V` replaces the hotkey
list only after calling `KS.remove()V` at pc 33 and
`D.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(LB;)V` at pc 40 for each old binding.
The first removes from `KS.COCORRRIRRHHOHCRCOCRCHHCRHHRIH:Ljava/util/Set;`
(pc 0–4); the second removes from the dispatcher's static list (pc 0–4).

`A.HOHHHHICIRICIHRHRCCRCHIHHRICCC()V` likewise removes old bindings at pc
41 / 48, creates replacement options numbered consecutively, serializes the
old option, migrates JSON keys, loads the replacement and installs the new list.
This resolves local reset/removal arguments and replacement ordering. It is not
a certification of malformed/sparse/>50 input handling, persistence migration
correctness for every case, or complete module-disable listener teardown.

Evidence: [option reset](evidence/hotkey-option.javap.txt),
[replacement/reindex bytecode](evidence/auto-text-hotkey.javap.txt),
[setting removal](evidence/keybind-setting.javap.txt):572–579,
[dispatcher removal](evidence/keybind-dispatcher.javap.txt):31–38.
Supporting source: `H:52–56`, `KS:204–206`, `D:32–34`,
`A:114–125,243–272`. Exact method anchors are in the machine-readable finding.

## Verification, command record and remaining limits

The bounded original-JAR inspections comprise 16 `javap -p -c -s`
disassemblies and 3 extracted `javap -p -v` bootstrap sections. The saved
selections contain 322 inbound reference rows and 146 bootstrap rows. The
original existing summary covers 17,432 parsed classes, zero failures, with the
same JAR/reference/bootstrap hashes; no whole-JAR index was regenerated.

`finalize.mjs` passes 171 static consistency checks: 132 instruction anchors,
12 exact lambda implementation bindings, 19 current input/source hashes and 8
index/negative-boundary checks. It records 32 unique method locations. Its
result is stored in [verification.json](evidence/verification.json); these checks
verify static evidence consistency, not target execution or runtime behavior.

Commands actually run from repository root, in addition to read-only
read/grep/glob, PowerShell CSV filters and scoped `git status` inspections:

```powershell
python decompiled/agent45-wave2/30-auto-input-flow/collect_evidence.py
node decompiled/agent45-wave2/30-auto-input-flow/collect-evidence.mjs
node decompiled/agent45-wave2/30-auto-input-flow/extend-evidence.mjs
node decompiled/agent45-wave2/30-auto-input-flow/finalize.mjs
git status --short --untracked-files=all -- decompiled/agent45-wave2/30-auto-input-flow
```

The Python attempt exited 1 because only an unavailable Windows Store alias was
present. Its unused task-local script was removed and replaced with the Node
collector. The first finalizer run exited 1 on a misrecorded validation anchor:
the deferred sprint flag field write is pc 27, not 26; the analogous sneak
write is pc 57, not 56. Both were corrected against the saved original bytecode
before rerunning successfully. Every exact `javap` command is retained in
`evidence/manifest.json` and `result.json`; no target class was loaded/executed.

The remaining producer boundary is explicit: there are **zero** direct
constructor references to `KE` / `ME` and **zero** constructor handles to those
owners in the complete supplied reference/bootstrap indexes. These are bounded
index results, not proof that events cannot be constructed reflectively,
natively, through an external adapter or from another artifact. The third raw
key-event constructor boolean therefore remains semantically unresolved. Actual
OS/window events, repeat mapping, event delivery/ordering, bridge execution and
runtime activation have not been established.

No input was injected, client/native/service code launched, dependencies
installed, network contacted, nested agent spawned, commit made or push made.
No whole-client readiness, original-source identity, behavioral-review admission
or disconnect/disable cleanup guarantee is claimed.

Next action: locate the repository-supplied version/native input adapter that
constructs the key/mouse events, statically resolve its exact constructor
operands and lifecycle calls, then revisit repeat and reset claims. Continue to
leave runtime activation and broad persistence claims open until supported.

## Exact changed-file inventory

All final files are task-local, newly created and uncommitted. Paths below are
relative to `decompiled/agent45-wave2/30-auto-input-flow/`; the full paths are
also in `result.json.changed_files`.

```text
REPORT.md
collect-evidence.mjs
extend-evidence.mjs
finalize.mjs
result.json
evidence/auto-text-hotkey.bootstraps.txt
evidence/auto-text-hotkey.javap.txt
evidence/bootstrap-selected.csv
evidence/client-util.javap.txt
evidence/event-bus.javap.txt
evidence/event-listener.javap.txt
evidence/hotkey-option.javap.txt
evidence/inbound-selected.csv
evidence/input-action.javap.txt
evidence/key-event.javap.txt
evidence/keybind-base.javap.txt
evidence/keybind-dispatcher.bootstraps.txt
evidence/keybind-dispatcher.javap.txt
evidence/keybind-setting.javap.txt
evidence/manifest.json
evidence/method-locations.json
evidence/module-base.javap.txt
evidence/module-resource-base.javap.txt
evidence/mouse-event.javap.txt
evidence/replay-module.javap.txt
evidence/screen-event.javap.txt
evidence/toggle-sneak.bootstraps.txt
evidence/toggle-sneak.javap.txt
evidence/verification.json
```
