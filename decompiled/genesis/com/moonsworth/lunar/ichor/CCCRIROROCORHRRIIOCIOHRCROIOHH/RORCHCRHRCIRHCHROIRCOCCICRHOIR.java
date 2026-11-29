package com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import java.util.Optional;
import org.cadixdev.bombe.analysis.InheritanceProvider;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.model.ClassMapping;

public class RORCHCRHRCIRHCHROIRCOCCICRHOIR implements InheritanceProvider {
   private final InheritanceProvider RCHHIHROCCHRIRIICCOORORHHIRICC;
   private final MappingSet RCOOIRICOIICHRHICRHCRHIOIOOROC;

   public RORCHCRHRCIRHCHROIRCOCCICRHOIR(
      InheritanceProvider var1,
      MappingSet var2,
      com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      this.RCHHIHROCCHRIRIICCOORORHHIRICC = var1;
      this.RCOOIRICOIICHRHICRHCRHIOIOOROC = var2;
   }

   @Override
   public Optional<InheritanceProvider.ClassInfo> provide(String var1) {
      InheritanceProvider.ClassInfo var2 = this.RCHHIHROCCHRIRIICCOORORHHIRICC.provide(var1).orElse(null);
      if (var2 == null) {
         Optional var3 = this.RCOOIRICOIICHRHICRHCRHIOIOOROC.getClassMapping(var1);
         if (var3.isPresent()) {
            ClassMapping var4 = (ClassMapping)var3.get();
            Optional var5 = this.RCHHIHROCCHRIRIICCOORORHHIRICC.provide(var4.getFullDeobfuscatedName());
            if (var5.isPresent()) {
               var2 = (InheritanceProvider.ClassInfo)var5.get();
            }
         }
      }

      return var2 == null ? Optional.empty() : Optional.ofNullable(new ORHIICHHOORORCHROCCICIIICCRHHI(var2, this.RCOOIRICOIICHRHICRHCRHIOIOOROC).lazy());
   }
}
