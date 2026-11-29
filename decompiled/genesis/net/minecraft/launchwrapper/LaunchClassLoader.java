package net.minecraft.launchwrapper;

import com.moonsworth.lunar.ichor.util.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.util.CRROROCORRCIRRHIIORHICIRIHICIH;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.jar.Manifest;

@CRROROCORRCIRRHIIORHICIRIHICIH
@CRRCORCHIOCRROCCCHRORCOORCCRCI
public class LaunchClassLoader extends URLClassLoader {
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected List<URL> sources;
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected ClassLoader parent;
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected final List<IClassTransformer> transformers = new ArrayList<>();
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected Map<String, Class<?>> cachedClasses = new ConcurrentHashMap<>();
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected Set<String> invalidClasses = new HashSet<>();
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected Set<String> classLoaderExceptions = new HashSet<>();
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected Set<String> transformerExceptions = new HashSet<>();
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected Map<String, byte[]> resourceCache = new ConcurrentHashMap<>();
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected Set<String> negativeResourceCache = Collections.newSetFromMap(new ConcurrentHashMap<>());
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected IClassNameTransformer renameTransformer;
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected final ThreadLocal<byte[]> loadBuffer = new ThreadLocal<>();
   @CRROROCORRCIRRHIIORHICIRIHICIH
   protected final Map<Package, Manifest> packageManifests = new HashMap<>();

   public LaunchClassLoader(URL[] var1, ClassLoader var2) {
      super(var1, var2);
      this.sources = new ArrayList<>(Arrays.asList(var1));
      this.parent = var2;
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   public void registerTransformer(String var1) {
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   @Override
   public Class<?> findClass(String var1) {
      return null;
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   public String untransformName(String var1) {
      return this.renameTransformer != null ? this.renameTransformer.unmapClassName(var1) : var1;
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   public String transformName(String var1) {
      return this.renameTransformer != null ? this.renameTransformer.remapClassName(var1) : var1;
   }

   public byte[] runTransformers(String var1, String var2, byte[] var3) {
      return var3;
   }

   @Override
   public void addURL(URL var1) {
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   public List<URL> getSources() {
      return this.sources;
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   public List<IClassTransformer> getTransformers() {
      return this.transformers;
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   public void addClassLoaderExclusion(String var1) {
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   public void addTransformerExclusion(String var1) {
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   public byte[] getClassBytes(String var1) {
      return null;
   }

   @CRROROCORRCIRRHIIORHICIRIHICIH
   public void clearNegativeEntries(Set<String> var1) {
   }
}
