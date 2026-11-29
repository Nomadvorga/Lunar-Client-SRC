package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostChainConfig;
import net.minecraft.resources.Identifier;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
public interface HHCOIIRRIHCRORHHOIOOCHHHCHCCRH {
   List<JsonObject> lunar$getPassData$v1_21_6();

   void lunar$setPassData$v1_21_6(List<JsonObject> var1);

   static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(PostChainConfig var0, JsonElement var1) {
      JsonElement var2 = var1.getAsJsonObject().get("passes");
      List var3 = var2 != null && !var2.isJsonNull()
         ? var2.getAsJsonArray().asList().stream().map(var0x -> var0x.getAsJsonObject().deepCopy()).toList()
         : List.of();
      ((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var0).lunar$setPassData$v1_21_6(var3);
   }

   static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(PostChainConfig var0, PostChain var1, Identifier var2) {
      List var3 = ((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var0).lunar$getPassData$v1_21_6();
      if (!var3.isEmpty() && var3.size() != var1.passes.size()) {
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            "Post chain %s has %s passes but %s pass definitions", new Object[]{var2, var1.passes.size(), var3.size()}
         );
      }

      int var4 = Math.min(var3.size(), var1.passes.size());

      for (int var5 = 0; var5 < var4; var5++) {
         if (var1.passes.get(var5) instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6
            )
          {
            var6.bridge$processPassData((JsonObject)var3.get(var5));
         }
      }
   }
}
