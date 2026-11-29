package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28
)
@Mixin({SpecialModelRenderer.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR<T>
   extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<T> {
   @Shadow
   void render$v1_21_4(@Nullable T var1, ItemDisplayContext var2, PoseStack var3, MultiBufferSource var4, int var5, int var6, boolean var7);

   @Shadow
   @Nullable
   T extractArgument(ItemStack var1);

   default void bridge$render(
      @Nullable T var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
      CCCRIROROCORHRRIIOCIOHRCROIOHH var3,
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4,
      int var5,
      int var6,
      boolean var7
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
         this.render$v1_21_4(
            (T)var1, (ItemDisplayContext)ItemDisplayContext.BY_ID.apply(var2.getId()), (PoseStack)var3, (MultiBufferSource)var4, var5, var6, var7
         );
      }
   }

   @Nullable
   default T bridge$extractArgument(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      return this.extractArgument((ItemStack)var1);
   }
}
