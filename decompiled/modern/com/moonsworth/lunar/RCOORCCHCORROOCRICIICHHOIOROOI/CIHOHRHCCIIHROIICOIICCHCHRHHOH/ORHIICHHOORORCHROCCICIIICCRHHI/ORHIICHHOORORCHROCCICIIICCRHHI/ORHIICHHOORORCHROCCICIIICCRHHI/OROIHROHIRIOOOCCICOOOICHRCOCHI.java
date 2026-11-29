package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.pip.PictureInPictureRenderState;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import org.joml.Matrix3x2f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
@Mixin({GuiRenderer.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   @Final
   public GuiRenderState renderState$v1_21_6;
   @Shadow
   @Final
   public BufferSource bufferSource$v1_21_6;
   @Shadow
   @Final
   public net.minecraft.client.renderer.state.gui.GuiRenderState renderState$v26_1;
   @Shadow
   @Final
   public FeatureRenderDispatcher featureRenderDispatcher$v1_21_9;
   @Unique
   private Map<Object, AutoCloseable> lunar$pipRenderers;
   @Unique
   private Set<Object> lunar$pipUsedKeys;

   @Unique
   private Map<Object, AutoCloseable> lunar$pipRenderers() {
      if (this.lunar$pipRenderers == null) {
         this.lunar$pipRenderers = new HashMap<>();
         this.lunar$pipUsedKeys = new HashSet<>();
      }

      return this.lunar$pipRenderers;
   }

   @Unique
   private int lunar$pipDrawnScale(int var1, Matrix3x2f var2) {
      float var3 = (float)Math.sqrt((double)(var2.m00 * var2.m00 + var2.m01 * var2.m01));
      float var4 = (float)Math.sqrt((double)(var2.m10 * var2.m10 + var2.m11 * var2.m11));
      float var5 = Math.max(var3, var4);
      return var5 <= 1.0F ? var1 : (int)Math.ceil((double)((float)var1 * var5));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Inject(
      method = {"preparePictureInPictureState$v1_21_6"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$prepareLunarPip$v1_21_6(PictureInPictureRenderState var1, int var2, CallbackInfo var3) {
      if (var1 instanceof RCOORCCHCORROOCRICIICHHOIOROOI var6) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.lunar$pipRenderers()
            .computeIfAbsent(
               var6.key(),
               var1x -> new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this.bufferSource$v1_21_6
                  )
            );
         this.lunar$pipUsedKeys.add(var6.key());
         var7.prepare(var6, this.renderState$v1_21_6, Minecraft.getInstance().getWindow().getGuiScale$v1_21_6());
         var3.cancel();
      } else if (var1 instanceof CRRCORCHIOCRROCCCHRORCOORCCRCI var4) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var5 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)this.lunar$pipRenderers()
            .computeIfAbsent(
               var4.key(),
               var1x -> new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                     this.bufferSource$v1_21_6
                  )
            );
         this.lunar$pipUsedKeys.add(var4.key());
         var5.prepare(var4, this.renderState$v1_21_6, this.lunar$pipDrawnScale(var2, var4.pose()));
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"preparePictureInPictureState$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$prepareLunarPip$v26_1(net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState var1, int var2, CallbackInfo var3) {
      if (var1 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var7) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.lunar$pipRenderers()
            .computeIfAbsent(
               var7.key(),
               var1x -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
                     ? new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI()
                     : new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        this.bufferSource$v1_21_6
                     )
            );
         this.lunar$pipUsedKeys.add(var7.key());
         int var9 = Minecraft.getInstance().getWindow().getGuiScale$v1_21_6();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            var8.prepare$v26_2(var7, this.renderState$v26_1, this.featureRenderDispatcher$v1_21_9, var9);
         } else {
            var8.prepare$v26_1(var7, this.renderState$v26_1, var9);
         }

         var3.cancel();
      } else if (var1 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH var4) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.lunar$pipRenderers()
            .computeIfAbsent(
               var4.key(),
               var1x -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
                     ? new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH()
                     : new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                        this.bufferSource$v1_21_6
                     )
            );
         this.lunar$pipUsedKeys.add(var4.key());
         int var6 = this.lunar$pipDrawnScale(var2, var4.IOOIROORORIOHRRCIOCHHIRIOCRHCR());
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            var5.prepare$v26_2(var4, this.renderState$v26_1, this.featureRenderDispatcher$v1_21_9, var6);
         } else {
            var5.prepare$v26_1(var4, this.renderState$v26_1, var6);
         }

         var3.cancel();
      }
   }

   @Inject(
      method = {"prepare"},
      at = {@At("HEAD")}
   )
   private void lunar$closeUnusedLunarPipRenderers(CallbackInfo var1) {
      if (this.lunar$pipRenderers != null && !this.lunar$pipRenderers.isEmpty()) {
         Iterator var2 = this.lunar$pipRenderers.entrySet().iterator();

         while (var2.hasNext()) {
            Entry var3 = (Entry)var2.next();
            if (!this.lunar$pipUsedKeys.contains(var3.getKey())) {
               this.lunar$closeQuietly((AutoCloseable)var3.getValue());
               var2.remove();
            }
         }

         this.lunar$pipUsedKeys.clear();
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void lunar$closeLunarPipRenderers(CallbackInfo var1) {
      if (this.lunar$pipRenderers != null) {
         this.lunar$pipRenderers.values().forEach(this::lunar$closeQuietly);
         this.lunar$pipRenderers.clear();
         this.lunar$pipUsedKeys.clear();
      }
   }

   @Unique
   private void lunar$closeQuietly(AutoCloseable var1) {
      try {
         var1.close();
      } catch (Exception var3) {
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.error(
            "Failed to close Lunar picture-in-picture renderer", var3
         );
      }
   }
}
