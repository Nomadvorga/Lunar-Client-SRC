package com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ichor.util.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public record OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   private final OCHHHRRCORHOOIICIROCOCIORICCOH OIHHIOHORCHRICOHHOIORIHCIIROOI;
   private final Map<String, byte[]> CRICHOOIIOHOCCOCOROHHORHHRROIH;
   private final Predicate<String> IHROCCRCHCOORIRHORIIRIRHOHRRHC;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(OCHHHRRCORHOOIICIROCOCIORICCOH var1, Map<String, byte[]> var2, Predicate<String> var3) {
      this.OIHHIOHORCHRICOHHOIORIHCIIROOI = var1;
      this.CRICHOOIIOHOCCOCOROHHORHHRROIH = var2;
      this.IHROCCRCHCOORIRHORIIRIRHOHRRHC = var3;
   }

   public Optional<RHCIRCIHHHIORORHORCHCOIHCRHRHR> CIRIOCHRORICRCHOICCHCOICRCHIIR(Collection<String> var1) {
      for (String var3 : var1) {
         String var4 = var3.replace("/", ".");
         if (this.IHROCCRCHCOORIRHORIIRIRHOHRRHC.test(var4)) {
            byte[] var5 = this.CRICHOOIIOHOCCOCOROHHORHHRROIH.get(var4);
            if (var5 != null) {
               return Optional.of(new RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OIHHIOHORCHRICOHHOIORIHCIIROOI, var4, var5));
            }
         }
      }

      return Optional.empty();
   }

   public static OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH var0, Path var1, Predicate<String> var2) {
      Map var3 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      return new OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var3, var2);
   }

   public OCHHHRRCORHOOIICIROCOCIORICCOH OOCCIOOORCOCOIRORRRCROOIIOHICH() {
      return this.OIHHIOHORCHRICOHHOIORIHCIIROOI;
   }

   public Map<String, byte[]> HRHRIIHICRRCOOIOHCHCHRORHHHCHI() {
      return this.CRICHOOIIOHOCCOCOROHHORHHRROIH;
   }

   public Predicate<String> RRCROORHCCIRHIIHOHHOHORCIRCCOI() {
      return this.IHROCCRCHCOORIRHORIIRIRHOHRRHC;
   }
}
