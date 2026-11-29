package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.opengl.GlTransientMemory.PersistentMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
@Mixin({PersistentMapping.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @ModifyConstant(
      method = {"<init>(Lcom/mojang/blaze3d/opengl/GlDevice;Lcom/mojang/blaze3d/opengl/GlCommandEncoder;)V"},
      constant = {@Constant(
         intValue = 2
      )}
   )
   private int lunar$initResizeFences(int var1) {
      return 3;
   }
}
