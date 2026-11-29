package com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.Generated;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.model.ClassMapping;
import org.cadixdev.lorenz.model.FieldMapping;
import org.cadixdev.lorenz.model.InnerClassMapping;
import org.cadixdev.lorenz.model.MethodMapping;
import org.cadixdev.lorenz.model.TopLevelClassMapping;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private final List<RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI> CHIHRIHIROIORCCIHRCHORHIIICIHI;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      ArrayList var2 = new ArrayList(this.CHIHRIHIROIORCCIHRCHORHIIICIHI.size());

      record RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         private final String OCRCICIRHOOHHHHCCRCIHIIIHRIRCC;
         private final String HORCIROCIHRCIICICHRCIHHRCOHOOR;

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, String var2) {
            this.OCRCICIRHOOHHHHCCRCIHIIIHRIRCC = var1;
            this.HORCIROCIHRCIICICHRCIHHRCOHOOR = var2;
         }

         public String name() {
            return this.OCRCICIRHOOHHHHCCRCIHIIIHRIRCC;
         }

         public String HHRHIIORCOCCCIOCCCOCCIRIROHOHO() {
            return this.HORCIROCIHRCIICICHRCIHHRCOHOOR;
         }
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.CHIHRIHIROIORCCIHRCHORHIIICIHI,
         var1.CHIHRIHIROIORCCIHRCHORHIIICIHI,
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI::getNewName,
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI::OCROHCHCRHOOICHCROHHHORORCCRIO,
         (var1x, var2x) -> {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = new RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               var1x.RIOCHRHRHHOOOIOICRCRHCIIIRIHIR, var2x.IRROOIORRCHRHCHOIRIHIRORRCRRCR
            );
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1x.ROOORHOROHCOIOIIRIICCRRCHHIHCO,
               var2x.ROOORHOROHCOIOIIRIICCRRCHHIHCO,
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI::getNewName,
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI::OCROHCHCRHOOICHCROHHHORORCCRIO,
               (var1xx, var2xx) -> var3.ROOORHOROHCOIOIIRIICCRRCHHIHCO
                     .add(
                        new RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                           var1xx.RICIOOCHORICCICIHHHIOHCOIOHOCC,
                           var1xx.HRCRRRHOROIHOROHORRHHCRORHOIHR,
                           var2xx.CCIRHRRCOHOIRRHCOICRHHIRROHRRH,
                           var2xx.IRRRCHOROCOCROHHRCHROIORORORRI
                        )
                     )
            );
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1x.ICIIOOHIRIORCHCRIOHOROOIRRIRCC,
               var2x.ICIIOOHIRIORCHCRIOHOROOIRRIRCC,
               var0x -> new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0x.OICROHHHCCIOROHRIORHIHHHCOCHII, var0x.HORHIIHOICHROHIOHCRIIRCHIOROCI),
               var0x -> new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0x.HRORRIRIRIRHCICCIOHIIIRHRICRII, var0x.HCRORIHIRHIOICOIHORHHHHHOOICOR),
               (var1xx, var2xx) -> var3.ICIIOOHIRIORCHCRIOHOROOIRRIRCC
                     .add(
                        new RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                           var1xx.HRORRIRIRIRHCICCIOHIIIRHRICRII,
                           var1xx.HCRORIHIRHIOICOIHORHHHHHOOICOR,
                           var2xx.OICROHHHCCIOROHRIORHIHHHCOCHII,
                           var2xx.HORHIIHOICHROHIOHCRIIRCHIOROCI
                        )
                     )
            );
            var2.add(var3);
         }
      );
      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
   }

   private static <T, K> void RHCIRCIHHHIORORHORCHCOIHCRHRHR(List<T> var0, List<T> var1, Function<T, K> var2, Function<T, K> var3, BiConsumer<T, T> var4) {
      Map var5 = var1.stream().collect(Collectors.toMap(var3, Function.identity()));

      for (Object var7 : var0) {
         Object var8 = var5.get(var2.apply(var7));
         if (var8 != null) {
            var4.accept(var7, var8);
         }
      }
   }

   public MappingSet OROIHROHIRIOOOCCICOOOICHRCOCHI(MappingSet var1, MappingSet var2) {
      MappingSet var3 = MappingSet.create();

      for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 : this.CHIHRIHIROIORCCIHRCHORHIIICIHI) {
         ClassMapping var6 = var1.getOrCreateClassMapping(var5.RIOCHRHRHHOOOIOICRCRHCIIIRIHIR);
         ClassMapping var7 = var2.getOrCreateClassMapping(var5.IRROOIORRCHRHCHOIRIHIRORRCRRCR);
         ClassMapping var8 = var3.getOrCreateClassMapping(var6.getFullDeobfuscatedName());
         var8.setDeobfuscatedName(var7.getFullDeobfuscatedName());

         for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var10 : var5.ROOORHOROHCOIOIIRIICCRRCHHIHCO) {
            var6.getFieldMapping(var10.RICIOOCHORICCICIHHHIOHCOIOHOCC)
               .ifPresent(
                  var3x -> var7.getFieldMapping(var10.CCIRHRRCOHOIRRHCOICRHHIRROHRRH)
                        .ifPresent(var2xx -> var8.createFieldMapping(var3x.getDeobfuscatedName(), var2xx.getDeobfuscatedName()))
               );
         }

         for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var12 : var5.ICIIOOHIRIORCHCRIOHOROOIRRIRCC) {
            var6.getMethodMapping(var12.HRORRIRIRIRHCICCIOHIIIRHRICRII, var12.HCRORIHIRHIOICOIHORHHHHHOOICOR)
               .ifPresent(
                  var3x -> var7.getMethodMapping(var12.OICROHHHCCIOROHRIORHIHHHCOCHII, var12.HORHIIHOICHROHIOHCRIIRCHIOROCI)
                        .ifPresent(var2xx -> var8.createMethodMapping(var3x.getDeobfuscatedSignature()).setDeobfuscatedName(var2xx.getDeobfuscatedName()))
               );
         }
      }

      return var3;
   }

   public MappingSet RCOORCCHCORROOCRICIICHHOIOROOI(MappingSet var1) {
      MappingSet var2 = MappingSet.create();

      for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 : this.CHIHRIHIROIORCCIHRCHORHIIICIHI) {
         var1.getClassMapping(var4.RIOCHRHRHHOOOIOICRCRHCIIIRIHIR)
            .ifPresent(
               var2x -> {
                  ClassMapping var3 = var2.getOrCreateClassMapping(var4.IRROOIORRCHRHCHOIRIHIRORRCRRCR);
                  var3.setDeobfuscatedName(var2x.getFullDeobfuscatedName());

                  for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var5 : var4.ROOORHOROHCOIOIIRIICCRRCHHIHCO) {
                     var2x.getFieldMapping(var5.RICIOOCHORICCICIHHHIOHCOIOHOCC)
                        .ifPresent(
                           var2xx -> var3.getOrCreateFieldMapping(var5.CCIRHRRCOHOIRRHCOICRHHIRROHRRH).setDeobfuscatedName(var2xx.getFullObfuscatedName())
                        );
                  }

                  for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var7 : var4.ICIIOOHIRIORCHCRIOHOROOIRRIRCC) {
                     var2x.getMethodMapping(var7.HRORRIRIRIRHCICCIOHIIIRHRICRII, var7.HCRORIHIRHIOICOIHORHHHHHOOICOR)
                        .ifPresent(
                           var2xx -> var3.getOrCreateMethodMapping(var7.OICROHHHCCIOROHRIORHIHHHCOCHII, var7.HORHIIHOICHROHIOHCRIIRCHIOROCI)
                                 .setDeobfuscatedName(var2xx.getDeobfuscatedName())
                        );
                  }
               }
            );
      }

      return var2;
   }

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR ROIRCOHRHICOOOHCRCHCCIHICORICR() {
      ArrayList var1 = new ArrayList();

      for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 : this.CHIHRIHIROIORCCIHRCHORHIIICIHI) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = new RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var3.IRROOIORRCHRHCHOIRIHIRORRCRRCR, var3.RIOCHRHRHHOOOIOICRCRHCIIIRIHIR
         );
         var1.add(var4);

         for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var6 : var3.ROOORHOROHCOIOIIRIICCRRCHHIHCO) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var7 = new RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
               var6.CCIRHRRCOHOIRRHCOICRHHIRROHRRH,
               var6.IRRRCHOROCOCROHHRCHROIORORORRI,
               var6.RICIOOCHORICCICIHHHIOHCOIOHOCC,
               var6.HRCRRRHOROIHOROHORRHHCRORHOIHR
            );
            var4.ROOORHOROHCOIOIIRIICCRRCHHIHCO.add(var7);
         }

         for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var9 : var3.ICIIOOHIRIORCHCRIOHOROOIRRIRCC) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var10 = new RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
               var9.OICROHHHCCIOROHRIORHIHHHCOCHII,
               var9.HORHIIHOICHROHIOHCRIIRCHIOROCI,
               var9.HRORRIRIRIRHCICCIOHIIIRHRICRII,
               var9.HORHIIHOICHROHIOHCRIIRCHIOROCI
            );
            var4.ICIIOOHIRIORCHCRIOHOROOIRRIRCC.add(var10);
         }
      }

      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   public MappingSet HHICIRRCCIIOIOHRCCRORROHIRIOHR() {
      MappingSet var1 = MappingSet.create();

      for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 : this.CHIHRIHIROIORCCIHRCHORHIIICIHI) {
         ClassMapping var4 = var1.getOrCreateClassMapping(var3.RIOCHRHRHHOOOIOICRCRHCIIIRIHIR);
         var4.setDeobfuscatedName(var3.IRROOIORRCHRHCHOIRIHIRORRCRRCR);

         for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var6 : var3.ROOORHOROHCOIOIIRIICCRRCHHIHCO) {
            var4.createFieldMapping(var6.RICIOOCHORICCICIHHHIOHCOIOHOCC).setDeobfuscatedName(var6.CCIRHRRCOHOIRRHCOICRHHIRROHRRH);
         }

         for (RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var8 : var3.ICIIOOHIRIORCHCRIOHOROOIRRIRCC) {
            var4.createMethodMapping(var8.HRORRIRIRIRHCICCIOHIIIRHRICRII, var8.HCRORIHIRHIOICOIHORHHHHHOOICOR)
               .setDeobfuscatedName(var8.OICROHHHCCIOROHRIORHIHHHCOCHII);
         }
      }

      return var1;
   }

   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR CROROCOICOOORCOOCROCCIOHICORHC(List<String> var0) {
      try {
         ArrayList var1 = new ArrayList();
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = null;

         for (String var4 : var0) {
            if (var4.contains("\t")) {
               String[] var5 = var4.split("\t");
               if (var4.startsWith("c\t")) {
                  String var6 = var5[1].substring(1, var5[1].length() - 1);
                  String var7 = var5[2].substring(1, var5[2].length() - 1);
                  var2 = new RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6, var7);
                  var1.add(var2);
               } else if (var4.startsWith("\tm\t")) {
                  if (var2 != null) {
                     String var15 = var5[2];
                     int var17 = var15.indexOf(40);
                     String var8 = var15.substring(0, var17);
                     String var9 = var15.substring(var17);
                     String var10 = var5[3];
                     var17 = var10.indexOf(40);
                     String var11 = var10.substring(0, var17);
                     String var12 = var10.substring(var17);
                     var2.ICIIOOHIRIORCHCRIOHOROOIRRIRCC.add(new RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(var8, var9, var11, var12));
                  }
               } else if (var4.startsWith("\tf\t") && var2 != null) {
                  String var16 = var5[2];
                  String[] var19 = var16.split(";;");
                  String var20 = var19[0];
                  String var21 = var19[1];
                  String var22 = var5[3];
                  String[] var23 = var22.split(";;");
                  String var24 = var23[0];
                  String var13 = var23[1];
                  var2.ROOORHOROHCOIOIIRIICCRRCHHIHCO.add(new RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(var20, var21, var24, var13));
               }
            }
         }

         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      } catch (Throwable var14) {
         throw var14;
      }
   }

   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(MappingSet var0) {
      ArrayList var1 = new ArrayList();

      for (TopLevelClassMapping var3 : var0.getTopLevelClassMappings()) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3);
      }

      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(List<RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI> var0, ClassMapping<?, ?> var1) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = new RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         var1.getFullObfuscatedName(), var1.getFullDeobfuscatedName()
      );
      var0.add(var2);

      for (FieldMapping var4 : var1.getFieldMappings()) {
         var2.ROOORHOROHCOIOIIRIICCRRCHHIHCO
            .add(
               new RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var4.getObfuscatedName(), var4.getSignature().toString(), var4.getDeobfuscatedName(), var4.getDeobfuscatedSignature().toString()
               )
            );
      }

      for (MethodMapping var7 : var1.getMethodMappings()) {
         var2.ICIIOOHIRIORCHCRIOHOROOIRRIRCC
            .add(
               new RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  var7.getObfuscatedName(), var7.getSignature().toString(), var7.getDeobfuscatedName(), var7.getDeobfuscatedSignature().toString()
               )
            );
      }

      for (InnerClassMapping var8 : var1.getInnerClassMappings()) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var8);
      }
   }

   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR ORHIICHHOORORCHROCCICIIICCRHHI(MappingSet var0, MappingSet var1) {
      ArrayList var2 = new ArrayList();

      label23:
      for (TopLevelClassMapping var4 : var0.getTopLevelClassMappings()) {
         for (TopLevelClassMapping var6 : var1.getTopLevelClassMappings()) {
            if (var4.getFullDeobfuscatedName().equals(var6.getFullDeobfuscatedName())) {
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var4, var6);
               continue label23;
            }
         }

         System.out.println("Couldn't find match for " + var4.getFullDeobfuscatedName());
      }

      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      List<RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI> var0, ClassMapping<?, ?> var1, ClassMapping<?, ?> var2
   ) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = new RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         var1.getFullObfuscatedName(), var2.getFullObfuscatedName()
      );
      var0.add(var3);

      for (FieldMapping var5 : var1.getFieldMappings()) {
         for (FieldMapping var7 : var2.getFieldMappings()) {
            if (var5.getDeobfuscatedName().equals(var7.getDeobfuscatedName())) {
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var8 = new RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var5.getObfuscatedName(),
                  var5.getSignature().getType().map(Object::toString).orElse(""),
                  var7.getObfuscatedName(),
                  var7.getSignature().getType().map(Object::toString).orElse("")
               );
               var3.ROOORHOROHCOIOIIRIICCRRCHHIHCO.add(var8);
               break;
            }
         }
      }

      for (MethodMapping var11 : var1.getMethodMappings()) {
         for (MethodMapping var15 : var2.getMethodMappings()) {
            if (var11.getDeobfuscatedName().equals(var15.getDeobfuscatedName())
               && var11.getSignature().getDescriptor().toString().equals(var15.getSignature().getDescriptor().toString())) {
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var17 = new RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  var11.getObfuscatedName(),
                  var11.getSignature().getDescriptor().toString(),
                  var15.getObfuscatedName(),
                  var15.getSignature().getDescriptor().toString()
               );
               var3.ICIIOOHIRIORCHCRIOHOROOIRRIRCC.add(var17);
               break;
            }
         }
      }

      for (InnerClassMapping var12 : var1.getInnerClassMappings()) {
         for (InnerClassMapping var16 : var2.getInnerClassMappings()) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var12, var16);
         }
      }
   }

   @Generated
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(List<RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI> var1) {
      this.CHIHRIHIROIORCCIHRCHORHIIICIHI = var1;
   }

   @Generated
   public List<RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI> RCRCOHCIRHHRCRHHIIRCHOHHRROIHC() {
      return this.CHIHRIHIROIORCCIHRCHORHIIICIHI;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR var2)) {
         return false;
      } else if (!var2.canEqual(this)) {
         return false;
      } else {
         List var3 = this.RCRCOHCIRHHRCRHHIIRCHOHHRROIHC();
         List var4 = var2.RCRCOHCIRHHRCRHHIIRCHOHHRROIHC();
         return var3 == null ? var4 == null : var3.equals(var4);
      }
   }

   @Generated
   protected boolean canEqual(Object var1) {
      return var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      byte var2 = 1;
      List var3 = this.RCRCOHCIRHHRCRHHIIRCHOHHRROIHC();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }

   @Generated
   @Override
   public String toString() {
      return "Match(classMatches=" + this.RCRCOHCIRHHRCRHHIIRCHOHHRROIHC() + ")";
   }

   public static class CCCRIROROCORHRRIIOCIOHRCROIOHH implements RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
      private final String HRORRIRIRIRHCICCIOHIIIRHRICRII;
      private final String HCRORIHIRHIOICOIHORHHHHHOOICOR;
      private final String OICROHHHCCIOROHRIORHIHHHCOCHII;
      private final String HORHIIHOICHROHIOHCRIIRCHIOROCI;

      @Override
      public String ICCCOOHIHIRCIIIROIRCOCCOOHCHII() {
         return this.HCRORIHIRHIOICOIHORHHHHHOOICOR;
      }

      @Override
      public String ORCCIRROCCIRIOHHHHCOCHROOOCIOI() {
         return this.HORHIIHOICHROHIOHCRIIRCHIOROCI;
      }

      @Generated
      public CCCRIROROCORHRRIIOCIOHRCROIOHH(String var1, String var2, String var3, String var4) {
         this.HRORRIRIRIRHCICCIOHIIIRHRICRII = var1;
         this.HCRORIHIRHIOICOIHORHHHHHOOICOR = var2;
         this.OICROHHHCCIOROHRIORHIHHHCOCHII = var3;
         this.HORHIIHOICHROHIOHCRIIRCHIOROCI = var4;
      }

      @Generated
      @Override
      public String OCROHCHCRHOOICHCROHHHORORCCRIO() {
         return this.HRORRIRIRIRHCICCIOHIIIRHRICRII;
      }

      @Generated
      public String HOORIOOIHOHICOCHHHRHCCHORHOIOC() {
         return this.HCRORIHIRHIOICOIHORHHHHHOOICOR;
      }

      @Generated
      @Override
      public String getNewName() {
         return this.OICROHHHCCIOROHRIORHIHHHCOCHII;
      }

      @Generated
      public String ICCOCHOCCOOICRCRCCRIIIRORCCOHR() {
         return this.HORHIIHOICHROHIOHCRIIRCHIOROCI;
      }

      @Generated
      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var2)) {
            return false;
         } else if (!var2.canEqual(this)) {
            return false;
         } else {
            String var3 = this.OCROHCHCRHOOICHCROHHHORORCCRIO();
            String var4 = var2.OCROHCHCRHOOICHCROHHHORORCCRIO();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               String var5 = this.HOORIOOIHOHICOCHHHRHCCHORHOIOC();
               String var6 = var2.HOORIOOIHOHICOCHHHRHCCHORHOIOC();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  String var7 = this.getNewName();
                  String var8 = var2.getNewName();
                  if (var7 == null ? var8 == null : var7.equals(var8)) {
                     String var9 = this.ICCOCHOCCOOICRCRCCRIIIRORCCOHR();
                     String var10 = var2.ICCOCHOCCOOICRCRCCRIIIRORCCOHR();
                     return var9 == null ? var10 == null : var9.equals(var10);
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object var1) {
         return var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
      }

      @Generated
      @Override
      public int hashCode() {
         byte var1 = 59;
         int var2 = 1;
         String var3 = this.OCROHCHCRHOOICHCROHHHORORCCRIO();
         var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
         String var4 = this.HOORIOOIHOHICOCHHHRHCCHORHOIOC();
         var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
         String var5 = this.getNewName();
         var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
         String var6 = this.ICCOCHOCCOOICRCRCCRIIIRORCCOHR();
         return var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      }

      @Generated
      @Override
      public String toString() {
         return "Match.MethodMatch(oldName="
            + this.OCROHCHCRHOOICHCROHHHORORCCRIO()
            + ", oldSignature="
            + this.HOORIOOIHOHICOCHHHRHCCHORHOIOC()
            + ", newName="
            + this.getNewName()
            + ", newSignature="
            + this.ICCOCHOCCOOICRCRCCRIIIRORCCOHR()
            + ")";
      }
   }

   public interface CIHOHRHCCIIHROIICOIICCHCHRHHOH {
      String OCROHCHCRHOOICHCROHHHORORCCRIO();

      String ICCCOOHIHIRCIIIROIRCOCCOOHCHII();

      String getNewName();

      String ORCCIRROCCIRIOHHHHCOCHROOOCIOI();
   }

   public static class ORHIICHHOORORCHROCCICIIICCRHHI implements RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
      private final String RICIOOCHORICCICIHHHIOHCOIOHOCC;
      private final String HRCRRRHOROIHOROHORRHHCRORHOIHR;
      private final String CCIRHRRCOHOIRRHCOICRHHIRROHRRH;
      private final String IRRRCHOROCOCROHHRCHROIORORORRI;

      @Override
      public String ICCCOOHIHIRCIIIROIRCOCCOOHCHII() {
         return this.HRCRRRHOROIHOROHORRHHCRORHOIHR;
      }

      @Override
      public String ORCCIRROCCIRIOHHHHCOCHROOOCIOI() {
         return this.IRRRCHOROCOCROHHRCHROIORORORRI;
      }

      @Generated
      public ORHIICHHOORORCHROCCICIIICCRHHI(String var1, String var2, String var3, String var4) {
         this.RICIOOCHORICCICIHHHIOHCOIOHOCC = var1;
         this.HRCRRRHOROIHOROHORRHHCRORHOIHR = var2;
         this.CCIRHRRCOHOIRRHCOICRHHIRROHRRH = var3;
         this.IRRRCHOROCOCROHHRCHROIORORORRI = var4;
      }

      @Generated
      @Override
      public String OCROHCHCRHOOICHCROHHHORORCCRIO() {
         return this.RICIOOCHORICCICIHHHIOHCOIOHOCC;
      }

      @Generated
      public String CIHCROCHHICRORRHIRRHRHRRHOHRCI() {
         return this.HRCRRRHOROIHOROHORRHHCRORHOIHR;
      }

      @Generated
      @Override
      public String getNewName() {
         return this.CCIRHRRCOHOIRRHCOICRHHIRROHRRH;
      }

      @Generated
      public String OICOROCOOOIRCRCCCCRHCICHCROOHO() {
         return this.IRRRCHOROCOCROHHRCHROIORORORRI;
      }

      @Generated
      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var2)) {
            return false;
         } else if (!var2.canEqual(this)) {
            return false;
         } else {
            String var3 = this.OCROHCHCRHOOICHCROHHHORORCCRIO();
            String var4 = var2.OCROHCHCRHOOICHCROHHHORORCCRIO();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               String var5 = this.CIHCROCHHICRORRHIRRHRHRRHOHRCI();
               String var6 = var2.CIHCROCHHICRORRHIRRHRHRRHOHRCI();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  String var7 = this.getNewName();
                  String var8 = var2.getNewName();
                  if (var7 == null ? var8 == null : var7.equals(var8)) {
                     String var9 = this.OICOROCOOOIRCRCCCCRHCICHCROOHO();
                     String var10 = var2.OICOROCOOOIRCRCCCCRHCICHCROOHO();
                     return var9 == null ? var10 == null : var9.equals(var10);
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object var1) {
         return var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;
      }

      @Generated
      @Override
      public int hashCode() {
         byte var1 = 59;
         int var2 = 1;
         String var3 = this.OCROHCHCRHOOICHCROHHHORORCCRIO();
         var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
         String var4 = this.CIHCROCHHICRORRHIRRHRHRRHOHRCI();
         var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
         String var5 = this.getNewName();
         var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
         String var6 = this.OICOROCOOOIRCRCCCCRHCICHCROOHO();
         return var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      }

      @Generated
      @Override
      public String toString() {
         return "Match.FieldMatch(oldName="
            + this.OCROHCHCRHOOICHCROHHHORORCCRIO()
            + ", oldFieldType="
            + this.CIHCROCHHICRORRHIRRHRHRRHOHRCI()
            + ", newName="
            + this.getNewName()
            + ", newFieldType="
            + this.OICOROCOOOIRCRCCCCRHCICHCROOHO()
            + ")";
      }
   }

   public static class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      private final String RIOCHRHRHHOOOIOICRCRHCIIIRIHIR;
      private final String IRROOIORRCHRHCHOIRIHIRORRCRRCR;
      private final List<RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI> ROOORHOROHCOIOIIRIICCRRCHHIHCO = new ArrayList<>();
      private final List<RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH> ICIIOOHIRIORCHCRIOHOROOIRRIRCC = new ArrayList<>();

      @Generated
      public String OCROHCHCRHOOICHCROHHHORORCCRIO() {
         return this.RIOCHRHRHHOOOIOICRCRHCIIIRIHIR;
      }

      @Generated
      public String getNewName() {
         return this.IRROOIORRCHRHCHOIRIHIRORRCRRCR;
      }

      @Generated
      public List<RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI> HCOCCOOHROOHORHROCORRHCHHRHIHR() {
         return this.ROOORHOROHCOIOIIRIICCRRCHHIHCO;
      }

      @Generated
      public List<RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH> IRHCCOHORCIRRCIRHCRCRIOIRROROH() {
         return this.ICIIOOHIRIORCHCRIOHOROOIRRIRCC;
      }

      @Generated
      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2)) {
            return false;
         } else if (!var2.canEqual(this)) {
            return false;
         } else {
            String var3 = this.OCROHCHCRHOOICHCROHHHORORCCRIO();
            String var4 = var2.OCROHCHCRHOOICHCROHHHORORCCRIO();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               String var5 = this.getNewName();
               String var6 = var2.getNewName();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  List var7 = this.HCOCCOOHROOHORHROCORRHCHHRHIHR();
                  List var8 = var2.HCOCCOOHROOHORHROCORRHCHHRHIHR();
                  if (var7 == null ? var8 == null : var7.equals(var8)) {
                     List var9 = this.IRHCCOHORCIRRCIRHCRCRIOIRROROH();
                     List var10 = var2.IRHCCOHORCIRRCIRHCRCRIOIRROROH();
                     return var9 == null ? var10 == null : var9.equals(var10);
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object var1) {
         return var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
      }

      @Generated
      @Override
      public int hashCode() {
         byte var1 = 59;
         int var2 = 1;
         String var3 = this.OCROHCHCRHOOICHCROHHHORORCCRIO();
         var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
         String var4 = this.getNewName();
         var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
         List var5 = this.HCOCCOOHROOHORHROCORRHCHHRHIHR();
         var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
         List var6 = this.IRHCCOHORCIRRCIRHCRCRIOIRROROH();
         return var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      }

      @Generated
      @Override
      public String toString() {
         return "Match.ClassMatch(oldName="
            + this.OCROHCHCRHOOICHCROHHHORORCCRIO()
            + ", newName="
            + this.getNewName()
            + ", fieldMatches="
            + this.HCOCCOOHROOHORHROCORRHCHHRHIHR()
            + ", methodMatches="
            + this.IRHCCOHORCIRRCIRHCRCRIOIRROROH()
            + ")";
      }

      @Generated
      public OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, String var2) {
         this.RIOCHRHRHHOOOIOICRCRHCIIIRIHIR = var1;
         this.IRROOIORRCHRHCHOIRIHIRORRCRRCR = var2;
      }
   }
}
