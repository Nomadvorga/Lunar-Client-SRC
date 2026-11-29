package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.function.BiConsumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2f;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
public record OROIHROHIRIOOOCCICOOOICHRCOCHI() implements GuiElementRenderState {
   private final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI CRIROHIHOOCCIIRRRHCRICRHIROIRR;
   private final TextureSetup IOORICRICHOIOICHHIIHIHHIIIHHIO;
   private final Matrix3x2f HRIHICOORRIHHCHORCRIOHORIHICHC;
   private final int OCRROICCRCRIIIIOORIIHIIRRIHHHI;
   private final int CRCRRCRORCOIROIRHCHRHCROIRORHO;
   private final int HIHORRHOORRIHIHORRCCRROCIIIOIH;
   private final int OCRRCIHOIIICCOOICICRORHOOIICIR;
   private final int[] RCOHCHRHRIIRICHHORHIRCRHIHIIOI;
   private final int RIRCHICRCORIIOOHCCRIIHORRRHRCC;
   @Nullable
   private final ScreenRectangle COICRICHOIOICHCHIRHRICHCCCIRCO;
   @Nullable
   private final ScreenRectangle ORIHIOCORIOHOICCCHORROOCRCORCR;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      TextureSetup var2,
      Matrix3x2f var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int[] var9,
      @Nullable ScreenRectangle var10
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var9, var8, var10, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var5, var9.length * var6, var7, var3, var10));
   }

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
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
      this.CRIROHIHOOCCIIRRRHCRICRHIROIRR = var1;
      this.IOORICRICHOIOICHHIIHIHHIIIHHIO = var2;
      this.HRIHICOORRIHHCHORCRIOHORIHICHC = var3;
      this.OCRROICCRCRIIIIOORIIHIIRRIHHHI = var4;
      this.CRCRRCRORCOIROIRHCHRHCROIRORHO = var5;
      this.HIHORRHOORRIHIHORRCCRROCIIIOIH = var6;
      this.OCRRCIHOIIICCOOICICRORHOOIICIR = var7;
      this.RCOHCHRHRIIRICHHORHIRCRHIHIIOI = var8;
      this.RIRCHICRCORIIOOHCCRIIHORRRHRCC = var9;
      this.COICRICHOIOICHCHIRHRICHCCCIRCO = var10;
      this.ORIHIOCORIOHOICCCHORROOCRCORCR = var11;
   }

   public void buildVertices(VertexConsumer var1) {
      this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         (var2, var3) -> var1.addVertexWith2DPose$v1_21_11(this.HRIHICOORRIHHCHORCRIOHORIHICHC, var2, var3)
               .setColor$v1_21_0(this.RIRCHICRCORIIOOHCCRIIHORRRHRCC)
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Nonnull
   public RenderPipeline pipeline$v26_1() {
      return (RenderPipeline)this.CRIROHIHOOCCIIRRRHCRICRHIROIRR;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Nonnull
   public com.mojang.renderpearl.api.pipeline.RenderPipeline pipeline$v26_3() {
      return (com.mojang.renderpearl.api.pipeline.RenderPipeline)this.CRIROHIHOOCCIIRRRHCRICRHIROIRR;
   }

   private void RORCHCRHRCIRHCHROIRCOCCICRHOIR(BiConsumer<Float, Float> var1) {
      int var2 = this.OCRROICCRCRIIIIOORIIHIIRRIHHHI;

      for (int var6 : this.RCOHCHRHRIIRICHHORHIRCRHIHIIOI) {
         float var7 = (float)var2;
         float var8 = (float)(var2 + this.HIHORRHOORRIHIHORRCCRROCIIIOIH);
         float var9 = (float)(this.CRCRRCRORCOIROIRHCHRHCROIRORHO + this.OCRRCIHOIIICCOOICICRORHOOIICIR - var6);
         float var10 = (float)(this.CRCRRCRORCOIROIRHCHRHCROIRORHO + this.OCRRCIHOIIICCOOICICRORHOOIICIR);
         var1.accept(var7, var9);
         var1.accept(var7, var10);
         var1.accept(var8, var10);
         var1.accept(var8, var9);
         var2 += this.HIHORRHOORRIHIHORRCCRROCIIIOIH;
      }
   }

   @Nullable
   public static ScreenRectangle RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var0, int var1, int var2, int var3, Matrix3x2f var4, @Nullable ScreenRectangle var5) {
      ScreenRectangle var6 = new ScreenRectangle(var0, var1, var2, var3);
      var6 = var6.transformMaxBounds$v1_21_11(var4);
      return var5 != null ? var5.intersection(var6) : var6;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI CHRICOIOCIOOCOOICRRCOIRHIHCCHC() {
      return this.CRIROHIHOOCCIIRRRHCRICRHIROIRR;
   }

   public TextureSetup textureSetup() {
      return this.IOORICRICHOIOICHHIIHIHHIIIHHIO;
   }

   public Matrix3x2f pose() {
      return this.HRIHICOORRIHHCHORCRIOHORIHICHC;
   }

   public int x() {
      return this.OCRROICCRCRIIIIOORIIHIIRRIHHHI;
   }

   public int y() {
      return this.CRCRRCRORCOIROIRHCHRHCROIRORHO;
   }

   public int CIROHORCRIHOORHOHOIRIOHCORIHRC() {
      return this.HIHORRHOORRIHIHORRCCRROCIIIOIH;
   }

   public int CHCRIROICHRROIRIIIIIOIOICHHORR() {
      return this.OCRRCIHOIIICCOOICICRORHOOIICIR;
   }

   public int[] RHICICHOORHORORIICCCIIORHHHRHR() {
      return this.RCOHCHRHRIIRICHHORHIRCRHIHIIOI;
   }

   public int ROHCCORHOOCCRRIICHCICICRHRRIIR() {
      return this.RIRCHICRCORIIOOHCCRIIHORRRHRCC;
   }

   @Nullable
   public ScreenRectangle scissorArea() {
      return this.COICRICHOIOICHCHIRHRICHCCCIRCO;
   }

   @Nullable
   public ScreenRectangle bounds() {
      return this.ORIHIOCORIOHOICCCHORROOCRCORCR;
   }
}
