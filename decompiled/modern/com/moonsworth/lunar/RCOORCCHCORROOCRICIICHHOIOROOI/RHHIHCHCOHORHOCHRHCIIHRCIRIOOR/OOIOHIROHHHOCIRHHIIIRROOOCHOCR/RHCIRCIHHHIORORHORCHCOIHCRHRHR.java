package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Holder.Direct;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BuiltinRegistries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ClientLevel {
   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR OROIHROHIRIOOOCCICOOOICHRCOCHI(ClientPacketListener var0) {
      byte var1 = 0;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var1, var1, var1, var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var1, var1, var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var1, var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 10) {
         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var1);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7 ? new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1) : new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({6})
   RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientPacketListener var1) {
      super(
         var1,
         new ClientLevelData(Difficulty.NORMAL, false, false),
         OVERWORLD,
         null,
         DimensionType.DEFAULT_OVERWORLD$v1_16_1,
         0,
         () -> Minecraft.getInstance().getProfiler$v1_16_1(),
         Minecraft.getInstance().levelRenderer,
         false,
         0L
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 9
   )
   RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientPacketListener var1, byte var2) {
      super(
         var1,
         new ClientLevelData(Difficulty.NORMAL, false, false),
         OVERWORLD,
         DimensionType.DEFAULT_OVERWORLD$v1_16_1,
         0,
         () -> Minecraft.getInstance().getProfiler$v1_16_1(),
         Minecraft.getInstance().levelRenderer,
         false,
         0L
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({10})
   RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientPacketListener var1, byte var2, byte var3) {
      super(
         var1,
         new ClientLevelData(Difficulty.NORMAL, false, false),
         OVERWORLD,
         DimensionType.DEFAULT_OVERWORLD$v1_16_1,
         0,
         0,
         () -> Minecraft.getInstance().getProfiler$v1_16_1(),
         Minecraft.getInstance().levelRenderer,
         false,
         0L
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11,
      max = 25
   )
   RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientPacketListener var1, byte var2, byte var3, byte var4) {
      super(
         var1,
         new ClientLevelData(Difficulty.NORMAL, false, false),
         OVERWORLD,
         (Holder)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
            ? (Holder)((HolderGetter)VanillaRegistries.createLookup$v1_19_3().lookupOrThrow(Registries.DIMENSION_TYPE))
               .get(BuiltinDimensionTypes.OVERWORLD)
               .orElseThrow()
            : new Direct(
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
                  ? (DimensionType)Objects.requireNonNull((DimensionType)BuiltinRegistries.DIMENSION_TYPE$v1_19_pre.get(BuiltinDimensionTypes.OVERWORLD))
                  : DimensionType.DEFAULT_OVERWORLD$v1_16_1
            )),
         0,
         0,
         () -> Minecraft.getInstance().getProfiler$v1_16_1(),
         Minecraft.getInstance().levelRenderer,
         false,
         0L
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 38
   )
   RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientPacketListener var1, byte var2, byte var3, byte var4, byte var5) {
      super(
         var1,
         ClientLevelData.newInstance(Difficulty.NORMAL, false, false),
         OVERWORLD,
         ORHIICHHOORORCHROCCICIIICCRHHI(var1),
         0,
         0,
         Minecraft.getInstance().levelRenderer,
         false,
         0L,
         0
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientPacketListener var1, byte var2, byte var3, byte var4, byte var5, byte var6) {
      super(
         var1,
         ClientLevelData.newInstance(Difficulty.NORMAL, false, false),
         OVERWORLD,
         ORHIICHHOORORCHROCCICIIICCRHHI(var1),
         0,
         0,
         Minecraft.getInstance().levelExtractor$v26_2,
         false,
         0L,
         0
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   private static Reference<DimensionType> ORHIICHHOORORCHROCCICIIICCRHHI(ClientPacketListener var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         Reference var3 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
         if (var3 == null) {
            var3 = (Reference)((HolderGetter)VanillaRegistries.createWorldLookup$v26_3().lookupOrThrow(Registries.DIMENSION_TYPE))
               .get(BuiltinDimensionTypes.OVERWORLD)
               .orElseThrow();
         }

         DimensionType var4 = (DimensionType)var3.value();
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4)
            .bridge$setTimelines$v1_21_11(HolderSet.empty$v1_20_5());
         return var3;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         Reference var1 = (Reference)((HolderGetter)VanillaRegistries.createLookup$v1_19_3().lookupOrThrow(Registries.DIMENSION_TYPE))
            .get(BuiltinDimensionTypes.OVERWORLD)
            .orElseThrow();
         DimensionType var2 = (DimensionType)var1.value();
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2)
            .bridge$setTimelines$v1_21_11(HolderSet.empty$v1_20_5());
         return var1;
      } else {
         return (Reference<DimensionType>)((HolderGetter)VanillaRegistries.createLookup$v1_19_3().lookupOrThrow(Registries.DIMENSION_TYPE))
            .get(BuiltinDimensionTypes.OVERWORLD)
            .orElseThrow();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @NotNull
   public String gatherChunkSourceStats() {
      return "Chunks[C] W: " + this.chunkSource.gatherStats() + " E: " + this.entityStorage$v1_17_0.gatherStats();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Nullable
   public MinecraftServer getServer$v1_17_0() {
      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @NotNull
   public BlockPos getSharedSpawnPos$v1_19_pre() {
      return new BlockPos(0, 0, 0);
   }
}
