package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer.TrimSpriteKey;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer.TrimTextureKey;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.EquipmentModel.LayerType;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.minecraft.world.item.equipment.trim.TrimPattern;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 16
)
@Mixin({ArmorTrim.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public Holder<TrimPattern> pattern;

   @Shadow
   public abstract Identifier layerAssetId$v1_21_5(String var1, ResourceKey<EquipmentAsset> var2);

   @Shadow
   public abstract Identifier getTexture$v1_21_2(LayerType var1, Identifier var2);

   @Shadow
   public abstract Identifier innerTexture$v1_19_4(ArmorMaterial var1);

   @Shadow
   public abstract Identifier outerTexture$v1_19_4(ArmorMaterial var1);

   @Shadow
   public abstract Identifier innerTexture$v1_20_5(Holder<net.minecraft.world.item.equipment.ArmorMaterial> var1);

   @Shadow
   public abstract Identifier outerTexture$v1_20_5(Holder<net.minecraft.world.item.equipment.ArmorMaterial> var1);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$layerAssetId(boolean var1, IROORICIORORHHCIRCHOCRHIOOCHHR var2) {
      ItemStack var3 = (ItemStack)var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         return this.bridge$getLayerAssetId$v1_21_4(var3, var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         Equippable var6 = (Equippable)var3.components$v1_20_5.get(DataComponents.EQUIPPABLE$v1_21_2);
         if (var6 != null && !var6.model$v1_21_2.isEmpty()) {
            LayerType var7 = var1 ? LayerType.HUMANOID_LEGGINGS : LayerType.HUMANOID;
            return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.getTexture$v1_21_2(var7, (Identifier)var6.model$v1_21_2.get());
         } else {
            return null;
         }
      } else if (var3.getItem() instanceof ArmorItem var4) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
            ? (RROHRHCCHOHRRRCIOHHIICIRHRICCC)(var1 ? this.innerTexture$v1_20_5(var4.material$v1_20_5) : this.outerTexture$v1_20_5(var4.material$v1_20_5))
            : (RROHRHCCHOHRRRCIOHHIICIRHRICCC)(var1 ? this.innerTexture$v1_19_4(var4.material$v1_16_1) : this.outerTexture$v1_19_4(var4.material$v1_16_1));
      } else {
         return null;
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 39
   )
   private RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getLayerAssetId$v1_21_4(ItemStack var1, boolean var2) {
      Equippable var3 = (Equippable)var1.components$v1_20_5.get(DataComponents.EQUIPPABLE$v1_21_2);
      if (var3 != null && !var3.assetId$v1_21_4.isEmpty()) {
         ResourceKey var4 = (ResourceKey)var3.assetId$v1_21_4.get();
         net.minecraft.client.resources.model.EquipmentClientInfo.LayerType var5 = var2
            ? net.minecraft.client.resources.model.EquipmentClientInfo.LayerType.HUMANOID_LEGGINGS
            : net.minecraft.client.resources.model.EquipmentClientInfo.LayerType.HUMANOID;
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.layerAssetId$v1_21_5(var5.trimAssetPrefix$v1_21_5(), var4)
            : (RROHRHCCHOHRRRCIOHHIICIRHRICCC)TrimSpriteKey.newInstance$v1_21_4((ArmorTrim)this, var5, var4).textureId$v1_21_4();
      } else {
         return null;
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI bridge$layerAsset(boolean var1, IROORICIORORHHCIRCHOCRHIOOCHHR var2) {
      Equippable var3 = (Equippable)((ItemStack)var2).components$v1_20_5.get(DataComponents.EQUIPPABLE$v1_21_2);
      if (var3 != null && !var3.assetId$v1_21_4.isEmpty()) {
         ResourceKey var4 = (ResourceKey)var3.assetId$v1_21_4.get();
         net.minecraft.client.resources.model.EquipmentClientInfo.LayerType var5 = var1
            ? net.minecraft.client.resources.model.EquipmentClientInfo.LayerType.HUMANOID_LEGGINGS
            : net.minecraft.client.resources.model.EquipmentClientInfo.LayerType.HUMANOID;
         Minecraft var6 = Minecraft.getInstance();
         TrimTextureKey var7 = TrimTextureKey.newInstance((ArmorTrim)this, var5, var6.entityRenderDispatcher.equipmentAssets$v1_21_4.get(var4));
         return (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var7).bridge$getOrPrepareTexture(var6.getPalettedTextureManager$v26_3());
      } else {
         return null;
      }
   }

   public boolean bridge$isDecal() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? ((TrimPattern)this.pattern.value()).decal$v1_20_2() : false;
   }
}
