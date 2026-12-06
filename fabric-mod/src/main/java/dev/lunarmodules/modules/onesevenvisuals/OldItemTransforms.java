package dev.lunarmodules.modules.onesevenvisuals;

/** C_03150: original float literals, operation order and double promotions retained. */
public final class OldItemTransforms {
    private OldItemTransforms() {}
    public static void legacyItem(RenderMatrix m) {
        m.translate(0.588F, 0.365F, -0.795F); m.translate(0.0, -0.3F, 0.0);
        m.scale(1.5F, 1.5F, 1.5F); m.rotate(50.0F, 0, 1, 0); m.rotate(335.0F, 0, 0, 1);
        m.translate(-0.9375, -0.0625, 0.0); m.scale(-1, 1, -1);
    }
    public static void carpet(RenderMatrix m) {
        m.scale(1.1764705F, 1.1764705F, 1.1764705F); m.rotate(-25, 0, 0, 1); m.rotate(135, 0, 1, 0);
        m.translate(0.0, -0.25, -0.125); m.scale(0.5F, 0.5F, 0.5F);
    }
    public static void equip(RenderMatrix m, float equip, float swing) {
        m.translate(0.56F, -0.52F - (1.0F - equip) * 0.6F, -0.71999997F); m.rotate(45, 0, 1, 0);
        float a = (float) Math.sin(swing * swing * (float) Math.PI);
        float b = (float) Math.sin(Math.sqrt(swing) * (float) Math.PI);
        m.rotate(-a * 20.0F, 0, 1, 0); m.rotate(-b * 20.0F, 0, 0, 1); m.rotate(-b * 80.0F, 1, 0, 0);
        m.scale(0.4F, 0.4F, 0.4F);
    }
    public static void swing(RenderMatrix m, float swing) {
        float a = (float) Math.sin(swing * (float) Math.PI);
        float b = (float) Math.sin(Math.sqrt(swing) * (float) Math.PI);
        m.translate(-b * 0.4F, (float) Math.sin(Math.sqrt(swing) * (float) Math.PI * 2.0) * 0.2F, -a * 0.2F);
    }
    public static void block(RenderMatrix m) {
        m.translate(-0.5, 0.2F, 0.0); m.rotate(30, 0, 1, 0); m.rotate(-80, 1, 0, 0); m.rotate(60, 0, 1, 0);
    }
    public static void eat(RenderMatrix m, int count, int duration, float partial, boolean customizerDisablesEatingTransform) {
        float remaining = count - partial + 1.0F;
        float progress = 1.0F - remaining / duration;
        float power = 1.0F - progress;
        power = power * power * power; power = power * power * power; power = power * power * power;
        float amount = 1.0F - power;
        m.translate(0.0, (float) Math.abs(Math.cos(remaining / 4.0F * (float) Math.PI) * 0.1F) * (progress > 0.2 ? 1 : 0), 0.0);
        if (!customizerDisablesEatingTransform) {
            m.translate(amount * 0.6F, -amount * 0.5F, 0.0);
            m.rotate(amount * 90.0F, 0, 1, 0); m.rotate(amount * 10.0F, 1, 0, 0); m.rotate(amount * 30.0F, 0, 0, 1);
        }
    }
    public static void bow(RenderMatrix m, int count, int duration, float partial) {
        m.rotate(-18, 0, 0, 1); m.rotate(-12, 0, 1, 0); m.rotate(-8, 1, 0, 0); m.translate(-0.9F, 0.2F, 0.0);
        float used = duration - (count - partial + 1.0F);
        float amount = used / 20.0F;
        amount = (amount * amount + amount * 2.0F) / 3.0F;
        if (amount > 1.0F) amount = 1.0F;
        if (amount > 0.1F) m.translate(0.0, (float) Math.sin((used - 0.1F) * 1.3F) * 0.01F * (amount - 0.1F), 0.0);
        m.translate(0.0, 0.0, amount * 0.1F); m.rotate(-335, 0, 0, 1); m.rotate(-50, 0, 1, 0);
        m.translate(0.0, 0.5, 0.0); m.scale(1, 1, 1.0F + amount * 0.2F); m.translate(0.0, -0.5, 0.0);
        m.rotate(50, 0, 1, 0); m.rotate(335, 0, 0, 1);
    }
    /** C_00719.m_02066, used by the recovered version-5 cosmetic transform. */
    public static void cosmeticSword(RenderMatrix m, boolean leftHand) {
        float x = -110.0F, y = leftHand ? -15.0F : 15.0F, z = leftHand ? -75.0F : 75.0F;
        m.translate((leftHand ? -1 : 1) * -0.15F, 0.15F, 0.12F);
        double rx = Math.toRadians(x), ry = Math.toRadians(y), rz = Math.toRadians(z);
        float sx = (float) Math.sin(0.5 * rx), cx = (float) Math.cos(0.5 * rx);
        float sy = (float) Math.sin(0.5 * ry), cy = (float) Math.cos(0.5 * ry);
        float sz = (float) Math.sin(0.5 * rz), cz = (float) Math.cos(0.5 * rz);
        m.quaternion(sx * cy * cz + cx * sy * sz, cx * sy * cz - sx * cy * sz,
                sx * sy * cz + cx * cy * sz, cx * cy * cz - sx * sy * sz);
        m.scale(0.95F, 0.95F, 0.95F);
    }
}
