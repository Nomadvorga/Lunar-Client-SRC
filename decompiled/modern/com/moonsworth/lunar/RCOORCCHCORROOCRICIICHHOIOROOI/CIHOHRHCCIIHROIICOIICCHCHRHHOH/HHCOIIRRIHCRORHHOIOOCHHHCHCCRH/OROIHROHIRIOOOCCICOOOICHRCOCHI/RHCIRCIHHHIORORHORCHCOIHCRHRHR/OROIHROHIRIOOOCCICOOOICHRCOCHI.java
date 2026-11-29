package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.List;
import net.minecraft.server.packs.repository.FolderRepositorySource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({FolderRepositorySource.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Unique
   private List<String> lunar$packFilters = null;

   public List<String> bridge$getPackFilters() {
      return this.lunar$packFilters;
   }

   public void bridge$setPackFilters(List<String> var1) {
      this.lunar$packFilters = var1;
   }
}
