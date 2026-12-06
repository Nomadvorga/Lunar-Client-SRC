package dev.renderhud.deobfuscated.visual;

import net.minecraft.entity.ItemEntity;

public interface ItemEntityObservation {
    ItemEntity renderhud$entity();
    float renderhud$delta();
    void renderhud$observe(ItemEntity entity, float delta);
}
