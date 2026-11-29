package com.moonsworth.lunar.ichor.util;

import java.util.Arrays;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.MethodRemapper;
import org.objectweb.asm.commons.Remapper;

public class HRHRHOIHHCROROIOIRHOCRRIROCIRH extends ClassRemapper {
   private String className;

   public HRHRHOIHHCROROIOIRHOCRRIROCIRH(ClassVisitor var1, Remapper var2) {
      super(var1, var2);
   }

   @Override
   public void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      super.visit(var1, var2, var3, var4, var5, var6);
      this.className = var3;
   }

   @Override
   public MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      String var6 = this.remapper.mapMethodDesc(var3);
      MethodVisitor var7 = super.visitMethod(
         var1,
         this.remapper.mapMethodName(this.className, var2, var3),
         var6,
         this.remapper.mapSignature(var4, false),
         var5 == null ? null : this.remapper.mapTypes(var5)
      );
      return new HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var7, this.remapper);
   }

   public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends MethodRemapper {
      private final String CHICCOORIHICOHIHIRRCIOOOOCRCHH;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var2, MethodVisitor var3, Remapper var4) {
         super(var3, var4);
         this.CHICCOORIHICOHIHIRRCIOOOOCRCHH = var2;
      }

      @Override
      public void visitFrame(int var1, int var2, Object[] var3, int var4, Object[] var5) {
         super.visitFrame(var1, var2, this.remapFrameTypes(var2, var3), var4, this.remapFrameTypes(var4, var5));
      }

      private Object[] remapFrameTypes(int var1, Object[] var2) {
         if (var2 == null) {
            return null;
         } else {
            Object[] var3 = null;
            boolean var4 = false;

            for (int var5 = 0; var5 < var1; var5++) {
               Object var7 = var2[var5];
               if (var7 instanceof String) {
                  String var6 = (String)var7;
                  if (var3 == null) {
                     var3 = new Object[var1];
                     System.arraycopy(var2, 0, var3, 0, var1);
                  }

                  var7 = this.remapper.mapType(var6);
                  if ((var6 + var7).contains("dcl")) {
                     var4 = true;
                  }

                  var3[var5] = var7;
               }
            }

            if (var4) {
               String var8 = HRHRHOIHHCROROIOIRHOCRRIROCIRH.this.className;
               System.out.println("PatchedMethodRemapper.remapFrameTypes: " + var8 + "#" + this.CHICCOORIHICOHIHIRRCIOOOOCRCHH);
               System.out.println("frameTypes = " + Arrays.toString(var2));
               System.out.println("remappedFrameTypes = " + Arrays.toString(var3));
            }

            return var3 == null ? var2 : var3;
         }
      }
   }
}
