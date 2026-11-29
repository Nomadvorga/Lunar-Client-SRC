package com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import lombok.Generated;
import org.cadixdev.bombe.type.ObjectType;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.model.Mapping;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.util.Annotations;

@IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements ORHIICHHOORORCHROCCICIIICCRHHI {
   private static final Map<String, Boolean> CRCROIHOIOHRCCRIRRRCORIROOHOHO = new ConcurrentHashMap<>();
   private static Runnable ICRCORHHOHROICORIRCICIOOOIHORR;
   @Nullable
   private final MappingSet HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC;
   @Nullable
   private final MappingSet CHCOOHHCHOORHRCRROCOIOCCHOROOI;
   protected final int IOIOIOIROROORICCCCOICIIHCCHIRO;

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(@Nullable MappingSet var1, @Nullable MappingSet var2, int var3) {
      this.HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC = var1;
      this.CHCOOHHCHOORHRCRROCOIOCCHOROOI = var2;
      this.IOIOIOIROROORICCCCOICIIHCCHIRO = var3;
   }

   public boolean HHHHOHROIIRHIHCRCRICCHHRCIHIIH(String var1) {
      return true;
   }

   public abstract boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(AnnotationNode var1);

   protected abstract boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(FieldInsnNode var1);

   protected abstract boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(MethodInsnNode var1);

   @Override
   public void ORHIICHHOORORCHROCCICIIICCRHHI(ClassNode var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      if (this.HHHHOHROIIRHIHCRCRICCHHRCIHIIH(var1.name)) {
         CRRCORCHIOCRROCCCHRORCOORCCRCI var3 = var2.CIICOCHROOOORCCICIOIOHIOCCROHR();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.methods, var3);
         this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1.fields, var3);
         com.moonsworth.lunar.ichor.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(var1, var2);
      }
   }

   @Override
   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassNode var1, CRRCORCHIOCRROCCCHRORCOORCCRCI var2) {
      AnnotationNode var3 = Annotations.getVisible(var1, com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class);
      if (var3 != null) {
         var1.visibleAnnotations.remove(var3);
         boolean var4 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var3);
         if (!var4) {
            return false;
         }
      }

      AnnotationNode var8 = Annotations.getInvisible(var1, RCOORCCHCORROOCRICIICHHOIOROOI.class);
      if (var8 != null) {
         var1.invisibleAnnotations.remove(var8);
         AnnotationNode var5 = Annotations.getValue(var8, "available");
         if (var5 != null && !this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5)) {
            return true;
         } else {
            List var6 = Annotations.getValue(var8, "present", Collections.emptyList());
            List var7 = Annotations.getValue(var8, "absent", Collections.emptyList());
            return var6.stream().allMatch(var2::hasModule) && var7.stream().noneMatch(var2::hasModule);
         }
      } else {
         return true;
      }
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(List<MethodNode> var1, CRRCORCHIOCRROCCCHRORCOORCCRCI var2) {
      var1.removeIf(var2x -> {
         AnnotationNode var3 = Annotations.getInvisible(var2x, RCOORCCHCORROOCRICIICHHOIOROOI.class);
         if (var3 != null) {
            var2x.invisibleAnnotations.remove(var3);
            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var2);
         } else {
            return false;
         }
      });
   }

   private void OROIHROHIRIOOOCCICOOOICHRCOCHI(List<FieldNode> var1, CRRCORCHIOCRROCCCHRORCOORCCRCI var2) {
      var1.removeIf(var2x -> {
         AnnotationNode var3 = Annotations.getInvisible(var2x, RCOORCCHCORROOCRICIICHHOIOROOI.class);
         if (var3 != null) {
            var2x.invisibleAnnotations.remove(var3);
            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var2);
         } else {
            return false;
         }
      });
   }

   private boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(AnnotationNode var1, CRRCORCHIOCRROCCCHRORCOORCCRCI var2) {
      AnnotationNode var3 = Annotations.getValue(var1, "available");
      if (var3 != null && !this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var3)) {
         return false;
      } else {
         List var4 = Annotations.getValue(var1, "present", Collections.emptyList());
         List var5 = Annotations.getValue(var1, "absent", Collections.emptyList());
         return !var4.stream().allMatch(var2::hasModule) || !var5.stream().noneMatch(var2::hasModule);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   public void RORCHCRHRCIRHCHROIRCOCCICRHOIR(ClassNode var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      var1.fields.removeIf(this::RHCIRCIHHHIORORHORCHCOIHCRHRHR);
      var1.methods.removeIf(this::RHCIRCIHHHIORORHORCHCOIHCRHRHR);
      var1.innerClasses.removeIf(var1x -> !var2.hasClass(var1x.name));
      var1.methods.forEach(var2x -> this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2x, var2));
      var1.methods.forEach(var2x -> this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2x, var2));
      this.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1);
   }

   @RORCHCRHRCIRHCHROIRCOCCICRHOIR(
      CCOIOOIIIIHCHRRIORCOCRIRIIIHHC = true,
      ROCRCIIHIHROORORRICROOHRCCCOHR = true,
      COHRICHOCHROIRCORCHOORIHRIIORC = true,
      OCCHORIHRRHIIHRCIIICCCIHRRCHIR = true,
      HCCICHHROICCIHRRIHICCHORRCHIII = false
   )
   public com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI IROORICIORORHHCIRCHOCRHIOOCHHR(
      com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      if (this.HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC == null) {
         return null;
      } else {
         MappingSet var2 = this.HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC;
         if (this.CHCOOHHCHOORHRCRROCOIOCCHOROOI != null) {
            var2 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC, this.CHCOOHHCHOORHRCRROCOIOCCHOROOI);
         }

         return new com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var2, var0 -> !var0.startsWith("com/moonsworth/lunar/bridge/")
         );
      }
   }

   protected MappingSet RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, MappingSet var2, MappingSet var3) {
      return var2.merge(var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   public void IHCOHCICCORIIRCIRIORIICICHOIRC(ClassNode var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1);
      var1.methods.forEach(var2x -> this.ORHIICHHOORORCHROCCICIIICCRHHI(var2x, var2));
      byte[] var3 = var2.RCHRRRCHHRCHHIICHHCOHICCOIIOIH().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1, true);
      ClassNode var4 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var3, 0);
      com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4);
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, ClassNode var2) {
      if (this.HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC != null) {
         boolean var4 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRORHCOICCROICICCIOHROHOCIROOR(var2);
         String var3;
         if (var2.superName.startsWith("java/")) {
            var3 = var2.superName;
         } else {
            var3 = this.remapClassName(var2.superName);
            ClassNode var5 = var1.getAsNode(var3);
            if (var5 == null) {
               var2.superName = "java/lang/Object";
               return;
            }

            boolean var6 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRORHCOICCROICICCIOHROHOCIROOR(var5);
            if (!var4 && var6) {
               var2.superName = "java/lang/Object";
               var2.interfaces.add(var5.name);
            }
         }

         HashSet var7 = new HashSet();
         var2.interfaces.removeIf(var3x -> {
            String var4x = this.remapClassName(var3x);
            ClassNode var5x = var1.getAsNode(var4x);
            if (var5x == null) {
               return true;
            } else if (!com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRORHCOICCROICICCIOHROHOCIROOR(var5x)) {
               var7.add(var4x);
               return true;
            } else {
               return false;
            }
         });
         switch (var7.size()) {
            case 1:
               String var8 = (String)var7.iterator().next();
               if (var4) {
                  throw new LinkageError("Class %s is an interface but needs to extend %s, which is a class!".formatted(var2.name, var8));
               } else if (!"java/lang/Object".equals(var3)) {
                  throw new LinkageError("Class %s needs to extend %s, but already extends %s!".formatted(var2.name, var8, var3));
               } else {
                  var2.superName = var8;
               }
            case 0:
               this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var3);
               return;
            default:
               throw new LinkageError("Class %s needs to extend all of %s. It currently extends %s.".formatted(var2.name, var7, var3));
         }
      }
   }

   private void CIHOHRHCCIIHROIICOIICCHCHRHHOH(ClassNode var1, String var2) {
      if (com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var1)) {
         for (MethodNode var4 : var1.methods) {
            if (var4.name.equals("<init>")) {
               for (AbstractInsnNode var6 : var4.instructions) {
                  if (var6 instanceof MethodInsnNode) {
                     MethodInsnNode var7 = (MethodInsnNode)var6;
                     if (var7.owner.equals(var2) && var7.name.equals("<init>")) {
                        var7.owner = var1.superName;
                     }
                  }
               }
            }
         }
      }
   }

   private boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1) {
      AnnotationNode var2 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         var1, com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class
      );
      if (var2 != null && !this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2)) {
         return true;
      } else {
         AnnotationNode var3 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var1, com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.class
         );
         return var3 != null;
      }
   }

   private void HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(ClassNode var1) {
      AnnotationNode var2 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         var1, com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.class
      );
      if (var2 != null) {
         List var3 = var2.values;
         List var4 = null;

         for (byte var5 = 0; var5 < var3.size(); var5 += 2) {
            String var6 = var3.get(var5).toString();
            Object var7 = var3.get(var5 + 1);
            if ("value".equals(var6) && var7 instanceof List) {
               var4 = (List)var7;
            }
         }

         if (var4 == null) {
            throw new RuntimeException(
               "Invalid @DynamicImplements annotation attached to "
                  + var1.name
                  + ": Missing \"value\", make sure your declaration is of the form @DynamicImplements({@Interface(...), ...})"
            );
         } else {
            for (AnnotationNode var14 : var4) {
               boolean var15 = false;
               boolean var8 = false;
               String var9 = null;

               for (byte var10 = 0; var10 < var14.values.size(); var10 += 2) {
                  String var11 = var14.values.get(var10).toString();
                  Object var12 = var14.values.get(var10 + 1);
                  if ("value".equals(var11)) {
                     var9 = ((Type)var12).getClassName();
                  } else if ("available".equals(var11)) {
                     var15 = true;
                     var8 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI((AnnotationNode)var12);
                  }
               }

               if (var9 == null || !var15) {
                  String var16 = "";
                  if (var9 == null) {
                     var16 = "@Interface.value";
                  }

                  if (!var15) {
                     if (var16.isEmpty()) {
                        var16 = "@Interface.available";
                     } else {
                        var16 = var16 + "and @Interface.available";
                     }
                  }

                  throw new RuntimeException(
                     "Invalid @DynamicImplements annotation attached to "
                        + var1.name
                        + ": Missing "
                        + var16
                        + ", make sure your declaration is of the form: @DynamicImplements({@Interface(value = Itf.class, available = @Available(...)), ...})"
                  );
               }

               if (var8) {
                  var1.interfaces.add(var9);
               }
            }
         }
      }
   }

   private void OROIHROHIRIOOOCCICOOOICHRCOCHI(MethodNode var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      CRRCORCHIOCRROCCCHRORCOORCCRCI var3 = var2.CIICOCHROOOORCCICIOIOHIOCCROHR();
      ListIterator var4 = var1.instructions.iterator();

      while (var4.hasNext()) {
         AbstractInsnNode var5 = (AbstractInsnNode)var4.next();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4, var5);
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4, var5, var3);
      }
   }

   private void ORHIICHHOORORCHROCCICIIICCRHHI(MethodNode var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      for (AbstractInsnNode var4 : var1.instructions) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var2);
      }
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(MethodNode var1, ListIterator<AbstractInsnNode> var2, AbstractInsnNode var3) {
      if (var3 instanceof FieldInsnNode var4 && this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4)) {
         AbstractInsnNode var5 = var4.getNext();
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var5, this.IOIOIOIROROORICCCCOICIIHCCHIRO);
      }
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(MethodNode var1, ListIterator<AbstractInsnNode> var2, AbstractInsnNode var3, CRRCORCHIOCRROCCCHRORCOORCCRCI var4) {
      if (var3 instanceof MethodInsnNode var5 && this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5)) {
         AbstractInsnNode var6 = var5.getPrevious();
         String var7 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var6);
         if (var7 != null) {
            if (var5.getNext() instanceof JumpInsnNode var9) {
               if (this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var9, var4.hasModule(var7) ? 1 : 0)) {
                  var2.previous();
                  var2.remove();
               } else {
                  var2.previous();
               }
            } else {
               var2.remove();
               var2.previous();
               var2.remove();
               var2.add(new InsnNode(var4.hasModule(var7) ? 4 : 3));
            }
         }
      }
   }

   private boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(MethodNode var1, ListIterator<AbstractInsnNode> var2, AbstractInsnNode var3, int var4) {
      Integer var5 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(var3);
      JumpInsnNode var6 = null;
      if (var5 == null && var3 instanceof JumpInsnNode var7) {
         var6 = var7;
         var5 = 0;
      } else if (var5 != null && var3.getNext() instanceof JumpInsnNode var8) {
         var6 = var8;
      }

      if (var6 != null) {
         int var10 = var6.getOpcode();
         if (var5 == 0 ? var10 >= 153 && var10 <= 158 : var10 >= 159 && var10 <= 164) {
            boolean var11 = this.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(var4, var5, var10);
            if (var11) {
               var6.setOpcode(167);
            } else {
               var1.instructions.remove(var6);
            }

            var2.remove();
            if (var5 != 0) {
               var2.next();
               var2.remove();
            } else {
               var2.previous();
            }

            return true;
         }
      }

      return false;
   }

   private boolean HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(int var1, int var2, int var3) {
      return switch (var3) {
         case 153, 159 -> var1 == var2;
         case 154, 160 -> var1 != var2;
         case 155, 161 -> var1 < var2;
         case 156, 162 -> var1 >= var2;
         case 157, 163 -> var1 > var2;
         case 158, 164 -> var1 <= var2;
         default -> throw new UnsupportedOperationException("Cannot evaluate comparison using opcode " + var3);
      };
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(AbstractInsnNode var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      if (this.HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC != null) {
         if (var1 instanceof MethodInsnNode var3) {
            int var4 = var1.getOpcode();
            if (var3.owner.startsWith("java/")) {
               return;
            }

            if (this.HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC.deobfuscate(org.cadixdev.bombe.type.Type.of("L" + var3.owner + ";")) instanceof ObjectType var6) {
               String var7 = var6.getClassName();
               boolean var8 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var2);
               if (var4 == 182 && var8) {
                  var3.setOpcode(185);
               } else if (var4 == 185 && !var8) {
                  var3.setOpcode(182);
               }

               var3.itf = var8;
            }
         }
      }
   }

   private boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      return CRCROIHOIOHRCCRIRRRCORIROOHOHO.computeIfAbsent(var1, var2x -> {
         ClassNode var3 = var2.getAsNode(this.remapClassName(var2x), 1);
         return var3 != null && com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRORHCOICCROICICCIOHROHOCIROOR(var3);
      });
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(MethodNode var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      if (var1.localVariables != null) {
         var1.localVariables.removeIf(var2x -> {
            Type var3 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(Type.getType(var2x.desc));
            return var3 != null && !var2.hasClass(var3.getInternalName());
         });
      }
   }

   private Type RHCIRCIHHHIORORHORCHCOIHCRHRHR(Type var1) {
      return switch (var1.getSort()) {
         case 9 -> this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.getElementType());
         case 10 -> var1;
         default -> null;
      };
   }

   protected String remapClassName(String var1) {
      String var2 = this.HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC == null
         ? var1
         : this.HOCCIOHRCIHCHIHOHCHIOIRRIHOIRC.getClassMapping(var1).map(Mapping::getFullDeobfuscatedName).orElse(var1);
      return this.CHCOOHHCHOORHRCRROCOIOCCHOROOI == null
         ? var2
         : this.CHCOOHHCHOORHRCRROCOIOCCHOROOI.getClassMapping(var2).map(Mapping::getFullDeobfuscatedName).orElse(var2);
   }

   public static void IHCCIOIRCRIOHCICCCCIHOHHOOIIRO() {
      if (ICRCORHHOHROICORIRCICIOOOIHORR != null) {
         ICRCORHHOHROICORIRCICIOOOIHORR.run();
      }
   }

   @Generated
   public static void ICIRHCHCHORORCROCRHROHHCHHOCHR(Runnable var0) {
      ICRCORHHOHROICORIRCICIOOOIHORR = var0;
   }
}
