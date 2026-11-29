package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Objects;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderStateShard.LineStateShard;
import net.minecraft.client.renderer.RenderStateShard.ShaderStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.RenderType.CompositeState.CompositeStateBuilder;
import org.lwjgl.opengl.GL11;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 34
)
public class OROIHROHIRIOOOCCICOOOICHRCOCHI extends LineStateShard {
   private final int IIORICCIOOOCIOOCHROHOCRRIHCRHO;
   private final short CICCCCIIRCHOOHCOCRHHRHRRHHRIIH;

   public static RenderType RHCIRCIHHHIORORHORCHCOIHCRHRHR(double var0, int var2, short var3) {
      CompositeStateBuilder var4 = CompositeState.builder();
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH var5 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4;
      var5.bridge$setLayeringState(RenderStateShard.VIEW_OFFSET_Z_LAYERING);
      var5.bridge$setOutputState(RenderStateShard.ITEM_ENTITY_TARGET);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 35) {
         var5.bridge$setLineState(new OROIHROHIRIOOOCCICOOOICHRCOCHI(OptionalDouble.of(var0), var2, var3));
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         return IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5("lunarLines", 256, RenderPipelines.LINES$v1_21_5, var5.bridge$createCompositeState(false));
      } else {
         var4.setTransparencyState$v1_16_1(RenderStateShard.TRANSLUCENT_TRANSPARENCY$v1_16_1)
            .setCullState$v1_16_1(NO_CULL$v1_16_1)
            .setWriteMaskState$v1_16_1(RenderStateShard.COLOR_DEPTH_WRITE$v1_16_1);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            var4.setShaderState$v1_17_0(ShaderStateShard.RENDERTYPE_LINES_SHADER$v1_17_0);
            return IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_17_0(
               "lunarLines", DefaultVertexFormat.POSITION_COLOR_NORMAL$v1_17_0, Mode.LINES, 256, var5.bridge$createCompositeState(false)
            );
         } else {
            return RenderType.create$v1_16_1("lunarLines", DefaultVertexFormat.POSITION_COLOR$v1_16_1, 1, 256, var5.bridge$createCompositeState(false));
         }
      }
   }

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(OptionalDouble var1, int var2, short var3) {
      super(var1);
      this.IIORICCIOOOCIOOCHROHOCRRIHCRHO = var2;
      this.CICCCCIIRCHOOHCOCRHHRHRRHHRIIH = var3;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null || this.getClass() != var1.getClass()) {
         return false;
      } else if (!super.equals(var1)) {
         return false;
      } else {
         OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = (OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
         return this.IIORICCIOOOCIOOCHROHOCRRIHCRHO == var2.IIORICCIOOOCIOOCHROHOCRRIHCRHO
            && this.CICCCCIIRCHOOHCOCRHHRHRRHHRIIH == var2.CICCCCIIRCHOOHCOCRHHRHRRHHRIIH;
      }
   }

   public void setupRenderState() {
      super.setupRenderState();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         GL11.glEnable(2852);
         GL11.glLineStipple(this.IIORICCIOOOCIOOCHROHOCRRIHCRHO, this.CICCCCIIRCHOOHCOCRHHRHRRHHRIIH);
      }
   }

   public void clearRenderState() {
      super.clearRenderState();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         GL11.glDisable(2852);
      }
   }

   public int hashCode() {
      return Objects.hash(super.hashCode(), this.IIORICCIOOOCIOOCHROHOCRRIHCRHO, this.CICCCCIIRCHOOHCOCRHHRHRRHHRIIH);
   }
}
