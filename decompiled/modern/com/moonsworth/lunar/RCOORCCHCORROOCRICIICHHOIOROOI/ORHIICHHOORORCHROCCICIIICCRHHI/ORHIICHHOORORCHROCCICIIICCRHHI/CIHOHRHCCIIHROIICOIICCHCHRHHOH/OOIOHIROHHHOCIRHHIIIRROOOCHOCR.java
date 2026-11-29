package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.util.CICIRIHIHICHRCICCCHORCIHCORROO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ScrollWheelHandler;
import org.joml.Vector2i;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({ScrollWheelHandler.class})
public class OOIOHIROHHHOCIRHHIIIRROOOCHOCR {
   @Shadow
   public double accumulatedScrollY;

   @Inject(
      method = {"onMouseScroll"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/ScrollWheelHandler;accumulatedScrollY:D",
         opcode = 181,
         shift = Shift.BEFORE,
         ordinal = 2
      )},
      cancellable = true
   )
   private void lunar$postEventScrollSwapItem$v1_20_2(double var1, double var3, CallbackInfoReturnable<Vector2i> var5) {
      double var6 = this.accumulatedScrollY;
      if (CICIRIHIHICHRCICCCHORCIHCORROO.isMacos() && var6 == 0.0 && var1 != 0.0) {
         var6 = var1;
      }

      double var8 = var6;
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI var10 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var8
               )
         );
      if (var10 != null && var10.isCancelled()
         || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
               .IORHRIIRCIIOIHCHHOOHOOIRRICROI()
               .get()
            && (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? Minecraft.getInstance().gui.screen$v26_2 : Minecraft.getInstance().screen$v1_16_1) == null) {
         this.accumulatedScrollY = 0.0;
         var5.setReturnValue(new Vector2i(0, 0));
      }
   }
}
