package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;

import com.moonsworth.lunar.client.util.IIHCRRRORCCHCOCRHOIHICRHROHRHO;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin({ChatFormatting.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Nullable
   @Overwrite
   public static String stripFormatting(@Nullable String var0) {
      return IIHCRRRORCCHCOCRHOIHICRHROHRHO.getTextWithoutFormattingCodes(var0);
   }
}
