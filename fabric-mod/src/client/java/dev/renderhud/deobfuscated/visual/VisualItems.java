package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.itemcustomizer.ItemCustomizer;
import dev.lunarmodules.modules.itemcustomizer.ItemRegistry;
import dev.lunarmodules.modules.itemphysics.ItemPhysics;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PotionItem;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class VisualItems {
    private static final Map<Integer, PhysicsEntity> ENTITIES = new HashMap<>();
    private static final ArrayDeque<Runnable> DEFERRED = new ArrayDeque<>();
    private static ItemCustomizer customizer;
    private VisualItems() {}
    public static ItemCustomizer customizer() {
        if (customizer == null) customizer = new ItemCustomizer(new ItemRegistry(new ItemRegistry.NativeRegistry() {
            public List<ItemRegistry.ItemType> items() { return Registries.ITEM.stream().map(VisualItems::type).toList(); }
            public ItemRegistry.Stack defaultStack(String id) { return stack(Registries.ITEM.get(Identifier.of(id)).getDefaultStack()); }
            public List<String> potionIds() { return Registries.POTION.getIds().stream().map(Object::toString).sorted().toList(); }
            public ItemRegistry.Stack withPotion(ItemRegistry.Stack stack, String potionId) {
                ItemStack nativeStack = ((net.minecraft.item.Item) stack.item().identity()).getDefaultStack();
                nativeStack.set(DataComponentTypes.POTION_CONTENTS,
                        new PotionContentsComponent(Registries.POTION.getEntry(Identifier.of(potionId)).orElseThrow()));
                return stack(nativeStack);
            }
        }, new ItemRegistry.Versions(true, false)), VisualModules.VERSION, System::nanoTime, new ItemCustomizer.Changes() {
            // The shared settings screen enumerates current settings on opening; there is no cached child tree.
            public void rebuildOptionTree(String child) {}
            public void refreshOpenSettingsScreen() {}
            public void markEnableOptionAttention(String child) {}
            public void scheduleTicks(Runnable action, int ticks) { DEFERRED.add(action); }
            public void saveModuleManager() {
                if (dev.renderhud.deobfuscated.evidence.ModuleEvidence.enabled()) return;
                var registry = dev.renderhud.deobfuscated.PortableModuleRegistry.instance();
                var bridge = registry.find("item-customizer");
                if (bridge != null) registry.save(bridge);
            }
        });
        return customizer;
    }
    public static void runDeferred() {
        int size = DEFERRED.size();
        for (int i = 0; i < size; i++) DEFERRED.removeFirst().run();
    }
    public static Map<String, Object> customizerOptions() {
        var module = customizer();
        Map<String, Object> configs = new LinkedHashMap<>();
        module.held.individual.forEach((id, config) -> configs.put(id, configOptions(config)));
        configs.put("global", configOptions(module.held.global));
        configs.put("emptyArms", configOptions(module.held.emptyArms));
        var animations = module.animations;
        Map<String, Object> animationOptions = new LinkedHashMap<>();
        animationOptions.put("heldItemScaleSwing", animations.heldItemScaleSwing);
        animationOptions.put("customHeldItemSwingSpeed", animations.customHeldItemSwingSpeed);
        animationOptions.put("heldItemSwingSpeed", animations.heldItemSwingSpeed);
        animationOptions.put("heldItemIgnoreHaste", animations.heldItemIgnoreHaste);
        animationOptions.put("heldItemIgnoreMiningFatigue", animations.heldItemIgnoreMiningFatigue);
        animationOptions.put("heldItemRotationlessDrink", animations.heldItemRotationlessDrink);
        animationOptions.put("cancelReEquip", animations.cancelReEquip);
        Map<String, Object> dropped = new LinkedHashMap<>();
        dropped.put("selectedItems", List.copyOf(module.dropped.selectedItems));
        module.dropped.scales.forEach((id, scale) -> dropped.put(ItemCustomizer.Dropped.scaleKey(id), scale));
        return Map.of("version", VisualModules.VERSION, "enabled", module.enabled,
                "CUSTOM_HELD_ITEMS", Map.of("enabled", module.held.enabled, "individualConfigs", configs),
                "HELD_ITEM_ANIMATIONS", Map.of("enabled", animations.enabled, "options", animationOptions),
                "CUSTOM_DROPPED_ITEMS", Map.of("enabled", module.dropped.enabled, "options", dropped));
    }
    private static Map<String, Object> configOptions(ItemCustomizer.Config config) {
        return Map.of("enabled", config.enabled, "splitHands", config.splitHands,
                "rightHand", handOptions(config.right, "rightHand"), "leftHand", handOptions(config.left, "leftHand"));
    }
    private static Map<String, Object> handOptions(ItemCustomizer.HandConfig hand, String key) {
        return Map.of(key, hand.enabled, "scale", hand.scale, "x", hand.x, "y", hand.y, "z", hand.z,
                "xRotation", hand.xRotation, "yRotation", hand.yRotation, "zRotation", hand.zRotation);
    }
    public static void selectHeld(boolean selected) {
        var player = MinecraftClient.getInstance().player;
        if (player == null || player.getMainHandStack().isEmpty()) return;
        var entry = customizer().lookup(stack(player.getMainHandStack()));
        if (entry != null) customizer().held.selection(entry.id, selected);
    }
    public static void selectDropped(boolean selected) {
        var player = MinecraftClient.getInstance().player;
        if (player == null || player.getMainHandStack().isEmpty()) return;
        var entry = customizer().lookup(stack(player.getMainHandStack()));
        if (entry != null) customizer().dropped.selection(entry.id, selected);
    }
    private static ItemRegistry.ItemType type(net.minecraft.item.Item item) {
        return new ItemRegistry.ItemType(Registries.ITEM.getId(item).toString(), item, item instanceof PotionItem, false);
    }
    public static ItemRegistry.Stack stack(ItemStack stack) {
        String potion = stack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)
                .potion().flatMap(e -> e.getKey()).map(k -> k.getValue().toString()).orElse(null);
        return new ItemRegistry.Stack(type(stack.getItem()), stack.getDamage(), stack.getName().getString(), potion, stack.isEmpty());
    }
    public static ItemCustomizer.Matrix matrix(MatrixStack matrices) {
        return new ItemCustomizer.Matrix() {
            public void translate(double x, double y, double z) { matrices.translate(x, y, z); }
            public void rotate(float angle, float x, float y, float z) {
                matrices.multiply(new Quaternionf().rotationAxis((float) Math.toRadians(angle), x, y, z));
            }
            public void scale(float x, float y, float z) { matrices.scale(x, y, z); }
        };
    }
    public static void held(ItemStack stack, boolean right, ItemCustomizer.Phase phase, MatrixStack matrices) {
        var client = MinecraftClient.getInstance();
        boolean evidence = VisualEvidence.watches("item-customizer");
        float before = evidence ? matrices.peek().getPositionMatrix().determinant() : 0;
        customizer().held.heldEvent(stack(stack), new ItemCustomizer.Perspective(true, false, right), phase,
                client.player != null, client.player != null && client.player.getMainArm() == net.minecraft.util.Arm.LEFT, matrix(matrices));
        if (evidence && customizer().enabled && customizer().held.enabled && phase == ItemCustomizer.Phase.AFTER_TRANSFORMS
                && client.player != null && !stack.isEmpty() && ItemStack.areItemsAndComponentsEqual(stack, client.player.getMainHandStack())) {
            float scale = customizer().held.scale(stack(stack), right, client.player != null,
                    client.player != null && client.player.getMainArm() == net.minecraft.util.Arm.LEFT);
            VisualEvidence.receipt("item-customizer-held", new VisualEvidence.CustomizerDraw(Registries.ITEM.getId(stack.getItem()).toString(),
                    scale, phase.name(), matrices.peek().getPositionMatrix().determinant() / before));
        }
    }
    public static void emptyArm(boolean left, MatrixStack matrices) {
        var p = MinecraftClient.getInstance().player;
        ItemCustomizer.EmptyArms event = new ItemCustomizer.EmptyArms(left);
        customizer().held.emptyArmsEvent(event, p != null, p != null && p.getMainArm() == net.minecraft.util.Arm.LEFT);
        var matrix = matrix(matrices);
        matrix.translate(event.x, event.y, event.z);
        matrix.rotate(event.xRotation, 1, 0, 0); matrix.rotate(event.yRotation, 0, 1, 0); matrix.rotate(event.zRotation, 0, 0, 1);
        matrix.scale(event.scale, event.scale, event.scale);
    }
    public static void dropped(ItemEntity entity, MatrixStack matrices) {
        if (entity != null) {
            boolean evidence = VisualEvidence.watches("item-customizer") && VisualEvidence.fixture(entity);
            float before = evidence ? matrices.peek().getPositionMatrix().determinant() : 0;
            customizer().dropped.entityEvent(stack(entity.getStack()), matrix(matrices));
            if (evidence && customizer().enabled && customizer().dropped.enabled) {
                Float scale = customizer().dropped.scale(stack(entity.getStack()));
                if (scale != null) VisualEvidence.receipt("item-customizer-dropped", new VisualEvidence.CustomizerDraw(
                        Registries.ITEM.getId(entity.getStack().getItem()).toString(), scale, "DROPPED",
                        matrices.peek().getPositionMatrix().determinant() / before));
            }
        }
    }
    public static void tick(MinecraftClient client) {
        ENTITIES.entrySet().removeIf(e -> client.world == null
                || client.world.getEntityById(e.getKey()) != e.getValue().nativeEntity);
        VisualModules.PHYSICS.tick(client.world != null, client.isPaused());
    }
    public static void disconnected() { ENTITIES.clear(); VisualModules.PHYSICS.tick(false, false); }
    public static void rotate(ItemEntity entity, float delta, MatrixStack matrices, Quaternionf vanilla) {
        if (entity == null || !VisualModules.PHYSICS.save().enabled()) { matrices.multiply(vanilla); return; }
        PhysicsEntity wrapper = ENTITIES.compute(entity.getId(), (id, old) ->
                old != null && old.nativeEntity == entity ? old : new PhysicsEntity(entity));
        VisualModules.PHYSICS.rotate(new ItemPhysics.RotationEvent() {
            public int entityId() { return entity.getId(); }
            public double yaw() { return entity.getYaw(delta); }
            public float partialTicks() { return delta; }
            public void cancelVanillaRotation() { /* The redirect owns this one rotation call. */ }
            public ItemPhysics.EulerMatrix matrix() { return (x, y, z) -> {
                if (x != 0) matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(x));
                if (y != 0) matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(y));
                if (z != 0) matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(z));
            }; }
        }, id -> id == entity.getId() ? Optional.of(wrapper) : Optional.empty());
        if (VisualEvidence.watches("item-physics") && VisualEvidence.fixture(entity)) VisualModules.PHYSICS.rotation(entity.getId()).ifPresent(rotation -> VisualEvidence.receipt("item-physics",
                new VisualEvidence.PhysicsDraw(entity.getId(), rotation.current())));
    }
    private static final class PhysicsEntity implements ItemPhysics.Entity {
        // Source states weakly reference this wrapper; the observed native entity must remain
        // valid for as long as that wrapper survives a world/removal cleanup and a later GC.
        final ItemEntity nativeEntity;
        PhysicsEntity(ItemEntity entity) { nativeEntity = entity; }
        private ItemEntity entity() { return nativeEntity; }
        public int entityId() { return entity().getId(); }
        public double x() { return entity().getX(); }
        public double y() { return entity().getY(); }
        public double z() { return entity().getZ(); }
        public boolean onGround() { return entity().isOnGround(); }
        public double motionX() { return entity().getVelocity().x; }
        public double motionY() { return entity().getVelocity().y; }
        public double motionZ() { return entity().getVelocity().z; }
    }
}
