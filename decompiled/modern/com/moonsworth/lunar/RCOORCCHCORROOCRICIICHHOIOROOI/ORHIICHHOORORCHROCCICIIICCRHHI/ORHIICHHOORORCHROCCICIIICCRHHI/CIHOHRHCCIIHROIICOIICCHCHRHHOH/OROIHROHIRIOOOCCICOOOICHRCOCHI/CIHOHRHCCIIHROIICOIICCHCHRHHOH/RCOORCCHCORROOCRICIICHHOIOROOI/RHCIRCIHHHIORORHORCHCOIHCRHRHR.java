package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_16_1;
import net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_1.Entry;
import net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_1.EntryBase;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_16_1.PackEntry;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.server.packs.repository.PackCompatibility;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 32
)
@Mixin({PackEntry.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public Entry pack$v1_16_1;
   @Final
   @Shadow
   public net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry pack$v1_16_5;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiComponent;blit(Lcom/mojang/blaze3d/vertex/PoseStack;IIFFIIII)V",
         ordinal = 1,
         shift = Shift.AFTER
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiComponent;blit(Lcom/mojang/blaze3d/vertex/PoseStack;IIFFIIII)V",
         ordinal = 2,
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void lunar$render$1_16_1(
      PoseStack var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10, CallbackInfo var11
   ) {
      if ((Boolean)com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
         .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
         .OICIOIIRCRIHRICCRIIOCOIOICRHOI()
         .get()) {
         PackCompatibility var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6 ? this.pack$v1_16_1.getCompatibility() : this.pack$v1_16_5.getCompatibility();
         if (var12.isCompatible()) {
            if ((OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION != 6 || !this.pack$v1_16_1.isSelected() && this.pack$v1_16_1 instanceof EntryBase)
               && !this.pack$v1_16_5.isSelected()
               && this.pack$v1_16_5 instanceof net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.EntryBase) {
               RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var13 = (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)(
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6
                     ? ((EntryBase)this.pack$v1_16_1).pack
                     : ((net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.EntryBase)this.pack$v1_16_5).pack
               );
               com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                  .RHICICHRIORCICHIHOORCOCIRHCICR()
                  .RCOORCCHCORROOCRICIICHHOIOROOI(var13)
                  .ifPresent(
                     var6x -> {
                        var11.cancel();
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var7x = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                           .OROIHROHIRIOOOCCICOOOICHRCOCHI((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1)
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                                 .bridge$getRenderBuffers()
                                 .bridge$bufferSource()
                           )
                           .ORHIICHHOORORCHROCCICIIICCRHHI(
                              com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                           )
                           .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
                           .OHROIIIOCIRHIHCIOOICCHHCROCIII();
                        com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                           .RHICICHRIORCICHIHOORCOCIRHCICR()
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7x, var6x, var4, var3, var5, var6);
                     }
                  );
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/packs/PackSelectionModel_v1_16_5$Entry;canSelect()Z",
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void lunar$render$1_20_0(
      GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10, CallbackInfo var11
   ) {
      if ((Boolean)com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .OICIOIIRCRIHRICCRIIOCOIOICRHOI()
            .get()
         && this.pack$v1_16_5.getCompatibility().isCompatible()) {
         if (this.pack$v1_16_5 instanceof net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.EntryBase && !this.pack$v1_16_5.isSelected()) {
            RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var12 = (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)((net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.EntryBase)this.pack$v1_16_5)
               .pack;
            com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
               .RHICICHRIORCICHIHOORCOCIRHCICR()
               .RCOORCCHCORROOCRICIICHHOIOROOI(var12)
               .ifPresent(
                  var7x -> {
                     var11.cancel();
                     boolean var8x = var7 - var4 < 32;
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                        var1.blitSprite$v1_21_6(
                           RenderPipelines.GUI_TEXTURED$v1_21_5,
                           var8x
                              ? TransferableSelectionList_v1_16_1.SELECT_HIGHLIGHTED_SPRITE$v1_20_2
                              : TransferableSelectionList_v1_16_1.SELECT_SPRITE$v1_20_2,
                           var4,
                           var3,
                           32,
                           32
                        );
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
                        var1.blitSprite$v1_21_2(
                           RenderType::guiTextured$v1_21_2,
                           var8x
                              ? TransferableSelectionList_v1_16_1.SELECT_HIGHLIGHTED_SPRITE$v1_20_2
                              : TransferableSelectionList_v1_16_1.SELECT_SPRITE$v1_20_2,
                           var4,
                           var3,
                           32,
                           32
                        );
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                        var1.blitSprite$v1_20_2(
                           var8x
                              ? TransferableSelectionList_v1_16_1.SELECT_HIGHLIGHTED_SPRITE$v1_20_2
                              : TransferableSelectionList_v1_16_1.SELECT_SPRITE$v1_20_2,
                           var4,
                           var3,
                           32,
                           32
                        );
                     } else {
                        var1.blit$v1_20_0(
                           TransferableSelectionList_v1_16_1.ICON_OVERLAY_LOCATION$v1_16_1, var4, var3, 0.0F, var8x ? 32.0F : 0.0F, 32, 32, 256, 256
                        );
                     }

                     CIORRIHHOHCOOOHRIIRORCORIIOIRH var9x = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
                     Object var10x;
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                        var10x = new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var9x);
                     } else {
                        var10x = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var9x)
                           .OROIHROHIRIOOOCCICOOOICHRCOCHI(var9x.bridge$getPoseStack())
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var9x.bridge$getBufferSource())
                           .ORHIICHHOORORCHROCCICIIICCRHHI(
                              com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                           )
                           .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
                           .OHROIIIOCIRHIHCIOOICCHHCROCIII();
                     }

                     var10x.push();
                     var10x.CRROROCORRCIRRHIIORHICIRIHICIH(0.0F, 0.0F, 10.0F);
                     com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                        .RHICICHRIORCICHIHOORCOCIRHCICR()
                        .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var10x,
                           var7x,
                           var4,
                           var3,
                           var5,
                           var6
                        );
                     var10x.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0x -> var0x.RCHHRCHROICOHCCCHIIHOIHRCIHORO().ORCHHROHIHOORHOHHCRRCOOIROCCIC());
                     var10x.pop();
                  }
               );
         }
      }
   }
}
