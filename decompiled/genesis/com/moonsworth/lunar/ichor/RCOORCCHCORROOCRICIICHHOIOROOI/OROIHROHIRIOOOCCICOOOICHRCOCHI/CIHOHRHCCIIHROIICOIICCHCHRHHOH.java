package com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.MixinExtrasBootstrap;
import com.moonsworth.lunar.ichor.util.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import net.minecraft.launchwrapper.Launch;
import org.spongepowered.asm.launch.MixinBootstrap;
import org.spongepowered.asm.launch.platform.MainAttributes;
import org.spongepowered.asm.launch.platform.container.ContainerHandleURI;
import org.spongepowered.asm.launch.platform.container.ContainerHandleVirtual;
import org.spongepowered.asm.launch.platform.container.IContainerHandle;
import org.spongepowered.asm.logging.ILogger;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.Mixins;
import org.spongepowered.asm.mixin.transformer.MixinProxyImpl;
import org.spongepowered.asm.service.IAdviceProvider;
import org.spongepowered.asm.service.IClassBytecodeProvider;
import org.spongepowered.asm.service.IClassProvider;
import org.spongepowered.asm.service.IClassTracker;
import org.spongepowered.asm.service.IFeatureValidator;
import org.spongepowered.asm.service.IMixinAuditTrail;
import org.spongepowered.asm.service.ITransformerProvider;
import org.spongepowered.asm.service.MixinServiceAbstract;
import org.spongepowered.asm.util.Files;
import org.spongepowered.include.com.google.common.collect.ImmutableList;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends MixinServiceAbstract {
   private static final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CRIRIRIHICCRIIIORIIOICICOICOIH = new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI("Genesis/IchorMixinService");
   private final com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI ROCHHICHCRCOIOCROORRRCCICRRHOR;
   private final ORHIICHHOORORCHROCCICIIICCRHHI OCRCIIIOHCOCOCCRHCICRICICHICHH;
   private final OROIHROHIRIOOOCCICOOOICHRCOCHI IOHOHOHIHHRIRORICOIIICOORHRRIO;

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      ClassLoader var1 = this.getClass().getClassLoader();
      if (var1 instanceof com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         this.ROCHHICHCRCOIOCROORRRCCICRRHOR = var2.OIOOHICCCROHHHCRHCHROHROIIHCHC();
         this.OCRCIIIOHCOCOCCRHCICRICICHICHH = new ORHIICHHOORORCHROCCICIIICCRHHI();
         this.IOHOHOHIHHRIRORICOIIICOORHRRIO = new OROIHROHIRIOOOCCICOOOICHRCOCHI(this.ROCHHICHCRCOIOCROORRRCCICRRHOR);
      } else {
         throw new IllegalStateException("Loading IchorMixinService outside of an IchorPipeline? " + var1.getClass().getName());
      }
   }

   @Override
   public String getName() {
      return "Ichor";
   }

   @Override
   public boolean isValid() {
      return MixinBootstrap.class.getClassLoader() instanceof com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI;
   }

   @Override
   public void prepare() {
      try {
         Field var1 = this.getClass().getSuperclass().getDeclaredField("sideName");
         var1.setAccessible(true);
         var1.set(this, MixinEnvironment.Side.CLIENT.name());
      } catch (Throwable var2) {
         throw var2;
      }
   }

   @Override
   public MixinEnvironment.Phase getInitialPhase() {
      return MixinEnvironment.Phase.PREINIT;
   }

   @Override
   public void init() {
      if (this.ROCHHICHCRCOIOCROORRRCCICRRHOR.IOROHHIIHHOIOHCIORIORHRHHRHHCH() == null) {
         super.init();
         Mixins.registerErrorHandlerClass(com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class.getName());
         this.ROCHHICHCRCOIOCROORRRCCICRRHOR
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               new MixinProxyImpl(
                  this.ROCHHICHCRCOIOCROORRRCCICRRHOR,
                  this.ROCHHICHCRCOIOCROORRRCCICRRHOR
                        .CIICOCHROOOORCCICIOIOHIOCCROHR()
                        .ORCHHCRRIRCCHOCCIIOOCCCRCROIIO()
                        .CRCCCHICRRCICHCCRHOHRCIIIHOCOH()
                        .get("legacy")
                     == Boolean.TRUE
               )
            );
         CRIRIRIHICCRIIIORIIOICICOICOIH.info(
            "Initializing MixinExtras " + MixinExtrasBootstrap.getVersion() + " in " + this.getClass().getClassLoader().getName()
         );
         MixinExtrasBootstrap.init();
      }
   }

   @Override
   public IClassProvider getClassProvider() {
      return this.OCRCIIIOHCOCOCCRHCICRICICHICHH;
   }

   @Override
   public IClassBytecodeProvider getBytecodeProvider() {
      return this.IOHOHOHIHHRIRORICOIIICOORHRRIO;
   }

   @Override
   public ITransformerProvider getTransformerProvider() {
      return null;
   }

   @Override
   public IClassTracker getClassTracker() {
      return null;
   }

   @Override
   public IMixinAuditTrail getAuditTrail() {
      return null;
   }

   @Override
   public IFeatureValidator getFeatureValidator() {
      return IFeatureValidator.ALLOW_ALL;
   }

   @Override
   public IAdviceProvider getAdviceProvider() {
      return IAdviceProvider.GENERIC;
   }

   @Override
   public Collection<String> getPlatformAgents() {
      return (Collection<String>)(this.ROCHHICHCRCOIOCROORRRCCICRRHOR.CIICOCHROOOORCCICIOIOHIOCCROHR().hasModule("forge")
         ? List.of("org.spongepowered.asm.launch.platform.MixinPlatformAgentFMLLegacy")
         : new ArrayList<>());
   }

   @Override
   public IContainerHandle getPrimaryContainer() {
      try {
         URL var1 = this.getClass().getProtectionDomain().getCodeSource().getLocation();
         if (var1 != null) {
            URI var2 = var1.toURI();

            try {
               Paths.get(var2);
            } catch (FileSystemNotFoundException var6) {
               try {
                  FileSystems.newFileSystem(var2, new HashMap<>());
                  CRIRIRIHICCRIIIORIIOICICOICOIH.info("Making file system for %s", var2);
               } catch (IOException var5) {
                  CRIRIRIHICCRIIIORIIOICICOICOIH.warn("Failed to make file system for %s", var2);
               }
            }

            return new ContainerHandleURI(var2);
         }
      } catch (URISyntaxException var7) {
      }

      return new ContainerHandleVirtual(this.getName());
   }

   @Override
   public InputStream getResourceAsStream(String var1) {
      return MixinBootstrap.class.getClassLoader().getResourceAsStream(var1);
   }

   @Override
   public MixinEnvironment.CompatibilityLevel getMinCompatibilityLevel() {
      return this.getMaxCompatibilityLevel();
   }

   @Override
   public MixinEnvironment.CompatibilityLevel getMaxCompatibilityLevel() {
      return MixinEnvironment.CompatibilityLevel.JAVA_21;
   }

   @Override
   protected ILogger createLogger(String var1) {
      ClassLoader var2 = MixinBootstrap.class.getClassLoader();
      if (var2 instanceof com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI var3) {
         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR("Ichor/" + var1, var3.OIOOHICCCROHHHCRHCHROHROIIHCHC().OCHIRIOROIORCIIRICCICORCRRRORR());
      } else {
         throw new IllegalStateException("Loading IchorMixinService outside of an IchorPipeline? " + var2.getClass().getName());
      }
   }

   @Override
   public Collection<IContainerHandle> getMixinContainers() {
      ImmutableList.Builder var1 = ImmutableList.builder();
      if (this.ROCHHICHCRCOIOCROORRRCCICRRHOR.CIICOCHROOOORCCICIOIOHIOCCROHR().hasModule("forge")) {
         this.getContainersFromClassPath(var1);
      }

      this.getContainersFromAgents(var1);
      return var1.build();
   }

   private void getContainersFromClassPath(ImmutableList.Builder<IContainerHandle> var1) {
      if (Launch.classLoader != null) {
         URL[] var2 = Launch.classLoader.getSources().toArray(new URL[0]);
         String var3 = "org.spongepowered.asm.launch.MixinTweaker";

         for (URL var7 : var2) {
            try {
               URI var8 = var7.toURI();
               CRIRIRIHICCRIIIORIIOICICOICOIH.info("Scanning %s for mixin tweaker", var8);
               if ("file".equals(var8.getScheme()) && Files.toFile(var8).exists()) {
                  MainAttributes var9 = MainAttributes.of(var8);
                  String var10 = var9.get("TweakClass");
                  if (var3.equals(var10)) {
                     var1.add(new ContainerHandleURI(var8));
                  }
               }
            } catch (Exception var11) {
               var11.printStackTrace();
            }
         }
      }
   }
}
