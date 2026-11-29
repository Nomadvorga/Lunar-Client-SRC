package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.client.renderer.PostChainConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
@Mixin({PostChainConfig.class})
public abstract class HRHRHOIHHCROROIOIRHOCRRIROCIRH
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH {
   @Unique
   private List<JsonObject> lunar$passData$v1_21_6 = List.of();

   @Override
   public List<JsonObject> lunar$getPassData$v1_21_6() {
      return this.lunar$passData$v1_21_6;
   }

   @Override
   public void lunar$setPassData$v1_21_6(List<JsonObject> var1) {
      this.lunar$passData$v1_21_6 = var1;
   }
}
