package dev.renderhud.inventorypack.pack.mixin;

import dev.lunarmodules.modules.packorganizer.PackOrganizer;
import dev.renderhud.inventorypack.pack.FabricPackOrganizerScreen;
import dev.renderhud.inventorypack.pack.VanillaPackOrganizerAdapter;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.pack.PackScreen;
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
    @Unique private PackOrganizer.NativeOptions inventorypack$lastOptions;

    protected PackScreenMixin(Text title) { super(title); }

    @Shadow private void updatePackLists() { throw new AssertionError(); }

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
                client.setScreen(new FabricPackOrganizerScreen((Screen) (Object) this)))
                .dimensions(width - 27, 4, 23, 20)
                .tooltip(Tooltip.of(Text.literal("Pack Organizer settings"))).build());
        inventorypack$lastOptions = VanillaPackOrganizerAdapter.options();
    }

    @Inject(method = "refreshWidgetPositions", at = @At("RETURN"))
    private void inventorypack$positionSettings(CallbackInfo ci) {
        if (inventorypack$settings != null) inventorypack$settings.setPosition(width - 27, 4);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void inventorypack$refreshEffectiveOptions(CallbackInfo ci) {
        if (!inventorypack$resourcePacks || !VanillaPackOrganizerAdapter.installed()) return;
        PackOrganizer.NativeOptions options = VanillaPackOrganizerAdapter.options();
        if (!options.equals(inventorypack$lastOptions)) {
            inventorypack$lastOptions = options;
            updatePackLists();
        }
    }
}
