package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.TextComponent;
import java.util.LinkedList;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.player.PlayerRenderer_v1_16_1;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin(
   value = {PlayerRenderer_v1_16_1.class},
   priority = 10100
)
public abstract class COCRRIIORICRHHIIIIORHRCHRIOCHR extends LivingEntityRenderer_v1_16_1<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Inject(
      method = {"renderNameTag$v1_20_5(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IF)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderNameTag$v1_20_5(
      AbstractClientPlayer var1, Component var2, PoseStack var3, MultiBufferSource var4, int var5, float var6, CallbackInfo var7
   ) {
      this.lunar$renderNameTag(var1, var2, var3, var4, var5, var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"renderNameTag$v1_16_1(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderNameTag(AbstractClientPlayer var1, Component var2, PoseStack var3, MultiBufferSource var4, int var5, CallbackInfo var6) {
      this.lunar$renderNameTag(var1, var2, var3, var4, var5, 0.0F, var6);
   }

   @Unique
   private void lunar$renderNameTag(AbstractClientPlayer var1, Component var2, PoseStack var3, MultiBufferSource var4, int var5, float var6, CallbackInfo var7) {
      if (!var1.getDisplayName().getString().isEmpty()) {
         Optional var8 = com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI(
            com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class
         );
         if (var8.isPresent()
            && ((com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8.get())
               .HIHHROOCORHRRCIIHOICORIIOHIORC()) {
            var7.cancel();
         } else {
            LinkedList var9 = new LinkedList();
            if (this.entityRenderDispatcher.distanceToSqr(var1) < 100.0) {
               Scoreboard var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
                  ? Minecraft.getInstance().level.getScoreboard()
                  : var1.getScoreboard$v1_16_1();
               Objective var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
                  ? var10.getDisplayObjective$v1_20_2(DisplaySlot.BELOW_NAME)
                  : var10.getDisplayObjective$v1_16_1(2);
               if (var11 != null) {
                  int var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20
                     ? var10.getOrCreatePlayerScore$v1_20_3((ScoreHolder)var1, var11).get()
                     : var10.getOrCreatePlayerScore$v1_16_1(var1.getScoreboardName(), var11).getScore$v1_16_1();
                  com.moonsworth.lunar.lib.adventure.text.Component var13 = ((TextComponent)com.moonsworth.lunar.lib.adventure.text.Component.text(var12)
                        .append(com.moonsworth.lunar.lib.adventure.text.Component.text(" ")))
                     .append(
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var11.getDisplayName()
                        )
                     );
                  var9.add(var13);
               }
            }

            com.moonsworth.lunar.lib.adventure.text.Component var14 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1)
               .bridge$getDisplayNameComponent();
            var9.add(var14);
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var15 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var1;
            if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var1,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2
               )
               && var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var16
               )
             {
               var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 ? var2.copy$v1_19_pre() : var2.copy$v1_16_1();
               if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.HORHHICRICRIRORRRICCCOOHOHHIHI(
                  var16
               )) {
                  var2.getSiblings()
                     .add(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHIRIHCIOHCOCCRICCOIRHOORCHCIH
                     );
                  var15.bridge$setLunarLogoNameTagWorkaround(true);
               }

               if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RROHRHCCHOHRRRCIOHHIICIRHRICCC(
                  var16
               )) {
                  var2.getSiblings()
                     .add(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHIRIHCIOHCOCCRICCOIRHOORCHCIH
                     );
                  var15.bridge$setLunarBadgeNameTagWorkaround(true);
               }
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
               super.renderNameTag$v1_20_5(var1, (Component)var2, var3, var4, var5, var6);
            } else {
               super.renderNameTag$v1_16_1(var1, (Component)var2, var3, var4, var5);
            }

            var15.bridge$setLunarLogoNameTagWorkaround(false);
            var15.bridge$setLunarBadgeNameTagWorkaround(false);
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.getFont(),
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var1,
               var3,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4,
               var5,
               var9,
               var14
            );
            var7.cancel();
         }
      }
   }
}
