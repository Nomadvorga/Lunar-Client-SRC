package dev.renderhud.deobfuscated.movement.mixin;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KeyBinding.class)
public interface KeyBindingAccessor {
    @Accessor("boundKey") InputUtil.Key movement$boundKey();
    /** The source writes the state directly; StickyKeyBinding.setPressed would toggle it again. */
    @Accessor("pressed") void movement$pressed(boolean pressed);
}
