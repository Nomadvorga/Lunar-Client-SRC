package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.screenshot.*;
import dev.renderhud.deobfuscated.ModuleBridge;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.text.*;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL21;
import org.lwjgl.system.MemoryUtil;
import java.awt.Toolkit;
import java.awt.datatransfer.*;
import java.awt.image.BufferedImage;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;

final class ScreenshotBridge implements ModuleBridge {
    final Screenshot model = new Screenshot();
    private final ExecutorService workers = Executors.newSingleThreadExecutor(r -> { Thread t = new Thread(r, "communication-screenshot"); t.setDaemon(true); return t; });
    private volatile Path latest;
    Path latest() { return latest; }
    public String id() { return "screenshot"; }
    public String sourceId() { return Screenshot.ID; }
    public Object settings() { return model.settings; }
    public boolean enabled() { return model.settings.enabled; }
    public void enabled(boolean value) { model.settings.enabled = value; }
    public JsonObject save() { return CommunicationModules.json(model.settings.save()); }
    public void load(JsonObject data) { model.settings.load(CommunicationModules.map(data)); }
    public String limitations() { return "MISMATCH retained. Native RGBA capture, source PNG composition/naming and local clipboard/actions. Upload/auth/tweet/record services unavailable. Metadata has session and adapter version only; world/cosmetic/location metadata omitted."; }
    boolean capture() {
        if (!enabled()) return false;
        var c = CommunicationModules.CLIENT; Framebuffer target = c.getFramebuffer();
        record Texture(int id) implements ScreenshotImages.Texture {}
        ScreenshotImages.Target imageTarget = new ScreenshotImages.Target() {
            public int width() { return target.viewportWidth; } public int height() { return target.viewportHeight; }
            public int textureWidth() { return target.textureWidth; } public int textureHeight() { return target.textureHeight; }
            public ScreenshotImages.Texture colorTexture(boolean depth) { return new Texture(target.getColorAttachment()); }
        };
        var snapshot = new ScreenshotMetadata.Snapshot(c.getSession().getUuidOrNull(), c.getSession().getUsername(),
                c.options.getPerspective().ordinal(), c.options.hudHidden, null, null, "1.21.4", "renderhud", "", "", new byte[0]);
        var effects = new ScreenshotImages.Effects() {
            public void clipboard(BufferedImage image) {
                if (CommunicationModules.smoke()) return;
                try { copyImage(image); } catch (RuntimeException e) { failure("Copy screenshot", e); }
            }
            public void submit(Runnable task) { c.execute(task); }
            public void chat(List<Screenshot.ChatPart> parts) { savedChat(parts); }
            public boolean recordServiceAvailable() { return false; }
            public void recordScreenshot(byte[] request) { throw new UnsupportedOperationException("Screenshot record service unavailable"); }
            public void failure(String operation, Exception error) { CommunicationModules.LOG.warn(operation, error); CommunicationModules.message(operation + ": " + error.getMessage()); }
        };
        var capture = new ScreenshotImages.StandardCapture(new ScreenshotImages.Directories() {
            public boolean exists(Path p) { return Files.exists(p); }
            public boolean mkdir(Path p) { try { Files.createDirectories(p); return true; } catch (java.io.IOException e) { return false; } }
        }, java.time.Instant::now, Locale.getDefault(), TimeZone.getDefault(), new ScreenshotImages.GameCapture() {
            public int displayWidth() { return target.viewportWidth; } public int displayHeight() { return target.viewportHeight; }
            public ScreenshotImages.Target mainTarget() { return imageTarget; } public boolean source01544() { return true; }
        }, new ScreenshotImages.CaptureOptions(model.settings, false, key -> switch (key) {
            case "savedScreenshot" -> "Saved screenshot"; case "savedAndCopiedScreenshot" -> "Saved and copied screenshot";
            default -> key;
        }, UUID::randomUUID, () -> snapshot, () -> model.settings.worldDetails, path -> path.toFile().getCanonicalPath()),
                (texture, x, y, width, height, callback) -> {
                    var bytes = MemoryUtil.memAlloc(Math.multiplyExact(Math.multiplyExact(width, height), 4)).order(java.nio.ByteOrder.nativeOrder());
                    int oldTexture = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D), oldPack = GL11.glGetInteger(GL11.GL_PACK_ALIGNMENT);
                    int oldBuffer = GL11.glGetInteger(GL21.GL_PIXEL_PACK_BUFFER_BINDING), oldRow = GL11.glGetInteger(GL11.GL_PACK_ROW_LENGTH);
                    int oldSkipRows = GL11.glGetInteger(GL11.GL_PACK_SKIP_ROWS), oldSkipPixels = GL11.glGetInteger(GL11.GL_PACK_SKIP_PIXELS);
                    try {
                        GL15.glBindBuffer(GL21.GL_PIXEL_PACK_BUFFER, 0);
                        GL11.glPixelStorei(GL11.GL_PACK_ROW_LENGTH, 0); GL11.glPixelStorei(GL11.GL_PACK_SKIP_ROWS, 0); GL11.glPixelStorei(GL11.GL_PACK_SKIP_PIXELS, 0);
                        GL11.glBindTexture(GL11.GL_TEXTURE_2D, ((Texture)texture).id()); GL11.glPixelStorei(GL11.GL_PACK_ALIGNMENT, 1);
                        GL11.glGetTexImage(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, bytes); callback.accept(bytes);
                    } finally {
                        GL11.glBindTexture(GL11.GL_TEXTURE_2D, oldTexture); GL11.glPixelStorei(GL11.GL_PACK_ALIGNMENT, oldPack);
                        GL11.glPixelStorei(GL11.GL_PACK_ROW_LENGTH, oldRow); GL11.glPixelStorei(GL11.GL_PACK_SKIP_ROWS, oldSkipRows); GL11.glPixelStorei(GL11.GL_PACK_SKIP_PIXELS, oldSkipPixels);
                        GL15.glBindBuffer(GL21.GL_PIXEL_PACK_BUFFER, oldBuffer); MemoryUtil.memFree(bytes);
                    }
                }, workers, new ScreenshotImages.Storage() {
                    public void mkdirs(Path p) throws java.io.IOException { Files.createDirectories(p); }
                    public void write(Path p, byte[] bytes) throws java.io.IOException { Files.createDirectories(p.getParent()); Files.write(p, bytes, StandardOpenOption.CREATE_NEW); latest = p; }
                }, effects);
        var event = new Screenshot.Event();
        model.onInput(new Screenshot.CaptureInput(true, false, -1, true, false, false, false), event,
                c.runDirectory.toPath(), capture, message -> CommunicationModules.LOG.debug(message)); return event.cancelled;
    }
    private void savedChat(List<Screenshot.ChatPart> parts) {
        MutableText message = Text.empty();
        for (var part : parts) {
            MutableText text = Text.literal(part.text()); Style style = Style.EMPTY.withBold(part.bold()).withUnderline(part.underlined());
            if (part.color() != null) style = style.withColor(Formatting.valueOf(part.color()));
            if (part.click() != Screenshot.Click.NONE) style = style.withClickEvent(new ClickEvent(part.click() == Screenshot.Click.OPEN_FILE ? ClickEvent.Action.OPEN_FILE : ClickEvent.Action.RUN_COMMAND, part.value()));
            if (!part.hover().isEmpty()) style = style.withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Text.literal(part.hover().stream().map(Screenshot.ChatPart::text).reduce("", (a,b) -> a+b))));
            message.append(text.setStyle(style));
        }
        CommunicationHooks.localMessage(message);
    }
    boolean command(String command) {
        if (!model.acceptsCommand(command)) return false;
        try {
            String[] args = command.split(" ");
            if (args.length > 1) {
                Path folder = CommunicationModules.CLIENT.runDirectory.toPath().toAbsolutePath().resolve("screenshots").normalize();
                Path candidate = folder.resolve(args[1]).normalize();
                if (!candidate.getParent().equals(folder)) throw new IllegalArgumentException("Screenshot must be inside the screenshots folder");
            }
            model.onCommand(command, new Screenshot.Event(), CommunicationModules.CLIENT.runDirectory.toPath(), CommunicationModules.CLIENT.getSession().getUsername(), Files::isRegularFile, new Screenshot.CommandEffects() {
                public void copyJob(Path path, UUID id, boolean tweet, boolean copy, String auth) { if (!CommunicationModules.smoke()) workers.execute(() -> { try { copyImage(javax.imageio.ImageIO.read(path.toFile())); CommunicationModules.message("Copied screenshot"); } catch (Exception e) { CommunicationModules.message("Could not copy screenshot: " + e.getMessage()); } }); }
                public void showUpload(Screenshot.Modal modal) { CommunicationModules.CLIENT.send(() -> CommunicationModules.CLIENT.setScreen(serviceScreen(CommunicationModules.CLIENT.currentScreen, modal))); }
            });
        } catch (RuntimeException e) { CommunicationModules.message("Screenshot action failed: " + e.getMessage()); }
        return true;
    }
    private Screen serviceScreen(Screen parent, Screenshot.Modal modal) {
        return new CommunicationScreen(parent, modal.title()) {
            protected void init() { begin(); notice = "Upload, authentication and tweet services unavailable";
                button("Copy locally", () -> command(Screenshot.COMMAND + "_copy " + modal.path()));
                button("Open screenshot", () -> Util.getOperatingSystem().open(Path.of(modal.toUpload()).toFile())); done(); }
        };
    }
    private static void copyImage(BufferedImage image) {
        if (image == null) throw new IllegalArgumentException("Image could not be decoded");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new Transferable() {
            public DataFlavor[] getTransferDataFlavors() { return new DataFlavor[]{DataFlavor.imageFlavor}; }
            public boolean isDataFlavorSupported(DataFlavor flavor) { return DataFlavor.imageFlavor.equals(flavor); }
            public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException { if (!isDataFlavorSupported(flavor)) throw new UnsupportedFlavorException(flavor); return image; }
        }, null);
    }
    public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Screenshot actions", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
    Screen screen(Screen parent) {
        return new CommunicationScreen(parent, "Screenshot actions") {
            protected void init() { begin();
                button("Settings", () -> client.setScreen(new SettingsPage(this, ScreenshotBridge.this, settings(), () -> {})));
                button("Capture screenshot", () -> notice = capture() ? "Screenshot requested" : "Enable Screenshot first");
                button("Open screenshots folder", () -> Util.getOperatingSystem().open(client.runDirectory.toPath().resolve("screenshots").toFile()));
                button("Copy latest capture", () -> { if (latest == null) notice = "No capture in this session"; else command(Screenshot.COMMAND + "_copy " + latest.getFileName()); });
                notice = "Upload / tweet services unavailable"; done(); }
        };
    }
    void close() { workers.shutdown(); }
}
