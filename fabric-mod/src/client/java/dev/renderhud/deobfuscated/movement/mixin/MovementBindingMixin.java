package dev.renderhud.deobfuscated.movement.mixin;

import dev.renderhud.deobfuscated.movement.MovementModules;
import dev.renderhud.deobfuscated.movement.MovementControlsBinding;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(KeyBinding.class)
abstract class MovementBindingMixin {
    @Inject(method = "setBoundKey(Lnet/minecraft/client/util/InputUtil$Key;)V", at = @At("RETURN"))
    private void movement$binding(InputUtil.Key key, CallbackInfo ci) {
        MovementModules.bindingChanged((KeyBinding) (Object) this, key);
    }

    /** These entries observe raw events, so sharing a key must not shadow a vanilla action. */
    @Redirect(method = "updateKeysByCode()V", at = @At(value = "INVOKE",
            target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", remap = false))
    private static Object movement$sharedKey(Map<Object, Object> bindings, Object key, Object binding) {
        if (binding instanceof MovementControlsBinding && bindings.containsKey(key)) return bindings.get(key);
        return bindings.put(key, binding);
    }
}
