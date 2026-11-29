package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import net.minecraft.client.server.IntegratedPlayerList;
import net.minecraft.network.chat.Component;
import net.minecraft.server.players.NameAndId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({IntegratedPlayerList.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"canPlayerLogin$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$canPlayerLogin$v1_16_1(SocketAddress var1, GameProfile var2, CallbackInfoReturnable<Component> var3) {
      this.lunar$canPlayerLogin(var1, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"canPlayerLogin$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$canPlayerLogin$1_21_9(SocketAddress var1, NameAndId var2, CallbackInfoReturnable<Component> var3) {
      this.lunar$canPlayerLogin(var1, var3);
   }

   @Unique
   private void lunar$canPlayerLogin(SocketAddress var1, CallbackInfoReturnable<Component> var2) {
      com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.ORHIICHHOORORCHROCCICIIICCRHHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HHIHOCRCRICRHROIRORRCORROCICHC();
      boolean var4 = false;
      if (var1 instanceof InetSocketAddress var5) {
         var4 = !var5.getAddress().isLoopbackAddress();
      }

      if (var4
         && var3.IIIRICICIHOROCIHRHRIRCICIROCRC()
         && var3.ICROROHCOOCIRHIRRHIRHHCROIIHHH().HIHCCIHHOCOHOHRIOCHHOCIRCOROIR().OIIICOCRIOHOROHORRHOCRHOHICRIR()
            != com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.LAN
         )
       {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
            var2.setReturnValue(Component.literal$v1_19_pre("This world does not accept LAN connections."));
         } else {
            var2.setReturnValue(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                  .HOHCICRCRCCOIHRHIRCRROIORCCHII("\"This world does not accept LAN connections.\"")
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @ModifyConstant(
      method = {"<init>*"},
      constant = {@Constant(
         intValue = 8
      )}
   )
   private static int lunar$modifyMaxPlayers(int var0) {
      return 12;
   }
}
