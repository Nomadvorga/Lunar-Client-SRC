package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen.LanguageSelectionList.Entry;
import net.minecraft.client.resources.language.LanguageInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Entry.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @Final
   @Shadow
   public LanguageInfo language$v1_16_1;
   @Final
   @Shadow
   public String code$v1_19_4;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1", "method_25343"},
      at = {@At("RETURN")}
   )
   private void lunar$drawSlot_v1_16_1(
      PoseStack var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10, CallbackInfo var11
   ) {
      this.lunar$drawLunarStar(null, var1, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 32
   )
   @Inject(
      method = {"render$v1_20_0", "method_25343"},
      at = {@At("RETURN")}
   )
   private void lunar$drawSlot_v1_20_0(
      GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10, CallbackInfo var11
   ) {
      this.lunar$drawLunarStar((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"renderContent$v1_21_9"},
      at = {@At("RETURN")}
   )
   private void lunar$drawSlot_v1_21_9(GuiGraphics var1, int var2, int var3, boolean var4, float var5, CallbackInfo var6) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var7 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
      net.minecraft.client.gui.components.AbstractSelectionList.Entry var8 = (net.minecraft.client.gui.components.AbstractSelectionList.Entry)this;
      this.lunar$drawLunarStar(var7, (PoseStack)var7.bridge$getPoseStack(), var8.getContentY$v1_21_9());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractContent$v26_1"},
      at = {@At("RETURN")}
   )
   private void lunar$drawSlot_v26_1(GuiGraphicsExtractor var1, int var2, int var3, boolean var4, float var5, CallbackInfo var6) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var7 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
      net.minecraft.client.gui.components.AbstractSelectionList.Entry var8 = (net.minecraft.client.gui.components.AbstractSelectionList.Entry)this;
      this.lunar$drawLunarStar(var7, (PoseStack)var7.bridge$getPoseStack(), var8.getContentY$v1_21_9());
   }

   @Unique
   private void lunar$drawLunarStar(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, PoseStack var2, int var3) {
      String var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? this.code$v1_19_4 : this.language$v1_16_1.code$v1_16_1;
      boolean var5 = false;

      for (com.moonsworth.lunar.client.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 : com.moonsworth.lunar.client.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.values()) {
         if (var9.getFileName().equalsIgnoreCase(var4)) {
            var5 = true;
            break;
         }
      }

      if (var5) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var10 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
            .bridge$getRenderBuffers()
            .bridge$bufferSource();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var11 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
            )
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10)
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
            .OHROIIIOCIRHIHCIOOICCHHCROCIII();
         Screen var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? Minecraft.getInstance().gui.screen$v26_2 : Minecraft.getInstance().screen$v1_16_1;
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var11,
            com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.IORROCIHHIRHCCORHIRCIHRICOOHCH,
            (float)var12.width / 2.0F - 130.0F,
            (float)var3,
            14.0F,
            14.0F,
            -1
         );
      }
   }
}
