package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.moonsworth.lunar.lib.adventure.key.Key;
import java.util.stream.Stream;
import net.kyori.examination.ExaminableProperty;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Implements;
import org.spongepowered.asm.mixin.Interface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Identifier.class})
@Implements({@Interface(
      iface = Key.class,
      prefix = "adventure$"
   )})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Unique
   @Final
   private String lunar$cacheToString;

   @Shadow
   public abstract String getNamespace();

   @Shadow
   public abstract String getPath();

   public String adventure$namespace() {
      return this.getNamespace();
   }

   public String adventure$value() {
      return this.getPath();
   }

   public String adventure$asString() {
      return this.getNamespace() + ":" + this.getPath();
   }

   public String adventure$asMinimalString() {
      return "minecraft".equals(this.getNamespace()) ? this.getPath() : this.adventure$asString();
   }

   public Stream<? extends ExaminableProperty> adventure$examinableProperties() {
      return Stream.of(ExaminableProperty.of("namespace", this.getNamespace()), ExaminableProperty.of("value", this.getPath()));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"<init>(Ljava/lang/String;Ljava/lang/String;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$cacheToString(String var1, String var2, CallbackInfo var3) {
      this.lunar$cacheToString = var1 + ":" + var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapMethod(
      method = {"toString"}
   )
   private String lunar$cacheToString(Operation<String> var1) {
      return this.lunar$cacheToString;
   }
}
