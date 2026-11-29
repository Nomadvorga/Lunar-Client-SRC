package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.renderer.EffectInstance;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({EffectInstance.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public String name;

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @ModifyVariable(
      method = {"<init>(Lnet/minecraft/server/packs/resources/ResourceManager;Ljava/lang/String;)V"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private static ResourceManager lunar$injectCustomResourceProvider(ResourceManager var0, @Local(argsOnly = true) String var1) {
      String var2 = "lunar-shaders/";
      if (var1.startsWith(var2)) {
         var1 = var1.substring(var2.length());
      }

      return (ResourceManager)(!RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHHCOROIOHRRRHCIRIHOROHCRCHOH(var1)
         ? var0
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICHOCHCOIHCRRCOHIRIHHOROCHIOOO);
   }
}
