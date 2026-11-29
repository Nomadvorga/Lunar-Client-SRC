package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.storage.PrimaryLevelData;
import net.minecraft.world.level.storage.LevelData.RespawnData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({PrimaryLevelData.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public int xSpawn$v1_16_1;
   @Shadow
   public int ySpawn$v1_16_1;
   @Shadow
   public int zSpawn$v1_16_1;
   @Shadow
   public long gameTime;
   @Shadow
   public BlockPos spawnPos$v1_20_5;
   @Shadow
   public RespawnData respawnData$v1_21_9;

   @Shadow
   public abstract boolean isRaining$v1_16_1();

   public int bridge$getSpawnX() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return this.respawnData$v1_21_9.globalPos.pos.x;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? this.spawnPos$v1_20_5.x : this.xSpawn$v1_16_1;
      }
   }

   public int bridge$getSpawnY() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return this.respawnData$v1_21_9.globalPos.pos.y;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? this.spawnPos$v1_20_5.y : this.ySpawn$v1_16_1;
      }
   }

   public int bridge$getSpawnZ() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return this.respawnData$v1_21_9.globalPos.pos.z;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? this.spawnPos$v1_20_5.z : this.zSpawn$v1_16_1;
      }
   }

   public long bridge$getGameTime() {
      return this.gameTime;
   }

   public boolean bridge$isRaining() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         throw new CIHOHRHCCIIHROIICOIICCHCHRHHOH("ClientLevelData.isRaining()");
      } else {
         return this.isRaining$v1_16_1();
      }
   }
}
