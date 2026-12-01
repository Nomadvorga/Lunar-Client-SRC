package com.moonsworth.lunar.client.util.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Set;
import lombok.Generated;
import org.apache.commons.io.FilenameUtils;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements FilenameFilter {
   private final Set<String> IRRHROOHCCIIRORIICOHRIOIHRRRHH;

   @Override
   public boolean accept(File var1, String var2) {
      return this.IRRHROOHCCIIRORIICOHRIOIHRRRHH.contains(FilenameUtils.getExtension(var2));
   }

   public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHIHROICRRHCROCIIIOOHIIHICORIH(String... var0) {
      return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set.of(var0));
   }

   @Generated
   private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<String> var1) {
      this.IRRHROOHCCIIRORIICOHRIOIHRRRHH = var1;
   }
}
