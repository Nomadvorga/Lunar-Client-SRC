package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.Consumer;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.OptionInstance.ValueUpdateListener;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Options.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public int framerateLimit$v1_16_1;
   @Final
   @Shadow
   public OptionInstance<Integer> framerateLimit$v1_19_pre;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 38
   )
   @ModifyArg(
      method = {"<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V"},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=options.gamma"}
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/Options;gamma$v1_19_pre:Lnet/minecraft/client/OptionInstance;",
            opcode = 181
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;<init>*"
      )},
      allow = 1
   )
   @Dynamic
   private Consumer<Double> lunar$onGammaChanged(Consumer<Double> var1) {
      return var1x -> {
         if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCHHOIRCRORIIHRHHHORHIRHCCRHIC
            )
          {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .HHIICIROICOIIIORORCHOIHIHRRIRH()
               .RRHOHROHIHHHOCIHRCIIORHHCRHCCC();
         }

         var1.accept(var1x);
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyArg(
      method = {"<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V"},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=options.gamma"}
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/Options;gamma$v1_19_pre:Lnet/minecraft/client/OptionInstance;",
            opcode = 181
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;<init>(Ljava/lang/String;Lnet/minecraft/client/OptionInstance$TooltipSupplier;Lnet/minecraft/client/OptionInstance$CaptionBasedToString;Lnet/minecraft/client/OptionInstance$ValueSet;Ljava/lang/Object;Lnet/minecraft/client/OptionInstance$ValueUpdateListener;)V"
      )},
      allow = 1
   )
   private ValueUpdateListener<Double> lunar$onGammaChanged$v26_2(ValueUpdateListener<Double> var1) {
      return var1x -> {
         if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCHHOIRCRORIIHRHHHORHIRHCCRHIC
            )
          {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .HHIICIROICOIIIORORCHOIHIHRRIRH()
               .RRHOHROHIHHHOCIHRCIIORHHCRHCCC();
         }

         var1.valueChanged(var1x);
      };
   }

   @Inject(
      method = {"save"},
      at = {@At("HEAD")}
   )
   private void lunar$restoreFps(CallbackInfo var1) {
      if (RORCHCRHRCIRHCHROIRCOCCICRHOIR.RIOOCCICRCORIROHRIHRRRIHRCRIHH().isPresent() && !RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCORORCCHHHOORIHCIIRICRIIORIOO()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
            this.framerateLimit$v1_16_1 = RORCHCRHRCIRHCHROIRCOCCICRHOIR.RIOOCCICRCORIROHRIHRRRIHRCRIHH().getAsInt();
         } else {
            this.framerateLimit$v1_19_pre.set(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RIOOCCICRCORIROHRIHRRRIHRCRIHH().getAsInt());
         }

         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCICRHOOOOHIHIHCROORIOIOIHHCOC(true);
      }
   }

   @Inject(
      method = {"save"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindPreventSave(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 32
   )
   @WrapOperation(
      method = {"<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V"},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/Options;allowServerListing$v1_19_pre:Lnet/minecraft/client/OptionInstance;",
            opcode = 181
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/Options;reducedDebugInfo$v1_19_pre:Lnet/minecraft/client/OptionInstance;",
            opcode = 181
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;createBoolean(Ljava/lang/String;Z)Lnet/minecraft/client/OptionInstance;"
      )},
      allow = 1
   )
   private OptionInstance<Boolean> lunar$onDebugInfoChanged$v1_19_pre(String var1, boolean var2, Operation<OptionInstance<Boolean>> var3) {
      return OptionInstance.createBoolean$v1_19_pre(
         var1,
         var2,
         var0 -> com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ROHORORCRIORIRRIICORCIRHRCIIRI()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 38
   )
   @ModifyArg(
      method = {"<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V"},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=options.reducedDebugInfo"}
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/Options;reducedDebugInfo$v1_19_pre:Lnet/minecraft/client/OptionInstance;",
            opcode = 181
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;createBoolean$v1_19_3(Ljava/lang/String;Lnet/minecraft/client/OptionInstance$TooltipSupplier;ZLjava/util/function/Consumer;)Lnet/minecraft/client/OptionInstance;"
      )},
      allow = 1
   )
   private Consumer<Boolean> lunar$onDebugInfoChanged$v1_21_9(Consumer<Boolean> var1) {
      return var1x -> {
         var1.accept(var1x);
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ROHORORCRIORIRRIICORCIRHRCIIRI();
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyArg(
      method = {"<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V"},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=options.reducedDebugInfo"}
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/Options;reducedDebugInfo$v1_19_pre:Lnet/minecraft/client/OptionInstance;",
            opcode = 181
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;createBoolean$v26_2(Ljava/lang/String;Lnet/minecraft/client/OptionInstance$TooltipSupplier;ZLnet/minecraft/client/OptionInstance$ValueUpdateListener;)Lnet/minecraft/client/OptionInstance;"
      )},
      allow = 1
   )
   private ValueUpdateListener<Boolean> lunar$onDebugInfoChanged$v26_2(ValueUpdateListener<Boolean> var1) {
      return var1x -> {
         var1.valueChanged(var1x);
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ROHORORCRIORIRRIICORCIRHRCIIRI();
      };
   }
}
