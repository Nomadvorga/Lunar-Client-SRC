package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.client.util.RIHOIOIHIIHHORRORRIICOCHRCIIII;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_16_1;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Display.BillboardConstraints;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin(
   value = {EntityRenderer_v1_16_1.class},
   priority = 10100
)
public abstract class CIORRIHHOHCOOOHRIIRORCORIIOIRH<T extends Entity> {
   @Final
   @Shadow
   public EntityRenderDispatcher entityRenderDispatcher;

   @Shadow
   public abstract Font getFont();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Redirect(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderer_v1_16_1;shouldShowName(Lnet/minecraft/world/entity/Entity;)Z"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private boolean lunar$doNametagRenderingLater(EntityRenderer_v1_16_1<T> var1, T var2) {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"renderNameTag$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderNameTag$v1_16_1(T var1, Component var2, PoseStack var3, MultiBufferSource var4, int var5, CallbackInfo var6) {
      if (var1 instanceof AbstractClientPlayer) {
         var6.cancel();
      } else if (var1 instanceof LivingEntity var7) {
         LivingEntity var8 = (LivingEntity)(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var7
         );
         com.moonsworth.lunar.lib.adventure.text.Component var9 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var8)
            .bridge$getDisplayNameComponent();
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.getFont(),
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var8,
            var3,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4,
            var5,
            (List<com.moonsworth.lunar.lib.adventure.text.Component>)RIHOIOIHIIHHORRORRIICOCHRCIIII.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               LinkedList::new, var1x -> var1x.add(var9)
            ),
            var9
         );
         var6.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Inject(
      method = {"renderNameTag$v1_20_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderNameTag$v1_20_5(T var1, Component var2, PoseStack var3, MultiBufferSource var4, int var5, float var6, CallbackInfo var7) {
      if (var1 instanceof AbstractClientPlayer) {
         var7.cancel();
      } else if (var1 instanceof LivingEntity var8) {
         LivingEntity var9 = (LivingEntity)(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var8
         );
         com.moonsworth.lunar.lib.adventure.text.Component var10 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var9)
            .bridge$getDisplayNameComponent();
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.getFont(),
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var9,
            var3,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4,
            var5,
            (List<com.moonsworth.lunar.lib.adventure.text.Component>)RIHOIOIHIIHHORRORRIICOCHRCIIII.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               LinkedList::new, var1x -> var1x.add(var10)
            ),
            var10
         );
         var7.cancel();
      }
   }

   @Inject(
      method = {"getPackedLightCoords"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$xrayEntityLight(T var1, float var2, CallbackInfoReturnable<Integer> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      if (var4.isEnabled() && var4.IIOOORORRCHOCCIHHHOCIIIHHIICRR()) {
         var3.setReturnValue(15728880);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Inject(
      method = {"shouldRender"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cullDisplayEntities(T var1, Frustum var2, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CULL_DISPLAY_ENTITIES
            .isEnabled()
         && var1 instanceof Display var10
         && var1.noCulling$v1_16_1
         && ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var10)
               .bridge$getBillboardConstraints()
            == BillboardConstraints.CENTER) {
         Vector3f var11 = this.entityRenderDispatcher.camera.forwards$v1_19_3;
         double var12 = (var1.getX() - var3) * (double)var11.x() + (var1.getY() - var5) * (double)var11.y() + (var1.getZ() - var7) * (double)var11.z();
         if (var12 < 0.0) {
            if (var10 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var14
               && com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var14.bridge$getItemStack()
               )) {
               return;
            }

            var9.setReturnValue(false);
         }
      }
   }
}
