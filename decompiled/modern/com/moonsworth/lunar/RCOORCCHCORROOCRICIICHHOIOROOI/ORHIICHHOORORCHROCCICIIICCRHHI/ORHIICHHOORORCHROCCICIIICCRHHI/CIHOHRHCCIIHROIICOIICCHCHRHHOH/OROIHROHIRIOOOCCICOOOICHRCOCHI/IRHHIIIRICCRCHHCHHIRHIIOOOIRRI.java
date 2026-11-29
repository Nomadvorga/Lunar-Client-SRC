package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.common.collect.ImmutableSet;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.CORIOICICHCORORHHHORRIROHHHIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.File;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DirectJoinServerScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.ManageServerScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.EditWorldScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.ClickEvent_v1_16_1;
import net.minecraft.network.chat.ClickEvent_v1_21_5;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.ClickEvent_v1_16_1.Action;
import net.minecraft.network.chat.ClickEvent_v1_21_5.OpenUrl;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Util.OS_v1_16_1;
import net.minecraft.util.Util.OS_v1_21_11;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Screen.class})
public abstract class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI extends AbstractContainerEventHandler implements CRORHCOICCROICICCIOHROHOCIROOR, ContainerEventHandler {
   @Shadow
   public int width;
   @Shadow
   public int height;
   @Final
   @Shadow
   @Nullable
   public Minecraft minecraft;
   @Unique
   private static final Set<Class<?>> LUNAR$HIDE_BRAND_ON = Stream.of(
         JoinMultiplayerScreen.class,
         DirectJoinServerScreen.class,
         ManageServerScreen.class,
         ChatScreen.class,
         SelectWorldScreen.class,
         EditWorldScreen.class,
         ConnectScreen.class,
         CreateWorldScreen.class,
         LanguageSelectScreen.class,
         ConfirmScreen.class,
         LevelLoadingScreen.class,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? null : ReceivingLevelScreen.class,
         ProgressScreen.class,
         TitleScreen.class,
         RealmsNotificationsScreen.class
      )
      .filter(Objects::nonNull)
      .collect(ImmutableSet.toImmutableSet());
   @Unique
   @Nullable
   private Thread lunar$scalingInventoryThread = null;

   @Shadow
   public static boolean hasShiftDown$v1_16_1() {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @WrapMethod(
      method = {"sendMessage$v1_16_1(Ljava/lang/String;Z)V"}
   )
   private void lunar$wrapSendMessage(String var1, boolean var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var1
               )
         );
      boolean var5 = var4 != null && var4.isCancelled();
      if (!var5) {
         String var6 = var4 == null ? var1 : var4.getMessage();
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.IOHHHIRRHCOHIHRIICIHICHCHHCRIH(
            var6
         );
         var3.call(new Object[]{var6, var2});
      }
   }

   @Inject(
      method = {"render$v1_16_1", "render$v1_20_0", "extractRenderState$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$renderLunarClientBrand(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROIOHIOOCRRCROHIRIOHIRRRRHCRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CORRIRRHIRHIHHRCRRRRIHRIRHICOH();
      Screen var3 = (Screen)this;
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         && var2.isEnabled()
         && var2.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((CRORHCOICCROICICCIOHROHOCIROOR)var3)) {
         var2.IIIOHIOHHOIOCRICCHRCIRHORCOCRO();
      }

      if (!LUNAR$HIDE_BRAND_ON.contains(this.getClass()) && !(var3 instanceof ChatScreen)) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
            .bridge$getRenderBuffers()
            .bridge$bufferSource();
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 = null;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            var5 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)GuiGraphicsExtractor.newInstance(
               Minecraft.getInstance(), Minecraft.getInstance().gameRenderer.gameRenderState$v26_1.guiRenderState, 0, 0
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var5 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)GuiGraphics.newInstance$v1_21_11(
               Minecraft.getInstance(), Minecraft.getInstance().gameRenderer.guiRenderState$v1_21_6, 0, 0
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var5 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)GuiGraphics.newInstance$v1_21_6(
               Minecraft.getInstance(), Minecraft.getInstance().gameRenderer.guiRenderState$v1_21_6
            );
         }

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var6;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            var6 = var5 == null
               ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                  new PoseStack()
               )
               : var5.bridge$getPoseStack();
         } else {
            var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
               new PoseStack()
            );
         }

         float var7 = 1.0F;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 && var3 != null) {
            var7 = ((CRORHCOICCROICICCIOHROHOCIROOR)var3).bridge$getInventoryScaleFactor();
         }

         var6.bridge$pushPose();
         var6.bridge$scale(var7, var7, 1.0F);
         Object var8;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var8 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               var5
            );
         } else {
            var8 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(var6)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4)
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
               .OHROIIIOCIRHIHCIOOICCHHCROCIII();
         }

         Object var9 = var8;
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.class,
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               var1x -> var1x.wrapEvents(
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                           var9,
                           com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LUNAR_BRANDING
                        ),
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           var9,
                           com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LUNAR_BRANDING
                        )
                  ),
               () -> com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
                     var9, (float)this.width, (float)this.height
                  )
            );
         var8.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0 -> var0.RCHHRCHROICOHCCCHIIHOIHRCIHORO().ORCHHROHIHOORHOHHCRRCOOIROCCIC());
         var6.bridge$popPose();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({6})
   @Inject(
      method = {"onClose"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$containerCloseEvent$v1_16_1(CallbackInfo var1) {
      if (this instanceof AbstractContainerScreen) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this
                  )
            );
         if (var2 != null && var2.isCancelled()) {
            var1.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Redirect(
      method = {"renderBackground$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;fillGradient$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;IIIIII)V"
      )}
   )
   private void lunar$menuBlurGradient$v1_16(Screen var1, PoseStack var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      this.lunar$menuBlurGradient(this, var2, var3, var4, var5, var6, var7, var8);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @Redirect(
      method = {"renderBackground$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;fillGradient$v1_19_4(Lcom/mojang/blaze3d/vertex/PoseStack;IIIIII)V"
      )}
   )
   @Dynamic
   private void lunar$menuBlurGradient$v1_19_4(PoseStack var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.lunar$menuBlurGradient(this, var1, var2, var3, var4, var5, var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 18
   )
   @Redirect(
      method = {"renderBackground$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;fillGradient(IIIIII)V"
      )}
   )
   private void lunar$menuBlurGradient$v1_20(GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.lunar$menuBlurGradient(var1, var1.pose$v1_20_0, var2, var3, var4, var5, var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   @Redirect(
      method = {"renderBackground$v1_20_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;renderTransparentBackground$v1_20_2(Lnet/minecraft/client/gui/GuiGraphics;)V"
      )}
   )
   @Dynamic
   private void lunar$menuBlurGradient$v1_20_2(Screen var1, GuiGraphics var2) {
      this.lunar$menuBlurGradient(var2, var2.pose$v1_20_0, 0, 0, this.width, this.height, -1072689136, -804253680);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @WrapOperation(
      method = {"renderBackground$v1_20_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;renderMenuBackground$v1_20_5(Lnet/minecraft/client/gui/GuiGraphics;)V"
      )}
   )
   private void lunar$menuBlurGradient$v1_20_5(Screen var1, GuiGraphics var2, Operation<Void> var3) {
      if (this.minecraft.level == null) {
         var3.call(new Object[]{var1, var2});
      } else {
         this.lunar$menuBlurGradient(
            var2, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2).bridge$getPoseStack(), 0, 0, this.width, this.height, -1072689136, -804253680
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"extractBackground$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;extractMenuBackground$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V"
      )}
   )
   private void lunar$menuBlurGradient$v26_1(Screen var1, GuiGraphicsExtractor var2, Operation<Void> var3) {
      if (this.minecraft.level == null) {
         var3.call(new Object[]{var1, var2});
      } else {
         this.lunar$menuBlurGradient(
            var2, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2).bridge$getPoseStack(), 0, 0, this.width, this.height, -1072689136, -804253680
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"extractMenuBackground$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIII)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$menuBlurGradient$v26_2(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, CallbackInfo var6) {
      if (this instanceof PauseScreen) {
         var6.cancel();
         this.lunar$menuBlurGradient(
            var1, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), 0, 0, this.width, this.height, -1072689136, -804253680
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @WrapMethod(
      method = {"renderTransparentBackground$v1_20_2"}
   )
   private void lunar$menuBlurGradient$v1_21_9(GuiGraphics var1, Operation<Void> var2) {
      if (this.minecraft.level == null) {
         var2.call(new Object[]{var1});
      } else {
         this.lunar$menuBlurGradient(
            var1, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), 0, 0, this.width, this.height, -1072689136, -804253680
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"extractTransparentBackground$v26_1"}
   )
   private void lunar$menuBlurGradient$v26_1(GuiGraphicsExtractor var1, Operation<Void> var2) {
      if (this.minecraft.level == null) {
         var2.call(new Object[]{var1});
      } else {
         this.lunar$menuBlurGradient(
            var1, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), 0, 0, this.width, this.height, -1072689136, -804253680
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Redirect(
      method = {"renderBackground$v1_20_2", "extractBackground$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;level:Lnet/minecraft/client/multiplayer/ClientLevel;"
      )}
   )
   private ClientLevel lunar$renderBackground(Minecraft var1) {
      Screen var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? Minecraft.getInstance().gui.screen$v26_2 : Minecraft.getInstance().screen$v1_16_1;
      return var2 instanceof JoinMultiplayerScreen ? null : var1.level;
   }

   @Unique
   private void lunar$menuBlurGradient(Object var1, PoseStack var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROIOHIOOCRRCROHIRIOHIRRRRHCRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CORRIRRHIRHIHHRCRRRRIHRIRHICOH();
      Screen var10 = (Screen)this;
      if (var9.isEnabled()) {
         Optional var11 = var9.OHOICORIHCIHIRCCHHCIRHIIICOOIH((CRORHCOICCROICICCIOHROHOCIROOR)var10);
         if (var11.isPresent()) {
            var7 = var8 = (Integer)var11.get();
         }
      }

      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var14 = this.lunar$screenBackgroundContext(
         var1, var2
      );
      int var12 = var7;
      int var13 = var8;
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            var1x -> var1x.wrapEvents(
                  () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var14,
                        com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.GRADIENT_BACKDROP
                     ),
                  () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        var14,
                        com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.GRADIENT_BACKDROP
                     )
               ),
            () -> {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  ((GuiGraphicsExtractor)var1).fillGradient(var3, var4, var5, var6, var12, var13);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
                  ((GuiGraphics)var1).fillGradient(var3, var4, var5, var6, var12, var13);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 16) {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.bridge$fillGradient$v1_19_4(
                     var2, var3, var4, var5, var6, var12, var13
                  );
               } else {
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1)
                     .bridge$fillGradient$v1_16_1(var2, var3, var4, var5, var6, var12, var13);
               }
            }
         );
   }

   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$screenBackgroundContext(
      Object var1, PoseStack var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         return new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
         );
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var3;
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var4;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            var4 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
            var3 = var4.bridge$getPoseStack();
         } else {
            var4 = null;
            var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2;
         }

         return new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(var3)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                     .bridge$getRenderBuffers()
                     .bridge$bufferSource()
               )
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapMethod(
      method = {"init$v1_16_1(Lnet/minecraft/client/Minecraft;II)V"}
   )
   private void lunar$wrapSetWorldAndResolution$v1_16_1(Minecraft var1, int var2, int var3, Operation<Void> var4) {
      this.lunar$wrapSetWorldAndResolution();
      var4.call(new Object[]{var1, var2, var3});
      if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().COIHRCRCIORIICROHOHCHHCIORIOHC()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this
                  )
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapMethod(
      method = {"init$v1_21_11"}
   )
   private void lunar$wrapSetWorldAndResolution$v1_21_11(int var1, int var2, Operation<Void> var3) {
      this.lunar$wrapSetWorldAndResolution();
      var3.call(new Object[]{var1, var2});
      if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().COIHRCRCIORIICROHOHCHHCIORIOHC()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this
                  )
            );
      }
   }

   @Unique
   private void lunar$wrapSetWorldAndResolution() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.RROOORCCHOCIOIOCHIICHRCOHORHOH()
         && (
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null
               || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() == null
               || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                  .OCCIROIIRHHCICOOOIIHROHIHRCICI()
                  .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         )) {
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
            new CORIOICICHCORORHHHORRIROHHHIOI(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO())
         );
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.bridge$setPanorama(
            com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOOCICOCIICCOOHHRRIRCOIOCIRHC()
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @WrapMethod(
      method = {"renderTooltip$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"}
   )
   private void lunar$wrapTooltipRender(
      PoseStack var1,
      List<? extends FormattedText> var2,
      int var3,
      int var4,
      Operation<Void> var5,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var6,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var7,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var8
   ) {
      this.lunar$modifyComponents$v1_16(var1, var2, var3, var4, var5, var6, var7, var8, var2.stream().map(FormattedText::getString));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({7})
   @WrapMethod(
      method = {"renderTooltip$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"}
   )
   private void lunar$wrapTooltipRender$v1_16_5(
      PoseStack var1,
      List<? extends FormattedCharSequence> var2,
      int var3,
      int var4,
      Operation<Void> var5,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var6,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var7,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var8
   ) {
      this.lunar$modifyComponents$v1_16(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var2.stream()
            .map(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI::CCCRIROROCORHRRIIOCIOHRCROIOHH
            )
      );
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   private void lunar$modifyComponents$v1_16(
      PoseStack var1,
      List<? extends FormattedText> var2,
      int var3,
      int var4,
      Operation<Void> var5,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var6,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var7,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var8,
      Stream<String> var9
   ) {
      var6.set(
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
            )
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                  .bridge$getRenderBuffers()
                  .bridge$bufferSource()
            )
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
      );
      var7.set(
         new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var6.get()
         )
      );
      var8.set(
         (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> {
                  List var4x = var9.map(
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH::asAdventure
                     )
                     .map(com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI::new)
                     .collect(Collectors.toList());
                  return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var7.get(),
                     var4x,
                     var3,
                     var4,
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                        .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                        .CRHIHOIOIICRRIHHRIHROCIHOHORHH()
                        .ICIOICRIOORCCHOIIIHCROIOCRHHHI()
                  );
               }
            )
      );
      if (var8.get() == null
         || !((com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var8.get())
            .isCancelled()) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var6.get())
            .push();
         var5.call(new Object[]{var1, var2, var3, var4});
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var6.get())
            .pop();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @ModifyExpressionValue(
      method = {"renderTooltip$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;size()I"
      )}
   )
   private int lunar$cancelLoopIter$v1_16_1(
      int var1,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var2
   ) {
      return var2.get() != null
            && ((com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.get())
               .isModified()
         ? 0
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({7})
   @ModifyExpressionValue(
      method = {"renderTooltip$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;size()I"
      )}
   )
   @Dynamic
   private int lunar$cancelLoopIter$v1_16_5(
      int var1,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var2
   ) {
      return var2.get() != null
            && ((com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.get())
               .isModified()
         ? 0
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Inject(
      method = {"renderTooltip$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/screens/Screen;width:I",
         opcode = 180
      )}
   )
   private void lunar$updateSize$v1_16_1(
      PoseStack var1,
      List<? extends FormattedText> var2,
      int var3,
      int var4,
      CallbackInfo var5,
      @Local(ordinal = 2) LocalIntRef var6,
      @Local(ordinal = 6) LocalIntRef var7,
      @Share("actualW") LocalIntRef var8,
      @Share("actualH") LocalIntRef var9,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var10
   ) {
      var8.set(var6.get());
      var9.set(var7.get());
      this.lunar$updateSizeForRender$v1_16(var8, var9, var10);
      var6.set(var8.get());
      var7.set(var9.get());
      this.lunar$updateSizeForPositioning$v1_16(var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({7})
   @Inject(
      method = {"renderTooltip$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/screens/Screen;width:I",
         opcode = 180
      )}
   )
   @Dynamic
   private void lunar$updateSize$v1_16_5(
      PoseStack var1,
      List<? extends FormattedCharSequence> var2,
      int var3,
      int var4,
      CallbackInfo var5,
      @Local(ordinal = 2) LocalIntRef var6,
      @Local(ordinal = 6) LocalIntRef var7,
      @Share("actualW") LocalIntRef var8,
      @Share("actualH") LocalIntRef var9,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var10
   ) {
      var8.set(var6.get());
      var9.set(var7.get());
      this.lunar$updateSizeForRender$v1_16(var8, var9, var10);
      var6.set(var8.get());
      var7.set(var9.get());
      this.lunar$updateSizeForPositioning$v1_16(var6, var7);
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   private void lunar$updateSizeForPositioning$v1_16(LocalIntRef var1, LocalIntRef var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IIHOCCICCIHIIHHROHIOORHRRHHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CRHIHOIOIICRRIHHRIHROCIHOHORHH();
      float var4 = (Float)var3.IOCHHHCRCOROIIORRCOHCOIIOROIHI().get();
      if (var3.isEnabled()) {
         var1.set((int)((float)var1.get() * var4));
         var2.set((int)((float)var2.get() * var4));
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   private void lunar$updateSizeForRender$v1_16(
      LocalIntRef var1,
      LocalIntRef var2,
      LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var3
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.get();
      if (var4 != null && var4.isModified()) {
         var2.set(0);
         var1.set(0);

         for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 : var4.OCRORIORIOOIHHHOOHHCRORHCIHRRC()) {
            int var7 = var6.bridge$getWidth(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO());
            if (var7 > var1.get()) {
               var1.set(var7);
            }

            var2.set(var2.get() + var6.bridge$getHeight(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO()));
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Inject(
      method = {"renderTooltip$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V"
      )}
   )
   @Dynamic
   private void lunar$modifyPosition$v1_16_1(
      PoseStack var1,
      List<? extends FormattedText> var2,
      int var3,
      int var4,
      CallbackInfo var5,
      @Local(ordinal = 2) LocalIntRef var6,
      @Local(ordinal = 6) LocalIntRef var7,
      @Local(ordinal = 3) LocalIntRef var8,
      @Local(ordinal = 4) LocalIntRef var9,
      @Share("actualW") LocalIntRef var10,
      @Share("actualH") LocalIntRef var11,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var12,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var13
   ) {
      this.lunar$modifyPosition$v1_16(var6, var7, var8, var9, var10, var11, var12, var13);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({7})
   @Inject(
      method = {"renderTooltip$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V"
      )}
   )
   @Dynamic
   private void lunar$modifyPosition$v1_16_5(
      PoseStack var1,
      List<? extends FormattedCharSequence> var2,
      int var3,
      int var4,
      CallbackInfo var5,
      @Local(ordinal = 2) LocalIntRef var6,
      @Local(ordinal = 6) LocalIntRef var7,
      @Local(ordinal = 3) LocalIntRef var8,
      @Local(ordinal = 4) LocalIntRef var9,
      @Share("actualW") LocalIntRef var10,
      @Share("actualH") LocalIntRef var11,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var12,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var13
   ) {
      this.lunar$modifyPosition$v1_16(var6, var7, var8, var9, var10, var11, var12, var13);
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   private void lunar$modifyPosition$v1_16(
      LocalIntRef var1,
      LocalIntRef var2,
      LocalIntRef var3,
      LocalIntRef var4,
      LocalIntRef var5,
      LocalIntRef var6,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var7,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var8
   ) {
      var1.set(var5.get());
      var2.set(var6.get());
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var3.get(), var4.get(), var1.get(), var2.get()
               )
         );
      if (var9 != null && var9.isModified()) {
         int var10 = var9.HOOHIICHRHHRCRRRHIOIIHHRIIROIC();
         int var11 = var9.OCCHIRCIICOHHOROHHCRRHOIHRRRCO();
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8.get())
            .CRRCORCHIOCRROCCCHRORCOORCCRCI((float)var10, (float)var11);
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IIHOCCICCIHIIHHROHIOORHRRHHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CRHIHOIOIICRRIHHRIHROCIHOHORHH();
         float var13 = (Float)var12.IOCHHHCRCOROIIORRCOHCOIIOROIHI().get();
         if (!var12.isEnabled()) {
            var13 = 1.0F;
         }

         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8.get())
            .RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var13 * var9.getScale(), var13 * var9.getScale());
         var3.set(0);
         var4.set(0);
      }

      if (var9 != null) {
         var9.updateCache();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Inject(
      method = {"renderTooltip$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V"
      )}
   )
   private void lunar$renderComponents$v1_16_1(
      PoseStack var1,
      List<? extends FormattedText> var2,
      int var3,
      int var4,
      CallbackInfo var5,
      @Local(ordinal = 3) int var6,
      @Local(ordinal = 4) int var7,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var8,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var9,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var10
   ) {
      this.lunar$renderComponents$v1_16(var6, var7, var8, var9, var10);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({7})
   @Inject(
      method = {"renderTooltip$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/util/List;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V"
      )}
   )
   @Dynamic
   private void lunar$renderComponents$v1_16_5(
      PoseStack var1,
      List<? extends FormattedCharSequence> var2,
      int var3,
      int var4,
      CallbackInfo var5,
      @Local(ordinal = 3) int var6,
      @Local(ordinal = 4) int var7,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var8,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var9,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var10
   ) {
      this.lunar$renderComponents$v1_16(var6, var7, var8, var9, var10);
   }

   @Unique
   private void lunar$renderComponents$v1_16(
      int var1,
      int var2,
      LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var3,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var4,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var5
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.get();
      if (var6 != null && var6.isModified()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var4.get();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5.get();
         if (var7 == null || var8 == null) {
            return;
         }

         int var9 = var2;

         for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var12 : var6.OCRORIORIOOIHHHOOHHCRORHCIHRRC()) {
            if (var12 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13
               )
             {
               var7.push();
               var7.translate((double)var1, (double)var9, 0.0);
               var13.HORRHIOCHIROOHCHIHRIRCRIIHOIRH().render(var7, var8);
               var7.pop();
            } else if (var12 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var14
               )
             {
               ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5.get())
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO(), var14.bridge$getComponent(), var1, var9, -1, true
                  );
            }

            var9 += var12.bridge$getHeight(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO());
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @WrapMethod(
      method = {"renderTooltipInternal$v1_17_0"}
   )
   private void lunar$wrapTooltipRender$v1_17_0(
      PoseStack var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      Operation<Void> var5,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var6,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var7,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var8
   ) {
      var8.set(this.lunar$fireModifyComponents(var6, var7, var2, var3, var4, var1));
      if (var8.get() == null
         || !((com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var8.get())
            .isCancelled()) {
         List var9 = var8.get() != null
            ? ((com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var8.get())
               .HCOCIICIIRIRRIOIIHIRIIIHHICROH()
            : var2;
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var6.get())
            .push();
         var5.call(new Object[]{var1, var9, var3, var4});
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var6.get())
            .pop();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"renderTooltipInternal$v1_17_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/screens/Screen;width:I",
         opcode = 180
      )}
   )
   private void lunar$modifySize$v1_17(
      PoseStack var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      CallbackInfo var5,
      @Local(ordinal = 2) LocalIntRef var6,
      @Local(ordinal = 3) LocalIntRef var7,
      @Share("actualW") LocalIntRef var8,
      @Share("actualH") LocalIntRef var9,
      @Share("modifyComponents") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var10
   ) {
      var8.set(var6.get());
      var9.set(var7.get());
      this.lunar$updateSizeForRender$v1_16(var8, var9, var10);
      var6.set(var8.get());
      var7.set(var9.get());
      this.lunar$updateSizeForPositioning$v1_16(var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"renderTooltipInternal$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V"
      )}
   )
   private void lunar$modifyPosition(
      PoseStack var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      CallbackInfo var5,
      @Local(argsOnly = true) List<ClientTooltipComponent> var6,
      @Local(ordinal = 2) LocalIntRef var7,
      @Local(ordinal = 3) LocalIntRef var8,
      @Local(ordinal = 4) LocalIntRef var9,
      @Local(ordinal = 5) LocalIntRef var10,
      @Share("actualW") LocalIntRef var11,
      @Share("actualH") LocalIntRef var12,
      @Share("pos") LocalRef<Vector2ic> var13,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var14,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var15
   ) {
      var7.set(var11.get());
      var8.set(var12.get());
      var13.set(new Vector2i(var9.get(), var10.get()));
      var13.set(this.lunar$modifyPosition((Vector2ic)var13.get(), var6, var13, var14, var15));
      var9.set(((Vector2ic)var13.get()).x());
      var10.set(((Vector2ic)var13.get()).y());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"renderTooltipInternal$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V"
      )}
   )
   private void lunar$renderObjComponents$v1_17_0(
      PoseStack var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      CallbackInfo var5,
      @Share("pos") LocalRef<Vector2ic> var6,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var7,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var8
   ) {
      this.lunar$renderObjComponents(var2, var7, var8, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 16
   )
   @WrapMethod(
      method = {"renderTooltipInternal$v1_19_3"}
   )
   private void lunar$wrapTooltipRender$v1_19_3(
      PoseStack var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      ClientTooltipPositioner var5,
      Operation<Void> var6,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var7,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var8
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = this.lunar$fireModifyComponents(
         var7, var8, var2, var3, var4, var1
      );
      if (var9 == null || !var9.isCancelled()) {
         List var10 = var9 != null ? var9.HCOCIICIIRIRRIOIIHIRIIIHHICROH() : var2;
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var7.get())
            .push();
         var6.call(new Object[]{var1, var10, var3, var4, var5});
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var7.get())
            .pop();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 16
   )
   @WrapOperation(
      method = {"renderTooltipInternal$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;positionTooltip$v1_19_3(Lnet/minecraft/client/gui/screens/Screen;IIII)Lorg/joml/Vector2ic;"
      )}
   )
   private Vector2ic lunar$modifyPosition$v1_19_3(
      ClientTooltipPositioner var1,
      Screen var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Operation<Vector2ic> var7,
      @Local(argsOnly = true) List<ClientTooltipComponent> var8,
      @Share("pos") LocalRef<Vector2ic> var9,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var10,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var11
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IIHOCCICCIHIIHHROHIOORHRRHHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CRHIHOIOIICRRIHHRIHROCIHOHORHH();
      int var13 = var5;
      int var14 = var6;
      float var15 = (Float)var12.IOCHHHCRCOROIIORRCOHCOIIOROIHI().get();
      if (var12.isEnabled()) {
         var13 = (int)((float)var5 * var15);
         var14 = (int)((float)var6 * var15);
      }

      Vector2ic var16 = (Vector2ic)var7.call(new Object[]{var1, var2, var3, var4, var13, var14});
      return this.lunar$modifyPosition(var16, var8, var9, var10, var11);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 16
   )
   @Inject(
      method = {"renderTooltipInternal$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V"
      )}
   )
   private void lunar$renderObjComponents$v1_19_3(
      PoseStack var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      ClientTooltipPositioner var5,
      CallbackInfo var6,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var7,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var8,
      @Share("pos") LocalRef<Vector2ic> var9
   ) {
      this.lunar$renderObjComponents(var2, var7, var8, var9);
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 16
   )
   private void lunar$renderObjComponents(
      List<ClientTooltipComponent> var1,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var2,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var3,
      LocalRef<Vector2ic> var4
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var2.get();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3.get();
      if (var5 != null && var6 != null) {
         int var7 = ((Vector2ic)var4.get()).x();
         int var8 = ((Vector2ic)var4.get()).y();

         for (int var9 = 0; var9 < var1.size(); var9++) {
            ClientTooltipComponent var10 = (ClientTooltipComponent)var1.get(var9);
            if (var10 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11
               )
             {
               var5.push();
               var5.translate((double)var7, (double)var8, 0.0);
               var11.HORRHIOCHIROOHCHIHRIRCRIIHOIRH().render(var5, var6);
               var5.pop();
            }

            var8 += var10.getHeight$v1_17_0();
         }
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 16
   )
   private com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$fireModifyComponents(
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var1,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var2,
      List<ClientTooltipComponent> var3,
      int var4,
      int var5,
      PoseStack var6
   ) {
      var1.set(
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var6
            )
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                  .bridge$getRenderBuffers()
                  .bridge$bufferSource()
            )
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
      );
      var2.set(
         new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var1.get()
         )
      );
      return (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2.get(),
                  var3,
                  var4,
                  var5,
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .CRHIHOIOIICRRIHHRIHROCIHOHORHH()
                     .ICIOICRIOORCCHOIIIHCROIOCRHHHI()
               )
         );
   }

   @Unique
   private Vector2ic lunar$modifyPosition(
      Vector2ic var1,
      @Local(argsOnly = true) Object var2,
      LocalRef<Vector2ic> var3,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var4,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var5
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> {
               int var2x = 0;
               int var3x = 0;

               for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6x : (List)var2) {
                  var3x += var6x.bridge$getHeight(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO());
                  int var7x = var6x.bridge$getWidth(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO());
                  if (var7x > var2x) {
                     var2x = var7x;
                  }
               }

               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1.x(), var1.y(), var2x, var3x
               );
            }
         );
      if (var6 != null && var6.isModified()) {
         int var7 = var6.HOOHIICHRHHRCRRRHIOIIHHRIIROIC();
         int var8 = var6.OCCHIRCIICOHHOROHHCRRHOIHRRRCO();
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5.get())
            .CRRCORCHIOCRROCCCHRORCOORCCRCI((float)var7, (float)var8);
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IIHOCCICCIHIIHHROHIOORHRRHHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CRHIHOIOIICRRIHHRIHROCIHOHORHH();
         float var10 = (Float)var9.IOCHHHCRCOROIIORRCOHCOIIOROIHI().get();
         if (!var9.isEnabled()) {
            var10 = 1.0F;
         }

         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5.get())
            .RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var10 * var6.getScale(), var10 * var6.getScale());
         var3.set(new Vector2i(0, 0));
      } else {
         var3.set(var1);
      }

      if (var6 != null) {
         var6.updateCache();
      }

      return (Vector2ic)var3.get();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"hasShiftDown"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$isShiftKeyDown(CallbackInfoReturnable<Boolean> var0) {
      ORIRROORIIOOHHOHRIHCCRRHIORIOI var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO();
      if (var1 != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = var1.OCCIROIIRHHCICOOOIIHROHIHRCICI();
         if (!var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
            return;
         }

         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2.CIRCRIROCCCOORROOHCCCOIOCOICII()
               .CRRRCHCHCRRHIHCIHCIRRCCIRORCHO()
               .get())
            .IHHOCORRHORIROOOCOICRRROOHIOCC();
         var0.setReturnValue(var3.CIORIHOORHIHIRIHRRIRRICROIRCHI());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"hasControlDown"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$isCtrlKeyDown(CallbackInfoReturnable<Boolean> var0) {
      ORIRROORIIOOHHOHRIHCCRRHIORIOI var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO();
      if (var1 != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = var1.OCCIROIIRHHCICOOOIIHROHIHRCICI();
         if (!var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
            return;
         }

         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2.CIRCRIROCCCOORROOHCCCOIOCOICII()
               .CRRRCHCHCRRHIHCIHCIRRCCIRORCHO()
               .get())
            .IHHOCORRHORIROOOCOICRRROOHIOCC();
         var0.setReturnValue(var3.OROOHOCCIICRHICHHHORIIHHROICRO());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @Inject(
      method = {"handleComponentClicked"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;chatLinksPrompt$v1_16_1:Z",
         opcode = 180,
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private static void lunar$maliciousUrlWarning$v1_16_1(Style var0, CallbackInfoReturnable<Boolean> var1) {
      URI var2 = lunar$getClickEventValue(var0);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .CHHRIHRRRCOOHOIRIICIRCHRHICIIO()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen(), var2)) {
         var1.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 29
   )
   @Inject(
      method = {"handleComponentClicked"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Options;chatLinksPrompt$v1_19_pre()Lnet/minecraft/client/OptionInstance;",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private static void lunar$maliciousUrlWarning$v1_19_pre(Style var0, CallbackInfoReturnable<Boolean> var1) {
      URI var2 = lunar$getClickEventValue(var0);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .CHHRIHRRRCOOHOIRIICIRCHRHICIIO()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen(), var2)) {
         var1.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"clickUrlAction$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Options;chatLinksPrompt$v1_19_pre()Lnet/minecraft/client/OptionInstance;",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private static void lunar$maliciousUrlWarning$v1_21_6(Minecraft var0, @Nullable Screen var1, URI var2, CallbackInfoReturnable<Boolean> var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .CHHRIHRRRCOOHOIRIICIRCHRHICIIO()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CRORHCOICCROICICCIOHROHOCIROOR)var1, var2)) {
         var3.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @WrapWithCondition(
      method = {"defaultHandleClickEvent$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;clickUrlAction$v1_21_6(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;Ljava/net/URI;)Z"
      )}
   )
   private static boolean lunar$preventRewindOpenUrl$v1_21_6(Minecraft var0, Screen var1, URI var2) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   @WrapWithCondition(
      method = {"defaultHandleClickEvent$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Util$OS_v1_16_1;openFile(Ljava/io/File;)V"
      )}
   )
   private static boolean lunar$preventRewindOpenFile$v1_21_6(OS_v1_16_1 var0, File var1) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 39
   )
   @WrapWithCondition(
      method = {"defaultHandleClickEvent$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Util$OS_v1_21_11;openFile$v1_21_11(Ljava/io/File;)V"
      )}
   )
   private static boolean lunar$preventRewindOpenFile$v1_21_11(OS_v1_21_11 var0, File var1) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapWithCondition(
      method = {"defaultHandleClickEvent$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/Blaze3D;openPath$v26_3(Ljava/nio/file/Path;)V"
      )}
   )
   private static boolean lunar$preventRewindOpenFile$v26_3(Path var0) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @WrapWithCondition(
      method = {"defaultHandleClickEvent$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyboardHandler;setClipboard(Ljava/lang/String;)V"
      )}
   )
   private static boolean lunar$preventRewindCopyToClipboard$v1_21_6(KeyboardHandler var0, String var1) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Inject(
      method = {"handleComponentClicked$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$preventRewindSystemClickEvent$v1_16_1(Style var0, CallbackInfoReturnable<Boolean> var1) {
      if (var0 != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         && !hasShiftDown$v1_16_1()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
            ClickEvent_v1_16_1 var2 = var0.getClickEvent$v1_16_1();
            if (var2 != null && (var2.getAction() == Action.OPEN_URL || var2.getAction() == Action.OPEN_FILE)) {
               var1.setReturnValue(true);
            }
         } else {
            ClickEvent_v1_21_5 var3 = var0.getClickEvent$v1_21_5();
            if (var3 != null
               && (
                  var3.action() == net.minecraft.network.chat.ClickEvent_v1_21_5.Action.OPEN_URL
                     || var3.action() == net.minecraft.network.chat.ClickEvent_v1_21_5.Action.OPEN_FILE
               )) {
               var1.setReturnValue(true);
            }
         }
      }
   }

   @Unique
   private static URI lunar$getClickEventValue(Style var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         if (var0.getClickEvent$v1_21_5() instanceof OpenUrl var2) {
            return var2.uri;
         }
      } else {
         ClickEvent_v1_16_1 var4 = var0.getClickEvent$v1_16_1();
         if (var4 != null && var4.getAction() == Action.OPEN_URL) {
            try {
               return new URI(var4.getValue());
            } catch (Exception var3) {
            }
         }
      }

      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Inject(
      method = {"renderWithTooltipAndSubtitles$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;renderDeferredElements$v1_21_9()V"
      )}
   )
   private void lunar$onRenderDeferred(GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (var6.isEnabled()
         && (Boolean)var6.OOIOCROHRCICRHOROIRCICROOOCCRI().get()
         && com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHOHIOROIIIHRORHRRIICOORCIRHCI()
            != -1) {
         String var7 = null;
         Style var8 = var1.clickableTextStyle$v1_21_11;
         if (var8 != null && var8.getClickEvent$v1_21_5() instanceof OpenUrl var9) {
            var7 = var9.uri.toString();
         }

         if (var6.ROOHIRHROIIHRRCCHCRRORRHCIHHCH().OIOICICCCHHHOOOROHIIOCHOOIOOCO(var7)) {
            this.lunar$registerChatImagePreview((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1);
            return;
         }
      }

      var6.ROOHIRHROIIHRRCCHCRRORRHCIHHCH().RHHRCOOIOCRICOHRCRIIOCIOCICICC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractRenderStateWithTooltipAndSubtitles$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;extractDeferredElements(IIF)V"
      )}
   )
   private void lunar$onRenderDeferred(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (var6.isEnabled()
         && (Boolean)var6.OOIOCROHRCICRHOROIRCICROOOCCRI().get()
         && com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHOHIOROIIIHRORHRRIICOORCIRHCI()
            != -1) {
         String var7 = null;
         Style var8 = var1.clickableTextStyle;
         if (var8 != null && var8.getClickEvent$v1_21_5() instanceof OpenUrl var9) {
            var7 = var9.uri.toString();
         }

         if (var6.ROOHIRHROIIHRRCCHCRRORRHCIHHCH().OIOICICCCHHHOOOROHIIOCHOOIOOCO(var7)) {
            this.lunar$registerChatImagePreview((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1);
            return;
         }
      }

      var6.ROOHIRHROIIHRRCCHCRRORRHCIHHCH().RHHRCOOIOCRICOHRCRIIOCIOCICICC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 34
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At("TAIL")}
   )
   private void lunar$drawChatImagePreviewOnRender(GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (var6.isEnabled() && (Boolean)var6.OOIOCROHRCICRHOROIRCICROOOCCRI().get() && var6.ROOHIRHROIIHRRCCHCRRORRHCIHHCH().IICOCHCOCOOCOOIRCCIHROCOCOHORH()) {
         this.lunar$registerChatImagePreview((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Unique
   private void lunar$registerChatImagePreview(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1) {
      this.lunar$drawChatImagePreview(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Unique
   private void lunar$drawChatImagePreview(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (var2.ROOHIRHROIIHRRCCHCRRORRHCIHHCH().IICOCHCOCOOCOOIRCCIHROCOCOHORH()) {
         CORIOICICHCORORHHHORRIROHHHIOI var3 = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.HOCRIRRHHHROHHRIORRCCIIOOHIRIO();
         if (var3 != null) {
            PoseStack var4 = (PoseStack)var1.bridge$getPoseStack();
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
               .bridge$getRenderBuffers()
               .bridge$bufferSource();
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5)
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
            var6.HOOICCCHRHCCCIOCHIHOIOCOIHIRII();
            var2.ROOHIRHROIIHRRCCHCRRORRHCIHHCH()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var6.OHROIIIOCIRHIHCIOOICCHHCROCIII(),
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var3.IRIOOCIIOOCHCORCROCHHHRRHCIOCO(), var3.OIIRRHCIOIOOIICHRRRRHIRRCHRRCC()
                  )
               );
            var6.OROIHROHIRIOOOCCICOOOICHRCOCHI(1.0F, 1.0F, 1.0F, 1.0F);
            var6.HIOHCOOHCRRIRHIHIIRHCIHRCCOHHO();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               var6.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().IRRCHCIRIRCOOOOHCROCCOOCROIIIH();
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 34
   )
   @WrapMethod(
      method = {"init$v1_16_1", "resize$v1_16_1"}
   )
   private void lunar$inventoryScale$v1_16_5(Minecraft var1, int var2, int var3, Operation<Void> var4) {
      int var5 = this.bridge$getInventoryScale();
      Thread var6 = Thread.currentThread();
      if (var5 > 0 && this.lunar$scalingInventoryThread != var6) {
         int var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 ? var1.window.guiScale$v1_21_6 : (int)var1.window.guiScale$v1_16_1;
         var5 = (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
            (double)var5
         );
         float var8 = (float)var5 / (float)var7;
         this.lunar$scalingInventoryThread = var6;

         try {
            var4.call(new Object[]{var1, Math.round((float)var2 / var8), Math.round((float)var3 / var8)});
         } finally {
            this.lunar$scalingInventoryThread = null;
         }
      } else {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapMethod(
      method = {"init$v1_21_11", "resize$v1_21_11"}
   )
   private void lunar$inventoryScale$v1_21_11(int var1, int var2, Operation<Void> var3) {
      Minecraft var4 = Minecraft.getInstance();
      Thread var5 = Thread.currentThread();
      int var6 = this.bridge$getInventoryScale();
      if (var6 > 0 && this.lunar$scalingInventoryThread != var5) {
         int var7 = var4.window.guiScale$v1_21_6;
         var6 = (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
            (double)var6
         );
         float var8 = (float)var6 / (float)var7;
         this.lunar$scalingInventoryThread = var5;

         try {
            var3.call(new Object[]{Math.round((float)var1 / var8), Math.round((float)var2 / var8)});
         } finally {
            this.lunar$scalingInventoryThread = null;
         }
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"extractRenderStateWithTooltipAndSubtitles$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;extractBackground$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"
      )}
   )
   private void lunar$tintContainerBg$v26_1(Screen var1, GuiGraphicsExtractor var2, int var3, int var4, float var5, Operation<Void> var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var1 instanceof AbstractContainerScreen && var7.IOCICRORROROHIHORRCOIOOICCRIHO()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIHRCRHRRIOHOCICRICOCCRIROCCI(
            var7.RIIRRIOIHRHRRCRHCRIORRRRROIIRH()
         );

         try {
            var6.call(new Object[]{var1, var2, var3, var4, var5});
         } finally {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHIIRIIHHRIRRCROICCOIOOOIIRIIC();
         }
      } else {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"extractBackground$v26_1"}
   )
   private void lunar$onRenderBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4, Operation<Void> var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OIHHOROOHICCRIHHICHOIOOICCOCRC();
      var5.call(new Object[]{var1, var2, var3, var4});
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIROIHCIRIOHCRRRCCOHRRCIRORHR();
   }
}
