package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import javax.annotation.Nullable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({EntityType.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH<T extends Entity & com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH>
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CRROROCORRCIRRHIIORHICIRIHICIH {
   @Shadow
   @Nullable
   public abstract T create$v1_16_1(Level var1);

   @Shadow
   public abstract T create$v1_21_2(Level var1, EntitySpawnReason var2);

   public T bridge$create(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? this.create$v1_21_2((Level)var1, EntitySpawnReason.COMMAND) : this.create$v1_16_1((Level)var1);
   }
}
