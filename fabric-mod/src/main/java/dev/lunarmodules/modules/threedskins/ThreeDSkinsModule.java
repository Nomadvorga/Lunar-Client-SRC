package dev.lunarmodules.modules.threedskins;

import dev.lunarmodules.modules.threedskins.SkinDataCache.TextureKey;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;

/** C_03402 and every feature/first-person/skull helper. Native mesh construction is unnecessary. */
public final class ThreeDSkinsModule {
    public static final String ID = "3D_SKINS";
    public final SkinSettings settings = new SkinSettings();
    private final SkinDataCache<MeshPart> heads;
    private final SkinDataCache<MeshPart[]> bodies;
    private final SkinDataCache<Boolean> hats;
    private final Consumer<Exception> meshErrors;
    private final WeakHashMap<SkullBlock, Profile> blockProfiles = new WeakHashMap<>();
    private final WeakHashMap<SkullItem, Profile> itemProfiles = new WeakHashMap<>();
    private boolean skullRenderPending;

    public ThreeDSkinsModule(SkinDataCache.Textures textures, int version,
                             Consumer<Exception> meshErrors, Consumer<ExecutionException> futureErrors) {
        this.meshErrors = Objects.requireNonNull(meshErrors);
        heads = new SkinDataCache<>(textures, version, futureErrors);
        bodies = new SkinDataCache<>(textures, version, futureErrors);
        hats = new SkinDataCache<>(textures, version, futureErrors);
    }
    public enum BodyPart { HEAD, TORSO, LEFT_ARM, RIGHT_ARM, LEFT_LEG, RIGHT_LEG }
    public record Vec3(double x, double y, double z) {
        double distanceSquared(Vec3 other) {
            double dx = x - other.x, dy = y - other.y, dz = z - other.z;
            return dx * dx + dy * dy + dz * dz;
        }
    }
    public record Player(UUID id, TextureKey skin, boolean uploaded, boolean equalsLocalDefault,
                         boolean suitsEmpty, boolean invisible, boolean dummySelf, boolean emoting,
                         boolean cameraExists, double distanceToCameraSquared, Vec3 position,
                         Set<BodyPart> visibleSkinParts, boolean crouching, boolean redOverlay,
                         boolean wearingSkull, boolean helmetHiddenByLimb, boolean helmetHiddenByOtherModule) {
        public Player { visibleSkinParts = Set.copyOf(visibleSkinParts); }
    }
    public record LocalPlayer(UUID id, Vec3 position) {}
    public interface NativePart {
        boolean visible();
        MeshPart.PartPose pose();
        /** C_00478.bridge$translateAndRotate; version-specific vanilla model transform. */
        void translateAndRotate(MeshPart.PoseStack stack);
    }
    public interface PlayerModel {
        boolean slim();
        NativePart part(BodyPart part);
    }

    /** C_03402.shouldRender. enableHat deliberately gates the body layers as well. */
    public boolean shouldRender(Player player, LocalPlayer local) {
        if (!settings.enabled || !player.suitsEmpty) return false;
        if (!settings.showOthers && local != null && !player.id.equals(local.id)) return false;
        if (!player.uploaded || player.invisible || !settings.enableHat) return false;
        if (player.cameraExists && player.distanceToCameraSquared > settings.distanceSquared() && !player.dummySelf) return false;
        return !player.emoting;
    }
    /** Event C_04490: invoked after the host's enabled/replay event admission. No suits/emote/camera gate here. */
    public void addReplacedBodyParts(Player player, LocalPlayer local, Set<BodyPart> target) {
        if (local != null) {
            if (!settings.showOthers && !local.id.equals(player.id)) return;
            if (player.position.distanceSquared(local.position) > settings.distanceSquared()) return;
        }
        for (BodyPart part : BodyPart.values()) if (enabledPart(part)) target.add(part);
    }
    public int featurePassCount() { return settings.enabled ? 1 : 0; }
    public boolean featureUsesPlayerTexture() { return true; }
    public String featureRenderTypeSource() { return "C_00371.f_00730"; }
    private boolean enabledPart(BodyPart part) {
        return switch (part) {
            case HEAD -> settings.enableHat; case TORSO -> settings.enableJacket;
            case LEFT_ARM -> settings.enableLeftSleeve; case RIGHT_ARM -> settings.enableRightSleeve;
            case LEFT_LEG -> settings.enableLeftPants; case RIGHT_LEG -> settings.enableRightPants;
        };
    }
    public Optional<MeshPart> head(Player player) {
        return heads.player(player.skin, player.uploaded, player.equalsLocalDefault, image -> SolidPixelWrapper.head(image, meshErrors));
    }
    public Optional<MeshPart[]> body(Player player, boolean slim) {
        // Source cache is keyed by texture alone: first requested slimness wins until invalidation.
        return bodies.player(player.skin, player.uploaded, player.equalsLocalDefault, image -> SolidPixelWrapper.body(image, slim, meshErrors));
    }
    public boolean hasHatPixels(Player player) {
        return hats.player(player.skin, player.uploaded, player.equalsLocalDefault, SolidPixelWrapper::hasHatPixels).orElse(false);
    }
    /** C_04398: retain only local-skin futures/results. Weak profile maps and hat-pixel cache survive. */
    public void onWorldTransition(TextureKey localSkin) { heads.keepOnly(localSkin); bodies.keepOnly(localSkin); }
    /** C_04524: native event only selects C_00555 players before invoking this. */
    public void onPlayerRemoved(TextureKey skin) { heads.remove(skin); bodies.remove(skin); }

    private MeshPart headFeature(Player player, LocalPlayer local, PlayerModel model) {
        if (!shouldRender(player, local)) return null;
        if (player.wearingSkull && !player.helmetHiddenByLimb && !player.helmetHiddenByOtherModule) return null;
        return model.part(BodyPart.HEAD).visible() && player.visibleSkinParts.contains(BodyPart.HEAD) ? head(player).orElse(null) : null;
    }
    public boolean renderHeadModern(Player player, LocalPlayer local, PlayerModel model,
                                    MeshPart.PoseStack stack, MeshPart.VertexSink sink, int light) {
        MeshPart mesh = headFeature(player, local, model);
        if (mesh == null) return false;
        float size = settings.headVoxelSize.get();
        mesh.copyPose(model.part(BodyPart.HEAD).pose());
        // C_03400.m_17981 scales before MeshPart's inner push; caller owns this scope.
        stack.scale(size, size, size);
        mesh.render(stack, sink, light, player.redOverlay ? 196608 : 655360);
        return true;
    }
    public boolean renderHeadLegacy(Player player, LocalPlayer local, PlayerModel model,
                                    MeshPart.LegacyBackend backend, float modelScale,
                                    boolean equalsVersion_IOOHHIHIRCOIRRCRROCHIOHIHHRCCH) {
        MeshPart mesh = headFeature(player, local, model);
        if (mesh == null) return false;
        backend.push();
        try {
            if (player.crouching && !equalsVersion_IOOHHIHIRCOIRRCRROCHIOHIHHRCCH) backend.translate(0.0, 0.2F, 0.0);
            float size = settings.headVoxelSize.get();
            mesh.copyPose(model.part(BodyPart.HEAD).pose());
            mesh.renderLegacy(backend, modelScale * size, player.skin.value());
        } finally { backend.pop(); }
        return true;
    }

    private static final BodyPart[] BODY_ORDER = {BodyPart.LEFT_LEG, BodyPart.RIGHT_LEG, BodyPart.LEFT_ARM, BodyPart.RIGHT_ARM, BodyPart.TORSO};
    private static float yOffset(BodyPart part) {
        return switch (part) { case LEFT_LEG, RIGHT_LEG -> -0.2F; case LEFT_ARM, RIGHT_ARM -> 0.4F; case TORSO -> 0.6F; default -> 0.0F; };
    }
    public boolean renderBodyModern(Player player, LocalPlayer local, PlayerModel model,
                                    MeshPart.PoseStack stack, MeshPart.VertexSink sink, int light) {
        if (!shouldRender(player, local)) return false;
        MeshPart[] meshes = body(player, model.slim()).orElse(null);
        if (meshes == null) return false;
        float scaleZ = settings.baseVoxelSize.get(), scaleY = 1.035F, scaleX = settings.baseVoxelSize.get();
        int overlay = player.redOverlay ? 196608 : 655360;
        for (int i = 0; i < BODY_ORDER.length; i++) {
            BodyPart part = BODY_ORDER[i]; NativePart vanilla = model.part(part); MeshPart mesh = meshes[i];
            if (!player.visibleSkinParts.contains(part) || !vanilla.visible() || !enabledPart(part)) continue;
            if (part == BodyPart.LEFT_ARM || part == BodyPart.RIGHT_ARM) mesh.x = model.slim() ? 0.499F : 0.998F;
            if (part == BodyPart.TORSO) scaleX = settings.bodyVoxelWidthSize.get();
            if (part == BodyPart.RIGHT_ARM) mesh.x *= -1.0F;
            mesh.y = yOffset(part);
            stack.push();
            try {
                vanilla.translateAndRotate(stack);
                stack.scale(scaleX, scaleY, scaleZ);
                mesh.render(stack, sink, light, overlay, 1.0F, 1.0F, 1.0F, 1.0F, 0.0625F);
            } finally { stack.pop(); }
        }
        return true;
    }
    public boolean renderBodyLegacy(Player player, LocalPlayer local, PlayerModel model,
                                    MeshPart.LegacyBackend backend, float modelScale,
                                    boolean equalsVersion_IOOHHIHIRCOIRRCRROCHIOHIHHRCCH) {
        if (!shouldRender(player, local)) return false;
        MeshPart[] meshes = body(player, model.slim()).orElse(null);
        if (meshes == null) return false;
        backend.push();
        try {
            if (player.crouching && !equalsVersion_IOOHHIHIRCOIRRCRROCHIOHIHHRCCH) backend.translate(0.0, 0.2F, 0.0);
            float scaleZ = settings.baseVoxelSize.get(), scaleY = 1.035F, scaleX = settings.baseVoxelSize.get();
            for (int i = 0; i < BODY_ORDER.length; i++) {
                BodyPart part = BODY_ORDER[i]; NativePart vanilla = model.part(part); MeshPart mesh = meshes[i];
                if (!player.visibleSkinParts.contains(part) || !vanilla.visible() || !enabledPart(part)) continue;
                mesh.copyPose(vanilla.pose());
                float dx = (part == BodyPart.LEFT_ARM || part == BodyPart.RIGHT_ARM) ? (model.slim() ? 0.499F : 0.998F) : 0.0F;
                if (part == BodyPart.TORSO) scaleX = settings.bodyVoxelWidthSize.get();
                if (part == BodyPart.RIGHT_ARM) dx *= -1.0F;
                backend.push();
                try { mesh.renderLegacy(backend, modelScale, dx, yOffset(part), scaleX, scaleY, scaleZ, player.skin.value()); }
                finally { backend.pop(); }
            }
        } finally { backend.pop(); }
        return true;
    }

    /** C_03399.m_17979: compatibility renderer calls head first, body second. */
    public void renderLegacyFeatures(Player player, LocalPlayer local, PlayerModel model,
                                     MeshPart.LegacyBackend backend, float modelScale,
                                     boolean equalsVersion_IOOHHIHIRCOIRRCRROCHIOHIHHRCCH) {
        renderHeadLegacy(player, local, model, backend, modelScale, equalsVersion_IOOHHIHIRCOIRRCRROCHIOHIHHRCCH);
        renderBodyLegacy(player, local, model, backend, modelScale, equalsVersion_IOOHHIHIRCOIRRCRROCHIOHIHHRCCH);
    }

    private MeshPart firstPerson(NativePart vanilla, boolean hidden, Player player, boolean slim, boolean left) {
        if (hidden || !settings.enabled) return null;
        MeshPart[] mesh = body(player, slim).orElse(null);
        if (mesh == null) return null;
        MeshPart arm = mesh[left ? 2 : 3];
        arm.copyPose(vanilla.pose());
        if (!slim) arm.x -= 0.4F;
        arm.y += 0.4F;
        arm.x -= 0.6F;
        float extra = settings.firstPersonVoxelSize.get() - 1.0F;
        if (extra > 0.0F) {
            arm.y += 0.5F * extra / 0.4F;
            arm.x += 2.0F * extra / 0.4F;
        }
        return arm;
    }
    /** >=6 path. >=33 caller obtains its version render-type buffer and flushes through this typed service. */
    public interface FirstPersonBuffers {
        MeshPart.VertexSink requiredBuffer();
        void flush();
    }
    public boolean renderFirstPersonModern(int version, NativePart vanilla, boolean hidden, Player player,
                                           boolean slim, boolean left, MeshPart.PoseStack stack,
                                           MeshPart.VertexSink directSink, FirstPersonBuffers buffers, int light) {
        if (version < 6) throw new IllegalArgumentException("C_03401 modern hook requires version >= 6");
        MeshPart arm = firstPerson(vanilla, hidden, player, slim, left);
        if (arm == null) return false;
        stack.push();
        try {
            float size = settings.firstPersonVoxelSize.get();
            stack.scale(size, 1.0F, size);
            MeshPart.VertexSink sink = version >= 33 ? Objects.requireNonNull(buffers, "C_00388 native buffer provider").requiredBuffer() : Objects.requireNonNull(directSink);
            arm.render(stack, sink, light, 655360);
            if (version >= 33) buffers.flush();
        } finally {
            stack.pop();
            arm.position(0.0F, 0.0F, 0.0F); arm.rotation(0.0F, 0.0F, 0.0F);
        }
        return true;
    }
    public boolean renderFirstPersonLegacy(NativePart vanilla, boolean hidden, Player player, boolean slim,
                                           boolean left, MeshPart.LegacyBackend backend, float scale) {
        MeshPart arm = firstPerson(vanilla, hidden, player, slim, left);
        if (arm == null) return false;
        backend.push();
        try {
            float size = settings.firstPersonVoxelSize.get(); backend.scale(size, 1.0F, size);
            arm.renderLegacy(backend, scale, player.skin.value());
        } finally { backend.pop(); }
        // Legacy source retains the copied pose, unlike modern first-person.
        return true;
    }

    public interface Profile { Optional<TextureKey> skinLocation(); }
    public interface SkullBlock {}
    public interface SkullItem {}
    public interface SkullModel {
        boolean supportsHatVisibility();
        void showHat(boolean visible);
    }
    public void prepareBlockSkull(SkullBlock block, Profile profile, Vec3 blockPosition, Vec3 localPosition) {
        if (settings.enabled && settings.enableSkulls) {
            skullRenderPending = blockPosition.distanceSquared(localPosition) < settings.distanceSquared();
            if (skullRenderPending) blockProfiles.put(block, profile);
        } else skullRenderPending = false;
    }
    public void prepareItemSkull(SkullItem item, Profile profile) {
        skullRenderPending = settings.enabled && settings.enableSkullsItems;
        if (skullRenderPending) itemProfiles.put(item, profile);
    }
    public void prepareWornSkull(int version, boolean implements_C_00408, SkullItem headItem, Profile profile,
                                 Vec3 entityPosition, Vec3 localPosition) {
        if (version >= 28 && !implements_C_00408) { skullRenderPending = false; return; }
        if (settings.enabled && settings.enableSkullsItems) {
            skullRenderPending = entityPosition.distanceSquared(localPosition) < settings.distanceSquared();
            if (skullRenderPending) itemProfiles.put(headItem, profile);
        } else skullRenderPending = false;
    }
    public Profile profile(SkullBlock block) { return blockProfiles.get(block); }
    public Profile profile(SkullItem item) { return itemProfiles.get(item); }
    private MeshPart skullHead(Profile profile) {
        return profile == null ? null : profile.skinLocation().flatMap(key -> heads.get(key, image -> SolidPixelWrapper.head(image, meshErrors))).orElse(null);
    }
    public void prepareSkullModel(Profile profile, NativePart vanilla, SkullModel model) {
        if (!model.supportsHatVisibility()) return;
        model.showHat(true);
        if (settings.enabled && skullRenderPending) {
            MeshPart head = skullHead(profile);
            if (head != null) { model.showHat(false); head.copyPose(vanilla.pose()); }
        }
    }
    public boolean renderSkullModern(Profile profile, MeshPart.PoseStack stack, MeshPart.VertexSink sink, int light) {
        if (!skullRenderPending) return false;
        skullRenderPending = false;
        MeshPart head = skullHead(profile);
        if (head == null) return false;
        stack.push();
        try {
            float size = settings.skullVoxelSize.get(); stack.scale(size, size, size);
            if (head.xRot != 0.0F) stack.rotateRadians(Direction.Axis.X, head.xRot);
            stack.translate(head.x, head.y - 0.01F, head.z);
            head.render(stack, sink, light, 655360);
        } finally { stack.pop(); }
        return true;
    }
    public boolean renderSkullLegacy(Profile profile, MeshPart.LegacyBackend backend) {
        if (!skullRenderPending) return false;
        skullRenderPending = false;
        MeshPart head = skullHead(profile);
        if (head == null) return false;
        backend.push();
        try {
            Optional<TextureKey> texture = profile.skinLocation();
            float size = settings.skullVoxelSize.get();
            if (texture.isPresent()) head.renderLegacy(backend, size / 16.0F, texture.get().value());
        } finally { backend.pop(); }
        return true;
    }
    public boolean skullRenderPending() { return skullRenderPending; }
    public Set<BodyPart> allBodyParts() { return EnumSet.allOf(BodyPart.class); }
}
