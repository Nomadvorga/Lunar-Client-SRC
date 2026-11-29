package com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.ichor.util.FatalIchorError;
import java.io.FileOutputStream;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import javax.annotation.Nullable;
import org.cadixdev.bombe.analysis.InheritanceProvider;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.io.MappingsWriter;
import org.objectweb.asm.tree.ClassNode;

public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends RCOORCCHCORROOCRICIICHHOIOROOI<RORCHCRHRCIRHCHROIRCOCCICRHOIR> {
   private CRROROCORRCIRRHIIORHICIRIHICIH<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI, com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH> IHHHHOHIHOHIIHHHCOIOHOOCRHORHO;
   private MappingSet RIOIRIHCHROIIIOOROCHIHCCHIHIIC;
   private final AtomicBoolean HIRCRIICHIROCHHRCRCCCOIRHOROCO = new AtomicBoolean(false);
   private final AtomicBoolean RCICIRROICOOOHHOHHHRORCORCICIH = new AtomicBoolean(false);
   private Function<String, Boolean> HHCHICIHIICCHCIOOHORCCIOHOHIRI = null;

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(RORCHCRHRCIRHCHROIRCOCCICRHOIR var1, com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2, Method var3) {
      super(var1, var2, var3);
      if (!var1.CCOIOOIIIIHCHRRIORCOCRIRIIIHHC()) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2.CIICOCHROOOORCCICIOIOHIOCCROHR(), null);
      }
   }

   private synchronized void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI var1, @Nullable com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
   ) {
      try {
         if (!this.HIRCRIICHIROCHHRCRCCCOIRHOROCO.getAcquire() && !this.RCICIRROICOOOHHOHHHRORCORCICIH.getAcquire()) {
            long var3 = System.currentTimeMillis();
            String var5 = this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getDeclaringClass().getName() + "." + this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getName();
            Path var6 = var1.CRHHOHCRRCCHOHHIICORRIHRIIHCHI();
            Object var7 = null;
            final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = null;
            if (!this.HIRCRIICHIROCHHRCRCCCOIRHOROCO.getAcquire()) {
               Object var9 = null;
               if (this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.CCOIOOIIIIHCHRRIORCOCRIRIIIHHC() && this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getParameterTypes().length > 0) {
                  var9 = this.RROHRRCICRHOHIOOOIIOHIORIHROHH.invoke(this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR.OOIHRCCRIIHOOIHCRIHIHCCHRIROOI(), var2);
               } else {
                  var9 = this.RROHRRCICRHOHIOOOIIOHIORIHROHH.invoke(this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR.OOIHRCCRIIHOOIHCRIHIHCCHRIROOI());
               }

               if (var9 == null) {
                  this.RCICIRROICOOOHHOHHHRORCORCICIH.setRelease(true);
                  return;
               }

               long var10 = System.currentTimeMillis() - var3;
               if (var10 > 200L) {
                  com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH
                     .info("Built mapping set for " + var5 + " " + var10 + "ms on thread " + Thread.currentThread().getName());
               }

               if (var9 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var13) {
                  this.HHCHICIHIICCHCIOOHORCCIOHOHIRI = var13.OHIRHORHRHORHIORCOHCOIRHHICRHO;
                  this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var13.HCRRHOCIIORCRCOIIIOHCICOOIRROC);
                  if (var7 != null) {
                     try (MappingsWriter var15 = com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIIRORIHROCIOCOICHOHCCIRRRICC
                           .createWriter(new FileOutputStream(var7.toFile()))) {
                        var15.write(var13.HCRRHOCIIORCRCOIIIOHCICOOIRROC);
                     }
                  }

                  var8 = var13.CIRHRHOORCHHCRHRHHHHOCRCRHHIOH;
               } else if (var9 instanceof MappingSet var14) {
                  this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var14);
                  if (var7 != null) {
                     try (MappingsWriter var25 = com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIIRORIHROCIOCOICHOHCCIRRRICC
                           .createWriter(new FileOutputStream(var7.toFile()))) {
                        var25.write(var14);
                     }
                  }
               } else {
                  if (!(var9 instanceof com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var12)) {
                     throw new IllegalStateException("RemapNectarHandler(" + this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getName() + ") didn't return a MappingSet!");
                  }

                  this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR.IOCCIORHIHICRORCOHHHRCHIOROCCR().add(var12);
               }
            }

            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var24 = new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI, com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH>(
               
            ) {
               public com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var1
               ) {
                  Object var2;
                  if (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.COHRICHOCHROIRCORCHOORIHRIIORC()) {
                     var2 = new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                        var1.OCOROCHHRRIOICHIICOICHHCOIRICR, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.RIOIRIHCHROIIIOOROCHIHCCHIHIIC, var8
                     );
                  } else {
                     var2 = var1.OCOROCHHRRIOICHIICOICHHCOIRICR;
                  }

                  return new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR,
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.RIOIRIHCHROIIIOOROCHIHCCHIHIIC,
                     (InheritanceProvider)var2,
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.OCCHORIHRRHIIHRCIIICCCIHRRCHIR(),
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.ROOHICRRHHCOCHICIHROHROHCHHOII()
                  );
               }
            };
            this.IHHHHOHIHOHIIHHHCOIOHOOCRHORHO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIOOIRIHHRICCCIOCCORIHCOIHIRIC()
               .ROIOIHCIRICCCROIORHRCHCROHCIHR(20L)
               .IHRRRCIIHIORCICHCOCCCRRORHRCIC()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(10L, TimeUnit.SECONDS)
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var24);
            this.HIRCRIICHIROCHHRCRCCCOIRHOROCO.setRelease(true);
         }
      } catch (Throwable var22) {
         throw var22;
      }
   }

   private synchronized void RHCIRCIHHHIORORHORCHCOIHCRHRHR(MappingSet var1) {
      String var2 = this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getDeclaringClass().getName() + "." + this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getName();
      if (var1.getTopLevelClassMappings().isEmpty()) {
         String var3 = "MappingSet for " + var2 + " has 0 top level class mappings.";
         if (!this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.optional()) {
            throw new FatalIchorError(var3);
         }

         com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.warn(var3);
      }

      if (var1.getTopLevelClassMappings().stream().flatMap(var0 -> var0.getFieldMappings().stream()).findFirst().isEmpty()) {
         com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.warn("MappingSet for " + var2 + " has 0 field mappings.");
      }

      if (var1.getTopLevelClassMappings().stream().flatMap(var0 -> var0.getMethodMappings().stream()).findFirst().isEmpty()) {
         com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.warn("MappingSet for " + var2 + " has 0 method mappings.");
      }

      this.RIOIRIHCHROIIIOOROCHIHCCHIHIIC = var1;
      if (this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.HCCICHHROICCIHRRIHICCHORRCHIII()) {
         this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR.CROOHCCRIHOHORIOHCHIORHCOIIHRI().add(this.RIOIRIHCHROIIIOOROCHIHCCHIHIIC);
         this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR
            .IOCCIORHIHICRORCOHHHRCHIOROCCR()
            .add(new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(this.RIOIRIHCHROIIIOOROCHIHCCHIHIIC));
      }
   }

   @Override
   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      if (this.RIOIRIHCHROIIIOOROCHIHCCHIHIIC == null && !this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.CCOIOOIIIIHCHRRIORCOCRIRIIIHHC()) {
         return false;
      } else {
         com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI var2 = var1.IOIICHOHORHOHCOROOCHCHORHIRIRI().CIICOCHROOOORCCICIOIOHIOCCROHR();
         if (!this.HIRCRIICHIROCHHRCRCCCOIRHOROCO.getAcquire()) {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1.IOIICHOHORHOHCOROOCHCHORHIRIRI());
         }

         if (this.RCICIRROICOOOHHOHHHRORCORCICIH.getAcquire()) {
            return false;
         } else if (this.HHCHICIHIICCHCIOOHORCCIOHOHIRI != null && !this.HHCHICIHIICCHCIOOHORCCIOHOHIRI.apply(var1.className())) {
            return false;
         } else {
            com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var1.IOIICHOHORHOHCOROOCHCHORHIRIRI();

            try {
               com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = this.IHHHHOHIHOHIIHHHCOIOHOOCRHORHO
                  .get(new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(Thread.currentThread(), var3));
               ClassNode var5 = var1.ICRHIHOHHOHHCOCHOICIOCCRIICIOO(this.RROHRRCICRHOHIOOOIIOHIORIHROHH.getDeclaringClass());
               com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var5, var4);
               if (this.CICORCRIHHIOCHROOIHCCHCHCCHHOH.ROCRCIIHIHROORORRICROOHRCCCOHR()) {
                  com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this.OOOCOIHIORHCRCHCCIOOCIIRHCHIOR, var3, var5, this.RIOIRIHCHROIIIOOROCHIHCCHIHIIC, var4
                  );
               }

               return true;
            } catch (Throwable var6) {
               throw new FatalIchorError("Failed to remap " + var1.className(), var6);
            }
         }
      }
   }

   public static record ORHIICHHOORORCHROCCICIIICCRHHI() {
      private final Thread IRIRHCICRROCIHIHRCRRORICHOOOII;
      private final com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI OCOROCHHRRIOICHIICOICHHCOIRICR;

      public ORHIICHHOORORCHROCCICIIICCRHHI(Thread var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         this.IRIRHCICRROCIHIHRCRRORICHOOOII = var1;
         this.OCOROCHHRRIOICHIICOICHHCOIRICR = var2;
      }

      public Thread HRHRRORCHRIHCCIOHHHHOIOIIHIORO() {
         return this.IRIRHCICRROCIHIHRCRRORICHOOOII;
      }

      public com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI IRHIIIHIIRRICRRCCHHIIRIHHHCCHI() {
         return this.OCOROCHHRRIOICHIICOICHHCOIRICR;
      }
   }

   public static record OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      private final MappingSet HCRRHOCIIORCRCOIIIOHCICOOIRROC;
      private final Function<String, Boolean> OHIRHORHRHORHIORCOHCOIRHHICRHO;
      private final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CIRHRHOORCHHCRHRHHHHOCRCRHHIOH;

      public OROIHROHIRIOOOCCICOOOICHRCOCHI(MappingSet var1, Function<String, Boolean> var2) {
         this(var1, var2, null);
      }

      public OROIHROHIRIOOOCCICOOOICHRCOCHI(MappingSet var1, Function<String, Boolean> var2, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3) {
         this.HCRRHOCIIORCRCOIIIOHCICOOIRROC = var1;
         this.OHIRHORHRHORHIORCOHCOIRHHICRHO = var2;
         this.CIRHRHOORCHHCRHRHHHHOCRCRHHIOH = var3;
      }

      public MappingSet OOCOCHORHCRCROHCICCHIIRCHCOIIR() {
         return this.HCRRHOCIIORCRCOIIIOHCICOOIRROC;
      }

      public Function<String, Boolean> HOOCRICCORHIOCRCROOCIRCRCHOCIH() {
         return this.OHIRHORHRHORHIORCOHCOIRHHICRHO;
      }

      public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CHIHHOOCIHOOROIIOHCOCOCOICCORO() {
         return this.CIRHRHOORCHHCRHRHHHHOCRCRHHIOH;
      }
   }

   @FunctionalInterface
   public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      @Nullable
      InheritanceProvider.ClassInfo fix(InheritanceProvider var1, String var2, @Nullable InheritanceProvider.ClassInfo var3);
   }
}
