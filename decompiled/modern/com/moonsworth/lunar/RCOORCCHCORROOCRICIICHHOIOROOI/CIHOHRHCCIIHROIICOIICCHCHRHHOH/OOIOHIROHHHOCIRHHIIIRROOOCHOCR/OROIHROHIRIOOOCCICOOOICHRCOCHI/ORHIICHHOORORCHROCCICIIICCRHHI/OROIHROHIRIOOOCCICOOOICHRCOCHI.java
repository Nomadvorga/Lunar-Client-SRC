package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.lang.reflect.Type;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.status.ServerStatus;
import net.minecraft.network.protocol.status.ServerStatus.Favicon;
import net.minecraft.network.protocol.status.ServerStatus.Players;
import net.minecraft.network.protocol.status.ServerStatus.Serializer;
import net.minecraft.network.protocol.status.ServerStatus.Version;
import net.minecraft.util.GsonHelper;
import org.spongepowered.asm.mixin.Mixin;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 15
)
@Mixin({Serializer.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @WrapMethod(
      method = {"deserialize(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lnet/minecraft/network/protocol/status/ServerStatus;"}
   )
   private ServerStatus lunar$deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3, Operation<ServerStatus> var4) {
      JsonObject var5 = GsonHelper.convertToJsonObject(var1, "status");
      ServerStatus var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16 ? new ServerStatus() : null;
      Component var7;
      if (var5.has("description")) {
         var7 = (Component)var3.deserialize(var5.get("description"), Component.class);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
            var6.setDescription$v1_16_1(var7);
         }
      } else {
         var7 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI().HOHCICRCRCCOIHRHIRCRROIORCCHII("Minecraft Server");
      }

      Players var8 = null;
      if (var5.has("players")) {
         var8 = (Players)var3.deserialize(var5.get("players"), Players.class);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
            var6.setPlayers$v1_16_1(var8);
         }
      }

      Version var9 = null;
      if (var5.has("version")) {
         var9 = (Version)var3.deserialize(var5.get("version"), Version.class);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
            var6.setVersion$v1_16_1(var9);
         }
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         Favicon var10 = null;
         if (var5.has("favicon")) {
            var10 = (Favicon)var3.deserialize(var5.get("favicon"), Favicon.class);
         }

         var6 = new ServerStatus(var7, Optional.ofNullable(var8), Optional.ofNullable(var9), Optional.ofNullable(var10), false);
      } else if (var5.has("favicon")) {
         String var11 = GsonHelper.getAsString(var5, "favicon");
         var6.setFavicon$v1_16_1(var11);
      }

      if (var5.has("lcServer")) {
         String var12 = var5.get("lcServer").getAsString();
         ((CRRCORCHIOCRROCCCHRORCOORCCRCI)var6).setLunarServer(var12);
      }

      return var6;
   }
}
