package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({Hud.class})
public interface CRROROCORRCIRRHIIORHICIRIHICIH {
   @Invoker("canRenderCrosshairForSpectator")
   boolean bridge$canRenderCrosshairForSpectator(@Nullable HitResult var1);

   @Invoker("extractCameraOverlays")
   void bridge$extractCameraOverlays(GuiGraphicsExtractor var1, DeltaTracker var2);

   @Invoker("extractCrosshair")
   void bridge$extractCrosshair(GuiGraphicsExtractor var1, DeltaTracker var2);

   @Invoker("extractSlot")
   void bridge$extractSlot(GuiGraphicsExtractor var1, int var2, int var3, DeltaTracker var4, Player var5, ItemStack var6, int var7);

   @Invoker("extractChat")
   void bridge$extractChat(GuiGraphicsExtractor var1, DeltaTracker var2);

   @Invoker("extractSubtitleOverlay")
   void bridge$extractSubtitleOverlay(GuiGraphicsExtractor var1, boolean var2);
}
