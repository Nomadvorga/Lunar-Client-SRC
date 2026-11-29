package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.network.Connection;
import net.minecraft.server.network.ServerLoginPacketListenerImpl;
import net.minecraft.server.network.ServerLoginPacketListenerImpl.State;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ServerLoginPacketListenerImpl.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public Connection connection;
   @Shadow
   public volatile State state;
   @Shadow
   public GameProfile gameProfile$v1_16_1;

   @Shadow
   public abstract void startClientVerification$v1_20_2(GameProfile var1);

   @Inject(
      method = {"handleKey"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/Thread;start()V"
      )},
      cancellable = true
   )
   private void lunar$sendPreAuthEvent(CallbackInfo var1) {
      com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HHIHOCRCRICRHROIRORRCORROCICHC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((ORHIICHHOORORCHROCCICIIICCRHHI)this.connection);
      if (var2 != null) {
         var1.cancel();
         GameProfile var3 = new GameProfile(var2.uuid(), var2.username());

         for (com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 : var2.RIHROHHCOICHHOROHIHCRIRRHICOOC()) {
            Property var8 = new Property(var7.name(), var7.value(), var7.signature());
            RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(var3).put(var7.name(), var8);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            this.startClientVerification$v1_20_2(var3);
         } else {
            this.gameProfile$v1_16_1 = var3;
            this.state = State.READY_TO_ACCEPT$v1_16_1;
         }
      }
   }
}
