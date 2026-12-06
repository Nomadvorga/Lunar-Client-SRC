package dev.renderhud.inventorypack.inventory;

import dev.lunarmodules.modules.inventorymod.InventorySearch;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

/** Item observations; query interpretation remains InventorySearch.matches. */
public final class InventorySearchData {
    /** A native integration source, not a claim about Lunar's original catalogue. */
    public record Catalogue(String description, List<InventoryItemStack> items) {
        public Catalogue { items = List.copyOf(items); }
    }

    private static Supplier<Catalogue> catalogue = InventorySearchData::registryDefaults;
    private InventorySearchData() {}

    /** Allows a proven external catalogue to replace the explicit vanilla fallback. */
    public static void catalogue(Supplier<Catalogue> source) { catalogue = Objects.requireNonNull(source); }
    public static Catalogue catalogue() { return Objects.requireNonNull(catalogue.get()); }

    public static Catalogue registryDefaults() {
        List<InventoryItemStack> items = new ArrayList<>();
        for (var item : Registries.ITEM) {
            ItemStack stack = item.getDefaultStack();
            if (!stack.isEmpty()) items.add(InventoryItemStack.wrap(stack));
        }
        return new Catalogue("Minecraft item registry (default stacks)", items);
    }

    public static List<InventoryItemStack> query(List<InventoryItemStack> items, String query) {
        return items.stream().filter(item -> InventorySearch.matches(query, item)).toList();
    }
}
