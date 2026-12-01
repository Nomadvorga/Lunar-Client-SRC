# Wave4 Task09 — player/team owner recovery

**Qualified locally:** 3 complete ordinary source owners; 3 strict mismatches preserved. Adapted additions: 0. Coordinator admission was not performed.

| Gate | Result |
|---|---|
| Baseline | admissions-021: 359 ordinary + 346 adapted = 705 distinct identities |
| Candidate exclusion | Exact 705-entry chain reconstructed; no selected admitted, current pending-proposal, owner-root reservation, or earlier selected-source-owner overlap |
| Original owner closures | 6/6 singleton closures; no nested, anonymous, enclosing, or nest-member output |
| Source | Existing CFR raw source copied byte-for-byte; raw/readable source hashes agree for all six |
| JDK 17 javac | `--release 8 -proc:none -implicit:none -g:none -encoding UTF-8`; exit 0; exactly 6 emitted classes |
| Current strict verifier | 6 selected, 3 MATCH, 3 MISMATCH, 0 UNRESOLVED; exit 1 |
| Historical strict verifier | 6 selected, 3 MATCH, 3 MISMATCH, 0 UNRESOLVED; exit 1 |
| Negative controls | Both unchanged verifiers reject a public-access-bit mutation on a passing class; original mismatches remain |

## Selected owner closures and strict dispositions

- `com/lunarclient/apollo/player/v1/ModMessageOrBuilder`: `com/lunarclient/apollo/player/v1/ModMessageOrBuilder.class` (original da0d715cd1cf95321eeb0f8a3c2baf1f4ea0646183f6ef62364a790cc1ac5732; emitted 12560cd19241348ab3f7bc7a35581ad466d603128fa1c26647812a41a496ed10); source SHA-256 `df1ea949f60180fc749ecab026d8aa728fa94a6399ee5f940512bf739f104753`; MISMATCH — class/Deprecated.
- `com/lunarclient/apollo/player/v1/PlayerHandshakeMessageOrBuilder`: `com/lunarclient/apollo/player/v1/PlayerHandshakeMessageOrBuilder.class` (original 58968fd6e14993644485429014781619672508b0f7eb36d54d37c7de46dca8dc; emitted f48940ce81e613f358a2975f585e96925f80efbe01e280dbd19a143879b8eba6); source SHA-256 `4eaeb701c7ca4b2f41684848b90de1f48503b2a402ebbf2ecd6b1b9c1ea42f95`; MISMATCH — method/["getInstalledMods","(I)Lcom/lunarclient/apollo/player/v1/ModMessage;"]/Deprecated; method/["getInstalledModsCount","()I"]/Deprecated; method/["getInstalledModsList","()Ljava/util/List;"]/Deprecated; method/["getInstalledModsOrBuilder","(I)Lcom/lunarclient/apollo/player/v1/ModMessageOrBuilder;"]/Deprecated; method/["getInstalledModsOrBuilderList","()Ljava/util/List;"]/Deprecated; method/["getModStatus","()Ljava/util/Map;"]/Deprecated.
- `com/lunarclient/apollo/player/v1/UpdatePlayerWorldMessageOrBuilder`: `com/lunarclient/apollo/player/v1/UpdatePlayerWorldMessageOrBuilder.class` (original 7a055e2fb7c83438be62a74a8aa1ef11b4177964075f68899aab7c56d689d112; emitted 1400a0b9f2f87b1f897619eb130e3b4ad07afc9ae8a3740ef17812eed9915923); source SHA-256 `4699d04f502d36c91d6cac70e17c4b3d1f3ffc7a12cb7d6e9588fe9c1223690e`; MATCH.
- `com/lunarclient/apollo/team/v1/ResetTeamMembersMessageOrBuilder`: `com/lunarclient/apollo/team/v1/ResetTeamMembersMessageOrBuilder.class` (original dd86ef9ae4eb93a4db670e8c909d170232178092080b996ff1eb76360c195cab; emitted 4efbedce0ee2969875d74a1ae38493bfa57d60885dafa5e48cf2fff6f838cd70); source SHA-256 `a0d4db3179dac596d836c47ca4ca236090ca647e21df224597208a083eac6a6f`; MATCH.
- `com/lunarclient/apollo/team/v1/TeamMemberOrBuilder`: `com/lunarclient/apollo/team/v1/TeamMemberOrBuilder.class` (original bbf6c3c7a8e546c43cc8cc3d5b985efd78cbe7b269c26b11e1a05a0f4ce739e3; emitted d9e036736c694e97df2957544ebc2a6763ec0586c35fbc8a5bff6feca2d48687); source SHA-256 `e7296a453a93d98d48d874f334a8c42541d670690c84ec260d2cce4c74fd044e`; MISMATCH — method/["getPlayerDisplayName","()Lcom/lunarclient/apollo/common/v1/Component;"]/Deprecated; method/["getPlayerDisplayNameOrBuilder","()Lcom/lunarclient/apollo/common/v1/ComponentOrBuilder;"]/Deprecated; method/["hasPlayerDisplayName","()Z"]/Deprecated.
- `com/lunarclient/apollo/team/v1/UpdateTeamMembersMessageOrBuilder`: `com/lunarclient/apollo/team/v1/UpdateTeamMembersMessageOrBuilder.class` (original 551c7e8fcaaa9b7cdac86e35b751dc51e33d72100abbacead9ebd66ffbab831f; emitted b5f8bfa032687aafef5ce29c53dbe28ecfbf89b4a2fc1c44bc35846db3e45c9a); source SHA-256 `78344a6c53fcaff1d900ad78d3ca6fa98d9c8aaeb9f44dd7cb09dae51cc630f6`; MATCH.

## Genuine dependencies and reproducibility

- The compiler classpath is a task-owned archive sliced byte-for-byte from the original JAR (supplier archive SHA-256 `3a0c10cf734a211b3181c7a1a0fffa301a2a3b3f9ff52f73cb541bad545c7993`; origin archive SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`), with all six selected owner closures removed. 17426 supplier class entries are individually hash-indexed; suppliers are not counted as recovered classes.
- Exact arguments, executable hashes, numeric exits, stdout/stderr, and strict output paths are in `commands/`; full machine reports and class inventories are in `evidence/`.
- Original and emitted selected closures are retained separately. Source, dependency, original-member, emitted-class, verifier-report and complete tree hashes are preserved.
- `evidence/negative-controls.json` records the deliberate mutation in an isolated copy; it is not part of the selected output or recovery count.

## Scope and exclusions

- The API v8/v9 screens place protobuf v1 outside their API recovery boundary. The previous protobuf v6 attempt selected only the distinct `EmbeddedCheckoutSupport` enum owner in player/v1; that failed two-class closure was excluded and not retried. The event payload batch uses `apollo/evnt/v1`, and the world-render batch team dependency uses `apollo/module/team`; neither is this exact player/team v1 contract scope.
- The exact source-owner gate, append-only admission reconstruction, pending v10 proposal set, reserved owner roots, previous-scope scan, and complete bounded package source inventory are in `evidence/owner-exclusion-gate.json`, `evidence/original-metadata.json`, and `selection.json`.
- Earlier read-only exploration preceded the protected-input snapshot. The before/after pins therefore qualify unchanged bytes from the recorded precompile snapshot onward; no retrospective pre-read guarantee is claimed.

## Limitations

- The unchanged strict policy establishes structural MATCH only. It does not prove source-text identity, byte-identical original output, full JVM verification, runtime/linkage behavior, standalone external dependency closure, activation, or whole-client readiness.
- No target/client/native code was loaded or executed. No shared sources, tools, verifiers, admissions, sealed evidence, other worker directories, or original files were modified. No install, network, Git mutation, or delegation occurred.
- 3 ordinary proposals remain pending independent coordinator review; the other 3 candidate classes are excluded for their preserved structural mismatches. Whole-client readiness remains UNKNOWN.
