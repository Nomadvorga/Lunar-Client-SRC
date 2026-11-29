package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
public record OCHHHRRCORHOOIICIROCOCIORICCOH() implements PictureInPictureRenderState {
   private final Object HCOHCHHOHIORICIIHIRIHRRIHCORIR;
   private final Consumer<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> OICIHCOHORCCCOIIRHIIIICOCRIRHI;
   private final int HRIOIHHHRHCOOIOICOOOCCOCRHCCHH;
   private final int RIOHHHCRROOOHCIRRCCHIHHHHIIOOC;
   private final int ICHOIOIRCIORICOCIOIRHRHCCRHCRR;
   private final int OOOHCOCIRICOHRCCOOIHIHHRRIRRHI;
   private final Matrix3x2f CHRIHOCCCHOHIRRIHCIHIIOOHRHIIR;
   @Nullable
   private final ScreenRectangle IRCIOIROCHOOOIOCIRRHRRIOOOHHOR;
   @Nullable
   private final ScreenRectangle OHIIHCIRICOIIICHRIOCHOOCCHHICH;

   public OCHHHRRCORHOOIICIROCOCIORICCOH(
      Object var1, Consumer<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var2, int var3, int var4, int var5, int var6, Matrix3x2f var7, @Nullable ScreenRectangle var8
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var4, var5 - var3, var6 - var4, var7, var8));
   }

   public OCHHHRRCORHOOIICIROCOCIORICCOH(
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
      this.HCOHCHHOHIORICIIHIRIHRRIHCORIR = var1;
      this.OICIHCOHORCCCOIIRHIIIICOCRIRHI = var2;
      this.HRIOIHHHRHCOOIOICOOOCCOCRHCCHH = var3;
      this.RIOHHHCRROOOHCIRRCCHIHHHHIIOOC = var4;
      this.ICHOIOIRCIORICOCIOIRHRHCCRHCRR = var5;
      this.OOOHCOCIRICOHRCCOOIHIHHRRIRRHI = var6;
      this.CHRIHOCCCHOHIRRIHCIHIIOOHRHIIR = var7;
      this.IRCIOIROCHOOOIOCIRRHRRIOOOHHOR = var8;
      this.OHIIHCIRICOIIICHRIOCHOOCCHHICH = var9;
   }

   public float scale() {
      return 1.0F;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   public Matrix3x2f pose$v26_1() {
      return this.CHRIHOCCCHOHIRRIHCIHIIOOHRHIIR;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public Matrix3x2fc pose$v26_2() {
      return this.CHRIHOCCCHOHIRRIHCIHIIOOHRHIIR;
   }

   @Nullable
   public static ScreenRectangle RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var0, int var1, int var2, int var3, Matrix3x2f var4, @Nullable ScreenRectangle var5) {
      ScreenRectangle var6 = new ScreenRectangle(var0, var1, var2, var3).transformMaxBounds$v1_21_11(var4);
      return var5 != null ? var5.intersection(var6) : var6;
   }

   public Object key() {
      return this.HCOHCHHOHIORICIIHIRIHRRIHCORIR;
   }

   public Consumer<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> CICCHRRHCRCOCCOIHRHOHOHICRORRC() {
      return this.OICIHCOHORCCCOIIRHIIIICOCRIRHI;
   }

   public int x0() {
      return this.HRIOIHHHRHCOOIOICOOOCCOCRHCCHH;
   }

   public int y0() {
      return this.RIOHHHCRROOOHCIRRCCHIHHHHIIOOC;
   }

   public int x1() {
      return this.ICHOIOIRCIORICOCIOIRHRHCCRHCRR;
   }

   public int y1() {
      return this.OOOHCOCIRICOHRCCOOIHIHHRRIRRHI;
   }

   public Matrix3x2f IOOIROORORIOHRRCIOCHHIRIOCRHCR() {
      return this.CHRIHOCCCHOHIRRIHCIHIIOOHRHIIR;
   }

   @Nullable
   public ScreenRectangle scissorArea() {
      return this.IRCIOIROCHOOOIOCIRRHRRIOOOHHOR;
   }

   @Nullable
   public ScreenRectangle bounds() {
      return this.OHIIHCIRICOIIICHRIOCHOOCCHHICH;
   }
}
