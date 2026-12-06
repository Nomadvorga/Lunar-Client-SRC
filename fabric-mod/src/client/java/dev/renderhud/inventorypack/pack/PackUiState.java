package dev.renderhud.inventorypack.pack;

import dev.lunarmodules.modules.packorganizer.PackClipStack;
import dev.lunarmodules.modules.packorganizer.PackScroll;
import dev.lunarmodules.modules.packorganizer.SettingUiContext;

/** Shared portable UI state; resizing/reopening a page must not replace these objects. */
final class PackUiState {
    static final PackClipStack CLIPS = new PackClipStack();
    static final PackScroll.Offset SCROLL_OFFSET = new PackScroll.Offset();
    private static SettingUiContext.Feedback feedback;

    private PackUiState() {}

    static SettingUiContext.Feedback feedback(SettingUiContext.Primitives primitives) {
        if (feedback == null) feedback = new SettingUiContext.Feedback(primitives);
        return feedback;
    }
}
