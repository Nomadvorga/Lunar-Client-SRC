package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalDoubleRef;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.lunarclient.apollo.module.serverrule.ServerRuleModule;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Objects;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.stats.Stat;
import net.minecraft.stats.Stats;
import net.minecraft.stats.StatsCounter;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LocalPlayer.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI extends AbstractClientPlayer {
   @Final
   @Shadow
   public ClientPacketListener connection;

   @Shadow
   public abstract StatsCounter getStats();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"hurt$v1_16_1(Lnet/minecraft/world/damagesource/DamageSource;F)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$entityLivingHurtEvent(DamageSource var1, float var2, CallbackInfoReturnable<Boolean> var3) {
      RORCHCRHRCIRHCHROIRCOCCICRHOIR var4 = (RORCHCRHRCIRHCHROIRCOCCICRHOIR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            RORCHCRHRCIRHCHROIRCOCCICRHOIR.class,
            () -> new RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI)this,
                  (OCHHHRRCORHOOIICIROCOCIORICCOH)var1,
                  var2
               )
         );
      if (var4 != null && var4.isCancelled()) {
         var3.setReturnValue(false);
      }

      if (var2 == 0.0F) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OORCIIHOORHHCIHHHHCRCIRHOHOCOO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI)this,
               false
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"actuallyHurt$v1_16_1(Lnet/minecraft/world/damagesource/DamageSource;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;setHealth(F)V"
      )}
   )
   private void lunar$stopAnimatingOnDamage(DamageSource var1, float var2, CallbackInfo var3) {
      if (var2 > 0.0F) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OORCIIHOORHHCIHHHHCRCIRHOHOCOO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI)this,
               false
            );
      }
   }

   @Inject(
      method = {"crit(Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$criticalStrikeEvent(Entity var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1
               )
         );
      if (var3 != null && var3.isCancelled()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"magicCrit(Lnet/minecraft/world/entity/Entity;)V", "method_7304"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$enchantCriticalStrikeEvent(Entity var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1
               )
         );
      if (var3 != null && var3.isCancelled()) {
         var2.cancel();
      }
   }

   @WrapWithCondition(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;setSprinting(Z)V",
         ordinal = 0
      )}
   )
   private boolean lunar$onSprinting(LocalPlayer var1, boolean var2) {
      return !var2
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CCOHHHOIOIHRRCIIHCRIHCCHIHRIIO().isEnabled()
         || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CCOHHHOIOIHRRCIIHCRIHCCHIHRIIO()
            .RIOCHHCICHRCIRIOOIRRHOHOHCOORI()
            .get();
   }

   @Inject(
      method = {"tick", "tick$v1_19_4"},
      at = {@At("TAIL")}
   )
   private void lunar$cosmeticPostUpdateEvent(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            CIORRIHHOHCOOOHRIIRORCORIIOIRH.class,
            () -> new CIORRIHHOHCOOOHRIIRORCORIIOIRH(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI)this
               )
         );
   }

   @Inject(
      method = {"aiStep()V"},
      at = {@At("HEAD")}
   )
   private void lunar$livingUpdateEvent(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.class, RCIRIOHCCOHCHIHOHIORCIIRCCIIOH::new);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @Inject(
      method = {"chat$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$chatMessageEvents(String var1, CallbackInfo var2) {
      if (var1.startsWith("/")) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     var1
                  )
            );
         if (var3 != null && var3.isCancelled()) {
            var2.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 13
   )
   @Inject(
      method = {"command$v1_19_pre(Ljava/lang/String;Lnet/minecraft/network/chat/Component;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$clientCommandEvent$v1_19_0(String var1, Component var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                  "/" + var1
               )
         );
      if (var4 != null && var4.isCancelled()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 14
   )
   @WrapOperation(
      method = {"sendChat$v1_19_pre", "sendChat$v1_19_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send$v1_16_1(Lnet/minecraft/network/protocol/Packet;)V"
      )}
   )
   private void lunar$sendChatEvent(ClientPacketListener var1, Packet var2, Operation<Void> var3) {
      ServerboundChatPacket var4 = (ServerboundChatPacket)var2;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.IOHHHIRRHCOHIHRIICIHICHCHHCRIH(
         var4.message
      );
      var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({14})
   @Inject(
      method = {"sendCommand$v1_19_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$clientCommandEvent$v1_19_2(String var1, Component var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                  "/" + var1
               )
         );
      if (var4 != null && var4.isCancelled()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({14})
   @Inject(
      method = {"commandUnsigned$v1_19_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$sendUnsignedCommandEvent$v1_19_2(String var1, CallbackInfoReturnable<Boolean> var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                  "/" + var1
               )
         );
      if (var3 != null && var3.isCancelled()) {
         var2.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @WrapWithCondition(
      method = {"handleNetherPortalClient$v1_16_1()V", "handleConfusionTransitionEffect$v1_21_0(Z)V", "handlePortalTransitionEffect$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;setScreen$v1_16_1(Lnet/minecraft/client/gui/screens/Screen;)V"
      )}
   )
   private boolean apollo$handleAntiPortalTraps(Minecraft var1, Screen var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(ServerRuleModule.ANTI_PORTAL_TRAPS))
         .filter(
            var0 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen() instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR
         )
         .isEmpty();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapWithCondition(
      method = {"handlePortalTransitionEffect$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;setScreen$v26_2(Lnet/minecraft/client/gui/screens/Screen;)V"
      )}
   )
   private boolean apollo$handleAntiPortalTraps$v26_2(Gui var1, Screen var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerRuleModule.class)
         .filter(var0 -> (Boolean)var0.getOptions().get(ServerRuleModule.ANTI_PORTAL_TRAPS))
         .filter(
            var0 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen() instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR
         )
         .isEmpty();
   }

   public void awardStat(Stat<?> var1, int var2) {
      this.getStats().increment(this, var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"drop$v1_16_1(Z)Z"},
      at = {@At("HEAD")}
   )
   private void lunar$dropStackStat$HEAD$v1_16_1(
      boolean var1, CallbackInfoReturnable<Boolean> var2, @Share("item") LocalRef<Item> var3, @Share("count") LocalIntRef var4
   ) {
      ItemStack var5;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         var5 = this.inventory.getSelectedItem$v1_21_5();
      } else {
         var5 = this.inventory.getSelected$v1_16_1();
      }

      var3.set(var5.getItem());
      var4.set(var5.getCount());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"drop$v1_16_1(Z)Z"},
      at = {@At("RETURN")}
   )
   private void lunar$dropStackStat$RETURN(
      boolean var1, CallbackInfoReturnable<Boolean> var2, @Share("item") LocalRef<Item> var3, @Share("count") LocalIntRef var4
   ) {
      if ((Boolean)var2.getReturnValue()) {
         Item var5 = (Item)var3.get();
         if (var5 != Items.AIR) {
            this.awardStat(Stats.ITEM_DROPPED.get(var5), var1 ? var4.get() : 1);
         }
      }

      this.awardStat(Stats.DROP);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20
   )
   public void travel(Vec3 var1) {
      double var2 = this.getX();
      double var4 = this.getY();
      double var6 = this.getZ();
      super.travel(var1);
      var2 = this.getX() - var2;
      var4 = this.getY() - var4;
      var6 = this.getZ() - var6;
      if (var2 != 0.0 || var4 != 0.0 || var6 != 0.0) {
         if (!this.isPassenger()) {
            double var8 = Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
            if (this.isSwimming()) {
               int var10 = Math.round((float)var8 * 100.0F);
               if (var10 > 0) {
                  this.awardStat(Stats.SWIM_ONE_CM, var10);
               }
            } else if (this.isEyeInFluid$v1_18_2(FluidTags.WATER$v1_18_2)) {
               int var14 = Math.round((float)var8 * 100.0F);
               if (var14 > 0) {
                  this.awardStat(Stats.WALK_UNDER_WATER_ONE_CM, var14);
               }
            } else if (this.isInWater()) {
               int var15 = Math.round((float)Math.sqrt(var2 * var2 + var6 * var6) * 100.0F);
               if (var15 > 0) {
                  this.awardStat(Stats.WALK_ON_WATER_ONE_CM, var15);
               }
            } else if (this.onClimbable()) {
               if (var4 > 0.0) {
                  this.awardStat(Stats.CLIMB_ONE_CM, (int)Math.round(var4 * 100.0));
               }
            } else if (this.onGround$v1_20_0()) {
               int var16 = Math.round((float)Math.sqrt(var2 * var2 + var6 * var6) * 100.0F);
               if (var16 > 0) {
                  if (this.isSprinting()) {
                     this.awardStat(Stats.SPRINT_ONE_CM, var16);
                  } else if (this.isCrouching()) {
                     this.awardStat(Stats.CROUCH_ONE_CM, var16);
                  } else {
                     this.awardStat(Stats.WALK_ONE_CM, var16);
                  }
               }
            } else if (this.isFallFlying()) {
               int var17 = Math.round((float)var8 * 100.0F);
               this.awardStat(Stats.AVIATE_ONE_CM, var17);
            } else {
               int var18 = Math.round((float)Math.sqrt(var2 * var2 + var6 * var6) * 100.0F);
               if (var18 > 25) {
                  this.awardStat(Stats.FLY_ONE_CM, var18);
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20
   )
   @Inject(
      method = {"rideTick"},
      at = {@At("HEAD")}
   )
   private void lunar$rideTick$HEAD(
      CallbackInfo var1, @Share("prevX") LocalDoubleRef var2, @Share("prevY") LocalDoubleRef var3, @Share("prevZ") LocalDoubleRef var4
   ) {
      var2.set(this.getX());
      var3.set(this.getY());
      var4.set(this.getZ());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20
   )
   @Inject(
      method = {"rideTick"},
      at = {@At("RETURN")}
   )
   public void lunar$rideTick$RETURN(
      CallbackInfo var1, @Share("prevX") LocalDoubleRef var2, @Share("prevY") LocalDoubleRef var3, @Share("prevZ") LocalDoubleRef var4
   ) {
      double var5 = this.getX() - var2.get();
      double var7 = this.getY() - var3.get();
      double var9 = this.getZ() - var4.get();
      if (var5 != 0.0 || var7 != 0.0 || var9 != 0.0) {
         if (this.isPassenger()) {
            int var11 = Math.round((float)Math.sqrt(var5 * var5 + var7 * var7 + var9 * var9) * 100.0F);
            Entity var12 = this.getVehicle();
            if (var12 instanceof AbstractMinecart) {
               this.awardStat(Stats.MINECART_ONE_CM, var11);
            } else if (var12 instanceof Boat) {
               this.awardStat(Stats.BOAT_ONE_CM, var11);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 35 && var12 instanceof Pig) {
               this.awardStat(Stats.PIG_ONE_CM, var11);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 && var12 instanceof net.minecraft.world.entity.animal.pig.Pig) {
               this.awardStat(Stats.PIG_ONE_CM, var11);
            } else if (var12 instanceof AbstractHorse) {
               this.awardStat(Stats.HORSE_ONE_CM, var11);
            } else if (var12 instanceof Strider) {
               this.awardStat(Stats.STRIDER_ONE_CM, var11);
            }
         }
      }
   }

   @Inject(
      method = {"isControlledCamera"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindFixPlayerAnimations(CallbackInfoReturnable<Boolean> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         var1.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @WrapOperation(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyMapping;isDown()Z"
      )}
   )
   @Dynamic
   private boolean lunar$rewindIgnoreSprintKey$v1_16_1(KeyMapping var1, Operation<Boolean> var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         ? false
         : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @WrapOperation(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Input;shift()Z"
      )}
   )
   private boolean lunar$rewindIgnoreSprintKey$v1_21_5(Input var1, Operation<Boolean> var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         ? false
         : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"drop$v1_16_1(Z)Z"},
      at = {@At("HEAD")}
   )
   private void lunar$dropItemEvent$v1_16_1(boolean var1, CallbackInfoReturnable<Boolean> var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRROROCORRCIRRHIIORHICIRIHICIH.class, () -> new CRROROCORRCIRRHIIORHICIRIHICIH(var1));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   @Inject(
      method = {"moveTowardsClosestSpace$v1_16_5(DD)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindSkipCompute(double var1, double var3, CallbackInfo var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > 20L)) {
         var5.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"displayItemActivation$v26_3"},
      at = {@At("HEAD")}
   )
   private void lunar$totemHook(ItemStack var1, CallbackInfo var2) {
      if (Minecraft.getInstance().player != null && Objects.equals(var1.getItem(), Items.TOTEM_OF_UNDYING)) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               CIHCCCICCIHOORHHIIORCHICRIROCI.class, () -> new CIHCCCICCIHOORHHIIORCHICRIROCI(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI())
            );
      }
   }
}
