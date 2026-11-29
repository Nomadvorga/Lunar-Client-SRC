package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({BlockEntityRenderDispatcher.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderBlockEntity(BlockEntity var1, float var2, PoseStack var3, MultiBufferSource var4, CallbackInfo var5) {
      if (this.lunar$rewindChecks()) {
         var5.cancel();
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIICIICHOHRCHCROCRICICOCOCHHIO()
            .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
         if (var6.isEnabled()
            && var6.IIOOORORRCHOCCIHHHOCIIIHHIICRR()
            && !var6.IIRHRIOCCOHHROICIHOCRHCRRHIHIH()
               .contains(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.getBlockState()
                     .getBlock()
               )) {
            var5.cancel();
         } else {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
            if (!com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var7.bridge$getBlockType())) {
               var5.cancel();
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"submit$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private <S extends BlockEntityRenderState> void lunar$renderBlockEntity$v1_21_9(
      S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5
   ) {
      this.lunar$renderBlockEntity(var1, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"submit$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private <S extends BlockEntityRenderState> void lunar$renderBlockEntity$v26_1(
      S var1, PoseStack var2, SubmitNodeCollector var3, net.minecraft.client.renderer.state.level.CameraRenderState var4, CallbackInfo var5
   ) {
      this.lunar$renderBlockEntity(var1, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   private <S extends BlockEntityRenderState> void lunar$renderBlockEntity(S var1, CallbackInfo var2) {
      if (this.lunar$rewindChecks()) {
         var2.cancel();
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIICIICHOHRCHCROCRICICOCOCHHIO()
            .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
         if (var3.isEnabled()
            && var3.IIOOORORRCHOCCIHHHOCIIIHHIICRR()
            && !var3.IIRHRIOCCOHHROICIHOCRHCRRHIHIH()
               .contains(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.blockState.getBlock()
               )) {
            var2.cancel();
         } else {
            if (!com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  null,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.blockState.getBlock()
               )) {
               var2.cancel();
            }
         }
      }
   }

   @Unique
   private boolean lunar$rewindChecks() {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var1.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = var1.CIRCRIROCCCOORROOHCCCOIOCOICII().OHRCHIOICIIHRHCOOICIOHOOOIIHHH();
         return var2.ORCIIHRCIRICIICHHCCHCIIHHRIOII().get() && !var2.CCORHCOOHHCRHCOHICHCRROCHIHRCO().get()
            ? true
            : (Boolean)var2.IRCHROICIIIRCRCHOCOORIHCCCIROH().get() && (Boolean)var2.IOCCOIIOICCCOCROIOHIRHHHCRORCH().get();
      } else {
         return false;
      }
   }
}
