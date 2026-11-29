package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.item.ConditionalItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.RangeSelectItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.conditional.Broken;
import net.minecraft.client.renderer.item.properties.conditional.ComponentMatches;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.client.renderer.item.properties.conditional.CustomModelDataProperty;
import net.minecraft.client.renderer.item.properties.conditional.Damaged;
import net.minecraft.client.renderer.item.properties.conditional.HasComponent;
import net.minecraft.client.renderer.item.properties.numeric.BundleFullness;
import net.minecraft.client.renderer.item.properties.numeric.Count;
import net.minecraft.client.renderer.item.properties.numeric.Damage;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.client.renderer.item.properties.select.Charge;
import net.minecraft.client.renderer.item.properties.select.ComponentContents;
import net.minecraft.client.renderer.item.properties.select.ContextDimension;
import net.minecraft.client.renderer.item.properties.select.ContextEntityType;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.renderer.item.properties.select.ItemBlockState;
import net.minecraft.client.renderer.item.properties.select.MainHand;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.client.renderer.item.properties.select.TrimMaterialProperty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   private static Map<?, ?> OROCOHRHCHROIICOIHRIHHHOIIHRHR;
   private static int generation;

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(ItemStack var0, ItemDisplayContext var1, Entity var2) {
      ItemModelResolver var3 = Minecraft.getInstance().itemModelResolver$v1_21_4;
      if (var3 == null) {
         return false;
      } else {
         ItemStackRenderState var4 = new ItemStackRenderState();
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4;
         var5.lunar$trackModelIdentity();
         var3.updateForNonLiving(var4, var0, var1, var2);
         return RRCRRRIIORCCHCOHHCOCCORCCOIIIH(var5.lunar$stopTrackingModelIdentity());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(ItemStack var0, ItemDisplayContext var1, @Nullable Level var2, ItemOwner var3) {
      ItemModelResolver var4 = Minecraft.getInstance().itemModelResolver$v1_21_4;
      if (var4 == null) {
         return false;
      } else {
         ItemStackRenderState var5 = new ItemStackRenderState();
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5;
         var6.lunar$trackModelIdentity();
         var4.updateForTopItem$v1_21_9(var5, var0, var1, var2, var3, 0);
         return RRCRRRIIORCCHCOHHCOCCORCCOIIIH(var6.lunar$stopTrackingModelIdentity());
      }
   }

   private static boolean RRCRRRIIORCCHCOHHCOCCORCCOIIIH(List<Object> var0) {
      for (Object var2 : var0) {
         if (OIOICICCCHHHOOOROHIIOCHOOIOOCO(var2)) {
            return true;
         }
      }

      return false;
   }

   private static int RCIHICOCCHCHORRCOORRIIHRRHRHIO() {
      Map var0 = Minecraft.getInstance().modelManager$v1_19_3.bakedItemStackModels$v1_21_4;
      if (var0 != OROCOHRHCHROIICOIHRIHHHOIIHRHR) {
         OROCOHRHCHROIICOIHRIHHHOIIHRHR = var0;
         generation++;
      }

      return generation;
   }

   private static boolean OIOICICCCHHHOOOROHIIOCHOOIOOCO(Object var0) {
      if (!(var0 instanceof ConditionalItemModel var1)) {
         if (var0 instanceof SelectItemModel var5) {
            return !RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5.property);
         } else {
            return var0 instanceof RangeSelectItemModel var4 ? !RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4.property) : false;
         }
      } else {
         if (var1.property$v1_21_5 instanceof ConditionalItemModelProperty var2 && RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2)) {
            return false;
         }

         return true;
      }
   }

   private static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(ConditionalItemModelProperty var0) {
      return var0 instanceof Broken
         || var0 instanceof Damaged
         || var0 instanceof HasComponent
         || var0 instanceof ComponentMatches
         || var0 instanceof CustomModelDataProperty;
   }

   private static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(SelectItemModelProperty<?> var0) {
      return var0 instanceof Charge
         || var0 instanceof ComponentContents
         || var0 instanceof ContextDimension
         || var0 instanceof ContextEntityType
         || var0 instanceof DisplayContext
         || var0 instanceof ItemBlockState
         || var0 instanceof MainHand
         || var0 instanceof TrimMaterialProperty
         || var0 instanceof net.minecraft.client.renderer.item.properties.select.CustomModelDataProperty;
   }

   private static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(RangeSelectItemModelProperty var0) {
      return var0 instanceof BundleFullness
         || var0 instanceof Count
         || var0 instanceof Damage
         || var0 instanceof net.minecraft.client.renderer.item.properties.numeric.CustomModelDataProperty;
   }

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private Object key;
      private int generation = -1;
      private boolean HIRRHHIIRRIOHIRIOOHCOHORIIORHC;

      public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, ItemStack var2, ItemDisplayContext var3, Entity var4) {
         if (this.OHOORCRRHROICIRORCRIIRCOHRIORH(var1)) {
            return this.HIRRHHIIRRIOHIRIOOHCOHORIIORHC;
         } else {
            this.HIRRHHIIRRIOHIRIOOHCOHORIIORHC = CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3, var4);
            return this.HIRRHHIIRRIOHIRIOOHCOHORIIORHC;
         }
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 33
      )
      public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, ItemStack var2, ItemDisplayContext var3, @Nullable Level var4, ItemOwner var5) {
         if (this.OHOORCRRHROICIRORCRIIRCOHRIORH(var1)) {
            return this.HIRRHHIIRRIOHIRIOOHCOHORIIORHC;
         } else {
            this.HIRRHHIIRRIOHIRIOOHCOHORIIORHC = CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3, var4, var5);
            return this.HIRRHHIIRRIOHIRIOOHCOHORIIORHC;
         }
      }

      private boolean OHOORCRRHROICIRORCRIIRCOHRIORH(Object var1) {
         int var2 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCIHICOCCHCHORRCOORRIIHRRHRHIO();
         if (this.key == var1 && this.generation == var2) {
            return true;
         } else {
            this.key = var1;
            this.generation = var2;
            return false;
         }
      }
   }
}
