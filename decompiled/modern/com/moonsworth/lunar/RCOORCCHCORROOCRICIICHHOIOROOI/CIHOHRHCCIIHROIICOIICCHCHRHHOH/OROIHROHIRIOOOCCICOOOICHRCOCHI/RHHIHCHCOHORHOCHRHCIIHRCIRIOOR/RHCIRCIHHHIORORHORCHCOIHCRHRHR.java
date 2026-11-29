package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import org.joml.Matrix4fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({RenderSystem.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 21
   )
   @Mutable
   @Accessor("modelViewStack$v1_17_0")
   static void bridge$setModelViewStack$v1_17_0(PoseStack var0) {
      throw new AssertionError();
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Mutable
   @Accessor("modelViewStack$v1_20_5")
   static void bridge$setModelViewStack$v1_20_5(Matrix4fStack var0) {
      throw new AssertionError();
   }
}
