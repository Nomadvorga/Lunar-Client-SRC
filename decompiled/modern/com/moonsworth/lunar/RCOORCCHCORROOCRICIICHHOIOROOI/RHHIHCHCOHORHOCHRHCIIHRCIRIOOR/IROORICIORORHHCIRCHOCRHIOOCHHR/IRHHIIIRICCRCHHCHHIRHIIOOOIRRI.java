package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.google.gson.JsonObject;
import lombok.Generated;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.util.GsonHelper;
import org.jetbrains.annotations.NotNull;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 27
)
public class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
   implements MetadataSectionSerializer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI> {
   public static final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI IORIHCOIRCCROHRHHOIRHORHHIRIHC = new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI();

   @NotNull
   public String getMetadataSectionName() {
      return "lunar";
   }

   @NotNull
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI ICRCIICHCHRORCHIHHCRCCICRIIOII(
      @NotNull JsonObject var1
   ) {
      return new IHCOHCICCORIIRCIRIORIICICHOIRC(GsonHelper.getAsString(var1, "emissive", null), GsonHelper.getAsBoolean(var1, "emissiveAnimated", true));
   }

   @Generated
   private IRHHIIIRICCRCHHCHHIRHIIOOOIRRI() {
   }
}
