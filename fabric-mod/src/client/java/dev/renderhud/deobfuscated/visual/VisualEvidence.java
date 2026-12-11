package dev.renderhud.deobfuscated.visual;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.fov.Fov;
import dev.lunarmodules.modules.fog.Fog;
import dev.lunarmodules.modules.particlechanger.ParticleChanger;
import dev.lunarmodules.modules.particlechanger.ParticleType;
import dev.lunarmodules.modules.shinypots.ShinyPotsModule;
import dev.lunarmodules.modules.twoditems.TwoDimensionalItems;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CompletableFuture;

/** Opt-in local fixtures. Receipts are written by native render hooks, never by scene setup. */
public final class VisualEvidence {
    private static final boolean ACTIVE = ModuleEvidence.enabled();
    private static final List<String> IDS = List.of("fov", "fog", "weather-changer", "2d-items", "item-physics", "hit-color",
            "particle-changer", "mob-size", "block-outline", "glint-colorizer", "item-customizer", "shiny-pots");
    private static final String TAG = "renderhud_visual_evidence";
    private static final Map<String, Object> RECEIPTS = new HashMap<>();
    private static final Map<String, Integer> COUNTS = new HashMap<>();
    private static final Map<LivingEntityRenderState, LivingDraw> LIVING = new WeakHashMap<>();
    private static final Map<Particle, ParticleDraw> PARTICLES = new WeakHashMap<>();
    private static Set<String> observing = Set.of();
    private static Set<UUID> fixtures = Set.of();
    private static boolean installed;

    record FovDraw(float input, float output, int writes) {}
    record FogDraw(Fog.Type type, float oldEnd, float end, float red, float green, float blue) {}
    record WeatherDraw(int original, int color, String mode) {}
    record BillboardDraw(UUID entity, TwoDimensionalItems.RenderingOptions mode) {}
    record PhysicsDraw(int entity, double rotation) {}
    record CustomizerDraw(String item, float scale, String phase, float determinantRatio) {}
    record LivingDraw(UUID entity, boolean cow, float scale, float nativeScale, boolean hurt) {}
    record GlintDraw(int requested, int applied) {}
    record ParticleDraw(float red, float green, float blue, float alpha, float originalSize, float size) {}
    record ParticleSpawn(int requested, int created) {}
    record OutlineDraw(net.minecraft.util.math.BlockPos pos, float width, int vertices) {}
    record PotionDraw(ShinyPotsModule.GlintRequest request, int[] tints, String mode) {}

    private VisualEvidence() {}
    static void install() {
        if (!ACTIVE || installed) return;
        ModuleEvidence.register(plan -> new Scenes(plan, MinecraftClient.getInstance()).contribute());
        dev.renderhud.deobfuscated.postprocessing.world.WorldStyleEvidence.install();
        installed = true;
    }
    static void receipt(String id, Object value) {
        if (!ACTIVE || !observing.contains(id)) return;
        RECEIPTS.put(id, value); COUNTS.merge(id, 1, Integer::sum);
    }
    static boolean watches(String id) { return ACTIVE && observing.contains(id); }
    static boolean fixture(Entity entity) { return ACTIVE && fixtures.contains(entity.getUuid()); }
    static boolean seen(String id) { return COUNTS.getOrDefault(id, 0) > 0; }
    public static void overlay(int pixel) { if (watches("hit-color-texture")) receipt("hit-color-texture", pixel); }
    public static void weather(int original, int color, String mode) {
        if (watches("weather-changer")) receipt("weather-changer", new WeatherDraw(original, color, mode));
    }
    static void livingUpdated(Entity entity, LivingEntityRenderState state, float factor) {
        if (!watches("mob-size") && !watches("hit-color")) return;
        if (fixture(entity)) LIVING.put(state, new LivingDraw(entity.getUuid(), entity instanceof CowEntity, factor, state.baseScale, state.hurt));
        else LIVING.remove(state); // Vanilla reuses render-state instances for multiple cows.
    }
    public static void livingDraw(LivingEntityRenderState state) {
        var draw = ACTIVE ? LIVING.get(state) : null;
        if (draw == null || !draw.cow) return;
        receipt("mob-size", draw);
        if (state.hurt) receipt("hit-color", draw);
    }
    static void particleCustomized(Particle particle, ParticleType type, float originalSize, float size) {
        if (!watches("particle-changer") || type != ParticleType.END_ROD) return;
        var color = (ParticleColorAccess) particle;
        PARTICLES.put(particle, new ParticleDraw(color.renderhud$red(), color.renderhud$green(), color.renderhud$blue(),
                color.renderhud$alpha(), originalSize, size));
    }
    public static void particleDraw(Particle particle) {
        if (!watches("particle-changer")) return;
        var spawn = PARTICLES.get(particle);
        if (spawn == null || !(particle instanceof net.minecraft.client.particle.BillboardParticle billboard)) return;
        var color = (ParticleColorAccess) particle;
        // End rods begin their native target-color fade later in life. Observe a fresh painted particle.
        if (Scenes.near(color.renderhud$red(), spawn.red) && Scenes.near(color.renderhud$green(), spawn.green)
                && Scenes.near(color.renderhud$blue(), spawn.blue))
            receipt("particle-changer", new ParticleDraw(color.renderhud$red(), color.renderhud$green(), color.renderhud$blue(),
                    color.renderhud$alpha(), spawn.originalSize, billboard.getSize(0)));
    }
    public static void particleSpawn(ParticleType type, int requested, int created) {
        if (watches("particle-changer") && type == ParticleType.END_ROD)
            receipt("particle-changer-spawn", new ParticleSpawn(requested, created));
    }
    static void glintDraw(net.minecraft.client.render.RenderLayer original, int argb) {
        if (!watches("glint-colorizer")) return;
        if (original == net.minecraft.client.render.RenderLayer.getGlint() || original == net.minecraft.client.render.RenderLayer.getEntityGlint()
                || original == net.minecraft.client.render.RenderLayer.getGlintTranslucent() || original == net.minecraft.client.render.RenderLayer.getArmorEntityGlint()) {
            float[] color = com.mojang.blaze3d.systems.RenderSystem.getShaderColor();
            int applied = Math.round(color[3] * 255) << 24 | Math.round(color[0] * 255) << 16
                    | Math.round(color[1] * 255) << 8 | Math.round(color[2] * 255);
            receipt("glint-colorizer", new GlintDraw(argb, applied));
        }
    }

    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client;
        final Map<String, JsonObject> saved = new LinkedHashMap<>();
        final Map<ModuleBridge, Boolean> enabled = new LinkedHashMap<>();
        CompletableFuture<Void> commands;
        CompletableFuture<Map<UUID, String>> identities;
        CompletableFuture<Void> damage;
        CompletableFuture<Boolean> serverWeatherClear;
        Perspective perspective;
        ItemStack hotbar, potionInventory;
        int[] potionBaseline;
        PotionPixelComparison.Change bottleFrontPixels;
        int slot, ticks;
        float yaw, pitch;
        boolean hudHidden;

        Scenes(ModuleEvidence.Plan plan, MinecraftClient client) { this.plan = plan; this.client = client; }
        void contribute() {
            plan.scene("visual-camera-fov-fog", List.of("fov", "fog"), "server-seeded-world-native-camera",
                    "Real GameRenderer FOV and returned BackgroundRenderer fog; deliberate 95-degree camera and cyan dense fog", () -> {
                        begin("fov", "fog");
                        VisualModules.FOV.settings().set(Fov.Toggle.STATIC_FOV, true);
                        VisualModules.FOV.settings().set(Fov.Toggle.SMOOTH_FOV, false);
                        VisualModules.FOV.settings().set(Fov.Degrees.DEFAULT, 95);
                        VisualModules.FOG.settings().setDensity(Fog.DensityOption.RENDER_DISTANCE, 1.5f);
                        var color = VisualModules.FOG.settings().color(Fog.ColorOption.RENDER_DISTANCE);
                        color.setEnabled(true); color.setChroma(false); color.setArgb(0xff33ccee);
                    }, () -> ready() && seen("fov") && seen("fog"), () -> {
                        var fov = (FovDraw) RECEIPTS.get("fov"); var fog = (FogDraw) RECEIPTS.get("fog");
                        plan.assertThat("visual-fov-native-base", fov.writes > 0 && fov.output == 95,
                                "Native getFov local changed by recovered source: " + fov);
                        plan.assertThat("visual-fog-native-record", fog.type == Fog.Type.RENDER_DISTANCE && near(fog.end, fog.oldEnd * .5f)
                                && near(fog.green, 204f / 255) && near(fog.blue, 238f / 255), "Native applyFog result: " + fog);
                    });
            plan.scene("visual-weather-native-rain", List.of("weather-changer"), "server-clear-weather-native-precipitation-fixture",
                    "Integrated server stays clear while native WeatherRendering emits deliberately forced green rain vertices", () -> {
                        begin("weather-changer");
                        VisualModules.WEATHER.loadOptions(Map.of("weatherMode", "rain", "rainStrength", 1f,
                                "rainColor", Map.of("value", 0xff55dd88, "chroma", false)));
                        serverWeatherClear = commands.thenCompose(unused -> client.getServer().submit(() -> !client.getServer().getOverworld().isRaining()));
                    }, () -> ready() && serverWeatherClear.isDone() && seen("weather-changer"), () -> {
                        var draw = (WeatherDraw) RECEIPTS.get("weather-changer");
                        plan.assertThat("visual-weather-native-vertices", draw.mode.equals("RAIN") && (draw.color & 0xffffff) == 0x55dd88,
                                "Observed renderPieces vertex color: " + draw);
                        plan.assertThat("visual-weather-server-unchanged", serverWeatherClear.join() && !client.world.isRaining(),
                                "Integrated server and synchronized client weather remain clear while native precipitation vertices are painted");
                    });
            billboard(TwoDimensionalItems.RenderingOptions.SPRITE);
            billboard(TwoDimensionalItems.RenderingOptions.MODEL);
            plan.scene("visual-physics-customizer-glint", List.of("item-physics", "item-customizer", "glint-colorizer"),
                    "server-summoned-moving-item-and-held-stack-fixture",
                    "Real moving glint sword plus held sword: source physics tick/rotation, held and dropped transforms, native glint DRAW state", () -> {
                        begin("item-physics", "item-customizer", "glint-colorizer");
                        VisualModules.PHYSICS.setRotationSpeed(1.5f);
                        VisualModules.GLINT.settings().showGlint = true;
                        VisualModules.GLINT.settings().glintColor = new dev.lunarmodules.modules.glintcolorizer.ColorOption(0xff33ff66);
                        var custom = VisualItems.customizer(); custom.held.reset(); custom.held.enabled = true;
                        custom.held.global.right.scale = 1.5f; custom.held.global.right.xRotation = 25;
                        custom.dropped.enabled = true; custom.dropped.selectedItems.add("minecraft:diamond_sword");
                        custom.dropped.scales.put("minecraft:diamond_sword", 3f);
                        fixture(List.of("item replace entity @a hotbar.0 with minecraft:diamond_sword[minecraft:enchantment_glint_override=true]",
                                "summon minecraft:item -1 65 4 {Item:{id:\"minecraft:diamond_sword\",count:1,components:{\"minecraft:enchantment_glint_override\":true}},NoGravity:1b,PickupDelay:32767s,Motion:[0.01d,0.02d,0d],Tags:[\"" + TAG + "\"]}"));
                    }, () -> ready() && seen("item-physics") && seen("item-customizer-held") && seen("item-customizer-dropped") && seen("glint-colorizer")
                            && ((PhysicsDraw) RECEIPTS.get("item-physics")).rotation > 0, () -> {
                        var physics = (PhysicsDraw) RECEIPTS.get("item-physics");
                        var entity = client.world.getEntityById(physics.entity);
                        plan.assertThat("visual-physics-native-tick-rotation", VisualModules.PHYSICS.rotation(physics.entity).orElseThrow().current() > 0
                                && entity instanceof ItemEntity && fixtureEntity(entity.getUuid()) == entity,
                                "Tagged server item, live source tick state and actual matrix rotation: " + physics);
                        var held = (CustomizerDraw) RECEIPTS.get("item-customizer-held");
                        var dropped = (CustomizerDraw) RECEIPTS.get("item-customizer-dropped");
                        plan.assertThat("visual-customizer-native-transforms", held.scale == 1.5f && dropped.scale == 3
                                && held.item.equals("minecraft:diamond_sword") && dropped.item.equals(held.item)
                                && near(held.determinantRatio, 3.375f) && near(dropped.determinantRatio, 27f)
                                && client.player.getMainHandStack().isOf(Items.DIAMOND_SWORD),
                                "Native held/dropped matrix consumers: " + held + "; " + dropped);
                        var glint = (GlintDraw) RECEIPTS.get("glint-colorizer");
                        plan.assertThat("visual-glint-deferred-draw", glint.requested == 0xff33ff66 && glint.applied == glint.requested,
                                "Native glint RenderLayer draw callback applied source ARGB; vertex color was not substituted");
                    });
            plan.scene("visual-cow-size-hurt-tint", List.of("mob-size", "hit-color"), "server-summoned-and-damaged-cow-fixture",
                    "Real server cow rendered at half scale with synchronized repeated small damage; custom native damage-overlay pixels", () -> {
                        begin("mob-size", "hit-color");
                        VisualMobs.policy().settings.playerSizeSkyblockOnly = false;
                        var option = VisualMobs.policy().eligibleRegistry().get("cow");
                        if (option == null) throw new IllegalStateException("Native cow class unavailable");
                        VisualMobs.policy().mobOption(option).set(.5f);
                        VisualModules.HIT_COLOR.settings.hitArmorColor = 0x9933ff66;
                        VisualModules.HIT_COLOR.settings.chroma = false; damage = null;
                        fixture(List.of("summon minecraft:cow 0.5 64 4.5 {NoAI:1b,Silent:1b,Tags:[\"" + TAG + "\"]}"));
                    }, this::cowReady, () -> {
                        var draw = (LivingDraw) RECEIPTS.get("mob-size"); var hurt = (LivingDraw) RECEIPTS.get("hit-color");
                        plan.assertThat("visual-cow-native-model-scale", fixtureEntity(draw.entity) instanceof CowEntity && draw.scale == .5f && draw.nativeScale == .5f,
                                "LivingEntityRenderer consumed source factor: " + draw);
                        plan.assertThat("visual-hurt-cow-native-overlay", hurt.hurt && fixtureEntity(hurt.entity) instanceof CowEntity
                                && RECEIPTS.get("hit-color-texture").equals(0x6633ff66),
                                "Server damage reached native living renderer and uploaded inverted-alpha damage texture; no client hurt flag injection");
                    });
            plan.scene("visual-particles-world-painter", List.of("particle-changer"), "server-particle-packets-local-fixture",
                    "Actual server end-rod particle packets, source recolor/2x scale/2x count, normal BillboardParticle world painter", () -> {
                        begin("particle-changer");
                        var policy = VisualParticles.policy(); policy.settings().hideAllParticles = false;
                        var settings = policy.child(ParticleType.END_ROD).settings(); settings.enabled = true; settings.hideParticle = false;
                        settings.overlayColor = true; settings.colorMode = ParticleChanger.ColorMode.RECOLOR;
                        settings.color = new dev.lunarmodules.modules.particlechanger.ColorOption(0xff33ff66);
                        settings.scale = 2; settings.particleMultiplier = 2;
                    }, () -> {
                        if (!ready()) return false;
                        if (ticks++ % 8 == 0) EvidenceWorld.commands(client, List.of("particle minecraft:end_rod 0.5 65.5 3.5 0.8 0.3 0.2 0.001 12 force @a"));
                        return seen("particle-changer") && seen("particle-changer-spawn");
                    }, () -> {
                        var draw = (ParticleDraw) RECEIPTS.get("particle-changer");
                        plan.assertThat("visual-particle-native-color-scale-render", near(draw.red, .2f) && near(draw.green, 1f) && near(draw.blue, .4f)
                                && near(draw.size, draw.originalSize * 2) && draw.originalSize > 0,
                                "Native particle customization followed by actual world BillboardParticle.render: " + draw);
                        var spawn = (ParticleSpawn) RECEIPTS.get("particle-changer-spawn");
                        // Recovered nextFloat() <= fraction includes the rare exact-zero draw at an integer multiplier.
                        plan.assertThat("visual-particle-native-multiplier", spawn.requested >= 2 && spawn.requested <= 3 && spawn.created == spawn.requested,
                                "Native ParticleManager created and enqueued particles for one server packet spawn: " + spawn);
                    });
            plan.scene("visual-block-outline-world-painter", List.of("block-outline"), "server-block-fixture-native-raycast",
                    "Native crosshair targets server stone; recovered outline and overlay geometry emit real world line/quad buffers", () -> {
                        begin("block-outline");
                        var settings = VisualModules.OUTLINE.settings; settings.blockOutline = true; settings.blockOverlay = true;
                        settings.blockOutlineSide = false; settings.blockOutlineWidth(5);
                        settings.blockOutlineColor.argb = 0xffffcc33; settings.blockOutlineColor.chroma = false;
                        settings.blockOverlayColor.argb = 0x6633ccff; settings.blockOverlayColor.chroma = false;
                        fixture(List.of("setblock 0 64 3 minecraft:stone", "tp @a 0.5 64 0.5 0 23"));
                    }, () -> ready() && client.crosshairTarget instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK
                            && hit.getBlockPos().equals(new net.minecraft.util.math.BlockPos(0, 64, 3)) && seen("block-outline"), () -> {
                        var draw = (OutlineDraw) RECEIPTS.get("block-outline");
                        plan.assertThat("visual-outline-native-geometry", draw.vertices >= 24 && draw.width == 5
                                && draw.pos.equals(new net.minecraft.util.math.BlockPos(0, 64, 3)), "Recovered geometry reached native line/quad consumers and draw(): " + draw);
                    });
            potionDisabled("hotbar-disabled", false);
            potion("hotbar-square-front", ShinyPotsModule.GlintShape.SQUARE, false, false, false, false, "minecraft:potion");
            potion("hotbar-colored-front", ShinyPotsModule.GlintShape.SQUARE, false, false, false, true, "minecraft:splash_potion");
            potionDisabled("inventory-disabled", true);
            potion("square-front", ShinyPotsModule.GlintShape.SQUARE, false, false, true, true, "minecraft:potion");
            potion("bottle-front", ShinyPotsModule.GlintShape.BOTTLE, false, false, true, true, "minecraft:lingering_potion");
            potion("square-behind", ShinyPotsModule.GlintShape.SQUARE, true, false, true, true, "minecraft:potion");
            potion("bottle-behind", ShinyPotsModule.GlintShape.BOTTLE, true, false, true, true, "minecraft:lingering_potion");
            potion("entire-slot", ShinyPotsModule.GlintShape.BOTTLE, false, true, true, true, "minecraft:potion");
            plan.scene("visual-fixture-cleanup", List.of(), "visual-local-fixture-cleanup",
                    "Remove tagged visual entities/target block, restore original module settings, camera and held stack", this::cleanup,
                    () -> completed(commands) && ItemStack.areEqual(client.player.getInventory().getStack(0), hotbar)
                            && ItemStack.areEqual(client.player.getInventory().getStack(9), potionInventory), () -> {
                        plan.assertThat("visual-fixtures-restored", IDS.stream().allMatch(id -> bridge(id).save().equals(saved.get(id))),
                                "All twelve visual source settings restored; fixture preferences were not saved");
                    });
        }
        void billboard(TwoDimensionalItems.RenderingOptions mode) {
            plan.scene("visual-billboard-" + mode.id(), List.of("2d-items"), "server-summoned-native-dropped-item-fixture",
                    "Native dropped diamond icon, camera-facing " + mode + " compositor; vanilla label/superclass path retained", () -> {
                        begin("2d-items"); VisualTwoDimensional.policy().renderingOptions(mode);
                        fixture(List.of("summon minecraft:item 0.5 65 3.5 {Item:{id:\"minecraft:diamond\",count:16},NoGravity:1b,PickupDelay:32767s,Tags:[\"" + TAG + "\"]}"));
                    }, () -> ready() && seen("2d-items"), () -> {
                        var draw = (BillboardDraw) RECEIPTS.get("2d-items");
                        plan.assertThat("visual-billboard-" + mode.id() + "-native-render", draw.mode == mode && fixtureEntity(draw.entity) instanceof ItemEntity item
                                && item.getStack().isOf(Items.DIAMOND) && !VisualModules.PHYSICS.save().enabled(),
                                "Native item renderer invoked real " + mode + " geometry: " + draw);
                    });
        }
        void potionDisabled(String name, boolean inventory) {
            plan.scene("visual-potion-" + name, List.of("shiny-pots"), "server-potion-stack-native-disabled-baseline",
                    "Shiny Pots disabled: actual vanilla " + (inventory ? "handled inventory" : "in-game hotbar") + " healing potion baseline", () -> {
                        begin("shiny-pots"); VisualModules.SHINY_POTS.settings.enabled = false;
                        potionFixture("minecraft:potion");
                    }, () -> potionReady(inventory, "minecraft:potion") && ++ticks >= 6, () -> {
                        plan.assertThat("visual-potion-" + name + "-no-compositor", !seen("shiny-pots"),
                                "A synchronized potion is visible while the disabled module leaves the native item path in control");
                    });
        }
        void potion(String name, ShinyPotsModule.GlintShape shape, boolean behind, boolean entireSlot,
                    boolean inventory, boolean colored, String item) {
            plan.scene("visual-potion-" + name, List.of("shiny-pots"), "server-potion-stack-native-framebuffer-comparison",
                    "Real server healing potion in " + (inventory ? "vanilla handled inventory" : "in-game hotbar")
                            + "; disabled/enabled slot pixel comparison and " + name + " GPU composition", () -> {
                        begin("shiny-pots"); var settings = VisualModules.SHINY_POTS.settings;
                        settings.enabled = false; settings.coloredPotions = colored; settings.glintShape = shape;
                        settings.renderGlintBehindPotion = behind; settings.renderEntireSlot = entireSlot;
                        potionBaseline = null; bottleFrontPixels = null; potionFixture(item);
                    }, () -> {
                        if (!potionReady(inventory, item) || ++ticks < 6) return false;
                        if (potionBaseline == null) {
                            potionBaseline = potionPixels(inventory);
                            VisualModules.SHINY_POTS.settings.enabled = true;
                            // Measure the identical native bottle in front first so a covered
                            // behind pass cannot pass without a proven visible counterpart.
                            if (behind && shape == ShinyPotsModule.GlintShape.BOTTLE && !entireSlot)
                                VisualModules.SHINY_POTS.settings.renderGlintBehindPotion = false;
                            RECEIPTS.remove("shiny-pots"); COUNTS.remove("shiny-pots"); ticks = 0;
                            return false;
                        }
                        if (behind && shape == ShinyPotsModule.GlintShape.BOTTLE && !entireSlot && bottleFrontPixels == null) {
                            if (!seen("shiny-pots")) return false;
                            bottleFrontPixels = PotionPixelComparison.compare(potionBaseline, potionPixels(inventory));
                            VisualModules.SHINY_POTS.settings.renderGlintBehindPotion = true;
                            RECEIPTS.remove("shiny-pots"); COUNTS.remove("shiny-pots"); ticks = 0;
                            return false;
                        }
                        return seen("shiny-pots") && ((PotionDraw) RECEIPTS.get("shiny-pots")).mode.equals("GUI");
                    }, () -> {
                        var draw = (PotionDraw) RECEIPTS.get("shiny-pots");
                        plan.assertThat("visual-potion-" + name + "-native-layer-pass", draw.mode.equals("GUI") && draw.request.shape() == shape
                                && draw.request.renderBehindPotion() == behind && draw.request.entireSlot() == entireSlot,
                                "Native layer redirect completed ordered base/glint draw passes: " + draw.request);
                        plan.assertThat("visual-potion-" + name + "-version28-tints", draw.request.color() == (colored
                                        ? (draw.tints.length == 0 ? 0 : draw.tints[0]) : ShinyPotsModule.DEFAULT_COLOR),
                                 "Recovered request(int[]) used actual LayerRenderState tints: " + java.util.Arrays.toString(draw.tints));
                        var pixels = PotionPixelComparison.compare(potionBaseline, potionPixels(inventory));
                        if (behind && shape == ShinyPotsModule.GlintShape.BOTTLE && !entireSlot) {
                            // An opaque bottle legitimately covers a silhouette drawn behind it. This
                            // case proves occlusion relative to its visible front pass, not visibility.
                            plan.assertThat("visual-potion-" + name + "-pixel-occlusion", bottleFrontPixels != null
                                            && bottleFrontPixels.visible() && pixels.icon() < bottleFrontPixels.icon()
                                            && pixels.corners() == 0 && pixels.border() == 0,
                                    "Actual framebuffer: bottle front=" + bottleFrontPixels + "; behind=" + pixels);
                        } else {
                            plan.assertThat("visual-potion-" + name + "-visible-pixels", pixels.visible(),
                                    "Actual disabled/enabled native slot framebuffer difference: " + pixels);
                            plan.assertThat("visual-potion-" + name + "-visible-color", colored
                                            ? pixels.redGain() > pixels.greenGain() && pixels.redGain() > pixels.blueGain()
                                            : pixels.blueGain() > pixels.greenGain(),
                                    "Actual channel gains must agree with the source healing/default color: " + pixels);
                            if (entireSlot) plan.assertThat("visual-potion-" + name + "-18px-border", pixels.border() >= 8,
                                    "Entire-slot mode changes actual pixels in the one-pixel slot border: " + pixels);
                            else if (shape == ShinyPotsModule.GlintShape.BOTTLE) {
                                plan.assertThat("visual-potion-" + name + "-bottle-mask", pixels.corners() == 0 && pixels.border() == 0,
                                        "Bottle glint changes the native silhouette but leaves transparent corners and slot border unchanged: " + pixels);
                                bottleFrontPixels = pixels;
                            } else plan.assertThat("visual-potion-" + name + "-square-corners", pixels.corners() >= 4 && pixels.border() == 0,
                                    "Square glint visibly fills transparent icon corners without extending into the slot border: " + pixels);
                        }
                    });
        }
        void potionFixture(String item) {
            fixture(List.of("item replace entity @a hotbar.0 with " + item + "[minecraft:potion_contents={potion:\"minecraft:healing\"}]",
                    "item replace entity @a inventory.0 with " + item + "[minecraft:potion_contents={potion:\"minecraft:healing\"}]"));
        }
        boolean potionReady(boolean inventory, String item) {
            if (!completed(commands)) return false;
            var expected = net.minecraft.registry.Registries.ITEM.get(net.minecraft.util.Identifier.of(item));
            if (!client.player.getInventory().getStack(0).isOf(expected) || !client.player.getInventory().getStack(9).isOf(expected)) return false;
            if (inventory && !(client.currentScreen instanceof InventoryScreen)) {
                client.setScreen(new InventoryScreen(client.player)); ticks = 0; return false;
            }
            return inventory || client.currentScreen == null;
        }
        int[] potionPixels(boolean inventory) {
            int x, y;
            if (inventory) {
                var access = (dev.renderhud.inventorypack.inventory.mixin.HandledScreenAccessor) client.currentScreen;
                var screen = (InventoryScreen) client.currentScreen;
                var target = screen.getScreenHandler().slots.stream().filter(candidate -> candidate.inventory == client.player.getInventory()
                        && candidate.getIndex() == 9).findFirst().orElseThrow();
                x = access.inventorypack$getX() + target.x; y = access.inventorypack$getY() + target.y;
            } else {
                x = client.getWindow().getScaledWidth() / 2 - 88;
                y = client.getWindow().getScaledHeight() - 19;
            }
            try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
                double scaleX = (double) image.getWidth() / client.getWindow().getScaledWidth();
                double scaleY = (double) image.getHeight() / client.getWindow().getScaledHeight();
                int[] out = new int[PotionPixelComparison.SIZE * PotionPixelComparison.SIZE];
                for (int row = 0; row < PotionPixelComparison.SIZE; row++) for (int column = 0; column < PotionPixelComparison.SIZE; column++)
                    out[row * PotionPixelComparison.SIZE + column] = image.getColorArgb((int) ((x + column - .5) * scaleX),
                            (int) ((y + row - .5) * scaleY));
                return out;
            }
        }
        void begin(String... modules) {
            if (client.player == null || client.world == null || !client.isInSingleplayer() || client.getServer() == null)
                throw new IllegalStateException("Visual evidence requires the dedicated integrated fixture world");
            if (saved.isEmpty()) {
                IDS.forEach(id -> saved.put(id, bridge(id).save().deepCopy()));
                PortableModuleRegistry.instance().entries().forEach(b -> enabled.put(b, b.enabled()));
                hotbar = client.player.getInventory().getStack(0).copy(); potionInventory = client.player.getInventory().getStack(9).copy();
                slot = client.player.getInventory().selectedSlot;
                perspective = client.options.getPerspective(); yaw = client.player.getYaw(); pitch = client.player.getPitch(); hudHidden = client.options.hudHidden;
            }
            for (var bridge : PortableModuleRegistry.instance().entries()) bridge.enabled(List.of(modules).contains(bridge.id()));
            observing = new java.util.HashSet<>(List.of(modules));
            if (observing.contains("item-customizer")) { observing.add("item-customizer-held"); observing.add("item-customizer-dropped"); }
            if (observing.contains("hit-color")) observing.add("hit-color-texture");
            if (observing.contains("particle-changer")) observing.add("particle-changer-spawn");
            fixtures = Set.of();
            RECEIPTS.clear(); COUNTS.clear(); LIVING.clear(); PARTICLES.clear(); ticks = 0;
            client.setScreen(null); client.options.hudHidden = false; client.options.setPerspective(Perspective.FIRST_PERSON);
            client.player.getInventory().selectedSlot = 0; client.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(0));
            fixture(List.of("kill @e[tag=" + TAG + "]", "setblock 0 64 3 minecraft:air", "weather clear", "time set 6000",
                    "effect clear @a", "tp @a 0.5 64 0.5 0 2"));
        }
        void fixture(List<String> values) {
            commands = commands == null ? EvidenceWorld.commands(client, values)
                    : commands.thenCompose(unused -> EvidenceWorld.commands(client, values));
            identities = commands.thenCompose(unused -> client.getServer().submit(() -> {
                Map<UUID, String> out = new HashMap<>();
                for (var entity : client.getServer().getOverworld().iterateEntities()) if (entity.getCommandTags().contains(TAG)) out.put(entity.getUuid(), entity.getType().toString());
                return out;
            }));
        }
        boolean ready() {
            if (!completed(commands) || identities == null || !identities.isDone() || client.player == null || client.world == null || client.currentScreen != null) return false;
            fixtures = Set.copyOf(identities.join().keySet());
            return true;
        }
        Entity fixtureEntity(UUID id) {
            if (identities == null || !identities.isDone() || !identities.join().containsKey(id)) return null;
            for (var entity : client.world.getEntities()) if (entity.getUuid().equals(id) && !entity.isRemoved()) return entity;
            return null;
        }
        boolean cowReady() {
            if (!ready()) return false;
            if (ticks++ % 6 == 0 && (damage == null || damage.isDone())) damage = client.getServer().submit(() -> {
                var world = client.getServer().getOverworld();
                for (var entity : world.iterateEntities()) if (entity instanceof CowEntity cow && cow.getCommandTags().contains(TAG)) {
                    cow.setHealth(cow.getMaxHealth()); cow.timeUntilRegen = 0; cow.damage(world, cow.getDamageSources().generic(), .25f);
                }
            });
            return seen("mob-size") && seen("hit-color") && seen("hit-color-texture");
        }
        void cleanup() {
            observing = Set.of(); fixtures = Set.of(); client.setScreen(null);
            commands = EvidenceWorld.commands(client, List.of("kill @e[tag=" + TAG + "]", "setblock 0 64 3 minecraft:air", "tp @a 0.5 64 0.5 " + yaw + " " + pitch));
            var id = client.player.getUuid(); commands = commands.thenCompose(unused -> client.getServer().submit(() -> {
                var player = client.getServer().getPlayerManager().getPlayer(id);
                if (player == null) throw new IllegalStateException("Visual fixture player disconnected");
                player.getInventory().setStack(0, hotbar.copy()); player.getInventory().setStack(9, potionInventory.copy());
                player.currentScreenHandler.sendContentUpdates();
            }));
            IDS.forEach(key -> bridge(key).load(saved.get(key).deepCopy()));
            enabled.forEach(ModuleBridge::enabled);
            client.options.setPerspective(perspective); client.options.hudHidden = hudHidden;
            client.player.getInventory().selectedSlot = slot; client.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(slot));
            LIVING.clear(); PARTICLES.clear();
        }
        static ModuleBridge bridge(String id) { return java.util.Objects.requireNonNull(PortableModuleRegistry.instance().find(id), id); }
        static boolean completed(CompletableFuture<Void> future) { if (future == null || !future.isDone()) return false; future.join(); return true; }
        static boolean near(float a, float b) { return Math.abs(a - b) < .0001f; }
    }
}
