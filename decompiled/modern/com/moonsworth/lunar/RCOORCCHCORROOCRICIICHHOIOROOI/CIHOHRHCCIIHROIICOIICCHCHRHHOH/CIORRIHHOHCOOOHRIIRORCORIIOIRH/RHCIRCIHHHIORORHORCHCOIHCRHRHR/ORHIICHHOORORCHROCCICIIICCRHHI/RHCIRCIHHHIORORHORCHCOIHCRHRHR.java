package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.renderpearl.api.vertex.VertexFormat;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({VertexFormat.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public int vertexSize;

   public IntList bridge$getTexture0Elements() {
      return new IntArrayList();
   }

   public int bridge$getVertexSize() {
      return this.vertexSize;
   }
}
