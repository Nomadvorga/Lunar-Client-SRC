package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.OnlineServerEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({OnlineServerEntry.class})
public interface ORHIICHHOORORCHROCCICIIICCRHHI {
   @Invoker("swap")
   void bridge$swap(int var1, int var2);
}
