package com.moonsworth.lunar.ichor;

import com.moonsworth.lunar.ichor.api.IchorAPI;
import com.moonsworth.lunar.ichor.util.FatalIchorError;
import com.moonsworth.lunar.ichor.util.FlawlessFrames;
import com.moonsworth.lunar.ichor.util.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ichor.util.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.ichor.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.ichor.util.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ichor.util.IROORICIORORHHCIRCHOCRHIOOCHHR;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.security.cert.Certificate;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import net.minecraft.launchwrapper.IClassNameTransformer;
import net.minecraft.launchwrapper.IClassTransformer;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.launchwrapper.LaunchClassLoader;
import org.cadixdev.bombe.analysis.InheritanceProvider;
import org.cadixdev.bombe.provider.ClassProvider;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.service.IMixinServiceBootstrap;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI
   extends URLClassLoader
   implements com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI,
   IIRRCOIICHHCIOHHOOIOHIHIHHCHCR,
   InheritanceProvider,
   ClassProvider {
   public static final String HCCHRCRROHIHIHHCOIOCROCCOIIHHH = "org.spongepowered.asm.";
   private static final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI HCRCHHIHOICCIORIROIOHCRCIHRCHC = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
   private static final HashSet<String> ROIROCOIIOOORCOHOCICOIRHICRRHI = new HashSet<>();
   public static boolean CCOHHORCCICRIRRIICOOHIRROCIRRC = false;
   public static boolean HORIHCIOCIOCOHCHHIRICOICCOCHHC = true;
   private static final Map<Path, Path> IOHOCOCORIIOOCHRHHROCOOIIIHIHO = new ConcurrentHashMap<>();
   private final CCCRIROROCORHRRIIOCIOHRCROIOHH RRHCOHHCCCHCCOHORHCCRIHORHOIIH;
   private final InheritanceProvider RCHCIRROOOOOCOIICRICOCCHRHOORO;
   private final OCHHHRRCORHOOIICIROCOCIORICCOH IORCHIRIOOIOCOHHIOOORIHRRCRIRR;
   boolean CIHCRCROIROHIHRHOOORORCCHRCRRR = false;
   private static final AtomicBoolean HORCOCHIHIRIRIIHCICORICOOIIRHH;
   private com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH ORIICROIIOIRROROCOOIIOIHRHROIC;
   private OROIHROHIRIOOOCCICOOOICHRCOCHI HIOOOOOCOIRHOROORRIRRRIHCHIHCH;
   private final Map<String, ProtectionDomain> OIIHICROOIRCRRCOCHRIHRHCHOCIOO = new ConcurrentHashMap<>();

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, OCHHHRRCORHOOIICIROCOCIORICCOH var2, ClassLoader var3) {
      super("IchorClassLoader(" + var2.name() + ")", new URL[0], var3);
      this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH = var1;
      this.RCHCIRROOOOOCOIICRICOCCHRHOORO = new com.moonsworth.lunar.ichor.util.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
         new com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this)
      );
      this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR = var2;
      if (!var1.CIICOCHROOOORCCICIOIOHIOCCROHR().HOIRIICOCCIIHIHHRHHORRICCHHRCH().contains(var2)) {
         throw new IllegalStateException(
            "Tried to initialize an IchorClassLoader with stage " + var2.name() + " but that stage isn't in the supplied IchorInjector's pipeline."
         );
      }
   }

   public void CIIIOHOIHRCRHRCOOCCIOCICHCCOCH() {
      try {
         if (!this.CIHCRCROIROHIHRHOOORORCCHRCRRR && this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR.hasMixinRuntime() && !HORCOCHIHIRIRIIHCICORICOOIIRHH.get()) {
            HORCOCHIHIRIRIIHCICORICOOIIRHH.set(true);

            try {
               this.CIHCRCROIROHIHRHOOORORCCHRCRRR = true;
               Object var1 = this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR.shouldUseParentAsMixinRuntime()
                     && this.getParent() instanceof com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
                  ? var2
                  : this;
               ((com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1).CCCRIROROCORHRRIIOCIOHRCROIOHH(this);
               Class var11 = ((com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1).loadClass(
                  "org.spongepowered.asm.launch.MixinBootstrap", true
               );
               var11.getMethod("init").invoke(null);
               if (this.ORIICROIIOIRROROCOOIIOIHRHROIC == null) {
                  throw new IllegalStateException(this.getName() + ": MixinProxy is null");
               }
            } catch (Throwable var8) {
               System.err
                  .println(
                     this.getName()
                        + ".loadSandboxedMixin: loadedMixin: "
                        + this.CIHCRCROIROHIHRHOOORORCCHRCRRR
                        + " loadingMixin: "
                        + this.CIHCRCROIROHIHRHOOORORCCHRCRRR
                  );
               var8.printStackTrace();
               throw var8;
            } finally {
               HORCOCHIHIRIRIIHCICORICOOIIRHH.set(false);
            }
         }
      } catch (Throwable var10) {
         throw var10;
      }
   }

   public void ICHORORIROOCRRCCOORCIHHOROHIRI() {
      try {
         if (this.ORIICROIIOIRROROCOOIIOIHRHROIC == null) {
            throw new IllegalStateException(this.getName() + ": MixinProxy is null");
         } else {
            for (com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 : this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH
               .HIIIOOIHRICHOCIIIOHIHRORICHHHC()) {
               var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR, this.ORIICROIIOIRROROCOOIIOIHRHROIC, this);
            }
         }
      } catch (Throwable var3) {
         System.err.println(this.getName() + ".setupMixins: error occurred " + var3.getMessage());
         var3.printStackTrace();
         throw var3;
      }
   }

   @Override
   public Class<?> loadClass(String var1, boolean var2) {
      synchronized (this.getClassLoadingLock(var1)) {
         Class var4 = this.findLoadedClass(var1);
         if (var4 != null) {
            return var4;
         } else if (var1.equals(this.getClass().getName())) {
            return this.getClass();
         } else {
            boolean var5 = false;
            if (this.getParent() instanceof com.moonsworth.lunar.ichor.api.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6) {
               var5 = var6.isExcluded(var1);
            }

            if (RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.CIICOCHROOOORCCICIOIOHIOCCROHR())
               && !var5
               && !RHIIROICHHHOIOHCCHICOIROIOCHRC(var1)
               && (!this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR.hasMixinRuntime() || !this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR.shouldUseParentAsMixinRuntime())) {
               try {
                  Class var11 = this.findClass(var1);
                  if (var11 != null) {
                     return var11;
                  }
               } catch (Exception var9) {
                  if (!(var9 instanceof ClassNotFoundException)) {
                     HCRCHHIHOICCIORIROIOHCRCIHRCHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ERROR, "IchorClassLoader.loadClass: Failed to find class " + var1
                     );
                     var9.printStackTrace();
                  }
               }
            }

            return super.loadClass(var1.replace('/', '.'), var2);
         }
      }
   }

   @Override
   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      this.HIOOOOOCOIRHOROORRIRRRIHCHIHCH = var1;
   }

   @Override
   public OROIHROHIRIOOOCCICOOOICHRCOCHI OIOOHICCCROHHHCRHCHROHROIIHCHC() {
      return this.HIOOOOOCOIRHOROORRIRRRIHCHIHCH;
   }

   private boolean CHRIIHOROHHOHRCROHCHHHRIIOCIOO(String var1) {
      return !var1.startsWith("org.spongepowered.asm.")
         && !var1.startsWith("com.moonsworth.lunar.genesis.lib.google.common")
         && !var1.startsWith("org.apache.logging.log4j");
   }

   @Override
   protected Class<?> findClass(String var1) {
      try {
         HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2 = this.CHCRRRHICORRHCHROCHIOHRROIRCRR(var1, true);
         if (var2.COCORRCCHHICIIHCHCIRHROIRRCIOC() != null) {
            ProtectionDomain var3 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, this.getParent(), var1, this.OIIHICROOIRCRRCOCHRIHRHCHOCIOO);
            return this.defineClass(var2.className(), var2.COCORRCCHHICIIHCHCIRHROIRRCIOC(), 0, var2.COCORRCCHHICIIHCHCIRHROIRRCIOC().length, var3);
         } else {
            return super.findClass(var1);
         }
      } catch (Throwable var4) {
         throw var4;
      }
   }

   public static URL CIHOHRHCCIIHROIICOIICCHCHRHHOH(URL var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.getPath();
         int var2 = var1.indexOf("!/");
         if (var2 != -1) {
            try {
               return new URL(var1.substring(0, var2));
            } catch (MalformedURLException var4) {
            }
         }

         return var0;
      }
   }

   public ClassNode CIRIOCHRORICRCHOICCHCOICRCHIIR(String var1, boolean var2) {
      try {
         if (var2) {
            this.CIIIOHOIHRCRHRCOOCCIOCICHCCOCH();
         }

         long var3 = System.currentTimeMillis();
         CRRCORCHIOCRROCCCHRORCOORCCRCI var5 = this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH.CIICOCHROOOORCCICIOIOHIOCCROHR();
         List var6 = var5.HOIRIICOCCIIHIHHRHHORRICCHHRCH();
         int var7 = var6.indexOf(this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR);
         int var8 = 0;
         Set var9 = this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH
            .CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR,
               this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH.CCCRIROROCORHRRIIOCIOHRCROIOHH(this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR, var1)
            );
         byte[] var10 = null;
         String var11 = var1;
         Optional var12 = var5.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO().RORHIICOCCORRHOOCIHRHRCOCRHHOR(var9);
         if (var12.isPresent()) {
            com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = (com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var12.get();
            int var14 = var6.indexOf(var13.IOOIOHRHHHRIHRORHCHRRIORIOCCCO());
            if (var14 <= var7) {
               var10 = var13.COCORRCCHHICIIHCHCIRHROIRRCIOC();
               var11 = var13.className();
               var8 = var14 + 1;
            }
         }

         if (var10 == null) {
            for (String var20 : var9) {
               String var15 = var20.replace('.', '/') + ".class";
               InputStream var16 = this.getResourceAsStream(var15);
               if (var16 != null) {
                  var10 = com.moonsworth.lunar.ichor.util.ORHIICHHOORORCHROCCICIIICCRHHI.toByteArray(var16);
                  break;
               }
            }
         }

         com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH var19 = null;
         if (var10 != null) {
            var19 = new com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var10);
         }

         if (var8 < var7) {
            OCHHHRRCORHOOIICIROCOCIORICCOH[] var21 = new OCHHHRRCORHOOIICIROCOCIORICCOH[var7 - var8];

            for (int var24 = var8; var24 < var7; var24++) {
               var21[var24 - var8] = (OCHHHRRCORHOOIICIROCOCIORICCOH)var6.get(var24);
            }

            boolean var25 = var2 && this.CHRIIHOROHHOHRCROHCHHHRIIOCIOO(var1);
            var19 = this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var21, this.getParent(), var25, var11, var19);
         }

         if (var19 != null && !var19.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
            var19.RRCRCCCOHORHHIIOHCIRCHORIIHOCI(0);
         }

         if (!var2 && var19 != null && var5.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO().CRCCCHICRRCICHCCRHOHRCIIIHOCOH().get("legacy") == Boolean.TRUE) {
            byte[] var22 = this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var19.getClassNode(), true);
            var19.HORHHICRICRIRORRRICCCOOHOHHIHI(com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var22, 0));
         }

         long var23 = System.currentTimeMillis() - var3;
         if (var23 > 0L && CRRCORCHIOCRROCCCHRORCOORCCRCI.HRHHIOHICCHOHHORROOCIRHIHIHOOC) {
            this.CIICOCHROOOORCCICIOIOHIOCCROHR().CRRCCHCRHORCCOOHOOHICIHRHHIOOH().RCICIHOORRHCHOIIHORICORHIROORC.getAndAdd(var23);
            String var26 = Thread.currentThread().getName();
            if (var26.equals("Client thread") || var26.equals("Render thread")) {
               this.CIICOCHROOOORCCICIOIOHIOCCROHR().CRRCCHCRHORCCOOHOOHICIHRHHIOOH().ICHRRHCOIOIRRRCRCRRCOROHOCOIOO.getAndAdd(var23);
            }
         }

         if (var19 == null) {
            throw new ClassNotFoundException(this.getName() + " couldn't find class bytes for " + var1 + " (checked " + var9 + ").");
         } else {
            return var19.getClassNode();
         }
      } catch (Throwable var17) {
         throw var17;
      }
   }

   public HHCOIIRRIHCRORHHOIOOCHHHCHCCRH CHCRRRHICORRHCHROCHIOHRROIRCRR(String var1, boolean var2) {
      try {
         ClassNode var3 = this.CIRIOCHRORICRCHOICCHCOICRCHIIR(var1, var2);
         byte[] var4 = this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var3, true);
         return new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var3.name.replace('/', '.'), var4);
      } catch (Throwable var5) {
         throw var5;
      }
   }

   @Override
   public InputStream getResourceAsStream(String var1) {
      if (RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1)) {
         return null;
      } else {
         ClassLoader var2 = this.getParent();
         InputStream var3;
         if (var2 instanceof IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var4) {
            var3 = var4.HRHIROCHRIHRIROHRIICIOIHICCROH(var1);
         } else {
            var3 = var2.getResourceAsStream(var1);
         }

         return var3 != null ? var3 : super.getResourceAsStream(var1);
      }
   }

   @Override
   public InputStream HRHIROCHRIHRIROHRIICIOIHICCROH(String var1) {
      return this.getResourceAsStream(var1);
   }

   @Override
   public String toString() {
      return "IchorClassLoader(" + this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR + ")";
   }

   @Deprecated
   @Override
   public byte[] get(String var1) {
      try {
         try {
            HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2 = this.CHCRRRHICORRHCHROCHIOHRROIRCRR(var1, true);
            return var2.COCORRCCHHICIIHCHCIRHROIRRCIOC();
         } catch (Exception var3) {
            return null;
         }
      } catch (Throwable var4) {
         throw var4;
      }
   }

   @Override
   public ClassNode getAsNode(String var1) {
      try {
         return this.CIRIOCHRORICRCHOICCHCOICRCHIIR(var1, true);
      } catch (Exception var3) {
         return null;
      }
   }

   @Override
   public ClassNode getAsNode(String var1, int var2) {
      try {
         return this.CIRIOCHRORICRCHOICCHCOICRCHIIR(var1, true);
      } catch (Exception var4) {
         return null;
      }
   }

   @Override
   public Optional<InheritanceProvider.ClassInfo> provide(String var1) {
      return this.RCHCIRROOOOOCOIICRICOCCHRHOORO.provide(var1);
   }

   @Override
   public CRRCORCHIOCRROCCCHRORCOORCCRCI CIICOCHROOOORCCICIOIOHIOCCROHR() {
      return this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH.CIICOCHROOOORCCICIOIOHIOCCROHR();
   }

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var0, CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      return !var0.startsWith("java.")
         && (!var0.startsWith("javax.") || var0.startsWith("javax.script."))
         && (!var0.startsWith("kotlin.") || !var1.hasModule("forge"))
         && !var0.startsWith("jdk.")
         && !var0.startsWith("org.graalvm.")
         && !var0.startsWith("com.oracle.truffle.")
         && !var0.startsWith("com.yourkit.")
         && !var0.startsWith("org.w3c.")
         && !var0.startsWith("org.xml.")
         && !var0.startsWith("com.fasterxml.")
         && !var0.startsWith("com.sun.")
         && !var0.startsWith("sun.")
         && !var0.startsWith("com.apple.laf.")
         && !var0.startsWith("org.objectweb.asm.")
         && !var0.startsWith("com.moonsworth.lunar.genesis.lib.google.common.")
         && !var0.startsWith(OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIHIRRORIOCORCIRHIRIRCOCIHRIIR())
         && !var0.startsWith("javafx.")
         && !ROIROCOIIOOORCOHOCICOIRHICRRHI.contains(var0)
         && !var0.startsWith("net.fabricmc.api.")
         && !var0.startsWith("net.fabricmc.loader.")
         && !var0.startsWith("org.apache.")
         && !var0.startsWith("org.slf4j.")
         && (!var0.startsWith("com.replaymod.lib.") || var0.startsWith("com.replaymod.lib.de.johni0702.minecraft.gui."))
         && !var0.equals("com.moonsworth.lunar.forge.runtime.IForgeLaunchClassLoader");
   }

   private static boolean RHIIROICHHHOIOHCCHICOIROIOCHRC(String var0) {
      return var0.startsWith("com.llamalad7.mixinextras.sugar.impl.ref.generated.");
   }

   public boolean hasClass(String var1) {
      try {
         for (String var4 : this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH
            .CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR,
               this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH.CCCRIROROCORHRRIIOCIOHRCROIOHH(this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR, var1)
            )) {
            String var5 = var4.replace('.', '/') + ".class";
            if (this.getResource(var5) != null) {
               return true;
            }
         }

         return false;
      } catch (Throwable var6) {
         throw var6;
      }
   }

   @Override
   public void addURL(URL var1) {
      try {
         super.addURL(var1);
         com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.getParent(), this.CIICOCHROOOORCCICIOIOHIOCCROHR(), var1
         );
      } catch (Throwable var3) {
         throw var3;
      }
   }

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI var0, String var1) {
      boolean var2 = !var0.CIICOCHROOOORCCICIOIOHIOCCROHR().hasModule("fabric") && !var0.CIICOCHROOOORCCICIOIOHIOCCROHR().hasModule("forge")
         || CCOHHORCCICRIRRIICOOHIRROCIRRC && !HORIHCIOCIOCOHCHHIRICOICCOCHHC;
      return var2 && var1.contains("refmap") && var1.endsWith(".json");
   }

   public static ProtectionDomain RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassLoader var0, ClassLoader var1, String var2, Map<String, ProtectionDomain> var3) {
      long var4 = System.nanoTime();
      ProtectionDomain var6 = OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1, var2, var3);
      long var7 = System.nanoTime();
      CRROROCORRCIRRHIIORHICIRIHICIH.HHRRHORCICCIOCORHHOCOOHCIHCROH += var7 - var4;
      return var6;
   }

   public static ProtectionDomain OROIHROHIRIOOOCCICOOOICHRCOCHI(ClassLoader var0, ClassLoader var1, String var2, Map<String, ProtectionDomain> var3) {
      try {
         String var4 = var2.replace(".", "/").concat(".class");
         URL var5 = var1.getResource(var4);
         if (var5 != null && (var5.getProtocol().equals("file") || var5.getProtocol().equals("jar"))) {
            String var6 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var4);
            if (var6 != null) {
               ProtectionDomain var7 = (ProtectionDomain)var3.get(var6);
               if (var7 != null) {
                  return var7;
               }
            }

            Path var12 = OROIHROHIRIOOOCCICOOOICHRCOCHI(var5, var4);
            Path var8 = IOHOCOCORIIOOCHRHHROCOOIIIHIHO.get(var12);
            if (var8 == null) {
               var8 = var12.toRealPath();
               IOHOCOCORIIOOCHRHHROCOOIIIHIHO.put(var12, var8);
            }

            ProtectionDomain var9 = new ProtectionDomain(new CodeSource(var8.toUri().toURL(), (Certificate[])null), null, var0, null);
            if (var6 != null) {
               ProtectionDomain var10 = var3.putIfAbsent(var6, var9);
               if (var10 != null) {
                  return var10;
               }
            }

            return var9;
         } else {
            return null;
         }
      } catch (Exception var11) {
         HCRCHHIHOICCIORIROIOHCRCIHRCHC.warn("Failed to find codesource for %s: %s %s", var2, var11.getClass().getName(), var11.getMessage());
         return null;
      }
   }

   @Nullable
   private static String RHCIRCIHHHIORORHORCHCOIHCRHRHR(URL var0, String var1) {
      String var2 = var0.getPath();
      if (var0.getProtocol().equals("jar")) {
         int var3 = var2.indexOf("!/");
         return var3 == -1 ? null : var2.substring(0, var3);
      } else {
         return var2.endsWith(var1) ? var2.substring(0, var2.length() - var1.length()) : null;
      }
   }

   private static Path OROIHROHIRIOOOCCICOOOICHRCOCHI(URL var0, String var1) {
      if (var0.openConnection() instanceof JarURLConnection var3) {
         return Paths.get(var3.getJarFileURL().toURI());
      } else {
         URI var4 = var0.toURI();
         String var5 = var4.getPath();
         if (var5.endsWith(var1)) {
            String var6 = var5.substring(0, var5.length() - var1.length());
            URI var7 = new URI(var4.getScheme(), var4.getUserInfo(), var4.getHost(), var4.getPort(), var6, var4.getQuery(), var4.getFragment());
            return Paths.get(var7);
         } else {
            throw new IllegalArgumentException("Could not figure out code source for file '" + var1 + "' in URL '" + var0 + "'!");
         }
      }
   }

   @Generated
   public CCCRIROROCORHRRIIOCIOHRCROIOHH RCHRRRCHHRCHHIICHHCOHICCOIIOIH() {
      return this.RRHCOHHCCCHCCOHORHCCRIHORHOIIH;
   }

   @Generated
   public InheritanceProvider OOOHHOOHRHIOROOOOCOICCHOCIOCOH() {
      return this.RCHCIRROOOOOCOIICRICOCCHRHOORO;
   }

   @Generated
   public OCHHHRRCORHOOIICIROCOCIORICCOH OCHIRIOROIORCIIRICCICORCRRRORR() {
      return this.IORCHIRIOOIOCOHHIOOORIHRRCRIRR;
   }

   @Generated
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      this.ORIICROIIOIRROROCOOIIOIHRHROIC = var1;
   }

   @Generated
   public com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH IOROHHIIHHOIOHCIORIORHRHHRHHCH() {
      return this.ORIICROIIOIRROROCOOIIOIHRHROIC;
   }

   static {
      try {
         Class.forName("com.moonsworth.lunar.magnify.ichor.ParameterAnnotationIchor");
         CCOHHORCCICRIRRIICOOHIRROCIRRC = true;
         HORIHCIOCIOCOHCHHIRICOICCOCHHC = System.getProperty("ichor.fabric.intermediary") != null;
      } catch (ClassNotFoundException var1) {
      }

      HORCOCHIHIRIRIIHCICORICOOIIRHH = new AtomicBoolean(false);
      registerAsParallelCapable();
      List.of(
            com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
            OCHHHRRCORHOOIICIROCOCIORICCOH.class,
            HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.class,
            IchorAPI.class,
            com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            com.moonsworth.lunar.ichor.api.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.class,
            CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
            RCOORCCHCORROOCRICIICHHOIOROOI.class,
            ORHIICHHOORORCHROCCICIIICCRHHI.class,
            CRRCORCHIOCRROCCCHRORCOORCCRCI.class,
            CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            CCCRIROROCORHRRIIOCIOHRCROIOHH.class,
            com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.class,
            com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.class,
            IROORICIORORHHCIRCHOCRHIOOCHHR.class,
            IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            FatalIchorError.class,
            com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            com.moonsworth.lunar.ichor.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            IHCOHCICCORIIRCIRIORIICICHOIRC.class,
            IMixinServiceBootstrap.class,
            com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            Launch.class,
            LaunchClassLoader.class,
            IClassNameTransformer.class,
            IClassTransformer.class,
            ITweaker.class,
            FlawlessFrames.class
         )
         .forEach(var0 -> ROIROCOIIOOORCOHOCICOIRHICRRHI.add(var0.getName()));
      ROIROCOIIOOORCOHOCICOIRHICRRHI.addAll(
         List.of("org.apache.logging.log4j.core.impl.ThreadContextDataInjector", "org.objectweb.asm.commons.RemappingClassAdapter")
      );
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private static final List<String> RCOOHCICRRORCOCRORHHOIOOROIRRC = List.of("com", "google", "common");
      private static final String CHCRIOCOIHIOOOCCOHCRHRRHROHHOO = String.join(".", RCOOHCICRRORCOCRORHHOIOOROIRRC);

      private static String RIHIRRORIOCORCIRHIRIRCOCIHRIIR() {
         return CHCRIOCOIHIOOOCCOHCRHRRHROHHOO;
      }
   }
}
