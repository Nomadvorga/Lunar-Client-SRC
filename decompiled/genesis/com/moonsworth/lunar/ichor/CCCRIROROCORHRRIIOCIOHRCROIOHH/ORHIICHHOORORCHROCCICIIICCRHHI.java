package com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.Nullable;
import org.cadixdev.bombe.analysis.InheritanceProvider;
import org.cadixdev.bombe.analysis.InheritanceType;
import org.cadixdev.bombe.type.FieldType;
import org.cadixdev.bombe.type.MethodDescriptor;
import org.cadixdev.bombe.type.signature.FieldSignature;
import org.cadixdev.bombe.type.signature.MethodSignature;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.model.ClassMapping;
import org.cadixdev.lorenz.model.Mapping;

public class ORHIICHHOORORCHROCCICIIICCRHHI implements InheritanceProvider.ClassInfo {
   protected final InheritanceProvider.ClassInfo CIOROHCIIIIORRIRHIHRRHCOOOIOHR;
   @Nullable
   protected final MappingSet HIIOCIOHHHIOHCORHCHOCHHICHCRII;
   private final ClassMapping<?, ?> ICIIOHOCCCCRRIHROOCHCRCCOIRRRI;

   public ORHIICHHOORORCHROCCICIIICCRHHI(InheritanceProvider.ClassInfo var1, @Nullable MappingSet var2) {
      this.CIOROHCIIIIORRIRHIHRRHCOOOIOHR = var1;
      if (var2 != null) {
         this.HIIOCIOHHHIOHCORHCHOCHHICHCRII = var2;
         String var3 = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1.getName(), null);
         if (var3 != null) {
            this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI = (ClassMapping<?, ?>)var2.getClassMapping(var3).orElse(null);
         } else {
            this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI = null;
         }
      } else {
         this.HIIOCIOHHHIOHCORHCHOCHHICHCRII = null;
         this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI = null;
      }
   }

   @Override
   public String getName() {
      return this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI != null
         ? this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI.getFullDeobfuscatedName()
         : this.CIOROHCIIIIORRIRHIHRRHCOOOIOHR.getName();
   }

   @Override
   public boolean isInterface() {
      return this.CIOROHCIIIIORRIRHIHRRHCOOOIOHR.isInterface();
   }

   @Override
   public String getSuperName() {
      String var1 = this.CIOROHCIIIIORRIRHIHRRHCOOOIOHR.getSuperName();
      if (this.HIIOCIOHHHIOHCORHCHOCHHICHCRII != null) {
         String var2 = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HIIOCIOHHHIOHCORHCHOCHHICHCRII, var1, null);
         if (var2 != null) {
            Optional var3 = this.HIIOCIOHHHIOHCORHCHOCHHICHCRII.getClassMapping(var2);
            if (var3.isPresent()) {
               return ((ClassMapping)var3.get()).getFullDeobfuscatedName();
            }
         }
      }

      return var1;
   }

   @Override
   public List<String> getInterfaces() {
      ArrayList var1 = new ArrayList();

      for (String var3 : this.CIOROHCIIIIORRIRHIHRRHCOOOIOHR.getInterfaces()) {
         if (this.HIIOCIOHHHIOHCORHCHOCHHICHCRII != null) {
            String var4 = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HIIOCIOHHHIOHCORHCHOCHHICHCRII, var3, null);
            if (var4 != null) {
               Optional var5 = this.HIIOCIOHHHIOHCORHCHOCHHICHCRII.getClassMapping(var4);
               if (var5.isPresent()) {
                  var3 = ((ClassMapping)var5.get()).getFullDeobfuscatedName();
               }
            }
         }

         var1.add(var3);
      }

      return var1;
   }

   @Override
   public Map<FieldSignature, InheritanceType> getFields() {
      Map var1 = this.CIOROHCIIIIORRIRHIHRRHCOOOIOHR.getFields();
      HashMap var2 = new HashMap();

      for (Entry var4 : var1.entrySet()) {
         FieldSignature var5 = (FieldSignature)var4.getKey();
         InheritanceType var6 = (InheritanceType)var4.getValue();
         if (this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI != null && this.HIIOCIOHHHIOHCORHCHOCHHICHCRII != null) {
            Optional var7 = this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI.getFieldMapping(var5).map(Mapping::getDeobfuscatedName);
            if (var7.isPresent()) {
               FieldType var8 = var5.getType().orElseThrow();
               FieldType var9 = this.HIIOCIOHHHIOHCORHCHOCHHICHCRII.deobfuscate(var8);
               var2.putIfAbsent(new FieldSignature((String)var7.get(), var9), var6);
               continue;
            }
         }

         var2.putIfAbsent(var5, var6);
      }

      return var2;
   }

   @Override
   public Map<String, InheritanceType> getFieldsByName() {
      Map var1 = this.CIOROHCIIIIORRIRHIHRRHCOOOIOHR.getFieldsByName();
      HashMap var2 = new HashMap();

      for (Entry var4 : var1.entrySet()) {
         String var5 = (String)var4.getKey();
         InheritanceType var6 = (InheritanceType)var4.getValue();
         if (this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI != null) {
            Optional var7 = this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI.getFieldMapping(var5).map(Mapping::getDeobfuscatedName);
            if (var7.isPresent()) {
               var2.putIfAbsent((String)var7.get(), var6);
               continue;
            }
         }

         var2.putIfAbsent(var5, var6);
      }

      return var2;
   }

   @Override
   public Map<MethodSignature, InheritanceType> getMethods() {
      Map var1 = this.CIOROHCIIIIORRIRHIHRRHCOOOIOHR.getMethods();
      HashMap var2 = new HashMap();

      for (Entry var4 : var1.entrySet()) {
         MethodSignature var5 = (MethodSignature)var4.getKey();
         InheritanceType var6 = (InheritanceType)var4.getValue();
         if (this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI != null && this.HIIOCIOHHHIOHCORHCHOCHHICHCRII != null) {
            Optional var7 = this.ICIIOHOCCCCRRIHROOCHCRCCOIRRRI.getMethodMapping(var5).map(Mapping::getDeobfuscatedName);
            if (var7.isPresent()) {
               MethodDescriptor var8 = this.HIIOCIOHHHIOHCORHCHOCHHICHCRII.deobfuscate(var5.getDescriptor());
               var2.put(new MethodSignature((String)var7.get(), var8), var6);
               continue;
            }
         }

         var2.put(var5, var6);
      }

      return var2;
   }

   @Override
   public Set<InheritanceProvider.ClassInfo> provideParents(InheritanceProvider var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      this.provideParents(var1, var2);
      LinkedHashSet var3 = new LinkedHashSet();

      for (InheritanceProvider.ClassInfo var5 : var2) {
         var3.add(new ORHIICHHOORORCHROCCICIIICCRHHI(var5, this.HIIOCIOHHHIOHCORHCHOCHHICHCRII).lazy());
      }

      return var3;
   }

   @Override
   public void provideParents(InheritanceProvider var1, Collection<InheritanceProvider.ClassInfo> var2) {
      String var3 = this.getSuperName();
      if (var3 != null && !var3.isEmpty()) {
         Optional var4 = var1.provide(this.getSuperName());
         if (var4.isPresent()) {
            InheritanceProvider.ClassInfo var5 = (InheritanceProvider.ClassInfo)var4.get();
            var2.add(var5);
            var5.provideParents(var1, var2);
         }
      }

      for (String var9 : this.getInterfaces()) {
         Optional var6 = var1.provide(var9);
         if (var6.isPresent()) {
            InheritanceProvider.ClassInfo var7 = (InheritanceProvider.ClassInfo)var6.get();
            var2.add(var7);
            var7.provideParents(var1, var2);
         }
      }
   }

   @Override
   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof InheritanceProvider)) {
         return false;
      } else {
         InheritanceProvider.ClassInfo var2 = (InheritanceProvider.ClassInfo)var1;
         return Objects.equals(this.getName(), var2.getName());
      }
   }

   @Override
   public final int hashCode() {
      return this.getName().hashCode();
   }

   @Override
   public String toString() {
      return "IchorClassInfo{name='"
         + this.getName()
         + "', interface="
         + this.isInterface()
         + ", superName='"
         + this.getSuperName()
         + "', interfaces="
         + this.getInterfaces()
         + ", fields="
         + this.getFields()
         + ", methods="
         + this.getMethods()
         + "}";
   }
}
