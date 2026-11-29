package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.RegistryAccess_v1_18_2;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.TypedInstance;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BuiltinRegistries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.ServerScoreboard;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.AbortableIterationConsumer;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.AbortableIterationConsumer.Continuation;
import net.minecraft.world.TickRateManager;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.EntityGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess_v1_18_1;
import net.minecraft.world.level.chunk.EmptyLevelChunk;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.LevelEntityGetter;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.WritableLevelData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import org.joml.Vector3ic;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Level.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements CCCRIROROCORHRRIIOCIOHRCROIOHH, AutoCloseable, LevelAccessor {
   @Final
   @Shadow
   public WritableLevelData levelData;
   @Final
   @Shadow
   public boolean isClientSide;
   @Final
   @Shadow
   public ResourceKey<Level> dimension;
   @Final
   @Shadow
   public static ResourceKey<Level> OVERWORLD;
   @Final
   @Shadow
   public static ResourceKey<Level> NETHER;
   @Final
   @Shadow
   public static ResourceKey<Level> END;
   @Unique
   private UUID bridge$uuid;

   @Shadow
   public abstract LevelChunk getChunkAt(BlockPos var1);

   @Shadow
   public abstract BiomeManager getBiomeManager();

   @Shadow
   public abstract void addParticle$v1_16_1(ParticleOptions var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13);

   @Shadow
   public abstract LevelEntityGetter<?> getEntities$v1_17_0();

   @Shadow
   @Nullable
   public abstract MinecraftServer getServer();

   @Shadow
   public abstract List<Entity> getEntities(@org.jetbrains.annotations.Nullable Entity var1, AABB var2, Predicate<? super Entity> var3);

   @Shadow
   public abstract LevelChunk getChunk(int var1, int var2);

   @Shadow
   public abstract Scoreboard getScoreboard();

   @Shadow
   @Nullable
   public abstract BlockEntity getBlockEntity(BlockPos var1);

   @Shadow
   public abstract void addParticle$v1_21_4(
      ParticleOptions var1, boolean var2, boolean var3, double var4, double var6, double var8, double var10, double var12, double var14
   );

   @Shadow
   @Nullable
   public abstract Entity getEntity(int var1);

   @Shadow
   public abstract BlockState getBlockState(BlockPos var1);

   @Shadow
   public abstract void playLocalSound(double var1, double var3, double var5, SoundEvent var7, SoundSource var8, float var9, float var10, boolean var11);

   @Shadow
   public abstract boolean isRaining();

   @Shadow
   public abstract boolean isThundering();

   @Shadow
   public abstract FluidState getFluidState(BlockPos var1);

   @Shadow
   public abstract TickRateManager tickRateManager$v1_20_3();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 25
   )
   @Redirect(
      method = {"<init>(Lnet/minecraft/world/level/storage/WritableLevelData;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/core/RegistryAccess_v1_18_2;Lnet/minecraft/core/Holder;Ljava/util/function/Supplier;ZZJI)V"},
      at = {@At(
         value = "NEW",
         target = "(Lnet/minecraft/core/RegistryAccess_v1_18_2;)Lnet/minecraft/world/damagesource/DamageSources;"
      )}
   )
   private DamageSources impl$suppressDamageSourceCreation$v1_19(RegistryAccess_v1_18_2 var1) {
      return this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? new DamageSources(new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH())
         : new DamageSources(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Redirect(
      method = {"<init>(Lnet/minecraft/world/level/storage/WritableLevelData;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/core/RegistryAccess_v1_18_2;Lnet/minecraft/core/Holder;ZZJI)V"},
      at = {@At(
         value = "NEW",
         target = "(Lnet/minecraft/core/RegistryAccess_v1_18_2;)Lnet/minecraft/world/damagesource/DamageSources;"
      )}
   )
   private DamageSources impl$suppressDamageSourceCreation$v1_21_2(RegistryAccess_v1_18_2 var1) {
      return this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? new DamageSources(new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH())
         : new DamageSources(var1);
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI> bridge$getPlayerByUniqueId(
      UUID var1
   ) {
      return Optional.ofNullable(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)((EntityGetter)this)
            .getPlayerByUUID(var1)
      );
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI> bridge$getPlayerByName(
      String var1
   ) {
      return ((EntityGetter)this).players().stream().filter(var1x -> var1x.bridge$getName().equals(var1)).findFirst();
   }

   public Optional<CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getEntityById(int var1) {
      return Optional.ofNullable((CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getEntity(var1));
   }

   public void bridge$playSound(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
      Identifier var12 = (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(var7);
      SoundEvent var11;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         var11 = new SoundEvent(var12);
      } else {
         var11 = SoundEvent.createFixedRangeEvent$v1_19_3(var12, 16.0F);
      }

      this.playLocalSound(var1, var3, var5, var11, SoundSource.PLAYERS, var8, var9, var10);
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI> bridge$getPlayerEntities() {
      return ((EntityGetter)this).players();
   }

   public List<CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getEntities() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         return this.bridge$getEntities$v1_17();
      } else if (this instanceof ClientLevel) {
         return this.bridge$getEntities$v1_16_1();
      } else {
         throw new UnsupportedOperationException();
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private ArrayList<CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getEntities$v1_17() {
      ArrayList var1 = new ArrayList();

      for (EntityAccess var3 : this.getEntities$v1_17_0().getAll()) {
         var1.add((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3);
      }

      return var1;
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   private ArrayList<CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getEntities$v1_16_1() {
      ArrayList var1 = new ArrayList();
      ObjectIterator var2 = ((ClientLevel)this).entitiesById$v1_16_1.values().iterator();

      while (var2.hasNext()) {
         Entity var3 = (Entity)var2.next();
         var1.add((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3);
      }

      return var1;
   }

   public List<CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getEntities(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      Predicate<? super CIHOHRHCCIIHROIICOIICCHCHRHHOH> var2
   ) {
      return this.getEntities(null, (AABB)var1, var2);
   }

   @Nullable
   public CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getFirstEntity(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      Predicate<? super CIHOHRHCCIIHROIICOIICCHCHRHHOH> var2
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? this.lunar$getSingleEntity$v1_19_3(var1, var2) : super.bridge$getFirstEntity(var1, var2);
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Nullable
   private CIHOHRHCCIIHROIICOIICCHCHRHHOH lunar$getSingleEntity$v1_19_3(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      Predicate<? super CIHOHRHCCIIHROIICOIICCHCHRHHOH> var2
   ) {
      AtomicReference var3 = new AtomicReference();
      this.getEntities$v1_17_0()
         .get$v1_19_3(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RIROCRCCCRHHOOHOHRCRHOIRHRICRH,
            (AABB)var1,
            new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3)
         );
      return (CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3.get();
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> bridge$getBlockEntities() {
      if (this.getChunkSource() instanceof ClientChunkCache var1) {
         ArrayList var6 = new ArrayList();
         AtomicReferenceArray var3 = var1.storage.chunks;

         for (int var4 = 0; var4 < var3.length(); var4++) {
            LevelChunk var5 = (LevelChunk)var3.get(var4);
            if (var5 != null) {
               var6.addAll(var5.getBlockEntities().values());
            }
         }

         return var6;
      } else {
         return List.of();
      }
   }

   public Collection<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> bridge$getBlockEntities(
      int var1, int var2
   ) {
      if (this.getChunkSource() instanceof ClientChunkCache var3) {
         LevelChunk var5 = var3.getChunk(var1, var2, ChunkStatus.FULL, false);
         if (var5 != null) {
            return var5.getBlockEntities().values();
         }
      }

      return List.of();
   }

   public boolean bridge$isRemote() {
      return this.isClientSide;
   }

   public boolean bridge$isChunkLoaded(int var1, int var2) {
      return this.getChunkSource().hasChunk(var1, var2);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getChunkFromBlockCoords(
      Vector3ic var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getChunkAt(
         new BlockPos(var1.x(), var1.y(), var1.z())
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getChunk(
      int var1, int var2
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getChunk(
         var1, var2
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getWorldChunkManager() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.getBiomeManager();
   }

   public void bridge$setWorldTime(long var1) {
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getWorldInfo() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)this.levelData;
   }

   public int bridge$getDimensionId() {
      if (this.dimension == OVERWORLD) {
         return 0;
      } else if (this.dimension == NETHER) {
         return -1;
      } else if (this.dimension == END) {
         return 1;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
            ? this.dimension.identifier$v1_21_11().hashCode()
            : this.dimension.location$v1_16_1().hashCode();
      }
   }

   public String bridge$getDimensionKey() {
      if (this.dimension == OVERWORLD) {
         return "minecraft:overworld";
      } else if (this.dimension == NETHER) {
         return "minecraft:the_nether";
      } else if (this.dimension == END) {
         return "minecraft:the_end";
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
            ? this.dimension.identifier$v1_21_11().toString().toLowerCase(Locale.ROOT)
            : this.dimension.location$v1_16_1().toString().toLowerCase(Locale.ROOT);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBlockState(
      int var1, int var2, int var3
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((BlockGetter)this)
         .getBlockState(new BlockPos(var1, var2, var3));
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBlockState(
      double var1, double var3, double var5
   ) {
      BlockPos var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? BlockPos.containing$v1_19_4(var1, var3, var5) : new BlockPos(var1, var3, var5);
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((BlockGetter)this)
         .getBlockState(var7);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBlockAt(
      int var1, int var2, int var3
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((BlockGetter)this)
         .getBlockState(new BlockPos(var1, var2, var3))
         .getBlock();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBlockAt(
      double var1, double var3, double var5
   ) {
      BlockPos var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? BlockPos.containing$v1_19_4(var1, var3, var5) : new BlockPos(var1, var3, var5);
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((BlockGetter)this)
         .getBlockState(var7)
         .getBlock();
   }

   public boolean bridge$isInWater(double var1, double var3, double var5) {
      BlockPos var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? BlockPos.containing$v1_19_4(var1, var3, var5) : new BlockPos(var1, var3, var5);
      FluidState var8 = ((BlockGetter)this).getFluidState(var7);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         TypedInstance var9 = (TypedInstance)var8;
         return var9.is(FluidTags.WATER$v1_18_2);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11 ? var8.is$v1_18_2(FluidTags.WATER$v1_18_2) : var8.is$v1_16_1(FluidTags.WATER$v1_16_1);
      }
   }

   public void bridge$spawnParticle(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      boolean var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      int... var15
   ) {
      String var16 = var1.getDataProvider().getName();
      ItemParticleOption var17 = null;
      if (var1
         == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ITEM
         )
       {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            var17 = new ItemParticleOption(ParticleTypes.ITEM, Item.byId(var15[0]));
         } else {
            var17 = new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(Item.byId(var15[0]), 1));
         }
      }

      Identifier var18 = (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(var16);
      ItemParticleOption var19 = var17;
      Consumer var20 = var15x -> {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
            this.addParticle$v1_21_4((ParticleOptions)(var19 != null ? var19 : (SimpleParticleType)var15x), var2, false, var3, var5, var7, var9, var11, var13);
         } else {
            this.addParticle$v1_16_1((ParticleOptions)(var19 != null ? var19 : (SimpleParticleType)var15x), var2, var3, var5, var7, var9, var11, var13);
         }
      };
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         BuiltInRegistries.PARTICLE_TYPE.getOptional(var18).ifPresent(var20);
      } else {
         Registry_v1_16_1.PARTICLE_TYPE.getOptional(var18).ifPresent(var20);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getBiome(
      int var1, int var2, int var3
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 10
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getBiomeManager()
            .getBiome$v1_16_1(new BlockPos(var1, var2, var3))
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getBiomeManager()
            .getBiome$v1_18_2(new BlockPos(var1, var2, var3))
            .value();
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$getBlockCollisionBoxes(
      @Nullable CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      CollisionGetter var3 = (CollisionGetter)this;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 10) {
         return var3.getBlockCollisions$v1_16_1((Entity)var1, (AABB)var2).map(VoxelShape::toAabbs).flatMap(Collection::stream).collect(Collectors.toList());
      } else {
         ArrayList var4 = new ArrayList();

         for (VoxelShape var7 : var3.getBlockCollisions$v1_18_1((Entity)var1, (AABB)var2)) {
            for (AABB var9 : var7.toAabbs()) {
               var4.add((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var9);
            }
         }

         return var4;
      }
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$getCollisionBoxes(
      @Nullable CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      CollisionGetter var3 = (CollisionGetter)this;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 10) {
         return var3.getCollisions$v1_16_1((Entity)var1, (AABB)var2, var0 -> true)
            .map(VoxelShape::toAabbs)
            .flatMap(Collection::stream)
            .collect(Collectors.toList());
      } else {
         ArrayList var4 = new ArrayList();

         for (VoxelShape var7 : var3.getCollisions$v1_18_1((Entity)var1, (AABB)var2)) {
            for (AABB var9 : var7.toAabbs()) {
               var4.add((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var9);
            }
         }

         return var4;
      }
   }

   public boolean bridge$isBlockLoaded(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1) {
      boolean var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         var2 = ((LevelHeightAccessor)this).isOutsideBuildHeight(var1.bridge$getY());
      } else {
         var2 = Level.isOutsideBuildHeight$v1_16_1(var1.bridge$getY());
      }

      return !var2 && this.getChunkSource().hasChunk(var1.bridge$getX() >> 4, var1.bridge$getZ() >> 4);
   }

   public int bridge$getPackedLight(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1) {
      BlockPos var2 = new BlockPos(var1.bridge$getX(), var1.bridge$getY(), var1.bridge$getZ());
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return LightCoordsUtil.getLightCoords$v26_2((BlockAndLightGetter)this, var2);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? LevelRenderer.getLightCoords$v26_1((BlockAndLightGetter)this, var2)
            : LevelRenderer.getLightColor$v1_16_1((BlockAndTintGetter)this, var2);
      }
   }

   public int bridge$getMinBuildHeight() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return ((LevelHeightAccessor)this).getMinY$v1_21_2();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 ? ((LevelHeightAccessor)this).getMinBuildHeight$v1_17_0() : 0;
      }
   }

   public int bridge$getMaxBuildHeight() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return ((LevelHeightAccessor)this).getMaxY$v1_21_2();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? ((LevelHeightAccessor)this).getMaxBuildHeight$v1_17_0()
            : ((BlockGetter)this).getMaxBuildHeight$v1_16_1();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 21
   )
   @Redirect(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Optional;orElseThrow(Ljava/util/function/Supplier;)Ljava/lang/Object;"
      )}
   )
   private <X> X bridge$removeDimension(Optional var1, Supplier<? extends X> var2) {
      return (X)((Level)this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? null
         : var1.orElseThrow(var2));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 34
   )
   @Redirect(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/core/Holder;value()Ljava/lang/Object;"
      )}
   )
   private <X> X bridge$removeValue(Holder var1) {
      return (X)((Level)this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? null
         : var1.value());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 32
   )
   @Redirect(
      method = {"<init>*"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/dimension/DimensionType;coordinateScale$v1_16_5()D"
      )}
   )
   private double bridge$redirectCoordScale(DimensionType var1) {
      return (Level)this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? 1.0
         : var1.coordinateScale$v1_16_5();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @Inject(
      method = {"getChunk$v1_18_1(IILnet/minecraft/world/level/chunk/status/ChunkStatus;Z)Lnet/minecraft/world/level/chunk/ChunkAccess_v1_18_1;"},
      at = {@At("HEAD")}
   )
   private void bridge$ensureInitialized(int var1, int var2, ChunkStatus var3, boolean var4, CallbackInfoReturnable<ChunkAccess_v1_18_1> var5) {
      Level var6 = (Level)this;
      if (var6 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7
         )
       {
         ClientChunkCache var8 = var7.getChunkSource();
         if (var8.emptyChunk == null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8)
                  .bridge$setEmptyChunk(
                     new EmptyLevelChunk(
                        var7,
                        new ChunkPos(0, 0),
                        ((HolderGetter)VanillaRegistries.createWorldLookup$v26_3().lookupOrThrow(Registries.BIOME)).getOrThrow(Biomes.PLAINS$v1_16_5)
                     )
                  );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8)
                  .bridge$setEmptyChunk(
                     new EmptyLevelChunk(
                        var7,
                        new ChunkPos(0, 0),
                        ((HolderGetter)VanillaRegistries.createLookup$v1_19_3().lookupOrThrow(Registries.BIOME)).getOrThrow(Biomes.PLAINS$v1_16_5)
                     )
                  );
            } else {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8)
                  .bridge$setEmptyChunk(new EmptyLevelChunk(var7, new ChunkPos(0, 0), BuiltinRegistries.BIOME.getHolderOrThrow$v1_18_2(Biomes.PLAINS$v1_16_5)));
            }
         }

         if (var8.lightEngine == null) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8)
               .bridge$setLightEngine(new LevelLightEngine(var8, true, var7.dimensionType().hasSkyLight()));
         }
      }
   }

   public File bridge$getWorldDirectory() {
      if (this.getServer() != null) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
            ? this.getServer().storageSource.levelDirectory$v1_19_pre.path().toFile()
            : this.getServer().storageSource.levelPath$v1_16_1.toFile();
      } else {
         return null;
      }
   }

   public UUID bridge$getWorldId() {
      if (this.bridge$uuid == null) {
         File var1 = new File(this.bridge$getWorldDirectory(), "uuid.txt");

         try {
            if (var1.exists()) {
               this.bridge$uuid = UUID.fromString(Files.readString(var1.toPath()));
            } else {
               this.bridge$uuid = UUID.randomUUID();
               Files.writeString(var1.toPath(), this.bridge$uuid.toString());
            }
         } catch (IOException var3) {
            throw new RuntimeException(var3);
         }
      }

      return this.bridge$uuid;
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getScoreboardPackets() {
      ArrayList var1 = new ArrayList();

      for (PlayerTeam var3 : this.getScoreboard().getPlayerTeams()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            var1.add(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)ClientboundSetPlayerTeamPacket.newInstance$v1_16_1(
                  var3, 0
               )
            );
         } else {
            var1.add(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)ClientboundSetPlayerTeamPacket.createAddOrModifyPacket$v1_17_0(
                  var3, true
               )
            );
         }
      }

      ServerScoreboard var5 = new ServerScoreboard((MinecraftServer)null);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5)
            .bridge$setDisplayObjectives$v1_16_1(this.getScoreboard().displayObjectives$v1_16_1);
      } else {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5)
            .bridge$setDisplayObjectives$v1_20_2(this.getScoreboard().displayObjectives$v1_20_2);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5)
            .bridge$setPlayerScores$v1_16_1(this.getScoreboard().playerScores$v1_16_1);
      } else {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5)
            .bridge$setPlayerScores$v1_20_3(this.getScoreboard().playerScores$v1_20_3);
      }

      for (Objective var4 : this.getScoreboard().getObjectives()) {
         var1.addAll(var5.getStartTrackingPackets(var4));
      }

      return var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getBlockEntity(
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getBlockEntity(
         (BlockPos)var1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getScoreBoard() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getScoreboard();
   }

   public boolean bridge$noCollision(
      @Nullable CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      return ((CollisionGetter)this).noCollision((Entity)var1, (AABB)var2);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getPathTypeFromState(
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var1
   ) {
      BlockState var2 = this.getBlockState((BlockPos)var1);
      Block var3 = var2.getBlock();
      if (var2.isAir()) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OPEN;
      } else if (this.lunar$isTrapdoorPath(var2)) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.TRAPDOOR;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && lunar$isBlock(var2, Blocks.POWDER_SNOW$v1_17_0)) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.POWDER_SNOW;
      } else if (lunar$isBlock(var2, Blocks.CACTUS) || lunar$isBlock(var2, Blocks.SWEET_BERRY_BUSH)) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DAMAGE_OTHER;
      } else if (lunar$isBlock(var2, Blocks.HONEY_BLOCK)) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.STICKY_HONEY;
      } else if (lunar$isBlock(var2, Blocks.COCOA)) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.COCOA;
      } else if (!lunar$isBlock(var2, Blocks.WITHER_ROSE)
         && (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8 || !lunar$isBlock(var2, Blocks.POINTED_DRIPSTONE$v1_17_0))) {
         FluidState var4 = var2.getFluidState();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            TypedInstance var5 = (TypedInstance)var4;
            if (var5.is(FluidTags.LAVA$v1_18_2)) {
               return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LAVA;
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
            if (var4.is$v1_18_2(FluidTags.LAVA$v1_18_2)) {
               return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LAVA;
            }
         } else if (var4.is$v1_16_1(FluidTags.LAVA$v1_16_1)) {
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LAVA;
         }

         if (this.lunar$isBurningPath(var2)) {
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DAMAGE_FIRE;
         } else if (var3 instanceof DoorBlock) {
            return var2.getValue(DoorBlock.OPEN)
               ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DOOR_OPEN
               : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DOOR_CLOSED;
         } else if (var3 instanceof BaseRailBlock) {
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RAIL;
         } else if (var3 instanceof LeavesBlock) {
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LEAVES;
         } else if (this.lunar$isFencePath(var3, var2)) {
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FENCE;
         } else if (!((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2)
            .bridge$isPathfindable(
               this,
               var1,
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.LAND
            )) {
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.BLOCKED;
         } else {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               TypedInstance var6 = (TypedInstance)var4;
               if (var6.is(FluidTags.WATER$v1_18_2)) {
                  return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WATER;
               }
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
               if (var4.is$v1_18_2(FluidTags.WATER$v1_18_2)) {
                  return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WATER;
               }
            } else if (var4.is$v1_16_1(FluidTags.WATER$v1_16_1)) {
               return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WATER;
            }

            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OPEN;
         }
      } else {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DAMAGE_CAUTIOUS;
      }
   }

   @Unique
   private boolean lunar$isTrapdoorPath(BlockState var1) {
      if (lunar$isBlock(var1, Blocks.LILY_PAD)) {
         return true;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && lunar$isBlock(var1, Blocks.BIG_DRIPLEAF$v1_17_0)) {
         return true;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         TypedInstance var2 = (TypedInstance)var1;
         return var2.is(BlockTags.TRAPDOORS$v1_18_2);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11 ? var1.is$v1_18_2(BlockTags.TRAPDOORS$v1_18_2) : var1.is$v1_16_1(BlockTags.TRAPDOORS$v1_16_1);
      }
   }

   @Unique
   private boolean lunar$isBurningPath(BlockState var1) {
      if (!lunar$isBlock(var1, Blocks.LAVA) && !lunar$isBlock(var1, Blocks.MAGMA_BLOCK) && !CampfireBlock.isLitCampfire(var1)) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            TypedInstance var2 = (TypedInstance)var1;
            if (var2.is(BlockTags.FIRE$v1_18_2)) {
               return true;
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
            if (var1.is$v1_18_2(BlockTags.FIRE$v1_18_2)) {
               return true;
            }
         } else if (var1.is$v1_16_1(BlockTags.FIRE$v1_16_1)) {
            return true;
         }

         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && lunar$isBlock(var1, Blocks.LAVA_CAULDRON$v1_17_0);
      } else {
         return true;
      }
   }

   @Unique
   private boolean lunar$isFencePath(Block var1, BlockState var2) {
      if (var1 instanceof FenceGateBlock && !(Boolean)var2.getValue(FenceGateBlock.OPEN)) {
         return true;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         TypedInstance var3 = (TypedInstance)var2;
         return var3.is(BlockTags.FENCES$v1_18_2) || var3.is(BlockTags.WALLS$v1_18_2);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11
            ? var2.is$v1_18_2(BlockTags.FENCES$v1_18_2) || var2.is$v1_18_2(BlockTags.WALLS$v1_18_2)
            : var2.is$v1_16_1(BlockTags.FENCES$v1_16_1) || var2.is$v1_16_1(BlockTags.WALLS$v1_16_1);
      }
   }

   @Unique
   private static boolean lunar$isBlock(BlockState var0, Block var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
         return var0.is$v1_16_1(var1);
      } else {
         TypedInstance var2 = (TypedInstance)var0;
         return var2.is(var1);
      }
   }

   public boolean bridge$isRaining() {
      return this.isRaining();
   }

   public boolean bridge$isThundering() {
      return this.isThundering();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getFluidState(
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getFluidState(
         new BlockPos(var1.bridge$getX(), var1.bridge$getY(), var1.bridge$getZ())
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getTickRateManager() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.tickRateManager$v1_20_3();
   }

   private static record RHCIRCIHHHIORORHORCHCOIHCRHRHR<T extends Entity & CIHOHRHCCIIHROIICOIICCHCHRHHOH>() implements AbortableIterationConsumer<T> {
      private final Predicate<? super CIHOHRHCCIIHROIICOIICCHCHRHHOH> CIHRRCRCOICOHICIHCRORRICCOOOHR;
      private final AtomicReference<CIHOHRHCCIIHROIICOIICCHCHRHHOH> OIRCOIICCRHHICROIROIOIRHIIOIHO;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Predicate<? super CIHOHRHCCIIHROIICOIICCHCHRHHOH> var1, AtomicReference<CIHOHRHCCIIHROIICOIICCHCHRHHOH> var2) {
         this.CIHRRCRCOICOHICIHCRORRICCOOOHR = var1;
         this.OIRCOIICCRHHICROIROIOIRHIIOIHO = var2;
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 15,
         max = 39
      )
      public Continuation RHCIRCIHHHIORORHORCHCOIHCRHRHR(T var1) {
         if (this.CIHRRCRCOICOHICIHCRORRICCOOOHR.test(var1)) {
            this.OIRCOIICCRHHICROIROIOIRHIIOIHO.set((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1);
            return Continuation.ABORT;
         } else {
            return Continuation.CONTINUE;
         }
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 40
      )
      public net.minecraft.util.Continuation OROIHROHIRIOOOCCICOOOICHRCOCHI(T var1) {
         if (this.CIHRRCRCOICOHICIHCRORRICCOOOHR.test(var1)) {
            this.OIRCOIICCRHHICROIROIOIRHIIOIHO.set((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1);
            return net.minecraft.util.Continuation.ABORT;
         } else {
            return net.minecraft.util.Continuation.CONTINUE;
         }
      }

      public Predicate<? super CIHOHRHCCIIHROIICOIICCHCHRHHOH> predicate() {
         return this.CIHRRCRCOICOHICIHCRORRICCOOOHR;
      }

      public AtomicReference<CIHOHRHCCIIHROIICOIICCHCHRHHOH> OIHHHHOCOCIOCIOHORHRHIIIHROCOO() {
         return this.OIRCOIICCRHHICROIROIOIRHIIOIHO;
      }
   }
}
