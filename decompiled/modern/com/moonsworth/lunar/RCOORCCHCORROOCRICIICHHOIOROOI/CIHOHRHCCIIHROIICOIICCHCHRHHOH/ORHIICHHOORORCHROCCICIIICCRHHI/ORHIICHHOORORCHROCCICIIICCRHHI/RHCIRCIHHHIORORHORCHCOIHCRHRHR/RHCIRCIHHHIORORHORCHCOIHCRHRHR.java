package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.client.gui.components.AbstractSelectionList;
import net.minecraft.client.gui.components.AbstractSelectionList.Entry;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({AbstractSelectionList.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Invoker("clearEntries")
   void bridge$clearEntries();

   @Invoker("addEntry")
   int bridge$addEntry(Entry var1);

   @Invoker("getEntryAtPosition")
   @Nullable
   Entry bridge$getEntryAtPosition(double var1, double var3);
}
