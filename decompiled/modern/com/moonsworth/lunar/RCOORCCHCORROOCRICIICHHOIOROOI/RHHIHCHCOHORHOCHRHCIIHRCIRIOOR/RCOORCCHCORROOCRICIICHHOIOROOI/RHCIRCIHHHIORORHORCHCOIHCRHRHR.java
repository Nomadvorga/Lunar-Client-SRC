package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.core.DefaultedMappedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   private static DefaultedMappedRegistry<Item> IHCHHHIHRRRCHOHRCHOROHOOCIRRIO;
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   private static DefaultedMappedRegistry<Potion> CRHRRHICIOIIIICCRCHOHCHICOCCHI;
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   private static DefaultedMappedRegistry<EntityType<?>> ORRIIIHIROCIHCOHRIRICHHIOHCICR;

   public static Potion RHCIRCIHHHIORORHORCHCOIHCRHRHR(Identifier var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
            ? (Potion)BuiltInRegistries.POTION$v1_20_5.getValue$v1_21_2(var0)
            : (Potion)BuiltInRegistries.POTION$v1_20_5.get$v1_19_3(var0);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
            ? (Potion)BuiltInRegistries.POTION$v1_19_3.get$v1_19_3(var0)
            : (Potion)Registry_v1_16_1.POTION.get$v1_16_1(var0);
      }
   }

   public static Item OROIHROHIRIOOOCCICOOOICHRCOCHI(Identifier var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return (Item)BuiltInRegistries.ITEM.getValue$v1_21_2(var0);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
            ? (Item)BuiltInRegistries.ITEM.get$v1_19_3(var0)
            : (Item)Registry_v1_16_1.ITEM.get$v1_16_1(var0);
      }
   }

   public static Identifier RHCIRCIHHHIORORHORCHCOIHCRHRHR(Item var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? BuiltInRegistries.ITEM.getKey(var0) : Registry_v1_16_1.ITEM.getKey(var0);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   public static Holder<Item> ORHIICHHOORORCHROCCICIIICCRHHI(Identifier var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? (Holder)BuiltInRegistries.ITEM.get$v1_21_2(var0).orElseThrow()
         : (Holder)BuiltInRegistries.ITEM.getHolder$v1_20_5(var0).orElseThrow();
   }

   public static EntityType<?> CIHOHRHCCIIHROIICOIICCHCHRHHOH(Identifier var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return (EntityType<?>)BuiltInRegistries.ENTITY_TYPE.getValue$v1_21_2(var0);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
            ? (EntityType)BuiltInRegistries.ENTITY_TYPE.get$v1_19_3(var0)
            : (EntityType)Registry_v1_16_1.ENTITY_TYPE.get$v1_16_1(var0);
      }
   }

   public static Identifier RHCIRCIHHHIORORHORCHCOIHCRHRHR(EntityType<?> var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? BuiltInRegistries.ENTITY_TYPE.getKey(var0) : Registry_v1_16_1.ENTITY_TYPE.getKey(var0);
   }
}
