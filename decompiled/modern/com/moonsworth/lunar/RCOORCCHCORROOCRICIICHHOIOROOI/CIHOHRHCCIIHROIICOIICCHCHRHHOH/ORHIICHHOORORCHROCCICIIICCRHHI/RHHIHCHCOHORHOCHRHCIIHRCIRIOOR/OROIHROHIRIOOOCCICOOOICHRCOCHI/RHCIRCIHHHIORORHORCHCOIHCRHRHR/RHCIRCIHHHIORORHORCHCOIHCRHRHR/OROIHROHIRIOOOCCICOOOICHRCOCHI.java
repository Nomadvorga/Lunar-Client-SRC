package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.DiscardedPayload;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 22
)
@Mixin({DiscardedPayload.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI implements RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Unique
   public byte[] lunar$data;

   @Inject(
      method = {"lambda$codec$0$v1_20_5(Lnet/minecraft/network/protocol/common/custom/DiscardedPayload;Lnet/minecraft/network/FriendlyByteBuf;)V"},
      at = {@At("HEAD")}
   )
   private static void lunar$write(DiscardedPayload var0, FriendlyByteBuf var1, CallbackInfo var2) {
      ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var0).bridge$writePayload((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1);
   }

   @Redirect(
      method = {"lambda$codec$1$v1_20_5(ILnet/minecraft/resources/Identifier;Lnet/minecraft/network/FriendlyByteBuf;)Lnet/minecraft/network/protocol/common/custom/DiscardedPayload;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/FriendlyByteBuf;skipBytes$v1_20_2(I)Lnet/minecraft/network/FriendlyByteBuf;"
      )}
   )
   private static FriendlyByteBuf lunar$preventSkipRead(FriendlyByteBuf var0, int var1) {
      return var0;
   }

   @Inject(
      method = {"lambda$codec$1$v1_20_5(ILnet/minecraft/resources/Identifier;Lnet/minecraft/network/FriendlyByteBuf;)Lnet/minecraft/network/protocol/common/custom/DiscardedPayload;"},
      at = {@At("RETURN")}
   )
   private static void lunar$read(int var0, Identifier var1, FriendlyByteBuf var2, CallbackInfoReturnable<DiscardedPayload> var3) {
      DiscardedPayload var4 = (DiscardedPayload)var3.getReturnValue();
      ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4).bridge$readPayload((CCCRIROROCORHRRIIOCIOHRCROIOHH)var2);
   }

   public void bridge$readPayload(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      this.lunar$data = new byte[var1.bridge$readableBytes()];
      ((FriendlyByteBuf)var1).readBytes$v1_20_2(this.lunar$data);
   }

   public void bridge$writePayload(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      ((FriendlyByteBuf)var1).writeBytes$v1_20_2(this.lunar$data);
   }
}
