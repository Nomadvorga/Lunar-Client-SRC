package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 35
)
public record RHCIRCIHHHIORORHORCHCOIHCRHRHR() implements GuiElementRenderState {
   private final RenderPipeline RORRCIHHCOIIIRCHOCIOCOIROCHRRC;
   private final TextureSetup HRICOIHCIRCRRHRICIIICORRROIOOR;
   private final Matrix3x2f RRIRIOOCCCCOCIHRHIIOOICHOHCICH;
   private final int HHOCOIIHICIICOIHHRHIRCIIOIRCIO;
   private final int HHOCIIICCHICRCROIHORHOOOCCRIIC;
   private final int HRICRRHORIROHCIICIHRIHOIOICORR;
   private final int CIHOIOCCRHIRCIRCCRIIROIICHCORC;
   private final int[] CRHIIOCCCHHCCOHRIIIHROCCROOIOI;
   private final int HRRCHOOIHRCHCICOOIIHOOCHIOCOHO;
   @Nullable
   private final ScreenRectangle IRHCRRIHRIICRHHHIHHOIHIHHROOHR;
   @Nullable
   private final ScreenRectangle IHOOHOOCCIRORCRRROIHRROCIIRIHO;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RenderPipeline var1, TextureSetup var2, Matrix3x2f var3, int var4, int var5, int var6, int var7, int var8, int[] var9, @Nullable ScreenRectangle var10
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var9, var8, var10, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var5, var9.length * var6, var7, var3, var10));
   }

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RenderPipeline var1,
      TextureSetup var2,
      Matrix3x2f var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int[] var8,
      int var9,
      @Nullable ScreenRectangle var10,
      @Nullable ScreenRectangle var11
   ) {
      this.RORRCIHHCOIIIRCHOCIOCOIROCHRRC = var1;
      this.HRICOIHCIRCRRHRICIIICORRROIOOR = var2;
      this.RRIRIOOCCCCOCIHRHIIOOICHOHCICH = var3;
      this.HHOCOIIHICIICOIHHRHIRCIIOIRCIO = var4;
      this.HHOCIIICCHICRCROIHORHOOOCCRIIC = var5;
      this.HRICRRHORIROHCIICIHRIHOIOICORR = var6;
      this.CIHOIOCCRHIRCIRCCRIIROIICHCORC = var7;
      this.CRHIIOCCCHHCCOHRIIIHROCCROOIOI = var8;
      this.HRRCHOOIHRCHCICOOIIHOOCHIOCOHO = var9;
      this.IRHCRRIHRIICRHHHIHHOIHIHHROOHR = var10;
      this.IHOOHOOCCIRORCRRROIHRROCIIRIHO = var11;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   public void buildVertices$v1_21_6(VertexConsumer var1, float var2) {
      this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         (var3, var4) -> var1.addVertexWith2DPose$v1_21_6(this.RRIRIOOCCCCOCIHRHIIOOICHOHCICH, var3, var4, var2)
               .setColor$v1_21_0(this.HRRCHOOIHRCHCICOOIIHOOCHIOCOHO)
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public void buildVertices$v1_21_9(VertexConsumer var1) {
      this.RORCHCRHRCIRHCHROIRCOCCICRHOIR((var2, var3) -> {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var1.addVertexWith2DPose$v1_21_11(this.RRIRIOOCCCCOCIHRHIIOOICHOHCICH, var2, var3).setColor$v1_21_0(this.HRRCHOOIHRCHCICOOIIHOOCHIOCOHO);
         } else {
            var1.addVertexWith2DPose$v1_21_9(this.RRIRIOOCCCCOCIHRHIIOOICHOHCICH, var2, var3).setColor$v1_21_0(this.HRRCHOOIHRCHCICOOIIHOOCHIOCOHO);
         }
      });
   }

   private void RORCHCRHRCIRHCHROIRCOCCICRHOIR(BiConsumer<Float, Float> var1) {
      int var2 = this.HHOCOIIHICIICOIHHRHIRCIIOIRCIO;

      for (int var6 : this.CRHIIOCCCHHCCOHRIIIHROCCROOIOI) {
         float var7 = (float)var2;
         float var8 = (float)(var2 + this.HRICRRHORIROHCIICIHRIHOIOICORR);
         float var9 = (float)(this.HHOCIIICCHICRCROIHORHOOOCCRIIC + this.CIHOIOCCRHIRCIRCCRIIROIICHCORC - var6);
         float var10 = (float)(this.HHOCIIICCHICRCROIHORHOOOCCRIIC + this.CIHOIOCCRHIRCIRCCRIIROIICHCORC);
         var1.accept(var7, var9);
         var1.accept(var7, var10);
         var1.accept(var8, var10);
         var1.accept(var8, var9);
         var2 += this.HRICRRHORIROHCIICIHRIHOIOICORR;
      }
   }

   @Nullable
   public static ScreenRectangle RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var0, int var1, int var2, int var3, Matrix3x2f var4, @Nullable ScreenRectangle var5) {
      ScreenRectangle var6 = new ScreenRectangle(var0, var1, var2, var3);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         var6 = var6.transformMaxBounds$v1_21_11(var4);
      } else {
         var6 = var6.transformMaxBounds$v1_21_6(var4);
      }

      return var5 != null ? var5.intersection(var6) : var6;
   }

   public RenderPipeline pipeline() {
      return this.RORRCIHHCOIIIRCHOCIOCOIROCHRRC;
   }

   public TextureSetup textureSetup() {
      return this.HRICOIHCIRCRRHRICIIICORRROIOOR;
   }

   public Matrix3x2f pose() {
      return this.RRIRIOOCCCCOCIHRHIIOOICHOHCICH;
   }

   public int x() {
      return this.HHOCOIIHICIICOIHHRHIRCIIOIRCIO;
   }

   public int y() {
      return this.HHOCIIICCHICRCROIHORHOOOCCRIIC;
   }

   public int CIROHORCRIHOORHOHOIRIOHCORIHRC() {
      return this.HRICRRHORIROHCIICIHRIHOIOICORR;
   }

   public int CHCRIROICHRROIRIIIIIOIOICHHORR() {
      return this.CIHOIOCCRHIRCIRCCRIIROIICHCORC;
   }

   public int[] RHICICHOORHORORIICCCIIORHHHRHR() {
      return this.CRHIIOCCCHHCCOHRIIIHROCCROOIOI;
   }

   public int ROHCCORHOOCCRRIICHCICICRHRRIIR() {
      return this.HRRCHOOIHRCHCICOOIIHOOCHIOCOHO;
   }

   @Nullable
   public ScreenRectangle scissorArea() {
      return this.IRHCRRIHRIICRHHHIHHOIHIHHROOHR;
   }

   @Nullable
   public ScreenRectangle bounds() {
      return this.IHOOHOOCCIRORCRRROIHRROCIIRIHO;
   }
}
