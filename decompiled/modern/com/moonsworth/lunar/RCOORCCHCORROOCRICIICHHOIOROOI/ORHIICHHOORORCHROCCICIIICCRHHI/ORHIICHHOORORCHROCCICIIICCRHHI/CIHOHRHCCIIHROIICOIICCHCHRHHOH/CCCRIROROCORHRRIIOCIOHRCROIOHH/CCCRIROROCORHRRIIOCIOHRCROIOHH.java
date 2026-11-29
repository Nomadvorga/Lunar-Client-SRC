package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.Function;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.OnlineServerEntry;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({OnlineServerEntry.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Unique
   private static final int lunar$ROW_ACTIONS_WIDTH = 32;
   @Final
   @Shadow
   public JoinMultiplayerScreen screen;

   @Shadow
   public abstract ServerData getServerData();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1", "method_25343"},
      at = {@At("HEAD")}
   )
   private void lunar$renderStar$v1_16(
      PoseStack var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10, CallbackInfo var11
   ) {
      this.lunar$renderStar(
         null,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1,
         var4,
         var3
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 32
   )
   @Inject(
      method = {"render$v1_20_0", "method_25343"},
      at = {@At("HEAD")}
   )
   private void lunar$renderStart$v1_20(
      GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10, CallbackInfo var11
   ) {
      this.lunar$renderStar((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), var4, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"renderContent$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void lunar$renderStart$v1_21_9(GuiGraphics var1, int var2, int var3, boolean var4, float var5, CallbackInfo var6) {
      OnlineServerEntry var7 = (OnlineServerEntry)this;
      this.lunar$renderStar(
         (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(),
         var7.getContentX$v1_21_9(),
         var7.getContentY$v1_21_9()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractContent$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$renderStart$v26_1(GuiGraphicsExtractor var1, int var2, int var3, boolean var4, float var5, CallbackInfo var6) {
      OnlineServerEntry var7 = (OnlineServerEntry)this;
      this.lunar$renderStar(
         (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1,
         ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(),
         var7.getContentX$v1_21_9(),
         var7.getContentY$v1_21_9()
      );
   }

   @Unique
   private void lunar$renderStar(
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var2,
      int var3,
      int var4
   ) {
      Object var5;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         var5 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            var1
         );
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
            .bridge$getRenderBuffers()
            .bridge$bufferSource();
         var5 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var2)
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6)
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
            .OHROIIIOCIRHIHCIOOICCHHCROCIII();
      }

      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .COIOCCRIHIICCICHHHCIOCIHRCRIOH()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.getServerData(),
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5,
            var3,
            var4
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapWithCondition(
      method = {"render$v1_16_1", "method_25343"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiComponent;blit(Lcom/mojang/blaze3d/vertex/PoseStack;IIFFIIII)V"
      )}
   )
   private boolean lunar$shouldRenderBlit$v1_16_1(
      PoseStack var1, int var2, int var3, float var4, float var5, int var6, int var7, int var8, int var9, @Local(argsOnly = true,ordinal = 0) int var10
   ) {
      return this.lunar$shouldRenderBlit(var4, var10);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 18
   )
   @WrapWithCondition(
      method = {"render$v1_20_0", "method_25343"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blit$v1_20_0(Lnet/minecraft/resources/Identifier;IIFFIIII)V"
      )}
   )
   private boolean lunar$shouldRenderBlit$v1_20_0(
      GuiGraphics var1,
      Identifier var2,
      int var3,
      int var4,
      float var5,
      float var6,
      int var7,
      int var8,
      int var9,
      int var10,
      @Local(argsOnly = true,ordinal = 0) int var11
   ) {
      return this.lunar$shouldRenderBlit(var5, var11);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 25
   )
   @WrapWithCondition(
      method = {"render$v1_20_0", "method_25343"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite$v1_20_2(Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private boolean lunar$shouldRenderBlit$v1_20_2(
      GuiGraphics var1, Identifier var2, int var3, int var4, int var5, int var6, @Local(argsOnly = true,ordinal = 0) int var7
   ) {
      float var8 = 0.0F;
      if (var2 == ServerSelectionList.MOVE_UP_HIGHLIGHTED_SPRITE$v1_20_2 || var2 == ServerSelectionList.MOVE_UP_SPRITE$v1_20_2) {
         var8 = 96.0F;
      } else if (var2 == ServerSelectionList.MOVE_DOWN_HIGHLIGHTED_SPRITE$v1_20_2 || var2 == ServerSelectionList.MOVE_DOWN_SPRITE$v1_20_2) {
         var8 = 64.0F;
      }

      return this.lunar$shouldRenderBlit(var8, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 29
   )
   @WrapWithCondition(
      method = {"render$v1_20_0", "method_25343"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite$v1_21_2(Ljava/util/function/Function;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private boolean lunar$shouldRenderBlit$v1_21_2(
      GuiGraphics var1,
      Function<Identifier, RenderType> var2,
      Identifier var3,
      int var4,
      int var5,
      int var6,
      int var7,
      @Local(argsOnly = true,ordinal = 0) int var8
   ) {
      float var9 = 0.0F;
      if (var3 == ServerSelectionList.MOVE_UP_HIGHLIGHTED_SPRITE$v1_20_2 || var3 == ServerSelectionList.MOVE_UP_SPRITE$v1_20_2) {
         var9 = 96.0F;
      } else if (var3 == ServerSelectionList.MOVE_DOWN_HIGHLIGHTED_SPRITE$v1_20_2 || var3 == ServerSelectionList.MOVE_DOWN_SPRITE$v1_20_2) {
         var9 = 64.0F;
      }

      return this.lunar$shouldRenderBlit(var9, var8);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapWithCondition(
      method = {"render$v1_20_0", "renderContent$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite$v1_21_6(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private boolean lunar$shouldRenderBlit$v1_21_6(
      GuiGraphics var1, RenderPipeline var2, Identifier var3, int var4, int var5, int var6, int var7, @Local(argsOnly = true,ordinal = 0) int var8
   ) {
      float var9 = 0.0F;
      if (var3 == ServerSelectionList.MOVE_UP_HIGHLIGHTED_SPRITE$v1_20_2 || var3 == ServerSelectionList.MOVE_UP_SPRITE$v1_20_2) {
         var9 = 96.0F;
      } else if (var3 == ServerSelectionList.MOVE_DOWN_HIGHLIGHTED_SPRITE$v1_20_2 || var3 == ServerSelectionList.MOVE_DOWN_SPRITE$v1_20_2) {
         var9 = 64.0F;
      }

      return this.lunar$shouldRenderBlit(var9, var8);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @WrapWithCondition(
      method = {"extractContent$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private boolean lunar$shouldRenderBlit$v26_1(
      GuiGraphicsExtractor var1, RenderPipeline var2, Identifier var3, int var4, int var5, int var6, int var7, @Local(argsOnly = true,ordinal = 0) int var8
   ) {
      float var9 = 0.0F;
      if (var3 == ServerSelectionList.MOVE_UP_HIGHLIGHTED_SPRITE$v1_20_2 || var3 == ServerSelectionList.MOVE_UP_SPRITE$v1_20_2) {
         var9 = 96.0F;
      } else if (var3 == ServerSelectionList.MOVE_DOWN_HIGHLIGHTED_SPRITE$v1_20_2 || var3 == ServerSelectionList.MOVE_DOWN_SPRITE$v1_20_2) {
         var9 = 64.0F;
      }

      return this.lunar$shouldRenderBlit(var9, var8);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapWithCondition(
      method = {"extractContent$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite$v26_3(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private boolean lunar$shouldRenderBlit$v26_3(
      GuiGraphicsExtractor var1,
      com.mojang.renderpearl.api.pipeline.RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      int var6,
      int var7,
      @Local(argsOnly = true,ordinal = 0) int var8
   ) {
      float var9 = 0.0F;
      if (var3 == ServerSelectionList.MOVE_UP_HIGHLIGHTED_SPRITE$v1_20_2 || var3 == ServerSelectionList.MOVE_UP_SPRITE$v1_20_2) {
         var9 = 96.0F;
      } else if (var3 == ServerSelectionList.MOVE_DOWN_HIGHLIGHTED_SPRITE$v1_20_2 || var3 == ServerSelectionList.MOVE_DOWN_SPRITE$v1_20_2) {
         var9 = 64.0F;
      }

      return this.lunar$shouldRenderBlit(var9, var8);
   }

   @Unique
   private boolean lunar$shouldRenderBlit(float var1, int var2) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HOCROHCHRORCRHRCCOIHHHRICRHCHR();
      return var1 == 96.0F && var2 <= var3.OCROIOHRIIOORHCOOCHHORCICCRIRC().size()
         ? false
         : var1 != 64.0F || var2 >= var3.OCROIOHRIIOORHCOOCHHORCICCRIRC().size();
   }

   @Inject(
      method = {"swap"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onSwap(int var1, int var2, CallbackInfo var3) {
      int var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HOCROHCHRORCRHRCCOIHHHRICRHCHR().OCROIOHRIIOORHCOOCHHORCICCRIRC().size();
      if (var1 < var4 || var2 < var4) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"mouseClicked$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$armServerDrag$v1_16_5(double var1, double var3, int var5, CallbackInfoReturnable<Boolean> var6) {
      this.lunar$armServerDrag(var1, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"mouseClicked$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void lunar$armServerDrag$v1_21_9(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      int var4 = var1.button();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHICOHORCOHOOOHRIIHIOIHHHCOHRO(
            var4
         );
      }

      this.lunar$armServerDrag(var1.x(), var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @ModifyReturnValue(
      method = {"mouseClicked$v1_16_1"},
      at = {@At("RETURN")}
   )
   private boolean lunar$consumeRowClick$v1_16_5(boolean var1) {
      return var1 || lunar$dragToReorderServers();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @ModifyReturnValue(
      method = {"mouseClicked$v1_21_9"},
      at = {@At("RETURN")}
   )
   private boolean lunar$consumeRowClick$v1_21_9(boolean var1) {
      return var1 || lunar$dragToReorderServers();
   }

   @Unique
   private void lunar$armServerDrag(double var1, int var3) {
      ServerSelectionList var4 = this.screen.serverSelectionList;
      boolean var5 = var3 == 0
         && lunar$dragToReorderServers()
         && var1 - (double)var4.getRowLeft() > 32.0
         && !((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.getServerData())
            .bridge$isPinned();
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var4)
         .lunar$setDraggingServer(var5 ? this.getServerData() : null);
   }

   @Unique
   private static boolean lunar$dragToReorderServers() {
      return (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
         .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
         .IROIHCRICROIROROCIIHIHHHIORIHI()
         .get();
   }
}
