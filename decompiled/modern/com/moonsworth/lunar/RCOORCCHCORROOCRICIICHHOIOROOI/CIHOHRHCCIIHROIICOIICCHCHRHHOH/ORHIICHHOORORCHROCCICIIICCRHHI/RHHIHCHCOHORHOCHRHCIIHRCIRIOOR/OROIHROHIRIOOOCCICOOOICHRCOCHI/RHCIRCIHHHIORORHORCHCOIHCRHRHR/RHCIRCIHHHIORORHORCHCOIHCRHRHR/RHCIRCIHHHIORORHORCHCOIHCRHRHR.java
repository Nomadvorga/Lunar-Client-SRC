package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.BrandPayload;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 22
)
@Mixin({BrandPayload.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Mutable
   @Final
   @Shadow
   public String brand;

   public void bridge$readPayload(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      this.brand = ((FriendlyByteBuf)var1).readUtf();
   }

   public void bridge$writePayload(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      ((FriendlyByteBuf)var1).writeUtf(this.brand);
   }
}
