package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.apollo.module.serverrule.ServerRuleModule;
import com.mojang.blaze3d.platform.Window;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({KeyboardHandler.class})
public class IHCOHCICCORIIRCIRIORIICICHOIRC {
   @Final
   @Shadow
   public Minecraft minecraft;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"keyPress$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onKeyPress$v1_21_9(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 && var3 == -1) {
         var3 = 2;
      }

      int var6 = var4.modifiers;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OIIRCIOIHIIHCOHHRRRHHRRRRIROCC(
            var6
         );
      }

      this.lunar$onKeyPress(var1, var4.key, OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? var4.keycode$v26_3() : var4.scancode$v1_21_9(), var3, var6, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"keyPress$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onKeyPress$v1_16_1(long var1, int var3, int var4, int var5, int var6, CallbackInfo var7) {
      this.lunar$onKeyPress(var1, var3, var4, var5, var6, var7);
   }

   @Unique
   private void lunar$onKeyPress(long var1, int var3, int var4, int var5, int var6, CallbackInfo var7) {
      long var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? this.minecraft.getWindow().handle$v1_21_9()
         : this.minecraft.getWindow().getWindow$v1_16_1();
      if (var1 == var8
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            != null) {
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
                  var3
               ),
               var3,
               var4,
               var5,
               var6
            );
      }

      if (var5 != 2) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var10 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
                        var3
                     ),
                     var5 == 1
                        ? com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.DOWN
                        : com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.UP,
                     false
                  )
            );
         if (var10 != null && var10.isCancelled()) {
            var7.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapWithCondition(
      method = {"keyPress(JIIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;wrapScreenError$v1_16_1(Ljava/lang/Runnable;Ljava/lang/String;Ljava/lang/String;)V"
      )}
   )
   @Dynamic
   private boolean lunar$webosr$cancelKeyPress$v1_16(Runnable var1, String var2, String var3, @Local(argsOnly = true,ordinal = 0) long var4) {
      return this.lunar$webosr$cancelKeyPress(var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"keyPress$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         shift = Shift.BY,
         by = -10,
         target = "Lnet/minecraft/client/gui/screens/Screen;afterKeyboardAction$v1_17_0()V"
      )}
   )
   private void lunar$webosr$cancelKeyPress$v1_21_2(
      long var1, int var3, int var4, int var5, int var6, CallbackInfo var7, @Local(argsOnly = true,ordinal = 0) long var8
   ) {
      this.lunar$webosr$cancelKeyPress(var8);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"keyPress$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         shift = Shift.BY,
         by = -10,
         target = "Lnet/minecraft/client/gui/screens/Screen;afterKeyboardAction$v1_17_0()V"
      )}
   )
   private void lunar$webosr$cancelKeyPress$v1_21_9(long var1, int var3, KeyEvent var4, CallbackInfo var5, @Local(argsOnly = true,ordinal = 0) long var6) {
      this.lunar$webosr$cancelKeyPress(var6);
   }

   @Unique
   private boolean lunar$webosr$cancelKeyPress(long var1) {
      long var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? this.minecraft.getWindow().handle$v1_21_9()
         : this.minecraft.getWindow().getWindow$v1_16_1();
      return var1 == var3
            && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
               != null
         ? !com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
            .OORIOCHCCCRRHCROCCHHCORRROOCIC()
         : true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"charTyped$v1_16_1(JII)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onCharPress$v1_16_1(long var1, int var3, int var4, CallbackInfo var5) {
      this.lunar$onCharPress(var1, var3, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"charTyped$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onCharPress$v1_21_9(long var1, CharacterEvent var3, CallbackInfo var4) {
      this.lunar$onCharPress(var1, var3.codepoint(), var4);
   }

   @Unique
   private void lunar$onCharPress(long var1, int var3, CallbackInfo var4) {
      long var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? this.minecraft.getWindow().handle$v1_21_9()
         : this.minecraft.getWindow().getWindow$v1_16_1();
      if (var1 == var5
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            != null
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
            != null
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
            .OORIOCHCCCRRHCROCCHHCORRROOCIC()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
               .OROHCOIHOCICHCRROIIIOHOHCOIHCC(var3);
         }

         var4.cancel();
      } else {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR::new
            );
         if (var7 != null && var7.isCancelled()) {
            var4.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"setup$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$onSetup$v1_16_1(long var1, CallbackInfo var3) {
      this.lunar$onSetup(var1, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 39
   )
   @Inject(
      method = {"setup$v1_21_9"},
      at = {@At("TAIL")}
   )
   private void lunar$onSetup$v1_21_9(Window var1, CallbackInfo var2) {
      this.lunar$onSetup(var1.handle$v1_21_9(), var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Unique
   private void lunar$onSetup(long var1, CallbackInfo var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         GLFW.glfwSetCharModsCallback(
            var1,
            (var3x, var5, var6) -> this.minecraft
                  .execute(
                     () -> {
                        if (var3x == var1
                           && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                              != null) {
                           com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                              .OROHCOIHOCICHCRROIIIOHOHCOIHCC(var5);
                        }
                     }
                  )
         );
      } else {
         GLFW.glfwSetCharCallback(
            var1,
            (var3x, var5) -> this.minecraft
                  .execute(
                     () -> {
                        if (var3x == var1
                           && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                              != null) {
                           com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                              .OROHCOIHOCICHCRROIIIOHOHCOIHCC(var5);
                        }
                     }
                  )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"charTyped$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;screen$v26_2()Lnet/minecraft/client/gui/screens/Screen;"
      )}
   )
   private void lunar$gameUiInput(long var1, CharacterEvent var3, CallbackInfo var4) {
      if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
         != null) {
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            .OROHCOIHOCICHCRROIIIOHOHCOIHCC(var3.codepoint());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"handleDebugKeys$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;allChanged()V"
      )},
      cancellable = true
   )
   private void apollo$handleDebugKeys$v1_16_1(int var1, CallbackInfoReturnable<Boolean> var2) {
      this.apollo$handleDebugKeys(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"handleDebugKeys$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;allChanged()V"
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/extract/LevelExtractor;allChanged()V"
      )},
      cancellable = true
   )
   private void apollo$handleDebugKeys$v1_21_9(KeyEvent var1, CallbackInfoReturnable<Boolean> var2) {
      this.apollo$handleDebugKeys(var2);
   }

   @Unique
   private void apollo$handleDebugKeys(CallbackInfoReturnable<Boolean> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(ServerRuleModule.DISABLE_CHUNK_RELOADING))
         .isPresent()) {
         var1.setReturnValue(false);
      }
   }
}
