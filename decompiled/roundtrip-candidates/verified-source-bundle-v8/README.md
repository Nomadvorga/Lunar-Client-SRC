# Final seventh baseline source/proof freeze

Read RESULT.md and RESULT.json first. Selection is fixed at 449 main-JAR identities from supplied seventh HEAD f6236bd3d781cfab851946397d3eccfc41320677. Source objects are byte-exact; metadata uses checked lossless gzip. Use source-unit-closures.json for accepted source ownership, source-payload-map.json for classification, evidence-map.json and legacy-path-map.json for original path representations, and protected-hashes.json for this freeze's actual observation timing.

New helpers are metadata/source readers only. Old helper source is preserved as proof text and must not be executed. The new materialize-text.cjs can restore a known source SHA only to the owned ignored preparation prefix; it has only been exercised with --check-only. No compiler, client, native or dependency implementation closure is bundled.

The terminal inventory excludes only itself. Its SHA is supplied in the handoff to avoid a self-hashing cycle. No writes are permitted after sealing.
