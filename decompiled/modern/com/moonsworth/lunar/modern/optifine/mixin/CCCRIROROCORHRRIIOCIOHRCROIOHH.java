package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 7,
   max = 23
)
@Mixin({BufferSource.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public RenderType c;

   @Shadow
   public abstract void endBatch(RenderType var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 9
   )
   @Shadow
   public abstract void endLastBatch$v1_17_1();

   public void bridge$endLastBatch() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 7) {
         if (this.c != null) {
            this.endBatch(this.c);
         }
      } else {
         this.endLastBatch$v1_17_1();
      }
   }
}
