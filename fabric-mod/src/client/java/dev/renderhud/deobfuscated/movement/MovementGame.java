package dev.renderhud.deobfuscated.movement;

import dev.lunarmodules.modules.freelook.CameraInput.Key;
import dev.lunarmodules.modules.togglesneak.ToggleSneak;
import dev.renderhud.deobfuscated.movement.mixin.KeyBindingAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.world.GameMode;
import org.lwjgl.glfw.GLFW;

/** Live vanilla bindings and abilities, with explicit external service observations. */
final class MovementGame implements ToggleSneak.Game {
    private final MinecraftClient client;
    MovementGame(MinecraftClient client) { this.client = client; }

    static ToggleSneak.Key logical(InputUtil.Key key) {
        Key portable = MovementKeys.portable(key);
        // Vanilla sprint/sneak can use keys outside the camera modules' finite enum.
        return new ToggleSneak.Key(portable == null ? "native:" + key.getTranslationKey() : portable.name());
    }
    private static InputUtil.Key nativeKey(ToggleSneak.Key key) {
        return key.name().startsWith("native:") ? InputUtil.fromTranslationKey(key.name().substring(7))
                : MovementKeys.nativeKey(Key.valueOf(key.name()));
    }
    private static ToggleSneak.Binding binding(KeyBinding binding) {
        return new ToggleSneak.Binding() {
            public ToggleSneak.Key key() { return logical(((KeyBindingAccessor) binding).movement$boundKey()); }
            public boolean down() { return binding.isPressed(); }
            public void setDown(boolean down) { ((KeyBindingAccessor) binding).movement$pressed(down); }
        };
    }

    public boolean worldPresent() { return client.world != null && client.player != null; }
    public boolean replayModActive() { return MovementModules.observations().replaying(); }
    public ToggleSneak.Screen screen() { return MovementModules.observations().screen(client.currentScreen); }
    public boolean hypixel() { return MovementModules.observations().hypixel(); }
    public boolean spectatorController() {
        return client.interactionManager != null && client.interactionManager.getCurrentGameMode() == GameMode.SPECTATOR;
    }
    public ToggleSneak.Binding sprint() { return binding(client.options.sprintKey); }
    public ToggleSneak.Binding sneak() { return binding(client.options.sneakKey); }
    public boolean physicalDown(ToggleSneak.Key key) {
        if (!client.isWindowFocused() || key.equals(ToggleSneak.Key.NONE)) return false;
        InputUtil.Key nativeKey = nativeKey(key);
        if (nativeKey.getCategory() == InputUtil.Type.MOUSE) {
            return nativeKey.getCode() <= GLFW.GLFW_MOUSE_BUTTON_LAST
                    && GLFW.glfwGetMouseButton(client.getWindow().getHandle(), nativeKey.getCode()) == GLFW.GLFW_PRESS;
        }
        if (nativeKey.getCategory() == InputUtil.Type.SCANCODE) {
            // GLFW has no physical-scancode query. The real callback cache retains that domain.
            return MovementModules.scancodeDown(nativeKey.getCode());
        }
        return InputUtil.isKeyPressed(client.getWindow().getHandle(), nativeKey.getCode());
    }
    public ToggleSneak.Player player() { return client.player == null ? null : new Player(client.player); }

    private record Player(ClientPlayerEntity nativePlayer) implements ToggleSneak.Player {
        public boolean flying() { return nativePlayer.getAbilities().flying; }
        public boolean creativeMode() { return nativePlayer.getAbilities().creativeMode; }
        public float flySpeed() { return nativePlayer.getAbilities().getFlySpeed(); }
        public void setFlySpeed(float speed) { nativePlayer.getAbilities().setFlySpeed(speed); }
        public boolean movementSneaking() { return nativePlayer.input.playerInput.sneak(); }
        public boolean movementJumping() { return nativePlayer.input.playerInput.jump(); }
        public double motionY() { return nativePlayer.getVelocity().y; }
        public void setMotionY(double y) { nativePlayer.setVelocity(nativePlayer.getVelocity().x, y, nativePlayer.getVelocity().z); }
        public boolean riding() { return nativePlayer.hasVehicle(); }
        public boolean sneaking() { return nativePlayer.isSneaking(); }
        public boolean sprinting() { return nativePlayer.isSprinting(); }
    }
}
