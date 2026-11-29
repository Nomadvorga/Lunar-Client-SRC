package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
public record RHHIHCHCOHORHOCHRHCIIHRCIRIOOR() implements PictureInPictureRenderState {
   private final Object CROCIROICCICRCHHHCRCHOORHIRCHR;
   private final TrackingItemStackRenderState IROICRCROHOHHICOOORHICCIRIOICO;
   private final int OROORRORHOICIRIRHIOHROCHOHCCOO;
   private final int CRIRCOCIORROHCIOIOHICOORORIHCC;
   private final int COCRICHRICRRHCHHICOIRHHCIHRROH;
   private final int ROOIRROCHROHROCHHIRRCORICHCRCI;
   private final Matrix3x2f IRHCOCRCHHHCROCIHICIIRCRCRIIIC;
   @Nullable
   private final ScreenRectangle CRIIHIIIIOCROIRRHHICOCRCOOCCRI;
   @Nullable
   private final ScreenRectangle OHRHIIIHCHIOCHICHICOCHHOOOICRO;

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      Object var1, TrackingItemStackRenderState var2, int var3, int var4, int var5, int var6, Matrix3x2f var7, @Nullable ScreenRectangle var8
   ) {
      this(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var4, var5 - var3, var6 - var4, var7, var8)
      );
   }

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      Object var1,
      TrackingItemStackRenderState var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Matrix3x2f var7,
      @Nullable ScreenRectangle var8,
      @Nullable ScreenRectangle var9
   ) {
      this.CROCIROICCICRCHHHCRCHOORHIRCHR = var1;
      this.IROICRCROHOHHICOOORHICCIRIOICO = var2;
      this.OROORRORHOICIRIRHIOHROCHOHCCOO = var3;
      this.CRIRCOCIORROHCIOIOHICOORORIHCC = var4;
      this.COCRICHRICRRHCHHICOIRHHCIHRROH = var5;
      this.ROOIRROCHROHROCHHIRRCORICHCRCI = var6;
      this.IRHCOCRCHHHCROCIHICIIRCRCRIIIC = var7;
      this.CRIIHIIIIOCROIRRHHICOCRCOOCCRI = var8;
      this.OHRHIIIHCHIOCHICHICOCHHOOOICRO = var9;
   }

   public float scale() {
      return (float)(this.COCRICHRICRRHCHHICOIRHHCIHRROH - this.OROORRORHOICIRIRHIOHROCHOHCCOO);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   public Matrix3x2f pose$v26_1() {
      return this.IRHCOCRCHHHCROCIHICIIRCRCRIIIC;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public Matrix3x2fc pose$v26_2() {
      return this.IRHCOCRCHHHCROCIHICIIRCRCRIIIC;
   }

   public Object key() {
      return this.CROCIROICCICRCHHHCRCHOORHIRCHR;
   }

   public TrackingItemStackRenderState CHIRHOIRORRHIIRRIOCHCICOIIHOCC() {
      return this.IROICRCROHOHHICOOORHICCIRIOICO;
   }

   public int x0() {
      return this.OROORRORHOICIRIRHIOHROCHOHCCOO;
   }

   public int y0() {
      return this.CRIRCOCIORROHCIOIOHICOORORIHCC;
   }

   public int x1() {
      return this.COCRICHRICRRHCHHICOIRHHCIHRROH;
   }

   public int y1() {
      return this.ROOIRROCHROHROCHHIRRCORICHCRCI;
   }

   public Matrix3x2f IOOIROORORIOHRRCIOCHHIRIOCRHCR() {
      return this.IRHCOCRCHHHCROCIHICIIRCRCRIIIC;
   }

   @Nullable
   public ScreenRectangle scissorArea() {
      return this.CRIIHIIIIOCROIRRHHICOCRCOOCCRI;
   }

   @Nullable
   public ScreenRectangle bounds() {
      return this.OHRHIIIHCHIOCHICHICOCHHOOOICRO;
   }
}
