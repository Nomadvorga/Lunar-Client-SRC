package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.systems.RenderSystem;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({MobEffectInstance.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public boolean noCounter$v1_16_1;
   @Final
   @Shadow
   public Holder<MobEffect> effect$v1_20_5;
   @Final
   @Shadow
   public MobEffect effect$v1_16_1;
   @Unique
   private int lunar$maxDuration;

   @Shadow
   public abstract int getDuration();

   @Shadow
   public abstract int getAmplifier();

   @Shadow
   public abstract String getDescriptionId();

   @Shadow
   public abstract boolean isAmbient();

   @Shadow
   public abstract boolean showIcon();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Inject(
      method = {"tickDownDuration$v1_16_1()I"},
      at = {@At("HEAD")}
   )
   private void lunar$trackMaxDuration$v1_16_1(CallbackInfoReturnable<Integer> var1) {
      this.lunar$maxDuration = Math.max(this.lunar$maxDuration, this.getDuration());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Inject(
      method = {"tickDownDuration$v1_21_5()V"},
      at = {@At("HEAD")}
   )
   private void lunar$trackMaxDuration$v1_21_5(CallbackInfo var1) {
      this.lunar$maxDuration = Math.max(this.lunar$maxDuration, this.getDuration());
   }

   public boolean bridge$getIsPotionDurationMax() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11 && this.noCounter$v1_16_1;
   }

   public int bridge$getPotionID() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return BuiltInRegistries.MOB_EFFECT.getId((MobEffect)this.effect$v1_20_5.value()) + 1;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
            ? BuiltInRegistries.MOB_EFFECT.getId(this.effect$v1_16_1) + 1
            : MobEffect.getId$v1_16_1(this.effect$v1_16_1);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getPotion() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.effect$v1_20_5.value()
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.effect$v1_16_1;
   }

   public int bridge$getColor() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? this.effect$v1_16_1.getColor() : ((MobEffect)this.effect$v1_20_5.value()).getColor();
   }

   public float bridge$getDuration() {
      return (float)this.getDuration();
   }

   public int bridge$getMaxDuration() {
      return this.lunar$maxDuration;
   }

   public void bridge$inheritMaxDuration(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      if (var1.bridge$getAmplifier() == this.getAmplifier()) {
         this.lunar$maxDuration = Math.max(var1.bridge$getMaxDuration(), this.getDuration());
      }
   }

   public int bridge$getAmplifier() {
      return this.getAmplifier();
   }

   public String bridge$getEffectName() {
      return this.getDescriptionId();
   }

   public boolean bridge$getIsAmbient() {
      return this.isAmbient();
   }

   public boolean bridge$shouldShowIcon() {
      return this.showIcon();
   }

   public void bridge$renderEffectIcon(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      float var2,
      float var3,
      int var4
   ) {
      TextureAtlasSprite var5 = null;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         Identifier var6 = this.effect$v1_20_5
            .unwrapKey()
            .<Identifier>map(ResourceKey::identifier$v1_21_11)
            .map(var0 -> var0.withPrefix$v1_19_3("mob_effect/"))
            .orElseGet(MissingTextureAtlasSprite::getLocation);
         GuiGraphicsExtractor var7 = (GuiGraphicsExtractor)var1.OIHOHRIOIHCCHHHRCHCHICOROORROI().get();
         var5 = var7.guiSprites.getSprite(var6);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         Identifier var9 = this.effect$v1_20_5
            .unwrapKey()
            .map(var0 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? var0.identifier$v1_21_11() : var0.location$v1_16_1())
            .map(var0 -> var0.withPrefix$v1_19_3("mob_effect/"))
            .orElseGet(MissingTextureAtlasSprite::getLocation);
         GuiGraphics var11 = (GuiGraphics)var1.OIHOHRIOIHCCHHHRCHCHICOROORROI().get();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            var5 = var11.guiSprites$v1_21_9.getSprite(var9);
         } else {
            var5 = var11.sprites$v1_20_2.getSprite(var9);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         var5 = Minecraft.getInstance().mobEffectTextures$v1_16_1.get$v1_20_5(this.effect$v1_20_5);
      } else {
         var5 = Minecraft.getInstance().mobEffectTextures$v1_16_1.get$v1_16_1(this.effect$v1_16_1);
      }

      if (var5 != null) {
         Identifier var10;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            var10 = var5.atlasLocation$v1_19_3();
         } else {
            var10 = var5.atlas$v1_16_1().location();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
               RenderSystem.setShaderTexture$v1_17_0(0, var10);
               RenderSystem.setShaderColor$v1_17_0(1.0F, 1.0F, 1.0F, 1.0F);
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
                  .bridge$getTextureManager()
                  .bridge$bindTexture((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var10);
            }
         } else {
            Minecraft.getInstance().getTextureManager().bind$v1_16_1(var10);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
               var1, (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var10, var2, var3, 18.0F, 18.0F, var5.u0, var5.v0, var5.u1, var5.v1, var4
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30
            && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().IROICCOIROCIRHRROCCRHHOIOROIIO()) {
            GuiGraphics var12 = (GuiGraphics)var1.OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow();
            var12.blitSprite$v1_21_2(RenderType::guiTextured$v1_21_2, var5, (int)var2, (int)var3, 18, 18, var4);
         } else {
            RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
               var1, (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var10, var2, var3, 18.0F, 18.0F, var5.u0, var5.v0, var5.u1, var5.v1, var4
            );
         }
      }
   }
}
