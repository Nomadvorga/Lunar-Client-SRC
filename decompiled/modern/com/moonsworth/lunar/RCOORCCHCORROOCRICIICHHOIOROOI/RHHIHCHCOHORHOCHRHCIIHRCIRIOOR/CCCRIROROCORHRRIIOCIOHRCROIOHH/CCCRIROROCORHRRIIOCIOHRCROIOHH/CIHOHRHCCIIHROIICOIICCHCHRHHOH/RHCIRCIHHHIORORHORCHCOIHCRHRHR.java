package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 7
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private final RCOORCCHCORROOCRICIICHHOIOROOI HCHCIOCIOICCHRCRHCORCICIICORRO;
   private final OOIOHIROHHHOCIRHHIIIRROOOCHOCR ORHCHIIIOIICOHCRCCIICIOCORICCR;
   protected float HORRCOIROHICORRIORRCCRHCHIOOII = 1.0F;
   protected float RCHIHCHRHOHHIIHIOHRHICRHIROCCC = 1.0F;
   protected float RIRRCRRCCROHOCIRRIOOROCORCOIHO = 1.0F;
   protected float HHRRORROOROCHIRIRCRIOOROICIIHI = 1.0F;
   private final float OHIROHHIIIHRCHRIOOCHCCIHOIOIIH;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1, @NotNull HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2, float var3) {
      this.ORHCHIIIOIICOHCRCCIICIOCORICCR = var1;
      this.HCHCIOCIOICCHRCRHCORCICIICORRO = var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2)
         .orElseGet(
            () -> (RCOORCCHCORROOCRICIICHHOIOROOI)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                  .bridge$getRenderBuffers()
                  .bridge$bufferSource()
                  .bridge$getBuffer(var2)
                  .orElseThrow(() -> new IllegalStateException("Failed to build buffer for render type " + var2))
         );
      this.OHIROHHIIIHRCHRIOOCHCCIHOIOIIH = var3;
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(float var1, float var2, float var3, float var4) {
      this.HORRCOIROHICORRIORRCCRHCHIOOII = var1;
      this.RCHIHCHRHOHHIIHIOHRHICRHIROCCC = var2;
      this.RIRRCRRCCROHOCIRRIOOROCORCOIHO = var3;
      this.HHRRORROOROCHIRIRCRIOOROICIIHI = var4;
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1,
         var3,
         var5,
         var7,
         var9,
         var11,
         var1x -> this.ORHIICHHOORORCHROCCICIIICCRHHI(
               this.HORRCOIROHICORRIORRCCRHCHIOOII,
               this.RCHIHCHRHOHHIIHIOHRHICRHIROCCC,
               this.RIRRCRRCCROHOCIRRIOOROCORCOIHO,
               this.HHRRORROOROCHIRIRCRIOOROICIIHI
            )
      );
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3, var5, var7, var9, var11, var3x -> {
         if (var3x) {
            this.CIICOCHROOOORCCICIOIOHIOCCROHR(var13);
         } else {
            this.CIICOCHROOOORCCICIOIOHIOCCROHR(var14);
         }
      });
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, float var15, float var16
   ) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3, var5, var7, var9, var11, var5x -> this.ORHIICHHOORORCHROCCICIIICCRHHI(var13, var14, var15, var16));
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20
   ) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3, var5, var7, var9, var11, var9x -> {
         if (var9x) {
            this.ORHIICHHOORORCHROCCICIIICCRHHI(var13, var14, var15, var16);
         } else {
            this.ORHIICHHOORORCHROCCICIIICCRHHI(var17, var18, var19, var20);
         }
      });
   }

   public void end() {
   }

   protected void RHCIRCIHHHIORORHORCHCOIHCRHRHR(double var1, double var3, double var5, double var7, double var9, double var11, BooleanConsumer var13) {
      double var14 = var7 - var1;
      double var16 = var9 - var3;
      double var18 = var11 - var5;
      double var20 = 1.0 / Math.sqrt(var14 * var14 + var16 * var16 + var18 * var18);
      var14 *= var20;
      var16 *= var20;
      var18 *= var20;
      float var22 = (float)var14;
      float var23 = (float)var16;
      float var24 = (float)var18;
      this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var3, var5);
      var13.accept(true);
      this.ORHIICHHOORORCHROCCICIIICCRHHI(var22, var23, var24);
      this.endVertex();
      this.ORHIICHHOORORCHROCCICIIICCRHHI(var7, var9, var11);
      var13.accept(false);
      this.ORHIICHHOORORCHROCCICIIICCRHHI(var22, var23, var24);
      this.endVertex();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI ORHIICHHOORORCHROCCICIIICCRHHI(
      double var1, double var3, double var5
   ) {
      this.ORHCHIIIOIICOHCRCCIICIOCORICCR
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var7 -> this.HCHCIOCIOICCHRCRHCORCICIICORRO.bridge$vertex(var1, var3, var5),
            var7 -> this.HCHCIOCIOICCHRCRHCORCICIICORRO
                  .bridge$vertex(var7.HOCOHICHOHIORIOCHOCOHOIRIOIORR().bridge$last().bridge$pose(), (float)var1, (float)var3, (float)var5)
         );
      return this;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      double var2,
      double var4,
      double var6
   ) {
      this.HCHCIOCIOICCHRCRHCORCICIICORRO.bridge$vertex(var1, (float)var2, (float)var4, (float)var6);
      return this;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI ORHIICHHOORORCHROCCICIIICCRHHI(
      float var1, float var2, float var3, float var4
   ) {
      this.HCHCIOCIOICCHRCRHCORCICIICORRO.bridge$color((int)(var1 * 255.0F), (int)(var2 * 255.0F), (int)(var3 * 255.0F), (int)(var4 * 255.0F));
      return this;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI ORHIICHHOORORCHROCCICIIICCRHHI(
      float var1, float var2, float var3
   ) {
      this.ORHCHIIIOIICOHCRCCIICIOCORICCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4 -> this.HCHCIOCIOICCHRCRHCORCICIICORRO.bridge$normal(var1, var2, var3), var4 -> {
         Vector3f var5 = var4.HOCOHICHOHIORIOCHOCOHOIRIOIORR().bridge$last().bridge$normal().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3);
         float var6 = var5.lengthSquared();
         if (var6 > 0.0F && Float.isFinite(var6)) {
            var5.div((float)Math.sqrt((double)var6));
            this.HCHCIOCIOICCHRCRHCORCICIICORRO.bridge$normal(var5.x, var5.y, var5.z);
         } else {
            this.HCHCIOCIOICCHRCRHCORCICIICORRO.bridge$normal(var1, var2, var3);
         }
      });
      return this;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      float var2,
      float var3,
      float var4
   ) {
      this.HCHCIOCIOICCHRCRHCORCICIICORRO.bridge$normal(var1, var2, var3, var4);
      return this;
   }

   public void endVertex() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 && this.HCHCIOCIOICCHRCRHCORCICIICORRO instanceof VertexConsumer var1) {
         var1.setLineWidth$v1_21_11(this.OHIROHHIIIHRCHRIOOCHCCIHOIOIIH);
      }

      this.HCHCIOCIOICCHRCRHCORCICIICORRO.bridge$endVertex();
   }
}
