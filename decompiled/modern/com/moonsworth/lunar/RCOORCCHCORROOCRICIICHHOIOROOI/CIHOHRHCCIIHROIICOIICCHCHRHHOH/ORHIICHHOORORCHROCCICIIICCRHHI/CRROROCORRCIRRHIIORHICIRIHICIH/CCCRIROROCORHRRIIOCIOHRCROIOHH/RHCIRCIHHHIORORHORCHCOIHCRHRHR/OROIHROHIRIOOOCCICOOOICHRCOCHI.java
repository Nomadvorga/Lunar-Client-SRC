package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel_v1_21_2;
import net.minecraft.client.model.Model_v1_21_9;
import net.minecraft.client.model.PlayerCapeModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.entity.layers.CapeLayer_v1_21_2;
import net.minecraft.client.renderer.entity.layers.RenderLayer_v1_21_2;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer_v1_21_9.CrumblingOverlay;
import net.minecraft.core.ClientAsset_v1_21_9.ResourceTexture;
import net.minecraft.core.ClientAsset_v1_21_9.Texture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({CapeLayer_v1_21_2.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public HumanoidModel_v1_21_2<AvatarRenderState> model;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Unique
   private static Identifier lunar$capeTexture = null;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   private static Texture lunar$capeTexture_v1_21_9;
   @Unique
   private boolean lunar$doHighlightPass = true;

   @Shadow
   public abstract void render$v1_21_2(PoseStack var1, MultiBufferSource var2, int var3, AvatarRenderState var4, float var5, float var6);

   @Shadow
   public abstract void submit$v1_21_9(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Redirect(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/PlayerSkin;capeTexture$v1_20_2()Lnet/minecraft/resources/Identifier;"
      )}
   )
   private Identifier lunar$getCloakTextureLocation$v1_21_2(PlayerSkin var1, PoseStack var2, MultiBufferSource var3, int var4, AvatarRenderState var5) {
      return this.lunar$getCloakTextureLocation(var5, var1::capeTexture$v1_20_2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Redirect(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/PlayerSkin;cape$v1_21_9()Lnet/minecraft/core/ClientAsset_v1_21_9$Texture;"
      )}
   )
   private Texture lunar$getCloakTextureLocation$v1_21_9(PlayerSkin var1, PoseStack var2, SubmitNodeCollector var3, int var4, AvatarRenderState var5) {
      return this.lunar$getResourceBySkin(var1, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   @Nullable
   private ResourceTexture lunar$getResourceBySkin(PlayerSkin var1, AvatarRenderState var2) {
      Identifier var3 = this.lunar$getCloakTextureLocation(var2, () -> var1.cape$v1_21_9 != null ? var1.cape$v1_21_9.texturePath() : null);
      return var3 == null ? null : new ResourceTexture(var3, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapOperation(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;skin:Lnet/minecraft/world/entity/player/PlayerSkin;"
      )}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private PlayerSkin lunar$getCloakTextureLocation$v1_21_2$skin(AvatarRenderState var1, Operation<PlayerSkin> var2, @Share("skin") LocalRef<PlayerSkin> var3) {
      PlayerSkin var4 = (PlayerSkin)var2.call(new Object[]{var1});
      lunar$capeTexture = var4.capeTexture$v1_20_2;
      var3.set(var4);
      ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4).bridge$setCapeTexture$v1_20_2(this.lunar$getCloakTextureLocation(var1, var4::capeTexture$v1_20_2));
      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapOperation(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;skin:Lnet/minecraft/world/entity/player/PlayerSkin;"
      )}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private PlayerSkin lunar$getCloakTextureLocation$v1_21_9$skin(AvatarRenderState var1, Operation<PlayerSkin> var2, @Share("skin") LocalRef<PlayerSkin> var3) {
      PlayerSkin var4 = (PlayerSkin)var2.call(new Object[]{var1});
      lunar$capeTexture_v1_21_9 = var4.cape$v1_21_9();
      var3.set(var4);
      ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4).bridge$setCape$v1_21_9(this.lunar$getResourceBySkin(var4, var1));
      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At("RETURN")}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$getCloakTextureLocation$v1_21_2$return(CallbackInfo var1, @Share("skin") LocalRef<PlayerSkin> var2) {
      if (var2.get() != null) {
         ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var2.get()).bridge$setCapeTexture$v1_20_2(lunar$capeTexture);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At("RETURN")}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$getCloakTextureLocation$v1_21_9$return(CallbackInfo var1, @Share("skin") LocalRef<PlayerSkin> var2) {
      if (var2.get() != null) {
         ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var2.get()).bridge$setCape$v1_21_9(lunar$capeTexture_v1_21_9);
      }
   }

   @Unique
   @Nullable
   public Identifier lunar$getCloakTextureLocation(AvatarRenderState var1, Supplier<Identifier> var2) {
      com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1
         )
         .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
      return var3 == null ? (Identifier)var2.get() : (Identifier)var3.RIHOHHOCHRCICOOICCOICCIRRCRICO();
   }

   @Redirect(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V", "submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;showCape:Z"
      )}
   )
   private boolean lunar$isWearing(AvatarRenderState var1) {
      com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1
         )
         .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1;
      if (var3.bridge$isEmoting()) {
         com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.bridge$getEmoteController();
         if (var4 != null && !var4.IOCRCIHCCHIOIHIOHHOHHCCHRIROCH()) {
            return false;
         }
      }

      if (var2 != null) {
         return !var2.ICOCCHCOCRHOHHHIRICOIHIRIICOOH();
      } else {
         return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1)
               .bridge$isDummyMannequin()
            ? false
            : var1.showCape;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapWithCondition(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/HumanoidModel_v1_21_2;renderToBuffer$v1_21_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"
      )}
   )
   private boolean lunar$redirectRenderCloak$v1_21_2(
      HumanoidModel_v1_21_2<AvatarRenderState> var1,
      PoseStack var2,
      VertexConsumer var3,
      int var4,
      int var5,
      @Local(argsOnly = true) MultiBufferSource var6,
      @Local(argsOnly = true) AvatarRenderState var7
   ) {
      if (var1 instanceof PlayerCapeModel var8) {
         com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var9 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var7
            )
            .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
         if (var9 == null || !var9.OICCOOHHHROROIRIIOOIIIOIHRHOIR()) {
            return true;
         } else if (var9.ICOCCHCOCRHOHHHIRICOIHIRIICOOH()) {
            return false;
         } else {
            CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var8x -> {
                  this.lunar$fixCapeModel$v1_21_2(var8);
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8x)
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var8.cape,
                        var2,
                        var6,
                        var4,
                        var5,
                        ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var7)
                           .bridge$getUniqueID(),
                        var9.RIHOHHOCHRCICOOICCOICCIRRCRICO()
                     );
               },
               var9
            );
            return false;
         }
      } else {
         return true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @WrapWithCondition(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/RenderType;IIILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private boolean lunar$redirectRenderCloak$v1_21_9(
      SubmitNodeCollector var1,
      Model_v1_21_9<AvatarRenderState> var2,
      Object var3,
      PoseStack var4,
      RenderType var5,
      int var6,
      int var7,
      int var8,
      CrumblingOverlay var9,
      @Local(argsOnly = true) AvatarRenderState var10
   ) {
      if (var2 instanceof net.minecraft.client.model.player.PlayerCapeModel var11) {
         com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var12 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var10
            )
            .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
         if (var12 == null || !var12.OICCOOHHHROROIRIIOOIIIOIHRHOIR()) {
            return true;
         } else if (var12.ICOCCHCOCRHOHHHIRICOIHIRIICOOH()) {
            return false;
         } else {
            RROHRHCCHOHRRRCIOHHIICIRHRICCC var13 = var12.RIHOHHOCHRCICOOICCOICCIRRCRICO();
            RenderType var14 = (RenderType)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.HIOIIOOHHRIOHRRIOHORHOHCIORHCI
               .get(var13);
            CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var8x -> var1.submitModel$v1_21_9(
                     ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8x)
                        .RRORRIHRORHIOIOCIIRCCHORHHIHCO(),
                     var10,
                     var4,
                     var14,
                     var6,
                     var7,
                     var8,
                     var9
                  ),
               var12
            );
            return false;
         }
      } else {
         return true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   @WrapWithCondition(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v1_21_9$CrumblingOverlay;)V"
      )}
   )
   private boolean lunar$redirectRenderCloak$v1_21_11(
      SubmitNodeCollector var1,
      Model_v1_21_9<AvatarRenderState> var2,
      Object var3,
      PoseStack var4,
      net.minecraft.client.renderer.rendertype.RenderType var5,
      int var6,
      int var7,
      int var8,
      CrumblingOverlay var9,
      @Local(argsOnly = true) AvatarRenderState var10
   ) {
      if (!(var2 instanceof net.minecraft.client.model.player.PlayerCapeModel)) {
         return true;
      } else {
         com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var11 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var10
            )
            .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
         if (var11 == null || !var11.OICCOOHHHROROIRIIOOIIIOIHRHOIR()) {
            return true;
         } else if (var11.ICOCCHCOCRHOHHHIRICOIHIRIICOOH()) {
            return false;
         } else {
            RROHRHCCHOHRRRCIOHHIICIRHRICCC var12 = var11.RIHOHHOCHRCICOOICCOICCIRRCRICO();
            net.minecraft.client.renderer.rendertype.RenderType var13 = (net.minecraft.client.renderer.rendertype.RenderType)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.HIOIIOOHHRIOHRRIOHORHOHCIORHCI
               .get(var12);
            CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var8x -> var1.submitModel$v1_21_11(
                     ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8x)
                        .RRORRIHRORHIOIOCIIRCCHORHHIHCO(),
                     var10,
                     var4,
                     var13,
                     var6,
                     var7,
                     var8,
                     var9
                  ),
               var11
            );
            return false;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapWithCondition(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/feature/ModelFeatureRenderer_v26_2$CrumblingOverlay;)V"
      )}
   )
   private boolean lunar$redirectRenderCloak$v26_2(
      SubmitNodeCollector var1,
      Model_v1_21_9<AvatarRenderState> var2,
      Object var3,
      PoseStack var4,
      net.minecraft.client.renderer.rendertype.RenderType var5,
      int var6,
      int var7,
      int var8,
      net.minecraft.client.renderer.feature.ModelFeatureRenderer_v26_2.CrumblingOverlay var9,
      @Local(argsOnly = true) AvatarRenderState var10
   ) {
      if (!(var2 instanceof net.minecraft.client.model.player.PlayerCapeModel)) {
         return true;
      } else {
         com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var11 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var10
            )
            .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
         if (var11 == null || !var11.OICCOOHHHROROIRIIOOIIIOIHRHOIR()) {
            return true;
         } else if (var11.ICOCCHCOCRHOHHHIRICOIHIRIICOOH()) {
            return false;
         } else {
            RROHRHCCHOHRRRCIOHHIICIRHRICCC var12 = var11.RIHOHHOCHRCICOOICCOICCIRRCRICO();
            net.minecraft.client.renderer.rendertype.RenderType var13 = (net.minecraft.client.renderer.rendertype.RenderType)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.HIOIIOOHHRIOHRRIOHORHOHCIORHCI
               .get(var12);
            CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var9x -> {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10x = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var9x)
                     .RRORRIHRORHIOIOCIIRCCHORHHIHCO();
                  var1.submitModel$v26_2(var10x, var10, var4, var13, var6, var7, var8, var9);
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
                     .RORHIICOCCORRHOOCIHRHRCOCRHHOR(this.lunar$createShaderCloakSubmit(var10x, var4, var10));
               },
               var11
            );
            return false;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapWithCondition(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model_v1_21_9;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;III)V"
      )}
   )
   private boolean lunar$redirectRenderCloak$v26_3(
      SubmitNodeCollector var1,
      Model_v1_21_9<AvatarRenderState> var2,
      Object var3,
      PoseStack var4,
      net.minecraft.client.renderer.rendertype.RenderType var5,
      int var6,
      int var7,
      int var8,
      @Local(argsOnly = true) AvatarRenderState var9
   ) {
      if (!(var2 instanceof net.minecraft.client.model.player.PlayerCapeModel)) {
         return true;
      } else {
         com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var10 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var9
            )
            .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
         if (var10 == null || !var10.OICCOOHHHROROIRIIOOIIIOIHRHOIR()) {
            return true;
         } else if (var10.ICOCCHCOCRHOHHHIRICOIHIRIICOOH()) {
            return false;
         } else {
            RROHRHCCHOHRRRCIOHHIICIRHRICCC var11 = var10.RIHOHHOCHRCICOOICCOICCIRRCRICO();
            net.minecraft.client.renderer.rendertype.RenderType var12 = (net.minecraft.client.renderer.rendertype.RenderType)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.HIOIIOOHHRIOHRRIOHORHOHCIORHCI
               .get(var11);
            CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var8x -> {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9x = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8x)
                     .RRORRIHRORHIOIOCIIRCCHORHHIHCO();
                  var1.submitModel$v26_3(var9x, var9, var4, var12, var6, var7, var8);
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
                     .RORHIICOCCORRHOOCIHRHRCOCRHHOR(this.lunar$createShaderCloakSubmit(var9x, var4, var9));
               },
               var10
            );
            return false;
         }
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   private Runnable lunar$createShaderCloakSubmit(
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      PoseStack var2,
      AvatarRenderState var3
   ) {
      Pose var4 = var2.last().copy$v1_20_5();
      return () -> var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var3,
            var2,
            var4,
            com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRIRHRHCOICCOHCOHORIRRIHRHIIHO(
               () -> new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(256)
            )
         );
   }

   public void bridge$render(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8
   ) {
   }

   public void bridge$renderModern(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         CapeLayer_v1_21_2 var8 = (CapeLayer_v1_21_2)this;
         var8.submit$v1_21_9(
            (PoseStack)var1.HOCOHICHOHIORIOCHOCOHOIRIOIORR(),
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICORRHIHHCCRORORIROOORCOICOIOH(),
            ((AvatarRenderState)var2).lightCoords$v1_21_9,
            (AvatarRenderState)var2,
            0.0F,
            0.0F
         );
      } else {
         RenderLayer_v1_21_2 var9 = (RenderLayer_v1_21_2)this;
         var9.render(
            (PoseStack)var1.HOCOHICHOHIORIOCHOCOHOIRIOIORR(),
            (MultiBufferSource)var1.CCRIIOCIROOCIOOORCOHIOORHRHHCC().get(),
            (Integer)var1.HIOCIIIIORROOROIHOIORRIRRROHOC().get(),
            (AvatarRenderState)var2,
            var3,
            var4
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"render$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At("TAIL")}
   )
   private void lunar$renderHighlightPass$v1_16_1(
      PoseStack var1, MultiBufferSource var2, int var3, AvatarRenderState var4, float var5, float var6, CallbackInfo var7
   ) {
      if (this.lunar$doHighlightPass
         && ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4)
            .HCORIHRHCCCICRRHROHHIOCRHRICHO()) {
         this.lunar$doHighlightPass = false;
         this.lunar$renderHighlightPass(var4, var1, () -> {
            if (var2 instanceof BufferSource var1x) {
               var1x.endBatch();
            }
         }, () -> {
            this.render$v1_21_2(var1, var2, var3, var4, var5, var6);
            if (var2 instanceof BufferSource var7x) {
               var7x.endBatch();
            }
         });
         this.lunar$doHighlightPass = true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"},
      at = {@At("TAIL")}
   )
   private void lunar$renderHighlightPass$v1_21_9(
      PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6, CallbackInfo var7
   ) {
      if (this.lunar$doHighlightPass
         && ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4)
            .HCORIHRHCCCICRRHROHHIOCRHRICHO()) {
         this.lunar$doHighlightPass = false;
         Minecraft var8 = Minecraft.getInstance();
         FeatureRenderDispatcher var9 = var8.gameRenderer.featureRenderDispatcher$v1_21_9;
         this.lunar$renderHighlightPass(
            var4,
            var1,
            () -> {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ROIOORHHOCHOHROOHIRCCICHHHORIC();
               } else {
                  var9.renderAllFeatures$v1_21_9();
                  var9.bufferSource$v1_21_9.endBatch();
               }
            },
            () -> {
               this.submit$v1_21_9(var1, var2, var3, var4, var5, var6);
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ROIOORHHOCHOHROOHIRCCICHHHORIC();
               } else {
                  var9.renderAllFeatures$v1_21_9();
                  var9.bufferSource$v1_21_9.endBatch();
               }
            }
         );
         this.lunar$doHighlightPass = true;
      }
   }

   @Unique
   private void lunar$renderHighlightPass(AvatarRenderState var1, PoseStack var2, Runnable var3, Runnable var4) {
      OCHHHRRCORHOOIICIROCOCIORICCOH var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().COCOCIHIROOCIOIIROROOHROHIHCOR();
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var6 = var5.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1)
            .bridge$getUniqueID(),
         com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.CLOAK
      );
      if (var6 == null || !var5.CRRCORCHIOCRROCCCHRORCOORCCRCI(var6)) {
         List var7 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .COCOCIHIROOCIOIIROROOHROHIHCOR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1)
                  .bridge$getUniqueID(),
               com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.BACKPACK
            );
         if (var7.isEmpty()) {
            if (var6 != null && var6.CRIIHCIHOOICORIOIOIRRIHCRHHIHC().HCRHCIRHCOHHOOICCHHORHHCRHIHRO()) {
               var3.run();
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var8 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI((CCCRIROROCORHRRIIOCIOHRCROIOHH)var2)
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                  .IHHCOROIHIRCROIHHCRIHOOCCCRHOR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, var6.CRIIHCIHOOICORIOIOIRRIHCRHHIHC(), var4);
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Unique
   private void lunar$fixCapeModel$v1_21_2(PlayerCapeModel<AvatarRenderState> var1) {
      var1.cape.x = var1.cape.x + var1.body.x;
      var1.cape.y = var1.cape.y + var1.body.y;
      var1.cape.z = var1.cape.z + var1.body.z;
      var1.cape.xRot = var1.cape.xRot - var1.body.xRot;
      var1.cape.yRot = var1.cape.yRot - var1.body.yRot;
      var1.cape.zRot = var1.cape.zRot - var1.body.zRot;
      var1.cape.xScale$v1_19_pre = var1.cape.xScale$v1_19_pre * var1.body.xScale$v1_19_pre;
      var1.cape.xScale$v1_19_pre = var1.cape.xScale$v1_19_pre * var1.body.xScale$v1_19_pre;
      var1.cape.xScale$v1_19_pre = var1.cape.xScale$v1_19_pre * var1.body.xScale$v1_19_pre;
   }

   static {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         lunar$capeTexture_v1_21_9 = null;
      } else {
         lunar$capeTexture = null;
      }
   }
}
