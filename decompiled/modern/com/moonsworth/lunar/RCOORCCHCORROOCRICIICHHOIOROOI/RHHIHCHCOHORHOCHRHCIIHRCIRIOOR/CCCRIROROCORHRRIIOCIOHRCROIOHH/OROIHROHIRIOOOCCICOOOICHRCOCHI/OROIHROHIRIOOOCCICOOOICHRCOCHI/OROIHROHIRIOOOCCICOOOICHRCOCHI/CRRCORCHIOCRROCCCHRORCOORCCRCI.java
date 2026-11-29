package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.pip.PictureInPictureRenderState;
import org.joml.Matrix3x2f;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 35
)
public record CRRCORCHIOCRROCCCHRORCOORCCRCI() implements PictureInPictureRenderState {
   private final Object OOHHORIRHCCRCCIHHHOHIROOCHCROI;
   private final Consumer<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> HRRIROCCIHORHICOCIRCHHHHIHHCHH;
   private final int CRIIOIOHCICCRIIIHCHRHCOOOHHOII;
   private final int CCHIHCRHOCCHCHIORIHOHOHORORROI;
   private final int RCCHCROIIHHRHRCROHCOOOORRCRCHI;
   private final int IHIRHROHICCOCOIOHIHRRCOORCHCCC;
   private final Matrix3x2f IOHCCOHCCCORHCICRRHHOCIICIIOIO;
   @Nullable
   private final ScreenRectangle HCCOHICCIOHIHCHCCIIRIRCROIHIOH;
   @Nullable
   private final ScreenRectangle RCHOICHHHROICRCRCRHOICRCOCHIHC;

   public CRRCORCHIOCRROCCCHRORCOORCCRCI(
      Object var1, Consumer<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var2, int var3, int var4, int var5, int var6, Matrix3x2f var7, @Nullable ScreenRectangle var8
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var4, var5 - var3, var6 - var4, var7, var8));
   }

   public CRRCORCHIOCRROCCCHRORCOORCCRCI(
      Object var1,
      Consumer<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Matrix3x2f var7,
      @Nullable ScreenRectangle var8,
      @Nullable ScreenRectangle var9
   ) {
      this.OOHHORIRHCCRCCIHHHOHIROOCHCROI = var1;
      this.HRRIROCCIHORHICOCIRCHHHHIHHCHH = var2;
      this.CRIIOIOHCICCRIIIHCHRHCOOOHHOII = var3;
      this.CCHIHCRHOCCHCHIORIHOHOHORORROI = var4;
      this.RCCHCROIIHHRHRCROHCOOOORRCRCHI = var5;
      this.IHIRHROHICCOCOIOHIHRRCOORCHCCC = var6;
      this.IOHCCOHCCCORHCICRRHHOCIICIIOIO = var7;
      this.HCCOHICCIOHIHCHCCIIRIRCROIHIOH = var8;
      this.RCHOICHHHROICRCRCRHOICRCOCHIHC = var9;
   }

   public float scale() {
      return 1.0F;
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

   public Object key() {
      return this.OOHHORIRHCCRCCIHHHOHIROOCHCROI;
   }

   public Consumer<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> CICCHRRHCRCOCCOIHRHOHOHICRORRC() {
      return this.HRRIROCCIHORHICOCIRCHHHHIHHCHH;
   }

   public int x0() {
      return this.CRIIOIOHCICCRIIIHCHRHCOOOHHOII;
   }

   public int y0() {
      return this.CCHIHCRHOCCHCHIORIHOHOHORORROI;
   }

   public int x1() {
      return this.RCCHCROIIHHRHRCROHCOOOORRCRCHI;
   }

   public int y1() {
      return this.IHIRHROHICCOCOIOHIHRRCOORCHCCC;
   }

   public Matrix3x2f pose() {
      return this.IOHCCOHCCCORHCICRRHHOCIICIIOIO;
   }

   @Nullable
   public ScreenRectangle scissorArea() {
      return this.HCCOHICCIOHIHCHCCIIRIRCROIHIOH;
   }

   @Nullable
   public ScreenRectangle bounds() {
      return this.RCHOICHHHROICRCRCRHOICRCOCHIHC;
   }
}
