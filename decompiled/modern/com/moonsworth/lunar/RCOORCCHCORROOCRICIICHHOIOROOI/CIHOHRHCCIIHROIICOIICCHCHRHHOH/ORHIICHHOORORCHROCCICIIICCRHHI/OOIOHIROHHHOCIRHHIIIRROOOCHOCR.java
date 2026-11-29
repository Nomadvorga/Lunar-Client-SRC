package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.UUID;
import net.minecraft.client.User;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({User.class})
public abstract class OOIOHIROHHHOCIRHHIIIRROOOCHOCR implements HCCOHCHROCCHIOOHCORCHCOORICRIO {
   @Shadow
   public abstract GameProfile getGameProfile$v1_16_1();

   @Shadow
   public abstract String getName();

   @Shadow
   public abstract String getAccessToken();

   @Shadow
   public abstract UUID getProfileId$v1_19_2();

   @Nullable
   public String bridge$getPlayerID() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         UUID var2 = this.getProfileId$v1_19_2();
         return var2 == null ? null : var2.toString();
      } else {
         UUID var1 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.getGameProfile$v1_16_1()
         );
         return var1 == null ? null : var1.toString();
      }
   }

   public String bridge$getUsername() {
      return this.getName();
   }

   public String bridge$getToken() {
      return this.getAccessToken();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getProfile() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
            new GameProfile(this.getProfileId$v1_19_2(), this.getName())
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getGameProfile$v1_16_1();
   }

   public UUID bridge$getId() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (GameProfile)this.bridge$getProfile()
      );
   }

   public boolean bridge$isValidSession() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
         ? this.getProfileId$v1_19_2() != null && this.getName() != null
         : this.bridge$getProfile() != null
            && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (GameProfile)this.bridge$getProfile()
               )
               != null;
   }
}
