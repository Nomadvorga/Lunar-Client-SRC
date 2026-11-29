package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.client.renderer.rendertype.PreparedRenderType.Texture;
import net.minecraft.client.renderer.rendertype.RenderSetup.TextureBinding;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
@Mixin({RenderSetup.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   @Final
   public Map<String, TextureBinding> textures;
   @Shadow
   @Final
   public TextureTransform textureTransform;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyReturnValue(
      method = {"prepareTextures$v26_2", "prepareTextures$v26_3"},
      at = {@At("RETURN")}
   )
   private List<Texture> lunar$onDraw(List<Texture> var1) {
      if (var1.isEmpty()) {
         return (List<Texture>)var1;
      } else {
         boolean var2 = this.textureTransform == TextureTransform.GLINT_TEXTURING;
         String var3 = this.textures.containsKey("GlintSampler") ? "GlintSampler" : "Sampler0";
         if (var2 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHIRRHHRIHCOHRRIRHCCOCRHOIOHIO();
            AbstractTexture var5 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var4
               )
               ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCIORHHCOOHHHHORCCRHCOHCOHORHI()
               : null;
            if (var5 != null) {
               for (int var6 = 0; var6 < var1.size(); var6++) {
                  if (((Texture)var1.get(var6)).name().equals(var3)) {
                     var1 = new ArrayList((Collection)var1);
                     Texture var7;
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                        var7 = new Texture(var3, var5.getTextureView$v26_3(), var5.getSampler$v26_3());
                     } else {
                        var7 = new Texture(var3, var5.getTextureView$v1_21_6(), var5.getSampler$v1_21_11());
                     }

                     var1.set(var6, var7);
                     break;
                  }
               }
            }
         }

         return (List<Texture>)var1;
      }
   }
}
