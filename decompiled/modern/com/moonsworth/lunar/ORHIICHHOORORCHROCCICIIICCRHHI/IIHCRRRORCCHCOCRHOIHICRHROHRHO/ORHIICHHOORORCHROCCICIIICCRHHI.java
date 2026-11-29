package com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IIHCRRRORCCHCOCRHOIHICRHROHRHO;

import com.mojang.serialization.Lifecycle;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.HolderSet.Named;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class ORHIICHHOORORCHROCCICIIICCRHHI implements Provider {
   @NonNull
   public Stream<ResourceKey<? extends Registry<?>>> listRegistryKeys() {
      return Stream.empty();
   }

   @NonNull
   public <T> Optional<? extends RegistryLookup<T>> lookup(@NonNull ResourceKey<? extends Registry<? extends T>> var1) {
      return var1 != Registries.ENTITY_TYPE && var1 != Registries.ITEM ? Optional.empty() : Optional.of(new MappedRegistry<T>(var1, Lifecycle.stable()) {
         @NonNull
         public Optional<Reference<T>> get(@NonNull ResourceKey<T> var1) {
            return Optional.of(Reference.createStandAlone(this, var1));
         }
      });
   }

   @NonNull
   public <T> Reference<T> getOrThrow(@NonNull ResourceKey<T> var1) {
      return null;
   }

   @NonNull
   public <T> Named<T> getOrThrow(@NonNull TagKey<T> var1) {
      return var1 == DamageTypeTags.BYPASSES_SHIELD ? new Named<T>(null, var1) {
         @NotNull
         public List<Holder<T>> contents() {
            return List.of();
         }
      } : null;
   }
}
