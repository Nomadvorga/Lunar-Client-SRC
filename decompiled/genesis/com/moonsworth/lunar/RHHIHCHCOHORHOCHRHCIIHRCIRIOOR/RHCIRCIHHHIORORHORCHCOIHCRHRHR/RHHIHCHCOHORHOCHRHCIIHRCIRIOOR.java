package com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.lang.ref.SoftReference;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import lombok.Generated;

public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR, Consumer<RCOORCCHCORROOCRICIICHHOIOROOI> {
   private static final boolean CICOCIHOOHRIOOHHCIRRIHIRCRHOHO = System.getProperty("ichor.mx.debug", "true").equals("true");
   public static final com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH CIIOROOHCOORHROIHRHORCHIRICCIO = com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIICICIIOHROIIOHROIHHHIORHICOI(
      "MRegistry"
   );
   private final com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH RICORCOOOHOHHRCCHIHIIRHOCORCOI;
   private final Set<OROIHROHIRIOOOCCICOOOICHRCOCHI> CIHIORIROOIHIIRHCHHIIHICOIOIHO;
   private final List<SoftReference<RHCIRCIHHHIORORHORCHCOIHCRHRHR>> HRORICHIRIRICIHHCRIOHOCCOOCHRO;
   private final List<CCCRIROROCORHRRIIOCIOHRCROIOHH> OROOCIRCHHRRHOHIOHHIIIHHROOHOR;
   private final Map<CIHOHRHCCIIHROIICOIICCHCHRHHOH, Set<CIHOHRHCCIIHROIICOIICCHCHRHHOH>> OHHHCHHOHOHRHOCRORCIICORIOOIHR;
   private final Map<CIHOHRHCCIIHROIICOIICCHCHRHHOH, OROIHROHIRIOOOCCICOOOICHRCOCHI> RICROHRCRHOHIRRRHHOOHRCRIHIOOI;

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      this.RICORCOOOHOHHRCCHIHIIRHOCORCOI = new com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         var1, this
      );
      this.CIHIORIROOIHIIRHCHHIIHICOIOIHO = Collections.synchronizedSet(new LinkedHashSet<>());
      this.HRORICHIRIRICIHHCRIOHOCCOOCHRO = Collections.synchronizedList(new ArrayList<>());
      this.OROOCIRCHHRRHOHIOHHIIIHHROOHOR = Collections.synchronizedList(new ArrayList<>());
      this.OHHHCHHOHOHRHOCRORCIICORIOOIHR = new ConcurrentHashMap<>();
      this.RICROHRCRHOHIRRRHHOOHRCRIHIOOI = new HashMap<>();
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      this.HRORICHIRIRICIHHCRIOHOCCOOCHRO.add(new SoftReference<>(var1));
   }

   private Optional<RHCIRCIHHHIORORHORCHCOIHCRHRHR> CIHCCCICCIHOORHHIIORCHICRIROCI(Predicate<RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1) {
      synchronized (this.HRORICHIRIRICIHHCRIOHOCCOOCHRO) {
         Iterator var3 = this.HRORICHIRIRICIHHCRIOHOCCOOCHRO.iterator();

         while (var3.hasNext()) {
            SoftReference var4 = (SoftReference)var3.next();
            RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = (RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.get();
            if (var5 == null) {
               var3.remove();
            } else if (var1.test(var5)) {
               return Optional.of(var5);
            }
         }
      }

      return Optional.empty();
   }

   private void ORHIICHHOORORCHROCCICIIICCRHHI(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      synchronized (this.HRORICHIRIRICIHHCRIOHOCCOOCHRO) {
         Iterator var3 = this.HRORICHIRIRICIHHCRIOHOCCOOCHRO.iterator();

         while (var3.hasNext()) {
            SoftReference var4 = (SoftReference)var3.next();
            RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = (RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.get();
            if (var5 == null) {
               var3.remove();
            } else {
               var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5);
            }
         }
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      this.CIHIORIROOIHIIRHCHHIIHICOIOIHO.add(var1);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OROIHROHIRIOOOCCICOOOICHRCOCHI var1, CIHOHRHCCIIHROIICOIICCHCHRHHOH var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      this.OHHHCHHOHOHRHOCRORCIICORIOOIHR.put(var2, var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this));
      this.RICROHRCRHOHIRRRHHOOHRCRIHIOOI.put(var2, var1);

      for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 : var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this)) {
         this.RICROHRCRHOHIRRRHHOOHRCRIHIOOI.put(var4, var1);
         this.RICROHRCRHOHIRRRHHOOHRCRIHIOOI.put(var4.ORHIICHHOORORCHROCCICIIICCRHHI(this), var1);
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      this.OROOCIRCHHRRHOHIOHHIIIHHROOHOR.add(var1);
   }

   private CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OROIHROHIRIOOOCCICOOOICHRCOCHI(OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      long var2 = System.currentTimeMillis();

      try {
         CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = this.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
         if (var4 != null) {
            long var11 = System.currentTimeMillis() - var2;
            if (var11 > 500L) {
               CIIOROOHCOORHROIHRHORCHIRICCIO.info("[Timing] compute(" + var1.getId() + ") cache-hit in " + var11 + "ms");
            }

            return var4;
         } else {
            var1.CHCIICHHOHIOIHRHOICICHIICCHORC().forEach(var1x -> {
               for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 : var1x.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this)) {
                  if (this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var3).isEmpty()) {
                     this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1x);
                     return;
                  }
               }
            });
            if (this.RICORCOOOHOHHRCCHIHIIRHOCORCOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.OROOCIRCHHRRHOHIOHHIIIHHROOHOR, var1, this)
               && var1 instanceof ORHIICHHOORORCHROCCICIIICCRHHI) {
               for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var6 : var1.IIROOHORHIICRRORHIRIIHRIIOOOHH().apply(this)) {
                  CIHOHRHCCIIHROIICOIICCHCHRHHOH var7 = var6.ORHIICHHOORORCHROCCICIIICCRHHI(this);
                  OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = this.RICROHRCRHOHIRRRHHOOHRCRIHIOOI.get(var7);
                  if (var8 != null) {
                     var1 = var8;
                     var8.CHCIICHHOHIOIHRHOICICHIICCHORC().forEach(this::OROIHROHIRIOOOCCICOOOICHRCOCHI);
                     break;
                  }
               }
            }

            CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = this.RICORCOOOHOHHRCCHIHIIRHOCORCOI
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OROOCIRCHHRRHOHIOHHIIIHHROOHOR, var1, this);
            long var12 = System.currentTimeMillis() - var2;
            if (var12 > 500L) {
               CIIOROOHCOORHROIHRHORCHIRICCIO.info("[Timing] compute(" + var1.getId() + ") full-compute in " + var12 + "ms");
            }

            return var10;
         }
      } catch (Exception var9) {
         throw new IllegalStateException("Failed to compute " + var1.getId(), var9);
      }
   }

   private CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR ORHIICHHOORORCHROCCICIIICCRHHI(OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      RCOORCCHCORROOCRICIICHHOIOROOI var2 = new RCOORCCHCORROOCRICIICHHOIOROOI(this.OROOCIRCHHRRHOHIOHHIIIHHROOHOR, var1);
      this.ORHIICHHOORORCHROCCICIIICCRHHI(var2);
      ArrayList var3 = new ArrayList();
      boolean var4 = false;

      for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var6 : var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this)) {
         CIHOHRHCCIIHROIICOIICCHCHRHHOH var7 = var6.ORHIICHHOORORCHROCCICIIICCRHHI(var2);
         if (var7.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2)) {
            Optional var8 = this.RICORCOOOHOHHRCCHIHIIRHOCORCOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var7);
            if (!var8.isPresent()) {
               var4 = true;
               break;
            }

            RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = (RHCIRCIHHHIORORHORCHCOIHCRHRHR)var8.get();
            var3.add(var9);
         }
      }

      if (!var4 && !var3.isEmpty()) {
         for (RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 : var3) {
            this.RICORCOOOHOHHRCCHIHIIRHOCORCOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var11);
         }

         return new CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, null);
      } else {
         return null;
      }
   }

   public Optional<RHCIRCIHHHIORORHORCHCOIHCRHRHR> CIHOHRHCCIIHROIICOIICCHCHRHHOH(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = var1.ORHIICHHOORORCHROCCICIIICCRHHI(this);
      Optional var3 = this.CIHCCCICCIHOORHHIIORCHICRIROCI(var2x -> {
         CIHOHRHCCIIHROIICOIICCHCHRHHOH var3x = var2x.HCORHOOIIHIHOOROHHOOHIRHCRHRHI();
         return var1.equals(var3x) || var2.equals(var3x);
      });
      if (var3.isPresent()) {
         return var3;
      } else {
         Set var4 = this.OHHHCHHOHOHRHOCRORCIICORIOOIHR.get(var1);
         if (var4 != null) {
            Optional var5 = this.CIHCCCICCIHOORHHIIORCHICRIROCI(var2x -> {
               CIHOHRHCCIIHROIICOIICCHCHRHHOH var3x = var2x.HCORHOOIIHIHOOROHHOOHIRHCRHRHI();

               for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var5x : var4) {
                  CIHOHRHCCIIHROIICOIICCHCHRHHOH var6 = var5x.ORHIICHHOORORCHROCCICIIICCRHHI(this);
                  if (var5x.equals(var3x) || var6.equals(var3x)) {
                     return true;
                  }
               }

               return false;
            });
            if (var5.isPresent()) {
               return var5;
            }
         }

         return Optional.empty();
      }
   }

   public Optional<RHCIRCIHHHIORORHORCHCOIHCRHRHR> RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      long var2 = System.currentTimeMillis();
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = var1.ORHIICHHOORORCHROCCICIIICCRHHI(this);
      Optional var5 = this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
      if (var5.isPresent()) {
         return var5;
      } else {
         synchronized (this.CIHIORIROOIHIIRHCHHIIHICOIOIHO) {
            for (OROIHROHIRIOOOCCICOOOICHRCOCHI var8 : this.CIHIORIROOIHIIRHCHHIIHICOIOIHO) {
               Set var9 = var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
               if (var9.contains(var1) || var9.contains(var4)) {
                  CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var8);
                  Collection var11 = var10.HRHROHHIOCHOCOROICCHRIHHCRCORR();
                  if (var11 == null) {
                     if (var10.HOIOCOHROIHCHCRHRRCORRHRCIHOIR() != null && !var10.HOIOCOHROIHCHCRHRRCORRHRCIHOIR().isEmpty() && CICOCIHOOHRIOOHHCIRRIHIRCRHOHO) {
                        CIIOROOHCOORHROIHRHORCHIRICCIO.info("Failed to get data for " + var4.HHHOOHICHOICIOIRICCRIIOCRIRICH());

                        for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var21 : var10.HOIOCOHROIHCHCRHRRCORRHRCIHOIR()) {
                           CIIOROOHCOORHROIHRHORCHIRICCIO.info("missing data = " + var21);
                        }
                     }
                  } else {
                     for (RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 : var11) {
                        CIHOHRHCCIIHROIICOIICCHCHRHHOH var14 = var13.HCORHOOIIHIHOOROHHOOHIRHCRHRHI();
                        if (var14 != null && (var14.equals(var1) || var14.equals(var4))) {
                           long var15 = System.currentTimeMillis() - var2;
                           if (var15 > 500L) {
                              CIIOROOHCOORHROIHRHORCHIRICCIO.info(
                                 "[Timing] getData(" + var4.HHHOOHICHOICIOIRICCRIIOCRIRICH() + ") via " + var8.getId() + " in " + var15 + "ms"
                              );
                           }

                           return Optional.of(var13);
                        }
                     }
                  }
               }
            }
         }

         long var19 = System.currentTimeMillis() - var2;
         if (var19 > 500L) {
            CIIOROOHCOORHROIHRHORCHIRICCIO.info("[Timing] getData(" + var4.HHHOOHICHOICIOIRICCRIIOCRIRICH() + ") fallback in " + var19 + "ms");
         }

         return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
      }
   }

   public Optional<CRRCORCHIOCRROCCCHRORCOORCCRCI> CIICOCHROOOORCCICIOIOHIOCCROHR(Function<CRRCORCHIOCRROCCCHRORCOORCCRCI, Boolean> var1) {
      Object var2 = this.RICORCOOOHOHHRCCHIHIIRHOCORCOI;

      while (var2 != null) {
         if ((Boolean)var1.apply(var2)) {
            return Optional.of((CRRCORCHIOCRROCCCHRORCOORCCRCI)var2);
         }

         if (((com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2).RHRIIIIOOCICRRCIHROCRIHHRCRHOH() instanceof com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
            )
          {
            var2 = var4;
         } else {
            var2 = null;
         }
      }

      return Optional.empty();
   }

   public Optional<Path> OROIHROHIRIOOOCCICOOOICHRCOCHI(OROIHROHIRIOOOCCICOOOICHRCOCHI var1, CIHOHRHCCIIHROIICOIICCHCHRHHOH var2) {
      return this.CIICOCHROOOORCCICIOIOHIOCCROHR(
            var0 -> var0 instanceof com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
         )
         .map(
            var3 -> {
               com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var4 = (com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)var3;
               RCOORCCHCORROOCRICIICHHOIOROOI var5 = var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OROOCIRCHHRRHOHIOHHIIIHHROOHOR, var1);
               this.ORHIICHHOORORCHROCCICIIICCRHHI(var5);
               return var4.ORHIICHHOORORCHROCCICIIICCRHHI(var5, var2);
            }
         );
   }

   @Override
   public Collection<CCCRIROROCORHRRIIOCIOHRCROIOHH> IRICCHRIICICOHOHCRIHIRROHCCHHR() {
      return this.OROOCIRCHHRRHOHIOHHIIIHHROOHOR;
   }

   public void CIHOHRHCCIIHROIICOIICCHCHRHHOH(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      this.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
   }

   @Generated
   public com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH HCIIRCROIRCOCRIORIRICHCIHHCOCR() {
      return this.RICORCOOOHOHHRCCHIHIIRHOCORCOI;
   }

   @Generated
   public Set<OROIHROHIRIOOOCCICOOOICHRCOCHI> RHIIORIRHOCIHOIOCOROHHCCHICORI() {
      return this.CIHIORIROOIHIIRHCHHIIHICOIOIHO;
   }

   @Generated
   public List<CCCRIROROCORHRRIIOCIOHRCROIOHH> CCCIRHHOCCORRRCOCIRCRIOCIHIHHH() {
      return this.OROOCIRCHHRRHOHIOHHIIIHHROOHOR;
   }

   @Generated
   public Map<CIHOHRHCCIIHROIICOIICCHCHRHHOH, Set<CIHOHRHCCIIHROIICOIICCHCHRHHOH>> CICIRCOCHHCHCCHHCCROIHOIRIROIC() {
      return this.OHHHCHHOHOHRHOCRORCIICORIOOIHR;
   }

   @Generated
   public Map<CIHOHRHCCIIHROIICOIICCHCHRHHOH, OROIHROHIRIOOOCCICOOOICHRCOCHI> OCICRCIHRRHCICRHHOOHRICOIRHCHI() {
      return this.RICROHRCRHOHIRRRHHOOHRCRIHIOOI;
   }
}
