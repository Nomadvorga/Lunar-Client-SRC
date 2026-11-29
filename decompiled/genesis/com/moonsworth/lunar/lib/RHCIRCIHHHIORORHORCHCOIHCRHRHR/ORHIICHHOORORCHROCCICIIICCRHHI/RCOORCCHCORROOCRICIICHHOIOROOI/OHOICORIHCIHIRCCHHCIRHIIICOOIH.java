package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;

public final class OHOICORIHCIHIRCCHHCIRHIIICOOIH
   implements com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   protected HashMap<Class<?>, Annotation> IIIIRIOHHCIHCRRIIIHOCCHICIROII;

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH() {
   }

   public static OHOICORIHCIHIRCCHHCIRHIIICOOIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?> var0, Annotation var1) {
      HashMap var2 = new HashMap(4);
      var2.put(var0, var1);
      return new OHOICORIHCIHIRCCHHCIRHIIICOOIH(var2);
   }

   OHOICORIHCIHIRCCHHCIRHIIICOOIH(HashMap<Class<?>, Annotation> var1) {
      this.IIIIRIOHHCIHCRRIIIHOCCHICIROII = var1;
   }

   @Override
   public <A extends Annotation> A RCCORIRHIRICHIORRHCCCRRRRORHHH(Class<A> var1) {
      return (A)(this.IIIIRIOHHCIHCRRIIIHOCCHICIROII == null ? null : this.IIIIRIOHHCIHCRRIIIHOCCHICIROII.get(var1));
   }

   @Override
   public boolean RORCOOOHCRRHORIHOOHOOCOCROICRO(Class<?> var1) {
      return this.IIIIRIOHHCIHCRRIIIHOCCHICIROII == null ? false : this.IIIIRIOHHCIHCRRIIIHOCCHICIROII.containsKey(var1);
   }

   @Override
   public boolean RCOORCCHCORROOCRICIICHHOIOROOI(Class<? extends Annotation>[] var1) {
      if (this.IIIIRIOHHCIHCRRIIIHOCCHICIROII != null) {
         int var2 = 0;

         for (int var3 = var1.length; var2 < var3; var2++) {
            if (this.IIIIRIOHHCIHCRRIIIHOCCHICIROII.containsKey(var1[var2])) {
               return true;
            }
         }
      }

      return false;
   }

   public Iterable<Annotation> IRRHICOIHIOOROOCHOHOIIOOOIRCHH() {
      return (Iterable<Annotation>)(this.IIIIRIOHHCIHCRRIIIHOCCHICIROII != null && this.IIIIRIOHHCIHCRRIIIHOCCHICIROII.size() != 0
         ? this.IIIIRIOHHCIHCRRIIIHOCCHICIROII.values()
         : Collections.emptyList());
   }

   public static OHOICORIHCIHIRCCHHCIRHIIICOOIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOICORIHCIHIRCCHHCIRHIIICOOIH var0, OHOICORIHCIHIRCCHHCIRHIIICOOIH var1) {
      if (var0 == null || var0.IIIIRIOHHCIHCRRIIIHOCCHICIROII == null || var0.IIIIRIOHHCIHCRRIIIHOCCHICIROII.isEmpty()) {
         return var1;
      } else if (var1 != null && var1.IIIIRIOHHCIHCRRIIIHOCCHICIROII != null && !var1.IIIIRIOHHCIHCRRIIIHOCCHICIROII.isEmpty()) {
         HashMap var2 = new HashMap();

         for (Annotation var4 : var1.IIIIRIOHHCIHCRRIIIHOCCHICIROII.values()) {
            var2.put(var4.annotationType(), var4);
         }

         for (Annotation var6 : var0.IIIIRIOHHCIHCRRIIIHOCCHICIROII.values()) {
            var2.put(var6.annotationType(), var6);
         }

         return new OHOICORIHCIHIRCCHHCIRHIIICOOIH(var2);
      } else {
         return var0;
      }
   }

   @Override
   public int size() {
      return this.IIIIRIOHHCIHCRRIIIHOCCHICIROII == null ? 0 : this.IIIIRIOHHCIHCRRIIIHOCCHICIROII.size();
   }

   public boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(Annotation var1) {
      if (this.IIIIRIOHHCIHCRRIIIHOCCHICIROII != null && this.IIIIRIOHHCIHCRRIIIHOCCHICIROII.containsKey(var1.annotationType())) {
         return false;
      } else {
         this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
         return true;
      }
   }

   public boolean RCOORCCHCORROOCRICIICHHOIOROOI(Annotation var1) {
      return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
   }

   @Override
   public String toString() {
      return this.IIIIRIOHHCIHCRRIIIHOCCHICIROII == null ? "[null]" : this.IIIIRIOHHCIHCRRIIIHOCCHICIROII.toString();
   }

   protected final boolean RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(Annotation var1) {
      if (this.IIIIRIOHHCIHCRRIIIHOCCHICIROII == null) {
         this.IIIIRIOHHCIHCRRIIIHOCCHICIROII = new HashMap<>();
      }

      Annotation var2 = this.IIIIRIOHHCIHCRRIIIHOCCHICIROII.put(var1.annotationType(), var1);
      return var2 == null || !var2.equals(var1);
   }
}
