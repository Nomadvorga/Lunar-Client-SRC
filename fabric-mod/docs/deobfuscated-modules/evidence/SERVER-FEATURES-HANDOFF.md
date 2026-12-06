# Server-feature native adapter handoff

The owned adapter package is `src/client/java/dev/renderhud/deobfuscated/serverfeatures/`. It registers the imported `hypixel-bedwars`, `hypixel-mod`, `pvp-info`, and `team-view` implementations through `public ServerFeatureModules.install()`. The coordinator has wired that call into `DeobfuscatedModulesClient`. The shared registry continues to own tick, HUD and disconnect dispatch. This delivery has standalone Java type checks and bytecode inspection; it has no client execution, applied-mixin verification, screenshots or original-runtime/pixel certification.

## Coordinator wiring

1. Keep `ServerFeatureModules.install()` in the shared initializer.
2. Add `deobfuscated.serverfeatures.mixins.json` to the installing artifact's `fabric.mod.json` mixin list. The owned JSON declares 12 client mixins and `defaultRequire: 1`.
3. In the shared nametag compositor, after cancellation and for the primary player-name branch, pass its native `List<Text>` through `ServerFeatureModules.levelHeadLines(player, lines)`. The returned list follows the accepted source's above/below setting. The host still owns the main-name index. Without that call, fetched level data is available but no extra label is drawn.
4. The native vanilla-title mixin calls `ServerFeatureModules.titleText(text, primary)`. If the shared Titles adapter replaces vanilla rendering, apply the same native text transformation to that adapter's title/subtitle components before painting. Otherwise trap colors affect only the vanilla fallback. Do not claim cross-module title integration until this is wired and exercised.
5. Compile/remap and run the coordinator's real-client checks. Standalone `-proc:none` does not prove mixin application or conflicts with other render replacements.

No shared startup, build, metadata or sibling-owned source was edited by this worker.

## Registered bridges

| Browser ID | Native input and supported behavior |
| --- | --- |
| `pvp-info` | Local player health updates, executed attack swings, accepted item use, completed consumption and authoritative damage. Collection continues while its HUD is disabled. Local daily/session persistence uses the accepted `PvpStatistics.Persistence` shape. |
| `pvp-info-melee`, `pvp-info-health`, `pvp-info-projectile` | Accepted child HUD painters, native font/items/textures, child positions and options, separate saved configurations. Aimed player swings feed accuracy; they do not assert server acceptance. Combo requires an actual player-attack damage packet matching a recent aimed swing within four local ticks. |
| `hypixel-mod` | Actual connection brand/server-address gate; native game-message suppression/transforms, signed-chat suppression, rich tab-name transforms, explicit locraw action, source autocomplete through native `ChatInputSuggestor` when real party data exists. Automatic command policies queue suggestions for an explicit send action. |
| `hypixel-tps` | Source rolling display fed from observed world-time packet deltas. This is batched observed timing, not a recovered original server-tick provider. |
| `hypixel-bedwars` | Actual location, inventory/container snapshots, native roster/sidebar/below-name score data, received chat and armor-stand names. Native food/armor visibility, hardcore-heart texture selection, bed dye-color choice, trap title color fallback and trap sound policy. |
| `hypixel-bedwars-stats`, `-height-limit`, `-resources`, `-upgrades`, `-team`, `-timers` | Six accepted child painters with native GUI primitives and separately saved display/position settings. Upgrade visibility filters have explicit actions and persistence. Passive `badlion:timers` payload receiver feeds the accepted protocol; observed world-time deltas feed its tick clock. |
| `team-view` | Full native `Style` identity and rich component trees from actual tab/sidebar/player names. Accepted team membership rules and world marker painter use native vertices/fonts. Optional remote positions and party membership come only from available real providers. |

`PvpInfo` and `TeamView` enabled state is saved explicitly. PvP parent saves only its own options and enabled state; child files own their display/position options, avoiding stale duplicate settings. PvP statistics live at `config/renderhud-serverfeatures/pvp-info/statistics.json`, with atomic replacement where supported. Invalid JSON/date decoding is checked before updating live statistics and disables writing for that process, preserving the existing file.

Only arrow/spectral-arrow entities are eligible for bow accuracy. An owned arrow must be observed near the local shooter, then hit an entity through authoritative damage or a native block collision. Entity removal only forgets tracking; it does not count a miss. A multiplayer client that receives no collision/damage outcome leaves that shot unresolved. W-tap, rod accuracy, creative pearl predicate and pearl distance remain unavailable.

## Optional real providers and data

Implement `ServerFeatureProvider` and expose it through Fabric entrypoint `renderhud-server-features`, or call `ServerFeatureModules.registerProvider(provider)` on the client thread. `available(client)` decides whether an instance currently supplies data. `availableProviders()` and the settings status action report detected instances.

- `location(client)` supplies an actual `HypixelMod.Location`. Without a provider, only a real response within five seconds of an explicit outgoing `/locraw` updates location. Scoreboard text never becomes a location provider. World changes invalidate old location.
- `partyNames(client)` returns `null` for an absent provider and an empty set for a provider reporting no party. Autocomplete preserves vanilla behavior while party data is absent.
- `self(client)` and `teammates(client)` supply actual dimension/position/label snapshots for the accepted remote marker policy. No Apollo transport is bundled or simulated.
- `data(path)` may supply the source data files. Fallback order is an existing file under `config/renderhud-serverfeatures/`, then the native `lunar:` resource. Relevant paths are `hypixel/bedwars.json` and `hypixel/teamview.json`. Source lazy-load rules remain in effect; install data before activating that consumer.
- `levelSession(client)` and `request(request)` implement a real level service. Only the explicit Fetch action executes requests; it first seeds the accepted pending queue from the actual native roster. No endpoint, credential, fake level response or background request transport is invented.

Missing original `lunar:` level-format/autocomplete/icon resources remain resource limitations. The package does not generate substitutes or infer private services. Malformed provider data or source metadata can still fail the corresponding consumer and must be diagnosed by the coordinator.

## Behavior evidence

`ServerFeatureEvidence` registers with the shared opt-in harness. It contributes these scenarios without duplicating root's HUD evidence:

| Scene | Provenance and assertion |
| --- | --- |
| `800-serverfeatures-local-pvp-hud` | Native accepted child HUDs over the real world; fixture deliberately enables, expands and positions all three panels. |
| `810-serverfeatures-local-pvp-miss` | Explicit native key-press injection and held attack binding while looking upward; executed `doAttack` must increment source melee failures. |
| `815-serverfeatures-health-baseline` | Integrated server sets actual player health to maximum and waits for synchronization. |
| `820-serverfeatures-local-pvp-health` | Integrated server damages the actual survival player; native health synchronization must increment lost-health statistics. |
| `830-serverfeatures-native-style-fixture` | Clearly labeled generated native text page checks equal RGB/different complete Style and distinct translation-payload round trips. It supplies no remote membership. |
| `832-serverfeatures-hypixel-components` | Clearly labeled generated party message passes directly through the accepted chat policy and native component transformer; shortened text and native child style are checked. This bypasses the live server gate deliberately and establishes only that policy path. |
| `834-serverfeatures-bedwars-resource-fixture` | Source scanner reads real synchronized inventory under deliberate temporary activation; native canvas draws its resulting lines. Independent sums check counts, then live location/HUD gates must remain absent. |
| `840-serverfeatures-restore-pvp` | Restores child and parent PvP settings, pitch, input and screen. |

Fixture pages are native Minecraft screens with prominent fixture descriptions. They do not recreate an original server UI or imply live Hypixel operation. Evidence flags block adapter command dispatch and level requests. This worker did not run any of these scenes.

Explicit coverage blockers remain for live Hypixel/Bedwars/Apollo services, level-label host wiring, real remote Team View markers, missing original bed/wool model geometry, height-limit wool darkening and unexercised PvP metrics. Native bed color selection uses modern vanilla bed textures; it does not reproduce the original custom mesh. Original Titles compositor, presence transport and original shaders are absent. Signed chat is suppressible; component replacement is applied to native game messages, without inventing a new signed-chat signature.

## Validation

- Standalone `javac --release 21 -proc:none` against actual imported portable classes and named Minecraft/Fabric dependencies; all 33 owned server-feature and shared harness Java files passed together.
- Read-only class bytecode inspection confirmed attack/consume invocation descriptors, typed bed-texture call and both native title draw calls. Packet injections use TAIL after `NetworkThreadUtils.forceMainThread`.
- Coverage regression exercised the actual `CatalogCoverage` implementation against the current catalog/membership with a small external plan fixture: 85 required, seven informational, explicit armor browser mapping, missing-membership blocker.
- The owned statistics document validator passed a standalone pure-Java check of accepted source output and empty records, and rejected eight malformed shape/date/number cases before native persistence would mutate live state or replace an existing file.
- Both PowerShell scripts parse. No Gradle, Minecraft, remapping, commits or pushes were performed.

Temporary compiler arguments and bytecode/coverage checks are in `C:/Users/PC/AppData/Local/Temp/opencode/serverfeatures-worker9-check/`. Their existence and successful static checks do not establish production launch success.
