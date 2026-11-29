package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import net.minecraft.client.multiplayer.resolver.ServerRedirectHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8
)
@Mixin({ServerRedirectHandler.class})
public interface RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @WrapOperation(
      method = {"lambda$createDnsSrvRedirectHandler$1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljavax/naming/directory/DirContext;getAttributes(Ljava/lang/String;[Ljava/lang/String;)Ljavax/naming/directory/Attributes;"
      )}
   )
   private static Attributes lunar$copyDirContext(DirContext var0, String var1, String[] var2, Operation<Attributes> var3) {
      InitialDirContext var4 = new InitialDirContext(var0.getEnvironment());
      Attributes var5 = (Attributes)var3.call(new Object[]{var4, var1, var2});
      var4.close();
      return var5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"lambda$createDnsSrvRedirectHandler$0$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljavax/naming/directory/DirContext;getAttributes(Ljava/lang/String;[Ljava/lang/String;)Ljavax/naming/directory/Attributes;"
      )}
   )
   private static Attributes lunar$copyDirContext$v26_1(DirContext var0, String var1, String[] var2, Operation<Attributes> var3) {
      InitialDirContext var4 = new InitialDirContext(var0.getEnvironment());
      Attributes var5 = (Attributes)var3.call(new Object[]{var4, var1, var2});
      var4.close();
      return var5;
   }
}
