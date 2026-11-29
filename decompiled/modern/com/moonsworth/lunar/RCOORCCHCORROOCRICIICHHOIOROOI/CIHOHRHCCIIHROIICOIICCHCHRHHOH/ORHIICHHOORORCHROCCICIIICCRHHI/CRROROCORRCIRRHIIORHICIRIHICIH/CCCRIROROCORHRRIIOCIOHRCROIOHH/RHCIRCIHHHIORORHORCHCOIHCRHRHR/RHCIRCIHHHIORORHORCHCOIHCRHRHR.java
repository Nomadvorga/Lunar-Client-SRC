package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.entity.layers.CapeLayer_v1_16_1;
import net.minecraft.client.renderer.entity.layers.RenderLayer_v1_16_1;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.entity.player.PlayerSkin;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 6,
   max = 25
)
@Mixin({CapeLayer_v1_16_1.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends RenderLayer_v1_16_1<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Unique
   private static Identifier lunar$capeTexture = null;
   @Unique
   private boolean lunar$doHighlightPass = true;

   @Shadow
   public abstract void render(
      PoseStack var1, MultiBufferSource var2, int var3, AbstractClientPlayer var4, float var5, float var6, float var7, float var8, float var9, float var10
   );

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @Redirect(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;getCloakTextureLocation$v1_16_1()Lnet/minecraft/resources/Identifier;"
      )}
   )
   private Identifier lunar$getCloakTextureLocation$v1_16_1(AbstractClientPlayer var1) {
      return this.lunar$getCloakTextureLocation(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @WrapOperation(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;getSkin$v1_20_2()Lnet/minecraft/world/entity/player/PlayerSkin;"
      )}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private PlayerSkin lunar$getCloakTextureLocation$v1_20_2$getSkin(
      AbstractClientPlayer var1, Operation<PlayerSkin> var2, @Share("skin") LocalRef<PlayerSkin> var3
   ) {
      PlayerSkin var4 = (PlayerSkin)var2.call(new Object[]{var1});
      lunar$capeTexture = var4.capeTexture$v1_20_2;
      var3.set(var4);
      ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4).bridge$setCapeTexture$v1_20_2(this.lunar$getCloakTextureLocation(var1, var4::capeTexture$v1_20_2));
      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Inject(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V"},
      at = {@At("RETURN")}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   public void lunar$getCloakTextureLocation$v1_20_2$return(CallbackInfo var1, @Share("skin") LocalRef<PlayerSkin> var2) {
      if (var2.get() != null) {
         ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var2.get()).bridge$setCapeTexture$v1_20_2(lunar$capeTexture);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @WrapOperation(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;getLocationCape()Lnet/minecraft/resources/Identifier;"
      )}
   )
   @RCOORCCHCORROOCRICIICHHOIOROOI(
      present = {"optifine"}
   )
   public Identifier lunar$getCloakTextureLocation$v1_20_2$optifine(AbstractClientPlayer var1, Operation<Identifier> var2) {
      return this.lunar$getCloakTextureLocation(var1, () -> (Identifier)var2.call(new Object[]{var1}));
   }

   @Unique
   @Nullable
   public Identifier lunar$getCloakTextureLocation(AbstractClientPlayer var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
         ? this.lunar$getCloakTextureLocation(var1, () -> var1.getSkin$v1_20_2().capeTexture$v1_20_2())
         : this.lunar$getCloakTextureLocation(var1, var1::getCloakTextureLocation$v1_16_1);
   }

   @Unique
   @Nullable
   public Identifier lunar$getCloakTextureLocation(AbstractClientPlayer var1, Supplier<Identifier> var2) {
      com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1
         )
         .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
      return var3 == null ? (Identifier)var2.get() : (Identifier)var3.RIHOHHOCHRCICOOICCOICCIRRCRICO();
   }

   @Redirect(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;isModelPartShown$v1_16_1(Lnet/minecraft/world/entity/player/PlayerModelPart;)Z"
      )}
   )
   private boolean lunar$isWearing(AbstractClientPlayer var1, PlayerModelPart var2) {
      if (var2 != PlayerModelPart.CAPE) {
         return var1.isModelPartShown$v1_16_1(var2);
      } else {
         com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1
            )
            .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1;
         if (var4.bridge$isEmoting()) {
            com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = (com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.bridge$getEmoteController();
            if (var5 != null && !var5.IOCRCIHCCHIOIHIOHHOHHCCHRIROCH()) {
               return false;
            }
         }

         if (var3 != null) {
            return !var3.ICOCCHCOCRHOHHHIRICOIHIRIICOOH();
         } else {
            return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1)
                  .bridge$isDummyMannequin()
               ? false
               : var1.isModelPartShown$v1_16_1(var2);
         }
      }
   }

   @WrapWithCondition(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/PlayerModel;renderCloak(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"
      )}
   )
   private boolean lunar$redirectRenderCloak(
      PlayerModel<AbstractClientPlayer> var1,
      PoseStack var2,
      VertexConsumer var3,
      int var4,
      int var5,
      PoseStack var6,
      MultiBufferSource var7,
      int var8,
      AbstractClientPlayer var9
   ) {
      com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var10 = com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var9
         )
         .ORRRCOHOCIOOICOIIIOHIIIROICIRR;
      if (var10 == null || !var10.OICCOOHHHROROIRIIOOIIIOIHRHOIR()) {
         return true;
      } else if (var10.ICOCCHCOCRHOHHHIRICOIHIRIICOOH()) {
         return false;
      } else {
         CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var7x -> ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var7x)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     ((PlayerModel)this.getParentModel()).cloak, var2, var7, var4, var5, var9.getUUID(), var10.RIHOHHOCHRCICOOICCOICCIRRCRICO()
                  ),
            var10
         );
         return false;
      }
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
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
      this.render(
         (PoseStack)var1.HOCOHICHOHIORIOCHOCOHOIRIOIORR(),
         (MultiBufferSource)var1.CCRIIOCIROOCIOOORCOHIOORHRHHCC().get(),
         (Integer)var1.HIOCIIIIORROOROIHOIORRIRRROHOC().get(),
         (AbstractClientPlayer)var2,
         var3,
         var4,
         var1.IOHHHIRRHCOHIHRIICIHICHCHHCRIH(),
         var5,
         var6,
         var7
      );
   }

   @Inject(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/player/AbstractClientPlayer;FFFFFF)V"},
      at = {@At("TAIL")}
   )
   private void lunar$renderHighlightPass(
      PoseStack var1,
      MultiBufferSource var2,
      int var3,
      AbstractClientPlayer var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      CallbackInfo var11
   ) {
      if (this.lunar$doHighlightPass
         && var4 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )
       {
         this.lunar$doHighlightPass = false;
         OCHHHRRCORHOOIICIROCOCIORICCOH var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().COCOCIHIROOCIOIIROROOHROHIHCOR();
         com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var13 = var12.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4)
               .bridge$getUniqueID(),
            com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.CLOAK
         );
         if (var13 != null && var12.CRRCORCHIOCRROCCCHRORCOORCCRCI(var13)) {
            return;
         }

         List var14 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .COCOCIHIROOCIOIIROROOHROHIHCOR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4)
                  .bridge$getUniqueID(),
               com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.BACKPACK
            );
         if (!var14.isEmpty()) {
            return;
         }

         if (var13 != null && var13.CRIIHCIHOOICORIOIOIRRIHCRHHIHC().HCRHCIRHCOHHOOICCHHORHHCRHIHRO()) {
            if (var2 instanceof BufferSource var15) {
               var15.endBatch();
            }

            OOIOHIROHHHOCIRHHIIIRROOOCHOCR var16 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .OROIHROHIRIOOOCCICOOOICHRCOCHI((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1)
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
            com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
               .IHHCOROIHIRCROIHHCRIHOOCCCRHOR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var16, var13.CRIIHCIHOOICORIOIOIRRIHCRHHIHC(), () -> {
                  this.render(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
                  if (var2 instanceof BufferSource var11x) {
                     var11x.endBatch();
                  }
               });
         }

         this.lunar$doHighlightPass = true;
      }
   }
}
