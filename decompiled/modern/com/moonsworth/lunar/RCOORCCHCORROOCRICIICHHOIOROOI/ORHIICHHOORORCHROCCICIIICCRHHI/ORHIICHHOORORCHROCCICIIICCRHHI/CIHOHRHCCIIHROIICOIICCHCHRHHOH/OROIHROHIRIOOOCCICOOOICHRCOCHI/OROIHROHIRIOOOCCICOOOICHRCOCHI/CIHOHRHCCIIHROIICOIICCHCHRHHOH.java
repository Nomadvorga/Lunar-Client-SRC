package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.Consumer;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.contextualbar.ExperienceBarRenderer;
import net.minecraft.client.gui.contextualbar.LocatorBarRenderer;
import net.minecraft.client.waypoints.ClientWaypointManager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.waypoints.TrackedWaypoint;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 38
)
@Mixin({LocatorBarRenderer.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Final
   @Shadow
   public Minecraft minecraft;
   @Unique
   @Nullable
   private ExperienceBarRenderer lunar$experienceBarRenderer$v1_21_6;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Inject(
      method = {"renderBackground$v1_21_6"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$drawExperienceBar$v1_21_6(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var4.isEnabled() && var4.RHORICHCROORHIOHCHRORIIIOOCRCC(this.minecraft.gameMode.hasExperience())) {
         this.lunar$getExperienceBarRenderer$v1_21_6().renderBackground$v1_21_6(var1, var2);
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractBackground$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$drawExperienceBar$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var4.isEnabled() && var4.RHORICHCROORHIOHCHRORIIIOOCRCC(this.minecraft.gameMode.hasExperience())) {
         this.lunar$getExperienceBarRenderer$v1_21_6().extractBackground$v26_1(var1, var2);
         var3.cancel();
      }
   }

   @Unique
   private ExperienceBarRenderer lunar$getExperienceBarRenderer$v1_21_6() {
      if (this.lunar$experienceBarRenderer$v1_21_6 == null) {
         this.lunar$experienceBarRenderer$v1_21_6 = ExperienceBarRenderer.newInstance(this.minecraft);
      }

      return this.lunar$experienceBarRenderer$v1_21_6;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapOperation(
      method = {"render$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/waypoints/ClientWaypointManager;forEachWaypoint(Lnet/minecraft/world/entity/Entity;Ljava/util/function/Consumer;)V"
      )}
   )
   private void lunar$renderWaypoints$v1_21_6(
      ClientWaypointManager var1,
      Entity var2,
      Consumer<TrackedWaypoint> var3,
      Operation<Void> var4,
      @Local(argsOnly = true) GuiGraphics var5,
      @Local(argsOnly = true) DeltaTracker var6,
      @Local(ordinal = 0) int var7
   ) {
      this.lunar$forEachWaypoint$v1_21_6(var1, var2, var3, var4, (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var5, var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/waypoints/ClientWaypointManager;forEachWaypoint(Lnet/minecraft/world/entity/Entity;Ljava/util/function/Consumer;)V"
      )}
   )
   private void lunar$renderWaypoints$v26_1(
      ClientWaypointManager var1,
      Entity var2,
      Consumer<TrackedWaypoint> var3,
      Operation<Void> var4,
      @Local(argsOnly = true) GuiGraphicsExtractor var5,
      @Local(argsOnly = true) DeltaTracker var6,
      @Local(ordinal = 0) int var7
   ) {
      this.lunar$forEachWaypoint$v1_21_6(var1, var2, var3, var4, (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var5, var6, var7);
   }

   @Unique
   private void lunar$forEachWaypoint$v1_21_6(
      ClientWaypointManager var1,
      Entity var2,
      Consumer<TrackedWaypoint> var3,
      Operation<Void> var4,
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var5,
      DeltaTracker var6,
      int var7
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var8.isEnabled() && var8.OCHCICICHHCCCCIRHCROIHHCCRIRCR()) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var8, var5, var6, var7, var2, var1, var3, var4
         );
      } else {
         var4.call(new Object[]{var1, var2, var3});
      }
   }
}
