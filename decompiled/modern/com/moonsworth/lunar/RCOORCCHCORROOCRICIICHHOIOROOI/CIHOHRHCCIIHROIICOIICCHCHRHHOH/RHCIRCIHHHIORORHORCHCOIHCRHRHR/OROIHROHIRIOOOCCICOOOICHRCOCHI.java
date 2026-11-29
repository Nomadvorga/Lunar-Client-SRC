package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.authlib.properties.Property;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Property.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI implements CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   @Final
   private String name;
   @Shadow
   @Final
   private String value;
   @Shadow
   @Final
   private String signature;

   public String bridge$getName() {
      return this.name;
   }

   public String bridge$getValue() {
      return this.value;
   }

   public String bridge$getSignature() {
      return this.signature;
   }
}
