package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.lunarclient.apollo.module.packetenrichment.PacketEnrichmentModule;
import com.lunarclient.apollo.module.serverrule.ServerRuleModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestions;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.ActiveTextCollector.ClickableStyleFinder;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.ClickEvent_v1_16_1;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.ClickEvent_v1_16_1.Action;
import net.minecraft.network.chat.ClickEvent_v1_21_5.OpenUrl;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ChatScreen.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI extends Screen {
   @Unique
   private static final int lunar$EMOJI_SUGGESTION_MIN_PREFIX = 2;
   @Shadow
   public EditBox input;
   @Shadow
   public CommandSuggestions commandSuggestions;

   public ORHIICHHOORORCHROCCICIIICCRHHI(Component var1) {
      super(var1);
   }

   @Inject(
      method = {"onEdited"},
      at = {@At("TAIL")}
   )
   private void lunar$chatEmoji$onEdited(String var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (var3.HOIIHOICRRRRIHRIRCROICOCROHOHI() && !var1.startsWith("/") && this.commandSuggestions != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = var3.CCOROHRRICIICCCHHIOOIIROHORROI();
         String var5 = var4.COHCHIIOORIOIHOORRHORCCICIHCHO(var1);
         if (!var5.equals(var1)) {
            int var6 = Math.min(this.input.getCursorPosition(), var1.length());
            int var7 = var4.COHCHIIOORIOIHOORRHORCCICIHCHO(var1.substring(0, var6)).length();
            this.input.setValue(var5);
            this.input.setCursorPosition(var7);
            this.input.setHighlightPos(var7);
            this.commandSuggestions.suggestions = null;
         } else {
            this.lunar$showEmojiSuggestions(var4, var1);
         }
      }
   }

   @Unique
   private void lunar$showEmojiSuggestions(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      String var2
   ) {
      int var3 = Math.min(this.input.getCursorPosition(), var2.length());
      int var4 = -1;

      for (int var5 = var3 - 1; var5 >= 0; var5--) {
         char var6 = var2.charAt(var5);
         if (var6 == ':') {
            var4 = var5;
            break;
         }

         if (!lunar$isShortcodeChar(var6)) {
            return;
         }
      }

      if (var4 != -1 && (var4 <= 0 || !Character.isLetterOrDigit(var2.charAt(var4 - 1)))) {
         if (var3 - var4 - 1 >= 2) {
            Map var8 = var1.OOOICROORRRIICCRROORCOORHICIOH(var2.substring(var4 + 1, var3));
            if (!var8.isEmpty()) {
               StringRange var9 = StringRange.between(var4, var3);
               Suggestions var7 = new Suggestions(
                  var9,
                  var8.entrySet()
                     .stream()
                     .map(
                        var1x -> new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                              var9, (String)var1x.getKey(), (String)var1x.getValue()
                           )
                     )
                     .toList()
               );
               this.commandSuggestions.pendingSuggestions = CompletableFuture.completedFuture(var7);
               this.commandSuggestions.showSuggestions(false);
            }
         }
      }
   }

   @Unique
   private static boolean lunar$isShortcodeChar(char var0) {
      return var0 >= 'a' && var0 <= 'z' || var0 >= 'A' && var0 <= 'Z' || var0 >= '0' && var0 <= '9' || var0 == '_' || var0 == '+' || var0 == '-';
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapMethod(
      method = {"formatChat$v1_21_9"}
   )
   private FormattedCharSequence lunar$styleInputEmoji$v1_21_9(String var1, int var2, Operation<FormattedCharSequence> var3) {
      FormattedCharSequence var4 = (FormattedCharSequence)var3.call(new Object[]{var1, var2});
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR()
         .HOIIHOICRRRRIHRIRCROICOCROHOHI()) {
         return var4;
      } else if (var4 != null) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var4
         );
      } else {
         return !var1.startsWith("/")
               && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOIICORIHOCCOIOORHOCRRROCHOR(
                     var1
                  )
                  != -1
            ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RORIHCCIRCROCCIHIHIHRICCROCCOC(
               var1
            )
            : var4;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 13
   )
   @WrapMethod(
      method = {"handleChatInput$v1_19_pre"}
   )
   private void lunar$wrapSendChat$v1_19_pre(String var1, boolean var2, Operation<Void> var3) {
      this.lunar$wrapSendChat(var1, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @WrapMethod(
      method = {"handleChatInput$v1_19_pre"}
   )
   private void lunar$wrapSendChat$v1_20_5(String var1, boolean var2, Operation<Void> var3) {
      this.lunar$wrapSendChat(var1, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 21
   )
   @WrapMethod(
      method = {"handleChatInput$v1_19_2"}
   )
   private boolean lunar$wrapSendChat$v1_19_2(String var1, boolean var2, Operation<Boolean> var3) {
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
         return (Boolean)var3.call(new Object[]{var6, var2});
      } else {
         return true;
      }
   }

   @Unique
   private void lunar$wrapSendChat(String var1, boolean var2, Operation<Void> var3) {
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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ChatScreen;fill(Lcom/mojang/blaze3d/vertex/PoseStack;IIIII)V"
      )}
   )
   private void lunar$chatMod$render$fill(PoseStack var1, int var2, int var3, int var4, int var5, int var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      GuiComponent.fill(
         var1,
         var2,
         var3,
         var4,
         var5,
         com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI(var6, var7.CCHCHHOIOOIIOIOCHHOCORIOOHCICH())
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Redirect(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V"
      )}
   )
   private void lunar$chatMod$render$fill(GuiGraphics var1, int var2, int var3, int var4, int var5, int var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      var1.fill(
         var2,
         var3,
         var4,
         var5,
         com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI(var6, var7.CCHCHHOIOOIIOIOCHHOCORIOOHCICH())
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Redirect(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V"
      )}
   )
   private void lunar$chatMod$render$fill(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      var1.fill(
         var2,
         var3,
         var4,
         var5,
         com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI(var6, var7.CCHCHHOIOOIIOIOCHHOCORIOOHCICH())
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @WrapWithCondition(
      method = {"keyPressed"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;setScreen$v1_16_1(Lnet/minecraft/client/gui/screens/Screen;)V"
      )}
   )
   private boolean lunar$dontOverrideCustomScreen(Minecraft var1, Screen var2) {
      return var2 != null || !(var1.screen$v1_16_1 instanceof HCCOHCHROCCHIOOHCORCHCOORICRIO);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapWithCondition(
      method = {"keyPressed$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;setScreen$v26_2(Lnet/minecraft/client/gui/screens/Screen;)V"
      )}
   )
   private boolean lunar$dontOverrideCustomScreen(Gui var1, Screen var2) {
      return var2 != null || !(var1.screen$v26_2 instanceof HCCOHCHROCCHIOOHCORCHCOORICRIO);
   }

   @ModifyArg(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/EditBox;setMaxLength(I)V"
      )}
   )
   private int apollo$setMaxStringLength(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(ServerRuleModule.OVERRIDE_MAX_CHAT_LENGTH))
         .map(var0 -> ((Number)var0.getOptions().get(ServerRuleModule.MAX_CHAT_LENGTH)).intValue())
         .orElse(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @ModifyExpressionValue(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;getClickedComponentStyleAt$v1_16_1(DD)Lnet/minecraft/network/chat/Style;"
      )}
   )
   @Dynamic
   private Style lunar$onComponentHover$v1_16_1(Style var1) {
      return this.lunar$onComponentHover(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 16
   )
   @ModifyExpressionValue(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ChatScreen;getComponentStyleAt$v1_19_pre(DD)Lnet/minecraft/network/chat/Style;"
      )}
   )
   @Dynamic
   private Style lunar$onComponentHover$v1_19_pre(Style var1) {
      return this.lunar$onComponentHover(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 34
   )
   @ModifyExpressionValue(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ChatScreen;getComponentStyleAt$v1_19_pre(DD)Lnet/minecraft/network/chat/Style;"
      )}
   )
   private Style lunar$onComponentHover$v1_20_0(Style var1) {
      return this.lunar$onComponentHover(var1);
   }

   @Unique
   private Style lunar$onComponentHover(Style var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (var2.isEnabled() && (Boolean)var2.OOIOCROHRCICRHOROIRCICROOOCCRI().get() && var1 != null) {
         String var3 = null;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            if (var1.getClickEvent$v1_21_5() instanceof OpenUrl var5) {
               var3 = var5.uri.toString();
            }
         } else {
            ClickEvent_v1_16_1 var6 = var1.getClickEvent$v1_16_1();
            if (var6 != null && var6.getAction() == Action.OPEN_URL) {
               var3 = var6.getValue();
            }
         }

         if (var2.ROOHIRHROIIHRRCCHCRRORRHCIHHCH().OIOICICCCHHHOOOROHIIOCHOOIOOCO(var3)) {
            return null;
         }
      }

      var2.ROOHIRHROIIHRRCCHCRRORRHCIHHCH().RHHRCOOIOCRICOHRCRIIOCIOCICICC();
      return var1;
   }

   @Inject(
      method = {"init()V"},
      at = {@At("TAIL")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void apollo$handleChatOpen(CallbackInfo var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(PacketEnrichmentModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(PacketEnrichmentModule.PLAYER_CHAT_OPEN_PACKET))
         .ifPresent(var0 -> ((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var0).IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(true));
   }

   @Inject(
      method = {"removed"},
      at = {@At("TAIL")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void apollo$handleChatClose(CallbackInfo var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(PacketEnrichmentModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(PacketEnrichmentModule.PLAYER_CHAT_CLOSE_PACKET))
         .ifPresent(var0 -> ((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var0).IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(false));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"mouseClicked$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/ActiveTextCollector$ClickableStyleFinder;result()Lnet/minecraft/network/chat/Style;"
      )}
   )
   private Style lunar$chatComponentClickedEvent(ClickableStyleFinder var1, Operation<Style> var2) {
      Style var3 = (Style)var2.call(new Object[]{var1});
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  null, null
               )
         );
      return var4 != null && var4.isCancelled() ? null : var3;
   }
}
