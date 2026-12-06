# Auto Text Actions — portable Java 17

Package: `dev.lunarmodules.modules.autotextactions`. The implementation includes
trigger matching, ordered local effects, title queue/render commands, action UI
lifecycle, persistence and migration. It sends no chat messages. Main/test sources
need only JDK 17 and have no cross-module dependencies.

Original owner: `com/moonsworth/lunar/client/p_62/p_09/p_43/AutoTextActions`;
action helper: `C_03196`. Source SHA-256:
`b8cb869473d9f3f1dce08f54c311cbdbac17cc18656d652fe7cd1fb12a75fe81`.
The original ledger remains **VERIFIED**, with its recorded allowances.
[Inventory](evidence/inventory.csv), [mapping](evidence/mapping.tiny),
[ledger](evidence/ledger.tsv), [source/class provenance](evidence/provenance.json)
and [closure evidence](evidence/closure-provenance.json) preserve exact identities.
Portable test status does not change original source verification status.

## Implemented source paths

| Source | Behavior |
| --- | --- |
| `C_03196` fields, `matches`, `validate`, `getDisplayName` | Active=true and other action flags=false; empty strings; blank rejection; literal/contains/case policy with Locale.ROOT; regex `find`, invalid pattern caching; source display truncation/labels |
| `AutoTextActions.m_16571`, priority 101 listener | Original-message matching in action order; hide → sound → desktop → ingame → title; later actions still run after a matching action cancels; notification-hidden gate applies only to notifications |
| `m_16572`, constructor tick handler | Ordered-deduplicated title set, first render initializes 60 ticks without drawing, exact fade alpha/threshold, scale 4, centered viewport, font-width-based X, Y=-10 and blend 770/771/1/0 |
| `m_14855`, `m_16573`, `C_03196.m_16582` | Add/clone/remove option rebuild and screen refresh; cloned action closes source row/expands new row; persisted copy excludes transient regex/UI state |
| `load`, `m_09395`, migration `C_02769`, `m_15199` | Default-omitting action maps, action array including empty default rows, enabled state, <=12 action-enum migration, source reset/load queue/timer behavior |

Load rebuilds the option list and preserves title queue/countdown. Reset clears
actions and title queue, while retaining enabled state and leaving countdown to
be normalized by an empty render. Player loss clears queued titles; disabled
ticks/renders leave state untouched. Original version predicates choose the
legacy versus modern orb sound ID and remain explicit typed inputs.

Formatting conversion uses **U+00A7**, not U+0015. A static original-class constant
pool read confirms replacement string #28 has units `[167,36,49]` (`section-sign`,
`$`, `1`); see [formatting-bytecode.json](evidence/formatting-bytecode.json).

## Adapters and limitations

Supply `Effects` for audio, desktop/ingame notification and options/screen updates;
`Translation` for original translation keys; `Canvas` for native title clearing,
blend/matrix/font operations. The portable owner calculates queue state, alpha,
coordinates and draw order. No real audio/notification/native renderer is
included or invoked. Native glyph metrics, GPU output and operating-system
notification presentation remain adapter obligations. No unavailable external
engine is represented as a recovered implementation.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) records exact feature icons and
conversion asset hashes. Version-native orb sounds and fonts are host assets;
there are no copied substitutes, downloads or shared-file changes.

## Offline tests

`AutoTextActionsTest` covers matching/case/regex failures, formatting, disabled and
cancelled events, action/effect ordering, duplicate titles, hidden notifications,
clone/remove/reset/load/migration, player-loss and source-derived fade/timer/render
boundaries. Effects and draw commands are captured, including matrix/blend restore
order and missing canvas failure. Run the selected-three builder command in
[Chat README](../chat/README.md) or the independent
[group verifier](../chat/verification/verify.ps1).
[receipt.json](verification/receipt.json) retains isolated/extracted-source results
outside `build/`. No original code executes; runtime and pixel parity are untested.
