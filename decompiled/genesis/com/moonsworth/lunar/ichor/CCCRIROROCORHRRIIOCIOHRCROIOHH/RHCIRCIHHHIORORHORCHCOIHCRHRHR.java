package com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import java.util.List;
import lombok.Generated;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.Handle;
import org.objectweb.asm.commons.ModuleHashesAttribute;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InnerClassNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ModuleExportNode;
import org.objectweb.asm.tree.ModuleNode;
import org.objectweb.asm.tree.ModuleOpenNode;
import org.objectweb.asm.tree.ModuleProvideNode;
import org.objectweb.asm.tree.ModuleRequireNode;
import org.objectweb.asm.tree.MultiANewArrayInsnNode;
import org.objectweb.asm.tree.RecordComponentNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.TypeInsnNode;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private static final boolean RORHROOIOOIOHCCRICRICIHHCCIOCO = false;
   protected final ClassNode ROIRHCICOCHOOCOOCCRROHIORRCHRR;
   protected final Remapper RORORRCOCCOHHCCRCIIOCCHRCHCHHI;

   public static ClassNode RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI var0, ClassNode var1, Remapper var2) {
      long var3 = System.currentTimeMillis();
      new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2).run();
      long var5 = System.currentTimeMillis() - var3;
      if (com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.HRHHIOHICCHOHHORROOCIRHIHIHOOC) {
         var0.CRRCCHCRHORCCOOHOOHICIHRHHIOOH().HROHHOOHHHHIOIOHHROCIRHROROICC.compute(var1.name, (var2x, var3x) -> var3x == null ? var5 : var3x + var5);
      }

      return var1;
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassNode var0, MethodNode var1, Remapper var2) {
      com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, var2
      );
      var3.new ORHIICHHOORORCHROCCICIIICCRHHI(var1).run();
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassNode var0, Remapper var1) {
      new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1).run();
   }

   public void run() {
      this.RRCCHHRCIHRIHOHRHIICHORCCRCOII();
      this.OOOCHOOOCIICHRRHOICCCHROICOOCH();
      this.HRICCIHOCIHRCCCCIHIRIICHCORHOI();
      this.HROOIOCOOIOCIOCRCRIRCIIOIOROIO();
      this.CRORHHIOHHROCOIIORIHOHRRCHHCCC();
      this.ROCHHOHRIIOIRHOOROCOIHRHIRCCRC();
      this.HHROOROHRCCICIHCHICHIHRRHCHIRH();
      this.OHRIHICRIORIRCIORRROHOCCICRCHH();
      this.RIOIRICORRHICRHOORCOOIOHCCOICH();
      this.remap();
   }

   protected void remap() {
      this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.name = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.name);
      this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.signature = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapSignature(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.signature, false);
      this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.superName = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.superName);
      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.interfaces != null) {
         for (int var1 = 0; var1 < this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.interfaces.size(); var1++) {
            this.ROIRHCICOCHOOCOOCCRROHIORRCHRR
               .interfaces
               .set(var1, this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.interfaces.get(var1)));
         }
      }

      this.CCCRIROROCORHRRIIOCIOHRCROIOHH(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.visibleAnnotations, this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.invisibleAnnotations);
      this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.visibleTypeAnnotations, this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.invisibleTypeAnnotations
      );
   }

   protected void RRCCHHRCIHRIHOHRHIICHORCCRCOII() {
      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.module != null) {
         new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.module).run();
      }
   }

   protected void OOOCHOOOCIICHRRHOICCCHROICOOCH() {
      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.attrs != null) {
         for (Attribute var2 : this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.attrs) {
            if (var2 instanceof ModuleHashesAttribute) {
               ModuleHashesAttribute var3 = (ModuleHashesAttribute)var2;
               List var4 = var3.modules;

               for (int var5 = 0; var5 < var4.size(); var5++) {
                  var4.set(var5, this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapModuleName((String)var4.get(var5)));
               }
            }
         }
      }
   }

   protected void HRICCIHOCIHRCCCCIHIRIICHCORHOI() {
      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.recordComponents != null) {
         for (RecordComponentNode var2 : this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.recordComponents) {
            new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2).run();
         }
      }
   }

   protected void HROOIOCOOIOCIOCRCRIRCIIOIOROIO() {
      for (FieldNode var2 : this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.fields) {
         new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2).run();
      }
   }

   protected void CRORHHIOHHROCOIIORIHOHRRCHHCCC() {
      for (MethodNode var2 : this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.methods) {
         new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2).run();
      }
   }

   protected void ROCHHOHRIIOIRHOOROCOIHRHIRCCRC() {
      for (int var1 = 0; var1 < this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.innerClasses.size(); var1++) {
         InnerClassNode var2 = this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.innerClasses.get(var1);
         String var3 = var2.name;
         String var4 = var2.outerName;
         String var5 = var2.innerName;
         var2.name = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var3);
         if (var4 != null) {
            var2.outerName = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var4);
         }

         if (var5 != null) {
            var2.innerName = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapInnerClassName(var3, var4, var5);
         }
      }
   }

   protected void HHROOROHRCCICIHCHICHIHRRHCHIRH() {
      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerClass != null) {
         this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerClass = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerClass);
      }

      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerMethod != null) {
         this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerMethod = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapMethodName(
               this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerClass,
               this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerMethod,
               this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerMethodDesc
            );
      }

      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerMethodDesc != null) {
         this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerMethodDesc = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapMethodDesc(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.outerMethodDesc);
      }
   }

   protected void OHRIHICRIORIRCIORRROHOCCICRCHH() {
      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.nestHostClass != null) {
         this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.nestHostClass = this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.nestHostClass);
      }

      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.nestMembers != null) {
         for (int var1 = 0; var1 < this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.nestMembers.size(); var1++) {
            this.ROIRHCICOCHOOCOOCCRROHIORRCHRR
               .nestMembers
               .set(var1, this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.nestMembers.get(var1)));
         }
      }
   }

   protected void RIOIRICORRHICRHOORCOOIOHCCOICH() {
      if (this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.permittedSubclasses != null) {
         for (int var1 = 0; var1 < this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.permittedSubclasses.size(); var1++) {
            this.ROIRHCICOCHOOCOOCCRROHIORRCHRR
               .permittedSubclasses
               .set(var1, this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.permittedSubclasses.get(var1)));
         }
      }
   }

   protected <T extends AnnotationNode> void CCCRIROROCORHRRIIOCIOHRCROIOHH(List<T> var1, List<T> var2) {
      if (var1 != null) {
         for (AnnotationNode var4 : var1) {
            new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4).run();
         }
      }

      if (var2 != null) {
         for (AnnotationNode var6 : var2) {
            new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6).run();
         }
      }
   }

   @Generated
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassNode var1, Remapper var2) {
      this.ROIRHCICOCHOOCOOCCRROHIORRCHRR = var1;
      this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI = var2;
   }

   public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
      protected final RecordComponentNode ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC;

      public void run() {
         this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.name = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapRecordComponentName(
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.name,
               this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.name,
               this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.descriptor
            );
         this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.descriptor = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapDesc(this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.descriptor);
         this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.signature = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapSignature(this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.signature, true);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.visibleAnnotations, this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.invisibleAnnotations
         );
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.visibleTypeAnnotations, this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC.invisibleTypeAnnotations
         );
      }

      @Generated
      public CCCRIROROCORHRRIIOCIOHRCROIOHH(RecordComponentNode var2) {
         this.ICCIRHIHCIHHIRIHCOIHCOIOHOCOOC = var2;
      }
   }

   public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
      protected final ModuleNode RHCHROOOICCHOORCCCCIHRHICIRHRR;

      public void run() {
         this.RHCHROOOICCHOORCCCCIHRHICIRHRR.name = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapModuleName(this.RHCHROOOICCHOORCCCCIHRHICIRHRR.name);
         this.RHCHROOOICCHOORCCCCIHRHICIRHRR.mainClass = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapType(this.RHCHROOOICCHOORCCCCIHRHICIRHRR.mainClass);
         if (this.RHCHROOOICCHOORCCCCIHRHICIRHRR.packages != null) {
            for (int var1 = 0; var1 < this.RHCHROOOICCHOORCCCCIHRHICIRHRR.packages.size(); var1++) {
               this.RHCHROOOICCHOORCCCCIHRHICIRHRR
                  .packages
                  .set(
                     var1,
                     RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapPackageName(this.RHCHROOOICCHOORCCCCIHRHICIRHRR.packages.get(var1))
                  );
            }
         }

         if (this.RHCHROOOICCHOORCCCCIHRHICIRHRR.requires != null) {
            for (ModuleRequireNode var2 : this.RHCHROOOICCHOORCCCCIHRHICIRHRR.requires) {
               var2.module = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapModuleName(var2.module);
            }
         }

         if (this.RHCHROOOICCHOORCCCCIHRHICIRHRR.exports != null) {
            for (ModuleExportNode var9 : this.RHCHROOOICCHOORCCCCIHRHICIRHRR.exports) {
               var9.packaze = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapPackageName(var9.packaze);

               for (int var3 = 0; var3 < var9.modules.size(); var3++) {
                  var9.modules.set(var3, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapModuleName(var9.modules.get(var3)));
               }
            }
         }

         if (this.RHCHROOOICCHOORCCCCIHRHICIRHRR.opens != null) {
            for (ModuleOpenNode var10 : this.RHCHROOOICCHOORCCCCIHRHICIRHRR.opens) {
               var10.packaze = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapPackageName(var10.packaze);

               for (int var12 = 0; var12 < var10.modules.size(); var12++) {
                  var10.modules.set(var12, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapModuleName(var10.modules.get(var12)));
               }
            }
         }

         if (this.RHCHROOOICCHOORCCCCIHRHICIRHRR.uses != null) {
            for (int var7 = 0; var7 < this.RHCHROOOICCHOORCCCCIHRHICIRHRR.uses.size(); var7++) {
               this.RHCHROOOICCHOORCCCCIHRHICIRHRR
                  .uses
                  .set(var7, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(this.RHCHROOOICCHOORCCCCIHRHICIRHRR.uses.get(var7)));
            }
         }

         if (this.RHCHROOOICCHOORCCCCIHRHICIRHRR.provides != null) {
            for (ModuleProvideNode var11 : this.RHCHROOOICCHOORCCCCIHRHICIRHRR.provides) {
               var11.service = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var11.service);

               for (int var13 = 0; var13 < var11.providers.size(); var13++) {
                  var11.providers.set(var13, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var11.providers.get(var13)));
               }
            }
         }
      }

      @Generated
      public CIHOHRHCCIIHROIICOIICCHCHRHHOH(ModuleNode var2) {
         this.RHCHROOOICCHOORCCCCIHRHICIRHRR = var2;
      }
   }

   public class ORHIICHHOORORCHROCCICIIICCRHHI {
      protected final MethodNode RCIRHOOIHOIRIICHRORHRCCIIIIHCR;

      public void run() {
         this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.name = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapMethodName(
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.name,
               this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.name,
               this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.desc
            );
         this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.desc = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapMethodDesc(this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.desc);

         try {
            this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.signature = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
               .mapSignature(this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.signature, false);
         } catch (Exception var3) {
         }

         if (this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.exceptions != null) {
            for (int var1 = 0; var1 < this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.exceptions.size(); var1++) {
               this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR
                  .exceptions
                  .set(
                     var1, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.exceptions.get(var1))
                  );
            }
         }

         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.visibleAnnotations, this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.invisibleAnnotations
         );
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.visibleTypeAnnotations, this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.invisibleTypeAnnotations
         );
         if (this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.visibleParameterAnnotations != null) {
            for (int var4 = 0; var4 < this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.visibleParameterAnnotations.length; var4++) {
               List var2 = this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.visibleParameterAnnotations[var4];
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2, null);
            }
         }

         if (this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.instructions != null) {
            AbstractInsnNode var5 = this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.instructions.getFirst();

            for (AbstractInsnNode var8 = this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.instructions.getLast(); var5 != null; var5 = var5.getNext()) {
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5);
               if (var5 == var8) {
                  break;
               }
            }
         }

         if (this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.tryCatchBlocks != null) {
            for (int var6 = 0; var6 < this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.tryCatchBlocks.size(); var6++) {
               TryCatchBlockNode var9 = this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.tryCatchBlocks.get(var6);
               var9.type = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var9.type);
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var9.visibleTypeAnnotations, var9.invisibleTypeAnnotations);
            }
         }

         if (this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.localVariables != null) {
            for (int var7 = 0; var7 < this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.localVariables.size(); var7++) {
               LocalVariableNode var10 = this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.localVariables.get(var7);
               var10.desc = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapDesc(var10.desc);
               var10.signature = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapSignature(var10.signature, true);
            }
         }

         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.visibleLocalVariableAnnotations, this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR.invisibleLocalVariableAnnotations
         );
      }

      protected void RHCIRCIHHHIORORHORCHCOIHCRHRHR(AbstractInsnNode var1) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1.visibleTypeAnnotations, var1.invisibleTypeAnnotations);
         if (var1 instanceof FrameNode var2) {
            if (var2.local != null) {
               for (int var9 = 0; var9 < var2.local.size(); var9++) {
                  if (var2.local.get(var9) instanceof String var11) {
                     var2.local.set(var9, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var11));
                  }
               }
            }

            if (var2.stack != null) {
               for (int var12 = 0; var12 < var2.stack.size(); var12++) {
                  if (var2.stack.get(var12) instanceof String var17) {
                     var2.stack.set(var12, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var17));
                  }
               }
            }
         } else if (var1 instanceof FieldInsnNode var3) {
            String var13 = var3.owner;
            var3.owner = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var13);
            var3.name = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapFieldName(var13, var3.name, var3.desc);
            var3.desc = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapDesc(var3.desc);
         } else if (var1 instanceof MethodInsnNode var4) {
            String var14 = var4.owner;
            var4.owner = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var14);
            var4.name = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapMethodName(var14, var4.name, var4.desc);
            var4.desc = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapDesc(var4.desc);
         } else if (var1 instanceof InvokeDynamicInsnNode var5) {
            var5.name = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
               .mapInvokeDynamicMethodName(var5.name, var5.desc, var5.bsm, var5.bsmArgs);
            var5.desc = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapDesc(var5.desc);
            var5.bsm = (Handle)RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapValue(var5.bsm);
            if (var5.bsmArgs != null) {
               for (int var15 = 0; var15 < var5.bsmArgs.length; var15++) {
                  var5.bsmArgs[var15] = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapValue(var5.bsmArgs[var15]);
               }
            }
         } else if (var1 instanceof TypeInsnNode var6) {
            var6.desc = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var6.desc);
         } else if (var1 instanceof LdcInsnNode var7) {
            var7.cst = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapValue(var7.cst);
         } else if (var1 instanceof MultiANewArrayInsnNode var8) {
            var8.desc = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapDesc(var8.desc);
         }
      }

      @Generated
      public ORHIICHHOORORCHROCCICIIICCRHHI(MethodNode var2) {
         this.RCIRHOOIHOIRIICHRORHRCCIIIIHCR = var2;
      }
   }

   public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      protected final FieldNode RCCRICCCRCCROCCIIHROHHIORICCOH;

      public void run() {
         this.RCCRICCCRCCROCCIIHROHHIORICCOH.name = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapFieldName(
               RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.ROIRHCICOCHOOCOOCCRROHIORRCHRR.name,
               this.RCCRICCCRCCROCCIIHROHHIORICCOH.name,
               this.RCCRICCCRCCROCCIIHROHHIORICCOH.desc
            );
         this.RCCRICCCRCCROCCIIHROHHIORICCOH.desc = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapDesc(this.RCCRICCCRCCROCCIIHROHHIORICCOH.desc);
         this.RCCRICCCRCCROCCIIHROHHIORICCOH.signature = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapSignature(this.RCCRICCCRCCROCCIIHROHHIORICCOH.signature, true);
         if (this.RCCRICCCRCCROCCIIHROHHIORICCOH.value != null) {
            this.RCCRICCCRCCROCCIIHROHHIORICCOH.value = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
               .mapValue(this.RCCRICCCRCCROCCIIHROHHIORICCOH.value);
         }

         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.RCCRICCCRCCROCCIIHROHHIORICCOH.visibleAnnotations, this.RCCRICCCRCCROCCIIHROHHIORICCOH.invisibleAnnotations
         );
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.RCCRICCCRCCROCCIIHROHHIORICCOH.visibleTypeAnnotations, this.RCCRICCCRCCROCCIIHROHHIORICCOH.invisibleTypeAnnotations
         );
      }

      @Generated
      public OROIHROHIRIOOOCCICOOOICHRCOCHI(FieldNode var2) {
         this.RCCRICCCRCCROCCIIHROHHIORICCOH = var2;
      }
   }

   public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private final AnnotationNode RCRRIIOIIOCROCHIHHRICRCHHOHCHH;

      public void run() {
         this.RCRRIIOIIOCROCHIHHRICRCHHOHCHH.desc = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI
            .mapDesc(this.RCRRIIOIIOCROCHIHHRICRCHHOHCHH.desc);
         boolean var1 = this.RCRRIIOIIOCROCHIHHRICRCHHOHCHH.desc.contains("kotlin/Metadata");
         if (this.RCRRIIOIIOCROCHIHHRICRCHHOHCHH.values != null) {
            for (int var2 = 0; var2 < this.RCRRIIOIIOCROCHIHHRICRCHHOHCHH.values.size(); var2++) {
               Object var3 = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapValue(this.RCRRIIOIIOCROCHIHHRICRCHHOHCHH.values.get(var2));
               if (var1 && var3 instanceof List var4) {
                  for (int var5 = 0; var5 < var4.size(); var5++) {
                     Object var6 = var4.get(var5);
                     if (var6 instanceof String) {
                        String var7 = (String)var6;
                        String var8 = var7;

                        try {
                           if (var7.startsWith("(")) {
                              var8 = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapMethodDesc(var7);
                           } else if (var7.startsWith("L") && var7.startsWith(";")) {
                              var8 = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RORORRCOCCOHHCCRCIIOCCHRCHCHHI.mapType(var7);
                           }
                        } catch (Exception var10) {
                        }

                        if (!var8.equals(var7)) {
                           var4.set(var5, var8);
                        }
                     }
                  }
               }

               this.RCRRIIOIIOCROCHIHHRICRCHHOHCHH.values.set(var2, var3);
            }
         }
      }

      @Generated
      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(AnnotationNode var2) {
         this.RCRRIIOIIOCROCHIHHRICRCHHOHCHH = var2;
      }
   }
}
