package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.core.RegistryAccess_v1_18_2;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.Registry_v1_19_3;
import net.minecraft.core.HolderLookup.RegistryLookup_v1_19_3;
import net.minecraft.core.RegistryAccess_v1_18_2.RegistryEntry;
import net.minecraft.resources.ResourceKey;

public class CCCRIROROCORHRRIIOCIOHRCROIOHH implements RegistryAccess_v1_18_2 {
   public <E> Optional<Registry_v1_16_1<E>> ownedRegistry$v1_18_2(ResourceKey<? extends Registry_v1_16_1<? extends E>> var1) {
      return Optional.empty();
   }

   public Stream<RegistryEntry<?>> ownedRegistries$v1_18_2() {
      return Stream.empty();
   }

   public Stream<RegistryEntry<?>> registries() {
      return Stream.empty();
   }

   public <E> Optional<Registry_v1_19_3<E>> registry$v1_19_3(ResourceKey<? extends Registry_v1_19_3<? extends E>> var1) {
      return Optional.empty();
   }

   public <T> Optional<RegistryLookup_v1_19_3<T>> lookup$v1_19_3(ResourceKey<? extends Registry_v1_19_3<? extends T>> var1) {
      return Optional.empty();
   }

   public <E> Optional<Registry_v1_19_3<E>> lookup$v1_21_2(ResourceKey<? extends Registry_v1_19_3<? extends E>> var1) {
      return Optional.empty();
   }

   public <E> Registry_v1_16_1<E> registryOrThrow$v1_18_2(ResourceKey<? extends Registry_v1_16_1<? extends E>> var1) {
      return null;
   }

   public <E> Registry_v1_19_3<E> registryOrThrow$v1_19_3(ResourceKey<? extends Registry_v1_19_3<? extends E>> var1) {
      return null;
   }

   public <E> Registry_v1_19_3<E> lookupOrThrow$v1_21_2(ResourceKey<? extends Registry_v1_19_3<? extends E>> var1) {
      return null;
   }

   public <E> Registry_v1_16_1<E> ownedRegistryOrThrow$v1_18_2(ResourceKey<? extends Registry_v1_16_1<? extends E>> var1) {
      return null;
   }
}
