package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import org.apache.logging.log4j.core.net.JndiManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin({JndiManager.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Overwrite
   public <T> T lookup(String var1) {
      return null;
   }
}
