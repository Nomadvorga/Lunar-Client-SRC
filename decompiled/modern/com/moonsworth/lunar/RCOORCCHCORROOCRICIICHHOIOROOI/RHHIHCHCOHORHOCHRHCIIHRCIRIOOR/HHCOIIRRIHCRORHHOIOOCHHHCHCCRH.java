package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 19
)
@com.moonsworth.lunar.ichor.util.OCHHHRRCORHOOIICIROCOCIORICCOH
public record HHCOIIRRIHCRORHHOIOOCHHHCHCCRH() implements CustomPacketPayload {
   private final Identifier id;
   private final byte[] bytes;

   public HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(Identifier var1, byte[] var2) {
      this.id = var1;
      this.bytes = var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   public void write$v1_20_2(FriendlyByteBuf var1) {
      var1.writeBytes(this.bytes);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   @NotNull
   public Identifier id$v1_20_2() {
      return this.id;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @NotNull
   public Type<? extends CustomPacketPayload> type$v1_20_5() {
      return new Type(this.id);
   }
}
