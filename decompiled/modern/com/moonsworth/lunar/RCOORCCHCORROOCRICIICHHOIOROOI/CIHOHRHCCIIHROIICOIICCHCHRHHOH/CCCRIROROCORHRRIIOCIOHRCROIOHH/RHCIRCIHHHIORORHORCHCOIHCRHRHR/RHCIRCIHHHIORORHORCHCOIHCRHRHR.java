package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.component.DataComponentMap.Builder;
import net.minecraft.resources.ResourceKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin(
   targets = {"net/minecraft/core/component/DataComponentInitializers$InitializerEntry"}
)
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Invoker("key")
   ResourceKey<?> bridge$key$v26_1();

   @Invoker("run")
   void bridge$run$v26_1(Builder var1, Provider var2);
}
