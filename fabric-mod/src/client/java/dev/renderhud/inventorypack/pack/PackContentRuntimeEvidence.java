package dev.renderhud.inventorypack.pack;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.evidence.OwnCodeAccess;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.pack.PackListWidget;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.resource.ResourceType;
import net.minecraft.text.Text;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Real PackScreen entry/button, own-pack resource I/O, native texture upload and framebuffer assertions. */
public final class PackContentRuntimeEvidence {
    private static final int[][] COLORS = {{0xffe54832, 0xff23c84a, 0xff345fe2, 0xffeccb36},
            {0xffba32d8, 0xff26c6e1, 0xffef8736, 0xffe9eff5},
            {0xff24ce9c, 0xffe24b91, 0xff7971de, 0xffa9dd31}};
    private PackContentRuntimeEvidence() {}
    public static void contribute(ModuleEvidence.Plan plan, MinecraftClient client) { new Scenes(plan, client).contribute(); }

    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client;
        final List<Path> ownedFiles = new ArrayList<>(), ownedDirectories = new ArrayList<>();
        final JsonArray samples = new JsonArray();
        final Path output = Path.of(System.getProperty("renderhud.evidence.output")).resolve("pack-content");
        Screen originalScreen;
        PackScreen packs;
        PackContentPreviewScreen preview;
        Path fixture;
        List<String> enabled, stagedEnabled, loaded;
        List<List<String>> staged;
        boolean restored;
        int blockCount;
        Scenes(ModuleEvidence.Plan plan, MinecraftClient client) { this.plan = plan; this.client = client; }
        void contribute() {
            plan.scene("pack-content-open-from-native", List.of("pack-organizer"), "native-pack-selection-preview-button",
                    "Select a disposable unapplied resource pack and press its native Preview button",
                    this::begin, () -> ready(), () -> verify(0, "blocks"));
            plan.scene("pack-content-next-page", List.of("pack-organizer"), "native-preview-pagination-framebuffer",
                    "Read the last block texture from the second page of the unapplied pack",
                    () -> button(preview, "→").onPress(), this::ready, () -> {
                        plan.assertThat("pack-content-page-two", (int) field(preview, "page") == 1, "Native Next button selected the second page");
                        verify(1, "blocks-page-two");
                    });
            plan.scene("pack-content-previous-page", List.of("pack-organizer"), "native-preview-pagination-framebuffer",
                    "Return to page one and replace the second page's texture",
                    () -> button(preview, "←").onPress(), this::ready, () -> verify(0, "blocks-page-one"));
            for (int index = 1; index < 3; index++) {
                final int category = index;
                String name = index == 1 ? "Items" : "Armor";
                plan.scene("pack-content-" + name.toLowerCase(java.util.Locale.ROOT), List.of("pack-organizer"),
                        "pack-resource-decode-native-texture-framebuffer", "Read " + name + " textures directly from the selected unapplied pack",
                        () -> button(preview, name).onPress(), this::ready, () -> verify(category, name));
            }
            plan.scene("pack-content-rapid-switch-resize", List.of("pack-organizer"), "cancel-stale-page-decode-native-resize-framebuffer",
                    "Rapidly change categories, then rebuild widgets after resize; only the final page may upload",
                    () -> {
                        for (int i = 0; i < 8; i++) { button(preview, "Blocks").onPress(); button(preview, "Items").onPress(); }
                        button(preview, "Armor").onPress();
                        preview.resize(client, preview.width, preview.height);
                    }, this::ready, () -> verify(2, "rapid-resize"));
            plan.scene("pack-content-reenter-same-screen", List.of("pack-organizer"), "native-screen-removal-reentry-worker-texture-lifetime",
                    "Remove and return to the same preview instance, recreating its worker and GPU page",
                    () -> { client.setScreen(packs); client.setScreen(preview); }, this::ready, () -> verify(2, "reentered"));
            plan.scene("pack-content-return", List.of("pack-organizer"), "native-pack-parent-selection-texture-disposal",
                    "Back returns to the same PackScreen without applying packs or retaining preview textures",
                    () -> button(preview, "Back").onPress(), () -> client.currentScreen == packs, () -> {
                        plan.assertThat("pack-content-gpu-disposed", ((Map<?, ?>) field(preview, "textures")).isEmpty(),
                                "Preview removed() destroyed its uploaded page textures");
                        plan.assertThat("pack-content-pending-selection", staged.equals(staged()),
                                "Native enabled-list order survived the nested preview screen");
                        unchanged();
                    });
            plan.scene("pack-content-restore", List.of("pack-organizer"), "owned-fixture-removal-native-pack-restoration",
                    "Restore caller, delete only owned fixture files/directories, rescan native profiles",
                    this::restore, () -> restored, () -> {
                        unchanged();
                        plan.assertThat("pack-content-fixture-removed", restored && !Files.exists(fixture), "Owned fixture removed");
                        Files.createDirectories(output);
                        var result = new JsonObject(); result.addProperty("restored", restored); result.add("samples", samples);
                        Files.writeString(output.resolve("pixels.json"), result.toString());
                    });
            ClientLifecycleEvents.CLIENT_STOPPING.register(ignored -> {
                try { restore(); } catch (Exception failure) { throw new IllegalStateException("Pack fixture restore failed", failure); }
            });
        }
        void begin() throws Exception {
            originalScreen = client.currentScreen;
            enabled = List.copyOf(client.getResourcePackManager().getEnabledIds());
            loaded = loaded();
            Path root = client.getResourcePackDir();
            if (!Files.exists(root)) { Files.createDirectory(root); ownedDirectories.add(root); }
            fixture = Files.createTempDirectory(root, "renderhud-content-fixture-"); ownedDirectories.add(fixture);
            write("pack.mcmeta", ("{\"pack\":{\"pack_format\":" + SharedConstants.getGameVersion().getResourceVersion(ResourceType.CLIENT_RESOURCES)
                    + ",\"description\":\"Disposable content preview fixture\"}}").getBytes(java.nio.charset.StandardCharsets.UTF_8));
            blockCount = Math.max(1, (client.getWindow().getScaledWidth() - 24) / 76)
                    * Math.max(1, (client.getWindow().getScaledHeight() - 114) / 70) + 1;
            var names = new ArrayList<String>();
            for (int i = 0; i < blockCount; i++) names.add("block/fixture_block_" + String.format(java.util.Locale.ROOT, "%04d", i));
            names.add("item/fixture_item"); names.add("entity/equipment/humanoid/fixture_armor");
            for (int i = 0; i < names.size(); i++) {
                int palette = i < blockCount - 1 ? 0 : i == blockCount - 1 || i == blockCount ? 1 : 2;
                var image = new BufferedImage(64, 32, BufferedImage.TYPE_INT_ARGB);
                for (int y = 0; y < 32; y++) for (int x = 0; x < 64; x++)
                    image.setRGB(x, y, COLORS[palette][(y < 16 ? 0 : 2) + (x < 32 ? 0 : 1)]);
                var bytes = new java.io.ByteArrayOutputStream(); ImageIO.write(image, "png", bytes);
                write("assets/minecraft/textures/" + names.get(i) + ".png", bytes.toByteArray());
            }
            client.getResourcePackManager().scanPacks();
            packs = new PackScreen(client.getResourcePackManager(), ignored -> {
                throw new AssertionError("Preview must not apply the resource pack stack");
            }, root, Text.literal("Resource packs"));
            client.setScreen(packs);
            var available = packs.children().stream().filter(PackListWidget.class::isInstance).map(PackListWidget.class::cast)
                    .filter(list -> list.children().stream().anyMatch(value -> value.getName().equals("file/" + fixture.getFileName())))
                    .findFirst().orElseThrow();
            var entry = available.children().stream().filter(value -> value.getName().equals("file/" + fixture.getFileName())).findFirst().orElseThrow();
            // Toggle the real entry to stage a changed enabled-list, without applying it.
            entry.toggle();
            var selected = packs.children().stream().filter(PackListWidget.class::isInstance).map(PackListWidget.class::cast)
                    .filter(list -> list.children().stream().anyMatch(value -> value.getName().equals("file/" + fixture.getFileName())))
                    .findFirst().orElseThrow();
            if (available.children().isEmpty()) throw new IllegalStateException("Fixture needs an available pack for stale-list selection");
            available.setSelected(available.children().getFirst());
            selected.setSelected(selected.children().stream().filter(value -> value.getName().equals("file/" + fixture.getFileName())).findFirst().orElseThrow());
            packs.setFocused(selected);
            staged = staged();
            stagedEnabled = List.copyOf(client.getResourcePackManager().getEnabledIds());
            plan.assertThat("pack-content-real-staged-selection", !enabled.equals(stagedEnabled)
                            && stagedEnabled.contains("file/" + fixture.getFileName()) && loaded.equals(loaded()),
                    "Vanilla toggle updates manager profiles immediately; loaded resources remain unapplied");
            button(packs, "Preview…").onPress();
            preview = (PackContentPreviewScreen) client.currentScreen;
            plan.assertThat("pack-content-focused-native-list", ((net.minecraft.resource.ResourcePackProfile) field(preview, "profile")).getId()
                            .equals("file/" + fixture.getFileName()),
                    "Selected-list focus wins while the available list retains its own highlighted entry");
        }
        void write(String relative, byte[] bytes) throws Exception {
            Path path = fixture.resolve(relative), parent = path.getParent();
            var missing = new ArrayList<Path>();
            while (!Files.exists(parent)) { missing.add(parent); parent = parent.getParent(); }
            for (Path directory : missing.reversed()) { Files.createDirectory(directory); ownedDirectories.add(directory); }
            Files.write(path, bytes); ownedFiles.add(path);
        }
        boolean ready() {
            return preview != null && client.currentScreen == preview && field(preview, "pagePixels") == null
                    && !((Map<?, ?>) field(preview, "textures")).isEmpty();
        }
        void verify(int category, String name) throws Exception {
            unchanged(); Files.createDirectories(output);
            try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
                double sx = (double) image.getWidth() / preview.width, sy = (double) image.getHeight() / preview.height;
                for (int q = 0; q < 4; q++) {
                    int x = (int) Math.round((12 + (q % 2 == 0 ? 16 : 48)) * sx);
                    int y = (int) Math.round((72 + 8 + (q < 2 ? 8 : 24)) * sy);
                    int actual = image.getColorArgb(x, y), expected = COLORS[category][q];
                    var sample = new JsonObject(); sample.addProperty("page", name); sample.addProperty("x", x); sample.addProperty("y", y);
                    sample.addProperty("expected", expected); sample.addProperty("actual", actual); samples.add(sample);
                    boolean matches = true;
                    for (int shift : new int[]{0, 8, 16, 24}) matches &= Math.abs((actual >>> shift & 255) - (expected >>> shift & 255)) <= 3;
                    plan.assertThat("pack-content-pixel-" + samples.size(), matches, name + " framebuffer pixel expected="
                            + Integer.toHexString(expected) + " actual=" + Integer.toHexString(actual));
                }
                image.writeTo(output.resolve(name.toLowerCase(java.util.Locale.ROOT) + ".png"));
            }
        }
        void unchanged() {
            List<String> expected = restored ? enabled : stagedEnabled;
            plan.assertThat("pack-content-active-stack-" + samples.size(), expected.equals(List.copyOf(client.getResourcePackManager().getEnabledIds()))
                    && loaded.equals(loaded()), "Preview preserves native staged profiles and loaded resources; expected=" + expected
                            + ", manager=" + client.getResourcePackManager().getEnabledIds() + ", loaded=" + loaded());
        }
        List<String> loaded() { return client.getResourceManager().streamResourcePacks().map(pack -> pack.getId()).toList(); }
        List<List<String>> staged() {
            return packs.children().stream().filter(PackListWidget.class::isInstance).map(PackListWidget.class::cast)
                    .map(list -> list.children().stream().map(PackListWidget.ResourcePackEntry::getName).toList()).toList();
        }
        void restore() throws Exception {
            if (enabled == null || restored) return;
            client.setScreen(originalScreen);
            client.getResourcePackManager().setEnabledProfiles(enabled);
            for (Path file : ownedFiles.reversed()) Files.delete(file);
            for (Path directory : ownedDirectories.reversed()) Files.delete(directory);
            client.getResourcePackManager().scanPacks(); restored = true;
        }
    }
    private static Object field(Object value, String field) {
        try { return OwnCodeAccess.field(value, field); }
        catch (Exception failure) { throw new IllegalStateException(failure); }
    }
    private static ButtonWidget button(Screen screen, String name) {
        return screen.children().stream().filter(ButtonWidget.class::isInstance).map(ButtonWidget.class::cast)
                .filter(value -> value.getMessage().getString().equals(name)).findFirst().orElseThrow();
    }
}
