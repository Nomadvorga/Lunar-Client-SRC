package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.renderer.ShaderDefines;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({ShaderDefines.class})
public class OOCOCHORHCRCROHCICCHIIRCHCOIIR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public Map<String, String> values;
   @Final
   @Shadow
   public Set<String> flags;

   public Map<String, String> bridge$values() {
      return this.values;
   }

   public Collection<String> bridge$flags() {
      return this.flags;
   }
}
