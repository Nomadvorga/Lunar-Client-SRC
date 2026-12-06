package dev.renderhud.deobfuscated.legacy;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.modules.armorstatus.ArmorProtection;
import dev.lunarmodules.modules.armorstatus.Armorstatus;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/** Source group/slot previews; native component copies are frame-scoped and never become saved settings. */
final class LegacyArmorEditor {
    private LegacyArmorEditor() {}

    static List<PortableHudEditor.Feature> render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        var module = LegacyDisplayModules.armor();
        if (!module.settings.enabled) return List.of();
        var nativeStacks = new IdentityHashMap<Armorstatus.Stack, ItemStack>();
        var inv = client.player.getInventory();
        var inventory = new Armorstatus.Inventory(inv.main.stream().map(value -> stack(value, nativeStacks)).toList(),
                inv.armor.stream().map(value -> stack(value, nativeStacks)).toList(),
                inv.offHand.stream().map(value -> stack(value, nativeStacks)).toList(), stack(client.player.getMainHandStack(), nativeStacks));
        var provider = new Armorstatus.ItemProvider() {
            public Armorstatus.Inventory inventory() { return inventory; }
            public Armorstatus.Stack previewItem(Armorstatus.Slot slot) {
                return stack(new ItemStack(switch (slot) {
                    case HELD_ITEM -> Items.DIAMOND_SWORD; case HELMET -> Items.DIAMOND_HELMET;
                    case CHESTPLATE -> Items.DIAMOND_CHESTPLATE; case LEGGINGS -> Items.DIAMOND_LEGGINGS;
                    case BOOTS -> Items.DIAMOND_BOOTS; case OFF_HAND_HELD_ITEM -> Items.SHIELD;
                }), nativeStacks);
            }
        };
        int w = context.getScaledWindowWidth(), h = context.getScaledWindowHeight();
        // Source group placement resolves against previous dimensions before it publishes new ones.
        var group = module.settings.placement;
        var groupOrigin = group.resolve(w, h, 1);
        try (var canvas = new Canvas(context, nativeStacks)) {
            var result = module.render(canvas, provider, new Armorstatus.Frame(true, false), w, h);
            var features = new ArrayList<PortableHudEditor.Feature>();
            if (!module.settings.moveArmorIndividually && !module.previewElements().isEmpty()) {
                features.addAll(PortableHudEditor.painted("group", new HudPlacement(groupOrigin.x(), groupOrigin.y(), group.scale,
                        result.groupSize().width(), result.groupSize().height()), binding(group, () -> module.settings.enabled, value -> module.settings.enabled = value)));
            }
            for (var rendered : result.children()) {
                var child = module.children().get(rendered.slot());
                features.addAll(PortableHudEditor.painted(rendered.slot().name(), new HudPlacement(rendered.origin().x(), rendered.origin().y(),
                        child.placement.scale, rendered.size().width(), rendered.size().height()),
                        binding(child.placement, () -> child.enabled, value -> child.enabled = value)));
            }
            return List.copyOf(features);
        }
    }

    private static PortableHudEditor.Binding binding(Armorstatus.Placement p, java.util.function.BooleanSupplier enabled,
                                                     java.util.function.Consumer<Boolean> toggle) {
        return PortableHudEditor.binding(() -> new PortableHudEditor.State(Anchor.valueOf(p.anchor.name()), p.x, p.y, p.scale, enabled.getAsBoolean()),
                (anchor, x, y) -> { p.anchor = Armorstatus.Anchor.valueOf(anchor.name()); p.x = x; p.y = y; }, value -> p.scale = value, toggle);
    }

    private static Armorstatus.Stack stack(ItemStack value, Map<Armorstatus.Stack, ItemStack> nativeStacks) {
        var id = Registries.ITEM.getId(value.getItem());
        String path = id.getPath();
        String prefix = path.contains("_") ? path.substring(0, path.indexOf('_')) : path;
        Armorstatus.Material material = !value.contains(DataComponentTypes.EQUIPPABLE) ? null : switch (prefix) {
            case "diamond" -> Armorstatus.Material.DIAMOND; case "netherite" -> Armorstatus.Material.NETHERITE;
            case "leather" -> Armorstatus.Material.LEATHER; case "iron" -> Armorstatus.Material.IRON;
            case "golden" -> Armorstatus.Material.GOLD; case "chainmail" -> Armorstatus.Material.CHAIN;
            case "turtle" -> Armorstatus.Material.TURTLE; default -> Armorstatus.Material.UNKNOWN;
        };
        var enchantments = new ArrayList<Armorstatus.Enchantment>();
        for (var entry : value.getEnchantments().getEnchantmentEntries())
            enchantments.add(new Armorstatus.Enchantment(entry.getKey().matchesKey(Enchantments.PROTECTION), entry.getIntValue()));
        var result = new Armorstatus.Stack(new Armorstatus.Item(id.toString(), value.isEmpty(), value.isIn(net.minecraft.registry.tag.ItemTags.ARROWS),
                value.isOf(Items.BOW), material), value.getName().getString(), value.getCount(), value.getDamage(), value.getMaxDamage(), value.getMaxCount(),
                value.getMaxDamage() > 0, value.isDamageable(), value.isDamaged(), material == null ? 0 : ArmorProtection.materialToughness(material), enchantments);
        nativeStacks.put(result, value.copy());
        return result;
    }

    private static final class Canvas extends PortableDrawContext implements Armorstatus.Canvas {
        private final Map<Armorstatus.Stack, ItemStack> stacks;
        private float depth;
        Canvas(DrawContext context, Map<Armorstatus.Stack, ItemStack> stacks) { super(context); this.stacks = stacks; }
        public void pushDepth(float z) { push(); translate(0, 0, z); }
        public void durabilityFill(float x, float y, float w, float h, int argb, boolean modern) { fill(x, y, w, h, argb); }
        public void colorWhite() { flush(); RenderSystem.setShaderColor(1, 1, 1, 1); }
        public float itemDepth() { return depth; }
        public void itemDepth(float value) { depth = value; }
        public void beginItemLighting() { flush(); }
        public void endItemLighting() { flush(); }
        public void legacyDurabilityState(boolean entering) { flush(); }
        public void item(Armorstatus.Stack stack, int x, int y) {
            var value = stacks.getOrDefault(stack, ItemStack.EMPTY);
            if (value.isEmpty()) return;
            flush(); push();
            try { translate(0, 0, depth); context.drawItem(value, x, y); flush(); }
            finally { pop(); }
        }
    }
}
