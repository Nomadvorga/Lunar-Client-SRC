package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.Component;
import java.util.Collection;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.EntityDamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.LivingEntity.SwingState;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.PlayerTeam;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LivingEntity.class})
public abstract class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
   extends Entity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Shadow
   public int hurtTime;
   @Shadow
   public int deathTime;
   @Shadow
   public LivingEntity lastHurtMob;
   @Shadow
   public int lastHurtMobTimestamp;
   @Shadow
   public int noJumpDelay;
   @Shadow
   public float yHeadRot;
   @Shadow
   public float yHeadRotO;
   @Shadow
   public float yBodyRotO;
   @Shadow
   public float zza;
   @Shadow
   public float xxa;
   @Shadow
   public boolean jumping;
   @Shadow
   public float yBodyRot;
   @Unique
   private float lunar$health;
   @Shadow
   public int hurtDuration;
   @Shadow
   @Final
   public SwingState swingState$v26_3;
   @Unique
   private float lunar$scale = 1.0F;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private boolean bridge$checkingIfCanAttack;

   @Shadow
   public abstract Collection<MobEffectInstance> getActiveEffects();

   @Shadow
   public abstract float getHealth();

   @Shadow
   public abstract float getMaxHealth();

   @Shadow
   public abstract void jumpFromGround();

   @Shadow
   public abstract boolean isSleeping();

   @Shadow
   public abstract ItemStack getItemBySlot(EquipmentSlot var1);

   @Shadow
   public abstract int getArmorValue();

   @Shadow
   public abstract ItemStack getMainHandItem();

   @Shadow
   public abstract boolean isVisuallySwimming();

   @Shadow
   public abstract boolean isFallFlying();

   @Shadow
   public abstract int getCurrentSwingDuration$v1_16_1();

   @Shadow
   public abstract boolean hasEffect$v1_16_1(MobEffect var1);

   @Shadow
   public abstract boolean hasEffect$v1_20_5(Holder<MobEffect> var1);

   @Shadow
   public abstract MobEffectInstance getEffect$v1_16_1(MobEffect var1);

   @Shadow
   public abstract MobEffectInstance getEffect$v1_20_5(Holder<MobEffect> var1);

   @Shadow
   public abstract float getScale();

   @Shadow
   public abstract void calculateEntityAnimation$v1_16_1(LivingEntity var1, boolean var2);

   @Shadow
   public abstract void calculateEntityAnimation$v1_19_4(boolean var1);

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(EntityType<?> var1, Level var2) {
      super(var1, var2);
   }

   @Shadow
   public abstract boolean isBaby();

   @Shadow
   public abstract boolean isAutoSpinAttack();

   @Shadow
   @Nullable
   public abstract Direction getBedOrientation();

   @Shadow
   public abstract boolean canAttackType$v1_16_1(EntityType<?> var1);

   @Shadow
   public abstract boolean canAttack(LivingEntity var1);

   @Shadow
   public abstract boolean isBlocking();

   @Shadow
   public abstract int getModifiedSwingDuration$v26_3(SwingAnimation var1);

   public int bridge$getLastAttackerTime() {
      return this.lastHurtMobTimestamp;
   }

   public int bridge$getHurtTime() {
      return this.hurtTime;
   }

   public int bridge$getCurrentHurtTime() {
      return this.hurtTime;
   }

   public int bridge$getMaxHurtTime() {
      return this.hurtDuration;
   }

   public boolean bridge$wasJustHurt() {
      int var1 = this.bridge$getCurrentHurtTime();
      return var1 > 0 && var1 == this.bridge$getMaxHurtTime();
   }

   public float bridge$getDeathTime() {
      return (float)this.deathTime;
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> bridge$getLastAttacker() {
      return Optional.ofNullable(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.lastHurtMob
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"swing$v1_16_1(Lnet/minecraft/world/InteractionHand;Z)V"},
      at = {@At("HEAD")}
   )
   public void impl$swingItem$v1_16_1(CallbackInfo var1) {
      if (this instanceof Player) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OORCIIHOORHHCIHHHHCRCIRHOHOCOO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)this,
               false
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"swing$v26_3"},
      at = {@At("HEAD")}
   )
   public void impl$swingItem$v26_3(CallbackInfoReturnable<Boolean> var1) {
      if (this instanceof Player) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OORCIIHOORHHCIHHHHCRCIRHOHOCOO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)this,
               false
            );
      }
   }

   public boolean bridge$isPotionActive(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
            ? this.hasEffect$v1_20_5(var2.HOHIOIROICCCCCIORCCOIORHOHIHOR())
            : this.hasEffect$v1_20_5(Holder.direct((MobEffect)var1));
      } else {
         return this.hasEffect$v1_16_1((MobEffect)var1);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getActivePotionEffect(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getEffect$v1_20_5(
               var2.HOHIOIROICCCCCIORCCOIORHOHIHOR()
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getEffect$v1_20_5(
               Holder.direct((MobEffect)var1)
            );
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getEffect$v1_16_1(
            (MobEffect)var1
         );
      }
   }

   public Collection<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI> bridge$getActivePotionEffects() {
      return this.getActiveEffects();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @ModifyExpressionValue(
      method = {"forceAddEffect$v1_16_1(Lnet/minecraft/world/effect/MobEffectInstance;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
      )}
   )
   private Object lunar$inheritMaxDuration$v1_16_1(Object var1, MobEffectInstance var2) {
      return this.lunar$inheritMaxDuration(var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @ModifyExpressionValue(
      method = {"forceAddEffect$v1_17_0(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
      )}
   )
   private Object lunar$inheritMaxDuration$v1_17_0(Object var1, MobEffectInstance var2, Entity var3) {
      return this.lunar$inheritMaxDuration(var1, var2);
   }

   @Unique
   private Object lunar$inheritMaxDuration(Object var1, MobEffectInstance var2) {
      if (var1 instanceof MobEffectInstance var3) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2)
            .bridge$inheritMaxDuration((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3);
      }

      return var1;
   }

   public float bridge$getHealth() {
      return this.getHealth();
   }

   public float bridge$getUnboundedHealth() {
      return this.lunar$health;
   }

   public void bridge$setUnboundedHealth(float var1) {
      this.lunar$health = var1;
   }

   public float bridge$getMaxHealth() {
      return this.getMaxHealth();
   }

   public void bridge$jumpFromGround(int var1) {
      this.jumpFromGround();
      this.noJumpDelay = var1;
   }

   public boolean bridge$isSleeping() {
      return this.isSleeping();
   }

   public float bridge$getBodyRot() {
      return this.yBodyRot;
   }

   public boolean bridge$isInLava() {
      return this.isInLava();
   }

   public int bridge$getArmSwingAnimationEnd() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         SwingAnimation var1 = this.swingState$v26_3.currentSwing != null ? this.swingState$v26_3.currentSwing.animation() : SwingAnimation.DEFAULT;
         return this.getModifiedSwingDuration$v26_3(var1);
      } else {
         return this.getCurrentSwingDuration$v1_16_1();
      }
   }

   public float bridge$getPreviousRotationYawOffset() {
      return this.yRotO;
   }

   public void bridge$setBodyYRot(float var1) {
      this.yBodyRot = var1;
   }

   public float bridge$getRotationYawHead() {
      return this.yHeadRot;
   }

   public void bridge$setRotationYawHead(float var1) {
      this.yHeadRot = var1;
   }

   public float bridge$getPrevRotationYawHead() {
      return this.yHeadRotO;
   }

   public void bridge$setPrevRotationYawHead(float var1) {
      this.yHeadRotO = var1;
   }

   public float bridge$getPrevRenderYawOffset() {
      return this.yBodyRotO;
   }

   public float bridge$getMoveForward() {
      return this.zza;
   }

   public void bridge$setMoveForward(float var1) {
      this.zza = var1;
   }

   public void bridge$setMoveStrafing(float var1) {
      this.xxa = var1;
   }

   public void bridge$setJumping(boolean var1) {
      this.jumping = var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getEquipmentInSlot(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH var1
   ) {
      EquipmentSlot var2 = switch (var1) {
         case MAINHAND -> EquipmentSlot.MAINHAND;
         case OFFHAND -> EquipmentSlot.OFFHAND;
         case FEET -> EquipmentSlot.FEET;
         case LEGS -> EquipmentSlot.LEGS;
         case CHEST -> EquipmentSlot.CHEST;
         case HEAD -> EquipmentSlot.HEAD;
         default -> throw new IncompatibleClassChangeError();
      };
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.getItemBySlot(var2);
   }

   public int bridge$getTotalArmorValue() {
      return this.getArmorValue();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getHeldItem() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.getMainHandItem();
   }

   public void bridge$setRotationYaw(double var1) {
      this.yRot = (float)var1;
   }

   public boolean bridge$isSwimming() {
      return this.isVisuallySwimming() || this.isVisuallyCrawling();
   }

   public boolean bridge$isElytraFlying() {
      return this.isFallFlying();
   }

   public String bridge$getDisplayName() {
      return this.getDisplayName().getString();
   }

   public Component bridge$getDisplayNameComponent() {
      PlayerTeam var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
         var1 = this.getTeam$v1_20_3();
      } else {
         var1 = (PlayerTeam)this.getTeam$v1_16_1();
      }

      Object var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         var2 = PlayerTeam.formatNameForTeam$v1_19_pre(var1, this.getName());
      } else {
         var2 = PlayerTeam.formatNameForTeam$v1_16_1(var1, this.getName());
      }

      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2
      );
   }

   public Component bridge$getDisplayNameComponentWithHover() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getDisplayName()
      );
   }

   public long bridge$getLastAttackedMillis() {
      return com.moonsworth.lunar.client.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHOCCRHIIHHCOCRHHCCICROIHRORCC(this)
         .CHRCRRHOHRRROOIHOCRHROOHOOORRR();
   }

   public long bridge$getLastHurtMillis() {
      return com.moonsworth.lunar.client.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHOCCRHIIHHCOCRHHCCICROIHRORCC(this)
         .IICHOCOIRIHIOHCOOIICCCRICRHIIR();
   }

   public long bridge$getLastDamagedMillis() {
      return com.moonsworth.lunar.client.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHOCCRHIIHHCOCRHHCCICROIHRORCC(this)
         .ROCORHORIOOROHIHHRRHCOCCCHOCRO();
   }

   @Inject(
      method = {"setLastHurtMob"},
      at = {@At("HEAD")}
   )
   private void lunar$setLastAttackerTime(Entity var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHOCCRHIIHHCOCRHHCCICROIHRORCC(this)
         .RRRHOHRCHOCHHCCIHCRRIOOHRICOCO(OHOIRHHIIHOICOHCOCICHIOHICCCOH.OCRHOCHCOOOHIROHCCCCHCRCHCIOHR());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"hurt$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$setLastHurtTime$v1_16_1(DamageSource var1, float var2, CallbackInfoReturnable<Boolean> var3) {
      this.lunar$setLastHurtTime(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"hurtServer$v1_21_2"},
      at = {@At("HEAD")}
   )
   private void lunar$setLastHurtTime$v1_21_2(ServerLevel var1, DamageSource var2, float var3, CallbackInfoReturnable<Boolean> var4) {
      this.lunar$setLastHurtTime(var2);
   }

   @Unique
   private void lunar$setLastHurtTime(DamageSource var1) {
      if (this.bridge$getWorld().bridge$isRemote()) {
         boolean var2;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
            var2 = var1.causingEntity$v1_19_4 != null;
         } else {
            var2 = var1 instanceof EntityDamageSource;
         }

         if (var2) {
            com.moonsworth.lunar.client.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHOCCRHIIHHCOCRHHCCICROIHRORCC(this)
               .ICRRCRCOCRCICHHROOIRIIROICCRCO(OHOIRHHIIHOICOHCOCICHIOHICCCOH.OCRHOCHCOOOHIROHCCCCHCRCHCIOHR());
         }
      }
   }

   public void bridge$calculateEntityAnimation() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15) {
         this.calculateEntityAnimation$v1_16_1((LivingEntity)this, this instanceof FlyingAnimal);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
         this.calculateEntityAnimation$v1_19_4(this instanceof FlyingAnimal);
      } else {
         this.calculateEntityAnimation$v1_19_4(this.omnidirectionalAirMover$v26_2());
      }
   }

   public float bridge$getScale() {
      return this.getScale();
   }

   public void bridge$setLunarScale(float var1) {
      this.lunar$scale = var1;
   }

   public float bridge$getLunarScale() {
      return this.lunar$scale;
   }

   public boolean bridge$isInvisibleToPlayer() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI() != null
         && this.isInvisibleTo((Player)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI());
   }

   public boolean bridge$isBaby() {
      return this.isBaby();
   }

   public boolean bridge$isAutoSpinAttack() {
      return this.isAutoSpinAttack();
   }

   public boolean bridge$canShieldBeAttacked(double var1, double var3, double var5) {
      if (!this.isBlocking()) {
         return false;
      } else {
         Vec3 var7 = this.getViewVector(1.0F);
         Vec3 var8 = this.position().subtract(new Vec3(var1, var3, var5)).normalize();
         return new Vec3(var8.x, 0.0, var8.z).dot(var7) < 0.0;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getBedOrientation() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.byId(
         this.getBedOrientation().ordinal()
      );
   }

   public boolean bridge$isHostile() {
      if (this.type.category.isFriendly) {
         return false;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI();
         if (var1 != null) {
            this.bridge$checkingIfCanAttack = true;
            boolean var2 = this.canAttack((LivingEntity)var1);
            this.bridge$checkingIfCanAttack = false;
            return var2;
         } else {
            return false;
         }
      } else {
         return this.canAttackType$v1_16_1(EntityType.PLAYER$v1_16_1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"canAttack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$canAttackCheck(LivingEntity var1, CallbackInfoReturnable<Boolean> var2) {
      if (this.bridge$checkingIfCanAttack) {
         var2.setReturnValue(true);
      }
   }
}
