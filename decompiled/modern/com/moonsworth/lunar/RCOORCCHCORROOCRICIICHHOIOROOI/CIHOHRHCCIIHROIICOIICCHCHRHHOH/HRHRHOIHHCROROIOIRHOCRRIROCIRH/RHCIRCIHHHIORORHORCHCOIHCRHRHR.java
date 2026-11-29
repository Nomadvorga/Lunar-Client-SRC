package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HRHRHOIHHCROROIOIRHOCRRIROCIRH;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.Registry_v1_19_3;
import net.minecraft.tags.TagNetworkSerialization;
import net.minecraft.tags.TagNetworkSerialization.NetworkPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 11
)
@Mixin({TagNetworkSerialization.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11,
      max = 14
   )
   @Invoker("serializeToNetwork$v1_18_2")
   static <T> NetworkPayload bridge$serializeToNetwork$v1_18_2(Registry_v1_16_1<T> var0) {
      throw new AssertionError();
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Invoker("serializeToNetwork$v1_19_3")
   static <T> NetworkPayload bridge$serializeToNetwork$v1_19_3(Registry_v1_19_3<T> var0) {
      throw new AssertionError();
   }
}
