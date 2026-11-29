package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.renderpearl.backend.opengl.GlTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({GlTexture.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Unique
   private boolean lunar$borrowed;

   @Override
   public void lunar$setBorrowed(boolean var1) {
      this.lunar$borrowed = var1;
   }

   @Override
   public boolean lunar$isBorrowed() {
      return this.lunar$borrowed;
   }

   @WrapWithCondition(
      method = {"destroyImmediately"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/backend/opengl/GlStateManager;_deleteTexture(I)V"
      )}
   )
   private boolean lunar$keepBorrowedTexture(int var1) {
      return !this.lunar$borrowed;
   }
}
