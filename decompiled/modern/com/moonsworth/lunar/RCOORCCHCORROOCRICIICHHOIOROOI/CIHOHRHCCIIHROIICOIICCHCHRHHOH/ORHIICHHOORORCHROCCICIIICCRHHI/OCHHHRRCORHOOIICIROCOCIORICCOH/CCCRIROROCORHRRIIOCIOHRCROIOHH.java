package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.stats.StatsCounter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.scores.Team;
import org.joml.Vector3d;
import org.jspecify.annotations.NonNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({LocalPlayer.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH
   extends AbstractClientPlayer
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public int sprintTriggerTime;
   @Shadow
   public float jumpRidingScale;
   @Shadow
   public int jumpRidingTicks;
   @Shadow
   public ClientInput input;
   @Final
   @Shadow
   public ClientPacketListener connection;
   @Final
   @Shadow
   public Minecraft minecraft;
   @Final
   @Shadow
   public StatsCounter stats;
   @Shadow
   public float xRotLast;
   @Shadow
   public float yRotLast;
   @Shadow
   public double xLast;
   @Shadow
   public double yLast;
   @Shadow
   public double zLast;
   @Shadow
   public float yBobO;
   @Shadow
   public float xBobO;
   @Shadow
   public float xBob;
   @Shadow
   public float yBob;

   @Shadow
   public abstract String getServerBrand$v1_16_1();

   @Shadow
   public abstract void crit(Entity var1);

   @Shadow
   public abstract void chat$v1_16_1(String var1);

   @Shadow
   public abstract void onUpdateAbilities();

   @Shadow
   public abstract void commandSigned$v1_19_2(String var1, Component var2);

   @Shadow
   public abstract void chatSigned$v1_19_2(String var1, Component var2);

   @Shadow
   public abstract void command$v1_19_pre(String var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Shadow(
      aliases = {"drop"}
   )
   public abstract boolean method_7290(boolean var1);

   @Shadow
   public abstract float getCurrentMood();

   @Shadow
   public abstract boolean isShiftKeyDown();

   public Optional<String> bridge$getClientBrand() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18
         ? Optional.ofNullable(this.getServerBrand$v1_16_1())
         : Optional.ofNullable(this.connection.serverBrand());
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getSendQueue() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.connection;
   }

   public void bridge$sendChatMessage(String var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         if (var1.startsWith("/")) {
            Minecraft.getInstance().getConnection().sendCommand$v1_19_3(var1.substring(1));
         } else {
            Minecraft.getInstance().getConnection().sendChat$v1_19_3(var1);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14) {
         if (var1.startsWith("/")) {
            this.commandSigned$v1_19_2(var1.substring(1), null);
         } else {
            this.chatSigned$v1_19_2(var1, null);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 && var1.startsWith("/")) {
         this.command$v1_19_pre(var1.substring(1));
      } else {
         this.chat$v1_16_1(var1);
      }
   }

   public void bridge$sendCommand(String var1) {
      this.bridge$sendChatMessage(var1);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getMovementInput() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.input;
   }

   public void bridge$setMovementInput(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.input = (ClientInput)var1;
   }

   public void bridge$onCriticalHit(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      this.crit((Entity)var1);
   }

   public void bridge$setSprinting(boolean var1) {
      this.setSprinting(var1);
   }

   public void bridge$pushOutOfBlocks(double var1, double var3, double var5) {
      this.push(var1, var3, var5);
   }

   public void bridge$sendPlayerAbilities() {
      this.onUpdateAbilities();
   }

   public boolean bridge$isRidingHorse() {
      return this.isPassenger() && this.getVehicle() instanceof AbstractHorse;
   }

   public void bridge$sendRidingJumpPacket() {
   }

   public int bridge$getSprintToggleTimer() {
      return this.sprintTriggerTime;
   }

   public void bridge$setSprintToggleTimer(int var1) {
      this.sprintTriggerTime = var1;
   }

   public void bridge$setHorseJumpPowerCounter(int var1) {
      this.jumpRidingTicks = var1;
   }

   public void bridge$setHorseJumpPower(float var1) {
      this.jumpRidingScale = var1;
   }

   public float bridge$getHorseJumpPower() {
      return this.jumpRidingScale;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getOpenContainer() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.containerMenu;
   }

   public int bridge$getHorseJumpPowerCounter() {
      return this.jumpRidingTicks;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getArmor(
      CRROROCORRCIRRHIIORHICIRIHICIH var1
   ) {
      ItemStack var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         var2 = switch (var1) {
            case MAINHAND, OFFHAND -> throw new UnsupportedOperationException("Mainhand/Offhand is invalid slot for method getArmor!");
            case FEET -> this.inventory.getArmor$v1_16_1(0);
            case LEGS -> this.inventory.getArmor$v1_16_1(1);
            case CHEST -> this.inventory.getArmor$v1_16_1(2);
            case HEAD -> this.inventory.getArmor$v1_16_1(3);
            default -> throw new IncompatibleClassChangeError();
         };
      } else {
         var2 = switch (var1) {
            case MAINHAND, OFFHAND -> throw new UnsupportedOperationException("Mainhand/Offhand is invalid slot for method getArmor!");
            case FEET -> this.inventory.equipment$v1_21_5.get(EquipmentSlot.FEET);
            case LEGS -> this.inventory.equipment$v1_21_5.get(EquipmentSlot.LEGS);
            case CHEST -> this.inventory.equipment$v1_21_5.get(EquipmentSlot.CHEST);
            case HEAD -> this.inventory.equipment$v1_21_5.get(EquipmentSlot.HEAD);
            default -> throw new IncompatibleClassChangeError();
         };
      }

      return !var2.equals(ItemStack.EMPTY) && var2.getItem() != Items.AIR ? (IROORICIORORHHCIRCHOCRHIOOCHHR)var2 : null;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getStatsCounter() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.stats;
   }

   public int bridge$getSwingProgress() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? this.swingState$v26_3.ticks - 1 : this.swingTime$v1_16_1;
   }

   public boolean bridge$isSwingInProgress() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? this.swingState$v26_3.isSwinging() : this.swinging$v1_16_1;
   }

   public int bridge$getSwingingArm() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return this.swingState$v26_3.currentSwing == null ? 0 : this.swingState$v26_3.currentSwing.hand().ordinal();
      } else {
         return this.swingingArm$v1_16_1 == null ? 0 : this.swingingArm$v1_16_1.ordinal();
      }
   }

   public void bridge$swingHand(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.swing$v26_3(InteractionHand.values()[var1], SwingAnimation.DEFAULT, false);
      } else {
         this.swing$v1_16_1(InteractionHand.values()[var1]);
      }
   }

   public void bridge$swingHandVisually(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         SwingAnimation var2 = SwingAnimation.DEFAULT;
         this.swingState$v26_3
            .startIfAble(InteractionHand.values()[var1], var2, ((IHCOHCICCORIIRCIRIORIICICHOIRC)this).bridge$getModifiedSwingDuration$v26_3(var2));
      } else if (!this.swinging$v1_16_1
         || this.swingTime$v1_16_1 >= ((IHCOHCICCORIIRCIRIORIICICHOIRC)this).bridge$getCurrentSwingDuration$v1_16_1() / 2
         || this.swingTime$v1_16_1 < 0) {
         this.swingTime$v1_16_1 = -1;
         this.swinging$v1_16_1 = true;
         this.swingingArm$v1_16_1 = InteractionHand.values()[var1];
      }
   }

   public void bridge$setAttackStrengthTicker(int var1) {
      this.attackStrengthTicker = var1;
   }

   public int bridge$getAttackStrengthTicker() {
      return this.attackStrengthTicker;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   public void bridge$setItemSwapTicker(int var1) {
      this.itemSwapTicker$v1_21_11 = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   public int bridge$getItemSwapTicker() {
      return this.itemSwapTicker$v1_21_11;
   }

   public float bridge$getAttackStrengthScale() {
      return this.getAttackStrengthScale(0.0F);
   }

   public float bridge$getCurrentItemAttackStrengthDelay() {
      return this.getCurrentItemAttackStrengthDelay();
   }

   public int bridge$getUsedItemHand() {
      return this.getUsedItemHand().ordinal();
   }

   public void bridge$startUsingItem(int var1) {
      this.startUsingItem(InteractionHand.values()[var1]);
   }

   public void bridge$stopUsingItem() {
      this.stopUsingItem();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getMainHandItemRenderState() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getMainHandItem();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getOffHandItemRenderState() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getOffhandItem();
   }

   public void bridge$drop(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.minecraft.gameMode.dropItem$v26_3((LocalPlayer)this, var1);
      } else {
         this.method_7290(var1);
      }
   }

   public boolean bridge$hasHealth() {
      return !this.isCreative() && !this.bridge$isSpectator();
   }

   public int bridge$getExperienceLevel() {
      return this.experienceLevel;
   }

   public void bridge$closeScreen() {
      this.closeContainer();
   }

   public void bridge$closeContainer() {
      ServerboundContainerClosePacket var1 = new ServerboundContainerClosePacket(this.containerMenu.containerId);
      this.bridge$getSendQueue()
         .bridge$addToSendQueue((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1);
      super.closeContainer();
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getLastReportedLookAngle() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? (COIIHHICRRRHRRCHHOIIORHHICIOOO)Entity.calculateViewVector$v26_3(this.xRotLast, this.yRotLast)
         : (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.calculateViewVector$v1_16_1(this.xRotLast, this.yRotLast);
   }

   public Vector3d bridge$getLastReportedPos() {
      return new Vector3d(this.xLast, this.yLast, this.zLast);
   }

   public boolean bridge$canSeeName(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      if (this == var1) {
         return true;
      } else {
         boolean var2 = !((Player)var1).isInvisibleTo(this);
         Object var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 20 ? this.getTeam$v1_16_1() : ((Player)var1).getTeam$v1_20_3();
         Object var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 20 ? this.getTeam$v1_16_1() : this.getTeam$v1_20_3();
         if (var3 == null) {
            return var2;
         } else {
            switch (var3.getNameTagVisibility()) {
               case ALWAYS:
                  return var2;
               case NEVER:
                  return false;
               case HIDE_FOR_OTHER_TEAMS:
                  return var4 == null ? var2 : var3.isAlliedTo((Team)var4) && (var3.canSeeFriendlyInvisibles() || var2);
               case HIDE_FOR_OWN_TEAM:
                  return var4 == null ? var2 : !var3.isAlliedTo((Team)var4) && var2;
               default:
                  return true;
            }
         }
      }
   }

   public boolean bridge$isPlayerSleeping() {
      return this.isSleeping();
   }

   public float bridge$getSleepProgress() {
      return (float)this.getSleepTimer();
   }

   public float bridge$getCooldown(@NonNull IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      ItemCooldowns var2 = this.getCooldowns();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         return var2.isOnCooldown$v1_16_1((Item)var1.bridge$getItem()) ? var2.getCooldownPercent$v1_16_1((Item)var1.bridge$getItem(), 0.0F) : -1.0F;
      } else {
         return var2.isOnCooldown$v1_21_2((ItemStack)var1) ? var2.getCooldownPercent$v1_21_2((ItemStack)var1, 0.0F) : -1.0F;
      }
   }

   public float bridge$getCurrentMood() {
      return this.getCurrentMood();
   }

   public boolean bridge$isSneaking() {
      return this.input != null && this.isShiftKeyDown();
   }

   public boolean bridge$canEnterStandingPose() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 18
         ? this.canPlayerFitWithinBlocksAndEntitiesWhen$v1_20_2(Pose.STANDING)
         : this.canEnterPose$v1_16_1(Pose.STANDING);
   }
}
