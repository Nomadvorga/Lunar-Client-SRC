package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.util.Either;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.world.entity.player.PlayerSkin.Patch;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.item.component.ResolvableProfile.Partial;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 22
)
@Mixin({ResolvableProfile.class})
public interface RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Invoker("createPartialProfile$v1_21_9")
   static GameProfile bridge$createPartialProfile$v1_21_9(Optional<String> var0, Optional<UUID> var1, PropertyMap var2) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Invoker("create$v1_21_9")
   static ResolvableProfile bridge$create$v1_21_9(Either<GameProfile, Partial> var0, Patch var1) {
      throw new AssertionError();
   }
}
