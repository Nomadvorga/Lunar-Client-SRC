package dev.renderhud.inventorypack.pack.mixin;

import dev.lunarmodules.modules.packorganizer.PackOrganizer;
import dev.renderhud.client.RenderHudClient;
import dev.renderhud.inventorypack.pack.VanillaPackOrganizerAdapter;
import dev.renderhud.inventorypack.pack.PackContentPreviewScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.gui.screen.pack.PackListWidget;
import net.minecraft.client.gui.screen.pack.ResourcePackOrganizer;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.nio.file.Path;
import java.util.function.Consumer;
import java.util.stream.Stream;

/** Yarn 1.21.4+build.8 PackScreen only; never changes ResourcePackOrganizer's lists. */
@Mixin(PackScreen.class)
abstract class PackScreenMixin extends Screen {
    @Unique private boolean inventorypack$resourcePacks;
    @Unique private ButtonWidget inventorypack$settings;
    @Unique private ButtonWidget inventorypack$preview;
    @Unique private PackListWidget inventorypack$previewList;
    @Unique private PackOrganizer.NativeOptions inventorypack$lastOptions;

    protected PackScreenMixin(Text title) { super(title); }

    @Shadow private void updatePackLists() { throw new AssertionError(); }
    @Shadow private PackListWidget availablePackList;
    @Shadow private PackListWidget selectedPackList;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void inventorypack$identifyResourceScreen(ResourcePackManager manager,
            Consumer<ResourcePackManager> applier, Path directory, Text title, CallbackInfo ci) {
        // PackScreen also serves world-creation datapacks. Manager identity
        // deliberately limits this bridge to Minecraft's client resource packs.
        inventorypack$resourcePacks = manager == MinecraftClient.getInstance().getResourcePackManager();
    }

    @ModifyArg(method = "updatePackLists", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/screen/pack/PackScreen;updatePackList(Lnet/minecraft/client/gui/screen/pack/PackListWidget;Ljava/util/stream/Stream;)V",
            ordinal = 1), index = 1)
    private Stream<ResourcePackOrganizer.Pack> inventorypack$availableOnly(Stream<ResourcePackOrganizer.Pack> packs) {
        return inventorypack$resourcePacks ? VanillaPackOrganizerAdapter.availablePacks(packs) : packs;
    }

    @Inject(method = "init", at = @At("RETURN"))
    private void inventorypack$addSettings(CallbackInfo ci) {
        if (!inventorypack$resourcePacks || !VanillaPackOrganizerAdapter.installed()) return;
        inventorypack$settings = addDrawableChild(ButtonWidget.builder(Text.literal("PO"), button ->
                RenderHudClient.instance().openModuleSettings("pack-organizer", (Screen) (Object) this))
                .dimensions(width - 27, 4, 23, 20)
                .tooltip(Tooltip.of(Text.literal("Pack Organizer settings"))).build());
        inventorypack$lastOptions = VanillaPackOrganizerAdapter.options();
        inventorypack$preview = addDrawableChild(ButtonWidget.builder(Text.literal("Preview…"), button -> {
            var entry = inventorypack$previewEntry();
            var manager = MinecraftClient.getInstance().getResourcePackManager();
            var profile = entry == null ? null : manager.getProfile(entry.getName());
            if (profile != null) client.setScreen(new PackContentPreviewScreen((Screen) (Object) this, profile));
        }).dimensions(width - 112, 4, 80, 20)
                .tooltip(Tooltip.of(Text.literal("Preview the selected pack's blocks, items and armor"))).build());
    }

    @Unique private PackListWidget.ResourcePackEntry inventorypack$previewEntry() {
        if (getFocused() == selectedPackList) inventorypack$previewList = selectedPackList;
        else if (getFocused() == availablePackList) inventorypack$previewList = availablePackList;
        var entry = inventorypack$previewList == null ? null : inventorypack$previewList.getSelectedOrNull();
        if (entry == null) entry = availablePackList.getSelectedOrNull();
        if (entry == null) entry = selectedPackList.getSelectedOrNull();
        return entry;
    }

    @Inject(method = "refreshWidgetPositions", at = @At("RETURN"))
    private void inventorypack$positionSettings(CallbackInfo ci) {
        if (inventorypack$settings != null) inventorypack$settings.setPosition(width - 27, 4);
        if (inventorypack$preview != null) inventorypack$preview.setPosition(width - 112, 4);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void inventorypack$refreshEffectiveOptions(CallbackInfo ci) {
        if (!inventorypack$resourcePacks || !VanillaPackOrganizerAdapter.installed()) return;
        if (inventorypack$preview != null) inventorypack$preview.active = inventorypack$previewEntry() != null;
        PackOrganizer.NativeOptions options = VanillaPackOrganizerAdapter.options();
        if (!options.equals(inventorypack$lastOptions)) {
            inventorypack$lastOptions = options;
            updatePackLists();
        }
    }
}
