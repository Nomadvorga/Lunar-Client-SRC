package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonParser;
import dev.lunarmodules.modules.autotexthotkey.AutoTextHotkey;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HotkeySettingsCodecTest {
    @Test void laterRowsKeepTheirPositionAcrossSparseReloadAndContrastingLoads() {
        var owner = owner();
        for (int i = 3; i < 7; i++) owner.add();
        var entry = owner.entries().get(6);
        entry.text = "hello seven";
        entry.binding = new AutoTextHotkey.Binding("KEY_F8", true, false, true);
        var saved = HotkeySettingsCodec.save(owner);
        HotkeySettingsCodec.load(owner, JsonParser.parseString("{}").getAsJsonObject());
        assertEquals(3, owner.entries().size());
        HotkeySettingsCodec.load(owner, saved);
        assertEquals(7, owner.entries().size());
        assertEquals("/Command", owner.entries().getFirst().text);
        assertEquals("hello seven", owner.entries().get(6).text);
        assertEquals(entry.binding, owner.entries().get(6).binding);
        assertEquals(saved, HotkeySettingsCodec.save(owner));

        var legacySparse = JsonParser.parseString("{\"options\":{\"7hotkey\":{\"value\":\"old row seven\"}}}").getAsJsonObject();
        HotkeySettingsCodec.load(owner, legacySparse);
        assertEquals(7, owner.entries().size());
        assertEquals("old row seven", owner.entries().get(6).text);
        assertEquals(AutoTextHotkey.Binding.none(), owner.entries().get(6).binding);
    }

    private static AutoTextHotkey owner() {
        return new AutoTextHotkey(() -> 0, new AutoTextHotkey.BindingRegistry() {
            public void register(AutoTextHotkey.Entry entry) { }
            public void unregister(AutoTextHotkey.Entry entry) { }
        }, new AutoTextHotkey.Ui() {
            public void refresh(List<AutoTextHotkey.Entry> entries, boolean preserve, String removed) { }
            public void resetMinimumRow(String id) { }
            public void blockedPopup(String key) { }
            public void optionError(String id, Exception error) { fail(error); }
        });
    }
}
