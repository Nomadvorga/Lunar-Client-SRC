package dev.renderhud.inventorypack.render;

import net.minecraft.item.ItemStack;

/**
 * Native payload for portable item wrappers. Inventory/search context adapters
 * should implement this on their existing identity-preserving wrapper, rather
 * than make a second wrapper for rendering. The returned stack is borrowed and
 * is never changed by a renderer.
 */
@FunctionalInterface
public interface NativeItemStack {
    ItemStack nativeStack();

    /** Accepts a native stack or a portable wrapper; null represents no item. */
    static ItemStack unwrap(Object item) {
        if (item == null) return ItemStack.EMPTY;
        if (item instanceof ItemStack stack) return stack;
        if (item instanceof NativeItemStack wrapper) {
            ItemStack stack = wrapper.nativeStack();
            return stack == null ? ItemStack.EMPTY : stack;
        }
        throw new IllegalArgumentException("Portable item must implement NativeItemStack: "
                + item.getClass().getName());
    }
}
