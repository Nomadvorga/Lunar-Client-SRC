package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.lunarclient.apollo.module.vignette.Vignette;
import com.lunarclient.apollo.module.vignette.VignetteModule;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIHCRRRORCCHCOCRHOIHICRHROHRHO;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.client.util.CORIOICICHCORORHHHORRIROHHHIOI;
import com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.FloatBuffer;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.CameraType;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker.DefaultValue;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.client.gui.components.spectator.SpectatorGui;
import net.minecraft.client.gui.contextualbar.ContextualBarRenderer;
import net.minecraft.client.gui.contextualbar.LocatorBarRenderer;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PlayerRideableJumping;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.scores.Objective;
import org.lwjgl.BufferUtils;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(
   value = {Gui.class},
   priority = 1001
)
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private static final Identifier PUMPKIN_BLUR = (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(
      "minecraft:textures/misc/pumpkinblur.png"
   );
   @Final
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public int screenHeight$v1_16_1;
   @Shadow
   public int screenWidth$v1_16_1;
   @Final
   @Shadow
   public LayeredDraw layers$v1_20_5;
   @Unique
   private boolean lunar$foodRendered;
   @Unique
   private int lunar$originalScaledWidth = -1;
   @Unique
   private int lunar$originalScaledHeight = -1;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH lunar$poseStack;
   @Unique
   private final FloatBuffer lunar$matrixBuffer = BufferUtils.createFloatBuffer(16);
   @Unique
   private Integer lunar$inventoryGuiScale = null;
   @Unique
   private float lunar$inventoryScaleFactor = 1.0F;
   @Unique
   private CORIOICICHCORORHHHORRIROHHHIOI lunar$savedScaledResolution = null;
   @Final
   @Shadow
   public static Identifier POWDER_SNOW_OUTLINE_LOCATION$v1_17_0;
   @Shadow
   public int displayHealth$v1_16_1;
   @Shadow
   public Screen screen$v26_2;
   @Unique
   private Identifier apollo$vignetteResource = null;
   @Unique
   private float apollo$vignetteOpacity = -1.0F;

   @Shadow
   public abstract DebugScreenOverlay getDebugOverlay$v1_20_2();

   @Shadow
   protected abstract void renderTextureOverlay$v1_20_0(GuiGraphics var1, Identifier var2, float var3);

   @Shadow
   protected abstract void extractTextureOverlay$v26_1(GuiGraphicsExtractor var1, Identifier var2, float var3);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 16
   )
   @Inject(
      method = {"renderTextureOverlay$v1_17_0", "renderTextureOverlay$v1_19_4"},
      at = {@At("HEAD")}
   )
   private void lunar$modifyOverlay(CallbackInfo var1, @Local(argsOnly = true) Identifier var2, @Local(argsOnly = true) LocalFloatRef var3) {
      var3.set(this.lunar$getOverlayAlpha(var2, var3.get()));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Inject(
      method = {"renderTextureOverlay$v1_20_0"},
      at = {@At("HEAD")}
   )
   private void lunar$modifyOverlay$1_20_0(CallbackInfo var1, @Local(argsOnly = true) Identifier var2, @Local(argsOnly = true) LocalFloatRef var3) {
      var3.set(this.lunar$getOverlayAlpha(var2, var3.get()));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractTextureOverlay$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$modifyOverlay$v26_1(CallbackInfo var1, @Local(argsOnly = true) Identifier var2, @Local(argsOnly = true) LocalFloatRef var3) {
      var3.set(this.lunar$getOverlayAlpha(var2, var3.get()));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private float lunar$getOverlayAlpha(Identifier var1, float var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var3.isEnabled()) {
         if (PUMPKIN_BLUR.equals(var1)) {
            return (Float)var3.RCCCOIRORHIOOHRICORHIRIIHHICII().get();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && POWDER_SNOW_OUTLINE_LOCATION$v1_17_0.equals(var1)) {
            return (Float)var3.HHIHRIIIIRCIHIIHRCRHHRHCHHIICH().get() * var2;
         }
      }

      return var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 29
   )
   @Inject(
      method = {"renderSpyglassOverlay$v1_17_0", "renderSpyglassOverlay$v1_19_4", "renderSpyglassOverlay$v1_20_0"},
      at = {@At("HEAD")}
   )
   private void lunar$modifySpyGlassOverlay(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var2.isEnabled()) {
         float var3 = (Float)var2.ICIIRIOOHOOCHRIOOORCHHIIHCOCRH().get();
         if (var3 != 1.0F) {
            RenderSystem.setShaderColor$v1_17_0(1.0F, 1.0F, 1.0F, var3);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapOperation(
      method = {"renderSpyglassOverlay$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blit$v1_21_6(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIII)V"
      )}
   )
   private void lunar$modifySpyGlassOverlayBlit$v1_21_6(
      GuiGraphics var1,
      RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11,
      Operation<Void> var12
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var13.isEnabled()) {
         float var14 = (Float)var13.ICIIRIOOHOOCHRIOOORCHHIIHCOCRH().get();
         if (var14 != 1.0F) {
            int var15 = (int)(var14 * 255.0F) << 24 | 16777215;
            var1.blit$v1_21_6(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var15);
            return;
         }
      }

      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractSpyglassOverlay$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blit(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIII)V"
      )}
   )
   private void lunar$modifySpyGlassOverlayBlit$v26_1(
      GuiGraphicsExtractor var1,
      RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11,
      Operation<Void> var12
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var13.isEnabled()) {
         float var14 = (Float)var13.ICIIRIOOHOOCHRIOOORCHHIIHCOCRH().get();
         if (var14 != 1.0F) {
            int var15 = (int)(var14 * 255.0F) << 24 | 16777215;
            var1.blit$v26_1(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var15);
            return;
         }
      }

      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapOperation(
      method = {"renderSpyglassOverlay$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;fill$v1_21_6(Lcom/mojang/blaze3d/pipeline/RenderPipeline;IIIII)V"
      )}
   )
   private void lunar$modifySpyGlassOverlayFill$v1_21_6(
      GuiGraphics var1, RenderPipeline var2, int var3, int var4, int var5, int var6, int var7, Operation<Void> var8
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var9.isEnabled()) {
         float var10 = (Float)var9.ICIIRIOOHOOCHRIOOORCHHIIHCOCRH().get();
         var7 &= 16777215;
         var7 |= (int)(var10 * 255.0F) << 24 | var7;
      }

      var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractSpyglassOverlay$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(Lcom/mojang/blaze3d/pipeline/RenderPipeline;IIIII)V"
      )}
   )
   private void lunar$modifySpyGlassOverlayFill$v26_1(
      GuiGraphicsExtractor var1, RenderPipeline var2, int var3, int var4, int var5, int var6, int var7, Operation<Void> var8
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var9.isEnabled()) {
         float var10 = (Float)var9.ICIIRIOOHOOCHRIOOORCHHIIHCOCRH().get();
         var7 &= 16777215;
         var7 |= (int)(var10 * 255.0F) << 24 | var7;
      }

      var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @WrapOperation(
      method = {"renderPumpkin$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;color4f$v1_16_1(FFFF)V",
         ordinal = 0
      )}
   )
   private void lunar$modifyPumpkin(float var1, float var2, float var3, float var4, Operation<Void> var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var6.isEnabled()) {
         var4 = (Float)var6.RCCCOIRORHIOOHRICORHIRIIHHICII().get();
      }

      var5.call(new Object[]{var1, var2, var3, var4});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"renderPlayerHealth$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$renderPlayerHealth(PoseStack var1, CallbackInfo var2) {
      this.lunar$renderHealthBarEvent(null, var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Inject(
      method = {"renderPlayerHealth$v1_20_0"},
      at = {@At("TAIL")}
   )
   private void lunar$renderPlayerHealth(GuiGraphics var1, CallbackInfo var2) {
      this.lunar$renderHealthBarEvent((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractPlayerHealth$v26_1"},
      at = {@At("TAIL")}
   )
   private void lunar$renderPlayerHealth(GuiGraphicsExtractor var1, CallbackInfo var2) {
      this.lunar$renderHealthBarEvent((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$renderHealthBarEvent(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, PoseStack var2) {
      boolean var3 = this.lunar$foodRendered;
      this.lunar$foodRendered = false;
      if (!IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR()) {
         CIHCCCICCIHOORHHIIORCHICRIROCI var4 = (CIHCCCICCIHOORHHIIORCHICRIROCI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               CIHCCCICCIHOORHHIIORCHICRIROCI.class,
               () -> {
                  CORIOICICHCORORHHHORRIROHHHIOI var3x = new CORIOICICHCORORHHHORRIROHHHIOI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance()
                  );
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                     .bridge$getRenderBuffers()
                     .bridge$bufferSource();
                  OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
                     )
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4x)
                     .ORHIICHHOORORCHROCCICIIICCRHHI(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                     )
                     .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                  Object var6;
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
                     var6 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var5
                     );
                  } else {
                     var6 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                        var1
                     );
                  }

                  var2.pushPose();
                  return new CIHCCCICCIHOORHHIIORCHICRIROCI(
                     var5,
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var6,
                     new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var3x.IRIOOCIIOOCHCORCROCHHHRRHCIOCO(), var3x.OIIRRHCIOIOOIICHRRRRHIRRCHRRCC()
                     ),
                     var3
                  );
               }
            );
         if (var4 != null) {
            var2.popPose();
            var4.HOOIRIHOOORCHOIOCRCOHOHHRROORH()
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(var0 -> var0.RCHHRCHROICOHCCCHIIHOIHRCIHORO().ORCHHROHIHOORHOHHCRRCOOIROCCIC());
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Redirect(
      method = {"render$v1_16_1", "render$v1_20_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Gui;titleTime:I",
         opcode = 180,
         ordinal = 0
      )}
   )
   private int lunar$renderGameOverlay$title$v1_16_1(Gui var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().RRROOCOOIHIOCIRCCRRCCCCIHRHHOO())) {
         return 0;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .COORCCCCIIOHHIICIRIHOCHRHHORCR()
               .HCHIIROICIIRHOOIORCIIIHCCORCHC()
            ? 0
            : var1.titleTime$v1_16_1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 38
   )
   @Redirect(
      method = {"renderTitle$v1_20_5", "renderTitle$v1_21_0", "extractTitle$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Gui;titleTime$v1_16_1:I",
         opcode = 180,
         ordinal = 0
      )}
   )
   private int lunar$renderGameOverlay$title$v1_20_5(Gui var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().RRROOCOOIHIOCIRCCRRCCCCIHRHHOO())) {
         return 0;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .COORCCCCIIOHHIICIRIHOCHRHHORCR()
               .HCHIIROICIIRHOOIORCIIIHCCORCHC()
            ? 0
            : var1.titleTime$v1_16_1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @ModifyExpressionValue(
      method = {"render$v1_16_1", "render$v1_20_0", "renderOverlayMessage$v1_20_5", "renderOverlayMessage$v1_21_0", "extractOverlayMessage$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Gui;overlayMessageTime$v1_16_1:I",
         opcode = 180,
         ordinal = 0
      )}
   )
   private int lunar$renderGameOverlay$actionBar$v1_16_1(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().HIRCHIHRHRHIHHIHRRCIROOCRCCICC().isEnabled()
         ? 0
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @ModifyVariable(
      method = {"setOverlayMessage$v1_16_1(Lnet/minecraft/network/chat/Component;Z)V"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private Component lunar$modifyActionBarMessage(
      Component var1,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var2
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1
                  )
               )
         );
      if (var3 != null) {
         var2.set(var3);
         if (var3.isCancelled()) {
            return null;
         } else {
            return !var3.isChanged()
               ? var1
               : (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                  var3.ICCIRCRIOHCORHOIROCRRRICOORROI()
               );
         }
      } else {
         return var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"setOverlayMessage$v1_16_1(Lnet/minecraft/network/chat/Component;Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$handleCancellation(
      Component var1,
      boolean var2,
      CallbackInfo var3,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var4
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var4.get();
      if (var5 != null) {
         if (var5.isCancelled()) {
            var3.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"renderCrosshair$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderCrosshair$v1_16_1(PoseStack var1, CallbackInfo var2) {
      this.lunar$renderCrosshair(this, var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @Inject(
      method = {"renderCrosshair$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderCrosshair$v1_20_0(GuiGraphics var1, CallbackInfo var2) {
      this.lunar$renderCrosshair(var1, null, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderCrosshair$v1_20_5(Lnet/minecraft/client/gui/GuiGraphics;F)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderCrosshair$v1_20_5(GuiGraphics var1, float var2, CallbackInfo var3) {
      this.lunar$renderCrosshair(var1, null, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Inject(
      method = {"renderCrosshair$v1_21_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderCrosshair$v1_21_0(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      this.lunar$renderCrosshair(var1, null, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractCrosshair$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderCrosshair$v1_21_0(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      this.lunar$renderCrosshair(var1, null, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$renderCrosshair(Object var1, @Nullable PoseStack var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH::new
         );
      if (var4 != null
         && var4.IIORRCOHRICICOROCCICRICOHRHHII()
            == com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DENY) {
         var3.cancel();
         AttackIndicatorStatus var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11
            ? this.minecraft.options.attackIndicator$v1_16_1
            : (AttackIndicatorStatus)this.minecraft.options.attackIndicator$v1_19_pre.get();
         if (!com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()
            && var5 == AttackIndicatorStatus.CROSSHAIR
            && (
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getThirdPersonView() == 0
                  || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .RROROCHORHHRROIROIHRRCOOHCHCCR()
                     .IHRHICRICCIIORCRHRRORRCOOCORRH()
                     .get()
            )) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OCCIROIIRHHCICOOOIIHROHIHRCICI()
               .CIRCRIROCCCOORROOHCCCOIOCOICII();
            if (var6 != null && !var6.IRHIRORHRRROIIICRHIRRHHIOOIORI().HOIHCRRIOIHIHIHIOHIIHCCRHCROOH()) {
               return;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .COORRRHHORCOOCIIOIHHIHOCCHICOH()
               .OICOHIRCRIHRROICCOIIHRRIOOOHRI()) {
               return;
            }

            if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.isVisible()
               )
             {
               return;
            }

            float var7 = this.minecraft.player.getAttackStrengthScale(0.0F);
            boolean var8 = false;
            if (this.minecraft.crosshairPickEntity instanceof LivingEntity && var7 >= 1.0F) {
               var8 = this.minecraft.player.getCurrentItemAttackStrengthDelay() > 5.0F;
               var8 &= this.minecraft.crosshairPickEntity.isAlive();
            }

            int var9;
            int var10;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               GuiGraphicsExtractor var11 = (GuiGraphicsExtractor)var1;
               var9 = var11.guiHeight() / 2 - 7 + 16;
               var10 = var11.guiWidth() / 2 - 8;
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
               GuiGraphics var14 = (GuiGraphics)var1;
               var9 = var14.guiHeight() / 2 - 7 + 16;
               var10 = var14.guiWidth() / 2 - 8;
            } else {
               var9 = this.screenHeight$v1_16_1 / 2 - 7 + 16;
               var10 = this.screenWidth$v1_16_1 / 2 - 8;
            }

            if (var8) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
                  GuiComponent var15 = (GuiComponent)var1;
                  var15.blit$v1_16_1(var2, var10, var9, 68, 94, 16, 16);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 16) {
                  GuiComponent.blit$v1_19_4(var2, var10, var9, 68, 94, 16, 16);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
                  GuiGraphics var16 = (GuiGraphics)var1;
                  var16.blit$v1_20_0(Gui.GUI_ICONS_LOCATION$v1_20_0, var10, var9, 68, 94, 16, 16);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                  GuiGraphics var17 = (GuiGraphics)var1;
                  var17.blitSprite$v1_20_2(Gui.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE$v1_20_2, var10, var9, 16, 16);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
                  GuiGraphics var18 = (GuiGraphics)var1;
                  var18.blitSprite$v1_21_2(RenderType::guiTextured$v1_21_2, Gui.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE$v1_20_2, var10, var9, 16, 16);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
                  GuiGraphics var19 = (GuiGraphics)var1;
                  var19.blitSprite$v1_21_6(RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE$v1_20_2, var10, var9, 16, 16);
               } else {
                  GuiGraphicsExtractor var20 = (GuiGraphicsExtractor)var1;
                  var20.blitSprite$v26_1(RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE$v1_20_2, var10, var9, 16, 16);
               }
            } else if (var7 < 1.0F) {
               int var21 = (int)(var7 * 17.0F);
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
                  GuiComponent var12 = (GuiComponent)var1;
                  var12.blit$v1_16_1(var2, var10, var9, 36, 94, 16, 4);
                  var12.blit$v1_16_1(var2, var10, var9, 52, 94, var21, 4);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 16) {
                  GuiComponent.blit$v1_19_4(var2, var10, var9, 36, 94, 16, 4);
                  GuiComponent.blit$v1_19_4(var2, var10, var9, 52, 94, var21, 4);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
                  GuiGraphics var22 = (GuiGraphics)var1;
                  var22.blit$v1_20_0(Gui.GUI_ICONS_LOCATION$v1_20_0, var10, var9, 36, 94, 16, 4);
                  var22.blit$v1_20_0(Gui.GUI_ICONS_LOCATION$v1_20_0, var10, var9, 52, 94, var21, 4);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                  GuiGraphics var23 = (GuiGraphics)var1;
                  var23.blitSprite$v1_20_2(Gui.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE$v1_20_2, var10, var9, 16, 4);
                  var23.blitSprite$v1_20_2(Gui.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE$v1_20_2, 16, 4, 0, 0, var10, var9, var21, 4);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
                  GuiGraphics var24 = (GuiGraphics)var1;
                  var24.blitSprite$v1_21_2(RenderType::guiTextured$v1_21_2, Gui.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE$v1_20_2, var10, var9, 16, 4);
                  var24.blitSprite$v1_21_2(
                     RenderType::guiTextured$v1_21_2, Gui.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE$v1_20_2, 16, 4, 0, 0, var10, var9, var21, 4
                  );
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
                  GuiGraphics var25 = (GuiGraphics)var1;
                  var25.blitSprite$v1_21_6(RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE$v1_20_2, var10, var9, 16, 4);
                  var25.blitSprite$v1_21_6(
                     RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE$v1_20_2, 16, 4, 0, 0, var10, var9, var21, 4
                  );
               } else {
                  GuiGraphicsExtractor var26 = (GuiGraphicsExtractor)var1;
                  var26.blitSprite$v26_1(RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE$v1_20_2, var10, var9, 16, 4);
                  var26.blitSprite$v26_1(
                     RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE$v1_20_2, 16, 4, 0, 0, var10, var9, var21, 4
                  );
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderCrosshair$v1_16_1", "renderCrosshair$v1_20_0", "renderCrosshair$v1_20_5", "renderCrosshair$v1_21_0", "extractCrosshair$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getAttackStrengthScale(F)F"
      )},
      cancellable = true
   )
   private void lunar$onRenderAttackIndicator(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COORRRHHORCOOCIIOIHHIHOCCHICOH()
         .OICOHIRCRIHRROICCOIIHRRIOOOHRI()) {
         var1.cancel();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RenderSystem.defaultBlendFunc$v1_16_1();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 21) {
               RenderSystem.disableBlend$v1_16_1();
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @WrapOperation(
      method = {"renderHotbar$v1_16_1", "renderHotbar$v1_20_0", "renderItemHotbar$v1_20_5", "renderItemHotbar$v1_21_0", "extractItemHotbar$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getAttackStrengthScale(F)F"
      )}
   )
   private float lunar$onRenderAttackIndicatorHotbar(LocalPlayer var1, float var2, Operation<Float> var3) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COORRRHHORCOOCIIOIHHIHOCCHICOH()
            .OICOHIRCRIHRROICCOIIHRRIOOOHRI()
         ? 1.0F
         : (Float)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Redirect(
      method = {"render$v1_16_1", "render$v1_20_0", "render$v1_21_0", "extractRenderState$v26_1", "renderTabList$v1_20_5", "renderTabList$v1_21_0", "extractTabList$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyMapping;isDown()Z"
      )}
   )
   private boolean lunar$isTabKeyDown(KeyMapping var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         return ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2.CIRCRIROCCCOORROOHCCCOIOCOICII()
               .CRRRCHCHCRRHIHCIHCIRRCCIRORCHO()
               .get())
            .OROCRRRCIRHROCIOICIRRRCRIRIIHC()
            .getOrDefault(
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.TAB,
               false
            );
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHOIRHHIIHOICOHCOCICHIOHICCCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCICIOROCCICOIRIRCIHHOICHCICI();
         return var3.isEnabled() ? var3.isActive() : var1.isDown();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"render$v1_16_1", "render$v1_20_0", "render$v1_21_0", "extractRenderState$v26_1", "renderTabList$v1_20_5", "renderTabList$v1_21_0", "extractTabList$v26_1", "renderCrosshair$v1_16_1", "renderCrosshair$v1_20_0", "renderCrosshair$v1_20_5", "renderCrosshair$v1_21_0", "extractCrosshair$v26_1", "renderEffects$v1_16_1", "renderEffects$v1_20_0", "renderEffects$v1_20_5", "renderEffects$v1_21_0", "extractEffects$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$preventHud$v1_16_5(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .HIRHOCROCHOOHCCHOIRHIRHHROHORC()
         .HIRCCCHRRRHRIROIHHOORROOOIIRHC()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 38
   )
   @WrapOperation(
      method = {"renderCrosshair$v1_16_1", "renderCrosshair$v1_20_0", "renderCrosshair$v1_20_5", "renderCrosshair$v1_21_0", "extractCrosshair$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"
      )}
   )
   private boolean lunar$shouldRenderCrosshair(CameraType var1, Operation<Boolean> var2) {
      return (Boolean)var2.call(new Object[]{var1})
         || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RROROCHORHHRROIROIHRRCOOHCHCCR()
            .IHRHICRICCIIORCRHRRORRCOOCORRH()
            .get();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderEffects$v1_16_1", "renderEffects$v1_20_0", "renderEffects$v1_20_5", "renderEffects$v1_21_0", "extractEffects$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onRenderEffects(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RICOHHHCRCOHIORIIHCHCHHHCHOCIR().isEnabled()
         && (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
            .ROCHCRHRROHOHRROHIIOIRORCHCRIO()
            .get()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapOperation(
      method = {"renderEffects$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z"
      )}
   )
   private boolean lunar$effectDurationBarHook$v1_16_5(
      List<Runnable> var1,
      Object var2,
      Operation<Boolean> var3,
      @Local(argsOnly = true) PoseStack var4,
      @Local MobEffectInstance var5,
      @Local(ordinal = 2) int var6,
      @Local(ordinal = 3) int var7
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .HRHIIICHRHOOROCHHHCHOROOICHRIR()) {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var8 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4
            )
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         return this.lunar$renderEffectDurationBar(var1, var2, var3, var8, var5, var6, var7);
      } else {
         return (Boolean)var3.call(new Object[]{var1, var2});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 29
   )
   @WrapOperation(
      method = {"renderEffects$v1_20_0", "renderEffects$v1_20_5", "renderEffects$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z"
      )}
   )
   private boolean lunar$effectDurationBarHook$v1_20_5(
      List<Runnable> var1,
      Object var2,
      Operation<Boolean> var3,
      @Local(argsOnly = true) GuiGraphics var4,
      @Local MobEffectInstance var5,
      @Local(ordinal = 2) int var6,
      @Local(ordinal = 3) int var7
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
            .HRHIIICHRHOOROCHHHCHOROOICHRIR()
         ? this.lunar$renderEffectDurationBar(var1, var2, var3, this.lunar$effectBarContext(var4), var5, var6, var7)
         : (Boolean)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapOperation(
      method = {"renderEffects$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite$v1_21_6(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"
      )}
   )
   private void lunar$effectDurationBarHook$v1_21_6(
      GuiGraphics var1,
      RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      Operation<Void> var9,
      @Local MobEffectInstance var10
   ) {
      var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .HRHIIICHRHOOROCHHHCHOROOICHRIR()) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var11 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var12 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var11.bridge$getPoseStack())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         this.lunar$renderEffectDurationBar(var12, var10, var4 - 3, var5 - 3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractEffects$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"
      )}
   )
   private void lunar$effectDurationBarHook$v26_1(
      GuiGraphicsExtractor var1,
      RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      Operation<Void> var9,
      @Local MobEffectInstance var10
   ) {
      var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .HRHIIICHRHOOROCHHHCHOROOICHRIR()) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var11 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var12 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var11.bridge$getPoseStack())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         this.lunar$renderEffectDurationBar(var12, var10, var4 - 3, var5 - 3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 29
   )
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI lunar$effectBarContext(
      GuiGraphics var1
   ) {
      return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.bufferSource$v1_20_0
         )
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose$v1_20_0
         )
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
   }

   @Unique
   private boolean lunar$renderEffectDurationBar(
      List<Runnable> var1,
      Object var2,
      Operation<Boolean> var3,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var4,
      MobEffectInstance var5,
      int var6,
      int var7
   ) {
      Runnable var8 = (Runnable)var2;
      return (Boolean)var3.call(new Object[]{var1, (Runnable)() -> {
         var8.run();
         this.lunar$renderEffectDurationBar(var4, var5, var6, var7);
      }});
   }

   @Unique
   private void lunar$renderEffectDurationBar(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      MobEffectInstance var2,
      int var3,
      int var4
   ) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2,
            (float)(var3 + 2),
            (float)(var4 + 2),
            20.0F,
            20.0F
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 16
   )
   @ModifyExpressionValue(
      method = {"renderPlayerHealth$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=10"},
         ordinal = 4
      )}
   )
   private int lunar$modifyArmorVisual$v1_16_1(int var1) {
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var2 = (RCIRIOHCCOHCHIHOHIORCIIRCCIIOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.class, RCIRIOHCCOHCHIHOHIORCIIRCCIIOH::new);
      return var2 != null && var2.isCancelled() ? 0 : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 16
   )
   @ModifyExpressionValue(
      method = {"renderPlayerHealth$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;getVehicleMaxHearts$v1_16_1(Lnet/minecraft/world/entity/LivingEntity;)I"
      )}
   )
   private int lunar$modifyHungerVisual$v1_16_1(int var1) {
      if (var1 == 0) {
         CRORHCOICCROICICCIOHROHOCIROOR var2 = (CRORHCOICCROICICCIOHROHOCIROOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRORHCOICCROICICCIOHROHOCIROOR.class, CRORHCOICCROICICCIOHROHOCIROOR::new);
         if (var2 != null && var2.isCancelled()) {
            return 1;
         }

         this.lunar$foodRendered = true;
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @ModifyExpressionValue(
      method = {"renderPlayerHealth$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;)V"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=10"},
         ordinal = 4
      )}
   )
   private int lunar$modifyArmorVisual$v1_20_0(int var1) {
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var2 = (RCIRIOHCCOHCHIHOHIORCIIRCCIIOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.class, RCIRIOHCCOHCHIHOHIORCIIRCCIIOH::new);
      return var2 != null && var2.isCancelled() ? 0 : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @Inject(
      method = {"renderArmor$v1_20_5(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;IIII)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$modifyArmorVisual$v1_20_5(GuiGraphics var0, Player var1, int var2, int var3, int var4, int var5, CallbackInfo var6) {
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var7 = (RCIRIOHCCOHCHIHOHIORCIIRCCIIOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.class, RCIRIOHCCOHCHIHOHIORCIIRCCIIOH::new);
      if (var7 != null && var7.isCancelled()) {
         var6.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractArmor$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$modifyArmorVisual$v26_1(GuiGraphicsExtractor var0, Player var1, int var2, int var3, int var4, int var5, CallbackInfo var6) {
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var7 = (RCIRIOHCCOHCHIHOHIORCIIRCCIIOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.class, RCIRIOHCCOHCHIHOHIORCIIRCCIIOH::new);
      if (var7 != null && var7.isCancelled()) {
         var6.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 7
   )
   @WrapOperation(
      method = {"renderPlayerHealth$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      slice = {@Slice(
         from = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;push(Ljava/lang/String;)V",
            args = {"ldc=armor"}
         ),
         to = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
            args = {"ldc=health"}
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "blit$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;IIIIII)V"
      )}
   )
   private void lunar$drawArmorBarIcons$v1_16_1(
      Gui var1, PoseStack var2, int var3, int var4, int var5, int var6, int var7, int var8, Operation<Void> var9, @Local(index = 22) int var10
   ) {
      if (!this.lunar$drawArmorBarIcon(var2, var10, var3, var4)) {
         var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 15
   )
   @WrapOperation(
      method = {"renderPlayerHealth$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      slice = {@Slice(
         from = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;push(Ljava/lang/String;)V",
            args = {"ldc=armor"}
         ),
         to = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
            args = {"ldc=health"}
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "blit$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;IIIIII)V"
      )}
   )
   private void lunar$drawArmorBarIcons$v1_17_0(
      Gui var1, PoseStack var2, int var3, int var4, int var5, int var6, int var7, int var8, Operation<Void> var9, @Local(index = 21) int var10
   ) {
      if (!this.lunar$drawArmorBarIcon(var2, var10, var3, var4)) {
         var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @WrapOperation(
      method = {"renderPlayerHealth$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      slice = {@Slice(
         from = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;push(Ljava/lang/String;)V",
            args = {"ldc=armor"}
         ),
         to = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
            args = {"ldc=health"}
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "blit$v1_19_4(Lcom/mojang/blaze3d/vertex/PoseStack;IIIIII)V"
      )}
   )
   private void lunar$drawArmorBarIcons$v1_19_4(
      PoseStack var1, int var2, int var3, int var4, int var5, int var6, int var7, Operation<Void> var8, @Local(index = 21) int var9
   ) {
      if (!this.lunar$drawArmorBarIcon(var1, var9, var2, var3)) {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 16
   )
   @Inject(
      method = {"renderPlayerHealth$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At(
         value = "INVOKE_STRING",
         target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
         args = {"ldc=health"}
      )}
   )
   private void lunar$restoreArmorBarsState$v1_16_1(PoseStack var1, CallbackInfo var2) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHRHIOOOIOCCOIOIHROOOIORIIIOI()
         != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().OCOHRICHIOHHCRCHOOOCCHOCRRRHHO();
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$getTextureManager()
            .bridge$bindTexture((RROHRHCCHOHRRRCIOHHIICIRHRICCC)GuiComponent.GUI_ICONS_LOCATION);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 16
   )
   @Unique
   private boolean lunar$drawArmorBarIcon(PoseStack var1, int var2, int var3, int var4) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHRHIOOOIOCCOIOIHROOOIORIIIOI();
      if (var5 == null) {
         return false;
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var6 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
               )
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
         );
         return var5.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var2, var3, var4);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 18
   )
   @WrapOperation(
      method = {"renderPlayerHealth$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;)V"},
      slice = {@Slice(
         from = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;push(Ljava/lang/String;)V",
            args = {"ldc=armor"}
         ),
         to = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
            args = {"ldc=health"}
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blit$v1_20_0(Lnet/minecraft/resources/Identifier;IIIIII)V"
      )}
   )
   private void lunar$drawArmorBarIcons$v1_20_0(
      GuiGraphics var1, Identifier var2, int var3, int var4, int var5, int var6, int var7, int var8, Operation<Void> var9, @Local(index = 21) int var10
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var11 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHRHIOOOIOCCOIOIHROOOIORIIIOI();
      if (var11 == null || !var11.RHCIRCIHHHIORORHORCHCOIHCRHRHR(lunar$armorBarsContext(var1), var10, var3, var4)) {
         var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   @WrapOperation(
      method = {"renderPlayerHealth$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;)V"},
      slice = {@Slice(
         from = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;push(Ljava/lang/String;)V",
            args = {"ldc=armor"}
         ),
         to = @At(
            value = "INVOKE_STRING",
            target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
            args = {"ldc=health"}
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite$v1_20_2(Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private void lunar$drawArmorBarIcons$v1_20_2(
      GuiGraphics var1, Identifier var2, int var3, int var4, int var5, int var6, Operation<Void> var7, @Local(index = 21) int var8
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHRHIOOOIOCCOIOIHROOOIORIIIOI();
      if (var9 == null || !var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(lunar$armorBarsContext(var1), var8, var3, var4)) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 25
   )
   @WrapOperation(
      method = {"renderArmor$v1_20_5(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;IIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite$v1_20_2(Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private static void lunar$drawArmorBarIcons$v1_20_5(
      GuiGraphics var0, Identifier var1, int var2, int var3, int var4, int var5, Operation<Void> var6, @Local(index = 8) int var7
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHRHIOOOIOCCOIOIHROOOIORIIIOI();
      if (var8 == null || !var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(lunar$armorBarsContext(var0), var7, var2, var3)) {
         var6.call(new Object[]{var0, var1, var2, var3, var4, var5});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 29
   )
   @WrapOperation(
      method = {"renderArmor$v1_20_5(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;IIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite$v1_21_2(Ljava/util/function/Function;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private static void lunar$drawArmorBarIcons$v1_21_2(
      GuiGraphics var0,
      Function<Identifier, RenderType> var1,
      Identifier var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Operation<Void> var7,
      @Local(index = 8) int var8
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHRHIOOOIOCCOIOIHROOOIORIIIOI();
      if (var9 == null || !var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(lunar$armorBarsContext(var0), var8, var3, var4)) {
         var7.call(new Object[]{var0, var1, var2, var3, var4, var5, var6});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapOperation(
      method = {"renderArmor$v1_20_5(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;IIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite$v1_21_6(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private static void lunar$drawArmorBarIcons$v1_21_6(
      GuiGraphics var0, RenderPipeline var1, Identifier var2, int var3, int var4, int var5, int var6, Operation<Void> var7, @Local(index = 8) int var8
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHRHIOOOIOCCOIOIHROOOIORIIIOI();
      if (var9 == null || !var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(lunar$armorBarsContext(var0), var8, var3, var4)) {
         var7.call(new Object[]{var0, var1, var2, var3, var4, var5, var6});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Unique
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$armorBarsContext(
      GuiGraphics var0
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION
            >= 30
         ? new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var0
         )
         : new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var0)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var0.bufferSource$v1_20_0
               )
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0.pose$v1_20_0
               )
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
         ));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractArmor$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite$v26_1(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private static void lunar$drawArmorBarIcons$v26_1(
      GuiGraphicsExtractor var0, RenderPipeline var1, Identifier var2, int var3, int var4, int var5, int var6, Operation<Void> var7, @Local(index = 8) int var8
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHRHIOOOIOCCOIOIHROOOIORIIIOI();
      if (var9 == null
         || !var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var0
            ),
            var8,
            var3,
            var4
         )) {
         var7.call(new Object[]{var0, var1, var2, var3, var4, var5, var6});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @ModifyExpressionValue(
      method = {"renderPlayerHealth$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;)V"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=10"},
         ordinal = 5
      )}
   )
   private int lunar$modifyHungerVisual$v1_20_0(int var1) {
      CRORHCOICCROICICCIOHROHOCIROOR var2 = (CRORHCOICCROICICCIOHROHOCIROOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRORHCOICCROICICCIOHROHOCIROOR.class, CRORHCOICCROICICCIOHROHOCIROOR::new);
      if (var2 != null && var2.isCancelled()) {
         return 0;
      } else {
         this.lunar$foodRendered = true;
         return var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @Inject(
      method = {"renderFood$v1_20_5(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;II)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$modifyHungerVisual$v1_20_5(GuiGraphics var1, Player var2, int var3, int var4, CallbackInfo var5) {
      CRORHCOICCROICICCIOHROHOCIROOR var6 = (CRORHCOICCROICICCIOHROHOCIROOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRORHCOICCROICICCIOHROHOCIROOR.class, CRORHCOICCROICICCIOHROHOCIROOR::new);
      if (var6 != null && var6.isCancelled()) {
         var5.cancel();
      } else {
         this.lunar$foodRendered = true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractFood$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$modifyHungerVisual$v26_1(GuiGraphicsExtractor var1, Player var2, int var3, int var4, CallbackInfo var5) {
      CRORHCOICCROICICCIOHROHOCIROOR var6 = (CRORHCOICCROICICCIOHROHOCIROOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRORHCOICCROICICCIOHROHOCIROOR.class, CRORHCOICCROICICCIOHROHOCIROOR::new);
      if (var6 != null && var6.isCancelled()) {
         var5.cancel();
      } else {
         this.lunar$foodRendered = true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @ModifyArgs(
      method = {"renderPlayerHealth$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderHearts$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;IIIIFIIIZ)V"
      )}
   )
   private void lunar$modifyHeartsVisuals$v1_20_0(Args var1) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI.RIIIRHCOCOIHOCRCRHOIHOIROOCCII()
         )
       {
         var1.set(6, 0.0F);
         var1.set(7, 0);
      }

      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI.RIHOCOCCICROIOICCHOCOORRRIIIIO()
         )
       {
         var1.set(9, 0);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @ModifyArgs(
      method = {"extractPlayerHealth$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;extractHearts$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;IIIIFIIIZ)V"
      )}
   )
   private void lunar$modifyHeartsVisuals$v26_1(Args var1) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI.RIIIRHCOCOIHOCRCRHOIHOIROOCCII()
         )
       {
         var1.set(6, 0.0F);
         var1.set(7, 0);
      }

      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI.RIHOCOCCICROIOICCHOCOORRRIIIIO()
         )
       {
         var1.set(9, 0);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"displayScoreboardSidebar$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancel$displayScoreboardSidebar$v1_16_1(PoseStack var1, Objective var2, CallbackInfo var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().RIHHCHOCOCIHORIHHHROOCHRIOCOIO())) {
         var3.cancel();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RIIIHOOCHIIOORIHHRCOCHHCHCHRCC().isEnabled()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Inject(
      method = {"displayScoreboardSidebar$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancel$displayScoreboardSidebar$v1_20_0(GuiGraphics var1, Objective var2, CallbackInfo var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().RIHHCHOCOCIHORIHHHROOCHRIOCOIO())) {
         var3.cancel();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RIIIHOOCHIIOORIHHRCOCHHCHCHRCC().isEnabled()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractScoreboardSidebar$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancel$displayScoreboardSidebar$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().RIHHCHOCOCIHORIHHHROOCHRIOCOIO())) {
         var3.cancel();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RIIIHOOCHIIOORIHHRCOCHHCHCHRCC().isEnabled()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderVignette$v1_16_1", "renderVignette$v1_19_4", "renderVignette$v1_20_0", "extractVignette$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void lunar$disableVignetteWhenUsingCache(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 38
   )
   @Inject(
      method = {"renderCameraOverlays$v1_20_5", "renderCameraOverlays$v1_21_0", "extractCameraOverlays$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void lunar$disableCameraOverlaysWhenUsingCache(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 29
   )
   @Inject(
      method = {"renderVignette$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void lunar$disableVignette(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 38
   )
   @Inject(
      method = {"renderSpyglassOverlay$v1_17_0", "renderSpyglassOverlay$v1_19_4", "renderSpyglassOverlay$v1_20_0", "extractSpyglassOverlay$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void lunar$disableSpyglassOverlayWhenUsingCache(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @WrapOperation(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderSubtitleOverlay$v1_21_9(Lnet/minecraft/client/gui/GuiGraphics;Z)V"
      )}
   )
   private void lunar$extractSubtitlesOutsideCache$v1_21_9(Gui var1, GuiGraphics var2, boolean var3, Operation<Void> var4) {
      if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ROHRCHCOROHCICRHIRCCCRRCCHHIRO(
         var3
      )) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;extractSubtitleOverlay$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Z)V"
      )}
   )
   private void lunar$extractSubtitlesOutsideCache$v26_1(Gui var1, GuiGraphicsExtractor var2, boolean var3, Operation<Void> var4) {
      if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ROHRCHCOROHCICRHIRCCCRRCCHHIRO(
         var3
      )) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void apollo$renderVignette() {
      this.apollo$cleanVignette();
      Optional var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(VignetteModule.class);
      if (!var1.isEmpty()) {
         IOCOIHRIHHRHORIIHRHHRRHRRIIOOI var2 = (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI)var1.get();
         Vignette var3 = var2.RHRHIIROCIOOOOOIIIOCCHCOHCCRIR();
         Identifier var4 = (Identifier)var2.IRCICHHHROIRRHCRIHHCOHRIICRHHH();
         if (var3 != null && var4 != null) {
            TextureManager var5 = Minecraft.getInstance().getTextureManager();
            AbstractTexture var6 = var5.getTexture(var4);
            if (!var2.CICIIIOCCRICCCHHIRIHICIIRIRORO()) {
               boolean var7 = false;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 28) {
                  var7 = var6 == MissingTextureAtlasSprite.getTexture$v1_16_1();
               } else {
                  AbstractTexture var8 = var5.getTexture(MissingTextureAtlasSprite.MISSING_TEXTURE_LOCATION);
                  var7 = var8 == null || var6 == var8;
               }

               if (var7) {
                  var2.CORIIOHIORICHHCOORCRCOCRHHORCR();
                  com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                     "Apollo Vignette",
                     "Resetting the Vignette because there is no texture provided at %s:%s.",
                     new Object[]{var4.getNamespace(), var4.getPath()}
                  );
                  return;
               }
            }

            this.apollo$vignetteResource = var4;
            this.apollo$vignetteOpacity = var3.getOpacity();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void apollo$cleanVignette() {
      this.apollo$vignetteResource = null;
      this.apollo$vignetteOpacity = -1.0F;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private boolean apollo$hasVignette() {
      return this.apollo$vignetteResource != null && this.apollo$vignetteOpacity != -1.0F;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void apollo$renderVignette$1_16_1(PoseStack var1, float var2, CallbackInfo var3) {
      this.apollo$renderVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 23
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At("HEAD")}
   )
   private void apollo$renderVignette$1_20_0(GuiGraphics var1, float var2, CallbackInfo var3) {
      this.apollo$renderVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Inject(
      method = {"render$v1_21_0"},
      at = {@At("HEAD")}
   )
   private void apollo$renderVignette$1_21_0(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      this.apollo$renderVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At("HEAD")}
   )
   private void apollo$renderVignette$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      this.apollo$renderVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 7
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;"
      )}
   )
   private Item apollo$showVignetteOverlay$1_16_1(ItemStack var1, Operation<Item> var2) {
      return this.apollo$hasVignette() ? Items.CARVED_PUMPKIN : (Item)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @Inject(
      method = {"renderCameraOverlays$v1_20_5", "renderCameraOverlays$v1_21_0"},
      at = {@At("HEAD")}
   )
   private void apollo$loadVignetteForCameraOverlays$1_20_5(CallbackInfo var1) {
      this.apollo$renderVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractCameraOverlays$v26_1"},
      at = {@At("HEAD")}
   )
   private void apollo$loadVignetteForCameraOverlays$v26_1(CallbackInfo var1) {
      this.apollo$renderVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 16
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;is$v1_17_0(Lnet/minecraft/world/item/Item;)Z"
      )}
   )
   private boolean apollo$showVignetteOverlay$1_17_0(ItemStack var1, Item var2, Operation<Boolean> var3) {
      return this.apollo$hasVignette() || (Boolean)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @WrapOperation(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;is$v1_17_0(Lnet/minecraft/world/item/Item;)Z"
      )}
   )
   private boolean apollo$showVignetteOverlay$1_20_0(ItemStack var1, Item var2, Operation<Boolean> var3) {
      return this.apollo$hasVignette() || (Boolean)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 25
   )
   @WrapOperation(
      method = {"renderCameraOverlays$v1_20_5", "renderCameraOverlays$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;is$v1_17_0(Lnet/minecraft/world/item/Item;)Z"
      )}
   )
   private boolean apollo$showVignetteOverlay$1_20_5(ItemStack var1, Item var2, Operation<Boolean> var3) {
      return this.apollo$hasVignette() || (Boolean)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 15
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderTextureOverlay$v1_17_0(Lnet/minecraft/resources/Identifier;F)V",
         ordinal = 0
      )}
   )
   private void apollo$renderVignetteTexture$1_17_0(Gui var1, Identifier var2, float var3, Operation<Void> var4) {
      if (this.apollo$hasVignette()) {
         var4.call(new Object[]{var1, this.apollo$vignetteResource, this.apollo$vignetteOpacity});
      } else {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderTextureOverlay$v1_19_4(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/resources/Identifier;F)V",
         ordinal = 0
      )}
   )
   private void apollo$renderVignetteTexture$1_19_4(Gui var1, PoseStack var2, Identifier var3, float var4, Operation<Void> var5) {
      if (this.apollo$hasVignette()) {
         var5.call(new Object[]{var1, var2, this.apollo$vignetteResource, this.apollo$vignetteOpacity});
      } else {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @WrapOperation(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderTextureOverlay$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/resources/Identifier;F)V",
         ordinal = 0
      )}
   )
   private void apollo$renderVignetteTexture$1_20_0(Gui var1, GuiGraphics var2, Identifier var3, float var4, Operation<Void> var5) {
      if (this.apollo$hasVignette()) {
         var5.call(new Object[]{var1, var2, this.apollo$vignetteResource, this.apollo$vignetteOpacity});
      } else {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 25
   )
   @WrapOperation(
      method = {"renderCameraOverlays$v1_20_5", "renderCameraOverlays$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderTextureOverlay$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/resources/Identifier;F)V",
         ordinal = 0
      )}
   )
   private void apollo$renderVignetteTexture$1_20_5(Gui var1, GuiGraphics var2, Identifier var3, float var4, Operation<Void> var5) {
      if (this.apollo$hasVignette()) {
         var5.call(new Object[]{var1, var2, this.apollo$vignetteResource, this.apollo$vignetteOpacity});
      } else {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 35
   )
   @Inject(
      method = {"renderCameraOverlays$v1_21_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Gui;scopeScale$v1_17_0:F",
         opcode = 181,
         ordinal = 1,
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void apollo$renderVignetteOverlay$1_21_2(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      if (this.apollo$hasVignette()) {
         this.renderTextureOverlay$v1_20_0(var1, this.apollo$vignetteResource, this.apollo$vignetteOpacity);
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractCameraOverlays$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Gui;scopeScale$v1_17_0:F",
         opcode = 181,
         ordinal = 1,
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void apollo$renderVignetteOverlay$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (this.apollo$hasVignette()) {
         this.extractTextureOverlay$v26_1(var1, this.apollo$vignetteResource, this.apollo$vignetteOpacity);
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void apollo$cleanVignette$1_16_1(PoseStack var1, float var2, CallbackInfo var3) {
      this.apollo$cleanVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 23
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At("TAIL")}
   )
   private void apollo$cleanVignette$1_20_0(GuiGraphics var1, float var2, CallbackInfo var3) {
      this.apollo$cleanVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Inject(
      method = {"render$v1_21_0"},
      at = {@At("TAIL")}
   )
   private void apollo$cleanVignette$1_21_0(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      this.apollo$cleanVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At("TAIL")}
   )
   private void apollo$cleanVignette$1_21_0(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      this.apollo$cleanVignette();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 7
   )
   @Redirect(
      method = {"renderPumpkin$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/TextureManager;bind$v1_16_1(Lnet/minecraft/resources/Identifier;)V"
      )}
   )
   public void apollo$renderPumpkin$texture(TextureManager var1, Identifier var2) {
      var1.bind$v1_16_1(this.apollo$vignetteResource != null ? this.apollo$vignetteResource : var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 7
   )
   @ModifyConstant(
      method = {"renderPumpkin$v1_16_1"},
      constant = {@Constant(
         floatValue = 1.0F,
         ordinal = 3
      )}
   )
   public float apollo$renderPumpkin$opacity(float var1) {
      return this.apollo$vignetteOpacity != -1.0F ? this.apollo$vignetteOpacity : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Redirect(
      method = {"renderPlayerHealth$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/LevelData;isHardcore()Z"
      )}
   )
   private boolean lunar$useHardcoreHearts$v1_16_1(LevelData var1) {
      return var1.isHardcore()
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCOROICIIHIHHHRIHIRIHHCRRRCOC()
            .HCIOICHIHRIIHCOHCORRHCROCICOIC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 38
   )
   @Redirect(
      method = {"renderHearts$v1_17_0", "renderHearts$v1_20_0", "extractHearts$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/LevelData;isHardcore()Z"
      )}
   )
   private boolean lunar$useHardcoreHearts$v1_17_0(LevelData var1) {
      return var1.isHardcore()
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCOROICIIHIHHHRIHIRIHHCRRRCOC()
            .HCIOICHIHRIIHCOHCORRHCROCICOIC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Inject(
      method = {"renderExperienceBar$v1_16_1", "renderExperienceBar$v1_20_0", "renderExperienceLevel$v1_20_5", "renderExperienceLevel$v1_21_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancelRenderExperienceBar(CallbackInfo var1) {
      if (IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @ModifyExpressionValue(
      method = {"renderExperienceBar$v1_16_1", "renderExperienceBar$v1_20_0", "renderExperienceLevel$v1_20_5", "renderExperienceLevel$v1_21_0"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=8453920"}
      )}
   )
   private int lunar$xpLevelTextColor$v1_16_1(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .IIHHCRCCHOIORICCOIICCRHOHCHRRR(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;renderDebug$v1_16_1:Z",
         opcode = 180,
         ordinal = 0
      )},
      require = 1
   )
   public void lunar$renderGameOverlay$v1_16_1(PoseStack var1, float var2, CallbackInfo var3) {
      this.lunar$fireEvent2D(null, var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 18
   )
   @Inject(
      method = {"render$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;F)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;renderDebug$v1_16_1:Z",
         opcode = 180,
         ordinal = 0
      )},
      require = 1
   )
   public void lunar$renderGameOverlay$v1_20_0(GuiGraphics var1, float var2, CallbackInfo var3) {
      this.lunar$fireEvent2D(var1, var1.pose$v1_20_0(), var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   @Inject(
      method = {"render$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/DebugScreenOverlay;showDebugScreen$v1_20_2()Z",
         ordinal = 0
      )},
      require = 1
   )
   public void lunar$renderGameOverlay$v1_20_2(GuiGraphics var1, float var2, CallbackInfo var3) {
      this.lunar$fireEvent2D(var1, var1.pose$v1_20_0(), var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 29
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/client/Minecraft;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$renderGameOverlay$v1_20_5(Minecraft var1, CallbackInfo var2) {
      LayeredDraw var3 = new LayeredDraw()
         .add(
            (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)(var1x, var2x) -> this.lunar$fireEvent2D(
                  var1x, var1x.pose$v1_20_0(), var2x
               )
         );
      byte var4 = 2;
      this.layers$v1_20_5
         .layers
         .add(
            var4,
            (var2x, var3x) -> {
               if (!var1.options.hideGui$v1_16_1 || var1.screen$v1_16_1 != null) {
                  boolean var4x = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 26;
                  if (var4x) {
                     RenderSystem.getModelViewStack$v1_20_5().pushMatrix();
                     RenderSystem.getModelViewStack$v1_20_5().translate(0.0F, 0.0F, 1600.0F);
                  }

                  try {
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
                        var3.render$v1_21_0(var2x, DefaultValue.newInstance(var3x));
                     } else {
                        var3.render$v1_20_5(var2x, var3x);
                     }
                  } finally {
                     if (var4x) {
                        RenderSystem.getModelViewStack$v1_20_5().popMatrix();
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                           .CIRICHOIRHOIHICCHOHCRIOHORROOH()
                           .IHRCCHCOHHOIIIIHRICHOHHHCRIHRI();
                     }
                  }
               }
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Inject(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderSleepOverlay$v1_21_0(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$renderGameOverlay$v1_21_6(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      if (!this.minecraft.options.hideGui$v1_16_1 || this.minecraft.screen$v1_16_1 != null) {
         Profiler.get().push("event2d");
         var1.nextStratum$v1_21_6();
         PoseStack var4 = (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack();
         var4.pushPose();
         this.lunar$fireEvent2D(var1, var4, var2.getGameTimeDeltaPartialTick(true));
         var4.popPose();
         Profiler.get().pop();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;extractSleepOverlay$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$renderGameOverlay$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (!this.minecraft.options.hideGui$v1_16_1 || this.minecraft.screen$v1_16_1 != null) {
         IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2.getGameTimeDeltaPartialTick(true));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Unique
   public void lunar$fireEvent2D(GuiGraphics var1, PoseStack var2, float var3) {
      CORIOICICHCORORHHHORRIROHHHIOI var4 = new CORIOICICHCORORHHHORRIROHHHIOI(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance()
      );
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5;
      if (var1 != null && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 17 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
         var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1.bufferSource$v1_20_0;
      } else {
         var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderBuffers().bridge$bufferSource();
      }

      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
         )
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5)
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .ORHIICHHOORORCHROCCICIIICCRHHI(var3)
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      Object var7;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
         var7 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
            var6
         );
      } else {
         var7 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
         );
      }

      boolean var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$showDebugInfo()
         : Minecraft.getInstance().options.renderDebug$v1_16_1;
      if (!var8) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var6,
                     var7,
                     new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var4.IRIOOCIIOOCHCORCROCHHHRRHCIOCO(), var4.OIIRRHCIOIOOIICHRRRRHIRRCHRRCC()
                     )
                  )
            );
      }

      var6.push();
      float var9 = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.getScale();
      var6.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var9, var9);
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var6,
                  var7,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     var4.IRIOOCIIOOCHCORCROCHHHRRHCIOCO() / (double)var9, var4.OIIRRHCIOIOOIICHRRRRHIRRCHRRCC() / (double)var9
                  )
               )
         );
      var6.pop();
      var5.bridge$endBatch();
      var6.OROIHROHIRIOOOCCICOOOICHRCOCHI(1.0F, 1.0F, 1.0F, 1.0F);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"render$v1_16_1", "render$v1_20_0", "render$v1_21_0", "extractRenderState$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindHideGUI(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isHideGui()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderHotbar$v1_16_1", "renderHotbar$v1_20_0", "renderItemHotbar$v1_20_5", "renderItemHotbar$v1_21_0", "extractItemHotbar$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$beginHotbarTint(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var2.OOIOOOIROOIRCORIHHRRRHROHHIRHI()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIHRCRHRRIOHOCICRICOCCRIROCCI(
            var2.IHHCHHCOHHOIHOHOCRCHRRHOOHHOIR()
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderHotbar$v1_16_1", "renderHotbar$v1_20_0", "renderItemHotbar$v1_20_5", "renderItemHotbar$v1_21_0", "extractItemHotbar$v26_1"},
      at = {@At("RETURN")}
   )
   private void lunar$endHotbarTint(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHIIRIIHHRIRRCROICCOIOOOIIRIIC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderSlot$v1_16_1", "renderSlot$v1_17_0", "renderSlot$v1_19_4", "renderSlot$v1_20_0", "renderSlot$v1_21_0", "extractSlot$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$stopHotbarTint(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OIHHOROOHICCRIHHICHOIOOICCOCRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderSlot$v1_16_1", "renderSlot$v1_17_0", "renderSlot$v1_19_4", "renderSlot$v1_20_0", "renderSlot$v1_21_0", "extractSlot$v26_1"},
      at = {@At("RETURN")}
   )
   private void lunar$resumeHotbarTint(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIROIHCIRIOHCRRRCCOHRRCIRORHR();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @Inject(
      method = {"render$v1_21_0", "extractRenderState$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideHudForPanorama(CallbackInfo var1) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH.COICOIRRRHOHCRCRRCORCCRIIICCRO()
         )
       {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"renderHotbar$v1_16_1", "renderHotbar$v1_20_0"},
      at = {@At("HEAD")}
   )
   private void lunar$onRenderHotbar(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
         RenderSystem.enableTexture$v1_16_1();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapMethod(
      method = {"renderHotbar$v1_16_1"}
   )
   private void lunar$onRenderHotbar$v1_16_1(float var1, PoseStack var2, Operation<Void> var3) {
      if (this.lunar$hotbarHidden()) {
         var3.call(new Object[]{var1, var2});
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IORORCHRIOCCIHOIOORIOOCOOICICI()
            .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
         this.lunar$moveHotbar(
            var4,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2,
            this.screenWidth$v1_16_1,
            this.screenHeight$v1_16_1,
            () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
                     var3xx -> {
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var4xx = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                           OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                              .ORHIICHHOORORCHROCCICIIICCRHHI(
                                 com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                              )
                              .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                                 com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                                    .bridge$getRenderBuffers()
                                    .bridge$bufferSource()
                              )
                              .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                 (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
                              )
                              .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
                        );
                        int var5 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                           this.screenWidth$v1_16_1
                        );
                        int var6 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                           this.screenHeight$v1_16_1
                        );
                        return var3xx.wrapEvents(
                           () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                                 var4xx, var5, var6, var4
                              ),
                           () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                 var4xx, var5, var6, var4
                              )
                        );
                     },
                     () -> {
                        if (!this.lunar$isHotbarModified(var4)) {
                           var3.call(new Object[]{var1, var2});
                        }
                     }
                  )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Inject(
      method = {"renderHotbar$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;defaultBlendFunc$v1_16_1()V",
         shift = Shift.AFTER
      )}
   )
   @Dynamic
   private void lunar$renderHotbarBeforeItems$v1_16_1(float var1, PoseStack var2, CallbackInfo var3) {
      this.lunar$renderHotbarBeforeItems(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @Inject(
      method = {"renderHotbar$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$renderHotbarBeforeItems$v1_19_4(float var1, PoseStack var2, CallbackInfo var3) {
      this.lunar$renderHotbarBeforeItems(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Unique
   private void lunar$renderHotbarBeforeItems(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> {
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(var1)
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var3 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var2
               );
               int var4 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                  this.screenWidth$v1_16_1
               );
               int var5 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                  this.screenHeight$v1_16_1
               );
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var3,
                  var4,
                  var5,
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IORORCHRIOCCIHOIOORIOOCOOICICI()
                     .RHIHOCOROCOHIOOICOOOHIORHRHOOI()
               );
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @WrapMethod(
      method = {"renderHotbar$v1_20_0"}
   )
   private void lunar$onRenderHotbar$v1_20_0(float var1, GuiGraphics var2, Operation<Void> var3) {
      if (this.lunar$hotbarHidden()) {
         var3.call(new Object[]{var1, var2});
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IORORCHRIOCCIHOIOORIOOCOOICICI()
            .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
         this.lunar$moveHotbar(
            var4,
            ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2).bridge$getPoseStack(),
            var2.guiWidth(),
            var2.guiHeight(),
            () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
                     var2xx -> {
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var3xx = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                           OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                              .ORHIICHHOORORCHROCCICIIICCRHHI(
                                 com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                              )
                              .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
                              .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                                 (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var2.bufferSource$v1_20_0
                              )
                              .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                 (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2.pose$v1_20_0
                              )
                              .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
                        );
                        int var4xx = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                           var2.guiWidth()
                        );
                        int var5 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                           var2.guiHeight()
                        );
                        return var2xx.wrapEvents(
                           () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                                 var3xx, var4xx, var5, var4
                              ),
                           () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                 var3xx, var4xx, var5, var4
                              )
                        );
                     },
                     () -> {
                        if (!this.lunar$isHotbarModified(var4)) {
                           var3.call(new Object[]{var1, var2});
                        }
                     }
                  )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @Inject(
      method = {"renderHotbar$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$renderHotbarBeforeItems$v1_20_0(float var1, GuiGraphics var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> {
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1x = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var2.bufferSource$v1_20_0
                  )
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2.pose$v1_20_0
                  )
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var2x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var1x
               );
               int var3x = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                  var2.guiWidth()
               );
               int var4 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                  var2.guiHeight()
               );
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var2x,
                  var3x,
                  var4,
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IORORCHRIOCCIHOIOORIOOCOOICICI()
                     .RHIHOCOROCOHIOOICOOOHIORHRHOOI()
               );
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @WrapMethod(
      method = {"renderItemHotbar$v1_20_5"}
   )
   private void lunar$onRenderHotbar$v1_20_5(GuiGraphics var1, float var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      this.lunar$moveHotbar(
         var4,
         ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(),
         var1.guiWidth(),
         var1.guiHeight(),
         () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
                  var2xx -> {
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var3xx = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                        OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                           .ORHIICHHOORORCHROCCICIIICCRHHI(
                              com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                           )
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.bufferSource$v1_20_0
                           )
                           .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                              (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose$v1_20_0
                           )
                           .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
                     );
                     int var4xx = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                        var1.guiWidth()
                     );
                     int var5 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                        var1.guiHeight()
                     );
                     return var2xx.wrapEvents(
                        () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                              var3xx, var4xx, var5, var4
                           ),
                        () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                              var3xx, var4xx, var5, var4
                           )
                     );
                  },
                  () -> {
                     if (!this.lunar$isHotbarModified(var4)) {
                        var3.call(new Object[]{var1, var2});
                     }
                  }
               )
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderItemHotbar$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;disableBlend$v1_16_1()V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$renderHotBarBeforeItems$v1_20_5(GuiGraphics var1, float var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> {
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1x = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.bufferSource$v1_20_0
                  )
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose$v1_20_0
                  )
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var2x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var1x
               );
               int var3x = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                  var1.guiWidth()
               );
               int var4 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                  var1.guiHeight()
               );
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var2x,
                  var3x,
                  var4,
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IORORCHRIOCCIHOIOORIOOCOOICICI()
                     .RHIHOCOROCOHIOOICOOOHIORHRHOOI()
               );
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @WrapMethod(
      method = {"renderItemHotbar$v1_21_0"}
   )
   private void lunar$onRenderHotbar$v1_21_0(GuiGraphics var1, DeltaTracker var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      this.lunar$moveHotbar(
         var4,
         ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(),
         var1.guiWidth(),
         var1.guiHeight(),
         () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
                  var2xx -> {
                     Object var3xx;
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                        var3xx = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                           (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
                        );
                     } else {
                        var3xx = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                           OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                              .ORHIICHHOORORCHROCCICIIICCRHHI(
                                 com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                              )
                              .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
                              .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                                 (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.bufferSource$v1_20_0
                              )
                              .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                 (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose$v1_20_0
                              )
                              .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
                        );
                     }

                     int var4xx = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                        var1.guiWidth()
                     );
                     int var5 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                        var1.guiHeight()
                     );
                     return var2xx.wrapEvents(
                        () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                              var3xx, var4xx, var5, var4
                           ),
                        () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                              var3xx, var4xx, var5, var4
                           )
                     );
                  },
                  () -> {
                     if (!this.lunar$isHotbarModified(var4)) {
                        var3.call(new Object[]{var1, var2});
                     }
                  }
               )
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapMethod(
      method = {"extractItemHotbar$v26_1"}
   )
   private void lunar$onRenderHotbar$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      this.lunar$moveHotbar(
         var4,
         ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(),
         var1.guiWidth(),
         var1.guiHeight(),
         () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
                  var2xx -> {
                     Object var3xx;
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                        var3xx = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                           (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
                        );
                     } else {
                        var3xx = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                           OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                              .ORHIICHHOORORCHROCCICIIICCRHHI(
                                 com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                              )
                              .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
                              .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                                 com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                                    .bridge$getRenderBuffers()
                                    .bridge$bufferSource()
                              )
                              .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                 (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose()
                              )
                              .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
                        );
                     }

                     int var4xx = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                        var1.guiWidth()
                     );
                     int var5 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                        var1.guiHeight()
                     );
                     return var2xx.wrapEvents(
                        () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                              var3xx, var4xx, var5, var4
                           ),
                        () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                              var3xx, var4xx, var5, var4
                           )
                     );
                  },
                  () -> {
                     if (!this.lunar$isHotbarModified(var4)) {
                        var3.call(new Object[]{var1, var2});
                     }
                  }
               )
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @WrapOperation(
      method = {"renderHotbarAndDecorations$v1_20_5", "renderHotbarAndDecorations$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/spectator/SpectatorGui;renderHotbar$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;)V"
      )}
   )
   private void lunar$moveSpectatorHotbar$v1_20_5(SpectatorGui var1, GuiGraphics var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      this.lunar$moveHotbar(
         var4, ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2).bridge$getPoseStack(), var2.guiWidth(), var2.guiHeight(), () -> var3.call(new Object[]{var1, var2})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractHotbarAndDecorations$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/spectator/SpectatorGui;extractHotbar$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V"
      )}
   )
   private void lunar$moveSpectatorHotbar$v26_1(SpectatorGui var1, GuiGraphicsExtractor var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      this.lunar$moveHotbar(
         var4, ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2).bridge$getPoseStack(), var2.guiWidth(), var2.guiHeight(), () -> var3.call(new Object[]{var1, var2})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderHotbar$v1_16_1", "renderHotbar$v1_20_0", "renderJumpMeter$v1_16_1", "renderJumpMeter$v1_19_3", "renderJumpMeter$v1_20_0", "renderExperienceBar$v1_16_1", "renderExperienceBar$v1_20_0", "renderSelectedItemName$v1_16_1", "renderSelectedItemName$v1_20_0", "extractSelectedItemName$v26_1", "renderVehicleHealth$v1_16_1", "renderVehicleHealth$v1_20_0", "extractVehicleHealth$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindDisableHotbar(CallbackInfo var1) {
      if (this.lunar$hotbarHidden()) {
         var1.cancel();
      }
   }

   @Unique
   private boolean lunar$hotbarHidden() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().CCIRHRRHRCRRCCOIORORCRHHIOHCHH());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderSelectedItemName$v1_16_1", "renderSelectedItemName$v1_20_0", "extractSelectedItemName$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideHeldItemTooltip(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      if (var2.isEnabled() && var2.OHOIHIRHHCHCCOCICORORCHIIHRHIC()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderPlayerHealth$v1_16_1", "renderPlayerHealth$v1_20_0", "extractPlayerHealth$v26_1", "renderVehicleHealth$v1_16_1", "renderVehicleHealth$v1_20_0", "extractVehicleHealth$v26_1", "renderJumpMeter$v1_16_1", "renderJumpMeter$v1_19_3", "renderJumpMeter$v1_20_0", "renderExperienceBar$v1_16_1", "renderExperienceBar$v1_20_0", "renderExperienceLevel$v1_20_5", "renderExperienceLevel$v1_21_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideStatusBars(CallbackInfo var1) {
      if (this.lunar$statusBarsHidden()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"nextContextualInfoState$v1_21_6", "renderHotbarAndDecorations$v1_21_0", "extractHotbarAndDecorations$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;hasExperience()Z"
      )}
   )
   private boolean lunar$hideExperienceBar$v1_21_6(boolean var1) {
      return var1 && !this.lunar$statusBarsHidden();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"nextContextualInfoState$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;jumpableVehicle$v1_19_3()Lnet/minecraft/world/entity/PlayerRideableJumping;"
      )}
   )
   @Nullable
   private PlayerRideableJumping lunar$hideJumpMeter$v1_21_6(@Nullable PlayerRideableJumping var1) {
      return this.lunar$statusBarsHidden() ? null : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"nextContextualInfoState$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;willPrioritizeExperienceInfo$v1_21_6()Z"
      )}
   )
   private boolean lunar$keepLocatorBar$v1_21_6(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      return var1 && (!var2.isEnabled() || !var2.HRHIROICHIHCIRIHRICRIICRRCOHIR());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"nextContextualInfoState$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/waypoints/ClientWaypointManager;hasWaypoints()Z"
      )}
   )
   private boolean lunar$detachLocatorBar$v1_21_6(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      return var1 && (!var2.isEnabled() || !var2.HRIIHIOOOHOIHOCHCIHCOOICIOICRC() && !var2.ROCCRROORHHIOHOICCRRRHROHORHRO());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @Inject(
      method = {"renderHotbarAndDecorations$v1_21_0", "extractHotbarAndDecorations$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$startLocatorBarFrame$v1_21_6(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var2.isEnabled()) {
         var2.OHIICCIRRHHIHIROIHHRROOCOIIIIC().HHIRROROORCCOCRCRIRCICOOOCRRHR();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapOperation(
      method = {"renderHotbarAndDecorations$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/contextualbar/ContextualBarRenderer;render$v1_21_6(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   private void lunar$renderLocatorBarOutsideCache$v1_21_6(ContextualBarRenderer var1, GuiGraphics var2, DeltaTracker var3, Operation<Void> var4) {
      if (!(var1 instanceof LocatorBarRenderer)
         || !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCIIOIIIRHRICOHCRICCRRHICHORRI(
            var3x -> this.lunar$scaleHotbar(
                  var3x.bridge$getPoseStack(),
                  () -> com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var3x, () -> var1.render$v1_21_6((GuiGraphics)var3x, var3)
                     )
               )
         )) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractHotbarAndDecorations$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/contextualbar/ContextualBarRenderer;extractRenderState$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   private void lunar$extractLocatorBarOutsideCache$v26_1(ContextualBarRenderer var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation<Void> var4) {
      if (!(var1 instanceof LocatorBarRenderer)
         || !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCIIOIIIRHRICOHCRICCRRHICHORRI(
            var3x -> this.lunar$scaleHotbar(
                  var3x.bridge$getPoseStack(),
                  () -> com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var3x, () -> var1.extractRenderState$v26_1((GuiGraphicsExtractor)var3x, var3)
                     )
               )
         )) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @Inject(
      method = {"renderArmor$v1_20_5", "extractArmor$v26_1"},
      at = {@At("HEAD")}
   )
   private static void lunar$recordArmorRow$v1_21_6(
      CallbackInfo var0, @Local(argsOnly = true) Player var1, @Local(argsOnly = true,ordinal = 1) int var2, @Local(argsOnly = true,ordinal = 2) int var3
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var4.isEnabled()) {
         int var5 = var1.getArmorValue() > 0 ? 10 : 0;
         var4.OHIICCIRRHHIHIROIHHRROOCOIIIIC().OCRHIORICCRCHRIRHRRHCRCIRRHOCI((var2 - 1) * var3 + var5);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"renderAirBubbles$v1_21_2", "extractAirBubbles$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;getAirBubbleYLine$v1_21_2(II)I"
      )}
   )
   private int lunar$recordAirRow$v1_21_6(int var1, @Local(argsOnly = true,ordinal = 1) int var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var3.isEnabled()) {
         var3.OHIICCIRRHHIHIROIHHRROOCOIIIIC().OCRHIORICCRCHRIRHRRHCRCIRRHOCI(var2 + 10 - var1);
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"renderVehicleHealth$v1_20_0", "extractVehicleHealth$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;getVehicleMaxHearts$v1_16_1(Lnet/minecraft/world/entity/LivingEntity;)I"
      )}
   )
   private int lunar$recordMountRows$v1_21_6(int var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var2.isEnabled() && var1 > 0) {
         var2.OHIICCIRRHHIHIROIHHRROOCOIIIIC().OCRHIORICCRCHRIRHRRHCRCIRRHOCI((var1 + 9) / 10 * 10 - 10);
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @ModifyExpressionValue(
      method = {"renderSelectedItemName$v1_16_1", "renderSelectedItemName$v1_20_0", "renderSelectedItemName(Lnet/minecraft/client/gui/GuiGraphics;I)V", "extractSelectedItemName$v26_1"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=59"}
      )}
   )
   private int lunar$offsetHeldItemTooltip(int var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      boolean var3 = this.minecraft.gameMode.canHurtPlayer();
      int var4 = var1;
      if (var2.isEnabled()) {
         var4 = var1 + var2.RICOHRRRCCRHCHIIHCROHRHIHROOIH(var3);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .ICROOIRHORICRRHOOROIHHCCHIROOH();
         if (var5.isEnabled()) {
            var4 = Math.max(var4, var5.OHIICCIRRHHIHIROIHHRROOCOIIIIC().HOHCIIORCRCOOHROHHCICROHIIIHIR(var3));
         }
      }

      return var4;
   }

   @Unique
   private boolean lunar$statusBarsHidden() {
      IIHCRRRORCCHCOCRHOIHICRHROHRHO var1 = (IIHCRRRORCCHCOCRHOIHICRHROHRHO)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(IIHCRRRORCCHCOCRHOIHICRHROHRHO.class, IIHCRRRORCCHCOCRHOIHICRHROHRHO::new);
      return var1 != null && var1.isCancelled();
   }

   @Unique
   private void lunar$moveHotbar(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var2,
      int var3,
      int var4,
      Runnable var5
   ) {
      if (!var1.isEnabled()) {
         var5.run();
      } else {
         float var6 = var1.HCOOROHOIIOIHHCIIHCICROROOOHRH((float)var3);
         float var7 = var1.CIRIRCIOOHOHICRRRICRHOORIRICRR((float)var4);
         if (var6 == 0.0F && var7 == 0.0F) {
            var5.run();
         } else {
            var2.bridge$pushPose();
            var2.bridge$translate((double)var6, (double)var7, 0.0);

            try {
               var5.run();
            } finally {
               var2.bridge$popPose();
            }
         }
      }
   }

   @Unique
   private boolean lunar$isHotbarModified(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      return var1.isEnabled() && var1.OOOHHHIHROHIIHHHHHIIHORHOHHHIH();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderEffects$v1_16_1", "renderEffects$v1_20_0", "renderEffects$v1_20_5", "renderEffects$v1_21_0", "extractEffects$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindDisablePotionEffects(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().HCCCHOCCHRIRHRCRIRIRRRCRHCRHII())) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 16
   )
   @WrapWithCondition(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;drawShadow$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/network/chat/Component;FFI)I"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=overlayMessage"}
         )
      )}
   )
   private boolean lunar$rewindDisableOverlayMessage$v1_16_5(Font var1, PoseStack var2, Component var3, float var4, float var5, int var6) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().IIIRHROHICCRCROIHIIICHRRIICROO());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @WrapWithCondition(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString$v1_20_0(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)I"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=overlayMessage"}
         )
      )}
   )
   @Dynamic
   private boolean lunar$rewindDisableOverlayMessage$v1_20_0(GuiGraphics var1, Font var2, Component var3, int var4, int var5, int var6) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().IIIRHROHICCRCROIHIIICHRRIICROO());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 38
   )
   @Inject(
      method = {"renderOverlayMessage$v1_20_5", "renderOverlayMessage$v1_21_0", "extractOverlayMessage$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindDisableOverlayMessage$v1_20_5(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().IIIRHROHICCRCROIHIIICHRRIICROO())) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"renderVignette$v1_16_1", "renderVignette$v1_19_4", "renderVignette$v1_20_0", "extractVignette$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindDisableVignette(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().OIIRORICIICCOOROIOHROIROHHRIII())) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Inject(
      method = {"renderItemHotbar$v1_21_0"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=1"},
         ordinal = 2
      )}
   )
   private void lunar$renderHotBarBeforeItems$v1_21(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> {
               Object var1x;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                  var1x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
                  );
               } else {
                  OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2x = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                     .ORHIICHHOORORCHROCCICIIICCRHHI(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                     )
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.bufferSource$v1_20_0
                     )
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose$v1_20_0
                     )
                     .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                  var1x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var2x
                  );
               }

               int var4 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                  var1.guiWidth()
               );
               int var3x = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                  var1.guiHeight()
               );
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1x,
                  var4,
                  var3x,
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IORORCHRIOCCIHOIOORIOOCOOICICI()
                     .RHIHOCOROCOHIOOICOOOHIORHRHOOI()
               );
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @ModifyVariable(
      method = {"renderPlayerHealth$v1_16_1", "renderPlayerHealth$v1_20_0"},
      at = {@At(
         value = "STORE",
         ordinal = 0
      )},
      ordinal = 0
   )
   private boolean lunar$renderPlayerStats(boolean var1, @Local(ordinal = 0) int var2) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .CCIHOCHIHRIICIOCORRCHCCCOCIRCI()
            .IRHHIRCHRORCHCOIOHHRCIHHOOCHRI()
         ? var1
         : var1 && var2 < this.displayHealth$v1_16_1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @ModifyVariable(
      method = {"extractPlayerHealth$v26_1"},
      at = {@At(
         value = "STORE",
         ordinal = 0
      )},
      ordinal = 0
   )
   private boolean lunar$extractPlayerHealth(boolean var1, @Local(ordinal = 0) int var2) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .CCIHOCHIHRIICIOCORRCHCCCOCIRCI()
            .IRHHIRCHRORCHCOIOHHRCIHHOOCHRI()
         ? var1
         : var1 && var2 < this.displayHealth$v1_16_1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @ModifyVariable(
      method = {"renderPlayerHealth$v1_16_1", "renderPlayerHealth$v1_20_0"},
      at = {@At(
         value = "STORE",
         ordinal = 0
      )},
      ordinal = 1
   )
   private int lunar$renderPlayerStats(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .CCIHOCHIHRIICIOCORRCHCCCOCIRCI()
            .IRHHIRCHRORCHCOIOHHRCIHHOOCHRI()
         ? 0
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @ModifyVariable(
      method = {"extractPlayerHealth$v26_1"},
      at = {@At(
         value = "STORE",
         ordinal = 0
      )},
      ordinal = 1
   )
   private int lunar$extractPlayerHealth(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .CCIHOCHIHRIICIOCORRCHCCCOCIRCI()
            .IRHHIRCHRORCHCOIOHHRCIHHOOCHRI()
         ? 0
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractItemHotbar$v26_1"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=1"},
         ordinal = 2
      )}
   )
   private void lunar$renderHotBarBeforeItems$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> {
               Object var1x;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                  var1x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
                  );
               } else {
                  OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2x = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                     .ORHIICHHOORORCHROCCICIIICCRHHI(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                     )
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                           .bridge$getRenderBuffers()
                           .bridge$bufferSource()
                     )
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose()
                     )
                     .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                  var1x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var2x
                  );
               }

               int var4 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                  var1.guiWidth()
               );
               int var3x = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                  var1.guiHeight()
               );
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1x,
                  var4,
                  var3x,
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IORORCHRIOCCIHOIOORIOOCOOICICI()
                     .RHIHOCOROCOHIOOICOOOHIORHRHOOI()
               );
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Redirect(
      method = {"extractRenderState$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   private void lunar$renderGui$v26_2(Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3) {
      this.minecraft.gameRenderer.gameRenderState$v26_1.guiRenderState.isHudHidden$v26_2 = var1.isHidden();
      if (this.minecraft.gui.screen$v26_2 instanceof LevelLoadingScreen) {
         var1.extractRenderState(var2, var3);
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH.IIORCRCOIOOCCOHHOOIHOOOROOCHRH(
            () -> this.lunar$renderGui(
                  var1, (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2, var3, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2).bridge$getPoseStack()
               )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private void lunar$renderGui(Hud var1, @Nullable CIORRIHHOHCOOOHRIIRORCORIIOIRH var2, @Nullable Object var3, PoseStack var4) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isHideGui()) {
         if (var2 == null) {
            throw new IllegalStateException("GuiGraphics is null");
         } else if (var3 == null) {
            throw new IllegalStateException("DeltaTracker is null");
         } else {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OORRICCORHIIIRHHRHIIHCOORRIOHI(
               true
            );
            CORIOICICHCORORHHHORRIROHHHIOI var5 = new CORIOICICHCORORHHHORRIROHHHIOI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance()
            );
            com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
               var5
            );
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
               .bridge$getRenderBuffers()
               .bridge$bufferSource();
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR var7 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2)
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6)
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var8 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               var2
            );
            var7.HHCHHCCIOIORHOOHIHRRHOCOOIHOOO();
            if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI() && !var1.isHidden()) {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)var1)
                  .bridge$extractCameraOverlays((GuiGraphicsExtractor)var2, (DeltaTracker)var3);
            }

            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2, var2x -> var1.extractRenderState((GuiGraphicsExtractor)var2x, (DeltaTracker)var3)
            );
            if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI()) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var2
               );
               if (!var1.isHidden()) {
                  com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .OCCIROIIRHHCICOOOIIHROHIHRCICI()
                     .CIRCRIROCCCOORROOHCCCOIOCOICII();
                  boolean var10 = var9 == null || var9.IRHIRORHRRROIIICRHIRRHHIOOIORI().HOIHCRRIOIHIHIHIOHIIHCCRHCROOH();
                  var7.HHCHHCCIOIORHOOHIHRRHOCOOIHOOO();
                  if (var10) {
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                        .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                        .RROROCHORHHRROIROIHRRCOOHCHCCR()
                        .isEnabled()) {
                        this.lunar$renderAttackIndicator(var2);
                        if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.isVisible()
                           )
                         {
                           OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                              .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                              .RROROCHORHHRROIROIHRRCOOHCHCCR()
                              .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                 new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                                    var7,
                                    var8,
                                    new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                                       var5.IRIOOCIIOOCHCORCROCHHHRRHCIOCO(), var5.OIIRRHCIOIOOIICHRRRRHIRRCHRRCC()
                                    )
                                 )
                              );
                        }
                     } else {
                        ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)var1)
                           .bridge$extractCrosshair((GuiGraphicsExtractor)var2, (DeltaTracker)var3);
                     }
                  }
               }

               if (!var1.isHidden()
                  && com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOICICHRCRCCRORRRHIRCRCCIICCCH()) {
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)var1)
                     .bridge$extractChat((GuiGraphicsExtractor)var2, (DeltaTracker)var3);
               }

               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCHCIRIHRCIORCCICROORRCCRORRCC(
                  var2x -> ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)var1)
                        .bridge$extractSubtitleOverlay((GuiGraphicsExtractor)var2, var2x)
               );
            }

            var7.ROIRHOOICOHCIRRHCIICRCRRCCOORR();
            if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI()
               && (!var1.isHidden() || this.minecraft.gui.screen$v26_2 != null)) {
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var5,
                  var7,
                  var8,
                  com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.getScale()
               );
            }

            var6.bridge$endBatch();
            var7.OROIHROHIRIOOOCCICOOOICHRCOCHI(1.0F, 1.0F, 1.0F, 1.0F);
            var7.ICHCCRIOOHIIOCROICHOOHRIHRRRHR();
            var7.ROIRHOOICOHCIRRHCIICRCRRCCOORR();
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OORRICCORHIIIRHHRHIIHCOORRIOHI(
               false
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private void lunar$renderAttackIndicator(@Nullable CIORRIHHOHCOOOHRIIRORCORIIOIRH var1) {
      if (var1 == null) {
         throw new IllegalStateException("GuiGraphics is null");
      } else if (this.minecraft.options.attackIndicator$v1_19_pre.get() == AttackIndicatorStatus.CROSSHAIR) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getThirdPersonView() == 0
            || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .RROROCHORHHRROIROIHRRCOOHCHCCR()
               .IHRHICRICCIIORCRHRRORRCOOCORRH()
               .get()) {
            if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .COORRRHHORCOOCIIOIHHIHOCCHICOH()
               .OICOHIRCRIHRROICCOIIHRRIOOOHRI()) {
               if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.isVisible()
                  )
                {
                  float var2 = this.minecraft.player.getAttackStrengthScale(0.0F);
                  boolean var3 = false;
                  if (this.minecraft.crosshairPickEntity instanceof LivingEntity && var2 >= 1.0F) {
                     var3 = this.minecraft.player.getCurrentItemAttackStrengthDelay() > 5.0F;
                     var3 &= this.minecraft.crosshairPickEntity.isAlive();
                  }

                  int var4 = var1.bridge$guiHeight() / 2 - 7 + 16;
                  int var5 = var1.bridge$guiWidth() / 2 - 8;
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                     if (var3) {
                        GuiGraphicsExtractor var6 = (GuiGraphicsExtractor)var1;
                        var6.blitSprite$v26_3(RenderPipelines.CROSSHAIR$v26_3, Hud.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE, var5, var4, 16, 16);
                     } else if (var2 < 1.0F) {
                        int var9 = (int)(var2 * 17.0F);
                        GuiGraphicsExtractor var7 = (GuiGraphicsExtractor)var1;
                        var7.blitSprite$v26_3(RenderPipelines.CROSSHAIR$v26_3, Hud.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE, var5, var4, 16, 4);
                        var7.blitSprite$v26_3(RenderPipelines.CROSSHAIR$v26_3, Hud.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE, 16, 4, 0, 0, var5, var4, var9, 4);
                     }
                  } else if (var3) {
                     GuiGraphicsExtractor var10 = (GuiGraphicsExtractor)var1;
                     var10.blitSprite$v26_1(RenderPipelines.CROSSHAIR$v1_21_5, Hud.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE, var5, var4, 16, 16);
                  } else if (var2 < 1.0F) {
                     int var11 = (int)(var2 * 17.0F);
                     GuiGraphicsExtractor var12 = (GuiGraphicsExtractor)var1;
                     var12.blitSprite$v26_1(RenderPipelines.CROSSHAIR$v1_21_5, Hud.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE, var5, var4, 16, 4);
                     var12.blitSprite$v26_1(
                        RenderPipelines.CROSSHAIR$v1_21_5, Hud.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE, 16, 4, 0, 0, var5, var4, var11, 4
                     );
                  }
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"extractRenderState$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;extractRenderStateWithTooltipAndSubtitles$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"
      )}
   )
   private void lunar$render$drawScreen$v26_2(Screen var1, GuiGraphicsExtractor var2, int var3, int var4, float var5, Operation<Void> var6) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var7 = ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
         .bridge$getPoseStack();
      int var8;
      int var9;
      if (this.lunar$inventoryGuiScale$pre(var7)) {
         var8 = (int)((float)var3 / this.lunar$inventoryScaleFactor);
         var9 = (int)((float)var4 / this.lunar$inventoryScaleFactor);
      } else {
         var8 = var3;
         var9 = var4;
      }

      Runnable var10 = () -> var6.call(new Object[]{var1, var2, var8, var9, var5});
      this.lunar$drawScreenEvents(var1, var8, var9, var5, (PoseStack)var7, (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2, var10);
      this.lunar$inventoryGuiScale$post(var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"extractRenderState$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$rewindReplaceScreen$v26_2(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var2 != null) {
         var2.IIOCIROHHOOIRIROHRORIHRCHOCCRO().HHIIRRRRHHCIRCHOOOHROOIIRIICII();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"extractRenderState$v26_2"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Gui;screen$v26_2:Lnet/minecraft/client/gui/screens/Screen;"
      )}
   )
   private void lunar$rewindRestoreScreen$v26_2(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var2 != null) {
         var2.IIOCIROHHOOIRIROHRORIHRCHOCCRO().RRRRCICCRHOICCIOCOICOCICHCCIOH();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private void lunar$drawScreenEvents(
      Screen var1, int var2, int var3, float var4, PoseStack var5, @Nullable CIORRIHHOHCOOOHRIIRORCORIIOIRH var6, Runnable var7
   ) {
      try {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
               var6x -> {
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                     .bridge$getRenderBuffers()
                     .bridge$bufferSource();
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5
                     )
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7x)
                     .ORHIICHHOORORCHROCCICIIICCRHHI(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                     );
                  if (var6 != null) {
                     var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6);
                  }

                  OOIOHIROHHHOCIRHHIIIRROOOCHOCR var9x = var8.CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var10x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     var6
                  );
                  return var6x.wrapEvents(
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                           new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                              (double)var2, (double)var3
                           ),
                           var4,
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR)var1,
                           var9x,
                           var10x
                        ),
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                           new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                              (double)var2, (double)var3
                           ),
                           var4,
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR)var1,
                           var9x,
                           var10x
                        )
                  );
               },
               var7
            );
      } catch (Throwable var15) {
         CrashReport var9 = CrashReport.forThrowable(var15, "Rendering screen");
         CrashReportCategory var10 = var9.addCategory("Screen render details");
         var10.setDetail("Screen name", () -> this.minecraft.gui.screen$v26_2.getClass().getCanonicalName());
         var10.setDetail(
            "Mouse location",
            () -> String.format(
                  Locale.ROOT, "Scaled: (%d, %d). Absolute: (%f, %f)", var2, var3, this.minecraft.mouseHandler.xpos(), this.minecraft.mouseHandler.ypos()
               )
         );
         int var11 = this.minecraft.getWindow().getGuiScale$v1_21_6();
         var10.setDetail(
            "Screen size",
            () -> String.format(
                  Locale.ROOT,
                  "Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %i",
                  this.minecraft.getWindow().getGuiScaledWidth(),
                  this.minecraft.getWindow().getGuiScaledHeight(),
                  this.minecraft.getWindow().getWidth(),
                  this.minecraft.getWindow().getHeight(),
                  var11
               )
         );
         throw new ReportedException(var9);
      } finally {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIOOHHRRHORIORCORRHRHOCRIIHCC();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"extractRenderState$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Overlay;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"
      )}
   )
   private void lunar$rewindForceRenderScreen$overlay$v26_2(Overlay var1, GuiGraphicsExtractor var2, int var3, int var4, float var5, Operation<Void> var6) {
      var6.call(new Object[]{var1, var2, var3, var4, var5});
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var7 != null && this.minecraft.gui.screen$v26_2 != null) {
         this.minecraft.gui.screen$v26_2.extractRenderStateWithTooltipAndSubtitles$v26_1(var2, var3, var4, var5);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 38
   )
   @WrapWithCondition(
      method = {"onDisconnected$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;clearMessages(Z)V"
      )}
   )
   private boolean lunar$preventChatClear(ChatComponent var1, boolean var2) {
      return !(Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR()
         .OOCRRRHRIIHRCOORIIICIOCIOCHICI()
         .get();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 16
   )
   @WrapMethod(
      method = {"renderHotbar$v1_16_1"}
   )
   private void lunar$scaleHotbar$v1_16_1(float var1, PoseStack var2, Operation<Void> var3) {
      this.lunar$scaleHotbarAfterRaised(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2,
         () -> var3.call(new Object[]{var1, var2})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @WrapMethod(
      method = {"renderHotbar$v1_20_0"}
   )
   private void lunar$scaleHotbar$v1_20_0(float var1, GuiGraphics var2, Operation<Void> var3) {
      this.lunar$scaleHotbarAfterRaised(((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2).bridge$getPoseStack(), () -> var3.call(new Object[]{var1, var2}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;canHurtPlayer()Z"
      )}
   )
   private void lunar$scaleHotbar$pre$v1_16_1(PoseStack var1, float var2, CallbackInfo var3) {
      this.lunar$scaleHotbar$pre(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;canHurtPlayer()Z"
      )}
   )
   @Dynamic
   private void lunar$scaleHotbar$pre$v1_20_0(GuiGraphics var1, float var2, CallbackInfo var3) {
      this.lunar$scaleHotbar$pre(((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderHotbar$v1_16_1(FLcom/mojang/blaze3d/vertex/PoseStack;)V"
      )}
   )
   private void lunar$scaleHotbar$hotbar$v1_16_1(Gui var1, float var2, PoseStack var3, Operation<Void> var4) {
      this.lunar$scaleHotbarAfterRaised(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var3,
         () -> var4.call(new Object[]{var1, var2, var3})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/spectator/SpectatorGui;renderHotbar$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)Vv"
      )}
   )
   @Dynamic
   private void lunar$scaleHotbar$spectatorHotbar$v1_16_1(SpectatorGui var1, PoseStack var2, float var3, Operation<Void> var4) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      this.lunar$scaleHotbarAfterRaised(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2,
         () -> this.lunar$moveHotbar(
               var5,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2,
               this.screenWidth$v1_16_1,
               this.screenHeight$v1_16_1,
               () -> var4.call(new Object[]{var1, var2, var3})
            )
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10,
      max = 16
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/spectator/SpectatorGui;renderHotbar$v1_18_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"
      )}
   )
   private void lunar$scaleHotbar$spectatorHotbar$v1_16_1(SpectatorGui var1, PoseStack var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      this.lunar$scaleHotbarAfterRaised(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2,
         () -> this.lunar$moveHotbar(
               var4,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2,
               this.screenWidth$v1_16_1,
               this.screenHeight$v1_16_1,
               () -> var3.call(new Object[]{var1, var2})
            )
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getSleepTimer()I",
         ordinal = 0
      )}
   )
   private void lunar$scaleHotbar$post$v1_16_1(PoseStack var1, float var2, CallbackInfo var3) {
      if (!this.minecraft.options.hideGui$v1_16_1) {
         this.lunar$scaleHotbar$post(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getSleepTimer()I",
         ordinal = 0
      )}
   )
   @Dynamic
   private void lunar$scaleHotbar$post$v1_20_0(GuiGraphics var1, float var2, CallbackInfo var3) {
      if (!this.minecraft.options.hideGui$v1_16_1) {
         this.lunar$scaleHotbar$post(((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @WrapOperation(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/spectator/SpectatorGui;renderHotbar$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;)V"
      )}
   )
   @Dynamic
   private void lunar$scaleHotbar$spectatorHotbar$v1_20_0(SpectatorGui var1, GuiGraphics var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var5 = ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
         .bridge$getPoseStack();
      this.lunar$scaleHotbarAfterRaised(
         var5, () -> this.lunar$moveHotbar(var4, var5, var2.guiWidth(), var2.guiHeight(), () -> var3.call(new Object[]{var1, var2}))
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @WrapMethod(
      method = {"renderExperienceLevel$v1_20_5"}
   )
   private void lunar$scaleHotbar$renderExperienceLevel$v1_20_5(GuiGraphics var1, float var2, Operation<Void> var3) {
      if (!this.lunar$hotbarHidden()) {
         this.lunar$scaleHotbar(((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), () -> var3.call(new Object[]{var1, var2}));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 29
   )
   @WrapMethod(
      method = {"renderExperienceLevel$v1_21_0"}
   )
   private void lunar$scaleHotbar$renderExperienceLevel$v1_21_0(GuiGraphics var1, DeltaTracker var2, Operation<Void> var3) {
      if (!this.lunar$hotbarHidden()) {
         this.lunar$scaleHotbar(((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), () -> var3.call(new Object[]{var1, var2}));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @WrapMethod(
      method = {"renderHotbarAndDecorations$v1_20_5"}
   )
   private void lunar$scaleHotbar$v1_20_5(GuiGraphics var1, float var2, Operation<Void> var3) {
      if (!this.lunar$hotbarHidden()) {
         this.lunar$scaleHotbar(((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), () -> var3.call(new Object[]{var1, var2}));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @WrapMethod(
      method = {"renderHotbarAndDecorations$v1_21_0"}
   )
   private void lunar$scaleHotbar$v1_21_0(GuiGraphics var1, DeltaTracker var2, Operation<Void> var3) {
      if (!this.lunar$hotbarHidden()) {
         this.lunar$scaleHotbar(((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), () -> var3.call(new Object[]{var1, var2}));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapMethod(
      method = {"extractHotbarAndDecorations$v26_1"}
   )
   private void lunar$scaleHotbar$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2, Operation<Void> var3) {
      if (!this.lunar$hotbarHidden()) {
         this.lunar$scaleHotbar(((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), () -> var3.call(new Object[]{var1, var2}));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @WrapMethod(
      method = {"renderSlot$v1_16_1"}
   )
   private void lunar$scaleHotbar$renderSlot$v1_16_1(int var1, int var2, float var3, Player var4, ItemStack var5, Operation<Void> var6) {
      this.lunar$applyGlobalScale(() -> var6.call(new Object[]{var1, var2, var3, var4, var5}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 15
   )
   @WrapMethod(
      method = {"renderSlot$v1_17_0"}
   )
   private void lunar$scaleHotbar$renderSlot$v1_16_1(int var1, int var2, float var3, Player var4, ItemStack var5, int var6, Operation<Void> var7) {
      this.lunar$applyGlobalScale(() -> var7.call(new Object[]{var1, var2, var3, var4, var5, var6}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Unique
   private void lunar$applyGlobalScale(Runnable var1) {
      if (this.lunar$poseStack != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = this.lunar$poseStack
            .bridge$last()
            .bridge$pose();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().OROICCIRHHRIIOCRHOIORROHCCCOCI();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 15) {
            var2.bridge$toJoml().get(this.lunar$matrixBuffer);
         } else {
            var2.bridge$toJoml().transpose().get(this.lunar$matrixBuffer);
         }

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.lunar$matrixBuffer);
      }

      var1.run();
      if (this.lunar$poseStack != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().IHIOHHHHCRCOIIROHHIICORHCOICIR();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$scaleHotbar(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      Runnable var2
   ) {
      this.lunar$scaleHotbar(var1, false, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Unique
   private void lunar$scaleHotbarAfterRaised(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      Runnable var2
   ) {
      this.lunar$scaleHotbar(var1, true, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$scaleHotbar(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      boolean var2,
      Runnable var3
   ) {
      if (this.lunar$poseStack == null) {
         this.lunar$scaleHotbar$pre(var1, var2);
      }

      var3.run();
      this.lunar$scaleHotbar$post(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$scaleHotbar$pre(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      this.lunar$scaleHotbar$pre(var1, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$scaleHotbar$pre(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      boolean var2
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC::new
         );
      float var4 = var3 == null ? 1.0F : var3.getScale();
      Window var5 = this.minecraft.window;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      float var7 = 0.0F;
      float var8 = 0.0F;
      if (var6.isEnabled()) {
         float var9 = var2 ? var4 : 1.0F;
         var7 = var6.OHOICORIHCIHIRCCHHCIRHIIICOOIH((float)Math.round((float)var5.guiScaledWidth / var4), var9);
         var8 = var6.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((float)Math.round((float)var5.guiScaledHeight / var4), var9);
      }

      if (var4 != 1.0F || var7 != 0.0F || var8 != 0.0F) {
         this.lunar$poseStack = var1;
         var1.bridge$pushPose();
         var1.bridge$scale(var4, var4, 1.0F);
         var1.bridge$translate((double)var7, (double)var8, 0.0);
         this.lunar$originalScaledWidth = var5.guiScaledWidth;
         this.lunar$originalScaledHeight = var5.guiScaledHeight;
         var5.guiScaledWidth = Math.round((float)this.lunar$originalScaledWidth / var4);
         var5.guiScaledHeight = Math.round((float)this.lunar$originalScaledHeight / var4);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
            this.screenWidth$v1_16_1 = var5.guiScaledWidth;
            this.screenHeight$v1_16_1 = var5.guiScaledHeight;
         }

         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
            new CORIOICICHCORORHHHORRIROHHHIOI(
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 ? var5.guiScale$v1_21_6 : (int)var5.guiScale$v1_16_1,
               var5.width,
               var5.height,
               (double)var5.guiScaledWidth,
               (double)var5.guiScaledHeight
            )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$scaleHotbar$post(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      if (this.lunar$poseStack == var1) {
         var1.bridge$popPose();
         Window var2 = this.minecraft.window;
         var2.guiScaledWidth = this.lunar$originalScaledWidth;
         var2.guiScaledHeight = this.lunar$originalScaledHeight;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
            this.screenWidth$v1_16_1 = var2.guiScaledWidth;
            this.screenHeight$v1_16_1 = var2.guiScaledHeight;
         }

         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
            new CORIOICICHCORORHHHORRIROHHHIOI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.minecraft
            )
         );
         this.lunar$poseStack = null;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private boolean lunar$inventoryGuiScale$pre(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR)this.screen$v26_2;
      int var3 = var2 == null ? 0 : var2.bridge$getInventoryScale();
      if (var3 <= 0) {
         this.lunar$inventoryScaleFactor = 1.0F;
         return false;
      } else {
         this.lunar$inventoryGuiScale = this.minecraft.window.getGuiScale$v1_21_6();
         this.lunar$inventoryGuiScale = (int)(
            (double)this.lunar$inventoryGuiScale.intValue()
               / com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.IRIHCIRRIRIHIOICRHCCOICOCOCOHH()
         );
         this.lunar$inventoryScaleFactor = (float)var3 / (float)this.lunar$inventoryGuiScale.intValue();
         var2.bridge$setInventoryScaleFactor(this.lunar$inventoryScaleFactor);
         this.minecraft
            .window
            .setGuiScale$v1_21_6(
               (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                  (double)var3
               )
            );
         var1.bridge$pushPose();
         var1.bridge$scale(this.lunar$inventoryScaleFactor, this.lunar$inventoryScaleFactor, 1.0F);
         this.lunar$savedScaledResolution = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.HOCRIRRHHHROHHRIORRCCIIOOHIRIO();
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
            this.lunar$buildTargetScaledResolution()
         );
         return true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private void lunar$inventoryGuiScale$post(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      if (this.lunar$inventoryGuiScale != null) {
         this.minecraft
            .window
            .setGuiScale$v1_21_6(
               (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                  (double)this.lunar$inventoryGuiScale.intValue()
               )
            );
         var1.bridge$popPose();
         this.lunar$inventoryGuiScale = null;
         this.lunar$inventoryScaleFactor = 1.0F;
         if (this.lunar$savedScaledResolution != null) {
            com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
               this.lunar$savedScaledResolution
            );
            this.lunar$savedScaledResolution = null;
         }

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR)this.screen$v26_2;
         if (var2 != null) {
            var2.bridge$setInventoryScaleFactor(1.0F);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private CORIOICICHCORORHHHORRIROHHHIOI lunar$buildTargetScaledResolution() {
      int var1 = this.minecraft.window.getGuiScale$v1_21_6();
      return new CORIOICICHCORORHHHORRIROHHHIOI(
         var1,
         this.minecraft.window.framebufferWidth,
         this.minecraft.window.framebufferHeight,
         (double)this.minecraft.window.getGuiScaledWidth(),
         (double)this.minecraft.window.getGuiScaledHeight()
      );
   }
}
