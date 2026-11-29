package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.zip.ZipFile;
import net.minecraft.server.packs.FilePackResources.SharedZipFileAccess;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 19
)
@Mixin({SharedZipFileAccess.class})
public interface OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Invoker("getOrCreateZipFile")
   @Nullable
   ZipFile bridge$getOrCreateZipFile();
}
