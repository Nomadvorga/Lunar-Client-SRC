package dev.renderhud.deobfuscated.hud.mixin;

import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(ItemStack.class)
abstract class FoodTooltipMixin {
    @Inject(method = "getTooltipData()Ljava/util/Optional;", at = @At("RETURN"), cancellable = true)
    private void portable$foodTooltip(CallbackInfoReturnable<Optional<TooltipData>> cir) {
        var settings = AdditionalHudModules.saturation().settings();
        var stack = (ItemStack) (Object) this;
        if (!settings.enabled || !settings.showAppleskinTooltip || cir.getReturnValue().isPresent()
                || !stack.contains(DataComponentTypes.FOOD) || AdditionalHudModules.hasCustomLore(stack)) return;
        cir.setReturnValue(Optional.of(new AdditionalHudModules.FoodTooltipData(AdditionalHudModules.foodItem(stack))));
    }
}
