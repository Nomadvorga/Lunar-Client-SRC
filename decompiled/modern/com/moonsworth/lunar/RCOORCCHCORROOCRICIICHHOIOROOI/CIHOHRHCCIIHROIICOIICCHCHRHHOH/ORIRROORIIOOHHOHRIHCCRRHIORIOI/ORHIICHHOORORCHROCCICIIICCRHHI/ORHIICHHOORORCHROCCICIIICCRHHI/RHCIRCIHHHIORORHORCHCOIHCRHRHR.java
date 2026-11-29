package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.OptionalInt;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ItemFrame.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends HangingEntity implements CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   public abstract ItemStack getItem();

   @Shadow
   public abstract int getRotation();

   @Shadow
   public abstract OptionalInt getFramedMapId$v1_19_pre();

   @Shadow
   public abstract MapId getFramedMapId$v1_20_5();

   @Shadow
   public abstract MapId getFramedMapId$v1_21_0(ItemStack var1);

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getItemStack() {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)this.getItem();
   }

   public int bridge$getRotation() {
      return this.getRotation();
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getMapPacket(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      ORHIICHHOORORCHROCCICIIICCRHHI var2
   ) {
      ItemStack var3 = this.getItem();
      if (var3 != null && var3.getItem() instanceof MapItem) {
         MapItemSavedData var4 = MapItem.getSavedData(var3, (Level)var1);
         if (var4 == null) {
            return null;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4)
               .bridge$getMapPacket(MapItem.getMapId$v1_16_1(var3));
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
            Integer var6 = MapItem.getMapId$v1_17_0(var3);
            return var6 == null
               ? null
               : ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4)
                  .bridge$getMapPacket(var6);
         } else {
            MapId var5 = (MapId)((DataComponentHolder)var3).get(DataComponents.MAP_ID);
            return var5 == null
               ? null
               : ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4)
                  .bridge$getMapPacket(var5);
         }
      } else {
         return null;
      }
   }

   public OOCOCHORHCRCROHCICCHIIRCHCOIIR bridge$getHangingPosition() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23
         ? (OOCOCHORHCRCROHCICCHIIRCHCOIIR)this.getPos$v1_16_1()
         : (OOCOCHORHCRCROHCICCHIIRCHCOIIR)this.getPos();
   }

   public OptionalInt bridge$getFramedMapId() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         MapId var4 = this.getFramedMapId$v1_21_0(this.getItem());
         return var4 == null ? OptionalInt.empty() : OptionalInt.of(var4.id());
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         MapId var3 = this.getFramedMapId$v1_20_5();
         return var3 == null ? OptionalInt.empty() : OptionalInt.of(var3.id());
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         return this.getFramedMapId$v1_19_pre();
      } else {
         ItemStack var1 = this.getItem();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            if (var1.is$v1_17_0(Items.FILLED_MAP)) {
               Integer var2 = MapItem.getMapId$v1_17_0(var1);
               if (var2 != null) {
                  return OptionalInt.of(var2);
               }
            }
         } else if (var1.getItem() == Items.FILLED_MAP) {
            Integer var5 = MapItem.getMapId$v1_16_1(var1);
            if (var5 != null) {
               return OptionalInt.of(var5);
            }
         }

         return OptionalInt.empty();
      }
   }
}
