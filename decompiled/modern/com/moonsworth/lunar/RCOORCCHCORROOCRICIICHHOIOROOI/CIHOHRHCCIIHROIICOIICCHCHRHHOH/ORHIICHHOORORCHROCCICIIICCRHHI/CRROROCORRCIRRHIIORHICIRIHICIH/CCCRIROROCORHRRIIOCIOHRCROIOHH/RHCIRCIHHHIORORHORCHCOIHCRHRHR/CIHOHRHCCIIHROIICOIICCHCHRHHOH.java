package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer.TrimTextureKey;
import net.minecraft.client.resources.palette.PalettedTextureManager;
import net.minecraft.client.resources.palette.PalettedTextureManager.Handle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({TrimTextureKey.class})
public interface CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Invoker("getOrPrepareTexture")
   Handle bridge$getOrPrepareTexture(PalettedTextureManager var1);
}
