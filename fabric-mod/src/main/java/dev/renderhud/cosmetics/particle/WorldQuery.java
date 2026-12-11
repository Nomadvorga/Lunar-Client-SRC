package dev.renderhud.cosmetics.particle;

import java.util.List;

/** Native-owned world boundary. Calls are synchronous and must not load/generate chunks.
 * The adapter captures the emitter world and collision entity, and returns the complete native
 * collision list in its original order for the supplied finite swept bounds. No fallback world. */
public interface WorldQuery {
    /** Opaque reference identity of the emitter's world. Must be non-null. */
    Object worldIdentity();
    /** Current client world reference identity; may be null. Compared with ==, never equals(). */
    Object currentWorldIdentity();
    /** Exact bridge$isBlockLoaded result at the floored destination, including native region rules. */
    boolean isBlockLoaded(BlockPos destination);
    /** Exact bridge$getCollisionBoxes(entity, sweptBounds), including native entity/region rules.
     * Return a finite complete list, never truncate or replace an unavailable query with an empty list. */
    List<Aabb> collisionBoxes(Aabb sweptBounds);

    record BlockPos(int x,int y,int z) {
        public static BlockPos floor(ParticleMath.Vec3 position) {
            return new BlockPos((int)Math.floor(position.x()),(int)Math.floor(position.y()),(int)Math.floor(position.z()));
        }
    }
}
