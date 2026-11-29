package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public abstract class CRROROCORRCIRRHIIORHICIRIHICIH {
   public static CRROROCORRCIRRHIIORHICIRIHICIH CIIHICCCHROOIRROOHCCIHIHHCRICI() {
      return CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIIHICCCHROOIRROOHCCIHIHHCRICI();
   }

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH CICRCCRIICCIIOHIIOHOCRRIHCOCHI(Object var1, Object var2);

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH HCIIOIIIRHRICOHCRICCRRHICHORRI(Map<?, ?> var1);

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH IRICOOIHCCRHIICOIRRHROIOHOICRC(Object var1);

   public abstract Object CIOCHRORRHICCICIRIRCIORIIHCRCO(Object var1);

   public abstract CRROROCORRCIRRHIIORHICIRIHICIH RRIICOOICHCROIHHHOHROHOIOROORH(Object var1, Object var2);

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CRROROCORRCIRRHIIORHICIRIHICIH implements Serializable {
      private static final long IIHRRCHCOHOOHOCIICICHHIHIOCOHH = 1L;
      protected static final CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR IIOHROCCOHIIHIRHIORRRRORIIIROC = new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         Collections.emptyMap()
      );
      protected static final Object IOOHORCRIOIIRICIORCICRCIHOIIOI = new Object();
      protected final Map<?, ?> HIHRRCCIIIRRORCORIRIRCOOCRRRIH;
      protected transient Map<Object, Object> IIIICHHOCHCIOIHRHORIIICOIOHICH;

      protected RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<?, ?> var1) {
         this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH = var1;
         this.IIIICHHOCHCIOIHRHORIIICOIOHICH = null;
      }

      protected RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<?, ?> var1, Map<Object, Object> var2) {
         this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH = var1;
         this.IIIICHHOCHCIOIHRHORIIICOIOHICH = var2;
      }

      public static CRROROCORRCIRRHIIORHICIRIHICIH CIIHICCCHROOIRROOHCCIHIHHCRICI() {
         return IIOHROCCOHIIHIRHIORRRRORIIIROC;
      }

      @Override
      public CRROROCORRCIRRHIIORHICIRIHICIH CICRCCRIICCIIOHIIOHOCRRIHCOCHI(Object var1, Object var2) {
         Object var3;
         if (this == IIOHROCCOHIIHIRHIORRRRORIIIROC) {
            var3 = new HashMap(8);
         } else {
            var3 = this.IORHHOIRIROCHCOHORCOIIHIHCICCR(this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH);
         }

         var3.put(var1, var2);
         return new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR((Map<?, ?>)var3);
      }

      @Override
      public CRROROCORRCIRRHIIORHICIRIHICIH HCIIOIIIRHRICOHCRICCRRHICHORRI(Map<?, ?> var1) {
         return new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      }

      @Override
      public CRROROCORRCIRRHIIORHICIRIHICIH IRICOOIHCCRHIICOIRRHROIOHOICRC(Object var1) {
         if (this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH.isEmpty()) {
            return this;
         } else if (this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH.containsKey(var1)) {
            if (this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH.size() == 1) {
               return IIOHROCCOHIIHIRHIORRRRORIIIROC;
            } else {
               Map var2 = this.IORHHOIRIROCHCOHORCOIIHIHCICCR(this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH);
               var2.remove(var1);
               return new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
            }
         } else {
            return this;
         }
      }

      @Override
      public Object CIOCHRORRHICCICIRIRCIORIIHCRCO(Object var1) {
         if (this.IIIICHHOCHCIOIHRHORIIICOIOHICH != null) {
            Object var2 = this.IIIICHHOCHCIOIHRHORIIICOIOHICH.get(var1);
            if (var2 != null) {
               if (var2 == IOOHORCRIOIIRICIORCICRCIHOIIOI) {
                  return null;
               }

               return var2;
            }
         }

         return this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH.get(var1);
      }

      @Override
      public CRROROCORRCIRRHIIORHICIRIHICIH RRIICOOICHCROIHHHOHROHOIOROORH(Object var1, Object var2) {
         if (var2 == null) {
            if (!this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH.containsKey(var1)) {
               if (this.IIIICHHOCHCIOIHRHORIIICOIOHICH != null && this.IIIICHHOCHCIOIHRHORIIICOIOHICH.containsKey(var1)) {
                  this.IIIICHHOCHCIOIHRHORIIICOIOHICH.remove(var1);
                  return this;
               }

               return this;
            }

            var2 = IOOHORCRIOIIRICIORCICRCIHOIIOI;
         }

         if (this.IIIICHHOCHCIOIHRHORIIICOIOHICH == null) {
            return this.IHHIHHCRHRRICOORHOOHRIHRHICRRH(var1, var2);
         } else {
            this.IIIICHHOCHCIOIHRHORIIICOIOHICH.put(var1, var2);
            return this;
         }
      }

      protected CRROROCORRCIRRHIIORHICIRIHICIH IHHIHHCRHRRICOORHOOHRIHRHICRRH(Object var1, Object var2) {
         HashMap var3 = new HashMap();
         if (var2 == null) {
            var2 = IOOHORCRIOIIRICIORCICRCIHOIIOI;
         }

         var3.put(var1, var2);
         return new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HIHRRCCIIIRRORCORIRIRCOOCRRRIH, var3);
      }

      private Map<Object, Object> IORHHOIRIROCHCOHORCOIIHIHCICCR(Map<?, ?> var1) {
         return new HashMap<>(var1);
      }
   }
}
