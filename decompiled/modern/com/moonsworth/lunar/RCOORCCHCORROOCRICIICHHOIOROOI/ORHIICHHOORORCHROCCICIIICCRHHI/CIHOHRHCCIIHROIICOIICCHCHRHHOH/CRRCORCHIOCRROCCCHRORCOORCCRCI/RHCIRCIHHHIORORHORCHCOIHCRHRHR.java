package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRRHIRHIICRICHHIORIORIORRRIHRC.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.ichor.util.OCHHHRRCORHOOIICIROCOCIORICCOH;
import javax.annotation.Nullable;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.object.skull.SkullModel;
import net.minecraft.client.model.object.skull.SkullModelBase.State;

@OCHHHRRCORHOOIICIROCOCIORICCOH
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends SkullModel {
   @Nullable
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR profile;
   private final SkullModel model;

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(SkullModel var1) {
      this.model = var1;
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(ModelPart var1, SkullModel var2) {
      super(var1);
      this.model = var2;
   }

   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR create(SkullModel var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.root, var0);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         ModelPart var1 = ((SkullModelBase)var0).root$v1_21_2;
         return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var0);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.root$v1_17_0, var0)
            : new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
      }
   }

   public static void setGameProfile(
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0
   ) {
      profile = var0;
   }

   public void setupAnim$v1_16_1(float var1, float var2, float var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         State var4 = State.newInstance();
         var4.animationPos = var1;
         var4.xRot = var3;
         var4.yRot = var2;
         this.model.setupAnim$v1_21_9(var4);
      } else {
         this.model.setupAnim$v1_16_1(var1, var2, var3);
      }

      CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         profile, (CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.model.head, (RCOORCCHCORROOCRICIICHHOIOROOI)this.model
      );
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   public void renderToBuffer$v1_16_1(PoseStack var1, VertexConsumer var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      this.model.renderToBuffer$v1_16_1(var1, var2, var3, var4, var5, var6, var7, var8);
      CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var2,
         var3,
         profile
      );
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   public void renderToBuffer(PoseStack var1, VertexConsumer var2, int var3, int var4, int var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.model.renderToBuffer(var1, var2, var3, var4, var5);
      } else {
         SkullModelBase var6 = (SkullModelBase)this.model;
         var6.renderToBuffer$v1_21_0(var1, var2, var3, var4, var5);
      }

      CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var2,
         var3,
         profile
      );
   }
}
