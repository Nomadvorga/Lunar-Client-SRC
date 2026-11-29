package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;

public class IOCOIHRIHHRHORIIHRHHRRHRRIIOOI implements Serializable, Comparable<IOCOIHRIHHRHORIIHRHHRRHRRIIOOI> {
   private static final long ICHCIICROIIIRRHORRHHRIRHRRRIHO = 1L;
   private static final IOCOIHRIHHRHORIIHRHHRRHRRIIOOI IRIOHRCCOIOOCOHIROIHIIOOOCIORH = new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(0, 0, 0, null, null, null);
   protected final int IROOROIOHCIRHRORCCRCRCCHROOOII;
   protected final int CORCHCORHOICCOHHCRCOIIOOIHHIHI;
   protected final int IHCOIIIRRORICIOHROHOROOHIROOIH;
   protected final String COORRHHOOHRCICOOOOOOCCHROIHRIH;
   protected final String HCRHIRIRICHOOHIHOHOROHRHHIOOOO;
   protected final String RROHCRHCHIOIHIHCRHROCRRRHCRRIO;

   @Deprecated
   public IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(int var1, int var2, int var3, String var4) {
      this(var1, var2, var3, var4, null, null);
   }

   public IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(int var1, int var2, int var3, String var4, String var5, String var6) {
      this.IROOROIOHCIRHRORCCRCRCCHROOOII = var1;
      this.CORCHCORHOICCOHHCRCOIIOOIHHIHI = var2;
      this.IHCOIIIRRORICIOHROHOROOHIROOIH = var3;
      this.RROHCRHCHIOIHIHCRHROCRRRHCRRIO = var4;
      this.COORRHHOOHRCICOOOOOOCCHROIHRIH = var5 == null ? "" : var5;
      this.HCRHIRIRICHOOHIHOHOROHRHHIOOOO = var6 == null ? "" : var6;
   }

   public static IOCOIHRIHHRHORIIHRHHRRHRRIIOOI HCCOCHHORIIRICIHIROHCCCHCHHROC() {
      return IRIOHRCCOIOOCOHIROIHIIOOOCIORH;
   }

   public boolean RCROCHOCRRCIOCOHIIOCOHICCHRCIR() {
      return this == IRIOHRCCOIOOCOHIROIHIIOOOCIORH;
   }

   public boolean isSnapshot() {
      return this.RROHCRHCHIOIHIHCRHROCRRRHCRRIO != null && this.RROHCRHCHIOIHIHCRHROCRRRHCRRIO.length() > 0;
   }

   @Deprecated
   public boolean ROORRCCOOCCIOHROIHHCHCOOOCCOCH() {
      return this.RCROCHOCRRCIOCOHIIOCOHICCHRCIR();
   }

   public int getMajorVersion() {
      return this.IROOROIOHCIRHRORCCRCRCCHROOOII;
   }

   public int getMinorVersion() {
      return this.CORCHCORHOICCOHHCRCOIIOOIHHIHI;
   }

   public int ICCHCIHHOCCIOCIHHHRHICHIRCHROH() {
      return this.IHCOIIIRRORICIOHROHOROOHIROOIH;
   }

   public String getGroupId() {
      return this.COORRHHOOHRCICOOOOOOCCHROIHRIH;
   }

   public String getArtifactId() {
      return this.HCRHIRIRICHOOHIHOHOROHRHHIOOOO;
   }

   public String OROHRCOIIHCCOCOORCHCIHOHIIICOO() {
      return this.COORRHHOOHRCICOOOOOOCCHROIHRIH + '/' + this.HCRHIRIRICHOOHIHOHOROHRHHIOOOO + '/' + this.toString();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.IROOROIOHCIRHRORCCRCRCCHROOOII).append('.');
      var1.append(this.CORCHCORHOICCOHHCRCOIIOOIHHIHI).append('.');
      var1.append(this.IHCOIIIRRORICIOHROHOROOHIROOIH);
      if (this.isSnapshot()) {
         var1.append('-').append(this.RROHCRHCHIOIHIHCRHROCRRRHCRRIO);
      }

      return var1.toString();
   }

   @Override
   public int hashCode() {
      return this.HCRHIRIRICHOOHIHOHOROHRHHIOOOO.hashCode()
         ^ this.COORRHHOOHRCICOOOOOOCCHROIHRIH.hashCode()
            + this.IROOROIOHCIRHRORCCRCRCCHROOOII
            - this.CORCHCORHOICCOHHCRCOIIOOIHHIHI
            + this.IHCOIIIRRORICIOHROHOROOHIROOIH;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (var1.getClass() != this.getClass()) {
         return false;
      } else {
         IOCOIHRIHHRHORIIHRHHRRHRRIIOOI var2 = (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI)var1;
         return var2.IROOROIOHCIRHRORCCRCRCCHROOOII == this.IROOROIOHCIRHRORCCRCRCCHROOOII
            && var2.CORCHCORHOICCOHHCRCOIIOOIHHIHI == this.CORCHCORHOICCOHHCRCOIIOOIHHIHI
            && var2.IHCOIIIRRORICIOHROHOROOHIROOIH == this.IHCOIIIRRORICIOHROHOROOHIROOIH
            && var2.HCRHIRIRICHOOHIHOHOROHRHHIOOOO.equals(this.HCRHIRIRICHOOHIHOHOROHRHHIOOOO)
            && var2.COORRHHOOHRCICOOOOOOCCHROIHRIH.equals(this.COORRHHOOHRCICOOOOOOCCHROIHRIH);
      }
   }

   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI var1) {
      if (var1 == this) {
         return 0;
      } else {
         int var2 = this.COORRHHOOHRCICOOOOOOCCHROIHRIH.compareTo(var1.COORRHHOOHRCICOOOOOOCCHROIHRIH);
         if (var2 == 0) {
            var2 = this.HCRHIRIRICHOOHIHOHOROHRHHIOOOO.compareTo(var1.HCRHIRIRICHOOHIHOHOROHRHHIOOOO);
            if (var2 == 0) {
               var2 = this.IROOROIOHCIRHRORCCRCRCCHROOOII - var1.IROOROIOHCIRHRORCCRCRCCHROOOII;
               if (var2 == 0) {
                  var2 = this.CORCHCORHOICCOHHCRCOIIOOIHHIHI - var1.CORCHCORHOICCOHHCRCOIIOOIHHIHI;
                  if (var2 == 0) {
                     var2 = this.IHCOIIIRRORICIOHROHOROOHIROOIH - var1.IHCOIIIRRORICIOHROHOROOHIROOIH;
                  }
               }
            }
         }

         return var2;
      }
   }
}
