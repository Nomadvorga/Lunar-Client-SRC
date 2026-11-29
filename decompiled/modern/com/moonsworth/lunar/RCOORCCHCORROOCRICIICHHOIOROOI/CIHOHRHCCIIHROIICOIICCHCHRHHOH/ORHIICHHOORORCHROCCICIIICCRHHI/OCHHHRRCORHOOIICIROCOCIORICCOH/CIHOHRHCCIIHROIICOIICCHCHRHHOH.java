package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KeyboardInput.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends ClientInput implements CRHHIICHIHHRROHRRHCORCOHRCHCIO {
   @Inject(
      method = {"tick$v1_16_1", "tick$v1_19_pre", "tick$v1_21_4"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$postMovementInputEvent(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.class,
            this::lunar$createMovementInputEvent
         );
      if (var2 != null && var2.isCancelled()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
               this.moveVector$v1_21_5 = new Vec2(var2.IRROHROOIHHHOIOHCORCIHHRRCCIIC(), var2.ROOOHOIOORCOHRICICICOROHOOHCHH());
            } else {
               this.forwardImpulse$v1_16_1 = var2.ROOOHOIOORCOHRICICICOROHOOHCHH();
               this.leftImpulse$v1_16_1 = var2.IRROHROOIHHHOIOHCORCIHHRRCCIIC();
            }

            this.keyPresses$v1_21_2 = new Input(
               var2.CIHRROCHIHOIRHIHHHCCIOHHCRIOHC(),
               var2.CHHRHHCHRROICHIIHHOOCOIOIROORC(),
               var2.OHOHOCHRCIOHCIOORCRIRIOROCCCCI(),
               var2.IOROIHHRROOCOICCRHOOHRIRHIHIRC(),
               var2.isJumping(),
               var2.isSneaking(),
               var2.isSprinting()
            );
         } else {
            this.forwardImpulse$v1_16_1 = var2.ROOOHOIOORCOHRICICICOROHOOHCHH();
            this.leftImpulse$v1_16_1 = var2.IRROHROOIHHHOIOHCORCIHHRRCCIIC();
            this.up$v1_16_1 = var2.CIHRROCHIHOIRHIHHHCCIOHHCRIOHC();
            this.down$v1_16_1 = var2.CHHRHHCHRROICHIIHHOOCOIOIROORC();
            this.left$v1_16_1 = var2.OHOHOCHRCIOHCIOORCRIRIOROCCCCI();
            this.right$v1_16_1 = var2.IOROIHHRROOCOICCRHOOHRIRHIHIRC();
            this.jumping$v1_16_1 = var2.isJumping();
            this.shiftKeyDown$v1_16_1 = var2.isSneaking();
         }

         var1.cancel();
      }
   }

   @Unique
   private com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH lunar$createMovementInputEvent() {
      float var1;
      float var2;
      boolean var3;
      boolean var4;
      boolean var5;
      boolean var6;
      boolean var7;
      boolean var8;
      boolean var9;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         Input var10 = this.keyPresses$v1_21_2;
         var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.moveVector$v1_21_5.y : this.forwardImpulse$v1_16_1;
         var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.moveVector$v1_21_5.x : this.leftImpulse$v1_16_1;
         var3 = var10.jump;
         var4 = var10.shift;
         var5 = var10.sprint;
         var6 = var10.forward;
         var7 = var10.backward;
         var8 = var10.left;
         var9 = var10.right;
      } else {
         var1 = this.forwardImpulse$v1_16_1;
         var2 = this.leftImpulse$v1_16_1;
         var3 = this.jumping$v1_16_1;
         var4 = this.shiftKeyDown$v1_16_1;
         var5 = false;
         var6 = this.up$v1_16_1;
         var7 = this.down$v1_16_1;
         var8 = this.left$v1_16_1;
         var9 = this.right$v1_16_1;
      }

      return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         var1, var2, var3, var4, var5, var6, var7, var8, var9
      );
   }
}
