package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.Entity;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Gui.class})
public interface ORHIICHHOORORCHROCCICIIICCRHHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Invoker("renderVignette$v1_16_1")
   void bridge$renderVignette$v1_16_1(Entity var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Invoker("renderCrosshair$v1_16_1")
   void bridge$renderCrosshair$v1_16_1(PoseStack var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 15
   )
   @Invoker("renderSpyglassOverlay$v1_17_0")
   void bridge$renderSpyglassOverlay$v1_17_0(float var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @Invoker("renderVignette$v1_19_4")
   void bridge$renderVignette$v1_19_4(PoseStack var1, Entity var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @Invoker("renderSpyglassOverlay$v1_19_4")
   void bridge$renderSpyglassOverlay$v1_19_4(PoseStack var1, float var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @Invoker("renderCrosshair$v1_20_0")
   void bridge$renderCrosshair$v1_20_0(GuiGraphics var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Invoker("renderVignette$v1_20_0")
   void bridge$renderVignette$v1_20_0(GuiGraphics var1, @Nullable Entity var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Invoker("renderSpyglassOverlay$v1_20_0")
   void bridge$renderSpyglassOverlay$v1_20_0(GuiGraphics var1, float var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Invoker("renderCameraOverlays$v1_20_5")
   void bridge$renderCameraOverlays$v1_20_5(GuiGraphics var1, float var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Invoker("renderCrosshair$v1_20_5")
   void bridge$renderCrosshair$v1_20_5(GuiGraphics var1, float var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Invoker("renderCameraOverlays$v1_21_0")
   void bridge$renderCameraOverlays$v1_21_0(GuiGraphics var1, DeltaTracker var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Invoker("renderCrosshair$v1_21_0")
   void bridge$renderCrosshair$v1_21_0(GuiGraphics var1, DeltaTracker var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Invoker("extractCameraOverlays$v26_1")
   void bridge$extractCameraOverlays$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Invoker("extractCrosshair$v26_1")
   void bridge$extractCrosshair$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Invoker("extractChat$v26_1")
   void bridge$extractChat$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Invoker("renderChat$v1_21_0")
   void bridge$renderChat$v1_21_0(GuiGraphics var1, DeltaTracker var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Invoker("renderSubtitleOverlay$v1_21_9")
   void bridge$renderSubtitleOverlay$v1_21_9(GuiGraphics var1, boolean var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Invoker("extractSubtitleOverlay$v26_1")
   void bridge$extractSubtitleOverlay$v26_1(GuiGraphicsExtractor var1, boolean var2);
}
