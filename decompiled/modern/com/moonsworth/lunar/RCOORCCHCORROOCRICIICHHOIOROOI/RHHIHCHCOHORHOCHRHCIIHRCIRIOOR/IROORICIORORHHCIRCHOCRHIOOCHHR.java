package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.internal.Primitives;
import com.mojang.serialization.JsonOps;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.ToIntFunction;
import lombok.Generated;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options.FieldAccess;
import net.minecraft.client.Options.OptionAccess;
import org.jetbrains.annotations.NotNull;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8
)
public class IROORICIORORHHCIRCHOCRHIOOCHHR implements FieldAccess, OptionAccess {
   private final FieldAccess RRRCOOCHRHIHCHCRCCCHHICRIIICOC;
   private final com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR IRHHOCOROICOCIRRIHRIRRRRCORHCH;
   private final boolean RRCIIICRCIOHRHCOIORCHOHCHCHRHH;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   public <T> void process$v1_19_pre(String var1, OptionInstance<T> var2) {
      Object var3 = var2.get();
      if (!this.RRCIIICRCIOHRHCOIORCHOHCHCHRHH) {
         if (Primitives.isWrapperType(var3.getClass())) {
            com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCIOIIHHICIIRCIOICOHRCCHIIHRO(
               var1 + ":" + var3
            );
         }

         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      } else {
         if (var3 instanceof Integer var4) {
            var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var4));
         } else if (var3 instanceof Boolean var5) {
            var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var5));
         } else if (var3 instanceof String var6) {
            var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var6));
         } else if (var3 instanceof Double var7) {
            var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1, var7));
         } else if (var3 instanceof Float var8) {
            var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var8));
         } else {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   private <T> void RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, OptionInstance<T> var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         OptionAccess var3 = (OptionAccess)this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC;
         var3.process(var1, var2);
      } else {
         this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC.process$v1_19_pre(var1, var2);
      }
   }

   public int process(String var1, int var2) {
      if (!this.RRCIIICRCIOHRHCOIORCHOHCHCHRHH) {
         com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCIOIIHHICIIRCIOICOHRCCHIIHRO(
            var1 + ":" + var2
         );
         return this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC.process(var1, var2);
      } else {
         return this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var2);
      }
   }

   public boolean process(String var1, boolean var2) {
      if (!this.RRCIIICRCIOHRHCOIORCHOHCHCHRHH) {
         com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCIOIIHHICIIRCIOICOHRCCHIIHRO(
            var1 + ":" + var2
         );
         return this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC.process(var1, var2);
      } else {
         return this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var2);
      }
   }

   public String process(String var1, String var2) {
      if (!this.RRCIIICRCIOHRHCOIORCHOHCHCHRHH) {
         com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCIOIIHHICIIRCIOICOHRCCHIIHRO(
            var1 + ":" + var2
         );
         return this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC.process(var1, var2);
      } else {
         return this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 11
   )
   public double process$v1_17_0(@NotNull String var1, double var2) {
      if (!this.RRCIIICRCIOHRHCOIORCHOHCHCHRHH) {
         com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCIOIIHHICIIRCIOICOHRCCHIIHRO(
            var1 + ":" + var2
         );
         return this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC.process$v1_17_0(var1, var2);
      } else {
         return this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1, var2);
      }
   }

   public float process(String var1, float var2) {
      if (!this.RRCIIICRCIOHRHCOIORCHOHCHCHRHH) {
         com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCIOIIHHICIIRCIOICOHRCCHIIHRO(
            var1 + ":" + var2
         );
         return this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC.process(var1, var2);
      } else {
         return this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var2);
      }
   }

   @NotNull
   public <T> T process(String var1, T var2, Function<String, T> var3, Function<T, String> var4) {
      return (T)this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC.process(var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 11
   )
   @NotNull
   public <T> T process$v1_17_0(String var1, T var2, IntFunction<T> var3, ToIntFunction<T> var4) {
      return (T)this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC.process$v1_17_0(var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   public <T> void process(@NotNull String var1, @NotNull OptionInstance<T> var2) {
      OptionAccess var3 = (OptionAccess)this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC;
      Object var4 = var2.get();
      if (!this.RRCIIICRCIOHRHCOIORCHOHCHCHRHH) {
         if (Primitives.isWrapperType(var4.getClass())) {
            com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCIOIIHHICIIRCIOICOHRCCHIIHRO(
               var1 + ":" + var4
            );
         } else {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2)
               .ifPresent(
                  var1x -> com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCIOIIHHICIIRCIOICOHRCCHIIHRO(
                        var1 + ":" + var1x
                     )
               );
         }

         var3.process(var1, var2);
      } else if ("preferredGraphicsBackend".equals(var1)) {
         var3.process(var1, var2);
      } else {
         JsonElement var5 = com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ICIHOCOCRIOIORRHIOCHRORCHOORII()
            .get(var1);
         if (var5 != null && !var5.isJsonNull()) {
            if (var4 instanceof Integer var6) {
               var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var6));
            } else if (var4 instanceof Boolean var7) {
               var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var7));
            } else if (var4 instanceof String var8) {
               var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var8));
            } else if (var4 instanceof Double var9) {
               var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1, var9));
            } else if (var4 instanceof Float var10) {
               var2.set(this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, var10));
            } else {
               this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2);
            }
         } else {
            var3.process(var1, var2);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   private <T> Optional<String> RHCIRCIHHHIORORHORCHCOIHCRHRHR(OptionInstance<T> var1) {
      return var1.codec
         .encodeStart(JsonOps.INSTANCE, var1.get())
         .result()
         .map(var0 -> var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isString() ? var0.getAsString() : var0.toString());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   private <T> void OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, OptionInstance<T> var2) {
      try {
         String var3 = this.IRHHOCOROICOCIRRIHRIRRRRCORHCH.process(var1, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2).orElse(""));
         if (var3.isEmpty()) {
            return;
         }

         var2.codec.parse(JsonOps.INSTANCE, JsonParser.parseString(var3)).result().ifPresent(var2::set);
      } catch (Exception var4) {
      }
   }

   @Generated
   public IROORICIORORHHCIRCHOCRHIOOCHHR(
      FieldAccess var1,
      com.moonsworth.lunar.client.HIRHRIOROIICIHRHHHOOHOIOICCCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      boolean var3
   ) {
      this.RRRCOOCHRHIHCHCRCCCHHICRIIICOC = var1;
      this.IRHHOCOROICOCIRRIHRIRRRRCORHCH = var2;
      this.RRCIIICRCIOHRHCOIORCHOHCHCHRHH = var3;
   }
}
