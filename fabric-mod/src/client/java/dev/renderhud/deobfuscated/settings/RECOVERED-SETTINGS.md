# Recovered native settings coverage

`RecoveredModuleSettingsPages` keeps Inventory/Pack routing first and binds the
remaining pages to the registered `ModuleBridge`. Child resolution returns
`null` for unrelated or unknown action IDs and performs no settings mutation.
The shared screen, layout, option contract and frozen recovered payloads are
outside this implementation.

## Source authority

Numeric bounds, defaults, categories and visibility in
`RecoveredSettingsSchema` come from each module's `reference` or `evidence`
sources and its installed owner codec. A range with source subdivision zero
retains arbitrary in-range numeric input. Positive subdivisions retain the
source rounding and slider controls.

The adapter uses complete codec projections for the installed model, visual,
item and world modules: 3D Skins, OneSevenVisuals, Overlay Mod, Shields, FOV,
Fog, Weather Changer, 2D Items, Item Physics, Hit Color, Glint Colorizer,
Particle Changer, Mob Size, ItemCustomizer, Block Outline, Shiny Pots, Hurt Cam,
Damage Tint, Chunk Borders and Hitbox. Other registered modules retain the
existing public-field adapter and its explicit supplemental codec fields.
These projections establish coverage of published installed settings; they do
not establish that every original-client setting or runtime feature is present
in those owners.

Captured construction defaults fill omitted codec values. Explicit source
defaults cover sparse FOV/Fog/Weather fields, every Auto Text Actions row,
every Auto Text Hotkey row and its nested binding, and dynamic dropped-item
scales. ItemCustomizer's installed bridge publishes both hands and all current
dropped scales, including values omitted by its sparse source save.

## Native children and mutation paths

| Family | Native children | Mutation and reset behavior |
| --- | --- | --- |
| OneSevenVisuals | Modern animations and modern items | Scoped views of the registered owner codec; legacy/version-inapplicable fields stay hidden. |
| Particle Changer | Each child published by the installed owner | Escaped flat Properties keys remain flat; child reset restores only that prefix. |
| ItemCustomizer | Held items, animations, dropped items, per-item/global/empty-arm configurations, held and dropped item selection | Item selection uses the installed owner's registry, including potion variants. Selection, half-step scale changes, split-hand callbacks and copy-hand use the live source objects. Configuration reset retains its object; collection resets call the owner's reset methods. |
| Auto Text Actions | Each live action row | All eleven source fields are materialized. Add, clone and remove use the owner's lifecycle. Editing and row reset retain the action object and validation path. Root reset calls the owner and clears queued titles. |
| Auto Text Hotkey | Each live entry, including default-valued additional rows | Text and binding edits retain the registered entry. Keyboard/mouse capture includes modifiers; Escape clears the binding. Root reset uses `resetBindings`, preserving enabled and notification state as the source does. |

Collection removal controls live on the collection page because source removal
can renumber or replace rows. Item selection removes overrides from its parent
selection page. These actions cannot leave the active row editor pointing at a
renumbered sibling through the normal native navigation path.

The ItemCustomizer bridge exposes a scalar editor through `settings()`, while
`VisualItems.customizer()` owns the live configurations. The adapter verifies
the registered bridge before using that live owner and invalidates the scalar
editor before direct source mutations. The selection helper reads the owner's
private registry snapshot without creating a second catalog or changing the
recovered owner.

Input conversion happens before codec mutation. Successful changes persist
through the injected bridge saver (the registry in production). Valid live
changes survive `UncheckedIOException` so the page's Save settings action can
retry. Owner callbacks, including ItemCustomizer's immediate/deferred saves,
retain their existing behavior. Auto Text Hotkey's source codec still omits
unused rows and renumbers entries when loading; the adapter preserves that
persistence policy.

## Remaining bounds and validation

The shared option contract rejects zero slider steps, and the shared screen
requires a positive step during interaction. Continuous source ranges therefore
use numeric entry with their recovered bounds; restoring continuous slider
interaction needs a separately scoped shared-contract/layout change.

Source version checks target the installed version 28. Settings availability
does not add missing renderer, desktop notification, server-context or other
host capabilities; the installed bridge remains the authority for those limits.
Original widget appearance, item thumbnails, font metrics and pixel parity are
not established by this adapter.

Focused checks are recorded in `RecoveredSettingsSchemaTest` and
`RecoveredModuleSettingsPagesTest`. They cover sparse defaults, source rounding,
escaped IDs, visibility, native child routing, scoped resets, collection
identity/lifecycle, binding capture, item/potion selection and owner-codec
reload. The integrated 0.2.5 source passed client compilation and the standalone
adapter checks: 54 assertions in `RecoveredModuleSettingsPagesTest`, 41 in
`RecoveredSettingsSchemaTest`, and 41 in `NativeSettingsAdapterTest`. These
standalone `main` checks are separate from the Gradle JUnit test count. Runtime
settings evidence also checks the production pages; exact artifact identities
and coverage limits are recorded in the native GUI validation document.
