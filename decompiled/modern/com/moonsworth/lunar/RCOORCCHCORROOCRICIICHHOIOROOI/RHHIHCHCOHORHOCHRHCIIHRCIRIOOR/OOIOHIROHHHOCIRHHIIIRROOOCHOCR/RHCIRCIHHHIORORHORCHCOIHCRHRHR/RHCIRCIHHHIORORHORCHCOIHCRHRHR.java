package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.datafixers.util.Either;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.Component;
import java.util.List;
import java.util.Set;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.Holder.Reference.Type;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.LingeringPotionItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.alchemy.PotionContents;
import org.jetbrains.annotations.Nullable;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements ORHIICHHOORORCHROCCICIIICCRHHI {
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR OIIRICORICCIOOIHOCIOIOIOOCIRRH() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
            ? new OROIHROHIRIOOOCCICOOOICHRCOCHI(MobEffects.SLOWNESS$v1_20_5)
            : MobEffects.MOVEMENT_SLOWDOWN$v1_16_1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR IIIIRRIIORRORCIHHRICRHHCRIHIRI() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? new OROIHROHIRIOOOCCICOOOICHRCOCHI(MobEffects.SPEED$v1_20_5) : MobEffects.MOVEMENT_SPEED$v1_16_1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR ROHIHOCRCCOOOROOHHOOORROCICCIH() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? new OROIHROHIRIOOOCCICOOOICHRCOCHI(MobEffects.INSTANT_HEALTH$v1_20_5) : MobEffects.HEAL$v1_16_1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR ORRRRROHRHIOHHIHCCCIIHOIRROIOI() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? new OROIHROHIRIOOOCCICOOOICHRCOCHI(MobEffects.BLINDNESS$v1_20_5) : MobEffects.BLINDNESS$v1_16_1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR OCRCIHRICIIIORHHOOOHCRIHOROCCH() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? new OROIHROHIRIOOOCCICOOOICHRCOCHI(MobEffects.HASTE$v1_20_5) : MobEffects.DIG_SPEED$v1_16_1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR IORCORORHROIIOCICRROCORRIHROHO() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? new OROIHROHIRIOOOCCICOOOICHRCOCHI(MobEffects.WEAKNESS$v1_20_5) : MobEffects.WEAKNESS$v1_16_1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR HHRRICORHCCOHOHOHOCOCHIHICOORO() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? new OROIHROHIRIOOOCCICOOOICHRCOCHI(MobEffects.STRENGTH$v1_20_5) : MobEffects.DAMAGE_BOOST$v1_16_1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(
      int var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)BuiltInRegistries.MOB_EFFECT
            .byId(var1)
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)Registry_v1_16_1.MOB_EFFECT
            .byId(var1);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHRCOIOIHCOCRCIORROCCOCRIRHCIH(
      String var1
   ) {
      Identifier var2 = Identifier.newInstance("minecraft", var1);
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)BuiltInRegistries.MOB_EFFECT
            .getOptional(var2)
            .orElse(null)
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)Registry_v1_16_1.MOB_EFFECT
            .get(var2);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      int var1, String var2, int var3, int var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         MobEffect var5 = (MobEffect)this.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(var2);
         if (var5 != null) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)MobEffectInstance.newInstance$v1_20_5(
               BuiltInRegistries.MOB_EFFECT.wrapAsHolder(var5), var3, var4
            );
         } else {
            HolderOwner var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
               ? (HolderOwner)BuiltInRegistries.MOB_EFFECT
               : BuiltInRegistries.MOB_EFFECT.holderOwner$v1_19_3();
            Reference var7 = Reference.newInstance$v1_19_3(
               Type.STAND_ALONE,
               var6,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$create(
                  BuiltInRegistries.MOB_EFFECT.key().registryName, (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(var2)
               ),
               (MobEffect)this.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(var1)
            );
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)MobEffectInstance.newInstance$v1_20_5(
               var7, var3, var4
            );
         }
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)MobEffectInstance.newInstance$v1_16_1(
            (MobEffect)this.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(var1), var3, var4
         );
      }
   }

   public String HCCHCHCCOHIICIORIRORRIRRHIHROH(String var1) {
      return I18n.get(var1, new Object[0]);
   }

   public Component RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      MobEffectInstance var2 = (MobEffectInstance)var1;
      return (Component)RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2)
         .map(
            var0 -> CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0
               ),
            CCCRIROROCORHRRIIOCIOHRCROIOHH::asAdventure
         );
   }

   public String OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      MobEffectInstance var2 = (MobEffectInstance)var1;
      return (String)RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2).map(net.minecraft.network.chat.Component::getString, var0 -> var0);
   }

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      return var1.bridge$getItem() instanceof SplashPotionItem;
   }

   public boolean ORHIICHHOORORCHROCCICIIICCRHHI(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      return var1.bridge$getItem() instanceof LingeringPotionItem;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR var1, String var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         ((ItemStack)var1)
            .components$v1_20_5
            .set(
               DataComponents.POTION_CONTENTS,
               PotionContents.newInstance$v1_20_5(
                  BuiltInRegistries.POTION$v1_20_5
                     .wrapAsHolder(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(var2)
                        )
                     )
               )
            );
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
            .CIHIORCICOOCHOHOIRIICICOIRRRHI();
         var3.bridge$putString("Potion", var2);
         var1.bridge$setTagCompound(var3);
      }
   }

   public List<String> RIRCOHIIOIIRCCIOOHOCCCCCIRCORR() {
      Set var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? BuiltInRegistries.POTION$v1_20_5.entrySet()
         : (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? BuiltInRegistries.POTION$v1_19_3.entrySet() : Registry_v1_16_1.POTION.entrySet());
      return var1.stream()
         .map(
            var0 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
                  ? ((ResourceKey)var0.getKey()).identifier$v1_21_11().toString()
                  : ((ResourceKey)var0.getKey()).location$v1_16_1().toString()
         )
         .toList();
   }

   @Nullable
   public String OROIHROHIRIOOOCCICOOOICHRCOCHI(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      ItemStack var2 = (ItemStack)var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         PotionContents var4 = (PotionContents)var2.components$v1_20_5.get(DataComponents.POTION_CONTENTS);
         return var4 == null ? null : var4.potion$v1_20_5.<String>map(Holder::getRegisteredName$v1_20_5).orElse(null);
      } else if (!var2.hasTag$v1_16_1()) {
         return null;
      } else {
         CompoundTag var3 = var2.getTag$v1_16_1();
         return !var3.contains("Potion") ? null : var3.getString$v1_16_1("Potion");
      }
   }

   public static Either<net.minecraft.network.chat.Component, String> RHCIRCIHHHIORORHORCHCOIHCRHRHR(MobEffectInstance var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
         return Either.left(MobEffectUtil.formatDuration$v1_20_3(var0, 1.0F, 20.0F));
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16
            ? Either.left(MobEffectUtil.formatDuration$v1_19_4(var0, 1.0F))
            : Either.right(MobEffectUtil.formatDuration$v1_16_1(var0, 1.0F));
      }
   }
}
