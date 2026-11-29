package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import net.minecraft.client.gui.screens.ErrorScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ErrorScreen.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Inject(
      method = {"<init>(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/Component;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$init(Component var1, Component var2, CallbackInfo var3) {
      com.moonsworth.lunar.ichor.util.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH
         .warn("Opening error screen with title '%s' and message '%s'", new Object[]{var1, var2});
   }
}
