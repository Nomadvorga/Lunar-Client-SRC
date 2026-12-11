package dev.renderhud.inventorypack.pack;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.resource.ResourceType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/** Render HUD addition: inspect one pack without applying it or replacing the active pack stack. */
public final class PackContentPreviewScreen extends Screen {
    private enum Category {
        BLOCKS("Blocks", List.of("textures/block/", "textures/blocks/")),
        ITEMS("Items", List.of("textures/item/", "textures/items/")),
        ARMOR("Armor", List.of("textures/entity/equipment/humanoid/", "textures/entity/equipment/humanoid_leggings/", "textures/models/armor/"));
        final String label;
        final List<String> prefixes;
        Category(String label, List<String> prefixes) { this.label = label; this.prefixes = prefixes; }
        boolean accepts(String path) { return path.endsWith(".png") && prefixes.stream().anyMatch(path::startsWith); }
    }
    private record Pixels(Identifier resource, int width, int height, int[] argb) {}
    private record Tile(Identifier resource, Identifier texture, int width, int height) {}
    private final Screen parent;
    private final ResourcePackProfile profile;
    private final Map<Category, List<Identifier>> resources = new EnumMap<>(Category.class);
    private final Map<Identifier, Tile> textures = new java.util.LinkedHashMap<>();
    private ExecutorService worker = newWorker();
    private static ExecutorService newWorker() { return Executors.newSingleThreadExecutor(task -> {
        var thread = new Thread(task, "renderhud-pack-preview"); thread.setDaemon(true); return thread;
    }); }
    private Future<Map<Category, List<Identifier>>> listing;
    private Future<List<Pixels>> pagePixels;
    private Category category = Category.BLOCKS;
    private int page, generation;
    private int loadedGeneration = -1;
    private String error;
    private ButtonWidget previous, next;
    private boolean removed;

    public PackContentPreviewScreen(Screen parent, ResourcePackProfile profile) {
        super(Text.literal("Pack contents")); this.parent = parent; this.profile = profile;
    }
    @Override protected void init() {
        removed = false;
        if (worker.isShutdown()) worker = newWorker();
        int x = Math.max(8, width / 2 - 154);
        for (var value : Category.values()) {
            addDrawableChild(ButtonWidget.builder(Text.literal(value.label), button -> {
                category = value; page = 0; generation++; requestPage();
            }).dimensions(x, 44, 96, 20).build()); x += 106;
        }
        previous = addDrawableChild(ButtonWidget.builder(Text.literal("←"), button -> { page--; generation++; requestPage(); })
                .dimensions(12, height - 30, 40, 20).build());
        next = addDrawableChild(ButtonWidget.builder(Text.literal("→"), button -> { page++; generation++; requestPage(); })
                .dimensions(58, height - 30, 40, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.back"), button -> close())
                .dimensions(width - 112, height - 30, 100, 20).build());
        if (resources.isEmpty()) {
            if (listing == null || listing.isCancelled()) listing = worker.submit(this::listResources);
        } else { generation++; requestPage(); }
    }
    private Map<Category, List<Identifier>> listResources() {
        var result = new EnumMap<Category, List<Identifier>>(Category.class);
        var collected = new EnumMap<Category, TreeMap<String, Identifier>>(Category.class);
        for (var value : Category.values()) collected.put(value, new TreeMap<>());
        try (var pack = profile.createResourcePack()) {
            for (String namespace : pack.getNamespaces(ResourceType.CLIENT_RESOURCES)) {
                if (Thread.currentThread().isInterrupted()) break;
                pack.findResources(ResourceType.CLIENT_RESOURCES, namespace, "textures", (id, supplier) -> {
                    for (var value : Category.values()) if (value.accepts(id.getPath())) collected.get(value).put(id.toString(), id);
                });
            }
        }
        collected.forEach((key, value) -> result.put(key, List.copyOf(value.values())));
        return result;
    }
    private int columns() { return Math.max(1, (width - 24) / 76); }
    private int rows() { return Math.max(1, (height - 114) / 70); }
    private int pageSize() { return columns() * rows(); }
    private List<Identifier> current() { return resources.getOrDefault(category, List.of()); }
    private void requestPage() {
        if (resources.isEmpty() || removed) return;
        int count = current().size(), size = pageSize();
        page = Math.clamp(page, 0, Math.max(0, (count - 1) / size));
        int start = page * size;
        var selected = current().subList(Math.min(start, count), Math.min(start + size, count));
        if (pagePixels != null) pagePixels.cancel(true);
        releaseTextures(); error = null; loadedGeneration = generation;
        pagePixels = worker.submit(() -> loadPixels(List.copyOf(selected)));
    }
    private List<Pixels> loadPixels(List<Identifier> selected) {
        var result = new ArrayList<Pixels>();
        try (var pack = profile.createResourcePack()) {
            for (var id : selected) {
                if (Thread.currentThread().isInterrupted()) break;
                var supplier = pack.open(ResourceType.CLIENT_RESOURCES, id);
                if (supplier == null) continue;
                try (var stream = supplier.get(); var input = javax.imageio.ImageIO.createImageInputStream(stream)) {
                    var readers = javax.imageio.ImageIO.getImageReaders(input);
                    if (!readers.hasNext()) continue;
                    var reader = readers.next();
                    try {
                        reader.setInput(input);
                        int w = reader.getWidth(0), h = reader.getHeight(0);
                        if (w <= 0 || h <= 0 || (long) w * h > 16_777_216) continue;
                        var parameters = reader.getDefaultReadParam();
                        int sample = Math.max(1, (Math.max(w, h) + 255) / 256);
                        parameters.setSourceSubsampling(sample, sample, 0, 0);
                        var image = reader.read(0, parameters);
                        result.add(new Pixels(id, image.getWidth(), image.getHeight(), image.getRGB(0, 0,
                                image.getWidth(), image.getHeight(), null, 0, image.getWidth())));
                    } finally { reader.dispose(); }
                } catch (java.io.IOException invalidTexture) {
                    // A broken PNG affects its tile; the remaining pack can still be inspected.
                }
            }
        }
        return result;
    }
    @Override public void tick() {
        try {
            if (listing != null && listing.isDone() && resources.isEmpty()) {
                resources.putAll(listing.get()); listing = null; requestPage();
            }
            if (pagePixels != null && pagePixels.isDone()) {
                var pixels = pagePixels.get(); pagePixels = null;
                if (loadedGeneration == generation) for (var value : pixels) {
                    var image = new NativeImage(value.width(), value.height(), false);
                    for (int y = 0; y < value.height(); y++) for (int x = 0; x < value.width(); x++)
                        image.setColorArgb(x, y, value.argb()[y * value.width() + x]);
                    var texture = new NativeImageBackedTexture(image);
                    var id = Identifier.of("renderhud", "pack-content/" + generation + "/" + textures.size());
                    client.getTextureManager().registerTexture(id, texture);
                    textures.put(value.resource(), new Tile(value.resource(), id, value.width(), value.height()));
                }
            }
        } catch (InterruptedException failure) {
            Thread.currentThread().interrupt(); error = "Could not read this pack";
        } catch (java.util.concurrent.ExecutionException | RuntimeException failure) {
            error = "Could not read this pack"; listing = null; pagePixels = null;
        }
        previous.active = page > 0;
        next.active = (page + 1) * pageSize() < current().size();
    }
    @Override public void renderBackground(DrawContext draw, int x, int y, float delta) {}
    @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
        draw.fill(0, 0, width, height, 0xf510141c);
        draw.drawCenteredTextWithShadow(textRenderer, profile.getDisplayName(), width / 2, 12, 0xffffffff);
        draw.drawCenteredTextWithShadow(textRenderer, "Textures in this pack · selection stays unchanged", width / 2, 28, 0xffa8b2c3);
        var values = current(); int start = page * pageSize(); Identifier hovered = null;
        for (int i = start; i < Math.min(values.size(), start + pageSize()); i++) {
            int slot = i - start, x = 12 + slot % columns() * 76, y = 72 + slot / columns() * 70;
            for (int cy = 0; cy < 6; cy++) for (int cx = 0; cx < 8; cx++)
                draw.fill(x + cx * 8, y + cy * 8, x + cx * 8 + 8, y + cy * 8 + 8, (cx + cy) % 2 == 0 ? 0xff242b36 : 0xff303946);
            var tile = textures.get(values.get(i));
            if (tile != null) {
                float scale = Math.min(64f / tile.width(), 48f / tile.height());
                int w = Math.max(1, Math.round(tile.width() * scale)), h = Math.max(1, Math.round(tile.height() * scale));
                draw.drawTexture(RenderLayer::getGuiTextured, tile.texture(), x + (64 - w) / 2, y + (48 - h) / 2, 0, 0,
                        w, h, tile.width(), tile.height(), tile.width(), tile.height());
            }
            String name = values.get(i).getPath(); name = name.substring(name.lastIndexOf('/') + 1, name.length() - 4);
            draw.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(name, 68), x, y + 52, 0xffdde3ee);
            if (mouseX >= x && mouseX < x + 68 && mouseY >= y && mouseY < y + 64) hovered = values.get(i);
        }
        String status = error != null ? error : resources.isEmpty() ? "Reading pack…" : values.isEmpty()
                ? "This pack has no " + category.label.toLowerCase(java.util.Locale.ROOT) + " textures"
                : (page + 1) + " / " + Math.max(1, (values.size() + pageSize() - 1) / pageSize()) + " · " + values.size() + " textures";
        draw.drawCenteredTextWithShadow(textRenderer, status, width / 2, height - 24, 0xffadb9cb);
        super.render(draw, mouseX, mouseY, delta);
        if (hovered != null) draw.drawTooltip(textRenderer, Text.literal(hovered.toString()), mouseX, mouseY);
    }
    private void releaseTextures() {
        if (client != null) textures.values().forEach(tile -> client.getTextureManager().destroyTexture(tile.texture()));
        textures.clear();
    }
    @Override public void removed() {
        removed = true;
        if (listing != null) listing.cancel(true);
        if (pagePixels != null) pagePixels.cancel(true);
        pagePixels = null;
        releaseTextures(); worker.shutdownNow();
    }
    @Override public void close() { client.setScreen(parent); }
    @Override public boolean shouldPause() { return false; }
}
