package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.google.common.collect.ImmutableMap;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagCollection;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.Property.Value;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({FluidState.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public abstract Fluid getType();

   @Shadow
   public abstract Stream<TagKey<Fluid>> getTags$v1_18_2();

   @Shadow
   public abstract boolean isEmpty();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"is$v1_16_1", "is$v1_18_1", "is$v1_18_2(Lnet/minecraft/tags/TagKey;)Z", "is$v1_18_2(Lnet/minecraft/core/HolderSet;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$is$v1_16_1(CallbackInfoReturnable<Boolean> var1) {
      if (ORHIICHHOORORCHROCCICIIICCRHHI.RICHHCCOIHCROHROICHORIRIIHHCOI) {
         var1.setReturnValue(false);
      }
   }

   public boolean bridge$isEmpty() {
      return this.isEmpty();
   }

   public String bridge$getFluidId() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 14
         ? BuiltInRegistries.FLUID.getKey(this.getType()) + ""
         : Registry_v1_16_1.FLUID.getKey(this.getType()) + "";
   }

   public ImmutableMap<String, Comparable<?>> bridge$getStringProperties() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         FluidState var3 = (FluidState)this;
         return var3.getValues$v26_1().collect(ImmutableMap.toImmutableMap(var0 -> var0.property$v1_18_1().getName(), Value::value));
      } else {
         FluidState var1 = (FluidState)this;
         Object var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? var1.getValues$v1_20_5() : var1.getValues$v1_16_1();
         return var2.entrySet().stream().collect(ImmutableMap.toImmutableMap(var0 -> ((Property)var0.getKey()).getName(), var0 -> (Comparable)var0.getValue()));
      }
   }

   public List<RROHRHCCHOHRRRCIOHHIICIRHRICCC> bridge$getTags() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return this.getType().builtInRegistryHolder$v1_18_2().tags().map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0.location).toList();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
         return this.getTags$v1_18_2().map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0.location).toList();
      } else {
         ClientPacketListener var1 = Minecraft.getInstance().getConnection();
         if (var1 == null) {
            return List.of();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6) {
            return var1.getTags$v1_16_1()
               .getFluids$v1_16_1()
               .getMatchingTags$v1_16_1(this.getType())
               .stream()
               .map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0)
               .toList();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 7) {
            return var1.getTags$v1_16_5().getFluids().getMatchingTags(this.getType()).stream().map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0).toList();
         } else {
            TagCollection var2 = var1.getTags$v1_17_0().getOrEmpty(Registry_v1_16_1.FLUID_REGISTRY);
            return var2.getMatchingTags(this.getType()).stream().map(var0 -> (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0).toList();
         }
      }
   }
}
