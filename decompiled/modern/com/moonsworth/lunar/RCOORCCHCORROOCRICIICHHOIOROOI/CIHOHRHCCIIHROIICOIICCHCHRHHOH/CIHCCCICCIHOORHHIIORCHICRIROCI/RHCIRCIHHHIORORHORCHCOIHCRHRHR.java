package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHCCCICCIHOORHHIIORCHICRIROCI;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ResourceKey.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Invoker("create")
   static <T> ResourceKey<T> bridge$create(Identifier var0, Identifier var1) {
      throw new AssertionError();
   }
}
