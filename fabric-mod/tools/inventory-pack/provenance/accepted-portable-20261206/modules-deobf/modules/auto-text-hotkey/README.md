# Auto Text Hotkey — portable Java 17

Package: `dev.lunarmodules.modules.autotexthotkey`. `AutoTextHotkey` implements
entry/key dispatch, server restrictions, cadence, persistence and lifecycle;
`HotkeyEditor` implements the recovered binding widget policy and geometry.
Neither source depends on another portable module or a game library.

Original owner: `com/moonsworth/lunar/client/p_62/p_09/p_39/AutoTextHotkey`.
Its source SHA-256 is
`358d9d262039bee894206bda3908f3c909b8ba156bc06580fbd84e1cded9b749`;
original ledger status remains **VERIFIED**, under its recorded allowances.
[Inventory](evidence/inventory.csv), [mapping](evidence/mapping.tiny),
[ledger](evidence/ledger.tsv), [provenance](evidence/provenance.json) and
[closure provenance](evidence/closure-provenance.json) retain exact original
names, source/class hashes and static evidence. Evidence classes are never built
or executed. Portable verification is separate from original source status.

## Recovered behavior

| Source methods | Portable policy |
| --- | --- |
| Owner constructor, `m_15199`, `load`, `m_16521`, `m_16529` | Default disabled, notify=true, three `/Command`/KEY_NONE rows; add cap 50; current/legacy row discovery; exact minimum reset, binding registration/unregistration and identity-recreating renumbering |
| `m_16523`–`m_16526` | Supplied server chat/prefix restrictions, item/blocking/player gates, 100ms post-blocking gate, initial send + two repeats within rolling 1000ms, original timestamps before server blocking and default-locale lowercase |
| `C_02690/C_02754/KeyBind` | Repeated DOWN keyboard/mouse dispatch, required-modifier subset dispatch versus exact-mask comparison, release bookkeeping and typed command/chat sender |
| Owner `m_16527`–`m_16531` | Editing selection, minimum-row reset versus deletion, source scroll restore indices, UI refresh sequencing |
| `C_02117` constructor/update/`m_09234`/`m_09235`/`m_09983` | Modifier priority, mouse bindings, escape/right-click clearing, capture versus native button active state, exact text/bind/remove/lock rectangles and colors |
| `C_02712/C_02721`, `C_02783/C_02784` | Default-omitting nested option/bind maps, enabled migration, v0 resource-derived row aliases and v23 row migration |

Legacy v23 row conversion stops before index 50, as its explicit loop does.
`C_02117.update()` clears capture after a modifier is released but leaves the
button active; the portable editor preserves that distinction. Binding-click
editing selection passes entry text rather than its ID, as in the source.
Renumbering deliberately resets transient per-entry key state by replacing
identities. Rate bookkeeping retains old identities, matching the original map
lifetime. Reset does not reset `notifyOnBlockedInput`; close unregisters bindings.

Inject the clock, `BindingRegistry`, `Ui`, game/key/server snapshots and `Sender`.
No default sender sends any messages. Call `tick` at the source event cadence;
there is no autonomous timer. `mouseEvent` maps zero-based buttons to KEY_MOUSE1…
and dispatches through the same policy. `Binding` requires original key enum names;
the host owns conversion from native keys. The portable editor emits required
native widget/font primitives through its `Canvas`.

## Native and resource boundaries

Native key states/labels, text-field editing internals, button/icon widget raster
and font rendering, screen scroll/refresh, server policy, command/chat delivery
and blocked-popup presentation require adapters. The module retains known
geometry, decisions, ordering and lifecycle rather than forwarding the whole
algorithm to those adapters. It cannot establish native widget pixel parity.
Exact feature/remove/padlock icon paths and hashes plus conversion resources are
listed in [RESOURCE-REQUEST.json](RESOURCE-REQUEST.json); coordinator owns shared
extraction. There are no runtime downloads or external portable dependencies.

## Verification

`AutoTextHotkeyTest` uses a typed fake clock and captured sender/registry/UI/canvas.
It covers defaults, gates, timing boundaries, restrictions, locale, repeated
dispatch, mouse events, persistence/migrations, identity lifecycle and widget
capture/geometry. Tests never send messages, load original classes or touch real
profiles. Run the selected-three builder command in [Chat README](../chat/README.md)
or use the standalone [group verifier](../chat/verification/verify.ps1).
[receipt.json](verification/receipt.json) retains isolated and extracted-source
results outside `build/`. Test commands are run from each module directory, with
only its own portable sources/tests on the classpath. No runtime/pixel-parity
claim follows from the results.
