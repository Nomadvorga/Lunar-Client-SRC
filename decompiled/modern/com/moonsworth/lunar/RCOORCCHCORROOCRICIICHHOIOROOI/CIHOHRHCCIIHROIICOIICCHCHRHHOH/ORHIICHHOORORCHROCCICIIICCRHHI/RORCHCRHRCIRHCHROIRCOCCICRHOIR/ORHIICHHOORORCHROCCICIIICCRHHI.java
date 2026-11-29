package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Identifier.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI implements RROHRHCCHOHRRRCIOHHIICIRHRICCC {
   @Final
   @Shadow
   public String path;
   @Final
   @Shadow
   public String namespace;

   @Shadow
   public static boolean isValidPath(String var0) {
      return false;
   }

   public String bridge$getDomain() {
      return this.namespace;
   }

   public String bridge$getPath() {
      return this.path;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Redirect(
      method = {"<init>([Ljava/lang/String;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/resources/Identifier;isValidPath(Ljava/lang/String;)Z"
      )}
   )
   private boolean lunar$isValidPath(String var1) {
      return "DUMMY".equals(var1) ? false : isValidPath(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Redirect(
      method = {"assertValidPath$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/resources/Identifier;isValidPath(Ljava/lang/String;)Z"
      )}
   )
   private static boolean lunar$isValidPath$v1_19_3(String var0) {
      return "DUMMY".equals(var0) ? false : isValidPath(var0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Inject(
      method = {"tryBySeparator$v1_21_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$tryBySeparator$v1_21_0(String var0, char var1, CallbackInfoReturnable<Identifier> var2) {
      if ("DUMMY".equals(var0)) {
         var2.setReturnValue(null);
      }
   }

   @Overwrite
   public static boolean validPathChar(char var0) {
      return lunar$validChar(var0);
   }

   @Overwrite
   public static boolean validNamespaceChar(char var0) {
      return lunar$validChar(var0);
   }

   @Unique
   private static boolean lunar$validChar(char var0) {
      return var0 == '_' || var0 == '-' || var0 >= 'a' && var0 <= 'z' || var0 >= 'A' && var0 <= 'Z' || var0 >= '0' && var0 <= '9' || var0 == '/' || var0 == '.';
   }
}
