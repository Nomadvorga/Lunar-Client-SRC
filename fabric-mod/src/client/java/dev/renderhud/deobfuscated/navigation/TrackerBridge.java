package dev.renderhud.deobfuscated.navigation;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dev.lunarmodules.modules.itemtracker.ItemTracker;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class TrackerBridge extends NavigationBridge {
    final ItemTracker owner = new ItemTracker();
    private final Gson gson = new Gson();
    private Object player;
    TrackerBridge() { super("item-tracker", ItemTracker.ID); }
    public Object settings() { return Map.of("options", owner.settings(), "hud", owner.hud()); }
    public List<Action> actions() { return List.of(new Action("Tracker duration and filters", () -> {
        var client = MinecraftClient.getInstance(); client.setScreen(new NavigationTrackerScreen(client.currentScreen));
    }), new Action("Open navigation", () -> NavigationModules.open(MinecraftClient.getInstance().currentScreen))); }
    public boolean enabled() { return owner.settings().enabled; }
    public void enabled(boolean value) { owner.settings().enabled = value; owner.reset(); }
    public void disconnected() { owner.reset(); player = null; }
    public void changed() { owner.hud().scale = Math.clamp(owner.hud().scale, .25f, 4); owner.reset(); }
    public String limitations() { return "Live main/offhand/armor deltas. Skyblock detection is unavailable; skyblockOnly suppresses output when selected. Private blacklist/slot preferences are persisted by the portable State transport."; }
    public JsonObject save() { return gson.toJsonTree(owner.save()).getAsJsonObject(); }
    public void load(JsonObject values) { owner.load(gson.fromJson(values, ItemTracker.State.class)); changed(); }
    public void tick(MinecraftClient client) {
        if (player != client.player) { owner.reset(); player = client.player; }
        if (!enabled() || client.player == null) return;
        var inventory = client.player.getInventory();
        // Native inventory observation replaces an injected dirty event. The portable owner
        // still decides when to snapshot, compare, defer for screens, and expire popups.
        owner.inventoryChanged();
        owner.tick(new ItemTracker.Tick(true, client.currentScreen != null, false, false,
                new ItemTracker.Inventory(stacks(inventory.main), stacks(inventory.offHand), stacks(inventory.armor))));
    }
    static List<ItemTracker.Stack> stacks(List<ItemStack> nativeStacks) {
        List<ItemTracker.Stack> result = new ArrayList<>(nativeStacks.size());
        for (ItemStack stack : nativeStacks) result.add(stack == null || stack.isEmpty() ? null
                : new ItemTracker.Stack(stack.getName().getString(), stack.getName().getString(), stack.getCount()));
        return result;
    }
    public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        if (client.player == null || !enabled()) return;
        try (var canvas = new PortableDrawContext(context) {
            @Override public float drawText(String text, float x, float y, int argb, boolean shadow) {
                float end = super.drawText(text, x, y, argb, shadow); NavigationEvidence.text(id(), text); return end;
            }
        }) {
            owner.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight(), false);
        }
    }
    @Override public PortableHudEditor hudEditor() {
        var hud = owner.hud();
        var binding = PortableHudEditor.binding(
                () -> new PortableHudEditor.State(hud.anchor, hud.x, hud.y, hud.scale, enabled()),
                (anchor, x, y) -> { hud.anchor = anchor; hud.x = x; hud.y = y; },
                value -> hud.scale = value, this::enabled);
        return (client, context, counter) -> {
            if (client.player == null || !enabled()) return List.of();
            try (var canvas = new PortableDrawContext(context)) {
                var placement = owner.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight(), true);
                return PortableHudEditor.painted("hud", placement, binding);
            }
        };
    }
}
