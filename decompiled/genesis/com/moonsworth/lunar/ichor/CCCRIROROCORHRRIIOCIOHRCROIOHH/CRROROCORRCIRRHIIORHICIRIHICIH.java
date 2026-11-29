package com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.cadixdev.bombe.type.BaseType;
import org.cadixdev.bombe.type.FieldType;
import org.cadixdev.bombe.type.MethodDescriptor;
import org.cadixdev.bombe.type.signature.MethodSignature;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.model.ClassMapping;
import org.cadixdev.lorenz.model.FieldMapping;
import org.cadixdev.lorenz.model.Mapping;
import org.cadixdev.lorenz.model.MethodMapping;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

public class CRROROCORRCIRRHIIORHICIRIHICIH {
   public static final String CCIRCOCCICHHCRRICIHRROOIRHICOO = "Lorg/spongepowered/asm/mixin/";
   public static final String HCOOIRICIRCRICHICHIHROCIOHRHHO = "Lcom/llamalad7/mixinextras/injector/";
   public static final String RIIOHHOOROIRROIRCROHCIOIOHOHIO = "Lorg/spongepowered/asm/mixin/Mixin;";
   public static final String CORCCIHCHOCIIIHCICCRIHOHCCIOOI = "Lorg/spongepowered/asm/mixin/Shadow;";
   public static final String HICHOCOCCIICIOOIRRCRROIROOOIIC = "Lorg/spongepowered/asm/mixin/Overwrite;";
   public static final String ORRRIIIIHRIRRCHIORCHOCOHCHOOCC = "Lorg/spongepowered/asm/mixin/gen/Accessor;";
   public static final String IOOCCHOOOHOIIRHHCHROCHCRRCRIHI = "Lorg/spongepowered/asm/mixin/gen/Invoker;";
   private static final boolean RIHOIIOHOOOHRIIHCOOHIHIIRCRROC = false;
   private final com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH IROHCRRHHCROCRIIRIIRIHORRRRICR;
   private final com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI OCOOOCIICIHCHOCORRHHHHCHIHRHOH;
   private final ClassNode CHRCCORCOIHICOCIIHRHCOHHIRIICH;
   private final MappingSet HRCIRRRHRROIHOIOCCOIIHIRICCCCH;
   private final CCCRIROROCORHRRIIOCIOHRCROIOHH OICOIRORCCHRCHIICHOCRCRCIHRCOR;
   private final Map<AnnotationNode, Object> IICIIOROHCCICORCHOHHRHICOCHCOO;
   private List<ClassMapping<?, ?>> IOHROICHCOHORROCCROIOIRICCCHRC = null;
   private final MappingSet HHHCHIIRORCHORIIIIRCROCIIRROCR = MappingSet.create();
   private static final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI<CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI, CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI> HHRHCOOOIOCCOOIOHCCCCIRHOOIIIR = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIOOIRIHHRICCCIOCCORIHCOIHIRIC()
      .OROIHROHIRIOOOCCICOOOICHRCOCHI(10L, TimeUnit.SECONDS)
      .OOHRICCOIORCHHOHHICIRHHRROORCH();

   public static ClassNode RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var0,
      com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      ClassNode var2,
      MappingSet var3,
      CCCRIROROCORHRRIIOCIOHRCROIOHH var4
   ) {
      Map var5 = CIHCCCICCIHOORHHIIORCHICRIROCI(var2);
      if (!var5.isEmpty()) {
         CRROROCORRCIRRHIIORHICIRIHICIH var6 = new CRROROCORRCIRRHIIORHICIRIHICIH(var0, var1, var2, var3, var4, var5);
         var6.remap();
         CCCRIROROCORHRRIIOCIOHRCROIOHH var7 = new CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var6.HHHCHIIRORCHORIIIIRCROCIIRROCR, var1, false, false);
         var7.getCompletedClassMapping(var2.name);
         var2 = com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var0.CIICOCHROOOORCCICIOIOHIOCCROHR(), var2, var7
         );
      } else if (var2.outerClass != null && (var2.access & 65536) == 0) {
         ClassNode var12 = var1.CIRIOCHRORICRCHOICCHCOICRCHIIR(var2.outerClass, false);
         var5 = CIHCCCICCIHOORHHIIORCHICRIROCI(var12);
         if (!var5.isEmpty()) {
            ArrayList var13 = new ArrayList();

            for (FieldNode var9 : var12.fields) {
               LinkedHashMap var10 = new LinkedHashMap();
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var9.visibleAnnotations, var9);
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var9.invisibleAnnotations, var9);
               var10.forEach((var2x, var3x) -> {
                  if (var2x.desc.equals("Lorg/spongepowered/asm/mixin/Shadow;")) {
                     var13.add(var9.name);
                  }
               });
            }

            for (MethodNode var16 : var12.methods) {
               LinkedHashMap var18 = new LinkedHashMap();
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var18, var16.visibleAnnotations, var16);
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var18, var16.invisibleAnnotations, var16);
               var18.forEach((var2x, var3x) -> {
                  if (var2x.desc.equals("Lorg/spongepowered/asm/mixin/Shadow;")) {
                     var13.add(var16.name + var16.desc);
                  }
               });
            }

            List var15 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var3, var4, var12, var5.keySet(), var1);
            MappingSet var17 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var15, var12.name, var13);
            CRRCORCHIOCRROCCCHRORCOORCCRCI var19 = new CRRCORCHIOCRROCCCHRORCOORCCRCI(var17, var4.OOOHHOOHRHIOROOOOCOICCHOCIOCOH());
            com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var0.CIICOCHROOOORCCICIOIOHIOCCROHR(), var2, var19
            );
         }
      }

      return var2;
   }

   private static MappingSet RHCIRCIHHHIORORHORCHCOIHCRHRHR(MappingSet var0, List<? extends ClassMapping<?, ?>> var1, String var2, List<String> var3) {
      MappingSet var4 = MappingSet.create();
      ClassMapping var5 = var4.getOrCreateClassMapping(var2);

      for (ClassMapping var7 : var1) {
         for (FieldMapping var9 : var7.getFieldMappings()) {
            if (var3.contains(var9.getObfuscatedName())) {
               var5.createFieldMapping(var9.getObfuscatedName(), var9.getDeobfuscatedName());
            }
         }

         for (MethodMapping var12 : var7.getMethodMappings()) {
            if (var3.contains(var12.getObfuscatedName() + var12.getDescriptor())) {
               MethodDescriptor var10 = var0.deobfuscate(var12.getDescriptor());
               var5.createMethodMapping(var12.getObfuscatedName(), var10).setDeobfuscatedName(var12.getDeobfuscatedName());
            }
         }
      }

      return var4;
   }

   public static Map<AnnotationNode, Object> CIHCCCICCIHOORHHIIORCHICRIROCI(ClassNode var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var0.visibleAnnotations, var0);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var0.invisibleAnnotations, var0);

      for (FieldNode var3 : var0.fields) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3.visibleAnnotations, var3);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3.invisibleAnnotations, var3);
      }

      for (MethodNode var5 : var0.methods) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var5.visibleAnnotations, var5);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var5.invisibleAnnotations, var5);
      }

      return var1;
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<AnnotationNode, Object> var0, List<AnnotationNode> var1, Object var2) {
      if (var1 != null) {
         for (AnnotationNode var4 : var1) {
            if (var4.desc.startsWith("Lorg/spongepowered/asm/mixin/") || var4.desc.startsWith("Lcom/llamalad7/mixinextras/injector/")) {
               var0.put(var4, var2);
            }
         }
      }
   }

   private CRROROCORRCIRRHIIORHICIRIHICIH(
      com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
      ClassNode var3,
      MappingSet var4,
      CCCRIROROCORHRRIIOCIOHRCROIOHH var5,
      Map<AnnotationNode, Object> var6
   ) {
      this.IROHCRRHHCROCRIIRIIRIHORRRRICR = var1;
      this.OCOOOCIICIHCHOCORRHHHHCHIHRHOH = var2;
      this.CHRCCORCOIHICOCIIHRHCOHHIRIICH = var3;
      this.HRCIRRRHRROIHOIOCCOIIHIRICCCCH = var4;
      this.OICOIRORCCHRCHIICHOCRCRCIHRCOR = var5;
      this.IICIIOROHCCICORCHOHHRHICOCHCOO = var6;
   }

   private void remap() {
      Map var1 = this.OHOICORIHCIHIRCCHHCIRHIIICOOIH(this.CHRCCORCOIHICOCIIHRHCOHHIRIICH);
      this.IOHROICHCOHORROCCROIOIRICCCHRC = var1.values().stream().flatMap(Collection::stream).collect(Collectors.toList());
      this.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var2 -> {
         for (Entry var4 : var1.entrySet()) {
            String var5x = (String)var4.getKey();
            if (!var5x.equals(this.CHRCCORCOIHICOCIIHRHCOHHIRIICH.name)) {
               List var6 = (List)var4.getValue();
               ClassMapping var7 = this.HHHCHIIRORCHORIIIIRCROCIIRROCR.getOrCreateClassMapping(var5x);

               for (ClassMapping var9 : var6) {
                  for (FieldMapping var11 : var9.getFieldMappings()) {
                     var2.createFieldMapping(var11.getObfuscatedName()).setDeobfuscatedName(var11.getDeobfuscatedName());
                     var7.createFieldMapping(var11.getObfuscatedName()).setDeobfuscatedName(var11.getDeobfuscatedName());
                  }

                  for (MethodMapping var14 : var9.getMethodMappings()) {
                     String var12 = this.OICOIRORCCHRCHIICHOCRCRCIHRCOR.mapMethodDesc(var14.getObfuscatedDescriptor());
                     var2.createMethodMapping(var14.getObfuscatedName(), var12).setDeobfuscatedName(var14.getDeobfuscatedName());
                     var7.createMethodMapping(var14.getObfuscatedName(), var12).setDeobfuscatedName(var14.getDeobfuscatedName());
                  }
               }
            }
         }
      });
      this.IICIIOROHCCICORCHOHHRHICOCHCOO.forEach(this::RHCIRCIHHHIORORHORCHCOIHCRHRHR);

      for (FieldNode var3 : this.CHRCCORCOIHICOCIIHRHCOHHIRIICH.fields) {
         this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var3);
      }

      for (MethodNode var5 : this.CHRCCORCOIHICOCIIHRHCOHHIRIICH.methods) {
         this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5);
      }
   }

   private Map<String, List<ClassMapping<?, ?>>> OHOICORIHCIHIRCCHHCIRHIIICOOIH(ClassNode var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      List var3 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.IICIIOROHCCICORCHOHHRHICOCHCOO.keySet());
      var2.put(var1.name, var3);
      String var4 = var1.superName;

      while (var4 != null && !"java/lang/Object".equals(var4)) {
         try {
            String var5 = var4;
            CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var6 = HHRHCOOOIOCCOOIOHCCCCIRHOOIIIR.get(
               new CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5, this.OCOOOCIICIHCHOCORRHHHHCHIHRHOH), () -> {
                  ClassNode var2x = this.OCOOOCIICIHCHOCORRHHHHCHIHRHOH.CIRIOCHRORICRCHOICCHCOICRCHIIR(var5, false);
                  Map var3x = CIHCCCICCIHOORHHIIORCHICRIROCI(var2x);
                  if (!var3x.isEmpty()) {
                     List var4x = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2x, var3x.keySet());
                     return new CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(var2x.superName, var4x);
                  } else {
                     return new CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(var2x.superName, null);
                  }
               }
            );
            if (var6.ICHCOICIIRCCRHCCHRRHHCRIIHCOII == null) {
               break;
            }

            var2.put(var5, var6.ICHCOICIIRCCRHCCHRRHHCRIIHCOII);
            var4 = var6.superName;
         } catch (Exception var7) {
            break;
         }
      }

      return var2;
   }

   private List<ClassMapping<?, ?>> RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassNode var1, Collection<AnnotationNode> var2) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.IROHCRRHHCROCRIIRIIRIHORRRRICR,
         this.HRCIRRRHRROIHOIOCCOIIHIRICCCCH,
         this.OICOIRORCCHRCHIICHOCRCRCIHRCOR,
         var1,
         var2,
         this.OCOOOCIICIHCHOCORRHHHHCHIHRHOH
      );
   }

   private static List<ClassMapping<?, ?>> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH var0,
      MappingSet var1,
      CCCRIROROCORHRRIIOCIOHRCROIOHH var2,
      ClassNode var3,
      Collection<AnnotationNode> var4,
      com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var5
   ) {
      return IOHOIRHOROHCIHROHHIIOROHCOHCCO(var4)
         .map(var2x -> var0.CIICOCHROOOORCCICIOIOHIOCCROHR().HHRCRRIRHRIHRCIICHHIOIRCRHORHI(var3.name, var2x))
         .map(var2x -> {
            var2x = var2x.replace('.', '/');
            ClassMapping var3x = var1.getClassMapping(var2x).orElse(null);
            String var4x = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2x, null);
            if (var3x == null && var4x == null) {
               try {
                  ClassNode var5x = var5.CIRIOCHRORICRCHOICCHCOICRCHIIR(var2x, false);
                  if (var5x.superName != null && !"java/lang/Object".equals(var5x.superName)) {
                     var3x = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var1, null, var5x.superName, var2x);
                  }

                  for (String var7 : var5x.interfaces) {
                     var3x = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var1, var3x, var7, var2x);
                  }
               } catch (Exception var8) {
               }
            }

            if (var3x != null && var4x == null) {
               return var3x;
            } else {
               return var4x == null ? null : var1.getClassMapping(var4x).orElse(null);
            }
         })
         .filter(Objects::nonNull)
         .map(var1x -> var2.getCompletedClassMapping(var1x.getFullObfuscatedName()))
         .collect(Collectors.toList());
   }

   @NotNull
   private static Stream<String> IOHOIRHOROHCIHROHHIIOROHCOHCCO(Collection<AnnotationNode> var0) {
      return var0.stream()
         .filter(var0x -> var0x.desc.equals("Lorg/spongepowered/asm/mixin/Mixin;"))
         .findFirst()
         .stream()
         .flatMap(var0x -> var0x.values.stream())
         .flatMap(var0x -> var0x instanceof ArrayList ? ((ArrayList)var0x).stream() : Stream.of((Object)var0x))
         .map(var0x -> {
            if (var0x instanceof Type var1) {
               String var3 = var1.getDescriptor();
               return var3.substring(1, var3.length() - 1);
            } else if (var0x instanceof String var2) {
               return var2.indexOf(46) == -1 && var2.indexOf(47) == -1 ? null : var2;
            } else {
               return null;
            }
         })
         .filter(Objects::nonNull);
   }

   private void OIOHOIHIOIHOOIRCICHCHROCIHIHCR(Consumer<ClassMapping<?, ?>> var1) {
      var1.accept(this.HHHCHIIRORCHORIIIIRCROCIIRROCR.getOrCreateClassMapping(this.CHRCCORCOIHICOCIIHRHCOHHIRIICH.name));
   }

   private static ClassMapping<?, ?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var0, MappingSet var1, ClassMapping<?, ?> var2, String var3, String var4
   ) {
      if (var3.startsWith("java/")) {
         return var2;
      } else {
         Optional var5 = var1.getClassMapping(var3);

         ClassNode var6;
         try {
            var6 = var0.CIRIOCHRORICRCHOICCHCOICRCHIIR(var3, false);
         } catch (Exception var11) {
            return var2;
         }

         if (var5.isPresent()) {
            ClassMapping var7 = (ClassMapping)var5.get();
            if (var2 == null) {
               var2 = var1.getOrCreateClassMapping(var4);
            }

            for (FieldMapping var9 : var7.getFieldMappings()) {
               String var10 = var5.<FieldMapping>flatMap(var1x -> var1x.getFieldMapping(var9.getDeobfuscatedName()))
                  .map(Mapping::getDeobfuscatedName)
                  .orElse(var9.getDeobfuscatedName());
               var2.getOrCreateFieldMapping(var9.getObfuscatedName()).setDeobfuscatedName(var10);
            }

            for (MethodMapping var17 : var7.getMethodMappings()) {
               String var20 = var5.<MethodMapping>flatMap(var1x -> var1x.getMethodMapping(var17.getDeobfuscatedSignature()))
                  .map(Mapping::getDeobfuscatedName)
                  .orElse(var17.getDeobfuscatedName());
               var2.getOrCreateMethodMapping(MethodSignature.of(var17.getObfuscatedName(), var17.getObfuscatedDescriptor())).setDeobfuscatedName(var20);
            }

            for (FieldMapping var18 : var7.getFieldMappings()) {
               var2.getOrCreateFieldMapping(var18.getObfuscatedName()).setDeobfuscatedName(var18.getDeobfuscatedName());
            }

            for (MethodMapping var19 : var7.getMethodMappings()) {
               var2.getOrCreateMethodMapping(MethodSignature.of(var19.getObfuscatedName(), var19.getObfuscatedDescriptor()))
                  .setDeobfuscatedName(var19.getDeobfuscatedName());
            }
         }

         if (var6.superName != null) {
            var2 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, var6.superName, var4);
         }

         for (String var16 : var6.interfaces) {
            var2 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, var16, var4);
         }

         return var2;
      }
   }

   private void OROIHROHIRIOOOCCICOOOICHRCOCHI(FieldNode var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1.visibleAnnotations, var1);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1.invisibleAnnotations, var1);
      var2.forEach(
         (var2x, var3) -> {
            if (var2x.desc.equals("Lorg/spongepowered/asm/mixin/Shadow;")) {
               String var4 = var1.name;
               Optional var5 = this.IOHROICHCOHORROCCROIOIRICCCHRC
                  .stream()
                  .map(var1xx -> var1xx.getFieldMapping(var4))
                  .filter(Optional::isPresent)
                  .map(Optional::get)
                  .findFirst();
               var5.ifPresent(var3x -> {
                  String var4x = var3x.getDeobfuscatedName();
                  if (!var4x.equals(var4)) {
                     var1.name = var4x;
                     this.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var2xxx -> var2xxx.createFieldMapping(var4, var4x));
                  }
               });
            }
         }
      );
   }

   private void OROIHROHIRIOOOCCICOOOICHRCOCHI(MethodNode var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1.visibleAnnotations, var1);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1.invisibleAnnotations, var1);
      var2.forEach(
         (var2x, var3) -> {
            String var4 = var2x.desc;
            if (var4.equals("Lorg/spongepowered/asm/mixin/Overwrite;")) {
               var1.access = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOHOCCRHCRORIIIIHOOHCHOCHCROOC(var1.access);
            }

            if (var4.equals("Lorg/spongepowered/asm/mixin/Shadow;") || var4.equals("Lorg/spongepowered/asm/mixin/Overwrite;")) {
               MethodDescriptor var16 = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.HRCIRRRHRROIHOIOCCOIIHIRICCCCH, MethodDescriptor.of(var1.desc)
               );
               String var17 = var1.name;
               MethodSignature var19 = new MethodSignature(var17, var16);
               Object var21 = var17;
               if (var17.startsWith("shadow$")) {
                  var21 = var17.replace("shadow$", "");
               }

               String var23 = var21 + var16;

               try {
                  String var24 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this.HRCIRRRHRROIHOIOCCOIIHIRICCCCH,
                     var23,
                     this.IOHROICHCOHORROCCROIOIRICCCHRC,
                     CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALL
                  );
                  MethodSignature var25;
                  if (!var24.equals(var23) && var24.indexOf(40) != -1) {
                     var25 = MethodSignature.of(var24);
                  } else {
                     var25 = null;
                     var24 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        this.HRCIRRRHRROIHOIOCCOIIHIRICCCCH,
                        (String)var21,
                        this.IOHROICHCOHORROCCROIOIRICCCHRC,
                        CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALL
                     );
                     MethodSignature var12 = MethodSignature.of(var24);
                     if (var12.getDescriptor().getParamTypes().size() != var19.getDescriptor().getParamTypes().size()) {
                        var24 = var1.name;
                     }
                  }

                  if (var25 != null) {
                     String var26 = var25.getName();
                     var1.name = var26;
                     var1.desc = this.HRCIRRRHRROIHOIOCCOIIHIRICCCCH.deobfuscate(var25.getDescriptor()).toString();
                     MethodSignature var13 = MethodSignature.of(var17, var1.desc);
                     this.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var2xx -> var2xx.createMethodMapping(var13, var26));
                  } else if (!var24.equals(var1.name)) {
                     int var27 = var24.indexOf(40);
                     if (var27 != -1) {
                        String var28 = var24.substring(0, var27);
                        String var14 = var24.substring(var27);
                        var1.name = var28;
                        var1.desc = var14;
                        this.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var2xx -> var2xx.createMethodMapping(var19, var28));
                     } else {
                        var1.name = var24;
                        this.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var2xx -> var2xx.createMethodMapping(var19, var1.name));
                     }
                  }
               } catch (Exception var15) {
               }
            } else if ((var4.equals("Lorg/spongepowered/asm/mixin/gen/Accessor;") || var4.equals("Lorg/spongepowered/asm/mixin/gen/Invoker;"))
               && var2x.values == null) {
               String var5 = var1.name;
               boolean var6 = false;
               if (var5.startsWith("is")) {
                  var5 = var5.substring(2);
                  var6 = true;
               } else if (var5.startsWith("get") || var5.startsWith("set") || var5.startsWith("new")) {
                  var5 = var5.substring(3);
                  var6 = true;
               } else if (var5.startsWith("call")) {
                  var5 = var5.substring(4);
                  var6 = true;
               } else if (var5.startsWith("invoke") || var5.startsWith("create")) {
                  var5 = var5.substring(6);
                  var6 = true;
               }

               if (var6 && var5.length() > 2) {
                  boolean var7 = true;

                  for (char var11 : var5.toCharArray()) {
                     if (Character.isLowerCase(var11)) {
                        var7 = false;
                        break;
                     }
                  }

                  if (!var7) {
                     var5 = Character.toLowerCase(var5.charAt(0)) + var5.substring(1);
                  }
               }

               String var18 = this.IROHCRRHHCROCRIIRIIRIHORRRRICR
                  .CIICOCHROOOORCCICIOIOHIOCCROHR()
                  .HHRCRRIRHRIHRCIICHHIOIRCRHORHI(this.CHRCCORCOIHICOCIIHRHCOHHIRIICH.name, var5);
               String var20 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.HRCIRRRHRROIHOIOCCOIIHIRICCCCH,
                  var18,
                  this.IOHROICHCOHORROCCROIOIRICCCHRC,
                  CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALL
               );
               ArrayList var22 = new ArrayList();
               var22.add("value");
               var22.add(var20);
               var22.add("remap");
               var22.add(false);
               var2x.values = var22;
            }
         }
      );
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(AnnotationNode var1, @Nullable Object var2) {
      List var3 = var1.values;
      if (var3 != null) {
         for (byte var4 = 0; var4 < var3.size() && var3.size() >= var4 + 1; var4 += 2) {
            Object var5 = var3.get(var4 + 1);
            CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALL;
            if (var1.desc.equals("Lorg/spongepowered/asm/mixin/gen/Accessor;")) {
               var6 = CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FIELD;
               var5 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var6);
               if (var5 instanceof String var7 && var7.contains(":")) {
                  var5 = var7.substring(0, var7.indexOf(58));
               }
            } else if (var1.desc.equals("Lorg/spongepowered/asm/mixin/gen/Invoker;")) {
               var6 = CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.METHOD;
               Object var15 = var5;
               if (var5 instanceof String var8 && !var8.contains("(") && var2 instanceof MethodNode var9) {
                  MethodDescriptor var10 = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this.HRCIRRRHRROIHOIOCCOIIHIRICCCCH, MethodDescriptor.of(var9.desc)
                  );
                  String var11 = var5 + var10.toString();
                  var11 = (String)this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11, var6);
                  if (var11.contains("(")) {
                     var11 = var11.substring(0, var11.indexOf("("));
                  }

                  var15 = var11;
               }

               if (Objects.equals(var5, var15)) {
                  var15 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var15, var6);
               }

               var5 = var15;
            } else {
               var5 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var6);
            }

            var3.set(var4 + 1, var5);
         }
      }
   }

   private Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2) {
      if (!(var1 instanceof ArrayList var3)) {
         return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2);
      } else {
         for (int var4 = 0; var4 < var3.size(); var4++) {
            Object var5 = var3.get(var4);
            var3.set(var4, this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5, var2));
         }

         return var3;
      }
   }

   private Object OROIHROHIRIOOOCCICOOOICHRCOCHI(Object var1, CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2) {
      if (var1 instanceof String var3) {
         String var6 = this.IROHCRRHHCROCRIIRIIRIHORRRRICR
            .CIICOCHROOOORCCICIOIOHIOCCROHR()
            .HHRCRRIRHRIHRCIICHHIOIRCRHORHI(this.CHRCCORCOIHICOCIIHRHCOHHIRIICH.name, var3);
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.HRCIRRRHRROIHOIOCCOIIHIRICCCCH, var6, this.IOHROICHCOHORROCCROIOIRICCCHRC, var2);
      } else if (var1 instanceof Type var4) {
         return Type.getType("L" + this.OICOIRORCCHRCHIICHOCRCRCIHRCOR.mapType(var4.getInternalName()) + ";");
      } else if (!(var1 instanceof AnnotationNode var5)) {
         return var1;
      } else {
         if (var5.desc.startsWith("Lorg/spongepowered/asm/mixin/") || var5.desc.startsWith("Lcom/llamalad7/mixinextras/injector/")) {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, null);
         }

         return var5;
      }
   }

   private String RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      MappingSet var1, String var2, List<ClassMapping<?, ?>> var3, CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
   ) {
      if (var3 == null) {
         throw new IllegalStateException("Failed to find target classes?");
      } else {
         int var5 = var2.indexOf(40);
         int var6 = var2.indexOf(76);
         int var7 = var2.indexOf(59);
         int var8 = var2.indexOf(58);
         int var9 = var2.indexOf(42);
         if (var6 != 0 || var7 >= var5 && var7 >= var8 && var7 >= var9) {
            if (var8 != -1) {
               try {
                  String var20 = var2.substring(0, var8);
                  String var24 = var2.substring(var8 + 1);
                  String var27 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var20, var3);
                  FieldType var31 = FieldType.of(var24);
                  boolean var32 = BaseType.isValidBase(var24.charAt(0));
                  boolean var15 = var24.length() > 1;
                  if (!var32 || !var15) {
                     var24 = var1.deobfuscate(var31).toString();
                  }

                  return var27 + ":" + var24;
               } catch (Exception var19) {
               }
            }

            MethodSignature var10;
            try {
               var10 = MethodSignature.of(var2);
            } catch (Exception var17) {
               var10 = null;
            }

            if (var2.startsWith("<") && var5 != -1) {
               int var11 = var2.indexOf(62);
               String var12 = var2.substring(0, var11 + 1);
               String var13 = var2.substring(var11 + 1);

               try {
                  return var12 + var1.deobfuscate(MethodDescriptor.of(var13)).toString();
               } catch (Exception var18) {
                  if (!var13.contains("*")) {
                     throw new IllegalStateException("Failed to parse " + var13 + " from " + var2, var18);
                  }
               }
            }

            for (ClassMapping var25 : var3) {
               if (var10 != null) {
                  MethodMapping var29 = var25.getMethodMapping(var10).orElse(null);
                  if (var29 != null) {
                     return var29.getDeobfuscatedSignature().toJvmsIdentifier();
                  }
               } else if (var4 != CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FIELD) {
                  for (MethodMapping var14 : var25.getMethodMappings()) {
                     if (var14.getObfuscatedName().equals(var2)) {
                        return var14.getDeobfuscatedSignature().toJvmsIdentifier();
                     }
                  }
               }

               if (var4 != CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.METHOD) {
                  FieldMapping var30 = var25.getFieldMapping(var2).orElse(null);
                  if (var30 != null) {
                     if (var5 == -1) {
                        return var30.getDeobfuscatedSignature().getName();
                     }

                     return var30.getDeobfuscatedSignature().toJvmsIdentifier();
                  }
               }
            }

            if (var5 != -1) {
               String var23 = var2.substring(0, var5);
               String var26 = var2.substring(var5);

               try {
                  return var23 + var1.deobfuscate(MethodDescriptor.of(var26)).toString();
               } catch (IllegalStateException var16) {
                  return var2;
               }
            } else {
               if (var2.contains("/") || var2.contains(".")) {
                  if (var2.startsWith("L") && var2.endsWith(";")) {
                     var2 = var2.substring(1, var2.length() - 1);
                  }

                  Optional var22 = var1.getClassMapping(var2).map(Mapping::getFullDeobfuscatedName);
                  if (var22.isPresent()) {
                     return (String)var22.get();
                  }
               }

               return var2;
            }
         } else {
            return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2);
         }
      }
   }

   private String RHCIRCIHHHIORORHORCHCOIHCRHRHR(MappingSet var1, String var2, List<ClassMapping<?, ?>> var3) {
      for (ClassMapping var5 : var3) {
         FieldMapping var6 = var5.getFieldMapping(var2).orElse(null);
         if (var6 != null) {
            return var6.getDeobfuscatedSignature().getName();
         }
      }

      return var2;
   }

   private String ORHIICHHOORORCHROCCICIIICCRHHI(MappingSet var1, String var2) {
      int var3 = var2.indexOf(59);
      if (var3 == -1) {
         return var2;
      } else {
         String var4 = var2.substring(1, var3);
         var4 = OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4);
         ClassMapping var5 = var1.computeClassMapping(var4)
            .map(var1x -> this.OICOIRORCCHRCHIICHOCRCRCIHRCOR.getCompletedClassMapping(var1x.getFullObfuscatedName()))
            .orElse(null);
         String var6;
         List var7;
         if (var5 == null) {
            var6 = var4;
            var7 = List.of();
         } else {
            var6 = var5.getFullDeobfuscatedName();
            var7 = List.of(var5);
         }

         String var8 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1, var2.substring(var3 + 1), var7, CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALL
         );
         return "L" + var6 + ";" + var8;
      }
   }

   private static record ORHIICHHOORORCHROCCICIIICCRHHI() {
      private final String superName;
      @Nullable
      private final List<ClassMapping<?, ?>> ICHCOICIIRCCRHCCHRRHHCRIIHCOII;

      private ORHIICHHOORORCHROCCICIIICCRHHI(String var1, @Nullable List<ClassMapping<?, ?>> var2) {
         this.superName = var1;
         this.ICHCOICIIRCCRHCCHRRHHCRIIHCOII = var2;
      }

      public String CIROIICIROIHCRHRRCHRIOROCCCRHI() {
         return this.superName;
      }

      @Nullable
      public List<ClassMapping<?, ?>> OOHHIOHORCHOIRHRHIRCCHOOOOROOI() {
         return this.ICHCOICIIRCCRHCCHRRHHCRIIHCOII;
      }
   }

   private static record OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      private final String RCHROCOOOIRHCCCHIOHIRRIHICICOC;
      private final com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI HIIOIHCCCCOOCOOCIRIROORCCHRHRI;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         this.RCHROCOOOIRHCCCHIOHIRRIHICICOC = var1;
         this.HIIOIHCCCCOOCOOCIRIROORCCHRHRI = var2;
      }

      public String className() {
         return this.RCHROCOOOIRHCCCHIOHIRRIHICICOC;
      }

      public com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI IRHIIIHIIRRICRRCCHHIIRIHHHCCHI() {
         return this.HIIOIHCCCCOOCOOCIRIROORCCHRHRI;
      }
   }

   private static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      ALL,
      FIELD,
      METHOD;
   }
}
