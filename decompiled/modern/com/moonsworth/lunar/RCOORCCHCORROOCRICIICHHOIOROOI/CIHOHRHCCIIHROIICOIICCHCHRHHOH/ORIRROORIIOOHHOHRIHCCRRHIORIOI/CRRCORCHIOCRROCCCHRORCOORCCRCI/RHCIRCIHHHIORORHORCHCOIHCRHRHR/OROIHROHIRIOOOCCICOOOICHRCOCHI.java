package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.core.AxisCycle;
import net.minecraft.world.phys.shapes.DiscreteVoxelShape;
import net.minecraft.world.phys.shapes.DiscreteVoxelShape.IntLineConsumer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({DiscreteVoxelShape.class})
public interface OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Invoker("forAllAxisEdges")
   void bridge$forAllAxisEdges(IntLineConsumer var1, AxisCycle var2, boolean var3);
}
