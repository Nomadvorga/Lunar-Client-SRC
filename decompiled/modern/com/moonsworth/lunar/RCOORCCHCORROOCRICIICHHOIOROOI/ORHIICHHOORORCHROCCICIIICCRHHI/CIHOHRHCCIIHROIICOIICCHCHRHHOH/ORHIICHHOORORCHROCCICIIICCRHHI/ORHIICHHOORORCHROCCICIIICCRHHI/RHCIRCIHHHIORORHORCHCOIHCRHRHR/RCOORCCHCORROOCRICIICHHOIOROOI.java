package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.feature.FeatureFrameContext;
import net.minecraft.client.renderer.feature.FeatureRendererType;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import net.minecraft.client.renderer.feature.submit.SubmitNode;
import net.minecraft.world.phys.Vec3;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
public class RCOORCCHCORROOCRICIICHHOIOROOI extends RenderTypeFeatureRenderer<SubmitNode> {
   public static final FeatureRendererType<SubmitNode> CHRICOHHRIRCROCORIHRIRCHOCIOCO = FeatureRendererType.create("Lunar World Geometry");
   private final OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR IIOHHRCORRHCIHHROHHOHICIHHROCH = new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      this
   );

   public void beginPrepare(FeatureFrameContext var1) {
      if (Minecraft.getInstance().levelRenderer instanceof OCHHHRRCORHOOIICIROCOCIORICCOH var2 && var2.lunar$isPreparingLevel$v26_3()) {
         this.prepareGroup(var1, List.of(), false);
      }
   }

   protected void buildGroup(FeatureFrameContext var1, List<SubmitNode> var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            OOCOCHORHCRCROHCICCHIIRCHCOIIR.class,
            () -> {
               Vec3 var1x = Minecraft.getInstance().levelRenderer.levelRenderState$v26_1.cameraRenderState.pos;
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                        new PoseStack()
                     )
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IIOHHRCORRHCIHHROHHOHICIHHROCH)
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .ORHIICHHOORORCHROCCICIIICCRHHI(Minecraft.getInstance().deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true))
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               return new OOCOCHORHCRCROHCICCHIIRCHCOIIR(var2x, var1x.x, var1x.y, var1x.z);
            }
         );
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(FeatureFrameContext var1, RenderPass var2) {
      if (!this.groups.isEmpty()
         && Minecraft.getInstance().levelRenderer instanceof OCHHHRRCORHOOIICIROCOCIORICCOH var3
         && var3.lunar$isInMainSolidPass$v26_3()) {
         this.executeGroup$v26_3(var1, null, var2, 0, List.of(), false);
         this.groups.clear();
      }
   }
}
