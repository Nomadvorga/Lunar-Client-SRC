package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.model.EntityModel_v1_21_9;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends EntityModel_v1_21_9<LivingEntityRenderState> {
   public static final RHCIRCIHHHIORORHORCHCOIHCRHRHR OCRCHOHOORHCOIICOHCHROCHHHIRRH = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
      ? new RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderTypes::entityTranslucent, true)
      : new RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderType::entityTranslucent);
   public PlayerModel ORRIOORIOORCCCICHIIHOHHCICIHRR = null;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Function<Identifier, RenderType> var1) {
      super(new ModelPart(List.of(), Map.of()), var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Function<Identifier, net.minecraft.client.renderer.rendertype.RenderType> var1, boolean var2) {
      super(new ModelPart(List.of(), Map.of()), var1);
   }
}
