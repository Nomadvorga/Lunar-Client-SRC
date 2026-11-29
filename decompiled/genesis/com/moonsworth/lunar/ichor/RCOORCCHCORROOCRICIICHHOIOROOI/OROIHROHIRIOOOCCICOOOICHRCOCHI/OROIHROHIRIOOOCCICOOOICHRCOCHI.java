package com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.launch.MixinBootstrap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.service.IClassBytecodeProvider;
import org.spongepowered.asm.util.Annotations;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI implements IClassBytecodeProvider {
   private static final String ROOCOCCHRORICHHRRHRRCRIRORHRRO = "com/moonsworth/lunar/ichor/synthetic/DummyTarget";
   private static final String ROHICHHRCORRHRICCHHROOCIHICIRH = "com/moonsworth/lunar/ichor/synthetic/IDummyTarget";
   private final com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI[] OCRHIORHHIOIICOCCHOHRCIOCOCRHH;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      this.OCRHIORHHIOIICOCCHOHRCIOCOCRHH = var1.CIICOCHROOOORCCICIOIOHIOCCROHR()
         .RCHRRRCHHRCHHIICHHCOHICCOIIOIH()
         .IOROORHROHRCHHIOORHRRRIRIHIHRH()
         .values()
         .stream()
         .flatMap(Collection::stream)
         .filter(
            var0 -> var0.OOIHRCCRIIHOOIHCRIHIHCCHRIROOI() instanceof com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI
         )
         .map(var0 -> (com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var0.OOIHRCCRIIHOOIHCRIHIHCCHRIROOI())
         .toArray(com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI[]::new);
      if (this.OCRHIORHHIOIICOCCHOHRCIOCOCRHH.length == 0) {
         CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.warn("No MixinClassNodeHandlers found!");
      }
   }

   @Override
   public ClassNode getClassNode(String var1) {
      return this.getClassNode(var1, true);
   }

   @Override
   public ClassNode getClassNode(String var1, boolean var2) {
      if ("com/moonsworth/lunar/ichor/synthetic/DummyTarget".equals(var1)) {
         return this.OHHRIOOIHHHOIHRHCOIHRRCIRORIIO();
      } else if ("com/moonsworth/lunar/ichor/synthetic/IDummyTarget".equals(var1)) {
         return this.COOOHIRIIOIHCORCIHRCOHORICOORI();
      } else {
         ClassLoader var3 = MixinBootstrap.class.getClassLoader();
         if (!(var3 instanceof com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI var4)) {
            throw new Error("Attempted to load Mixin from " + var3.getName());
         } else {
            com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = var4.OIOOHICCCROHHHCRHCHROHROIIHCHC();
            ClassNode var6 = var5.CIRIOCHRORICRCHOICCHCOICRCHIIR(var1, false);
            if (var6 == null) {
               throw new Error("Failed to get patched class for " + var1);
            } else {
               CRRCORCHIOCRROCCCHRORCOORCCRCI var7 = var5.CIICOCHROOOORCCICIOIOHIOCCROHR();
               if (com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var6)
                  && !this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var7)) {
                  return this.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var6);
               } else {
                  for (com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var11 : this.OCRHIORHHIOIICOCCHOHRCIOCOCRHH) {
                     var11.ORHIICHHOORORCHROCCICIIICCRHHI(var6, var5);
                  }

                  return var6;
               }
            }
         }
      }
   }

   @Override
   public ClassNode getClassNode(String var1, boolean var2, int var3) {
      return this.getClassNode(var1, var2);
   }

   private boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassNode var1, CRRCORCHIOCRROCCCHRORCOORCCRCI var2) {
      for (com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var6 : this.OCRHIORHHIOIICOCCHOHRCIOCOCRHH) {
         if (!var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2)) {
            return false;
         }
      }

      return true;
   }

   private ClassNode RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(ClassNode var1) {
      AnnotationNode var2 = Annotations.get(
         new ArrayList<>(CRROROCORRCIRRHIIORHICIRIHICIH.CIHCCCICCIHOORHHIIORCHICRIROCI(var1).keySet()), Type.getDescriptor(Mixin.class)
      );
      Annotations.setValue(var2, "value", List.of());
      List var3;
      if ((var1.access & 512) == 512) {
         var3 = List.of("com/moonsworth/lunar/ichor/synthetic/IDummyTarget");
      } else {
         var3 = List.of("com/moonsworth/lunar/ichor/synthetic/DummyTarget");
      }

      Annotations.setValue(var2, "targets", var3);
      var1.superName = "java/lang/Object";
      var1.interfaces.clear();
      return var1;
   }

   private ClassNode OHHRIOOIHHHOIHRHCOIHRRCIRORIIO() {
      ClassNode var1 = new ClassNode();
      var1.name = "com/moonsworth/lunar/ichor/synthetic/DummyTarget";
      var1.access = 32;
      var1.version = 52;
      var1.superName = "java/lang/Object";
      return var1;
   }

   private ClassNode COOOHIRIIOIHCORCIHRCOHORICOORI() {
      ClassNode var1 = new ClassNode();
      var1.name = "com/moonsworth/lunar/ichor/synthetic/IDummyTarget";
      var1.access = 512;
      var1.version = 52;
      return var1;
   }
}
