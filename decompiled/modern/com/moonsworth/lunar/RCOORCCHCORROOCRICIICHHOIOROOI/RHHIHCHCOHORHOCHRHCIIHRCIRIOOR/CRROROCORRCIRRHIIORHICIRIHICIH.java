package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import io.netty.buffer.Unpooled;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.DiscardedPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public record CRROROCORRCIRRHIIORHICIRIHICIH()
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR,
   CustomPacketPayload {
   private final Identifier HOCOCCHOIRRHRCHRROIOIHOCROHICI;
   private final Consumer<FriendlyByteBuf> RHHRCCIICCRCRROCIIHRCRCRRHCOHI;

   public CRROROCORRCIRRHIIORHICIRIHICIH(Identifier var1, Consumer<FriendlyByteBuf> var2) {
      this.HOCOCCHOIRRHRCHRROIOIHOCROHICI = var1;
      this.RHHRCCIICCRCRROCIIHRCRCRRHCOHI = var2;
   }

   public static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Identifier var0, Consumer<FriendlyByteBuf> var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         FriendlyByteBuf var3 = new FriendlyByteBuf(Unpooled.buffer());
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var3.writeIdentifier$v1_21_11(var0);
         } else {
            var3.writeResourceLocation$v1_16_1(var0);
         }

         var1.accept(var3);
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)ClientboundCustomPayloadPacket.CONFIG_STREAM_CODEC$v1_20_5
            .decode(var3);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
            new ClientboundCustomPayloadPacket(new CRROROCORRCIRRHIIORHICIRIHICIH(var0, var1))
         );
      } else {
         FriendlyByteBuf var2 = new FriendlyByteBuf(Unpooled.buffer());
         var1.accept(var2);
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
            new net.minecraft.network.protocol.game.ClientboundCustomPayloadPacket(var0, var2)
         );
      }
   }

   private static ClientPacketListener OIOOHCRICHRHCORCIOIHRIICOIRRHI() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CIIIRROIHIHRICROIRHRORCORCIRHC() instanceof ClientPacketListener var0 ? var0 : null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   public static CRROROCORRCIRRHIIORHICIRIHICIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientboundCustomPayloadPacket var0, CustomPacketPayload var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         ClientPacketListener var2 = OIOOHCRICHRHCORCIOIHRIICOIRRHI();
         if (var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3) {
            return new CRROROCORRCIRRHIIORHICIRIHICIH(
               var1.type$v1_20_5().id,
               var1x -> var3.bridge$writePayload(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1x
                  )
            );
         } else if (var2 != null) {
            return new CRROROCORRCIRRHIIORHICIRIHICIH(var1.type$v1_20_5().id, var2x -> {
               RegistryFriendlyByteBuf var3x = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var2x);
               ClientboundCustomPayloadPacket.GAMEPLAY_STREAM_CODEC$v1_20_5.encode(var3x, var0);
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                  var3x.readIdentifier$v1_21_11();
               } else {
                  var3x.readResourceLocation$v1_16_1();
               }
            });
         } else {
            throw new IllegalStateException("Unsupported payload type " + var1.getClass().getName());
         }
      } else {
         return new CRROROCORRCIRRHIIORHICIRIHICIH(var1.id$v1_20_2(), var1::write$v1_20_2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   private static RegistryFriendlyByteBuf RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientPacketListener var0, FriendlyByteBuf var1) {
      return new RegistryFriendlyByteBuf(var1, var0.registryAccess$v1_20_2());
   }

   public static <T extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Identifier var0, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      FriendlyByteBuf var2 = (FriendlyByteBuf)var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         ClientPacketListener var4 = OIOOHCRICHRHCORCIOIHRIICOIRRHI();
         Object var3;
         if (var4 != null) {
            var3 = new RegistryFriendlyByteBuf(Unpooled.buffer(), var4.registryAccess$v1_20_2());
         } else {
            var3 = new FriendlyByteBuf(Unpooled.buffer());
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var3.writeIdentifier$v1_21_11(var0);
         } else {
            var3.writeResourceLocation$v1_16_1(var0);
         }

         var3.writeBytes(var2);
         return (T)ServerboundCustomPayloadPacket.STREAM_CODEC$v1_20_5.decode(var3);
      } else {
         return (T)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
            ? new ServerboundCustomPayloadPacket(new CRROROCORRCIRRHIIORHICIRIHICIH(var0, var1x -> var1x.writeBytes(var2)))
            : new net.minecraft.network.protocol.game.ServerboundCustomPayloadPacket(var0, (FriendlyByteBuf)var1));
      }
   }

   public static <T extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> T OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Identifier var0, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      FriendlyByteBuf var2 = (FriendlyByteBuf)var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         RegistryFriendlyByteBuf var3 = new RegistryFriendlyByteBuf(Unpooled.buffer(), Minecraft.getInstance().player.connection.registryAccess$v1_20_2());
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var3.writeIdentifier$v1_21_11(var0);
         } else {
            var3.writeResourceLocation$v1_16_1(var0);
         }

         var3.writeBytes(var2);
         return (T)ClientboundCustomPayloadPacket.GAMEPLAY_STREAM_CODEC$v1_20_5.decode(var3);
      } else {
         return (T)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
            ? new ClientboundCustomPayloadPacket(new CRROROCORRCIRRHIIORHICIRIHICIH(var0, var1x -> var1x.writeBytes(var2)))
            : new net.minecraft.network.protocol.game.ClientboundCustomPayloadPacket(var0, (FriendlyByteBuf)var1));
      }
   }

   public void write$v1_20_2(@NotNull FriendlyByteBuf var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   public void bridge$writePayload(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((FriendlyByteBuf)var1);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getBufferData() {
      FriendlyByteBuf var1 = new FriendlyByteBuf(Unpooled.buffer());
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1;
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(@NotNull FriendlyByteBuf var1) {
      this.RHHRCCIICCRCRROCIIHRCRCRRHCOHI.accept(var1);
   }

   @NotNull
   public Identifier id$v1_20_2() {
      return this.HOCOCCHOIRRHRCHRROIOIHOCROHICI;
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$id() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.HOCOCCHOIRRHRCHRROIOIHOCROHICI;
   }

   public void bridge$read(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      throw new UnsupportedOperationException("Not implemented");
   }

   public void bridge$write(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((FriendlyByteBuf)var1);
   }

   public void bridge$handle(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getPacketType() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.HOCOCCHOIRRHRCHRROIOIHOCROHICI;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @NotNull
   public Type<DiscardedPayload> type$v1_20_5() {
      return new Type(this.HOCOCCHOIRRHRCHRROIOIHOCROHICI);
   }

   public Identifier HIOOIRCCCORRRHIROOIOCOICHIRRII() {
      return this.HOCOCCHOIRRHRCHRROIOIHOCROHICI;
   }

   public Consumer<FriendlyByteBuf> RIRHOICOOCHIICHOOHCOOCCCCHRHHO() {
      return this.RHHRCCIICCRCRROCIIHRCRCRRHCOHI;
   }
}
