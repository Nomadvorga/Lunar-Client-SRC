package dev.renderhud.inventorypack.inventory;

import dev.lunarmodules.modules.inventorymod.SearchEvents;
import dev.lunarmodules.modules.inventorymod.SearchRuntime;
import dev.renderhud.inventorypack.render.NativeItemStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;

import java.util.List;

/** Actual native text and tooltip reads used by the portable tooltip helper. */
public final class InventoryNativeComponents implements SearchRuntime.Components {
    private final MinecraftClient client;
    public InventoryNativeComponents(MinecraftClient client) { this.client = client; }
    @Override public List<?> tooltip(Object item) {
        return Screen.getTooltipFromItem(client, NativeItemStack.unwrap(item));
    }
    @Override public String legacy(Object component) {
        return component instanceof Text text ? text.getString() : String.valueOf(component);
    }
    @Override public float width(Object component) {
        return component instanceof StringVisitable text ? client.textRenderer.getWidth(text)
                : client.textRenderer.getWidth(String.valueOf(component));
    }
    @Override public SearchEvents.TooltipPart tooltipPart(Object component) {
        return new SearchEvents.TextPart() {
            @Override public Object component() { return component; }
            @Override public float width() { return InventoryNativeComponents.this.width(component); }
        };
    }
}
