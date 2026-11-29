package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import javax.annotation.Nullable;
import net.minecraft.client.ClientClockManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ClientClockManager.ClientClockInstance;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientChunkCache.Storage;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.DimensionSpecialEffects.SkyType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.RegistryAccess_v1_16_5;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.clock.ClockInstance;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import net.minecraft.world.timeline.Timelines;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sun.misc.Unsafe;

@Mixin({ClientLevel.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI
   extends Level
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH,
   BlockAndTintGetter {
   @Final
   @Shadow
   public ClientChunkCache chunkSource;
   @Final
   @Shadow
   public int seaLevel$v1_21_2;
   @Final
   @Shadow
   public ClientLevelData clientLevelData;
   @Final
   @Shadow
   public Map<String, MapItemSavedData> mapData$v1_16_1;
   @Final
   @Shadow
   public Map<MapId, MapItemSavedData> mapData$v1_20_5;
   @Final
   @Shadow
   public Minecraft minecraft;

   @Shadow
   public abstract void setDayTime$v1_16_1(long var1);

   @Shadow
   public abstract void disconnect$v1_16_1();

   @Shadow
   public abstract void disconnect$v1_21_6(Component var1);

   @Shadow
   public abstract Iterable<Entity> entitiesForRendering();

   @Shadow
   public abstract ClientClockManager clockManager$v26_1();

   @Shadow
   public abstract DimensionSpecialEffects effects$v1_16_1();

   @Shadow
   public abstract RegistryAccess_v1_16_5 registryAccess$v1_16_5();

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getScoreboard() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getScoreboard();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getSkybox() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         return switch (this.dimensionType().skybox$v1_21_11()) {
            case OVERWORLD -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.OVERWORLD;
            case END -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.END;
            default -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.NONE;
         };
      } else {
         SkyType var1 = this.effects$v1_16_1().skyType();
         if (var1 == SkyType.END) {
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.END;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            return var1 == SkyType.OVERWORLD$v1_21_2
               ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.OVERWORLD
               : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.NONE;
         } else {
            return var1 == SkyType.NORMAL$v1_16_1
               ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.OVERWORLD
               : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.NONE;
         }
      }
   }

   public boolean bridge$hasVanillaDimensionType() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
         Optional var3 = this.dimensionTypeRegistration$v1_18_2().unwrapKey();
         return var3.isEmpty()
            ? true
            : this.lunar$isVanillaDimensionType(
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
                  ? ((ResourceKey)var3.get()).identifier$v1_21_11().toString()
                  : ((ResourceKey)var3.get()).location$v1_16_1().toString()
            );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         Object var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? this.registryAccess$v1_16_5().registryOrThrow$v1_17_0(Registry_v1_16_1.DIMENSION_TYPE_REGISTRY)
            : this.registryAccess$v1_16_5().registryOrThrow$v1_16_5(Registry_v1_16_1.DIMENSION_TYPE_REGISTRY);
         DimensionType var2 = this.dimensionType();
         return this.lunar$equalsRegistryEntry(var2, (Registry_v1_16_1<DimensionType>)var1, DimensionType.OVERWORLD_LOCATION$v1_16_1)
            || this.lunar$equalsRegistryEntry(var2, (Registry_v1_16_1<DimensionType>)var1, DimensionType.OVERWORLD_CAVES_LOCATION$v1_16_1)
            || this.lunar$equalsRegistryEntry(var2, (Registry_v1_16_1<DimensionType>)var1, DimensionType.NETHER_LOCATION$v1_16_1)
            || this.lunar$equalsRegistryEntry(var2, (Registry_v1_16_1<DimensionType>)var1, DimensionType.END_LOCATION$v1_16_1);
      } else {
         return this.lunar$isVanillaDimensionType(this.dimensionTypeKey$v1_16_1().location$v1_16_1().toString());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 10
   )
   @Unique
   private boolean lunar$equalsRegistryEntry(DimensionType var1, Registry_v1_16_1<DimensionType> var2, ResourceKey<DimensionType> var3) {
      DimensionType var4 = (DimensionType)var2.get(var3);
      return var4 != null && var1.equalTo$v1_16_5(var4);
   }

   @Unique
   private boolean lunar$isVanillaDimensionType(String var1) {
      return var1.equals("minecraft:overworld")
         || var1.equals("minecraft:overworld_caves")
         || var1.equals("minecraft:the_nether")
         || var1.equals("minecraft:the_end");
   }

   public void bridge$disconnect() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.disconnect$v1_21_6(Component.translatable$v1_19_pre("multiplayer.status.quitting"));
      } else {
         this.disconnect$v1_16_1();
      }
   }

   public void bridge$setWorldTime(long var1) {
      this.bridge$setWorldTime(var1, false);
   }

   public void bridge$setWorldTime(long var1, boolean var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (var1 < 0L) {
            var1 = -var1;
         }

         ClockInstance var4 = this.bridge$getClock$v26_3();
         if (var4 != null) {
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var4).bridge$setFakeTicks(var1);
            if (var3) {
               this.environmentAttributes$v1_21_11().invalidateTickCache();
               Minecraft.getInstance().gameRenderer.mainCamera$v26_2().tick();
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (var1 < 0L) {
            var1 = -var1;
         }

         net.minecraft.client.ClientClockManager.ClockInstance var5 = this.bridge$getClock$v26_1();
         if (var5 != null) {
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5).bridge$setFakeTicks(var1);
            if (var3) {
               this.environmentAttributes$v1_21_11().invalidateTickCache();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  Minecraft.getInstance().gameRenderer.mainCamera$v26_2().tick();
               } else {
                  Minecraft.getInstance().gameRenderer.getMainCamera$v1_16_1().tick();
               }
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         if (var1 < 0L) {
            var1 = -var1;
         }

         this.clientLevelData.setDayTime$v1_16_1(var1);
      } else {
         this.setDayTime$v1_16_1(var1);
      }
   }

   public void bridge$resetWorldTime() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         ClockInstance var1 = this.bridge$getClock$v26_3();
         if (var1 != null) {
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1).bridge$setFakeTicks(-1L);
            this.environmentAttributes$v1_21_11().invalidateTickCache();
            Minecraft.getInstance().gameRenderer.mainCamera$v26_2().tick();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         net.minecraft.client.ClientClockManager.ClockInstance var2 = this.bridge$getClock$v26_1();
         if (var2 != null) {
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2).bridge$setFakeTicks(-1L);
            this.environmentAttributes$v1_21_11().invalidateTickCache();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               Minecraft.getInstance().gameRenderer.mainCamera$v26_2().tick();
            } else {
               Minecraft.getInstance().gameRenderer.getMainCamera$v1_16_1().tick();
            }
         }
      }
   }

   public long bridge$getWorldTime() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return this.bridge$getClockTime$v26_1();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? this.clientLevelData.getDayTime$v1_16_1() : this.getLevelData().getDayTime$v1_16_1();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @Unique
   @Nullable
   private net.minecraft.client.ClientClockManager.ClockInstance bridge$getClock$v26_1() {
      Optional var1 = this.registryAccess$v1_19_4().lookupOrThrow$v1_21_2(Registries.WORLD_CLOCK$v26_1).get$v1_21_2(WorldClocks.OVERWORLD.identifier);
      return var1.<net.minecraft.client.ClientClockManager.ClockInstance>map(
            var1x -> ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.clockManager$v26_1())
                  .bridge$getInstance$v26_1(var1x)
         )
         .orElse(null);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   @Nullable
   private ClockInstance bridge$getClock$v26_3() {
      Optional var1 = this.registryAccess$v1_19_4().lookupOrThrow$v1_21_2(Registries.WORLD_CLOCK$v26_1).get$v1_21_2(WorldClocks.OVERWORLD.identifier);
      return (ClockInstance)var1.<ClientClockInstance>map(var1x -> this.clockManager$v26_1().getInstance$v26_3(var1x)).orElse(null);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private long bridge$getClockTime$v26_1() {
      Optional var1 = this.registryAccess$v1_19_4().lookupOrThrow$v1_21_2(Registries.WORLD_CLOCK$v26_1).get$v1_21_2(WorldClocks.OVERWORLD.identifier);
      return var1.<Long>map(
            var1x -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
                  ? this.clockManager$v26_1().getInstance$v26_3(var1x).totalTicks()
                  : this.clockManager$v26_1().getTotalTicks$v26_1(var1x)
         )
         .orElse(0L);
   }

   public int bridge$getLoadedChunkCount() {
      return this.chunkSource.storage.chunkCount;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @Redirect(
      method = {"<init>"},
      at = {@At(
         value = "NEW",
         target = "net/minecraft/client/multiplayer/ClientChunkCache"
      )}
   )
   private ClientChunkCache bridge$removeValue(ClientLevel var1, int var2) {
      if (this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )
       {
         Field var3 = Unsafe.class.getDeclaredField("theUnsafe");
         var3.setAccessible(true);
         Unsafe var4 = (Unsafe)var3.get(null);
         ClientChunkCache var5 = (ClientChunkCache)var4.allocateInstance(ClientChunkCache.class);
         ((OROIHROHIRIOOOCCICOOOICHRCOCHI)var5).bridge$setLevel(var1);
         var5.storage = Storage.newInstance(var5, OROIHROHIRIOOOCCICOOOICHRCOCHI.bridge$calculateStorageRange(var2));
         return var5;
      } else {
         return new ClientChunkCache(var1, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 35
   )
   @WrapWithCondition(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;prepareWeather()V"
      )}
   )
   private boolean bridge$prepareWeather(ClientLevel var1) {
      return !(
         this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @WrapWithCondition(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;updateSkyBrightness()V"
      )}
   )
   private boolean bridge$updateSkyBrightness(ClientLevel var1) {
      return !(
         this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      );
   }

   public long bridge$getGameTime() {
      return this.getLevelData().getGameTime();
   }

   public long bridge$getDayTime() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? this.bridge$getClockTime$v26_1() : this.getLevelData().getDayTime$v1_16_1();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public long bridge$getDayTimeline() {
      Optional var1 = this.registryAccess$v1_19_4().lookupOrThrow$v1_21_2(Registries.TIMELINE$v1_21_11).getOptional(Timelines.OVERWORLD_DAY$v26_1.identifier);
      Object var2 = this.minecraft.hasSingleplayerServer() ? this.minecraft.singleplayerServer.clockManager$v26_1() : this.clockManager$v26_1();
      return var1.<Long>map(var1x -> var1x.getCurrentTicks$v26_1(var2)).orElse(0L);
   }

   public boolean bridge$isRaining() {
      return this.isRaining();
   }

   public boolean bridge$isSnowing(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = this.IHCOHCICCORIIRCIRIORIICICHOIRC(
         var1
      );
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? (double)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2)
               .bridge$getTemperature$v1_21_2((BlockPos)var1, this.seaLevel$v1_21_2)
            < 0.15
         : (double)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2)
               .bridge$getTemperature$v1_16_1((BlockPos)var1)
            < 0.15;
   }

   public boolean bridge$isThundering() {
      return this.isThundering();
   }

   public boolean bridge$canMonstersSpawn(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      BlockPos var2 = (BlockPos)var1.bridge$above();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6) {
         BlockPos var3 = var2.below();
         BlockPos var4 = var2.above();
         if (!this.getBlockState(var3).isFaceSturdy(this, var3, Direction.UP)) {
            return false;
         } else {
            return !NaturalSpawner.isValidEmptySpawnBlock$v1_16_1(this, var2, this.getBlockState(var2), this.getFluidState(var2), EntityType.ZOMBIE$v1_16_1)
               ? false
               : NaturalSpawner.isValidEmptySpawnBlock$v1_16_1(this, var4, this.getBlockState(var4), this.getFluidState(var4), EntityType.ZOMBIE$v1_16_1);
         }
      } else {
         return lunar$canMonstersSpawnAt(this, var2);
      }
   }

   public boolean bridge$canMonstersSpawn(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI var1, Object var2
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6
         ? this.bridge$canMonstersSpawn(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)((BlockPos)var1).immutable()
         )
         : lunar$canMonstersSpawnAt((BlockGetter)var2, ((BlockPos)var1).above());
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   private static boolean lunar$canMonstersSpawnAt(BlockGetter var0, BlockPos var1) {
      BlockPos var2 = var1.below();
      BlockPos var3 = var1.above();
      if (!var0.getBlockState(var2).isFaceSturdy(var0, var2, Direction.UP)) {
         return false;
      } else {
         EntityType var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? EntityTypes.ZOMBIE : EntityType.ZOMBIE$v1_16_1;
         return !NaturalSpawner.isValidEmptySpawnBlock$v1_16_5(var0, var1, var0.getBlockState(var1), var0.getFluidState(var1), var4)
            ? false
            : NaturalSpawner.isValidEmptySpawnBlock$v1_16_5(var0, var3, var0.getBlockState(var3), var0.getFluidState(var3), var4);
      }
   }

   public int bridge$calculateSkylightSubtract(long var1) {
      double var3 = Mth.frac((double)var1 / 24000.0 - 0.25);
      double var5 = 0.5 - Math.cos(var3 * Math.PI) / 2.0;
      float var7 = (float)(var3 * 2.0 + var5) / 3.0F;
      double var8 = 1.0 - (double)(this.rainLevel * 5.0F) / 16.0;
      double var10 = 1.0 - (double)(this.thunderLevel * this.rainLevel * 5.0F) / 16.0;
      double var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
         ? (double)Mth.cos$v1_21_11((double)(var7 * (float) (Math.PI * 2)))
         : (double)Mth.cos$v1_16_1(var7 * (float) (Math.PI * 2));
      double var14 = 0.5 + 2.0 * Mth.clamp(var12, -0.25, 0.25);
      return (int)((1.0 - var14 * var8 * var10) * 11.0);
   }

   public Iterable<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$entitiesForRendering() {
      return this.entitiesForRendering();
   }

   public int bridge$getLightLevel(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI var1, boolean var2, boolean var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         net.minecraft.client.renderer.block.BlockAndTintGetter var4 = (net.minecraft.client.renderer.block.BlockAndTintGetter)this;
         if (var2) {
            if (var3) {
               return var4.getRawBrightness((BlockPos)var1, 0);
            }

            return var4.getBrightness(LightLayer.BLOCK, (BlockPos)var1);
         }

         if (var3) {
            return var4.getBrightness(LightLayer.SKY, (BlockPos)var1);
         }
      } else {
         if (var2) {
            if (var3) {
               return this.getRawBrightness((BlockPos)var1, 0);
            }

            return this.getBrightness(LightLayer.BLOCK, (BlockPos)var1);
         }

         if (var3) {
            return this.getBrightness(LightLayer.SKY, (BlockPos)var1);
         }
      }

      throw new IllegalStateException("bridge$getLightLevel requires either block or sky to be true!");
   }

   public Map<Object, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$getAllMapData() {
      HashMap var1 = new HashMap();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
         for (Entry var3 : this.mapData$v1_16_1.entrySet()) {
            String var4 = (String)var3.getKey();
            if (var4.startsWith("map_")) {
               var4 = var4.substring(4);
            }

            try {
               var1.put(
                  Integer.parseInt(var4),
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.getValue()
               );
            } catch (NumberFormatException var6) {
            }
         }
      } else {
         for (Entry var8 : this.mapData$v1_20_5.entrySet()) {
            var1.put(
               var8.getKey(),
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var8.getValue()
            );
         }
      }

      return var1;
   }

   public int bridge$getFoliageColor(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      return this.getBlockTint((BlockPos)var1, BiomeColors.FOLIAGE_COLOR_RESOLVER);
   }
}
