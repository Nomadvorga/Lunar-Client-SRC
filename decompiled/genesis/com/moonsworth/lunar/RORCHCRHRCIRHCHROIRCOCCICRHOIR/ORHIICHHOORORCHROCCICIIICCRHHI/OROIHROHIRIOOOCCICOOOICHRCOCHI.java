package com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.tree.AnnotationNode;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      AnnotationNode var0, com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, boolean var2
   ) {
      List var3 = var0.values;
      com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = null;
      com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = null;
      ArrayList var6 = null;
      boolean var7 = false;

      for (byte var8 = 0; var8 < var3.size(); var8 += 2) {
         String var9 = var3.get(var8).toString();
         Object var10 = var3.get(var8 + 1);
         switch (var9) {
            case "max":
               Integer var21 = (Integer)var10;
               if (var21 != -1) {
                  var5 = com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRCRIRCOCHCICHIOIRHHHRCORCOCCH(var21).orElse(null);
               }
               break;
            case "min":
               Integer var20 = (Integer)var10;
               if (var20 != -1) {
                  var4 = com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRCRIRCOCHCICHIOIRHHHRCORCOCCH(var20).orElse(null);
               }
               break;
            case "value":
               if (!(var10 instanceof List var13)) {
                  break;
               }

               var6 = new ArrayList(var3.size());

               for (Object var15 : var13) {
                  if (var15 instanceof Integer var16) {
                     com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRCRIRCOCHCICHIOIRHHHRCORCOCCH(var16)
                        .ifPresent(var6::add);
                  } else if (var15 instanceof String var17) {
                     com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ICIIIOCRORRCCHICCICOIIOHHHIIHR(var17)
                        .ifPresent(var6::add);
                  }
               }
               break;
            case "inverted":
               var7 = (Boolean)var10;
               break;
            case "onReturn":
               if ((Boolean)var10) {
                  return true;
               }
               break;
            case "devOnly":
               if ((Boolean)var10 && var2) {
                  return false;
               }
         }
      }

      if (var6 != null) {
         return var7 != var6.contains(var1);
      } else if (var7) {
         boolean var19 = false;
         if (var4 != null) {
            var19 |= var1.RROHRHCCHOHRRRCIOHHIICIRHRICCC(var4);
         }

         if (var5 != null) {
            var19 |= var1.CRORHCOICCROICICCIOHROHOCIROOR(var5);
         }

         return var19;
      } else {
         boolean var18 = true;
         if (var4 != null) {
            var18 &= var1.HORHHICRICRIRORRRICCCOOHOHHIHI(var4);
         }

         if (var5 != null) {
            var18 &= var5.HORHHICRICRIRORRRICCCOOHOHHIHI(var1);
         }

         return var18;
      }
   }
}
