package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.gui.Font.GlyphVisitor;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph.EffectInstance;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph.GlyphInstance;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.joml.Matrix4f;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
public class RCOORCCHCORROOCRICIICHHOIOROOI implements GlyphVisitor {
   private final Map<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> CHOIICCHOHRCOHIHHOIIICIIRHOCOC = new IdentityHashMap<>();
   private final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI COROOCHCOOCCOCRIIORCHIHRCIIICI;
   private final Matrix4f OCIOOCCHCHHRIRHCIICCRRCORHIHOC;
   private final DisplayMode OCIRRROHCRRIHIRCORHOIIIIIIHCHH;
   private final int CCCHOHICCCIORHICROHOICHHORRCHI;

   public RCOORCCHCORROOCRICIICHHOIOROOI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      Matrix4f var2,
      DisplayMode var3,
      int var4
   ) {
      this.COROOCHCOOCCOCRIIORCHIHRCIIICI = var1;
      this.OCIOOCCHCHHRIRHCIICCRRCORHIHOC = var2;
      this.OCIRRROHCRRIHIRCORHOIIIIIIHCHH = var3;
      this.CCCHOHICCCIORHICROHOICHHORRCHI = var4;
   }

   public void acceptRenderable$v26_2(@Nonnull TextRenderable var1) {
      RenderType var2 = var1.renderType$v1_21_11(this.OCIRRROHCRRIHIRCORHOIIIIIIHCHH);
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var2;
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI var4 = this.CHOIICCHOHRCOHIHHOIIICIIRHOCOC
         .computeIfAbsent(
            var3,
            var1x -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)this.COROOCHCOOCCOCRIIORCHIHRCIIICI
                  .bridge$getBuffer(var1x)
                  .orElseThrow()
         );
      if (var4 instanceof BufferBuilder var5 && !var5.building) {
         var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)this.COROOCHCOOCCOCRIIORCHIHRCIIICI
            .bridge$getBuffer(var3)
            .orElseThrow();
         this.CHOIICCHOHRCOHIHHOIIICIIRHOCOC.put(var3, var4);
      }

      var1.render$v26_1(this.OCIOOCCHCHHRIRHCIICCRRCORHIHOC, (VertexConsumer)var4, this.CCCHOHICCCIORHICROHOICHHORRCHI, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   public void acceptGlyph$v1_21_6(@Nonnull GlyphInstance var1) {
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   public void acceptEffect$v1_21_6(@Nonnull BakedSheetGlyph var1, @Nonnull EffectInstance var2) {
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   public void acceptGlyph$v1_21_9(@Nonnull TextRenderable var1) {
   }
}
