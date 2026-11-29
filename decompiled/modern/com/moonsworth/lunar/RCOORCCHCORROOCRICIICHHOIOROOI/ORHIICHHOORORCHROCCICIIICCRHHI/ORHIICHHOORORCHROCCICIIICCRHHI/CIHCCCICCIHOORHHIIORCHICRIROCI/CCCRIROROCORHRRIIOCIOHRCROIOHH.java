package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({ModelPart.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @ModifyVariable(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      ordinal = 0,
      argsOnly = true
   )
   private float lunar$render$1_16_1$r(float var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICIRIHIHICHRCICCCHORCIHCORROO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH();
      int var3 = var2.ICCOICCCOIIHCOOIHOCOROCOROCRHC();
      return var2.isEnabled() && var3 != -1 ? (float)(var3 >> 16 & 0xFF) / 255.0F : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @ModifyVariable(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      ordinal = 1,
      argsOnly = true
   )
   private float lunar$render$1_16_1$g(float var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICIRIHIHICHRCICCCHORCIHCORROO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH();
      int var3 = var2.ICCOICCCOIIHCOOIHOCOROCOROCRHC();
      return var2.isEnabled() && var3 != -1 ? (float)(var3 >> 8 & 0xFF) / 255.0F : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @ModifyVariable(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      ordinal = 2,
      argsOnly = true
   )
   private float lunar$render$1_16_1$b(float var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICIRIHIHICHRCICCCHORCIHCORROO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH();
      int var3 = var2.ICCOICCCOIIHCOOIHOCOROCOROCRHC();
      return var2.isEnabled() && var3 != -1 ? (float)(var3 & 0xFF) / 255.0F : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @ModifyVariable(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      ordinal = 3,
      argsOnly = true
   )
   private float lunar$render$1_16_1$a(float var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICIRIHIHICHRCICCCHORCIHCORROO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH();
      int var3 = var2.ICCOICCCOIIHCOOIHOCOROCOROCRHC();
      return var2.isEnabled() && var3 != -1 ? (float)(var3 >> 24 & 0xFF) / 255.0F : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @ModifyVariable(
      method = {"render$v1_21_0"},
      at = {@At("HEAD")},
      ordinal = 2,
      argsOnly = true
   )
   private int lunar$render$1_21_0(int var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICIRIHIHICHRCICCCHORCIHCORROO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH();
      int var3 = var2.ICCOICCCOIIHCOOIHOCOROCOROCRHC();
      return var2.isEnabled() && var3 != -1 ? var3 : var1;
   }
}
