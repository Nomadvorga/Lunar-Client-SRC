package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelHandler.Sharable;
import lombok.Generated;
import net.minecraft.network.Connection;
import net.minecraft.network.ConnectionProtocol;
import net.minecraft.network.ConnectionProtocol.CodecData;
import net.minecraft.network.protocol.Packet;
import org.jetbrains.annotations.NotNull;

@Sharable
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ChannelInboundHandlerAdapter {
   private final OROIHROHIRIOOOCCICOOOICHRCOCHI IRIOOORIROORICOICICIHIICHHRCOO;
   private final String ORCOCIHCROHIHHCICOCCCCOIICOHOR;
   private final Connection IIRCIIOIRCHHCCICOHORIIIROIOIOC;
   private final com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RICCIIORCCOOROHROHHROIIICCIHHH = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
      .OIOCROCICCICIHRCCOOOIRICRHHCRO()
      .OCCIROIIRHHCICOOOIIHROHIHRCICI();

   public void channelRead(@NotNull ChannelHandlerContext var1, @NotNull Object var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = this.RICCIIORCCOOROHROHHROIIICCIHHH
         .RCIHOORHHHHHCOIHIROCIIHCHRORRR();
      label24:
      if (var3 != null) {
         ConnectionProtocol var4;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
            var4 = (ConnectionProtocol)var1.channel().attr(Connection.ATTRIBUTE_PROTOCOL$v1_16_1).get();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
            var4 = ((CodecData)var1.channel().attr(Connection.ATTRIBUTE_CLIENTBOUND_PROTOCOL$v1_20_2).get()).protocol();
         } else {
            var4 = this.IIRCIIOIRCHHCCICOHORIIIROIOIOC.packetListener.protocol$v1_20_2();
         }

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.values()[var4.ordinal()];
         if (var2 instanceof ByteBuf var6 && var6.readableBytes() > 0) {
            var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(new CIORRIHHOHCOOOHRIIRORCORIIOIRH(null, var6, this.IRIOOORIROORICOICICIHIICHHRCOO, var5));
            break label24;
         }

         if (var2 instanceof Packet var7) {
            var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               new CIORRIHHOHCOOOHRIIRORCORIIOIRH((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var7, null, this.IRIOOORIROORICOICICIHIICHHRCOO, var5)
            );
         }
      }

      super.channelRead(var1, var2);
   }

   public void userEventTriggered(ChannelHandlerContext var1, Object var2) {
      if (var2.toString().equals("COMPRESSION_ENABLED")) {
         var1.pipeline().remove(this);
         var1.pipeline().addAfter("decompress", this.ORCOCIHCROHIHHCICOCCCCOIICOHOR, this);
      }

      super.userEventTriggered(var1, var2);
   }

   @Generated
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(OROIHROHIRIOOOCCICOOOICHRCOCHI var1, String var2, Connection var3) {
      this.IRIOOORIROORICOICICIHIICHHRCOO = var1;
      this.ORCOCIHCROHIHHCICOCCCCOIICOHOR = var2;
      this.IIRCIIOIRCHHCCICOHORIIIROIOIOC = var3;
   }
}
