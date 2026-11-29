package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.title.Title;
import com.moonsworth.lunar.lib.adventure.title.Title.Times;
import com.moonsworth.lunar.lib.adventure.util.Ticks;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.gui.contextualbar.LocatorBar;
import net.minecraft.client.gui.contextualbar.LocatorBarRenderer;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Gui.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI {
   @Final
   @Shadow
   public ChatComponent chat$v1_16_1;
   @Final
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public int titleTime$v1_16_1;
   @Shadow
   public int titleStayTime$v1_16_1;
   @Shadow
   public int titleFadeInTime$v1_16_1;
   @Shadow
   public int titleFadeOutTime$v1_16_1;
   @Shadow
   @Nullable
   public Component overlayMessageString$v1_16_1;
   @Shadow
   public int overlayMessageTime$v1_16_1;
   @Shadow
   public boolean animateOverlayMessageColor$v1_16_1;
   @Shadow
   @Nullable
   public Component title$v1_16_1;
   @Shadow
   @Nullable
   public Component subtitle$v1_16_1;
   @Final
   @Shadow
   public PlayerTabOverlay tabList$v1_16_1;
   @Shadow
   public Hud hud$v26_2;
   @Shadow
   public Screen screen$v26_2;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @Unique
   @Nullable
   private LocatorBarRenderer lunar$locatorBarRenderer$v1_21_6;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   @Nullable
   private LocatorBar lunar$locatorBar$v26_2;
   @Unique
   private float bridge$scale;
   @Unique
   private float bridge$interpolationScale;
   @Unique
   private float bridge$interpolationRate;

   @Shadow
   public abstract boolean canRenderCrosshairForSpectator$v1_16_1(HitResult var1);

   @Shadow
   public abstract int getGuiTicks$v1_16_1();

   @Shadow
   public abstract void resetTitleTimes$v1_16_1();

   @Shadow
   public abstract void render$v1_16_1(PoseStack var1, float var2);

   @Shadow
   public abstract void render$v1_20_0(GuiGraphics var1, float var2);

   @Shadow
   protected abstract void renderSlot$v1_19_4(PoseStack var1, int var2, int var3, float var4, Player var5, ItemStack var6, int var7);

   @Shadow
   protected abstract void renderSlot$v1_20_0(GuiGraphics var1, int var2, int var3, float var4, Player var5, ItemStack var6, int var7);

   @Shadow
   protected abstract void renderSlot$v1_21_0(GuiGraphics var1, int var2, int var3, DeltaTracker var4, Player var5, ItemStack var6, int var7);

   @Shadow
   protected abstract void extractSlot$v26_1(GuiGraphicsExtractor var1, int var2, int var3, DeltaTracker var4, Player var5, ItemStack var6, int var7);

   public void bridge$renderHotbarSlot(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2,
      int var3,
      int var4,
      int var5
   ) {
      Player var6 = (Player)var2;
      ItemStack var7 = ((Inventory)var2.bridge$getInventory()).getItem(var3);
      if (!var7.isEmpty()) {
         int var8 = var3 == 40 ? 10 : var3 + 1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            ((CRROROCORRCIRRHIIORHICIRIHICIH)this.hud$v26_2)
               .bridge$extractSlot(
                  (GuiGraphicsExtractor)var1.OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(),
                  var4,
                  var5,
                  this.minecraft.getDeltaTracker$v1_21_2(),
                  var6,
                  var7,
                  var8
               );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            this.extractSlot$v26_1(
               (GuiGraphicsExtractor)var1.OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(),
               var4,
               var5,
               this.minecraft.getDeltaTracker$v1_21_2(),
               var6,
               var7,
               var8
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.renderSlot$v1_21_0(
               (GuiGraphics)var1.OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(), var4, var5, this.minecraft.getDeltaTracker$v1_21_2(), var6, var7, var8
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            this.renderSlot$v1_21_0(this.lunar$guiGraphics$v1_20_0(var1), var4, var5, this.minecraft.getDeltaTracker$v1_21_2(), var6, var7, var8);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
            this.renderSlot$v1_21_0(this.lunar$guiGraphics$v1_20_0(var1), var4, var5, this.minecraft.getTimer$v1_21_0(), var6, var7, var8);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            this.renderSlot$v1_20_0(this.lunar$guiGraphics$v1_20_0(var1), var4, var5, var1.IOHHHIRRHCOHIHRIICIHICHCHHCRIH(), var6, var7, var8);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
            this.renderSlot$v1_19_4(
               (PoseStack)var1.IRORIORIHOIRRIOCCOOCCHHOIOHHHC()
                  .RCHHRCHROICOHCCCHIIHOIHRCIHORO()
                  .OCIIRCIIRRIOCCHRHIICIIOROHCOCO()
                  .HOCOHICHOHIORIOCHOCOHOIRIOIORR(),
               var4,
               var5,
               var1.IOHHHIRRHCOHIHRIICIHICHCHHCRIH(),
               var6,
               var7,
               var8
            );
         } else {
            float var9 = (float)var7.getPopTime() - var1.IOHHHIRRHCOHIHRIICIHICHCHHCRIH();
            var1.push();
            if (var9 > 0.0F) {
               float var10 = 1.0F + var9 / 5.0F;
               var1.CRROROCORRCIRRHIIORHICIRIHICIH((float)(var4 + 8), (float)(var5 + 12), 0.0F);
               var1.scale(1.0F / var10, (var10 + 1.0F) / 2.0F, 1.0F);
               var1.CRROROCORRCIRRHIIORHICIRIHICIH((float)(-(var4 + 8)), (float)(-(var5 + 12)), 0.0F);
            }

            var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var7,
               var4,
               var5,
               true,
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
            );
            var1.pop();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$renderLocatorBar(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      float var2,
      float var3
   ) {
      int var4 = (this.minecraft.getWindow().getGuiScaledWidth() - 182) / 2;
      int var5 = this.minecraft.getWindow().getGuiScaledHeight() - 29;
      DeltaTracker var6 = this.minecraft.getDeltaTracker$v1_21_2();
      Object var7 = var1.OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow();
      var1.push();

      try {
         var1.CRROROCORRCIRRHIIORHICIRIHICIH(var2 - (float)var4, var3 - (float)var5, 0.0F);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            if (this.lunar$locatorBar$v26_2 == null) {
               this.lunar$locatorBar$v26_2 = LocatorBar.newInstance(this.minecraft);
            }

            GuiGraphicsExtractor var8 = (GuiGraphicsExtractor)var7;
            this.lunar$locatorBar$v26_2.extractBackground(var8, var6);
            this.lunar$locatorBar$v26_2.extractRenderState(var8, var6);
         } else {
            if (this.lunar$locatorBarRenderer$v1_21_6 == null) {
               this.lunar$locatorBarRenderer$v1_21_6 = LocatorBarRenderer.newInstance(this.minecraft);
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               GuiGraphicsExtractor var12 = (GuiGraphicsExtractor)var7;
               this.lunar$locatorBarRenderer$v1_21_6.extractBackground$v26_1(var12, var6);
               this.lunar$locatorBarRenderer$v1_21_6.extractRenderState$v26_1(var12, var6);
            } else {
               GuiGraphics var13 = (GuiGraphics)var7;
               this.lunar$locatorBarRenderer$v1_21_6.renderBackground$v1_21_6(var13, var6);
               this.lunar$locatorBarRenderer$v1_21_6.render$v1_21_6(var13, var6);
            }
         }
      } finally {
         var1.pop();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 29
   )
   @Unique
   private GuiGraphics lunar$guiGraphics$v1_20_0(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      Optional var2 = var1.OIHOHRIOIHCCHHHRCHCHICOROORROI();
      return var2.isPresent()
         ? (GuiGraphics)var2.get()
         : GuiGraphics.newInstance$v1_20_0(
            this.minecraft,
            (PoseStack)var1.IRORIORIHOIRRIOCCOOCCHHOIOHHHC().RCHHRCHROICOHCCCHIIHOIHRCIHORO().OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR(),
            this.minecraft.renderBuffers$v1_16_1().bufferSource$v1_16_1()
         );
   }

   @Inject(
      method = {"tick()V"},
      at = {@At("HEAD")}
   )
   private void bridge$impl$interpolateTitle(CallbackInfo var1) {
      this.bridge$interpolateTitle();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"tick()V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Gui;title$v1_16_1:Lnet/minecraft/network/chat/Component;",
         opcode = 181,
         shift = Shift.AFTER
      )}
   )
   private void bridge$impl$resetScale(CallbackInfo var1) {
      this.bridge$scale = 1.0F;
      this.bridge$interpolationRate = 0.0F;
      this.bridge$interpolationScale = 0.0F;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"tick()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;tick(Z)V",
         shift = Shift.AFTER
      )}
   )
   private void bridge$impl$resetScale$v26_2(CallbackInfo var1) {
      if (this.hud$v26_2.title == null) {
         this.bridge$scale = 1.0F;
         this.bridge$interpolationRate = 0.0F;
         this.bridge$interpolationScale = 0.0F;
      }
   }

   public ORIRROORIIOOHHOHRIHCCRRHIORIOI bridge$getChatGUI() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? (ORIRROORIIOOHHOHRIHCCRRHIORIOI)this.hud$v26_2.chat
         : (ORIRROORIIOOHHOHRIHCCRRHIORIOI)this.chat$v1_16_1;
   }

   public boolean bridge$showCrosshair() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? this.minecraft.gameMode.getPlayerMode() != GameType.SPECTATOR
            || ((CRROROCORRCIRRHIIORHICIRIHICIH)this.hud$v26_2).bridge$canRenderCrosshairForSpectator(this.minecraft.hitResult)
         : this.minecraft.gameMode.getPlayerMode() != GameType.SPECTATOR || this.canRenderCrosshairForSpectator$v1_16_1(this.minecraft.hitResult);
   }

   public void bridge$renderGameOverlay(float var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 24) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            GuiGraphics var2 = new GuiGraphics(this.minecraft, this.minecraft.renderBuffers$v1_16_1.bufferSource$v1_16_1());
            this.render$v1_20_0(var2, var1);
         } else {
            this.render$v1_16_1(new PoseStack(), var1);
         }
      }
   }

   public void bridge$displayTitle(
      @Nullable com.moonsworth.lunar.lib.adventure.text.Component var1,
      @Nullable com.moonsworth.lunar.lib.adventure.text.Component var2,
      Times var3,
      float var4,
      float var5,
      float var6
   ) {
      if (var1 != null || var2 != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            if (var1 != null) {
               this.hud$v26_2.title = (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                  var1
               );
            }

            if (var2 != null) {
               this.hud$v26_2.subtitle = (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                  var2
               );
            }

            this.hud$v26_2.titleFadeInTime = (int)(var3.fadeIn().toMillis() / 50L);
            this.hud$v26_2.titleStayTime = (int)(var3.stay().toMillis() / 50L);
            this.hud$v26_2.titleFadeOutTime = (int)(var3.fadeOut().toMillis() / 50L);
            this.hud$v26_2.titleTime = this.hud$v26_2.titleFadeInTime + this.hud$v26_2.titleStayTime + this.hud$v26_2.titleFadeOutTime;
         } else {
            if (var1 != null) {
               this.title$v1_16_1 = (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                  var1
               );
            }

            if (var2 != null) {
               this.subtitle$v1_16_1 = (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                  var2
               );
            }

            this.titleFadeInTime$v1_16_1 = (int)(var3.fadeIn().toMillis() / 50L);
            this.titleStayTime$v1_16_1 = (int)(var3.stay().toMillis() / 50L);
            this.titleFadeOutTime$v1_16_1 = (int)(var3.fadeOut().toMillis() / 50L);
            this.titleTime$v1_16_1 = this.titleFadeInTime$v1_16_1 + this.titleStayTime$v1_16_1 + this.titleFadeOutTime$v1_16_1;
         }

         this.bridge$scale = var4;
         this.bridge$interpolationScale = var5;
         this.bridge$interpolationRate = var6;
      }
   }

   public void bridge$clearTitle() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         this.hud$v26_2.resetTitleTimes();
         this.hud$v26_2.title = null;
         this.hud$v26_2.subtitle = null;
         this.hud$v26_2.titleTime = 0;
      } else {
         this.resetTitleTimes$v1_16_1();
         this.title$v1_16_1 = null;
         this.subtitle$v1_16_1 = null;
         this.titleTime$v1_16_1 = 0;
      }

      this.bridge$scale = 1.0F;
      this.bridge$interpolationRate = 0.0F;
      this.bridge$interpolationScale = 0.0F;
   }

   public Title bridge$getTitle() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         if (this.hud$v26_2.title == null && this.hud$v26_2.subtitle == null) {
            return null;
         } else {
            Component var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
               .HOHCICRCRCCOIHRHIRCRROIORCCHII("");
            Component var5 = Objects.requireNonNullElse(this.hud$v26_2.title, var4);
            Component var6 = Objects.requireNonNullElse(this.hud$v26_2.subtitle, var4);
            return Title.title(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5
               ),
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6
               ),
               Times.times(
                  Ticks.duration((long)this.hud$v26_2.titleFadeInTime),
                  Ticks.duration((long)this.hud$v26_2.titleStayTime),
                  Ticks.duration((long)this.hud$v26_2.titleFadeOutTime)
               )
            );
         }
      } else if (this.title$v1_16_1 == null && this.subtitle$v1_16_1 == null) {
         return null;
      } else {
         Component var1 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
            .HOHCICRCRCCOIHRHIRCRROIORCCHII("");
         Component var2 = Objects.requireNonNullElse(this.title$v1_16_1, var1);
         Component var3 = Objects.requireNonNullElse(this.subtitle$v1_16_1, var1);
         return Title.title(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2
            ),
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3
            ),
            Times.times(
               Ticks.duration((long)this.titleFadeInTime$v1_16_1),
               Ticks.duration((long)this.titleStayTime$v1_16_1),
               Ticks.duration((long)this.titleFadeOutTime$v1_16_1)
            )
         );
      }
   }

   public int bridge$titlesTimer() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.hud$v26_2.titleTime : this.titleTime$v1_16_1;
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getOverlayMessage() {
      Component var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         var1 = this.hud$v26_2.overlayMessageString;
      } else {
         var1 = this.overlayMessageString$v1_16_1;
      }

      return var1 == null
         ? null
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1
         );
   }

   public int bridge$getOverlayMessageTime() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.hud$v26_2.overlayMessageTime : this.overlayMessageTime$v1_16_1;
   }

   public boolean bridge$isAnimateOverlayMessageColor() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.hud$v26_2.animateOverlayMessageColor : this.animateOverlayMessageColor$v1_16_1;
   }

   public void bridge$interpolateTitle() {
      if (this.bridge$interpolationScale != 0.0F && this.bridge$interpolationRate != 0.0F) {
         if (!(this.bridge$scale > 1.0F) && !(this.bridge$scale < 0.0F)) {
            if (this.bridge$interpolationScale > this.bridge$scale) {
               this.bridge$scale = Math.min(this.bridge$interpolationScale, this.bridge$scale + this.bridge$interpolationRate);
            } else {
               this.bridge$scale = Math.max(this.bridge$interpolationScale, this.bridge$scale - this.bridge$interpolationRate);
            }
         }
      }
   }

   public float bridge$getTitleScale() {
      return this.bridge$scale;
   }

   public int bridge$getTicks() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.hud$v26_2.getGuiTicks() : this.getGuiTicks$v1_16_1();
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getPlayerInfoList() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$getPlayer();
      if (var2 == null) {
         return List.of();
      } else {
         ClientPacketListener var3 = (ClientPacketListener)var2.bridge$getSendQueue();
         if (var3 == null) {
            return List.of();
         } else {
            List var1;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 15) {
               var1 = PlayerTabOverlay.PLAYER_ORDERING$v1_16_1.sortedCopy(var3.getOnlinePlayers());
            } else {
               var1 = var3.getListedOnlinePlayers$v1_19_3().stream().sorted(PlayerTabOverlay.PLAYER_COMPARATOR$v1_19_3).limit(80L).toList();
            }

            return var1;
         }
      }
   }

   public boolean bridge$isTabVisible() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.hud$v26_2.tabList.visible : this.tabList$v1_16_1.visible;
   }

   public CRHHIICHIHHRROHRRHCORCOHRCHCIO bridge$getTabList() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? (CRHHIICHIHHRROHRRHCORCOHRCHCIO)this.hud$v26_2.tabList
         : (CRHHIICHIHHRROHRRHCORCOHRCHCIO)this.tabList$v1_16_1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"setScreen$v26_2(Lnet/minecraft/client/gui/screens/Screen;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$setScreen(Screen var1, CallbackInfo var2) {
      if (var1 instanceof RCIRIOHCCOHCHIHOHIORCIIRCCIIOH) {
         com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR();
         boolean var4 = var3 == null || !var3.OIORRHORRCHIRHOIHCIIOHOORIIHIO();
         if (var4) {
            if (var3 != null
               && !com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHHRHCOIOCHCOOOROOCHOIICCHOOIH()
               )
             {
               var3.HORCHRCOROIIICCIOHHIOCOHHOHROC();
            }

            var2.cancel();
            return;
         }
      }

      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var5 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var1
               )
         );
      if (var5 != null && var5.isCancelled()) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"setScreen$v26_2(Lnet/minecraft/client/gui/screens/Screen;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$postDisplayGuiScreen(Screen var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var1
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"setScreen$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;removed()V"
      )}
   )
   private void lunar$event$onGuiClosed(Screen var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)this.screen$v26_2, (CRORHCOICCROICICCIOHROHOCIROOR)var1
               )
         );
   }
}
