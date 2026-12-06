package dev.renderhud.client.mixin;

import net.minecraft.client.gui.widget.TextFieldWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Keeps recovered editor limits available after production remapping. */
@Mixin(TextFieldWidget.class)
public interface TextFieldWidgetSettingsAccessor {
    @Accessor("maxLength")
    int renderhud$getMaxLength();
}
