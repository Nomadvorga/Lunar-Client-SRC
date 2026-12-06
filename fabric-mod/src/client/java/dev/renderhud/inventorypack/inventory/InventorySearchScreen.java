package dev.renderhud.inventorypack.inventory;

import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.lunarmodules.modules.inventorymod.InventorySearch;
import dev.lunarmodules.modules.inventorymod.SearchCanvas;
import dev.lunarmodules.modules.inventorymod.SearchContext;
import dev.lunarmodules.modules.inventorymod.SearchDrag;
import dev.lunarmodules.modules.inventorymod.SearchGrid;
import dev.lunarmodules.modules.inventorymod.SearchItemFeatures;
import dev.lunarmodules.modules.inventorymod.SearchItems;
import dev.lunarmodules.modules.inventorymod.SearchRuntime;
import dev.lunarmodules.modules.inventorymod.SearchWidgets;
import dev.renderhud.inventorypack.inventory.mixin.HandledScreenAccessor;
import dev.renderhud.inventorypack.render.MinecraftSearchBackend;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * Native navigation around accepted SearchWidgets/SearchGrid/SearchDrag helpers.
 * Container data is live. The optional registry view is an explicitly new native
 * catalogue source, and never grants items or invents an original result policy.
 */
public final class InventorySearchScreen extends Screen implements SearchDrag.Screen {
    private static final String CONTEXT = "InventorySearchScreen";
    private static final String FIELD = "query";
    private final HandledScreen<?> parent;
    private final SearchContext context = new SearchContext(net.minecraft.util.Util::getMeasuringTimeMs);
    private final List<NativeSlot> slots = new ArrayList<>();
    private final InventorySearchData.Catalogue catalogue;
    private final InventorySearch.TextState field;
    private final SearchItemFeatures features = new SearchItemFeatures();
    private QueryFocus queryFocus;
    private GridFocus gridFocus;
    private List<InventoryItemStack> displayedItems = List.of();
    private int selectedItem;
    private boolean catalogueView;
    private boolean restoringParent;
    private boolean rendered;
    private double scroll;
    private int gridX;
    private int gridY;
    private int viewportTop;
    private int viewportBottom;
    private int renderedRows;

    public InventorySearchScreen(HandledScreen<?> parent) {
        super(Text.literal("Inventory Search"));
        this.parent = parent;
        for (var slot : parent.getScreenHandler().slots) slots.add(new NativeSlot(slot));
        catalogue = InventorySearchData.catalogue();
        field = context.textState("textinput", CONTEXT, FIELD);
        field.text = InventoryHooks.inventory().search.query();
        field.cursor = field.selection = field.text.length();
        field.selected = true;
        // C04424 paints both lock and binding decorations once, after the grid.
        features.iconsVisible = false;
    }

    @Override protected void init() {
        rendered = false;
        viewportTop = 68;
        viewportBottom = Math.max(viewportTop + 18, height - 20);
        gridX = Math.max(8, width / 2 - 82);
        queryFocus = addDrawableChild(new QueryFocus(gridX - 8, 26, 180, 28));
        queryFocus.setNavigationOrder(0);
        gridFocus = addDrawableChild(new GridFocus(gridX - 2, viewportTop, 168, viewportBottom - viewportTop));
        gridFocus.setNavigationOrder(1);
        addDrawableChild(ButtonWidget.builder(Text.literal("Container"), button -> changeView(false))
                .dimensions(6, 5, 76, 20).build()).setNavigationOrder(2);
        addDrawableChild(ButtonWidget.builder(Text.literal("All items"), button -> changeView(true))
                .dimensions(86, 5, 76, 20).build()).setNavigationOrder(3);
        addDrawableChild(ButtonWidget.builder(Text.literal("Back"), button -> close())
                .dimensions(Math.max(166, width - 66), 5, 60, 20).build()).setNavigationOrder(4);
    }

    @Override protected void setInitialFocus() { setInitialFocus(queryFocus); }

    private void changeView(boolean catalogueView) {
        this.catalogueView = catalogueView;
        scroll = 0;
        selectedItem = 0;
        displayedItems = List.of();
    }

    private boolean attached() {
        return client != null && client.player != null && client.player.currentScreenHandler == parent.getScreenHandler();
    }

    @Override public void tick() {
        if (!attached()) { client.setScreen(null); return; }
        parent.tick();
        if (client.currentScreen != this) return;
        if (!InventoryHooks.inventory().search.enabled(InventoryMinecraftContext.onSkyblock(client))) close();
    }

    @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
        super.render(draw, mouseX, mouseY, delta);
        if (!attached()) return;
        InventoryMod inventory = InventoryHooks.inventory();
        InventoryNativeInput input = new InventoryNativeInput(client, this);
        context.theme(inventory.search.theme.get());
        ((HandledScreenAccessor) parent).inventorypack$setFocusedSlot(null);
        try (MinecraftSearchBackend backend = new MinecraftSearchBackend(client, draw)) {
            SearchCanvas canvas = backend.canvas(InventoryMinecraftContext.PORTABLE_VERSION);
            SearchRuntime runtime = new SearchRuntime(InventoryMinecraftContext.PORTABLE_VERSION,
                    width, height, width, height, client.getWindow().getScaleFactor(), input,
                    new InventoryNativeComponents(client), context.events);
            context.start(CONTEXT, this, mouseX, mouseY, true, canvas, runtime);
            SearchWidgets widgets = new SearchWidgets(context);
            int fieldX = Math.max(8, width / 2 - 82);
            widgets.textField(FIELD, fieldX, 34, 164, 12, "Search inventory...", true, input);
            if (!inventory.search.query().equals(field.text)) {
                inventory.search.setQuery(field.text);
                inventory.search.field.scroll = Math.min(inventory.search.field.scroll, field.text.length());
            }
            List<InventoryItemStack> live = slots.stream().map(slot -> slot.stack()).toList();
            List<InventoryItemStack> results = InventorySearchData.query(catalogueView ? catalogue.items() : live, field.text);
            displayedItems = catalogueView ? results : live;
            selectedItem = Math.max(0, Math.min(selectedItem, displayedItems.size() - 1));
            String caption = catalogueView ? "All items: " + results.size() : "Container matches: " + results.size();
            draw.drawTextWithShadow(textRenderer, caption, fieldX, 55, 0xffdddddd);
            renderedRows = (int) Math.ceil((catalogueView ? results.size() : slots.size()) / 9.0);
            clampScroll();
            gridX = fieldX;
            gridY = viewportTop - (int) scroll;
            context.pushState();
            context.replaceClip(gridX - 2, viewportTop, 168, viewportBottom - viewportTop);
            SearchGrid grid = new SearchGrid(context, inventory.search.theme.get(), inventory,
                    InventoryMinecraftContext.colors(client), features);
            if (catalogueView) {
                grid.items(null, gridX, gridY, results, true);
            } else {
                // Full handler order keeps list index == native handler slot id.
                // Generic helper matching is fed the accepted query's name/lore mode.
                if (!field.text.isBlank()) {
                    boolean lore = field.text.toLowerCase(java.util.Locale.ROOT).startsWith("lore:");
                    context.source13691(lore ? field.text.substring(5).trim() : field.text.trim());
                    context.state().source13692 = lore;
                }
                grid.slots(null, gridX, gridY, slots, true, true);
            }
            context.popState();
            if (!catalogueView) {
                draw.enableScissor(gridX - 2, viewportTop, gridX + 166, viewportBottom);
                InventoryHooks.renderSlotFeatures(draw, mouseX, mouseY);
                draw.disableScissor();
            }
            if (gridFocus.isFocused() && !displayedItems.isEmpty()) {
                int sx = gridX + 2 + selectedItem % 9 * 18;
                int sy = gridY + 2 + selectedItem / 9 * 18;
                if (sy >= viewportTop && sy + 16 <= viewportBottom) {
                    outline(draw, sx - 1, sy - 1, 18, 18);
                    context.tooltips.item(displayedItems.get(selectedItem));
                }
            }
            new SearchItems(context, features).cursor();
            context.end();
        }
        if (queryFocus.isFocused() && !field.selected) setFocused((Element) null);
        String footer = catalogueView ? catalogue.description() : "Live container • scroll • Shift-click / drag";
        draw.drawTextWithShadow(textRenderer, footer, 6, height - 12, 0xffaaaaaa);
        rendered = true;
    }

    private void clampScroll() {
        scroll = Math.max(0, Math.min(scroll, Math.max(0, 18 * renderedRows + 2 - (viewportBottom - viewportTop))));
    }

    @Override public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        scroll -= vertical * 18;
        clampScroll();
        return true;
    }

    @Override public boolean mouseClicked(double mouseX, double mouseY, int button) {
        boolean nativeHandled = super.mouseClicked(mouseX, mouseY, button);
        if (!rendered || (!queryFocus.isMouseOver(mouseX, mouseY) && !gridFocus.isMouseOver(mouseX, mouseY))) return nativeHandled;
        return context.press(CONTEXT, (int) mouseX, (int) mouseY, button) || nativeHandled;
    }

    @Override public boolean mouseReleased(double mouseX, double mouseY, int button) {
        boolean captured = rendered && context.release(CONTEXT, (int) mouseX, (int) mouseY, button);
        return super.mouseReleased(mouseX, mouseY, button) || captured;
    }

    @Override public boolean shouldPause() { return false; }
    @Override public boolean shouldCloseOnEsc() { return !field.selected; }

    @Override public void close() {
        if (!attached()) { client.setScreen(null); return; }
        restoringParent = true;
        try { client.setScreen(parent); }
        finally { restoringParent = false; }
    }

    @Override public void removed() {
        if (!restoringParent) parent.removed();
        super.removed();
    }

    /** Projection retains all native IDs; only its visual positions are replaced. */
    public InventoryMod.Container containerObservation() {
        // Recompute from live pointer coordinates for key releases between frames.
        int underMouse = -1;
        if (client != null && !catalogueView) {
            double mx = client.mouse.getX() * width / client.getWindow().getWidth();
            double my = client.mouse.getY() * height / client.getWindow().getHeight();
            int column = (int) Math.floor((mx - gridX - 2) / 18);
            int row = (int) Math.floor((my - gridY - 2) / 18);
            int candidate = row * 9 + column;
            if (my >= viewportTop && my < viewportBottom && column >= 0 && column < 9 && row >= 0
                    && candidate < slots.size() && mx - gridX - 2 - column * 18 <= 16
                    && my - gridY - 2 - row * 18 <= 16) underMouse = candidate;
        }
        InventoryMod.Container nativeContainer = InventoryMinecraftContext.container(parent, underMouse);
        List<InventoryMod.Slot> projected = new ArrayList<>(nativeContainer.slots().size());
        for (int i = 0; i < nativeContainer.slots().size(); i++) {
            InventoryMod.Slot slot = nativeContainer.slots().get(i);
            projected.add(new InventoryMod.Slot(slot.nativeIndex(), gridX + 2 + i % 9 * 18,
                    gridY + 2 + i / 9 * 18, slot.item()));
        }
        return new InventoryMod.Container(nativeContainer.kind(), 0, 0, projected, underMouse);
    }

    private void selectItem(int index) {
        selectedItem = Math.max(0, Math.min(index, displayedItems.size() - 1));
        int top = selectedItem / 9 * 18;
        if (top < scroll) scroll = top;
        if (top + 18 > scroll + viewportBottom - viewportTop) scroll = top + 18 - (viewportBottom - viewportTop);
        clampScroll();
    }

    private static void outline(DrawContext draw, int x, int y, int width, int height) {
        draw.fill(x, y, x + width, y + 1, 0xffffffff);
        draw.fill(x, y + height - 1, x + width, y + height, 0xffffffff);
        draw.fill(x, y, x + 1, y + height, 0xffffffff);
        draw.fill(x + width - 1, y, x + width, y + height, 0xffffffff);
    }

    /** Native focus and narration only; portable SearchWidgets still edit/paint. */
    private final class QueryFocus extends ClickableWidget {
        QueryFocus(int x, int y, int width, int height) { super(x, y, width, height, Text.literal("Inventory search")); }
        @Override public void setFocused(boolean focused) {
            super.setFocused(focused);
            field.selected = focused;
            field.clearSelectionNextFrame = false;
        }
        @Override public boolean keyPressed(int key, int scan, int modifiers) {
            if (key == GLFW.GLFW_KEY_TAB) return false;
            return isFocused() && context.queueKey(CONTEXT, InventoryNativeInput.KeyEvent.key(key, scan, modifiers, GLFW.GLFW_PRESS));
        }
        @Override public boolean charTyped(char character, int modifiers) {
            return isFocused() && context.queueKey(CONTEXT, InventoryNativeInput.KeyEvent.characters(character, modifiers));
        }
        @Override protected void renderWidget(DrawContext draw, int mouseX, int mouseY, float delta) {
            if (isFocused()) outline(draw, getX(), getY(), width, height);
        }
        @Override protected void appendClickableNarrations(NarrationMessageBuilder builder) {
            builder.put(NarrationPart.TITLE, "Inventory search: " + field.text);
            builder.put(NarrationPart.USAGE, "Type a name, or lore: followed by tooltip text. Tab moves to items. Escape releases the field.");
        }
    }

    /** Keyboard access to the same portable container click helper. */
    private final class GridFocus extends ClickableWidget {
        GridFocus(int x, int y, int width, int height) { super(x, y, width, height, Text.literal("Search items")); }
        @Override protected void renderWidget(DrawContext draw, int mouseX, int mouseY, float delta) {}
        @Override public void onClick(double mouseX, double mouseY) {
            int column = (int) (mouseX - gridX - 2) / 18;
            int row = (int) (mouseY - gridY - 2) / 18;
            selectedItem = Math.max(0, Math.min(row * 9 + column, displayedItems.size() - 1));
        }
        @Override public boolean keyPressed(int key, int scan, int modifiers) {
            if (!isFocused() || displayedItems.isEmpty()) return false;
            int page = Math.max(1, (viewportBottom - viewportTop) / 18) * 9;
            switch (key) {
                case GLFW.GLFW_KEY_LEFT -> selectItem(selectedItem - 1);
                case GLFW.GLFW_KEY_RIGHT -> selectItem(selectedItem + 1);
                case GLFW.GLFW_KEY_UP -> selectItem(selectedItem - 9);
                case GLFW.GLFW_KEY_DOWN -> selectItem(selectedItem + 9);
                case GLFW.GLFW_KEY_HOME -> selectItem(0);
                case GLFW.GLFW_KEY_END -> selectItem(displayedItems.size() - 1);
                case GLFW.GLFW_KEY_PAGE_UP -> selectItem(selectedItem - page);
                case GLFW.GLFW_KEY_PAGE_DOWN -> selectItem(selectedItem + page);
                case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER, GLFW.GLFW_KEY_SPACE -> {
                    if (!catalogueView && attached()) {
                        InventoryNativeInput input = new InventoryNativeInput(client, InventorySearchScreen.this);
                        SearchRuntime runtime = new SearchRuntime(InventoryMinecraftContext.PORTABLE_VERSION,
                                InventorySearchScreen.this.width, InventorySearchScreen.this.height,
                                InventorySearchScreen.this.width, InventorySearchScreen.this.height,
                                client.getWindow().getScaleFactor(), input, new InventoryNativeComponents(client), context.events);
                        context.drag.click(slots.get(selectedItem), 0, selectedItem, true, slots, InventorySearchScreen.this, runtime);
                    }
                }
                default -> { return false; }
            }
            return true;
        }
        @Override protected void appendClickableNarrations(NarrationMessageBuilder builder) {
            String item = displayedItems.isEmpty() ? "No items" : displayedItems.get(selectedItem).empty()
                    ? "Empty slot" : displayedItems.get(selectedItem).displayName() + ", " + displayedItems.get(selectedItem).count();
            builder.put(NarrationPart.TITLE, item);
            builder.put(NarrationPart.POSITION, displayedItems.isEmpty() ? "0 results" : (selectedItem + 1) + " of " + displayedItems.size());
            builder.put(NarrationPart.USAGE, catalogueView ? "Arrow keys browse. These are reference items. Escape returns to the container."
                    : "Arrow keys browse. Enter picks up a stack. Shift and Enter moves a stack. Escape returns to the container.");
        }
    }

    @Override public InventoryItemStack cursor() { return InventoryItemStack.wrap(parent.getScreenHandler().getCursorStack()); }
    @Override public List<NativeSlot> inventorySlots() { return slots; }
    @Override public boolean playerInventory() {
        return parent instanceof net.minecraft.client.gui.screen.ingame.InventoryScreen;
    }
    // This screen supplies the whole handler, rather than a separated player grid.
    @Override public int lowerChestSize() { return 0; }
    @Override public void hoveredSlot(SearchDrag.Slot slot) {
        if (slot instanceof NativeSlot nativeSlot) {
            ((HandledScreenAccessor) parent).inventorypack$setFocusedSlot(nativeSlot.slot);
        }
    }
    @Override public void clickSlot(int slot, int button, SearchDrag.Click type) {
        if (!attached()) return;
        var nativeSlot = slot >= 0 && slot < parent.getScreenHandler().slots.size() ? parent.getScreenHandler().getSlot(slot) : null;
        ((HandledScreenAccessor) parent).inventorypack$onMouseClick(nativeSlot, slot, button, SlotActionType.valueOf(type.name()));
    }

    public static final class NativeSlot implements SearchDrag.Slot {
        private final net.minecraft.screen.slot.Slot slot;
        private final SearchDrag.Inventory inventory;
        NativeSlot(net.minecraft.screen.slot.Slot slot) {
            this.slot = slot;
            this.inventory = slot.inventory::getMaxCountPerStack;
        }
        @Override public InventoryItemStack stack() { return InventoryItemStack.wrap(slot.getStack()); }
        @Override public SearchDrag.Inventory inventory() { return inventory; }
        @Override public int number() { return slot.id; }
        @Override public int index() { return slot.id; }
        public int inventoryIndex() { return slot.getIndex(); }
    }
}
