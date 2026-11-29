package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.apollo.module.glow.GlowModule;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.Component;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Entity.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH,
   com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR {
   @Unique
   private static final AtomicInteger CLIENT_ENTITY_COUNTER = new AtomicInteger();
   @Shadow
   public Level level;
   @Unique
   private Component lunar$nameTagCache;
   @Unique
   private net.minecraft.network.chat.Component lunar$cacheBacking;
   @Shadow
   public float yRot;
   @Shadow
   public float xRot;

   @Shadow
   public abstract Vec3 position();

   public void bridge$decreaseEntityIdCounter() {
      CLIENT_ENTITY_COUNTER.decrementAndGet();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @WrapOperation(
      method = {"<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/concurrent/atomic/AtomicInteger;incrementAndGet()I"
      )}
   )
   private int lunar$useClientEntityIdCounter$v1_16_1(AtomicInteger var1, Operation<Integer> var2) {
      return this.level != null && this.level.isClientSide ? CLIENT_ENTITY_COUNTER.incrementAndGet() : (Integer)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/Level;getNextEntityId$v26_2()I"
      )}
   )
   private int lunar$useClientEntityIdCounter$v26_2(Level var1, Operation<Integer> var2) {
      return this.level != null && this.level.isClientSide ? CLIENT_ENTITY_COUNTER.incrementAndGet() : (Integer)var2.call(new Object[]{var1});
   }

   @ModifyReturnValue(
      method = {"getTeamColor"},
      at = {@At("RETURN")}
   )
   private int lunar$modifyGlowColor(int var1) {
      int var2 = this.bridge$getGlowingColor();
      return var2 != -1 ? var2 : var1;
   }

   @ModifyReturnValue(
      method = {"getTeamColor"},
      at = {@At("RETURN")}
   )
   private int apollo$modifyGlowColor(int var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(GlowModule.class)
         .filter(
            var1x -> ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR)var1x)
                  .RCOORCCHCORROOCRICIICHHOIOROOI(this)
         )
         .map(
            var1x -> ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR)var1x)
                  .RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(this)
         )
         .filter(var0 -> var0 != Integer.MIN_VALUE)
         .or(
            () -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
                     && com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
                        != null
                  ? com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
                     .IHCOHCICCORIIRCIRIORIICICHOIRC(this)
                  : Optional.empty()
         )
         .orElse(var1);
   }

   @ModifyReturnValue(
      method = {"isGlowing$v1_16_1", "isCurrentlyGlowing$v1_17_0"},
      at = {@At("RETURN")}
   )
   private boolean apollo$modifyGlowValue(boolean var1) {
      if (var1) {
         return true;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(GlowModule.class)
               .filter(
                  var1x -> ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR)var1x)
                        .RCOORCCHCORROOCRICIICHHOIOROOI(this)
               )
               .isPresent()
            ? true
            : OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
               && com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
                  != null
               && com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
                  .RORCHCRHRCIRHCHROIRCOCCICRHOIR(this);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 15
   )
   @Inject(
      method = {"onSyncedDataUpdated"},
      at = {@At("HEAD")}
   )
   private void lunar$onDataUpdate$v1_17_0(EntityDataAccessor<?> var1, CallbackInfo var2) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$stopTurbo();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Inject(
      method = {"onSyncedDataUpdated$v1_19_4"},
      at = {@At("HEAD")}
   )
   private void lunar$onDataUpdate$v1_20_0(List<?> var1, CallbackInfo var2) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$stopTurbo();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"setPosRaw"},
      at = {@At(
         value = "NEW",
         target = "net/minecraft/world/phys/Vec3"
      )}
   )
   private void lunar$onMove$turboEntities(double var1, double var3, double var5, CallbackInfo var7) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$stopTurbo((COIIHHICRRRHRRCHHOIIORHHICIOOO)this.position());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"setYHeadRot"},
      at = {@At("HEAD")}
   )
   private void lunar$onHeadMove$turboEntities(float var1, CallbackInfo var2) {
      if (this.level != null && this.level.isClientSide) {
         this.bridge$stopTurbo();
      }
   }

   @WrapOperation(
      method = {"baseTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;updateInWaterStateAndDoFluidPushing()Z"
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;updateFluidInteraction$v26_1()Z"
      )}
   )
   private boolean lunar$rewindSkipUpdate$water(Entity var1, Operation<Boolean> var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > 20L)
         ? false
         : (Boolean)var2.call(new Object[]{var1});
   }

   @Nullable
   @Override
   public Component lunar$getDisplayNameTag(@Nullable net.minecraft.network.chat.Component var1) {
      if (var1 == null) {
         return null;
      } else if (Objects.equals(var1, this.lunar$cacheBacking)) {
         return this.lunar$nameTagCache;
      } else {
         this.lunar$cacheBacking = var1;
         return this.lunar$nameTagCache = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventureCached(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1
         );
      }
   }

   @Inject(
      method = {"isGlowing$v1_16_1", "isCurrentlyGlowing$v1_17_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewind$highlightEntity(CallbackInfoReturnable<Boolean> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var1x -> var1x.CRRCIRHHOHICRRIIIHOHOHRRIIOOHH().IHHICRCOCHIRRHCIIRHHRHICIRIOIO() == this)) {
         var1.setReturnValue(true);
      }
   }

   @Inject(
      method = {"getTeamColor"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewind$highlightEntityColor(CallbackInfoReturnable<Integer> var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var2 != null && var2.CRRCIRHHOHICRRIIIHOHOHRRIIOOHH().IHHICRCOCHIRRHCIIRHHRHICIRIOIO() == this) {
         var1.setReturnValue(var2.CRRCIRHHOHICRRIIIHOHOHRRIIOOHH().getHighlightColor());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"setYRot$v1_17_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/entity/Entity;yRot:F",
         opcode = 181
      )}
   )
   private void lunar$detectEntityYRotation$v1_17_0(CallbackInfo var1, @Local(argsOnly = true) float var2) {
      if (var2 != this.yRot) {
         this.bridge$stopTurbo(null);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"setXRot$v1_17_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/entity/Entity;xRot:F",
         opcode = 181
      )}
   )
   private void lunar$detectEntityXRotation$v1_17_0(CallbackInfo var1, @Local(argsOnly = true) float var2) {
      if (var2 != this.xRot) {
         this.bridge$stopTurbo(null);
      }
   }
}
