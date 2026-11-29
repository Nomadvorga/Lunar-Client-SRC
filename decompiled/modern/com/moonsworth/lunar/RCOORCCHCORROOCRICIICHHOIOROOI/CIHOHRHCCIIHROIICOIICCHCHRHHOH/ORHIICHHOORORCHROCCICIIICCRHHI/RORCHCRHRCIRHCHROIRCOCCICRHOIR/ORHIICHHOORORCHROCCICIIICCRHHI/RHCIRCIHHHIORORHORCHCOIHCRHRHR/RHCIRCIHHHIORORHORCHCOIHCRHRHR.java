package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.platform.Transparency;
import net.minecraft.client.resources.model.cuboid.FaceBakery;
import net.minecraft.client.resources.model.cuboid.CuboidFace.UVs;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({FaceBakery.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Invoker("computeMaterialTransparency")
   static Transparency bridge$computeMaterialTransparency(Baked var0, UVs var1) {
      throw new AssertionError();
   }
}
