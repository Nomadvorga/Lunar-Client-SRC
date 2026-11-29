package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.time.Duration;

public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
   }

   public static <S> void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CommandDispatcher<S> var0, com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = var1.HIOCIRRHOOOOCIRRCRCIHCOICHRCHH();
      LiteralArgumentBuilder var3 = LiteralArgumentBuilder.literal(var2.IRRCOIRHOCICCRCOCORRHIHRCHHOOH());
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var2);
      var0.register(var3);
   }

   private static <S> ArgumentBuilder<S, ?> CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var0
   ) {
      if (var0 instanceof OROIHROHIRIOOOCCICOOOICHRCOCHI var4) {
         LiteralArgumentBuilder var5 = LiteralArgumentBuilder.literal(var4.IRRCOIRHOCICCRCOCORRHIHRCHHOOH());
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var4);
         return var5;
      } else if (var0 instanceof com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
         )
       {
         RequiredArgumentBuilder var2 = RequiredArgumentBuilder.argument(var1.getName(), RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.RCIIOIOOCHROCORHCIIOCHIRRCHOCR()));
         CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = var1.RCICHROCHHOOCOIIRIOCHCHORCOHOH();
         if (var3 != null) {
            var2.suggests((var1x, var2x) -> {
               var3.provide(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x), RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2x));
               return var2x.buildFuture();
            });
         }

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1);
         return var2;
      } else {
         throw new IllegalStateException("Unknown lunar command node type: " + var0.getClass());
      }
   }

   private static <S> void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      ArgumentBuilder<S, ?> var0, com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = var1.RCOHOHRRRHOHIHCICOHIIOIOHOOOOR();
      if (var2 != null) {
         var0.executes(var1x -> {
            var2.execute(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x));
            return 1;
         });
      }

      for (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 : var1.getChildren()) {
         var0.then(CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4));
      }
   }

   private static ArgumentType<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<?> var0
   ) {
      if (var0 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR) {
         return StringArgumentType.word();
      } else if (var0 instanceof ORHIICHHOORORCHROCCICIIICCRHHI) {
         return StringArgumentType.greedyString();
      } else if (var0 instanceof com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
         )
       {
         return IntegerArgumentType.integer();
      } else if (var0 instanceof com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
         )
       {
         return DoubleArgumentType.doubleArg();
      } else if (var0 instanceof CCCRIROROCORHRRIIOCIOHRCROIOHH) {
         return StringArgumentType.word();
      } else {
         throw new IllegalArgumentException("Unsupported lunar argument type: " + var0.getClass());
      }
   }

   private static com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final CommandContext<?> var0
   ) {
      return new com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         
      ) {
         public String getString(String var1) {
            return StringArgumentType.getString(var0, var1);
         }

         public int getInteger(String var1) {
            return IntegerArgumentType.getInteger(var0, var1);
         }

         public double getDouble(String var1) {
            return DoubleArgumentType.getDouble(var0, var1);
         }

         public Duration getDuration(String var1) {
            String var2 = StringArgumentType.getString(var0, var1);
            Duration var3 = CCCRIROROCORHRRIIOCIOHRCROIOHH.HORRHIOCHIROOHCHIHRIRCRIIHOIRH(var2);
            if (var3 == null) {
               throw new IllegalStateException("Could not parse '" + var2 + "' as a duration for arg '" + var1 + "'");
            } else {
               return var3;
            }
         }
      };
   }

   private static com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final SuggestionsBuilder var0
   ) {
      return new com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         
      ) {
         public String ROROICIOHRCOICORIRIRCHHHHIICOR() {
            return var0.getRemaining();
         }

         public int getStart() {
            return var0.getStart();
         }

         public com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH CIOIIHCCOCIOHIRHROHORHOCRHOROO(
            String var1
         ) {
            var0.suggest(var1);
            return this;
         }

         public com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH IHROROCHCCRRHIHCRCROROHHIIHCIO(
            int var1
         ) {
            return RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1);
         }
      };
   }

   private static com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final SuggestionsBuilder var0, final int var1
   ) {
      return new com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         
      ) {
         public String ROROICIOHRCOICORIRIRCHHHHIICOR() {
            return var0.getInput().substring(var1);
         }

         public int getStart() {
            return var1;
         }

         public com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH CIOIIHCCOCIOHIRHROHORHOCRHOROO(
            String var1x
         ) {
            SuggestionsBuilder var2 = var0.createOffset(var1);
            var2.suggest(var1x);
            var0.add(var2);
            return this;
         }

         public com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH IHROROCHCCRRHIHCRCROROHHIIHCIO(
            int var1x
         ) {
            return RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1x);
         }
      };
   }
}
