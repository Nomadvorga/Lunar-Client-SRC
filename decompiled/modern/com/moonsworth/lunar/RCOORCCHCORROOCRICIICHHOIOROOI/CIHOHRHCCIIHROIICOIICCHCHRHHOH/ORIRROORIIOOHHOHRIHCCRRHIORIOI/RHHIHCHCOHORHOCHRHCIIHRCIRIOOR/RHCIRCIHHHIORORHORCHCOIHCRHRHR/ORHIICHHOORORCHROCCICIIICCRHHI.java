package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biome.BiomeCategory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Biome.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public BiomeCategory biomeCategory$v1_16_1;

   @Shadow
   public abstract Component getName$v1_16_1();

   @Shadow
   public abstract float getTemperature$v1_16_1(BlockPos var1);

   @Shadow
   public abstract float getTemperature$v1_21_2(BlockPos var1, int var2);

   public String bridge$getBiomeName() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 6) {
         return this.getName$v1_16_1().getString();
      } else {
         ClientLevel var1 = Minecraft.instance.level;
         if (var1 != null) {
            Biome var2 = (Biome)this;
            Identifier var3 = null;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var3 = var1.registryAccess$v1_19_4().lookupOrThrow$v1_21_2(Registries.BIOME).getKey(var2);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
               var3 = var1.registryAccess$v1_19_4().registryOrThrow$v1_19_3(Registries.BIOME).getKey(var2);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               var3 = var1.registryAccess$v1_18_2().registryOrThrow$v1_19_3(Registries.BIOME).getKey(var2);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
               var3 = var1.registryAccess$v1_18_2().registryOrThrow$v1_18_2(Registry_v1_16_1.BIOME_REGISTRY).getKey(var2);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
               var3 = var1.registryAccess$v1_16_5().registryOrThrow$v1_17_0(Registry_v1_16_1.BIOME_REGISTRY).getKey(var2);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 7) {
               var3 = var1.registryAccess$v1_16_5().registryOrThrow$v1_16_5(Registry_v1_16_1.BIOME_REGISTRY).getKey(var2);
            }

            if (var3 != null) {
               return var3.toString();
            }
         }

         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 11 ? "minecraft:unknown" : "minecraft:" + this.biomeCategory$v1_16_1.name;
      }
   }

   public Optional<Integer> bridge$getBiomeID() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 6 ? Optional.of(Registry_v1_16_1.BIOME$v1_16_1.getId((Biome)this)) : Optional.empty();
   }

   public float bridge$getTemperature(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25 ? this.getTemperature$v1_16_1((BlockPos)var1) : this.getTemperature$v1_21_2((BlockPos)var1, 0);
   }
}
