package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.pip.PictureInPictureRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 35
)
public record RCOORCCHCORROOCRICIICHHOIOROOI() implements PictureInPictureRenderState {
   private final Object OOROIRRROCCRIHOIIHHHCRCCRROIHO;
   private final ItemStackRenderState HOIORCHCRHHOOCRHIOIRHHIIOOOHRI;
   private final int x0;
   private final int y0;
   private final int CIHORHHRRCCIHOCCHCCIIOCHIOOOCO;
   private final int CRRCROHCCIROOHIHOROORCRHCIIOHH;
   private final Matrix3x2f HRCHRCOCOIICIRROOCRIICHIOCOIHI;
   @Nullable
   private final ScreenRectangle IHICHRHCCOOOORRCOICIRIORHCHIRC;
   @Nullable
   private final ScreenRectangle OHRIRRHHOROOHICRRICCHHROIOHCHI;

   public RCOORCCHCORROOCRICIICHHOIOROOI(
      Object var1, ItemStackRenderState var2, int var3, int var4, int var5, int var6, Matrix3x2f var7, @Nullable ScreenRectangle var8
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
         CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var4, var5 - var3, var6 - var4, var7, var8)
      );
   }

   public RCOORCCHCORROOCRICIICHHOIOROOI(
      Object var1,
      ItemStackRenderState var2,
      int var3,
      int var4,
      int var5,
      int var6,
      Matrix3x2f var7,
      @Nullable ScreenRectangle var8,
      @Nullable ScreenRectangle var9
   ) {
      this.OOROIRRROCCRIHOIIHHHCRCCRROIHO = var1;
      this.HOIORCHCRHHOOCRHIOIRHHIIOOOHRI = var2;
      this.x0 = var3;
      this.y0 = var4;
      this.CIHORHHRRCCIHOCCHCCIIOCHIOOOCO = var5;
      this.CRRCROHCCIROOHIHOROORCRHCIIOHH = var6;
      this.HRCHRCOCOIICIRROOCRIICHIOCOIHI = var7;
      this.IHICHRHCCOOOORRCOICIRIORHCHIRC = var8;
      this.OHRIRRHHOROOHICRRICCHHROIOHCHI = var9;
   }

   public float scale() {
      return (float)(this.CIHORHHRRCCIHOCCHCCIIOCHIOOOCO - this.x0);
   }

   public Object key() {
      return this.OOROIRRROCCRIHOIIHHHCRCCRROIHO;
   }

   public ItemStackRenderState OICIHCOCHHOCHHIROOCICRROOOHOIO() {
      return this.HOIORCHCRHHOOCRHIOIRHHIIOOOHRI;
   }

   public int x1() {
      return this.CIHORHHRRCCIHOCCHCCIIOCHIOOOCO;
   }

   public int y1() {
      return this.CRRCROHCCIROOHIHOROORCRHCIIOHH;
   }

   public Matrix3x2f pose() {
      return this.HRCHRCOCOIICIRROOCRIICHIOCOIHI;
   }

   @Nullable
   public ScreenRectangle scissorArea() {
      return this.IHICHRHCCOOOORRCOICIRIORHCHIRC;
   }

   @Nullable
   public ScreenRectangle bounds() {
      return this.OHRIRRHHOROOHICRRICCHHROIOHCHI;
   }
}
