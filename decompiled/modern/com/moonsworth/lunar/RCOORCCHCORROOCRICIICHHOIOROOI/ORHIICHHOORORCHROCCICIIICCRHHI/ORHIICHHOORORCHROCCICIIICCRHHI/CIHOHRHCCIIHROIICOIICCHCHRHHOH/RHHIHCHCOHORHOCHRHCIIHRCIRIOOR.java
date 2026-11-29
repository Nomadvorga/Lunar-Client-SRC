package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.WrapWithCondition;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.moonsworth.lunar.client.CIICOCHROOOORCCICIOIOHIOCCROHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KeyMapping.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapWithCondition(
      method = {"resetMapping"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
      )}
   )
   private static <K, V> boolean lunar$hideExternalModKeybinds(Map var0, K var1, V var2) {
      KeyMapping var3 = (KeyMapping)var2;
      return lunar$hideExternalModKeybindings(var3, var3.category$v1_16_1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapWithCondition(
      method = {"resetMapping"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyMapping;registerMapping$v1_21_9(Lcom/mojang/blaze3d/platform/InputConstants$Key;)V"
      )}
   )
   private static boolean lunar$hideExternalModKeybinds_v1_21_9(KeyMapping var0, Key var1) {
      return lunar$hideExternalModKeybindings(var0, var0.getCategory$v1_21_9().id().getPath());
   }

   @Unique
   private static boolean lunar$hideExternalModKeybindings(KeyMapping var0, String var1) {
      HCCOHCHROCCHIOOHCORCHCOORICRIO var2 = (HCCOHCHROCCHIOOHCORCHCOORICRIO)HCCOHCHROCCHIOOHCORCHCOORICRIO.HHOIHCHOHHCICRHCOIIRIRCIOOOOCO
         .inverse()
         .get(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var0
         );
      return var2 != null && var2.RIIHCRICOCOROOCCORHOOCCCRRHCCI()
         ? false
         : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
            && (
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() == null
                  || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .OOCCCHRIIRROIHIHHIHIIRCHRCIRII()
                     .contains(var1)
            );
   }

   @Inject(
      method = {"setKey"},
      at = {@At("TAIL")}
   )
   private void impl$onSetKeyCode(Key var1, CallbackInfo var2) {
      HCCOHCHROCCHIOOHCORCHCOORICRIO var3 = (HCCOHCHROCCHIOOHCORCHCOORICRIO)HCCOHCHROCCHIOOHCORCHCOORICRIO.HHOIHCHOHHCICRHCOIIRIRCIOOOOCO
         .inverse()
         .get(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this
         );
      if (var3 != null) {
         var3.CHRCHOIOIOIHHCCHHRIOOIORHOHIHO(
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this)
               .bridge$getKey()
         );
      }

      OHOIRHHIIHOICOHCOCICHIOHICCCOH.HCOOROHOIIOIHHCIIHCICROROOOHRH(this);
   }
}
