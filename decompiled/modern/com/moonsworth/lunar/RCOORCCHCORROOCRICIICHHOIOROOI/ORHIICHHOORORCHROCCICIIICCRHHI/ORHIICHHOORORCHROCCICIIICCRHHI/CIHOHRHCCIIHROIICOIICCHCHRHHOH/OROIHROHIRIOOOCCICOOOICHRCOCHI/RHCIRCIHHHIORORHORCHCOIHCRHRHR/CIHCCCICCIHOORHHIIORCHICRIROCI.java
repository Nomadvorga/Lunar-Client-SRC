package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.common.collect.Ordering;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Matrix4f;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.TextReplacementConfig;
import com.moonsworth.lunar.lib.adventure.text.TextComponent.Builder;
import com.moonsworth.lunar.lib.adventure.text.format.TextColor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({PlayerTabOverlay.class})
public class CIHCCCICCIHOORHHIIORCHICRIROCI {
   @Unique
   private static final Predicate<PlayerInfo> IS_REAL_PLAYER = var0 -> {
      GameProfile var1 = var0.getProfile();
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1
               )
               .version()
            != 2
         || com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               var1
            )
            .startsWith("!");
   };
   @Unique
   private static final Predicate<PlayerInfo> IS_LOBBY_NPC = var0 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIOHICIIRHCOIHIIORIOROIOOIOHRC()
         .ORHIICHHOORORCHROCCICIIICCRHHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var0
         );
   @Shadow
   @Nullable
   public Component header;
   @Shadow
   @Nullable
   public Component footer;
   @Final
   @Shadow
   public static Ordering<PlayerInfo> PLAYER_ORDERING$v1_16_1;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @ModifyArg(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;fill(Lcom/mojang/blaze3d/vertex/PoseStack;IIIII)V",
         ordinal = 0
      )},
      index = 5
   )
   private int lunar$overrideHeaderColor_v1_16_1(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CHCICIOROCCICOIRIRCIHHOICHCICI().isEnabled()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI()
            .CCCHHHOIRIRHRRIHRCHRCIICIHIHHI()
            .HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @ModifyArg(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;fill(Lcom/mojang/blaze3d/vertex/PoseStack;IIIII)V",
         ordinal = 1
      )},
      index = 5
   )
   private int lunar$overrideBackgroundColor_v1_16_1(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CHCICIOROCCICOIRIRCIHHOICHCICI().isEnabled()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI()
            .HCIOOHOIIOOHIHIIRRCOHCIIOCOHHI()
            .HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @ModifyArg(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;fill(Lcom/mojang/blaze3d/vertex/PoseStack;IIIII)V",
         ordinal = 3
      )},
      index = 5
   )
   private int lunar$overrideFooterColor_v1_16_1(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CHCICIOROCCICOIRIRCIHHOICHCICI().isEnabled()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI()
            .RORROOROOHCHICROHCICHIORCHORCH()
            .HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @ModifyArg(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V",
         ordinal = 0
      )},
      index = 4
   )
   private int lunar$overrideHeaderColor_v1_20_0(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CHCICIOROCCICOIRIRCIHHOICHCICI().isEnabled()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI()
            .CCCHHHOIRIRHRRIHRCHRCIICIHIHHI()
            .HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyArg(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V",
         ordinal = 0
      )},
      index = 4
   )
   private int lunar$overrideHeaderColor$v26_1(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CHCICIOROCCICOIRIRCIHHOICHCICI().isEnabled()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI()
            .CCCHHHOIRIRHRRIHRCHRCIICIHIHHI()
            .HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @ModifyArg(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V",
         ordinal = 1
      )},
      index = 4
   )
   private int lunar$overrideBackgroundColor_v1_20_0(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CHCICIOROCCICOIRIRCIHHOICHCICI().isEnabled()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI()
            .HCIOOHOIIOOHIHIIRRCOHCIIOCOHHI()
            .HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyArg(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V",
         ordinal = 1
      )},
      index = 4
   )
   private int lunar$overrideBackgroundColor$v26_1(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CHCICIOROCCICOIRIRCIHHOICHCICI().isEnabled()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI()
            .HCIOOHOIIOOHIHIIRRCOHCIIOCOHHI()
            .HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @ModifyArg(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V",
         ordinal = 3
      )},
      index = 4
   )
   private int lunar$overrideFooterColor_v1_20_0(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CHCICIOROCCICOIRIRCIHHOICHCICI().isEnabled()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI()
            .RORROOROOHCHICROHCICHIORCHORCH()
            .HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyArg(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V",
         ordinal = 3
      )},
      index = 4
   )
   private int lunar$overrideFooterColor$v26_1(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CHCICIOROCCICOIRIRCIHHOICHCICI().isEnabled()
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI()
            .RORROOROOHCHICROHCICHIORCHORCH()
            .HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F)
         : var1;
   }

   @ModifyConstant(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      constant = {@Constant(
         intValue = 9,
         ordinal = 0
      ), @Constant(
         intValue = 9,
         ordinal = 2
      )}
   )
   private int lunar$offsetText(int var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      return var2.OHCIOHRRHRIIRIHROHHRHHHHORIOIH()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
               .RCHOOHCICICORRHOCICIOOIRRRIHII()
               .get()
         ? 18
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"renderPingIcon$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$drawPing$v1_16_1(PoseStack var1, int var2, int var3, int var4, PlayerInfo var5, CallbackInfo var6) {
      this.lunar$drawPingAndLunar(null, var1, var2, var3, var4, var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Inject(
      method = {"renderPingIcon$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$drawPing$v1_20_0(GuiGraphics var1, int var2, int var3, int var4, PlayerInfo var5, CallbackInfo var6) {
      this.lunar$drawPingAndLunar(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         (PoseStack)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
            .bridge$getPoseStack(),
         var2,
         var3,
         var4,
         var5,
         var6
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractPingIcon$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$drawPing$v26_1(GuiGraphicsExtractor var1, int var2, int var3, int var4, PlayerInfo var5, CallbackInfo var6) {
      this.lunar$drawPingAndLunar(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         (PoseStack)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
            .bridge$getPoseStack(),
         var2,
         var3,
         var4,
         var5,
         var6
      );
   }

   @Unique
   private void lunar$drawPingAndLunar(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var1,
      PoseStack var2,
      int var3,
      int var4,
      int var5,
      PlayerInfo var6,
      CallbackInfo var7
   ) {
      int var8 = var4 + var3 - 2;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      boolean var10 = var9.HOROCRIOCHIRHCHCIORCCORRRHRIRC(var6.latency);
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var11 = null;
      if (var9.OHCIOHRRHRIIRIHROHHRHHHHORIOIH()) {
         var11 = this.lunar$createLunarTabRenderContext(var1, var2);
         int var12 = var10 && var9.HCCCCHOIIOIRIRHRCROORICIOHHICI().get() ? 8 : 19;
         if (var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var11.OHROIIIOCIRHIHCIOOICCHHCROCIII(),
            (float)(var8 - var12),
            (float)var5,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var6.profile
            )
         )) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
               RenderSystem.color4f$v1_16_1(1.0F, 1.0F, 1.0F, 1.0F);
            } else {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                  .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      }

      if (var10) {
         if (var11 != null) {
            var11.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().IRRCHCIRIRCOOOOHCROCCOOCROIIIH();
         }

         var7.cancel();
      } else {
         var11 = var11 != null ? var11 : this.lunar$createLunarTabRenderContext(var1, var2);
         if (var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11, var6.latency, (float)var8, (float)var5)) {
            var7.cancel();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
               RenderSystem.color4f$v1_16_1(1.0F, 1.0F, 1.0F, 1.0F);
            } else {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                  .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }

         var11.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().IRRCHCIRIRCOOOOHCROCCOOCROIIIH();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"renderPingIcon$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$setPingColor(PoseStack var1, int var2, int var3, int var4, PlayerInfo var5, CallbackInfo var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      if (var7.isEnabled() && (Boolean)var7.IHRRCIIORRROICOCCCIOIOCIHCCRIR().get()) {
         int var8 = var7.CHCCRHHOHOOHOICOCOROICOIRHORRR(var5.latency);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .OCHHHRRCORHOOIICIROCOCIORICCOH(
                  com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var8),
                  com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var8),
                  com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var8),
                  com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(var8)
               );
         } else {
            RenderSystem.color4f$v1_16_1(
               com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var8),
               com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var8),
               com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var8),
               com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(var8)
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/google/common/collect/Ordering;sortedCopy(Ljava/lang/Iterable;)Ljava/util/List;"
      )}
   )
   private List<PlayerInfo> lunar$sortAndHideNpcPlayers$v1_16_1(
      Ordering var1, Iterable<PlayerInfo> var2, @Share("playerList") LocalRef<List<PlayerInfo>> var3, @Share("playerIndex") LocalIntRef var4
   ) {
      List var5 = PLAYER_ORDERING$v1_16_1.sortedCopy(var2);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI()
         .HORHCHIIRIHRIOIRHCCCCOCOIIRICC()) {
         PlayerInfo var6 = var5.stream()
            .filter(
               var0 -> com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var0.profile
                     )
                     .equals(Minecraft.getInstance().player.getUUID())
            )
            .findFirst()
            .orElse(null);
         if (var6 != null) {
            var5.remove(var6);
            var5.add(0, var6);
         }
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI()
         .RORHHROHIHHHORHOOCRIHRCRIHIRHC()) {
         var5.removeIf(IS_REAL_PLAYER.negate());
      }

      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIOHICIIRHCOIHIIORIOROIOOIOHRC();
      if (var8.isEnabled() && (Boolean)var8.ROHRCHCRCRICRCCCIIIOIIOORCIIRO().get()) {
         AtomicReference var7 = new AtomicReference();
         this.lunar$findEmptyInfo(var5.stream(), var7);
         var5.replaceAll(var1x -> var1x != null && IS_LOBBY_NPC.test(var1x) ? Objects.requireNonNullElse((PlayerInfo)var7.get(), var1x) : var1x);
      }

      ArrayList var9 = new ArrayList(var5);
      var3.set(var9.subList(0, Math.min(var9.size(), 80)));
      this.lunar$queueTabLogoUpdates((List<PlayerInfo>)var3.get());
      var4.set(0);
      return var5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({15})
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/stream/Stream;sorted(Ljava/util/Comparator;)Ljava/util/stream/Stream;"
      )}
   )
   private Stream<PlayerInfo> lunar$sortAndHideNpcPlayers$v1_19_3(Stream<PlayerInfo> var1, Comparator<PlayerInfo> var2) {
      Stream var3 = var1.sorted(var2);
      var3 = this.lunar$moveSelfToTop(var3);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI()
         .RORHHROHIHHHORHOOCRIHRCRIHIRHC()) {
         var3 = var3.filter(IS_REAL_PLAYER);
      }

      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIOHICIIRHCOIHIIORIOROIOOIOHRC();
      if (var4.isEnabled() && (Boolean)var4.ROHRCHCRCRICRCCCIIIOIIOORCIIRO().get()) {
         AtomicReference var5 = new AtomicReference();
         var3 = this.lunar$findEmptyInfo(var3, var5);
         var3 = var3.map(var1x -> var1x != null && IS_LOBBY_NPC.test(var1x) ? Objects.requireNonNullElse((PlayerInfo)var5.get(), (PlayerInfo)var1x) : var1x);
      }

      return var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Redirect(
      method = {"getPlayerInfos$v1_19_4"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/stream/Stream;sorted(Ljava/util/Comparator;)Ljava/util/stream/Stream;"
      )}
   )
   private Stream<PlayerInfo> lunar$sortAndHideNpcPlayers$v1_19_4(Stream<PlayerInfo> var1, Comparator<PlayerInfo> var2) {
      Stream var3 = var1.sorted(var2);
      var3 = this.lunar$moveSelfToTop(var3);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI()
         .RORHHROHIHHHORHOOCRIHRCRIHIRHC()) {
         var3 = var3.filter(IS_REAL_PLAYER);
      }

      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIOHICIIRHCOIHIIORIOROIOOIOHRC();
      if (var4.isEnabled() && (Boolean)var4.ROHRCHCRCRICRCCCIIIOIIOORCIIRO().get()) {
         AtomicReference var5 = new AtomicReference();
         var3 = this.lunar$findEmptyInfo(var3, var5);
         var3 = var3.map(var1x -> var1x != null && IS_LOBBY_NPC.test(var1x) ? Objects.requireNonNullElse((PlayerInfo)var5.get(), (PlayerInfo)var1x) : var1x);
      }

      return var3;
   }

   @Unique
   private Stream<PlayerInfo> lunar$findEmptyInfo(Stream<PlayerInfo> var1, AtomicReference<PlayerInfo> var2) {
      return var1.peek(var1x -> {
         if (var2.get() == null && var1x.getTabListDisplayName() != null && var1x.getTabListDisplayName().getString().isEmpty()) {
            var2.set(var1x);
         }
      });
   }

   @Unique
   private Stream<PlayerInfo> lunar$moveSelfToTop(Stream<PlayerInfo> var1) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI()
         .HORHCHIIRIHRIOIRHCCCCOCOIIRICC()) {
         return var1;
      } else {
         List var2 = var1.collect(Collectors.toList());

         for (int var3 = 0; var3 < var2.size(); var3++) {
            if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  ((PlayerInfo)var2.get(var3)).profile
               )
               .equals(Minecraft.getInstance().player.getUUID())) {
               PlayerInfo var4 = (PlayerInfo)var2.remove(var3);
               var2.add(0, var4);
               return var2.stream();
            }
         }

         return var2.stream();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({15})
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/stream/Stream;toList()Ljava/util/List;"
      )}
   )
   private List<PlayerInfo> lunar$capturePlayerList$v1_19_3(
      Stream<PlayerInfo> var1, @Share("playerList") LocalRef<List<PlayerInfo>> var2, @Share("playerIndex") LocalIntRef var3
   ) {
      List var4 = var1.toList();
      ArrayList var5 = new ArrayList(var4);
      var2.set(var5.subList(0, Math.min(var5.size(), 80)));
      this.lunar$queueTabLogoUpdates((List<PlayerInfo>)var2.get());
      var3.set(0);
      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @ModifyExpressionValue(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;getPlayerInfos$v1_19_4()Ljava/util/List;"
      )}
   )
   private List<PlayerInfo> lunar$capturePlayerList$v1_19_4(
      List<PlayerInfo> var1, @Share("playerList") LocalRef<List<PlayerInfo>> var2, @Share("playerIndex") LocalIntRef var3
   ) {
      var2.set(new ArrayList(var1));
      this.lunar$queueTabLogoUpdates((List<PlayerInfo>)var2.get());
      var3.set(0);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @ModifyExpressionValue(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;getPlayerInfos$v1_19_4()Ljava/util/List;"
      )}
   )
   private List<PlayerInfo> lunar$capturePlayerList(
      List<PlayerInfo> var1, @Share("playerList") LocalRef<List<PlayerInfo>> var2, @Share("playerIndex") LocalIntRef var3
   ) {
      var2.set(new ArrayList(var1));
      this.lunar$queueTabLogoUpdates((List<PlayerInfo>)var2.get());
      var3.set(0);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyExpressionValue(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;getPlayerInfos$v1_19_4()Ljava/util/List;"
      )}
   )
   private List<PlayerInfo> lunar$capturePlayerList$v26_1(
      List<PlayerInfo> var1, @Share("playerList") LocalRef<List<PlayerInfo>> var2, @Share("playerIndex") LocalIntRef var3
   ) {
      var2.set(new ArrayList(var1));
      this.lunar$queueTabLogoUpdates((List<PlayerInfo>)var2.get());
      var3.set(0);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;fill(Lcom/mojang/blaze3d/vertex/PoseStack;IIIII)V",
         ordinal = 2
      )}
   )
   private void lunar$renderPlayerBackground$v1_16_1(
      PoseStack var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      @Share("playerList") LocalRef<List<PlayerInfo>> var7,
      @Share("playerIndex") LocalIntRef var8
   ) {
      this.lunar$renderPlayerBackground(var1, null, var2, var3, var4, var5, var6, var7, var8);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Redirect(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V",
         ordinal = 2
      )}
   )
   private void lunar$renderPlayerBackground$v1_20_0(
      GuiGraphics var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      @Share("playerList") LocalRef<List<PlayerInfo>> var7,
      @Share("playerIndex") LocalIntRef var8
   ) {
      this.lunar$renderPlayerBackground(
         null,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Redirect(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V",
         ordinal = 2
      )}
   )
   private void lunar$renderPlayerBackground$v26_1(
      GuiGraphicsExtractor var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      @Share("playerList") LocalRef<List<PlayerInfo>> var7,
      @Share("playerIndex") LocalIntRef var8
   ) {
      this.lunar$renderPlayerBackground(
         null,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8
      );
   }

   @Unique
   private void lunar$renderPlayerBackground(
      @Nullable PoseStack var1,
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      LocalRef<List<PlayerInfo>> var8,
      LocalIntRef var9
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      if (!var10.isEnabled()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            ((GuiGraphicsExtractor)var2).fill(var3, var4, var5, var6, var7);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            ((GuiGraphics)var2).fill(var3, var4, var5, var6, var7);
         } else {
            GuiComponent.fill(var1, var3, var4, var5, var6, var7);
         }
      } else {
         int var11 = var9.get();
         List var12 = (List)var8.get();
         int var13 = var10.OIHCRRICRHIHHCIRICCHOROHOOCIOC().HHRIIHOHCOOCIHOCHOOIIOCICIHCRR((float)var11);
         if (var12 != null && (Boolean)var10.IHRRCIIORRROICOCCCIOIOCIHCCRIR().get() && var11 < var12.size()) {
            PlayerInfo var14 = (PlayerInfo)var12.get(var11);
            if (var14 != null) {
               var13 = var10.CHCCRHHOHOOHOICOCOROICOIRHORRR(var14.latency);
               var13 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI(var13, 0.1254902F);
            }
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            ((GuiGraphicsExtractor)var2).fill(var3, var4, var5, var6, var13);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            ((GuiGraphics)var2).fill(var3, var4, var5, var6, var13);
         } else {
            GuiComponent.fill(var1, var3, var4, var5, var6, var13);
         }

         var9.set(var11 + 1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @ModifyVariable(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At(
         value = "STORE",
         ordinal = 0
      )},
      ordinal = 0
   )
   private boolean lunar$displayPlayerHead(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      return var2.isEnabled() && !var2.HHCCHOHIRRRCOCOHRCROOOROCIROIH().get() ? false : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @WrapOperation(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;isEncrypted$v1_16_1()Z"
      )}
   )
   private boolean lunar$isEncrypted(Connection var1, Operation<Boolean> var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      return var3.isEnabled() && !var3.HHCCHOHIRRRCOCOHRCROOOROCIROIH().get() ? false : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyVariable(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "STORE",
         ordinal = 0
      )},
      ordinal = 0
   )
   private boolean lunar$displayPlayerHead$v26_2(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      return var2.isEnabled() && !var2.HHCCHOHIRRRCOCOHRCROOOROCIROIH().get() ? false : var1;
   }

   @WrapOperation(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/PlayerInfo;getProfile()Lcom/mojang/authlib/GameProfile;",
         ordinal = 1
      )}
   )
   private GameProfile lunar$onGetPlayerName(PlayerInfo var1, Operation<GameProfile> var2, @Share("playerEntry") LocalRef<UUID> var3) {
      GameProfile var4 = (GameProfile)var2.call(new Object[]{var1});
      UUID var5 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1)
         .bridge$getProfileTextureId();
      if (var5 == null) {
         var5 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var4
         );
      }

      var3.set(var5);
      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;drawShadow$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/network/chat/FormattedText;FFI)I"
      )}
   )
   private int lunar$addLunarLogo$v1_16_1(
      Font var1, PoseStack var2, FormattedText var3, float var4, float var5, int var6, @Share("playerEntry") LocalRef<UUID> var7
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      float var9 = 0.0F;
      Component var14 = this.lunar$applyHypixelChanges((Component)var3);
      UUID var10 = (UUID)var7.get();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var11 = var10
            != null
         ? this.lunar$createLunarTabRenderContext(null, var2)
         : null;
      if (var11 != null) {
         var14 = this.lunar$highlightOwnName(var8, var14, var10);
         if (!var8.OHCIOHRRHRIIRIHROHHRHHHHORIOIH()) {
            if (var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11.OHROIIIOCIRHIHCIOOICCHHCROCIII(), var4, var5, var10)) {
               RenderSystem.color4f$v1_16_1(1.0F, 1.0F, 1.0F, 1.0F);
               var9 = 9.0F;
            }

            var11.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().IRRCHCIRIRCOOOOHCROCCOOCROIIIH();
         }
      }

      Matrix4f var12 = var2.last().pose$v1_16_1();
      int var13 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
         .bridge$drawInternal$v1_16_1(var14, var4 + var9, var5, var6, var12, !var8.isEnabled() || (Boolean)var8.RROCCCHOCHORRROHOOCIIRRIIORRCC().get());
      if (var11 != null && var8.OROIHROHIRIOOOCCICOOOICHRCOCHI(var11.OHROIIIOCIRHIHCIOOICCHHCROCIII(), (float)var13, var5, var10)) {
         var13 += 10;
      }

      return var13;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 16
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;drawShadow$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/network/chat/Component;FFI)I"
      )}
   )
   private int lunar$addLunarLogo$v1_16_5(
      Font var1, PoseStack var2, Component var3, float var4, float var5, int var6, @Share("playerEntry") LocalRef<UUID> var7
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      float var9 = 0.0F;
      var3 = this.lunar$applyHypixelChanges(var3);
      UUID var10 = (UUID)var7.get();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var11 = var10
            != null
         ? this.lunar$createLunarTabRenderContext(null, var2)
         : null;
      if (var11 != null) {
         var3 = this.lunar$highlightOwnName(var8, var3, var10);
         if (!var8.OHCIOHRRHRIIRIHROHHRHHHHORIOIH()) {
            if (var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11.OHROIIIOCIRHIHCIOOICCHHCROCIII(), var4, var5, var10)) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
                  RenderSystem.color4f$v1_16_1(1.0F, 1.0F, 1.0F, 1.0F);
               } else {
                  RenderSystem.setShaderColor$v1_17_0(1.0F, 1.0F, 1.0F, 1.0F);
               }

               var9 = 9.0F;
            }

            var11.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().IRRCHCIRIRCOOOOHCROCCOOCROIIIH();
         }
      }

      int var12 = 0;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         var12 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$drawInternal$v1_19_3(
               var3.getVisualOrderText$v1_16_5(),
               var4 + var9,
               var5,
               var6,
               var2.last().pose$v1_19_3(),
               !var8.isEnabled() || (Boolean)var8.RROCCCHOCHORRROHOOCIIRRIIORRCC().get()
            );
      } else {
         var12 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$drawInternal$v1_16_5(
               var3.getVisualOrderText$v1_16_5(),
               var4 + var9,
               var5,
               var6,
               var2.last().pose$v1_16_1(),
               !var8.isEnabled() || (Boolean)var8.RROCCCHOCHORRROHOOCIIRRIIORRCC().get()
            );
      }

      if (var11 != null && var8.OROIHROHIRIOOOCCICOOOICHRCOCHI(var11.OHROIIIOCIRHIHCIOOICCHHCROCIII(), (float)var12, var5, var10)) {
         var12 += 10;
      }

      return var12;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 29
   )
   @WrapOperation(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString$v1_20_0(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)I"
      )}
   )
   private int lunar$addLunarLogo$v1_20_0(
      GuiGraphics var1, Font var2, Component var3, int var4, int var5, int var6, Operation<Integer> var7, @Share("playerEntry") LocalRef<UUID> var8
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      byte var10 = 0;
      var3 = this.lunar$applyHypixelChanges(var3);
      UUID var11 = (UUID)var8.get();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var12 = var11
            != null
         ? this.lunar$createLunarTabRenderContext(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
            var1.pose$v1_20_0()
         )
         : null;
      if (var12 != null) {
         var3 = this.lunar$highlightOwnName(var9, var3, var11);
         if (!var9.OHCIOHRRHRIIRIHROHHRHHHHORIOIH()) {
            if (var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12.OHROIIIOCIRHIHCIOOICCHHCROCIII(), (float)var4, (float)var5, var11)) {
               RenderSystem.setShaderColor$v1_17_0(1.0F, 1.0F, 1.0F, 1.0F);
               var10 = 9;
            }

            var12.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().IRRCHCIRIRCOOOOHCROCCOOCROIIIH();
         }
      }

      int var13 = var1.drawString$v1_20_0(var2, var3, var4 + var10, var5, var6, var9.isEnabled() ? (Boolean)var9.RROCCCHOCHORRROHOOCIIRRIIORRCC().get() : true);
      if (var12 != null && var9.OROIHROHIRIOOOCCICOOOICHRCOCHI(var12.OHROIIIOCIRHIHCIOOICCHHCROCIII(), (float)var13, (float)var5, var11)) {
         var13 += 10;
      }

      return var13;
   }

   @Unique
   private Component lunar$applyHypixelChanges(Component var1) {
      return (Component)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OHHOCOOICHIICCCRRCRCIHHCOOHIOR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1.getString(),
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1
            )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Redirect(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString$v1_21_6(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"
      )}
   )
   private void lunar$addLunarLogo$v1_21_6(GuiGraphics var1, Font var2, Component var3, int var4, int var5, int var6, @Share("playerEntry") LocalRef<UUID> var7) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      byte var9 = 0;
      var3 = this.lunar$applyHypixelChanges(var3);
      UUID var10 = (UUID)var7.get();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var11 = var10
            == null
         ? null
         : new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
         );
      if (var11 != null) {
         var3 = this.lunar$highlightOwnName(var8, var3, var10);
         if (!var8.OHCIOHRRHRIIRIHROHHRHHHHORIOIH() && var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11, (float)var4, (float)var5, var10)) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
            var9 = 9;
         }
      }

      int var12 = var2.width(var3);
      if (var11 != null) {
         var8.OROIHROHIRIOOOCCICOOOICHRCOCHI(var11, (float)(var4 + var9 + var12), (float)var5, var10);
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
            .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
      }

      var1.drawString$v1_21_6(var2, var3, var4 + var9, var5, var6, var8.isEnabled() ? (Boolean)var8.RROCCCHOCHORRROHOOCIIRRIIORRCC().get() : true);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Redirect(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"
      )}
   )
   private void lunar$addLunarLogo$v26_1(
      GuiGraphicsExtractor var1, Font var2, Component var3, int var4, int var5, int var6, @Share("playerEntry") LocalRef<UUID> var7
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      byte var9 = 0;
      var3 = this.lunar$applyHypixelChanges(var3);
      UUID var10 = (UUID)var7.get();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var11 = var10
            == null
         ? null
         : new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
         );
      if (var11 != null) {
         var3 = this.lunar$highlightOwnName(var8, var3, var10);
         if (!var8.OHCIOHRRHRIIRIHROHHRHHHHORIOIH() && var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11, (float)var4, (float)var5, var10)) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
            var9 = 9;
         }
      }

      int var12 = var2.width(var3);
      if (var11 != null) {
         var8.OROIHROHIRIOOOCCICOOOICHRCOCHI(var11, (float)(var4 + var9 + var12), (float)var5, var10);
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
            .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
      }

      var1.text(var2, var3, var4 + var9, var5, var6, var8.isEnabled() ? (Boolean)var8.RROCCCHOCHORRROHOOCIIRRIIORRCC().get() : true);
   }

   @Unique
   private Component lunar$highlightOwnName(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      Component var2,
      UUID var3
   ) {
      return var1.isEnabled()
            && var1.IROORHHOCRCOOHRROCIOIIOHICIOCH().get()
            && var3.equals(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$getUniqueID())
         ? (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2
               )
               .replaceText(
                  (TextReplacementConfig)TextReplacementConfig.builder()
                     .match(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$getName())
                     .replacement(
                        var1x -> ((Builder)var1x.color(TextColor.color(var1.RROOIRHCIOHROCIIOORIICCOICOIRH().HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F))))
                              .content(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$getName())
                     )
                     .build()
               )
         )
         : var2;
   }

   @Redirect(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;getNameForDisplay(Lnet/minecraft/client/multiplayer/PlayerInfo;)Lnet/minecraft/network/chat/Component;",
         ordinal = 0
      )}
   )
   private Component lunar$checkIfShouldOffsetName(PlayerTabOverlay var1, PlayerInfo var2, @Share("additionWeight") LocalBooleanRef var3) {
      var3.set(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
               .ICOOHIROOOOROROHCHCCOIRHIRICCC()
            && ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2)
                  .bridge$getProfileTextureId()
               != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .CIOOROHHORHHRRRCIORIOIOCOOOIIO()
               .IRCOIIRHIROIIRICRIOIRIOCCIHIOH(
                  ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2)
                     .bridge$getProfileTextureId()
               )
      );
      return var1.getNameForDisplay(var2);
   }

   @Inject(
      method = {"getNameForDisplay"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$nameRenderHook(PlayerInfo var1, CallbackInfoReturnable<Component> var2) {
      Component var3 = (Component)var2.getReturnValue();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1,
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3
                  )
               )
         );
      if (var4 != null && var4.isChanged()) {
         var2.setReturnValue(
            (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
               var4.getComponent()
            )
         );
      }
   }

   @Redirect(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/Math;max(II)I",
         ordinal = 0
      )}
   )
   private int lunar$offsetTextToFitLogo(int var1, int var2, @Share("additionWeight") LocalBooleanRef var3, @Local PlayerInfo var4) {
      UUID var5;
      return var3.get()
            && var4 != null
            && (
                  var5 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var4.getProfile()
                  )
               )
               != null
         ? Math.max(
            var1, var2 + OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().CIOOROHHORHHRRRCIORIOIOCOOOIIO().OHCCHIOCOIOIOCOHICCOHHCRIOOOIR(var5)
         )
         : Math.max(var1, var2);
   }

   @Inject(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$render$head(CallbackInfo var1, @Share("tempHeader") LocalRef<Component> var2, @Share("tempFooter") LocalRef<Component> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      if (var4.isEnabled()) {
         if ((Boolean)var4.OOCRIOCIOHRRIHCCRCCHIHOCRHCHIR().get()) {
            var2.set(this.header);
            this.header = null;
         }

         if ((Boolean)var4.COCRHOCICHCHHORCORRHCHHIHIRHRI().get()) {
            var3.set(this.footer);
            this.footer = null;
         }
      }
   }

   @Inject(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At("RETURN")}
   )
   private void lunar$render$return(CallbackInfo var1, @Share("tempHeader") LocalRef<Component> var2, @Share("tempFooter") LocalRef<Component> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CHCICIOROCCICOIRIRCIHHOICHCICI();
      if (var4.isEnabled()) {
         if ((Boolean)var4.OOCRIOCIOHRRIHCCRCCHIHOCRHCHIR().get()) {
            this.header = (Component)var2.get();
         }

         if ((Boolean)var4.COCRHOCICHCHHORCORRHCHHIHIRHRI().get()) {
            this.footer = (Component)var3.get();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At("RETURN")}
   )
   private void lunar$onPostRender(CallbackInfo var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
         .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
   }

   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI lunar$createLunarTabRenderContext(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var1,
      PoseStack var2
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
         .bridge$getRenderBuffers()
         .bridge$bufferSource();
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
         )
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3)
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
   }

   @Unique
   private void lunar$queueTabLogoUpdates(List<PlayerInfo> var1) {
      Set var2 = var1.stream()
         .filter(IS_REAL_PLAYER)
         .map(
            var0 -> com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var0.getProfile()
               )
         )
         .collect(Collectors.toSet());
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OHICCHIHRRHRIIIHIIIRIORHIHCCRC();
      if (var3 != null && var3.isEnabled() && var3.ORRROIHCOOICIOIHCHIIOHOROCCHHI()) {
         Set var4 = var1.stream()
            .map(
               var0 -> com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var0.getProfile()
                  )
            )
            .collect(Collectors.toSet());
         var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var4);
      }

      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .CIOOROHHORHHRRRCIORIOIOCOOOIIO()
         .CIHCCCICCIHOORHHIIORCHICRIROCI(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @ModifyVariable(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At(
         value = "STORE",
         ordinal = 0
      )},
      ordinal = 0
   )
   private boolean lunar$rewindRenderPlayerHead(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      return var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC() || var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyVariable(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "STORE",
         ordinal = 0
      )},
      ordinal = 0
   )
   private boolean lunar$rewindRenderPlayerHead$v26_2(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      return var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC() || var1;
   }
}
