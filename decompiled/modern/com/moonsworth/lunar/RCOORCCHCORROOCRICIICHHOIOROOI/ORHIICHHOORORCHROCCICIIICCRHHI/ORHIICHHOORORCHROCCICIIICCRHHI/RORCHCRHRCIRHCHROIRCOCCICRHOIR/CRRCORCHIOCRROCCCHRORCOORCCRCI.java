package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import net.minecraft.network.Varint21FrameDecoder;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({Varint21FrameDecoder.class})
public class CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @WrapMethod(
      method = {"decode"}
   )
   private void lunar$monitorBandwidth(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3, Operation<Void> var4) {
      var4.call(new Object[]{var1, var2, var3});
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         int var5 = 0;

         for (Object var7 : var3) {
            if (var7 instanceof ByteBuf var8) {
               var5 += var8.readableBytes();
            }
         }

         int var9 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORRCROOCOCIORCIHHRRHCCCIOCROCH
            .CRCHHCCCORHIHCICIIORCOORRRICCO(var5);
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORRCROOCOCIORCIHHRRHCCCIOCROCH
            .ICIOORHRIRIRORIRCCHCRRRRHCRRRI(var9 + var5);
      }
   }
}
