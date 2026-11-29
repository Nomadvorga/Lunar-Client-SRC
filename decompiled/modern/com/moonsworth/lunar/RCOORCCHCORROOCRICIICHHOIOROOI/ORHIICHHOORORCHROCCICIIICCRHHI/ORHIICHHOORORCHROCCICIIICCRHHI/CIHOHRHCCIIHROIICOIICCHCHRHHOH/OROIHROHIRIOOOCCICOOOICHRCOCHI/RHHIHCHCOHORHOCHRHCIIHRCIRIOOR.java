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
import java.util.Optional;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.CameraType;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.spectator.SpectatorGui;
import net.minecraft.client.gui.contextualbar.ContextualBar;
import net.minecraft.client.gui.contextualbar.LocatorBar;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PlayerRideableJumping;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.LevelData;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({Hud.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Unique
   private static final Identifier PUMPKIN_BLUR = (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(
      "minecraft:textures/misc/pumpkinblur.png"
   );
   @Final
   @Shadow
   public static Identifier POWDER_SNOW_OUTLINE_LOCATION;
   @Final
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public int displayHealth;
   @Shadow
   public boolean isHidden;
   @Unique
   private Identifier apollo$vignetteResource = null;
   @Unique
   private float apollo$vignetteOpacity = -1.0F;
   @Unique
   private boolean lunar$foodRendered;
   @Unique
   private int lunar$originalScaledWidth = -1;
   @Unique
   private int lunar$originalScaledHeight = -1;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH lunar$poseStack;

   @Shadow
   protected abstract void extractTextureOverlay(GuiGraphicsExtractor var1, Identifier var2, float var3);

   @Inject(
      method = {"extractTextureOverlay"},
      at = {@At("HEAD")}
   )
   private void lunar$modifyOverlay$v26_2(CallbackInfo var1, @Local(argsOnly = true) Identifier var2, @Local(argsOnly = true) LocalFloatRef var3) {
      var3.set(this.lunar$getOverlayAlpha(var2, var3.get()));
   }

   @Unique
   private float lunar$getOverlayAlpha(Identifier var1, float var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var3.isEnabled()) {
         if (PUMPKIN_BLUR.equals(var1)) {
            return (Float)var3.RCCCOIRORHIOOHRICORHIRIIHHICII().get();
         }

         if (POWDER_SNOW_OUTLINE_LOCATION.equals(var1)) {
            return (Float)var3.HHIHRIIIIRCIHIIHRCRHHRHCHHIICH().get() * var2;
         }
      }

      return var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapOperation(
      method = {"extractSpyglassOverlay"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blit$v26_1(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIII)V"
      )}
   )
   private void lunar$modifySpyGlassOverlayBlit$v26_2(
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
      min = 40
   )
   @WrapOperation(
      method = {"extractSpyglassOverlay"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blit$v26_3(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIII)V"
      )}
   )
   private void lunar$modifySpyGlassOverlayBlit$v26_3(
      GuiGraphicsExtractor var1,
      com.mojang.renderpearl.api.pipeline.RenderPipeline var2,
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
            var1.blit$v26_3(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var15);
            return;
         }
      }

      var12.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapOperation(
      method = {"extractSpyglassOverlay"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill$v26_1(Lcom/mojang/blaze3d/pipeline/RenderPipeline;IIIII)V"
      )}
   )
   private void lunar$modifySpyGlassOverlayFill$v26_2(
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
      min = 40
   )
   @WrapOperation(
      method = {"extractSpyglassOverlay"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill$v26_3(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;IIIII)V"
      )}
   )
   private void lunar$modifySpyGlassOverlayFill$v26_3(
      GuiGraphicsExtractor var1,
      com.mojang.renderpearl.api.pipeline.RenderPipeline var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      Operation<Void> var8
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

   @Inject(
      method = {"extractPlayerHealth"},
      at = {@At("TAIL")}
   )
   private void lunar$renderPlayerHealth$v26_2(GuiGraphicsExtractor var1, CallbackInfo var2) {
      this.lunar$renderHealthBarEvent((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack());
   }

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
                  var2.pushPose();
                  return new CIHCCCICCIHOORHHIIORCHICRIROCI(
                     var5,
                     new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                        var1
                     ),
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

   @Redirect(
      method = {"extractTitle"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Hud;titleTime:I",
         opcode = 180,
         ordinal = 0
      )}
   )
   private int lunar$renderGameOverlay$title$v26_2(Hud var1) {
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
            : var1.titleTime;
      }
   }

   @ModifyExpressionValue(
      method = {"extractOverlayMessage"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Hud;overlayMessageTime:I",
         opcode = 180,
         ordinal = 0
      )}
   )
   private int lunar$renderGameOverlay$actionBar$v26_2(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().HIRCHIHRHRHIHHIHRRCIROOCRCCICC().isEnabled()
         ? 0
         : var1;
   }

   @ModifyVariable(
      method = {"setOverlayMessage(Lnet/minecraft/network/chat/Component;Z)V"},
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

   @Inject(
      method = {"setOverlayMessage(Lnet/minecraft/network/chat/Component;Z)V"},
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

   @Inject(
      method = {"extractCrosshair"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderCrosshair$v26_2(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      this.lunar$renderCrosshair(var1, var3);
   }

   @Unique
   private void lunar$renderCrosshair(Object var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH::new
         );
      if (var3 != null
         && var3.IIORRCOHRICICOROCCICRICOHRHHII()
            == com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DENY) {
         var2.cancel();
         AttackIndicatorStatus var4 = (AttackIndicatorStatus)this.minecraft.options.attackIndicator$v1_19_pre.get();
         if (!com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()
            && var4 == AttackIndicatorStatus.CROSSHAIR
            && (
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getThirdPersonView() == 0
                  || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .RROROCHORHHRROIROIHRRCOOHCHCCR()
                     .IHRHICRICCIIORCRHRRORRCOOCORRH()
                     .get()
            )) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OCCIROIIRHHCICOOOIIHROHIHRCICI()
               .CIRCRIROCCCOORROOHCCCOIOCOICII();
            if (var5 != null && !var5.IRHIRORHRRROIIICRHIRRHHIOOIORI().HOIHCRRIOIHIHIHIOHIIHCCRHCROOH()) {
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

            float var6 = this.minecraft.player.getAttackStrengthScale(0.0F);
            boolean var7 = false;
            if (this.minecraft.crosshairPickEntity instanceof LivingEntity && var6 >= 1.0F) {
               var7 = this.minecraft.player.getCurrentItemAttackStrengthDelay() > 5.0F;
               var7 &= this.minecraft.crosshairPickEntity.isAlive();
            }

            GuiGraphicsExtractor var8 = (GuiGraphicsExtractor)var1;
            int var9 = var8.guiHeight() / 2 - 7 + 16;
            int var10 = var8.guiWidth() / 2 - 8;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               if (var7) {
                  var8.blitSprite$v26_3(RenderPipelines.CROSSHAIR$v26_3, Hud.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE, var10, var9, 16, 16);
               } else if (var6 < 1.0F) {
                  int var11 = (int)(var6 * 17.0F);
                  var8.blitSprite$v26_3(RenderPipelines.CROSSHAIR$v26_3, Hud.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE, var10, var9, 16, 4);
                  var8.blitSprite$v26_3(RenderPipelines.CROSSHAIR$v26_3, Hud.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE, 16, 4, 0, 0, var10, var9, var11, 4);
               }
            } else if (var7) {
               var8.blitSprite$v26_1(RenderPipelines.CROSSHAIR$v1_21_5, Hud.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE, var10, var9, 16, 16);
            } else if (var6 < 1.0F) {
               int var13 = (int)(var6 * 17.0F);
               var8.blitSprite$v26_1(RenderPipelines.CROSSHAIR$v1_21_5, Hud.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE, var10, var9, 16, 4);
               var8.blitSprite$v26_1(RenderPipelines.CROSSHAIR$v1_21_5, Hud.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE, 16, 4, 0, 0, var10, var9, var13, 4);
            }
         }
      }
   }

   @Inject(
      method = {"extractCrosshair"},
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
      }
   }

   @WrapOperation(
      method = {"extractItemHotbar"},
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

   @Redirect(
      method = {"extractRenderState", "extractTabList"},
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

   @Inject(
      method = {"extractRenderState", "extractTabList", "extractCrosshair", "extractEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$preventHud$v26_2(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .HIRHOCROCHOOHCCHOIRHIRHHROHORC()
         .HIRCCCHRRRHRIROIHHOORROOOIIRHC()) {
         var1.cancel();
      }
   }

   @WrapOperation(
      method = {"extractCrosshair"},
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

   @Inject(
      method = {"extractEffects"},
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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"extractEffects"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite$v26_1(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"
      )}
   )
   private void lunar$effectDurationBarHook(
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
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCIIOIIIRHRICOHCRICCRRHICHORRI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR();
      if (var11.HRHIIICHRHOOROCHHHCHOROOICHRIR()) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var12 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var13 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var12.bridge$getPoseStack())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         var11.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var13,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var10,
            (float)(var4 - 1),
            (float)(var5 - 1),
            20.0F,
            20.0F
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"extractEffects"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite$v26_3(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"
      )}
   )
   private void lunar$effectDurationBarHook$v26_3(
      GuiGraphicsExtractor var1,
      com.mojang.renderpearl.api.pipeline.RenderPipeline var2,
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
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCIIOIIIRHRICOHCRICCRRHICHORRI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHHHCRCOHIORIIHCHCHHHCHOCIR();
      if (var11.HRHIIICHRHOOROCHHHCHOROOICHRIR()) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var12 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var13 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var12.bridge$getPoseStack())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         var11.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var13,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var10,
            (float)(var4 - 1),
            (float)(var5 - 1),
            20.0F,
            20.0F
         );
      }
   }

   @Inject(
      method = {"extractArmor"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$modifyArmorVisual$v26_2(GuiGraphicsExtractor var0, Player var1, int var2, int var3, int var4, int var5, CallbackInfo var6) {
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var7 = (RCIRIOHCCOHCHIHOHIORCIIRCCIIOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.class, RCIRIOHCCOHCHIHOHIORCIIRCCIIOH::new);
      if (var7 != null && var7.isCancelled()) {
         var6.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapOperation(
      method = {"extractArmor"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite$v26_1(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private static void lunar$drawArmorBarIcons$v26_2(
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
      min = 40
   )
   @WrapOperation(
      method = {"extractArmor"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite$v26_3(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private static void lunar$drawArmorBarIcons$v26_3(
      GuiGraphicsExtractor var0,
      com.mojang.renderpearl.api.pipeline.RenderPipeline var1,
      Identifier var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Operation<Void> var7,
      @Local(index = 8) int var8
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

   @Inject(
      method = {"extractFood"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$modifyHungerVisual$v26_2(GuiGraphicsExtractor var1, Player var2, int var3, int var4, CallbackInfo var5) {
      CRORHCOICCROICICCIOHROHOCIROOR var6 = (CRORHCOICCROICICCIOHROHOCIROOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRORHCOICCROICICCIOHROHOCIROOR.class, CRORHCOICCROICICCIOHROHOCIROOR::new);
      if (var6 != null && var6.isCancelled()) {
         var5.cancel();
      } else {
         this.lunar$foodRendered = true;
      }
   }

   @ModifyArgs(
      method = {"extractPlayerHealth"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;extractHearts(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;IIIIFIIIZ)V"
      )}
   )
   private void lunar$modifyHeartsVisuals$v26_2(Args var1) {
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

   @Inject(
      method = {"extractScoreboardSidebar"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancel$displayScoreboardSidebar$v26_2(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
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

   @Inject(
      method = {"extractCameraOverlays"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$disableCameraOverlaysWhenUsingCache(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"extractVignette"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$disableVignetteWhenReplaying(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         var1.cancel();
      }
   }

   @WrapOperation(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;extractSubtitleOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Z)V"
      )}
   )
   private void lunar$extractSubtitlesOutsideCache(Hud var1, GuiGraphicsExtractor var2, boolean var3, Operation<Void> var4) {
      if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ROHRCHCOROHCICRHIRCCCRRCCHHIRO(
         var3
      )) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @Inject(
      method = {"extractSpyglassOverlay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$disableSpyglassOverlayWhenUsingCache$v26_2(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")}
   )
   private void apollo$renderVignette$v26_2(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      this.apollo$renderVignette();
   }

   @Inject(
      method = {"extractCameraOverlays"},
      at = {@At("HEAD")}
   )
   private void apollo$loadVignetteForCameraOverlays$v26_2(CallbackInfo var1) {
      this.apollo$renderVignette();
   }

   @Inject(
      method = {"extractCameraOverlays"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/Hud;scopeScale:F",
         opcode = 181,
         ordinal = 1,
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void apollo$renderVignetteOverlay$v26_2(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (this.apollo$hasVignette()) {
         this.extractTextureOverlay(var1, this.apollo$vignetteResource, this.apollo$vignetteOpacity);
         var3.cancel();
      }
   }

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
               AbstractTexture var7 = var5.getTexture(MissingTextureAtlasSprite.MISSING_TEXTURE_LOCATION);
               boolean var8 = var7 == null || var6 == var7;
               if (var8) {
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

   @Unique
   private void apollo$cleanVignette() {
      this.apollo$vignetteResource = null;
      this.apollo$vignetteOpacity = -1.0F;
   }

   @Unique
   private boolean apollo$hasVignette() {
      return this.apollo$vignetteResource != null && this.apollo$vignetteOpacity != -1.0F;
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("TAIL")}
   )
   private void apollo$cleanVignette$v26_2(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      this.apollo$cleanVignette();
   }

   @Redirect(
      method = {"extractHearts"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/LevelData;isHardcore()Z"
      )}
   )
   private boolean lunar$useHardcoreHearts$v26_2(LevelData var1) {
      return var1.isHardcore()
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CHCOROICIIHIHHHRIHIRIHHCRRRCOC()
            .HCIOICHIHRIIHCOHCORRHCROCICOIC();
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindHideGUI$v26_2(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isHideGui()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideHudForPanorama$v26_2(CallbackInfo var1) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH.COICOIRRRHOHCRCRRCORCCRIIICCRO()
         )
       {
         var1.cancel();
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;extractSleepOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$renderGameOverlay$v26_2(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (!this.isHidden || this.minecraft.gui.screen$v26_2 != null) {
         IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2.getGameTimeDeltaPartialTick(true));
      }
   }

   @ModifyVariable(
      method = {"extractPlayerHealth"},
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
         : var1 && var2 < this.displayHealth;
   }

   @WrapMethod(
      method = {"extractItemHotbar"}
   )
   private void lunar$onRenderHotbar$v26_2(GuiGraphicsExtractor var1, DeltaTracker var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      boolean var5 = var4.isEnabled();
      float var6 = var5 ? var4.HCOOROHOIIOIHHCIIHCICROROOOHRH((float)var1.guiWidth()) : 0.0F;
      float var7 = var5 ? var4.CIRIRCIOOHOHICRRRICRHOORIRICRR((float)var1.guiHeight()) : 0.0F;
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var8 = ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
         .bridge$getPoseStack();
      if (var6 != 0.0F || var7 != 0.0F) {
         var8.bridge$pushPose();
         var8.bridge$translate((double)var6, (double)var7, 0.0);
      }

      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            var2x -> {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                  (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
               );
               int var4x = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                  var1.guiWidth()
               );
               int var5x = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                  var1.guiHeight()
               );
               return var2x.wrapEvents(
                  () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var3x, var4x, var5x, var4
                     ),
                  () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        var3x, var4x, var5x, var4
                     )
               );
            },
            () -> {
               if (!var5 || !var4.OOOHHHIHROHIIHHHHHIIHORHOHHHIH()) {
                  var3.call(new Object[]{var1, var2});
               }
            }
         );
      if (var6 != 0.0F || var7 != 0.0F) {
         var8.bridge$popPose();
      }
   }

   @WrapOperation(
      method = {"extractHotbarAndDecorations"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/spectator/SpectatorGui;extractHotbar$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V"
      )}
   )
   private void lunar$moveSpectatorHotbar$v26_2(SpectatorGui var1, GuiGraphicsExtractor var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      if (!var4.isEnabled()) {
         var3.call(new Object[]{var1, var2});
      } else {
         float var5 = var4.HCOOROHOIIOIHHCIIHCICROROOOHRH((float)var2.guiWidth());
         float var6 = var4.CIRIRCIOOHOHICRRRICRHOORIRICRR((float)var2.guiHeight());
         if (var5 == 0.0F && var6 == 0.0F) {
            var3.call(new Object[]{var1, var2});
         } else {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var7 = ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
               .bridge$getPoseStack();
            var7.bridge$pushPose();
            var7.bridge$translate((double)var5, (double)var6, 0.0);

            try {
               var3.call(new Object[]{var1, var2});
            } finally {
               var7.bridge$popPose();
            }
         }
      }
   }

   @Inject(
      method = {"extractSelectedItemName"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideHeldItemTooltip$v26_2(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      if (var2.isEnabled() && var2.OHOIHIRHHCHCCOCICORORCHIIHRHIC()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"extractPlayerHealth", "extractVehicleHealth"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideStatusBars$v26_2(CallbackInfo var1) {
      if (this.lunar$statusBarsHidden()) {
         var1.cancel();
      }
   }

   @ModifyExpressionValue(
      method = {"nextContextualInfoState", "extractHotbarAndDecorations"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;hasExperience()Z"
      )}
   )
   private boolean lunar$hideExperienceBar$v26_2(boolean var1) {
      return var1 && !this.lunar$statusBarsHidden();
   }

   @ModifyExpressionValue(
      method = {"nextContextualInfoState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;jumpableVehicle$v1_19_3()Lnet/minecraft/world/entity/PlayerRideableJumping;"
      )}
   )
   @Nullable
   private PlayerRideableJumping lunar$hideJumpMeter$v26_2(@Nullable PlayerRideableJumping var1) {
      return this.lunar$statusBarsHidden() ? null : var1;
   }

   @ModifyExpressionValue(
      method = {"nextContextualInfoState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;willPrioritizeExperienceInfo()Z"
      )}
   )
   private boolean lunar$keepLocatorBar$v26_2(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      return var1 && (!var2.isEnabled() || !var2.HRHIROICHIHCIRIHRICRIICRRCOHIR());
   }

   @ModifyExpressionValue(
      method = {"nextContextualInfoState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/waypoints/ClientWaypointManager;hasWaypoints()Z"
      )}
   )
   private boolean lunar$detachLocatorBar$v26_2(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      return var1 && (!var2.isEnabled() || !var2.HRIIHIOOOHOIHOCHCIHCOOICIOICRC() && !var2.ROCCRROORHHIOHOICCRRRHROHORHRO());
   }

   @Inject(
      method = {"extractHotbarAndDecorations"},
      at = {@At("HEAD")}
   )
   private void lunar$startLocatorBarFrame$v26_2(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var2.isEnabled()) {
         var2.OHIICCIRRHHIHIROIHHRROOCOIIIIC().HHIRROROORCCOCRCRIRCICOOOCRRHR();
      }
   }

   @WrapOperation(
      method = {"extractHotbarAndDecorations"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/contextualbar/ContextualBar;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   private void lunar$extractLocatorBarOutsideCache$v26_2(ContextualBar var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation<Void> var4) {
      if (!(var1 instanceof LocatorBar)
         || !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCIIOIIIRHRICOHCRICCRRHICHORRI(
            var3x -> this.lunar$scaleHotbar(
                  var3x.bridge$getPoseStack(),
                  () -> com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var3x, () -> var1.extractRenderState((GuiGraphicsExtractor)var3x, var3)
                     )
               )
         )) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @Inject(
      method = {"extractArmor"},
      at = {@At("HEAD")}
   )
   private static void lunar$recordArmorRow$v26_2(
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

   @ModifyExpressionValue(
      method = {"extractAirBubbles"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;getAirBubbleYLine(II)I"
      )}
   )
   private int lunar$recordAirRow$v26_2(int var1, @Local(argsOnly = true,ordinal = 1) int var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var3.isEnabled()) {
         var3.OHIICCIRRHHIHIROIHHRROOCOIIIIC().OCRHIORICCRCHRIRHRRHCRCIRRHOCI(var2 + 10 - var1);
      }

      return var1;
   }

   @ModifyExpressionValue(
      method = {"extractVehicleHealth"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Hud;getVehicleMaxHearts(Lnet/minecraft/world/entity/LivingEntity;)I"
      )}
   )
   private int lunar$recordMountRows$v26_2(int var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var2.isEnabled() && var1 > 0) {
         var2.OHIICCIRRHHIHIROIHHRROOCOIIIIC().OCRHIORICCRCHRIRHRRHCRCIRRHOCI((var1 + 9) / 10 * 10 - 10);
      }

      return var1;
   }

   @ModifyExpressionValue(
      method = {"extractSelectedItemName"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=59"}
      )}
   )
   private int lunar$offsetHeldItemTooltip$v26_2(int var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      boolean var3 = this.minecraft.gameMode.canHurtPlayer();
      int var4 = var1;
      if (var2.isEnabled()) {
         var4 = var1 + var2.RICOHRRRCCRHCHIIHCROHRHIHROOIH(var3);
      }

      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ICROOIRHORICRRHOOROIHHCCHIROOH();
      if (var5.isEnabled()) {
         var4 = Math.max(var4, var5.OHIICCIRRHHIHIROIHHRROOCOIIIIC().HOHCIIORCRCOOHROHHCICROHIIIHIR(var3));
      }

      return var4;
   }

   @Unique
   private boolean lunar$statusBarsHidden() {
      IIHCRRRORCCHCOCRHOIHICRHROHRHO var1 = (IIHCRRRORCCHCOCRHOIHICRHROHRHO)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(IIHCRRRORCCHCOCRHOIHICRHROHRHO.class, IIHCRRRORCCHCOCRHOIHICRHROHRHO::new);
      return var1 != null && var1.isCancelled();
   }

   @Inject(
      method = {"extractSelectedItemName", "extractVehicleHealth"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindDisableHotbar$v26_2(CallbackInfo var1) {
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

   @Inject(
      method = {"extractEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindDisablePotionEffects$v26_2(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().HCCCHOCCHRIRHRCRIRIRRRCRHCRHII())) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"extractOverlayMessage"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindDisableOverlayMessage$v26_2(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().IIIRHROHICCRCROIHIIICHRRIICROO())) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"extractVignette"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindDisableVignette$v26_2(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.IRHIRORHRRROIIICRHIRRHHIOOIORI().OIIRORICIICCOOROIOHROIROHHRIII())) {
         var1.cancel();
      }
   }

   @ModifyVariable(
      method = {"extractPlayerHealth"},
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

   @Inject(
      method = {"extractItemHotbar"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=1"},
         ordinal = 2
      )}
   )
   private void lunar$renderHotBarBeforeItems$v26_2(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                  (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1
               );
               int var2x = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCRRIRHRIHRCIICHHIOIRCRHORHI(
                  var1.guiWidth()
               );
               int var3x = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCRCHCCRHCRIIRRHRHOIOIIRRCCHC(
                  var1.guiHeight()
               );
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1x,
                  var2x,
                  var3x,
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IORORCHRIOCCIHOIOORIOOCOOICICI()
                     .RHIHOCOROCOHIOOICOOOHIORHRHOOI()
               );
            }
         );
   }

   @WrapWithCondition(
      method = {"onDisconnected"},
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

   @WrapMethod(
      method = {"extractHotbarAndDecorations"}
   )
   private void lunar$scaleHotbar$v26_1(GuiGraphicsExtractor var1, DeltaTracker var2, Operation<Void> var3) {
      if (!this.lunar$hotbarHidden()) {
         this.lunar$scaleHotbar(((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), () -> var3.call(new Object[]{var1, var2}));
      }
   }

   @Unique
   private void lunar$scaleHotbar(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      Runnable var2
   ) {
      if (this.lunar$poseStack == null) {
         this.lunar$scaleHotbar$pre(var1);
      }

      var2.run();
      this.lunar$scaleHotbar$post(var1);
   }

   @Unique
   private void lunar$scaleHotbar$pre(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC::new
         );
      float var3 = var2 == null ? 1.0F : var2.getScale();
      Window var4 = this.minecraft.window;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      float var6 = 0.0F;
      float var7 = 0.0F;
      if (var5.isEnabled()) {
         var6 = var5.OHOICORIHCIHIRCCHHCIRHIIICOOIH((float)Math.round((float)var4.guiScaledWidth / var3), 1.0F);
         var7 = var5.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((float)Math.round((float)var4.guiScaledHeight / var3), 1.0F);
      }

      if (var3 != 1.0F || var6 != 0.0F || var7 != 0.0F) {
         this.lunar$poseStack = var1;
         var1.bridge$pushPose();
         var1.bridge$scale(var3, var3, 1.0F);
         var1.bridge$translate((double)var6, (double)var7, 0.0);
         this.lunar$originalScaledWidth = var4.guiScaledWidth;
         this.lunar$originalScaledHeight = var4.guiScaledHeight;
         var4.guiScaledWidth = Math.round((float)this.lunar$originalScaledWidth / var3);
         var4.guiScaledHeight = Math.round((float)this.lunar$originalScaledHeight / var3);
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
            new CORIOICICHCORORHHHORRIROHHHIOI(var4.guiScale$v1_21_6, var4.width, var4.height, (double)var4.guiScaledWidth, (double)var4.guiScaledHeight)
         );
      }
   }

   @Unique
   private void lunar$scaleHotbar$post(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      if (this.lunar$poseStack == var1) {
         var1.bridge$popPose();
         Window var2 = this.minecraft.window;
         var2.guiScaledWidth = this.lunar$originalScaledWidth;
         var2.guiScaledHeight = this.lunar$originalScaledHeight;
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
            new CORIOICICHCORORHHHORRIROHHHIOI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.minecraft
            )
         );
         this.lunar$poseStack = null;
      }
   }

   @WrapMethod(
      method = {"extractItemHotbar"}
   )
   private void lunar$doTint(GuiGraphicsExtractor var1, DeltaTracker var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var4.OOIOOOIROOIRCORIHHRRRHROHHIRHI()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIHRCRHRRIOHOCICRICOCCRIROCCI(
            var4.IHHCHHCOHHOIHOHOCRCHRRHOOHHOIR()
         );
         var3.call(new Object[]{var1, var2});
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHIIRIIHHRIRRCROICCOIOOOIIRIIC();
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }

   @WrapMethod(
      method = {"extractSlot"}
   )
   private void lunar$onRenderSlot(
      GuiGraphicsExtractor var1, int var2, int var3, DeltaTracker var4, Player var5, ItemStack var6, int var7, Operation<Void> var8
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OIHHOROOHICCRIHHICHOIOOICCOCRC();
      var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIROIHCIRIOHCRRRCCOHRRCIRORHR();
   }
}
