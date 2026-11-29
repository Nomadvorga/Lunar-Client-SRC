package dev.renderhud.modules.hitbox;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;

/** Ordered first-match entity ownership from the recovered Lunar configuration. */
public enum HitboxEntityFamily {
    PLAYER("player"),
    ITEM("item"),
    EXP_ORB("exp-orb"),
    ITEM_FRAME("item-frame"),
    FIREWORK("firework"),
    WITHER_SKULL("wither-skull"),
    SNOWBALL("snowball"),
    FIREBALL("fireball"),
    ARROW("arrow"),
    PROJECTILE("projectile"),
    MONSTER("monster"),
    PASSIVE("passive"),
    OTHER("other");

    private final String id;

    HitboxEntityFamily(String id) {
        this.id = id;
    }

    public String id() {
        return id;
    }

    public String getType() {
        return id;
    }

    /**
     * The order is significant. In particular arrows and fireballs are also
     * projectiles, while monsters and animals are living entities.
     */
    public static HitboxEntityFamily classify(Entity entity) {
        if (entity == null) return null;
        if (entity instanceof PlayerEntity) return PLAYER;
        if (entity instanceof ItemEntity) return ITEM;
        if (entity instanceof ExperienceOrbEntity) return EXP_ORB;
        if (entity instanceof ItemFrameEntity) return ITEM_FRAME;
        if (entity instanceof FireworkRocketEntity) return FIREWORK;
        if (entity instanceof WitherSkullEntity) return WITHER_SKULL;
        if (entity instanceof SnowballEntity) return SNOWBALL;
        if (entity instanceof FireballEntity) return FIREBALL;
        if (entity instanceof ArrowEntity) return ARROW;
        if (entity instanceof ProjectileEntity) return PROJECTILE;
        if (entity instanceof Monster) return MONSTER;
        if (entity instanceof AnimalEntity) return PASSIVE;
        return OTHER;
    }
}
