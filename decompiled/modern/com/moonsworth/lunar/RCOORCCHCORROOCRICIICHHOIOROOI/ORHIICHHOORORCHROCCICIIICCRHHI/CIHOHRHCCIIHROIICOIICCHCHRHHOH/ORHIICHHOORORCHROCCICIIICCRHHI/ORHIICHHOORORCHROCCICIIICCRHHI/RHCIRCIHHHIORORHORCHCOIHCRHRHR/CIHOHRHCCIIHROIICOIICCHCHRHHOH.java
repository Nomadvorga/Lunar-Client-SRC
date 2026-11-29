package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33,
   max = 38
)
public final class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   private final PoseStack HCHCIHIHRCRIOCIRCCHHIHHRORIOOC = new PoseStack();

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(SubmitNodeCollection var1, BufferSource var2, OutlineBufferSource var3, boolean var4) {
      if (var1 instanceof CRROROCORRCIRRHIIORHICIRIHICIH var5) {
         boolean var6 = false;

         for (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI var8 : var5.lunar$getRenderSubmissions()) {
            boolean var9 = !var8.OICIIHCCRCIHIRCHCHRICRCRIORHRC() && var8.COICRHIICIICRIRIHIHRRCIOHOOHHH().translucent();
            if (var9 == var4) {
               if (!var8.OICIIHCCRCIHIRCHCHRICRCRIORHRC() && !var6) {
                  var2.endBatch();
                  var6 = true;
               }

               if (var8.OICIIHCCRCIHIRCHCHRICRCRIORHRC()) {
                  var3.setColor$v1_21_9(var8.HIHCROOCORHIRCCORCIIHIHIICOHCO());
               }

               if (var3 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var10
                  )
                {
                  var10.lunar$setDepthifyRenderTypesOnOutlineBufferSource(var8.OICIIHCCRCIHIRCHCHRICRCRIORHRC() && var8.HIRRHCOICOOROHOOHRHHRRIHOCORII());
               }

               try {
                  var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this.HCHCIHIHRCRIOCIRCCHHIHHRORIOOC, (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)(var8.OICIIHCCRCIHIRCHCHRICRCRIORHRC() ? var3 : var2)
                  );
               } finally {
                  if (var3 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var12
                     )
                   {
                     var12.lunar$setDepthifyRenderTypesOnOutlineBufferSource(false);
                  }
               }
            }
         }
      }
   }
}
