package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.lunarmodules.modules.chat.HoverImagePreview;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.communication.mixin.ChatHudAccess;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.text.Text;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/** Opt-in transport fixtures; hover hit testing, decode/cache, native upload and painting remain real. */
final class ImagePreviewRuntimeEvidence {
    private static final String A = "https://i.imgur.com/renderhud-preview-fixture-a.png";
    private static final String B = "https://i.imgur.com/renderhud-preview-fixture-b.png";
    private static final int[][] COLORS = {{0xffef3526, 0xff28cf49, 0xff2851df, 0xfff4e635},
            {0xff23cee3, 0xffbd35d5, 0xffed8426, 0xffe5e9ef}};
    private static volatile Map<String, byte[]> fixtures = Map.of();
    private static final AtomicInteger requests = new AtomicInteger(), disconnected = new AtomicInteger();
    private static volatile boolean headersCorrect;
    private ImagePreviewRuntimeEvidence() {}

    static HoverImagePreview.Connection connection(HoverImagePreview.Request request) {
        if (!ModuleEvidence.enabled()) return null;
        byte[] bytes = fixtures.get(request.url());
        if (bytes == null) return null;
        requests.incrementAndGet();
        headersCorrect &= request.method().equals("GET") && request.headers().equals(
                Map.of("Accept", "image/*", "User-Agent", "LunarClient-Java"));
        return new HoverImagePreview.Connection() {
            public java.io.InputStream input() { return new ByteArrayInputStream(bytes); }
            public void disconnect() { disconnected.incrementAndGet(); }
        };
    }

    static void install() {
        if (!ModuleEvidence.enabled()) return;
        ModuleEvidence.register(plan -> new Scenes(plan).contribute());
    }

    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client = MinecraftClient.getInstance();
        final JsonArray samples = new JsonArray();
        final Path output = Path.of(System.getProperty("renderhud.evidence.output")).resolve("chat-images");
        JsonObject settings;
        boolean enabled, restored;
        ChatHud.ChatState history;
        Screen parent;
        Probe screen;
        int palette;
        Scenes(ModuleEvidence.Plan plan) { this.plan = plan; }
        void contribute() {
            plan.scene("chat-image-first-url", List.of("chat"), "native-chat-hover-decode-upload-framebuffer",
                    "Hover a wrapped native chat message; deterministic transport supplies PNG bytes only",
                    this::begin, () -> ready(A), () -> verifyPixels(0));
            plan.scene("chat-image-control-cycle", List.of("chat"), "recovered-control-key-native-texture-replacement",
                    "Use the recovered Ctrl callback and replace the uploaded preview with the second image",
                    () -> { palette = 1; CommunicationModules.chat.key("KEY_LCONTROL"); },
                    () -> ready(B), () -> verifyPixels(1));
            plan.scene("chat-image-wrapped-line-cache", List.of("chat"), "native-hover-hit-test-cache-framebuffer",
                    "Hover a different wrapped row of the same message; cycle back to the cached first URL",
                    () -> { palette = 0; screen.row = 1; CommunicationModules.chat.key("KEY_LCONTROL"); },
                    () -> ready(A), () -> {
                        verifyPixels(0);
                        plan.assertThat("chat-image-exact-request-contract", headersCorrect && requests.get() == 2
                                        && disconnected.get() == 2 && CommunicationModules.chat.model.preview().cachedCount() == 2,
                                "Two GET fixture decodes, original headers, both disconnected; revisiting a URL used cache");
                    });
            plan.scene("chat-image-disabled", List.of("chat"), "native-chat-setting-gate-texture-release",
                    "Disable previews while the hovered chat screen remains open",
                    () -> CommunicationModules.chat.model.settings.hoverImagePreview = false,
                    () -> !CommunicationModules.chat.imageTextureLoaded(), () -> {
                        plan.assertThat("chat-image-disabled-no-texture", !CommunicationModules.chat.model.preview().active()
                                && !CommunicationModules.chat.imageTextureLoaded(), "Normal render hook reset and destroyed the GPU texture");
                    });
            plan.scene("chat-image-restore", List.of("chat"), "native-chat-close-settings-history-restoration",
                    "Close chat, restore original settings/history and clear fixture cache",
                    this::restore, () -> restored, () -> {
                        plan.assertThat("chat-image-restored", restored && !CommunicationModules.chat.imageTextureLoaded()
                                && fixtures.isEmpty(), "Settings/history restored; fixture transport, cache and GPU texture released");
                        Files.createDirectories(output);
                        var result = new JsonObject(); result.addProperty("restored", restored);
                        result.addProperty("requests", requests.get()); result.addProperty("disconnected", disconnected.get());
                        result.add("samples", samples); Files.writeString(output.resolve("pixels.json"), result.toString());
                    });
            ClientLifecycleEvents.CLIENT_STOPPING.register(ignored -> restore());
        }
        void begin() throws Exception {
            var bridge = CommunicationModules.chat;
            settings = PortableSettings.save(bridge.model.settings); enabled = bridge.enabled();
            history = client.inGameHud.getChatHud().toChatState(); parent = client.currentScreen;
            requests.set(0); disconnected.set(0); headersCorrect = true;
            fixtures = Map.of(A, png(0), B, png(1));
            bridge.model.preview().clearCache(); bridge.enabled(true);
            bridge.model.settings.hoverImagePreview = true; bridge.model.settings.copyChat = false;
            bridge.model.settings.minImageSize = 0; bridge.model.settings.maxImageSize = 30;
            client.inGameHud.getChatHud().clear(false);
            // Native wrapping is deliberately retained; only the fixture pointer is fixed.
            CommunicationHooks.localMessage(Text.literal("Preview " + A + " " + B + " " + "wrapped message ".repeat(24)));
            screen = new Probe(); client.setScreen(screen);
        }
        boolean ready(String url) {
            return client.currentScreen == screen && url.equals(CommunicationModules.chat.model.preview().selectedUrl())
                    && CommunicationModules.chat.imageTextureLoaded() && disconnected.get() >= palette + 1;
        }
        void verifyPixels(int index) throws Exception {
            plan.assertThat("chat-image-native-hover-" + samples.size(), screen.boundary >= 0,
                    "The native ChatHud invoker selected an actual wrapped visible message row");
            Files.createDirectories(output);
            try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
                double sx = (double) image.getWidth() / screen.width, sy = (double) image.getHeight() / screen.height;
                int top = screen.pointerY - 80;
                for (int q = 0; q < 4; q++) {
                    int x = (int) Math.round((12 + (q % 2 == 0 ? 40 : 120)) * sx);
                    int y = (int) Math.round((top + (q < 2 ? 20 : 60)) * sy);
                    int actual = image.getColorArgb(x, y), expected = COLORS[index][q];
                    var row = new JsonObject(); row.addProperty("image", index); row.addProperty("row", screen.row);
                    row.addProperty("x", x); row.addProperty("y", y); row.addProperty("expected", expected); row.addProperty("actual", actual);
                    samples.add(row);
                    plan.assertThat("chat-image-pixel-" + samples.size(), near(actual, expected),
                            "GPU pixel (" + x + "," + y + ") expected=" + Integer.toHexString(expected) + " actual=" + Integer.toHexString(actual));
                }
                image.writeTo(output.resolve("preview-" + index + "-row-" + screen.row + ".png"));
            }
        }
        void restore() {
            if (settings == null || restored) return;
            client.setScreen(parent);
            CommunicationModules.chat.resetPreview(); CommunicationModules.chat.model.preview().clearCache();
            PortableSettings.load(CommunicationModules.chat.model.settings, settings);
            CommunicationModules.chat.enabled(enabled); CommunicationModules.chat.model.optionsChanged();
            client.inGameHud.getChatHud().restoreChatState(history);
            fixtures = Map.of(); restored = true;
        }
    }
    private static final class Probe extends ChatScreen {
        int row, pointerY, boundary = -1;
        Probe() { super(""); }
        @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
            // The image links are on the first wrapped lines. Native index lookup maps each
            // chosen row to the same message even though visible lines are stored bottom first.
            var access = (ChatHudAccess) client.inGameHud.getChatHud();
            int last = access.communication$visible().size() - 1;
            int target = Math.max(0, last - row);
            pointerY = (int) (height - 40 - (target + .5) * 9 * client.inGameHud.getChatHud().getChatScale());
            boundary = access.communication$index(access.communication$x(12), access.communication$y(pointerY));
            super.render(draw, 12, pointerY, delta);
        }
    }
    private static byte[] png(int palette) throws Exception {
        var image = new BufferedImage(160, 80, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < 80; y++) for (int x = 0; x < 160; x++) image.setRGB(x, y, COLORS[palette][(y < 40 ? 0 : 2) + (x < 80 ? 0 : 1)]);
        var bytes = new ByteArrayOutputStream(); ImageIO.write(image, "png", bytes); return bytes.toByteArray();
    }
    private static boolean near(int a, int b) {
        for (int shift : new int[]{0, 8, 16, 24}) if (Math.abs((a >>> shift & 255) - (b >>> shift & 255)) > 3) return false;
        return true;
    }
}
