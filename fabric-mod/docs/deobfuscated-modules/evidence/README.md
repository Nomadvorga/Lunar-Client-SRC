# All-module real-client evidence

The shared implementation and coordinator launch instructions are documented in [Inventory/Pack evidence](../../inventory-pack/evidence/README.md). The harness discovers actual native browser modules, accepts additional real runtime contributors, and attaches the current [source catalog](../SOURCE-CATALOG.json) by path and SHA-256.

The accepted [source-import membership](../../../tools/inventory-pack/MODULE-MEMBERSHIP.json) defines the 85 required modules. The full 92-row catalog is retained, with the seven excluded rows recorded informationally. Missing scenes or behavior contributors block required members; `armorstatus` maps explicitly to browser ID `armor-status`. Historical readable sources, settings-only cards, unported game behavior, and original runtime/pixel equivalence remain distinct. An empty or incomplete native browser therefore cannot produce a false all-module success.

Primary startup API: `dev.renderhud.deobfuscated.evidence.ModuleEvidence.install()`; alias: `dev.renderhud.inventorypack.evidence.InventoryPackEvidence.install()`. Both require an opt-in property. New module runtimes contribute scenes through `ModuleEvidence.register(Consumer<ModuleEvidence.Plan>)` before the real world fixture finishes.

No all-module client execution or screenshots have been produced by the smoke worker. Final compilation and client execution are coordinator-owned.
