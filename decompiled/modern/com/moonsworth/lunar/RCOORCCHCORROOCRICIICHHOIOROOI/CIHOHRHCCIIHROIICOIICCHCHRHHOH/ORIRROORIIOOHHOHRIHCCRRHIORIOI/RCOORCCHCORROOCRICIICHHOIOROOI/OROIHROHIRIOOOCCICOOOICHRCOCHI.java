package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.DyeableArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 28
)
@Mixin({ArmorItem.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public Holder<ArmorMaterial> material$v1_20_5;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   private ArmorMaterial lunar$armorMaterial$v1_21_2;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   private ArmorType lunar$armorType$v1_21_2;

   @Shadow
   public abstract net.minecraft.world.item.ArmorMaterial getMaterial$v1_16_1();

   @Shadow
   public abstract EquipmentSlot getEquipmentSlot$v1_19_4();

   @Shadow
   public abstract EquipmentSlot getSlot$v1_16_1();

   @Shadow
   public abstract float getToughness$v1_16_1();

   @Shadow
   public abstract int getDefense$v1_16_1();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/world/item/equipment/ArmorMaterial;Lnet/minecraft/world/item/equipment/ArmorType;Lnet/minecraft/world/item/Item$Properties;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$init(ArmorMaterial var1, ArmorType var2, Properties var3, CallbackInfo var4) {
      this.lunar$armorMaterial$v1_21_2 = var1;
      this.lunar$armorType$v1_21_2 = var2;
   }

   public int bridge$getArmorIndex() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return this.lunar$armorType$v1_21_2.slot.index;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? this.getEquipmentSlot$v1_19_4().index : this.getSlot$v1_16_1().index;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH bridge$getSlot() {
      EquipmentSlot var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         var1 = this.lunar$armorType$v1_21_2.slot;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         var1 = this.getEquipmentSlot$v1_19_4();
      } else {
         var1 = this.getSlot$v1_16_1();
      }

      if (var1 == EquipmentSlot.MAINHAND) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH.MAINHAND;
      } else if (var1 == EquipmentSlot.OFFHAND) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH.OFFHAND;
      } else if (var1 == EquipmentSlot.FEET) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH.FEET;
      } else if (var1 == EquipmentSlot.LEGS) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH.LEGS;
      } else if (var1 == EquipmentSlot.CHEST) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH.CHEST;
      } else {
         return var1 == EquipmentSlot.HEAD
            ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH.HEAD
            : null;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getArmorMaterial() {
      String var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         var1 = this.lunar$armorMaterial$v1_21_2.assetId$v1_21_4.identifier$v1_21_11().getPath().toLowerCase();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         var1 = this.lunar$armorMaterial$v1_21_2.assetId$v1_21_4.location$v1_16_1().getPath().toLowerCase();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         var1 = this.lunar$armorMaterial$v1_21_2.modelId$v1_21_2.getPath().toLowerCase();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         Optional var2 = this.material$v1_20_5.unwrapKey();
         if (!var2.isPresent()) {
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.UNKNOWN;
         }

         ResourceKey var3 = (ResourceKey)var2.get();
         var1 = var3.location$v1_16_1().getPath().toLowerCase();
      } else {
         var1 = this.getMaterial$v1_16_1().getName();
      }

      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.fromMaterial(
         var1
      );
   }

   public int bridge$getColor(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 && this instanceof DyeableArmorItem var2) {
         return var2.getColor((ItemStack)var1);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
            ? ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)var1.bridge$getDataComponent(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROHIHHHHOIRCRIRCHCOOOORCRIIII
               ))
               .bridge$getRgb()
            : 0;
      }
   }

   public boolean bridge$hasColor(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 && this instanceof DyeableArmorItem var2) {
         return var2.hasCustomColor((ItemStack)var1);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
            ? var1.bridge$getDataComponent(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROHIHHHHOIRCRIRCHCOOOORCRIIII
               )
               != null
            : false;
      }
   }

   public String bridge$getResourcePath() {
      boolean var1 = this.bridge$getSlot()
         == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH.LEGS;
      Object var2 = null;
      String var3 = this.bridge$getArmorMaterial().getMaterial();
      String var4 = "minecraft";
      int var5 = var3.indexOf(58);
      if (var5 != -1) {
         var4 = var3.substring(0, var5);
         var3 = var3.substring(var5 + 1);
      }

      String var6;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         StringBuilder var7 = new StringBuilder();
         var7.append(var4).append(":textures/entity/equipment/humanoid");
         if (var1) {
            var7.append("_leggings");
         }

         var7.append("/").append(var3);
         if (var2 != null) {
            var7.append("_").append((String)var2);
         }

         var7.append(".png");
         var6 = var7.toString();
      } else {
         var6 = String.format("%s:textures/models/armor/%s_layer_%d%s.png", var4, var3, var1 ? 2 : 1, var2 == null ? "" : String.format("_%s", var2));
      }

      return var6;
   }

   public float bridge$getArmorToughness(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         return this.getToughness$v1_16_1();
      } else {
         DataComponentHolder var2 = (DataComponentHolder)var1;
         ItemAttributeModifiers var3 = (ItemAttributeModifiers)var2.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
         float var4 = 0.0F;

         for (Entry var6 : var3.modifiers()) {
            if (var6.attribute() == Attributes.ARMOR_TOUGHNESS$v1_20_5) {
               var4 += (float)var6.modifier().amount$v1_20_5();
            }
         }

         return var4;
      }
   }

   public int bridge$getArmorValue(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         return this.getDefense$v1_16_1();
      } else {
         ItemAttributeModifiers var2 = (ItemAttributeModifiers)((DataComponentHolder)var1)
            .getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
         int var3 = 0;

         for (Entry var5 : var2.modifiers()) {
            if (var5.attribute() == Attributes.ARMOR$v1_20_5) {
               var3 += (int)var5.modifier().amount$v1_20_5();
            }
         }

         return var3;
      }
   }
}
