package com.moonsworth.lunar.ichor.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

public class IROORICIORORHHCIRCHOCRHIOOCHHR {
   private static boolean HRCCOIORRCCHCCRRIIHHRHOCHHIORR = false;
   private IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] RCIIHCOHOIOIRORICOCHCORCCHOOCO;
   private ArrayList<IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> OCCHCCOIHRRCRORHIHRICOOIHIHOOH;
   private final Object HORCIHHICIIHRORIRIHCRRRIIHOHRO = new Object();
   private Set<String> CRROCCHIOIHCRRHRRRCIHCCIHORRIO;
   private Set<String> CRRROHROHIROIRCRIIHIRRRIRHCIOH;

   public IROORICIORORHHCIRCHOCRHIOOCHHR(com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      this.OCCHCCOIHRRCRORHIHRICOOIHIHOOH = new ArrayList<>(var1.HOIRIICOCCIIHIHHRHHORRICCHHRCH().size());
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI var1,
      com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH var2,
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var3
   ) {
      if (HRCCOIORRCCHCCRRIIHHRHOCHHIORR && var3.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
         ClassNode var4 = var3.getClassNode();
         int var5 = var1.HOIRIICOCCIIHIHHRHHORRICCHHRCH().indexOf(var2);
         if (var5 == 0) {
            String[] var6 = null;
            if (!var4.fields.isEmpty()) {
               this.CRROCCHIOIHCRRHRRRCIHCCIHORRIO = Collections.newSetFromMap(new ConcurrentHashMap<>());
               var6 = new String[var4.fields.size()];

               for (int var7 = 0; var7 < var6.length; var7++) {
                  String var8 = (var4.fields.get(var7).name + ":" + var4.fields.get(var7).desc).intern();
                  var6[var7] = var8;
                  this.CRROCCHIOIHCRRHRRRCIHCCIHORRIO.add(var8);
               }
            }

            String[] var18 = null;
            if (!var4.methods.isEmpty()) {
               this.CRRROHROHIROIRCRIIHIRRRIRHCIOH = Collections.newSetFromMap(new ConcurrentHashMap<>());
               var18 = new String[var4.methods.size()];

               for (int var20 = 0; var20 < var18.length; var20++) {
                  MethodNode var9 = var4.methods.get(var20);
                  String var10 = (var9.name + var9.desc).intern();
                  var18[var20] = var10;
                  this.CRRROHROHIROIRCRIIHIRRRIRHCIOH.add(var10);
               }
            }

            if (var6 != null || var18 != null) {
               synchronized (this.HORCIHHICIIHRORIRIHCRRRIIHOHRO) {
                  this.OCCHCCOIHRRCRORHIHRICOOIHIHOOH.add(new IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var6, var18));
               }
            }
         } else {
            if (this.OCCHCCOIHRRCRORHIHRICOOIHIHOOH == null) {
               return;
            }

            ArrayList var17 = new ArrayList();
            ArrayList var19 = new ArrayList();

            for (FieldNode var25 : var4.fields) {
               String var28 = (var25.name + ":" + var25.desc).intern();
               if (this.CRROCCHIOIHCRRHRRRCIHCCIHORRIO != null && this.CRROCCHIOIHCRRHRRRCIHCCIHORRIO.add(var28)) {
                  var17.add(var28);
               }
            }

            for (MethodNode var26 : var4.methods) {
               String var29 = (var26.name + var26.desc).intern();
               if (this.CRRROHROHIROIRCRIIHIRRRIRHCIOH != null && this.CRRROHROHIROIRCRIIHIRRRIRHCIOH.add(var29)) {
                  var19.add(var29);
               }
            }

            boolean var24 = false;
            String[] var27 = null;
            if (!var17.isEmpty()) {
               var27 = var17.toArray(new String[0]);
               var24 = true;
            }

            String[] var30 = null;
            if (!var19.isEmpty()) {
               var30 = var19.toArray(new String[0]);
               var24 = true;
            }

            if (var24) {
               synchronized (this.HORCIHHICIIHRORIRIHCRRRIIHOHRO) {
                  if (this.OCCHCCOIHRRCRORHIHRICOOIHIHOOH != null) {
                     this.OCCHCCOIHRRCRORHIHRICOOIHIHOOH.add(new IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var27, var30));
                  }
               }
            }

            if (var5 == var1.HOIRIICOCCIIHIHHRHHORRICCHHRCH().size() - 1) {
               this.CRRROHROHIROIRCRIIHIRRRIRHCIOH = null;
               this.CRROCCHIOIHCRRHRRRCIHCCIHORRIO = null;
               synchronized (this.HORCIHHICIIHRORIRIHCRRRIIHOHRO) {
                  if (this.OCCHCCOIHRRCRORHIHRICOOIHIHOOH != null) {
                     this.RCIIHCOHOIOIRORICOCHCORCCHOOCO = this.OCCHCCOIHRRCRORHIHRICOOIHIHOOH
                        .toArray(new IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[0]);
                     this.OCCHCCOIHRRCRORHIHRICOOIHIHOOH = null;
                  }
               }
            }
         }
      }
   }

   @Nullable
   public IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HCRCRRHICCRIOORHOCICHIOCOCIHCH(String var1) {
      if (this.RCIIHCOHOIOIRORICOCHCORCCHOOCO != null) {
         for (int var2 = this.RCIIHCOHOIOIRORICOCHCORCCHOOCO.length - 1; var2 > 0; var2--) {
            IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = this.RCIIHCOHOIOIRORICOCHCORCCHOOCO[var2];
            if (var3.RHRIOORRHRHCHOCOROOCORROROCCCC != null) {
               for (int var4 = var3.RHRIOORRHRHCHOCOROOCORROROCCCC.length - 1; var4 >= 0; var4--) {
                  if (var3.RHRIOORRHRHCHOCOROOCORROROCCCC[var4].startsWith(var1)) {
                     return var3;
                  }
               }
            }
         }
      }

      return null;
   }

   @Nullable
   public IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR OHIHCRORRHHORRIRRRRIRRCHIOHOHI(String var1) {
      if (this.RCIIHCOHOIOIRORICOCHCORCCHOOCO != null) {
         for (int var2 = this.RCIIHCOHOIOIRORICOCHCORCCHOOCO.length - 1; var2 > 0; var2--) {
            IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = this.RCIIHCOHOIOIRORICOCHCORCCHOOCO[var2];
            if (var3.ICHRRIHIIIRHRHCROIHICRIOOOCRRI != null) {
               for (int var4 = var3.ICHRRIHIIIRHRHCROIHICRIOOOCRRI.length - 1; var4 >= 0; var4--) {
                  if (var3.ICHRRIHIIIRHRHCROIHICRIOOOCRRI[var4].startsWith(var1)) {
                     return var3;
                  }
               }
            }
         }
      }

      return null;
   }

   public static record RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      private final com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH COROHHRIROORCIRHRRCCIOIORRIORI;
      @Nullable
      private final String[] RHRIOORRHRHCHOCOROOCORROROCCCC;
      @Nullable
      private final String[] ICHRRIHIIIRHRHCROIHICRIOOOCRRI;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH var1, @Nullable String[] var2, @Nullable String[] var3) {
         this.COROHHRIROORCIRHRRCCIOIORRIORI = var1;
         this.RHRIOORRHRHCHOCOROOCORROROCCCC = var2;
         this.ICHRRIHIIIRHRHCROIHICRIOOOCRRI = var3;
      }

      public com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH IOOIOHRHHHRIHRORHCHRRIORIOCCCO() {
         return this.COROHHRIROORCIRHRRCCIOIORRIORI;
      }

      @Nullable
      public String[] fields() {
         return this.RHRIOORRHRHCHOCOROOCORROROCCCC;
      }

      @Nullable
      public String[] methods() {
         return this.ICHRRIHIIIRHRHCROIHICRIOOOCRRI;
      }
   }
}
