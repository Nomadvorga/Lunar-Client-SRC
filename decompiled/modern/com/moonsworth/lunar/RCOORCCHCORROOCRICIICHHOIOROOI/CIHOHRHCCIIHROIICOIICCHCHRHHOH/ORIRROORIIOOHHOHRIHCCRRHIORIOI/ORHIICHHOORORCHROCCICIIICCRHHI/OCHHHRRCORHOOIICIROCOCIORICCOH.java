package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.google.common.collect.ImmutableList;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.advancements.predicates.NbtPredicate;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.SectionPos;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.commands.data.EntityDataAccessor;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.util.ProblemReporter.ScopedCollector;
import net.minecraft.world.Nameable;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.entity.EntityAttachments;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.UpdateInterval;
import net.minecraft.world.entity.Display.TextDisplay;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.GlowItemFrame;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.entity.decoration.painting.Painting;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.hurtingprojectile.Fireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.level.storage.PrimaryLevelData;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Team;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sun.misc.Unsafe;

@Mixin({Entity.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH,
   Nameable {
   @Unique
   private int lunar$glowingColor = -1;
   @Unique
   private ServerPlayer lunar$dummyServerPlayer;
   @Shadow
   public Level level;
   @Shadow
   public Vec3 position;
   @Shadow
   public double xo;
   @Shadow
   public double yo;
   @Shadow
   public double zo;
   @Shadow
   public Vec3 deltaMovement;
   @Shadow
   public float xRot;
   @Shadow
   public float yRot;
   @Shadow
   public float xRotO;
   @Shadow
   public float yRotO;
   @Shadow
   public UUID uuid;
   @Shadow
   public boolean onGround;
   @Shadow
   public EntityDimensions dimensions;
   @Shadow
   public boolean horizontalCollision;
   @Shadow
   public boolean removed$v1_16_1;
   @Shadow
   @Nullable
   public Entity vehicle;
   @Shadow
   public EntityType<?> type;
   @Shadow
   public int id;
   @Shadow
   public boolean noPhysics;
   @Shadow
   public BlockPos blockPosition;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Unique
   private boolean lunar$baked;
   @Shadow
   public boolean noCulling$v1_16_1;
   @Shadow
   public double xOld;
   @Shadow
   public double yOld;
   @Shadow
   public double zOld;
   @Shadow
   public int xChunk$v1_16_1;
   @Shadow
   public int yChunk$v1_16_1;
   @Shadow
   public int zChunk$v1_16_1;
   @Shadow
   public float maxUpStep$v1_16_1;
   @Shadow
   @Final
   public List<Entity> passengers$v1_16_1;
   @Shadow
   public ImmutableList<Entity> passengers$v1_17_0;

   @Shadow
   public abstract void turn(double var1, double var3);

   @Shadow
   public abstract boolean isInvisibleTo(Player var1);

   @Shadow
   public abstract int getId();

   @Shadow
   public abstract AABB getBoundingBox();

   @Shadow
   public abstract float getEyeHeight(Pose var1);

   @Shadow
   public abstract Pose getPose();

   @Shadow
   public abstract void setPos(double var1, double var3, double var5);

   @Shadow
   public abstract SynchedEntityData getEntityData();

   @Shadow
   public abstract boolean isInvisible();

   @Shadow
   @Nullable
   public abstract Entity changeDimension$v1_16_1(ServerLevel var1);

   @Shadow
   public abstract boolean isOnFire();

   @Shadow
   public abstract boolean isRemoved$v1_17_0();

   @Shadow
   public abstract boolean isAlive();

   @Shadow
   @Nullable
   public abstract ItemStack getPickResult$v1_17_0();

   @Shadow
   public abstract EntityType<?> getType();

   @Shadow
   public abstract boolean hasCustomName();

   @Shadow
   @Nullable
   public abstract Component getCustomName();

   @Shadow
   public abstract void setCustomNameVisible(boolean var1);

   @Shadow
   public abstract void setCustomName(@org.jetbrains.annotations.Nullable Component var1);

   @Shadow
   public abstract Vec3 getEyePosition(float var1);

   @Shadow
   public abstract Component getTypeName();

   @Shadow
   public abstract BlockPos blockPosition();

   @Shadow
   public abstract int getBlockX$v1_17_0();

   @Shadow
   public abstract int getBlockY$v1_17_0();

   @Shadow
   public abstract int getBlockZ$v1_17_0();

   @Shadow
   public abstract AABB getBoundingBoxForCulling$v1_16_1();

   @Shadow
   public abstract boolean shouldShowName();

   @Shadow
   public abstract boolean shouldRenderAtSqrDistance(double var1);

   @Shadow
   public abstract boolean shouldRender(double var1, double var3, double var5);

   @Shadow
   public abstract boolean isGlowing$v1_16_1();

   @Shadow
   public abstract void setGlowing$v1_16_1(boolean var1);

   @Shadow
   public abstract void setGlowingTag$v1_17_0(boolean var1);

   @Shadow
   public abstract void setOnGround(boolean var1);

   @Shadow
   public abstract void setRot(float var1, float var2);

   @Shadow
   public abstract void move(MoverType var1, Vec3 var2);

   @Shadow
   public abstract Vec3 getLookAngle();

   @Shadow
   public abstract Entity changeDimension$v1_21_0(TeleportTransition var1);

   @Shadow
   public abstract boolean isCurrentlyGlowing$v1_17_0();

   @Shadow
   public abstract boolean isInWaterOrBubble$v1_16_1();

   @Shadow
   public abstract void setSharedFlag(int var1, boolean var2);

   @Shadow
   public abstract Entity teleport$v1_21_2(TeleportTransition var1);

   @Shadow
   public abstract Vec3 getPassengerAttachmentPoint$v1_20_5(Entity var1, EntityDimensions var2, float var3);

   @Shadow
   public abstract Vector3f getPassengerAttachmentPoint$v1_20_2(Entity var1, EntityDimensions var2, float var3);

   @Shadow
   public abstract double getPassengersRidingOffset$v1_16_1();

   @Shadow
   public abstract float getNameTagOffsetY$v1_20_0();

   @Shadow
   public abstract EntityAttachments getAttachments$v1_20_5();

   @Shadow
   public abstract float getViewYRot(float var1);

   @Shadow
   public abstract float getBbHeight();

   @Shadow
   public abstract boolean isInWaterOrRain();

   @Shadow
   public abstract boolean isDiscrete();

   @Shadow
   public abstract ChunkPos chunkPosition$v1_17_0();

   @Shadow
   public abstract boolean isInWater();

   @Shadow
   public abstract float maxUpStep$v1_19_4();

   @Shadow
   public abstract int getMaxFallDistance();

   @Shadow
   public abstract Team getTeam$v1_16_1();

   @Shadow
   public abstract PlayerTeam getTeam$v1_20_3();

   @Shadow
   public abstract Vec3 getViewVector(float var1);

   @Shadow
   public abstract boolean isPickable();

   @Shadow
   public abstract HitResult pick(double var1, float var3, boolean var4);

   @Shadow
   @Nullable
   public abstract Entity getVehicle();

   @Shadow
   public abstract boolean isCrouching();

   @Inject(
      method = {"setShiftKeyDown"},
      at = {@At("HEAD")}
   )
   public void impl$stopAnimatingWhenSneaking(boolean var1, CallbackInfo var2) {
      if (this instanceof Player && var1) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OORCIIHOORHHCIHHHHCRCIRHOHOCOO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)this,
               false
            );
      }
   }

   public void bridge$lerpTo(double var1, double var3, double var5, float var7, float var8) {
      this.setPos(var1, var3, var5);
      this.setRot(var7, var8);
   }

   public void bridge$setOnGround(boolean var1) {
      this.setOnGround(var1);
   }

   public void bridge$setPosX(double var1) {
      this.setPos(var1, this.position.y, this.position.z);
   }

   public void bridge$setPosY(double var1) {
      this.setPos(this.position.x, var1, this.position.z);
   }

   public void bridge$setPosZ(double var1) {
      this.setPos(this.position.x, this.position.y, var1);
   }

   public void bridge$setPreviousPosX(double var1) {
      this.xo = var1;
   }

   public void bridge$setPreviousPosY(double var1) {
      this.yo = var1;
   }

   public void bridge$setPreviousPosZ(double var1) {
      this.zo = var1;
   }

   public void bridge$setChunkX(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         this.xChunk$v1_16_1 = var1;
      } else {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.chunkPosition$v1_17_0())
            .bridge$setX(var1);
      }
   }

   public void bridge$setChunkY(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         this.yChunk$v1_16_1 = var1;
      }
   }

   public void bridge$setChunkZ(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         this.zChunk$v1_16_1 = var1;
      } else {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.chunkPosition$v1_17_0())
            .bridge$setZ(var1);
      }
   }

   public void bridge$setOldPos(double var1, double var3, double var5) {
      this.xOld = var1;
      this.yOld = var3;
      this.zOld = var5;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getBlockPos() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)this.blockPosition();
   }

   public int bridge$getBlockX() {
      return this.blockPosition.x;
   }

   public int bridge$getBlockY() {
      return this.blockPosition.y;
   }

   public int bridge$getBlockZ() {
      return this.blockPosition.z;
   }

   public double bridge$getMotionX() {
      return this.deltaMovement.x;
   }

   public void bridge$setMotionX(double var1) {
      this.deltaMovement = new Vec3(var1, this.deltaMovement.y, this.deltaMovement.z);
   }

   public double bridge$getMotionY() {
      return this.deltaMovement.y;
   }

   public void bridge$setMotionY(double var1) {
      this.deltaMovement = new Vec3(this.deltaMovement.x, var1, this.deltaMovement.z);
   }

   public double bridge$getMotionZ() {
      return this.deltaMovement.z;
   }

   public void bridge$setMotionZ(double var1) {
      this.deltaMovement = new Vec3(this.deltaMovement.x, this.deltaMovement.y, var1);
   }

   public double bridge$getRotationYaw() {
      return (double)this.yRot;
   }

   public double bridge$getRotationPitch() {
      return (double)this.xRot;
   }

   public double bridge$getPreviousRotationYaw() {
      return (double)this.yRotO;
   }

   public double bridge$getPreviousRotationPitch() {
      return (double)this.xRotO;
   }

   public void bridge$setPreviousRotationPitch(double var1) {
      this.xRotO = (float)var1;
   }

   public void bridge$setPreviousRotationYaw(double var1) {
      this.yRotO = (float)var1;
   }

   public UUID bridge$getUniqueID() {
      return this.uuid;
   }

   public void bridge$setUniqueID(UUID var1) {
      this.uuid = var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBoundingBox() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getBoundingBox();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBoundingBox(float var1) {
      double var2 = this.xo + (this.position.x - this.xo) * (double)var1;
      double var4 = this.yo + (this.position.y - this.yo) * (double)var1;
      double var6 = this.zo + (this.position.z - this.zo) * (double)var1;
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         new AABB(
            this.getBoundingBox().minX - this.position.x + var2,
            this.getBoundingBox().minY - this.position.y + var4,
            this.getBoundingBox().minZ - this.position.z + var6,
            this.getBoundingBox().maxX - this.position.x + var2,
            this.getBoundingBox().maxY - this.position.y + var4,
            this.getBoundingBox().maxZ - this.position.z + var6
         )
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBoundingBoxForCulling() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? this.bridge$getBoundingBox()
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getBoundingBoxForCulling$v1_16_1();
   }

   public boolean bridge$isOnGround() {
      return this.onGround;
   }

   public boolean bridge$isInvisibleTo(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      return this.isInvisibleTo((Player)var1);
   }

   public int bridge$getEntityId() {
      return this.getId();
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getViewVector(float var1) {
      return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.getViewVector(var1);
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getEyePosition(float var1) {
      return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.getEyePosition(var1);
   }

   public float bridge$getEyeHeight() {
      return this.getEyeHeight(this.getPose());
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getRidingEntity() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.vehicle;
   }

   public double bridge$lastTickX() {
      return this.xo;
   }

   public void bridge$setLastTickX(double var1) {
      this.xo = var1;
   }

   public double bridge$lastTickY() {
      return this.yo;
   }

   public void bridge$setLastTickY(double var1) {
      this.yo = var1;
   }

   public double bridge$lastTickZ() {
      return this.zo;
   }

   public void bridge$setLastTickZ(double var1) {
      this.zo = var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getDataWatcher() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getEntityData();
   }

   public boolean bridge$isOnFire() {
      return this.isOnFire();
   }

   public void bridge$setRotationYaw(double var1) {
      this.yRot = (float)var1;
   }

   public void bridge$setRotationPitch(double var1) {
      this.xRot = (float)var1;
   }

   public boolean bridge$isInvisible() {
      return this.isInvisible();
   }

   public float bridge$getWidth() {
      return this.dimensions.width;
   }

   public float bridge$getHeight() {
      return this.dimensions.height;
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getPassengerOffset(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         Vector3f var3 = this.getPassengerAttachmentPoint$v1_20_5((Entity)var1, this.dimensions, 1.0F)
            .toVector3f$v1_19_3()
            .rotateY(-this.yRot * (float) (Math.PI / 180.0));
         return COIIHHICRRRHRRCHHOIIORHHICIOOO.OOIOHIROHHHOCIRHHIIIRROOOCHOCR((double)var3.x(), (double)var3.y(), (double)var3.z());
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         Vector3f var2 = this.getPassengerAttachmentPoint$v1_20_2((Entity)var1, this.dimensions, 1.0F).rotateY(-this.yRot * (float) (Math.PI / 180.0));
         return COIIHHICRRRHRRCHHOIIORHHICIOOO.OOIOHIROHHHOCIRHHIIIRROOOCHOCR((double)var2.x(), (double)var2.y(), (double)var2.z());
      } else {
         return COIIHHICRRRHRRCHHOIIORHHICIOOO.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(0.0, this.getPassengersRidingOffset$v1_16_1(), 0.0);
      }
   }

   public boolean bridge$isCollidedHorizontally() {
      return this.horizontalCollision;
   }

   public boolean bridge$isRemoved() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 ? !this.isAlive() : this.removed$v1_16_1;
   }

   public boolean bridge$isVisiblyCrouching() {
      return this.isCrouching();
   }

   public boolean bridge$isDiscrete() {
      return this.isDiscrete();
   }

   public int bridge$getDimension() {
      if (this.level.dimension().equals(Level.OVERWORLD)) {
         return 0;
      } else if (this.level.dimension().equals(Level.NETHER)) {
         return 1;
      } else if (this.level.dimension().equals(Level.END)) {
         return 2;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
            ? this.level.dimension().identifier$v1_21_11().getPath().hashCode()
            : this.level.dimension().location$v1_16_1().getPath().hashCode();
      }
   }

   public String bridge$getDimensionName() {
      return this.level.levelData instanceof PrimaryLevelData ? ((PrimaryLevelData)this.level.levelData).settings.levelName : "unknown";
   }

   public void bridge$setDimension(int var1) {
      if (this.level instanceof ServerLevel var2) {
         ResourceKey var5 = var1 == 0 ? Level.OVERWORLD : (var1 == 1 ? Level.NETHER : Level.END);
         ServerLevel var4 = var2.getServer().getLevel(var5);
         if (var4 == null) {
            throw new IllegalStateException("Could not find dimension " + var1);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            this.teleport$v1_21_2(
               TeleportTransition.newInstance$v1_21_2(var4, Vec3.ZERO, Vec3.ZERO, 0.0F, 0.0F, Set.of(), TeleportTransition.DO_NOTHING$v1_21_0)
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
            this.changeDimension$v1_21_0(TeleportTransition.newInstance$v1_21_0(var4, (Entity)this, TeleportTransition.DO_NOTHING$v1_21_0));
         } else {
            this.changeDimension$v1_16_1(var4);
         }
      }
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getTypeName() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getTypeName()
      );
   }

   public String bridge$getEntityString() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14
         ? Registry_v1_16_1.ENTITY_TYPE.getKey(this.type).toString()
         : BuiltInRegistries.ENTITY_TYPE.getKey(this.type).toString();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public List<RROHRHCCHOHRRRCIOHHIICIRHRICCC> bridge$getTypeTags() {
      return this.type.builtInRegistryHolder$v1_18_2().tags().map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0.location).toList();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getPickResult() {
      Entity var1 = (Entity)this;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         ItemStack var5;
         if (var1 instanceof GlowItemFrame) {
            var5 = new ItemStack(Items.GLOW_ITEM_FRAME$v1_17_0);
         } else if (var1 instanceof ItemFrame) {
            var5 = new ItemStack(Items.ITEM_FRAME);
         } else {
            var5 = this.getPickResult$v1_17_0();
         }

         if (var5 == null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               Optional var6 = SpawnEggItem.byId$v26_1(var1.type);
               if (var6.isEmpty()) {
                  return null;
               }

               var5 = new ItemStack((Holder)var6.get());
            } else {
               SpawnEggItem var7 = SpawnEggItem.byId$v1_16_1(var1.type);
               if (var7 == null) {
                  return null;
               }

               var5 = new ItemStack(var7);
            }
         }

         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var5;
      } else {
         ItemStack var2;
         if (var1 instanceof Painting) {
            var2 = new ItemStack(Items.PAINTING);
         } else if (var1 instanceof LeashFenceKnotEntity) {
            var2 = new ItemStack(Items.LEAD);
         } else if (var1 instanceof ItemFrame) {
            var2 = new ItemStack(Items.ITEM_FRAME);
         } else if (var1 instanceof AbstractMinecart var3) {
            var2 = new ItemStack(switch (var3.getMinecartType$v1_16_1()) {
               case FURNACE -> Items.FURNACE_MINECART;
               case CHEST -> Items.CHEST_MINECART;
               case TNT -> Items.TNT_MINECART;
               case HOPPER -> Items.HOPPER_MINECART;
               case COMMAND_BLOCK -> Items.COMMAND_BLOCK_MINECART;
               default -> Items.MINECART;
            });
         } else if (var1 instanceof Boat) {
            var2 = new ItemStack(((Boat)var1).getDropItem$v1_16_1());
         } else if (var1 instanceof ArmorStand) {
            var2 = new ItemStack(Items.ARMOR_STAND);
         } else if (var1 instanceof EndCrystal) {
            var2 = new ItemStack(Items.END_CRYSTAL);
         } else {
            SpawnEggItem var4 = SpawnEggItem.byId$v1_16_1(var1.getType());
            if (var4 == null) {
               return null;
            }

            var2 = new ItemStack(var4);
         }

         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var2;
      }
   }

   public int bridge$getSpawnEggColor(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return -1;
      } else {
         SpawnEggItem var2 = SpawnEggItem.byId$v1_16_1(((Entity)this).type);
         if (var2 == null) {
            return -1;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            return var1 == 0 ? var2.color1$v1_16_1 : var2.color2$v1_16_1;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
            return -1;
         } else {
            return var1 == 0 ? var2.backgroundColor$v1_17_0 : var2.highlightColor$v1_17_0;
         }
      }
   }

   public String bridge$getType() {
      return Objects.requireNonNull(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.type
            )
         )
         .path;
   }

   public boolean bridge$isRidingBoat() {
      return this.vehicle instanceof Boat;
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getCustomName() {
      return this.hasCustomName()
         ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getCustomName()
         )
         : null;
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getNameTagAttachment() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.getAttachments$v1_20_5().getNullable(EntityAttachment.NAME_TAG, 0, this.yRot);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17
            ? COIIHHICRRRHRRCHHOIIORHHICIOOO.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(0.0, (double)(this.getNameTagOffsetY$v1_20_0() - 0.5F), 0.0)
            : COIIHHICRRRHRRCHHOIIORHHICIOOO.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(0.0, (double)this.getBbHeight(), 0.0);
      }
   }

   public void bridge$setCustomName(com.moonsworth.lunar.lib.adventure.text.Component var1) {
      this.setCustomName(
         (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var1)
      );
   }

   public void bridge$setCustomNameVisible(boolean var1) {
      this.setCustomNameVisible(var1);
   }

   public boolean bridge$shouldShowName() {
      return this.shouldShowName();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"remove$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$onEntityUnload$v1_16_1(CallbackInfo var1) {
      if (this.level.isClientSide) {
         Entity var2 = this.level.getEntity(this.id);
         if (var2 != null) {
            if (var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI
               )
             {
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH.class,
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var2
                        )
                  );
            } else if (var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3
               )
             {
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.ORHIICHHOORORCHROCCICIIICCRHHI(
                           var3
                        )
                  );
            } else {
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH.class,
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2
                        )
                  );
            }
         }
      }
   }

   public boolean bridge$isGlowing() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7 ? this.isGlowing$v1_16_1() : this.isCurrentlyGlowing$v1_17_0();
   }

   public void bridge$setGlowing(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         this.setGlowing$v1_16_1(var1);
      } else {
         this.setSharedFlag(6, var1);
         this.setGlowingTag$v1_17_0(var1);
      }
   }

   public void bridge$turn(float var1, float var2) {
      this.turn((double)var1, (double)var2);
   }

   public void bridge$setGlowingColor(int var1) {
      this.lunar$glowingColor = var1;
   }

   public int bridge$getGlowingColor() {
      return this.lunar$glowingColor;
   }

   public void bridge$setId(int var1) {
      this.id = var1;
   }

   public void bridge$setNoPhysics(boolean var1) {
      this.noPhysics = var1;
   }

   public boolean bridge$shouldRenderAtSqrDistance(double var1) {
      return this.shouldRenderAtSqrDistance(var1);
   }

   public void bridge$sendPairingData(
      Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18 && this instanceof RemotePlayer var2) {
         var1.accept(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOICOIHROHHHRHRHHIHIHOHOCHIOH()
               .IIRCROHRRCCHIRHIHIOOOIRCRHCRRC()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var2
               )
         );
      }

      ServerEntity var4;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         var4 = new ServerEntity(null, (Entity)this, 0, false, (Consumer)null);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32) {
         var4 = new ServerEntity(null, (Entity)this, 0, false, null, null);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39) {
         var4 = ServerEntity.newInstance$v1_21_9(null, (Entity)this, 0, false, null);
      } else {
         var4 = ServerEntity.newInstance$v26_3(null, (Entity)this, UpdateInterval.NEVER, false, null);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15) {
         var4.sendPairingData$v1_16_1(var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 16) {
         var4.sendPairingData$v1_19_4(var1);
      } else {
         var4.sendPairingData$v1_20_0(this.lunar$dummyServerPlayer(), var1);
      }
   }

   @Unique
   private ServerPlayer lunar$dummyServerPlayer() {
      if (this.lunar$dummyServerPlayer != null) {
         return this.lunar$dummyServerPlayer;
      } else {
         try {
            Field var1 = Unsafe.class.getDeclaredField("theUnsafe");
            var1.setAccessible(true);
            Unsafe var2 = (Unsafe)var1.get(null);
            ServerPlayer var3 = (ServerPlayer)var2.allocateInstance(ServerPlayer.class);
            var3.connection = (ServerGamePacketListenerImpl)var2.allocateInstance(ServerGamePacketListenerImpl.class);
            this.lunar$dummyServerPlayer = var3;
            return var3;
         } catch (Throwable var4) {
            throw new RuntimeException("Failed to allocate dummy ServerPlayer", var4);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public boolean bridge$isTurbo() {
      return this.lunar$baked;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public void bridge$setTurbo(boolean var1) {
      this.lunar$baked = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public void bridge$stopTurbo() {
      this.bridge$stopTurbo(null);
   }

   public void bridge$stopTurbo(@Nullable COIIHHICRRRHRRCHHOIIORHHICIOOO var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
      } else if (this.lunar$supportsTurbo()) {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var2.IRCCRHHCOHICHIOCOCRHOOHIHICCCC()) {
            com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var2.OIORIORCRRRICCCOOHIRIHIIOOCIRH();
            com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = var3.ROHCICOOHHIHICOCHRHCCHRIHCCRHC();
            var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, 0);
            if (this.bridge$isTurbo()) {
               SectionPos var5;
               if (var1 == null) {
                  var5 = SectionPos.of(
                     SectionPos.blockToSectionCoord(this.getBlockX$v1_17_0()),
                     SectionPos.blockToSectionCoord(this.getBlockY$v1_17_0()),
                     SectionPos.blockToSectionCoord(this.getBlockZ$v1_17_0())
                  );
               } else {
                  var5 = SectionPos.of(
                     SectionPos.blockToSectionCoord((int)Math.floor(var1.bridge$xCoord())),
                     SectionPos.blockToSectionCoord((int)Math.floor(var1.bridge$yCoord())),
                     SectionPos.blockToSectionCoord((int)Math.floor(var1.bridge$zCoord()))
                  );
               }

               var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, (COCRRIIORICRHHIIIIORHRCHRIOCHR)var5, this, false);
            }
         }
      }
   }

   public boolean bridge$isAlive() {
      return this.isAlive();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getNbtAsComponent() {
      Entity var1 = (Entity)this;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         ScopedCollector var2 = null;

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5;
         try {
            Logger var3;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               var3 = NbtPredicate.LOGGER;
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
               var3 = net.minecraft.advancements.criterion.NbtPredicate.LOGGER;
            } else {
               var3 = net.minecraft.advancements.critereon.NbtPredicate.LOGGER$v1_21_6;
            }

            var2 = new ScopedCollector(var1.problemPath$v1_21_6(), var3);
            TagValueOutput var4 = TagValueOutput.createWithContext(var2, (Provider)var1.registryAccess$v1_20_5());
            var1.saveWithoutId$v1_21_6(var4);
            var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.output;
         } finally {
            if (var2 != null) {
               var2.close();
            }
         }

         return var5;
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)EntityDataAccessor.newInstance(
               var1
            )
            .getPrintSuccess(var1.saveWithoutId$v1_16_1(new CompoundTag()));
      }
   }

   public boolean bridge$getNoCulling() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return this instanceof Display var1 ? var1.noCulling$v1_21_2 : false;
      } else {
         return this.noCulling$v1_16_1;
      }
   }

   public boolean bridge$isInWaterOrBubble() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.isInWaterOrRain() : this.isInWaterOrBubble$v1_16_1();
   }

   public boolean bridge$canBeCollidedWith() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = this.bridge$getBoundingBox();
      return var1.bridge$getMaxX() - var1.bridge$getMinX() != 0.0
         || var1.bridge$getMaxY() - var1.bridge$getMinY() != 0.0
         || var1.bridge$getMaxZ() - var1.bridge$getMinZ() != 0.0;
   }

   public double bridge$distanceToCameraSq() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)OHOIRHHIIHOICOHCOCICHIOHICCCOH.HORORIHCHCRCICRHOHHCOOORRCOCCC()
         .bridge$getCamera()
         .orElse(null);
      return var1 == null
         ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI())
         : this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1.bridge$getPosX(), var1.bridge$getPosY(), var1.bridge$getPosZ());
   }

   public boolean bridge$isItemFrame() {
      return (Entity)this instanceof ItemFrame;
   }

   public boolean bridge$isFirework() {
      return (Entity)this instanceof FireworkRocketEntity;
   }

   public boolean bridge$isWitherSkull() {
      return (Entity)this instanceof WitherSkull;
   }

   public boolean bridge$isSnowball() {
      return (Entity)this instanceof Snowball;
   }

   public boolean bridge$isFireball() {
      return (Entity)this instanceof Fireball;
   }

   public boolean bridge$isMonster() {
      return (Entity)this instanceof Enemy;
   }

   public boolean bridge$isMob() {
      return (Entity)this instanceof Mob;
   }

   public boolean bridge$isLeashed() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         if (this instanceof Leashable var1) {
            return var1.isLeashed();
         }
      } else if (this instanceof Mob var3) {
         return var3.isLeashed$v1_16_1();
      }

      return false;
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getLeashedToEntity() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         if (this instanceof Leashable var1) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1.getLeashHolder();
         }
      } else if (this instanceof Mob var3) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3.getLeashHolder$v1_16_1();
      }

      return null;
   }

   public boolean bridge$isInWater() {
      return this.isInWater();
   }

   public float bridge$maxUpStep() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? this.maxUpStep$v1_16_1 : this.maxUpStep$v1_19_4();
   }

   public int bridge$getMaxFallDistance() {
      return this.getMaxFallDistance();
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getVehicle() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getVehicle();
   }

   public Optional<String> bridge$getTeamName() {
      Object var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20 ? this.getTeam$v1_20_3() : this.getTeam$v1_16_1();
      return Optional.ofNullable(var1).map(Team::getName);
   }

   public Optional<String> bridge$getBoatType() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION != 5) {
         return Optional.empty();
      } else if (this instanceof Boat var1) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14 ? Optional.of(var1.getBoatType$v1_16_1().name) : Optional.of(var1.getVariant$v1_19_3().name);
      } else {
         return Optional.empty();
      }
   }

   public boolean bridge$isBoat() {
      return this instanceof Boat;
   }

   public boolean bridge$isMinecart() {
      return this instanceof AbstractMinecart;
   }

   public boolean bridge$isTextDisplay() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? this instanceof TextDisplay : false;
   }

   public OOCOCHORHCRCROHCICCHIIRCHCOIIR bridge$pick$v1_16(float var1, float var2, boolean var3) {
      HitResult var4 = this.pick((double)var1, var2, var3);
      if (var4.getType() == Type.MISS) {
         return null;
      } else {
         return var4 instanceof BlockHitResult var5 ? (OOCOCHORHCRCROHCICCHIIRCHCOIIR)var5.blockPos : null;
      }
   }

   public Vector3d bridge$getLookAngle() {
      return ((COIIHHICRRRHRRCHHOIIORHHICIOOO)this.getLookAngle()).IIORHRIRHIOHHOHHCHHHOCRICCHRRI();
   }

   public boolean bridge$shouldRender(double var1, double var3, double var5) {
      return this.shouldRender(var1, var3, var5);
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getPassengers() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 ? (List)this.passengers$v1_17_0 : this.passengers$v1_16_1;
   }
}
