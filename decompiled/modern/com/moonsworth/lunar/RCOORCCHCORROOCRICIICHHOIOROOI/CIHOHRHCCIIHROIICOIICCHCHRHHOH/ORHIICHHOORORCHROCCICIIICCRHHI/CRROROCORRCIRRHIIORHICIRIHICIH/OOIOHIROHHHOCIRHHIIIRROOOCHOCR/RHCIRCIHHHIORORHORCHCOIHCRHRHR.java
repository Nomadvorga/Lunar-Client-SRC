package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormatElement.Type;
import com.mojang.blaze3d.vertex.VertexFormatElement.Usage;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.List;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 39
)
@Mixin({VertexFormat.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements ORHIICHHOORORCHROCCICIIICCRHHI {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 38
   )
   @Unique
   private static final VertexFormatElement lunar$ELEMENT_UV0 = VertexFormatElement.byId$v1_21_0(VertexFormatElement.UV0$v1_21_0.id$v1_21_0);
   @Final
   @Shadow
   public ImmutableList<VertexFormatElement> elements$v1_16_1;
   @Final
   @Shadow
   public List<VertexFormatElement> elements$v1_21_0;
   @Final
   @Shadow
   public int vertexSize;

   @Shadow
   public abstract void setupBufferState$v1_16_1(long var1);

   @Shadow
   public abstract void setupBufferState$v1_17_0();

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   public void bridge$setupBufferState() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.setupBufferState$v1_17_0();
      } else {
         this.setupBufferState$v1_16_1(0L);
      }
   }

   public IntList bridge$getTexture0Elements() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return new IntArrayList();
      } else {
         IntArrayList var1 = new IntArrayList();
         Object var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24 ? this.elements$v1_21_0 : this.elements$v1_16_1;

         for (int var3 = 0; var3 < var2.size(); var3++) {
            VertexFormatElement var4 = (VertexFormatElement)var2.get(var3);
            if (var4.type$v1_16_1 != Type.FLOAT
               || var4.count$v1_16_1 != 2
               || OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 36 && var4.usage$v1_16_1 != Usage.GENERIC) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
                  if (var4 == lunar$ELEMENT_UV0) {
                     var1.add(var3);
                  }
               } else if (var4 == DefaultVertexFormat.ELEMENT_UV0$v1_16_1) {
                  var1.add(var3);
               }
            } else {
               var1.add(var3);
            }
         }

         return var1;
      }
   }

   public int bridge$getVertexSize() {
      return this.vertexSize;
   }
}
