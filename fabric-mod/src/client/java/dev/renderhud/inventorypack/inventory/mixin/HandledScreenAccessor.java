package dev.renderhud.inventorypack.inventory.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(HandledScreen.class)
public interface HandledScreenAccessor {
    @Accessor("x") int inventorypack$getX();
    @Accessor("y") int inventorypack$getY();
    @Accessor("focusedSlot") Slot inventorypack$getFocusedSlot();
    @Accessor("focusedSlot") void inventorypack$setFocusedSlot(Slot slot);
    @Invoker("getSlotAt") Slot inventorypack$getSlotAt(double x, double y);
    @Invoker("onMouseClick") void inventorypack$onMouseClick(Slot slot, int slotId, int button, SlotActionType type);
}
