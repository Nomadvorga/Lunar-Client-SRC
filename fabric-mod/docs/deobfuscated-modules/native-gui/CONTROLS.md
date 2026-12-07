# Native option factories and controls

The browser constructs native widgets from `Option.createRow(GuiComponent)`; its original identity is `M/HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(L<C>/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)L<U>/HRHHIHCRCCIORIOOIIHROOIIRHIOHH;`. Here `<C>` and `<U>` mean the exact expanded prefixes below, not literal JVM text. The machine-readable original descriptor is in [MEMBER-INVENTORY.tsv](MEMBER-INVENTORY.tsv).

```text
P = com/moonsworth/lunar/client/
C = P + COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/
U = C + OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/
M = P + IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/
L = U + CRRRHIIOROHIIOHRHHHRHOHIHCROHC/
```

Every row below has actual mapped source under `source/mapped/recovered/nativegui/{options,widgets}/`. Full original owners are in [CLASS-MAPPING.tsv](CLASS-MAPPING.tsv); constructor calls and input dispatch are in [DEPENDENCY-EDGES.tsv](DEPENDENCY-EDGES.tsv). `createRow` overrides share the base factory descriptor; the overload is identified by owner and descriptor, never by a global obfuscated token replacement.

| Control | Exact option owner suffix | Readable option → row | Required behavior |
| --- | --- | --- | --- |
| Boolean | `M/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | `BooleanOption` → `BooleanToggleRow` | Live toggle, default reset, hidden/dependent state, animated enabled strip; row can request half width. |
| Numeric slider | `M/CCIHRCIHIIRIRCCRORROORHRRRICCC` | `NumberOption` → `NumberSliderRow` | Drag through `NumberSliderTrack`, bounded value and displayed numeric editor; preserve number type/range and reset. |
| Color | `M/OOOIOHCCCRHHIIRHHIORRIOIRORICO` | `ColorOption` → `ColorPickerRow` | Expand, SV plane, hue, alpha, hex editing, presets, recent/favorite colors, permitted chroma controls and reset. |
| Cyclic list | `M/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI` | `CyclicListOption` → `CyclicListRow` | Previous/next with cyclic selection over the model's choices. |
| Bounded list | `M/IHRRIHORRHOCOIOROOCIHROHHCOIRH` | `BoundedListOption` → `BoundedListRow` | Previous/next with endpoint behavior from this separate model/row. |
| Enum cycle | `M/OHICCRROROHOORIOHHOIHIHHIRCOHC` | `EnumOption` → `EnumCycleRow` | Arrow selectors, localized values and reset. The original presentation is not evidence of an open popup. |
| Enum buttons | `M/RCORHCHCCORHIOICHIHCOOHHHOOHHH` | `EnumButtonsOption` → `EnumButtonsRow` | Individual buttons, current selection and per-choice hitboxes. |
| Supplied strings | `M/RRHICHRIRRRCORIIIOICHIOIROCCRO` | `SuppliedStringOption` → `SuppliedStringCycleRow` | Fetch choices through `Callable`; preserve the original factory's null parent argument. |
| Keybind | `M/COOCOOOHIOOOOCHRIRIRORHOHIOCHR` | `KeybindOption` → `KeybindRow` | Capture, clear/unbind, mouse buttons, uniqueness indication and reset. |
| Modified keybind | `M/ROHRORIOICHORHHHCRCIIRRHCCCOIR` | `ModifiedKeybindOption` → `ModifiedKeybindRow` | Ctrl/Alt/Shift plus key, modifier-only release handling, mouse binding, clear and reset. |
| Auto-hotkey | `M/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR` | `AutoHotkeyOption` → `AutoHotkeyRow` | Separate text and key editors; keep command/text and binding as distinct state. |
| Multiple numbers | `M/OICHIRCRICRRCCOCCIRIIOCOOHOHCR` | `MultiNumberOption` → `MultiNumberRow` | Independent numeric fields and capture/editing state; retain the model's component order. |
| Generic editable list | `L/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | `ModifiableListOption` → `ModifiableListRow` | Expand, select, add/remove/edit entries, scroll and keyboard dispatch. |
| Editable string set | `L/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `ModifiableStringSetOption` → `ModifiableStringSetRow` | Separate implementation with set semantics, entry editor, add/remove and internal scroll. |
| Structural group | `M/CRHICOOOCRHRIIHHOHHCRHICHIHROC` | `OptionGroup` → group/heading rows | Preserve hierarchy, heading/expanded layout, descendant visibility and recursive search. |

The last group uses the factory's subtype branches. `ExpandableOptionRow`, `OptionGroupRow` and `OptionGroupHeadingRow` are supplied as recovered source; they must be read together with the hierarchy models. A flat serialization type is insufficient to select their presentation.

`OptionRow.layoutRow(FFF)V` preserves each row's computed height; `usesHalfWidth()Z` controls packing. `renderDescriptionTooltip` draws localized descriptions outside the clipped content region and restores clipping afterward. `resetOptionAndRefresh()` resets the live model and reinitializes its screen. Rendering and click coordinates must use the same scroll offset.

`KeybindRow` clears to `KEY_NONE` on Escape while capturing and on right click outside capture. Its active capture makes `containsPointer` true beyond the small key rectangle, allowing mouse bindings to reach it. `ModifiedKeybindRow` separately handles left Shift/Ctrl/Alt, pending modifier release, and uniqueness color. A port should decide explicitly whether it preserves or changes these original capture conventions.

`ColorPickerRow` creates a 114×60 SV image, carries a six-entry recent deque and reads up to twelve favorites from the original color store. Adding a thirteenth favorite evicts the first. The constant palette has fourteen values, while the constructor's default swatch loop uses the first twelve. The expanded height, `isExtended`, dragging state and `isEditing` feed the parent layout/capture contract. Chroma is conditional on the option model; its enable, type and speed controls have separate child widgets.

The current `NativeModuleSettings.Kind` exposes toggle, slider, choice, color, action, text, number and keybind. Pages may compose these into richer forms. That does not establish faithful dedicated enum-button, modified-keybind, auto-hotkey, multi-number or editable-list native rows. Their source owners above provide the implementation contract for the integration owner. The color painter currently labels the expanded left block `Static`; waypoint pages can expose separate chroma settings, so this finding concerns the integrated picker UI rather than every color model in the port.
