package dev.renderhud.deobfuscated.navigation;

import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.hit.BlockHitResult;
import org.lwjgl.glfw.GLFW;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

/** Root calls install once. Tick/HUD/disconnect dispatch remains the root ModuleBridge contract. */
public final class NavigationModules {
    /** Selects portable modern capability branches; not a recovered original version ordinal. */
    public static final int MODERN_CAPABILITIES = 33;
    private static boolean installed;
    static MinimapBridge map;
    static WaypointBridge waypoints;
    static MarkerBridge markers;
    static WailaBridge waila;
    static TrackerBridge tracker;
    static TntBridge tnt;
    static CuiBridge cui;
    private static KeyBinding open, add, toggle, ping, clear;
    private static boolean pingHeld, middleHeld;
    private static String lastWheelTrace;

    private NavigationModules() {}

    public static synchronized void install() {
        if (installed) return;
        var registry = PortableModuleRegistry.instance();
        waypoints = new WaypointBridge();
        markers = new MarkerBridge();
        map = new MinimapBridge();
        waila = new WailaBridge();
        tracker = new TrackerBridge();
        tnt = new TntBridge();
        cui = new CuiBridge();
        registry.register(map);
        registry.register(waypoints);
        registry.register(markers);
        registry.register(cui);
        registry.register(waila);
        registry.register(tracker);
        registry.register(tnt);
        open = key("menu", GLFW.GLFW_KEY_J);
        add = key("add_waypoint", GLFW.GLFW_KEY_N);
        toggle = key("toggle_waypoints", GLFW.GLFW_KEY_M);
        ping = key("marker", GLFW.GLFW_KEY_G);
        clear = key("clear_markers", GLFW.GLFW_KEY_UNKNOWN);
        waypointKeysChanged();
        NativeMapAssets.install();
        ClientChunkEvents.CHUNK_LOAD.register((world, chunk) -> map.chunkChanged(world, chunk.getPos().x, chunk.getPos().z));
        ClientChunkEvents.CHUNK_UNLOAD.register((world, chunk) -> map.chunkUnloaded(world, chunk.getPos().x, chunk.getPos().z));
        cui.installNetworking();
        WorldRenderEvents.LAST.register(context -> {
            var client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || client.options.hudHidden) return;
            try (var canvas = new NavigationWorldCanvas(client, context)) {
                waypoints.world(context, canvas);
                markers.project(context);
                cui.world(context, canvas);
                tnt.world(context, canvas);
            }
        });
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) -> dispatcher.register(
                literal("navigation").executes(ctx -> { open(MinecraftClient.getInstance().currentScreen); return 1; })
                        .then(literal("map").executes(ctx -> { openMap(null); return 1; }))
                        .then(literal("add").executes(ctx -> { openWaypoint(null); return 1; }))
                        .then(literal("marker").executes(ctx -> { markers.place(dev.lunarmodules.modules.markers.Markers.Flag.NORMAL); return 1; }))
                        .then(literal("pos1").executes(ctx -> { localSelection(0); return 1; }))
                        .then(literal("pos2").executes(ctx -> { localSelection(1); return 1; }))));
        installed = true;
        NavigationEvidence.install();
    }

    private static KeyBinding key(String id, int key) {
        return KeyBindingHelper.registerKeyBinding(new KeyBinding("Navigation: " + id.replace('_', ' '),
                InputUtil.Type.KEYSYM, key, "Navigation"));
    }

    // Called exactly once per root tick, by the always-dispatched waypoint bridge.
    static void input(MinecraftClient client) {
        if (!installed) return;
        if (Boolean.getBoolean("renderhud.evidence.wheelTrace")) {
            String state = "held=" + markerKeyDown() + " previous=" + pingHeld + " hold=" + markers.owner.heldSince()
                    + " screen=" + (client.currentScreen == null ? "null" : client.currentScreen.getClass().getSimpleName());
            if (!state.equals(lastWheelTrace)) { System.out.println("WHEEL_INPUT " + state); lastWheelTrace = state; }
        }
        if (client.player == null || client.currentScreen != null) {
            if (pingHeld) markers.cancelHold();
            // A held wheel key is consumed until its physical release, including
            // when Escape/click returns from a screen before that release.
            pingHeld = client.player != null && markerKeyDown();
            middleHeld = false;
            drain(open); drain(add); drain(toggle); drain(clear); drain(ping);
            return;
        }
        while (open.wasPressed()) open(null);
        while (add.wasPressed()) if (waypoints.enabled()) openWaypoint(null);
        while (toggle.wasPressed()) if (waypoints.enabled()) waypoints.owner.toggle();
        while (clear.wasPressed()) markers.owner.clearKeyPressed();
        boolean held = markerKeyDown();
        if (markers.enabled()) {
            if (held && !pingHeld) markers.owner.markerKeyPressed();
            if (!held && pingHeld) markers.release();
        }
        pingHeld = held;
        boolean middle = GLFW.glfwGetMouseButton(client.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_MIDDLE) == GLFW.GLFW_PRESS;
        if (!middle && middleHeld && markers.enabled()) markers.owner.middleMouseReleased(client.player.getUuid());
        middleHeld = middle;
        drain(ping);
    }

    private static void drain(KeyBinding key) { while (key.wasPressed()) { /* consume queued edge */ } }

    /** The wheel must continue observing release while Minecraft has a screen open. */
    public static boolean markerKeyDown() {
        if (ping == null || ping.isUnbound()) return false;
        var key = InputUtil.fromTranslationKey(ping.getBoundKeyTranslationKey());
        var handle = MinecraftClient.getInstance().getWindow().getHandle();
        return key.getCategory() == InputUtil.Type.MOUSE ? GLFW.glfwGetMouseButton(handle, key.getCode()) == GLFW.GLFW_PRESS
                : key.getCategory() == InputUtil.Type.KEYSYM && InputUtil.isKeyPressed(handle, key.getCode());
    }

    static void waypointKeysChanged() {
        if (waypoints == null || add == null || toggle == null) return;
        add.setBoundKey(waypointKey(waypoints.owner.settings.addWaypoint));
        toggle.setBoundKey(waypointKey(waypoints.owner.settings.toggleWaypoints));
        KeyBinding.updateKeysByCode();
    }

    private static InputUtil.Key waypointKey(String name) {
        if (name != null && name.startsWith("MOUSE_")) {
            try { return InputUtil.Type.MOUSE.createFromCode(Integer.parseInt(name.substring(6))); }
            catch (NumberFormatException ignored) { return InputUtil.UNKNOWN_KEY; }
        }
        if (name != null && name.startsWith("KEY_")) {
            String symbolic = name.substring(4);
            if (symbolic.length() == 1 && Character.isLetterOrDigit(symbolic.charAt(0)))
                return InputUtil.Type.KEYSYM.createFromCode(Character.toUpperCase(symbolic.charAt(0)));
            int code = switch (symbolic) {
                case "NONE" -> GLFW.GLFW_KEY_UNKNOWN;
                case "RETURN", "NUMPADENTER" -> GLFW.GLFW_KEY_ENTER;
                case "ESCAPE" -> GLFW.GLFW_KEY_ESCAPE;
                case "SPACE" -> GLFW.GLFW_KEY_SPACE;
                case "TAB" -> GLFW.GLFW_KEY_TAB;
                case "BACK", "BACKSPACE" -> GLFW.GLFW_KEY_BACKSPACE;
                case "DELETE" -> GLFW.GLFW_KEY_DELETE;
                case "UP" -> GLFW.GLFW_KEY_UP;
                case "DOWN" -> GLFW.GLFW_KEY_DOWN;
                case "LEFT" -> GLFW.GLFW_KEY_LEFT;
                case "RIGHT" -> GLFW.GLFW_KEY_RIGHT;
                case "LSHIFT" -> GLFW.GLFW_KEY_LEFT_SHIFT;
                case "RSHIFT" -> GLFW.GLFW_KEY_RIGHT_SHIFT;
                case "LCONTROL" -> GLFW.GLFW_KEY_LEFT_CONTROL;
                case "RCONTROL" -> GLFW.GLFW_KEY_RIGHT_CONTROL;
                case "LMENU" -> GLFW.GLFW_KEY_LEFT_ALT;
                case "RMENU" -> GLFW.GLFW_KEY_RIGHT_ALT;
                case "GRAVE" -> GLFW.GLFW_KEY_GRAVE_ACCENT;
                default -> -1;
            };
            if (code >= 0 || symbolic.equals("NONE")) return InputUtil.Type.KEYSYM.createFromCode(code);
            try { return InputUtil.Type.KEYSYM.createFromCode(Integer.parseInt(symbolic)); }
            catch (NumberFormatException ignored) { return InputUtil.UNKNOWN_KEY; }
        }
        if (name == null || name.isBlank()) return InputUtil.UNKNOWN_KEY;
        String token = name.toLowerCase(java.util.Locale.ROOT);
        if (token.length() == 1 && Character.isLetter(token.charAt(0))) return InputUtil.Type.KEYSYM.createFromCode(Character.toUpperCase(token.charAt(0)));
        if (token.length() == 1 && Character.isDigit(token.charAt(0))) return InputUtil.Type.KEYSYM.createFromCode(token.charAt(0));
        return InputUtil.fromTranslationKey(token.startsWith("key.") ? token : "key.keyboard." + token);
    }

    public static void open(Screen parent) { MinecraftClient.getInstance().setScreen(new NavigationScreen(parent)); }
    public static void openMap(Screen parent) { MinecraftClient.getInstance().setScreen(new NavigationMapScreen(parent)); }
    public static void openWaypoint(Screen parent) {
        var client = MinecraftClient.getInstance();
        if (client.player != null) client.setScreen(new NavigationWaypointScreen(parent, null,
                client.player.getX(), client.player.getY(), client.player.getZ()));
    }
    /** Shared live storage boundary for the original Navigator web providers. */
    public static WaypointCatalogModel.Host waypointHost() {
        if (waypoints == null) install();
        return waypoints;
    }

    private static void localSelection(int index) {
        var client = MinecraftClient.getInstance();
        if (client.crosshairTarget instanceof BlockHitResult hit && hit.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK) {
            if (!cui.enabled()) { cui.enabled(true); PortableModuleRegistry.instance().save(cui); }
            cui.localPoint(index, hit.getBlockPos());
        }
    }

    /** Called by the focused successful client block-write hook. */
    public static void blockChanged(net.minecraft.client.world.ClientWorld world, net.minecraft.util.math.BlockPos position) {
        if (installed) map.chunkChanged(world, position.getX() >> 4, position.getZ() >> 4);
    }

    /** Optional external host observation only; no Apollo or marker transport is inferred. */
    public static dev.lunarmodules.modules.waypoints.Waypoints waypoints() { return waypoints.owner; }
    public static dev.lunarmodules.modules.markers.Markers markers() { return markers.owner; }
    public static dev.lunarmodules.modules.worldeditcui.WorldeditCui worldEditCui() { return cui.owner; }
}
