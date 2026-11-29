package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.FriendlyByteBuf.Reader;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 19
)
@Mixin({ClientboundCustomPayloadPacket.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public abstract CustomPacketPayload payload();

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$id() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.payload().type$v1_20_5().id()
         : (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.payload().id$v1_20_2();
   }

   public CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getBufferData() {
      FriendlyByteBuf var1 = new FriendlyByteBuf(Unpooled.buffer());
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         if (!(this.payload() instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)) {
            throw new IllegalArgumentException("RetainedPayloadBridge is required");
         }

         ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.payload()).bridge$writePayload((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1);
      } else {
         this.payload().write$v1_20_2(var1);
      }

      return (CCCRIROROCORHRRIIOCIOHRCROIOHH)var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   @Inject(
      method = {"readPayload$v1_20_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"fabric"}
   )
   private static void bridge$dontDiscardUnknownPackets(Identifier var0, FriendlyByteBuf var1, CallbackInfoReturnable<CustomPacketPayload> var2) {
      Reader var3 = (Reader)ClientboundCustomPayloadPacket.KNOWN_TYPES$v1_20_2.get(var0);
      if (var3 == null) {
         int var4 = var1.readableBytes();
         byte[] var5 = new byte[var4];
         var1.readBytes$v1_20_2(var5);
         HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var6 = new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var0, var5);
         var2.setReturnValue(var6);
      }
   }
}
