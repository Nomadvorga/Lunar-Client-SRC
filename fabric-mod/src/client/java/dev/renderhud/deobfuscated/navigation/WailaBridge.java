package dev.renderhud.deobfuscated.navigation;

import com.google.gson.JsonObject;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.modules.waila.PreviewRenderer;
import dev.lunarmodules.modules.waila.Targeting;
import dev.lunarmodules.modules.waila.Waila;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.lunarmodules.core.HudPlacement;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

final class WailaBridge extends NavigationBridge {
    record Component(Text nativeText) implements Waila.Component {
        public String plainText() { return nativeText.getString(); }
    }
    private final Map<String, ItemStack> items = new HashMap<>();
    final Waila owner;

    WailaBridge() {
        this(new Waila(new Waila.Metrics() {
            public float width(String value) { return MinecraftClient.getInstance().textRenderer.getWidth(value); }
            public float width(Waila.Component value) { return MinecraftClient.getInstance().textRenderer.getWidth(text(value)); }
            public int height() { return MinecraftClient.getInstance().textRenderer.fontHeight; }
        }, new Waila.Translations() {
            public String text(String group, String key, Object... args) {
                return switch (key) {
                    case "tool" -> "Tool: " + args[0];
                    case "breakTime" -> "Base break time: " + args[0];
                    case "light" -> "Light: " + args[0];
                    case "instant" -> "Instant";
                    case "unbreakable" -> "Unbreakable";
                    default -> key.isEmpty() ? "" : Character.toUpperCase(key.charAt(0)) + key.substring(1);
                };
            }
            public Waila.Component baby(Waila.Component name, String key, String fallback) {
                return new Component(Text.literal("Baby ").append(WailaBridge.text(name)));
            }
        }));
    }

    WailaBridge(Waila owner) {
        super("waila", Waila.ID);
        this.owner = java.util.Objects.requireNonNull(owner);
        owner.hud.anchor = Anchor.TOP_CENTER;
        owner.hud.y = 14;
    }
    public Object settings() { return Map.of("options", owner.settings, "hud", owner.hud); }
    public boolean enabled() { return owner.hud.enabled; }
    public void enabled(boolean value) { owner.hud.enabled = value; }
    public JsonObject save() {
        JsonObject data = PortableSettings.save(settings());
        JsonObject options = data.getAsJsonObject("options");
        // These functional colors have no reflected scalar fields. Persist the actual
        // painter owner, rather than a second editable snapshot that can become stale.
        options.addProperty("blockCoordsColor", owner.settings.blockCoordsColor.at(0));
        options.addProperty("correctToolColor", owner.settings.correctToolColor.at(0));
        options.addProperty("breakTimeColor", owner.settings.breakTimeColor.at(0));
        options.addProperty("lightLevelColor", owner.settings.lightLevelColor.at(0));
        options.addProperty("backgroundColor", owner.settings.backgroundColor.at(0));
        options.addProperty("textColor", owner.settings.textColor.at(0));
        options.addProperty("borderColor", owner.settings.borderColor.at(0));
        return data;
    }
    public void load(JsonObject data) {
        JsonObject scalars = data.deepCopy();
        JsonObject options = scalars.has("options") ? scalars.getAsJsonObject("options") : new JsonObject();
        // Decode all seven before mutating the owner. Older files omit these fields;
        // absent colors keep constructed defaults (or the current value during a patch).
        HudColor blockCoords = color(options, "blockCoordsColor", owner.settings.blockCoordsColor);
        HudColor correctTool = color(options, "correctToolColor", owner.settings.correctToolColor);
        HudColor breakTime = color(options, "breakTimeColor", owner.settings.breakTimeColor);
        HudColor lightLevel = color(options, "lightLevelColor", owner.settings.lightLevelColor);
        HudColor background = color(options, "backgroundColor", owner.settings.backgroundColor);
        HudColor text = color(options, "textColor", owner.settings.textColor);
        HudColor border = color(options, "borderColor", owner.settings.borderColor);
        PortableSettings.load(settings(), scalars);
        owner.settings.blockCoordsColor = blockCoords;
        owner.settings.correctToolColor = correctTool;
        owner.settings.breakTimeColor = breakTime;
        owner.settings.lightLevelColor = lightLevel;
        owner.settings.backgroundColor = background;
        owner.settings.textColor = text;
        owner.settings.borderColor = border;
        changed();
    }
    private static HudColor color(JsonObject options, String key, HudColor fallback) {
        var value = options.remove(key);
        if (value == null || value.isJsonNull()) return fallback;
        long packed = value.getAsBigDecimal().longValueExact();
        if (packed < Integer.MIN_VALUE || packed > 0xffff_ffffL)
            throw new IllegalArgumentException(key + " must be a packed 32-bit ARGB color");
        return HudColor.constant((int) packed);
    }
    public String limitations() { return "Live vanilla block/entity targets, native names/items, coordinates, tool tags, hardness and light. Break time follows portable base hardness policy, not held-tool mining speed. Lunar cosmetics, sprays, companions, Gecko and Hypixel NPC classification are unavailable."; }

    /**
     * WAILA is a real HUD owner, not just a target-information module.  Keep its editor
     * preview on the same owner and canvas as the in-game draw so dragging the preview
     * changes the coordinates used while chat is open as well.
     */
    @Override
    public PortableHudEditor hudEditor() {
        PortableHudEditor.Binding binding = PortableHudEditor.hud(owner.hud, this::enabled);
        return (client, context, counter) -> {
            if (!enabled()) return List.of();

            // The normal tick deliberately has no target while the movement screen is open.
            // Ask the recovered owner for its source editor row so the preview remains
            // selectable even when the crosshair is not over a block or entity.
            owner.tick(new Waila.Input(true, null, null, false, NavigationModules.MODERN_CAPABILITIES,
                    false, false, false, false, null, List.of(), List.of(), null,
                    new Waila.Item("waila-editor", true, false, "WAILA")));
            try (var canvas = new Canvas(context)) {
                HudPlacement placement = owner.render(canvas, context.getScaledWindowWidth(),
                        context.getScaledWindowHeight(), NavigationModules.MODERN_CAPABILITIES, null);
                return PortableHudEditor.painted("hud", placement, binding);
            }
        };
    }

    public void changed() {
        owner.settings.spacing(Math.max(1, Math.min(10, owner.settings.verticalSpacing)), Math.max(1, Math.min(10, owner.settings.horizontalSpacing)));
        owner.settings.thickness(Math.max(.5f, Math.min(3, owner.settings.borderThickness)));
    }
    public void disconnected() { items.clear(); }

    public void tick(MinecraftClient client) {
        if (!enabled()) return;
        items.clear();
        Waila.Hit hit = null;
        if (client.crosshairTarget instanceof BlockHitResult block && block.getType() != net.minecraft.util.hit.HitResult.Type.MISS) {
            var pos = block.getBlockPos();
            hit = new Waila.Hit(Waila.HitType.BLOCK, new Waila.BlockPos(pos.getX(), pos.getY(), pos.getZ()), null);
        } else if (client.crosshairTarget instanceof EntityHitResult entity)
            hit = new Waila.Hit(Waila.HitType.ENTITY, null, entity(entity.getEntity()));
        var camera = client.getCameraEntity();
        var eye = camera == null ? net.minecraft.util.math.Vec3d.ZERO : camera.getEyePos();
        var look = camera == null ? new net.minecraft.util.math.Vec3d(0, 0, 1) : camera.getRotationVec(1);
        Waila.CosmeticGeometry absentCosmetics = new Waila.CosmeticGeometry() {
            public Targeting.Scene scene(Waila.Entity player) {
                // No cosmetic engine is installed. A blocked scene declares that availability.
                return new Targeting.Scene(true, false, false, 0, 0, 0, 0, false, false, List.of(), List.of(), null);
            }
            public void setSkinModelSneaking(Waila.Entity player, boolean value) { throw new UnsupportedOperationException("No legacy skin-model engine"); }
        };
        owner.tick(new Waila.Input(false, client.world == null ? null : new World(client), hit,
                client.player != null && client.player.isCreative(), NavigationModules.MODERN_CAPABILITIES,
                false, false, false, false,
                Targeting.Ray.fromView(new Targeting.Vec(eye.x, eye.y, eye.z), new Targeting.Vec(look.x, look.y, look.z)),
                List.of(), List.of(), absentCosmetics, item(new ItemStack(Items.GRASS_BLOCK))));
        owner.lateTick(item(new ItemStack(Items.BARRIER)));
    }

    private Waila.Item item(ItemStack stack) {
        if (stack == null) return null;
        String key = "native:" + items.size();
        items.put(key, stack.copy());
        return new Waila.Item(key, true, stack.isEmpty(), stack.getName().getString());
    }
    private Waila.Entity entity(Entity value) {
        Waila.Kind kind = value instanceof PlayerEntity ? Waila.Kind.PLAYER : value instanceof LivingEntity ? Waila.Kind.LIVING : Waila.Kind.OTHER;
        ItemStack picked = value instanceof ItemEntity dropped ? dropped.getStack() : value.getPickBlockStack();
        ItemStack carried = value instanceof EndermanEntity enderman && enderman.getCarriedBlock() != null
                ? new ItemStack(enderman.getCarriedBlock().getBlock()) : value instanceof ItemFrameEntity frame ? frame.getHeldItemStack() : null;
        return new Waila.Entity(value.getUuidAsString(), kind, value.isInvisibleTo(MinecraftClient.getInstance().player), false,
                value instanceof LivingEntity living && living.isBaby(), new Component(value.getDisplayName()),
                value.getType().getName().getString(), picked == null || picked.isEmpty() ? null : item(picked), item(carried));
    }
    private final class World implements Waila.World {
        private final MinecraftClient client;
        World(MinecraftClient client) { this.client = client; }
        public Waila.Block block(Waila.BlockPos value) {
            var pos = new BlockPos(value.x(), value.y(), value.z());
            var state = client.world.getBlockState(pos);
            return new Waila.Block(state.getBlock().getName().getString(), item(state.getPickStack(client.world, pos, false)),
                    state.getHardness(client.world, pos), state.isIn(BlockTags.HOE_MINEABLE),
                    state.isOf(Blocks.COBWEB) || state.isIn(BlockTags.LEAVES) || state.isIn(BlockTags.WOOL),
                    state.isIn(BlockTags.AXE_MINEABLE), state.isIn(BlockTags.SHOVEL_MINEABLE), state.isIn(BlockTags.PICKAXE_MINEABLE));
        }
        public int light(Waila.BlockPos value, boolean sky, boolean block) { return client.world.getLightLevel(new BlockPos(value.x(), value.y(), value.z())); }
        public Waila.Component playerName(UUID id) {
            var player = client.world.getPlayerByUuid(id);
            return player == null ? null : new Component(player.getDisplayName());
        }
    }

    static Text text(Waila.Component value) {
        if (value instanceof Component component) return component.nativeText();
        if (value instanceof Waila.Joined joined) return Text.empty().append(text(joined.left())).append(text(joined.right()));
        return Text.literal(value.plainText());
    }
    public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        if (!enabled() || client.world == null) return;
        try (var canvas = new Canvas(context)) {
            var placement = owner.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight(), NavigationModules.MODERN_CAPABILITIES, null);
            NavigationEvidence.wailaChatPlacement(placement);
        }
    }
    private final class Canvas extends PortableDrawContext implements Waila.Canvas {
        Canvas(DrawContext context) { super(context); }
        public float vanilla(String text, float x, float y, int argb, boolean shadow) {
            float end = drawText(text, x, y, argb, shadow); NavigationEvidence.text(id(), text); return end;
        }
        public float component(Waila.Component value, Integer explicitRgb, float x, float y, int argb, boolean shadow) {
            Text text = WailaBridge.text(value);
            if (explicitRgb != null) text = text.copy().styled(style -> style.withColor(explicitRgb));
            flush(); push();
            try { translate(x, y, 0); context.drawText(font, text, 0, 0, argb, shadow); flush(); }
            finally { pop(); }
            NavigationEvidence.text(id(), text.getString());
            return x + font.getWidth(text);
        }
        public void state(Waila.State command) { flush(); }
        public boolean guiFlushRequired() { return true; }
        public void item(Waila.Item stack, int x, int y) { super.item(items.getOrDefault(stack.identity(), ItemStack.EMPTY), x, y, false); }
        public void scale3(float x, float y, float z) { scale(x, y, z); }
        public void color(int argb) { flush(); }
        public void model(Waila.ModelDraw draw) { throw new UnsupportedOperationException("Cosmetic model engine unavailable"); }
        public void previewNative(PreviewRenderer.Native command, Waila.Cosmetic cosmetic, String resource) { throw new UnsupportedOperationException("Cosmetic preview engine unavailable"); }
    }
}
