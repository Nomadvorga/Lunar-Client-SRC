package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.core.MappedRegistry_v1_19_3;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({MappedRegistry_v1_19_3.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @WrapOperation(
      method = {"freeze"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;isEmpty()Z"
      )}
   )
   private boolean bridge$ignoreErrors(List<Identifier> var1, Operation<Boolean> var2) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.get() > 0
         || (Boolean)var2.call(new Object[]{var1});
   }
}
