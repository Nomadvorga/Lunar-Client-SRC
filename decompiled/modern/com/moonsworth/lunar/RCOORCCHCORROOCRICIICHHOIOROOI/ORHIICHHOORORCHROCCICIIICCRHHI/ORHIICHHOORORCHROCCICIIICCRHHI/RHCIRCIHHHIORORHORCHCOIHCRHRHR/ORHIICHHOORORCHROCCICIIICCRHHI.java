package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.lib.adventure.key.Key;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin({Key.class})
public interface ORHIICHHOORORCHROCCICIIICCRHHI {
   @Overwrite
   static Key key(String var0, String var1) {
      return (Key)Identifier.newInstance(var0, var1);
   }
}
