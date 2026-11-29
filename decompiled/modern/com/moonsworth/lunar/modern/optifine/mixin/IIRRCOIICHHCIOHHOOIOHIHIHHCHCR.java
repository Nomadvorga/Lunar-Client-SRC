package com.moonsworth.lunar.modern.optifine.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.multiplayer.ClientLevel;
import net.optifine.shaders.Shaders;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({Shaders.class})
public abstract class IIRRCOIICHHCIOHHOOIOHIHIHHCHCR {
   @WrapOperation(
      method = {"beginRender"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/System;currentTimeMillis()J"
      )}
   )
   private static long lunar$rewindSystemTime(Operation<Long> var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getSystemTime()
         : (Long)var0.call(new Object[0]);
   }

   @WrapOperation(
      method = {"beginRender"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"
      )}
   )
   private static float lunar$getRainStrength(ClientLevel var0, float var1, Operation<Float> var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOICRHIIHIORCOIORIHIHORROROCHC();
         return var3.isEnabled()
               && var3.ORHIHROOCHHIOCRHICCHCIHCICCCOH().get()
                  == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RAIN
            ? var3.CHCCIHHOICHRCROHROHRHRRCCIIICO()
            : (Float)var2.call(new Object[]{var0, var1});
      } else {
         return (Float)var2.call(new Object[]{var0, var1});
      }
   }
}
