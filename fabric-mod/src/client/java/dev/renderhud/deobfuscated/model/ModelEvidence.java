package dev.renderhud.deobfuscated.model;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** Opt-in observations of actual native draws. Fixture provenance is visible in captures and receipts. */
public final class ModelEvidence {
    private static final List<String> IDS = List.of("3d-skins", "one-seven-visuals", "overlay-mod", "shields", "shulker-preview");
    private static final Identifier SKIN = Identifier.of("renderhud", "evidence/model_skin");
    private static final Map<String, Long> observations = new LinkedHashMap<>();
    private static String label;
    private static long skinVertices;
    private static SkinTextures fixtureSkin;
    private static OtherClientPlayerEntity remote;
    private ModelEvidence() {}

    static void install() {
        if (!ModuleEvidence.enabled()) return;
        ModuleEvidence.register(ModelEvidence::contribute);
        HudRenderCallback.EVENT.register((draw, counter) -> {
            if (active()) caption(draw, MinecraftClient.getInstance());
        });
    }
    public static boolean active() { return label != null; }
    public static void observe(String hook) { if (active()) observations.merge(hook, 1L, Long::sum); }
    public static void skinVertex() { if (active()) skinVertices++; }
    private static long count(String hook) { return observations.getOrDefault(hook, 0L); }
    public static SkinTextures skin(AbstractClientPlayerEntity player) {
        return active() && fixtureSkin != null && (player == MinecraftClient.getInstance().player || player == remote) ? fixtureSkin : null;
    }
    private static void begin(String text) {
        label = text; observations.clear(); skinVertices = 0;
        var c = MinecraftClient.getInstance(); c.setScreen(null);
        EvidenceWorld.releaseInputs(c); c.options.hudHidden = false;
    }
    private static void caption(DrawContext draw, MinecraftClient c) {
        draw.fill(4, 4, c.getWindow().getScaledWidth() - 4, 40, 0xd0202630);
        draw.drawTextWithShadow(c.textRenderer, label, 9, 9, 0xfff2f5fa);
        draw.drawTextWithShadow(c.textRenderer, "Synthetic local fixture / native renderer / no original pixel parity claim", 9, 24, 0xffb9cadc);
    }
    private static void loadSkin(MinecraftClient c) throws Exception {
        SkinTextures vanilla = DefaultSkinHelper.getSkinTextures(c.player.getUuid());
        NativeImage image;
        try (var input = c.getResourceManager().open(vanilla.texture())) { image = NativeImage.read(input); }
        // Distinct texture identity preserves the portable rejection of the actual vanilla default.
        // Mark known outer-layer UVs so the offline fixture necessarily emits visible voxel geometry.
        for (int y = 8; y < 16; y++) for (int x = 40; x < 48; x++) image.setColorArgb(x, y, 0xff27cfce);
        for (int y = 36; y < 48; y++) for (int x = 20; x < 28; x++) image.setColorArgb(x, y, 0xffe8ba52);
        c.getTextureManager().registerTexture(SKIN, new NativeImageBackedTexture(image));
        fixtureSkin = new SkinTextures(SKIN, null, null, null, vanilla.model(), false);
    }
    private static boolean done(CompletableFuture<Void> future) {
        if (future == null || !future.isDone()) return false;
        future.join(); return true;
    }
    private static void contribute(ModuleEvidence.Plan plan) {
        var c = MinecraftClient.getInstance();
        Map<String, JsonObject> saved = new LinkedHashMap<>();
        Map<PlayerModelPart, Boolean> parts = new EnumMap<>(PlayerModelPart.class);
        Perspective[] perspective = {null}; Arm[] arm = {null}; boolean[] hud = {false};
        var fixture = new java.util.concurrent.atomic.AtomicReference<CompletableFuture<Void>>();

        plan.scene("600-model-local-skin-flat", List.of("3d-skins"), "native-local-player-with-marked-offline-skin",
                "Baseline: actual local player, third-person front; copied vanilla default skin with marked outer pixels, voxel module disabled", () -> {
                    for (String id : IDS) saved.put(id, PortableModuleRegistry.instance().find(id).save().deepCopy());
                    perspective[0] = c.options.getPerspective(); arm[0] = c.options.getMainArm().getValue(); hud[0] = c.options.hudHidden;
                    for (PlayerModelPart part : PlayerModelPart.values()) { parts.put(part, c.options.isPlayerModelPartEnabled(part)); c.options.setPlayerModelPart(part, true); }
                    begin("3D skins OFF: real local player, marked vanilla skin copy");
                    ModelModules.SKINS.settings.enabled = false; ModelModules.OVERLAY.setEnabled(false);
                    ModelModules.VISUALS.enabled(false); ModelModules.SHULKERS.settings.enabled = false;
                    c.options.getMainArm().setValue(Arm.RIGHT); c.options.setPerspective(Perspective.THIRD_PERSON_FRONT);
                    loadSkin(c);
                    fixture.set(EvidenceWorld.commands(c, List.of("gamemode survival @a", "tp @a 0.5 64 0.5 0 0", "item replace entity @a weapon.mainhand with minecraft:air",
                            "item replace entity @a weapon.offhand with minecraft:air", "item replace entity @a armor.head with minecraft:air",
                            "item replace entity @a armor.chest with minecraft:air", "item replace entity @a armor.legs with minecraft:air", "item replace entity @a armor.feet with minecraft:air")));
                }, () -> done(fixture.get()) && c.player.getEquippedStack(EquipmentSlot.CHEST).isEmpty() && c.player.getMainHandStack().isEmpty(),
                () -> plan.assertThat("model-skin-baseline-flat", skinVertices == 0 && c.options.getPerspective() == Perspective.THIRD_PERSON_FRONT,
                        "Native local player baseline; source default-skin rejection remains intact for normal textures"));

        plan.scene("601-model-local-skin-voxel", List.of("3d-skins"), "native-local-player-with-marked-offline-skin",
                "Actual local third-person skin feature emits voxel vertices from uploaded marked vanilla pixels; no network skin or original-pixel claim", () -> {
                    begin("3D skins ON: real local third-person voxel feature");
                    ModelModules.SKINS.settings.enabled = true; ModelModules.SKINS.settings.enableHat = true;
                    ModelModules.SKINS.settings.enableJacket = true;
                }, () -> count("local-skin-head") > 0 && skinVertices > 0,
                () -> plan.assertThat("model-local-skin-vertices", count("local-skin-head") > 0 && skinVertices > 0,
                        "Actual FeatureRenderer reached native VertexConsumer: " + skinVertices + " vertices"));

        plan.scene("610-model-held-sword", List.of("one-seven-visuals"), "server-seeded-item-native-held-transforms",
                "Server-provided diamond sword in the real right first-person hand; modern child deliberately enabled; actual transform matrix changes observed", () -> {
                    begin("1.7 visuals: server sword, native first-person transforms");
                    fixtureSkin = null; ModelModules.SKINS.settings.enabled = false;
                    c.options.setPerspective(Perspective.FIRST_PERSON);
                    ModelModules.VISUALS.enabled(true); ModelModules.VISUALS.modernItemsOptions.enabled(true);
                    ModelModules.VISUALS.modernItemsOptions.set("itemTransforms", true);
                    ModelModules.VISUALS.modernItemsOptions.set("firstPersonSword", true);
                    fixture.set(EvidenceWorld.commands(c, List.of("item replace entity @a weapon.mainhand with minecraft:diamond_sword")));
                }, () -> done(fixture.get()) && c.player.getMainHandStack().isOf(Items.DIAMOND_SWORD) && count("sword-transform") > 0,
                () -> plan.assertThat("model-native-sword-matrix", count("sword-transform") > 0, "Transformation.apply wrapper changed the actual held sword matrix"));

        plan.scene("611-model-held-bow", List.of("one-seven-visuals"), "server-seeded-item-native-held-transforms",
                "Server-provided bow and arrows, actual use key holds the native bow draw; transform observations come from the real item renderer", () -> {
                    begin("1.7 visuals: server bow, native use key and transform");
                    ModelModules.VISUALS.modernItemsOptions.set("firstPersonBow", true);
                    fixture.set(EvidenceWorld.commands(c, List.of("item replace entity @a weapon.mainhand with minecraft:bow", "item replace entity @a inventory.3 with minecraft:arrow 64")));
                }, () -> {
                    if (!done(fixture.get()) || !c.player.getMainHandStack().isOf(Items.BOW)) return false;
                    c.options.useKey.setPressed(true);
                    return c.player.isUsingItem() && count("bow-transform") > 0;
                }, () -> plan.assertThat("model-native-bow-matrix", c.player.isUsingItem() && count("bow-transform") > 0,
                        "Native bow use and a changed render matrix were both observed; no direct transform invocation by fixture"));

        plan.scene("620-model-overlay-armor-visible", List.of("overlay-mod"), "server-seeded-armor-native-player",
                "Baseline: real local third-person player wearing server-provided diamond armor, Overlay disabled", () -> {
                    begin("Overlay OFF: server armor visible on real local player");
                    c.options.setPerspective(Perspective.THIRD_PERSON_FRONT); ModelModules.VISUALS.enabled(false);
                    ModelModules.OVERLAY.setEnabled(false);
                    fixture.set(EvidenceWorld.commands(c, List.of("item replace entity @a armor.head with minecraft:diamond_helmet",
                            "item replace entity @a armor.chest with minecraft:diamond_chestplate", "item replace entity @a armor.legs with minecraft:diamond_leggings",
                            "item replace entity @a armor.feet with minecraft:diamond_boots", "item replace entity @a weapon.mainhand with minecraft:shield")));
                }, () -> done(fixture.get()) && c.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.DIAMOND_CHESTPLATE) && c.player.getMainHandStack().isOf(Items.SHIELD),
                () -> plan.assertThat("model-overlay-baseline", count("armor-hidden") == 0, "Disabled policy has not cancelled native armor draws"));

        plan.scene("621-model-overlay-armor-hidden", List.of("overlay-mod"), "server-seeded-armor-native-policy",
                "Overlay self-only armor toggles suppress actual ArmorFeatureRenderer calls for the real server-equipped local player", () -> {
                    begin("Overlay ON: native self armor draws suppressed");
                    var s = ModelModules.OVERLAY.settings;
                    s.hideHelmet.set(true); s.hideChest.set(true); s.hideLeggings.set(true); s.hideBoots.set(true); s.selfOnly.set(true);
                    ModelModules.OVERLAY.setEnabled(true);
                }, () -> count("armor-hidden") > 0,
                () -> plan.assertThat("model-overlay-native-armor-cancelled", count("armor-hidden") > 0,
                        "Native nonempty armor calls cancelled: " + count("armor-hidden")));

        plan.scene("622-model-overlay-shield-height", List.of("overlay-mod"), "server-seeded-shield-native-held-transform",
                "Overlay shield-height setting changes the native first-person shield item matrix on the real local player", () -> {
                    begin("Overlay: real first-person shield lowered to height 0.6");
                    c.options.setPerspective(Perspective.FIRST_PERSON); ModelModules.OVERLAY.settings.shieldHeight.set(0.6f);
                }, () -> c.player.getMainHandStack().isOf(Items.SHIELD) && count("shield-height-transform") > 0,
                () -> plan.assertThat("model-overlay-native-shield-offset", count("shield-height-transform") > 0,
                        "Native held shield matrix received the portable shieldHeight - 1 translation"));

        Screen[] shieldScreen = {null};
        plan.scene("630-model-native-shield-remote", List.of("shields"), "client-seeded-remote-native-player-and-server-item",
                "Client-only remote native player renders a copy of the server-provided shield; remote-only active tint passes through real shield vertices; no cosmetic mesh claim", () -> {
                    begin("Shields: client-only remote player, native held shield tint");
                    ModelModules.OVERLAY.setEnabled(false);
                    var defaults = dev.lunarmodules.modules.shields.Shields.Configuration.defaults();
                    ModelModules.SHIELDS.load(new dev.lunarmodules.modules.shields.Shields.Configuration(true, true, false, 0xff21e577, 0xffee3d54,
                            false, false, false, false, defaults.activeEffects(), defaults.inactiveEffects()));
                    remote = new OtherClientPlayerEntity(c.world, new GameProfile(UUID.fromString("9a187ef4-7c12-41b6-9bb7-700e889c0028"), "ModelFixture"));
                    remote.setId(-121428); remote.setPosition(c.player.getPos());
                    remote.equipStack(EquipmentSlot.MAINHAND, c.player.getMainHandStack().copy());
                    remote.setCurrentHand(Hand.MAIN_HAND);
                    c.world.addEntity(remote);
                    shieldScreen[0] = new ShieldScreen(); c.setScreen(shieldScreen[0]);
                }, () -> c.currentScreen == shieldScreen[0] && count("shield-colored-vertices") > 0,
                () -> plan.assertThat("model-native-shield-tinted", remote.getMainHandStack().isOf(Items.SHIELD) && count("shield-colored-vertices") > 0,
                        "Actual native remote held-shield vertex colors changed: " + count("shield-colored-vertices") + "; local-player tint exclusion retained"));

        Screen[] tooltipScreen = {null};
        plan.scene("640-model-component-shulker-tooltip", List.of("shulker-preview"), "server-seeded-container-component-native-tooltip",
                "Integrated server seeds a real shulker container component; native inventory tooltip is hovered by deterministic synthetic mouse coordinates", () -> {
                    begin("Shulker preview: server container component, native tooltip");
                    if (remote != null) { c.world.removeEntity(remote.getId(), Entity.RemovalReason.DISCARDED); remote = null; }
                    ModelModules.SHULKERS.settings.enabled = true; ModelModules.SHULKERS.settings.alwaysPreview = true;
                    ModelModules.SHULKERS.settings.coloredShulkerPreview = true; ModelModules.SHULKERS.onContainerEvent();
                    fixture.set(EvidenceWorld.commands(c, List.of("item replace entity @a hotbar.8 with minecraft:cyan_shulker_box[minecraft:container=[{slot:0,item:{id:\"minecraft:diamond\",count:16}},{slot:10,item:{id:\"minecraft:gold_ingot\",count:24}},{slot:26,item:{id:\"minecraft:apple\",count:8}}]]")));
                }, () -> {
                    if (!done(fixture.get())) return false;
                    var stack = c.player.getInventory().getStack(8);
                    if (!stack.isOf(Items.CYAN_SHULKER_BOX) || stack.get(DataComponentTypes.CONTAINER) == null) return false;
                    if (tooltipScreen[0] == null) { tooltipScreen[0] = new TooltipScreen(c); c.setScreen(tooltipScreen[0]); }
                    return c.currentScreen == tooltipScreen[0] && count("shulker-tooltip") > 0 && count("shulker-item") >= 3;
                }, () -> plan.assertThat("model-server-container-tooltip-painted", count("shulker-tooltip") > 0 && count("shulker-item") >= 3,
                        "Native tooltip cancellation follows actual background/title/item draws; three server component entries rendered"));

        plan.scene("649-model-fixture-cleanup", List.of(), "fixture-cleanup", "Restore model module codecs, skin parts, perspective and dominant hand", () -> {
            c.setScreen(null); EvidenceWorld.releaseInputs(c); label = null; fixtureSkin = null;
            if (remote != null) { c.world.removeEntity(remote.getId(), Entity.RemovalReason.DISCARDED); remote = null; }
            ModelModules.SKINS.onPlayerRemoved(SkinNative.key(SKIN)); c.getTextureManager().destroyTexture(SKIN);
            saved.forEach((id, payload) -> PortableModuleRegistry.instance().find(id).load(payload));
            parts.forEach(c.options::setPlayerModelPart);
            if (perspective[0] != null) c.options.setPerspective(perspective[0]);
            if (arm[0] != null) c.options.getMainArm().setValue(arm[0]); c.options.hudHidden = hud[0];
        }, () -> true, () -> plan.assertThat("model-fixture-state-restored",
                !active() && fixtureSkin == null && remote == null
                        && saved.entrySet().stream().allMatch(e -> e.getValue().equals(PortableModuleRegistry.instance().find(e.getKey()).save()))
                        && parts.entrySet().stream().allMatch(e -> c.options.isPlayerModelPartEnabled(e.getKey()) == e.getValue())
                        && c.options.getPerspective() == perspective[0] && c.options.getMainArm().getValue() == arm[0] && c.options.hudHidden == hud[0],
                "Model codecs, skin-part options, perspective, dominant hand and HUD restored; fixture skin override and remote removed"));
    }
    private static final class ShieldScreen extends Screen {
        ShieldScreen() { super(Text.literal("Native remote shield fixture")); }
        @Override public boolean shouldPause() { return false; }
        @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
            draw.fill(0, 0, width, height, 0xff202630);
            if (remote != null) InventoryScreen.drawEntity(draw, width / 2 - 100, 50, width / 2 + 100, height - 10,
                    Math.max(25, (height - 70) / 3), 0.0625f, width / 2f + 35, height / 2f - 15, remote);
            caption(draw, client);
        }
    }
    private static final class TooltipScreen extends InventoryScreen {
        TooltipScreen(MinecraftClient c) { super(c.player); }
        @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
            var slot = getScreenHandler().slots.stream().filter(s -> s.getStack().isOf(Items.CYAN_SHULKER_BOX)).findFirst().orElseThrow();
            int hoverX = x + slot.x + 8, hoverY = y + slot.y + 8;
            super.render(draw, hoverX, hoverY, delta);
            caption(draw, client);
        }
    }
}
