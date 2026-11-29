package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.opengl.GlProgram;
import com.mojang.blaze3d.opengl.GlShaderModule;
import com.mojang.blaze3d.shaders.CompiledShader;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.shaders.CompiledShader.Type;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.serialization.JsonOps;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.HIRRCRHRCICRRCHRRIHROICHCCIRRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.BufferedReader;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.client.renderer.ShaderProgram;
import net.minecraft.client.renderer.ShaderProgramConfig;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.Resource_v1_19_pre;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 32
)
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   public static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR OROIHROHIRIOOOCCICOOOICHRCOCHI(
      String var0,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      ResourceManager var2 = Minecraft.getInstance().getResourceManager();
      Identifier var3 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO(var0, ".json");
      Resource_v1_19_pre var4 = (Resource_v1_19_pre)var2.getResourceStack$v1_19_pre(var3).get(0);
      JsonElement var5 = JsonParser.parseReader(var4.openAsReader());
      JsonObject var6 = var5.getAsJsonObject();
      Identifier var7 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO(var6.get("vertex").getAsString(), ".vsh");
      Identifier var8 = HHRHHOICHCCIIHOOHOHCRRHHOIHCCO(var6.get("fragment").getAsString(), ".fsh");
      String var9 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var7);
      String var10 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var8);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         ShaderProgram var11 = new ShaderProgram(var3, (VertexFormat)var1, ShaderDefines.EMPTY);
         ShaderProgramConfig var12 = (ShaderProgramConfig)ShaderProgramConfig.CODEC.parse(JsonOps.INSTANCE, var5).result().get();
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)HIRRCRHRCICRRCHRRIHROICHCCIRRH.bridge$linkProgram$v1_21_2(
            var11, var12, CompiledShader.compile(var12.vertex(), Type.VERTEX, var9), CompiledShader.compile(var12.fragment(), Type.FRAGMENT, var10)
         );
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)GlProgram.link$v1_21_5(
            GlShaderModule.compile$v1_21_5(var7, ShaderType.VERTEX, var9),
            GlShaderModule.compile$v1_21_5(var8, ShaderType.FRAGMENT, var10),
            (VertexFormat)var1,
            var0
         );
      }
   }

   private static String RHCIRCIHHHIORORHORCHCOIHCRHRHR(ResourceManager var0, Identifier var1) {
      Resource_v1_19_pre var2 = (Resource_v1_19_pre)var0.getResourceStack$v1_19_pre(var1).get(0);

      String var4;
      try (BufferedReader var3 = var2.openAsReader()) {
         var4 = var3.lines().collect(Collectors.joining("\n"));
      }

      return var4;
   }

   private static Identifier HHRHHOICHCCIIHOOHOHCRRHHOIHCCO(String var0, String var1) {
      return Identifier.newInstance("minecraft", "shaders/core/" + var0 + var1);
   }
}
