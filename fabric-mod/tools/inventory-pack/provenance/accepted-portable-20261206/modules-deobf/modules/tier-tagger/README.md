# Tier Tagger

Portable Java 17 implementation of `TIER_TAGGER`, in
`dev.lunarmodules.modules.tiertagger`. It recovers provider decoding, fetch/cache
policy, settings and rich nameplate payloads. It does not run the original
client, contact providers, or supply a game nameplate compositor.

## Authority and evidence

Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_74/TierTagger`.
The exact original owner, constructor offset `1118`, source identity and original
statuses are retained in [evidence/inventory.csv](evidence/inventory.csv).

| Evidence | SHA-256 |
| --- | --- |
| Original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Owner original class entry | `4ab866956b7dd46435d1f458093b8c22245c3b014aeb09a926e7f1023b7b05dc` |
| Owner Vineflower source | `72bc9c1e8f80acb6e7cce814cd7828e09b684a73d99ca38cf8ba6206be0b2ca1` |

[authority.json](evidence/authority.json) hashes all 20 captured sources and 44
original class entries, including nested classes. Static disassemblies are
[original-javap.txt](evidence/original-javap.txt) and
[mapped-javap.txt](evidence/mapped-javap.txt). [method-index.tsv](evidence/method-index.tsv)
maps exact original/mapped methods, JVM descriptors and 1-based disassembly
lines. [mapping.tiny](evidence/mapping.tiny) and the descriptor mapping retain
the local symbol evidence. Nothing in `evidence/source` is compiled or executed.

The owner remains `VERIFIED / UNIQUE_CANDIDATE / vineflower`; inventory
`portStatus=NOT_ASSESSED`, `visualParity=NOT_CHECKED` remain authoritative.
The captured `C_02712` and `C_04709` helpers remain `MISMATCH / code-length`;
see [ledger-exceptions.json](evidence/ledger-exceptions.json). Portable verification
does not repair or promote those research units.

## Implemented behavior and method closure

| Original methods | Portable implementation |
| --- | --- |
| `TierTagger.<init>()V`, `m_14855`, `m_14963`, `m_15199`, `invalidateCaches` | Exact defaults, source/version gates, option visibility, configuration, enable/reset/cache lifecycle |
| `TierTagger.m_17655`, `m_17656`, `m_17657`, `m_17658`, `m_17659(II)I`, `m_17660(II)Ljava/lang/String;`, `m_17661`, `m_17662` | Filtering, first matching name line, prefix/suffix/separate payloads, icons, rank/tier/retirement/region colors |
| `TierTagger.m_17663`, `m_17676` through `m_17684`, nested `C_03336/C_03337` | Local message replacement IDs, examples, source/mode cycling, remembered modes, saved enum/API-name codecs |
| `C_03340.m_17701(Ljava/lang/String;Z)Ljava/util/concurrent/CompletableFuture;`, `m_17702/3` | HTTP request/response/timeout policy in `TierData.Http` |
| `C_03349.m_17758/9`, `m_17760/1`; `C_03350.m_17766/7/8/9` | TierTests and MCTiers/PvPTiers/SubTiers mode/profile payload decoders |
| `C_03352.init`, `m_17770/1`; `C_03345`, `C_03347`, `C_03348` | Runtime metadata, endpoint normalization, fallback lists, format/icon/color/version selection |
| `C_04932.get`, `run`, `m_26638` through `m_26642`; `C_04826.m_26210/12` | Fetch queue, processing/null markers, recency, retries, task identity/reset, name/NPC/UUID filters |

The module starts disabled, with MCTiers.com, `TIER` and `HIGHEST_FALLBACK`.
Version ordinal `==1` forces TierTests; the additional multiline hook exists
only at ordinal `>=16`. These are ordinal conditions, not inferred release names.
Non-self filtering retains the native team-name facts, version-4 UUID rule and
Hypixel version-1 UUID exception, blank/space/section-sign checks and dummy-hook
exclusions. The section-sign filter remains `§`.

Display cache: maximum 100, expire after access 2 minutes. Provider cache:
maximum 650, expire after write 15 minutes. Interest expires after 7 seconds;
dispatch waits 150 ms after an attempted job and 10 ms when idle. Two attempts,
processing/null markers, reinterest queue promotion and stale-completion identity
checks are retained. A polled task whose interest expired can leave a processing
marker until clearing or expiry, as in the original. A deterministic `pump()`
replaces the autonomous loop; the adapter owns cadence, clock and executor.
Eviction uses a local access-ordered bounded map; Guava's segmented concurrent
eviction scheduling is not reproduced.

Requests remove one trailing slash, carry a 10-second request timeout and
`LunarClient/<version>` user agent. The asynchronous derived future has a separate
injected 10-second deadline; timeout does not cancel the transport. Statuses
400/404/422 yield available empty objects, other non-200 statuses unavailable
results, and malformed response JSON an available empty object. Provider mode
loading is one-shot with fallback retention. The local JSON reader handles
standard JSON and the used primitive coercions; it is not a reimplementation of
all Gson lenient syntax or its exception types.

## Integration and resources

Construct `Metadata` with an explicit version resolver and invalid-version
fallback ordinal; load only an authorized runtime JSON snapshot. Supply all
enabled-source `Provider` instances, transport, timeout scheduler, executor,
clock, error/log sinks and option-refresh service. Missing required services fail
explicitly. Native I/O is never hidden inside a default transport or timer.
The original executor has 8 core/64 maximum threads, queue 64, 60-second keepalive,
daemon thread factory and caller-runs rejection policy; choosing and running that
executor is adapter work. Source request/cache policy stays in this module.

`Text`, `Player`, `NametagEvent` and `MultiLineEvent` carry native style/snapshot
facts; the adapter must preserve Adventure styles, live event line ownership,
cancel status, current name selection and hook registration/event order.
`LocalMessage` is a local UI command whose returned ID is fed to
`recordMessageId`; it is not network chat. Bind key callbacks using the game's
source predicates. [native-targets.tsv](evidence/native-targets.tsv) provides exact
original/mapped event/player/transport targets and descriptors. The native
nameplate compositor, fonts, events and base option widgets remain unavailable
here; there is no substitute layout or runtime-parity claim.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) records exact hashes of the two
bundled feature icons. The runtime input is
`<injected client data root>/offline/multiver/tier-tagger.json`; it is not a bundled
asset and has no fabricated hash. Loader/path evidence is `C_03352.init` and
[data-path-excerpt.txt](evidence/data-path-excerpt.txt). No assets were copied and
no local profile/configuration was inspected. Coordinator work is to capture the
exact entries, supply authorized data, and bind the typed integration interfaces.

## Verification and reproduction

From this module directory:

```powershell
& ./Verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

This compiles shared `api/core/render`, then only this module and its standalone
`TierTaggerTest`, with `--release 17`, an empty source path, no other module
classes and no dependency downloads. Runtime requirements are `java.base` and
`java.desktop` (`java.awt.Color.decode` for the recovered TierTests policy).
Fixtures cover metadata/JSON, provider errors/timeouts, payload coercion,
cache bounds/expiry/retries/task identity, defaults/colors, version/filter gates,
rich hooks, configuration and lifecycle. All identities, clocks and responses
are synthetic; tests capture transport requests without creating an HTTP client.

From repository root, the exact selected private build is:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('tier-tagger','team-view','nick-hider') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/tier-tagger/build/verification"
& ./modules-deobf/modules/tier-tagger/Verify-Extracted.ps1
& ./modules-deobf/modules/tier-tagger/Finalize-Verification.ps1
```

`Verify-Extracted.ps1` checks the successful exact-three build's source hashes,
archives text/source evidence plus the shared foundation, excludes `build/`,
previous receipts and all binary classes/JARs, verifies every extracted hash,
then compiles/tests each module from its extracted directory. Compilation and
tests never use research paths or original binaries; those remain optional
static-evidence inputs only for `Capture-Evidence.ps1`/`Capture-Resources.ps1`.
`Index-Evidence.ps1` needs only the captured text evidence.

Durable results are [module-tests.json](verification/module-tests.json),
[private-build.json](verification/private-build.json),
[extracted-source.json](verification/extracted-source.json), the associated logs,
[extracted-batch03.json](verification/extracted-batch03.json) and
[completion.json](verification/completion.json). Generated artifacts and source
archives live under `build/` and their historical paths are plain receipt data;
they are not required in an exported source tree. Recorded commands and passing
tests establish portable behavior only; game integration, runtime and pixel
parity have not been checked.
