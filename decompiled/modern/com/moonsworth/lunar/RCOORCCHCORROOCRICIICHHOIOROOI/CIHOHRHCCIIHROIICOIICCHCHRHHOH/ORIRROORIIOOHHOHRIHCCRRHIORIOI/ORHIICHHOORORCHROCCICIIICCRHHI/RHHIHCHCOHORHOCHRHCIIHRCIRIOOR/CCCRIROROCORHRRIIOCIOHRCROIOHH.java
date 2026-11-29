package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_16_1;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_20_0;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_21_0;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_21_2;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Player.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH
   extends LivingEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Unique
   @Nullable
   private com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$cosmetics;
   @Final
   @Shadow
   public GameProfile gameProfile;
   @Final
   @Shadow
   public Abilities abilities;
   @Final
   @Shadow
   public Inventory inventory;
   @Unique
   private boolean lunar$nametagWorkaround = false;
   @Unique
   private boolean lunar$badgeWorkaround = false;

   @Shadow
   public abstract boolean isSpectator();

   @Shadow
   public abstract Component getName();

   @Shadow
   public abstract FoodData getFoodData();

   @Shadow
   public abstract boolean canEat(boolean var1);

   @Shadow
   public abstract double entityInteractionRange$v1_20_5();

   @Shadow
   public abstract double blockInteractionRange$v1_20_5();

   @Shadow
   public abstract HumanoidArm getMainArm$v1_16_1();

   @Shadow
   public abstract void setClientLoaded$v1_21_4(boolean var1);

   protected CCCRIROROCORHRRIIOCIOHRCROIOHH(EntityType<? extends LivingEntity> var1, Level var2) {
      super(var1, var2);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getPlayerCapabilities() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.abilities;
   }

   public boolean bridge$isSpectator() {
      return this.isSpectator();
   }

   public boolean bridge$isBlocking() {
      return this.isBlocking();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getInventory() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.inventory;
   }

   public void bridge$openInventory() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16) {
         Minecraft.getInstance().setScreen$v1_16_1(new InventoryScreen_v1_16_1((Player)this));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
         Minecraft.getInstance().setScreen$v1_16_1(new InventoryScreen_v1_20_0((Player)this));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         Minecraft.getInstance().setScreen$v1_16_1(new InventoryScreen_v1_21_0((Player)this));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
         Minecraft.getInstance().setScreen$v1_16_1(new InventoryScreen_v1_21_2((Player)this));
      } else {
         Minecraft.getInstance().gui.setScreen$v26_2(new InventoryScreen_v1_21_2((Player)this));
      }
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getCurrentEquippedItem() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
         this.getMainHandItem()
      );
   }

   public int bridge$getCurrentEquippedItemIndex() {
      return this.inventory.selected;
   }

   public void bridge$setCurrentEquippedItemIndex(int var1) {
      this.inventory.selected = var1;
   }

   public boolean bridge$isSprinting() {
      return this.isSprinting();
   }

   public void bridge$preparePlayerToSpawn() {
      this.setPose(Pose.STANDING);
      this.setHealth(this.getMaxHealth());
      this.deathTime = 0;
   }

   public float bridge$getItemProgress() {
      if (this.useItem != null && !this.useItem.isEmpty()) {
         float var1;
         if (this.useItem.getItem() == Items.BOW) {
            var1 = 20.0F;
         } else if (this.useItem.getItem() == Items.CROSSBOW) {
            var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23
               ? (float)CrossbowItem.getChargeDuration$v1_16_1(this.useItem)
               : (float)CrossbowItem.getChargeDuration$v1_21_0(this.useItem, this);
            var1 += 3.0F;
         } else if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.useItem.getItem())
            .bridge$isTrident()) {
            var1 = 10.0F;
         } else {
            var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23
               ? (float)this.useItem.getUseDuration$v1_16_1()
               : (float)this.useItem.getUseDuration$v1_21_0(this);
         }

         return var1 == 0.0F ? 0.0F : Math.min(1.0F, (float)this.getTicksUsingItem() / var1);
      } else {
         return 0.0F;
      }
   }

   public int bridge$getItemInUseCount() {
      return this.useItemRemaining;
   }

   public int bridge$getTicksUsingItem() {
      return this.getTicksUsingItem();
   }

   public float bridge$getBedOrientationInDegrees() {
      Direction var1 = this.getBedOrientation();
      if (var1 != null) {
         return switch (var1) {
            case NORTH -> 270.0F;
            case SOUTH -> 90.0F;
            case EAST -> 180.0F;
            case WEST, DOWN, UP -> 0.0F;
            default -> throw new IncompatibleClassChangeError();
         };
      } else {
         return 0.0F;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getFoodStats() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getFoodData();
   }

   public boolean bridge$isUsingItem() {
      return this.isUsingItem();
   }

   public void bridge$setFlyToggleTimer(int var1) {
   }

   public double bridge$getMovementSpeedAttribute() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? this.getAttributeValue$v1_19_3(Attributes.MOVEMENT_SPEED$v1_20_5)
         : this.getAttributeValue$v1_16_1(Attributes.MOVEMENT_SPEED$v1_16_1);
   }

   public double bridge$getAttackDamageAttribute() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? this.getAttributeValue$v1_19_3(Attributes.ATTACK_DAMAGE$v1_20_5)
         : this.getAttributeValue$v1_16_1(Attributes.ATTACK_DAMAGE$v1_16_1);
   }

   public Optional<IROORICIORORHHCIRCHOCRHIOOCHHR> bridge$getItemInUse() {
      return this.useItem == ItemStack.EMPTY ? Optional.empty() : Optional.of((IROORICIORORHHCIRCHOCRHIOOCHHR)this.useItem);
   }

   public int bridge$getItemInUseDuration() {
      return this.getUseItemRemainingTicks();
   }

   public boolean bridge$canEat(boolean var1) {
      return this.canEat(var1);
   }

   public boolean bridge$isFlying() {
      return this.abilities.flying;
   }

   public boolean bridge$isJumping() {
      return this.jumping;
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getPickResult() {
      return null;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getGameProfile() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.gameProfile;
   }

   public String bridge$getName() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         this.gameProfile
      );
   }

   public void bridge$addChatMessage(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOHIOCIRORCOORIRHHOORIIICCIHCR();
      if (!var2.isEnabled() || !(Boolean)var2.OIRHIRCIHORROORHHIOROIRIIHRCRR().get()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
            this.sendMessage$v1_16_1((Component)var1, this.getUUID());
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            this.sendSystemMessage$v1_19_pre((Component)var1);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            Minecraft.getInstance().gui.getChat$v1_16_1().addMessage$v1_16_1((Component)var1);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
            Minecraft.getInstance().gui.getChat$v1_16_1().addClientSystemMessage$v26_1((Component)var1);
         } else {
            Minecraft.getInstance().gui.hud$v26_2.getChat().addClientSystemMessage$v26_1((Component)var1);
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getArmor(
      CRROROCORRCIRRHIIORHICIRIHICIH var1
   ) {
      ItemStack var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         EquipmentSlot var3 = switch (var1) {
            case MAINHAND -> EquipmentSlot.MAINHAND;
            case OFFHAND -> EquipmentSlot.OFFHAND;
            case FEET -> EquipmentSlot.FEET;
            case LEGS -> EquipmentSlot.LEGS;
            case CHEST -> EquipmentSlot.CHEST;
            case HEAD -> EquipmentSlot.HEAD;
            default -> throw new IncompatibleClassChangeError();
         };
         var2 = (ItemStack)this.inventory.equipment$v1_21_5.items.get(var3);
      } else {
         byte var4 = switch (var1) {
            case MAINHAND, OFFHAND -> throw new UnsupportedOperationException("Mainhand/Offhand is invalid slot for method getArmor!");
            case FEET -> 0;
            case LEGS -> 1;
            case CHEST -> 2;
            case HEAD -> 3;
            default -> throw new IncompatibleClassChangeError();
         };
         var2 = this.inventory.getArmor$v1_16_1(var4);
      }

      return var2 != null && !var2.equals(ItemStack.EMPTY) && var2.getItem() != Items.AIR ? (IROORICIORORHHCIRCHOCRHIOOCHHR)var2 : null;
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getServerSkinTexture() {
      ClientPacketListener var1 = Minecraft.getInstance().getConnection();
      if (var1 == null) {
         return null;
      } else {
         PlayerInfo var2 = var1.getPlayerInfo(this.uuid);
         if (var2 == null) {
            return null;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 18) {
            return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
               ? (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var2.getSkin$v1_20_2().body$v1_21_9().texturePath()
               : (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var2.getSkin$v1_20_2().texture$v1_20_2;
         } else {
            return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var2.getSkinLocation$v1_16_1();
         }
      }
   }

   public void bridge$setLunarLogoNameTagWorkaround(boolean var1) {
      this.lunar$nametagWorkaround = var1;
   }

   public void bridge$setLunarBadgeNameTagWorkaround(boolean var1) {
      this.lunar$badgeWorkaround = var1;
   }

   @Inject(
      method = {"getDisplayName"},
      at = {@At("RETURN")}
   )
   private void lunar$getDisplayName(CallbackInfoReturnable<Component> var1) {
      if (this.lunar$nametagWorkaround) {
         ((Component)var1.getReturnValue())
            .getSiblings()
            .add(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHIRIHCIOHCOCCRICCOIRHOORCHCIH
            );
      }

      if (this.lunar$badgeWorkaround) {
         ((Component)var1.getReturnValue())
            .getSiblings()
            .add(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHIRIHCIOHCOCCRICCOIRHOORCHCIH
            );
      }
   }

   public double bridge$blockInteractionRange() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return this.blockInteractionRange$v1_20_5();
      } else {
         MultiPlayerGameMode var1 = ((Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()).gameMode;
         return var1.hasFarPickRange$v1_16_1() ? 6.0 : (double)var1.getPickRange$v1_16_1();
      }
   }

   public double bridge$entityInteractionRange() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return this.entityInteractionRange$v1_20_5();
      } else {
         MultiPlayerGameMode var1 = ((Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()).gameMode;
         return var1.hasFarPickRange$v1_16_1() ? 6.0 : 3.0;
      }
   }

   public double bridge$entityAttackRange() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         ItemStack var1 = this.getActiveItem$v1_21_11();
         AttackRange var2 = (AttackRange)((DataComponentHolder)var1).get(DataComponents.ATTACK_RANGE$v1_21_11);
         if (var2 == null) {
            var2 = AttackRange.defaultFor(this);
         }

         return (double)var2.effectiveMaxRange(this);
      } else {
         return this.bridge$entityInteractionRange();
      }
   }

   public boolean bridge$hasCosmetics() {
      return this.lunar$cosmetics != null;
   }

   public <C> C bridge$getCosmetics() {
      if (!this.bridge$hasCosmetics()) {
         this.lunar$cosmetics = new com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.bridge$getUniqueID()
         );
      }

      return (C)this.lunar$cosmetics;
   }

   public <C> void bridge$withCosmetics(@Nullable C var1, Runnable var2) {
      com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = this.lunar$cosmetics;

      try {
         this.lunar$cosmetics = (com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
         var2.run();
      } finally {
         this.lunar$cosmetics = var3;
      }
   }

   public boolean bridge$isEmoting() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OORCIIHOORHHCIHHHHCRCIRHOHOCOO().HIRRCRHRCICRRCHRRIHROICHCCIRRH(this);
   }

   @Nullable
   public <C> C bridge$getEmoteController() {
      return (C)com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRHIRHIICRICHHIORIORIORRRIHRC(
         this
      );
   }

   public <C> List<C> bridge$getWornCosmetics() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .COCOCIHIROOCIOIIROROOHROHIHCOR()
         .HHOCCRHIIHHCOCRHHCCICROIHRORCC(this.bridge$getUniqueID());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getClothCloakState() {
      throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         "bridge$getClothCloakState() should only be called from the render state!"
      );
   }

   public boolean bridge$isSkinTextureUploaded() {
      return false;
   }

   public boolean bridge$isDummySelf() {
      if (this instanceof CRHHIICHIHHRROHRRHCORCOHRCHCIO var1
         && var1.getDummyPlayerType() == com.moonsworth.lunar.client.util.CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.SELF) {
         return true;
      }

      return false;
   }

   public boolean bridge$isDummyMannequin() {
      if (this instanceof CRHHIICHIHHRROHRRHCORCOHRCHCIO var1
         && var1.getDummyPlayerType() == com.moonsworth.lunar.client.util.CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.MANNEQUIN) {
         return true;
      }

      return false;
   }

   public boolean bridge$isSelf() {
      return this.bridge$getGameProfile()
         .bridge$getId()
         .equals(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getSession().bridge$getProfile().bridge$getId());
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBakedHelmetModel() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         return null;
      } else {
         IROORICIORORHHCIRCHOCRHIOOCHHR var1 = (IROORICIORORHHCIRCHOCRHIOOCHHR)this.bridge$getArmor(CRROROCORRCIRRHIIORHICIRIHICIH.HEAD);
         if (var1 != null && !var1.bridge$isEmpty()) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI var2 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
               .bridge$getRenderItem();
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.OHHCIORHRIIHICHIROOICRRCRHRHOC();
            return var3 == null ? null : var2.bridge$getModel(var1, var3, this);
         } else {
            return null;
         }
      }
   }

   public boolean bridge$isMainHandSwapped() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? ((Avatar)this).getMainArm() == HumanoidArm.LEFT : this.getMainArm$v1_16_1() == HumanoidArm.LEFT;
   }

   public void bridge$setUseItem(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      this.useItem = (ItemStack)var1;
   }

   public void bridge$setUseItemRemaining(int var1) {
      this.useItemRemaining = var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getOffHandItemRenderState() {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)this.getOffhandItem();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getMainHandItemRenderState() {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)this.getMainHandItem();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 34
   )
   public void bridge$setClientLoaded(boolean var1) {
      this.setClientLoaded$v1_21_4(var1);
   }
}
