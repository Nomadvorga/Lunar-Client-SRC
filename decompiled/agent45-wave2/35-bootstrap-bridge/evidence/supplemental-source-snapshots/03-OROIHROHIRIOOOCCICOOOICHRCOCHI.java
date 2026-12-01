package com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI implements RCOORCCHCORROOCRICIICHHOIOROOI {
   protected String key;
   protected String version;
   protected OCHHHRRCORHOOIICIROCOCIORICCOH IOOCCRRCRCIOCIIOOIIIOHHIIHRRHC;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, String var2, OCHHHRRCORHOOIICIROCOCIORICCOH var3) {
      this.key = var1;
      this.version = var2;
      this.IOOCCRRCRCIOCIIOOIIIOHHIIHRRHC = var3;
   }

   public String getKey() {
      return this.key;
   }

   public String getId() {
      return this.getKey();
   }

   @Nullable
   public String getVersion() {
      return this.version;
   }

   protected List<String> ORHIICHHOORORCHROCCICIIICCRHHI(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      return List.of();
   }

   public List<JsonObject> CIHOHRHCCIIHROIICOIICCHCHRHHOH(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      return List.of();
   }

   public Optional<Path> ORHIICHHOORORCHROCCICIIICCRHHI(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      return var1.CROOHORCRCOOHIOHCROOHICRIOHIIO(this.getKey());
   }

   protected void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
   }

   @Override
   public void loadIchor(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      var1.HIIIOOIHRICHOCIIIOHIHRORICHHHC().add(new OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR());
   }

   public boolean OCHHHRRCORHOOIICIROCOCIORICCOH() {
      return false;
   }

   public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CCCRIROROCORHRRIIOCIOHRCROIOHH {
      @Override
      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         OCHHHRRCORHOOIICIROCOCIORICCOH var1,
         com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2,
         com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var3
      ) {
         if (var1 == OROIHROHIRIOOOCCICOOOICHRCOCHI.this.IOOCCRRCRCIOCIIOOIIIOHHIIHRRHC) {
            var2.registerMixins(OROIHROHIRIOOOCCICOOOICHRCOCHI.this.ORHIICHHOORORCHROCCICIIICCRHHI(var3.RCHRRRCHHRCHHIICHHCOHICCOIIOIH()), false);
            OROIHROHIRIOOOCCICOOOICHRCOCHI.this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3.CIICOCHROOOORCCICIOIOHIOCCROHR());
         }
      }
   }
}
