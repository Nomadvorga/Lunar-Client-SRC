# Local dependency inputs v5

Workstream 9. This directory owns a bounded, offline exact-entry supplier search
for the five missing owners recorded by `dependency-frontier-v4`.

The helper reads ZIP/classfile bytes and existing v4 evidence. It never loads a
target class. Real suppliers remain dependency inputs, never recovered sources.
See `RESULT.md`, `supplier-catalog.json`, `search-receipt.json`,
`validation.json`, `protected-hashes.json`, and the terminal `inventory.json`.

Historical v4 experiments are read-only and are not replayed. There are no
client compiler experiments or strict-oracle invocations in this workstream.
