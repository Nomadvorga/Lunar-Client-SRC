package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.AirItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SignItem;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({Item.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Final
   @Shadow
   public DataComponentMap components$v1_20_5;
   @Unique
   private String lunar$genericType = null;

   @Shadow
   public abstract boolean isFoil(ItemStack var1);

   @Shadow
   public abstract boolean isValidRepairItem$v1_16_1(ItemStack var1, ItemStack var2);

   @Shadow
   public abstract DataComponentMap components$v1_20_5();

   public boolean bridge$isItemPotion() {
      return this instanceof PotionItem;
   }

   public boolean bridge$isMushroomStew() {
      return this == Items.MUSHROOM_STEW;
   }

   public boolean bridge$hasEffect(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      return this.isFoil((ItemStack)var1);
   }

   public Integer bridge$getColorFromItemStack(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1, int var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            "Not supported on 1.21.4+"
         );
      } else {
         return Minecraft.getInstance().itemColors$v1_16_1.getColor((ItemStack)var1, var2);
      }
   }

   public boolean bridge$isItemBlock() {
      return this instanceof BlockItem;
   }

   public String bridge$getRegistryName() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (Item)this
         )
         .toString();
   }

   public boolean bridge$isRepairable(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var2
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(
               var1
            )
            .isValidRepairItem$v1_21_2(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(
                  var2
               )
            )
         : this.isValidRepairItem$v1_16_1(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(
               var1
            ),
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(
               var2
            )
         );
   }

   public boolean bridge$isItemSkull() {
      Item var1 = (Item)this;
      return var1.equals(Items.CREEPER_HEAD)
         || var1.equals(Items.PLAYER_HEAD)
         || var1.equals(Items.ZOMBIE_HEAD)
         || var1.equals(Items.DRAGON_HEAD)
         || var1.equals(Items.SKELETON_SKULL)
         || var1.equals(Items.WITHER_SKELETON_SKULL);
   }

   public boolean bridge$isItemBeacon() {
      Item var1 = (Item)this;
      return var1.equals(Items.BEACON);
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$getBlockFromItem() {
      if (this.bridge$isItemBlock()) {
         BlockItem var1 = (BlockItem)this;
         Block var2 = var1.getBlock();
         return Optional.of((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2);
      } else {
         return Optional.empty();
      }
   }

   public boolean bridge$isItemArrow() {
      return (Item)this instanceof ArrowItem;
   }

   public boolean bridge$isBundle() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 ? (Item)this instanceof BundleItem : false;
   }

   public boolean bridge$isAxe() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? this.lunar$isGenericType("_axe") : (Item)this instanceof AxeItem;
   }

   public boolean bridge$isArmor() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
         ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.fromPath(
               BuiltInRegistries.ITEM.getKey((Item)this).getPath()
            )
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.ARMOR
         : this instanceof ArmorItem;
   }

   public boolean bridge$isItemAir() {
      return (Item)this instanceof AirItem;
   }

   public boolean bridge$isItemSign() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? this.components$v1_20_5().has(DataComponents.SIGN_TEXT_BACK$v26_3) || this.components$v1_20_5().has(DataComponents.SIGN_TEXT_FRONT$v26_3)
         : (Item)this instanceof SignItem || OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 && (Item)this instanceof HangingSignItem;
   }

   public boolean bridge$isItemRod() {
      Item var1 = (Item)this;
      return var1.equals(Items.FISHING_ROD);
   }

   public boolean bridge$isItemCarrotOnStick() {
      Item var1 = (Item)this;
      return var1.equals(Items.CARROT_ON_A_STICK);
   }

   public boolean bridge$isItemCarpet() {
      return this instanceof BlockItem var1 ? var1.getBlock() instanceof CarpetBlock : false;
   }

   public boolean bridge$isItemBasicTool() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return this.lunar$isGenericType("_hoe")
            || this.lunar$isGenericType("_shovel")
            || this.lunar$isGenericType("_axe")
            || this.lunar$isGenericType("_pickaxe");
      } else {
         Item var1 = (Item)this;
         return var1 instanceof HoeItem || var1 instanceof ShovelItem || var1 instanceof AxeItem || this.lunar$isGenericType("_pickaxe");
      }
   }

   public boolean bridge$isItemPickaxe() {
      return this.lunar$isGenericType("_pickaxe");
   }

   public boolean bridge$isItemShovel() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? this.lunar$isGenericType("_shovel") : (Item)this instanceof ShovelItem;
   }

   public boolean bridge$isItemSword() {
      return this.lunar$isGenericType("_sword");
   }

   public boolean bridge$isItemBow() {
      Item var1 = (Item)this;
      return var1.equals(Items.BOW);
   }

   public boolean bridge$isCrossbow() {
      Item var1 = (Item)this;
      return var1.equals(Items.CROSSBOW);
   }

   public boolean bridge$isTrident() {
      Item var1 = (Item)this;
      return var1.equals(Items.TRIDENT);
   }

   public boolean bridge$isMace() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 24) {
         return false;
      } else {
         Item var1 = (Item)this;
         return var1.equals(Items.MACE$v1_20_5);
      }
   }

   public boolean bridge$isSpear() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 35) {
         return false;
      } else {
         Item var1 = (Item)this;
         return var1.equals(Items.WOODEN_SPEAR$v1_21_11)
            || var1.equals(Items.STONE_SPEAR$v1_21_11)
            || var1.equals(Items.COPPER_SPEAR$v1_21_11)
            || var1.equals(Items.IRON_SPEAR$v1_21_11)
            || var1.equals(Items.GOLDEN_SPEAR$v1_21_11)
            || var1.equals(Items.DIAMOND_SPEAR$v1_21_11)
            || var1.equals(Items.NETHERITE_SPEAR$v1_21_11);
      }
   }

   public boolean bridge$isShield() {
      Item var1 = (Item)this;
      return var1.equals(Items.SHIELD);
   }

   public boolean bridge$isWindCharge() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 22) {
         return false;
      } else {
         Item var1 = (Item)this;
         return var1.equals(Items.WIND_CHARGE$v1_20_5);
      }
   }

   public boolean bridge$isEnderPearl() {
      Item var1 = (Item)this;
      return var1.equals(Items.ENDER_PEARL);
   }

   public boolean bridge$isChorusFruit() {
      Item var1 = (Item)this;
      return var1.equals(Items.CHORUS_FRUIT);
   }

   public boolean bridge$isItemDoor() {
      return this instanceof BlockItem var1 ? var1.getBlock() instanceof DoorBlock : false;
   }

   public boolean bridge$isItemTrapdoor() {
      return this instanceof BlockItem var1 ? var1.getBlock() instanceof TrapDoorBlock : false;
   }

   public boolean bridge$isItemAnvil() {
      Item var1 = (Item)this;
      return var1.equals(Items.ANVIL) || var1.equals(Items.CHIPPED_ANVIL) || var1.equals(Items.DAMAGED_ANVIL);
   }

   public boolean bridge$isItemFence() {
      return this instanceof BlockItem var1 ? var1.getBlock() instanceof FenceBlock : false;
   }

   public boolean bridge$isItemBed() {
      return this instanceof BlockItem var1 ? var1.getBlock() instanceof BedBlock : false;
   }

   public boolean bridge$isItemBlazeRod() {
      Item var1 = (Item)this;
      return var1.equals(Items.BLAZE_ROD);
   }

   public boolean bridge$isItemStick() {
      Item var1 = (Item)this;
      return var1.equals(Items.STICK);
   }

   public boolean bridge$isItemBone() {
      Item var1 = (Item)this;
      return var1.equals(Items.BONE);
   }

   public boolean bridge$isItemEnchantedBook() {
      Item var1 = (Item)this;
      return var1.equals(Items.ENCHANTED_BOOK);
   }

   @Unique
   private boolean lunar$isGenericType(String var1) {
      if (this.lunar$genericType != null) {
         return var1.equals(this.lunar$genericType);
      } else {
         String var2 = this.bridge$getRegistryName();
         if (var2.length() <= "minecraft:".length()) {
            return false;
         } else {
            var2 = var2.substring("minecraft:".length());
            int var3 = var2.length() - var1.length();
            if (var3 < 0) {
               return false;
            } else {
               var2 = var2.substring(var2.length() - var1.length());
               boolean var4 = var1.equals(var2);
               if (var4) {
                  this.lunar$genericType = var2;
               }

               return var4;
            }
         }
      }
   }

   public boolean bridge$isItemElytra() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         Item var1 = (Item)this;
         return var1.equals(Items.ELYTRA);
      } else {
         return this instanceof ElytraItem;
      }
   }
}
