package dev.renderhud.deobfuscated.model;

import dev.lunarmodules.modules.threedskins.SkinDataCache;
import dev.lunarmodules.modules.threedskins.SkinImage;
import dev.lunarmodules.modules.threedskins.ThreeDSkinsModule;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.block.AbstractSkullBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.item.BlockItem;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static dev.lunarmodules.modules.threedskins.ThreeDSkinsModule.BodyPart;

public final class SkinNative {
    private static Object world;
    private static final Map<UUID, SkinDataCache.TextureKey> players = new HashMap<>();
    private SkinNative() {}

    public static SkinDataCache.Texture texture(SkinDataCache.TextureKey key) {
        var texture = MinecraftClient.getInstance().getTextureManager().getTexture(Identifier.of(key.value()));
        if (texture instanceof NativeImageBackedTexture backed && backed.getImage() != null) {
            var image = backed.getImage();
            // Copy pixels while the borrowed native image belongs to TextureManager. Never close it.
            return new SkinDataCache.NativeImageTexture(SkinImage.argb(image.getWidth(), image.getHeight(), image.copyPixelsArgb()));
        }
        return null; // Not uploaded yet. A later feature pass retries without caching a failed placeholder.
    }

    public static void install() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerEntityRenderer player) helper.register(new Feature(player));
        });
    }

    public static void tick(MinecraftClient client) {
        if (client.world != world) {
            world = client.world;
            ModelModules.SKINS.onWorldTransition(key(client.player == null ? DefaultSkinHelper.getTexture() : client.player.getSkinTextures().texture()));
            players.clear();
        }
        if (client.world == null) return;
        Set<UUID> present = new HashSet<>();
        for (AbstractClientPlayerEntity p : client.world.getPlayers()) {
            present.add(p.getUuid()); players.put(p.getUuid(), key(p.getSkinTextures().texture()));
        }
        players.entrySet().removeIf(e -> { if (present.contains(e.getKey())) return false; ModelModules.SKINS.onPlayerRemoved(e.getValue()); return true; });
    }

    public static void disconnected() { world = null; players.clear(); ModelModules.SKINS.onWorldTransition(key(DefaultSkinHelper.getTexture())); }
    public static SkinDataCache.TextureKey key(Identifier id) { return new SkinDataCache.TextureKey(id.toString()); }
    private static boolean uploaded(Identifier id) {
        return MinecraftClient.getInstance().getTextureManager().getTexture(id) instanceof NativeImageBackedTexture texture && texture.getImage() != null;
    }
    private static ThreeDSkinsModule.Vec3 vec(Vec3d p) { return new ThreeDSkinsModule.Vec3(p.x, p.y, p.z); }
    public static ThreeDSkinsModule.LocalPlayer local() {
        var p = MinecraftClient.getInstance().player; return p == null ? null : new ThreeDSkinsModule.LocalPlayer(p.getUuid(), vec(p.getPos()));
    }
    public static AbstractClientPlayerEntity player(PlayerEntityRenderState state) {
        var c = MinecraftClient.getInstance();
        return c.world != null && c.world.getEntityById(state.id) instanceof AbstractClientPlayerEntity p ? p : null;
    }
    public static ThreeDSkinsModule.Player player(AbstractClientPlayerEntity p) {
        var c = MinecraftClient.getInstance(); var skin = p.getSkinTextures();
        Set<BodyPart> visible = EnumSet.noneOf(BodyPart.class);
        if (p.isPartVisible(PlayerModelPart.HAT)) visible.add(BodyPart.HEAD);
        if (p.isPartVisible(PlayerModelPart.JACKET)) visible.add(BodyPart.TORSO);
        if (p.isPartVisible(PlayerModelPart.LEFT_SLEEVE)) visible.add(BodyPart.LEFT_ARM);
        if (p.isPartVisible(PlayerModelPart.RIGHT_SLEEVE)) visible.add(BodyPart.RIGHT_ARM);
        if (p.isPartVisible(PlayerModelPart.LEFT_PANTS_LEG)) visible.add(BodyPart.LEFT_LEG);
        if (p.isPartVisible(PlayerModelPart.RIGHT_PANTS_LEG)) visible.add(BodyPart.RIGHT_LEG);
        boolean skull = p.getEquippedStack(EquipmentSlot.HEAD).getItem() instanceof BlockItem b && b.getBlock() instanceof AbstractSkullBlock;
        boolean hideHelmet = ModelModules.OVERLAY.hideArmor(dev.lunarmodules.modules.overlaymod.OverlayMod.Armor.HELMET,
                new dev.lunarmodules.modules.overlaymod.OverlayMod.Wearer(true, p == c.player));
        return new ThreeDSkinsModule.Player(p.getUuid(), key(skin.texture()), uploaded(skin.texture()),
                skin.texture().equals(DefaultSkinHelper.getSkinTextures(p.getUuid()).texture()), true, p.isInvisible(), false, false,
                c.getCameraEntity() != null, c.getCameraEntity() == null ? 0 : p.squaredDistanceTo(c.getCameraEntity()), vec(p.getPos()),
                visible, p.isInSneakingPose(), (p.hurtTime > 0 || p.deathTime > 0) && !ModelModules.OVERLAY.disableDamageOverlay(), skull, false, hideHelmet);
    }
    private static boolean slim(AbstractClientPlayerEntity p) { return p.getSkinTextures().model() == SkinTextures.Model.SLIM; }
    public static ThreeDSkinsModule.PlayerModel model(PlayerEntityModel m, boolean slim) {
        return new ThreeDSkinsModule.PlayerModel() {
            public boolean slim() { return slim; }
            public ThreeDSkinsModule.NativePart part(BodyPart p) { return NativeMatrices.part(switch (p) {
                case HEAD -> m.head; case TORSO -> m.body; case LEFT_ARM -> m.leftArm; case RIGHT_ARM -> m.rightArm;
                case LEFT_LEG -> m.leftLeg; case RIGHT_LEG -> m.rightLeg;
            }); }
        };
    }
    /** Hide only layers for which the native texture has yielded a replacement mesh. */
    public static void replaceLayers(PlayerEntityModel m, PlayerEntityRenderState state) {
        var nativePlayer = player(state); if (nativePlayer == null) return;
        var p = player(nativePlayer); var owner = ModelModules.SKINS;
        if (!owner.shouldRender(p, local())) return;
        if (owner.head(p).isPresent() && (!p.wearingSkull() || p.helmetHiddenByOtherModule())) m.hat.visible = false;
        if (owner.body(p, slim(nativePlayer)).isEmpty()) return;
        if (owner.settings.enableJacket) m.jacket.visible = false;
        if (owner.settings.enableLeftSleeve) m.leftSleeve.visible = false;
        if (owner.settings.enableRightSleeve) m.rightSleeve.visible = false;
        if (owner.settings.enableLeftPants) m.leftPants.visible = false;
        if (owner.settings.enableRightPants) m.rightPants.visible = false;
    }
    public static boolean firstPersonReady(boolean left, boolean sleeve) {
        var p = MinecraftClient.getInstance().player; var o = ModelModules.SKINS;
        return p != null && sleeve && o.settings.enabled && (left ? o.settings.enableLeftSleeve : o.settings.enableRightSleeve)
                && o.body(player(p), slim(p)).isPresent();
    }
    public static void firstPerson(PlayerEntityModel model, ModelPart arm, boolean sleeve, MatrixStack stack, VertexConsumerProvider buffers, int light, Identifier texture) {
        var p = MinecraftClient.getInstance().player; if (p == null) return;
        boolean left = arm == model.leftArm;
        if (!firstPersonReady(left, sleeve)) return;
        ModelModules.SKINS.renderFirstPersonModern(ModelModules.VERSION, NativeMatrices.part(arm), false, player(p), slim(p), left,
                new NativeMatrices(stack), NativeMatrices.sink(buffers.getBuffer(RenderLayer.getEntityTranslucent(texture))), null, light);
    }
    private static final class Feature extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
        Feature(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) { super(context); }
        public void render(MatrixStack stack, VertexConsumerProvider buffers, int light, PlayerEntityRenderState state, float yaw, float pitch) {
            var p = player(state); if (p == null) return;
            var input = player(p); var model = model(getContextModel(), slim(p));
            var sink = NativeMatrices.sink(buffers.getBuffer(RenderLayer.getEntityTranslucent(p.getSkinTextures().texture())));
            stack.push();
            try {
                if (ModelModules.SKINS.renderHeadModern(input, local(), model, new NativeMatrices(stack), sink, light) && p == MinecraftClient.getInstance().player)
                    ModelEvidence.observe("local-skin-head");
            }
            finally { stack.pop(); }
            ModelModules.SKINS.renderBodyModern(input, local(), model, new NativeMatrices(stack), sink, light);
        }
    }
}
