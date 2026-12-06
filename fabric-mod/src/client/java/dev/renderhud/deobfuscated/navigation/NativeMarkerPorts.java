package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.markers.MarkerMappings;
import dev.lunarmodules.modules.markers.MarkerRaycast;
import dev.lunarmodules.modules.markers.Markers;
import net.minecraft.block.AbstractSkullBlock;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.item.BannerItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SignItem;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

final class NativeMarkerPorts implements MarkerMappings.Registry {
    record NativeText(Text value) implements Markers.NativeText {}
    public MarkerMappings.Item item(String name) {
        var id = Identifier.tryParse(name);
        return id == null || !Registries.ITEM.containsId(id) ? null : new Item(new ItemStack(Registries.ITEM.get(id)));
    }
    public MarkerMappings.Tag tag() { return new Tag(new NbtCompound()); }
    public int entityId(String name) {
        var id = Identifier.tryParse(name);
        return id == null || !Registries.ENTITY_TYPE.containsId(id) ? -1 : Registries.ENTITY_TYPE.getRawId(Registries.ENTITY_TYPE.get(id));
    }
    public void mappingError(Throwable error, String context) { LoggerFactory.getLogger("renderhud-navigation").warn(context, error); }
    static final class Item implements MarkerMappings.Item {
        private ItemStack stack;
        Item(ItemStack stack) { this.stack = stack == null ? ItemStack.EMPTY : stack.copy(); }
        ItemStack nativeStack() { return stack; }
        public String bridge$getItemRegistryName() { return Registries.ITEM.getId(stack.getItem()).toString(); }
        public MarkerMappings.ItemDefinition bridge$getItem() {
            return new MarkerMappings.ItemDefinition() {
                public boolean bridge$isItemSign() { return stack.getItem() instanceof SignItem; }
                public boolean bridge$isItemSkull() { return stack.getItem() instanceof BlockItem item && item.getBlock() instanceof AbstractSkullBlock; }
            };
        }
        public boolean bridge$isEmpty() { return stack.isEmpty(); }
        public int bridge$getItemDamage() { return stack.getDamage(); }
        public void bridge$setItemDamage(int value) { stack.setDamage(value); }
        public Optional<String> bridge$getBannerColor() { return stack.getItem() instanceof BannerItem banner ? Optional.of(banner.getColor().getName()) : Optional.empty(); }
        public void bridge$setBannerColor(String value) {
            var id = Identifier.tryParse("minecraft:" + value + "_banner");
            if (id == null || !Registries.ITEM.containsId(id)) throw new IllegalArgumentException("Unknown banner color " + value);
            stack = stack.copyComponentsToNewStack(Registries.ITEM.get(id), stack.getCount());
        }
        public MarkerMappings.Tag bridge$getTagCompound() {
            var data = stack.get(DataComponentTypes.CUSTOM_DATA);
            return data == null ? null : new Tag(data.copyNbt());
        }
        public void bridge$setTagCompound(MarkerMappings.Tag tag) { stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(((Tag) tag).value)); }
    }
    record Tag(NbtCompound value) implements MarkerMappings.Tag {
        public boolean bridge$contains(String key, int type) { return value.contains(key, type); }
        public MarkerMappings.Tag bridge$getCompoundTag(String key) { return new Tag(value.getCompound(key)); }
        public String bridge$getString(String key) { return value.getString(key); }
        public void bridge$putString(String key, String text) { value.putString(key, text); }
        public void bridge$putCompound(String key, MarkerMappings.Tag tag) { value.put(key, ((Tag) tag).value); }
    }
    static Markers.Vec3 vector(Vec3d value) { return new Markers.Vec3(value.x, value.y, value.z); }
    static Vec3d vector(Markers.Vec3 value) { return new Vec3d(value.x(), value.y(), value.z()); }
    static final class World implements MarkerRaycast.World {
        private final MinecraftClient client;
        World(MinecraftClient client) { this.client = client; }
        public MarkerRaycast.NativeMath nativeMath() {
            return new MarkerRaycast.NativeMath() {
                public int floor(double value) { return MathHelper.floor(value); }
                public double fraction(double value) { return MathHelper.fractionalPart(value); }
                public boolean vectorsEqual(Markers.Vec3 a, Markers.Vec3 b) { return vector(a).equals(vector(b)); }
            };
        }
        public int renderDistance() { return client.options.getViewDistance().getValue(); }
        public float partialTick() { return 1; }
        public Markers.Vec3 eyePosition() { return vector(client.getCameraEntity().getEyePos()); }
        public Markers.Vec3 viewVector() { return vector(client.getCameraEntity().getRotationVec(1)); }
        public boolean chunkLoaded(int x, int z) { return client.world.isChunkLoaded(x, z); }
        public List<? extends MarkerRaycast.Entity> entitiesInChunk(int x, int z) {
            return client.world.getOtherEntities(null, new Box(x << 4, client.world.getBottomY(), z << 4,
                    (x << 4) + 16, client.world.getTopYInclusive() + 1, (z << 4) + 16)).stream()
                    .map(entity -> new LiveEntity(client, entity)).toList();
        }
        public MarkerRaycast.Block block(MarkerRaycast.Cell cell) {
            if (!chunkLoaded(cell.x() >> 4, cell.z() >> 4)) return null;
            BlockPos pos = new BlockPos(cell.x(), cell.y(), cell.z());
            BlockState state = client.world.getBlockState(pos);
            return new MarkerRaycast.Block() {
                public boolean air() { return state.isAir(); }
                public boolean water() { return state.getFluidState().isIn(FluidTags.WATER); }
                public boolean foliage() { return state.isIn(BlockTags.LEAVES); }
                public boolean flower() { return state.isIn(BlockTags.FLOWERS); }
                public String registryName() { return Registries.BLOCK.getId(state.getBlock()).toString(); }
                public MarkerRaycast.Clip clip(MarkerRaycast.Cell cell, Markers.Vec3 start, Markers.Vec3 end) {
                    var hit = state.getOutlineShape(client.world, pos).raycast(vector(start), vector(end), pos);
                    return hit == null ? null : new MarkerRaycast.Clip(true, vector(hit.getPos()));
                }
                public MarkerMappings.Item stack(MarkerRaycast.Cell cell) { return new Item(state.getPickStack(client.world, pos, false)); }
            };
        }
    }
    private record LiveEntity(MinecraftClient client, Entity entity) implements MarkerRaycast.Entity {
        public boolean renderView() { return entity == client.getCameraEntity(); }
        public boolean alive() { return entity.isAlive(); }
        public boolean invisible() { return entity.isInvisible(); }
        public boolean invisibleToPlayer() { return entity.isInvisibleTo(client.player); }
        public boolean player() { return entity instanceof PlayerEntity; }
        public boolean npc() { return false; } // No external NPC classifier is available.
        public boolean itemEntity() { return entity instanceof ItemEntity; }
        public boolean collidable() { return entity.canHit(); }
        public boolean minecart() { return entity instanceof AbstractMinecartEntity; }
        public Markers.Vec3 eyePosition() { return vector(entity.getEyePos()); }
        public Markers.Vec3 position() { return vector(entity.getPos()); }
        public MarkerRaycast.Box boundingBox(float partialTick) {
            var b = entity.getBoundingBox(); return new MarkerRaycast.Box(b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ);
        }
        public MarkerMappings.Item pickResult() { return new Item(entity.getPickBlockStack()); }
        public MarkerMappings.Item itemStack() { return entity instanceof ItemEntity item ? new Item(item.getStack()) : null; }
        public UUID uuid() { return entity.getUuid(); }
        public boolean canSeeName() { return !entity.isInvisibleTo(client.player); }
        public String displayNameLegacy() { return legacy(entity.getDisplayName()); }
        public boolean showHat() { return entity instanceof PlayerEntity p && p.isPartVisible(PlayerModelPart.HAT); }
        public String bridge$getEntityString() { return Registries.ENTITY_TYPE.getId(entity.getType()).toString(); }
        public boolean bridge$isBoat() { return entity instanceof AbstractBoatEntity; }
        public Optional<String> bridge$getBoatType() {
            String path = Registries.ENTITY_TYPE.getId(entity.getType()).getPath();
            return bridge$isBoat() ? Optional.of(path.replace("_chest_boat", "").replace("_boat", "").replace("_chest_raft", "").replace("_raft", "")) : Optional.empty();
        }
        public String bridge$getCustomName() { return entity.hasCustomName() ? legacy(entity.getCustomName()) : null; }
    }
    static Text text(Markers.Text value) {
        if (value instanceof NativeText nativeText) return nativeText.value;
        if (value instanceof Markers.Literal literal) return literal.rgb() == null ? Text.literal(literal.value()) : Text.literal(literal.value()).styled(s -> s.withColor(literal.rgb()));
        if (value instanceof Markers.Legacy legacy) return fromLegacy(legacy.value());
        if (value instanceof Markers.Joined joined) { var out = Text.empty(); for (var child : joined.children()) out.append(text(child)); return out; }
        if (value instanceof Markers.DefaultColor color) return text(color.child()).copy().fillStyle(Style.EMPTY.withColor(color.rgb()));
        return Text.empty();
    }
    static Text fromLegacy(String encoded) {
        MutableText out = Text.empty(); Style style = Style.EMPTY; StringBuilder run = new StringBuilder();
        for (int i = 0; i < encoded.length(); i++) {
            if (encoded.charAt(i) == '\u00a7' && i + 1 < encoded.length()) {
                var format = Formatting.byCode(encoded.charAt(i + 1));
                if (format != null) {
                    out.append(Text.literal(run.toString()).setStyle(style)); run.setLength(0); i++;
                    style = format == Formatting.RESET ? Style.EMPTY : format.isColor() ? Style.EMPTY.withFormatting(format) : style.withFormatting(format);
                    continue;
                }
            }
            run.append(encoded.charAt(i));
        }
        return out.append(Text.literal(run.toString()).setStyle(style));
    }
    static String legacy(Text text) {
        StringBuilder out = new StringBuilder();
        text.visit((style, part) -> {
            out.append("\u00a7r");
            if (style.getColor() != null) {
                int rgb = style.getColor().getRgb(), closest = 0xffffff, error = Integer.MAX_VALUE; Formatting selected = Formatting.WHITE;
                for (var format : Formatting.values()) if (format.isColor() && format.getColorValue() != null) {
                    int c = format.getColorValue(), dr = (rgb >> 16 & 255) - (c >> 16 & 255), dg = (rgb >> 8 & 255) - (c >> 8 & 255), db = (rgb & 255) - (c & 255);
                    int e = dr * dr + dg * dg + db * db;
                    if (e < error) { error = e; closest = c; selected = format; }
                }
                out.append(selected);
            }
            if (style.isBold()) out.append(Formatting.BOLD); if (style.isItalic()) out.append(Formatting.ITALIC);
            if (style.isUnderlined()) out.append(Formatting.UNDERLINE); if (style.isStrikethrough()) out.append(Formatting.STRIKETHROUGH);
            if (style.isObfuscated()) out.append(Formatting.OBFUSCATED);
            out.append(part); return Optional.empty();
        }, Style.EMPTY);
        return out.toString();
    }
}
