package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Minecraft.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public abstract void stop();

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void test$start(CallbackInfo var1) {
      com.moonsworth.lunar.ichor.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HOHCICRCRCCOIHRHIRCRROIORCCHII(this);
   }

   @Inject(
      method = {"runTick"},
      at = {@At("RETURN")}
   )
   private void test$end(CallbackInfo var1) {
      System.out.println("[Test] Returning early in Minecraft#startGame");
      this.stop();
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCCIOIRCRIOHCICCCCIHOHHOOIIRO();
   }
}
