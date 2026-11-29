package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.Function;
import net.minecraft.client.renderer.chunk.ChunkSectionLayerGroup;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
@Mixin({ChunkSectionsToRender.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Inject(
      method = {"renderGroup$v1_21_6", "renderGroup$v1_21_11", "renderGroup$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindRenderBlocks(CallbackInfo var1) {
      if (!this.lunar$rewindWorldRenderingCheck(var0 -> (Boolean)var0.CCORHCOOHHCRHCOHICHCRROCHIHRCO().get())
         || !this.lunar$rewindChromaKeyingCheck(var0 -> (Boolean)var0.IOCCOIIOICCCOCROIOHIRHHHCRORCH().get())) {
         var1.cancel();
      }
   }

   @Unique
   private boolean lunar$rewindWorldRenderingCheck(
      Function<com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR, Boolean> var1
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR var3 = var2.CIRCRIROCCCOORROOHCCCOIOCOICII()
            .OHRCHIOICIIHRHCOOICIOHOOOIIHHH();
         if ((Boolean)var3.ORCIIHRCIRICIICHHCCHCIIHHRIOII().get()) {
            return (Boolean)var1.apply(var3);
         }
      }

      return true;
   }

   @Unique
   private boolean lunar$rewindChromaKeyingCheck(
      Function<com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR, Boolean> var1
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR var3 = var2.CIRCRIROCCCOORROOHCCCOIOCOICII()
            .OHRCHIOICIIHRHCOOICIOHOOOIIHHH();
         if ((Boolean)var3.IRCHROICIIIRCRCHOCOORIHCCCIROH().get()) {
            return !(Boolean)var1.apply(var3);
         }
      }

      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"renderGroup$v1_21_11", "renderLayers$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$stopRenderingChunks(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LEVEL
         .shouldCancel()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 39,
      devOnly = true
   )
   @WrapMethod(
      method = {"renderGroup$v1_21_11"}
   )
   private void lunar$markTerrainRender$v1_21_11(ChunkSectionLayerGroup var1, GpuSampler var2, Operation<Void> var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
         .IROOHRICRICIIIIIRHOHCRRRICHORO(var1.label());
      var3.call(new Object[]{var1, var2});
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().HHOHIHRIOCCICHICHRCCOCOHOCRIIC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40,
      devOnly = true
   )
   @WrapMethod(
      method = {"renderGroup$v26_3"}
   )
   private void lunar$markTerrainRender$v26_3(
      ChunkSectionLayerGroup var1,
      RenderPass var2,
      com.mojang.renderpearl.api.textures.GpuSampler var3,
      GpuTextureView var4,
      boolean var5,
      Operation<Void> var6
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
         .IROOHRICRICIIIIIRHOHCRRRICHORO(var1.label());
      var6.call(new Object[]{var1, var2, var3, var4, var5});
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().HHOHIHRIOCCICHICHRCCOCOHOCRIIC();
   }
}
