package dev.renderhud.deobfuscated.communication;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.StringArgumentType;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Path;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

/** Install once from the coordinator; ticks and HUD rendering belong to PortableModuleRegistry's caller. */
public final class CommunicationModules {
    static final Logger LOG = LoggerFactory.getLogger("renderhud-communication");
    static final Gson GSON = new Gson();
    static final MinecraftClient CLIENT = MinecraftClient.getInstance();
    private static final Map<String, ModuleBridge> BRIDGES = new LinkedHashMap<>();
    static AudioSubtitlesBridge audio;
    static TextActionsBridge actions;
    static HotkeyBridge hotkeys;
    static ChatBridge chat;
    static ScreenshotBridge screenshots;
    static TooltipBridge tooltips;
    static SoundChangerBridge sounds;
    static KillSoundsBridge kills;
    static QuickplayBridge quickplay;
    static NickHiderBridge nick;
    static RadioBridge radio;
    private static Supplier<ServerContext> serverContext = CommunicationModules::nativeServer;
    private static Supplier<ProfilePolicy> profilePolicy = () -> new ProfilePolicy(false, false);
    private static boolean installed;

    public record ServerContext(boolean hypixel, String gameType,
                                boolean blockHotkeyChat, List<String> blockedHotkeyPrefixes) {
        public ServerContext { gameType = java.util.Objects.requireNonNullElse(gameType, ""); blockedHotkeyPrefixes = List.copyOf(blockedHotkeyPrefixes); }
    }
    public record ProfilePolicy(boolean apolloSelfPresent, boolean suppressProfileObservation) {}

    private CommunicationModules() {}

    public static synchronized void install() {
        if (installed) return;
        audio = new AudioSubtitlesBridge(); actions = new TextActionsBridge();
        hotkeys = new HotkeyBridge(); chat = new ChatBridge(); screenshots = new ScreenshotBridge();
        tooltips = new TooltipBridge(); sounds = new SoundChangerBridge(); kills = new KillSoundsBridge();
        quickplay = new QuickplayBridge(); nick = new NickHiderBridge(); radio = new RadioBridge();
        for (ModuleBridge bridge : List.of(audio, actions, hotkeys, chat, screenshots, tooltips,
                sounds, kills, quickplay, nick, radio)) {
            PortableModuleRegistry.instance().register(bridge);
            BRIDGES.put(bridge.id(), bridge);
        }
        kills.installEvents();
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, access) -> dispatcher.register(
                literal("renderhud-communication").executes(context -> {
                    CLIENT.send(() -> CLIENT.setScreen(screen(null, CLIENT.currentScreen))); return 1;
                }).then(argument("module", StringArgumentType.word()).executes(context -> {
                    String id = StringArgumentType.getString(context, "module");
                    CLIENT.send(() -> CLIENT.setScreen(screen(id, CLIENT.currentScreen))); return 1;
                }))));
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> { CommunicationEvidence.close(); kills.close(); chat.close(); screenshots.close(); hotkeys.model.close(); radio.close(); });
        installed = true;
        CommunicationEvidence.install();
        ImagePreviewRuntimeEvidence.install();
    }

    /** Native command/menu route, also usable by the coordinator's settings menu. */
    public static Screen screen(String id, Screen parent) {
        if (!installed) throw new IllegalStateException("CommunicationModules.install() has not run");
        if (id == null) return new CommunicationScreen(parent);
        return switch (id) {
            case "auto-text-hotkey" -> hotkeys.screen(parent);
            case "auto-text-actions" -> actions.screen(parent);
            case "screenshot" -> screenshots.screen(parent);
            case "quickplay" -> quickplay.screen(parent);
            case "chat" -> chat.screen(parent);
            case "scrollable-tooltips" -> tooltips.screen(parent);
            case "nick-hider" -> nick.screen(parent);
            case "sound-changer" -> sounds.screen(parent);
            case "kill-sounds" -> kills.screen(parent);
            case "radio" -> radio.screen(parent);
            default -> {
                ModuleBridge bridge = BRIDGES.get(id);
                yield bridge == null ? new CommunicationScreen(parent)
                        : new dev.renderhud.deobfuscated.settings.PortableModuleSettingsScreen(parent, bridge);
            }
        };
    }

    /** Apollo policy/game identity is supplied by its owner; never fabricate server restrictions. */
    public static void serverContext(Supplier<ServerContext> provider) {
        serverContext = java.util.Objects.requireNonNull(provider);
    }
    /** These are the recovered observation predicates, not inferred from a server hostname. */
    public static void profilePolicy(Supplier<ProfilePolicy> provider) {
        profilePolicy = java.util.Objects.requireNonNull(provider);
    }
    /** Optional original service boundary. Local station playback remains the explicit fallback. */
    public static void radioServices(Supplier<java.util.Optional<dev.lunarmodules.modules.radio.Radio.Connection>> provider,
                                     dev.lunarmodules.modules.radio.Radio.Images images) {
        if (!installed) throw new IllegalStateException("CommunicationModules.install() has not run");
        radio.services(provider, images);
    }
    static ProfilePolicy profiles() { return java.util.Objects.requireNonNull(profilePolicy.get()); }
    static ServerContext server() { return serverContext.get(); }
    private static ServerContext nativeServer() {
        var entry = CLIENT.getCurrentServerEntry();
        String address = entry == null ? "" : entry.address.toLowerCase(java.util.Locale.ROOT);
        String host = address.split(":", 2)[0];
        // Target-host fallback; an address is not proof of the original Apollo brand/game predicate.
        return new ServerContext(host.equals("hypixel.net") || host.endsWith(".hypixel.net"),
                "", false, List.of());
    }
    static boolean smoke() { return Boolean.getBoolean("renderhud.gameSmoke") || Boolean.getBoolean("renderhud.communicationSmoke"); }
    static boolean networkSuppressed() { return smoke() || dev.renderhud.deobfuscated.evidence.ModuleEvidence.enabled(); }
    static Path directory() { return FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable/communication"); }
    static void sendCommand(String command) {
        if (networkSuppressed() || CLIENT.getNetworkHandler() == null) return;
        CLIENT.getNetworkHandler().sendChatCommand(command.startsWith("/") ? command.substring(1) : command);
    }
    static void message(String text) {
        CLIENT.execute(() -> CommunicationHooks.localMessage(Text.literal("[Communication] " + text)));
    }
    static void persist(ModuleBridge bridge) { PortableModuleRegistry.instance().save(bridge); }
    @SuppressWarnings("unchecked") static Map<String, Object> map(JsonObject json) {
        return GSON.fromJson(json, Map.class);
    }
    static JsonObject json(Object data) { return GSON.toJsonTree(data).getAsJsonObject(); }
    static int modifiers() {
        return (down(GLFW.GLFW_KEY_LEFT_SHIFT) ? 1 : 0)
                | (controlDown() ? 2 : 0) | (down(GLFW.GLFW_KEY_LEFT_ALT) ? 4 : 0);
    }
    static int bindingModifiers(int nativeModifiers) {
        return nativeModifiers & (GLFW.GLFW_MOD_SHIFT | GLFW.GLFW_MOD_ALT)
                | ((nativeModifiers & (MinecraftClient.IS_SYSTEM_MAC ? GLFW.GLFW_MOD_SUPER : GLFW.GLFW_MOD_CONTROL)) != 0 ? 2 : 0);
    }
    static boolean down(int key) { return GLFW.glfwGetKey(CLIENT.getWindow().getHandle(), key) == GLFW.GLFW_PRESS; }
    static boolean controlDown() {
        return MinecraftClient.IS_SYSTEM_MAC ? down(GLFW.GLFW_KEY_LEFT_SUPER) || down(GLFW.GLFW_KEY_RIGHT_SUPER)
                : down(GLFW.GLFW_KEY_LEFT_CONTROL) || down(GLFW.GLFW_KEY_RIGHT_CONTROL);
    }
    static String key(int key) {
        return switch (key) {
            case GLFW.GLFW_KEY_LEFT_SHIFT -> "KEY_LSHIFT"; case GLFW.GLFW_KEY_RIGHT_SHIFT -> "KEY_RSHIFT";
            case GLFW.GLFW_KEY_LEFT_CONTROL -> "KEY_LCONTROL"; case GLFW.GLFW_KEY_RIGHT_CONTROL -> "KEY_RCONTROL";
            case GLFW.GLFW_KEY_LEFT_ALT -> "KEY_LMENU"; case GLFW.GLFW_KEY_RIGHT_ALT -> "KEY_RMENU";
            case GLFW.GLFW_KEY_LEFT_SUPER -> "KEY_LCOMMAND"; case GLFW.GLFW_KEY_RIGHT_SUPER -> "KEY_RCOMMAND";
            case GLFW.GLFW_KEY_ESCAPE -> "KEY_ESCAPE"; case GLFW.GLFW_KEY_ENTER -> "KEY_RETURN";
            case GLFW.GLFW_KEY_SPACE -> "KEY_SPACE"; case GLFW.GLFW_KEY_TAB -> "KEY_TAB";
            case GLFW.GLFW_KEY_BACKSPACE -> "KEY_BACK"; case GLFW.GLFW_KEY_DELETE -> "KEY_DELETE";
            case GLFW.GLFW_KEY_UP -> "KEY_UP"; case GLFW.GLFW_KEY_DOWN -> "KEY_DOWN";
             case GLFW.GLFW_KEY_LEFT -> "KEY_LEFT"; case GLFW.GLFW_KEY_RIGHT -> "KEY_RIGHT";
            case GLFW.GLFW_KEY_HOME -> "KEY_HOME"; case GLFW.GLFW_KEY_END -> "KEY_END";
            case GLFW.GLFW_KEY_PAGE_UP -> "KEY_PGUP"; case GLFW.GLFW_KEY_PAGE_DOWN -> "KEY_PGDOWN";
            case GLFW.GLFW_KEY_INSERT -> "KEY_INSERT"; case GLFW.GLFW_KEY_PAUSE -> "KEY_PAUSE";
            case GLFW.GLFW_KEY_MINUS -> "KEY_MINUS"; case GLFW.GLFW_KEY_EQUAL -> "KEY_EQUALS";
            case GLFW.GLFW_KEY_LEFT_BRACKET -> "KEY_LBRACKET"; case GLFW.GLFW_KEY_RIGHT_BRACKET -> "KEY_RBRACKET";
            case GLFW.GLFW_KEY_SEMICOLON -> "KEY_SEMICOLON"; case GLFW.GLFW_KEY_APOSTROPHE -> "KEY_APOSTROPHE";
            case GLFW.GLFW_KEY_GRAVE_ACCENT -> "KEY_GRAVE"; case GLFW.GLFW_KEY_BACKSLASH -> "KEY_BACKSLASH";
            case GLFW.GLFW_KEY_COMMA -> "KEY_COMMA"; case GLFW.GLFW_KEY_PERIOD -> "KEY_PERIOD";
            case GLFW.GLFW_KEY_SLASH -> "KEY_SLASH"; case GLFW.GLFW_KEY_CAPS_LOCK -> "KEY_CAPITAL";
            case GLFW.GLFW_KEY_NUM_LOCK -> "KEY_NUMLOCK"; case GLFW.GLFW_KEY_SCROLL_LOCK -> "KEY_SCROLL";
            case GLFW.GLFW_KEY_PRINT_SCREEN -> "KEY_PRINTSC"; case GLFW.GLFW_KEY_KP_MULTIPLY -> "KEY_MULTIPLY";
            case GLFW.GLFW_KEY_KP_SUBTRACT -> "KEY_SUBTRACT"; case GLFW.GLFW_KEY_KP_ADD -> "KEY_ADD";
            case GLFW.GLFW_KEY_KP_DECIMAL -> "KEY_DECIMAL"; case GLFW.GLFW_KEY_KP_EQUAL -> "KEY_NUMPADEQUALS";
            case GLFW.GLFW_KEY_KP_ENTER -> "KEY_NUMPADENTER"; case GLFW.GLFW_KEY_KP_DIVIDE -> "KEY_DIVIDE";
            default -> key >= GLFW.GLFW_KEY_F1 && key <= GLFW.GLFW_KEY_F19 ? "KEY_F" + (key - GLFW.GLFW_KEY_F1 + 1)
                    : key >= GLFW.GLFW_KEY_KP_0 && key <= GLFW.GLFW_KEY_KP_9 ? "KEY_NUMPAD" + (key - GLFW.GLFW_KEY_KP_0)
                    : key >= GLFW.GLFW_KEY_0 && key <= GLFW.GLFW_KEY_9 || key >= GLFW.GLFW_KEY_A && key <= GLFW.GLFW_KEY_Z ? "KEY_" + (char) key : "KEY_NONE";
        };
    }
    static boolean keyDown(String key) {
        if (key == null || key.equals("KEY_NONE")) return false;
        for (int code = 32; code <= GLFW.GLFW_KEY_LAST; code++) if (key(code).equals(key)) return down(code);
        return false;
    }
    public static boolean keyboard(int key, int scan, int action, int modifiers) {
        if (!installed) return false;
        String name = key(key);
        if (name.equals("KEY_NONE")) return false;
        hotkeys.key(name, action != GLFW.GLFW_RELEASE);
        if (action != GLFW.GLFW_RELEASE) {
            quickplay.key(name, bindingModifiers(modifiers));
            chat.key(name);
            if (action == GLFW.GLFW_PRESS) radio.key(name);
        }
        return false; // Screenshot interception occurs at the vanilla capture call, after keyboard routing.
    }
    public static boolean mouse(int button, int action) {
        if (!installed || button < 0) return false;
        String key = "KEY_MOUSE" + (button + 1);
        hotkeys.key(key, action != GLFW.GLFW_RELEASE);
        boolean consumed = radio.click(button, action != GLFW.GLFW_RELEASE);
        if (action != GLFW.GLFW_RELEASE) { quickplay.key(key, modifiers()); chat.key(key); radio.key(key); }
        return consumed;
    }
    public static void wheel(double vertical) { if (installed) tooltips.wheel(vertical); }
    public static boolean ready() { return installed; }
}
