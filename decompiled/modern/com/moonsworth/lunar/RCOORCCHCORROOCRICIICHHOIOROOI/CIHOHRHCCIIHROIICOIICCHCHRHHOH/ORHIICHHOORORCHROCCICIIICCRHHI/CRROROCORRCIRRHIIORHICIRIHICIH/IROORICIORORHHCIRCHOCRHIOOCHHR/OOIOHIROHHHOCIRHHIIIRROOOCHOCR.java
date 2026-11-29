package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.mojang.blaze3d.systems.RenderSystem;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HRHRHOIHHCROROIOIRHOCRRIROCIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({TextureManager.class})
public abstract class OOIOHIROHHHOCIRHHIIIRROOOCHOCR implements HRHRHOIHHCROROIOIRHOCRRIROCIRH {
   @Final
   @Shadow
   public Map<Identifier, AbstractTexture> byPath;
   @Final
   @Shadow
   public Set<com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI> tickableTextures;
   @Unique
   public Map<String, Integer> lunar$prefixRegister$v1_21_4 = new HashMap<>();

   @Shadow
   public abstract AbstractTexture loadTexture$v1_16_1(Identifier var1, AbstractTexture var2);

   @Shadow
   public abstract void bindForSetup$v1_17_0(Identifier var1);

   @Shadow
   public abstract Identifier register$v1_16_1(String var1, DynamicTexture var2);

   @Shadow
   @Nullable
   public abstract AbstractTexture getTexture(Identifier var1);

   @Shadow
   public abstract void register(Identifier var1, AbstractTexture var2);

   @Shadow
   public abstract void bind$v1_16_1(Identifier var1);

   @Shadow
   public abstract void registerAndLoad$v1_21_4(Identifier var1, ReloadableTexture var2);

   @Inject(
      method = {"register(Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/renderer/texture/AbstractTexture;)V"},
      at = {@At("HEAD")}
   )
   private void lunar$logForeignJitTexture(Identifier var1, AbstractTexture var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1, var2
      );
   }

   public boolean bridge$loadTexture(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         if (var2 instanceof ReloadableTexture var3) {
            this.registerAndLoad$v1_21_4((Identifier)var1, var3);
         } else {
            this.register((Identifier)var1, (AbstractTexture)var2);
         }

         return true;
      } else {
         this.register((Identifier)var1, (AbstractTexture)var2);
         return this.loadTexture$v1_16_1((Identifier)var1, (AbstractTexture)var2) != null;
      }
   }

   public void bridge$bindTexture(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      Identifier var2 = (Identifier)var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               AbstractTexture var3 = this.getTexture(var2);
               if (var3 != null) {
                  var3.bind$v1_16_1();
               }
            } else {
               this.bindForSetup$v1_17_0(var2);
            }

            RenderSystem.setShaderTexture$v1_17_0(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCRHHIIIRCCHRRCIHHHHCIRRCHRII,
               var2
            );
         } else {
            this.bind$v1_16_1(var2);
         }
      }
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getDynamicTextureLocation(
      String var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OCHHHRRCORHOOIICIROCOCIORICCOH var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         Integer var3 = this.lunar$prefixRegister$v1_21_4.get(var1);
         if (var3 == null) {
            var3 = 1;
         } else {
            var3 = var3 + 1;
         }

         this.lunar$prefixRegister$v1_21_4.put(var1, var3);
         Identifier var4 = Identifier.withDefaultNamespace$v1_21_0(String.format(Locale.ROOT, "dynamic/%s_%d", var1, var3));
         this.register(var4, (DynamicTexture)var2);
         return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var4;
      } else {
         return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.register$v1_16_1(var1, (DynamicTexture)var2);
      }
   }

   @NotNull
   public HHCOIIRRIHCRORHHOIOOCHHHCHCCRH bridge$getTexture(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2 = (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)this.getTexture((Identifier)var1);
      if (var2 == null) {
         SimpleTexture var3 = new SimpleTexture((Identifier)var1);
         this.register((Identifier)var1, var3);
         return (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var3;
      } else {
         return var2;
      }
   }

   public Map<RROHRHCCHOHRRRCIOHHIICIRHRICCC, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH> bridge$getTextureMap() {
      return this.byPath;
   }

   public void bridge$deleteTexture(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      AbstractTexture var2 = this.byPath.remove((Identifier)var1);
      if (var2 != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
            var2.close$v1_16_5();
         }

         this.tickableTextures.remove(var2);
      }
   }
}
