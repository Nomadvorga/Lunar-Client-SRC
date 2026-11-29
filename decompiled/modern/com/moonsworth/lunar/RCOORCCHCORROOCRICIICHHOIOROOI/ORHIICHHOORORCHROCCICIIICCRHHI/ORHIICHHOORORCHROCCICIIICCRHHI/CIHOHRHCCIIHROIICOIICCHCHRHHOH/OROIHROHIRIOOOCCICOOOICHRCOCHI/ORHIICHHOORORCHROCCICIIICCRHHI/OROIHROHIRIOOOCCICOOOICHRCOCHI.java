package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.font.GlyphProvider;
import com.mojang.blaze3d.font.GlyphProvider.Conditional;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.List;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.util.RandomSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 12
)
@Mixin({FontSet.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   public List<Conditional> allProviders$v1_20_5;
   @Shadow
   public List<GlyphProvider> activeProviders$v1_20_5;
   @Shadow
   @Final
   public Int2ObjectMap<IntList> glyphsByWidth;

   @Shadow
   public abstract void resetTextures$v1_20_5();

   @Redirect(
      method = {"getRandomGlyph"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"
      )}
   )
   private int lunar$getRandomGlyph(RandomSource var1, int var2) {
      return var1.nextInt(Math.min(256, var2));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Override
   public void lunar$applySelection(List<Conditional> var1, CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2) {
      this.allProviders$v1_20_5 = var1;
      this.activeProviders$v1_20_5 = List.of();
      this.resetTextures$v1_20_5();
      this.glyphsByWidth.putAll(var2.RHROCIOOHHOOROHCCCOHIHOHOROORI());
      this.activeProviders$v1_20_5 = var2.CRCOOROOOOCCOORROHICROOIORRRHI();
   }
}
