package dev.renderhud.inventorypack.settings;

import dev.renderhud.client.RenderHudClient;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.inventorypack.pack.FabricPackOrganizerScreen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** Browser-free parent entry for the Inventory owner, its children, and Pack Organizer. */
public final class InventoryPackSettingsScreen extends Screen {
    private final Screen parent;
    public InventoryPackSettingsScreen(Screen parent) { super(Text.literal("Inventory / Pack settings")); this.parent = parent; }

    @Override protected void init() {
        int w = Math.max(150, Math.min(360, width - 32));
        int x = (width - w) / 2;
        int y = Math.max(36, (height - 204) / 2);
        addDrawableChild(ButtonWidget.builder(Text.literal("Inventory Mod — all settings"), button ->
                client.setScreen(new NativeInventorySettingsScreen(this))).dimensions(x, y, w, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Pack Organizer"), button ->
                client.setScreen(new FabricPackOrganizerScreen(this))).dimensions(x, y + 24, w, 20).build());
        String[] ids = {"SLOT_LOCKING", "SLOT_BINDING", "INVENTORY_HUD", "INVENTORY_SEARCH"};
        String[] labels = {"Slot Locking", "Slot Binding", "Inventory HUD", "Inventory Search"};
        for (int n = 0; n < ids.length; n++) {
            String id = ids[n];
            int column = n % 2, row = n / 2;
            addDrawableChild(ButtonWidget.builder(Text.literal(labels[n]), button ->
                    client.setScreen(new NativeInventorySettingsScreen(this, id)))
                    .dimensions(x + column * (w + 4) / 2, y + 54 + row * 24, (w - 4) / 2, 20).build());
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("All module settings / source status"), button ->
                RenderHudClient.instance().openSettingsCatalog(this)).dimensions(x, y + 112, w, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), button -> close())
                .dimensions(x, Math.min(height - 28, y + 160), w, 20).build());
    }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
        draw.fill(0, 0, width, height, 0xEF10151C);
        draw.drawCenteredTextWithShadow(textRenderer, title, width / 2, 14, 0xFFFFFFFF);
        super.render(draw, mouseX, mouseY, delta);
    }
    @Override public void close() {
        InventoryPackRuntime.instance().requestSave();
        if (client != null) client.setScreen(parent);
    }
    @Override public boolean shouldPause() { return false; }
}
