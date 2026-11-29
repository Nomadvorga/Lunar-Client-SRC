package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.MapRenderer.MapInstance;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({MapRenderer.class})
public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC implements IICORCHRCRCHRIRHCRRORIIRORCHCC {
   @Final
   @Shadow
   public Int2ObjectMap<MapInstance> maps$v1_17_0;

   @Shadow
   public abstract void render$v1_16_1(PoseStack var1, MultiBufferSource var2, MapItemSavedData var3, boolean var4, int var5);

   @Shadow
   public abstract void render$v1_17_0(PoseStack var1, MultiBufferSource var2, int var3, MapItemSavedData var4, boolean var5, int var6);

   @Shadow
   public abstract void render$v1_20_5(PoseStack var1, MultiBufferSource var2, MapId var3, MapItemSavedData var4, boolean var5, int var6);

   @Shadow
   public abstract void render$v1_21_2(MapRenderState var1, PoseStack var2, MultiBufferSource var3, boolean var4, int var5);

   @Shadow
   public abstract void extractRenderState$v1_21_2(MapId var1, MapItemSavedData var2, MapRenderState var3);

   @Shadow
   @Nullable
   public abstract MapInstance getMapInstanceIfExists$v1_16_1(String var1);

   public void bridge$renderMap(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      int var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      PoseStack var4 = (PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR();
      Object var5;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         var5 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
            256
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)MultiBufferSource.immediate$v1_21_0(
            Tesselator.getInstance().buffer$v1_21_0
         );
      } else {
         var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)MultiBufferSource.immediate$v1_16_1(
            Tesselator.getInstance().getBuilder$v1_16_1()
         );
      }

      int var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            MapRenderState var7 = MapRenderState.newInstance();
            this.extractRenderState$v1_21_2(MapId.newInstance(var2), (MapItemSavedData)var3, var7);
            this.render$v1_21_2(var7, var4, (MultiBufferSource)var5, false, var6);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            this.render$v1_20_5(var4, (MultiBufferSource)var5, MapId.newInstance(var2), (MapItemSavedData)var3, false, var6);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            this.render$v1_17_0(var4, (MultiBufferSource)var5, var2, (MapItemSavedData)var3, false, var6);
         } else {
            this.render$v1_16_1(var4, (MultiBufferSource)var5, (MapItemSavedData)var3, false, var6);
         }
      }

      var5.bridge$endBatch();
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getMapTexture(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      int var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 25) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$getGameRenderer()
            .bridge$getMapTextureManager()
            .bridge$getMapTexture(var2);
      } else {
         MapInstance var3 = null;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            var3 = this.getMapInstanceIfExists$v1_16_1("map_" + var2);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            var3 = (MapInstance)this.maps$v1_17_0.get(var2);
         }

         return var3 == null ? null : (RROHRHCCHOHRRRCIOHHIICIRHRICCC)((RORCHCRHRCIRHCHROIRCOCCICRHOIR)var3).bridge$getResourceLocation();
      }
   }
}
