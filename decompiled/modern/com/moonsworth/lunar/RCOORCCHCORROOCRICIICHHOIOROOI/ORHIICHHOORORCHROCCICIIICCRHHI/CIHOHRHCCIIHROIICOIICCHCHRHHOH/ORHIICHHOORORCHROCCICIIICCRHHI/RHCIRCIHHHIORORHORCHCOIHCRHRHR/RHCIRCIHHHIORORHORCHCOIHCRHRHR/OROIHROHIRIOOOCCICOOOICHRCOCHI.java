package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.contents.objects.PlayerSprite;
import net.minecraft.world.item.component.ResolvableProfile;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
public final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private static final AtomicBoolean HORHRHIHORHRHHORIIIHIOCOIRCRIO = new AtomicBoolean();

   public static FormattedText RHCIRCIHHHIORORHORCHCOIHCRHRHR(FormattedText var0) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (!var1.HOOCRRHORRCIOHCRIRORHIIOOIICHC()) {
         return var0;
      } else {
         String var2 = ((Component)var0).getString();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = var1.OIIICHICRIIOCIOOHHRCCRICIRCOCC()
            .RIRHCHOHIRIHOORIORHIHORORORCCC(var2);
         if (var3 != null) {
            GameProfile var5 = (GameProfile)var3.bridge$getGameProfile();
            return var5 != null ? RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, ResolvableProfile.createResolved$v1_21_9(var5)) : var0;
         } else {
            ResolvableProfile var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
            return var4 != null ? RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var4) : var0;
         }
      }
   }

   private static ResolvableProfile RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var0,
      String var1
   ) {
      if (!var0.ROCCOCORICIOOHRIRRHHIOIHICHRRH()) {
         return null;
      } else {
         String var2 = var0.OIIICHICRIIOCIOOHHRCCRICIRCOCC().IOHCHOCIRCHCHCOCCRCRCIROCOICII(var1);
         if (var2 == null) {
            return null;
         } else {
            ResolvableProfile var3 = ResolvableProfile.createUnresolved$v1_21_9(var2);
            CompletableFuture var4 = Minecraft.getInstance().playerSkinRenderCache$v1_21_9().lookup(var3);
            Optional var5 = (Optional)var4.getNow(null);
            if (var5 == null) {
               var4.thenAccept(var0x -> {
                  if (var0x.isEmpty()) {
                     IHHOHCHRRICCIOOHHHRROIHCCOCCIO();
                  }
               });
               return var3;
            } else {
               return var5.isPresent() ? var3 : null;
            }
         }
      }
   }

   private static void IHHOHCHRRICCIOOHHHRROIHCCOCCIO() {
      if (HORHRHIHORHRHHORIIIHIOCOIRCRIO.compareAndSet(false, true)) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$schedule(() -> {
            HORHRHIHORHRHHORIIIHIOCOIRCRIO.set(false);
            CIHCCCICCIHOORHHIIORCHICRIROCI var0 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGuiIngame();
            if (var0 != null) {
               var0.bridge$getChatGUI().bridge$rescaleChat();
            }
         });
      }
   }

   private static FormattedText RHCIRCIHHHIORORHORCHCOIHCRHRHR(FormattedText var0, ResolvableProfile var1) {
      return Component.empty$v1_19_pre()
         .append(Component.object$v1_21_9(new PlayerSprite(var1, true)))
         .append(Component.literal$v1_19_pre(" "))
         .append((Component)var0);
   }

   @Generated
   private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
