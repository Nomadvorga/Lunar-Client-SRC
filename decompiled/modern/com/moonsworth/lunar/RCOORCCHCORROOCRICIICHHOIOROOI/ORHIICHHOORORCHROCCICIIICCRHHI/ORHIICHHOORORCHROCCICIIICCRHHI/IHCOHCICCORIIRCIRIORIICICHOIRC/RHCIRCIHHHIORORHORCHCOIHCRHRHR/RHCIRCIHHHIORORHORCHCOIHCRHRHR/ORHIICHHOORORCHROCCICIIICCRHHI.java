package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import org.lwjgl.opengl.GL15;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({GL15.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @WrapMethod(
      method = {"glGenBuffers()I"}
   )
   private static int lunar$createBuffer(Operation<Integer> var0) {
      int var1 = (Integer)var0.call(new Object[0]);
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().IRORIORIHOIRRIOCCOOCCHHOIOHHHC(var1);
      return var1;
   }

   @WrapMethod(
      method = {"glDeleteBuffers(I)V"}
   )
   private static void lunar$deleteBuffer(int var0, Operation<Void> var1) {
      var1.call(new Object[]{var0});
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().OORROIOOICOHICRHCOHOCCIRRHOIOR(var0);
   }
}
