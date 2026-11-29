package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel_v1_16_1;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.RenderLayerParent_v1_16_1;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.RenderLayer_v1_16_1;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({LivingEntityRenderer_v1_16_1.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH<T extends LivingEntity, M extends EntityModel_v1_16_1<T>>
   extends EntityRenderer_v1_16_1<T>
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH,
   RenderLayerParent_v1_16_1<T, M> {
   @Final
   @Shadow
   public List<RenderLayer_v1_16_1<T, M>> layers;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Unique
   private boolean bridge$containsVboLayer;

   @Shadow
   public abstract boolean addLayer(RenderLayer_v1_16_1<T, M> var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public CRROROCORRCIRRHIIORHICIRIHICIH(Context var1) {
      super(var1);
   }

   public void bridge$addLayer(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      boolean var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && var1.HRRHIHCOICHIOHORICOCHIRIRRICOR()) {
         this.bridge$containsVboLayer = true;
      }

      this.addLayer(
         new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI(
            this, var1
         )
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getLayerCape() {
      for (RenderLayer_v1_16_1 var2 : this.layers) {
         if (var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
            )
          {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)var2;
         }
      }

      return null;
   }

   public boolean bridge$containsVboLayer() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && this.bridge$containsVboLayer;
   }

   public void bridge$renderName(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      double var2,
      double var4,
      double var6,
      float var8,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var9,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var10,
      float var11
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            Minecraft.instance.font,
            var1,
            var1.bridge$getDisplayNameComponent(),
            var4,
            (PoseStack)var9,
            var10,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
         );
      }
   }
}
