package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexSorting;
import com.mojang.blaze3d.vertex.MeshData.SortState;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 24
)
@Mixin({MeshData.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public abstract ByteBuffer vertexBuffer();

   @Shadow
   @Nullable
   public abstract SortState sortQuads(ByteBufferBuilder var1, VertexSorting var2);

   @Shadow
   @Nullable
   public abstract ByteBuffer indexBuffer();

   @Shadow
   public abstract void close();

   public ByteBuffer bridge$vertexBuffer() {
      return this.vertexBuffer();
   }

   public ByteBuffer bridge$indexBuffer() {
      return this.indexBuffer();
   }

   public void bridge$sortQuads(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      this.sortQuads(
         ((BufferBuilder)var1).buffer$v1_21_0,
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var2
         )
      );
   }

   public void bridge$close() {
      this.close();
   }
}
