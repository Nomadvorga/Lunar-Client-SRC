package dev.renderhud.deobfuscated.model;

import dev.lunarmodules.modules.threedskins.ThreeDSkinsModule;
import dev.renderhud.deobfuscated.model.mixin.SkullModelAccessor;
import net.minecraft.block.entity.SkullBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.entity.SkullBlockEntityModel;
import net.minecraft.client.render.entity.model.SkullEntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.util.math.Vec3d;

import java.util.Optional;

public final class SkullNative {
    private static SkullBlockEntity block;
    private static LivingEntityRenderState wearer;
    private static ThreeDSkinsModule.Profile profile;
    private SkullNative() {}
    private record Block(SkullBlockEntity value) implements ThreeDSkinsModule.SkullBlock {}
    private record Item(ProfileComponent value) implements ThreeDSkinsModule.SkullItem {}
    private static ThreeDSkinsModule.Vec3 vec(Vec3d p) { return new ThreeDSkinsModule.Vec3(p.x, p.y, p.z); }
    public static void block(SkullBlockEntity value) { block = value; }
    public static void wearer(LivingEntityRenderState value) { wearer = value; }
    public static void prepare(ProfileComponent value) {
        var c = MinecraftClient.getInstance(); var owner = ModelModules.SKINS;
        profile = value == null ? null : () -> Optional.of(SkinNative.key(c.getSkinProvider().getSkinTextures(value.gameProfile()).texture()));
        if (profile == null || c.player == null) { owner.prepareItemSkull(new Item(value), null); profile = null; return; }
        if (block != null) owner.prepareBlockSkull(new Block(block), profile, vec(Vec3d.ofCenter(block.getPos())), vec(c.player.getPos()));
        else if (wearer != null) owner.prepareWornSkull(ModelModules.VERSION, wearer instanceof PlayerEntityRenderState,
                new Item(value), profile, new ThreeDSkinsModule.Vec3(wearer.x, wearer.y, wearer.z), vec(c.player.getPos()));
        else owner.prepareItemSkull(new Item(value), profile);
    }
    public static void render(SkullBlockEntityModel model, MatrixStack matrices, VertexConsumer consumer, int light, int overlay) {
        if (!(model instanceof SkullEntityModel)) { model.render(matrices, consumer, light, overlay); return; }
        ModelPart head = ((SkullModelAccessor) model).model$head();
        if (!head.hasChild("hat")) { model.render(matrices, consumer, light, overlay); return; }
        var hat = head.getChild("hat"); boolean shown = hat.visible;
        try {
            ModelModules.SKINS.prepareSkullModel(profile, NativeMatrices.part(head), new ThreeDSkinsModule.SkullModel() {
                public boolean supportsHatVisibility() { return true; }
                public void showHat(boolean value) { hat.visible = value; }
            });
            model.render(matrices, consumer, light, overlay);
            ModelModules.SKINS.renderSkullModern(profile, new NativeMatrices(matrices), NativeMatrices.sink(consumer), light);
        } finally { hat.visible = shown; profile = null; }
    }
}
