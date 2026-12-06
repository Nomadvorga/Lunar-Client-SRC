# Kill Sounds

Portable Java 17 implementation of `KILL_SOUNDS`, owned by
`com/moonsworth/lunar/client/p_62/p_09/p_02/KillSounds`.
The original owner remains **VERIFIED** in the untouched inventory/ledger;
that original-source status does not certify this portable integration.

## Implemented behavior

`KillSounds` creates six disabled child settings in source enum order:
PLAYER_KILL, MELEE_KILL, BOW_KILL, ROD_KILL, THROWABLE_KILL and BEDWARS_WIN.
Each has volume 100, nullable initial filename, the exact child ID, source
selection policy and hidden-controls predicate. Folder/preview action width
is 120. File refresh marshals to the main thread, creates the profile-relative
`killsounds` directory when missing, preserves filesystem enumeration order,
accepts lowercase `mp3`/`wav` only and retains files of size `<=1048576` bytes.
The first remaining filename replaces an invalid selection; an empty list
forces an empty string. It does not invent sorting, filename sanitization or
audio-content validation.

Playback gates the child or preview force flag, nonempty filename and positive
volume. It resolves the profile folder, divides by `100.0F`, and requests
`playMp3FromURL(uri, volume, false, false)`. A failed classified request falls
back to PLAYER_KILL. There is no installed player, sound decoder or real audio.
The parent/effective event gate belongs to subscription, matching the source;
the direct playback method intentionally gates only the child.

Profile-open handling cancels the prior polling task with `false`, closes its
watch service, requests CREATE/DELETE/MODIFY/OVERFLOW, schedules fixed-rate
polling at 0 then every 1 second and refreshes immediately. Polling only refreshes
on nonempty events, preserving the original lack of `WatchKey.reset()`.
Close cancels/closes owned registration and watcher handles. Persisted volumes
use numeric int/range decoding with isolated failures; defaults, child enablement,
filename callbacks and refresh-after-load are retained.

`KillPatterns` implements translated `death.*` parsing before custom patterns,
background initialization of `kill-sound-chat-patterns.json`, ALL/HYPIXEL rule
selection, source game filters, username quoting, the exact 3..16-character
target regex, `Matcher.find()` and logical 5-minute compiled-pattern expiry.
File failure clears previous rules; malformed rule loading retains any entries
already parsed. Invalid regexes retain their original uncaught parse boundary.
No patterns or runtime server data are guessed or bundled.

`KillEvents` retains projectile tracking at squared distance `<=3.0*3.0`, direct
entity-hit ARROW classification, projectile-removal arrow/rod/throwable selection,
melee `hurtTime==0`, vector add then float narrowing, min/max encompassing, and
the two one-unit box expansion requests. Native box expansion/intersection and
JOML distance arithmetic are typed version/library boundaries. Name extraction
preserves duplicate tab/entity aliases. Chat correlation runs on the main queue,
uses player state at execution time, consumes hits once, expires at 15 seconds,
and preserves classified/default fallback. World change clears both caches.
The exact BEDWARS plus `VICTORY!` title branch requests BEDWARS_WIN.

## Original evidence

| Original methods | Responsibility | Evidence |
| --- | --- | --- |
| `KillSounds.m_14854/m_14855`, `load`, `m_09265`, `onClose` | Children, controls, load and watcher lifetime | [source](evidence/source/KillSounds.java), [javap](evidence/bytecode/KillSounds.javap.txt) |
| `m_14893..m_14897`, `KillSoundSettings`, `C_03023` | Files, playback, settings and dropdown callbacks | [settings](evidence/source/KillSoundSettings.java), [child](evidence/source/C_03023.java) |
| `C_03031.m_14915..m_14927` | Correlation, expiry, geometry and fallback | [source](evidence/source/C_03031.java), [javap](evidence/bytecode/C_03031.javap.txt) |
| `C_03026`, `C_03028`, `C_03029` | Translated/custom parsing and filters | [translation](evidence/source/C_03026.java), [custom](evidence/source/C_03028.java), [filters](evidence/source/C_03029.java) |
| `C_04800.accept`, `C_04801`, `C_04828` | Case-sensitive extension filter, polling and main queue | [filter](evidence/source/C_04800.java), [watcher](evidence/source/C_04801.java), [executor](evidence/source/C_04828.java) |
| `C_00665.m_01940/m_01942`, native bridge methods | Encompassing math and unavailable version geometry | [source](evidence/source/C_00665.java), [javap](evidence/bytecode/C_00665.javap.txt) |

[owners.json](evidence/owners.json), accompanying mapping/ledger extracts and
original static javap identify source and class-entry hashes.
[provenance.json](evidence/provenance.json) pins the original JAR, mapping and
ledger hashes. Evidence is not an executable dependency.

## Integration and verification

[INTEGRATION-REQUEST.md](INTEGRATION-REQUEST.md) gives native targets/descriptors,
thread/event gates, geometry and watcher ownership. Required constructor services
reject null; no filesystem, audio, scheduling, event or geometry backend is
installed. The standard shared options UI owns widget rendering; this module
provides its settings, visibility and exact button-width operands. This owner
has no custom HUD/world draw pass. The pattern file is a profile/common runtime
input, not a recovered bundled resource.
[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) requests the two original icons.

Run from this directory:

```powershell
& ./verification/verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

Both standalone suites use synthetic chat/entities, deterministic clocks,
captured geometry/audio calls, in-memory files and fake watcher handles. They
cover selection/size/case boundaries, settings, previews, failures, watcher
ordering, cache expiry, correlation and native geometry operands. Evidence is
read as text only. [verification/FINAL-RECEIPT.json](verification/FINAL-RECEIPT.json)
records the durable exact-three, independent and extracted-source verification.
Passing portable tests does not establish audio, game-runtime or pixel parity.
