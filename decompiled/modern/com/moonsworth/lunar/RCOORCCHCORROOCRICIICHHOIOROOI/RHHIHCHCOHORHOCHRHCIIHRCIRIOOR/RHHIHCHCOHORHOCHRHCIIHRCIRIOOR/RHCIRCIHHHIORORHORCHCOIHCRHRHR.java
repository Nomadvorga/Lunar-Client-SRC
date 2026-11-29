package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.Component;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import lombok.Generated;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public CRROROCORRCIRRHIIORHICIRIHICIH HOICHCHRHHOCROHCOICORHICIHCRHO() {
      return (CRROROCORRCIRRHIIORHICIRIHICIH)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? EntityTypes.RABBIT : EntityType.RABBIT$v1_16_1);
   }

   public CRROROCORRCIRRHIIORHICIRIHICIH CIIIHCHIRRHORHHHICICCOICRHCOOI() {
      return (CRROROCORRCIRRHIIORHICIRIHICIH)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? EntityTypes.CREEPER : EntityType.CREEPER$v1_16_1);
   }

   public CRROROCORRCIRRHIIORHICIRIHICIH CRCHCCCCHIIORHRHCCROHHHOOIIIII() {
      return (CRROROCORRCIRRHIIORHICIRIHICIH)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? EntityTypes.CHICKEN : EntityType.CHICKEN$v1_16_1);
   }

   public Map<String, Class<CIHOHRHCCIIHROIICOIICCHCHRHHOH>> HOOHCHOCIRCHOCHRHCCHIROORRIIRI() {
      try {
         HashMap var1 = new HashMap();

         for (Field var5 : (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? EntityTypes.class : EntityType.class).getDeclaredFields()) {
            int var6 = var5.getModifiers();
            if (EntityType.class.isAssignableFrom(var5.getType())) {
               Type var8 = var5.getGenericType();
               if (var8 instanceof ParameterizedType) {
                  ParameterizedType var7 = (ParameterizedType)var8;
                  if (Modifier.isPublic(var6) && Modifier.isStatic(var6)) {
                     Type[] var14 = var7.getActualTypeArguments();
                     if (var14.length == 1) {
                        Type var10 = var14[0];
                        if (var10 instanceof Class) {
                           Class var9 = (Class)var10;
                           EntityType var15 = (EntityType)var5.get(null);
                           if (var15 != null) {
                              String var11 = var15.toString();
                              String var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
                                 ? var15.toShortString$v1_17_0()
                                 : var11.substring(var11.lastIndexOf(46) + 1);
                              var1.put(var12, var9);
                           }
                        }
                     }
                  }
               }
            }
         }

         return Map.copyOf(var1);
      } catch (IllegalAccessException var13) {
         throw var13;
      }
   }

   public Component CIHIORCICOOCHOHOIRIICICOIRRRHI(String var1) {
      EntityType var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(var1)
      );
      if (var2 == null) {
         return Component.empty();
      } else {
         if (!"minecraft:pig".equals(var1)) {
            EntityType var3;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var3 = (EntityType)BuiltInRegistries.ENTITY_TYPE.getValue$v1_21_2(BuiltInRegistries.ENTITY_TYPE.getDefaultKey());
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               var3 = (EntityType)BuiltInRegistries.ENTITY_TYPE.get$v1_19_3(BuiltInRegistries.ENTITY_TYPE.getDefaultKey());
            } else {
               var3 = (EntityType)Registry_v1_16_1.ENTITY_TYPE.get$v1_16_1(Registry_v1_16_1.ENTITY_TYPE.getDefaultKey());
            }

            if (Objects.equals(var2, var3)) {
               return Component.empty();
            }
         }

         return CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.getDescription()
         );
      }
   }

   public int bridge$getEntityId(String var1) {
      return -1;
   }
}
