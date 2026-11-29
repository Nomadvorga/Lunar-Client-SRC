package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.SectionPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess_v1_16_1;
import net.minecraft.world.level.chunk.ChunkAccess_v1_18_1;
import net.minecraft.world.level.chunk.ChunkBiomeContainer;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import org.joml.Vector3i;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({LevelChunk.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public ChunkPos chunkPos$v1_16_1;
   @Final
   @Shadow
   public Level level;
   public boolean loaded;

   @Shadow
   public abstract ChunkBiomeContainer getBiomes$v1_16_1();

   @Shadow
   public abstract void getEntities$v1_16_1(Entity var1, AABB var2, List<Entity> var3, Predicate<? super Entity> var4);

   @Shadow
   public abstract BlockState getBlockState(BlockPos var1);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Shadow
   public abstract int getMinBuildHeight$v1_17_0();

   @Shadow
   public abstract int getHeight$v1_16_1(Types var1, int var2, int var3);

   public List<CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getEntities(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      Predicate<? super CIHOHRHCCIIHROIICOIICCHCHRHHOH> var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         ArrayList var3 = new ArrayList();
         this.getEntities$v1_16_1(null, (AABB)var1, var3, var1x -> var2.test(var1x));
         return var3;
      } else {
         return ((CCCRIROROCORHRRIIOCIOHRCROIOHH)this.level).bridge$getEntities(var1, var2);
      }
   }

   public CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getWorld() {
      return (CCCRIROROCORHRRIIOCIOHRCROIOHH)this.level;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getBiome(
      Vector3i var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         Holder var3 = ((LevelReader)this.level).getBiome$v1_18_2(new BlockPos(var1.x(), var1.y(), var1.z()));
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3.value();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.bridge$this$v1_18()
            .getNoiseBiome$v1_18_2(var1.x(), var1.y(), var1.z())
            .value();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 10
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.bridge$this$v1_18()
               .getNoiseBiome$v1_18_1(var1.x(), var1.y(), var1.z())
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getBiomes$v1_16_1()
               .getNoiseBiome$v1_16_1(var1.x(), var1.y(), var1.z());
      }
   }

   @Unique
   private ChunkPos lunar$getChunkPos() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10 ? this.bridge$this$v1_18().chunkPos : this.chunkPos$v1_16_1;
   }

   public int bridge$getX() {
      return this.lunar$getChunkPos().x;
   }

   public int bridge$getZ() {
      return this.lunar$getChunkPos().z;
   }

   public int bridge$getHeightmapHeight(int var1, int var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10
         ? this.bridge$this$v1_18().getHeight(Types.MOTION_BLOCKING, var1 & 15, var2 & 15)
         : this.getHeight$v1_16_1(Types.MOTION_BLOCKING, var1 & 15, var2 & 15);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBlockState(
      int var1, int var2, int var3
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getBlockState(
         new BlockPos(var1, var2, var3)
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBlockState(
      ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getBlockState(
         (BlockPos)var1
      );
   }

   public int bridge$getSkyLight(ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
   }

   public int bridge$getBlockLight(ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
   }

   public boolean bridge$isLoaded() {
      return this.loaded;
   }

   public void bridge$setLoaded(boolean var1) {
      this.loaded = var1;
   }

   public int bridge$getMinSection() {
      int var1 = 0;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         var1 = this.bridge$this$v1_18().getMinY$v1_21_2();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10) {
         var1 = this.bridge$this$v1_18().getMinBuildHeight$v1_18_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         var1 = this.getMinBuildHeight$v1_17_0();
      }

      return SectionPos.blockToSectionCoord(var1);
   }

   public int bridge$getMaxSection() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10
         ? this.bridge$this$v1_18().getHighestSectionPosition()
         : this.bridge$this$v1_16().getHighestSectionPosition();
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10
   )
   @Unique
   private ChunkAccess_v1_18_1 bridge$this$v1_18() {
      return (ChunkAccess_v1_18_1)this;
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Unique
   private ChunkAccess_v1_16_1 bridge$this$v1_16() {
      return (ChunkAccess_v1_16_1)this;
   }
}
