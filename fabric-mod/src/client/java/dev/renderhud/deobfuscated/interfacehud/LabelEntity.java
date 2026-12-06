package dev.renderhud.deobfuscated.interfacehud;

import net.minecraft.entity.Entity;

/** Entity identity travels with each reusable render state, never through a global last-entity slot. */
public interface LabelEntity {
    Entity interfacehud$entity();
    void interfacehud$entity(Entity entity);
}
