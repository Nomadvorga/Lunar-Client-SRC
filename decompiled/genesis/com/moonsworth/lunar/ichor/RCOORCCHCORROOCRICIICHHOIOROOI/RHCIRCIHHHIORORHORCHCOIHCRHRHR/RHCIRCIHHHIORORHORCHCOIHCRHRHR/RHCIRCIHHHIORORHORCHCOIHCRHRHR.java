package com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.util.Annotations;

@IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @CIHOHRHCCIIHROIICOIICCHCHRHHOH
   default void IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(ClassNode var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      if (Annotations.getInvisible(var1, Mixin.class) != null) {
         for (MethodNode var4 : var1.methods) {
            AnnotationNode var5 = Annotations.getInvisible(var4, OCHHHRRCORHOOIICIROCOCIORICCOH.class);
            if (var5 != null) {
               if (var4.visibleAnnotations == null) {
                  var4.visibleAnnotations = new ArrayList<>();
               }

               if (var4.invisibleAnnotations == null) {
                  var4.invisibleAnnotations = new ArrayList<>();
               }

               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var4.visibleAnnotations, true);
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var4.invisibleAnnotations, false);
            }
         }

         for (FieldNode var7 : var1.fields) {
            AnnotationNode var8 = Annotations.getInvisible(var7, OCHHHRRCORHOOIICIROCOCIORICCOH.class);
            if (var8 != null) {
               if (var7.visibleAnnotations == null) {
                  var7.visibleAnnotations = new ArrayList<>();
               }

               if (var7.invisibleAnnotations == null) {
                  var7.invisibleAnnotations = new ArrayList<>();
               }

               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, var7.visibleAnnotations, true);
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, var7.invisibleAnnotations, false);
            }
         }
      }
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(AnnotationNode var1, List<AnnotationNode> var2, boolean var3) {
      String var4 = "smuggled" + (var3 ? "Visible" : "Invisible");
      List var5 = Annotations.getValue(var1, var4, Collections.emptyList());
      Set var6 = Annotations.getValue(var1, "remove", Collections.emptyList()).stream().map(Type::getDescriptor).collect(Collectors.toCollection(HashSet::new));
      var5.forEach(var1x -> var6.add(var1x.desc));
      var2.removeIf(var2x -> var2x == var1 || var6.contains(var2x.desc));
      var2.addAll(var5);
   }
}
