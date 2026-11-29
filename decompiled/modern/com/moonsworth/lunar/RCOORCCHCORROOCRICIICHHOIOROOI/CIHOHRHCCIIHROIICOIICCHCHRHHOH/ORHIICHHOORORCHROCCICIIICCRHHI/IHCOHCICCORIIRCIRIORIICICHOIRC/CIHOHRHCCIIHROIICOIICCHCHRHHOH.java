package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.client.GraphicsPreset;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.OptionInstance.SliderableValueSet;
import net.minecraft.client.OptionInstance.ValueSet;
import net.minecraft.client.OptionInstance.ValueUpdateListener;
import net.minecraft.world.entity.player.PlayerModelPart;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 12
)
@Mixin({Options.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public OptionInstance<Boolean> toggleSprint$v1_19_pre;
   @Final
   @Shadow
   public OptionInstance<Boolean> toggleCrouch$v1_19_pre;
   @Final
   @Shadow
   public OptionInstance<GraphicsPreset> graphicsMode$v1_19_pre;
   @Final
   @Shadow
   public OptionInstance<Double> chatScale$v1_19_pre;
   @Final
   @Shadow
   public OptionInstance<Integer> renderDistance$v1_19_pre;
   @Final
   @Shadow
   public OptionInstance<Double> gamma$v1_19_pre;
   @Final
   @Shadow
   public OptionInstance<Integer> framerateLimit$v1_19_pre;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Final
   @Shadow
   public OptionInstance<Double> panoramaSpeed$v1_19_3;
   @Shadow
   public Minecraft minecraft;
   @Final
   @Shadow
   public Set<PlayerModelPart> modelParts;
   @Final
   @Shadow
   public OptionInstance<GraphicsPreset> graphicsPreset$v1_21_11;

   @Shadow
   public abstract int getEffectiveRenderDistance$v1_18_1();

   public void bridge$setToggleSprint(boolean var1) {
      this.toggleSprint$v1_19_pre.set(var1);
   }

   public void bridge$setToggleSneak(boolean var1) {
      this.toggleCrouch$v1_19_pre.set(var1);
   }

   public boolean bridge$getToggleSprint() {
      return (Boolean)this.toggleSprint$v1_19_pre.get();
   }

   public boolean bridge$getToggleSneak() {
      return (Boolean)this.toggleCrouch$v1_19_pre.get();
   }

   public void bridge$setFancyGraphics(boolean var1) {
      GraphicsPreset var2 = var1 ? GraphicsPreset.FANCY : GraphicsPreset.FAST;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         this.graphicsPreset$v1_21_11.set(var2);
      } else {
         this.graphicsMode$v1_19_pre.set(var2);
      }
   }

   public float bridge$getChatScale() {
      return ((Double)this.chatScale$v1_19_pre.get()).floatValue();
   }

   public boolean bridge$showHat() {
      return this.modelParts.contains(PlayerModelPart.HAT);
   }

   public boolean bridge$showJacket() {
      return this.modelParts.contains(PlayerModelPart.JACKET);
   }

   public boolean bridge$showLeftSleeve() {
      return this.modelParts.contains(PlayerModelPart.LEFT_SLEEVE);
   }

   public boolean bridge$showRightSleeve() {
      return this.modelParts.contains(PlayerModelPart.RIGHT_SLEEVE);
   }

   public boolean bridge$showLeftPant() {
      return this.modelParts.contains(PlayerModelPart.LEFT_PANTS_LEG);
   }

   public boolean bridge$showRightPant() {
      return this.modelParts.contains(PlayerModelPart.RIGHT_PANTS_LEG);
   }

   public int bridge$getRenderDistance() {
      return (Integer)this.renderDistance$v1_19_pre.get();
   }

   public int bridge$getEffectiveRenderDistance() {
      return this.getEffectiveRenderDistance$v1_18_1();
   }

   public void bridge$setGamma(float var1) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHOIIOCHORCOCRRRHIRORHRHOIHIRO
         )
       {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CORHCHRCCHRIOICROIRRHIIOICORHO = (double)var1;
      } else {
         this.gamma$v1_19_pre.set((double)var1);
      }
   }

   public void bridge$setGammaOverride(float var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (Options)this, (double)var1
      );
   }

   public void bridge$removeGammaOverride() {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
         (Options)this
      );
   }

   public boolean bridge$isSettingGamma() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCHHOIRCRORIIHRHHHORHIRHCCRHIC;
   }

   public void bridge$postSetGammaByUser() {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (Options)this
      );
   }

   public int bridge$getFrameRateLimit() {
      return (Integer)this.framerateLimit$v1_19_pre.get();
   }

   public double getPanoramaSpeed() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? (Double)this.panoramaSpeed$v1_19_3.get() : 1.0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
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
      )}
   )
   @Dynamic
   private Consumer<Double> lunar$onGammaChanged(Consumer<Double> var1) {
      return var1x -> {
         var1.accept(var1x);
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            Minecraft.getInstance().options
         );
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
      )}
   )
   private ValueUpdateListener<Double> lunar$onGammaChanged$v26_2(ValueUpdateListener<Double> var1) {
      return var1x -> {
         var1.valueChanged(var1x);
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            Minecraft.getInstance().options
         );
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;<init>(Ljava/lang/String;Lnet/minecraft/client/OptionInstance$TooltipSupplierFactory;Lnet/minecraft/client/OptionInstance$CaptionBasedToString;Lnet/minecraft/client/OptionInstance$ValueSet;Ljava/lang/Object;Ljava/util/function/Consumer;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=options.gamma"}
         ),
         to = @At(
            value = "CONSTANT",
            args = {"stringValue=options.guiScale"}
         )
      )}
   )
   private ValueSet<Double> bridge$tweakValueSet(ValueSet<Double> var1) {
      return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI((SliderableValueSet<Double>)var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 38
   )
   @ModifyArg(
      method = {"<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;<init>(Ljava/lang/String;Lnet/minecraft/client/OptionInstance$TooltipSupplier;Lnet/minecraft/client/OptionInstance$CaptionBasedToString;Lnet/minecraft/client/OptionInstance$ValueSet;Ljava/lang/Object;Ljava/util/function/Consumer;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=options.gamma"}
         ),
         to = @At(
            value = "CONSTANT",
            args = {"stringValue=options.guiScale"}
         )
      )}
   )
   private ValueSet<Double> bridge$tweakValueSet$v1_19_3(ValueSet<Double> var1) {
      return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI((SliderableValueSet<Double>)var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyArg(
      method = {"<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;<init>(Ljava/lang/String;Lnet/minecraft/client/OptionInstance$TooltipSupplier;Lnet/minecraft/client/OptionInstance$CaptionBasedToString;Lnet/minecraft/client/OptionInstance$ValueSet;Ljava/lang/Object;Lnet/minecraft/client/OptionInstance$ValueUpdateListener;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=options.gamma"}
         ),
         to = @At(
            value = "CONSTANT",
            args = {"stringValue=options.guiScale"}
         )
      )}
   )
   private ValueSet<Double> bridge$tweakValueSet$v26_2(ValueSet<Double> var1) {
      return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI((SliderableValueSet<Double>)var1);
   }
}
