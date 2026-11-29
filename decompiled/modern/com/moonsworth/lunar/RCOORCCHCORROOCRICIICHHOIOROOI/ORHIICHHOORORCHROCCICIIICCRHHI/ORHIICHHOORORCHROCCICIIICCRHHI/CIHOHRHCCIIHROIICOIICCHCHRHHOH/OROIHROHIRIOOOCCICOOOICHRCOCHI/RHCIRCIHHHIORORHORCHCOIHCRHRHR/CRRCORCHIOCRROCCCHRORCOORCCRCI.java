package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.IOIRHRCORCORHCHIIIOOCHIRICCCRC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.client.GuiMessage_v1_16_1;
import net.minecraft.client.GuiMessage_v1_16_5;
import net.minecraft.client.GuiMessage_v1_19_2;
import net.minecraft.client.Minecraft;
import net.minecraft.client.StringSplitter;
import net.minecraft.client.GuiMessageTag.Icon;
import net.minecraft.client.GuiMessage_v1_19_2.Line;
import net.minecraft.client.gui.ActiveTextCollector;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.ComponentRenderUtils;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import net.minecraft.client.gui.components.ChatComponent.DisplayMode;
import net.minecraft.client.gui.components.ChatComponent.LineConsumer;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Surrogate;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({ChatComponent.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @Shadow
   public int chatScrollbarPos;
   @Shadow
   public boolean newMessageSinceScroll;
   @Final
   @Shadow
   public Minecraft minecraft;
   @Final
   @Shadow
   public List<GuiMessage_v1_19_2> allMessages$v1_19_2;
   @Final
   @Shadow
   public List<GuiMessage> allMessages$v26_1;
   @Final
   @Shadow
   public List<GuiMessage_v1_16_5<Component>> allMessages$v1_16_5;
   @Final
   @Shadow
   public List<GuiMessage_v1_16_1> allMessages$v1_16_1;
   @Final
   @Shadow
   public List<Line> trimmedMessages$v1_19_2;
   @Final
   @Shadow
   public List<net.minecraft.client.multiplayer.chat.GuiMessage.Line> trimmedMessages$v26_1;
   @Final
   @Shadow
   public List<GuiMessage_v1_16_5<FormattedCharSequence>> trimmedMessages$v1_16_5;
   @Final
   @Shadow
   public List<GuiMessage_v1_16_1> trimmedMessages$v1_16_1;
   @Unique
   private static float lunar$percentTranslated = 0.0F;
   @Unique
   private static long lunar$lastUpdate = -1L;
   @Unique
   private static int lunar$newLines;
   @Unique
   private static float lunar$easedPercent;
   @Unique
   private int lunar$lineColor;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Unique
   private int lunar$lineNumber;
   @Unique
   private boolean lunar$clicked = false;
   @Unique
   private int impl$idCounter = 1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Unique
   @Nullable
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH lunar$refreshingMessage$v1_16_5;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Unique
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"fabric"}
   )
   private Line lunar$currentLine$v1_21_11;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"fabric"}
   )
   private net.minecraft.client.multiplayer.chat.GuiMessage.Line lunar$currentLine$v26_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Unique
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"fabric"}
   )
   private boolean lunar$capturingClickableText$v1_21_11;

   @Shadow
   public abstract int getWidth();

   @Shadow
   public abstract double getScale();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Inject(
      method = {"handleChatQueueClicked$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$handleChatQueueClicked(double var1, double var3, CallbackInfoReturnable<Boolean> var5) {
      this.lunar$clicked = true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 34
   )
   @Redirect(
      method = {"getClickedComponentStyleAt$v1_16_1(DD)Lnet/minecraft/network/chat/Style;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/StringSplitter;componentStyleAtWidth$v1_16_5(Lnet/minecraft/util/FormattedCharSequence;I)Lnet/minecraft/network/chat/Style;"
      )}
   )
   private Style lunar$getChatComponentStyle(StringSplitter var1, FormattedCharSequence var2, int var3) {
      if (this.lunar$clicked) {
         this.lunar$clicked = false;
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     null,
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                        var2
                     )
                  )
            );
         if (var4 != null && var4.isCancelled()) {
            return null;
         }
      }

      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (var5.IIICCIOIHRCIOCHRHIHOICOROOICRR()
         && var5.OIIICHICRIIOCIOOHHRCCRICIRCOCC()
               .CHIHCIRIIICHHOORIOHRCCCHIHIIOC(
                  com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHOHIOROIIIHRORHRRIICOORCIRHCI()
               )
            != null) {
         var3 -= 12;
      }

      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7
         ? var1.componentStyleAtWidth$v1_16_5(var2, var3)
         : var1.componentStyleAtWidth$v1_16_1(FormattedText.of(var2.toString()), var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Inject(
      method = {"getClickedComponentStyleAt$v1_16_1(DD)Lnet/minecraft/network/chat/Style;"},
      at = {@At("HEAD")}
   )
   private void lunar$resetLastHovered(double var1, double var3, CallbackInfoReturnable<Style> var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CIICORCRRHCIRHHCCRRHHHCOCIOOHC(
         -1
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapOperation(
      method = {"getClickedComponentStyleAt$v1_16_1(DD)Lnet/minecraft/network/chat/Style;"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;get(I)Ljava/lang/Object;"
      )}
   )
   private Object lunar$getLastChatLineHovered(List var1, int var2, Operation<Object> var3) {
      Object var4 = var3.call(new Object[]{var1, var2});
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CIICORCRRHCIRHHCCRRHHHCOCIOOHC(
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var4)
            .bridge$getLunarID()
      );
      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapMethod(
      method = {"captureClickableText$v1_21_11"}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"fabric"}
   )
   private void lunar$skipHoverTracking$v1_21_11(ActiveTextCollector var1, int var2, int var3, boolean var4, Operation<Void> var5) {
      this.lunar$capturingClickableText$v1_21_11 = true;

      try {
         var5.call(new Object[]{var1, var2, var3, var4});
      } finally {
         this.lunar$capturingClickableText$v1_21_11 = false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"captureClickableText$v26_1"}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"fabric"}
   )
   private void lunar$skipHoverTracking$v26_1(ActiveTextCollector var1, int var2, int var3, DisplayMode var4, Operation<Void> var5) {
      this.lunar$capturingClickableText$v1_21_11 = true;

      try {
         var5.call(new Object[]{var1, var2, var3, var4});
      } finally {
         this.lunar$capturingClickableText$v1_21_11 = false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @ModifyVariable(
      method = {"render$v1_21_11(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IIZ)V", "extractRenderState$v26_1(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"fabric"}
   )
   private ChatGraphicsAccess lunar$wrapAccess$v1_21_11(final ChatGraphicsAccess var1) {
      if (this.lunar$capturingClickableText$v1_21_11) {
         return var1;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CIICORCRRHCIRHHCCRRHHHCOCIOOHC(
            -1
         );
         return new ChatGraphicsAccess() {
            public void updatePose(Consumer<Matrix3x2f> var1x) {
               var1.updatePose(var1x);
            }

            public void fill(int var1x, int var2, int var3, int var4, int var5) {
               var1.fill(var1x, var2, var3, var4, var5);
            }

            public boolean handleMessage(int var1x, float var2, FormattedCharSequence var3) {
               boolean var4 = var1.handleMessage(var1x, var2, var3);
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
                  if (var4 && CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v1_21_11 != null) {
                     com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CIICORCRRHCIRHHCCRRHHHCOCIOOHC(
                        ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v1_21_11)
                           .bridge$getLunarID()
                     );
                  }
               } else if (var4 && CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v26_1 != null) {
                  com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CIICORCRRHCIRHHCCRRHHHCOCIOOHC(
                     ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v26_1)
                        .bridge$getLunarID()
                  );
               }

               return var4;
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
            public void handleTag$v1_21_11(int var1x, int var2, int var3, int var4, float var5, GuiMessageTag var6) {
               var1.handleTag$v1_21_11(var1x, var2, var3, var4, var5, var6);
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
            public void handleTagIcon$v1_21_11(int var1x, int var2, boolean var3, GuiMessageTag var4, Icon var5) {
               var1.handleTagIcon$v1_21_11(var1x, var2, var3, var4, var5);
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 36
            )
            public void handleTag$v26_1(int var1x, int var2, int var3, int var4, float var5, net.minecraft.client.multiplayer.chat.GuiMessageTag var6) {
               var1.handleTag$v26_1(var1x, var2, var3, var4, var5, var6);
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 36
            )
            public void handleTagIcon$v26_1(
               int var1x,
               int var2,
               boolean var3,
               net.minecraft.client.multiplayer.chat.GuiMessageTag var4,
               net.minecraft.client.multiplayer.chat.GuiMessageTag.Icon var5
            ) {
               var1.handleTagIcon$v26_1(var1x, var2, var3, var4, var5);
            }
         };
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @ModifyArg(
      method = {"render$v1_21_11(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IIZ)V", "extractRenderState$v26_1(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;forEachLine$v1_21_11(Lnet/minecraft/client/gui/components/ChatComponent$AlphaCalculator;Lnet/minecraft/client/gui/components/ChatComponent$LineConsumer;)I"
      )},
      index = 1
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"fabric"}
   )
   private LineConsumer lunar$wrapLineConsumer$v1_21_11(final LineConsumer var1) {
      return new LineConsumer() {
         @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            min = 30,
            max = 34
         )
         public void accept$v1_21_6(int var1x, int var2, int var3, Line var4, int var5, float var6) {
            CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v1_21_11 = var4;

            try {
               var1.accept$v1_21_6(var1x, var2, var3, var4, var5, var6);
            } finally {
               CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v1_21_11 = null;
            }
         }

         @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
         public void accept$v1_21_11(Line var1x, int var2, float var3) {
            CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v1_21_11 = var1x;

            try {
               var1.accept$v1_21_11(var1x, var2, var3);
            } finally {
               CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v1_21_11 = null;
            }
         }

         @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            min = 36
         )
         public void accept$v26_1(net.minecraft.client.multiplayer.chat.GuiMessage.Line var1x, int var2, float var3) {
            CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v26_1 = var1x;

            try {
               var1.accept$v26_1(var1x, var2, var3);
            } finally {
               CRRCORCHIOCRROCCCHRORCOORCCRCI.this.lunar$currentLine$v26_1 = null;
            }
         }
      };
   }

   @ModifyConstant(
      method = {"addMessage$v1_16_1(Lnet/minecraft/network/chat/Component;I)V", "addMessage$v1_16_5", "addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;ILnet/minecraft/client/GuiMessageTag;Z)V", "addMessageToQueue$v1_20_5", "addMessageToDisplayQueue$v1_20_5", "addMessageToDisplayQueue$v26_1"},
      constant = {@Constant(
         intValue = 100
      )},
      require = 0,
      expect = 0
   )
   private int lunar$setChatLine$maxLines(int var1) {
      return this.getMaxChatLines(var1);
   }

   @Unique
   private int getMaxChatLines(int var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      return var2.isEnabled() && var2.RHIRRIOCHHRIIIRORHOIRHHCRCCOHO().get() ? 1000 : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapOperation(
      method = {"render$v1_16_1", "render$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;fill(Lcom/mojang/blaze3d/vertex/PoseStack;IIIII)V"
      )}
   )
   private void lunar$onRect$v1_16_1(PoseStack var1, int var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      var6 = lunar$getLunarChatColor(var6);
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 34
   )
   @WrapOperation(
      method = {"render$v1_20_0", "render$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V"
      )}
   )
   private void lunar$onRect$v1_20_0(GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      var6 = lunar$getLunarChatColor(var6);
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"render$v1_21_11(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IIZ)V", "extractRenderState$v26_1(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;fill(IIIII)V"
      )}
   )
   private void lunar$onRect$v1_21_11(ChatGraphicsAccess var1, int var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      var6 = lunar$getLunarChatColor(var6);
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   @WrapOperation(
      method = {"lambda$render$0$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V"
      )}
   )
   private void lunar$onRect$v1_21_6(GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      var6 = lunar$getLunarChatColor(var6);
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"lambda$render$1$v1_21_11", "lambda$extractRenderState$1$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;fill(IIIII)V"
      )}
   )
   private static void lunar$onRect$v1_21_11$forEachLine(ChatGraphicsAccess var0, int var1, int var2, int var3, int var4, int var5, Operation<Void> var6) {
      var5 = lunar$getLunarChatColor(var5);
      var6.call(new Object[]{var0, var1, var2, var3, var4, var5});
   }

   @Unique
   private static int lunar$getLunarChatColor(int var0) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (var1.isEnabled()) {
         int var2 = (int)((float)(var0 >> 24 & 0xFF) * (Float)var1.IRHIHICHOIOROOORIOIOORHRIRHOHH().get());
         var0 &= 16777215;
         var0 = var2 << 24 | var0;
      }

      return var0;
   }

   @Unique
   private static void lunar$updateChatTranslation(long var0) {
      if (lunar$percentTranslated < 1.0F) {
         lunar$percentTranslated = lunar$percentTranslated
            + OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                  .IOHIOCIRORCOORIRHHOORIIICCIHCR()
                  .CHIRICCOCIORCRIOORIROOOCIHCOHC()
               * (float)var0;
      }

      lunar$percentTranslated = IOIRHRCORCORHCHIIIOOCHIRICCCRC.HIRHRIOROIICIHRHHHOOHOIOICCCOI(lunar$percentTranslated, 0.0F, 1.0F);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @ModifyArg(
      method = {"render$v1_16_1", "render$v1_19_3", "render$v1_20_0", "render$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;get(I)Ljava/lang/Object;"
      )}
   )
   private int lunar$saveLineNumber(int var1) {
      this.lunar$lineNumber = var1 - this.chatScrollbarPos;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @ModifyArg(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;drawShadow$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/network/chat/FormattedText;FFI)I"
      )},
      index = 4
   )
   private int lunar$saveAlpha$1_16_1(int var1) {
      this.lunar$lineColor = var1 >> 24;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 16
   )
   @ModifyArg(
      method = {"render$v1_16_1", "render$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;drawShadow$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/util/FormattedCharSequence;FFI)I"
      )},
      index = 4
   )
   private int lunar$saveAlpha$1_16_5(int var1) {
      this.lunar$lineColor = var1 >> 24;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 29
   )
   @ModifyArg(
      method = {"render$v1_20_0", "render$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString$v1_20_0(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;III)I"
      )},
      index = 4
   )
   private int lunar$saveAlpha$1_20(int var1) {
      this.lunar$lineColor = var1 >> 24;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 21
   )
   @Inject(
      method = {"addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;ILnet/minecraft/client/GuiMessageTag;Z)V"},
      at = {@At("HEAD")}
   )
   @Group(
      name = "lunar.chat.setNewLines",
      min = 1,
      max = 1
   )
   private void lunar$setNewLines$v1_19_2(Component var1, MessageSignature var2, int var3, GuiMessageTag var4, boolean var5, CallbackInfo var6) {
      this.lunar$setNewLines(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 34
   )
   @Inject(
      method = {"addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V"},
      at = {@At("HEAD")}
   )
   @Group(
      name = "lunar.chat.setNewLines",
      min = 1,
      max = 1
   )
   private void lunar$setNewLines$v1_20_5(Component var1, MessageSignature var2, GuiMessageTag var3, CallbackInfo var4) {
      this.lunar$setNewLines(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 13
   )
   @Inject(
      method = {"addMessage$v1_16_5"},
      at = {@At("HEAD")}
   )
   @Group(
      name = "lunar.chat.setNewLines",
      min = 1,
      max = 1
   )
   private void lunar$setNewLines$impl(Component var1, int var2, boolean var3, CallbackInfo var4) {
      this.lunar$setNewLines(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 13
   )
   @Surrogate
   private void lunar$setNewLines$impl(Component var1, int var2, CallbackInfo var3) {
      this.lunar$setNewLines(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 13
   )
   @Surrogate
   private void lunar$setNewLines$impl(Component var1, int var2, int var3, boolean var4, CallbackInfo var5) {
      this.lunar$setNewLines(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Inject(
      method = {"addMessage$v1_16_1(Lnet/minecraft/network/chat/FormattedText;IIZ)V"},
      at = {@At("HEAD")}
   )
   @Group(
      name = "lunar.chat.setNewLines",
      min = 1,
      max = 1
   )
   private void lunar$setNewLines$v1_16_1(FormattedText var1, int var2, int var3, boolean var4, CallbackInfo var5) {
      this.lunar$setNewLines(var1);
   }

   @Unique
   private void lunar$setNewLines(FormattedText var1) {
      int var2 = Mth.floor((double)this.getWidth() / this.getScale());
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         List var3 = ComponentRenderUtils.wrapComponents$v1_16_5(var1, var2, this.minecraft.font);
         lunar$newLines = var3.size() - 1;
      } else {
         List var4 = ComponentRenderUtils.wrapComponents$v1_16_1(var1, var2, this.minecraft.font);
         lunar$newLines = var4.size() - 1;
      }
   }

   @Inject(
      method = {"render$v1_16_1", "render$v1_19_3", "render$v1_20_0", "render$v1_20_5", "render$v1_21_11(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IIZ)V", "extractRenderState$v26_1(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$drawChat(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().OIOHROIHORORCHHRIHHRIRHIHCHCCO())) {
         var1.cancel();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR()
         .OIHOHHRIRIIHICOIIRHCRCIIHOOOHH()) {
         var1.cancel();
      } else if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()
         && com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOICICHRCRCCRORRRHIRCRCCIICCCH()) {
         var1.cancel();
      } else if (lunar$lastUpdate == -1L) {
         lunar$lastUpdate = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getSystemTime();
         var1.cancel();
      } else {
         long var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getSystemTime();
         long var4 = var2 - lunar$lastUpdate;
         lunar$lastUpdate = var2;
         lunar$updateChatTranslation(var4);
         float var6 = lunar$percentTranslated;
         lunar$easedPercent = (float)(1.0 - (double)(--var6) * Math.pow((double)var6, 3.0));
         lunar$easedPercent = IOIRHRCORCORHCHIIIOOCHIRICCCRC.HIRHRIOROIICIHRHHHOOHOIOICCCOI(lunar$easedPercent, 0.0F, 1.0F);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(DDD)V",
         ordinal = 0
      )}
   )
   private void lunar$smoothChat$v1_19_2(PoseStack var1, double var2, double var4, double var6) {
      var1.translate(var2, var4, var6);
      var1.translate(0.0, (double)this.lunar$smoothChat$getVerticalOffset(), 0.0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 29
   )
   @Redirect(
      method = {"render$v1_19_3", "render$v1_20_0", "render$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate$v1_19_3(FFF)V",
         ordinal = 0
      )}
   )
   private void lunar$smoothChat$v1_19_3(PoseStack var1, float var2, float var3, float var4) {
      var1.translate((double)var2, (double)var3, (double)var4);
      var1.translate(0.0, (double)this.lunar$smoothChat$getVerticalOffset(), 0.0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   @Redirect(
      method = {"render$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix3x2fStack;translate(FF)Lorg/joml/Matrix3x2f;",
         ordinal = 0
      )}
   )
   private Matrix3x2f lunar$smoothChat$v1_21_6(Matrix3x2fStack var1, float var2, float var3) {
      var1.translate(var2, var3);
      var1.translate(0.0F, this.lunar$smoothChat$getVerticalOffset());
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Redirect(
      method = {"render$v1_21_11(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IIZ)V", "extractRenderState$v26_1(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;updatePose(Ljava/util/function/Consumer;)V"
      )}
   )
   private void lunar$smoothChat$v1_21_11(ChatGraphicsAccess var1, Consumer<Matrix3x2f> var2) {
      var1.updatePose(var2);
      var1.updatePose(var1x -> var1x.translate(0.0F, lunar$smoothChat$getVerticalOffset(this.newMessageSinceScroll, this.getScale())));
   }

   @Unique
   private float lunar$smoothChat$getVerticalOffset() {
      return lunar$smoothChat$getVerticalOffset(this.newMessageSinceScroll, this.getScale());
   }

   @Unique
   private static float lunar$smoothChat$getVerticalOffset(boolean var0, double var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IOHIOCIRORCOORIRHHOORIIICCIHCR()
               .OIOOOHIOCRRRRHRRCCIORCICHIOOHH()
            && !var0
         ? (float)((double)(9.0F - 9.0F * lunar$percentTranslated) * var1)
         : 0.0F;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 16
   )
   @Redirect(
      method = {"render$v1_16_1", "render$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;drawShadow$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/util/FormattedCharSequence;FFI)I",
         ordinal = 0
      )}
   )
   private int lunar$onDrawChatLineShadow$1_16_5(Font var1, PoseStack var2, FormattedCharSequence var3, float var4, float var5, int var6) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IOHIOCIRORCOORIRHHOORIIICCIHCR()
            .OIOOOHIOCRRRRHRRCCIORCICHIOOHH()
         && this.lunar$lineNumber <= lunar$newLines
         && !this.newMessageSinceScroll) {
         var6 = 16777215 | (int)((float)this.lunar$lineColor * lunar$easedPercent) << 24;
      }

      var4 = this.lunar$chatHeadShift(
         this.lunar$lineNumber,
         null,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2,
         var4,
         var5,
         var6
      );
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().IOHIOCIRORCOORIRHHOORIIICCIHCR().isEnabled()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IOHIOCIRORCOORIRHHOORIIICCIHCR()
               .IOHIHIIOORRRHHOROCICHCHRHCRIIO()
               .get()
         ? var1.drawShadow$v1_16_5(var2, var3, var4, var5, var6)
         : var1.draw$v1_16_5(var2, var3, var4, var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 29
   )
   @Redirect(
      method = {"render$v1_20_0", "render$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString$v1_20_0(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;III)I",
         ordinal = 0
      )}
   )
   private int lunar$onDrawChatLineShadow$1_20_0(GuiGraphics var1, Font var2, FormattedCharSequence var3, int var4, int var5, int var6) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IOHIOCIRORCOORIRHHOORIIICCIHCR()
            .OIOOOHIOCRRRRHRRCCIORCICHIOOHH()
         && this.lunar$lineNumber <= lunar$newLines
         && !this.newMessageSinceScroll) {
         var6 = 16777215 | (int)((float)this.lunar$lineColor * lunar$easedPercent) << 24;
      }

      var4 = (int)this.lunar$chatHeadShift(
         this.lunar$lineNumber,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         null,
         (float)var4,
         (float)var5,
         var6
      );
      return var1.drawString$v1_20_0(
         var2,
         var3,
         var4,
         var5,
         var6,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().IOHIOCIRORCOORIRHHOORIIICCIHCR().isEnabled()
            && (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IOHIOCIRORCOORIRHHOORIIICCIHCR()
               .IOHIHIIOORRRHHOROCICHCHRHCRIIO()
               .get()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   @Redirect(
      method = {"lambda$render$1$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString$v1_21_6(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;III)V"
      )}
   )
   private void lunar$onDrawChatLineShadow$1_21_6(
      GuiGraphics var1,
      Font var2,
      FormattedCharSequence var3,
      int var4,
      int var5,
      int var6,
      int var7,
      GuiGraphics var8,
      float var9,
      int var10,
      int var11,
      int var12,
      Line var13,
      int var14,
      float var15
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IOHIOCIRORCOORIRHHOORIIICCIHCR()
            .OIOOOHIOCRRRRHRRCCIORCICHIOOHH()
         && var14 <= lunar$newLines
         && !this.newMessageSinceScroll) {
         var6 = 16777215 | (int)((float)(var6 >> 24 & 0xFF) * lunar$easedPercent) << 24;
      }

      var4 = (int)this.lunar$chatHeadShift(
         var14,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         null,
         (float)var4,
         (float)var5,
         var6
      );
      var1.drawString$v1_21_6(
         var2,
         var3,
         var4,
         var5,
         var6,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().IOHIOCIRORCOORIRHHOORIIICCIHCR().isEnabled()
            && (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IOHIOCIRORCOORIRHHOORIIICCIHCR()
               .IOHIHIIOORRRHHOROCICHCHRHCRIIO()
               .get()
      );
   }

   @Unique
   private List<?> lunar$trimmedMessages() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return this.trimmedMessages$v26_1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14) {
         return this.trimmedMessages$v1_19_2;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7 ? this.trimmedMessages$v1_16_5 : this.trimmedMessages$v1_16_1;
      }
   }

   @Unique
   @Nullable
   private RROHRHCCHOHRRRCIOHHIICIRHRICCC lunar$chatHeadSkin(int var1) {
      List var2 = this.lunar$trimmedMessages();
      if (var1 >= 0 && var1 < var2.size()) {
         int var3 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var2.get(
               var1
            ))
            .bridge$getLunarID();
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IOHIOCIRORCOORIRHHOORIIICCIHCR()
            .OIIICHICRIIOCIOOHHRCCRICIRCOCC()
            .CHIHCIRIIICHHOORIOHRCCCHIHIIOC(var3);
      } else {
         return null;
      }
   }

   @Unique
   private boolean lunar$chatHeadTopLine(int var1) {
      List var2 = this.lunar$trimmedMessages();
      return var1 + 1 >= var2.size()
         ? true
         : ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var2.get(
                  var1 + 1
               ))
               .bridge$getLunarID()
            != ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var2.get(
                  var1
               ))
               .bridge$getLunarID();
   }

   @Unique
   private float lunar$chatHeadShift(
      int var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var3,
      float var4,
      float var5,
      int var6
   ) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR()
         .IIICCIOIHRCIOCHRHIHOICOROOICRR()) {
         return var4;
      } else {
         int var7 = var1 + this.chatScrollbarPos;
         RROHRHCCHOHRRRCIOHHIICIRHRICCC var8 = this.lunar$chatHeadSkin(var7);
         if (var8 == null) {
            return var4;
         } else {
            if (this.lunar$chatHeadTopLine(var7)) {
               if (var3 == null) {
                  var3 = var2.bridge$getPoseStack();
               }

               this.lunar$drawChatHead(var2, var3, var8, var4, var5, var6 >>> 24);
            }

            return var4 + 12.0F;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Unique
   private int lunar$currentAddId$v1_16_5(boolean var1) {
      if (var1 && this.lunar$refreshingMessage$v1_16_5 != null) {
         return this.lunar$refreshingMessage$v1_16_5.bridge$getLunarID();
      } else {
         int var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGuiIngame().bridge$getChatGUI().bridge$getLunarId();
         return var2 != -1 ? var2 : this.impl$idCounter;
      }
   }

   @Unique
   private void lunar$drawChatHead(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var2,
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var3,
      float var4,
      float var5,
      int var6
   ) {
      var5--;
      int var7 = 16777215 | var6 << 24;
      boolean var8 = (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR()
         .IOHIHIIOORRRHHOROCICHCHRHCRIIO()
         .get();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && var1 != null) {
         if (var8) {
            int var12 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.ROOHOOOOHHHCHCIIHCCROCRHHHIORC(
               com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HHOCCRHIIHHCOCRHHCCICROIHRORCC(var7, var6)
            );
            var1.bridge$blit$v1_21_6(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
               var3,
               Math.round(var4) + 1,
               Math.round(var5) + 1,
               8.0F,
               8.0F,
               8,
               8,
               64,
               64,
               var12
            );
            var1.bridge$blit$v1_21_6(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
               var3,
               Math.round(var4) + 1,
               Math.round(var5) + 1,
               40.0F,
               8.0F,
               8,
               8,
               64,
               64,
               var12
            );
         }

         var1.bridge$blit$v1_21_6(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
            var3,
            Math.round(var4),
            Math.round(var5),
            8.0F,
            8.0F,
            8,
            8,
            64,
            64,
            var7
         );
         var1.bridge$blit$v1_21_6(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
            var3,
            Math.round(var4),
            Math.round(var5),
            40.0F,
            8.0F,
            8,
            8,
            64,
            64,
            var7
         );
      } else {
         Object var9;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var9 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               var1
            );
         } else {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var10 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
               .bridge$getRenderBuffers()
               .bridge$bufferSource();
            var9 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(var2)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10)
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
               .OHROIIIOCIRHIHCIOOICCHHCROCIII();
         }

         if (var8) {
            int var13 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.ROOHOOOOHHHCHCIIHCCROCRHHHIORC(
               com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HHOCCRHIIHHCOCRHHCCICROIHRORCC(var7, var6)
            );
            com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var9,
               var3,
               var4 + 1.0F,
               var5 + 1.0F,
               var13
            );
         }

         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var9,
            var3,
            var4,
            var5,
            var7
         );
         var9.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var0 -> {
               if (var0.RCHHRCHROICOHCCCHIIHOIHRCIHORO().IOOCOOIRRCHOHCOHRRHCIRCIIHOIHO()
                  && var0.RCHHRCHROICOHCCCHIIHOIHRCIHORO().OCIIRCIIRRIOCCHRHIICIIOROHCOCO().CCRIIOCIROOCIOOORCOHIOORHRHHCC().orElseThrow() instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1x
                  )
                {
                  var1x.bridge$endBatch();
               }
            }
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 21
   )
   @ModifyArg(
      method = {"addMessage$v1_16_5", "addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;ILnet/minecraft/client/GuiMessageTag;Z)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ComponentRenderUtils;wrapComponents$v1_16_5(Lnet/minecraft/network/chat/FormattedText;ILnet/minecraft/client/gui/Font;)Ljava/util/List;"
      )},
      index = 1
   )
   private int lunar$chatHeadsWrapWidth(int var1, @Local(argsOnly = true) boolean var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      return var3.IIICCIOIHRCIOCHRHIHOICOROOICRR()
            && var3.OIIICHICRIIOCIOOHHRCCRICIRCOCC().CHIHCIRIIICHHOORIOHRCCCHIHIIOC(this.lunar$currentAddId$v1_16_5(var2)) != null
         ? var1 - 12
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 32
   )
   @ModifyArg(
      method = {"addMessageToDisplayQueue$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ComponentRenderUtils;wrapComponents$v1_16_5(Lnet/minecraft/network/chat/FormattedText;ILnet/minecraft/client/gui/Font;)Ljava/util/List;"
      )},
      index = 1
   )
   private int lunar$chatHeadsWrapWidth$v1_20_5(int var1, @Local(argsOnly = true) GuiMessage_v1_19_2 var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (!var3.IIICCIOIHRCIOCHRHIHOICOROOICRR()) {
         return var1;
      } else {
         int var4 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var2)
            .bridge$getLunarID();
         return var3.OIIICHICRIIOCIOOHHRCCRICIRCOCC().CHIHCIRIIICHHOORIOHRCCCHIHIIOC(var4) != null ? var1 - 12 : var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @ModifyArg(
      method = {"addMessageToDisplayQueue$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ComponentRenderUtils;wrapComponents$v1_16_5(Lnet/minecraft/network/chat/FormattedText;ILnet/minecraft/client/gui/Font;)Ljava/util/List;"
      )},
      index = 0
   )
   private FormattedText lunar$chatHeadsPrepend(FormattedText var1) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1
      );
   }

   @Unique
   private Component lunar$handleChatMessage(
      Component var1,
      int var2,
      boolean var3,
      LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var4
   ) {
      if (var3) {
         return var1;
      } else {
         try {
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
                  () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1
                        ),
                        var2
                     )
               );
            if (var5 != null) {
               var4.set(var5);
               if (var5.isCancelled()) {
                  return null;
               } else {
                  return !var5.isChanged()
                     ? var1
                     : (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                        var5.ICCIRCRIOHCORHOIROCRRRICOORROI()
                     );
               }
            } else {
               return var1;
            }
         } catch (Exception var6) {
            return var1;
         }
      }
   }

   @Unique
   private void lunar$removeLastMessage() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (this.allMessages$v26_1.isEmpty()) {
            return;
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14) {
         if (this.allMessages$v1_19_2.isEmpty()) {
            return;
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         if (this.allMessages$v1_16_5.isEmpty()) {
            return;
         }
      } else if (this.allMessages$v1_16_1.isEmpty()) {
         return;
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         int var1 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.allMessages$v26_1
               .get(0))
            .bridge$getLunarID();
         this.allMessages$v26_1.remove(0);

         while (
            !this.trimmedMessages$v26_1.isEmpty()
               && ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.trimmedMessages$v26_1
                        .get(0))
                     .bridge$getLunarID()
                  == var1
         ) {
            this.trimmedMessages$v26_1.remove(0);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14) {
         int var2 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.allMessages$v1_19_2
               .get(0))
            .bridge$getLunarID();
         this.allMessages$v1_19_2.remove(0);

         while (
            !this.trimmedMessages$v1_19_2.isEmpty()
               && ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.trimmedMessages$v1_19_2
                        .get(0))
                     .bridge$getLunarID()
                  == var2
         ) {
            this.trimmedMessages$v1_19_2.remove(0);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         int var3 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.allMessages$v1_16_5
               .get(0))
            .bridge$getLunarID();
         this.allMessages$v1_16_5.remove(0);

         while (
            !this.trimmedMessages$v1_16_5.isEmpty()
               && ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.trimmedMessages$v1_16_5
                        .get(0))
                     .bridge$getLunarID()
                  == var3
         ) {
            this.trimmedMessages$v1_16_5.remove(0);
         }
      } else {
         int var4 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.allMessages$v1_16_1
               .get(0))
            .bridge$getLunarID();
         this.allMessages$v1_16_1.remove(0);

         while (
            !this.trimmedMessages$v1_16_1.isEmpty()
               && ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.trimmedMessages$v1_16_1
                        .get(0))
                     .bridge$getLunarID()
                  == var4
         ) {
            this.trimmedMessages$v1_16_1.remove(0);
         }
      }
   }

   @Unique
   private void lunar$handleCancellation(
      CallbackInfo var1,
      LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var2
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2.get();
      if (var3 != null) {
         if (var3.isCancelled()) {
            var1.cancel();
         } else {
            lunar$percentTranslated = 0.0F;
         }

         if (var3.IROHIICHRCCOIROHIIRRIHRCIOROHO()) {
            this.lunar$removeLastMessage();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({6})
   @ModifyVariable(
      method = {"addMessage$v1_16_1(Lnet/minecraft/network/chat/FormattedText;IIZ)V"},
      at = {@At("HEAD")}
   )
   private FormattedText lunar$modifyText_v1_16_1(
      FormattedText var1,
      FormattedText var2,
      int var3,
      int var4,
      boolean var5,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var6
   ) {
      return this.lunar$handleChatMessage((Component)var1, this.impl$idCounter, var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({6})
   @Inject(
      method = {"addMessage$v1_16_1(Lnet/minecraft/network/chat/FormattedText;IIZ)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancelAdd_v1_16_1(
      FormattedText var1,
      int var2,
      int var3,
      boolean var4,
      CallbackInfo var5,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var6
   ) {
      this.lunar$handleCancellation(var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 13
   )
   @ModifyVariable(
      method = {"addMessage$v1_16_5(Lnet/minecraft/network/chat/Component;IIZ)V"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private Component lunar$modifyText_v1_16_5(
      Component var1,
      Component var2,
      int var3,
      int var4,
      boolean var5,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var6
   ) {
      return this.lunar$handleChatMessage(var1, this.impl$idCounter, var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 13
   )
   @Inject(
      method = {"addMessage$v1_16_5(Lnet/minecraft/network/chat/Component;IIZ)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancelAdd_v1_16_5(
      Component var1,
      int var2,
      int var3,
      boolean var4,
      CallbackInfo var5,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var6
   ) {
      this.lunar$handleCancellation(var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 21
   )
   @ModifyVariable(
      method = {"addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;ILnet/minecraft/client/GuiMessageTag;Z)V"},
      at = {@At("HEAD")}
   )
   private Component lunar$modifyText$v1_19_2(
      Component var1,
      Component var2,
      @Nullable MessageSignature var3,
      int var4,
      @Nullable GuiMessageTag var5,
      boolean var6,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var7
   ) {
      return this.lunar$handleChatMessage(var1, this.impl$idCounter, var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 21
   )
   @Inject(
      method = {"addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;ILnet/minecraft/client/GuiMessageTag;Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$handleCancellation$v1_19_2(
      Component var1,
      @Nullable MessageSignature var2,
      int var3,
      @Nullable GuiMessageTag var4,
      boolean var5,
      CallbackInfo var6,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var7
   ) {
      this.lunar$handleCancellation(var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @ModifyVariable(
      method = {"addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V", "addMessage$v26_1"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private Component lunar$modifyText$v1_20_5(
      Component var1,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var2
   ) {
      return this.lunar$handleChatMessage(var1, this.impl$idCounter, false, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @Inject(
      method = {"addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$handleCancellation$v1_20_5(
      Component var1,
      MessageSignature var2,
      GuiMessageTag var3,
      CallbackInfo var4,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var5
   ) {
      this.lunar$handleCancellation(var4, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"addMessage$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$handleCancellation$v26_1(
      Component var1,
      MessageSignature var2,
      GuiMessageSource var3,
      net.minecraft.client.multiplayer.chat.GuiMessageTag var4,
      CallbackInfo var5,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var6
   ) {
      this.lunar$handleCancellation(var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"clearMessages"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$preventChatClear(boolean var1, CallbackInfo var2) {
      if (var1
         && (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IOHIOCIRORCOORIRHHOORIIICCIHCR()
            .OOCRRRHRIIHRCOORIIICIOCIOCHICI()
            .get()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"isChatFocused"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindIsChatFocused(CallbackInfoReturnable<Boolean> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(
            var0 -> ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var0.CRRRCHCHCRRHIHCIHCIRRCCIRORCHO()
                     .get())
                  .HOOIRHCIIRHICICORICCHCIRRCRIOI()
         )) {
         var1.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"isChatFocused"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$chatPeekIsChatFocused$v1_16_5(CallbackInfoReturnable<Boolean> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR()
         .OORCHHIIOIIROOICICHCIROIOOOIRC()) {
         var1.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @ModifyVariable(
      method = {"render$v1_20_5", "render$v1_21_11(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IIZ)V"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private boolean lunar$chatPeekFocused$v1_20_5(boolean var1) {
      return var1
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IOHIOCIRORCOORIRHHOORIIICCIHCR()
            .OORCHHIIOIIROOICICHCIROIOOOIRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyVariable(
      method = {"extractRenderState$v26_1(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private DisplayMode lunar$chatPeekDisplayMode$v26_1(DisplayMode var1) {
      return var1 == DisplayMode.BACKGROUND
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IOHIOCIRORCOORIRHHOORIIICCIHCR()
               .OORCHHIIOIIROOICICHCIROIOOOIRC()
         ? DisplayMode.FOREGROUND
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @ModifyExpressionValue(
      method = {"getHeight()I"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;isChatFocused()Z"
      )}
   )
   private boolean lunar$chatPeekChatHeight$v1_20_5(boolean var1) {
      return var1
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IOHIOCIRORCOORIRHHOORIIICCIHCR()
            .OORCHHIIOIIROOICICHCIROIOOOIRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @WrapMethod(
      method = {"rescaleChat", "refreshTrimmedMessage$v1_19_2"}
   )
   private void lunar$preserveRefreshContext$v1_16_5(Operation<Void> var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var2 = this.lunar$refreshingMessage$v1_16_5;

      try {
         var1.call(new Object[0]);
      } finally {
         this.lunar$refreshingMessage$v1_16_5 = var2;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @ModifyExpressionValue(
      method = {"rescaleChat", "refreshTrimmedMessage$v1_19_2"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;get(I)Ljava/lang/Object;"
      )}
   )
   private Object lunar$captureRefreshMessage$v1_16_5(Object var1) {
      this.lunar$refreshingMessage$v1_16_5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 13
   )
   @Inject(
      method = {"addMessage$v1_16_5", "addMessage$v1_16_1(Lnet/minecraft/network/chat/FormattedText;IIZ)V"},
      at = {@At("TAIL")}
   )
   private void lunar$incrementCounter$v1_16_5(CallbackInfo var1, @Local(argsOnly = true) boolean var2) {
      if (!var2) {
         this.impl$idCounter++;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14
   )
   @Inject(
      method = {"addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V", "addMessage$v26_1"},
      at = {@At("TAIL")}
   )
   private void lunar$incrementCounter$v1_19_2(CallbackInfo var1) {
      this.impl$idCounter++;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @ModifyArgs(
      method = {"addMessage$v1_16_1(Lnet/minecraft/network/chat/FormattedText;IIZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(ILjava/lang/Object;)V"
      )}
   )
   private void lunar$assignId$v1_16_1(Args var1, @Local(argsOnly = true) boolean var2) {
      if (var1.get(1) instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var4
         )
       {
         this.lunar$setMessageId$v1_16_5(var4, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 13
   )
   @ModifyArgs(
      method = {"addMessage$v1_16_5"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(ILjava/lang/Object;)V"
      )}
   )
   private void lunar$assignId$v1_16_5(Args var1, @Local(argsOnly = true) boolean var2) {
      if (var1.get(1) instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var4
         )
       {
         this.lunar$setMessageId$v1_16_5(var4, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 21
   )
   @ModifyArgs(
      method = {"addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;ILnet/minecraft/client/GuiMessageTag;Z)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(ILjava/lang/Object;)V"
      )}
   )
   private void lunar$assignId$v1_19_2(Args var1, @Local(argsOnly = true) boolean var2) {
      if (var1.get(1) instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var4
         )
       {
         this.lunar$setMessageId$v1_16_5(var4, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Unique
   private void lunar$setMessageId$v1_16_5(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var1,
      boolean var2
   ) {
      if (var2 && this.lunar$refreshingMessage$v1_16_5 != null) {
         this.lunar$copyMessageId(var1, this.lunar$refreshingMessage$v1_16_5);
      } else {
         this.lunar$setMessageId(var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 34
   )
   @ModifyArgs(
      method = {"addMessageToDisplayQueue$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(ILjava/lang/Object;)V"
      )}
   )
   private void lunar$assignIdForLine$v1_20_5(Args var1, @Local(argsOnly = true) GuiMessage_v1_19_2 var2) {
      if (var1.get(1) instanceof Line var4) {
         this.lunar$copyMessageId(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var4,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var2
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @ModifyArgs(
      method = {"addMessageToDisplayQueue$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;addFirst(Ljava/lang/Object;)V"
      )}
   )
   private void lunar$assignIdForLine$v1_21_11(Args var1, @Local(argsOnly = true) GuiMessage_v1_19_2 var2) {
      if (var1.get(0) instanceof Line var4) {
         this.lunar$copyMessageId(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var4,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var2
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyArgs(
      method = {"addMessageToDisplayQueue$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;addFirst(Ljava/lang/Object;)V"
      )}
   )
   private void lunar$assignIdForLine$v26_1(Args var1, @Local(argsOnly = true) GuiMessage var2) {
      if (var1.get(0) instanceof net.minecraft.client.multiplayer.chat.GuiMessage.Line var4) {
         this.lunar$copyMessageId(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var4,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var2
         );
      }
   }

   @Unique
   private void lunar$copyMessageId(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var2
   ) {
      var1.bridge$setLunarID(var2.bridge$getLunarID());
      var1.bridge$setAddedByApollo(var2.bridge$isAddedByApollo());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @ModifyExpressionValue(
      method = {"addMessage$v1_19_2(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V"},
      at = {@At(
         value = "NEW",
         target = "net/minecraft/client/GuiMessage_v1_19_2"
      )}
   )
   private GuiMessage_v1_19_2 lunar$assignForMessage$v1_20_5(GuiMessage_v1_19_2 var1) {
      this.lunar$setMessageId(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var1
      );
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyExpressionValue(
      method = {"addMessage$v26_1"},
      at = {@At(
         value = "NEW",
         target = "net/minecraft/client/multiplayer/chat/GuiMessage"
      )}
   )
   private GuiMessage lunar$assignForMessage$v26_1(GuiMessage var1) {
      this.lunar$setMessageId(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH)var1
      );
      return var1;
   }

   @Unique
   private void lunar$setMessageId(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var1
   ) {
      ORIRROORIIOOHHOHRIHCCRRHIORIOI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGuiIngame().bridge$getChatGUI();
      int var3 = var2.bridge$getLunarId();
      if (var3 != -1) {
         var1.bridge$setAddedByApollo(var2.bridge$messageAddedByApollo());
         var1.bridge$setLunarID(var3);
      } else {
         var1.bridge$setLunarID(this.impl$idCounter);
      }
   }
}
