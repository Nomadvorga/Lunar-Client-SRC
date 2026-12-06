package dev.renderhud.inventorypack.inventory;

import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.lunarmodules.modules.inventorymod.SearchDrag;
import dev.lunarmodules.modules.inventorymod.SearchItemFeatures;
import dev.renderhud.inventorypack.render.NativeItemStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Text;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/** A borrowed, live stack. Equality is native object identity, never item contents. */
public final class InventoryItemStack implements InventoryMod.Item, SearchItemFeatures.Data, NativeItemStack {
    // ItemStack is final and inherits Object.equals/hashCode in Yarn 1.21.4.
    // Weak values avoid retaining a weak key through the wrapper's native payload.
    private static final WeakHashMap<ItemStack, WeakReference<InventoryItemStack>> WRAPPERS = new WeakHashMap<>();
    private final ItemStack stack;

    private InventoryItemStack(ItemStack stack) {
        this.stack = Objects.requireNonNull(stack);
    }

    public static synchronized InventoryItemStack wrap(ItemStack stack) {
        ItemStack nativeStack = stack == null ? ItemStack.EMPTY : stack;
        WeakReference<InventoryItemStack> reference = WRAPPERS.get(nativeStack);
        InventoryItemStack wrapper = reference == null ? null : reference.get();
        if (wrapper == null) {
            wrapper = new InventoryItemStack(nativeStack);
            WRAPPERS.put(nativeStack, new WeakReference<>(wrapper));
        }
        return wrapper;
    }

    @Override public ItemStack nativeStack() { return stack; }
    @Override public boolean empty() { return stack.isEmpty(); }
    @Override public int count() { return stack.getCount(); }
    @Override public void count(int value) { stack.setCount(value); }
    @Override public int maxCount() { return stack.getMaxCount(); }
    @Override public InventoryItemStack copy() { return wrap(stack.copy()); }
    @Override public boolean itemEqual(SearchDrag.Stack other) {
        return other instanceof NativeItemStack nativeItem
                && ItemStack.areItemsEqual(stack, nativeItem.nativeStack());
    }
    // Components replaced NBT stack tags in modern Minecraft. Immutable snapshots
    // preserve the portable drag helper's equality comparison without retaining a
    // mutable component map as the tag value.
    @Override public Object tag() { return stack.getImmutableComponents(); }
    @Override public String displayName() { return stack.getName().getString(); }
    @Override public List<String> tooltip() {
        return Screen.getTooltipFromItem(MinecraftClient.getInstance(), stack).stream()
                .map(net.minecraft.text.Text::getString).toList();
    }
    @Override public boolean damaged() { return stack.isDamaged(); }
    @Override public int damage() { return stack.getDamage(); }
    @Override public int maxDamage() { return stack.getMaxDamage(); }
    @Override public List<SearchItemFeatures.Component> loreComponents() {
        var lore = stack.get(DataComponentTypes.LORE);
        return lore == null ? null : lore.lines().stream().map(InventoryItemStack::component).toList();
    }
    private static SearchItemFeatures.Component component(Text text) {
        var style = text.getStyle();
        return new SearchItemFeatures.Component(text.copyContentOnly().getString(),
                style.getColor() == null ? null : style.getColor().getRgb(), style.isBold(),
                text.getSiblings().stream().map(InventoryItemStack::component).toList(),
                text.getContent() instanceof PlainTextContent);
    }
    @Override public SearchItemFeatures.CustomData customData() {
        var data = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (data == null) return null;
        // Borrow a read-only native observation; absent/non-string tags stay null.
        var nbt = data.getNbt();
        return key -> nbt.contains(key, 8) ? nbt.getString(key) : null;
    }
    @Override public boolean equals(Object other) {
        return other instanceof InventoryItemStack item && item.stack == stack;
    }
    @Override public int hashCode() { return System.identityHashCode(stack); }
}
