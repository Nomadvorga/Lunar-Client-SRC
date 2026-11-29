package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.renderpearl.frontend.shaders.GlslCompiler;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({GlslCompiler.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Invoker("acquireCompiler")
   long bridge$acquireCompiler();

   @Invoker("releaseCompiler")
   void bridge$releaseCompiler(long var1);

   @Invoker("createBaseShaderOptions")
   long bridge$createBaseShaderOptions();
}
