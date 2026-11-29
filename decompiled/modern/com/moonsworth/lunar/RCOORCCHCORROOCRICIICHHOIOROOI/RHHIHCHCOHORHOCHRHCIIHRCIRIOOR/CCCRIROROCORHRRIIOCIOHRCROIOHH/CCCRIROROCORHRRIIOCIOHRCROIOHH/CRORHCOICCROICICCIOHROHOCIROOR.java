package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nonnull;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.renderer.feature.TextFeatureRenderer_v26_2;
import net.minecraft.client.renderer.feature.TextFeatureRenderer_v26_2.GlyphRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
public class CRORHCOICCROICICCIOHROHOCIROOR extends GlyphRenderer {
   private final Map<RenderType, VertexConsumer> HHOICRCOHIORCHIICIHCRROCORRCOI;
   private final com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH CHCRCOIRIIOHICIHCHOOOICHORHCRR;

   public CRORHCOICCROICICCIOHROHOCIROOR(TextFeatureRenderer_v26_2 var1) {
      Objects.requireNonNull(var1);
      super(var1);
      this.HHOICRCOHIORCHIICIHCRROCORRCOI = new IdentityHashMap<>();
      this.CHCRCOIRIIOHICIHCHOOOICHORHCRR = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH)var1;
   }

   public void acceptRenderable(@Nonnull TextRenderable var1) {
      RenderType var2 = var1.renderType$v1_21_11(this.displayMode);
      VertexConsumer var3 = this.HHOICRCOHIORCHIICIHCRROCORRCOI.computeIfAbsent(var2, this.CHCRCOIRIIOHICIHCHOOOICHORHCRR::bridge$getVertexBuilder);
      if (var3 instanceof BufferBuilder var4 && !var4.building) {
         var3 = this.CHCRCOIRIIOHICIHCHOOOICHORHCRR.bridge$getVertexBuilder(var2);
         this.HHOICRCOHIORCHIICIHCRROCORRCOI.put(var2, var3);
      }

      var1.render$v26_1(this.pose, var3, this.lightCoords, false);
   }
}
