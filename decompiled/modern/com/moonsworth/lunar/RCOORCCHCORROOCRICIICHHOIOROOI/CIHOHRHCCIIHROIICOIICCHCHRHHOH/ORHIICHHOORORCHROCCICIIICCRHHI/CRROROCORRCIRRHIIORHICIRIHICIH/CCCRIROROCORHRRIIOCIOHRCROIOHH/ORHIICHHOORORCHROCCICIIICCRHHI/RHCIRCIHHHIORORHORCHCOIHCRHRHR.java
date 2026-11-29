package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.entity.ClientMannequin;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.PlayerSkin;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({AvatarRenderState.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends HumanoidRenderState
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR,
   com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   public boolean isSpectator;
   @Shadow
   public int id;
   @Shadow
   public String name$v1_21_2;
   @Shadow
   public boolean showHat;
   @Shadow
   public boolean showJacket;
   @Shadow
   public boolean showLeftPants;
   @Shadow
   public boolean showRightPants;
   @Shadow
   public boolean showLeftSleeve;
   @Shadow
   public boolean showRightSleeve;
   @Shadow
   public boolean showCape;
   @Shadow
   public PlayerSkin skin;
   @Final
   @Shadow
   public ItemStackRenderState heldOnHead$v1_21_4;
   @Unique
   @Nullable
   private com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$cosmetics;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$type;
   @Unique
   private String lunar$name;
   @Unique
   private UUID lunar$uuid;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$aabb;
   @Unique
   @Nullable
   private RROHRHCCHOHRRRCIOHHIICIRHRICCC lunar$locationSkin;
   @Unique
   @Nullable
   private RROHRHCCHOHRRRCIOHHIICIRHRICCC lunar$defaultLocationSkin;
   @Unique
   private boolean lunar$isSkinTextureUploaded;
   @Unique
   @Nullable
   private com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$emoteController;
   @Unique
   @Nullable
   private List<com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> lunar$wornCosmetics;
   @Unique
   @Nullable
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$clothCloakState;
   @Unique
   private boolean lunar$badgeWorkaround;
   @Unique
   private boolean lunar$nametagWorkaround;

   public String bridge$getSkinType() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.skin.model$v1_21_9().legacyServicesId : this.skin.model$v1_20_2.id();
   }

   public boolean bridge$isSpectator() {
      return this.isSpectator;
   }

   public int bridge$getEntityId() {
      return this.id;
   }

   public String bridge$getName() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.lunar$name : this.name$v1_21_2;
   }

   public boolean bridge$isUsingItem() {
      return this.isUsingItem;
   }

   public boolean bridge$isRiding() {
      return this.isPassenger;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getMainHandItemRenderState() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getMainHandItemState$v1_21_11();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getMainHandItem$v1_21_4()
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getMainHandItem$v1_21_2();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getOffHandItemRenderState() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)(
            this.mainArm == HumanoidArm.RIGHT ? this.leftHandItemState$v1_21_11 : this.rightHandItemState$v1_21_11
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)(
               this.mainArm == HumanoidArm.RIGHT ? this.leftHandItem$v1_21_4 : this.rightHandItem$v1_21_4
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)(
               this.mainArm$v1_21_2 == HumanoidArm.RIGHT ? this.leftHandItem$v1_21_2 : this.rightHandItem$v1_21_2
            );
      }
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getChestItem() {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)(this.chestEquipment.isEmpty() ? null : this.chestEquipment);
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getLegsItem() {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)(this.legsEquipment.isEmpty() ? null : this.legsEquipment);
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getFeetItem() {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)(this.feetEquipment.isEmpty() ? null : this.feetEquipment);
   }

   public boolean bridge$showHat() {
      return this.showHat;
   }

   public boolean bridge$showJacket() {
      return this.showJacket;
   }

   public boolean bridge$showLeftPants() {
      return this.showLeftPants;
   }

   public boolean bridge$showRightPants() {
      return this.showRightPants;
   }

   public boolean bridge$showLeftSleeve() {
      return this.showLeftSleeve;
   }

   public boolean bridge$showRightSleeve() {
      return this.showRightSleeve;
   }

   public boolean bridge$showCape() {
      return this.showCape;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getPlayerType() {
      return this.lunar$type;
   }

   public UUID bridge$getUniqueID() {
      return this.lunar$uuid;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBoundingBox() {
      return this.lunar$aabb;
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getLocationSkin() {
      return this.lunar$locationSkin;
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getLocationSkinNoOverride() {
      return this.lunar$defaultLocationSkin;
   }

   public boolean bridge$isSkinTextureUploaded() {
      return this.lunar$isSkinTextureUploaded;
   }

   public void bridge$setLocationSkin(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      this.lunar$locationSkin = var1;
   }

   public void bridge$setSkinTextureUploaded(boolean var1) {
      this.lunar$isSkinTextureUploaded = var1;
   }

   public boolean bridge$hasCosmetics() {
      return this.lunar$cosmetics != null;
   }

   @Nullable
   public <C> C bridge$getCosmetics() {
      return (C)this.lunar$cosmetics;
   }

   public boolean bridge$isEmoting() {
      return this.lunar$emoteController != null && this.lunar$emoteController.IOIIICHCHHHIOIRCOOORCCHRRORRRH();
   }

   public com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getEmoteController() {
      return this.lunar$emoteController;
   }

   @Nullable
   public <C> List<C> bridge$getWornCosmetics() {
      return (List<C>)this.lunar$wornCosmetics;
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getClothCloakState() {
      return this.lunar$clothCloakState;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBakedHelmetModel() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         return null;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 28) {
         return this.headItem$v1_21_4.isEmpty()
            ? null
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.headItem$v1_21_4)
               .bridge$firstLayer()
               .model$v1_21_4;
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.headItemModel$v1_21_2;
      }
   }

   public void bridge$setLunarLogoNameTagWorkaround(boolean var1) {
      this.lunar$nametagWorkaround = var1;
   }

   public void bridge$setLunarBadgeNameTagWorkaround(boolean var1) {
      this.lunar$badgeWorkaround = var1;
   }

   @Override
   public void lunar$extractPlayerState(LivingEntity var1) {
      if (var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
         )
       {
         this.lunar$locationSkin = var2.bridge$getLocationSkin();
         this.lunar$defaultLocationSkin = var2.bridge$getLocationSkinNoOverride();
         this.lunar$isSkinTextureUploaded = var2.bridge$isSkinTextureUploaded();
         this.lunar$emoteController = var2.bridge$isEmoting()
            ? (com.moonsworth.lunar.client.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.bridge$getEmoteController()
            : null;
         this.lunar$wornCosmetics = var2.bridge$getWornCosmetics();
         this.lunar$cosmetics = (com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2.bridge$getCosmetics();
         this.lunar$uuid = var2.bridge$getUniqueID();
         this.lunar$aabb = var2.bridge$getBoundingBox();
         this.lunar$name = var2.bridge$getName();
         this.lunar$type = var2.bridge$getPlayerType();
         this.lunar$clothCloakState = com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var2, this
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 && var1 instanceof ClientMannequin var3) {
         this.lunar$locationSkin = (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var3.skin.body$v1_21_9().texturePath();
         this.lunar$defaultLocationSkin = this.lunar$locationSkin;
         this.lunar$isSkinTextureUploaded = true;
         this.lunar$emoteController = null;
         this.lunar$wornCosmetics = null;
         this.lunar$cosmetics = null;
         this.lunar$uuid = var3.uuid;
         this.lunar$aabb = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.bb;
         this.lunar$name = var3.getPlainTextName$v1_21_9();
         this.lunar$type = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.MANNEQUIN;
      }
   }

   public boolean bridge$isMainHandSwapped() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28 ? this.mainArm == HumanoidArm.LEFT : this.mainArm$v1_21_2 == HumanoidArm.LEFT;
   }
}
