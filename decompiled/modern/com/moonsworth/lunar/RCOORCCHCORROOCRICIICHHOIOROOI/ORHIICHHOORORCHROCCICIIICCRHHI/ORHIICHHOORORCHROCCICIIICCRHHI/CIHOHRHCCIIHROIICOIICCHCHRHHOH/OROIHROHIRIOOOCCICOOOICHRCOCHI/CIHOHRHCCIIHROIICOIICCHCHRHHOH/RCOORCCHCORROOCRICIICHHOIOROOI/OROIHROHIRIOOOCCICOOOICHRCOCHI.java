package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9;
import net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.EntryBase;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.Entry;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry;
import net.minecraft.client.renderer.RenderPipelines;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin({PackEntry.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI extends Entry {
   @Final
   @Shadow
   public net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry pack;

   private OROIHROHIRIOOOCCICOOOICHRCOCHI(TransferableSelectionList_v1_21_9 var1) {
      Objects.requireNonNull(var1);
      super(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"renderContent$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/packs/PackSelectionModel_v1_16_5$Entry;canSelect()Z",
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void lunar$render$v1_21_9(GuiGraphics var1, int var2, int var3, boolean var4, float var5, CallbackInfo var6) {
      this.lunar$render((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, var2, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractContent$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/packs/PackSelectionModel_v1_16_5$Entry;canSelect()Z",
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void lunar$render$v26_1(GuiGraphicsExtractor var1, int var2, int var3, boolean var4, float var5, CallbackInfo var6) {
      this.lunar$render((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, var2, var6);
   }

   @Unique
   private void lunar$render(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, int var2, CallbackInfo var3) {
      if ((Boolean)com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .OICIOIIRCRIHRICCRIIOCOIOICRHOI()
            .get()
         && this.pack.getCompatibility().isCompatible()) {
         if (this.pack instanceof EntryBase && !this.pack.isSelected()) {
            RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4 = (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)((EntryBase)this.pack).pack;
            com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
               .RHICICHRIORCICHIHOORCOCIRHCICR()
               .RCOORCCHCORROOCRICIICHHOIOROOI(var4)
               .ifPresent(
                  var4x -> {
                     var3.cancel();
                     int var5 = this.getContentX$v1_21_9() - 1;
                     int var6 = this.getContentY$v1_21_9() - 1;
                     int var7 = this.getContentRight$v1_21_9() + 1;
                     int var8 = this.getContentBottom$v1_21_9() + 1;
                     boolean var9 = var2 - var5 < 32;
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                        ((GuiGraphicsExtractor)var1)
                           .blitSprite$v26_3(
                              RenderPipelines.GUI_TEXTURED$v26_3,
                              var9 ? TransferableSelectionList_v1_21_9.SELECT_HIGHLIGHTED_SPRITE : TransferableSelectionList_v1_21_9.SELECT_SPRITE,
                              var5,
                              var6,
                              32,
                              32
                           );
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                        ((GuiGraphicsExtractor)var1)
                           .blitSprite$v26_1(
                              RenderPipelines.GUI_TEXTURED$v1_21_5,
                              var9 ? TransferableSelectionList_v1_21_9.SELECT_HIGHLIGHTED_SPRITE : TransferableSelectionList_v1_21_9.SELECT_SPRITE,
                              var5,
                              var6,
                              32,
                              32
                           );
                     } else {
                        ((GuiGraphics)var1)
                           .blitSprite$v1_21_6(
                              RenderPipelines.GUI_TEXTURED$v1_21_5,
                              var9 ? TransferableSelectionList_v1_21_9.SELECT_HIGHLIGHTED_SPRITE : TransferableSelectionList_v1_21_9.SELECT_SPRITE,
                              var5,
                              var6,
                              32,
                              32
                           );
                     }

                     CIHOHRHCCIIHROIICOIICCHCHRHHOH var10 = new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
                     com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                        .RHICICHRIORCICHIHOORCOCIRHCICR()
                        .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var4x, var5, var6, var7 - var5, var8 - var6);
                  }
               );
         }
      }
   }
}
