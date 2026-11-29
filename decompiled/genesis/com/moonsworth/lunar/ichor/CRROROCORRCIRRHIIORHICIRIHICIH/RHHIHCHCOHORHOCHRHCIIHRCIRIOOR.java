package com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import javax.annotation.Nullable;
import lombok.Generated;
import org.jetbrains.annotations.Contract;
import org.objectweb.asm.signature.SignatureReader;
import org.objectweb.asm.signature.SignatureVisitor;

public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends SignatureVisitor {
   private RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HHICROCCIRRCROHCHHORRCOCHIIRRI = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE;
   private Stack<CRRCORCHIOCRROCCCHRORCOORCCRCI> stack = null;
   private CRRCORCHIOCRROCCCHRORCOORCCRCI CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO = null;
   private RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI RRCRCHIORHHOHCROIHOICRCHRCOCOH = null;
   private final List<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI> RHORRCICIOCOIIRIRHCIIHRCCOHRHH = new ArrayList<>();
   private List<CRRCORCHIOCRROCCCHRORCOORCCRCI> HORCHCOOHIHHIIRIRIHRIHHOOOIHHC;
   private final Map<String, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI> ORORRHOOOCCIIOIOIRHOCICHRIHOIH = new LinkedHashMap<>(4);
   private final List<CRRCORCHIOCRROCCCHRORCOORCCRCI> RICRCRCRCCHOHIOIIROICIIORHOCCC = new ArrayList<>();
   private CRRCORCHIOCRROCCCHRORCOORCCRCI HOCHRCIRRRCHROOHHCCOIIOHCHIHIH = null;
   private CRRCORCHIOCRROCCCHRORCOORCCRCI HCIIIHRRRCOOCIHHOOICOCIHICIOOH = null;
   private final List<CRRCORCHIOCRROCCCHRORCOORCCRCI> IIIHOICRRRRIHIHIHOOIIOORRHIRHO = new ArrayList<>();

   @Nullable
   @Contract("!null, _, _ -> !null")
   public static RCOORCCHCORROOCRICIICHHOIOROOI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var0, @Nullable String var1, @Nullable CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      if (var0 == null) {
         return null;
      } else {
         RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR();
         if (var1 != null) {
            if (var2 != null) {
               var3.HORCHCOOHIHHIIRIRIHRIHHOOOIHHC = var2.getParams();
            }

            new SignatureReader(var1).accept(var3);
         }

         try {
            SignatureReader var4 = new SignatureReader(var0);
            var4.accept(var3);
            return var3.OIIRHOCOHCRHOOIHHOOCHCHCCCIOII();
         } catch (Exception var5) {
            throw new IllegalArgumentException("Invalid method signature: " + var0, var5);
         }
      }
   }

   @Nullable
   @Contract("!null, _, _ -> !null")
   public static CRRCORCHIOCRROCCCHRORCOORCCRCI OROIHROHIRIOOOCCICOOOICHRCOCHI(
      String var0, @Nullable String var1, @Nullable CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      if (var0 == null) {
         return null;
      } else {
         RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR();
         if (var1 != null) {
            if (var2 != null) {
               var3.HORCHCOOHIHHIIRIRIHRIHHOOOIHHC = var2.getParams();
            }

            new SignatureReader(var1).accept(var3);
         }

         SignatureReader var4 = new SignatureReader(var0);
         var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RETURN);

         try {
            var4.acceptType(var3);
            var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE);
            return var3.HOCHRCIRRRCHROOHHCCOIIOHCHIHIH;
         } catch (Exception var6) {
            throw new IllegalArgumentException("Invalid type signature: " + var0, var6);
         }
      }
   }

   @Nullable
   @Contract("!null, _, _ -> !null")
   public static CCCRIROROCORHRRIIOCIOHRCROIOHH ORHIICHHOORORCHROCCICIIICCRHHI(
      String var0, @Nullable String var1, @Nullable CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      if (var0 == null) {
         return null;
      } else {
         RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR();
         if (var1 != null) {
            if (var2 != null) {
               var3.HORCHCOOHIHHIIRIRIHRIHHOOOIHHC = var2.getParams();
            }

            new SignatureReader(var1).accept(var3);
         }

         SignatureReader var4 = new SignatureReader(var0);

         try {
            var4.accept(var3);
            return var3.IICRIRIORIOIICIIIHOHIRRRCRHOHO();
         } catch (Exception var6) {
            throw new IllegalArgumentException("Invalid class signature: " + var0, var6);
         }
      }
   }

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR() {
      super(589824);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = this.HHICROCCIRRCROHCHHORRCOCHIIRRI;
      switch (var2) {
         case CLASS_BOUND:
            this.RRCRCHIORHHOHCROIHOICRCHRCOCOH.IIOOHHIOHCRCRHRRHOOHHIRRIHCHOC = this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO;
            break;
         case INTERFACE_BOUND:
            this.RRCRCHIORHHOHCROIHOICRCHRCOCOH.IIRRHIRIHOOICCHHIRIHHOHIRCIHHR.add(this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO);
            break;
         case PARAM:
            this.RICRCRCRCCHOHIOIIROICIIORHOCCC.add(this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO);
            break;
         case RETURN:
            this.HOCHRCIRRRCHROOHHCCOIIOHCHIHIH = this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO;
            break;
         case SUPERCLASS:
            this.HCIIIHRRRCOOCIHHOOICOCIHICIOOH = this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO;
            break;
         case INTERFACE:
            this.IIIHOICRRRRIHIHIHOOIIOORRHIRHO.add(this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO);
      }

      this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO = null;
      this.stack = null;
      this.HHICROCCIRRCROHCHHORRCOCHIIRRI = var1;
   }

   public RCOORCCHCORROOCRICIICHHOIOROOI OIIRHOCOHCRHOOIHHOOCHCHCCCIOII() {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE);
      this.RHORRCICIOCOIIRIRHCIIHRCCOHRHH.forEach(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI::resolve);
      return new RCOORCCHCORROOCRICIICHHOIOROOI(this.RICRCRCRCCHOHIOIIROICIIORHOCCC, this.HOCHRCIRRRCHROOHHCCOIIOHCHIHIH);
   }

   public CCCRIROROCORHRRIIOCIOHRCROIOHH IICRIRIORIOIICIIIHOHIRRRCRHOHO() {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE);
      return new CCCRIROROCORHRRIIOCIOHRCROIOHH(this.ORORRHOOOCCIIOIOIRHOCICHRIHOIH, this.HCIIIHRRRCOOCIHHOOICOCIHICIOOH, this.IIIHOICRRRRIHIHIHOOIIOORRHIRHO);
   }

   @Override
   public void visitFormalTypeParameter(String var1) {
      int var2 = this.ORORRHOOOCCIIOIOIRHOCICHRIHOIH.size();
      CRRCORCHIOCRROCCCHRORCOORCCRCI var3 = null;
      if (this.HORCHCOOHIHHIIRIRIHRIHHOOOIHHC != null && this.HORCHCOOHIHHIIRIRIHRIHHOOOIHHC.size() > var2) {
         var3 = this.HORCHCOOHIHHIIRIRIHRIHHOOOIHHC.get(var2);
      }

      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var3);
      this.ORORRHOOOCCIIOIOIRHOCICHRIHOIH.put(var4.OIROOIIOCIHHRHOOOOORHHRCOHHOHR, var4);
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.TYPE_PARAMETER);
      this.RRCRCHIORHHOHCROIHOICRCHRCOCOH = var4;
   }

   @Override
   public SignatureVisitor visitClassBound() {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CLASS_BOUND);
      return this;
   }

   @Override
   public SignatureVisitor visitInterfaceBound() {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.INTERFACE_BOUND);
      return this;
   }

   @Override
   public SignatureVisitor visitSuperclass() {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.SUPERCLASS);
      return this;
   }

   @Override
   public SignatureVisitor visitInterface() {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.INTERFACE);
      return this;
   }

   @Override
   public SignatureVisitor visitParameterType() {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PARAM);
      return this;
   }

   @Override
   public SignatureVisitor visitReturnType() {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RETURN);
      return this;
   }

   @Override
   public SignatureVisitor visitExceptionType() {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE);
      return this;
   }

   @Override
   public void visitBaseType(char var1) {
      if (this.HHICROCCIRRCROHCHHORRCOCHIIRRI != RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE) {
         if (this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO instanceof com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
            && var2.RICHIOHIORROORHIHCORRCCHHOICCI == null) {
            var2.RICHIOHIORROORHIHCORRCCHHOICCI = new CRRCORCHIOCRROCCCHRORCOORCCRCI(
               new com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1)
            );
            return;
         }

         this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO = new CRRCORCHIOCRROCCCHRORCOORCCRCI(
            new com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1)
         );
      }
   }

   @Override
   public SignatureVisitor visitArrayType() {
      if (this.HHICROCCIRRCROHCHHORRCOCHIIRRI != RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE) {
         if (this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO instanceof com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
            var1.depth++;
         } else {
            this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO = new com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
         }
      }

      return this;
   }

   @Override
   public void visitClassType(String var1) {
      if (this.HHICROCCIRRCROHCHHORRCOCHIIRRI != RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE) {
         com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var2 = new com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         );
         if (this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO instanceof com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3
            && var3.RICHIOHIORROORHIHCORRCCHHOICCI == null) {
            var3.RICHIOHIORROORHIHCORRCCHHOICCI = new CRRCORCHIOCRROCCCHRORCOORCCRCI(var2);
            return;
         }

         this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO = new CRRCORCHIOCRROCCCHRORCOORCCRCI(var2);
      }
   }

   @Override
   public void visitTypeVariable(String var1) {
      if (this.HHICROCCIRRCROHCHHORRCOCHIIRRI != RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE) {
         RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
         if (this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO instanceof com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3
            && var3.RICHIOHIORROORHIHCORRCCHHOICCI == null) {
            var3.RICHIOHIORROORHIHCORRCCHHOICCI = var2;
            return;
         }

         if (this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO != null) {
            this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO.ORHIICHHOORORCHROCCICIIICCRHHI(var2);
            if (this.stack != null && this.stack.peek() == this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO) {
               this.stack.pop();
            }
         } else {
            this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO = var2;
         }
      }
   }

   @Override
   public void visitInnerClassType(String var1) {
   }

   @Override
   public void visitTypeArgument() {
      if (this.HHICROCCIRRCROHCHHORRCOCHIIRRI != RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE
         && this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO != null) {
         this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO.ORHIICHHOORORCHROCCICIIICCRHHI(new OCHHHRRCORHOOIICIROCOCIORICCOH());
         if (this.stack != null && !this.stack.isEmpty() && this.stack.peek() == this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO) {
            this.stack.pop();
         }
      }
   }

   @Override
   public SignatureVisitor visitTypeArgument(char var1) {
      if (this.HHICROCCIRRCROHCHHORRCOCHIIRRI != RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE
         && this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO != null) {
         if (this.stack == null) {
            this.stack = new Stack<>();
         }

         this.stack.push(this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO);
      }

      return this;
   }

   @Override
   public void visitEnd() {
      if (this.stack != null && !this.stack.isEmpty()) {
         CRRCORCHIOCRROCCCHRORCOORCCRCI var1 = this.stack.pop();
         if (this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO != null) {
            var1.ORHIICHHOORORCHROCCICIIICCRHHI(this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO);
         }

         this.CCIIIIOHOHOHCHRHHIIHIHIOHHCOCO = var1;
      }
   }

   static record CIHOHRHCCIIHROIICOIICCHCHRHHOH() implements CRROROCORRCIRRHIIORHICIRIHICIH {
      private final String HCIIIOCHIOOCRHHOHCHIHOIOHHRCRO;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(String var1) {
         this.HCIIIOCHIOOCRHHOHCHIHOIOHHRCRO = var1;
      }

      @Override
      public String getDescriptor() {
         return "T" + this.HCIIIOCHIOOCRHHOHCHIHOIOHHRCRO + ";";
      }

      public String name() {
         return this.HCIIIOCHIOOCRHHOHCHIHOIOHHRCRO;
      }
   }

   public class ORHIICHHOORORCHROCCICIIICCRHHI extends CRRCORCHIOCRROCCCHRORCOORCCRCI {
      public final String OHHHCRCCIRIORHCRHCOIOOHRRICCRO;

      public ORHIICHHOORORCHROCCICIIICCRHHI(String var2) {
         super(new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2));
         this.OHHHCRCCIRIORHCRHCOIOOHRRICCRO = var2;
         RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.RHORRCICIOCOIIRIRHCIIHRCCOHRHH.add(this);
      }

      public void resolve() {
         if (this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH) {
            RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.ORORRHOOOCCIIOIOIRHOCICHRIHOIH
               .get(this.OHHHCRCCIRIORHCRHCOIOOHRRICCRO);
            if (var1 == null) {
               this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.OHHHCRCCIRIORHCRHCOIOOHRRICCRO);
            } else {
               CRRCORCHIOCRROCCCHRORCOORCCRCI var2 = var1.IOCOOHOIHIRIRRCRIRORRHORHCOOOH();
               if (var2 == null) {
                  this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.OHHHCRCCIRIORHCRHCOIOOHRRICCRO);
               } else {
                  if (var2 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var3) {
                     var3.resolve();
                  }

                  this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH = var2.CHOIOIRHIHCCOIOIORCOIHCOHROOOH;
                  this.params = var2.params == null ? null : new ArrayList<>(var2.params);
               }
            }
         }
      }
   }

   public static class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      public final String OIROOIIOCIHHRHOOOOORHHRCOHHOHR;
      @Nullable
      public final CRRCORCHIOCRROCCCHRORCOORCCRCI ORRCHHOOICORHRRHCCOCRCIIHRHIRI;
      @Nullable
      public CRRCORCHIOCRROCCCHRORCOORCCRCI IIOOHHIOHCRCRHRRHOOHHIRRIHCHOC = null;
      public final List<CRRCORCHIOCRROCCCHRORCOORCCRCI> IIRRHIRIHOOICCHHIRIHHOHIRCIHHR = new ArrayList<>();

      public OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, @Nullable CRRCORCHIOCRROCCCHRORCOORCCRCI var2) {
         this.OIROOIIOCIHHRHOOOOORHHRCOHHOHR = var1;
         this.ORRCHHOOICORHRRHCCOCRCIIHRHIRI = var2;
      }

      public CRRCORCHIOCRROCCCHRORCOORCCRCI IOCOOHOIHIRIRRCRIRORRHORHCOOOH() {
         return this.ORRCHHOOICORHRRHCCOCRCIIHRHIRI != null
            ? this.ORRCHHOOICORHRRHCCOCRCIIHRHIRI
            : (
               this.IIOOHHIOHCRCRHRRHOOHHIRRIHCHOC != null
                  ? this.IIOOHHIOHCRCRHRRHOOHHIRRIHCHOC
                  : (!this.IIRRHIRIHOOICCHHIRIHHOHIRCIHHR.isEmpty() ? this.IIRRHIRIHOOICCHHIRIHHOHIRCIHHR.get(0) : null)
            );
      }

      @Override
      public String toString() {
         return this.OIROOIIOCIHHRHOOOOORHHRCOHHOHR + ":" + this.ORRCHHOOICORHRRHCCOCRCIIHRHIRI;
      }

      @Generated
      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2)) {
            return false;
         } else if (!var2.canEqual(this)) {
            return false;
         } else {
            String var3 = this.OIROOIIOCIHHRHOOOOORHHRCOHHOHR;
            String var4 = var2.OIROOIIOCIHHRHOOOOORHHRCOHHOHR;
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               CRRCORCHIOCRROCCCHRORCOORCCRCI var5 = this.ORRCHHOOICORHRRHCCOCRCIIHRHIRI;
               CRRCORCHIOCRROCCCHRORCOORCCRCI var6 = var2.ORRCHHOOICORHRRHCCOCRCIIHRHIRI;
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  CRRCORCHIOCRROCCCHRORCOORCCRCI var7 = this.IIOOHHIOHCRCRHRRHOOHHIRRIHCHOC;
                  CRRCORCHIOCRROCCCHRORCOORCCRCI var8 = var2.IIOOHHIOHCRCRHRRHOOHHIRRIHCHOC;
                  if (var7 == null ? var8 == null : var7.equals(var8)) {
                     List var9 = this.IIRRHIRIHOOICCHHIRIHHOHIRCIHHR;
                     List var10 = var2.IIRRHIRIHOOICCHHIRIHHOHIRCIHHR;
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
         return var1 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
      }

      @Generated
      @Override
      public int hashCode() {
         byte var1 = 59;
         int var2 = 1;
         String var3 = this.OIROOIIOCIHHRHOOOOORHHRCOHHOHR;
         var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
         CRRCORCHIOCRROCCCHRORCOORCCRCI var4 = this.ORRCHHOOICORHRRHCCOCRCIIHRHIRI;
         var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
         CRRCORCHIOCRROCCCHRORCOORCCRCI var5 = this.IIOOHHIOHCRCRHRRHOOHHIRRIHCHOC;
         var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
         List var6 = this.IIRRHIRIHOOICCHHIRIHHOHIRCIHHR;
         return var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      }
   }

   public static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      NONE,
      TYPE_PARAMETER,
      CLASS_BOUND,
      INTERFACE_BOUND,
      PARAM,
      RETURN,
      SUPERCLASS,
      INTERFACE;
   }
}
