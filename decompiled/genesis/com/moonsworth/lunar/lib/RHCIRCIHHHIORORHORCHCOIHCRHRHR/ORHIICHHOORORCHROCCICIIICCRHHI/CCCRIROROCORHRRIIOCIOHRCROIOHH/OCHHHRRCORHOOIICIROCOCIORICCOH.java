package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHCRRRORCCHCOCRHOIHICRHROHRHO;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public class OCHHHRRCORHOOIICIROCOCIORICCOH extends IIHCRRRORCCHCOCRHOIHICRHROHRHO<Path> {
   private static final long HIOCRHRIHIHIHRCHICCHICICORRRII = 1L;
   private static final boolean OIIHCHIHIICOCOOICRIHOICORIICHI;

   public OCHHHRRCORHOOIICIROCOCIORICCOH() {
      super(Path.class);
   }

   public Path ICRCIICHCHRORCHIHHCRCCICRIIOII(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      if (!var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING)) {
         return (Path)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(Path.class, var1);
      } else {
         String var3 = var1.getText();
         if (var3.indexOf(58) < 0) {
            return Paths.get(var3);
         } else if (OIIHCHIHIICOCOOICRIHOICORIICHI && var3.length() >= 2 && Character.isLetter(var3.charAt(0)) && var3.charAt(1) == ':') {
            return Paths.get(var3);
         } else {
            URI var4;
            try {
               var4 = new URI(var3);
            } catch (URISyntaxException var12) {
               return (Path)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.handledType(), var3, var12);
            }

            try {
               return Paths.get(var4);
            } catch (FileSystemNotFoundException var10) {
               FileSystemNotFoundException var5 = var10;

               try {
                  String var6 = var4.getScheme();

                  for (FileSystemProvider var8 : ServiceLoader.load(FileSystemProvider.class)) {
                     if (var8.getScheme().equalsIgnoreCase(var6)) {
                        return var8.getPath(var4);
                     }
                  }

                  return (Path)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.handledType(), var3, var5);
               } catch (ServiceConfigurationError var9) {
                  var9.addSuppressed(var10);
                  return (Path)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.handledType(), var3, var9);
               }
            } catch (Exception var11) {
               return (Path)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.handledType(), var3, var11);
            }
         }
      }
   }

   static {
      boolean var0 = false;

      for (File var4 : File.listRoots()) {
         String var5 = var4.getPath();
         if (var5.length() >= 2 && Character.isLetter(var5.charAt(0)) && var5.charAt(1) == ':') {
            var0 = true;
            break;
         }
      }

      OIIHCHIHIICOCOOICRIHOICORIICHI = var0;
   }
}
