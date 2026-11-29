package dev.renderhud.modules.hitbox;

/** Integer block-coordinate distance rule used by the recovered owner. */
public final class HitboxDistance {
    private HitboxDistance() { }

    public static boolean withinSquared(int cameraX, int cameraY, int cameraZ,
                                        int entityX, int entityY, int entityZ,
                                        int maxDistance) {
        int dx = cameraX - entityX;
        int dy = cameraY - entityY;
        int dz = cameraZ - entityZ;
        return dx * dx + dy * dy + dz * dz <= maxDistance * maxDistance;
    }
}
