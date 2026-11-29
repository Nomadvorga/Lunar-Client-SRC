package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.nbt.api.BinaryTagHolder;
import com.moonsworth.lunar.lib.adventure.text.event.DataComponentValue;
import com.moonsworth.lunar.lib.adventure.text.event.DataComponentValue.Removed;
import com.moonsworth.lunar.lib.adventure.text.event.DataComponentValue.TagSerializable;
import com.moonsworth.lunar.lib.adventure.util.Codec;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser_v1_16_1;
import net.minecraft.nbt.TagParser_v1_21_5;
import org.jetbrains.annotations.NotNull;

public sealed interface ORHIICHHOORORCHROCCICIIICCRHHI
   extends DataComponentValue
   permits ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR,
   ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   Codec<Tag, String, CommandSyntaxException, RuntimeException> CCIRRRRCRIOHOHIOOIRRCIIIOIHIIH = Codec.codec(
      var0 -> (Tag)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? TagParser_v1_21_5.parseCompoundFully(var0)
            : TagParser_v1_16_1.newInstance(new StringReader(var0)).readValue()),
      Tag::toString
   );

   public static enum OROIHROHIRIOOOCCICOOOICHRCOCHI implements ORHIICHHOORORCHROCCICIIICCRHHI, Removed {
      INSTANCE;
   }

   public static record RHCIRCIHHHIORORHORCHCOIHCRHRHR<T>() implements ORHIICHHOORORCHROCCICIIICCRHHI, TagSerializable {
      @NotNull
      private final T ORRRHHRHHCOHRRRIIRHRHIOOHOHIRR;
      @NotNull
      private final com.mojang.serialization.Codec<T> HRCRICIRHCIRRIORORORCIIRIHORRI;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(@NotNull T var1, @NotNull com.mojang.serialization.Codec<T> var2) {
         this.ORRRHHRHHCOHRRRIIRHRHIOOHOHIRR = (T)var1;
         this.HRCRICIRHCIRRIORORORCIIRIHORRI = var2;
      }

      @NotNull
      public BinaryTagHolder asBinaryTag() {
         return BinaryTagHolder.encode(
            (Tag)this.HRCRICIRHCIRRIORORORCIIRIHORRI
               .encodeStart(NbtOps.INSTANCE, this.ORRRHHRHHCOHRRRIIRHRHIOOHOHIRR)
               .getOrThrow(true, IllegalArgumentException::new),
            CCIRRRRCRIOHOHIOOIRRCIIIOIHIIH
         );
      }

      @NotNull
      public T value() {
         return this.ORRRHHRHHCOHRRRIIRHRHIOOHOHIRR;
      }

      @NotNull
      public com.mojang.serialization.Codec<T> OCHOCHHOCHOORIIRCOHCHHORRHCOHO() {
         return this.HRCRICIRHCIRRIORORORCIIRIHORRI;
      }
   }
}
