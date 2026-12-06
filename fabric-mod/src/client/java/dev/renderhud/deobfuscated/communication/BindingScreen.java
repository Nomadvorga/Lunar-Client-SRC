package dev.renderhud.deobfuscated.communication;

import dev.renderhud.deobfuscated.ModuleBridge;
import net.minecraft.client.gui.screen.Screen;
import java.util.function.Consumer;

/** Captures native input for immutable portable bindings without reflecting into record fields. */
final class BindingScreen extends CommunicationScreen {
    record Binding(String value, boolean alt, boolean shift, boolean control) {}
    private final ModuleBridge owner;
    private final Consumer<Binding> setter;
    private boolean listening;
    BindingScreen(Screen parent, ModuleBridge owner, Consumer<Binding> setter) {
        super(parent, "Choose binding"); this.owner = owner; this.setter = setter;
    }
    protected void init() {
        begin();
        button("Listen for key or mouse button", () -> { listening = true; notice = "Press a key or mouse button; Escape clears"; });
        button("Clear binding", () -> assign("KEY_NONE", 0)); done();
    }
    private void assign(String value, int modifiers) {
        setter.accept(new Binding(value, (modifiers & 4) != 0, (modifiers & 1) != 0, (modifiers & 2) != 0));
        CommunicationModules.persist(owner); close();
    }
    public boolean keyPressed(int key, int scan, int modifiers) {
        if (!listening) return super.keyPressed(key, scan, modifiers);
        assign(key == 256 ? "KEY_NONE" : CommunicationModules.key(key), key == 256 ? 0 : CommunicationModules.bindingModifiers(modifiers)); return true;
    }
    public boolean mouseClicked(double x, double y, int button) {
        if (!listening) return super.mouseClicked(x,y,button);
        assign("KEY_MOUSE" + (button+1), CommunicationModules.modifiers()); return true;
    }
}
