package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.lunarclient.apollo.module.coloredfire.ColoredFireModule;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ShapeRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.HitboxRenderState;
import net.minecraft.client.renderer.entity.state.HitboxesRenderState;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.phys.AABB;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({EntityRenderDispatcher.class})
public abstract class OOIOHIROHHHOCIRHHIIIRROOOCHOCR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Unique
   private static final Material LUNAR$FIRE_MATERIAL_0 = new Material(TextureAtlas.LOCATION_BLOCKS, Identifier.newInstance("minecraft", "block/fire_0"));
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Unique
   private static final Material LUNAR$FIRE_MATERIAL_1 = new Material(TextureAtlas.LOCATION_BLOCKS, Identifier.newInstance("minecraft", "block/fire_1"));
   @Unique
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$currentRenderEntity;
   @Unique
   private static com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$hitboxConfiguration;
   @Unique
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH lunar$hitboxEntity;

   @Shadow
   public static void renderShadow$v1_16_1(PoseStack var0, MultiBufferSource var1, Entity var2, float var3, float var4, LevelReader var5, float var6) {
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"renderShadow$v1_16_1", "renderShadow$v1_21_2", "renderShadow$v1_21_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$onRenderEntityShadow(CallbackInfo var0) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .HROCCCOICCRCCOIHOHOHCIIHRCOCHC()) {
         var0.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$onRender$v1_16_1(
      Entity var1, double var2, double var4, double var6, float var8, float var9, PoseStack var10, MultiBufferSource var11, int var12, CallbackInfo var13
   ) {
      if (Minecraft.getInstance().player != null && var1 instanceof AbstractHorse && var1 == Minecraft.getInstance().player.getVehicle()) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .RRHROOCROHIROIORRIROHOORHRIROI(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$onRender$v1_16_1$post(
      Entity var1, double var2, double var4, double var6, float var8, float var9, PoseStack var10, MultiBufferSource var11, int var12, CallbackInfo var13
   ) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .RRHROOCROHIROIORRIROHOORHRIROI(false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapOperation(
      method = {"submit$v1_21_9", "submit$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitFlame(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lorg/joml/Quaternionf;)V"
      )}
   )
   private void lunar$onSubmitFlame(SubmitNodeCollector var1, PoseStack var2, EntityRenderState var3, Quaternionf var4, Operation<Void> var5) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .IRRROCROHRHIIHCIRHIIOOCHROHOII()) {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapOperation(
      method = {"submit$v1_21_9", "submit$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitShadow(Lcom/mojang/blaze3d/vertex/PoseStack;FLjava/util/List;)V"
      )}
   )
   private void lunar$onSubmitShadow(SubmitNodeCollector var1, PoseStack var2, float var3, List var4, Operation<Void> var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .HROCCCOICCRCCOIHOHOHCIIHRCOCHC()) {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   private TextureAtlasSprite apollo$renderFlameSprite(Material var1, Material var2) {
      Material var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ColoredFireModule.class)
         .filter(
            var0 -> lunar$currentRenderEntity != null
                  && ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0)
                     .ORHIICHHOORORCHROCCICIIICCRHHI(lunar$currentRenderEntity)
         )
         .map(var1x -> var2)
         .orElse(var1);
      return var3.sprite$v1_16_1();
   }

   @Unique
   private static int apollo$extractColor(int var0, Function<Integer, Integer> var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ColoredFireModule.class)
         .map(
            var0x -> lunar$currentRenderEntity != null
                  ? ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0x)
                     .CIHOHRHCCIIHROIICOIICCHCHRHHOH(lunar$currentRenderEntity)
                  : -1
         )
         .filter(var0x -> var0x != 1)
         .<Integer>map(var1)
         .orElse(var0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 19
   )
   @Inject(
      method = {"renderFlame$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$renderFlame$v1_16(PoseStack var1, MultiBufferSource var2, Entity var3, CallbackInfo var4) {
      lunar$currentRenderEntity = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .IRRROCROHRHIIHCIRHIIOOCHROHOII()) {
         var4.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20,
      max = 25
   )
   @Inject(
      method = {"renderFlame$v1_20_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$renderFlame$v1_20_3(PoseStack var1, MultiBufferSource var2, Entity var3, Quaternionf var4, CallbackInfo var5) {
      lunar$currentRenderEntity = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .IRRROCROHRHIIHCIRHIIOOCHROHOII()) {
         var5.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"renderFlame$v1_21_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$renderFlame$v1_21_2(PoseStack var1, MultiBufferSource var2, EntityRenderState var3, Quaternionf var4, CallbackInfo var5) {
      lunar$currentRenderEntity = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .IRRROCROHRHIIHCIRHIIOOCHROHOII()) {
         var5.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Redirect(
      method = {"renderFlame$v1_16_1", "renderFlame$v1_20_3", "renderFlame$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/resources/model/Material;sprite$v1_16_1()Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;",
         ordinal = 0
      )}
   )
   private TextureAtlasSprite apollo$renderFlame$sprite0(Material var1) {
      return this.apollo$renderFlameSprite(var1, LUNAR$FIRE_MATERIAL_0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Redirect(
      method = {"renderFlame$v1_16_1", "renderFlame$v1_20_3", "renderFlame$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/resources/model/Material;sprite$v1_16_1()Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;",
         ordinal = 1
      )}
   )
   private TextureAtlasSprite apollo$renderFlame$sprite1(Material var1) {
      return this.apollo$renderFlameSprite(var1, LUNAR$FIRE_MATERIAL_1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @ModifyConstant(
      method = {"fireVertex$v1_16_1"},
      constant = {@Constant(
         intValue = 255,
         ordinal = 0
      )}
   )
   @Dynamic
   private static int apollo$fireVertex$red$v1_16(int var0) {
      return apollo$extractColor(var0, com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR::IRCORCHOIHICRIHORORCIHIRCIIIIR);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @ModifyConstant(
      method = {"fireVertex$v1_16_1"},
      constant = {@Constant(
         intValue = 255,
         ordinal = 1
      )}
   )
   @Dynamic
   private static int apollo$fireVertex$green$v1_16(int var0) {
      return apollo$extractColor(var0, com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR::OCCRHIHORRIHIRRCCORROCOHROHOHH);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @ModifyConstant(
      method = {"fireVertex$v1_16_1"},
      constant = {@Constant(
         intValue = 255,
         ordinal = 2
      )}
   )
   @Dynamic
   private static int apollo$fireVertex$blue$v1_16(int var0) {
      return apollo$extractColor(var0, com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR::IHRCCHCOHHOIIIIHRICHOHHHCRIHRI);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 32
   )
   @ModifyConstant(
      method = {"fireVertex$v1_16_1"},
      constant = {@Constant(
         intValue = -1,
         ordinal = 0
      )}
   )
   private static int apollo$fireVertex$v1_21(int var0) {
      return lunar$currentRenderEntity == null
         ? var0
         : 0xFF000000
            | OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(ColoredFireModule.class)
               .map(
                  var0x -> ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0x)
                        .CIHOHRHCCIIHROIICOIICCHCHRHHOH(lunar$currentRenderEntity)
               )
               .orElse(var0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"renderFlame$v1_16_1", "renderFlame$v1_20_3", "renderFlame$v1_21_2"},
      at = {@At("TAIL")}
   )
   private void apollo$renderFlame$tail(CallbackInfo var1) {
      lunar$currentRenderEntity = null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Redirect(
      method = {"renderHitbox$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;renderBox$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/entity/Entity;FFF)V",
         ordinal = 0
      )}
   )
   private void lunar$customHitbox(EntityRenderDispatcher var1, PoseStack var2, VertexConsumer var3, Entity var4, float var5, float var6, float var7) {
      AABB var8 = var4.getBoundingBox().move(-var4.getX(), -var4.getY(), -var4.getZ());
      lunar$hitboxMod$renderLineBox(var2, var3, var8);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Redirect(
      method = {"renderHitbox$v1_17_0", "renderHitbox$v1_21_0", "renderHitbox$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLineBox$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/phys/AABB;FFFF)V",
         ordinal = 0
      )}
   )
   private static void lunar$customHitbox$v1_17_0(
      PoseStack var0, VertexConsumer var1, AABB var2, float var3, float var4, float var5, float var6, PoseStack var7, VertexConsumer var8, Entity var9
   ) {
      lunar$hitboxMod$renderLineBox(var0, var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 28
   )
   @Redirect(
      method = {"renderHitbox$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ShapeRenderer;renderLineBox$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/phys/AABB;FFFF)V",
         ordinal = 0
      )}
   )
   @Dynamic
   private static void lunar$customHitbox$v1_21_2(
      PoseStack var0, VertexConsumer var1, AABB var2, float var3, float var4, float var5, float var6, PoseStack var7, VertexConsumer var8, Entity var9
   ) {
      lunar$hitboxMod$renderLineBox(var0, var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @WrapOperation(
      method = {"renderHitbox$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ShapeRenderer;renderLineBox$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;DDDDDDFFFF)V",
         ordinal = 0
      )}
   )
   @Dynamic
   private static void lunar$customHitbox$v1_21_5(
      PoseStack var0,
      VertexConsumer var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      float var14,
      float var15,
      float var16,
      float var17,
      Operation<Void> var18
   ) {
      boolean var19 = Math.abs(Math.abs(var10 - var4) - 0.02) < 1.0E-6;
      if (var19) {
         var18.call(new Object[]{var0, var1, var2, var4, var6, var8, var10, var12, var14, var15, var16, var17});
      } else {
         lunar$hitboxMod$renderLineBox(var0, var1, var2, var4, var6, var8, var10, var12);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Unique
   private static void lunar$hitboxMod$renderLineBox(PoseStack var0, VertexConsumer var1, AABB var2) {
      lunar$hitboxMod$renderLineBox(var0, var1, var2.minX, var2.minY, var2.minZ, var2.maxX, var2.maxY, var2.maxZ);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Unique
   private static void lunar$hitboxMod$renderLineBox(
      PoseStack var0, VertexConsumer var1, double var2, double var4, double var6, double var8, double var10, double var12
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      if (var14.isEnabled() && lunar$hitboxConfiguration != null) {
         int var15 = lunar$hitboxConfiguration.CRORHCOICCROICICCIOHROHOCIROOR(lunar$hitboxEntity).IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(0.0F);
         float var16 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var15);
         float var17 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var15);
         float var18 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var15);
         float var19 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(var15);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            LevelRenderer.renderLineBox$v1_16_1(var0, var1, var2, var4, var6, var8, var10, var12, var16, var17, var18, var19, var16, var17, var18);
         } else {
            ShapeRenderer.renderLineBox$v1_21_2(var0, var1, var2, var4, var6, var8, var10, var12, var16, var17, var18, var19, var16, var17, var18);
         }
      }
   }

   @Unique
   private static void lunar$handleViewVec(CallbackInfo var0) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      if (var1.isEnabled() && lunar$hitboxConfiguration != null && !(Boolean)lunar$hitboxConfiguration.OHHCCOCRRICRRCICRICOROCORRRHOI().get()) {
         var0.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @Inject(
      method = {"renderHitboxesAndViewVector$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ShapeRenderer;renderVector$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lorg/joml/Vector3f;Lnet/minecraft/world/phys/Vec3;I)V"
      )},
      cancellable = true
   )
   @Group(
      name = "lunar.hitboxMod.onRenderDebugBoundingBox",
      min = 1,
      max = 1
   )
   private static void lunar$onRenderDebugBoundingBox$getLook$v1_21_5(
      PoseStack var0, HitboxesRenderState var1, VertexConsumer var2, float var3, CallbackInfo var4
   ) {
      lunar$handleViewVec(var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 28
   )
   @Inject(
      method = {"renderHitbox$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;getViewVector(F)Lnet/minecraft/world/phys/Vec3;"
      )},
      cancellable = true
   )
   @Group(
      name = "lunar.hitboxMod.onRenderDebugBoundingBox",
      min = 1,
      max = 1
   )
   private static void lunar$onRenderDebugBoundingBox$getLook$v1_21(
      PoseStack var0, VertexConsumer var1, Entity var2, float var3, float var4, float var5, float var6, CallbackInfo var7
   ) {
      lunar$handleViewVec(var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 23
   )
   @Inject(
      method = {"renderHitbox$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;getViewVector(F)Lnet/minecraft/world/phys/Vec3;"
      )},
      cancellable = true
   )
   @Group(
      name = "lunar.hitboxMod.onRenderDebugBoundingBox",
      min = 1,
      max = 1
   )
   private static void lunar$onRenderDebugBoundingBox$getLook$v1_17(PoseStack var0, VertexConsumer var1, Entity var2, float var3, CallbackInfo var4) {
      lunar$handleViewVec(var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"renderHitbox$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;getViewVector(F)Lnet/minecraft/world/phys/Vec3;"
      )},
      cancellable = true
   )
   @Group(
      name = "lunar.hitboxMod.onRenderDebugBoundingBox",
      min = 1,
      max = 1
   )
   private void lunar$onRenderDebugBoundingBox$getLook$v1_16(PoseStack var1, VertexConsumer var2, Entity var3, float var4, CallbackInfo var5) {
      lunar$handleViewVec(var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @Inject(
      method = {"renderHitbox$v1_21_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @Group(
      name = "lunar.hitboxMod.onRenderDebugBoundingBox.head",
      min = 1,
      max = 1
   )
   private static void lunar$onRenderDebugBoundingBox$head$v1_21_5(PoseStack var0, VertexConsumer var1, HitboxRenderState var2, CallbackInfo var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var2;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      lunar$hitboxConfiguration = var5.RHCORRICRCCROICIRHOCRCOCRCRIRO(var4.bridge$getEntityConfigurationName());
      lunar$hitboxEntity = var4.bridge$getEntity();
      lunar$onRenderDebugBoundingBox$head(var3, var5, var4.bridge$getEntity());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 28
   )
   @Inject(
      method = {"renderHitbox$v1_21_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @Group(
      name = "lunar.hitboxMod.onRenderDebugBoundingBox.head",
      min = 1,
      max = 1
   )
   private static void lunar$onRenderDebugBoundingBox$head$v1_21(
      PoseStack var0, VertexConsumer var1, Entity var2, float var3, float var4, float var5, float var6, CallbackInfo var7
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var9 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2;
      lunar$hitboxConfiguration = var8.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var9);
      lunar$hitboxEntity = var9;
      lunar$onRenderDebugBoundingBox$head(var7, var8, var9);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 23
   )
   @Inject(
      method = {"renderHitbox$v1_17_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @Group(
      name = "lunar.hitboxMod.onRenderDebugBoundingBox.head",
      min = 1,
      max = 1
   )
   private static void lunar$onRenderDebugBoundingBox$head$v1_17(PoseStack var0, VertexConsumer var1, Entity var2, float var3, CallbackInfo var4) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2;
      lunar$hitboxConfiguration = var5.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2
      );
      lunar$hitboxEntity = var6;
      lunar$onRenderDebugBoundingBox$head(var4, var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"renderHitbox$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @Group(
      name = "lunar.hitboxMod.onRenderDebugBoundingBox.head",
      min = 1,
      max = 1
   )
   private void lunar$onRenderDebugBoundingBox$head$v1_16(PoseStack var1, VertexConsumer var2, Entity var3, float var4, CallbackInfo var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3;
      lunar$hitboxConfiguration = var6.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3
      );
      lunar$hitboxEntity = var7;
      lunar$onRenderDebugBoundingBox$head(var5, var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @WrapOperation(
      method = {"renderHitbox$v1_17_0", "renderHitbox$v1_16_1", "renderHitbox$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLineBox$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;DDDDDDFFFF)V",
         ordinal = 0
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ShapeRenderer;renderLineBox$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;DDDDDDFFFF)V",
         ordinal = 0
      )},
      require = 1,
      allow = 1
   )
   @Dynamic
   private static void lunar$onRenderDebugBoundingBox$renderLineBox$v1_17(
      PoseStack var0,
      VertexConsumer var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      float var14,
      float var15,
      float var16,
      float var17,
      Operation<Void> var18
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var19 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RIRRCOORIHCCRHHRCOHROOORHORCCO();
      if (var19.isEnabled() && (Boolean)lunar$hitboxConfiguration.OHHCCOCRRICRRCICRICOROCORRRHOI().get()) {
         var18.call(new Object[]{var0, var1, var2, var4, var6, var8, var10, var12, var14, var15, var16, var17});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @WrapOperation(
      method = {"renderHitbox$v1_21_0", "renderHitbox$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ShapeRenderer;renderLineBox$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;DDDDDDFFFF)V",
         ordinal = 0
      )},
      require = 1,
      allow = 1
   )
   @Dynamic
   private static void lunar$onRenderDebugBoundingBox$renderLineBox$v1_21_2(
      PoseStack var0,
      VertexConsumer var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      float var14,
      float var15,
      float var16,
      float var17,
      Operation<Void> var18
   ) {
      boolean var19 = Math.abs(Math.abs(var10 - var4) - 0.02) < 1.0E-6;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 && !var19) {
         var18.call(new Object[]{var0, var1, var2, var4, var6, var8, var10, var12, var14, var15, var16, var17});
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var20 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RIRRCOORIHCCRHHRCOHROOORHORCCO();
         if (var20.isEnabled() && lunar$hitboxConfiguration != null && (Boolean)lunar$hitboxConfiguration.OHHCCOCRRICRRCICRICOROCORRRHOI().get()) {
            var18.call(new Object[]{var0, var1, var2, var4, var6, var8, var10, var12, var14, var15, var16, var17});
         }
      }
   }

   @Unique
   private static void lunar$onRenderDebugBoundingBox$head(
      CallbackInfo var0,
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      if (var2.bridge$getUniqueID()
         .equals(
            com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRHOHRIROCIIRIHIICRIRHRIICORHH()
               .bridge$getUniqueID()
         )) {
         var0.cancel();
      } else {
         if (var1.isEnabled() && lunar$hitboxConfiguration != null && !lunar$hitboxConfiguration.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var2)) {
            var0.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;renderShadow$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/world/entity/Entity;FFLnet/minecraft/world/level/LevelReader;F)V"
      )}
   )
   private void lunar$raiseShadow$v1_16_1(
      PoseStack var1, MultiBufferSource var2, Entity var3, float var4, float var5, LevelReader var6, float var7, Operation<Void> var8
   ) {
      var1.translate(0.0, 0.03, 0.0);
      var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      var1.translate(0.0, -0.03, 0.0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 28
   )
   @WrapOperation(
      method = {"render$v1_21_2(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/EntityRenderer_v1_21_2;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;renderShadow$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;FFLnet/minecraft/world/level/LevelReader;F)V"
      )}
   )
   @Dynamic
   private void lunar$raiseShadow$v1_21_2(
      PoseStack var1, MultiBufferSource var2, EntityRenderState var3, float var4, float var5, LevelReader var6, float var7, Operation<Void> var8
   ) {
      var1.translate(0.0, 0.03, 0.0);
      var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      var1.translate(0.0, -0.03, 0.0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @WrapOperation(
      method = {"render$v1_21_5(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;DDDLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/EntityRenderer_v1_21_2;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;renderShadow$v1_21_5(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;FLnet/minecraft/world/level/LevelReader;F)V"
      )}
   )
   private void lunar$raiseShadow$v1_21_5(
      PoseStack var1, MultiBufferSource var2, EntityRenderState var3, float var4, LevelReader var5, float var6, Operation<Void> var7
   ) {
      var1.translate(0.0, 0.03, 0.0);
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      var1.translate(0.0, -0.03, 0.0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"shouldRender$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private <E extends Entity> void lunar$shouldRender$v1_16_1(E var1, Frustum var2, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1
               )
         );
      if (var10 != null && var10.isCancelled()) {
         var9.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"shouldRender$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private <E extends Entity> void lunar$shouldRender$v26_3(
      E var1, Frustum var2, double var3, double var5, double var7, float var9, CallbackInfoReturnable<Boolean> var10
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1
               )
         );
      if (var11 != null && var11.isCancelled()) {
         var10.setReturnValue(false);
      }
   }
}
