package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.scrollabletooltips.ScrollableTooltips;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.communication.mixin.HandledScreenAccess;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import org.joml.Vector2i;
import java.util.List;
import java.util.Properties;

final class TooltipBridge implements ModuleBridge {
    final ScrollableTooltips model = new ScrollableTooltips(net.minecraft.util.Util::getMeasuringTimeMs);
    private float effectiveScale = 1;
    public String id() { return "scrollable-tooltips"; }
    public String sourceId() { return ScrollableTooltips.ID; }
    public Object settings() { return model.settings(); }
    public boolean enabled() { return model.settings().enabled; }
    public void enabled(boolean value) { model.settings().enabled = value; model.resetController(); }
    public void changed() { model.settings().setTooltipScale(model.settings().tooltipScale); }
    public JsonObject save() { return CommunicationModules.json(model.save()); }
    public void load(JsonObject data) { Properties p = new Properties(); data.entrySet().forEach(e -> p.setProperty(e.getKey(), e.getValue().getAsString())); model.load(p); }
    public String limitations() { return "Native item/slot identity, line removal, wheel animation, position and scale. Bundle tooltips bypass transforms; original excluded screen classes have no identified 1.21.4 equivalent."; }
    private ScrollableTooltips.Screen screenState() {
        var screen = CommunicationModules.CLIENT.currentScreen;
        if (!(screen instanceof HandledScreen<?>)) return new ScrollableTooltips.Screen(false, false, false, -1, null);
        var slot = ((HandledScreenAccess)screen).communication$slot();
        var stack = slot == null ? ItemStack.EMPTY : slot.getStack();
        var hover = stack.isEmpty() ? null : new ScrollableTooltips.Hover(stack, stack.getItem(), stack.isOf(Items.BUNDLE));
        return new ScrollableTooltips.Screen(true, false, false, slot == null ? -1 : slot.id, hover);
    }
    private ScrollableTooltips.View view() {
        var w = CommunicationModules.CLIENT.getWindow();
        return new ScrollableTooltips.View(w.getScaledWidth(), w.getScaledHeight(), w.getHeight(), 21);
    }
    void wheel(double delta) { model.wheel(delta, false, new ScrollableTooltips.Keys(CommunicationModules.keyDown(model.settings().horizontalScrollingKey), CommunicationModules.keyDown(model.settings().scaleScrollingKey)), screenState(), view()); }
    List<Text> lines(List<Text> lines) {
        var state = screenState(); var result = new java.util.ArrayList<>(lines);
        model.beforeLines(state.hoveredItem(), state, result); return result;
    }
    TooltipPositioner positioner(TooltipPositioner nativePositioner) {
        return (width, height, x, y, tooltipWidth, tooltipHeight) -> {
            var position = nativePositioner.getPosition(width, height, x, y, tooltipWidth, tooltipHeight);
            var layout = model.layout(position.x(), position.y(), tooltipWidth, tooltipHeight, view());
            model.apply((geometry, scale) -> effectiveScale = scale * (geometry.modified() ? geometry.scale() : 1), layout);
            return new Vector2i(layout.x(), layout.y());
        };
    }
    float scale() { return effectiveScale; }
    public void disconnected() { model.resetController(); }
    public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Tooltip controls", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
    Screen screen(Screen parent) {
        return new CommunicationScreen(parent, "Scrollable Tooltips") {
            protected void init() {
                begin();
                button("Settings", () -> client.setScreen(new SettingsPage(this, TooltipBridge.this, settings(), () -> model.settings().setTooltipScale(model.settings().tooltipScale))));
                button("Free scroll: " + model.settings().tooltipFreeScroll(), () -> { model.settings().setTooltipFreeScroll(!model.settings().tooltipFreeScroll()); CommunicationModules.persist(TooltipBridge.this); clearAndInit(); });
                button("Shift lines: " + model.settings().lineShiftMode(), () -> { model.settings().setLineShiftMode(!model.settings().lineShiftMode()); CommunicationModules.persist(TooltipBridge.this); clearAndInit(); });
                done();
            }
        };
    }
}
