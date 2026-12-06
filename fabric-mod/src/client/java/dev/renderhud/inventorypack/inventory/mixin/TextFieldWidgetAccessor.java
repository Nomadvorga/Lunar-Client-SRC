package dev.renderhud.inventorypack.inventory.mixin;

import net.minecraft.client.gui.widget.TextFieldWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(TextFieldWidget.class)
public interface TextFieldWidgetAccessor {
    @Accessor("firstCharacterIndex") int inventorypack$getScroll();
    @Accessor("firstCharacterIndex") void inventorypack$setScroll(int value);
    @Accessor("selectionEnd") int inventorypack$getSelectionEnd();
}
