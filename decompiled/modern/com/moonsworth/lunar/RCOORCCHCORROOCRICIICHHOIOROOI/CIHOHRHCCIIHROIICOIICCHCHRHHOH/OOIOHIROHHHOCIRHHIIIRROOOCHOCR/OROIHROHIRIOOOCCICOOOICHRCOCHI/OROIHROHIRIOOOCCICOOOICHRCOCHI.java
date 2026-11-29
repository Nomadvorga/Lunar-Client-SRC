package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import io.netty.handler.codec.EncoderException;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.PacketListener;
import net.minecraft.network.ProtocolInfo;
import net.minecraft.network.codec.IdDispatchCodec;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.IdDispatchCodec.Entry;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketType;
import net.minecraft.network.protocol.configuration.ConfigurationProtocols;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Packet.class})
public interface OROIHROHIRIOOOCCICOOOICHRCOCHI<T extends PacketListener> extends CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   void handle(T var1);

   @Shadow
   void write$v1_16_1(FriendlyByteBuf var1);

   @Shadow
   void read$v1_16_1(FriendlyByteBuf var1);

   @Shadow
   PacketType<? extends Packet<T>> type$v1_20_5();

   default void bridge$read(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         this.read$v1_16_1((FriendlyByteBuf)var1);
      } else {
         throw new UnsupportedOperationException("Unsupported version");
      }
   }

   default void bridge$write(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
         this.write$v1_16_1((FriendlyByteBuf)var1);
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI)Minecraft.getInstance()
            .getConnection()
            .connection;
         ProtocolInfo var3 = (ProtocolInfo)var2.bridge$getClientboundProtocolInfo();
         var3.codec().encode((FriendlyByteBuf)var1, this);
      }
   }

   default void bridge$write(
      CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
         this.bridge$write(var1);
      } else if (var2 != null && var3 != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI)Minecraft.getInstance()
            .getConnection()
            .connection;
         ProtocolInfo var5;
         if (var3 == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CONFIGURATION) {
            if (var2 == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CLIENTBOUND) {
               var5 = ConfigurationProtocols.CLIENTBOUND;
            } else {
               var5 = ConfigurationProtocols.SERVERBOUND;
            }
         } else {
            var5 = (ProtocolInfo)var4.bridge$getClientboundProtocolInfo();
         }

         IdDispatchCodec var6 = (IdDispatchCodec)var5.codec();
         int var7 = var6.toId.getOrDefault(this.type$v1_20_5(), -1);
         Entry var8 = (Entry)var6.byId.get(var7);

         try {
            StreamCodec var9 = var8.serializer;
            Method var10 = var9.getClass().getMethod("encode", Object.class, Object.class);
            var10.setAccessible(true);
            var10.invoke(var9, var1, this);
         } catch (Exception var11) {
            throw new EncoderException("Failed to encode packet '" + var8.type + "'", var11);
         }
      } else {
         this.bridge$write(var1);
      }
   }

   default void bridge$handle(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.handle((T)var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   default RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getPacketType() {
      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.type$v1_20_5().id();
   }
}
