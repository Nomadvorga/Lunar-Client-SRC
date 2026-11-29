package com.moonsworth.lunar.modern.optifine.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.lunarclient.apollo.module.serverrule.ServerRuleModule;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.VideoSettingsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin({VideoSettingsScreen.class})
public class CIICOCHROOOORCCICIOIOHIOCCROHR {
   @WrapOperation(
      method = {"actionPerformed(Lnet/optifine/gui/GuiButtonOF;I)V"},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/optifine/shaders/gui/GuiShaders;<init>(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/Options;)V"
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;setScreen(Lnet/minecraft/client/gui/screens/Screen;)V",
         ordinal = 0
      )}
   )
   private void lunar$onOpenShaderScreen(Minecraft var1, Screen var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OICHORHOCRIRIORIHIOOIICIHRCROC();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var6 = Objects.requireNonNull(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
      );
      CRORHCOICCROICICCIOHROHOCIROOR var7 = var6.bridge$getCurrentScreen();
      boolean var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(ServerRuleModule.DISABLE_SHADERS))
         .isPresent();
      if (var8) {
         var6.bridge$displayScreen(
            var5.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               () -> var6.bridge$displayScreen(var7), "", var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR("gui.apollo", "disabledShadersServerRule", new Object[0])
            )
         );
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }
}
